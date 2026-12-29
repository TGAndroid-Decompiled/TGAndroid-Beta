package defpackage;

import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class ida implements sg9 {
    public final lmb a;
    public final wda b;

    public ida(wda wdaVar, lmb lmbVar) {
        this.b = wdaVar;
        this.a = lmbVar;
    }

    @Override
    public final boolean f(int i, View view) {
        final ruc rucVar;
        final mk7 w1;
        final k2d b2;
        boolean z;
        boolean z2;
        String str;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        oac c;
        wda wdaVar = this.b;
        y73 y73Var = wdaVar.s;
        int i2 = wdaVar.w;
        if (view instanceof ld9) {
            final ld9 ld9Var = (ld9) view;
            lmb lmbVar = this.a;
            if (lmbVar.w != null && (rucVar = ((pda) wdaVar.x.c.get(i)).b) != null && (b2 = (w1 = mk7.w1(i2)).b2(Long.valueOf(rucVar.user_id))) != null) {
                if (w1.C0.indexOfKey(b2.id) >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!b2.contact && jx2.r(i2).j0.get(Long.valueOf(b2.id)) == null) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                boolean b = wdaVar.b(rucVar);
                boolean M = w1.S1().M(rucVar);
                boolean D = faf.D(b2);
                if (TextUtils.isEmpty(b2.first_name)) {
                    if (TextUtils.isEmpty(b2.last_name)) {
                        str = "";
                    } else {
                        str = b2.last_name;
                    }
                } else {
                    str = b2.first_name;
                }
                int indexOf = str.indexOf(" ");
                if (indexOf > 2) {
                    str = str.substring(0, indexOf);
                }
                if (!D) {
                    h16 I = h16.I(lmbVar.w, y73Var, view);
                    I.i = (byte) 3;
                    I.j = true;
                    I.Z(new ColorDrawable(yle.u0(yle.b5, y73Var)));
                    I.s = (short) 133;
                    if (b && !M && !z && !D) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    final String str2 = str;
                    I.l(2131232403, fj6.a0(null, null, 2131744078, str), new Runnable(this) {
                        public final ida b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b3 = r7;
                            float f = 0.5f;
                            ruc rucVar2 = rucVar;
                            ld9 ld9Var2 = ld9Var;
                            String str3 = str2;
                            k2d k2dVar = b2;
                            mk7 mk7Var = w1;
                            ida idaVar = this.b;
                            switch (b3) {
                                case 0:
                                    mk7Var.S1().m0(k2dVar.id, true, true);
                                    wda wdaVar2 = idaVar.b;
                                    new v41(wdaVar2, wdaVar2.s).Q(2131624066, 36, fj6.a0(null, null, 2131744079, str3)).j();
                                    if (wdaVar2.b(rucVar2)) {
                                        f = 1.0f;
                                    }
                                    ld9Var2.a(true, f);
                                    return;
                                default:
                                    mk7Var.S1().m0(k2dVar.id, false, true);
                                    wda wdaVar3 = idaVar.b;
                                    new v41(wdaVar3, wdaVar3.s).Q(2131623990, 36, fj6.a0(null, null, 2131743877, str3)).j();
                                    if (wdaVar3.b(rucVar2)) {
                                        f = 1.0f;
                                    }
                                    ld9Var2.a(true, f);
                                    return;
                            }
                        }
                    }, z3);
                    I.H();
                    I.u();
                    if (M && !z && !D) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    I.l(2131232238, fj6.a0(null, null, 2131743878, str2), new Runnable(this) {
                        public final ida b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b3 = r7;
                            float f = 0.5f;
                            ruc rucVar2 = rucVar;
                            ld9 ld9Var2 = ld9Var;
                            String str3 = str2;
                            k2d k2dVar = b2;
                            mk7 mk7Var = w1;
                            ida idaVar = this.b;
                            switch (b3) {
                                case 0:
                                    mk7Var.S1().m0(k2dVar.id, true, true);
                                    wda wdaVar2 = idaVar.b;
                                    new v41(wdaVar2, wdaVar2.s).Q(2131624066, 36, fj6.a0(null, null, 2131744079, str3)).j();
                                    if (wdaVar2.b(rucVar2)) {
                                        f = 1.0f;
                                    }
                                    ld9Var2.a(true, f);
                                    return;
                                default:
                                    mk7Var.S1().m0(k2dVar.id, false, true);
                                    wda wdaVar3 = idaVar.b;
                                    new v41(wdaVar3, wdaVar3.s).Q(2131623990, 36, fj6.a0(null, null, 2131743877, str3)).j();
                                    if (wdaVar3.b(rucVar2)) {
                                        f = 1.0f;
                                    }
                                    ld9Var2.a(true, f);
                                    return;
                            }
                        }
                    }, z4);
                    I.H();
                    I.u();
                    if (!z2 && !z && !D) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    I.m(2131232430, new Runnable(this) {
                        public final ida b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b3 = r6;
                            float f = 0.5f;
                            ruc rucVar2 = rucVar;
                            ld9 ld9Var2 = ld9Var;
                            k2d k2dVar = b2;
                            mk7 mk7Var = w1;
                            ida idaVar = this.b;
                            switch (b3) {
                                case 0:
                                    mk7Var.u(k2dVar.id);
                                    wda wdaVar2 = idaVar.b;
                                    new v41(wdaVar2, wdaVar2.s).e(true).j();
                                    if (wdaVar2.b(rucVar2)) {
                                        f = 1.0f;
                                    }
                                    ld9Var2.a(true, f);
                                    return;
                                default:
                                    mk7Var.S1().m0(k2dVar.id, false, true);
                                    mk7Var.y5(null, k2dVar.id);
                                    wda wdaVar3 = idaVar.b;
                                    new v41(wdaVar3, wdaVar3.s).e(false).j();
                                    if (wdaVar3.b(rucVar2)) {
                                        f = 1.0f;
                                    }
                                    ld9Var2.a(true, f);
                                    return;
                            }
                        }
                    }, fj6.M0(2131753646, null), z5, true);
                    if (!z2 && z && !D) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    I.l(2131232082, fj6.M0(2131743326, null), new Runnable(this) {
                        public final ida b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b3 = r6;
                            float f = 0.5f;
                            ruc rucVar2 = rucVar;
                            ld9 ld9Var2 = ld9Var;
                            k2d k2dVar = b2;
                            mk7 mk7Var = w1;
                            ida idaVar = this.b;
                            switch (b3) {
                                case 0:
                                    mk7Var.u(k2dVar.id);
                                    wda wdaVar2 = idaVar.b;
                                    new v41(wdaVar2, wdaVar2.s).e(true).j();
                                    if (wdaVar2.b(rucVar2)) {
                                        f = 1.0f;
                                    }
                                    ld9Var2.a(true, f);
                                    return;
                                default:
                                    mk7Var.S1().m0(k2dVar.id, false, true);
                                    mk7Var.y5(null, k2dVar.id);
                                    wda wdaVar3 = idaVar.b;
                                    new v41(wdaVar3, wdaVar3.s).e(false).j();
                                    if (wdaVar3.b(rucVar2)) {
                                        f = 1.0f;
                                    }
                                    ld9Var2.a(true, f);
                                    return;
                            }
                        }
                    }, z6);
                    if (z2 && !D) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    I.m(2131232430, new rm7(this, b2, str2, ld9Var, rucVar, (byte) 22), fj6.M0(2131744103, null), z7, true);
                    TLRPC.Reaction reaction = rucVar.reaction;
                    if ((reaction instanceof TLRPC.TL_reactionCustomEmoji) && (c = cn.g(i2).c(((TLRPC.TL_reactionCustomEmoji) reaction).document_id)) != null) {
                        I.k();
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(c);
                        za7 za7Var = new za7(wdaVar.w, 3, y73Var, wdaVar.getContext(), arrayList);
                        za7Var.setOnClickListener(new l35(this, arrayList, I, (byte) 21));
                        I.q(za7Var);
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (I.A() <= 0 && !z8) {
                        return false;
                    }
                    I.c0();
                    try {
                        wdaVar.performHapticFeedback(0, 1);
                    } catch (Exception unused) {
                    }
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }
}
