package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class fac extends oa {
    public final hac d;

    public fac(hac hacVar) {
        this.d = hacVar;
    }

    @Override
    public final boolean D(fh9 fh9Var) {
        int i = fh9Var.f;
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
        return ((gac) this.d.d.get(i)).a;
    }

    @Override
    public final void t(fh9 fh9Var, int i) {
        long j;
        String M0;
        hac hacVar = this.d;
        ArrayList arrayList = hacVar.d;
        if (((gac) arrayList.get(i)).a == 2) {
            i8c i8cVar = (i8c) fh9Var.a;
            long j2 = hacVar.c;
            TLRPC.TL_forumTopic tL_forumTopic = ((gac) arrayList.get(i)).c;
            mf0 mf0Var = i8cVar.b;
            boolean z = false;
            ps4.p(mf0Var, tL_forumTopic, false, false, null);
            if (mf0Var != null && mf0Var.getImageReceiver() != null && (mf0Var.getImageReceiver().t() instanceof os4)) {
                ((os4) mf0Var.getImageReceiver().t()).a(eyb.v0(null, eyb.W8, false));
            }
            i8cVar.c.setText(tL_forumTopic.title);
            TextView textView = i8cVar.d;
            mj7 s1 = mj7.s1(glc.t0);
            if (s1.getMessagesController().p2(j2, tL_forumTopic.id, null)) {
                int i2 = s1.Z3.getInt("notifyuntil_" + qx7.p(j2, j, false), 0);
                if (i2 >= s1.getConnectionsManager().getCurrentTime()) {
                    M0 = ii6.a0("NotificationsMutedForHint", null, 2131747542, ii6.c0(i2));
                } else {
                    M0 = ii6.M0(2131747543, null);
                }
            } else {
                M0 = ii6.M0(2131747498, null);
            }
            textView.setText(M0);
            if (i == arrayList.size() - 1 || ((gac) arrayList.get(i + 1)).a == 2) {
                z = true;
            }
            i8cVar.a = z;
        }
    }

    @Override
    public final fh9 x(ViewGroup viewGroup, int i) {
        yub yubVar;
        View view = null;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        yub yubVar2 = new yub(viewGroup.getContext());
                        yubVar2.k(ii6.M0(2131747557, null), false);
                        yubVar2.g(-1, eyb.j7);
                        gzb.h(eyb.X5, null, yubVar2);
                        yubVar = yubVar2;
                    }
                    return e37.h(view, view, -1, -2);
                }
                yubVar = new ama(viewGroup.getContext(), (qs9) null);
            } else {
                Context context = viewGroup.getContext();
                ?? frameLayout = new FrameLayout(context);
                mf0 mf0Var = new mf0(context);
                frameLayout.b = mf0Var;
                frameLayout.addView(mf0Var, j3f.d(30, 30.0f, 16, 20.0f, 0.0f, 0.0f, 0.0f));
                TextView textView = new TextView(context);
                frameLayout.c = textView;
                zu2.s(textView, eyb.A6, null, 1, 16.0f);
                textView.setMaxLines(1);
                frameLayout.addView(textView, j3f.d(-1, -2.0f, 0, 72.0f, 8.0f, 12.0f, 0.0f));
                TextView textView2 = new TextView(context);
                frameLayout.d = textView2;
                gzb.X(textView2, eyb.s6, null);
                textView2.setTextSize(1, 14.0f);
                frameLayout.addView(textView2, j3f.d(-1, -2.0f, 0, 72.0f, 32.0f, 12.0f, 0.0f));
                gzb.h(eyb.X5, null, frameLayout);
                yubVar = frameLayout;
            }
        } else {
            yub yubVar3 = new yub(viewGroup.getContext());
            yubVar3.o(2131232109, ii6.M0(2131747565, null), true);
            yubVar3.g(eyb.p6, eyb.o6);
            gzb.h(eyb.X5, null, yubVar3);
            yubVar = yubVar3;
        }
        view = yubVar;
        return e37.h(view, view, -1, -2);
    }
}
