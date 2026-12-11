package defpackage;

import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class cba implements oe9 {
    public final ukb a;
    public final qba b;

    public cba(qba qbaVar, ukb ukbVar) {
        this.b = qbaVar;
        this.a = ukbVar;
    }

    @Override
    public final boolean d(int i, View view) {
        final TL_stories.StoryView storyView;
        final li7 s1;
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
        qba qbaVar = this.b;
        e83 e83Var = qbaVar.s;
        int i2 = qbaVar.w;
        if (view instanceof bb9) {
            final bb9 bb9Var = (bb9) view;
            ukb ukbVar = this.a;
            if (ukbVar.w != null && (storyView = ((jba) qbaVar.x.c.get(i)).b) != null && (X1 = (s1 = li7.s1(i2)).X1(Long.valueOf(storyView.user_id))) != null) {
                if (s1.z0.indexOfKey(X1.id) >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!X1.contact && px2.r(i2).g0.get(Long.valueOf(X1.id)) == null) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                boolean b = qbaVar.b(storyView);
                boolean M = s1.O1().M(storyView);
                boolean D = rjc.D(X1);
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
                    uz5 I = uz5.I(ukbVar.w, e83Var, view);
                    I.i = (byte) 3;
                    I.j = true;
                    I.Z(new ColorDrawable(jwb.w0(jwb.h5, e83Var)));
                    I.s = (short) 133;
                    if (b && !M && !z && !D) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    final String str2 = str;
                    I.l(2131232398, jh6.a0(null, null, 2131744235, str), new Runnable(this) {
                        public final cba b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r7;
                            float f = 0.5f;
                            TL_stories.StoryView storyView2 = storyView;
                            bb9 bb9Var2 = bb9Var;
                            String str3 = str2;
                            TLRPC.User user = X1;
                            li7 li7Var = s1;
                            cba cbaVar = this.b;
                            switch (b2) {
                                case 0:
                                    li7Var.O1().m0(user.id, true, true);
                                    qba qbaVar2 = cbaVar.b;
                                    new m41(qbaVar2, qbaVar2.s).Q(2131624051, 36, jh6.a0(null, null, 2131744236, str3)).j();
                                    if (qbaVar2.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    bb9Var2.a(true, f);
                                    return;
                                default:
                                    li7Var.O1().m0(user.id, false, true);
                                    qba qbaVar3 = cbaVar.b;
                                    new m41(qbaVar3, qbaVar3.s).Q(2131623990, 36, jh6.a0(null, null, 2131744034, str3)).j();
                                    if (qbaVar3.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    bb9Var2.a(true, f);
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
                    I.l(2131232233, jh6.a0(null, null, 2131744035, str2), new Runnable(this) {
                        public final cba b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r7;
                            float f = 0.5f;
                            TL_stories.StoryView storyView2 = storyView;
                            bb9 bb9Var2 = bb9Var;
                            String str3 = str2;
                            TLRPC.User user = X1;
                            li7 li7Var = s1;
                            cba cbaVar = this.b;
                            switch (b2) {
                                case 0:
                                    li7Var.O1().m0(user.id, true, true);
                                    qba qbaVar2 = cbaVar.b;
                                    new m41(qbaVar2, qbaVar2.s).Q(2131624051, 36, jh6.a0(null, null, 2131744236, str3)).j();
                                    if (qbaVar2.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    bb9Var2.a(true, f);
                                    return;
                                default:
                                    li7Var.O1().m0(user.id, false, true);
                                    qba qbaVar3 = cbaVar.b;
                                    new m41(qbaVar3, qbaVar3.s).Q(2131623990, 36, jh6.a0(null, null, 2131744034, str3)).j();
                                    if (qbaVar3.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    bb9Var2.a(true, f);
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
                        public final cba b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r6;
                            float f = 0.5f;
                            TL_stories.StoryView storyView2 = storyView;
                            bb9 bb9Var2 = bb9Var;
                            TLRPC.User user = X1;
                            li7 li7Var = s1;
                            cba cbaVar = this.b;
                            switch (b2) {
                                case 0:
                                    li7Var.u(user.id);
                                    qba qbaVar2 = cbaVar.b;
                                    new m41(qbaVar2, qbaVar2.s).e(true).j();
                                    if (qbaVar2.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    bb9Var2.a(true, f);
                                    return;
                                default:
                                    li7Var.O1().m0(user.id, false, true);
                                    li7Var.u5(null, user.id);
                                    qba qbaVar3 = cbaVar.b;
                                    new m41(qbaVar3, qbaVar3.s).e(false).j();
                                    if (qbaVar3.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    bb9Var2.a(true, f);
                                    return;
                            }
                        }
                    }, jh6.M0(2131753678, null), z5, true);
                    if (!z2 && z && !D) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    I.l(2131232077, jh6.M0(2131743485, null), new Runnable(this) {
                        public final cba b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r6;
                            float f = 0.5f;
                            TL_stories.StoryView storyView2 = storyView;
                            bb9 bb9Var2 = bb9Var;
                            TLRPC.User user = X1;
                            li7 li7Var = s1;
                            cba cbaVar = this.b;
                            switch (b2) {
                                case 0:
                                    li7Var.u(user.id);
                                    qba qbaVar2 = cbaVar.b;
                                    new m41(qbaVar2, qbaVar2.s).e(true).j();
                                    if (qbaVar2.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    bb9Var2.a(true, f);
                                    return;
                                default:
                                    li7Var.O1().m0(user.id, false, true);
                                    li7Var.u5(null, user.id);
                                    qba qbaVar3 = cbaVar.b;
                                    new m41(qbaVar3, qbaVar3.s).e(false).j();
                                    if (qbaVar3.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    bb9Var2.a(true, f);
                                    return;
                            }
                        }
                    }, z6);
                    if (z2 && !D) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    I.m(2131232425, new w78(this, X1, str2, bb9Var, storyView, (byte) 20), jh6.M0(2131744260, null), z7, true);
                    TLRPC.Reaction reaction = storyView.reaction;
                    if ((reaction instanceof TLRPC.TL_reactionCustomEmoji) && (c = pm.g(i2).c(((TLRPC.TL_reactionCustomEmoji) reaction).document_id)) != null) {
                        I.k();
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(c);
                        x87 x87Var = new x87(qbaVar.w, 3, e83Var, qbaVar.getContext(), arrayList);
                        x87Var.setOnClickListener(new n15(this, arrayList, I, (byte) 21));
                        I.q(x87Var);
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (I.A() <= 0 && !z8) {
                        return false;
                    }
                    I.c0();
                    try {
                        qbaVar.performHapticFeedback(0, 1);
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
