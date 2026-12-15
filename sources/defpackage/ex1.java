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
public final class ex1 implements cnc {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public ex1(ke8 ke8Var, boolean z, ae9 ae9Var, View view) {
        this.a = (byte) 2;
        this.c = ke8Var;
        this.b = z;
        this.d = ae9Var;
        this.e = view;
    }

    @Override
    public final void a(Object obj) {
        wd9 wd9Var;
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
                s35 s35Var = new s35(chatActivityEnterView.getContext(), chatActivityEnterView.R, ((TLRPC.User) obj2).id, xo0.d(xo0.c(1, (List) obj)), null);
                s35Var.V0(z);
                s35Var.show();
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
                    tLObject = oj7.s1(launchActivity.P).b2(l.longValue());
                }
                if (tLObject == null) {
                    e Q = LaunchActivity.Q();
                    if (Q != null && (Q instanceof gw1)) {
                        ((gw1) Q).Pb();
                        return;
                    }
                    return;
                }
                s35 s35Var2 = new s35(launchActivity, iArr[0], l.longValue(), null, null);
                if (z) {
                    s35Var2.l2 = true;
                    s35Var2.P1.O(false);
                }
                s35Var2.show();
                return;
            case 2:
                ke8 ke8Var = (ke8) obj4;
                ae9 ae9Var = (ae9) obj3;
                View view = (View) obj2;
                Long l2 = (Long) obj;
                hf8 hf8Var = ke8Var.a;
                if (z && ae9Var.f != null) {
                    try {
                        hf8Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    wd9Var = new wd9(view.getContext(), null, hf8Var.G1, null, view, hf8Var.getMeasuredWidth() / 2.0f, hf8Var.getMeasuredHeight() / 2.0f, ae9Var, hf8Var.d2, 0, true);
                } else {
                    wd9Var = new wd9(view.getContext(), null, hf8Var.G1, null, view, hf8Var.getMeasuredWidth() / 2.0f, hf8Var.getMeasuredHeight() / 2.0f, ae9Var, hf8Var.d2, 2, true);
                    ae9Var = ae9Var;
                }
                wd9.B = wd9Var;
                td9 td9Var = wd9Var.i;
                td9Var.setTag(2131296593, 1);
                hf8Var.addView(td9Var);
                gf8 gf8Var = hf8Var.p1;
                wd9Var.s = true;
                wd9Var.y = System.currentTimeMillis();
                String str2 = ae9Var.f;
                int i4 = hf8Var.d2;
                if (str2 != null) {
                    document = sy6.d0(i4).V(ae9Var.f);
                    rga a = rga.a(hf8Var.c1, ae9Var.f);
                    a.H = gf8Var.a;
                    a.S = l2.longValue();
                    tga.B(hf8Var.d2).q0(a);
                } else {
                    TLRPC.Document e = qm.e(i4, ae9Var.g);
                    String V = db7.V(e, null, null);
                    if (V == null) {
                        if (hf8Var.G1.getReactionsWindow() != null) {
                            hf8Var.G1.getReactionsWindow().e();
                        }
                        hf8Var.c0();
                        return;
                    }
                    rga a2 = rga.a(hf8Var.c1, V);
                    a2.w = new ArrayList();
                    TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = new TLRPC.TL_messageEntityCustomEmoji();
                    tL_messageEntityCustomEmoji.document_id = ae9Var.g;
                    tL_messageEntityCustomEmoji.offset = 0;
                    tL_messageEntityCustomEmoji.length = V.length();
                    a2.w.add(tL_messageEntityCustomEmoji);
                    a2.H = gf8Var.a;
                    a2.S = l2.longValue();
                    tga.B(hf8Var.d2).q0(a2);
                    document = e;
                }
                if (l2.longValue() <= 0) {
                    e41 r = new m41(hf8Var.D0, hf8Var.c0).r(document, ki6.M0(2131746031, null), ki6.M0(2131743107, null), new j28(ke8Var, (byte) 16));
                    r.j = 5000;
                    r.j();
                }
                if (hf8Var.G1.getReactionsWindow() != null) {
                    hf8Var.G1.getReactionsWindow().e();
                }
                hf8Var.c0();
                return;
            default:
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj3;
                s83 s83Var = (s83) obj2;
                hf8 hf8Var2 = ((cf8) obj4).x;
                ne8 ne8Var = hf8Var2.D0;
                if (((Boolean) obj).booleanValue()) {
                    storyItem.pinned = z;
                    i = 2131623980;
                    int i5 = 2131623990;
                    if (hf8Var2.d1) {
                        m41 m41Var2 = new m41(ne8Var, s83Var);
                        if (z) {
                            M0 = ki6.M0(2131744139, null);
                        } else {
                            i5 = 2131623980;
                            M0 = ki6.M0(2131744287, null);
                        }
                        m41Var2.Q(i5, 36, M0).j();
                        return;
                    } else if (z) {
                        new m41(ne8Var, s83Var).I(2131623990, ki6.M0(2131744141, null), ki6.M0(2131744140, null)).j();
                        return;
                    } else {
                        m41Var = new m41(ne8Var, s83Var);
                        i2 = 2131744011;
                    }
                } else {
                    m41Var = new m41(ne8Var, s83Var);
                    i = 2131624012;
                    i2 = 2131743437;
                }
                zu2.u(null, i2, m41Var, i, 36);
                return;
        }
    }

    public ex1(cf8 cf8Var, TL_stories.StoryItem storyItem, boolean z, s83 s83Var) {
        this.a = (byte) 3;
        this.c = cf8Var;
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
