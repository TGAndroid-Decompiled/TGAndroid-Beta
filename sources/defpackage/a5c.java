package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class a5c extends ka {
    public final c5c d;

    public a5c(c5c c5cVar) {
        this.d = c5cVar;
    }

    @Override
    public final boolean D(yc9 yc9Var) {
        int i = yc9Var.f;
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
        return ((b5c) this.d.d.get(i)).a;
    }

    @Override
    public final void t(yc9 yc9Var, int i) {
        long j;
        String M0;
        c5c c5cVar = this.d;
        ArrayList arrayList = c5cVar.d;
        if (((b5c) arrayList.get(i)).a == 2) {
            c3c c3cVar = (c3c) yc9Var.a;
            long j2 = c5cVar.c;
            TLRPC.TL_forumTopic tL_forumTopic = ((b5c) arrayList.get(i)).c;
            ne0 ne0Var = c3cVar.b;
            boolean z = false;
            rq4.q(ne0Var, tL_forumTopic, false, false, null);
            if (ne0Var != null && ne0Var.getImageReceiver() != null && (ne0Var.getImageReceiver().t() instanceof qq4)) {
                ((qq4) ne0Var.getImageReceiver().t()).a(ctb.w0(null, ctb.c9, false));
            }
            c3cVar.c.setText(tL_forumTopic.title);
            TextView textView = c3cVar.d;
            fg7 s1 = fg7.s1(bgc.t0);
            if (s1.getMessagesController().p2(j2, tL_forumTopic.id, null)) {
                int i2 = s1.X3.getInt("notifyuntil_" + ot7.p(j2, j, false), 0);
                if (i2 >= s1.getConnectionsManager().getCurrentTime()) {
                    M0 = ve6.a0("NotificationsMutedForHint", null, 2131747619, ve6.c0(i2));
                } else {
                    M0 = ve6.M0(2131747620, null);
                }
            } else {
                M0 = ve6.M0(2131747575, null);
            }
            textView.setText(M0);
            if (i == arrayList.size() - 1 || ((b5c) arrayList.get(i + 1)).a == 2) {
                z = true;
            }
            c3cVar.a = z;
        }
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        vpb vpbVar;
        View view = null;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        vpb vpbVar2 = new vpb(viewGroup.getContext());
                        vpbVar2.k(ve6.M0(2131747634, null), false);
                        vpbVar2.g(-1, ctb.p7);
                        aub.h(ctb.d6, null, vpbVar2);
                        vpbVar = vpbVar2;
                    }
                    return sw6.h(view, view, -1, -2);
                }
                vpbVar = new oha(viewGroup.getContext(), (mm9) null);
            } else {
                Context context = viewGroup.getContext();
                ?? frameLayout = new FrameLayout(context);
                ne0 ne0Var = new ne0(context);
                frameLayout.b = ne0Var;
                frameLayout.addView(ne0Var, uxe.d(30, 30.0f, 16, 20.0f, 0.0f, 0.0f, 0.0f));
                TextView textView = new TextView(context);
                frameLayout.c = textView;
                of4.x(textView, ctb.G6, null, 1, 16.0f);
                textView.setMaxLines(1);
                frameLayout.addView(textView, uxe.d(-1, -2.0f, 0, 72.0f, 8.0f, 12.0f, 0.0f));
                TextView textView2 = new TextView(context);
                frameLayout.d = textView2;
                aub.X(textView2, ctb.y6, null);
                textView2.setTextSize(1, 14.0f);
                frameLayout.addView(textView2, uxe.d(-1, -2.0f, 0, 72.0f, 32.0f, 12.0f, 0.0f));
                aub.h(ctb.d6, null, frameLayout);
                vpbVar = frameLayout;
            }
        } else {
            vpb vpbVar3 = new vpb(viewGroup.getContext());
            vpbVar3.o(2131232107, ve6.M0(2131747642, null), true);
            vpbVar3.g(ctb.v6, ctb.u6);
            aub.h(ctb.d6, null, vpbVar3);
            vpbVar = vpbVar3;
        }
        view = vpbVar;
        return sw6.h(view, view, -1, -2);
    }
}
