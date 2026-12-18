package defpackage;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
public final class u1e extends yo9 {
    public final di0 a;

    public u1e(di0 di0Var, Looper looper) {
        super(looper, (byte) 4);
        this.a = di0Var;
    }

    @Override
    public final void handleMessage(Message message) {
        Boolean bool;
        PendingIntent pendingIntent;
        PendingIntent pendingIntent2;
        xud xudVar;
        di0 di0Var = this.a;
        int i = di0Var.C.get();
        int i2 = message.arg1;
        int i3 = message.what;
        if (i != i2) {
            if ((i3 == 2 || i3 == 1 || i3 == 7) && (xudVar = (xud) message.obj) != null) {
                xudVar.c();
            }
        } else if ((i3 != 1 && i3 != 7 && i3 != 4 && i3 != 5) || di0Var.r()) {
            int i4 = message.what;
            if (i4 == 4) {
                di0Var.z = new sw2(message.arg2, null, null);
                if (!di0Var.A) {
                    TextUtils.isEmpty(di0Var.l());
                }
                sw2 sw2Var = di0Var.z;
                if (sw2Var == null) {
                    sw2Var = new sw2(8, null, null);
                }
                di0Var.o.a(sw2Var);
                di0Var.s(sw2Var);
            } else if (i4 == 5) {
                sw2 sw2Var2 = di0Var.z;
                if (sw2Var2 == null) {
                    sw2Var2 = new sw2(8, null, null);
                }
                di0Var.o.a(sw2Var2);
                di0Var.s(sw2Var2);
            } else if (i4 == 3) {
                Object obj = message.obj;
                if (obj instanceof PendingIntent) {
                    pendingIntent2 = (PendingIntent) obj;
                } else {
                    pendingIntent2 = null;
                }
                sw2 sw2Var3 = new sw2(message.arg2, pendingIntent2, null);
                di0Var.o.a(sw2Var3);
                di0Var.s(sw2Var3);
            } else if (i4 == 6) {
                di0Var.A(5, null);
                grd grdVar = di0Var.t;
                if (grdVar != null) {
                    ((wa5) grdVar.b).onConnectionSuspended(message.arg2);
                }
                di0Var.t(message.arg2);
                di0Var.y(5, 1, null);
            } else if (i4 == 2 && !di0Var.q()) {
                xud xudVar2 = (xud) message.obj;
                if (xudVar2 != null) {
                    xudVar2.c();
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
                xud xudVar3 = (xud) message.obj;
                synchronized (xudVar3) {
                    bool = xudVar3.a;
                    if (xudVar3.b) {
                        String obj2 = xudVar3.toString();
                        StringBuilder sb2 = new StringBuilder(obj2.length() + 47);
                        sb2.append("Callback proxy ");
                        sb2.append(obj2);
                        sb2.append(" being reused. This is not safe.");
                        Log.w("GmsClient", sb2.toString());
                    }
                }
                if (bool != null) {
                    di0 di0Var2 = xudVar3.f;
                    int i6 = xudVar3.d;
                    if (i6 == 0) {
                        if (!xudVar3.a()) {
                            di0Var2.A(1, null);
                            xudVar3.b(new sw2(8, null, null));
                        }
                    } else {
                        di0Var2.A(1, null);
                        Bundle bundle = xudVar3.e;
                        if (bundle != null) {
                            pendingIntent = (PendingIntent) bundle.getParcelable("pendingIntent");
                        } else {
                            pendingIntent = null;
                        }
                        xudVar3.b(new sw2(i6, pendingIntent, null));
                    }
                }
                synchronized (xudVar3) {
                    xudVar3.b = true;
                }
                xudVar3.c();
            }
        } else {
            xud xudVar4 = (xud) message.obj;
            if (xudVar4 != null) {
                xudVar4.c();
            }
        }
    }
}
