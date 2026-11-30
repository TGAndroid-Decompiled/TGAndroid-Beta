package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class v3c extends la {
    public final x3c d;

    public v3c(x3c x3cVar) {
        this.d = x3cVar;
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        int i = ub9Var.f;
        if (i == 1 || i == 2 || i == 4) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.d.d.size();
    }

    @Override
    public final int d(int i) {
        return ((w3c) this.d.d.get(i)).a;
    }

    @Override
    public final void t(ub9 ub9Var, int i) {
        long j;
        String M0;
        x3c x3cVar = this.d;
        ArrayList arrayList = x3cVar.d;
        if (((w3c) arrayList.get(i)).a == 2) {
            v1c v1cVar = (v1c) ub9Var.a;
            long j2 = x3cVar.c;
            TLRPC.TL_forumTopic tL_forumTopic = ((w3c) arrayList.get(i)).c;
            de0 de0Var = v1cVar.b;
            boolean z = false;
            up4.q(de0Var, tL_forumTopic, false, false, null);
            if (de0Var != null && de0Var.getImageReceiver() != null && (de0Var.getImageReceiver().t() instanceof tp4)) {
                ((tp4) de0Var.getImageReceiver().t()).a(xrb.w0(null, xrb.c9, false));
            }
            v1cVar.c.setText(tL_forumTopic.title);
            TextView textView = v1cVar.d;
            ef7 s1 = ef7.s1(wec.t0);
            if (s1.getMessagesController().p2(j2, tL_forumTopic.id, null)) {
                int i2 = s1.X3.getInt("notifyuntil_" + ls7.p(j2, j, false), 0);
                if (i2 >= s1.getConnectionsManager().getCurrentTime()) {
                    M0 = xd6.a0("NotificationsMutedForHint", null, 2131747619, xd6.c0(i2));
                } else {
                    M0 = xd6.M0(2131747620, null);
                }
            } else {
                M0 = xd6.M0(2131747575, null);
            }
            textView.setText(M0);
            if (i == arrayList.size() - 1 || ((w3c) arrayList.get(i + 1)).a == 2) {
                z = true;
            }
            v1cVar.a = z;
        }
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        pob pobVar;
        View view = null;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        pob pobVar2 = new pob(viewGroup.getContext());
                        pobVar2.k(xd6.M0(2131747634, null), false);
                        pobVar2.g(-1, xrb.p7);
                        vsb.h(xrb.d6, null, pobVar2);
                        pobVar = pobVar2;
                    }
                    return uv6.h(view, view, -1, -2);
                }
                pobVar = new kga(viewGroup.getContext(), (jl9) null);
            } else {
                Context context = viewGroup.getContext();
                ?? frameLayout = new FrameLayout(context);
                de0 de0Var = new de0(context);
                frameLayout.b = de0Var;
                frameLayout.addView(de0Var, rwe.d(30, 30.0f, 16, 20.0f, 0.0f, 0.0f, 0.0f));
                TextView textView = new TextView(context);
                frameLayout.c = textView;
                se4.x(textView, xrb.G6, null, 1, 16.0f);
                textView.setMaxLines(1);
                frameLayout.addView(textView, rwe.d(-1, -2.0f, 0, 72.0f, 8.0f, 12.0f, 0.0f));
                TextView textView2 = new TextView(context);
                frameLayout.d = textView2;
                vsb.X(textView2, xrb.y6, null);
                textView2.setTextSize(1, 14.0f);
                frameLayout.addView(textView2, rwe.d(-1, -2.0f, 0, 72.0f, 32.0f, 12.0f, 0.0f));
                vsb.h(xrb.d6, null, frameLayout);
                pobVar = frameLayout;
            }
        } else {
            pob pobVar3 = new pob(viewGroup.getContext());
            pobVar3.o(2131232107, xd6.M0(2131747642, null), true);
            pobVar3.g(xrb.v6, xrb.u6);
            vsb.h(xrb.d6, null, pobVar3);
            pobVar = pobVar3;
        }
        view = pobVar;
        return uv6.h(view, view, -1, -2);
    }
}
