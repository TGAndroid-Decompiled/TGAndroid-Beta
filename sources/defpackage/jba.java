package defpackage;

import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class jba implements xe9 {
    public final zkb a;
    public final xba b;

    public jba(xba xbaVar, zkb zkbVar) {
        this.b = xbaVar;
        this.a = zkbVar;
    }

    @Override
    public final boolean d(int i, View view) {
        final TL_stories.StoryView storyView;
        final xi7 s1;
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
        xba xbaVar = this.b;
        g83 g83Var = xbaVar.s;
        int i2 = xbaVar.w;
        if (view instanceof kb9) {
            final kb9 kb9Var = (kb9) view;
            zkb zkbVar = this.a;
            if (zkbVar.w != null && (storyView = ((qba) xbaVar.x.c.get(i)).b) != null && (X1 = (s1 = xi7.s1(i2)).X1(Long.valueOf(storyView.user_id))) != null) {
                if (s1.z0.indexOfKey(X1.id) >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!X1.contact && sx2.r(i2).g0.get(Long.valueOf(X1.id)) == null) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                boolean b = xbaVar.b(storyView);
                boolean M = s1.O1().M(storyView);
                boolean D = bkc.D(X1);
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
                    wz5 I = wz5.I(zkbVar.w, g83Var, view);
                    I.i = (byte) 3;
                    I.j = true;
                    I.Z(new ColorDrawable(nwb.w0(nwb.h5, g83Var)));
                    I.s = (short) 133;
                    if (b && !M && !z && !D) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    final String str2 = str;
                    I.l(2131232398, kh6.a0(null, null, 2131744249, str), new Runnable(this) {
                        public final jba b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r7;
                            float f = 0.5f;
                            TL_stories.StoryView storyView2 = storyView;
                            kb9 kb9Var2 = kb9Var;
                            String str3 = str2;
                            TLRPC.User user = X1;
                            xi7 xi7Var = s1;
                            jba jbaVar = this.b;
                            switch (b2) {
                                case 0:
                                    xi7Var.O1().m0(user.id, true, true);
                                    xba xbaVar2 = jbaVar.b;
                                    new m41(xbaVar2, xbaVar2.s).Q(2131624051, 36, kh6.a0(null, null, 2131744250, str3)).j();
                                    if (xbaVar2.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    kb9Var2.a(true, f);
                                    return;
                                default:
                                    xi7Var.O1().m0(user.id, false, true);
                                    xba xbaVar3 = jbaVar.b;
                                    new m41(xbaVar3, xbaVar3.s).Q(2131623990, 36, kh6.a0(null, null, 2131744048, str3)).j();
                                    if (xbaVar3.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    kb9Var2.a(true, f);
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
                    I.l(2131232233, kh6.a0(null, null, 2131744049, str2), new Runnable(this) {
                        public final jba b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r7;
                            float f = 0.5f;
                            TL_stories.StoryView storyView2 = storyView;
                            kb9 kb9Var2 = kb9Var;
                            String str3 = str2;
                            TLRPC.User user = X1;
                            xi7 xi7Var = s1;
                            jba jbaVar = this.b;
                            switch (b2) {
                                case 0:
                                    xi7Var.O1().m0(user.id, true, true);
                                    xba xbaVar2 = jbaVar.b;
                                    new m41(xbaVar2, xbaVar2.s).Q(2131624051, 36, kh6.a0(null, null, 2131744250, str3)).j();
                                    if (xbaVar2.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    kb9Var2.a(true, f);
                                    return;
                                default:
                                    xi7Var.O1().m0(user.id, false, true);
                                    xba xbaVar3 = jbaVar.b;
                                    new m41(xbaVar3, xbaVar3.s).Q(2131623990, 36, kh6.a0(null, null, 2131744048, str3)).j();
                                    if (xbaVar3.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    kb9Var2.a(true, f);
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
                        public final jba b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r6;
                            float f = 0.5f;
                            TL_stories.StoryView storyView2 = storyView;
                            kb9 kb9Var2 = kb9Var;
                            TLRPC.User user = X1;
                            xi7 xi7Var = s1;
                            jba jbaVar = this.b;
                            switch (b2) {
                                case 0:
                                    xi7Var.u(user.id);
                                    xba xbaVar2 = jbaVar.b;
                                    new m41(xbaVar2, xbaVar2.s).e(true).j();
                                    if (xbaVar2.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    kb9Var2.a(true, f);
                                    return;
                                default:
                                    xi7Var.O1().m0(user.id, false, true);
                                    xi7Var.u5(null, user.id);
                                    xba xbaVar3 = jbaVar.b;
                                    new m41(xbaVar3, xbaVar3.s).e(false).j();
                                    if (xbaVar3.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    kb9Var2.a(true, f);
                                    return;
                            }
                        }
                    }, kh6.M0(2131753677, null), z5, true);
                    if (!z2 && z && !D) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    I.l(2131232077, kh6.M0(2131743499, null), new Runnable(this) {
                        public final jba b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r6;
                            float f = 0.5f;
                            TL_stories.StoryView storyView2 = storyView;
                            kb9 kb9Var2 = kb9Var;
                            TLRPC.User user = X1;
                            xi7 xi7Var = s1;
                            jba jbaVar = this.b;
                            switch (b2) {
                                case 0:
                                    xi7Var.u(user.id);
                                    xba xbaVar2 = jbaVar.b;
                                    new m41(xbaVar2, xbaVar2.s).e(true).j();
                                    if (xbaVar2.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    kb9Var2.a(true, f);
                                    return;
                                default:
                                    xi7Var.O1().m0(user.id, false, true);
                                    xi7Var.u5(null, user.id);
                                    xba xbaVar3 = jbaVar.b;
                                    new m41(xbaVar3, xbaVar3.s).e(false).j();
                                    if (xbaVar3.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    kb9Var2.a(true, f);
                                    return;
                            }
                        }
                    }, z6);
                    if (z2 && !D) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    I.m(2131232425, new ww7(this, X1, str2, kb9Var, storyView, (byte) 22), kh6.M0(2131744274, null), z7, true);
                    TLRPC.Reaction reaction = storyView.reaction;
                    if ((reaction instanceof TLRPC.TL_reactionCustomEmoji) && (c = qm.g(i2).c(((TLRPC.TL_reactionCustomEmoji) reaction).document_id)) != null) {
                        I.k();
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(c);
                        j97 j97Var = new j97(xbaVar.w, 3, g83Var, xbaVar.getContext(), arrayList);
                        j97Var.setOnClickListener(new n15(this, arrayList, I, (byte) 21));
                        I.q(j97Var);
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (I.A() <= 0 && !z8) {
                        return false;
                    }
                    I.c0();
                    try {
                        xbaVar.performHapticFeedback(0, 1);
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
