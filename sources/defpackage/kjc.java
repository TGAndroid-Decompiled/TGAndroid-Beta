package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class kjc extends oa {
    public final mjc d;

    public kjc(mjc mjcVar) {
        this.d = mjcVar;
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        int i = vo9Var.f;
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
        return ((ljc) this.d.d.get(i)).a;
    }

    @Override
    public final void t(vo9 vo9Var, int i) {
        long j;
        String M0;
        mjc mjcVar = this.d;
        ArrayList arrayList = mjcVar.d;
        if (((ljc) arrayList.get(i)).a == 2) {
            nhc nhcVar = (nhc) vo9Var.a;
            long j2 = mjcVar.c;
            TLRPC.TL_forumTopic tL_forumTopic = ((ljc) arrayList.get(i)).c;
            yg0 yg0Var = nhcVar.b;
            boolean z = false;
            nx4.p(yg0Var, tL_forumTopic, false, false, null);
            if (yg0Var != null && yg0Var.getImageReceiver() != null && (yg0Var.getImageReceiver().s() instanceof mx4)) {
                ((mx4) yg0Var.getImageReceiver().s()).a(d7c.v0(null, d7c.W8, false));
            }
            nhcVar.c.setText(tL_forumTopic.title);
            TextView textView = nhcVar.d;
            cq7 w1 = cq7.w1(yuc.w0);
            if (w1.getMessagesController().t2(j2, tL_forumTopic.id, null)) {
                int i2 = w1.c4.getInt("notifyuntil_" + t48.p(j2, j, false), 0);
                if (i2 >= w1.getConnectionsManager().getCurrentTime()) {
                    M0 = uo6.a0("NotificationsMutedForHint", null, 2131747465, uo6.c0(i2));
                } else {
                    M0 = uo6.M0(2131747466, null);
                }
            } else {
                M0 = uo6.M0(2131747421, null);
            }
            textView.setText(M0);
            if (i == arrayList.size() - 1 || ((ljc) arrayList.get(i + 1)).a == 2) {
                z = true;
            }
            nhcVar.a = z;
        }
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        w3c w3cVar;
        View view = null;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        w3c w3cVar2 = new w3c(viewGroup.getContext());
                        w3cVar2.k(uo6.M0(2131747480, null), false);
                        w3cVar2.g(-1, d7c.j7);
                        f8c.h(d7c.X5, null, w3cVar2);
                        w3cVar = w3cVar2;
                    }
                    return jz6.h(view, view, -1, -2);
                }
                w3cVar = new qua(viewGroup.getContext(), (hd9) null);
            } else {
                Context context = viewGroup.getContext();
                ?? frameLayout = new FrameLayout(context);
                yg0 yg0Var = new yg0(context);
                frameLayout.b = yg0Var;
                frameLayout.addView(yg0Var, eff.d(30, 30.0f, 16, 20.0f, 0.0f, 0.0f, 0.0f));
                TextView textView = new TextView(context);
                frameLayout.c = textView;
                pl4.w(textView, d7c.A6, null, 1, 16.0f);
                textView.setMaxLines(1);
                frameLayout.addView(textView, eff.d(-1, -2.0f, 0, 72.0f, 8.0f, 12.0f, 0.0f));
                TextView textView2 = new TextView(context);
                frameLayout.d = textView2;
                f8c.X(textView2, d7c.s6, null);
                textView2.setTextSize(1, 14.0f);
                frameLayout.addView(textView2, eff.d(-1, -2.0f, 0, 72.0f, 32.0f, 12.0f, 0.0f));
                f8c.h(d7c.X5, null, frameLayout);
                w3cVar = frameLayout;
            }
        } else {
            w3c w3cVar3 = new w3c(viewGroup.getContext());
            w3cVar3.o(2131232114, uo6.M0(2131747488, null), true);
            w3cVar3.g(d7c.p6, d7c.o6);
            f8c.h(d7c.X5, null, w3cVar3);
            w3cVar = w3cVar3;
        }
        view = w3cVar;
        return jz6.h(view, view, -1, -2);
    }
}
