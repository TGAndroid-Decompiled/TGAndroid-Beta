package defpackage;

import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class c02 extends nk8 {
    public boolean a;
    public final vt6 b;
    public final File c;
    public final d02 d;

    public c02(d02 d02Var, vt6 vt6Var, File file) {
        this.d = d02Var;
        this.b = vt6Var;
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
    public final void L(int i, wmc wmcVar, boolean z, int i2, int i3, boolean z2) {
        String str;
        ca7 threadMessage;
        tca tcaVar;
        String str2;
        hw1 hw1Var;
        ChatActivityEnterView chatActivityEnterView = this.d.g2;
        wv1 wv1Var = chatActivityEnterView.K3;
        if (wv1Var != null && (hw1Var = chatActivityEnterView.E3) != null && wv1Var.f) {
            hw1Var.wc();
            return;
        }
        ArrayList arrayList = new ArrayList();
        ?? obj = new Object();
        vt6 vt6Var = this.b;
        if (!vt6Var.b && (str2 = vt6Var.h) != null) {
            obj.c = str2;
        } else {
            String str3 = vt6Var.I;
            if (str3 != null) {
                obj.c = str3;
            }
        }
        obj.e = vt6Var.c;
        obj.p = vt6Var.d();
        obj.o = vt6Var.b;
        obj.q = vt6Var.i();
        obj.z = vt6Var.m;
        obj.A = vt6Var.P;
        CharSequence charSequence = vt6Var.a;
        if (charSequence != null) {
            str = charSequence.toString();
        } else {
            str = null;
        }
        obj.d = str;
        obj.i = vt6Var.n;
        obj.j = vt6Var.r;
        obj.h = vt6Var.x;
        obj.k = wmcVar;
        obj.r = true;
        arrayList.add(obj);
        vt6Var.e();
        this.a = true;
        boolean h = ifa.h(obj.d);
        k5 k5Var = chatActivityEnterView.S;
        pc7 pc7Var = null;
        long j = chatActivityEnterView.F3;
        ca7 ca7Var = chatActivityEnterView.I3;
        threadMessage = chatActivityEnterView.getThreadMessage();
        wv1 wv1Var2 = chatActivityEnterView.K3;
        ca7 ca7Var2 = chatActivityEnterView.O2;
        hw1 hw1Var2 = chatActivityEnterView.E3;
        if (hw1Var2 != null) {
            tcaVar = hw1Var2.Y6();
        } else {
            tcaVar = null;
        }
        long sendMonoForumPeerId = chatActivityEnterView.getSendMonoForumPeerId();
        hw1 hw1Var3 = chatActivityEnterView.E3;
        if (hw1Var3 != null) {
            pc7Var = hw1Var3.y5;
        }
        ifa.W(k5Var, arrayList, j, ca7Var, threadMessage, null, wv1Var2, false, false, ca7Var2, null, z, i2, i3, h, null, tcaVar, 0L, false, 0L, sendMonoForumPeerId, pc7Var, null, false);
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
