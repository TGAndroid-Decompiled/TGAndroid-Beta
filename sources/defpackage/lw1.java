package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class lw1 implements shc {
    public final byte a = 0;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public lw1(z98 z98Var, boolean z, m99 m99Var, View view) {
        this.c = z98Var;
        this.b = z;
        this.d = m99Var;
        this.e = view;
    }

    @Override
    public final void a(Object obj) {
        i99 i99Var;
        TLRPC.Document e;
        p31 p31Var;
        int i;
        int i2;
        String M0;
        byte b = this.a;
        Object obj2 = this.e;
        boolean z = this.b;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj4;
                int i3 = ChatActivityEnterView.X7;
                ((hd) obj3).dismiss();
                n05 n05Var = new n05(chatActivityEnterView.getContext(), chatActivityEnterView.R, ((TLRPC.User) obj2).id, zn0.d(zn0.c(1, (List) obj)), null);
                n05Var.V0(z);
                n05Var.show();
                return;
            case 1:
                z98 z98Var = (z98) obj4;
                m99 m99Var = (m99) obj3;
                View view = (View) obj2;
                Long l = (Long) obj;
                xa8 xa8Var = z98Var.a;
                if (z && m99Var.f != null) {
                    try {
                        xa8Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    i99Var = new i99(view.getContext(), null, xa8Var.V1, null, view, xa8Var.getMeasuredWidth() / 2.0f, xa8Var.getMeasuredHeight() / 2.0f, m99Var, xa8Var.s2, 0, true);
                } else {
                    i99Var = new i99(view.getContext(), null, xa8Var.V1, null, view, xa8Var.getMeasuredWidth() / 2.0f, xa8Var.getMeasuredHeight() / 2.0f, m99Var, xa8Var.s2, 2, true);
                }
                i99.B = i99Var;
                f99 f99Var = i99Var.i;
                f99Var.setTag(2131296593, 1);
                xa8Var.addView(f99Var);
                wa8 wa8Var = xa8Var.E1;
                i99Var.s = true;
                i99Var.y = System.currentTimeMillis();
                String str = m99Var.f;
                int i4 = xa8Var.s2;
                if (str != null) {
                    e = ov6.d0(i4).V(m99Var.f);
                    lca a = lca.a(xa8Var.r1, m99Var.f);
                    a.H = wa8Var.a;
                    a.Q = l.longValue();
                    nca.B(xa8Var.s2).q0(a);
                } else {
                    e = vl.e(i4, m99Var.g);
                    String V = a87.V(e, null, null);
                    if (V == null) {
                        if (xa8Var.V1.getReactionsWindow() != null) {
                            xa8Var.V1.getReactionsWindow().e();
                        }
                        xa8Var.i0();
                        return;
                    }
                    lca a2 = lca.a(xa8Var.r1, V);
                    a2.w = new ArrayList();
                    TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = new TLRPC.TL_messageEntityCustomEmoji();
                    tL_messageEntityCustomEmoji.document_id = m99Var.g;
                    tL_messageEntityCustomEmoji.offset = 0;
                    tL_messageEntityCustomEmoji.length = V.length();
                    a2.w.add(tL_messageEntityCustomEmoji);
                    a2.H = wa8Var.a;
                    a2.Q = l.longValue();
                    nca.B(xa8Var.s2).q0(a2);
                }
                if (l.longValue() <= 0) {
                    h31 r = new p31(xa8Var.S0, xa8Var.r0).r(e, ve6.M0(2131746108, null), ve6.M0(2131743196, null), new a78(z98Var, (byte) 4));
                    r.j = 5000;
                    r.j();
                }
                if (xa8Var.V1.getReactionsWindow() != null) {
                    xa8Var.V1.getReactionsWindow().e();
                }
                xa8Var.i0();
                return;
            default:
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj3;
                d73 d73Var = (d73) obj2;
                xa8 xa8Var2 = ((ra8) obj4).x;
                ca8 ca8Var = xa8Var2.S0;
                if (((Boolean) obj).booleanValue()) {
                    storyItem.pinned = z;
                    i = 2131623980;
                    int i5 = 2131623990;
                    if (xa8Var2.s1) {
                        p31 p31Var2 = new p31(ca8Var, d73Var);
                        if (z) {
                            M0 = ve6.M0(2131744228, null);
                        } else {
                            i5 = 2131623980;
                            M0 = ve6.M0(2131744376, null);
                        }
                        p31Var2.Q(i5, 36, M0).j();
                        return;
                    } else if (z) {
                        new p31(ca8Var, d73Var).I(2131623990, ve6.M0(2131744230, null), ve6.M0(2131744229, null)).j();
                        return;
                    } else {
                        p31Var = new p31(ca8Var, d73Var);
                        i2 = 2131744100;
                    }
                } else {
                    p31Var = new p31(ca8Var, d73Var);
                    i = 2131624012;
                    i2 = 2131743526;
                }
                et2.u(null, i2, p31Var, i, 36);
                return;
        }
    }

    public lw1(ra8 ra8Var, TL_stories.StoryItem storyItem, boolean z, d73 d73Var) {
        this.c = ra8Var;
        this.d = storyItem;
        this.b = z;
        this.e = d73Var;
    }

    public lw1(ChatActivityEnterView chatActivityEnterView, hd hdVar, TLRPC.User user, boolean z) {
        this.c = chatActivityEnterView;
        this.d = hdVar;
        this.e = user;
        this.b = z;
    }
}
