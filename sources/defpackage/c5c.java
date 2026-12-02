package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class c5c extends ka {
    public final e5c d;

    public c5c(e5c e5cVar) {
        this.d = e5cVar;
    }

    @Override
    public final boolean D(zc9 zc9Var) {
        int i = zc9Var.f;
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
        return ((d5c) this.d.d.get(i)).a;
    }

    @Override
    public final void t(zc9 zc9Var, int i) {
        long j;
        String M0;
        e5c e5cVar = this.d;
        ArrayList arrayList = e5cVar.d;
        if (((d5c) arrayList.get(i)).a == 2) {
            e3c e3cVar = (e3c) zc9Var.a;
            long j2 = e5cVar.c;
            TLRPC.TL_forumTopic tL_forumTopic = ((d5c) arrayList.get(i)).c;
            ne0 ne0Var = e3cVar.b;
            boolean z = false;
            qq4.q(ne0Var, tL_forumTopic, false, false, null);
            if (ne0Var != null && ne0Var.getImageReceiver() != null && (ne0Var.getImageReceiver().t() instanceof pq4)) {
                ((pq4) ne0Var.getImageReceiver().t()).a(etb.w0(null, etb.c9, false));
            }
            e3cVar.c.setText(tL_forumTopic.title);
            TextView textView = e3cVar.d;
            fg7 s1 = fg7.s1(dgc.t0);
            if (s1.getMessagesController().p2(j2, tL_forumTopic.id, null)) {
                int i2 = s1.X3.getInt("notifyuntil_" + pt7.p(j2, j, false), 0);
                if (i2 >= s1.getConnectionsManager().getCurrentTime()) {
                    M0 = ue6.a0("NotificationsMutedForHint", null, 2131747614, ue6.c0(i2));
                } else {
                    M0 = ue6.M0(2131747615, null);
                }
            } else {
                M0 = ue6.M0(2131747570, null);
            }
            textView.setText(M0);
            if (i == arrayList.size() - 1 || ((d5c) arrayList.get(i + 1)).a == 2) {
                z = true;
            }
            e3cVar.a = z;
        }
    }

    @Override
    public final zc9 x(ViewGroup viewGroup, int i) {
        xpb xpbVar;
        View view = null;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        xpb xpbVar2 = new xpb(viewGroup.getContext());
                        xpbVar2.k(ue6.M0(2131747629, null), false);
                        xpbVar2.g(-1, etb.p7);
                        cub.h(etb.d6, null, xpbVar2);
                        xpbVar = xpbVar2;
                    }
                    return rw6.h(view, view, -1, -2);
                }
                xpbVar = new pha(viewGroup.getContext(), (nm9) null);
            } else {
                Context context = viewGroup.getContext();
                ?? frameLayout = new FrameLayout(context);
                ne0 ne0Var = new ne0(context);
                frameLayout.b = ne0Var;
                frameLayout.addView(ne0Var, vxe.d(30, 30.0f, 16, 20.0f, 0.0f, 0.0f, 0.0f));
                TextView textView = new TextView(context);
                frameLayout.c = textView;
                nf4.x(textView, etb.G6, null, 1, 16.0f);
                textView.setMaxLines(1);
                frameLayout.addView(textView, vxe.d(-1, -2.0f, 0, 72.0f, 8.0f, 12.0f, 0.0f));
                TextView textView2 = new TextView(context);
                frameLayout.d = textView2;
                cub.X(textView2, etb.y6, null);
                textView2.setTextSize(1, 14.0f);
                frameLayout.addView(textView2, vxe.d(-1, -2.0f, 0, 72.0f, 32.0f, 12.0f, 0.0f));
                cub.h(etb.d6, null, frameLayout);
                xpbVar = frameLayout;
            }
        } else {
            xpb xpbVar3 = new xpb(viewGroup.getContext());
            xpbVar3.o(2131232107, ue6.M0(2131747637, null), true);
            xpbVar3.g(etb.v6, etb.u6);
            cub.h(etb.d6, null, xpbVar3);
            xpbVar = xpbVar3;
        }
        view = xpbVar;
        return rw6.h(view, view, -1, -2);
    }
}
