package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class tue extends j16 {
    public boolean e;
    public final uue f;

    public tue(uue uueVar) {
        this.f = uueVar;
    }

    @Override
    public final void a(RecyclerView recyclerView, kg9 kg9Var) {
        super.a(recyclerView, kg9Var);
        kg9Var.a.setPressed(false);
    }

    @Override
    public final int f(RecyclerView recyclerView, kg9 kg9Var) {
        uue uueVar = this.f;
        ArrayList arrayList = uueVar.b;
        int m = j16.m(0, 0);
        int b = kg9Var.b();
        if (b >= 0 && b < arrayList.size() && ((nue) arrayList.get(b)).c != null && pe2.y(15, uueVar.e())) {
            TLRPC.TL_forumTopic tL_forumTopic = ((nue) arrayList.get(b)).c;
            if (uueVar.e0.isEmpty()) {
                View view = kg9Var.a;
                if ((view instanceof rue) && tL_forumTopic.id == 1) {
                    this.e = true;
                    ((rue) view).setSliding(true);
                    return j16.m(0, 4);
                }
            }
            if (tL_forumTopic.pinned) {
                return j16.m(3, 0);
            }
        }
        return m;
    }

    @Override
    public final boolean l() {
        return !this.f.e0.isEmpty();
    }

    @Override
    public final boolean o(RecyclerView recyclerView, kg9 kg9Var, kg9 kg9Var2) {
        int b;
        uue uueVar = this.f;
        ArrayList arrayList = uueVar.b;
        if (kg9Var.f == kg9Var2.f && (b = kg9Var2.b()) >= 0 && b < arrayList.size() && ((nue) arrayList.get(b)).c != null && ((nue) arrayList.get(b)).c.pinned) {
            mue mueVar = uueVar.r;
            int b2 = kg9Var.b();
            int b3 = kg9Var2.b();
            uue uueVar2 = mueVar.d;
            ArrayList arrayList2 = uueVar2.b;
            arrayList2.add(b3, (nue) arrayList2.remove(b2));
            tf9 itemAnimator = uueVar2.R.getItemAnimator();
            jue jueVar = uueVar2.M0;
            if (itemAnimator != jueVar) {
                uueVar2.R.setItemAnimator(jueVar);
            }
            mueVar.j(b2, b3);
            return true;
        }
        return false;
    }

    @Override
    public final void q(kg9 kg9Var, int i) {
        uue uueVar = this.f;
        if (i == 0) {
            ArrayList arrayList = uueVar.b;
            ArrayList arrayList2 = new ArrayList();
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                TLRPC.TL_forumTopic tL_forumTopic = ((nue) arrayList.get(i2)).c;
                if (tL_forumTopic != null && tL_forumTopic.pinned) {
                    arrayList2.add(Integer.valueOf(tL_forumTopic.id));
                }
            }
            uueVar.getMessagesController().m4.x(arrayList2, uueVar.a);
            return;
        }
        uueVar.R.P0(false);
        kg9Var.a.setPressed(true);
    }

    @Override
    public final void r(kg9 kg9Var) {
        if (kg9Var != null) {
            rue rueVar = (rue) kg9Var.a;
            TLRPC.TL_forumTopic tL_forumTopic = rueVar.Q;
            uue uueVar = this.f;
            if (tL_forumTopic != null) {
                tte tteVar = uueVar.getMessagesController().m4;
                long j = uueVar.a;
                TLRPC.TL_forumTopic tL_forumTopic2 = rueVar.Q;
                tteVar.B(tL_forumTopic2.id, j, tL_forumTopic2.hidden);
            }
            uueVar.g1 = rueVar;
            int i = sue.r3;
            uueVar.R.K1(!rueVar.Q.hidden, rueVar);
            uueVar.h1(true, true);
            TLRPC.TL_forumTopic tL_forumTopic3 = rueVar.g5;
            if (tL_forumTopic3 != null) {
                rueVar.setTopicIcon(tL_forumTopic3);
            }
        }
    }
}
