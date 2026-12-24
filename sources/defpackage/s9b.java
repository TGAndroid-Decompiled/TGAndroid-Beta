package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class s9b implements View.OnClickListener {
    public final byte a = 0;
    public final int b;
    public final boolean c;
    public final k0c d;
    public final long e;
    public final KeyEvent.Callback f;
    public final Object h;
    public final Object n;
    public final Context r;
    public final Object s;

    public s9b(l61 l61Var, int i, TL_stars.StarsSubscription starsSubscription, ry0[] ry0VarArr, long j, Activity activity, k0c k0cVar, boolean z, String str) {
        this.f = l61Var;
        this.b = i;
        this.h = starsSubscription;
        this.n = ry0VarArr;
        this.e = j;
        this.r = activity;
        this.d = k0cVar;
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
                ry0[] ry0VarArr = (ry0[]) obj2;
                Activity activity = (Activity) this.r;
                String str2 = (String) obj;
                if (!l61Var.R) {
                    int i2 = this.b;
                    a9b v = a9b.v(i2, false);
                    long j = this.e;
                    h00 h00Var = new h00(l61Var, starsSubscription, i2, ry0VarArr, j, (byte) 11);
                    if (v.f.amount < starsSubscription.pricing.amount) {
                        long j2 = starsSubscription.pricing.amount;
                        if (z) {
                            i = 8;
                        } else if (j < 0) {
                            i = 2;
                        } else {
                            i = 7;
                        }
                        new uab(activity, this.d, j2, i, str2, h00Var, j).show();
                        return;
                    }
                    h00Var.run();
                    return;
                }
                return;
            default:
                wbb wbbVar = (wbb) callback;
                fc7 fc7Var = (fc7) obj3;
                zv1 zv1Var = (zv1) obj2;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                if (!wbbVar.J1) {
                    long value = wbbVar.o1.getValue();
                    if ((wbbVar.H1 != null || (fc7Var != null && zv1Var != null)) && wbbVar.N1 == null) {
                        int i3 = this.b;
                        if (pk7.u1(i3).y2()) {
                            i5.b(i3);
                            return;
                        }
                        a9b v2 = a9b.v(i3, false);
                        rh7 rh7Var = new rh7(wbbVar, value, v2, fc7Var, zv1Var, (byte) 21);
                        if (v2.e && v2.m().amount < value) {
                            Context context = this.r;
                            k0c k0cVar = this.d;
                            long j3 = this.e;
                            if (z) {
                                new uab(context, k0cVar, value, 17, qi3.r(i3, j3), rh7Var, j3).show();
                                return;
                            }
                            if (chat == null) {
                                str = "";
                            } else {
                                str = chat.title;
                            }
                            new uab(context, k0cVar, value, 5, str, rh7Var, j3).show();
                            return;
                        }
                        rh7Var.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public s9b(wbb wbbVar, fc7 fc7Var, zv1 zv1Var, int i, boolean z, Context context, k0c k0cVar, long j, TLRPC.Chat chat) {
        this.f = wbbVar;
        this.h = fc7Var;
        this.n = zv1Var;
        this.b = i;
        this.c = z;
        this.r = context;
        this.d = k0cVar;
        this.e = j;
        this.s = chat;
    }
}
