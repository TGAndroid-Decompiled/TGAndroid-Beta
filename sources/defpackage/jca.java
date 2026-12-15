package defpackage;

import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class jca implements tf9 {
    public final nmb a;
    public final xca b;

    public jca(xca xcaVar, nmb nmbVar) {
        this.b = xcaVar;
        this.a = nmbVar;
    }

    @Override
    public final boolean c(int i, View view) {
        final TL_stories.StoryView storyView;
        final lj7 s1;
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
        xca xcaVar = this.b;
        s83 s83Var = xcaVar.s;
        int i2 = xcaVar.w;
        if (view instanceof fc9) {
            final fc9 fc9Var = (fc9) view;
            nmb nmbVar = this.a;
            if (nmbVar.w != null && (storyView = ((qca) xcaVar.x.c.get(i)).b) != null && (X1 = (s1 = lj7.s1(i2)).X1(Long.valueOf(storyView.user_id))) != null) {
                if (s1.z0.indexOfKey(X1.id) >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!X1.contact && by2.r(i2).g0.get(Long.valueOf(X1.id)) == null) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                boolean b = xcaVar.b(storyView);
                boolean M = s1.O1().M(storyView);
                boolean D = rlc.D(X1);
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
                    s06 I = s06.I(nmbVar.w, s83Var, view);
                    I.i = (byte) 3;
                    I.j = true;
                    I.Z(new ColorDrawable(cyb.u0(cyb.b5, s83Var)));
                    I.s = (short) 133;
                    if (b && !M && !z && !D) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    final String str2 = str;
                    I.l(2131232398, hi6.a0(null, null, 2131744219, str), new Runnable(this) {
                        public final jca b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r7;
                            float f = 0.5f;
                            TL_stories.StoryView storyView2 = storyView;
                            fc9 fc9Var2 = fc9Var;
                            String str3 = str2;
                            TLRPC.User user = X1;
                            lj7 lj7Var = s1;
                            jca jcaVar = this.b;
                            switch (b2) {
                                case 0:
                                    lj7Var.O1().m0(user.id, true, true);
                                    xca xcaVar2 = jcaVar.b;
                                    new m41(xcaVar2, xcaVar2.s).Q(2131624051, 36, hi6.a0(null, null, 2131744220, str3)).j();
                                    if (xcaVar2.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    fc9Var2.a(true, f);
                                    return;
                                default:
                                    lj7Var.O1().m0(user.id, false, true);
                                    xca xcaVar3 = jcaVar.b;
                                    new m41(xcaVar3, xcaVar3.s).Q(2131623990, 36, hi6.a0(null, null, 2131744018, str3)).j();
                                    if (xcaVar3.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    fc9Var2.a(true, f);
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
                    I.l(2131232233, hi6.a0(null, null, 2131744019, str2), new Runnable(this) {
                        public final jca b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r7;
                            float f = 0.5f;
                            TL_stories.StoryView storyView2 = storyView;
                            fc9 fc9Var2 = fc9Var;
                            String str3 = str2;
                            TLRPC.User user = X1;
                            lj7 lj7Var = s1;
                            jca jcaVar = this.b;
                            switch (b2) {
                                case 0:
                                    lj7Var.O1().m0(user.id, true, true);
                                    xca xcaVar2 = jcaVar.b;
                                    new m41(xcaVar2, xcaVar2.s).Q(2131624051, 36, hi6.a0(null, null, 2131744220, str3)).j();
                                    if (xcaVar2.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    fc9Var2.a(true, f);
                                    return;
                                default:
                                    lj7Var.O1().m0(user.id, false, true);
                                    xca xcaVar3 = jcaVar.b;
                                    new m41(xcaVar3, xcaVar3.s).Q(2131623990, 36, hi6.a0(null, null, 2131744018, str3)).j();
                                    if (xcaVar3.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    fc9Var2.a(true, f);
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
                    I.m(2131232425, new Runnable(this) {
                        public final jca b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r6;
                            float f = 0.5f;
                            TL_stories.StoryView storyView2 = storyView;
                            fc9 fc9Var2 = fc9Var;
                            TLRPC.User user = X1;
                            lj7 lj7Var = s1;
                            jca jcaVar = this.b;
                            switch (b2) {
                                case 0:
                                    lj7Var.u(user.id);
                                    xca xcaVar2 = jcaVar.b;
                                    new m41(xcaVar2, xcaVar2.s).e(true).j();
                                    if (xcaVar2.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    fc9Var2.a(true, f);
                                    return;
                                default:
                                    lj7Var.O1().m0(user.id, false, true);
                                    lj7Var.u5(null, user.id);
                                    xca xcaVar3 = jcaVar.b;
                                    new m41(xcaVar3, xcaVar3.s).e(false).j();
                                    if (xcaVar3.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    fc9Var2.a(true, f);
                                    return;
                            }
                        }
                    }, hi6.M0(2131753678, null), z5, true);
                    if (!z2 && z && !D) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    I.l(2131232077, hi6.M0(2131743469, null), new Runnable(this) {
                        public final jca b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r6;
                            float f = 0.5f;
                            TL_stories.StoryView storyView2 = storyView;
                            fc9 fc9Var2 = fc9Var;
                            TLRPC.User user = X1;
                            lj7 lj7Var = s1;
                            jca jcaVar = this.b;
                            switch (b2) {
                                case 0:
                                    lj7Var.u(user.id);
                                    xca xcaVar2 = jcaVar.b;
                                    new m41(xcaVar2, xcaVar2.s).e(true).j();
                                    if (xcaVar2.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    fc9Var2.a(true, f);
                                    return;
                                default:
                                    lj7Var.O1().m0(user.id, false, true);
                                    lj7Var.u5(null, user.id);
                                    xca xcaVar3 = jcaVar.b;
                                    new m41(xcaVar3, xcaVar3.s).e(false).j();
                                    if (xcaVar3.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    fc9Var2.a(true, f);
                                    return;
                            }
                        }
                    }, z6);
                    if (z2 && !D) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    I.m(2131232425, new b98(this, X1, str2, fc9Var, storyView, (byte) 20), hi6.M0(2131744244, null), z7, true);
                    TLRPC.Reaction reaction = storyView.reaction;
                    if ((reaction instanceof TLRPC.TL_reactionCustomEmoji) && (c = qm.g(i2).c(((TLRPC.TL_reactionCustomEmoji) reaction).document_id)) != null) {
                        I.k();
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(c);
                        v97 v97Var = new v97(xcaVar.w, 3, s83Var, xcaVar.getContext(), arrayList);
                        v97Var.setOnClickListener(new tx4(this, arrayList, I, (byte) 22));
                        I.q(v97Var);
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (I.A() <= 0 && !z8) {
                        return false;
                    }
                    I.c0();
                    try {
                        xcaVar.performHapticFeedback(0, 1);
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
