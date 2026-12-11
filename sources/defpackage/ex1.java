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
public final class ex1 implements xkc {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public ex1(cd8 cd8Var, boolean z, sc9 sc9Var, View view) {
        this.a = (byte) 2;
        this.c = cd8Var;
        this.b = z;
        this.d = sc9Var;
        this.e = view;
    }

    @Override
    public final void a(Object obj) {
        oc9 oc9Var;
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
                int i3 = ChatActivityEnterView.W7;
                ((ce) obj3).dismiss();
                a35 a35Var = new a35(chatActivityEnterView.getContext(), chatActivityEnterView.R, ((TLRPC.User) obj2).id, xo0.d(xo0.c(1, (List) obj)), null);
                a35Var.V0(z);
                a35Var.show();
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
                    tLObject = li7.s1(launchActivity.P).b2(l.longValue());
                }
                if (tLObject == null) {
                    e Q = LaunchActivity.Q();
                    if (Q != null && (Q instanceof hw1)) {
                        ((hw1) Q).Sb();
                        return;
                    }
                    return;
                }
                a35 a35Var2 = new a35(launchActivity, iArr[0], l.longValue(), null, null);
                if (z) {
                    a35Var2.l2 = true;
                    a35Var2.P1.O(false);
                }
                a35Var2.show();
                return;
            case 2:
                cd8 cd8Var = (cd8) obj4;
                sc9 sc9Var = (sc9) obj3;
                View view = (View) obj2;
                Long l2 = (Long) obj;
                zd8 zd8Var = cd8Var.a;
                if (z && sc9Var.f != null) {
                    try {
                        zd8Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    oc9Var = new oc9(view.getContext(), null, zd8Var.F1, null, view, zd8Var.getMeasuredWidth() / 2.0f, zd8Var.getMeasuredHeight() / 2.0f, sc9Var, zd8Var.c2, 0, true);
                } else {
                    oc9Var = new oc9(view.getContext(), null, zd8Var.F1, null, view, zd8Var.getMeasuredWidth() / 2.0f, zd8Var.getMeasuredHeight() / 2.0f, sc9Var, zd8Var.c2, 2, true);
                    sc9Var = sc9Var;
                }
                oc9.B = oc9Var;
                lc9 lc9Var = oc9Var.i;
                lc9Var.setTag(2131296593, 1);
                zd8Var.addView(lc9Var);
                yd8 yd8Var = zd8Var.o1;
                oc9Var.s = true;
                oc9Var.y = System.currentTimeMillis();
                String str2 = sc9Var.f;
                int i4 = zd8Var.c2;
                if (str2 != null) {
                    document = rx6.d0(i4).V(sc9Var.f);
                    gfa a = gfa.a(zd8Var.b1, sc9Var.f);
                    a.H = yd8Var.a;
                    a.Q = l2.longValue();
                    ifa.B(zd8Var.c2).q0(a);
                } else {
                    TLRPC.Document e = pm.e(i4, sc9Var.g);
                    String V = ca7.V(e, null, null);
                    if (V == null) {
                        if (zd8Var.F1.getReactionsWindow() != null) {
                            zd8Var.F1.getReactionsWindow().e();
                        }
                        zd8Var.c0();
                        return;
                    }
                    gfa a2 = gfa.a(zd8Var.b1, V);
                    a2.w = new ArrayList();
                    TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = new TLRPC.TL_messageEntityCustomEmoji();
                    tL_messageEntityCustomEmoji.document_id = sc9Var.g;
                    tL_messageEntityCustomEmoji.offset = 0;
                    tL_messageEntityCustomEmoji.length = V.length();
                    a2.w.add(tL_messageEntityCustomEmoji);
                    a2.H = yd8Var.a;
                    a2.Q = l2.longValue();
                    ifa.B(zd8Var.c2).q0(a2);
                    document = e;
                }
                if (l2.longValue() <= 0) {
                    e41 r = new m41(zd8Var.C0, zd8Var.b0).r(document, jh6.M0(2131746047, null), jh6.M0(2131743123, null), new w48(cd8Var, (byte) 13));
                    r.j = 5000;
                    r.j();
                }
                if (zd8Var.F1.getReactionsWindow() != null) {
                    zd8Var.F1.getReactionsWindow().e();
                }
                zd8Var.c0();
                return;
            default:
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj3;
                e83 e83Var = (e83) obj2;
                zd8 zd8Var2 = ((ud8) obj4).x;
                fd8 fd8Var = zd8Var2.C0;
                if (((Boolean) obj).booleanValue()) {
                    storyItem.pinned = z;
                    i = 2131623980;
                    int i5 = 2131623990;
                    if (zd8Var2.c1) {
                        m41 m41Var2 = new m41(fd8Var, e83Var);
                        if (z) {
                            M0 = jh6.M0(2131744155, null);
                        } else {
                            i5 = 2131623980;
                            M0 = jh6.M0(2131744303, null);
                        }
                        m41Var2.Q(i5, 36, M0).j();
                        return;
                    } else if (z) {
                        new m41(fd8Var, e83Var).I(2131623990, jh6.M0(2131744157, null), jh6.M0(2131744156, null)).j();
                        return;
                    } else {
                        m41Var = new m41(fd8Var, e83Var);
                        i2 = 2131744027;
                    }
                } else {
                    m41Var = new m41(fd8Var, e83Var);
                    i = 2131624012;
                    i2 = 2131743453;
                }
                ku2.u(null, i2, m41Var, i, 36);
                return;
        }
    }

    public ex1(ud8 ud8Var, TL_stories.StoryItem storyItem, boolean z, e83 e83Var) {
        this.a = (byte) 3;
        this.c = ud8Var;
        this.d = storyItem;
        this.b = z;
        this.e = e83Var;
    }

    public ex1(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }
}
