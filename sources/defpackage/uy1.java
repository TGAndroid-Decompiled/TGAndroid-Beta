package defpackage;

import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class uy1 extends ei8 {
    public boolean a;
    public final ds6 b;
    public final File c;
    public final ux1 d;

    public uy1(ux1 ux1Var, ds6 ds6Var, File file) {
        this.d = ux1Var;
        this.b = ds6Var;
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
    public final void L(int i, bmf bmfVar, boolean z, int i2, int i3, boolean z2) {
        String str;
        z77 threadMessage;
        v8a v8aVar;
        String str2;
        wu1 wu1Var;
        ChatActivityEnterView chatActivityEnterView = this.d.j2;
        nu1 nu1Var = chatActivityEnterView.N3;
        if (nu1Var != null && (wu1Var = chatActivityEnterView.H3) != null && nu1Var.f) {
            wu1Var.Lc();
            return;
        }
        ArrayList arrayList = new ArrayList();
        ?? obj = new Object();
        ds6 ds6Var = this.b;
        if (!ds6Var.b && (str2 = ds6Var.h) != null) {
            obj.c = str2;
        } else {
            String str3 = ds6Var.I;
            if (str3 != null) {
                obj.c = str3;
            }
        }
        obj.e = ds6Var.c;
        obj.p = ds6Var.d();
        obj.o = ds6Var.b;
        obj.q = ds6Var.i();
        obj.z = ds6Var.m;
        obj.A = ds6Var.P;
        CharSequence charSequence = ds6Var.a;
        if (charSequence != null) {
            str = charSequence.toString();
        } else {
            str = null;
        }
        obj.d = str;
        obj.i = ds6Var.n;
        obj.j = ds6Var.r;
        obj.h = ds6Var.x;
        obj.k = bmfVar;
        obj.r = true;
        arrayList.add(obj);
        ds6Var.e();
        this.a = true;
        boolean h = hba.h(obj.d);
        l5 l5Var = chatActivityEnterView.V;
        ha7 ha7Var = null;
        long j = chatActivityEnterView.I3;
        z77 z77Var = chatActivityEnterView.L3;
        threadMessage = chatActivityEnterView.getThreadMessage();
        nu1 nu1Var2 = chatActivityEnterView.N3;
        z77 z77Var2 = chatActivityEnterView.R2;
        wu1 wu1Var2 = chatActivityEnterView.H3;
        if (wu1Var2 != null) {
            v8aVar = wu1Var2.h7();
        } else {
            v8aVar = null;
        }
        long sendMonoForumPeerId = chatActivityEnterView.getSendMonoForumPeerId();
        wu1 wu1Var3 = chatActivityEnterView.H3;
        if (wu1Var3 != null) {
            ha7Var = wu1Var3.D5;
        }
        hba.W(l5Var, arrayList, j, z77Var, threadMessage, null, nu1Var2, false, false, z77Var2, null, z, i2, i3, h, null, v8aVar, 0L, false, 0L, sendMonoForumPeerId, ha7Var, null, false);
        vy1 vy1Var = chatActivityEnterView.R3;
        if (vy1Var != null) {
            vy1Var.K(null, true, i2, i3, 0L);
        }
    }

    @Override
    public final boolean h() {
        return false;
    }
}
