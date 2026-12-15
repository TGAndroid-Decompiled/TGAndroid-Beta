package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class r9c extends t06 {
    public boolean e;
    public final s9c f;

    public r9c(s9c s9cVar) {
        this.f = s9cVar;
    }

    @Override
    public final void a(RecyclerView recyclerView, bh9 bh9Var) {
        super.a(recyclerView, bh9Var);
        bh9Var.a.setPressed(false);
    }

    @Override
    public final int f(RecyclerView recyclerView, bh9 bh9Var) {
        s9c s9cVar = this.f;
        ArrayList arrayList = s9cVar.b;
        int m = t06.m(0, 0);
        int b = bh9Var.b();
        if (b >= 0 && b < arrayList.size() && ((l9c) arrayList.get(b)).c != null && bf2.y(15, s9cVar.f())) {
            TLRPC.TL_forumTopic tL_forumTopic = ((l9c) arrayList.get(b)).c;
            if (s9cVar.b0.isEmpty()) {
                View view = bh9Var.a;
                if ((view instanceof p9c) && tL_forumTopic.id == 1) {
                    this.e = true;
                    ((p9c) view).setSliding(true);
                    return t06.m(0, 4);
                }
            }
            if (tL_forumTopic.pinned) {
                return t06.m(3, 0);
            }
        }
        return m;
    }

    @Override
    public final boolean l() {
        return !this.f.b0.isEmpty();
    }

    @Override
    public final boolean o(RecyclerView recyclerView, bh9 bh9Var, bh9 bh9Var2) {
        int b;
        s9c s9cVar = this.f;
        ArrayList arrayList = s9cVar.b;
        if (bh9Var.f == bh9Var2.f && (b = bh9Var2.b()) >= 0 && b < arrayList.size() && ((l9c) arrayList.get(b)).c != null && ((l9c) arrayList.get(b)).c.pinned) {
            k9c k9cVar = s9cVar.r;
            int b2 = bh9Var.b();
            int b3 = bh9Var2.b();
            s9c s9cVar2 = k9cVar.d;
            ArrayList arrayList2 = s9cVar2.b;
            arrayList2.add(b3, (l9c) arrayList2.remove(b2));
            kg9 itemAnimator = s9cVar2.O.getItemAnimator();
            h9c h9cVar = s9cVar2.J0;
            if (itemAnimator != h9cVar) {
                s9cVar2.O.setItemAnimator(h9cVar);
            }
            k9cVar.j(b2, b3);
            return true;
        }
        return false;
    }

    @Override
    public final void q(bh9 bh9Var, int i) {
        s9c s9cVar = this.f;
        if (i == 0) {
            ArrayList arrayList = s9cVar.b;
            ArrayList arrayList2 = new ArrayList();
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                TLRPC.TL_forumTopic tL_forumTopic = ((l9c) arrayList.get(i2)).c;
                if (tL_forumTopic != null && tL_forumTopic.pinned) {
                    arrayList2.add(Integer.valueOf(tL_forumTopic.id));
                }
            }
            s9cVar.getMessagesController().j4.w(arrayList2, s9cVar.a);
            return;
        }
        s9cVar.O.O0(false);
        bh9Var.a.setPressed(true);
    }

    @Override
    public final void r(bh9 bh9Var) {
        if (bh9Var != null) {
            p9c p9cVar = (p9c) bh9Var.a;
            TLRPC.TL_forumTopic tL_forumTopic = p9cVar.N;
            s9c s9cVar = this.f;
            if (tL_forumTopic != null) {
                s8c s8cVar = s9cVar.getMessagesController().j4;
                long j = s9cVar.a;
                TLRPC.TL_forumTopic tL_forumTopic2 = p9cVar.N;
                s8cVar.A(tL_forumTopic2.id, j, tL_forumTopic2.hidden);
            }
            s9cVar.d1 = p9cVar;
            int i = q9c.p3;
            s9cVar.O.I1(!p9cVar.N.hidden, p9cVar);
            s9cVar.a1(true, true);
            TLRPC.TL_forumTopic tL_forumTopic3 = p9cVar.c5;
            if (tL_forumTopic3 != null) {
                p9cVar.setTopicIcon(tL_forumTopic3);
            }
        }
    }
}
