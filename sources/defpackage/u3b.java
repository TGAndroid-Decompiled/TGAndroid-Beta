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

    public u3b(b61 b61Var, int i, TL_stars.StarsSubscription starsSubscription, ly0[] ly0VarArr, long j, Activity activity, stb stbVar, boolean z, String str) {
        this.f = b61Var;
        this.b = i;
        this.h = starsSubscription;
        this.n = ly0VarArr;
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
                b61 b61Var = (b61) callback;
                TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) obj3;
                ly0[] ly0VarArr = (ly0[]) obj2;
                Activity activity = (Activity) this.r;
                String str2 = (String) obj;
                if (!b61Var.R) {
                    int i2 = this.b;
                    c3b v = c3b.v(i2, false);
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
                        new v4b(activity, this.d, j2, i, str2, vzVar, j).show();
                        return;
                    }
                    vzVar.run();
                    return;
                }
                return;
            default:
                w5b w5bVar = (w5b) callback;
                u87 u87Var = (u87) obj3;
                cw1 cw1Var = (cw1) obj2;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                if (!w5bVar.J1) {
                    long value = w5bVar.o1.getValue();
                    if ((w5bVar.H1 != null || (u87Var != null && cw1Var != null)) && w5bVar.N1 == null) {
                        int i3 = this.b;
                        if (ah7.s1(i3).x2()) {
                            i5.b(i3);
                            return;
                        }
                        c3b v2 = c3b.v(i3, false);
                        ce7 ce7Var = new ce7(w5bVar, value, v2, u87Var, cw1Var, (byte) 21);
                        if (v2.e && v2.m().amount < value) {
                            Context context = this.r;
                            stb stbVar = this.d;
                            long j3 = this.e;
                            if (z) {
                                new v4b(context, stbVar, value, 17, vh3.r(i3, j3), ce7Var, j3).show();
                                return;
                            }
                            if (chat == null) {
                                str = "";
                            } else {
                                str = chat.title;
                            }
                            new v4b(context, stbVar, value, 5, str, ce7Var, j3).show();
                            return;
                        }
                        ce7Var.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public u3b(w5b w5bVar, u87 u87Var, cw1 cw1Var, int i, boolean z, Context context, stb stbVar, long j, TLRPC.Chat chat) {
        this.f = w5bVar;
        this.h = u87Var;
        this.n = cw1Var;
        this.b = i;
        this.c = z;
        this.r = context;
        this.d = stbVar;
        this.e = j;
        this.s = chat;
    }
}
