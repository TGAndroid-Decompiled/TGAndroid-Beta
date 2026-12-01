package defpackage;

import android.content.ComponentName;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.util.SparseArray;
public final class nff implements Handler.Callback {
    public final byte a;
    public final Object b;

    public nff(Object obj, byte b) {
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
        thf thfVar = (thf) this.b;
        synchronized (thfVar) {
            SparseArray sparseArray = thfVar.e;
            llf llfVar = (llf) sparseArray.get(i);
            if (llfVar == 0) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(i).length() + 39);
                sb2.append("Received response for unknown request: ");
                sb2.append(i);
                Log.w("MessengerIpcClient", sb2.toString());
                return true;
            }
            sparseArray.remove(i);
            thfVar.d();
            Bundle data = message.getData();
            if (data.getBoolean("unsupported", false)) {
                llfVar.c(new Exception("Not supported by GmsCore", null));
                return true;
            }
            switch (llfVar.e) {
                case 0:
                    if (data.getBoolean("ack", false)) {
                        llfVar.b(null);
                        return true;
                    }
                    llfVar.c(new Exception("Invalid response to one way request", null));
                    return true;
                default:
                    Bundle bundle = data.getBundle("data");
                    if (bundle == null) {
                        bundle = Bundle.EMPTY;
                    }
                    llfVar.b(bundle);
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
                    rjf rjfVar = (rjf) this.b;
                    synchronized (rjfVar.a) {
                        fdf fdfVar = (fdf) message.obj;
                        pff pffVar = (pff) rjfVar.a.get(fdfVar);
                        if (pffVar != null && pffVar.b == 3) {
                            String valueOf = String.valueOf(fdfVar);
                            StringBuilder sb = new StringBuilder(valueOf.length() + 47);
                            sb.append("Timeout waiting for ServiceConnection callback ");
                            sb.append(valueOf);
                            Log.e("GmsClientSupervisor", sb.toString(), new Exception());
                            ComponentName componentName = pffVar.f;
                            if (componentName == null) {
                                fdfVar.getClass();
                                componentName = null;
                            }
                            if (componentName == null) {
                                String str = fdfVar.b;
                                w1f.h(str);
                                componentName = new ComponentName(str, "unknown");
                            }
                            pffVar.onServiceDisconnected(componentName);
                        }
                    }
                } else {
                    rjf rjfVar2 = (rjf) this.b;
                    synchronized (rjfVar2.a) {
                        fdf fdfVar2 = (fdf) message.obj;
                        pff pffVar2 = (pff) rjfVar2.a.get(fdfVar2);
                        if (pffVar2 != null && pffVar2.a.isEmpty()) {
                            if (pffVar2.c) {
                                fdf fdfVar3 = pffVar2.e;
                                rjf rjfVar3 = pffVar2.h;
                                rjfVar3.c.removeMessages(1, fdfVar3);
                                rjfVar3.d.Q(rjfVar3.b, pffVar2);
                                pffVar2.c = false;
                                pffVar2.b = (byte) 2;
                            }
                            rjfVar2.a.remove(fdfVar2);
                        }
                    }
                }
                return true;
        }
    }
}
