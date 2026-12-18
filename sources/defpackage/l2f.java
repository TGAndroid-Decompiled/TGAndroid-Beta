package defpackage;

import android.os.Parcel;
import android.text.TextUtils;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class l2f implements qp9, hra {
    public Object a;

    @Override
    public final void C(aqa aqaVar, int i) {
        rf1 rf1Var = (rf1) aqaVar;
        cu8 cu8Var = new cu8(8);
        cu8Var.b = Integer.valueOf(i);
        x7g x7gVar = new x7g(cu8Var);
        pp2 pp2Var = (pp2) this.a;
        pp2.M(pp2Var, x7gVar);
        pp2Var.O();
    }

    @Override
    public final void F(aqa aqaVar, int i) {
        rf1 rf1Var = (rf1) aqaVar;
        cu8 cu8Var = new cu8(5);
        cu8Var.b = Integer.valueOf(i);
        x7g x7gVar = new x7g(cu8Var);
        pp2 pp2Var = (pp2) this.a;
        pp2.M(pp2Var, x7gVar);
        pp2Var.O();
    }

    @Override
    public final void L(aqa aqaVar, String str) {
        x7g x7gVar = new x7g(new cu8(7));
        pp2 pp2Var = (pp2) this.a;
        pp2.M(pp2Var, x7gVar);
        m7g m7gVar = (m7g) pp2Var.e;
        mif.h(m7gVar);
        m7gVar.a((rf1) aqaVar);
        m7g m7gVar2 = (m7g) pp2Var.e;
        mif.h(m7gVar2);
        String str2 = m7gVar2.k;
        if (str2 == null) {
            m7gVar2.k = str;
        } else if (!TextUtils.equals(str, str2)) {
            m7gVar2.b(4);
        }
    }

    @Override
    public final void P(aqa aqaVar, String str) {
        x7g x7gVar = new x7g(new cu8(4));
        pp2 pp2Var = (pp2) this.a;
        pp2.M(pp2Var, x7gVar);
        m7g m7gVar = (m7g) pp2Var.e;
        mif.h(m7gVar);
        m7gVar.a((rf1) aqaVar);
        m7g m7gVar2 = (m7g) pp2Var.e;
        mif.h(m7gVar2);
        String str2 = m7gVar2.k;
        if (str2 == null) {
            m7gVar2.k = str;
        } else if (!TextUtils.equals(str, str2)) {
            m7gVar2.b(4);
        }
    }

    public final void a(int i, Object obj, xmf xmfVar) {
        m9f m9fVar = (m9f) this.a;
        r3f r3fVar = (r3f) obj;
        m9fVar.c(i, 2);
        int c = r3fVar.c();
        if (c == -1) {
            c = xmfVar.zzb(r3fVar);
            r3fVar.b(c);
        }
        m9fVar.g(c);
        xmfVar.c(r3fVar, m9fVar.a);
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        dif difVar = new dif((TaskCompletionSource) obj2, (byte) 2);
        uxd uxdVar = (uxd) ((fvf) obj).k();
        Parcel R = uxdVar.R();
        l6e.d(R, difVar);
        R.writeStringArray((String[]) this.a);
        uxdVar.W(R, 7);
    }

    public final void b(int i, t8f t8fVar) {
        m9f m9fVar = (m9f) this.a;
        m9fVar.c(i, 2);
        m9fVar.g(t8fVar.g());
        m9fVar.k(t8fVar.b, t8fVar.m(), t8fVar.g());
    }

    @Override
    public final void c(aqa aqaVar, int i) {
        boolean z;
        rf1 rf1Var = (rf1) aqaVar;
        cu8 cu8Var = new cu8(9);
        cu8Var.b = Integer.valueOf(i);
        pp2 pp2Var = (pp2) this.a;
        if (((wwd) pp2Var.c).c == 2) {
            z = true;
        } else {
            z = false;
        }
        cu8Var.c = Boolean.valueOf(z);
        pp2.M(pp2Var, new x7g(cu8Var));
        pp2Var.O();
    }

    public final void d(int i, Object obj, xmf xmfVar) {
        m9f m9fVar = (m9f) this.a;
        m9fVar.c(i, 3);
        xmfVar.c((r3f) obj, m9fVar.a);
        m9fVar.c(i, 4);
    }

    @Override
    public final void i(aqa aqaVar) {
        boolean z;
        rf1 rf1Var = (rf1) aqaVar;
        cu8 cu8Var = new cu8(2);
        pp2 pp2Var = (pp2) this.a;
        if (((wwd) pp2Var.c).c == 2) {
            z = true;
        } else {
            z = false;
        }
        cu8Var.c = Boolean.valueOf(z);
        pp2.M(pp2Var, new x7g(cu8Var));
        m7g m7gVar = (m7g) pp2Var.e;
        mif.h(m7gVar);
        m7gVar.a(rf1Var);
        rf1Var.l = (zzb) pp2Var.f;
    }

    @Override
    public final void k(aqa aqaVar, int i) {
        cu8 cu8Var = new cu8(6);
        cu8Var.b = Integer.valueOf(i);
        x7g x7gVar = new x7g(cu8Var);
        pp2 pp2Var = (pp2) this.a;
        pp2.M(pp2Var, x7gVar);
        m7g m7gVar = (m7g) pp2Var.e;
        mif.h(m7gVar);
        m7gVar.a((rf1) aqaVar);
    }

    @Override
    public final void t(aqa aqaVar) {
        rf1 rf1Var = (rf1) aqaVar;
    }

    @Override
    public final void z(aqa aqaVar, boolean z) {
        x7g x7gVar = new x7g(new cu8(4));
        pp2 pp2Var = (pp2) this.a;
        pp2.M(pp2Var, x7gVar);
        m7g m7gVar = (m7g) pp2Var.e;
        mif.h(m7gVar);
        m7gVar.a((rf1) aqaVar);
    }
}
