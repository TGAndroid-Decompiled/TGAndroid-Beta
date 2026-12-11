package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class d8c extends na {
    public final f8c d;

    public d8c(f8c f8cVar) {
        this.d = f8cVar;
    }

    @Override
    public final boolean D(zf9 zf9Var) {
        int i = zf9Var.f;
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
        return ((e8c) this.d.d.get(i)).a;
    }

    @Override
    public final void t(zf9 zf9Var, int i) {
        long j;
        String M0;
        f8c f8cVar = this.d;
        ArrayList arrayList = f8cVar.d;
        if (((e8c) arrayList.get(i)).a == 2) {
            g6c g6cVar = (g6c) zf9Var.a;
            long j2 = f8cVar.c;
            TLRPC.TL_forumTopic tL_forumTopic = ((e8c) arrayList.get(i)).c;
            lf0 lf0Var = g6cVar.b;
            boolean z = false;
            zr4.q(lf0Var, tL_forumTopic, false, false, null);
            if (lf0Var != null && lf0Var.getImageReceiver() != null && (lf0Var.getImageReceiver().t() instanceof yr4)) {
                ((yr4) lf0Var.getImageReceiver().t()).a(jwb.x0(null, jwb.c9, false));
            }
            g6cVar.c.setText(tL_forumTopic.title);
            TextView textView = g6cVar.d;
            li7 s1 = li7.s1(djc.t0);
            if (s1.getMessagesController().p2(j2, tL_forumTopic.id, null)) {
                int i2 = s1.Z3.getInt("notifyuntil_" + pw7.p(j2, j, false), 0);
                if (i2 >= s1.getConnectionsManager().getCurrentTime()) {
                    M0 = jh6.a0("NotificationsMutedForHint", null, 2131747558, jh6.c0(i2));
                } else {
                    M0 = jh6.M0(2131747559, null);
                }
            } else {
                M0 = jh6.M0(2131747514, null);
            }
            textView.setText(M0);
            if (i == arrayList.size() - 1 || ((e8c) arrayList.get(i + 1)).a == 2) {
                z = true;
            }
            g6cVar.a = z;
        }
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        btb btbVar;
        View view = null;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        btb btbVar2 = new btb(viewGroup.getContext());
                        btbVar2.k(jh6.M0(2131747573, null), false);
                        btbVar2.g(-1, jwb.p7);
                        hxb.h(jwb.d6, null, btbVar2);
                        btbVar = btbVar2;
                    }
                    return xz6.h(view, view, -1, -2);
                }
                btbVar = new mka(viewGroup.getContext(), (gp9) null);
            } else {
                Context context = viewGroup.getContext();
                ?? frameLayout = new FrameLayout(context);
                lf0 lf0Var = new lf0(context);
                frameLayout.b = lf0Var;
                frameLayout.addView(lf0Var, b1f.d(30, 30.0f, 16, 20.0f, 0.0f, 0.0f, 0.0f));
                TextView textView = new TextView(context);
                frameLayout.c = textView;
                ah4.w(textView, jwb.G6, null, 1, 16.0f);
                textView.setMaxLines(1);
                frameLayout.addView(textView, b1f.d(-1, -2.0f, 0, 72.0f, 8.0f, 12.0f, 0.0f));
                TextView textView2 = new TextView(context);
                frameLayout.d = textView2;
                hxb.X(textView2, jwb.y6, null);
                textView2.setTextSize(1, 14.0f);
                frameLayout.addView(textView2, b1f.d(-1, -2.0f, 0, 72.0f, 32.0f, 12.0f, 0.0f));
                hxb.h(jwb.d6, null, frameLayout);
                btbVar = frameLayout;
            }
        } else {
            btb btbVar3 = new btb(viewGroup.getContext());
            btbVar3.o(2131232109, jh6.M0(2131747581, null), true);
            btbVar3.g(jwb.v6, jwb.u6);
            hxb.h(jwb.d6, null, btbVar3);
            btbVar = btbVar3;
        }
        view = btbVar;
        return xz6.h(view, view, -1, -2);
    }
}
