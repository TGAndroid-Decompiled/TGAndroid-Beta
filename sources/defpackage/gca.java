package defpackage;

import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class gca implements qf9 {
    public final gmb a;
    public final uca b;

    public gca(uca ucaVar, gmb gmbVar) {
        this.b = ucaVar;
        this.a = gmbVar;
    }

    @Override
    public final boolean c(int i, View view) {
        final TL_stories.StoryView storyView;
        final ij7 s1;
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
        uca ucaVar = this.b;
        s83 s83Var = ucaVar.s;
        int i2 = ucaVar.w;
        if (view instanceof cc9) {
            final cc9 cc9Var = (cc9) view;
            gmb gmbVar = this.a;
            if (gmbVar.w != null && (storyView = ((nca) ucaVar.x.c.get(i)).b) != null && (X1 = (s1 = ij7.s1(i2)).X1(Long.valueOf(storyView.user_id))) != null) {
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
                boolean b = ucaVar.b(storyView);
                boolean M = s1.O1().M(storyView);
                boolean D = klc.D(X1);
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
                    q06 I = q06.I(gmbVar.w, s83Var, view);
                    I.i = (byte) 3;
                    I.j = true;
                    I.Z(new ColorDrawable(vxb.u0(vxb.b5, s83Var)));
                    I.s = (short) 133;
                    if (b && !M && !z && !D) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    final String str2 = str;
                    I.l(2131232398, fi6.a0(null, null, 2131744219, str), new Runnable(this) {
                        public final gca b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r7;
                            float f = 0.5f;
                            TL_stories.StoryView storyView2 = storyView;
                            cc9 cc9Var2 = cc9Var;
                            String str3 = str2;
                            TLRPC.User user = X1;
                            ij7 ij7Var = s1;
                            gca gcaVar = this.b;
                            switch (b2) {
                                case 0:
                                    ij7Var.O1().m0(user.id, true, true);
                                    uca ucaVar2 = gcaVar.b;
                                    new m41(ucaVar2, ucaVar2.s).Q(2131624051, 36, fi6.a0(null, null, 2131744220, str3)).j();
                                    if (ucaVar2.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    cc9Var2.a(true, f);
                                    return;
                                default:
                                    ij7Var.O1().m0(user.id, false, true);
                                    uca ucaVar3 = gcaVar.b;
                                    new m41(ucaVar3, ucaVar3.s).Q(2131623990, 36, fi6.a0(null, null, 2131744018, str3)).j();
                                    if (ucaVar3.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    cc9Var2.a(true, f);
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
                    I.l(2131232233, fi6.a0(null, null, 2131744019, str2), new Runnable(this) {
                        public final gca b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r7;
                            float f = 0.5f;
                            TL_stories.StoryView storyView2 = storyView;
                            cc9 cc9Var2 = cc9Var;
                            String str3 = str2;
                            TLRPC.User user = X1;
                            ij7 ij7Var = s1;
                            gca gcaVar = this.b;
                            switch (b2) {
                                case 0:
                                    ij7Var.O1().m0(user.id, true, true);
                                    uca ucaVar2 = gcaVar.b;
                                    new m41(ucaVar2, ucaVar2.s).Q(2131624051, 36, fi6.a0(null, null, 2131744220, str3)).j();
                                    if (ucaVar2.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    cc9Var2.a(true, f);
                                    return;
                                default:
                                    ij7Var.O1().m0(user.id, false, true);
                                    uca ucaVar3 = gcaVar.b;
                                    new m41(ucaVar3, ucaVar3.s).Q(2131623990, 36, fi6.a0(null, null, 2131744018, str3)).j();
                                    if (ucaVar3.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    cc9Var2.a(true, f);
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
                        public final gca b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r6;
                            float f = 0.5f;
                            TL_stories.StoryView storyView2 = storyView;
                            cc9 cc9Var2 = cc9Var;
                            TLRPC.User user = X1;
                            ij7 ij7Var = s1;
                            gca gcaVar = this.b;
                            switch (b2) {
                                case 0:
                                    ij7Var.u(user.id);
                                    uca ucaVar2 = gcaVar.b;
                                    new m41(ucaVar2, ucaVar2.s).e(true).j();
                                    if (ucaVar2.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    cc9Var2.a(true, f);
                                    return;
                                default:
                                    ij7Var.O1().m0(user.id, false, true);
                                    ij7Var.u5(null, user.id);
                                    uca ucaVar3 = gcaVar.b;
                                    new m41(ucaVar3, ucaVar3.s).e(false).j();
                                    if (ucaVar3.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    cc9Var2.a(true, f);
                                    return;
                            }
                        }
                    }, fi6.M0(2131753678, null), z5, true);
                    if (!z2 && z && !D) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    I.l(2131232077, fi6.M0(2131743469, null), new Runnable(this) {
                        public final gca b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r6;
                            float f = 0.5f;
                            TL_stories.StoryView storyView2 = storyView;
                            cc9 cc9Var2 = cc9Var;
                            TLRPC.User user = X1;
                            ij7 ij7Var = s1;
                            gca gcaVar = this.b;
                            switch (b2) {
                                case 0:
                                    ij7Var.u(user.id);
                                    uca ucaVar2 = gcaVar.b;
                                    new m41(ucaVar2, ucaVar2.s).e(true).j();
                                    if (ucaVar2.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    cc9Var2.a(true, f);
                                    return;
                                default:
                                    ij7Var.O1().m0(user.id, false, true);
                                    ij7Var.u5(null, user.id);
                                    uca ucaVar3 = gcaVar.b;
                                    new m41(ucaVar3, ucaVar3.s).e(false).j();
                                    if (ucaVar3.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    cc9Var2.a(true, f);
                                    return;
                            }
                        }
                    }, z6);
                    if (z2 && !D) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    I.m(2131232425, new y88(this, X1, str2, cc9Var, storyView, (byte) 20), fi6.M0(2131744244, null), z7, true);
                    TLRPC.Reaction reaction = storyView.reaction;
                    if ((reaction instanceof TLRPC.TL_reactionCustomEmoji) && (c = qm.g(i2).c(((TLRPC.TL_reactionCustomEmoji) reaction).document_id)) != null) {
                        I.k();
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(c);
                        s97 s97Var = new s97(ucaVar.w, 3, s83Var, ucaVar.getContext(), arrayList);
                        s97Var.setOnClickListener(new rx4(this, arrayList, I, (byte) 22));
                        I.q(s97Var);
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (I.A() <= 0 && !z8) {
                        return false;
                    }
                    I.c0();
                    try {
                        ucaVar.performHapticFeedback(0, 1);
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
