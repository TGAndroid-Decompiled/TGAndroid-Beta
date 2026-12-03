package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class u5c extends la {
    public final w5c d;

    public u5c(w5c w5cVar) {
        this.d = w5cVar;
    }

    @Override
    public final boolean D(od9 od9Var) {
        int i = od9Var.f;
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
        return ((v5c) this.d.d.get(i)).a;
    }

    @Override
    public final void t(od9 od9Var, int i) {
        long j;
        String M0;
        w5c w5cVar = this.d;
        ArrayList arrayList = w5cVar.d;
        if (((v5c) arrayList.get(i)).a == 2) {
            w3c w3cVar = (w3c) od9Var.a;
            long j2 = w5cVar.c;
            TLRPC.TL_forumTopic tL_forumTopic = ((v5c) arrayList.get(i)).c;
            af0 af0Var = w3cVar.b;
            boolean z = false;
            jr4.q(af0Var, tL_forumTopic, false, false, null);
            if (af0Var != null && af0Var.getImageReceiver() != null && (af0Var.getImageReceiver().t() instanceof ir4)) {
                ((ir4) af0Var.getImageReceiver().t()).a(wtb.w0(null, wtb.c9, false));
            }
            w3cVar.c.setText(tL_forumTopic.title);
            TextView textView = w3cVar.d;
            yg7 s1 = yg7.s1(xgc.t0);
            if (s1.getMessagesController().p2(j2, tL_forumTopic.id, null)) {
                int i2 = s1.X3.getInt("notifyuntil_" + eu7.p(j2, j, false), 0);
                if (i2 >= s1.getConnectionsManager().getCurrentTime()) {
                    M0 = of6.a0("NotificationsMutedForHint", null, 2131747614, of6.c0(i2));
                } else {
                    M0 = of6.M0(2131747615, null);
                }
            } else {
                M0 = of6.M0(2131747570, null);
            }
            textView.setText(M0);
            if (i == arrayList.size() - 1 || ((v5c) arrayList.get(i + 1)).a == 2) {
                z = true;
            }
            w3cVar.a = z;
        }
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        pqb pqbVar;
        View view = null;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        pqb pqbVar2 = new pqb(viewGroup.getContext());
                        pqbVar2.k(of6.M0(2131747629, null), false);
                        pqbVar2.g(-1, wtb.p7);
                        uub.h(wtb.d6, null, pqbVar2);
                        pqbVar = pqbVar2;
                    }
                    return my6.h(view, view, -1, -2);
                }
                pqbVar = new eia(viewGroup.getContext(), (cn9) null);
            } else {
                Context context = viewGroup.getContext();
                ?? frameLayout = new FrameLayout(context);
                af0 af0Var = new af0(context);
                frameLayout.b = af0Var;
                frameLayout.addView(af0Var, sye.d(30, 30.0f, 16, 20.0f, 0.0f, 0.0f, 0.0f));
                TextView textView = new TextView(context);
                frameLayout.c = textView;
                ig4.w(textView, wtb.G6, null, 1, 16.0f);
                textView.setMaxLines(1);
                frameLayout.addView(textView, sye.d(-1, -2.0f, 0, 72.0f, 8.0f, 12.0f, 0.0f));
                TextView textView2 = new TextView(context);
                frameLayout.d = textView2;
                uub.X(textView2, wtb.y6, null);
                textView2.setTextSize(1, 14.0f);
                frameLayout.addView(textView2, sye.d(-1, -2.0f, 0, 72.0f, 32.0f, 12.0f, 0.0f));
                uub.h(wtb.d6, null, frameLayout);
                pqbVar = frameLayout;
            }
        } else {
            pqb pqbVar3 = new pqb(viewGroup.getContext());
            pqbVar3.o(2131232107, of6.M0(2131747637, null), true);
            pqbVar3.g(wtb.v6, wtb.u6);
            uub.h(wtb.d6, null, pqbVar3);
            pqbVar = pqbVar3;
        }
        view = pqbVar;
        return my6.h(view, view, -1, -2);
    }
}
