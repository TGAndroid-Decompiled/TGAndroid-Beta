package defpackage;

import android.content.ComponentName;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.util.SparseArray;
public final class hof implements Handler.Callback {
    public final byte a;
    public final Object b;

    public hof(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final boolean a(Message message) {
        int i = message.arg1;
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 30);
            sb.append("Received response to request: ");
            sb.append(i);
            Log.d("MessengerIpcClient", sb.toString());
        }
        nqf nqfVar = (nqf) this.b;
        synchronized (nqfVar) {
            SparseArray sparseArray = nqfVar.e;
            guf gufVar = (guf) sparseArray.get(i);
            if (gufVar == 0) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(i).length() + 39);
                sb2.append("Received response for unknown request: ");
                sb2.append(i);
                Log.w("MessengerIpcClient", sb2.toString());
                return true;
            }
            sparseArray.remove(i);
            nqfVar.d();
            Bundle data = message.getData();
            if (data.getBoolean("unsupported", false)) {
                gufVar.c(new Exception("Not supported by GmsCore", null));
                return true;
            }
            switch (gufVar.e) {
                case 0:
                    if (data.getBoolean("ack", false)) {
                        gufVar.b(null);
                        return true;
                    }
                    gufVar.c(new Exception("Invalid response to one way request", null));
                    return true;
                default:
                    Bundle bundle = data.getBundle("data");
                    if (bundle == null) {
                        bundle = Bundle.EMPTY;
                    }
                    gufVar.b(bundle);
                    return true;
            }
        }
    }

    @Override
    public final boolean handleMessage(Message message) {
        switch (this.a) {
            case 0:
                return a(message);
            default:
                int i = message.what;
                if (i != 0) {
                    if (i != 1) {
                        return false;
                    }
                    lsf lsfVar = (lsf) this.b;
                    synchronized (lsfVar.a) {
                        zlf zlfVar = (zlf) message.obj;
                        jof jofVar = (jof) lsfVar.a.get(zlfVar);
                        if (jofVar != null && jofVar.b == 3) {
                            String valueOf = String.valueOf(zlfVar);
                            StringBuilder sb = new StringBuilder(valueOf.length() + 47);
                            sb.append("Timeout waiting for ServiceConnection callback ");
                            sb.append(valueOf);
                            Log.e("GmsClientSupervisor", sb.toString(), new Exception());
                            ComponentName componentName = jofVar.f;
                            if (componentName == null) {
                                zlfVar.getClass();
                                componentName = null;
                            }
                            if (componentName == null) {
                                String str = zlfVar.b;
                                raf.h(str);
                                componentName = new ComponentName(str, "unknown");
                            }
                            jofVar.onServiceDisconnected(componentName);
                        }
                    }
                } else {
                    lsf lsfVar2 = (lsf) this.b;
                    synchronized (lsfVar2.a) {
                        zlf zlfVar2 = (zlf) message.obj;
                        jof jofVar2 = (jof) lsfVar2.a.get(zlfVar2);
                        if (jofVar2 != null && jofVar2.a.isEmpty()) {
                            if (jofVar2.c) {
                                zlf zlfVar3 = jofVar2.e;
                                lsf lsfVar3 = jofVar2.h;
                                lsfVar3.c.removeMessages(1, zlfVar3);
                                lsfVar3.d.F(lsfVar3.b, jofVar2);
                                jofVar2.c = false;
                                jofVar2.b = (byte) 2;
                            }
                            lsfVar2.a.remove(zlfVar2);
                        }
                    }
                }
                return true;
        }
    }
}
