package defpackage;

import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class r12 extends st8 {
    public boolean a;
    public final t17 b;
    public final File c;
    public final s12 d;

    public r12(s12 s12Var, t17 t17Var, File file) {
        this.d = s12Var;
        this.b = t17Var;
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
    public final void L(int i, sje sjeVar, boolean z, int i2, int i3, boolean z2) {
        String str;
        vh7 threadMessage;
        hna hnaVar;
        String str2;
        rx1 rx1Var;
        ChatActivityEnterView chatActivityEnterView = this.d.j2;
        gx1 gx1Var = chatActivityEnterView.N3;
        if (gx1Var != null && (rx1Var = chatActivityEnterView.H3) != null && gx1Var.f) {
            rx1Var.Jc();
            return;
        }
        ArrayList arrayList = new ArrayList();
        ?? obj = new Object();
        t17 t17Var = this.b;
        if (!t17Var.b && (str2 = t17Var.h) != null) {
            obj.c = str2;
        } else {
            String str3 = t17Var.I;
            if (str3 != null) {
                obj.c = str3;
            }
        }
        obj.e = t17Var.c;
        obj.p = t17Var.d();
        obj.o = t17Var.b;
        obj.q = t17Var.i();
        obj.z = t17Var.m;
        obj.A = t17Var.P;
        CharSequence charSequence = t17Var.a;
        if (charSequence != null) {
            str = charSequence.toString();
        } else {
            str = null;
        }
        obj.d = str;
        obj.i = t17Var.n;
        obj.j = t17Var.r;
        obj.h = t17Var.x;
        obj.k = sjeVar;
        obj.r = true;
        arrayList.add(obj);
        t17Var.e();
        this.a = true;
        boolean h = wpa.h(obj.d);
        k5 k5Var = chatActivityEnterView.V;
        kk7 kk7Var = null;
        long j = chatActivityEnterView.I3;
        vh7 vh7Var = chatActivityEnterView.L3;
        threadMessage = chatActivityEnterView.getThreadMessage();
        gx1 gx1Var2 = chatActivityEnterView.N3;
        vh7 vh7Var2 = chatActivityEnterView.R2;
        rx1 rx1Var2 = chatActivityEnterView.H3;
        if (rx1Var2 != null) {
            hnaVar = rx1Var2.h7();
        } else {
            hnaVar = null;
        }
        long sendMonoForumPeerId = chatActivityEnterView.getSendMonoForumPeerId();
        rx1 rx1Var3 = chatActivityEnterView.H3;
        if (rx1Var3 != null) {
            kk7Var = rx1Var3.D5;
        }
        wpa.W(k5Var, arrayList, j, vh7Var, threadMessage, null, gx1Var2, false, false, vh7Var2, null, z, i2, i3, h, null, hnaVar, 0L, false, 0L, sendMonoForumPeerId, kk7Var, null, false);
        t12 t12Var = chatActivityEnterView.R3;
        if (t12Var != null) {
            t12Var.o(null, true, i2, i3, 0L);
        }
    }

    @Override
    public final boolean h() {
        return false;
    }
}
