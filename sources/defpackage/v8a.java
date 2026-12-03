package defpackage;

import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class v8a implements bc9 {
    public final gib a;
    public final j9a b;

    public v8a(j9a j9aVar, gib gibVar) {
        this.b = j9aVar;
        this.a = gibVar;
    }

    @Override
    public final boolean c(int i, View view) {
        final TL_stories.StoryView storyView;
        final yg7 s1;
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
        j9a j9aVar = this.b;
        w73 w73Var = j9aVar.s;
        int i2 = j9aVar.w;
        if (view instanceof m89) {
            final m89 m89Var = (m89) view;
            gib gibVar = this.a;
            if (gibVar.w != null && (storyView = ((c9a) j9aVar.x.c.get(i)).b) != null && (X1 = (s1 = yg7.s1(i2)).X1(Long.valueOf(storyView.user_id))) != null) {
                if (s1.x0.indexOfKey(X1.id) >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!X1.contact && ix2.r(i2).g0.get(Long.valueOf(X1.id)) == null) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                boolean b = j9aVar.b(storyView);
                boolean M = s1.O1().M(storyView);
                boolean D = lhc.D(X1);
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
                    by5 I = by5.I(gibVar.w, w73Var, view);
                    I.i = (byte) 3;
                    I.j = true;
                    I.Z(new ColorDrawable(wtb.v0(wtb.h5, w73Var)));
                    I.s = (short) 133;
                    if (b && !M && !z && !D) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    final String str2 = str;
                    I.l(2131232396, of6.a0(null, null, 2131744302, str), new Runnable(this) {
                        public final v8a b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r7;
                            float f = 0.5f;
                            TL_stories.StoryView storyView2 = storyView;
                            m89 m89Var2 = m89Var;
                            String str3 = str2;
                            TLRPC.User user = X1;
                            yg7 yg7Var = s1;
                            v8a v8aVar = this.b;
                            switch (b2) {
                                case 0:
                                    yg7Var.O1().m0(user.id, true, true);
                                    j9a j9aVar2 = v8aVar.b;
                                    new b41(j9aVar2, j9aVar2.s).Q(2131624050, 36, of6.a0(null, null, 2131744303, str3)).j();
                                    if (j9aVar2.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    m89Var2.a(true, f);
                                    return;
                                default:
                                    yg7Var.O1().m0(user.id, false, true);
                                    j9a j9aVar3 = v8aVar.b;
                                    new b41(j9aVar3, j9aVar3.s).Q(2131623990, 36, of6.a0(null, null, 2131744101, str3)).j();
                                    if (j9aVar3.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    m89Var2.a(true, f);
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
                    I.l(2131232231, of6.a0(null, null, 2131744102, str2), new Runnable(this) {
                        public final v8a b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r7;
                            float f = 0.5f;
                            TL_stories.StoryView storyView2 = storyView;
                            m89 m89Var2 = m89Var;
                            String str3 = str2;
                            TLRPC.User user = X1;
                            yg7 yg7Var = s1;
                            v8a v8aVar = this.b;
                            switch (b2) {
                                case 0:
                                    yg7Var.O1().m0(user.id, true, true);
                                    j9a j9aVar2 = v8aVar.b;
                                    new b41(j9aVar2, j9aVar2.s).Q(2131624050, 36, of6.a0(null, null, 2131744303, str3)).j();
                                    if (j9aVar2.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    m89Var2.a(true, f);
                                    return;
                                default:
                                    yg7Var.O1().m0(user.id, false, true);
                                    j9a j9aVar3 = v8aVar.b;
                                    new b41(j9aVar3, j9aVar3.s).Q(2131623990, 36, of6.a0(null, null, 2131744101, str3)).j();
                                    if (j9aVar3.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    m89Var2.a(true, f);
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
                        public final v8a b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r6;
                            float f = 0.5f;
                            TL_stories.StoryView storyView2 = storyView;
                            m89 m89Var2 = m89Var;
                            TLRPC.User user = X1;
                            yg7 yg7Var = s1;
                            v8a v8aVar = this.b;
                            switch (b2) {
                                case 0:
                                    yg7Var.u(user.id);
                                    j9a j9aVar2 = v8aVar.b;
                                    new b41(j9aVar2, j9aVar2.s).e(true).j();
                                    if (j9aVar2.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    m89Var2.a(true, f);
                                    return;
                                default:
                                    yg7Var.O1().m0(user.id, false, true);
                                    yg7Var.s5(null, user.id);
                                    j9a j9aVar3 = v8aVar.b;
                                    new b41(j9aVar3, j9aVar3.s).e(false).j();
                                    if (j9aVar3.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    m89Var2.a(true, f);
                                    return;
                            }
                        }
                    }, of6.M0(2131753677, null), z5, true);
                    if (!z2 && z && !D) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    I.l(2131232075, of6.M0(2131743552, null), new Runnable(this) {
                        public final v8a b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r6;
                            float f = 0.5f;
                            TL_stories.StoryView storyView2 = storyView;
                            m89 m89Var2 = m89Var;
                            TLRPC.User user = X1;
                            yg7 yg7Var = s1;
                            v8a v8aVar = this.b;
                            switch (b2) {
                                case 0:
                                    yg7Var.u(user.id);
                                    j9a j9aVar2 = v8aVar.b;
                                    new b41(j9aVar2, j9aVar2.s).e(true).j();
                                    if (j9aVar2.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    m89Var2.a(true, f);
                                    return;
                                default:
                                    yg7Var.O1().m0(user.id, false, true);
                                    yg7Var.s5(null, user.id);
                                    j9a j9aVar3 = v8aVar.b;
                                    new b41(j9aVar3, j9aVar3.s).e(false).j();
                                    if (j9aVar3.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    m89Var2.a(true, f);
                                    return;
                            }
                        }
                    }, z6);
                    if (z2 && !D) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    I.m(2131232423, new yt7(this, X1, str2, m89Var, storyView, (byte) 20), of6.M0(2131744327, null), z7, true);
                    TLRPC.Reaction reaction = storyView.reaction;
                    if ((reaction instanceof TLRPC.TL_reactionCustomEmoji) && (c = dm.g(i2).c(((TLRPC.TL_reactionCustomEmoji) reaction).document_id)) != null) {
                        I.k();
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(c);
                        n77 n77Var = new n77(j9aVar.w, 3, w73Var, j9aVar.getContext(), arrayList);
                        n77Var.setOnClickListener(new tz4(this, arrayList, I, (byte) 21));
                        I.q(n77Var);
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (I.A() <= 0 && !z8) {
                        return false;
                    }
                    I.c0();
                    try {
                        j9aVar.performHapticFeedback(0, 1);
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
