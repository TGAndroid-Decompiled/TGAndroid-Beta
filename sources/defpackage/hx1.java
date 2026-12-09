package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class hx1 implements glc {
    public final byte a = 2;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public hx1(ld8 ld8Var, boolean z, bd9 bd9Var, View view) {
        this.c = ld8Var;
        this.b = z;
        this.d = bd9Var;
        this.e = view;
    }

    @Override
    public final void a(Object obj) {
        xc9 xc9Var;
        TLRPC.Document e;
        m41 m41Var;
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
                int i3 = ChatActivityEnterView.W7;
                ((de) obj3).dismiss();
                a35 a35Var = new a35(chatActivityEnterView.getContext(), chatActivityEnterView.R, ((TLRPC.User) obj2).id, wo0.d(wo0.c(1, (List) obj)), null);
                a35Var.V0(z);
                a35Var.show();
                return;
            case 1:
                ld8 ld8Var = (ld8) obj4;
                bd9 bd9Var = (bd9) obj3;
                View view = (View) obj2;
                Long l = (Long) obj;
                ie8 ie8Var = ld8Var.a;
                if (z && bd9Var.f != null) {
                    try {
                        ie8Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    xc9Var = new xc9(view.getContext(), null, ie8Var.F1, null, view, ie8Var.getMeasuredWidth() / 2.0f, ie8Var.getMeasuredHeight() / 2.0f, bd9Var, ie8Var.c2, 0, true);
                } else {
                    xc9Var = new xc9(view.getContext(), null, ie8Var.F1, null, view, ie8Var.getMeasuredWidth() / 2.0f, ie8Var.getMeasuredHeight() / 2.0f, bd9Var, ie8Var.c2, 2, true);
                }
                xc9.B = xc9Var;
                uc9 uc9Var = xc9Var.i;
                uc9Var.setTag(2131296593, 1);
                ie8Var.addView(uc9Var);
                he8 he8Var = ie8Var.o1;
                xc9Var.s = true;
                xc9Var.y = System.currentTimeMillis();
                String str = bd9Var.f;
                int i4 = ie8Var.c2;
                if (str != null) {
                    e = dy6.d0(i4).V(bd9Var.f);
                    ofa a = ofa.a(ie8Var.b1, bd9Var.f);
                    a.H = he8Var.a;
                    a.Q = l.longValue();
                    qfa.B(ie8Var.c2).q0(a);
                } else {
                    e = qm.e(i4, bd9Var.g);
                    String V = pa7.V(e, null, null);
                    if (V == null) {
                        if (ie8Var.F1.getReactionsWindow() != null) {
                            ie8Var.F1.getReactionsWindow().e();
                        }
                        ie8Var.c0();
                        return;
                    }
                    ofa a2 = ofa.a(ie8Var.b1, V);
                    a2.w = new ArrayList();
                    TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = new TLRPC.TL_messageEntityCustomEmoji();
                    tL_messageEntityCustomEmoji.document_id = bd9Var.g;
                    tL_messageEntityCustomEmoji.offset = 0;
                    tL_messageEntityCustomEmoji.length = V.length();
                    a2.w.add(tL_messageEntityCustomEmoji);
                    a2.H = he8Var.a;
                    a2.Q = l.longValue();
                    qfa.B(ie8Var.c2).q0(a2);
                }
                if (l.longValue() <= 0) {
                    e41 r = new m41(ie8Var.C0, ie8Var.b0).r(e, kh6.M0(2131746055, null), kh6.M0(2131743137, null), new o28(ld8Var, (byte) 15));
                    r.j = 5000;
                    r.j();
                }
                if (ie8Var.F1.getReactionsWindow() != null) {
                    ie8Var.F1.getReactionsWindow().e();
                }
                ie8Var.c0();
                return;
            default:
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj3;
                g83 g83Var = (g83) obj2;
                ie8 ie8Var2 = ((de8) obj4).x;
                od8 od8Var = ie8Var2.C0;
                if (((Boolean) obj).booleanValue()) {
                    storyItem.pinned = z;
                    i = 2131623980;
                    int i5 = 2131623990;
                    if (ie8Var2.c1) {
                        m41 m41Var2 = new m41(od8Var, g83Var);
                        if (z) {
                            M0 = kh6.M0(2131744169, null);
                        } else {
                            i5 = 2131623980;
                            M0 = kh6.M0(2131744317, null);
                        }
                        m41Var2.Q(i5, 36, M0).j();
                        return;
                    } else if (z) {
                        new m41(od8Var, g83Var).I(2131623990, kh6.M0(2131744171, null), kh6.M0(2131744170, null)).j();
                        return;
                    } else {
                        m41Var = new m41(od8Var, g83Var);
                        i2 = 2131744041;
                    }
                } else {
                    m41Var = new m41(od8Var, g83Var);
                    i = 2131624012;
                    i2 = 2131743467;
                }
                lu2.u(null, i2, m41Var, i, 36);
                return;
        }
    }

    public hx1(de8 de8Var, TL_stories.StoryItem storyItem, boolean z, g83 g83Var) {
        this.c = de8Var;
        this.d = storyItem;
        this.b = z;
        this.e = g83Var;
    }

    public hx1(ChatActivityEnterView chatActivityEnterView, de deVar, TLRPC.User user, boolean z) {
        this.c = chatActivityEnterView;
        this.d = deVar;
        this.e = user;
        this.b = z;
    }
}
