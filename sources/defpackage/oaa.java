package defpackage;

import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class oaa implements sd9 {
    public final dkb a;
    public final cba b;

    public oaa(cba cbaVar, dkb dkbVar) {
        this.b = cbaVar;
        this.a = dkbVar;
    }

    @Override
    public final boolean d(int i, View view) {
        final TL_stories.StoryView storyView;
        final qh7 s1;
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
        cba cbaVar = this.b;
        b83 b83Var = cbaVar.s;
        int i2 = cbaVar.w;
        if (view instanceof fa9) {
            final fa9 fa9Var = (fa9) view;
            dkb dkbVar = this.a;
            if (dkbVar.w != null && (storyView = ((vaa) cbaVar.x.c.get(i)).b) != null && (X1 = (s1 = qh7.s1(i2)).X1(Long.valueOf(storyView.user_id))) != null) {
                if (s1.z0.indexOfKey(X1.id) >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!X1.contact && nx2.r(i2).g0.get(Long.valueOf(X1.id)) == null) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                boolean b = cbaVar.b(storyView);
                boolean M = s1.O1().M(storyView);
                boolean D = ijc.D(X1);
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
                    sy5 I = sy5.I(dkbVar.w, b83Var, view);
                    I.i = (byte) 3;
                    I.j = true;
                    I.Z(new ColorDrawable(svb.w0(svb.h5, b83Var)));
                    I.s = (short) 133;
                    if (b && !M && !z && !D) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    final String str2 = str;
                    I.l(2131232396, fg6.a0(null, null, 2131744258, str), new Runnable(this) {
                        public final oaa b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r7;
                            float f = 0.5f;
                            TL_stories.StoryView storyView2 = storyView;
                            fa9 fa9Var2 = fa9Var;
                            String str3 = str2;
                            TLRPC.User user = X1;
                            qh7 qh7Var = s1;
                            oaa oaaVar = this.b;
                            switch (b2) {
                                case 0:
                                    qh7Var.O1().m0(user.id, true, true);
                                    cba cbaVar2 = oaaVar.b;
                                    new h41(cbaVar2, cbaVar2.s).Q(2131624051, 36, fg6.a0(null, null, 2131744259, str3)).j();
                                    if (cbaVar2.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    fa9Var2.a(true, f);
                                    return;
                                default:
                                    qh7Var.O1().m0(user.id, false, true);
                                    cba cbaVar3 = oaaVar.b;
                                    new h41(cbaVar3, cbaVar3.s).Q(2131623990, 36, fg6.a0(null, null, 2131744057, str3)).j();
                                    if (cbaVar3.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    fa9Var2.a(true, f);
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
                    I.l(2131232231, fg6.a0(null, null, 2131744058, str2), new Runnable(this) {
                        public final oaa b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r7;
                            float f = 0.5f;
                            TL_stories.StoryView storyView2 = storyView;
                            fa9 fa9Var2 = fa9Var;
                            String str3 = str2;
                            TLRPC.User user = X1;
                            qh7 qh7Var = s1;
                            oaa oaaVar = this.b;
                            switch (b2) {
                                case 0:
                                    qh7Var.O1().m0(user.id, true, true);
                                    cba cbaVar2 = oaaVar.b;
                                    new h41(cbaVar2, cbaVar2.s).Q(2131624051, 36, fg6.a0(null, null, 2131744259, str3)).j();
                                    if (cbaVar2.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    fa9Var2.a(true, f);
                                    return;
                                default:
                                    qh7Var.O1().m0(user.id, false, true);
                                    cba cbaVar3 = oaaVar.b;
                                    new h41(cbaVar3, cbaVar3.s).Q(2131623990, 36, fg6.a0(null, null, 2131744057, str3)).j();
                                    if (cbaVar3.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    fa9Var2.a(true, f);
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
                        public final oaa b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r6;
                            float f = 0.5f;
                            TL_stories.StoryView storyView2 = storyView;
                            fa9 fa9Var2 = fa9Var;
                            TLRPC.User user = X1;
                            qh7 qh7Var = s1;
                            oaa oaaVar = this.b;
                            switch (b2) {
                                case 0:
                                    qh7Var.u(user.id);
                                    cba cbaVar2 = oaaVar.b;
                                    new h41(cbaVar2, cbaVar2.s).e(true).j();
                                    if (cbaVar2.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    fa9Var2.a(true, f);
                                    return;
                                default:
                                    qh7Var.O1().m0(user.id, false, true);
                                    qh7Var.u5(null, user.id);
                                    cba cbaVar3 = oaaVar.b;
                                    new h41(cbaVar3, cbaVar3.s).e(false).j();
                                    if (cbaVar3.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    fa9Var2.a(true, f);
                                    return;
                            }
                        }
                    }, fg6.M0(2131753677, null), z5, true);
                    if (!z2 && z && !D) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    I.l(2131232075, fg6.M0(2131743508, null), new Runnable(this) {
                        public final oaa b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r6;
                            float f = 0.5f;
                            TL_stories.StoryView storyView2 = storyView;
                            fa9 fa9Var2 = fa9Var;
                            TLRPC.User user = X1;
                            qh7 qh7Var = s1;
                            oaa oaaVar = this.b;
                            switch (b2) {
                                case 0:
                                    qh7Var.u(user.id);
                                    cba cbaVar2 = oaaVar.b;
                                    new h41(cbaVar2, cbaVar2.s).e(true).j();
                                    if (cbaVar2.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    fa9Var2.a(true, f);
                                    return;
                                default:
                                    qh7Var.O1().m0(user.id, false, true);
                                    qh7Var.u5(null, user.id);
                                    cba cbaVar3 = oaaVar.b;
                                    new h41(cbaVar3, cbaVar3.s).e(false).j();
                                    if (cbaVar3.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    fa9Var2.a(true, f);
                                    return;
                            }
                        }
                    }, z6);
                    if (z2 && !D) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    I.m(2131232423, new rv7(this, X1, str2, fa9Var, storyView, (byte) 20), fg6.M0(2131744283, null), z7, true);
                    TLRPC.Reaction reaction = storyView.reaction;
                    if ((reaction instanceof TLRPC.TL_reactionCustomEmoji) && (c = jm.g(i2).c(((TLRPC.TL_reactionCustomEmoji) reaction).document_id)) != null) {
                        I.k();
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(c);
                        f87 f87Var = new f87(cbaVar.w, 3, b83Var, cbaVar.getContext(), arrayList);
                        f87Var.setOnClickListener(new j05(this, arrayList, I, (byte) 21));
                        I.q(f87Var);
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (I.A() <= 0 && !z8) {
                        return false;
                    }
                    I.c0();
                    try {
                        cbaVar.performHapticFeedback(0, 1);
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
