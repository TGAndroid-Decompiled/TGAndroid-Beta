package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class g6b implements View.OnClickListener {
    public final byte a = 1;
    public final int b;
    public final boolean c;
    public final ewb d;
    public final long e;
    public final KeyEvent.Callback f;
    public final Object h;
    public final Object n;
    public final Context r;
    public final Object s;

    public g6b(l61 l61Var, int i, TL_stars.StarsSubscription starsSubscription, vy0[] vy0VarArr, long j, Activity activity, ewb ewbVar, boolean z, String str) {
        this.f = l61Var;
        this.b = i;
        this.h = starsSubscription;
        this.n = vy0VarArr;
        this.e = j;
        this.r = activity;
        this.d = ewbVar;
        this.c = z;
        this.s = str;
    }

    @Override
    public final void onClick(View view) {
        int i;
        String str;
        byte b = this.a;
        Object obj = this.s;
        boolean z = this.c;
        Object obj2 = this.n;
        Object obj3 = this.h;
        KeyEvent.Callback callback = this.f;
        switch (b) {
            case 0:
                l61 l61Var = (l61) callback;
                TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) obj3;
                vy0[] vy0VarArr = (vy0[]) obj2;
                Activity activity = (Activity) this.r;
                String str2 = (String) obj;
                if (!l61Var.R) {
                    int i2 = this.b;
                    o5b v = o5b.v(i2, false);
                    long j = this.e;
                    f00 f00Var = new f00(l61Var, starsSubscription, i2, vy0VarArr, j, (byte) 12);
                    if (v.f.amount < starsSubscription.pricing.amount) {
                        long j2 = starsSubscription.pricing.amount;
                        if (z) {
                            i = 8;
                        } else if (j < 0) {
                            i = 2;
                        } else {
                            i = 7;
                        }
                        new i7b(activity, this.d, j2, i, str2, f00Var, j).show();
                        return;
                    }
                    f00Var.run();
                    return;
                }
                return;
            default:
                k8b k8bVar = (k8b) callback;
                ca7 ca7Var = (ca7) obj3;
                hw1 hw1Var = (hw1) obj2;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                if (!k8bVar.J1) {
                    long value = k8bVar.o1.getValue();
                    if ((k8bVar.H1 != null || (ca7Var != null && hw1Var != null)) && k8bVar.N1 == null) {
                        int i3 = this.b;
                        if (li7.s1(i3).x2()) {
                            i5.b(i3);
                            return;
                        }
                        o5b v2 = o5b.v(i3, false);
                        tf7 tf7Var = new tf7(k8bVar, value, v2, ca7Var, hw1Var, (byte) 21);
                        if (v2.e && v2.m().amount < value) {
                            Context context = this.r;
                            ewb ewbVar = this.d;
                            long j3 = this.e;
                            if (z) {
                                new i7b(context, ewbVar, value, 17, fi3.r(i3, j3), tf7Var, j3).show();
                                return;
                            }
                            if (chat == null) {
                                str = "";
                            } else {
                                str = chat.title;
                            }
                            new i7b(context, ewbVar, value, 5, str, tf7Var, j3).show();
                            return;
                        }
                        tf7Var.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public g6b(k8b k8bVar, ca7 ca7Var, hw1 hw1Var, int i, boolean z, Context context, ewb ewbVar, long j, TLRPC.Chat chat) {
        this.f = k8bVar;
        this.h = ca7Var;
        this.n = hw1Var;
        this.b = i;
        this.c = z;
        this.r = context;
        this.d = ewbVar;
        this.e = j;
        this.s = chat;
    }
}
