package defpackage;

import android.content.ComponentName;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.util.SparseArray;
public final class kwf implements Handler.Callback {
    public final byte a;
    public final Object b;

    public kwf(Object obj, byte b) {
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
        pyf pyfVar = (pyf) this.b;
        synchronized (pyfVar) {
            SparseArray sparseArray = pyfVar.e;
            h2g h2gVar = (h2g) sparseArray.get(i);
            if (h2gVar == 0) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(i).length() + 39);
                sb2.append("Received response for unknown request: ");
                sb2.append(i);
                Log.w("MessengerIpcClient", sb2.toString());
                return true;
            }
            sparseArray.remove(i);
            pyfVar.d();
            Bundle data = message.getData();
            if (data.getBoolean("unsupported", false)) {
                h2gVar.c(new Exception("Not supported by GmsCore", null));
                return true;
            }
            switch (h2gVar.e) {
                case 0:
                    if (data.getBoolean("ack", false)) {
                        h2gVar.b(null);
                        return true;
                    }
                    h2gVar.c(new Exception("Invalid response to one way request", null));
                    return true;
                default:
                    Bundle bundle = data.getBundle("data");
                    if (bundle == null) {
                        bundle = Bundle.EMPTY;
                    }
                    h2gVar.b(bundle);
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
                    n0g n0gVar = (n0g) this.b;
                    synchronized (n0gVar.a) {
                        buf bufVar = (buf) message.obj;
                        mwf mwfVar = (mwf) n0gVar.a.get(bufVar);
                        if (mwfVar != null && mwfVar.b == 3) {
                            String valueOf = String.valueOf(bufVar);
                            StringBuilder sb = new StringBuilder(valueOf.length() + 47);
                            sb.append("Timeout waiting for ServiceConnection callback ");
                            sb.append(valueOf);
                            Log.e("GmsClientSupervisor", sb.toString(), new Exception());
                            ComponentName componentName = mwfVar.f;
                            if (componentName == null) {
                                bufVar.getClass();
                                componentName = null;
                            }
                            if (componentName == null) {
                                String str = bufVar.b;
                                rjf.h(str);
                                componentName = new ComponentName(str, "unknown");
                            }
                            mwfVar.onServiceDisconnected(componentName);
                        }
                    }
                } else {
                    n0g n0gVar2 = (n0g) this.b;
                    synchronized (n0gVar2.a) {
                        buf bufVar2 = (buf) message.obj;
                        mwf mwfVar2 = (mwf) n0gVar2.a.get(bufVar2);
                        if (mwfVar2 != null && mwfVar2.a.isEmpty()) {
                            if (mwfVar2.c) {
                                buf bufVar3 = mwfVar2.e;
                                n0g n0gVar3 = mwfVar2.h;
                                n0gVar3.c.removeMessages(1, bufVar3);
                                n0gVar3.d.F(n0gVar3.b, mwfVar2);
                                mwfVar2.c = false;
                                mwfVar2.b = (byte) 2;
                            }
                            n0gVar2.a.remove(bufVar2);
                        }
                    }
                }
                return true;
        }
    }
}
