package defpackage;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
public final class i4e extends rq9 {
    public final dj0 a;

    public i4e(dj0 dj0Var, Looper looper) {
        super(looper, (byte) 4);
        this.a = dj0Var;
    }

    @Override
    public final void handleMessage(Message message) {
        Boolean bool;
        PendingIntent pendingIntent;
        PendingIntent pendingIntent2;
        lxd lxdVar;
        dj0 dj0Var = this.a;
        int i = dj0Var.C.get();
        int i2 = message.arg1;
        int i3 = message.what;
        if (i != i2) {
            if ((i3 == 2 || i3 == 1 || i3 == 7) && (lxdVar = (lxd) message.obj) != null) {
                lxdVar.c();
            }
        } else if ((i3 != 1 && i3 != 7 && i3 != 4 && i3 != 5) || dj0Var.r()) {
            int i4 = message.what;
            if (i4 == 4) {
                dj0Var.z = new vx2(message.arg2, null, null);
                if (!dj0Var.A) {
                    TextUtils.isEmpty(dj0Var.l());
                }
                vx2 vx2Var = dj0Var.z;
                if (vx2Var == null) {
                    vx2Var = new vx2(8, null, null);
                }
                dj0Var.o.a(vx2Var);
                dj0Var.s(vx2Var);
            } else if (i4 == 5) {
                vx2 vx2Var2 = dj0Var.z;
                if (vx2Var2 == null) {
                    vx2Var2 = new vx2(8, null, null);
                }
                dj0Var.o.a(vx2Var2);
                dj0Var.s(vx2Var2);
            } else if (i4 == 3) {
                Object obj = message.obj;
                if (obj instanceof PendingIntent) {
                    pendingIntent2 = (PendingIntent) obj;
                } else {
                    pendingIntent2 = null;
                }
                vx2 vx2Var3 = new vx2(message.arg2, pendingIntent2, null);
                dj0Var.o.a(vx2Var3);
                dj0Var.s(vx2Var3);
            } else if (i4 == 6) {
                dj0Var.A(5, null);
                vld vldVar = dj0Var.t;
                if (vldVar != null) {
                    ((ec5) vldVar.b).onConnectionSuspended(message.arg2);
                }
                dj0Var.t(message.arg2);
                dj0Var.y(5, 1, null);
            } else if (i4 == 2 && !dj0Var.q()) {
                lxd lxdVar2 = (lxd) message.obj;
                if (lxdVar2 != null) {
                    lxdVar2.c();
                }
            } else {
                int i5 = message.what;
                if (i5 != 2 && i5 != 1 && i5 != 7) {
                    StringBuilder sb = new StringBuilder(String.valueOf(i5).length() + 34);
                    sb.append("Don't know how to handle message: ");
                    sb.append(i5);
                    Log.wtf("GmsClient", sb.toString(), new Exception());
                    return;
                }
                lxd lxdVar3 = (lxd) message.obj;
                synchronized (lxdVar3) {
                    bool = lxdVar3.a;
                    if (lxdVar3.b) {
                        String obj2 = lxdVar3.toString();
                        StringBuilder sb2 = new StringBuilder(obj2.length() + 47);
                        sb2.append("Callback proxy ");
                        sb2.append(obj2);
                        sb2.append(" being reused. This is not safe.");
                        Log.w("GmsClient", sb2.toString());
                    }
                }
                if (bool != null) {
                    dj0 dj0Var2 = lxdVar3.f;
                    int i6 = lxdVar3.d;
                    if (i6 == 0) {
                        if (!lxdVar3.a()) {
                            dj0Var2.A(1, null);
                            lxdVar3.b(new vx2(8, null, null));
                        }
                    } else {
                        dj0Var2.A(1, null);
                        Bundle bundle = lxdVar3.e;
                        if (bundle != null) {
                            pendingIntent = (PendingIntent) bundle.getParcelable("pendingIntent");
                        } else {
                            pendingIntent = null;
                        }
                        lxdVar3.b(new vx2(i6, pendingIntent, null));
                    }
                }
                synchronized (lxdVar3) {
                    lxdVar3.b = true;
                }
                lxdVar3.c();
            }
        } else {
            lxd lxdVar4 = (lxd) message.obj;
            if (lxdVar4 != null) {
                lxdVar4.c();
            }
        }
    }
}
