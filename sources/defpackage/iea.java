package defpackage;

import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class iea implements rh9 {
    public final qob a;
    public final wea b;

    public iea(wea weaVar, qob qobVar) {
        this.b = weaVar;
        this.a = qobVar;
    }

    @Override
    public final boolean e(int i, View view) {
        final TL_stories.StoryView storyView;
        final pk7 u1;
        final TLRPC.User Z1;
        boolean z;
        boolean z2;
        String str;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        TLRPC.InputStickerSet c;
        wea weaVar = this.b;
        n83 n83Var = weaVar.s;
        int i2 = weaVar.w;
        if (view instanceof ee9) {
            final ee9 ee9Var = (ee9) view;
            qob qobVar = this.a;
            if (qobVar.w != null && (storyView = ((pea) weaVar.x.c.get(i)).b) != null && (Z1 = (u1 = pk7.u1(i2)).Z1(Long.valueOf(storyView.user_id))) != null) {
                if (u1.z0.indexOfKey(Z1.id) >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!Z1.contact && yx2.r(i2).g0.get(Long.valueOf(Z1.id)) == null) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                boolean b = weaVar.b(storyView);
                boolean M = u1.Q1().M(storyView);
                boolean D = moc.D(Z1);
                if (TextUtils.isEmpty(Z1.first_name)) {
                    if (TextUtils.isEmpty(Z1.last_name)) {
                        str = "";
                    } else {
                        str = Z1.last_name;
                    }
                } else {
                    str = Z1.first_name;
                }
                int indexOf = str.indexOf(" ");
                if (indexOf > 2) {
                    str = str.substring(0, indexOf);
                }
                if (!D) {
                    g16 I = g16.I(qobVar.w, n83Var, view);
                    I.i = (byte) 3;
                    I.j = true;
                    I.Z(new ColorDrawable(p0c.u0(p0c.b5, n83Var)));
                    I.s = (short) 133;
                    if (b && !M && !z && !D) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    final String str2 = str;
                    I.l(2131232402, wi6.a0(null, null, 2131744140, str), new Runnable(this) {
                        public final iea b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r7;
                            float f = 0.5f;
                            TL_stories.StoryView storyView2 = storyView;
                            ee9 ee9Var2 = ee9Var;
                            String str3 = str2;
                            TLRPC.User user = Z1;
                            pk7 pk7Var = u1;
                            iea ieaVar = this.b;
                            switch (b2) {
                                case 0:
                                    pk7Var.Q1().m0(user.id, true, true);
                                    wea weaVar2 = ieaVar.b;
                                    new j41(weaVar2, weaVar2.s).Q(2131624052, 36, wi6.a0(null, null, 2131744141, str3)).j();
                                    if (weaVar2.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    ee9Var2.a(true, f);
                                    return;
                                default:
                                    pk7Var.Q1().m0(user.id, false, true);
                                    wea weaVar3 = ieaVar.b;
                                    new j41(weaVar3, weaVar3.s).Q(2131623990, 36, wi6.a0(null, null, 2131743939, str3)).j();
                                    if (weaVar3.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    ee9Var2.a(true, f);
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
                    I.l(2131232237, wi6.a0(null, null, 2131743940, str2), new Runnable(this) {
                        public final iea b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r7;
                            float f = 0.5f;
                            TL_stories.StoryView storyView2 = storyView;
                            ee9 ee9Var2 = ee9Var;
                            String str3 = str2;
                            TLRPC.User user = Z1;
                            pk7 pk7Var = u1;
                            iea ieaVar = this.b;
                            switch (b2) {
                                case 0:
                                    pk7Var.Q1().m0(user.id, true, true);
                                    wea weaVar2 = ieaVar.b;
                                    new j41(weaVar2, weaVar2.s).Q(2131624052, 36, wi6.a0(null, null, 2131744141, str3)).j();
                                    if (weaVar2.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    ee9Var2.a(true, f);
                                    return;
                                default:
                                    pk7Var.Q1().m0(user.id, false, true);
                                    wea weaVar3 = ieaVar.b;
                                    new j41(weaVar3, weaVar3.s).Q(2131623990, 36, wi6.a0(null, null, 2131743939, str3)).j();
                                    if (weaVar3.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    ee9Var2.a(true, f);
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
                    I.m(2131232429, new Runnable(this) {
                        public final iea b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r6;
                            float f = 0.5f;
                            TL_stories.StoryView storyView2 = storyView;
                            ee9 ee9Var2 = ee9Var;
                            TLRPC.User user = Z1;
                            pk7 pk7Var = u1;
                            iea ieaVar = this.b;
                            switch (b2) {
                                case 0:
                                    pk7Var.u(user.id);
                                    wea weaVar2 = ieaVar.b;
                                    new j41(weaVar2, weaVar2.s).e(true).j();
                                    if (weaVar2.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    ee9Var2.a(true, f);
                                    return;
                                default:
                                    pk7Var.Q1().m0(user.id, false, true);
                                    pk7Var.w5(null, user.id);
                                    wea weaVar3 = ieaVar.b;
                                    new j41(weaVar3, weaVar3.s).e(false).j();
                                    if (weaVar3.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    ee9Var2.a(true, f);
                                    return;
                            }
                        }
                    }, wi6.M0(2131753678, null), z5, true);
                    if (!z2 && z && !D) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    I.l(2131232081, wi6.M0(2131743388, null), new Runnable(this) {
                        public final iea b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r6;
                            float f = 0.5f;
                            TL_stories.StoryView storyView2 = storyView;
                            ee9 ee9Var2 = ee9Var;
                            TLRPC.User user = Z1;
                            pk7 pk7Var = u1;
                            iea ieaVar = this.b;
                            switch (b2) {
                                case 0:
                                    pk7Var.u(user.id);
                                    wea weaVar2 = ieaVar.b;
                                    new j41(weaVar2, weaVar2.s).e(true).j();
                                    if (weaVar2.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    ee9Var2.a(true, f);
                                    return;
                                default:
                                    pk7Var.Q1().m0(user.id, false, true);
                                    pk7Var.w5(null, user.id);
                                    wea weaVar3 = ieaVar.b;
                                    new j41(weaVar3, weaVar3.s).e(false).j();
                                    if (weaVar3.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    ee9Var2.a(true, f);
                                    return;
                            }
                        }
                    }, z6);
                    if (z2 && !D) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    I.m(2131232429, new ht7(this, Z1, str2, ee9Var, storyView, (byte) 22), wi6.M0(2131744165, null), z7, true);
                    TLRPC.Reaction reaction = storyView.reaction;
                    if ((reaction instanceof TLRPC.TL_reactionCustomEmoji) && (c = qm.g(i2).c(((TLRPC.TL_reactionCustomEmoji) reaction).document_id)) != null) {
                        I.k();
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(c);
                        ab7 ab7Var = new ab7(weaVar.w, 3, n83Var, weaVar.getContext(), arrayList);
                        ab7Var.setOnClickListener(new p25(this, arrayList, I, (byte) 21));
                        I.q(ab7Var);
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (I.A() <= 0 && !z8) {
                        return false;
                    }
                    I.c0();
                    try {
                        weaVar.performHapticFeedback(0, 1);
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
