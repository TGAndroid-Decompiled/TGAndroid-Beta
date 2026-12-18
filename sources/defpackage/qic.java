package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class qic extends oa {
    public final sic d;

    public qic(sic sicVar) {
        this.d = sicVar;
    }

    @Override
    public final boolean D(co9 co9Var) {
        int i = co9Var.f;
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
        return ((ric) this.d.d.get(i)).a;
    }

    @Override
    public final void t(co9 co9Var, int i) {
        long j;
        String M0;
        sic sicVar = this.d;
        ArrayList arrayList = sicVar.d;
        if (((ric) arrayList.get(i)).a == 2) {
            rgc rgcVar = (rgc) co9Var.a;
            long j2 = sicVar.c;
            TLRPC.TL_forumTopic tL_forumTopic = ((ric) arrayList.get(i)).c;
            xf0 xf0Var = rgcVar.b;
            boolean z = false;
            lw4.p(xf0Var, tL_forumTopic, false, false, null);
            if (xf0Var != null && xf0Var.getImageReceiver() != null && (xf0Var.getImageReceiver().s() instanceof kw4)) {
                ((kw4) xf0Var.getImageReceiver().s()).a(j6c.v0(null, j6c.W8, false));
            }
            rgcVar.c.setText(tL_forumTopic.title);
            TextView textView = rgcVar.d;
            ep7 s1 = ep7.s1(ztc.w0);
            if (s1.getMessagesController().p2(j2, tL_forumTopic.id, null)) {
                int i2 = s1.c4.getInt("notifyuntil_" + t38.p(j2, j, false), 0);
                if (i2 >= s1.getConnectionsManager().getCurrentTime()) {
                    M0 = on6.a0("NotificationsMutedForHint", null, 2131747506, on6.c0(i2));
                } else {
                    M0 = on6.M0(2131747507, null);
                }
            } else {
                M0 = on6.M0(2131747462, null);
            }
            textView.setText(M0);
            if (i == arrayList.size() - 1 || ((ric) arrayList.get(i + 1)).a == 2) {
                z = true;
            }
            rgcVar.a = z;
        }
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        b3c b3cVar;
        View view = null;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        b3c b3cVar2 = new b3c(viewGroup.getContext());
                        b3cVar2.k(on6.M0(2131747521, null), false);
                        b3cVar2.g(-1, j6c.j7);
                        m7c.h(j6c.X5, null, b3cVar2);
                        b3cVar = b3cVar2;
                    }
                    return ny6.g(view, view, -1, -2);
                }
                b3cVar = new aua(viewGroup.getContext(), (le9) null);
            } else {
                Context context = viewGroup.getContext();
                ?? frameLayout = new FrameLayout(context);
                xf0 xf0Var = new xf0(context);
                frameLayout.b = xf0Var;
                frameLayout.addView(xf0Var, zdf.d(30, 30.0f, 16, 20.0f, 0.0f, 0.0f, 0.0f));
                TextView textView = new TextView(context);
                frameLayout.c = textView;
                nk4.w(textView, j6c.A6, null, 1, 16.0f);
                textView.setMaxLines(1);
                frameLayout.addView(textView, zdf.d(-1, -2.0f, 0, 72.0f, 8.0f, 12.0f, 0.0f));
                TextView textView2 = new TextView(context);
                frameLayout.d = textView2;
                m7c.X(textView2, j6c.s6, null);
                textView2.setTextSize(1, 14.0f);
                frameLayout.addView(textView2, zdf.d(-1, -2.0f, 0, 72.0f, 32.0f, 12.0f, 0.0f));
                m7c.h(j6c.X5, null, frameLayout);
                b3cVar = frameLayout;
            }
        } else {
            b3c b3cVar3 = new b3c(viewGroup.getContext());
            b3cVar3.o(2131232113, on6.M0(2131747529, null), true);
            b3cVar3.g(j6c.p6, j6c.o6);
            m7c.h(j6c.X5, null, b3cVar3);
            b3cVar = b3cVar3;
        }
        view = b3cVar;
        return ny6.g(view, view, -1, -2);
    }
}
