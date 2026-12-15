package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class dac extends oa {
    public final fac d;

    public dac(fac facVar) {
        this.d = facVar;
    }

    @Override
    public final boolean D(eh9 eh9Var) {
        int i = eh9Var.f;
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
        return ((eac) this.d.d.get(i)).a;
    }

    @Override
    public final void t(eh9 eh9Var, int i) {
        long j;
        String M0;
        fac facVar = this.d;
        ArrayList arrayList = facVar.d;
        if (((eac) arrayList.get(i)).a == 2) {
            g8c g8cVar = (g8c) eh9Var.a;
            long j2 = facVar.c;
            TLRPC.TL_forumTopic tL_forumTopic = ((eac) arrayList.get(i)).c;
            mf0 mf0Var = g8cVar.b;
            boolean z = false;
            os4.p(mf0Var, tL_forumTopic, false, false, null);
            if (mf0Var != null && mf0Var.getImageReceiver() != null && (mf0Var.getImageReceiver().t() instanceof ns4)) {
                ((ns4) mf0Var.getImageReceiver().t()).a(cyb.v0(null, cyb.W8, false));
            }
            g8cVar.c.setText(tL_forumTopic.title);
            TextView textView = g8cVar.d;
            lj7 s1 = lj7.s1(dlc.t0);
            if (s1.getMessagesController().p2(j2, tL_forumTopic.id, null)) {
                int i2 = s1.Z3.getInt("notifyuntil_" + px7.p(j2, j, false), 0);
                if (i2 >= s1.getConnectionsManager().getCurrentTime()) {
                    M0 = hi6.a0("NotificationsMutedForHint", null, 2131747542, hi6.c0(i2));
                } else {
                    M0 = hi6.M0(2131747543, null);
                }
            } else {
                M0 = hi6.M0(2131747498, null);
            }
            textView.setText(M0);
            if (i == arrayList.size() - 1 || ((eac) arrayList.get(i + 1)).a == 2) {
                z = true;
            }
            g8cVar.a = z;
        }
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        wub wubVar;
        View view = null;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        wub wubVar2 = new wub(viewGroup.getContext());
                        wubVar2.k(hi6.M0(2131747557, null), false);
                        wubVar2.g(-1, cyb.j7);
                        ezb.h(cyb.X5, null, wubVar2);
                        wubVar = wubVar2;
                    }
                    return d37.h(view, view, -1, -2);
                }
                wubVar = new zla(viewGroup.getContext(), (ps9) null);
            } else {
                Context context = viewGroup.getContext();
                ?? frameLayout = new FrameLayout(context);
                mf0 mf0Var = new mf0(context);
                frameLayout.b = mf0Var;
                frameLayout.addView(mf0Var, h3f.d(30, 30.0f, 16, 20.0f, 0.0f, 0.0f, 0.0f));
                TextView textView = new TextView(context);
                frameLayout.c = textView;
                zu2.s(textView, cyb.A6, null, 1, 16.0f);
                textView.setMaxLines(1);
                frameLayout.addView(textView, h3f.d(-1, -2.0f, 0, 72.0f, 8.0f, 12.0f, 0.0f));
                TextView textView2 = new TextView(context);
                frameLayout.d = textView2;
                ezb.X(textView2, cyb.s6, null);
                textView2.setTextSize(1, 14.0f);
                frameLayout.addView(textView2, h3f.d(-1, -2.0f, 0, 72.0f, 32.0f, 12.0f, 0.0f));
                ezb.h(cyb.X5, null, frameLayout);
                wubVar = frameLayout;
            }
        } else {
            wub wubVar3 = new wub(viewGroup.getContext());
            wubVar3.o(2131232109, hi6.M0(2131747565, null), true);
            wubVar3.g(cyb.p6, cyb.o6);
            ezb.h(cyb.X5, null, wubVar3);
            wubVar = wubVar3;
        }
        view = wubVar;
        return d37.h(view, view, -1, -2);
    }
}
