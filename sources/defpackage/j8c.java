package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class j8c extends oa {
    public final l8c d;

    public j8c(l8c l8cVar) {
        this.d = l8cVar;
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        int i = ig9Var.f;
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
        return ((k8c) this.d.d.get(i)).a;
    }

    @Override
    public final void t(ig9 ig9Var, int i) {
        long j;
        String M0;
        l8c l8cVar = this.d;
        ArrayList arrayList = l8cVar.d;
        if (((k8c) arrayList.get(i)).a == 2) {
            m6c m6cVar = (m6c) ig9Var.a;
            long j2 = l8cVar.c;
            TLRPC.TL_forumTopic tL_forumTopic = ((k8c) arrayList.get(i)).c;
            lf0 lf0Var = m6cVar.b;
            boolean z = false;
            bs4.q(lf0Var, tL_forumTopic, false, false, null);
            if (lf0Var != null && lf0Var.getImageReceiver() != null && (lf0Var.getImageReceiver().t() instanceof as4)) {
                ((as4) lf0Var.getImageReceiver().t()).a(nwb.x0(null, nwb.c9, false));
            }
            m6cVar.c.setText(tL_forumTopic.title);
            TextView textView = m6cVar.d;
            xi7 s1 = xi7.s1(njc.t0);
            if (s1.getMessagesController().p2(j2, tL_forumTopic.id, null)) {
                int i2 = s1.Z3.getInt("notifyuntil_" + cx7.p(j2, j, false), 0);
                if (i2 >= s1.getConnectionsManager().getCurrentTime()) {
                    M0 = kh6.a0("NotificationsMutedForHint", null, 2131747566, kh6.c0(i2));
                } else {
                    M0 = kh6.M0(2131747567, null);
                }
            } else {
                M0 = kh6.M0(2131747522, null);
            }
            textView.setText(M0);
            if (i == arrayList.size() - 1 || ((k8c) arrayList.get(i + 1)).a == 2) {
                z = true;
            }
            m6cVar.a = z;
        }
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        gtb gtbVar;
        View view = null;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        gtb gtbVar2 = new gtb(viewGroup.getContext());
                        gtbVar2.k(kh6.M0(2131747581, null), false);
                        gtbVar2.g(-1, nwb.p7);
                        lxb.h(nwb.d6, null, gtbVar2);
                        gtbVar = gtbVar2;
                    }
                    return j07.h(view, view, -1, -2);
                }
                gtbVar = new ska(viewGroup.getContext(), (op9) null);
            } else {
                Context context = viewGroup.getContext();
                ?? frameLayout = new FrameLayout(context);
                lf0 lf0Var = new lf0(context);
                frameLayout.b = lf0Var;
                frameLayout.addView(lf0Var, k1f.d(30, 30.0f, 16, 20.0f, 0.0f, 0.0f, 0.0f));
                TextView textView = new TextView(context);
                frameLayout.c = textView;
                bh4.w(textView, nwb.G6, null, 1, 16.0f);
                textView.setMaxLines(1);
                frameLayout.addView(textView, k1f.d(-1, -2.0f, 0, 72.0f, 8.0f, 12.0f, 0.0f));
                TextView textView2 = new TextView(context);
                frameLayout.d = textView2;
                lxb.X(textView2, nwb.y6, null);
                textView2.setTextSize(1, 14.0f);
                frameLayout.addView(textView2, k1f.d(-1, -2.0f, 0, 72.0f, 32.0f, 12.0f, 0.0f));
                lxb.h(nwb.d6, null, frameLayout);
                gtbVar = frameLayout;
            }
        } else {
            gtb gtbVar3 = new gtb(viewGroup.getContext());
            gtbVar3.o(2131232109, kh6.M0(2131747589, null), true);
            gtbVar3.g(nwb.v6, nwb.u6);
            lxb.h(nwb.d6, null, gtbVar3);
            gtbVar = gtbVar3;
        }
        view = gtbVar;
        return j07.h(view, view, -1, -2);
    }
}
