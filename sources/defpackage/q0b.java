package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class q0b implements View.OnClickListener {
    public final byte a = 0;
    public final int b;
    public final boolean c;
    public final kqb d;
    public final long e;
    public final KeyEvent.Callback f;
    public final Object h;
    public final Object n;
    public final Context r;
    public final Object s;

    public q0b(d51 d51Var, int i, TL_stars.StarsSubscription starsSubscription, nx0[] nx0VarArr, long j, Activity activity, kqb kqbVar, boolean z, String str) {
        this.f = d51Var;
        this.b = i;
        this.h = starsSubscription;
        this.n = nx0VarArr;
        this.e = j;
        this.r = activity;
        this.d = kqbVar;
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
                d51 d51Var = (d51) callback;
                TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) obj3;
                nx0[] nx0VarArr = (nx0[]) obj2;
                Activity activity = (Activity) this.r;
                String str2 = (String) obj;
                if (!d51Var.R) {
                    int i2 = this.b;
                    wza v = wza.v(i2, false);
                    long j = this.e;
                    vy vyVar = new vy(d51Var, starsSubscription, i2, nx0VarArr, j, (byte) 12);
                    if (v.f.amount < starsSubscription.pricing.amount) {
                        long j2 = starsSubscription.pricing.amount;
                        if (z) {
                            i = 8;
                        } else if (j < 0) {
                            i = 2;
                        } else {
                            i = 7;
                        }
                        new r1b(activity, this.d, j2, i, str2, vyVar, j).show();
                        return;
                    }
                    vyVar.run();
                    return;
                }
                return;
            default:
                s2b s2bVar = (s2b) callback;
                y57 y57Var = (y57) obj3;
                cv1 cv1Var = (cv1) obj2;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                if (!s2bVar.N1) {
                    long value = s2bVar.s1.getValue();
                    if ((s2bVar.L1 != null || (y57Var != null && cv1Var != null)) && s2bVar.R1 == null) {
                        int i3 = this.b;
                        if (ce7.s1(i3).x2()) {
                            i5.b(i3);
                            return;
                        }
                        wza v2 = wza.v(i3, false);
                        lb7 lb7Var = new lb7(s2bVar, value, v2, y57Var, cv1Var, (byte) 21);
                        if (v2.e && v2.m().amount < value) {
                            Context context = this.r;
                            kqb kqbVar = this.d;
                            long j3 = this.e;
                            if (z) {
                                new r1b(context, kqbVar, value, 17, fg3.r(i3, j3), lb7Var, j3).show();
                                return;
                            }
                            if (chat == null) {
                                str = "";
                            } else {
                                str = chat.title;
                            }
                            new r1b(context, kqbVar, value, 5, str, lb7Var, j3).show();
                            return;
                        }
                        lb7Var.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public q0b(s2b s2bVar, y57 y57Var, cv1 cv1Var, int i, boolean z, Context context, kqb kqbVar, long j, TLRPC.Chat chat) {
        this.f = s2bVar;
        this.h = y57Var;
        this.n = cv1Var;
        this.b = i;
        this.c = z;
        this.r = context;
        this.d = kqbVar;
        this.e = j;
        this.s = chat;
    }
}
