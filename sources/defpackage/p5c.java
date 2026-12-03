package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class p5c extends ey5 {
    public boolean e;
    public final q5c f;

    public p5c(q5c q5cVar) {
        this.f = q5cVar;
    }

    @Override
    public final void a(RecyclerView recyclerView, od9 od9Var) {
        super.a(recyclerView, od9Var);
        od9Var.a.setPressed(false);
    }

    @Override
    public final int f(RecyclerView recyclerView, od9 od9Var) {
        q5c q5cVar = this.f;
        ArrayList arrayList = q5cVar.b;
        int m = ey5.m(0, 0);
        int b = od9Var.b();
        if (b >= 0 && b < arrayList.size() && ((i5c) arrayList.get(b)).c != null && ne2.y(15, q5cVar.f())) {
            TLRPC.TL_forumTopic tL_forumTopic = ((i5c) arrayList.get(b)).c;
            if (q5cVar.b0.isEmpty()) {
                View view = od9Var.a;
                if ((view instanceof n5c) && tL_forumTopic.id == 1) {
                    this.e = true;
                    ((n5c) view).setSliding(true);
                    return ey5.m(0, 4);
                }
            }
            if (tL_forumTopic.pinned) {
                return ey5.m(3, 0);
            }
        }
        return m;
    }

    @Override
    public final boolean l() {
        return !this.f.b0.isEmpty();
    }

    @Override
    public final boolean o(RecyclerView recyclerView, od9 od9Var, od9 od9Var2) {
        int b;
        q5c q5cVar = this.f;
        ArrayList arrayList = q5cVar.b;
        if (od9Var.f == od9Var2.f && (b = od9Var2.b()) >= 0 && b < arrayList.size() && ((i5c) arrayList.get(b)).c != null && ((i5c) arrayList.get(b)).c.pinned) {
            h5c h5cVar = q5cVar.r;
            int b2 = od9Var.b();
            int b3 = od9Var2.b();
            q5c q5cVar2 = h5cVar.d;
            ArrayList arrayList2 = q5cVar2.b;
            arrayList2.add(b3, (i5c) arrayList2.remove(b2));
            wc9 itemAnimator = q5cVar2.O.getItemAnimator();
            e5c e5cVar = q5cVar2.J0;
            if (itemAnimator != e5cVar) {
                q5cVar2.O.setItemAnimator(e5cVar);
            }
            h5cVar.j(b2, b3);
            return true;
        }
        return false;
    }

    @Override
    public final void q(od9 od9Var, int i) {
        q5c q5cVar = this.f;
        if (i == 0) {
            ArrayList arrayList = q5cVar.b;
            ArrayList arrayList2 = new ArrayList();
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                TLRPC.TL_forumTopic tL_forumTopic = ((i5c) arrayList.get(i2)).c;
                if (tL_forumTopic != null && tL_forumTopic.pinned) {
                    arrayList2.add(Integer.valueOf(tL_forumTopic.id));
                }
            }
            q5cVar.getMessagesController().h4.w(arrayList2, q5cVar.a);
            return;
        }
        q5cVar.O.M0(false);
        od9Var.a.setPressed(true);
    }

    @Override
    public final void r(od9 od9Var) {
        if (od9Var != null) {
            n5c n5cVar = (n5c) od9Var.a;
            TLRPC.TL_forumTopic tL_forumTopic = n5cVar.O;
            q5c q5cVar = this.f;
            if (tL_forumTopic != null) {
                p4c p4cVar = q5cVar.getMessagesController().h4;
                long j = q5cVar.a;
                TLRPC.TL_forumTopic tL_forumTopic2 = n5cVar.O;
                p4cVar.A(tL_forumTopic2.id, j, tL_forumTopic2.hidden);
            }
            q5cVar.d1 = n5cVar;
            int i = o5c.o3;
            q5cVar.O.I1(!n5cVar.O.hidden, n5cVar);
            q5cVar.Z0(true, true);
            TLRPC.TL_forumTopic tL_forumTopic3 = n5cVar.d5;
            if (tL_forumTopic3 != null) {
                n5cVar.setTopicIcon(tL_forumTopic3);
            }
        }
    }
}
