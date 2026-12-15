package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class aac extends w06 {
    public boolean e;
    public final bac f;

    public aac(bac bacVar) {
        this.f = bacVar;
    }

    @Override
    public final void a(RecyclerView recyclerView, fh9 fh9Var) {
        super.a(recyclerView, fh9Var);
        fh9Var.a.setPressed(false);
    }

    @Override
    public final int f(RecyclerView recyclerView, fh9 fh9Var) {
        bac bacVar = this.f;
        ArrayList arrayList = bacVar.b;
        int m = w06.m(0, 0);
        int b = fh9Var.b();
        if (b >= 0 && b < arrayList.size() && ((u9c) arrayList.get(b)).c != null && bf2.y(15, bacVar.f())) {
            TLRPC.TL_forumTopic tL_forumTopic = ((u9c) arrayList.get(b)).c;
            if (bacVar.b0.isEmpty()) {
                View view = fh9Var.a;
                if ((view instanceof y9c) && tL_forumTopic.id == 1) {
                    this.e = true;
                    ((y9c) view).setSliding(true);
                    return w06.m(0, 4);
                }
            }
            if (tL_forumTopic.pinned) {
                return w06.m(3, 0);
            }
        }
        return m;
    }

    @Override
    public final boolean l() {
        return !this.f.b0.isEmpty();
    }

    @Override
    public final boolean o(RecyclerView recyclerView, fh9 fh9Var, fh9 fh9Var2) {
        int b;
        bac bacVar = this.f;
        ArrayList arrayList = bacVar.b;
        if (fh9Var.f == fh9Var2.f && (b = fh9Var2.b()) >= 0 && b < arrayList.size() && ((u9c) arrayList.get(b)).c != null && ((u9c) arrayList.get(b)).c.pinned) {
            t9c t9cVar = bacVar.r;
            int b2 = fh9Var.b();
            int b3 = fh9Var2.b();
            bac bacVar2 = t9cVar.d;
            ArrayList arrayList2 = bacVar2.b;
            arrayList2.add(b3, (u9c) arrayList2.remove(b2));
            og9 itemAnimator = bacVar2.O.getItemAnimator();
            q9c q9cVar = bacVar2.J0;
            if (itemAnimator != q9cVar) {
                bacVar2.O.setItemAnimator(q9cVar);
            }
            t9cVar.j(b2, b3);
            return true;
        }
        return false;
    }

    @Override
    public final void q(fh9 fh9Var, int i) {
        bac bacVar = this.f;
        if (i == 0) {
            ArrayList arrayList = bacVar.b;
            ArrayList arrayList2 = new ArrayList();
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                TLRPC.TL_forumTopic tL_forumTopic = ((u9c) arrayList.get(i2)).c;
                if (tL_forumTopic != null && tL_forumTopic.pinned) {
                    arrayList2.add(Integer.valueOf(tL_forumTopic.id));
                }
            }
            bacVar.getMessagesController().j4.w(arrayList2, bacVar.a);
            return;
        }
        bacVar.O.O0(false);
        fh9Var.a.setPressed(true);
    }

    @Override
    public final void r(fh9 fh9Var) {
        if (fh9Var != null) {
            y9c y9cVar = (y9c) fh9Var.a;
            TLRPC.TL_forumTopic tL_forumTopic = y9cVar.N;
            bac bacVar = this.f;
            if (tL_forumTopic != null) {
                b9c b9cVar = bacVar.getMessagesController().j4;
                long j = bacVar.a;
                TLRPC.TL_forumTopic tL_forumTopic2 = y9cVar.N;
                b9cVar.A(tL_forumTopic2.id, j, tL_forumTopic2.hidden);
            }
            bacVar.d1 = y9cVar;
            int i = z9c.p3;
            bacVar.O.I1(!y9cVar.N.hidden, y9cVar);
            bacVar.a1(true, true);
            TLRPC.TL_forumTopic tL_forumTopic3 = y9cVar.c5;
            if (tL_forumTopic3 != null) {
                y9cVar.setTopicIcon(tL_forumTopic3);
            }
        }
    }
}
