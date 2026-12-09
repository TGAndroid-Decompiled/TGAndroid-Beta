package defpackage;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
public final class opd extends eh9 {
    public final qh0 a;

    public opd(qh0 qh0Var, Looper looper) {
        super(looper, (byte) 4);
        this.a = qh0Var;
    }

    @Override
    public final void handleMessage(Message message) {
        Boolean bool;
        PendingIntent pendingIntent;
        PendingIntent pendingIntent2;
        kid kidVar;
        qh0 qh0Var = this.a;
        int i = qh0Var.C.get();
        int i2 = message.arg1;
        int i3 = message.what;
        if (i != i2) {
            if ((i3 == 2 || i3 == 1 || i3 == 7) && (kidVar = (kid) message.obj) != null) {
                kidVar.c();
            }
        } else if ((i3 != 1 && i3 != 7 && i3 != 4 && i3 != 5) || qh0Var.r()) {
            int i4 = message.what;
            if (i4 == 4) {
                qh0Var.z = new bv2(message.arg2, null, null);
                if (!qh0Var.A) {
                    TextUtils.isEmpty(qh0Var.l());
                }
                bv2 bv2Var = qh0Var.z;
                if (bv2Var == null) {
                    bv2Var = new bv2(8, null, null);
                }
                qh0Var.o.a(bv2Var);
                qh0Var.s(bv2Var);
            } else if (i4 == 5) {
                bv2 bv2Var2 = qh0Var.z;
                if (bv2Var2 == null) {
                    bv2Var2 = new bv2(8, null, null);
                }
                qh0Var.o.a(bv2Var2);
                qh0Var.s(bv2Var2);
            } else if (i4 == 3) {
                Object obj = message.obj;
                if (obj instanceof PendingIntent) {
                    pendingIntent2 = (PendingIntent) obj;
                } else {
                    pendingIntent2 = null;
                }
                bv2 bv2Var3 = new bv2(message.arg2, pendingIntent2, null);
                qh0Var.o.a(bv2Var3);
                qh0Var.s(bv2Var3);
            } else if (i4 == 6) {
                qh0Var.A(5, null);
                wl8 wl8Var = qh0Var.t;
                if (wl8Var != null) {
                    ((n55) wl8Var.b).onConnectionSuspended(message.arg2);
                }
                qh0Var.t(message.arg2);
                qh0Var.y(5, 1, null);
            } else if (i4 == 2 && !qh0Var.q()) {
                kid kidVar2 = (kid) message.obj;
                if (kidVar2 != null) {
                    kidVar2.c();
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
                kid kidVar3 = (kid) message.obj;
                synchronized (kidVar3) {
                    bool = kidVar3.a;
                    if (kidVar3.b) {
                        String obj2 = kidVar3.toString();
                        StringBuilder sb2 = new StringBuilder(obj2.length() + 47);
                        sb2.append("Callback proxy ");
                        sb2.append(obj2);
                        sb2.append(" being reused. This is not safe.");
                        Log.w("GmsClient", sb2.toString());
                    }
                }
                if (bool != null) {
                    qh0 qh0Var2 = kidVar3.f;
                    int i6 = kidVar3.d;
                    if (i6 == 0) {
                        if (!kidVar3.a()) {
                            qh0Var2.A(1, null);
                            kidVar3.b(new bv2(8, null, null));
                        }
                    } else {
                        qh0Var2.A(1, null);
                        Bundle bundle = kidVar3.e;
                        if (bundle != null) {
                            pendingIntent = (PendingIntent) bundle.getParcelable("pendingIntent");
                        } else {
                            pendingIntent = null;
                        }
                        kidVar3.b(new bv2(i6, pendingIntent, null));
                    }
                }
                synchronized (kidVar3) {
                    kidVar3.b = true;
                }
                kidVar3.c();
            }
        } else {
            kid kidVar4 = (kid) message.obj;
            if (kidVar4 != null) {
                kidVar4.c();
            }
        }
    }
}
