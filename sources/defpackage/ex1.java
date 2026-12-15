package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;
public final class ex1 implements xmc {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public ex1(he8 he8Var, boolean z, xd9 xd9Var, View view) {
        this.a = (byte) 2;
        this.c = he8Var;
        this.b = z;
        this.d = xd9Var;
        this.e = view;
    }

    @Override
    public final void a(Object obj) {
        td9 td9Var;
        TLRPC.Document document;
        m41 m41Var;
        int i;
        int i2;
        String M0;
        byte b = this.a;
        TLObject tLObject = null;
        Object obj2 = this.e;
        boolean z = this.b;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj4;
                int i3 = ChatActivityEnterView.U7;
                ((de) obj3).dismiss();
                p35 p35Var = new p35(chatActivityEnterView.getContext(), chatActivityEnterView.R, ((TLRPC.User) obj2).id, xo0.d(xo0.c(1, (List) obj)), null);
                p35Var.V0(z);
                p35Var.show();
                return;
            case 1:
                LaunchActivity launchActivity = (LaunchActivity) obj4;
                u11 u11Var = (u11) obj3;
                int[] iArr = (int[]) obj2;
                Long l = (Long) obj;
                String str = LaunchActivity.D1;
                if (u11Var != null) {
                    u11Var.b();
                }
                if (l != null) {
                    tLObject = lj7.s1(launchActivity.P).b2(l.longValue());
                }
                if (tLObject == null) {
                    e Q = LaunchActivity.Q();
                    if (Q != null && (Q instanceof gw1)) {
                        ((gw1) Q).Pb();
                        return;
                    }
                    return;
                }
                p35 p35Var2 = new p35(launchActivity, iArr[0], l.longValue(), null, null);
                if (z) {
                    p35Var2.l2 = true;
                    p35Var2.P1.O(false);
                }
                p35Var2.show();
                return;
            case 2:
                he8 he8Var = (he8) obj4;
                xd9 xd9Var = (xd9) obj3;
                View view = (View) obj2;
                Long l2 = (Long) obj;
                ef8 ef8Var = he8Var.a;
                if (z && xd9Var.f != null) {
                    try {
                        ef8Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    td9Var = new td9(view.getContext(), null, ef8Var.G1, null, view, ef8Var.getMeasuredWidth() / 2.0f, ef8Var.getMeasuredHeight() / 2.0f, xd9Var, ef8Var.d2, 0, true);
                } else {
                    td9Var = new td9(view.getContext(), null, ef8Var.G1, null, view, ef8Var.getMeasuredWidth() / 2.0f, ef8Var.getMeasuredHeight() / 2.0f, xd9Var, ef8Var.d2, 2, true);
                    xd9Var = xd9Var;
                }
                td9.B = td9Var;
                qd9 qd9Var = td9Var.i;
                qd9Var.setTag(2131296593, 1);
                ef8Var.addView(qd9Var);
                df8 df8Var = ef8Var.p1;
                td9Var.s = true;
                td9Var.y = System.currentTimeMillis();
                String str2 = xd9Var.f;
                int i4 = ef8Var.d2;
                if (str2 != null) {
                    document = py6.d0(i4).V(xd9Var.f);
                    oga a = oga.a(ef8Var.c1, xd9Var.f);
                    a.H = df8Var.a;
                    a.S = l2.longValue();
                    qga.B(ef8Var.d2).q0(a);
                } else {
                    TLRPC.Document e = qm.e(i4, xd9Var.g);
                    String V = ab7.V(e, null, null);
                    if (V == null) {
                        if (ef8Var.G1.getReactionsWindow() != null) {
                            ef8Var.G1.getReactionsWindow().e();
                        }
                        ef8Var.c0();
                        return;
                    }
                    oga a2 = oga.a(ef8Var.c1, V);
                    a2.w = new ArrayList();
                    TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = new TLRPC.TL_messageEntityCustomEmoji();
                    tL_messageEntityCustomEmoji.document_id = xd9Var.g;
                    tL_messageEntityCustomEmoji.offset = 0;
                    tL_messageEntityCustomEmoji.length = V.length();
                    a2.w.add(tL_messageEntityCustomEmoji);
                    a2.H = df8Var.a;
                    a2.S = l2.longValue();
                    qga.B(ef8Var.d2).q0(a2);
                    document = e;
                }
                if (l2.longValue() <= 0) {
                    e41 r = new m41(ef8Var.D0, ef8Var.c0).r(document, hi6.M0(2131746031, null), hi6.M0(2131743107, null), new i38(he8Var, (byte) 15));
                    r.j = 5000;
                    r.j();
                }
                if (ef8Var.G1.getReactionsWindow() != null) {
                    ef8Var.G1.getReactionsWindow().e();
                }
                ef8Var.c0();
                return;
            default:
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj3;
                s83 s83Var = (s83) obj2;
                ef8 ef8Var2 = ((ze8) obj4).x;
                ke8 ke8Var = ef8Var2.D0;
                if (((Boolean) obj).booleanValue()) {
                    storyItem.pinned = z;
                    i = 2131623980;
                    int i5 = 2131623990;
                    if (ef8Var2.d1) {
                        m41 m41Var2 = new m41(ke8Var, s83Var);
                        if (z) {
                            M0 = hi6.M0(2131744139, null);
                        } else {
                            i5 = 2131623980;
                            M0 = hi6.M0(2131744287, null);
                        }
                        m41Var2.Q(i5, 36, M0).j();
                        return;
                    } else if (z) {
                        new m41(ke8Var, s83Var).I(2131623990, hi6.M0(2131744141, null), hi6.M0(2131744140, null)).j();
                        return;
                    } else {
                        m41Var = new m41(ke8Var, s83Var);
                        i2 = 2131744011;
                    }
                } else {
                    m41Var = new m41(ke8Var, s83Var);
                    i = 2131624012;
                    i2 = 2131743437;
                }
                zu2.u(null, i2, m41Var, i, 36);
                return;
        }
    }

    public ex1(ze8 ze8Var, TL_stories.StoryItem storyItem, boolean z, s83 s83Var) {
        this.a = (byte) 3;
        this.c = ze8Var;
        this.d = storyItem;
        this.b = z;
        this.e = s83Var;
    }

    public ex1(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }
}
