package defpackage;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
public final class lrd extends bi9 {
    public final rh0 a;

    public lrd(rh0 rh0Var, Looper looper) {
        super(looper, (byte) 4);
        this.a = rh0Var;
    }

    @Override
    public final void handleMessage(Message message) {
        Boolean bool;
        PendingIntent pendingIntent;
        PendingIntent pendingIntent2;
        hkd hkdVar;
        rh0 rh0Var = this.a;
        int i = rh0Var.C.get();
        int i2 = message.arg1;
        int i3 = message.what;
        if (i != i2) {
            if ((i3 == 2 || i3 == 1 || i3 == 7) && (hkdVar = (hkd) message.obj) != null) {
                hkdVar.c();
            }
        } else if ((i3 != 1 && i3 != 7 && i3 != 4 && i3 != 5) || rh0Var.r()) {
            int i4 = message.what;
            if (i4 == 4) {
                rh0Var.z = new mv2(message.arg2, null, null);
                if (!rh0Var.A) {
                    TextUtils.isEmpty(rh0Var.l());
                }
                mv2 mv2Var = rh0Var.z;
                if (mv2Var == null) {
                    mv2Var = new mv2(8, null, null);
                }
                rh0Var.o.a(mv2Var);
                rh0Var.s(mv2Var);
            } else if (i4 == 5) {
                mv2 mv2Var2 = rh0Var.z;
                if (mv2Var2 == null) {
                    mv2Var2 = new mv2(8, null, null);
                }
                rh0Var.o.a(mv2Var2);
                rh0Var.s(mv2Var2);
            } else if (i4 == 3) {
                Object obj = message.obj;
                if (obj instanceof PendingIntent) {
                    pendingIntent2 = (PendingIntent) obj;
                } else {
                    pendingIntent2 = null;
                }
                mv2 mv2Var3 = new mv2(message.arg2, pendingIntent2, null);
                rh0Var.o.a(mv2Var3);
                rh0Var.s(mv2Var3);
            } else if (i4 == 6) {
                rh0Var.A(5, null);
                s89 s89Var = rh0Var.t;
                if (s89Var != null) {
                    ((g65) s89Var.b).onConnectionSuspended(message.arg2);
                }
                rh0Var.t(message.arg2);
                rh0Var.y(5, 1, null);
            } else if (i4 == 2 && !rh0Var.q()) {
                hkd hkdVar2 = (hkd) message.obj;
                if (hkdVar2 != null) {
                    hkdVar2.c();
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
                hkd hkdVar3 = (hkd) message.obj;
                synchronized (hkdVar3) {
                    bool = hkdVar3.a;
                    if (hkdVar3.b) {
                        String obj2 = hkdVar3.toString();
                        StringBuilder sb2 = new StringBuilder(obj2.length() + 47);
                        sb2.append("Callback proxy ");
                        sb2.append(obj2);
                        sb2.append(" being reused. This is not safe.");
                        Log.w("GmsClient", sb2.toString());
                    }
                }
                if (bool != null) {
                    rh0 rh0Var2 = hkdVar3.f;
                    int i6 = hkdVar3.d;
                    if (i6 == 0) {
                        if (!hkdVar3.a()) {
                            rh0Var2.A(1, null);
                            hkdVar3.b(new mv2(8, null, null));
                        }
                    } else {
                        rh0Var2.A(1, null);
                        Bundle bundle = hkdVar3.e;
                        if (bundle != null) {
                            pendingIntent = (PendingIntent) bundle.getParcelable("pendingIntent");
                        } else {
                            pendingIntent = null;
                        }
                        hkdVar3.b(new mv2(i6, pendingIntent, null));
                    }
                }
                synchronized (hkdVar3) {
                    hkdVar3.b = true;
                }
                hkdVar3.c();
            }
        } else {
            hkd hkdVar4 = (hkd) message.obj;
            if (hkdVar4 != null) {
                hkdVar4.c();
            }
        }
    }
}
