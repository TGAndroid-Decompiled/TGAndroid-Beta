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
public final class ex1 implements qmc {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public ex1(ee8 ee8Var, boolean z, ud9 ud9Var, View view) {
        this.a = (byte) 2;
        this.c = ee8Var;
        this.b = z;
        this.d = ud9Var;
        this.e = view;
    }

    @Override
    public final void a(Object obj) {
        qd9 qd9Var;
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
                n35 n35Var = new n35(chatActivityEnterView.getContext(), chatActivityEnterView.R, ((TLRPC.User) obj2).id, xo0.d(xo0.c(1, (List) obj)), null);
                n35Var.V0(z);
                n35Var.show();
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
                    tLObject = ij7.s1(launchActivity.P).b2(l.longValue());
                }
                if (tLObject == null) {
                    e Q = LaunchActivity.Q();
                    if (Q != null && (Q instanceof gw1)) {
                        ((gw1) Q).Pb();
                        return;
                    }
                    return;
                }
                n35 n35Var2 = new n35(launchActivity, iArr[0], l.longValue(), null, null);
                if (z) {
                    n35Var2.l2 = true;
                    n35Var2.P1.O(false);
                }
                n35Var2.show();
                return;
            case 2:
                ee8 ee8Var = (ee8) obj4;
                ud9 ud9Var = (ud9) obj3;
                View view = (View) obj2;
                Long l2 = (Long) obj;
                bf8 bf8Var = ee8Var.a;
                if (z && ud9Var.f != null) {
                    try {
                        bf8Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    qd9Var = new qd9(view.getContext(), null, bf8Var.G1, null, view, bf8Var.getMeasuredWidth() / 2.0f, bf8Var.getMeasuredHeight() / 2.0f, ud9Var, bf8Var.d2, 0, true);
                } else {
                    qd9Var = new qd9(view.getContext(), null, bf8Var.G1, null, view, bf8Var.getMeasuredWidth() / 2.0f, bf8Var.getMeasuredHeight() / 2.0f, ud9Var, bf8Var.d2, 2, true);
                    ud9Var = ud9Var;
                }
                qd9.B = qd9Var;
                nd9 nd9Var = qd9Var.i;
                nd9Var.setTag(2131296593, 1);
                bf8Var.addView(nd9Var);
                af8 af8Var = bf8Var.p1;
                qd9Var.s = true;
                qd9Var.y = System.currentTimeMillis();
                String str2 = ud9Var.f;
                int i4 = bf8Var.d2;
                if (str2 != null) {
                    document = my6.d0(i4).V(ud9Var.f);
                    lga a = lga.a(bf8Var.c1, ud9Var.f);
                    a.H = af8Var.a;
                    a.S = l2.longValue();
                    nga.B(bf8Var.d2).q0(a);
                } else {
                    TLRPC.Document e = qm.e(i4, ud9Var.g);
                    String V = xa7.V(e, null, null);
                    if (V == null) {
                        if (bf8Var.G1.getReactionsWindow() != null) {
                            bf8Var.G1.getReactionsWindow().e();
                        }
                        bf8Var.c0();
                        return;
                    }
                    lga a2 = lga.a(bf8Var.c1, V);
                    a2.w = new ArrayList();
                    TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = new TLRPC.TL_messageEntityCustomEmoji();
                    tL_messageEntityCustomEmoji.document_id = ud9Var.g;
                    tL_messageEntityCustomEmoji.offset = 0;
                    tL_messageEntityCustomEmoji.length = V.length();
                    a2.w.add(tL_messageEntityCustomEmoji);
                    a2.H = af8Var.a;
                    a2.S = l2.longValue();
                    nga.B(bf8Var.d2).q0(a2);
                    document = e;
                }
                if (l2.longValue() <= 0) {
                    e41 r = new m41(bf8Var.D0, bf8Var.c0).r(document, fi6.M0(2131746031, null), fi6.M0(2131743107, null), new e38(ee8Var, (byte) 15));
                    r.j = 5000;
                    r.j();
                }
                if (bf8Var.G1.getReactionsWindow() != null) {
                    bf8Var.G1.getReactionsWindow().e();
                }
                bf8Var.c0();
                return;
            default:
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj3;
                s83 s83Var = (s83) obj2;
                bf8 bf8Var2 = ((we8) obj4).x;
                he8 he8Var = bf8Var2.D0;
                if (((Boolean) obj).booleanValue()) {
                    storyItem.pinned = z;
                    i = 2131623980;
                    int i5 = 2131623990;
                    if (bf8Var2.d1) {
                        m41 m41Var2 = new m41(he8Var, s83Var);
                        if (z) {
                            M0 = fi6.M0(2131744139, null);
                        } else {
                            i5 = 2131623980;
                            M0 = fi6.M0(2131744287, null);
                        }
                        m41Var2.Q(i5, 36, M0).j();
                        return;
                    } else if (z) {
                        new m41(he8Var, s83Var).I(2131623990, fi6.M0(2131744141, null), fi6.M0(2131744140, null)).j();
                        return;
                    } else {
                        m41Var = new m41(he8Var, s83Var);
                        i2 = 2131744011;
                    }
                } else {
                    m41Var = new m41(he8Var, s83Var);
                    i = 2131624012;
                    i2 = 2131743437;
                }
                zu2.u(null, i2, m41Var, i, 36);
                return;
        }
    }

    public ex1(we8 we8Var, TL_stories.StoryItem storyItem, boolean z, s83 s83Var) {
        this.a = (byte) 3;
        this.c = we8Var;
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
