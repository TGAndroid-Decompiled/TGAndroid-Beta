package defpackage;

import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class kz1 extends lh8 {
    public boolean a;
    public final rr6 b;
    public final File c;
    public final lz1 d;

    public kz1(lz1 lz1Var, rr6 rr6Var, File file) {
        this.d = lz1Var;
        this.b = rr6Var;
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
    public final void L(int i, vjc vjcVar, boolean z, int i2, int i3, boolean z2) {
        String str;
        z77 threadMessage;
        y9a y9aVar;
        String str2;
        ov1 ov1Var;
        ChatActivityEnterView chatActivityEnterView = this.d.g2;
        dv1 dv1Var = chatActivityEnterView.K3;
        if (dv1Var != null && (ov1Var = chatActivityEnterView.E3) != null && dv1Var.f) {
            ov1Var.tc();
            return;
        }
        ArrayList arrayList = new ArrayList();
        ?? obj = new Object();
        rr6 rr6Var = this.b;
        if (!rr6Var.b && (str2 = rr6Var.h) != null) {
            obj.c = str2;
        } else {
            String str3 = rr6Var.I;
            if (str3 != null) {
                obj.c = str3;
            }
        }
        obj.e = rr6Var.c;
        obj.p = rr6Var.d();
        obj.o = rr6Var.b;
        obj.q = rr6Var.i();
        obj.z = rr6Var.m;
        obj.A = rr6Var.P;
        CharSequence charSequence = rr6Var.a;
        if (charSequence != null) {
            str = charSequence.toString();
        } else {
            str = null;
        }
        obj.d = str;
        obj.i = rr6Var.n;
        obj.j = rr6Var.r;
        obj.h = rr6Var.x;
        obj.k = vjcVar;
        obj.r = true;
        arrayList.add(obj);
        rr6Var.e();
        this.a = true;
        boolean h = oca.h(obj.d);
        k5 k5Var = chatActivityEnterView.S;
        la7 la7Var = null;
        long j = chatActivityEnterView.F3;
        z77 z77Var = chatActivityEnterView.I3;
        threadMessage = chatActivityEnterView.getThreadMessage();
        dv1 dv1Var2 = chatActivityEnterView.K3;
        z77 z77Var2 = chatActivityEnterView.O2;
        ov1 ov1Var2 = chatActivityEnterView.E3;
        if (ov1Var2 != null) {
            y9aVar = ov1Var2.X6();
        } else {
            y9aVar = null;
        }
        long sendMonoForumPeerId = chatActivityEnterView.getSendMonoForumPeerId();
        ov1 ov1Var3 = chatActivityEnterView.E3;
        if (ov1Var3 != null) {
            la7Var = ov1Var3.y5;
        }
        oca.W(k5Var, arrayList, j, z77Var, threadMessage, null, dv1Var2, false, false, z77Var2, null, z, i2, i3, h, null, y9aVar, 0L, false, 0L, sendMonoForumPeerId, la7Var, null, false);
        mz1 mz1Var = chatActivityEnterView.O3;
        if (mz1Var != null) {
            mz1Var.w(null, true, i2, i3, 0L);
        }
    }

    @Override
    public final boolean h() {
        return false;
    }
}
