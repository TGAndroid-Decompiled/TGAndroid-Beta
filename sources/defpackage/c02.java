package defpackage;

import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class c02 extends ul8 {
    public boolean a;
    public final wu6 b;
    public final File c;
    public final d02 d;

    public c02(d02 d02Var, wu6 wu6Var, File file) {
        this.d = d02Var;
        this.b = wu6Var;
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
    public final void L(int i, bpc bpcVar, boolean z, int i2, int i3, boolean z2) {
        String str;
        db7 threadMessage;
        dea deaVar;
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
        wu6 wu6Var = this.b;
        if (!wu6Var.b && (str2 = wu6Var.h) != null) {
            obj.c = str2;
        } else {
            String str3 = wu6Var.I;
            if (str3 != null) {
                obj.c = str3;
            }
        }
        obj.e = wu6Var.c;
        obj.p = wu6Var.d();
        obj.o = wu6Var.b;
        obj.q = wu6Var.i();
        obj.z = wu6Var.m;
        obj.A = wu6Var.P;
        CharSequence charSequence = wu6Var.a;
        if (charSequence != null) {
            str = charSequence.toString();
        } else {
            str = null;
        }
        obj.d = str;
        obj.i = wu6Var.n;
        obj.j = wu6Var.r;
        obj.h = wu6Var.x;
        obj.k = bpcVar;
        obj.r = true;
        arrayList.add(obj);
        wu6Var.e();
        this.a = true;
        boolean h = tga.h(obj.d);
        k5 k5Var = chatActivityEnterView.S;
        sd7 sd7Var = null;
        long j = chatActivityEnterView.F3;
        db7 db7Var = chatActivityEnterView.I3;
        threadMessage = chatActivityEnterView.getThreadMessage();
        vv1 vv1Var2 = chatActivityEnterView.K3;
        db7 db7Var2 = chatActivityEnterView.O2;
        gw1 gw1Var2 = chatActivityEnterView.E3;
        if (gw1Var2 != null) {
            deaVar = gw1Var2.W6();
        } else {
            deaVar = null;
        }
        long sendMonoForumPeerId = chatActivityEnterView.getSendMonoForumPeerId();
        gw1 gw1Var3 = chatActivityEnterView.E3;
        if (gw1Var3 != null) {
            sd7Var = gw1Var3.y5;
        }
        tga.W(k5Var, arrayList, j, db7Var, threadMessage, null, vv1Var2, false, false, db7Var2, null, z, i2, i3, h, null, deaVar, 0L, false, 0L, sendMonoForumPeerId, sd7Var, null, false);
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
