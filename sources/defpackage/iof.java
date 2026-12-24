package defpackage;

import android.content.ComponentName;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.util.SparseArray;
public final class iof implements Handler.Callback {
    public final byte a;
    public final Object b;

    public iof(Object obj, byte b) {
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
        oqf oqfVar = (oqf) this.b;
        synchronized (oqfVar) {
            SparseArray sparseArray = oqfVar.e;
            guf gufVar = (guf) sparseArray.get(i);
            if (gufVar == 0) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(i).length() + 39);
                sb2.append("Received response for unknown request: ");
                sb2.append(i);
                Log.w("MessengerIpcClient", sb2.toString());
                return true;
            }
            sparseArray.remove(i);
            oqfVar.d();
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
                    msf msfVar = (msf) this.b;
                    synchronized (msfVar.a) {
                        amf amfVar = (amf) message.obj;
                        kof kofVar = (kof) msfVar.a.get(amfVar);
                        if (kofVar != null && kofVar.b == 3) {
                            String valueOf = String.valueOf(amfVar);
                            StringBuilder sb = new StringBuilder(valueOf.length() + 47);
                            sb.append("Timeout waiting for ServiceConnection callback ");
                            sb.append(valueOf);
                            Log.e("GmsClientSupervisor", sb.toString(), new Exception());
                            ComponentName componentName = kofVar.f;
                            if (componentName == null) {
                                amfVar.getClass();
                                componentName = null;
                            }
                            if (componentName == null) {
                                String str = amfVar.b;
                                saf.h(str);
                                componentName = new ComponentName(str, "unknown");
                            }
                            kofVar.onServiceDisconnected(componentName);
                        }
                    }
                } else {
                    msf msfVar2 = (msf) this.b;
                    synchronized (msfVar2.a) {
                        amf amfVar2 = (amf) message.obj;
                        kof kofVar2 = (kof) msfVar2.a.get(amfVar2);
                        if (kofVar2 != null && kofVar2.a.isEmpty()) {
                            if (kofVar2.c) {
                                amf amfVar3 = kofVar2.e;
                                msf msfVar3 = kofVar2.h;
                                msfVar3.c.removeMessages(1, amfVar3);
                                msfVar3.d.F(msfVar3.b, kofVar2);
                                kofVar2.c = false;
                                kofVar2.b = (byte) 2;
                            }
                            msfVar2.a.remove(amfVar2);
                        }
                    }
                }
                return true;
        }
    }
}
