package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class rgb implements View.OnClickListener {
    public final byte a = 0;
    public final int b;
    public final boolean c;
    public final z6c d;
    public final long e;
    public final KeyEvent.Callback f;
    public final Object h;
    public final Object n;
    public final Context r;
    public final Object s;

    public rgb(d81 d81Var, int i, TL_stars.StarsSubscription starsSubscription, h01[] h01VarArr, long j, Activity activity, z6c z6cVar, boolean z, String str) {
        this.f = d81Var;
        this.b = i;
        this.h = starsSubscription;
        this.n = h01VarArr;
        this.e = j;
        this.r = activity;
        this.d = z6cVar;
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
                d81 d81Var = (d81) callback;
                TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) obj3;
                h01[] h01VarArr = (h01[]) obj2;
                Activity activity = (Activity) this.r;
                String str2 = (String) obj;
                if (!d81Var.U) {
                    int i2 = this.b;
                    zfb v = zfb.v(i2, false);
                    long j = this.e;
                    m10 m10Var = new m10(d81Var, starsSubscription, i2, h01VarArr, j, (byte) 11);
                    if (v.f.amount < starsSubscription.pricing.amount) {
                        long j2 = starsSubscription.pricing.amount;
                        if (z) {
                            i = 8;
                        } else if (j < 0) {
                            i = 2;
                        } else {
                            i = 7;
                        }
                        new thb(activity, this.d, j2, i, str2, m10Var, j).show();
                        return;
                    }
                    m10Var.run();
                    return;
                }
                return;
            default:
                vib vibVar = (vib) callback;
                qh7 qh7Var = (qh7) obj3;
                wx1 wx1Var = (wx1) obj2;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                if (!vibVar.M1) {
                    long value = vibVar.r1.getValue();
                    if ((vibVar.K1 != null || (qh7Var != null && wx1Var != null)) && vibVar.Q1 == null) {
                        int i3 = this.b;
                        if (cq7.w1(i3).B2()) {
                            i5.b(i3);
                            return;
                        }
                        zfb v2 = zfb.v(i3, false);
                        dn7 dn7Var = new dn7(vibVar, value, v2, qh7Var, wx1Var, (byte) 21);
                        if (v2.e && v2.m().amount < value) {
                            Context context = this.r;
                            z6c z6cVar = this.d;
                            long j3 = this.e;
                            if (z) {
                                new thb(context, z6cVar, value, 17, im3.r(i3, j3), dn7Var, j3).show();
                                return;
                            }
                            if (chat == null) {
                                str = "";
                            } else {
                                str = chat.title;
                            }
                            new thb(context, z6cVar, value, 5, str, dn7Var, j3).show();
                            return;
                        }
                        dn7Var.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public rgb(vib vibVar, qh7 qh7Var, wx1 wx1Var, int i, boolean z, Context context, z6c z6cVar, long j, TLRPC.Chat chat) {
        this.f = vibVar;
        this.h = qh7Var;
        this.n = wx1Var;
        this.b = i;
        this.c = z;
        this.r = context;
        this.d = z6cVar;
        this.e = j;
        this.s = chat;
    }
}
