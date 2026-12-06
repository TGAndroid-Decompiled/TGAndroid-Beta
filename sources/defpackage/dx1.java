package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class dx1 implements mkc {
    public final byte a = 1;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public dx1(gc8 gc8Var, boolean z, wb9 wb9Var, View view) {
        this.c = gc8Var;
        this.b = z;
        this.d = wb9Var;
        this.e = view;
    }

    @Override
    public final void a(Object obj) {
        sb9 sb9Var;
        TLRPC.Document e;
        h41 h41Var;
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
                ((wd) obj3).dismiss();
                w15 w15Var = new w15(chatActivityEnterView.getContext(), chatActivityEnterView.R, ((TLRPC.User) obj2).id, ro0.d(ro0.c(1, (List) obj)), null);
                w15Var.V0(z);
                w15Var.show();
                return;
            case 1:
                gc8 gc8Var = (gc8) obj4;
                wb9 wb9Var = (wb9) obj3;
                View view = (View) obj2;
                Long l = (Long) obj;
                dd8 dd8Var = gc8Var.a;
                if (z && wb9Var.f != null) {
                    try {
                        dd8Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    sb9Var = new sb9(view.getContext(), null, dd8Var.F1, null, view, dd8Var.getMeasuredWidth() / 2.0f, dd8Var.getMeasuredHeight() / 2.0f, wb9Var, dd8Var.c2, 0, true);
                } else {
                    sb9Var = new sb9(view.getContext(), null, dd8Var.F1, null, view, dd8Var.getMeasuredWidth() / 2.0f, dd8Var.getMeasuredHeight() / 2.0f, wb9Var, dd8Var.c2, 2, true);
                }
                sb9.B = sb9Var;
                pb9 pb9Var = sb9Var.i;
                pb9Var.setTag(2131296593, 1);
                dd8Var.addView(pb9Var);
                cd8 cd8Var = dd8Var.o1;
                sb9Var.s = true;
                sb9Var.y = System.currentTimeMillis();
                String str = wb9Var.f;
                int i4 = dd8Var.c2;
                if (str != null) {
                    e = yw6.d0(i4).V(wb9Var.f);
                    tea a = tea.a(dd8Var.b1, wb9Var.f);
                    a.H = cd8Var.a;
                    a.Q = l.longValue();
                    vea.B(dd8Var.c2).q0(a);
                } else {
                    e = jm.e(i4, wb9Var.g);
                    String V = k97.V(e, null, null);
                    if (V == null) {
                        if (dd8Var.F1.getReactionsWindow() != null) {
                            dd8Var.F1.getReactionsWindow().e();
                        }
                        dd8Var.c0();
                        return;
                    }
                    tea a2 = tea.a(dd8Var.b1, V);
                    a2.w = new ArrayList();
                    TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = new TLRPC.TL_messageEntityCustomEmoji();
                    tL_messageEntityCustomEmoji.document_id = wb9Var.g;
                    tL_messageEntityCustomEmoji.offset = 0;
                    tL_messageEntityCustomEmoji.length = V.length();
                    a2.w.add(tL_messageEntityCustomEmoji);
                    a2.H = cd8Var.a;
                    a2.Q = l.longValue();
                    vea.B(dd8Var.c2).q0(a2);
                }
                if (l.longValue() <= 0) {
                    z31 r = new h41(dd8Var.C0, dd8Var.b0).r(e, fg6.M0(2131746064, null), fg6.M0(2131743146, null), new k58(gc8Var, (byte) 11));
                    r.j = 5000;
                    r.j();
                }
                if (dd8Var.F1.getReactionsWindow() != null) {
                    dd8Var.F1.getReactionsWindow().e();
                }
                dd8Var.c0();
                return;
            default:
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj3;
                b83 b83Var = (b83) obj2;
                dd8 dd8Var2 = ((yc8) obj4).x;
                kc8 kc8Var = dd8Var2.C0;
                if (((Boolean) obj).booleanValue()) {
                    storyItem.pinned = z;
                    i = 2131623980;
                    int i5 = 2131623990;
                    if (dd8Var2.c1) {
                        h41 h41Var2 = new h41(kc8Var, b83Var);
                        if (z) {
                            M0 = fg6.M0(2131744178, null);
                        } else {
                            i5 = 2131623980;
                            M0 = fg6.M0(2131744326, null);
                        }
                        h41Var2.Q(i5, 36, M0).j();
                        return;
                    } else if (z) {
                        new h41(kc8Var, b83Var).I(2131623990, fg6.M0(2131744180, null), fg6.M0(2131744179, null)).j();
                        return;
                    } else {
                        h41Var = new h41(kc8Var, b83Var);
                        i2 = 2131744050;
                    }
                } else {
                    h41Var = new h41(kc8Var, b83Var);
                    i = 2131624012;
                    i2 = 2131743476;
                }
                gu2.u(null, i2, h41Var, i, 36);
                return;
        }
    }

    public dx1(yc8 yc8Var, TL_stories.StoryItem storyItem, boolean z, b83 b83Var) {
        this.c = yc8Var;
        this.d = storyItem;
        this.b = z;
        this.e = b83Var;
    }

    public dx1(ChatActivityEnterView chatActivityEnterView, wd wdVar, TLRPC.User user, boolean z) {
        this.c = chatActivityEnterView;
        this.d = wdVar;
        this.e = user;
        this.b = z;
    }
}
