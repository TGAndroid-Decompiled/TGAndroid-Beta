package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class kic extends b66 {
    public boolean e;
    public final lic f;

    public kic(lic licVar) {
        this.f = licVar;
    }

    @Override
    public final void a(RecyclerView recyclerView, co9 co9Var) {
        super.a(recyclerView, co9Var);
        co9Var.a.setPressed(false);
    }

    @Override
    public final int f(RecyclerView recyclerView, co9 co9Var) {
        lic licVar = this.f;
        ArrayList arrayList = licVar.b;
        int m = b66.m(0, 0);
        int b = co9Var.b();
        if (b >= 0 && b < arrayList.size() && ((eic) arrayList.get(b)).c != null && dg2.y(15, licVar.e())) {
            TLRPC.TL_forumTopic tL_forumTopic = ((eic) arrayList.get(b)).c;
            if (licVar.e0.isEmpty()) {
                View view = co9Var.a;
                if ((view instanceof iic) && tL_forumTopic.id == 1) {
                    this.e = true;
                    ((iic) view).setSliding(true);
                    return b66.m(0, 4);
                }
            }
            if (tL_forumTopic.pinned) {
                return b66.m(3, 0);
            }
        }
        return m;
    }

    @Override
    public final boolean l() {
        return !this.f.e0.isEmpty();
    }

    @Override
    public final boolean o(RecyclerView recyclerView, co9 co9Var, co9 co9Var2) {
        int b;
        lic licVar = this.f;
        ArrayList arrayList = licVar.b;
        if (co9Var.f == co9Var2.f && (b = co9Var2.b()) >= 0 && b < arrayList.size() && ((eic) arrayList.get(b)).c != null && ((eic) arrayList.get(b)).c.pinned) {
            dic dicVar = licVar.r;
            int b2 = co9Var.b();
            int b3 = co9Var2.b();
            lic licVar2 = dicVar.d;
            ArrayList arrayList2 = licVar2.b;
            arrayList2.add(b3, (eic) arrayList2.remove(b2));
            ln9 itemAnimator = licVar2.R.getItemAnimator();
            aic aicVar = licVar2.M0;
            if (itemAnimator != aicVar) {
                licVar2.R.setItemAnimator(aicVar);
            }
            dicVar.j(b2, b3);
            return true;
        }
        return false;
    }

    @Override
    public final void q(co9 co9Var, int i) {
        lic licVar = this.f;
        if (i == 0) {
            ArrayList arrayList = licVar.b;
            ArrayList arrayList2 = new ArrayList();
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                TLRPC.TL_forumTopic tL_forumTopic = ((eic) arrayList.get(i2)).c;
                if (tL_forumTopic != null && tL_forumTopic.pinned) {
                    arrayList2.add(Integer.valueOf(tL_forumTopic.id));
                }
            }
            licVar.getMessagesController().m4.w(arrayList2, licVar.a);
            return;
        }
        licVar.R.O0(false);
        co9Var.a.setPressed(true);
    }

    @Override
    public final void r(co9 co9Var) {
        if (co9Var != null) {
            iic iicVar = (iic) co9Var.a;
            TLRPC.TL_forumTopic tL_forumTopic = iicVar.Q;
            lic licVar = this.f;
            if (tL_forumTopic != null) {
                khc khcVar = licVar.getMessagesController().m4;
                long j = licVar.a;
                TLRPC.TL_forumTopic tL_forumTopic2 = iicVar.Q;
                khcVar.A(tL_forumTopic2.id, j, tL_forumTopic2.hidden);
            }
            licVar.g1 = iicVar;
            int i = jic.s3;
            licVar.R.I1(!iicVar.Q.hidden, iicVar);
            licVar.h1(true, true);
            TLRPC.TL_forumTopic tL_forumTopic3 = iicVar.f5;
            if (tL_forumTopic3 != null) {
                iicVar.setTopicIcon(tL_forumTopic3);
            }
        }
    }
}
