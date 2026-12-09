package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class e8c extends zz5 {
    public boolean e;
    public final f8c f;

    public e8c(f8c f8cVar) {
        this.f = f8cVar;
    }

    @Override
    public final void a(RecyclerView recyclerView, ig9 ig9Var) {
        super.a(recyclerView, ig9Var);
        ig9Var.a.setPressed(false);
    }

    @Override
    public final int f(RecyclerView recyclerView, ig9 ig9Var) {
        f8c f8cVar = this.f;
        ArrayList arrayList = f8cVar.b;
        int m = zz5.m(0, 0);
        int b = ig9Var.b();
        if (b >= 0 && b < arrayList.size() && ((y7c) arrayList.get(b)).c != null && we2.y(15, f8cVar.f())) {
            TLRPC.TL_forumTopic tL_forumTopic = ((y7c) arrayList.get(b)).c;
            if (f8cVar.b0.isEmpty()) {
                View view = ig9Var.a;
                if ((view instanceof c8c) && tL_forumTopic.id == 1) {
                    this.e = true;
                    ((c8c) view).setSliding(true);
                    return zz5.m(0, 4);
                }
            }
            if (tL_forumTopic.pinned) {
                return zz5.m(3, 0);
            }
        }
        return m;
    }

    @Override
    public final boolean l() {
        return !this.f.b0.isEmpty();
    }

    @Override
    public final boolean o(RecyclerView recyclerView, ig9 ig9Var, ig9 ig9Var2) {
        int b;
        f8c f8cVar = this.f;
        ArrayList arrayList = f8cVar.b;
        if (ig9Var.f == ig9Var2.f && (b = ig9Var2.b()) >= 0 && b < arrayList.size() && ((y7c) arrayList.get(b)).c != null && ((y7c) arrayList.get(b)).c.pinned) {
            x7c x7cVar = f8cVar.r;
            int b2 = ig9Var.b();
            int b3 = ig9Var2.b();
            f8c f8cVar2 = x7cVar.d;
            ArrayList arrayList2 = f8cVar2.b;
            arrayList2.add(b3, (y7c) arrayList2.remove(b2));
            rf9 itemAnimator = f8cVar2.O.getItemAnimator();
            u7c u7cVar = f8cVar2.J0;
            if (itemAnimator != u7cVar) {
                f8cVar2.O.setItemAnimator(u7cVar);
            }
            x7cVar.j(b2, b3);
            return true;
        }
        return false;
    }

    @Override
    public final void q(ig9 ig9Var, int i) {
        f8c f8cVar = this.f;
        if (i == 0) {
            ArrayList arrayList = f8cVar.b;
            ArrayList arrayList2 = new ArrayList();
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                TLRPC.TL_forumTopic tL_forumTopic = ((y7c) arrayList.get(i2)).c;
                if (tL_forumTopic != null && tL_forumTopic.pinned) {
                    arrayList2.add(Integer.valueOf(tL_forumTopic.id));
                }
            }
            f8cVar.getMessagesController().j4.w(arrayList2, f8cVar.a);
            return;
        }
        f8cVar.O.N0(false);
        ig9Var.a.setPressed(true);
    }

    @Override
    public final void r(ig9 ig9Var) {
        if (ig9Var != null) {
            c8c c8cVar = (c8c) ig9Var.a;
            TLRPC.TL_forumTopic tL_forumTopic = c8cVar.N;
            f8c f8cVar = this.f;
            if (tL_forumTopic != null) {
                f7c f7cVar = f8cVar.getMessagesController().j4;
                long j = f8cVar.a;
                TLRPC.TL_forumTopic tL_forumTopic2 = c8cVar.N;
                f7cVar.A(tL_forumTopic2.id, j, tL_forumTopic2.hidden);
            }
            f8cVar.d1 = c8cVar;
            int i = d8c.p3;
            f8cVar.O.I1(!c8cVar.N.hidden, c8cVar);
            f8cVar.Z0(true, true);
            TLRPC.TL_forumTopic tL_forumTopic3 = c8cVar.c5;
            if (tL_forumTopic3 != null) {
                c8cVar.setTopicIcon(tL_forumTopic3);
            }
        }
    }
}
