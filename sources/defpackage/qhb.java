package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class qhb implements View.OnClickListener {
    public final byte a = 0;
    public final int b;
    public final boolean c;
    public final h8c d;
    public final long e;
    public final KeyEvent.Callback f;
    public final Object h;
    public final Object n;
    public final Context r;
    public final Object s;

    public qhb(f81 f81Var, int i, TL_stars.StarsSubscription starsSubscription, i01[] i01VarArr, long j, Activity activity, h8c h8cVar, boolean z, String str) {
        this.f = f81Var;
        this.b = i;
        this.h = starsSubscription;
        this.n = i01VarArr;
        this.e = j;
        this.r = activity;
        this.d = h8cVar;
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
                f81 f81Var = (f81) callback;
                TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) obj3;
                i01[] i01VarArr = (i01[]) obj2;
                Activity activity = (Activity) this.r;
                String str2 = (String) obj;
                if (!f81Var.U) {
                    int i2 = this.b;
                    ygb v = ygb.v(i2, false);
                    long j = this.e;
                    m10 m10Var = new m10(f81Var, starsSubscription, i2, i01VarArr, j, (byte) 11);
                    if (v.f.amount < starsSubscription.pricing.amount) {
                        long j2 = starsSubscription.pricing.amount;
                        if (z) {
                            i = 8;
                        } else if (j < 0) {
                            i = 2;
                        } else {
                            i = 7;
                        }
                        new sib(activity, this.d, j2, i, str2, m10Var, j).show();
                        return;
                    }
                    m10Var.run();
                    return;
                }
                return;
            default:
                ujb ujbVar = (ujb) callback;
                fi7 fi7Var = (fi7) obj3;
                yx1 yx1Var = (yx1) obj2;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                if (!ujbVar.M1) {
                    long value = ujbVar.r1.getValue();
                    if ((ujbVar.K1 != null || (fi7Var != null && yx1Var != null)) && ujbVar.Q1 == null) {
                        int i3 = this.b;
                        if (pq7.v1(i3).A2()) {
                            i5.b(i3);
                            return;
                        }
                        ygb v2 = ygb.v(i3, false);
                        sn7 sn7Var = new sn7(ujbVar, value, v2, fi7Var, yx1Var, (byte) 21);
                        if (v2.e && v2.m().amount < value) {
                            Context context = this.r;
                            h8c h8cVar = this.d;
                            long j3 = this.e;
                            if (z) {
                                new sib(context, h8cVar, value, 17, km3.r(i3, j3), sn7Var, j3).show();
                                return;
                            }
                            if (chat == null) {
                                str = "";
                            } else {
                                str = chat.title;
                            }
                            new sib(context, h8cVar, value, 5, str, sn7Var, j3).show();
                            return;
                        }
                        sn7Var.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public qhb(ujb ujbVar, fi7 fi7Var, yx1 yx1Var, int i, boolean z, Context context, h8c h8cVar, long j, TLRPC.Chat chat) {
        this.f = ujbVar;
        this.h = fi7Var;
        this.n = yx1Var;
        this.b = i;
        this.c = z;
        this.r = context;
        this.d = h8cVar;
        this.e = j;
        this.s = chat;
    }
}
