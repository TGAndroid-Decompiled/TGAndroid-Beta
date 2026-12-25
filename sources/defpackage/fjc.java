package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class fjc extends g76 {
    public boolean e;
    public final gjc f;

    public fjc(gjc gjcVar) {
        this.f = gjcVar;
    }

    @Override
    public final void a(RecyclerView recyclerView, vo9 vo9Var) {
        super.a(recyclerView, vo9Var);
        vo9Var.a.setPressed(false);
    }

    @Override
    public final int f(RecyclerView recyclerView, vo9 vo9Var) {
        gjc gjcVar = this.f;
        ArrayList arrayList = gjcVar.b;
        int m = g76.m(0, 0);
        int b = vo9Var.b();
        if (b >= 0 && b < arrayList.size() && ((zic) arrayList.get(b)).c != null && fh2.y(15, gjcVar.e())) {
            TLRPC.TL_forumTopic tL_forumTopic = ((zic) arrayList.get(b)).c;
            if (gjcVar.e0.isEmpty()) {
                View view = vo9Var.a;
                if ((view instanceof djc) && tL_forumTopic.id == 1) {
                    this.e = true;
                    ((djc) view).setSliding(true);
                    return g76.m(0, 4);
                }
            }
            if (tL_forumTopic.pinned) {
                return g76.m(3, 0);
            }
        }
        return m;
    }

    @Override
    public final boolean l() {
        return !this.f.e0.isEmpty();
    }

    @Override
    public final boolean o(RecyclerView recyclerView, vo9 vo9Var, vo9 vo9Var2) {
        int b;
        gjc gjcVar = this.f;
        ArrayList arrayList = gjcVar.b;
        if (vo9Var.f == vo9Var2.f && (b = vo9Var2.b()) >= 0 && b < arrayList.size() && ((zic) arrayList.get(b)).c != null && ((zic) arrayList.get(b)).c.pinned) {
            yic yicVar = gjcVar.r;
            int b2 = vo9Var.b();
            int b3 = vo9Var2.b();
            gjc gjcVar2 = yicVar.d;
            ArrayList arrayList2 = gjcVar2.b;
            arrayList2.add(b3, (zic) arrayList2.remove(b2));
            eo9 itemAnimator = gjcVar2.R.getItemAnimator();
            vic vicVar = gjcVar2.M0;
            if (itemAnimator != vicVar) {
                gjcVar2.R.setItemAnimator(vicVar);
            }
            yicVar.j(b2, b3);
            return true;
        }
        return false;
    }

    @Override
    public final void q(vo9 vo9Var, int i) {
        gjc gjcVar = this.f;
        if (i == 0) {
            ArrayList arrayList = gjcVar.b;
            ArrayList arrayList2 = new ArrayList();
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                TLRPC.TL_forumTopic tL_forumTopic = ((zic) arrayList.get(i2)).c;
                if (tL_forumTopic != null && tL_forumTopic.pinned) {
                    arrayList2.add(Integer.valueOf(tL_forumTopic.id));
                }
            }
            gjcVar.getMessagesController().m4.x(arrayList2, gjcVar.a);
            return;
        }
        gjcVar.R.P0(false);
        vo9Var.a.setPressed(true);
    }

    @Override
    public final void r(vo9 vo9Var) {
        if (vo9Var != null) {
            djc djcVar = (djc) vo9Var.a;
            TLRPC.TL_forumTopic tL_forumTopic = djcVar.Q;
            gjc gjcVar = this.f;
            if (tL_forumTopic != null) {
                gic gicVar = gjcVar.getMessagesController().m4;
                long j = gjcVar.a;
                TLRPC.TL_forumTopic tL_forumTopic2 = djcVar.Q;
                gicVar.B(tL_forumTopic2.id, j, tL_forumTopic2.hidden);
            }
            gjcVar.g1 = djcVar;
            int i = ejc.r3;
            gjcVar.R.K1(!djcVar.Q.hidden, djcVar);
            gjcVar.h1(true, true);
            TLRPC.TL_forumTopic tL_forumTopic3 = djcVar.f5;
            if (tL_forumTopic3 != null) {
                djcVar.setTopicIcon(tL_forumTopic3);
            }
        }
    }
}
