package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class t3b implements View.OnClickListener {
    public final byte a = 0;
    public final int b;
    public final boolean c;
    public final rtb d;
    public final long e;
    public final KeyEvent.Callback f;
    public final Object h;
    public final Object n;
    public final Context r;
    public final Object s;

    public t3b(a61 a61Var, int i, TL_stars.StarsSubscription starsSubscription, ky0[] ky0VarArr, long j, Activity activity, rtb rtbVar, boolean z, String str) {
        this.f = a61Var;
        this.b = i;
        this.h = starsSubscription;
        this.n = ky0VarArr;
        this.e = j;
        this.r = activity;
        this.d = rtbVar;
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
                a61 a61Var = (a61) callback;
                TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) obj3;
                ky0[] ky0VarArr = (ky0[]) obj2;
                Activity activity = (Activity) this.r;
                String str2 = (String) obj;
                if (!a61Var.R) {
                    int i2 = this.b;
                    b3b v = b3b.v(i2, false);
                    long j = this.e;
                    uz uzVar = new uz(a61Var, starsSubscription, i2, ky0VarArr, j, (byte) 12);
                    if (v.f.amount < starsSubscription.pricing.amount) {
                        long j2 = starsSubscription.pricing.amount;
                        if (z) {
                            i = 8;
                        } else if (j < 0) {
                            i = 2;
                        } else {
                            i = 7;
                        }
                        new u4b(activity, this.d, j2, i, str2, uzVar, j).show();
                        return;
                    }
                    uzVar.run();
                    return;
                }
                return;
            default:
                v5b v5bVar = (v5b) callback;
                s87 s87Var = (s87) obj3;
                bw1 bw1Var = (bw1) obj2;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                if (!v5bVar.J1) {
                    long value = v5bVar.o1.getValue();
                    if ((v5bVar.H1 != null || (s87Var != null && bw1Var != null)) && v5bVar.N1 == null) {
                        int i3 = this.b;
                        if (yg7.s1(i3).w2()) {
                            i5.b(i3);
                            return;
                        }
                        b3b v2 = b3b.v(i3, false);
                        ge7 ge7Var = new ge7(v5bVar, value, v2, s87Var, bw1Var, (byte) 21);
                        if (v2.e && v2.m().amount < value) {
                            Context context = this.r;
                            rtb rtbVar = this.d;
                            long j3 = this.e;
                            if (z) {
                                new u4b(context, rtbVar, value, 17, uh3.r(i3, j3), ge7Var, j3).show();
                                return;
                            }
                            if (chat == null) {
                                str = "";
                            } else {
                                str = chat.title;
                            }
                            new u4b(context, rtbVar, value, 5, str, ge7Var, j3).show();
                            return;
                        }
                        ge7Var.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public t3b(v5b v5bVar, s87 s87Var, bw1 bw1Var, int i, boolean z, Context context, rtb rtbVar, long j, TLRPC.Chat chat) {
        this.f = v5bVar;
        this.h = s87Var;
        this.n = bw1Var;
        this.b = i;
        this.c = z;
        this.r = context;
        this.d = rtbVar;
        this.e = j;
        this.s = chat;
    }
}
