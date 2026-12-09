package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class k6b implements View.OnClickListener {
    public final byte a = 0;
    public final int b;
    public final boolean c;
    public final iwb d;
    public final long e;
    public final KeyEvent.Callback f;
    public final Object h;
    public final Object n;
    public final Context r;
    public final Object s;

    public k6b(l61 l61Var, int i, TL_stars.StarsSubscription starsSubscription, vy0[] vy0VarArr, long j, Activity activity, iwb iwbVar, boolean z, String str) {
        this.f = l61Var;
        this.b = i;
        this.h = starsSubscription;
        this.n = vy0VarArr;
        this.e = j;
        this.r = activity;
        this.d = iwbVar;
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
                    s5b v = s5b.v(i2, false);
                    long j = this.e;
                    g00 g00Var = new g00(l61Var, starsSubscription, i2, vy0VarArr, j, (byte) 12);
                    if (v.f.amount < starsSubscription.pricing.amount) {
                        long j2 = starsSubscription.pricing.amount;
                        if (z) {
                            i = 8;
                        } else if (j < 0) {
                            i = 2;
                        } else {
                            i = 7;
                        }
                        new m7b(activity, this.d, j2, i, str2, g00Var, j).show();
                        return;
                    }
                    g00Var.run();
                    return;
                }
                return;
            default:
                p8b p8bVar = (p8b) callback;
                pa7 pa7Var = (pa7) obj3;
                kw1 kw1Var = (kw1) obj2;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                if (!p8bVar.J1) {
                    long value = p8bVar.o1.getValue();
                    if ((p8bVar.H1 != null || (pa7Var != null && kw1Var != null)) && p8bVar.N1 == null) {
                        int i3 = this.b;
                        if (xi7.s1(i3).x2()) {
                            i5.b(i3);
                            return;
                        }
                        s5b v2 = s5b.v(i3, false);
                        gg7 gg7Var = new gg7(p8bVar, value, v2, pa7Var, kw1Var, (byte) 21);
                        if (v2.e && v2.m().amount < value) {
                            Context context = this.r;
                            iwb iwbVar = this.d;
                            long j3 = this.e;
                            if (z) {
                                new m7b(context, iwbVar, value, 17, gi3.r(i3, j3), gg7Var, j3).show();
                                return;
                            }
                            if (chat == null) {
                                str = "";
                            } else {
                                str = chat.title;
                            }
                            new m7b(context, iwbVar, value, 5, str, gg7Var, j3).show();
                            return;
                        }
                        gg7Var.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public k6b(p8b p8bVar, pa7 pa7Var, kw1 kw1Var, int i, boolean z, Context context, iwb iwbVar, long j, TLRPC.Chat chat) {
        this.f = p8bVar;
        this.h = pa7Var;
        this.n = kw1Var;
        this.b = i;
        this.c = z;
        this.r = context;
        this.d = iwbVar;
        this.e = j;
        this.s = chat;
    }
}
