package defpackage;

import android.content.ComponentName;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.util.SparseArray;
public final class kff implements Handler.Callback {
    public final byte a;
    public final Object b;

    public kff(Object obj, byte b) {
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
        qhf qhfVar = (qhf) this.b;
        synchronized (qhfVar) {
            SparseArray sparseArray = qhfVar.e;
            ilf ilfVar = (ilf) sparseArray.get(i);
            if (ilfVar == 0) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(i).length() + 39);
                sb2.append("Received response for unknown request: ");
                sb2.append(i);
                Log.w("MessengerIpcClient", sb2.toString());
                return true;
            }
            sparseArray.remove(i);
            qhfVar.d();
            Bundle data = message.getData();
            if (data.getBoolean("unsupported", false)) {
                ilfVar.c(new Exception("Not supported by GmsCore", null));
                return true;
            }
            switch (ilfVar.e) {
                case 0:
                    if (data.getBoolean("ack", false)) {
                        ilfVar.b(null);
                        return true;
                    }
                    ilfVar.c(new Exception("Invalid response to one way request", null));
                    return true;
                default:
                    Bundle bundle = data.getBundle("data");
                    if (bundle == null) {
                        bundle = Bundle.EMPTY;
                    }
                    ilfVar.b(bundle);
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
                    ojf ojfVar = (ojf) this.b;
                    synchronized (ojfVar.a) {
                        cdf cdfVar = (cdf) message.obj;
                        mff mffVar = (mff) ojfVar.a.get(cdfVar);
                        if (mffVar != null && mffVar.b == 3) {
                            String valueOf = String.valueOf(cdfVar);
                            StringBuilder sb = new StringBuilder(valueOf.length() + 47);
                            sb.append("Timeout waiting for ServiceConnection callback ");
                            sb.append(valueOf);
                            Log.e("GmsClientSupervisor", sb.toString(), new Exception());
                            ComponentName componentName = mffVar.f;
                            if (componentName == null) {
                                cdfVar.getClass();
                                componentName = null;
                            }
                            if (componentName == null) {
                                String str = cdfVar.b;
                                t1f.h(str);
                                componentName = new ComponentName(str, "unknown");
                            }
                            mffVar.onServiceDisconnected(componentName);
                        }
                    }
                } else {
                    ojf ojfVar2 = (ojf) this.b;
                    synchronized (ojfVar2.a) {
                        cdf cdfVar2 = (cdf) message.obj;
                        mff mffVar2 = (mff) ojfVar2.a.get(cdfVar2);
                        if (mffVar2 != null && mffVar2.a.isEmpty()) {
                            if (mffVar2.c) {
                                cdf cdfVar3 = mffVar2.e;
                                ojf ojfVar3 = mffVar2.h;
                                ojfVar3.c.removeMessages(1, cdfVar3);
                                ojfVar3.d.Q(ojfVar3.b, mffVar2);
                                mffVar2.c = false;
                                mffVar2.b = (byte) 2;
                            }
                            ojfVar2.a.remove(cdfVar2);
                        }
                    }
                }
                return true;
        }
    }
}
