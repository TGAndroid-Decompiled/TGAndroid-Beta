package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class lw1 implements phc {
    public final byte a = 2;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public lw1(w98 w98Var, boolean z, k99 k99Var, View view) {
        this.c = w98Var;
        this.b = z;
        this.d = k99Var;
        this.e = view;
    }

    @Override
    public final void a(Object obj) {
        g99 g99Var;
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
                m05 m05Var = new m05(chatActivityEnterView.getContext(), chatActivityEnterView.R, ((TLRPC.User) obj2).id, zn0.d(zn0.c(1, (List) obj)), null);
                m05Var.V0(z);
                m05Var.show();
                return;
            case 1:
                w98 w98Var = (w98) obj4;
                k99 k99Var = (k99) obj3;
                View view = (View) obj2;
                Long l = (Long) obj;
                ua8 ua8Var = w98Var.a;
                if (z && k99Var.f != null) {
                    try {
                        ua8Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    g99Var = new g99(view.getContext(), null, ua8Var.V1, null, view, ua8Var.getMeasuredWidth() / 2.0f, ua8Var.getMeasuredHeight() / 2.0f, k99Var, ua8Var.s2, 0, true);
                } else {
                    g99Var = new g99(view.getContext(), null, ua8Var.V1, null, view, ua8Var.getMeasuredWidth() / 2.0f, ua8Var.getMeasuredHeight() / 2.0f, k99Var, ua8Var.s2, 2, true);
                }
                g99.B = g99Var;
                d99 d99Var = g99Var.i;
                d99Var.setTag(2131296593, 1);
                ua8Var.addView(d99Var);
                ta8 ta8Var = ua8Var.E1;
                g99Var.s = true;
                g99Var.y = System.currentTimeMillis();
                String str = k99Var.f;
                int i4 = ua8Var.s2;
                if (str != null) {
                    e = nv6.d0(i4).V(k99Var.f);
                    ica a = ica.a(ua8Var.r1, k99Var.f);
                    a.H = ta8Var.a;
                    a.Q = l.longValue();
                    kca.B(ua8Var.s2).q0(a);
                } else {
                    e = vl.e(i4, k99Var.g);
                    String V = z77.V(e, null, null);
                    if (V == null) {
                        if (ua8Var.V1.getReactionsWindow() != null) {
                            ua8Var.V1.getReactionsWindow().e();
                        }
                        ua8Var.i0();
                        return;
                    }
                    ica a2 = ica.a(ua8Var.r1, V);
                    a2.w = new ArrayList();
                    TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = new TLRPC.TL_messageEntityCustomEmoji();
                    tL_messageEntityCustomEmoji.document_id = k99Var.g;
                    tL_messageEntityCustomEmoji.offset = 0;
                    tL_messageEntityCustomEmoji.length = V.length();
                    a2.w.add(tL_messageEntityCustomEmoji);
                    a2.H = ta8Var.a;
                    a2.Q = l.longValue();
                    kca.B(ua8Var.s2).q0(a2);
                }
                if (l.longValue() <= 0) {
                    h31 r = new p31(ua8Var.S0, ua8Var.r0).r(e, ue6.M0(2131746108, null), ue6.M0(2131743196, null), new b58(w98Var, (byte) 6));
                    r.j = 5000;
                    r.j();
                }
                if (ua8Var.V1.getReactionsWindow() != null) {
                    ua8Var.V1.getReactionsWindow().e();
                }
                ua8Var.i0();
                return;
            default:
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj3;
                d73 d73Var = (d73) obj2;
                ua8 ua8Var2 = ((oa8) obj4).x;
                z98 z98Var = ua8Var2.S0;
                if (((Boolean) obj).booleanValue()) {
                    storyItem.pinned = z;
                    i = 2131623980;
                    int i5 = 2131623990;
                    if (ua8Var2.s1) {
                        p31 p31Var2 = new p31(z98Var, d73Var);
                        if (z) {
                            M0 = ue6.M0(2131744228, null);
                        } else {
                            i5 = 2131623980;
                            M0 = ue6.M0(2131744376, null);
                        }
                        p31Var2.Q(i5, 36, M0).j();
                        return;
                    } else if (z) {
                        new p31(z98Var, d73Var).I(2131623990, ue6.M0(2131744230, null), ue6.M0(2131744229, null)).j();
                        return;
                    } else {
                        p31Var = new p31(z98Var, d73Var);
                        i2 = 2131744100;
                    }
                } else {
                    p31Var = new p31(z98Var, d73Var);
                    i = 2131624012;
                    i2 = 2131743526;
                }
                et2.u(null, i2, p31Var, i, 36);
                return;
        }
    }

    public lw1(oa8 oa8Var, TL_stories.StoryItem storyItem, boolean z, d73 d73Var) {
        this.c = oa8Var;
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
