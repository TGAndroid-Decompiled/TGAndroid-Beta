package defpackage;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
public final class gpg extends od9 {
    public final bi0 a;

    public gpg(bi0 bi0Var, Looper looper) {
        super(looper, (byte) 4);
        this.a = bi0Var;
    }

    @Override
    public final void handleMessage(Message message) {
        Boolean bool;
        PendingIntent pendingIntent;
        PendingIntent pendingIntent2;
        iig iigVar;
        bi0 bi0Var = this.a;
        int i = bi0Var.C.get();
        int i2 = message.arg1;
        int i3 = message.what;
        if (i != i2) {
            if ((i3 == 2 || i3 == 1 || i3 == 7) && (iigVar = (iig) message.obj) != null) {
                iigVar.c();
            }
        } else if ((i3 != 1 && i3 != 7 && i3 != 4 && i3 != 5) || bi0Var.r()) {
            int i4 = message.what;
            if (i4 == 4) {
                bi0Var.z = new gt2(message.arg2, null, null);
                if (!bi0Var.A) {
                    TextUtils.isEmpty(bi0Var.l());
                }
                gt2 gt2Var = bi0Var.z;
                if (gt2Var == null) {
                    gt2Var = new gt2(8, null, null);
                }
                bi0Var.o.a(gt2Var);
                bi0Var.s(gt2Var);
            } else if (i4 == 5) {
                gt2 gt2Var2 = bi0Var.z;
                if (gt2Var2 == null) {
                    gt2Var2 = new gt2(8, null, null);
                }
                bi0Var.o.a(gt2Var2);
                bi0Var.s(gt2Var2);
            } else if (i4 == 3) {
                Object obj = message.obj;
                if (obj instanceof PendingIntent) {
                    pendingIntent2 = (PendingIntent) obj;
                } else {
                    pendingIntent2 = null;
                }
                gt2 gt2Var3 = new gt2(message.arg2, pendingIntent2, null);
                bi0Var.o.a(gt2Var3);
                bi0Var.s(gt2Var3);
            } else if (i4 == 6) {
                bi0Var.A(5, null);
                w6b w6bVar = bi0Var.t;
                if (w6bVar != null) {
                    ((c55) w6bVar.b).onConnectionSuspended(message.arg2);
                }
                bi0Var.t(message.arg2);
                bi0Var.y(5, 1, null);
            } else if (i4 == 2 && !bi0Var.q()) {
                iig iigVar2 = (iig) message.obj;
                if (iigVar2 != null) {
                    iigVar2.c();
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
                iig iigVar3 = (iig) message.obj;
                synchronized (iigVar3) {
                    bool = iigVar3.a;
                    if (iigVar3.b) {
                        String obj2 = iigVar3.toString();
                        StringBuilder sb2 = new StringBuilder(obj2.length() + 47);
                        sb2.append("Callback proxy ");
                        sb2.append(obj2);
                        sb2.append(" being reused. This is not safe.");
                        Log.w("GmsClient", sb2.toString());
                    }
                }
                if (bool != null) {
                    bi0 bi0Var2 = iigVar3.f;
                    int i6 = iigVar3.d;
                    if (i6 == 0) {
                        if (!iigVar3.a()) {
                            bi0Var2.A(1, null);
                            iigVar3.b(new gt2(8, null, null));
                        }
                    } else {
                        bi0Var2.A(1, null);
                        Bundle bundle = iigVar3.e;
                        if (bundle != null) {
                            pendingIntent = (PendingIntent) bundle.getParcelable("pendingIntent");
                        } else {
                            pendingIntent = null;
                        }
                        iigVar3.b(new gt2(i6, pendingIntent, null));
                    }
                }
                synchronized (iigVar3) {
                    iigVar3.b = true;
                }
                iigVar3.c();
            }
        } else {
            iig iigVar4 = (iig) message.obj;
            if (iigVar4 != null) {
                iigVar4.c();
            }
        }
    }
}
