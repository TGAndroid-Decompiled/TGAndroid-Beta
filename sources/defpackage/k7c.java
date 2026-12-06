package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class k7c extends vy5 {
    public boolean e;
    public final l7c f;

    public k7c(l7c l7cVar) {
        this.f = l7cVar;
    }

    @Override
    public final void a(RecyclerView recyclerView, ef9 ef9Var) {
        super.a(recyclerView, ef9Var);
        ef9Var.a.setPressed(false);
    }

    @Override
    public final int f(RecyclerView recyclerView, ef9 ef9Var) {
        l7c l7cVar = this.f;
        ArrayList arrayList = l7cVar.b;
        int m = vy5.m(0, 0);
        int b = ef9Var.b();
        if (b >= 0 && b < arrayList.size() && ((e7c) arrayList.get(b)).c != null && se2.y(15, l7cVar.f())) {
            TLRPC.TL_forumTopic tL_forumTopic = ((e7c) arrayList.get(b)).c;
            if (l7cVar.b0.isEmpty()) {
                View view = ef9Var.a;
                if ((view instanceof i7c) && tL_forumTopic.id == 1) {
                    this.e = true;
                    ((i7c) view).setSliding(true);
                    return vy5.m(0, 4);
                }
            }
            if (tL_forumTopic.pinned) {
                return vy5.m(3, 0);
            }
        }
        return m;
    }

    @Override
    public final boolean l() {
        return !this.f.b0.isEmpty();
    }

    @Override
    public final boolean o(RecyclerView recyclerView, ef9 ef9Var, ef9 ef9Var2) {
        int b;
        l7c l7cVar = this.f;
        ArrayList arrayList = l7cVar.b;
        if (ef9Var.f == ef9Var2.f && (b = ef9Var2.b()) >= 0 && b < arrayList.size() && ((e7c) arrayList.get(b)).c != null && ((e7c) arrayList.get(b)).c.pinned) {
            d7c d7cVar = l7cVar.r;
            int b2 = ef9Var.b();
            int b3 = ef9Var2.b();
            l7c l7cVar2 = d7cVar.d;
            ArrayList arrayList2 = l7cVar2.b;
            arrayList2.add(b3, (e7c) arrayList2.remove(b2));
            ne9 itemAnimator = l7cVar2.O.getItemAnimator();
            a7c a7cVar = l7cVar2.J0;
            if (itemAnimator != a7cVar) {
                l7cVar2.O.setItemAnimator(a7cVar);
            }
            d7cVar.j(b2, b3);
            return true;
        }
        return false;
    }

    @Override
    public final void q(ef9 ef9Var, int i) {
        l7c l7cVar = this.f;
        if (i == 0) {
            ArrayList arrayList = l7cVar.b;
            ArrayList arrayList2 = new ArrayList();
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                TLRPC.TL_forumTopic tL_forumTopic = ((e7c) arrayList.get(i2)).c;
                if (tL_forumTopic != null && tL_forumTopic.pinned) {
                    arrayList2.add(Integer.valueOf(tL_forumTopic.id));
                }
            }
            l7cVar.getMessagesController().j4.w(arrayList2, l7cVar.a);
            return;
        }
        l7cVar.O.N0(false);
        ef9Var.a.setPressed(true);
    }

    @Override
    public final void r(ef9 ef9Var) {
        if (ef9Var != null) {
            i7c i7cVar = (i7c) ef9Var.a;
            TLRPC.TL_forumTopic tL_forumTopic = i7cVar.N;
            l7c l7cVar = this.f;
            if (tL_forumTopic != null) {
                l6c l6cVar = l7cVar.getMessagesController().j4;
                long j = l7cVar.a;
                TLRPC.TL_forumTopic tL_forumTopic2 = i7cVar.N;
                l6cVar.A(tL_forumTopic2.id, j, tL_forumTopic2.hidden);
            }
            l7cVar.d1 = i7cVar;
            int i = j7c.p3;
            l7cVar.O.I1(!i7cVar.N.hidden, i7cVar);
            l7cVar.Z0(true, true);
            TLRPC.TL_forumTopic tL_forumTopic3 = i7cVar.c5;
            if (tL_forumTopic3 != null) {
                i7cVar.setTopicIcon(tL_forumTopic3);
            }
        }
    }
}
