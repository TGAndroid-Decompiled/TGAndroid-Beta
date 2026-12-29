package defpackage;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
public final class rhg extends yi9 {
    public final hi0 a;

    public rhg(hi0 hi0Var, Looper looper) {
        super(looper, (byte) 4);
        this.a = hi0Var;
    }

    @Override
    public final void handleMessage(Message message) {
        Boolean bool;
        PendingIntent pendingIntent;
        PendingIntent pendingIntent2;
        tag tagVar;
        hi0 hi0Var = this.a;
        int i = hi0Var.C.get();
        int i2 = message.arg1;
        int i3 = message.what;
        if (i != i2) {
            if ((i3 == 2 || i3 == 1 || i3 == 7) && (tagVar = (tag) message.obj) != null) {
                tagVar.c();
            }
        } else if ((i3 != 1 && i3 != 7 && i3 != 4 && i3 != 5) || hi0Var.r()) {
            int i4 = message.what;
            if (i4 == 4) {
                hi0Var.z = new wu2(message.arg2, null, null);
                if (!hi0Var.A) {
                    TextUtils.isEmpty(hi0Var.l());
                }
                wu2 wu2Var = hi0Var.z;
                if (wu2Var == null) {
                    wu2Var = new wu2(8, null, null);
                }
                hi0Var.o.a(wu2Var);
                hi0Var.s(wu2Var);
            } else if (i4 == 5) {
                wu2 wu2Var2 = hi0Var.z;
                if (wu2Var2 == null) {
                    wu2Var2 = new wu2(8, null, null);
                }
                hi0Var.o.a(wu2Var2);
                hi0Var.s(wu2Var2);
            } else if (i4 == 3) {
                Object obj = message.obj;
                if (obj instanceof PendingIntent) {
                    pendingIntent2 = (PendingIntent) obj;
                } else {
                    pendingIntent2 = null;
                }
                wu2 wu2Var3 = new wu2(message.arg2, pendingIntent2, null);
                hi0Var.o.a(wu2Var3);
                hi0Var.s(wu2Var3);
            } else if (i4 == 6) {
                hi0Var.A(5, null);
                ovf ovfVar = hi0Var.t;
                if (ovfVar != null) {
                    ((x75) ovfVar.b).onConnectionSuspended(message.arg2);
                }
                hi0Var.t(message.arg2);
                hi0Var.y(5, 1, null);
            } else if (i4 == 2 && !hi0Var.q()) {
                tag tagVar2 = (tag) message.obj;
                if (tagVar2 != null) {
                    tagVar2.c();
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
                tag tagVar3 = (tag) message.obj;
                synchronized (tagVar3) {
                    bool = tagVar3.a;
                    if (tagVar3.b) {
                        String obj2 = tagVar3.toString();
                        StringBuilder sb2 = new StringBuilder(obj2.length() + 47);
                        sb2.append("Callback proxy ");
                        sb2.append(obj2);
                        sb2.append(" being reused. This is not safe.");
                        Log.w("GmsClient", sb2.toString());
                    }
                }
                if (bool != null) {
                    hi0 hi0Var2 = tagVar3.f;
                    int i6 = tagVar3.d;
                    if (i6 == 0) {
                        if (!tagVar3.a()) {
                            hi0Var2.A(1, null);
                            tagVar3.b(new wu2(8, null, null));
                        }
                    } else {
                        hi0Var2.A(1, null);
                        Bundle bundle = tagVar3.e;
                        if (bundle != null) {
                            pendingIntent = (PendingIntent) bundle.getParcelable("pendingIntent");
                        } else {
                            pendingIntent = null;
                        }
                        tagVar3.b(new wu2(i6, pendingIntent, null));
                    }
                }
                synchronized (tagVar3) {
                    tagVar3.b = true;
                }
                tagVar3.c();
            }
        } else {
            tag tagVar4 = (tag) message.obj;
            if (tagVar4 != null) {
                tagVar4.c();
            }
        }
    }
}
