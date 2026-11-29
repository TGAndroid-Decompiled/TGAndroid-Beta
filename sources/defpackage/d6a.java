package defpackage;

import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class d6a implements k99 {
    public final lfb a;
    public final r6a b;

    public d6a(r6a r6aVar, lfb lfbVar) {
        this.b = r6aVar;
        this.a = lfbVar;
    }

    @Override
    public final boolean d(int i, View view) {
        final TL_stories.StoryView storyView;
        final ye7 t1;
        final TLRPC.User Y1;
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
        r6a r6aVar = this.b;
        f73 f73Var = r6aVar.s;
        int i2 = r6aVar.w;
        if (view instanceof t59) {
            final t59 t59Var = (t59) view;
            lfb lfbVar = this.a;
            if (lfbVar.w != null && (storyView = ((k6a) r6aVar.x.c.get(i)).b) != null && (Y1 = (t1 = ye7.t1(i2)).Y1(Long.valueOf(storyView.user_id))) != null) {
                if (t1.x0.indexOfKey(Y1.id) >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!Y1.contact && rw2.r(i2).g0.get(Long.valueOf(Y1.id)) == null) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                boolean b = r6aVar.b(storyView);
                boolean M = t1.P1().M(storyView);
                boolean D = nec.D(Y1);
                if (TextUtils.isEmpty(Y1.first_name)) {
                    if (TextUtils.isEmpty(Y1.last_name)) {
                        str = "";
                    } else {
                        str = Y1.last_name;
                    }
                } else {
                    str = Y1.first_name;
                }
                int indexOf = str.indexOf(" ");
                if (indexOf > 2) {
                    str = str.substring(0, indexOf);
                }
                if (!D) {
                    bw5 G = bw5.G(lfbVar.w, f73Var, view);
                    G.i = (byte) 3;
                    G.j = true;
                    G.X(new ColorDrawable(brb.v0(brb.h5, f73Var)));
                    G.s = (short) 133;
                    if (b && !M && !z && !D) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    final String str2 = str;
                    G.k(2131232394, nd6.a0(null, null, 2131744284, str), new Runnable(this) {
                        public final d6a b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r7;
                            float f = 0.5f;
                            TL_stories.StoryView storyView2 = storyView;
                            t59 t59Var2 = t59Var;
                            String str3 = str2;
                            TLRPC.User user = Y1;
                            ye7 ye7Var = t1;
                            d6a d6aVar = this.b;
                            switch (b2) {
                                case 0:
                                    ye7Var.P1().m0(user.id, true, true);
                                    r6a r6aVar2 = d6aVar.b;
                                    new d41(r6aVar2, r6aVar2.s).Q(2131624050, 36, nd6.a0(null, null, 2131744285, str3)).j();
                                    if (r6aVar2.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    t59Var2.a(true, f);
                                    return;
                                default:
                                    ye7Var.P1().m0(user.id, false, true);
                                    r6a r6aVar3 = d6aVar.b;
                                    new d41(r6aVar3, r6aVar3.s).Q(2131623990, 36, nd6.a0(null, null, 2131744083, str3)).j();
                                    if (r6aVar3.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    t59Var2.a(true, f);
                                    return;
                            }
                        }
                    }, z3);
                    G.F();
                    G.t();
                    if (M && !z && !D) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    G.k(2131232229, nd6.a0(null, null, 2131744084, str2), new Runnable(this) {
                        public final d6a b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r7;
                            float f = 0.5f;
                            TL_stories.StoryView storyView2 = storyView;
                            t59 t59Var2 = t59Var;
                            String str3 = str2;
                            TLRPC.User user = Y1;
                            ye7 ye7Var = t1;
                            d6a d6aVar = this.b;
                            switch (b2) {
                                case 0:
                                    ye7Var.P1().m0(user.id, true, true);
                                    r6a r6aVar2 = d6aVar.b;
                                    new d41(r6aVar2, r6aVar2.s).Q(2131624050, 36, nd6.a0(null, null, 2131744285, str3)).j();
                                    if (r6aVar2.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    t59Var2.a(true, f);
                                    return;
                                default:
                                    ye7Var.P1().m0(user.id, false, true);
                                    r6a r6aVar3 = d6aVar.b;
                                    new d41(r6aVar3, r6aVar3.s).Q(2131623990, 36, nd6.a0(null, null, 2131744083, str3)).j();
                                    if (r6aVar3.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    t59Var2.a(true, f);
                                    return;
                            }
                        }
                    }, z4);
                    G.F();
                    G.t();
                    if (!z2 && !z && !D) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    G.l(2131232421, new Runnable(this) {
                        public final d6a b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r6;
                            float f = 0.5f;
                            TL_stories.StoryView storyView2 = storyView;
                            t59 t59Var2 = t59Var;
                            TLRPC.User user = Y1;
                            ye7 ye7Var = t1;
                            d6a d6aVar = this.b;
                            switch (b2) {
                                case 0:
                                    ye7Var.u(user.id);
                                    r6a r6aVar2 = d6aVar.b;
                                    new d41(r6aVar2, r6aVar2.s).e(true).j();
                                    if (r6aVar2.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    t59Var2.a(true, f);
                                    return;
                                default:
                                    ye7Var.P1().m0(user.id, false, true);
                                    ye7Var.u5(null, user.id);
                                    r6a r6aVar3 = d6aVar.b;
                                    new d41(r6aVar3, r6aVar3.s).e(false).j();
                                    if (r6aVar3.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    t59Var2.a(true, f);
                                    return;
                            }
                        }
                    }, nd6.M0(2131753653, null), z5, true);
                    if (!z2 && z && !D) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    G.k(2131232073, nd6.M0(2131743534, null), new Runnable(this) {
                        public final d6a b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b2 = r6;
                            float f = 0.5f;
                            TL_stories.StoryView storyView2 = storyView;
                            t59 t59Var2 = t59Var;
                            TLRPC.User user = Y1;
                            ye7 ye7Var = t1;
                            d6a d6aVar = this.b;
                            switch (b2) {
                                case 0:
                                    ye7Var.u(user.id);
                                    r6a r6aVar2 = d6aVar.b;
                                    new d41(r6aVar2, r6aVar2.s).e(true).j();
                                    if (r6aVar2.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    t59Var2.a(true, f);
                                    return;
                                default:
                                    ye7Var.P1().m0(user.id, false, true);
                                    ye7Var.u5(null, user.id);
                                    r6a r6aVar3 = d6aVar.b;
                                    new d41(r6aVar3, r6aVar3.s).e(false).j();
                                    if (r6aVar3.b(storyView2)) {
                                        f = 1.0f;
                                    }
                                    t59Var2.a(true, f);
                                    return;
                            }
                        }
                    }, z6);
                    if (z2 && !D) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    G.l(2131232421, new hr7(this, Y1, str2, t59Var, storyView, (byte) 20), nd6.M0(2131744309, null), z7, true);
                    TLRPC.Reaction reaction = storyView.reaction;
                    if ((reaction instanceof TLRPC.TL_reactionCustomEmoji) && (c = wm.g(i2).c(((TLRPC.TL_reactionCustomEmoji) reaction).document_id)) != null) {
                        G.j();
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(c);
                        o57 o57Var = new o57(r6aVar.w, 3, f73Var, r6aVar.getContext(), arrayList);
                        o57Var.setOnClickListener(new ey4(this, arrayList, G, (byte) 21));
                        G.p(o57Var);
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (G.y() <= 0 && !z8) {
                        return false;
                    }
                    G.a0();
                    try {
                        r6aVar.performHapticFeedback(0, 1);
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
