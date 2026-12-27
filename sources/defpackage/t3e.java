package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class t3e extends b76 {
    public boolean e;
    public final u3e f;

    public t3e(u3e u3eVar) {
        this.f = u3eVar;
    }

    @Override
    public final void a(RecyclerView recyclerView, pp9 pp9Var) {
        super.a(recyclerView, pp9Var);
        pp9Var.a.setPressed(false);
    }

    @Override
    public final int f(RecyclerView recyclerView, pp9 pp9Var) {
        u3e u3eVar = this.f;
        ArrayList arrayList = u3eVar.b;
        int m = b76.m(0, 0);
        int b = pp9Var.b();
        if (b >= 0 && b < arrayList.size() && ((n3e) arrayList.get(b)).c != null && yg2.y(15, u3eVar.e())) {
            TLRPC.TL_forumTopic tL_forumTopic = ((n3e) arrayList.get(b)).c;
            if (u3eVar.e0.isEmpty()) {
                View view = pp9Var.a;
                if ((view instanceof r3e) && tL_forumTopic.id == 1) {
                    this.e = true;
                    ((r3e) view).setSliding(true);
                    return b76.m(0, 4);
                }
            }
            if (tL_forumTopic.pinned) {
                return b76.m(3, 0);
            }
        }
        return m;
    }

    @Override
    public final boolean l() {
        return !this.f.e0.isEmpty();
    }

    @Override
    public final boolean o(RecyclerView recyclerView, pp9 pp9Var, pp9 pp9Var2) {
        int b;
        u3e u3eVar = this.f;
        ArrayList arrayList = u3eVar.b;
        if (pp9Var.f == pp9Var2.f && (b = pp9Var2.b()) >= 0 && b < arrayList.size() && ((n3e) arrayList.get(b)).c != null && ((n3e) arrayList.get(b)).c.pinned) {
            m3e m3eVar = u3eVar.r;
            int b2 = pp9Var.b();
            int b3 = pp9Var2.b();
            u3e u3eVar2 = m3eVar.d;
            ArrayList arrayList2 = u3eVar2.b;
            arrayList2.add(b3, (n3e) arrayList2.remove(b2));
            yo9 itemAnimator = u3eVar2.R.getItemAnimator();
            j3e j3eVar = u3eVar2.M0;
            if (itemAnimator != j3eVar) {
                u3eVar2.R.setItemAnimator(j3eVar);
            }
            m3eVar.j(b2, b3);
            return true;
        }
        return false;
    }

    @Override
    public final void q(pp9 pp9Var, int i) {
        u3e u3eVar = this.f;
        if (i == 0) {
            ArrayList arrayList = u3eVar.b;
            ArrayList arrayList2 = new ArrayList();
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                TLRPC.TL_forumTopic tL_forumTopic = ((n3e) arrayList.get(i2)).c;
                if (tL_forumTopic != null && tL_forumTopic.pinned) {
                    arrayList2.add(Integer.valueOf(tL_forumTopic.id));
                }
            }
            u3eVar.getMessagesController().m4.x(arrayList2, u3eVar.a);
            return;
        }
        u3eVar.R.P0(false);
        pp9Var.a.setPressed(true);
    }

    @Override
    public final void r(pp9 pp9Var) {
        if (pp9Var != null) {
            r3e r3eVar = (r3e) pp9Var.a;
            TLRPC.TL_forumTopic tL_forumTopic = r3eVar.Q;
            u3e u3eVar = this.f;
            if (tL_forumTopic != null) {
                u2e u2eVar = u3eVar.getMessagesController().m4;
                long j = u3eVar.a;
                TLRPC.TL_forumTopic tL_forumTopic2 = r3eVar.Q;
                u2eVar.B(tL_forumTopic2.id, j, tL_forumTopic2.hidden);
            }
            u3eVar.g1 = r3eVar;
            int i = s3e.r3;
            u3eVar.R.K1(!r3eVar.Q.hidden, r3eVar);
            u3eVar.h1(true, true);
            TLRPC.TL_forumTopic tL_forumTopic3 = r3eVar.g5;
            if (tL_forumTopic3 != null) {
                r3eVar.setTopicIcon(tL_forumTopic3);
            }
        }
    }
}
