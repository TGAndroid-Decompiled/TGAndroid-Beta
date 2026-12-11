package defpackage;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
public final class hpd extends vg9 {
    public final rh0 a;

    public hpd(rh0 rh0Var, Looper looper) {
        super(looper, (byte) 4);
        this.a = rh0Var;
    }

    @Override
    public final void handleMessage(Message message) {
        Boolean bool;
        PendingIntent pendingIntent;
        PendingIntent pendingIntent2;
        cid cidVar;
        rh0 rh0Var = this.a;
        int i = rh0Var.C.get();
        int i2 = message.arg1;
        int i3 = message.what;
        if (i != i2) {
            if ((i3 == 2 || i3 == 1 || i3 == 7) && (cidVar = (cid) message.obj) != null) {
                cidVar.c();
            }
        } else if ((i3 != 1 && i3 != 7 && i3 != 4 && i3 != 5) || rh0Var.r()) {
            int i4 = message.what;
            if (i4 == 4) {
                rh0Var.z = new av2(message.arg2, null, null);
                if (!rh0Var.A) {
                    TextUtils.isEmpty(rh0Var.l());
                }
                av2 av2Var = rh0Var.z;
                if (av2Var == null) {
                    av2Var = new av2(8, null, null);
                }
                rh0Var.o.a(av2Var);
                rh0Var.s(av2Var);
            } else if (i4 == 5) {
                av2 av2Var2 = rh0Var.z;
                if (av2Var2 == null) {
                    av2Var2 = new av2(8, null, null);
                }
                rh0Var.o.a(av2Var2);
                rh0Var.s(av2Var2);
            } else if (i4 == 3) {
                Object obj = message.obj;
                if (obj instanceof PendingIntent) {
                    pendingIntent2 = (PendingIntent) obj;
                } else {
                    pendingIntent2 = null;
                }
                av2 av2Var3 = new av2(message.arg2, pendingIntent2, null);
                rh0Var.o.a(av2Var3);
                rh0Var.s(av2Var3);
            } else if (i4 == 6) {
                rh0Var.A(5, null);
                r6d r6dVar = rh0Var.t;
                if (r6dVar != null) {
                    ((n55) r6dVar.b).onConnectionSuspended(message.arg2);
                }
                rh0Var.t(message.arg2);
                rh0Var.y(5, 1, null);
            } else if (i4 == 2 && !rh0Var.q()) {
                cid cidVar2 = (cid) message.obj;
                if (cidVar2 != null) {
                    cidVar2.c();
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
                cid cidVar3 = (cid) message.obj;
                synchronized (cidVar3) {
                    bool = cidVar3.a;
                    if (cidVar3.b) {
                        String obj2 = cidVar3.toString();
                        StringBuilder sb2 = new StringBuilder(obj2.length() + 47);
                        sb2.append("Callback proxy ");
                        sb2.append(obj2);
                        sb2.append(" being reused. This is not safe.");
                        Log.w("GmsClient", sb2.toString());
                    }
                }
                if (bool != null) {
                    rh0 rh0Var2 = cidVar3.f;
                    int i6 = cidVar3.d;
                    if (i6 == 0) {
                        if (!cidVar3.a()) {
                            rh0Var2.A(1, null);
                            cidVar3.b(new av2(8, null, null));
                        }
                    } else {
                        rh0Var2.A(1, null);
                        Bundle bundle = cidVar3.e;
                        if (bundle != null) {
                            pendingIntent = (PendingIntent) bundle.getParcelable("pendingIntent");
                        } else {
                            pendingIntent = null;
                        }
                        cidVar3.b(new av2(i6, pendingIntent, null));
                    }
                }
                synchronized (cidVar3) {
                    cidVar3.b = true;
                }
                cidVar3.c();
            }
        } else {
            cid cidVar4 = (cid) message.obj;
            if (cidVar4 != null) {
                cidVar4.c();
            }
        }
    }
}
