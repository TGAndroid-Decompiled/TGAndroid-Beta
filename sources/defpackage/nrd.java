package defpackage;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
public final class nrd extends di9 {
    public final rh0 a;

    public nrd(rh0 rh0Var, Looper looper) {
        super(looper, (byte) 4);
        this.a = rh0Var;
    }

    @Override
    public final void handleMessage(Message message) {
        Boolean bool;
        PendingIntent pendingIntent;
        PendingIntent pendingIntent2;
        jkd jkdVar;
        rh0 rh0Var = this.a;
        int i = rh0Var.C.get();
        int i2 = message.arg1;
        int i3 = message.what;
        if (i != i2) {
            if ((i3 == 2 || i3 == 1 || i3 == 7) && (jkdVar = (jkd) message.obj) != null) {
                jkdVar.c();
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
                u89 u89Var = rh0Var.t;
                if (u89Var != null) {
                    ((i65) u89Var.b).onConnectionSuspended(message.arg2);
                }
                rh0Var.t(message.arg2);
                rh0Var.y(5, 1, null);
            } else if (i4 == 2 && !rh0Var.q()) {
                jkd jkdVar2 = (jkd) message.obj;
                if (jkdVar2 != null) {
                    jkdVar2.c();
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
                jkd jkdVar3 = (jkd) message.obj;
                synchronized (jkdVar3) {
                    bool = jkdVar3.a;
                    if (jkdVar3.b) {
                        String obj2 = jkdVar3.toString();
                        StringBuilder sb2 = new StringBuilder(obj2.length() + 47);
                        sb2.append("Callback proxy ");
                        sb2.append(obj2);
                        sb2.append(" being reused. This is not safe.");
                        Log.w("GmsClient", sb2.toString());
                    }
                }
                if (bool != null) {
                    rh0 rh0Var2 = jkdVar3.f;
                    int i6 = jkdVar3.d;
                    if (i6 == 0) {
                        if (!jkdVar3.a()) {
                            rh0Var2.A(1, null);
                            jkdVar3.b(new mv2(8, null, null));
                        }
                    } else {
                        rh0Var2.A(1, null);
                        Bundle bundle = jkdVar3.e;
                        if (bundle != null) {
                            pendingIntent = (PendingIntent) bundle.getParcelable("pendingIntent");
                        } else {
                            pendingIntent = null;
                        }
                        jkdVar3.b(new mv2(i6, pendingIntent, null));
                    }
                }
                synchronized (jkdVar3) {
                    jkdVar3.b = true;
                }
                jkdVar3.c();
            }
        } else {
            jkd jkdVar4 = (jkd) message.obj;
            if (jkdVar4 != null) {
                jkdVar4.c();
            }
        }
    }
}
