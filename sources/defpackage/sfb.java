package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class sfb implements View.OnClickListener {
    public final byte a = 0;
    public final int b;
    public final boolean c;
    public final f6c d;
    public final long e;
    public final KeyEvent.Callback f;
    public final Object h;
    public final Object n;
    public final Context r;
    public final Object s;

    public sfb(f71 f71Var, int i, TL_stars.StarsSubscription starsSubscription, jz0[] jz0VarArr, long j, Activity activity, f6c f6cVar, boolean z, String str) {
        this.f = f71Var;
        this.b = i;
        this.h = starsSubscription;
        this.n = jz0VarArr;
        this.e = j;
        this.r = activity;
        this.d = f6cVar;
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
                f71 f71Var = (f71) callback;
                TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) obj3;
                jz0[] jz0VarArr = (jz0[]) obj2;
                Activity activity = (Activity) this.r;
                String str2 = (String) obj;
                if (!f71Var.U) {
                    int i2 = this.b;
                    afb v = afb.v(i2, false);
                    long j = this.e;
                    m00 m00Var = new m00(f71Var, starsSubscription, i2, jz0VarArr, j, (byte) 11);
                    if (v.f.amount < starsSubscription.pricing.amount) {
                        long j2 = starsSubscription.pricing.amount;
                        if (z) {
                            i = 8;
                        } else if (j < 0) {
                            i = 2;
                        } else {
                            i = 7;
                        }
                        new ugb(activity, this.d, j2, i, str2, m00Var, j).show();
                        return;
                    }
                    m00Var.run();
                    return;
                }
                return;
            default:
                whb whbVar = (whb) callback;
                ug7 ug7Var = (ug7) obj3;
                zw1 zw1Var = (zw1) obj2;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                if (!whbVar.M1) {
                    long value = whbVar.r1.getValue();
                    if ((whbVar.K1 != null || (ug7Var != null && zw1Var != null)) && whbVar.Q1 == null) {
                        int i3 = this.b;
                        if (ep7.s1(i3).x2()) {
                            i5.b(i3);
                            return;
                        }
                        afb v2 = afb.v(i3, false);
                        lm7 lm7Var = new lm7(whbVar, value, v2, ug7Var, zw1Var, (byte) 21);
                        if (v2.e && v2.m().amount < value) {
                            Context context = this.r;
                            f6c f6cVar = this.d;
                            long j3 = this.e;
                            if (z) {
                                new ugb(context, f6cVar, value, 17, gl3.r(i3, j3), lm7Var, j3).show();
                                return;
                            }
                            if (chat == null) {
                                str = "";
                            } else {
                                str = chat.title;
                            }
                            new ugb(context, f6cVar, value, 5, str, lm7Var, j3).show();
                            return;
                        }
                        lm7Var.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public sfb(whb whbVar, ug7 ug7Var, zw1 zw1Var, int i, boolean z, Context context, f6c f6cVar, long j, TLRPC.Chat chat) {
        this.f = whbVar;
        this.h = ug7Var;
        this.n = zw1Var;
        this.b = i;
        this.c = z;
        this.r = context;
        this.d = f6cVar;
        this.e = j;
        this.s = chat;
    }
}
