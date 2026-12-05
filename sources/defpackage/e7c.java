package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class e7c extends qy5 {
    public boolean e;
    public final f7c f;

    public e7c(f7c f7cVar) {
        this.f = f7cVar;
    }

    @Override
    public final void a(RecyclerView recyclerView, ue9 ue9Var) {
        super.a(recyclerView, ue9Var);
        ue9Var.a.setPressed(false);
    }

    @Override
    public final int f(RecyclerView recyclerView, ue9 ue9Var) {
        f7c f7cVar = this.f;
        ArrayList arrayList = f7cVar.b;
        int m = qy5.m(0, 0);
        int b = ue9Var.b();
        if (b >= 0 && b < arrayList.size() && ((x6c) arrayList.get(b)).c != null && ne2.y(15, f7cVar.f())) {
            TLRPC.TL_forumTopic tL_forumTopic = ((x6c) arrayList.get(b)).c;
            if (f7cVar.b0.isEmpty()) {
                View view = ue9Var.a;
                if ((view instanceof c7c) && tL_forumTopic.id == 1) {
                    this.e = true;
                    ((c7c) view).setSliding(true);
                    return qy5.m(0, 4);
                }
            }
            if (tL_forumTopic.pinned) {
                return qy5.m(3, 0);
            }
        }
        return m;
    }

    @Override
    public final boolean l() {
        return !this.f.b0.isEmpty();
    }

    @Override
    public final boolean o(RecyclerView recyclerView, ue9 ue9Var, ue9 ue9Var2) {
        int b;
        f7c f7cVar = this.f;
        ArrayList arrayList = f7cVar.b;
        if (ue9Var.f == ue9Var2.f && (b = ue9Var2.b()) >= 0 && b < arrayList.size() && ((x6c) arrayList.get(b)).c != null && ((x6c) arrayList.get(b)).c.pinned) {
            w6c w6cVar = f7cVar.r;
            int b2 = ue9Var.b();
            int b3 = ue9Var2.b();
            f7c f7cVar2 = w6cVar.d;
            ArrayList arrayList2 = f7cVar2.b;
            arrayList2.add(b3, (x6c) arrayList2.remove(b2));
            de9 itemAnimator = f7cVar2.O.getItemAnimator();
            t6c t6cVar = f7cVar2.J0;
            if (itemAnimator != t6cVar) {
                f7cVar2.O.setItemAnimator(t6cVar);
            }
            w6cVar.j(b2, b3);
            return true;
        }
        return false;
    }

    @Override
    public final void q(ue9 ue9Var, int i) {
        f7c f7cVar = this.f;
        if (i == 0) {
            ArrayList arrayList = f7cVar.b;
            ArrayList arrayList2 = new ArrayList();
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                TLRPC.TL_forumTopic tL_forumTopic = ((x6c) arrayList.get(i2)).c;
                if (tL_forumTopic != null && tL_forumTopic.pinned) {
                    arrayList2.add(Integer.valueOf(tL_forumTopic.id));
                }
            }
            f7cVar.getMessagesController().j4.w(arrayList2, f7cVar.a);
            return;
        }
        f7cVar.O.M0(false);
        ue9Var.a.setPressed(true);
    }

    @Override
    public final void r(ue9 ue9Var) {
        if (ue9Var != null) {
            c7c c7cVar = (c7c) ue9Var.a;
            TLRPC.TL_forumTopic tL_forumTopic = c7cVar.O;
            f7c f7cVar = this.f;
            if (tL_forumTopic != null) {
                e6c e6cVar = f7cVar.getMessagesController().j4;
                long j = f7cVar.a;
                TLRPC.TL_forumTopic tL_forumTopic2 = c7cVar.O;
                e6cVar.A(tL_forumTopic2.id, j, tL_forumTopic2.hidden);
            }
            f7cVar.d1 = c7cVar;
            int i = d7c.o3;
            f7cVar.O.H1(!c7cVar.O.hidden, c7cVar);
            f7cVar.Z0(true, true);
            TLRPC.TL_forumTopic tL_forumTopic3 = c7cVar.d5;
            if (tL_forumTopic3 != null) {
                c7cVar.setTopicIcon(tL_forumTopic3);
            }
        }
    }
}
