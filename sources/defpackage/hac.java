package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class hac extends oa {
    public final jac d;

    public hac(jac jacVar) {
        this.d = jacVar;
    }

    @Override
    public final boolean D(hh9 hh9Var) {
        int i = hh9Var.f;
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
        return ((iac) this.d.d.get(i)).a;
    }

    @Override
    public final void t(hh9 hh9Var, int i) {
        long j;
        String M0;
        jac jacVar = this.d;
        ArrayList arrayList = jacVar.d;
        if (((iac) arrayList.get(i)).a == 2) {
            k8c k8cVar = (k8c) hh9Var.a;
            long j2 = jacVar.c;
            TLRPC.TL_forumTopic tL_forumTopic = ((iac) arrayList.get(i)).c;
            mf0 mf0Var = k8cVar.b;
            boolean z = false;
            ps4.p(mf0Var, tL_forumTopic, false, false, null);
            if (mf0Var != null && mf0Var.getImageReceiver() != null && (mf0Var.getImageReceiver().t() instanceof os4)) {
                ((os4) mf0Var.getImageReceiver().t()).a(gyb.v0(null, gyb.W8, false));
            }
            k8cVar.c.setText(tL_forumTopic.title);
            TextView textView = k8cVar.d;
            oj7 s1 = oj7.s1(ilc.t0);
            if (s1.getMessagesController().p2(j2, tL_forumTopic.id, null)) {
                int i2 = s1.Z3.getInt("notifyuntil_" + sx7.p(j2, j, false), 0);
                if (i2 >= s1.getConnectionsManager().getCurrentTime()) {
                    M0 = ki6.a0("NotificationsMutedForHint", null, 2131747542, ki6.c0(i2));
                } else {
                    M0 = ki6.M0(2131747543, null);
                }
            } else {
                M0 = ki6.M0(2131747498, null);
            }
            textView.setText(M0);
            if (i == arrayList.size() - 1 || ((iac) arrayList.get(i + 1)).a == 2) {
                z = true;
            }
            k8cVar.a = z;
        }
    }

    @Override
    public final hh9 x(ViewGroup viewGroup, int i) {
        avb avbVar;
        View view = null;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        avb avbVar2 = new avb(viewGroup.getContext());
                        avbVar2.k(ki6.M0(2131747557, null), false);
                        avbVar2.g(-1, gyb.j7);
                        izb.h(gyb.X5, null, avbVar2);
                        avbVar = avbVar2;
                    }
                    return g37.h(view, view, -1, -2);
                }
                avbVar = new cma(viewGroup.getContext(), (ss9) null);
            } else {
                Context context = viewGroup.getContext();
                ?? frameLayout = new FrameLayout(context);
                mf0 mf0Var = new mf0(context);
                frameLayout.b = mf0Var;
                frameLayout.addView(mf0Var, l3f.d(30, 30.0f, 16, 20.0f, 0.0f, 0.0f, 0.0f));
                TextView textView = new TextView(context);
                frameLayout.c = textView;
                zu2.s(textView, gyb.A6, null, 1, 16.0f);
                textView.setMaxLines(1);
                frameLayout.addView(textView, l3f.d(-1, -2.0f, 0, 72.0f, 8.0f, 12.0f, 0.0f));
                TextView textView2 = new TextView(context);
                frameLayout.d = textView2;
                izb.X(textView2, gyb.s6, null);
                textView2.setTextSize(1, 14.0f);
                frameLayout.addView(textView2, l3f.d(-1, -2.0f, 0, 72.0f, 32.0f, 12.0f, 0.0f));
                izb.h(gyb.X5, null, frameLayout);
                avbVar = frameLayout;
            }
        } else {
            avb avbVar3 = new avb(viewGroup.getContext());
            avbVar3.o(2131232109, ki6.M0(2131747565, null), true);
            avbVar3.g(gyb.p6, gyb.o6);
            izb.h(gyb.X5, null, avbVar3);
            avbVar = avbVar3;
        }
        view = avbVar;
        return g37.h(view, view, -1, -2);
    }
}
