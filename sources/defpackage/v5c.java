package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class v5c extends la {
    public final x5c d;

    public v5c(x5c x5cVar) {
        this.d = x5cVar;
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        int i = pd9Var.f;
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
        return ((w5c) this.d.d.get(i)).a;
    }

    @Override
    public final void t(pd9 pd9Var, int i) {
        long j;
        String M0;
        x5c x5cVar = this.d;
        ArrayList arrayList = x5cVar.d;
        if (((w5c) arrayList.get(i)).a == 2) {
            x3c x3cVar = (x3c) pd9Var.a;
            long j2 = x5cVar.c;
            TLRPC.TL_forumTopic tL_forumTopic = ((w5c) arrayList.get(i)).c;
            af0 af0Var = x3cVar.b;
            boolean z = false;
            kr4.q(af0Var, tL_forumTopic, false, false, null);
            if (af0Var != null && af0Var.getImageReceiver() != null && (af0Var.getImageReceiver().t() instanceof jr4)) {
                ((jr4) af0Var.getImageReceiver().t()).a(xtb.w0(null, xtb.c9, false));
            }
            x3cVar.c.setText(tL_forumTopic.title);
            TextView textView = x3cVar.d;
            zg7 s1 = zg7.s1(ygc.t0);
            if (s1.getMessagesController().p2(j2, tL_forumTopic.id, null)) {
                int i2 = s1.X3.getInt("notifyuntil_" + fu7.p(j2, j, false), 0);
                if (i2 >= s1.getConnectionsManager().getCurrentTime()) {
                    M0 = pf6.a0("NotificationsMutedForHint", null, 2131747614, pf6.c0(i2));
                } else {
                    M0 = pf6.M0(2131747615, null);
                }
            } else {
                M0 = pf6.M0(2131747570, null);
            }
            textView.setText(M0);
            if (i == arrayList.size() - 1 || ((w5c) arrayList.get(i + 1)).a == 2) {
                z = true;
            }
            x3cVar.a = z;
        }
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        qqb qqbVar;
        View view = null;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        qqb qqbVar2 = new qqb(viewGroup.getContext());
                        qqbVar2.k(pf6.M0(2131747629, null), false);
                        qqbVar2.g(-1, xtb.p7);
                        vub.h(xtb.d6, null, qqbVar2);
                        qqbVar = qqbVar2;
                    }
                    return ny6.h(view, view, -1, -2);
                }
                qqbVar = new fia(viewGroup.getContext(), (dn9) null);
            } else {
                Context context = viewGroup.getContext();
                ?? frameLayout = new FrameLayout(context);
                af0 af0Var = new af0(context);
                frameLayout.b = af0Var;
                frameLayout.addView(af0Var, tye.d(30, 30.0f, 16, 20.0f, 0.0f, 0.0f, 0.0f));
                TextView textView = new TextView(context);
                frameLayout.c = textView;
                jg4.w(textView, xtb.G6, null, 1, 16.0f);
                textView.setMaxLines(1);
                frameLayout.addView(textView, tye.d(-1, -2.0f, 0, 72.0f, 8.0f, 12.0f, 0.0f));
                TextView textView2 = new TextView(context);
                frameLayout.d = textView2;
                vub.X(textView2, xtb.y6, null);
                textView2.setTextSize(1, 14.0f);
                frameLayout.addView(textView2, tye.d(-1, -2.0f, 0, 72.0f, 32.0f, 12.0f, 0.0f));
                vub.h(xtb.d6, null, frameLayout);
                qqbVar = frameLayout;
            }
        } else {
            qqb qqbVar3 = new qqb(viewGroup.getContext());
            qqbVar3.o(2131232107, pf6.M0(2131747637, null), true);
            qqbVar3.g(xtb.v6, xtb.u6);
            vub.h(xtb.d6, null, qqbVar3);
            qqbVar = qqbVar3;
        }
        view = qqbVar;
        return ny6.h(view, view, -1, -2);
    }
}
