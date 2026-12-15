package defpackage;

import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class c02 extends ol8 {
    public boolean a;
    public final qu6 b;
    public final File c;
    public final d02 d;

    public c02(d02 d02Var, qu6 qu6Var, File file) {
        this.d = d02Var;
        this.b = qu6Var;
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
    public final void L(int i, qoc qocVar, boolean z, int i2, int i3, boolean z2) {
        String str;
        xa7 threadMessage;
        xda xdaVar;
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
        qu6 qu6Var = this.b;
        if (!qu6Var.b && (str2 = qu6Var.h) != null) {
            obj.c = str2;
        } else {
            String str3 = qu6Var.I;
            if (str3 != null) {
                obj.c = str3;
            }
        }
        obj.e = qu6Var.c;
        obj.p = qu6Var.d();
        obj.o = qu6Var.b;
        obj.q = qu6Var.i();
        obj.z = qu6Var.m;
        obj.A = qu6Var.P;
        CharSequence charSequence = qu6Var.a;
        if (charSequence != null) {
            str = charSequence.toString();
        } else {
            str = null;
        }
        obj.d = str;
        obj.i = qu6Var.n;
        obj.j = qu6Var.r;
        obj.h = qu6Var.x;
        obj.k = qocVar;
        obj.r = true;
        arrayList.add(obj);
        qu6Var.e();
        this.a = true;
        boolean h = nga.h(obj.d);
        k5 k5Var = chatActivityEnterView.S;
        md7 md7Var = null;
        long j = chatActivityEnterView.F3;
        xa7 xa7Var = chatActivityEnterView.I3;
        threadMessage = chatActivityEnterView.getThreadMessage();
        vv1 vv1Var2 = chatActivityEnterView.K3;
        xa7 xa7Var2 = chatActivityEnterView.O2;
        gw1 gw1Var2 = chatActivityEnterView.E3;
        if (gw1Var2 != null) {
            xdaVar = gw1Var2.W6();
        } else {
            xdaVar = null;
        }
        long sendMonoForumPeerId = chatActivityEnterView.getSendMonoForumPeerId();
        gw1 gw1Var3 = chatActivityEnterView.E3;
        if (gw1Var3 != null) {
            md7Var = gw1Var3.y5;
        }
        nga.W(k5Var, arrayList, j, xa7Var, threadMessage, null, vv1Var2, false, false, xa7Var2, null, z, i2, i3, h, null, xdaVar, 0L, false, 0L, sendMonoForumPeerId, md7Var, null, false);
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
