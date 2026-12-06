package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class p5b implements View.OnClickListener {
    public final byte a = 0;
    public final int b;
    public final boolean c;
    public final nvb d;
    public final long e;
    public final KeyEvent.Callback f;
    public final Object h;
    public final Object n;
    public final Context r;
    public final Object s;

    public p5b(g61 g61Var, int i, TL_stars.StarsSubscription starsSubscription, qy0[] qy0VarArr, long j, Activity activity, nvb nvbVar, boolean z, String str) {
        this.f = g61Var;
        this.b = i;
        this.h = starsSubscription;
        this.n = qy0VarArr;
        this.e = j;
        this.r = activity;
        this.d = nvbVar;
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
                g61 g61Var = (g61) callback;
                TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) obj3;
                qy0[] qy0VarArr = (qy0[]) obj2;
                Activity activity = (Activity) this.r;
                String str2 = (String) obj;
                if (!g61Var.R) {
                    int i2 = this.b;
                    x4b v = x4b.v(i2, false);
                    long j = this.e;
                    a00 a00Var = new a00(g61Var, starsSubscription, i2, qy0VarArr, j, (byte) 12);
                    if (v.f.amount < starsSubscription.pricing.amount) {
                        long j2 = starsSubscription.pricing.amount;
                        if (z) {
                            i = 8;
                        } else if (j < 0) {
                            i = 2;
                        } else {
                            i = 7;
                        }
                        new q6b(activity, this.d, j2, i, str2, a00Var, j).show();
                        return;
                    }
                    a00Var.run();
                    return;
                }
                return;
            default:
                t7b t7bVar = (t7b) callback;
                k97 k97Var = (k97) obj3;
                gw1 gw1Var = (gw1) obj2;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                if (!t7bVar.J1) {
                    long value = t7bVar.o1.getValue();
                    if ((t7bVar.H1 != null || (k97Var != null && gw1Var != null)) && t7bVar.N1 == null) {
                        int i3 = this.b;
                        if (qh7.s1(i3).x2()) {
                            i5.b(i3);
                            return;
                        }
                        x4b v2 = x4b.v(i3, false);
                        af7 af7Var = new af7(t7bVar, value, v2, k97Var, gw1Var, (byte) 21);
                        if (v2.e && v2.m().amount < value) {
                            Context context = this.r;
                            nvb nvbVar = this.d;
                            long j3 = this.e;
                            if (z) {
                                new q6b(context, nvbVar, value, 17, ai3.r(i3, j3), af7Var, j3).show();
                                return;
                            }
                            if (chat == null) {
                                str = "";
                            } else {
                                str = chat.title;
                            }
                            new q6b(context, nvbVar, value, 5, str, af7Var, j3).show();
                            return;
                        }
                        af7Var.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public p5b(t7b t7bVar, k97 k97Var, gw1 gw1Var, int i, boolean z, Context context, nvb nvbVar, long j, TLRPC.Chat chat) {
        this.f = t7bVar;
        this.h = k97Var;
        this.n = gw1Var;
        this.b = i;
        this.c = z;
        this.r = context;
        this.d = nvbVar;
        this.e = j;
        this.s = chat;
    }
}
