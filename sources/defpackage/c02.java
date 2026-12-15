package defpackage;

import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class c02 extends sl8 {
    public boolean a;
    public final uu6 b;
    public final File c;
    public final d02 d;

    public c02(d02 d02Var, uu6 uu6Var, File file) {
        this.d = d02Var;
        this.b = uu6Var;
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
    public final void L(int i, zoc zocVar, boolean z, int i2, int i3, boolean z2) {
        String str;
        bb7 threadMessage;
        bea beaVar;
        String str2;
        gw1 gw1Var;
        ChatActivityEnterView chatActivityEnterView = this.d.g2;
        vv1 vv1Var = chatActivityEnterView.K3;
        if (vv1Var != null && (gw1Var = chatActivityEnterView.E3) != null && vv1Var.f) {
            gw1Var.tc();
            return;
        }
        ArrayList arrayList = new ArrayList();
        ?? obj = new Object();
        uu6 uu6Var = this.b;
        if (!uu6Var.b && (str2 = uu6Var.h) != null) {
            obj.c = str2;
        } else {
            String str3 = uu6Var.I;
            if (str3 != null) {
                obj.c = str3;
            }
        }
        obj.e = uu6Var.c;
        obj.p = uu6Var.d();
        obj.o = uu6Var.b;
        obj.q = uu6Var.i();
        obj.z = uu6Var.m;
        obj.A = uu6Var.P;
        CharSequence charSequence = uu6Var.a;
        if (charSequence != null) {
            str = charSequence.toString();
        } else {
            str = null;
        }
        obj.d = str;
        obj.i = uu6Var.n;
        obj.j = uu6Var.r;
        obj.h = uu6Var.x;
        obj.k = zocVar;
        obj.r = true;
        arrayList.add(obj);
        uu6Var.e();
        this.a = true;
        boolean h = rga.h(obj.d);
        k5 k5Var = chatActivityEnterView.S;
        qd7 qd7Var = null;
        long j = chatActivityEnterView.F3;
        bb7 bb7Var = chatActivityEnterView.I3;
        threadMessage = chatActivityEnterView.getThreadMessage();
        vv1 vv1Var2 = chatActivityEnterView.K3;
        bb7 bb7Var2 = chatActivityEnterView.O2;
        gw1 gw1Var2 = chatActivityEnterView.E3;
        if (gw1Var2 != null) {
            beaVar = gw1Var2.W6();
        } else {
            beaVar = null;
        }
        long sendMonoForumPeerId = chatActivityEnterView.getSendMonoForumPeerId();
        gw1 gw1Var3 = chatActivityEnterView.E3;
        if (gw1Var3 != null) {
            qd7Var = gw1Var3.y5;
        }
        rga.W(k5Var, arrayList, j, bb7Var, threadMessage, null, vv1Var2, false, false, bb7Var2, null, z, i2, i3, h, null, beaVar, 0L, false, 0L, sendMonoForumPeerId, qd7Var, null, false);
        e02 e02Var = chatActivityEnterView.O3;
        if (e02Var != null) {
            e02Var.p(null, true, i2, i3, 0L);
        }
    }

    @Override
    public final boolean h() {
        return false;
    }
}
