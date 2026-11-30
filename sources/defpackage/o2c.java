package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class o2c extends ka {
    public final q2c d;

    public o2c(q2c q2cVar) {
        this.d = q2cVar;
    }

    @Override
    public final boolean D(na9 na9Var) {
        int i = na9Var.f;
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
        return ((p2c) this.d.d.get(i)).a;
    }

    @Override
    public final void t(na9 na9Var, int i) {
        long j;
        String M0;
        q2c q2cVar = this.d;
        ArrayList arrayList = q2cVar.d;
        if (((p2c) arrayList.get(i)).a == 2) {
            o0c o0cVar = (o0c) na9Var.a;
            long j2 = q2cVar.c;
            TLRPC.TL_forumTopic tL_forumTopic = ((p2c) arrayList.get(i)).c;
            de0 de0Var = o0cVar.b;
            boolean z = false;
            pp4.q(de0Var, tL_forumTopic, false, false, null);
            if (de0Var != null && de0Var.getImageReceiver() != null && (de0Var.getImageReceiver().t() instanceof op4)) {
                ((op4) de0Var.getImageReceiver().t()).a(pqb.w0(null, pqb.c9, false));
            }
            o0cVar.c.setText(tL_forumTopic.title);
            TextView textView = o0cVar.d;
            ce7 s1 = ce7.s1(pdc.t0);
            if (s1.getMessagesController().p2(j2, tL_forumTopic.id, null)) {
                int i2 = s1.X3.getInt("notifyuntil_" + dr7.p(j2, j, false), 0);
                if (i2 >= s1.getConnectionsManager().getCurrentTime()) {
                    M0 = sc6.a0("NotificationsMutedForHint", null, 2131747619, sc6.c0(i2));
                } else {
                    M0 = sc6.M0(2131747620, null);
                }
            } else {
                M0 = sc6.M0(2131747575, null);
            }
            textView.setText(M0);
            if (i == arrayList.size() - 1 || ((p2c) arrayList.get(i + 1)).a == 2) {
                z = true;
            }
            o0cVar.a = z;
        }
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        hnb hnbVar;
        View view = null;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        hnb hnbVar2 = new hnb(viewGroup.getContext());
                        hnbVar2.k(sc6.M0(2131747634, null), false);
                        hnbVar2.g(-1, pqb.p7);
                        nrb.h(pqb.d6, null, hnbVar2);
                        hnbVar = hnbVar2;
                    }
                    return uv6.h(view, view, -1, -2);
                }
                hnbVar = new efa(viewGroup.getContext(), (ck9) null);
            } else {
                Context context = viewGroup.getContext();
                ?? frameLayout = new FrameLayout(context);
                de0 de0Var = new de0(context);
                frameLayout.b = de0Var;
                frameLayout.addView(de0Var, que.d(30, 30.0f, 16, 20.0f, 0.0f, 0.0f, 0.0f));
                TextView textView = new TextView(context);
                frameLayout.c = textView;
                me4.w(textView, pqb.G6, null, 1, 16.0f);
                textView.setMaxLines(1);
                frameLayout.addView(textView, que.d(-1, -2.0f, 0, 72.0f, 8.0f, 12.0f, 0.0f));
                TextView textView2 = new TextView(context);
                frameLayout.d = textView2;
                nrb.X(textView2, pqb.y6, null);
                textView2.setTextSize(1, 14.0f);
                frameLayout.addView(textView2, que.d(-1, -2.0f, 0, 72.0f, 32.0f, 12.0f, 0.0f));
                nrb.h(pqb.d6, null, frameLayout);
                hnbVar = frameLayout;
            }
        } else {
            hnb hnbVar3 = new hnb(viewGroup.getContext());
            hnbVar3.o(2131232107, sc6.M0(2131747642, null), true);
            hnbVar3.g(pqb.v6, pqb.u6);
            nrb.h(pqb.d6, null, hnbVar3);
            hnbVar = hnbVar3;
        }
        view = hnbVar;
        return uv6.h(view, view, -1, -2);
    }
}
