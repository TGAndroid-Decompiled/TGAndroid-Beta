package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class j7c extends la {
    public final l7c d;

    public j7c(l7c l7cVar) {
        this.d = l7cVar;
    }

    @Override
    public final boolean D(ue9 ue9Var) {
        int i = ue9Var.f;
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
        return ((k7c) this.d.d.get(i)).a;
    }

    @Override
    public final void t(ue9 ue9Var, int i) {
        long j;
        String M0;
        l7c l7cVar = this.d;
        ArrayList arrayList = l7cVar.d;
        if (((k7c) arrayList.get(i)).a == 2) {
            l5c l5cVar = (l5c) ue9Var.a;
            long j2 = l7cVar.c;
            TLRPC.TL_forumTopic tL_forumTopic = ((k7c) arrayList.get(i)).c;
            bf0 bf0Var = l5cVar.b;
            boolean z = false;
            tr4.q(bf0Var, tL_forumTopic, false, false, null);
            if (bf0Var != null && bf0Var.getImageReceiver() != null && (bf0Var.getImageReceiver().t() instanceof sr4)) {
                ((sr4) bf0Var.getImageReceiver().t()).a(lvb.w0(null, lvb.c9, false));
            }
            l5cVar.c.setText(tL_forumTopic.title);
            TextView textView = l5cVar.d;
            kh7 s1 = kh7.s1(nic.t0);
            if (s1.getMessagesController().p2(j2, tL_forumTopic.id, null)) {
                int i2 = s1.Z3.getInt("notifyuntil_" + qv7.p(j2, j, false), 0);
                if (i2 >= s1.getConnectionsManager().getCurrentTime()) {
                    M0 = ag6.a0("NotificationsMutedForHint", null, 2131747574, ag6.c0(i2));
                } else {
                    M0 = ag6.M0(2131747575, null);
                }
            } else {
                M0 = ag6.M0(2131747530, null);
            }
            textView.setText(M0);
            if (i == arrayList.size() - 1 || ((k7c) arrayList.get(i + 1)).a == 2) {
                z = true;
            }
            l5cVar.a = z;
        }
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        dsb dsbVar;
        View view = null;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        dsb dsbVar2 = new dsb(viewGroup.getContext());
                        dsbVar2.k(ag6.M0(2131747589, null), false);
                        dsbVar2.g(-1, lvb.p7);
                        jwb.h(lvb.d6, null, dsbVar2);
                        dsbVar = dsbVar2;
                    }
                    return wx6.h(view, view, -1, -2);
                }
                dsbVar = new mja(viewGroup.getContext(), (io9) null);
            } else {
                Context context = viewGroup.getContext();
                ?? frameLayout = new FrameLayout(context);
                bf0 bf0Var = new bf0(context);
                frameLayout.b = bf0Var;
                frameLayout.addView(bf0Var, j0f.d(30, 30.0f, 16, 20.0f, 0.0f, 0.0f, 0.0f));
                TextView textView = new TextView(context);
                frameLayout.c = textView;
                tg4.x(textView, lvb.G6, null, 1, 16.0f);
                textView.setMaxLines(1);
                frameLayout.addView(textView, j0f.d(-1, -2.0f, 0, 72.0f, 8.0f, 12.0f, 0.0f));
                TextView textView2 = new TextView(context);
                frameLayout.d = textView2;
                jwb.X(textView2, lvb.y6, null);
                textView2.setTextSize(1, 14.0f);
                frameLayout.addView(textView2, j0f.d(-1, -2.0f, 0, 72.0f, 32.0f, 12.0f, 0.0f));
                jwb.h(lvb.d6, null, frameLayout);
                dsbVar = frameLayout;
            }
        } else {
            dsb dsbVar3 = new dsb(viewGroup.getContext());
            dsbVar3.o(2131232107, ag6.M0(2131747597, null), true);
            dsbVar3.g(lvb.v6, lvb.u6);
            jwb.h(lvb.d6, null, dsbVar3);
            dsbVar = dsbVar3;
        }
        view = dsbVar;
        return wx6.h(view, view, -1, -2);
    }
}
