package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class v7b implements View.OnClickListener {
    public final byte a = 1;
    public final int b;
    public final boolean c;
    public final yxb d;
    public final long e;
    public final KeyEvent.Callback f;
    public final Object h;
    public final Object n;
    public final Context r;
    public final Object s;

    public v7b(o61 o61Var, int i, TL_stars.StarsSubscription starsSubscription, vy0[] vy0VarArr, long j, Activity activity, yxb yxbVar, boolean z, String str) {
        this.f = o61Var;
        this.b = i;
        this.h = starsSubscription;
        this.n = vy0VarArr;
        this.e = j;
        this.r = activity;
        this.d = yxbVar;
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
                o61 o61Var = (o61) callback;
                TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) obj3;
                vy0[] vy0VarArr = (vy0[]) obj2;
                Activity activity = (Activity) this.r;
                String str2 = (String) obj;
                if (!o61Var.R) {
                    int i2 = this.b;
                    d7b v = d7b.v(i2, false);
                    long j = this.e;
                    g00 g00Var = new g00(o61Var, starsSubscription, i2, vy0VarArr, j, (byte) 11);
                    if (v.f.amount < starsSubscription.pricing.amount) {
                        long j2 = starsSubscription.pricing.amount;
                        if (z) {
                            i = 8;
                        } else if (j < 0) {
                            i = 2;
                        } else {
                            i = 7;
                        }
                        new y8b(activity, this.d, j2, i, str2, g00Var, j).show();
                        return;
                    }
                    g00Var.run();
                    return;
                }
                return;
            default:
                aab aabVar = (aab) callback;
                ab7 ab7Var = (ab7) obj3;
                gw1 gw1Var = (gw1) obj2;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                if (!aabVar.J1) {
                    long value = aabVar.o1.getValue();
                    if ((aabVar.H1 != null || (ab7Var != null && gw1Var != null)) && aabVar.N1 == null) {
                        int i3 = this.b;
                        if (lj7.s1(i3).x2()) {
                            i5.b(i3);
                            return;
                        }
                        d7b v2 = d7b.v(i3, false);
                        tg7 tg7Var = new tg7(aabVar, value, v2, ab7Var, gw1Var, (byte) 21);
                        if (v2.e && v2.m().amount < value) {
                            Context context = this.r;
                            yxb yxbVar = this.d;
                            long j3 = this.e;
                            if (z) {
                                new y8b(context, yxbVar, value, 17, si3.r(i3, j3), tg7Var, j3).show();
                                return;
                            }
                            if (chat == null) {
                                str = "";
                            } else {
                                str = chat.title;
                            }
                            new y8b(context, yxbVar, value, 5, str, tg7Var, j3).show();
                            return;
                        }
                        tg7Var.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public v7b(aab aabVar, ab7 ab7Var, gw1 gw1Var, int i, boolean z, Context context, yxb yxbVar, long j, TLRPC.Chat chat) {
        this.f = aabVar;
        this.h = ab7Var;
        this.n = gw1Var;
        this.b = i;
        this.c = z;
        this.r = context;
        this.d = yxbVar;
        this.e = j;
        this.s = chat;
    }
}
