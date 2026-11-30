package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class q3c extends mw5 {
    public boolean e;
    public final r3c f;

    public q3c(r3c r3cVar) {
        this.f = r3cVar;
    }

    @Override
    public final void a(RecyclerView recyclerView, ub9 ub9Var) {
        super.a(recyclerView, ub9Var);
        ub9Var.a.setPressed(false);
    }

    @Override
    public final int f(RecyclerView recyclerView, ub9 ub9Var) {
        r3c r3cVar = this.f;
        ArrayList arrayList = r3cVar.b;
        int m = mw5.m(0, 0);
        int b = ub9Var.b();
        if (b >= 0 && b < arrayList.size() && ((i3c) arrayList.get(b)).c != null && gd2.y(15, r3cVar.e())) {
            TLRPC.TL_forumTopic tL_forumTopic = ((i3c) arrayList.get(b)).c;
            if (r3cVar.b0.isEmpty()) {
                View view = ub9Var.a;
                if ((view instanceof n3c) && tL_forumTopic.id == 1) {
                    this.e = true;
                    ((n3c) view).setSliding(true);
                    return mw5.m(0, 4);
                }
            }
            if (tL_forumTopic.pinned) {
                return mw5.m(3, 0);
            }
        }
        return m;
    }

    @Override
    public final boolean l() {
        return !this.f.b0.isEmpty();
    }

    @Override
    public final boolean o(RecyclerView recyclerView, ub9 ub9Var, ub9 ub9Var2) {
        int b;
        r3c r3cVar = this.f;
        ArrayList arrayList = r3cVar.b;
        if (ub9Var.f == ub9Var2.f && (b = ub9Var2.b()) >= 0 && b < arrayList.size() && ((i3c) arrayList.get(b)).c != null && ((i3c) arrayList.get(b)).c.pinned) {
            h3c h3cVar = r3cVar.r;
            int b2 = ub9Var.b();
            int b3 = ub9Var2.b();
            r3c r3cVar2 = h3cVar.d;
            ArrayList arrayList2 = r3cVar2.b;
            arrayList2.add(b3, (i3c) arrayList2.remove(b2));
            cb9 itemAnimator = r3cVar2.O.getItemAnimator();
            e3c e3cVar = r3cVar2.J0;
            if (itemAnimator != e3cVar) {
                r3cVar2.O.setItemAnimator(e3cVar);
            }
            h3cVar.j(b2, b3);
            return true;
        }
        return false;
    }

    @Override
    public final void q(ub9 ub9Var, int i) {
        r3c r3cVar = this.f;
        if (i == 0) {
            ArrayList arrayList = r3cVar.b;
            ArrayList arrayList2 = new ArrayList();
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                TLRPC.TL_forumTopic tL_forumTopic = ((i3c) arrayList.get(i2)).c;
                if (tL_forumTopic != null && tL_forumTopic.pinned) {
                    arrayList2.add(Integer.valueOf(tL_forumTopic.id));
                }
            }
            r3cVar.getMessagesController().h4.w(arrayList2, r3cVar.a);
            return;
        }
        r3cVar.O.L0(false);
        ub9Var.a.setPressed(true);
    }

    @Override
    public final void r(ub9 ub9Var) {
        if (ub9Var != null) {
            n3c n3cVar = (n3c) ub9Var.a;
            TLRPC.TL_forumTopic tL_forumTopic = n3cVar.O;
            r3c r3cVar = this.f;
            if (tL_forumTopic != null) {
                p2c p2cVar = r3cVar.getMessagesController().h4;
                long j = r3cVar.a;
                TLRPC.TL_forumTopic tL_forumTopic2 = n3cVar.O;
                p2cVar.A(tL_forumTopic2.id, j, tL_forumTopic2.hidden);
            }
            r3cVar.d1 = n3cVar;
            int i = p3c.o3;
            r3cVar.O.E1(!n3cVar.O.hidden, n3cVar);
            r3cVar.Y0(true, true);
            TLRPC.TL_forumTopic tL_forumTopic3 = n3cVar.d5;
            if (tL_forumTopic3 != null) {
                n3cVar.setTopicIcon(tL_forumTopic3);
            }
        }
    }
}
