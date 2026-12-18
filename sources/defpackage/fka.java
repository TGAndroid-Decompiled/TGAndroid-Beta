package defpackage;

import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class fka implements rm9 {
    public final kub a;
    public final uka b;

    public fka(uka ukaVar, kub kubVar) {
        this.b = ukaVar;
        this.a = kubVar;
    }

    @Override
    public final boolean d(int i, View view) {
        final TL_stories.StoryView storyView;
        final ep7 s1;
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
        uka ukaVar = this.b;
        y93 y93Var = ukaVar.s;
        int i2 = ukaVar.w;
        if (view instanceof ej9) {
            final ej9 ej9Var = (ej9) view;
            kub kubVar = this.a;
            if (kubVar.w != null && (storyView = ((nka) ukaVar.x.c.get(i)).b) != null && (X1 = (s1 = ep7.s1(i2)).X1(Long.valueOf(storyView.user_id))) != null) {
                if (s1.C0.indexOfKey(X1.id) >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!X1.contact && gz2.r(i2).j0.get(Long.valueOf(X1.id)) == null) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                boolean b = ukaVar.b(storyView);
                boolean M = s1.O1().M(storyView);
                boolean D = muc.D(X1);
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
                    y56 I = y56.I(kubVar.w, y93Var, view);
                    I.i = (byte) 3;
                    I.j = true;
                    I.Z(new ColorDrawable(j6c.u0(j6c.b5, y93Var)));
                    I.s = (short) 133;
                    if (b && !M && !z && !D) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    final String str2 = str;
                    I.l(2131232402, on6.a0(null, null, 2131744183, str), new Runnable(this) {
                        public final fka b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r7;
                            float f = 0.5f;
                            TL_stories.StoryView storyView2 = storyView;
                            ej9 ej9Var2 = ej9Var;
                            String str3 = str2;
                            TLRPC.User user = X1;
                            ep7 ep7Var = s1;
                            fka fkaVar = this.b;
                            switch (b2) {
                                case 0:
                                    ep7Var.O1().m0(user.id, true, true);
                                    uka ukaVar2 = fkaVar.b;
                                    new d51(ukaVar2, ukaVar2.s).Q(2131624065, 36, on6.a0(null, null, 2131744184, str3)).j();
                                    if (ukaVar2.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    ej9Var2.a(true, f);
                                    return;
                                default:
                                    ep7Var.O1().m0(user.id, false, true);
                                    uka ukaVar3 = fkaVar.b;
                                    new d51(ukaVar3, ukaVar3.s).Q(2131623990, 36, on6.a0(null, null, 2131743982, str3)).j();
                                    if (ukaVar3.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    ej9Var2.a(true, f);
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
                    I.l(2131232237, on6.a0(null, null, 2131743983, str2), new Runnable(this) {
                        public final fka b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r7;
                            float f = 0.5f;
                            TL_stories.StoryView storyView2 = storyView;
                            ej9 ej9Var2 = ej9Var;
                            String str3 = str2;
                            TLRPC.User user = X1;
                            ep7 ep7Var = s1;
                            fka fkaVar = this.b;
                            switch (b2) {
                                case 0:
                                    ep7Var.O1().m0(user.id, true, true);
                                    uka ukaVar2 = fkaVar.b;
                                    new d51(ukaVar2, ukaVar2.s).Q(2131624065, 36, on6.a0(null, null, 2131744184, str3)).j();
                                    if (ukaVar2.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    ej9Var2.a(true, f);
                                    return;
                                default:
                                    ep7Var.O1().m0(user.id, false, true);
                                    uka ukaVar3 = fkaVar.b;
                                    new d51(ukaVar3, ukaVar3.s).Q(2131623990, 36, on6.a0(null, null, 2131743982, str3)).j();
                                    if (ukaVar3.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    ej9Var2.a(true, f);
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
                        public final fka b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r6;
                            float f = 0.5f;
                            TL_stories.StoryView storyView2 = storyView;
                            ej9 ej9Var2 = ej9Var;
                            TLRPC.User user = X1;
                            ep7 ep7Var = s1;
                            fka fkaVar = this.b;
                            switch (b2) {
                                case 0:
                                    ep7Var.u(user.id);
                                    uka ukaVar2 = fkaVar.b;
                                    new d51(ukaVar2, ukaVar2.s).e(true).j();
                                    if (ukaVar2.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    ej9Var2.a(true, f);
                                    return;
                                default:
                                    ep7Var.O1().m0(user.id, false, true);
                                    ep7Var.u5(null, user.id);
                                    uka ukaVar3 = fkaVar.b;
                                    new d51(ukaVar3, ukaVar3.s).e(false).j();
                                    if (ukaVar3.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    ej9Var2.a(true, f);
                                    return;
                            }
                        }
                    }, on6.M0(2131753678, null), z5, true);
                    if (!z2 && z && !D) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    I.l(2131232081, on6.M0(2131743433, null), new Runnable(this) {
                        public final fka b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r6;
                            float f = 0.5f;
                            TL_stories.StoryView storyView2 = storyView;
                            ej9 ej9Var2 = ej9Var;
                            TLRPC.User user = X1;
                            ep7 ep7Var = s1;
                            fka fkaVar = this.b;
                            switch (b2) {
                                case 0:
                                    ep7Var.u(user.id);
                                    uka ukaVar2 = fkaVar.b;
                                    new d51(ukaVar2, ukaVar2.s).e(true).j();
                                    if (ukaVar2.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    ej9Var2.a(true, f);
                                    return;
                                default:
                                    ep7Var.O1().m0(user.id, false, true);
                                    ep7Var.u5(null, user.id);
                                    uka ukaVar3 = fkaVar.b;
                                    new d51(ukaVar3, ukaVar3.s).e(false).j();
                                    if (ukaVar3.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    ej9Var2.a(true, f);
                                    return;
                            }
                        }
                    }, z6);
                    if (z2 && !D) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    I.m(2131232429, new uf8(this, X1, str2, ej9Var, storyView, (byte) 20), on6.M0(2131744208, null), z7, true);
                    TLRPC.Reaction reaction = storyView.reaction;
                    if ((reaction instanceof TLRPC.TL_reactionCustomEmoji) && (c = rm.g(i2).c(((TLRPC.TL_reactionCustomEmoji) reaction).document_id)) != null) {
                        I.k();
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(c);
                        of7 of7Var = new of7(ukaVar.w, 3, y93Var, ukaVar.getContext(), arrayList);
                        of7Var.setOnClickListener(new i65(this, arrayList, I, (byte) 21));
                        I.q(of7Var);
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (I.A() <= 0 && !z8) {
                        return false;
                    }
                    I.c0();
                    try {
                        ukaVar.performHapticFeedback(0, 1);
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
