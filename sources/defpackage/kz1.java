package defpackage;

import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class kz1 extends kh8 {
    public boolean a;
    public final sr6 b;
    public final File c;
    public final lz1 d;

    public kz1(lz1 lz1Var, sr6 sr6Var, File file) {
        this.d = lz1Var;
        this.b = sr6Var;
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
    public final void L(int i, sjc sjcVar, boolean z, int i2, int i3, boolean z2) {
        String str;
        a87 threadMessage;
        x9a x9aVar;
        String str2;
        ov1 ov1Var;
        ChatActivityEnterView chatActivityEnterView = this.d.g2;
        dv1 dv1Var = chatActivityEnterView.K3;
        if (dv1Var != null && (ov1Var = chatActivityEnterView.E3) != null && dv1Var.f) {
            ov1Var.sc();
            return;
        }
        ArrayList arrayList = new ArrayList();
        ?? obj = new Object();
        sr6 sr6Var = this.b;
        if (!sr6Var.b && (str2 = sr6Var.h) != null) {
            obj.c = str2;
        } else {
            String str3 = sr6Var.I;
            if (str3 != null) {
                obj.c = str3;
            }
        }
        obj.e = sr6Var.c;
        obj.p = sr6Var.d();
        obj.o = sr6Var.b;
        obj.q = sr6Var.i();
        obj.z = sr6Var.m;
        obj.A = sr6Var.P;
        CharSequence charSequence = sr6Var.a;
        if (charSequence != null) {
            str = charSequence.toString();
        } else {
            str = null;
        }
        obj.d = str;
        obj.i = sr6Var.n;
        obj.j = sr6Var.r;
        obj.h = sr6Var.x;
        obj.k = sjcVar;
        obj.r = true;
        arrayList.add(obj);
        sr6Var.e();
        this.a = true;
        boolean h = nca.h(obj.d);
        k5 k5Var = chatActivityEnterView.S;
        la7 la7Var = null;
        long j = chatActivityEnterView.F3;
        a87 a87Var = chatActivityEnterView.I3;
        threadMessage = chatActivityEnterView.getThreadMessage();
        dv1 dv1Var2 = chatActivityEnterView.K3;
        a87 a87Var2 = chatActivityEnterView.O2;
        ov1 ov1Var2 = chatActivityEnterView.E3;
        if (ov1Var2 != null) {
            x9aVar = ov1Var2.W6();
        } else {
            x9aVar = null;
        }
        long sendMonoForumPeerId = chatActivityEnterView.getSendMonoForumPeerId();
        ov1 ov1Var3 = chatActivityEnterView.E3;
        if (ov1Var3 != null) {
            la7Var = ov1Var3.y5;
        }
        nca.W(k5Var, arrayList, j, a87Var, threadMessage, null, dv1Var2, false, false, a87Var2, null, z, i2, i3, h, null, x9aVar, 0L, false, 0L, sendMonoForumPeerId, la7Var, null, false);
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
