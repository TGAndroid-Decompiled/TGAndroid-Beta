package defpackage;

import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class h8a implements kb9 {
    public final ohb a;
    public final v8a b;

    public h8a(v8a v8aVar, ohb ohbVar) {
        this.b = v8aVar;
        this.a = ohbVar;
    }

    @Override
    public final boolean c(int i, View view) {
        final TL_stories.StoryView storyView;
        final fg7 s1;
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
        v8a v8aVar = this.b;
        d73 d73Var = v8aVar.s;
        int i2 = v8aVar.w;
        if (view instanceof v79) {
            final v79 v79Var = (v79) view;
            ohb ohbVar = this.a;
            if (ohbVar.w != null && (storyView = ((o8a) v8aVar.x.c.get(i)).b) != null && (X1 = (s1 = fg7.s1(i2)).X1(Long.valueOf(storyView.user_id))) != null) {
                if (s1.x0.indexOfKey(X1.id) >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!X1.contact && pw2.r(i2).g0.get(Long.valueOf(X1.id)) == null) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                boolean b = v8aVar.b(storyView);
                boolean M = s1.O1().M(storyView);
                boolean D = rgc.D(X1);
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
                    hx5 I = hx5.I(ohbVar.w, d73Var, view);
                    I.i = (byte) 3;
                    I.j = true;
                    I.Z(new ColorDrawable(etb.v0(etb.h5, d73Var)));
                    I.s = (short) 133;
                    if (b && !M && !z && !D) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    final String str2 = str;
                    I.l(2131232396, ue6.a0(null, null, 2131744306, str), new Runnable(this) {
                        public final h8a b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r7;
                            float f = 0.5f;
                            TL_stories.StoryView storyView2 = storyView;
                            v79 v79Var2 = v79Var;
                            String str3 = str2;
                            TLRPC.User user = X1;
                            fg7 fg7Var = s1;
                            h8a h8aVar = this.b;
                            switch (b2) {
                                case 0:
                                    fg7Var.O1().m0(user.id, true, true);
                                    v8a v8aVar2 = h8aVar.b;
                                    new p31(v8aVar2, v8aVar2.s).Q(2131624050, 36, ue6.a0(null, null, 2131744307, str3)).j();
                                    if (v8aVar2.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    v79Var2.a(true, f);
                                    return;
                                default:
                                    fg7Var.O1().m0(user.id, false, true);
                                    v8a v8aVar3 = h8aVar.b;
                                    new p31(v8aVar3, v8aVar3.s).Q(2131623990, 36, ue6.a0(null, null, 2131744105, str3)).j();
                                    if (v8aVar3.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    v79Var2.a(true, f);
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
                    I.l(2131232231, ue6.a0(null, null, 2131744106, str2), new Runnable(this) {
                        public final h8a b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r7;
                            float f = 0.5f;
                            TL_stories.StoryView storyView2 = storyView;
                            v79 v79Var2 = v79Var;
                            String str3 = str2;
                            TLRPC.User user = X1;
                            fg7 fg7Var = s1;
                            h8a h8aVar = this.b;
                            switch (b2) {
                                case 0:
                                    fg7Var.O1().m0(user.id, true, true);
                                    v8a v8aVar2 = h8aVar.b;
                                    new p31(v8aVar2, v8aVar2.s).Q(2131624050, 36, ue6.a0(null, null, 2131744307, str3)).j();
                                    if (v8aVar2.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    v79Var2.a(true, f);
                                    return;
                                default:
                                    fg7Var.O1().m0(user.id, false, true);
                                    v8a v8aVar3 = h8aVar.b;
                                    new p31(v8aVar3, v8aVar3.s).Q(2131623990, 36, ue6.a0(null, null, 2131744105, str3)).j();
                                    if (v8aVar3.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    v79Var2.a(true, f);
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
                        public final h8a b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r6;
                            float f = 0.5f;
                            TL_stories.StoryView storyView2 = storyView;
                            v79 v79Var2 = v79Var;
                            TLRPC.User user = X1;
                            fg7 fg7Var = s1;
                            h8a h8aVar = this.b;
                            switch (b2) {
                                case 0:
                                    fg7Var.u(user.id);
                                    v8a v8aVar2 = h8aVar.b;
                                    new p31(v8aVar2, v8aVar2.s).e(true).j();
                                    if (v8aVar2.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    v79Var2.a(true, f);
                                    return;
                                default:
                                    fg7Var.O1().m0(user.id, false, true);
                                    fg7Var.t5(null, user.id);
                                    v8a v8aVar3 = h8aVar.b;
                                    new p31(v8aVar3, v8aVar3.s).e(false).j();
                                    if (v8aVar3.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    v79Var2.a(true, f);
                                    return;
                            }
                        }
                    }, ue6.M0(2131753677, null), z5, true);
                    if (!z2 && z && !D) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    I.l(2131232075, ue6.M0(2131743556, null), new Runnable(this) {
                        public final h8a b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r6;
                            float f = 0.5f;
                            TL_stories.StoryView storyView2 = storyView;
                            v79 v79Var2 = v79Var;
                            TLRPC.User user = X1;
                            fg7 fg7Var = s1;
                            h8a h8aVar = this.b;
                            switch (b2) {
                                case 0:
                                    fg7Var.u(user.id);
                                    v8a v8aVar2 = h8aVar.b;
                                    new p31(v8aVar2, v8aVar2.s).e(true).j();
                                    if (v8aVar2.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    v79Var2.a(true, f);
                                    return;
                                default:
                                    fg7Var.O1().m0(user.id, false, true);
                                    fg7Var.t5(null, user.id);
                                    v8a v8aVar3 = h8aVar.b;
                                    new p31(v8aVar3, v8aVar3.s).e(false).j();
                                    if (v8aVar3.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    v79Var2.a(true, f);
                                    return;
                            }
                        }
                    }, z6);
                    if (z2 && !D) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    I.m(2131232423, new jt7(this, X1, str2, v79Var, storyView, (byte) 20), ue6.M0(2131744331, null), z7, true);
                    TLRPC.Reaction reaction = storyView.reaction;
                    if ((reaction instanceof TLRPC.TL_reactionCustomEmoji) && (c = vl.g(i2).c(((TLRPC.TL_reactionCustomEmoji) reaction).document_id)) != null) {
                        I.k();
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(c);
                        u67 u67Var = new u67(v8aVar.w, 3, d73Var, v8aVar.getContext(), arrayList);
                        u67Var.setOnClickListener(new zy4(this, arrayList, I, (byte) 21));
                        I.q(u67Var);
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (I.A() <= 0 && !z8) {
                        return false;
                    }
                    I.c0();
                    try {
                        v8aVar.performHapticFeedback(0, 1);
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
