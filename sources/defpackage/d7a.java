package defpackage;

import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class d7a implements ha9 {
    public final jgb a;
    public final r7a b;

    public d7a(r7a r7aVar, jgb jgbVar) {
        this.b = r7aVar;
        this.a = jgbVar;
    }

    @Override
    public final boolean d(int i, View view) {
        final TL_stories.StoryView storyView;
        final ef7 s1;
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
        r7a r7aVar = this.b;
        j63 j63Var = r7aVar.s;
        int i2 = r7aVar.w;
        if (view instanceof s69) {
            final s69 s69Var = (s69) view;
            jgb jgbVar = this.a;
            if (jgbVar.w != null && (storyView = ((k7a) r7aVar.x.c.get(i)).b) != null && (X1 = (s1 = ef7.s1(i2)).X1(Long.valueOf(storyView.user_id))) != null) {
                if (s1.x0.indexOfKey(X1.id) >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!X1.contact && wv2.r(i2).g0.get(Long.valueOf(X1.id)) == null) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                boolean b = r7aVar.b(storyView);
                boolean M = s1.O1().M(storyView);
                boolean D = jfc.D(X1);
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
                    jw5 I = jw5.I(jgbVar.w, j63Var, view);
                    I.i = (byte) 3;
                    I.j = true;
                    I.Z(new ColorDrawable(xrb.v0(xrb.h5, j63Var)));
                    I.s = (short) 133;
                    if (b && !M && !z && !D) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    final String str2 = str;
                    I.l(2131232396, xd6.a0(null, null, 2131744308, str), new Runnable(this) {
                        public final d7a b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r7;
                            float f = 0.5f;
                            TL_stories.StoryView storyView2 = storyView;
                            s69 s69Var2 = s69Var;
                            String str3 = str2;
                            TLRPC.User user = X1;
                            ef7 ef7Var = s1;
                            d7a d7aVar = this.b;
                            switch (b2) {
                                case 0:
                                    ef7Var.O1().m0(user.id, true, true);
                                    r7a r7aVar2 = d7aVar.b;
                                    new e31(r7aVar2, r7aVar2.s).Q(2131624050, 36, xd6.a0(null, null, 2131744309, str3)).j();
                                    if (r7aVar2.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    s69Var2.a(true, f);
                                    return;
                                default:
                                    ef7Var.O1().m0(user.id, false, true);
                                    r7a r7aVar3 = d7aVar.b;
                                    new e31(r7aVar3, r7aVar3.s).Q(2131623990, 36, xd6.a0(null, null, 2131744107, str3)).j();
                                    if (r7aVar3.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    s69Var2.a(true, f);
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
                    I.l(2131232231, xd6.a0(null, null, 2131744108, str2), new Runnable(this) {
                        public final d7a b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r7;
                            float f = 0.5f;
                            TL_stories.StoryView storyView2 = storyView;
                            s69 s69Var2 = s69Var;
                            String str3 = str2;
                            TLRPC.User user = X1;
                            ef7 ef7Var = s1;
                            d7a d7aVar = this.b;
                            switch (b2) {
                                case 0:
                                    ef7Var.O1().m0(user.id, true, true);
                                    r7a r7aVar2 = d7aVar.b;
                                    new e31(r7aVar2, r7aVar2.s).Q(2131624050, 36, xd6.a0(null, null, 2131744309, str3)).j();
                                    if (r7aVar2.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    s69Var2.a(true, f);
                                    return;
                                default:
                                    ef7Var.O1().m0(user.id, false, true);
                                    r7a r7aVar3 = d7aVar.b;
                                    new e31(r7aVar3, r7aVar3.s).Q(2131623990, 36, xd6.a0(null, null, 2131744107, str3)).j();
                                    if (r7aVar3.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    s69Var2.a(true, f);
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
                        public final d7a b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r6;
                            float f = 0.5f;
                            TL_stories.StoryView storyView2 = storyView;
                            s69 s69Var2 = s69Var;
                            TLRPC.User user = X1;
                            ef7 ef7Var = s1;
                            d7a d7aVar = this.b;
                            switch (b2) {
                                case 0:
                                    ef7Var.u(user.id);
                                    r7a r7aVar2 = d7aVar.b;
                                    new e31(r7aVar2, r7aVar2.s).e(true).j();
                                    if (r7aVar2.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    s69Var2.a(true, f);
                                    return;
                                default:
                                    ef7Var.O1().m0(user.id, false, true);
                                    ef7Var.t5(null, user.id);
                                    r7a r7aVar3 = d7aVar.b;
                                    new e31(r7aVar3, r7aVar3.s).e(false).j();
                                    if (r7aVar3.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    s69Var2.a(true, f);
                                    return;
                            }
                        }
                    }, xd6.M0(2131753677, null), z5, true);
                    if (!z2 && z && !D) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    I.l(2131232075, xd6.M0(2131743558, null), new Runnable(this) {
                        public final d7a b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r6;
                            float f = 0.5f;
                            TL_stories.StoryView storyView2 = storyView;
                            s69 s69Var2 = s69Var;
                            TLRPC.User user = X1;
                            ef7 ef7Var = s1;
                            d7a d7aVar = this.b;
                            switch (b2) {
                                case 0:
                                    ef7Var.u(user.id);
                                    r7a r7aVar2 = d7aVar.b;
                                    new e31(r7aVar2, r7aVar2.s).e(true).j();
                                    if (r7aVar2.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    s69Var2.a(true, f);
                                    return;
                                default:
                                    ef7Var.O1().m0(user.id, false, true);
                                    ef7Var.t5(null, user.id);
                                    r7a r7aVar3 = d7aVar.b;
                                    new e31(r7aVar3, r7aVar3.s).e(false).j();
                                    if (r7aVar3.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    s69Var2.a(true, f);
                                    return;
                            }
                        }
                    }, z6);
                    if (z2 && !D) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    I.m(2131232423, new fs7(this, X1, str2, s69Var, storyView, (byte) 20), xd6.M0(2131744333, null), z7, true);
                    TLRPC.Reaction reaction = storyView.reaction;
                    if ((reaction instanceof TLRPC.TL_reactionCustomEmoji) && (c = wl.g(i2).c(((TLRPC.TL_reactionCustomEmoji) reaction).document_id)) != null) {
                        I.k();
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(c);
                        w57 w57Var = new w57(r7aVar.w, 3, j63Var, r7aVar.getContext(), arrayList);
                        w57Var.setOnClickListener(new dy4(this, arrayList, I, (byte) 21));
                        I.q(w57Var);
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (I.A() <= 0 && !z8) {
                        return false;
                    }
                    I.c0();
                    try {
                        r7aVar.performHapticFeedback(0, 1);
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
