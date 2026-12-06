package defpackage;

import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class c02 extends qj8 {
    public boolean a;
    public final ct6 b;
    public final File c;
    public final d02 d;

    public c02(d02 d02Var, ct6 ct6Var, File file) {
        this.d = d02Var;
        this.b = ct6Var;
        this.c = file;
    }

    @Override
    public final void F() {
        if (!this.a) {
            try {
                this.c.delete();
            } catch (Throwable unused) {
            }
        }
    }

    @Override
    public final void L(int i, lmc lmcVar, boolean z, int i2, int i3, boolean z2) {
        String str;
        k97 threadMessage;
        gca gcaVar;
        String str2;
        gw1 gw1Var;
        ChatActivityEnterView chatActivityEnterView = this.d.g2;
        vv1 vv1Var = chatActivityEnterView.K3;
        if (vv1Var != null && (gw1Var = chatActivityEnterView.E3) != null && vv1Var.f) {
            gw1Var.vc();
            return;
        }
        ArrayList arrayList = new ArrayList();
        ?? obj = new Object();
        ct6 ct6Var = this.b;
        if (!ct6Var.b && (str2 = ct6Var.h) != null) {
            obj.c = str2;
        } else {
            String str3 = ct6Var.I;
            if (str3 != null) {
                obj.c = str3;
            }
        }
        obj.e = ct6Var.c;
        obj.p = ct6Var.d();
        obj.o = ct6Var.b;
        obj.q = ct6Var.i();
        obj.z = ct6Var.m;
        obj.A = ct6Var.P;
        CharSequence charSequence = ct6Var.a;
        if (charSequence != null) {
            str = charSequence.toString();
        } else {
            str = null;
        }
        obj.d = str;
        obj.i = ct6Var.n;
        obj.j = ct6Var.r;
        obj.h = ct6Var.x;
        obj.k = lmcVar;
        obj.r = true;
        arrayList.add(obj);
        ct6Var.e();
        this.a = true;
        boolean h = vea.h(obj.d);
        k5 k5Var = chatActivityEnterView.S;
        wb7 wb7Var = null;
        long j = chatActivityEnterView.F3;
        k97 k97Var = chatActivityEnterView.I3;
        threadMessage = chatActivityEnterView.getThreadMessage();
        vv1 vv1Var2 = chatActivityEnterView.K3;
        k97 k97Var2 = chatActivityEnterView.O2;
        gw1 gw1Var2 = chatActivityEnterView.E3;
        if (gw1Var2 != null) {
            gcaVar = gw1Var2.X6();
        } else {
            gcaVar = null;
        }
        long sendMonoForumPeerId = chatActivityEnterView.getSendMonoForumPeerId();
        gw1 gw1Var3 = chatActivityEnterView.E3;
        if (gw1Var3 != null) {
            wb7Var = gw1Var3.y5;
        }
        vea.W(k5Var, arrayList, j, k97Var, threadMessage, null, vv1Var2, false, false, k97Var2, null, z, i2, i3, h, null, gcaVar, 0L, false, 0L, sendMonoForumPeerId, wb7Var, null, false);
        e02 e02Var = chatActivityEnterView.O3;
        if (e02Var != null) {
            e02Var.v(null, true, i2, i3, 0L);
        }
    }

    @Override
    public final boolean h() {
        return false;
    }
}
