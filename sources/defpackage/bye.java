package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class bye extends ma {
    public final dye d;

    public bye(dye dyeVar) {
        this.d = dyeVar;
    }

    @Override
    public final boolean D(ci9 ci9Var) {
        int i = ci9Var.f;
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
        return ((cye) this.d.d.get(i)).a;
    }

    @Override
    public final void t(ci9 ci9Var, int i) {
        long j;
        String M0;
        dye dyeVar = this.d;
        ArrayList arrayList = dyeVar.d;
        if (((cye) arrayList.get(i)).a == 2) {
            dwe dweVar = (dwe) ci9Var.a;
            long j2 = dyeVar.c;
            TLRPC.TL_forumTopic tL_forumTopic = ((cye) arrayList.get(i)).c;
            cg0 cg0Var = dweVar.b;
            boolean z = false;
            lt4.p(cg0Var, tL_forumTopic, false, false, null);
            if (cg0Var != null && cg0Var.getImageReceiver() != null && (cg0Var.getImageReceiver().s() instanceof kt4)) {
                ((kt4) cg0Var.getImageReceiver().s()).a(yle.v0(null, yle.W8, false));
            }
            dweVar.c.setText(tL_forumTopic.title);
            TextView textView = dweVar.d;
            mk7 w1 = mk7.w1(t9f.w0);
            if (w1.getMessagesController().t2(j2, tL_forumTopic.id, null)) {
                int i2 = w1.c4.getInt("notifyuntil_" + dz7.p(j2, j, false), 0);
                if (i2 >= w1.getConnectionsManager().getCurrentTime()) {
                    M0 = fj6.a0("NotificationsMutedForHint", null, 2131747432, fj6.c0(i2));
                } else {
                    M0 = fj6.M0(2131747433, null);
                }
            } else {
                M0 = fj6.M0(2131747388, null);
            }
            textView.setText(M0);
            if (i == arrayList.size() - 1 || ((cye) arrayList.get(i + 1)).a == 2) {
                z = true;
            }
            dweVar.a = z;
        }
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        pie pieVar;
        View view = null;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        pie pieVar2 = new pie(viewGroup.getContext());
                        pieVar2.k(fj6.M0(2131747447, null), false);
                        pieVar2.g(-1, yle.j7);
                        ane.h(yle.X5, null, pieVar2);
                        pieVar = pieVar2;
                    }
                    return zt6.i(view, view, -1, -2);
                }
                pieVar = new tma(viewGroup.getContext(), (y69) null);
            } else {
                Context context = viewGroup.getContext();
                ?? frameLayout = new FrameLayout(context);
                cg0 cg0Var = new cg0(context);
                frameLayout.b = cg0Var;
                frameLayout.addView(cg0Var, euh.d(30, 30.0f, 16, 20.0f, 0.0f, 0.0f, 0.0f));
                TextView textView = new TextView(context);
                frameLayout.c = textView;
                sh4.w(textView, yle.A6, null, 1, 16.0f);
                textView.setMaxLines(1);
                frameLayout.addView(textView, euh.d(-1, -2.0f, 0, 72.0f, 8.0f, 12.0f, 0.0f));
                TextView textView2 = new TextView(context);
                frameLayout.d = textView2;
                ane.X(textView2, yle.s6, null);
                textView2.setTextSize(1, 14.0f);
                frameLayout.addView(textView2, euh.d(-1, -2.0f, 0, 72.0f, 32.0f, 12.0f, 0.0f));
                ane.h(yle.X5, null, frameLayout);
                pieVar = frameLayout;
            }
        } else {
            pie pieVar3 = new pie(viewGroup.getContext());
            pieVar3.o(2131232114, fj6.M0(2131747455, null), true);
            pieVar3.g(yle.p6, yle.o6);
            ane.h(yle.X5, null, pieVar3);
            pieVar = pieVar3;
        }
        view = pieVar;
        return zt6.i(view, view, -1, -2);
    }
}
