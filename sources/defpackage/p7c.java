package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class p7c extends na {
    public final r7c d;

    public p7c(r7c r7cVar) {
        this.d = r7cVar;
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        int i = ef9Var.f;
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
        return ((q7c) this.d.d.get(i)).a;
    }

    @Override
    public final void t(ef9 ef9Var, int i) {
        long j;
        String M0;
        r7c r7cVar = this.d;
        ArrayList arrayList = r7cVar.d;
        if (((q7c) arrayList.get(i)).a == 2) {
            s5c s5cVar = (s5c) ef9Var.a;
            long j2 = r7cVar.c;
            TLRPC.TL_forumTopic tL_forumTopic = ((q7c) arrayList.get(i)).c;
            gf0 gf0Var = s5cVar.b;
            boolean z = false;
            vr4.q(gf0Var, tL_forumTopic, false, false, null);
            if (gf0Var != null && gf0Var.getImageReceiver() != null && (gf0Var.getImageReceiver().t() instanceof ur4)) {
                ((ur4) gf0Var.getImageReceiver().t()).a(svb.x0(null, svb.c9, false));
            }
            s5cVar.c.setText(tL_forumTopic.title);
            TextView textView = s5cVar.d;
            qh7 s1 = qh7.s1(uic.t0);
            if (s1.getMessagesController().p2(j2, tL_forumTopic.id, null)) {
                int i2 = s1.Z3.getInt("notifyuntil_" + xv7.p(j2, j, false), 0);
                if (i2 >= s1.getConnectionsManager().getCurrentTime()) {
                    M0 = fg6.a0("NotificationsMutedForHint", null, 2131747575, fg6.c0(i2));
                } else {
                    M0 = fg6.M0(2131747576, null);
                }
            } else {
                M0 = fg6.M0(2131747531, null);
            }
            textView.setText(M0);
            if (i == arrayList.size() - 1 || ((q7c) arrayList.get(i + 1)).a == 2) {
                z = true;
            }
            s5cVar.a = z;
        }
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        ksb ksbVar;
        View view = null;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        ksb ksbVar2 = new ksb(viewGroup.getContext());
                        ksbVar2.k(fg6.M0(2131747590, null), false);
                        ksbVar2.g(-1, svb.p7);
                        qwb.h(svb.d6, null, ksbVar2);
                        ksbVar = ksbVar2;
                    }
                    return ez6.h(view, view, -1, -2);
                }
                ksbVar = new xja(viewGroup.getContext(), (to9) null);
            } else {
                Context context = viewGroup.getContext();
                ?? frameLayout = new FrameLayout(context);
                gf0 gf0Var = new gf0(context);
                frameLayout.b = gf0Var;
                frameLayout.addView(gf0Var, n0f.d(30, 30.0f, 16, 20.0f, 0.0f, 0.0f, 0.0f));
                TextView textView = new TextView(context);
                frameLayout.c = textView;
                xg4.w(textView, svb.G6, null, 1, 16.0f);
                textView.setMaxLines(1);
                frameLayout.addView(textView, n0f.d(-1, -2.0f, 0, 72.0f, 8.0f, 12.0f, 0.0f));
                TextView textView2 = new TextView(context);
                frameLayout.d = textView2;
                qwb.X(textView2, svb.y6, null);
                textView2.setTextSize(1, 14.0f);
                frameLayout.addView(textView2, n0f.d(-1, -2.0f, 0, 72.0f, 32.0f, 12.0f, 0.0f));
                qwb.h(svb.d6, null, frameLayout);
                ksbVar = frameLayout;
            }
        } else {
            ksb ksbVar3 = new ksb(viewGroup.getContext());
            ksbVar3.o(2131232107, fg6.M0(2131747598, null), true);
            ksbVar3.g(svb.v6, svb.u6);
            qwb.h(svb.d6, null, ksbVar3);
            ksbVar = ksbVar3;
        }
        view = ksbVar;
        return ez6.h(view, view, -1, -2);
    }
}
