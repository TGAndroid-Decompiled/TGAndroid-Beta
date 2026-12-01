package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class s4c extends kx5 {
    public boolean e;
    public final t4c f;

    public s4c(t4c t4cVar) {
        this.f = t4cVar;
    }

    @Override
    public final void a(RecyclerView recyclerView, vc9 vc9Var) {
        super.a(recyclerView, vc9Var);
        vc9Var.a.setPressed(false);
    }

    @Override
    public final int f(RecyclerView recyclerView, vc9 vc9Var) {
        t4c t4cVar = this.f;
        ArrayList arrayList = t4cVar.b;
        int m = kx5.m(0, 0);
        int b = vc9Var.b();
        if (b >= 0 && b < arrayList.size() && ((l4c) arrayList.get(b)).c != null && ae2.y(15, t4cVar.f())) {
            TLRPC.TL_forumTopic tL_forumTopic = ((l4c) arrayList.get(b)).c;
            if (t4cVar.b0.isEmpty()) {
                View view = vc9Var.a;
                if ((view instanceof q4c) && tL_forumTopic.id == 1) {
                    this.e = true;
                    ((q4c) view).setSliding(true);
                    return kx5.m(0, 4);
                }
            }
            if (tL_forumTopic.pinned) {
                return kx5.m(3, 0);
            }
        }
        return m;
    }

    @Override
    public final boolean l() {
        return !this.f.b0.isEmpty();
    }

    @Override
    public final boolean o(RecyclerView recyclerView, vc9 vc9Var, vc9 vc9Var2) {
        int b;
        t4c t4cVar = this.f;
        ArrayList arrayList = t4cVar.b;
        if (vc9Var.f == vc9Var2.f && (b = vc9Var2.b()) >= 0 && b < arrayList.size() && ((l4c) arrayList.get(b)).c != null && ((l4c) arrayList.get(b)).c.pinned) {
            k4c k4cVar = t4cVar.r;
            int b2 = vc9Var.b();
            int b3 = vc9Var2.b();
            t4c t4cVar2 = k4cVar.d;
            ArrayList arrayList2 = t4cVar2.b;
            arrayList2.add(b3, (l4c) arrayList2.remove(b2));
            dc9 itemAnimator = t4cVar2.O.getItemAnimator();
            h4c h4cVar = t4cVar2.J0;
            if (itemAnimator != h4cVar) {
                t4cVar2.O.setItemAnimator(h4cVar);
            }
            k4cVar.j(b2, b3);
            return true;
        }
        return false;
    }

    @Override
    public final void q(vc9 vc9Var, int i) {
        t4c t4cVar = this.f;
        if (i == 0) {
            ArrayList arrayList = t4cVar.b;
            ArrayList arrayList2 = new ArrayList();
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                TLRPC.TL_forumTopic tL_forumTopic = ((l4c) arrayList.get(i2)).c;
                if (tL_forumTopic != null && tL_forumTopic.pinned) {
                    arrayList2.add(Integer.valueOf(tL_forumTopic.id));
                }
            }
            t4cVar.getMessagesController().h4.w(arrayList2, t4cVar.a);
            return;
        }
        t4cVar.O.M0(false);
        vc9Var.a.setPressed(true);
    }

    @Override
    public final void r(vc9 vc9Var) {
        if (vc9Var != null) {
            q4c q4cVar = (q4c) vc9Var.a;
            TLRPC.TL_forumTopic tL_forumTopic = q4cVar.O;
            t4c t4cVar = this.f;
            if (tL_forumTopic != null) {
                s3c s3cVar = t4cVar.getMessagesController().h4;
                long j = t4cVar.a;
                TLRPC.TL_forumTopic tL_forumTopic2 = q4cVar.O;
                s3cVar.A(tL_forumTopic2.id, j, tL_forumTopic2.hidden);
            }
            t4cVar.d1 = q4cVar;
            int i = r4c.o3;
            t4cVar.O.H1(!q4cVar.O.hidden, q4cVar);
            t4cVar.Y0(true, true);
            TLRPC.TL_forumTopic tL_forumTopic3 = q4cVar.d5;
            if (tL_forumTopic3 != null) {
                q4cVar.setTopicIcon(tL_forumTopic3);
            }
        }
    }
}
