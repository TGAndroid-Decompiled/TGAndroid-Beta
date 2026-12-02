package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class q5c extends fy5 {
    public boolean e;
    public final r5c f;

    public q5c(r5c r5cVar) {
        this.f = r5cVar;
    }

    @Override
    public final void a(RecyclerView recyclerView, pd9 pd9Var) {
        super.a(recyclerView, pd9Var);
        pd9Var.a.setPressed(false);
    }

    @Override
    public final int f(RecyclerView recyclerView, pd9 pd9Var) {
        r5c r5cVar = this.f;
        ArrayList arrayList = r5cVar.b;
        int m = fy5.m(0, 0);
        int b = pd9Var.b();
        if (b >= 0 && b < arrayList.size() && ((j5c) arrayList.get(b)).c != null && ne2.y(15, r5cVar.f())) {
            TLRPC.TL_forumTopic tL_forumTopic = ((j5c) arrayList.get(b)).c;
            if (r5cVar.b0.isEmpty()) {
                View view = pd9Var.a;
                if ((view instanceof o5c) && tL_forumTopic.id == 1) {
                    this.e = true;
                    ((o5c) view).setSliding(true);
                    return fy5.m(0, 4);
                }
            }
            if (tL_forumTopic.pinned) {
                return fy5.m(3, 0);
            }
        }
        return m;
    }

    @Override
    public final boolean l() {
        return !this.f.b0.isEmpty();
    }

    @Override
    public final boolean o(RecyclerView recyclerView, pd9 pd9Var, pd9 pd9Var2) {
        int b;
        r5c r5cVar = this.f;
        ArrayList arrayList = r5cVar.b;
        if (pd9Var.f == pd9Var2.f && (b = pd9Var2.b()) >= 0 && b < arrayList.size() && ((j5c) arrayList.get(b)).c != null && ((j5c) arrayList.get(b)).c.pinned) {
            i5c i5cVar = r5cVar.r;
            int b2 = pd9Var.b();
            int b3 = pd9Var2.b();
            r5c r5cVar2 = i5cVar.d;
            ArrayList arrayList2 = r5cVar2.b;
            arrayList2.add(b3, (j5c) arrayList2.remove(b2));
            xc9 itemAnimator = r5cVar2.O.getItemAnimator();
            f5c f5cVar = r5cVar2.J0;
            if (itemAnimator != f5cVar) {
                r5cVar2.O.setItemAnimator(f5cVar);
            }
            i5cVar.j(b2, b3);
            return true;
        }
        return false;
    }

    @Override
    public final void q(pd9 pd9Var, int i) {
        r5c r5cVar = this.f;
        if (i == 0) {
            ArrayList arrayList = r5cVar.b;
            ArrayList arrayList2 = new ArrayList();
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                TLRPC.TL_forumTopic tL_forumTopic = ((j5c) arrayList.get(i2)).c;
                if (tL_forumTopic != null && tL_forumTopic.pinned) {
                    arrayList2.add(Integer.valueOf(tL_forumTopic.id));
                }
            }
            r5cVar.getMessagesController().h4.w(arrayList2, r5cVar.a);
            return;
        }
        r5cVar.O.M0(false);
        pd9Var.a.setPressed(true);
    }

    @Override
    public final void r(pd9 pd9Var) {
        if (pd9Var != null) {
            o5c o5cVar = (o5c) pd9Var.a;
            TLRPC.TL_forumTopic tL_forumTopic = o5cVar.O;
            r5c r5cVar = this.f;
            if (tL_forumTopic != null) {
                q4c q4cVar = r5cVar.getMessagesController().h4;
                long j = r5cVar.a;
                TLRPC.TL_forumTopic tL_forumTopic2 = o5cVar.O;
                q4cVar.A(tL_forumTopic2.id, j, tL_forumTopic2.hidden);
            }
            r5cVar.d1 = o5cVar;
            int i = p5c.o3;
            r5cVar.O.I1(!o5cVar.O.hidden, o5cVar);
            r5cVar.Z0(true, true);
            TLRPC.TL_forumTopic tL_forumTopic3 = o5cVar.d5;
            if (tL_forumTopic3 != null) {
                o5cVar.setTopicIcon(tL_forumTopic3);
            }
        }
    }
}
