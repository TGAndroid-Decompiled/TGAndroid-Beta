package defpackage;

import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class a12 extends js8 {
    public boolean a;
    public final p07 b;
    public final File c;
    public final b12 d;

    public a12(b12 b12Var, p07 p07Var, File file) {
        this.d = b12Var;
        this.b = p07Var;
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
    public final void L(int i, byc bycVar, boolean z, int i2, int i3, boolean z2) {
        String str;
        ug7 threadMessage;
        yla ylaVar;
        String str2;
        zw1 zw1Var;
        ChatActivityEnterView chatActivityEnterView = this.d.j2;
        ow1 ow1Var = chatActivityEnterView.N3;
        if (ow1Var != null && (zw1Var = chatActivityEnterView.H3) != null && ow1Var.f) {
            zw1Var.Ac();
            return;
        }
        ArrayList arrayList = new ArrayList();
        ?? obj = new Object();
        p07 p07Var = this.b;
        if (!p07Var.b && (str2 = p07Var.h) != null) {
            obj.c = str2;
        } else {
            String str3 = p07Var.I;
            if (str3 != null) {
                obj.c = str3;
            }
        }
        obj.e = p07Var.c;
        obj.p = p07Var.d();
        obj.o = p07Var.b;
        obj.q = p07Var.i();
        obj.z = p07Var.m;
        obj.A = p07Var.P;
        CharSequence charSequence = p07Var.a;
        if (charSequence != null) {
            str = charSequence.toString();
        } else {
            str = null;
        }
        obj.d = str;
        obj.i = p07Var.n;
        obj.j = p07Var.r;
        obj.h = p07Var.x;
        obj.k = bycVar;
        obj.r = true;
        arrayList.add(obj);
        p07Var.e();
        this.a = true;
        boolean h = noa.h(obj.d);
        k5 k5Var = chatActivityEnterView.V;
        ij7 ij7Var = null;
        long j = chatActivityEnterView.I3;
        ug7 ug7Var = chatActivityEnterView.L3;
        threadMessage = chatActivityEnterView.getThreadMessage();
        ow1 ow1Var2 = chatActivityEnterView.N3;
        ug7 ug7Var2 = chatActivityEnterView.R2;
        zw1 zw1Var2 = chatActivityEnterView.H3;
        if (zw1Var2 != null) {
            ylaVar = zw1Var2.d7();
        } else {
            ylaVar = null;
        }
        long sendMonoForumPeerId = chatActivityEnterView.getSendMonoForumPeerId();
        zw1 zw1Var3 = chatActivityEnterView.H3;
        if (zw1Var3 != null) {
            ij7Var = zw1Var3.B5;
        }
        noa.W(k5Var, arrayList, j, ug7Var, threadMessage, null, ow1Var2, false, false, ug7Var2, null, z, i2, i3, h, null, ylaVar, 0L, false, 0L, sendMonoForumPeerId, ij7Var, null, false);
        c12 c12Var = chatActivityEnterView.R3;
        if (c12Var != null) {
            c12Var.o(null, true, i2, i3, 0L);
        }
    }

    @Override
    public final boolean h() {
        return false;
    }
}
