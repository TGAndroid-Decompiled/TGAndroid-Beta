package defpackage;

import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class g02 extends xk8 {
    public boolean a;
    public final hu6 b;
    public final File c;
    public final h02 d;

    public g02(h02 h02Var, hu6 hu6Var, File file) {
        this.d = h02Var;
        this.b = hu6Var;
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
    public final void L(int i, gnc gncVar, boolean z, int i2, int i3, boolean z2) {
        String str;
        pa7 threadMessage;
        ada adaVar;
        String str2;
        kw1 kw1Var;
        ChatActivityEnterView chatActivityEnterView = this.d.g2;
        zv1 zv1Var = chatActivityEnterView.K3;
        if (zv1Var != null && (kw1Var = chatActivityEnterView.E3) != null && zv1Var.f) {
            kw1Var.vc();
            return;
        }
        ArrayList arrayList = new ArrayList();
        ?? obj = new Object();
        hu6 hu6Var = this.b;
        if (!hu6Var.b && (str2 = hu6Var.h) != null) {
            obj.c = str2;
        } else {
            String str3 = hu6Var.I;
            if (str3 != null) {
                obj.c = str3;
            }
        }
        obj.e = hu6Var.c;
        obj.p = hu6Var.d();
        obj.o = hu6Var.b;
        obj.q = hu6Var.i();
        obj.z = hu6Var.m;
        obj.A = hu6Var.P;
        CharSequence charSequence = hu6Var.a;
        if (charSequence != null) {
            str = charSequence.toString();
        } else {
            str = null;
        }
        obj.d = str;
        obj.i = hu6Var.n;
        obj.j = hu6Var.r;
        obj.h = hu6Var.x;
        obj.k = gncVar;
        obj.r = true;
        arrayList.add(obj);
        hu6Var.e();
        this.a = true;
        boolean h = qfa.h(obj.d);
        k5 k5Var = chatActivityEnterView.S;
        bd7 bd7Var = null;
        long j = chatActivityEnterView.F3;
        pa7 pa7Var = chatActivityEnterView.I3;
        threadMessage = chatActivityEnterView.getThreadMessage();
        zv1 zv1Var2 = chatActivityEnterView.K3;
        pa7 pa7Var2 = chatActivityEnterView.O2;
        kw1 kw1Var2 = chatActivityEnterView.E3;
        if (kw1Var2 != null) {
            adaVar = kw1Var2.X6();
        } else {
            adaVar = null;
        }
        long sendMonoForumPeerId = chatActivityEnterView.getSendMonoForumPeerId();
        kw1 kw1Var3 = chatActivityEnterView.E3;
        if (kw1Var3 != null) {
            bd7Var = kw1Var3.y5;
        }
        qfa.W(k5Var, arrayList, j, pa7Var, threadMessage, null, zv1Var2, false, false, pa7Var2, null, z, i2, i3, h, null, adaVar, 0L, false, 0L, sendMonoForumPeerId, bd7Var, null, false);
        i02 i02Var = chatActivityEnterView.O3;
        if (i02Var != null) {
            i02Var.v(null, true, i2, i3, 0L);
        }
    }

    @Override
    public final boolean h() {
        return false;
    }
}
