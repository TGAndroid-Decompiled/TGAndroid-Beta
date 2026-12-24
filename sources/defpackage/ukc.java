package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class ukc extends oa {
    public final wkc d;

    public ukc(wkc wkcVar) {
        this.d = wkcVar;
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        int i = vp9Var.f;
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
        return ((vkc) this.d.d.get(i)).a;
    }

    @Override
    public final void t(vp9 vp9Var, int i) {
        long j;
        String M0;
        wkc wkcVar = this.d;
        ArrayList arrayList = wkcVar.d;
        if (((vkc) arrayList.get(i)).a == 2) {
            xic xicVar = (xic) vp9Var.a;
            long j2 = wkcVar.c;
            TLRPC.TL_forumTopic tL_forumTopic = ((vkc) arrayList.get(i)).c;
            yg0 yg0Var = xicVar.b;
            boolean z = false;
            px4.p(yg0Var, tL_forumTopic, false, false, null);
            if (yg0Var != null && yg0Var.getImageReceiver() != null && (yg0Var.getImageReceiver().s() instanceof ox4)) {
                ((ox4) yg0Var.getImageReceiver().s()).a(l8c.v0(null, l8c.W8, false));
            }
            xicVar.c.setText(tL_forumTopic.title);
            TextView textView = xicVar.d;
            pq7 v1 = pq7.v1(hwc.w0);
            if (v1.getMessagesController().s2(j2, tL_forumTopic.id, null)) {
                int i2 = v1.c4.getInt("notifyuntil_" + h58.p(j2, j, false), 0);
                if (i2 >= v1.getConnectionsManager().getCurrentTime()) {
                    M0 = xo6.a0("NotificationsMutedForHint", null, 2131747462, xo6.c0(i2));
                } else {
                    M0 = xo6.M0(2131747463, null);
                }
            } else {
                M0 = xo6.M0(2131747418, null);
            }
            textView.setText(M0);
            if (i == arrayList.size() - 1 || ((vkc) arrayList.get(i + 1)).a == 2) {
                z = true;
            }
            xicVar.a = z;
        }
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        c5c c5cVar;
        View view = null;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        c5c c5cVar2 = new c5c(viewGroup.getContext());
                        c5cVar2.k(xo6.M0(2131747477, null), false);
                        c5cVar2.g(-1, l8c.j7);
                        n9c.h(l8c.X5, null, c5cVar2);
                        c5cVar = c5cVar2;
                    }
                    return yz6.g(view, view, -1, -2);
                }
                c5cVar = new qva(viewGroup.getContext(), (dg9) null);
            } else {
                Context context = viewGroup.getContext();
                ?? frameLayout = new FrameLayout(context);
                yg0 yg0Var = new yg0(context);
                frameLayout.b = yg0Var;
                frameLayout.addView(yg0Var, mgf.d(30, 30.0f, 16, 20.0f, 0.0f, 0.0f, 0.0f));
                TextView textView = new TextView(context);
                frameLayout.c = textView;
                rl4.w(textView, l8c.A6, null, 1, 16.0f);
                textView.setMaxLines(1);
                frameLayout.addView(textView, mgf.d(-1, -2.0f, 0, 72.0f, 8.0f, 12.0f, 0.0f));
                TextView textView2 = new TextView(context);
                frameLayout.d = textView2;
                n9c.X(textView2, l8c.s6, null);
                textView2.setTextSize(1, 14.0f);
                frameLayout.addView(textView2, mgf.d(-1, -2.0f, 0, 72.0f, 32.0f, 12.0f, 0.0f));
                n9c.h(l8c.X5, null, frameLayout);
                c5cVar = frameLayout;
            }
        } else {
            c5c c5cVar3 = new c5c(viewGroup.getContext());
            c5cVar3.o(2131232114, xo6.M0(2131747485, null), true);
            c5cVar3.g(l8c.p6, l8c.o6);
            n9c.h(l8c.X5, null, c5cVar3);
            c5cVar = c5cVar3;
        }
        view = c5cVar;
        return yz6.g(view, view, -1, -2);
    }
}
