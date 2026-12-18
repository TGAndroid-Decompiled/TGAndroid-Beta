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
public final class ay1 implements yvc {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public ay1(bl8 bl8Var, boolean z, vk9 vk9Var, View view) {
        this.a = (byte) 2;
        this.c = bl8Var;
        this.b = z;
        this.d = vk9Var;
        this.e = view;
    }

    @Override
    public final void a(Object obj) {
        rk9 rk9Var;
        TLRPC.Document document;
        d51 d51Var;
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
                float f = ChatActivityEnterView.j9;
                ((ee) obj3).dismiss();
                u75 u75Var = new u75(chatActivityEnterView.getContext(), chatActivityEnterView.U, ((TLRPC.User) obj2).id, np0.d(np0.c(1, (List) obj)), null);
                u75Var.V0(z);
                u75Var.show();
                return;
            case 1:
                LaunchActivity launchActivity = (LaunchActivity) obj4;
                k21 k21Var = (k21) obj3;
                int[] iArr = (int[]) obj2;
                Long l = (Long) obj;
                String str = LaunchActivity.G1;
                if (k21Var != null) {
                    k21Var.b();
                }
                if (l != null) {
                    tLObject = ep7.s1(launchActivity.S).b2(l.longValue());
                }
                if (tLObject == null) {
                    e Q = LaunchActivity.Q();
                    if (Q != null && (Q instanceof zw1)) {
                        ((zw1) Q).Xb();
                        return;
                    }
                    return;
                }
                u75 u75Var2 = new u75(launchActivity, iArr[0], l.longValue(), null, null);
                if (z) {
                    u75Var2.o2 = true;
                    u75Var2.S1.O(false);
                }
                u75Var2.show();
                return;
            case 2:
                bl8 bl8Var = (bl8) obj4;
                vk9 vk9Var = (vk9) obj3;
                View view = (View) obj2;
                Long l2 = (Long) obj;
                xl8 xl8Var = bl8Var.a;
                if (z && vk9Var.f != null) {
                    try {
                        xl8Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    rk9Var = new rk9(view.getContext(), null, xl8Var.J1, null, view, xl8Var.getMeasuredWidth() / 2.0f, xl8Var.getMeasuredHeight() / 2.0f, vk9Var, xl8Var.g2, 0, true);
                } else {
                    rk9Var = new rk9(view.getContext(), null, xl8Var.J1, null, view, xl8Var.getMeasuredWidth() / 2.0f, xl8Var.getMeasuredHeight() / 2.0f, vk9Var, xl8Var.g2, 2, true);
                    vk9Var = vk9Var;
                }
                rk9.B = rk9Var;
                ok9 ok9Var = rk9Var.i;
                ok9Var.setTag(2131296593, 1);
                xl8Var.addView(ok9Var);
                wl8 wl8Var = xl8Var.s1;
                rk9Var.s = true;
                rk9Var.y = System.currentTimeMillis();
                String str2 = vk9Var.f;
                int i3 = xl8Var.g2;
                if (str2 != null) {
                    document = l47.d0(i3).V(vk9Var.f);
                    loa a = loa.a(xl8Var.f1, vk9Var.f);
                    a.H = wl8Var.a;
                    a.S = l2.longValue();
                    noa.B(xl8Var.g2).q0(a);
                } else {
                    TLRPC.Document e = rm.e(i3, vk9Var.g);
                    String V = ug7.V(e, null, null);
                    if (V == null) {
                        if (xl8Var.J1.getReactionsWindow() != null) {
                            xl8Var.J1.getReactionsWindow().e();
                        }
                        xl8Var.c0();
                        return;
                    }
                    loa a2 = loa.a(xl8Var.f1, V);
                    a2.w = new ArrayList();
                    TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = new TLRPC.TL_messageEntityCustomEmoji();
                    tL_messageEntityCustomEmoji.document_id = vk9Var.g;
                    tL_messageEntityCustomEmoji.offset = 0;
                    tL_messageEntityCustomEmoji.length = V.length();
                    a2.w.add(tL_messageEntityCustomEmoji);
                    a2.H = wl8Var.a;
                    a2.S = l2.longValue();
                    noa.B(xl8Var.g2).q0(a2);
                    document = e;
                }
                if (l2.longValue() <= 0) {
                    w41 r = new d51(xl8Var.G0, xl8Var.f0).r(document, on6.M0(2131745995, null), on6.M0(2131743071, null), new p88(bl8Var, (byte) 17));
                    r.j = 5000;
                    r.j();
                }
                if (xl8Var.J1.getReactionsWindow() != null) {
                    xl8Var.J1.getReactionsWindow().e();
                }
                xl8Var.c0();
                return;
            default:
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj3;
                y93 y93Var = (y93) obj2;
                xl8 xl8Var2 = ((sl8) obj4).x;
                el8 el8Var = xl8Var2.G0;
                if (((Boolean) obj).booleanValue()) {
                    storyItem.pinned = z;
                    i = 2131623980;
                    int i4 = 2131623990;
                    if (xl8Var2.g1) {
                        d51 d51Var2 = new d51(el8Var, y93Var);
                        if (z) {
                            M0 = on6.M0(2131744103, null);
                        } else {
                            i4 = 2131623980;
                            M0 = on6.M0(2131744251, null);
                        }
                        d51Var2.Q(i4, 36, M0).j();
                        return;
                    } else if (z) {
                        new d51(el8Var, y93Var).I(2131623990, on6.M0(2131744105, null), on6.M0(2131744104, null)).j();
                        return;
                    } else {
                        d51Var = new d51(el8Var, y93Var);
                        i2 = 2131743975;
                    }
                } else {
                    d51Var = new d51(el8Var, y93Var);
                    i = 2131624012;
                    i2 = 2131743401;
                }
                xv2.v(null, i2, d51Var, i, 36);
                return;
        }
    }

    public ay1(sl8 sl8Var, TL_stories.StoryItem storyItem, boolean z, y93 y93Var) {
        this.a = (byte) 3;
        this.c = sl8Var;
        this.d = storyItem;
        this.b = z;
        this.e = y93Var;
    }

    public ay1(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }
}
