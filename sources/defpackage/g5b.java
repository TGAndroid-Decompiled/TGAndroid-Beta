package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class g5b implements View.OnClickListener {
    public final byte a = 0;
    public final int b;
    public final boolean c;
    public final hvb d;
    public final long e;
    public final KeyEvent.Callback f;
    public final Object h;
    public final Object n;
    public final Context r;
    public final Object s;

    public g5b(b61 b61Var, int i, TL_stars.StarsSubscription starsSubscription, ly0[] ly0VarArr, long j, Activity activity, hvb hvbVar, boolean z, String str) {
        this.f = b61Var;
        this.b = i;
        this.h = starsSubscription;
        this.n = ly0VarArr;
        this.e = j;
        this.r = activity;
        this.d = hvbVar;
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
                b61 b61Var = (b61) callback;
                TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) obj3;
                ly0[] ly0VarArr = (ly0[]) obj2;
                Activity activity = (Activity) this.r;
                String str2 = (String) obj;
                if (!b61Var.R) {
                    int i2 = this.b;
                    o4b v = o4b.v(i2, false);
                    long j = this.e;
                    vz vzVar = new vz(b61Var, starsSubscription, i2, ly0VarArr, j, (byte) 12);
                    if (v.f.amount < starsSubscription.pricing.amount) {
                        long j2 = starsSubscription.pricing.amount;
                        if (z) {
                            i = 8;
                        } else if (j < 0) {
                            i = 2;
                        } else {
                            i = 7;
                        }
                        new h6b(activity, this.d, j2, i, str2, vzVar, j).show();
                        return;
                    }
                    vzVar.run();
                    return;
                }
                return;
            default:
                k7b k7bVar = (k7b) callback;
                e97 e97Var = (e97) obj3;
                bw1 bw1Var = (bw1) obj2;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                if (!k7bVar.J1) {
                    long value = k7bVar.o1.getValue();
                    if ((k7bVar.H1 != null || (e97Var != null && bw1Var != null)) && k7bVar.N1 == null) {
                        int i3 = this.b;
                        if (kh7.s1(i3).x2()) {
                            i5.b(i3);
                            return;
                        }
                        o4b v2 = o4b.v(i3, false);
                        me7 me7Var = new me7(k7bVar, value, v2, e97Var, bw1Var, (byte) 21);
                        if (v2.e && v2.m().amount < value) {
                            Context context = this.r;
                            hvb hvbVar = this.d;
                            long j3 = this.e;
                            if (z) {
                                new h6b(context, hvbVar, value, 17, uh3.r(i3, j3), me7Var, j3).show();
                                return;
                            }
                            if (chat == null) {
                                str = "";
                            } else {
                                str = chat.title;
                            }
                            new h6b(context, hvbVar, value, 5, str, me7Var, j3).show();
                            return;
                        }
                        me7Var.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public g5b(k7b k7bVar, e97 e97Var, bw1 bw1Var, int i, boolean z, Context context, hvb hvbVar, long j, TLRPC.Chat chat) {
        this.f = k7bVar;
        this.h = e97Var;
        this.n = bw1Var;
        this.b = i;
        this.c = z;
        this.r = context;
        this.d = hvbVar;
        this.e = j;
        this.s = chat;
    }
}
