package defpackage;

import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class daa implements jd9 {
    public final ujb a;
    public final raa b;

    public daa(raa raaVar, ujb ujbVar) {
        this.b = raaVar;
        this.a = ujbVar;
    }

    @Override
    public final boolean c(int i, View view) {
        final TL_stories.StoryView storyView;
        final kh7 s1;
        final TLRPC.User X1;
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
        raa raaVar = this.b;
        w73 w73Var = raaVar.s;
        int i2 = raaVar.w;
        if (view instanceof w99) {
            final w99 w99Var = (w99) view;
            ujb ujbVar = this.a;
            if (ujbVar.w != null && (storyView = ((kaa) raaVar.x.c.get(i)).b) != null && (X1 = (s1 = kh7.s1(i2)).X1(Long.valueOf(storyView.user_id))) != null) {
                if (s1.z0.indexOfKey(X1.id) >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!X1.contact && ix2.r(i2).g0.get(Long.valueOf(X1.id)) == null) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                boolean b = raaVar.b(storyView);
                boolean M = s1.O1().M(storyView);
                boolean D = bjc.D(X1);
                if (TextUtils.isEmpty(X1.first_name)) {
                    if (TextUtils.isEmpty(X1.last_name)) {
                        str = "";
                    } else {
                        str = X1.last_name;
                    }
                } else {
                    str = X1.first_name;
                }
                int indexOf = str.indexOf(" ");
                if (indexOf > 2) {
                    str = str.substring(0, indexOf);
                }
                if (!D) {
                    ny5 I = ny5.I(ujbVar.w, w73Var, view);
                    I.i = (byte) 3;
                    I.j = true;
                    I.Z(new ColorDrawable(lvb.v0(lvb.h5, w73Var)));
                    I.s = (short) 133;
                    if (b && !M && !z && !D) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    final String str2 = str;
                    I.l(2131232396, ag6.a0(null, null, 2131744257, str), new Runnable(this) {
                        public final daa b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r7;
                            float f = 0.5f;
                            TL_stories.StoryView storyView2 = storyView;
                            w99 w99Var2 = w99Var;
                            String str3 = str2;
                            TLRPC.User user = X1;
                            kh7 kh7Var = s1;
                            daa daaVar = this.b;
                            switch (b2) {
                                case 0:
                                    kh7Var.O1().m0(user.id, true, true);
                                    raa raaVar2 = daaVar.b;
                                    new c41(raaVar2, raaVar2.s).Q(2131624050, 36, ag6.a0(null, null, 2131744258, str3)).j();
                                    if (raaVar2.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    w99Var2.a(true, f);
                                    return;
                                default:
                                    kh7Var.O1().m0(user.id, false, true);
                                    raa raaVar3 = daaVar.b;
                                    new c41(raaVar3, raaVar3.s).Q(2131623990, 36, ag6.a0(null, null, 2131744056, str3)).j();
                                    if (raaVar3.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    w99Var2.a(true, f);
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
                    I.l(2131232231, ag6.a0(null, null, 2131744057, str2), new Runnable(this) {
                        public final daa b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r7;
                            float f = 0.5f;
                            TL_stories.StoryView storyView2 = storyView;
                            w99 w99Var2 = w99Var;
                            String str3 = str2;
                            TLRPC.User user = X1;
                            kh7 kh7Var = s1;
                            daa daaVar = this.b;
                            switch (b2) {
                                case 0:
                                    kh7Var.O1().m0(user.id, true, true);
                                    raa raaVar2 = daaVar.b;
                                    new c41(raaVar2, raaVar2.s).Q(2131624050, 36, ag6.a0(null, null, 2131744258, str3)).j();
                                    if (raaVar2.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    w99Var2.a(true, f);
                                    return;
                                default:
                                    kh7Var.O1().m0(user.id, false, true);
                                    raa raaVar3 = daaVar.b;
                                    new c41(raaVar3, raaVar3.s).Q(2131623990, 36, ag6.a0(null, null, 2131744056, str3)).j();
                                    if (raaVar3.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    w99Var2.a(true, f);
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
                    I.m(2131232423, new Runnable(this) {
                        public final daa b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r6;
                            float f = 0.5f;
                            TL_stories.StoryView storyView2 = storyView;
                            w99 w99Var2 = w99Var;
                            TLRPC.User user = X1;
                            kh7 kh7Var = s1;
                            daa daaVar = this.b;
                            switch (b2) {
                                case 0:
                                    kh7Var.u(user.id);
                                    raa raaVar2 = daaVar.b;
                                    new c41(raaVar2, raaVar2.s).e(true).j();
                                    if (raaVar2.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    w99Var2.a(true, f);
                                    return;
                                default:
                                    kh7Var.O1().m0(user.id, false, true);
                                    kh7Var.u5(null, user.id);
                                    raa raaVar3 = daaVar.b;
                                    new c41(raaVar3, raaVar3.s).e(false).j();
                                    if (raaVar3.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    w99Var2.a(true, f);
                                    return;
                            }
                        }
                    }, ag6.M0(2131753677, null), z5, true);
                    if (!z2 && z && !D) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    I.l(2131232075, ag6.M0(2131743507, null), new Runnable(this) {
                        public final daa b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r6;
                            float f = 0.5f;
                            TL_stories.StoryView storyView2 = storyView;
                            w99 w99Var2 = w99Var;
                            TLRPC.User user = X1;
                            kh7 kh7Var = s1;
                            daa daaVar = this.b;
                            switch (b2) {
                                case 0:
                                    kh7Var.u(user.id);
                                    raa raaVar2 = daaVar.b;
                                    new c41(raaVar2, raaVar2.s).e(true).j();
                                    if (raaVar2.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    w99Var2.a(true, f);
                                    return;
                                default:
                                    kh7Var.O1().m0(user.id, false, true);
                                    kh7Var.u5(null, user.id);
                                    raa raaVar3 = daaVar.b;
                                    new c41(raaVar3, raaVar3.s).e(false).j();
                                    if (raaVar3.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    w99Var2.a(true, f);
                                    return;
                            }
                        }
                    }, z6);
                    if (z2 && !D) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    I.m(2131232423, new kv7(this, X1, str2, w99Var, storyView, (byte) 20), ag6.M0(2131744282, null), z7, true);
                    TLRPC.Reaction reaction = storyView.reaction;
                    if ((reaction instanceof TLRPC.TL_reactionCustomEmoji) && (c = em.g(i2).c(((TLRPC.TL_reactionCustomEmoji) reaction).document_id)) != null) {
                        I.k();
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(c);
                        z77 z77Var = new z77(raaVar.w, 3, w73Var, raaVar.getContext(), arrayList);
                        z77Var.setOnClickListener(new d05(this, arrayList, I, (byte) 21));
                        I.q(z77Var);
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (I.A() <= 0 && !z8) {
                        return false;
                    }
                    I.c0();
                    try {
                        raaVar.performHapticFeedback(0, 1);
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
