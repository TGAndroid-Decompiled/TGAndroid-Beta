package defpackage;

import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class c02 extends rl8 {
    public boolean a;
    public final tu6 b;
    public final File c;
    public final d02 d;

    public c02(d02 d02Var, tu6 tu6Var, File file) {
        this.d = d02Var;
        this.b = tu6Var;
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
    public final void L(int i, xoc xocVar, boolean z, int i2, int i3, boolean z2) {
        String str;
        ab7 threadMessage;
        aea aeaVar;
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
        tu6 tu6Var = this.b;
        if (!tu6Var.b && (str2 = tu6Var.h) != null) {
            obj.c = str2;
        } else {
            String str3 = tu6Var.I;
            if (str3 != null) {
                obj.c = str3;
            }
        }
        obj.e = tu6Var.c;
        obj.p = tu6Var.d();
        obj.o = tu6Var.b;
        obj.q = tu6Var.i();
        obj.z = tu6Var.m;
        obj.A = tu6Var.P;
        CharSequence charSequence = tu6Var.a;
        if (charSequence != null) {
            str = charSequence.toString();
        } else {
            str = null;
        }
        obj.d = str;
        obj.i = tu6Var.n;
        obj.j = tu6Var.r;
        obj.h = tu6Var.x;
        obj.k = xocVar;
        obj.r = true;
        arrayList.add(obj);
        tu6Var.e();
        this.a = true;
        boolean h = qga.h(obj.d);
        k5 k5Var = chatActivityEnterView.S;
        pd7 pd7Var = null;
        long j = chatActivityEnterView.F3;
        ab7 ab7Var = chatActivityEnterView.I3;
        threadMessage = chatActivityEnterView.getThreadMessage();
        vv1 vv1Var2 = chatActivityEnterView.K3;
        ab7 ab7Var2 = chatActivityEnterView.O2;
        gw1 gw1Var2 = chatActivityEnterView.E3;
        if (gw1Var2 != null) {
            aeaVar = gw1Var2.W6();
        } else {
            aeaVar = null;
        }
        long sendMonoForumPeerId = chatActivityEnterView.getSendMonoForumPeerId();
        gw1 gw1Var3 = chatActivityEnterView.E3;
        if (gw1Var3 != null) {
            pd7Var = gw1Var3.y5;
        }
        qga.W(k5Var, arrayList, j, ab7Var, threadMessage, null, vv1Var2, false, false, ab7Var2, null, z, i2, i3, h, null, aeaVar, 0L, false, 0L, sendMonoForumPeerId, pd7Var, null, false);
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
