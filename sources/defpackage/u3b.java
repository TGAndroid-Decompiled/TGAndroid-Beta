package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class u3b implements View.OnClickListener {
    public final byte a = 0;
    public final int b;
    public final boolean c;
    public final stb d;
    public final long e;
    public final KeyEvent.Callback f;
    public final Object h;
    public final Object n;
    public final Context r;
    public final Object s;

    public u3b(a61 a61Var, int i, TL_stars.StarsSubscription starsSubscription, ky0[] ky0VarArr, long j, Activity activity, stb stbVar, boolean z, String str) {
        this.f = a61Var;
        this.b = i;
        this.h = starsSubscription;
        this.n = ky0VarArr;
        this.e = j;
        this.r = activity;
        this.d = stbVar;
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
                    c3b v = c3b.v(i2, false);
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
                        new v4b(activity, this.d, j2, i, str2, uzVar, j).show();
                        return;
                    }
                    uzVar.run();
                    return;
                }
                return;
            default:
                w5b w5bVar = (w5b) callback;
                t87 t87Var = (t87) obj3;
                bw1 bw1Var = (bw1) obj2;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                if (!w5bVar.J1) {
                    long value = w5bVar.o1.getValue();
                    if ((w5bVar.H1 != null || (t87Var != null && bw1Var != null)) && w5bVar.N1 == null) {
                        int i3 = this.b;
                        if (zg7.s1(i3).w2()) {
                            i5.b(i3);
                            return;
                        }
                        c3b v2 = c3b.v(i3, false);
                        he7 he7Var = new he7(w5bVar, value, v2, t87Var, bw1Var, (byte) 21);
                        if (v2.e && v2.m().amount < value) {
                            Context context = this.r;
                            stb stbVar = this.d;
                            long j3 = this.e;
                            if (z) {
                                new v4b(context, stbVar, value, 17, uh3.r(i3, j3), he7Var, j3).show();
                                return;
                            }
                            if (chat == null) {
                                str = "";
                            } else {
                                str = chat.title;
                            }
                            new v4b(context, stbVar, value, 5, str, he7Var, j3).show();
                            return;
                        }
                        he7Var.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public u3b(w5b w5bVar, t87 t87Var, bw1 bw1Var, int i, boolean z, Context context, stb stbVar, long j, TLRPC.Chat chat) {
        this.f = w5bVar;
        this.h = t87Var;
        this.n = bw1Var;
        this.b = i;
        this.c = z;
        this.r = context;
        this.d = stbVar;
        this.e = j;
        this.s = chat;
    }
}
