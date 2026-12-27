package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class khb implements View.OnClickListener {
    public final byte a = 1;
    public final int b;
    public final boolean c;
    public final krd d;
    public final long e;
    public final KeyEvent.Callback f;
    public final Object h;
    public final Object n;
    public final Context r;
    public final Object s;

    public khb(z71 z71Var, int i, TL_stars.StarsSubscription starsSubscription, d01[] d01VarArr, long j, Activity activity, krd krdVar, boolean z, String str) {
        this.f = z71Var;
        this.b = i;
        this.h = starsSubscription;
        this.n = d01VarArr;
        this.e = j;
        this.r = activity;
        this.d = krdVar;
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
                z71 z71Var = (z71) callback;
                TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) obj3;
                d01[] d01VarArr = (d01[]) obj2;
                Activity activity = (Activity) this.r;
                String str2 = (String) obj;
                if (!z71Var.U) {
                    int i2 = this.b;
                    sgb v = sgb.v(i2, false);
                    long j = this.e;
                    k10 k10Var = new k10(z71Var, starsSubscription, i2, d01VarArr, j, (byte) 11);
                    if (v.f.amount < starsSubscription.pricing.amount) {
                        long j2 = starsSubscription.pricing.amount;
                        if (z) {
                            i = 8;
                        } else if (j < 0) {
                            i = 2;
                        } else {
                            i = 7;
                        }
                        new lib(activity, this.d, j2, i, str2, k10Var, j).show();
                        return;
                    }
                    k10Var.run();
                    return;
                }
                return;
            default:
                njb njbVar = (njb) callback;
                vh7 vh7Var = (vh7) obj3;
                rx1 rx1Var = (rx1) obj2;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                if (!njbVar.M1) {
                    long value = njbVar.r1.getValue();
                    if ((njbVar.K1 != null || (vh7Var != null && rx1Var != null)) && njbVar.Q1 == null) {
                        int i3 = this.b;
                        if (kq7.w1(i3).B2()) {
                            i5.b(i3);
                            return;
                        }
                        sgb v2 = sgb.v(i3, false);
                        un7 un7Var = new un7(njbVar, value, v2, vh7Var, rx1Var, (byte) 21);
                        if (v2.e && v2.m().amount < value) {
                            Context context = this.r;
                            krd krdVar = this.d;
                            long j3 = this.e;
                            if (z) {
                                new lib(context, krdVar, value, 17, dm3.r(i3, j3), un7Var, j3).show();
                                return;
                            }
                            if (chat == null) {
                                str = "";
                            } else {
                                str = chat.title;
                            }
                            new lib(context, krdVar, value, 5, str, un7Var, j3).show();
                            return;
                        }
                        un7Var.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public khb(njb njbVar, vh7 vh7Var, rx1 rx1Var, int i, boolean z, Context context, krd krdVar, long j, TLRPC.Chat chat) {
        this.f = njbVar;
        this.h = vh7Var;
        this.n = rx1Var;
        this.b = i;
        this.c = z;
        this.r = context;
        this.d = krdVar;
        this.e = j;
        this.s = chat;
    }
}
