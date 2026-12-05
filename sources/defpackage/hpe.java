package defpackage;

import android.os.Parcel;
import android.text.TextUtils;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class hpe implements hg9, wga {
    public Object a;

    @Override
    public final void a(pfa pfaVar, int i) {
        boolean z;
        ne1 ne1Var = (ne1) pfaVar;
        cl8 cl8Var = new cl8(9);
        cl8Var.b = Integer.valueOf(i);
        rn2 rn2Var = (rn2) this.a;
        if (((ojd) rn2Var.c).c == 2) {
            z = true;
        } else {
            z = false;
        }
        cl8Var.c = Boolean.valueOf(z);
        rn2.L(rn2Var, new uuf(cl8Var));
        rn2Var.N();
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        a5f a5fVar = new a5f((TaskCompletionSource) obj2, (byte) 2);
        nkd nkdVar = (nkd) ((bif) obj).k();
        Parcel R = nkdVar.R();
        itd.d(R, a5fVar);
        R.writeStringArray((String[]) this.a);
        nkdVar.W(R, 7);
    }

    @Override
    public final void b(pfa pfaVar) {
        boolean z;
        ne1 ne1Var = (ne1) pfaVar;
        cl8 cl8Var = new cl8(2);
        rn2 rn2Var = (rn2) this.a;
        if (((ojd) rn2Var.c).c == 2) {
            z = true;
        } else {
            z = false;
        }
        cl8Var.c = Boolean.valueOf(z);
        rn2.L(rn2Var, new uuf(cl8Var));
        juf jufVar = (juf) rn2Var.e;
        n4f.h(jufVar);
        jufVar.a(ne1Var);
        ne1Var.l = (hkd) rn2Var.f;
    }

    @Override
    public final void c(pfa pfaVar, int i) {
        cl8 cl8Var = new cl8(6);
        cl8Var.b = Integer.valueOf(i);
        uuf uufVar = new uuf(cl8Var);
        rn2 rn2Var = (rn2) this.a;
        rn2.L(rn2Var, uufVar);
        juf jufVar = (juf) rn2Var.e;
        n4f.h(jufVar);
        jufVar.a((ne1) pfaVar);
    }

    public final void d(int i, Object obj, u9f u9fVar) {
        jwe jweVar = (jwe) this.a;
        nqe nqeVar = (nqe) obj;
        jweVar.c(i, 2);
        int c = nqeVar.c();
        if (c == -1) {
            c = u9fVar.zzb(nqeVar);
            nqeVar.b(c);
        }
        jweVar.g(c);
        u9fVar.c(nqeVar, jweVar.a);
    }

    @Override
    public final void e(pfa pfaVar) {
        ne1 ne1Var = (ne1) pfaVar;
    }

    public final void f(int i, pve pveVar) {
        jwe jweVar = (jwe) this.a;
        jweVar.c(i, 2);
        jweVar.g(pveVar.i());
        jweVar.k(pveVar.b, pveVar.m(), pveVar.i());
    }

    public final void g(int i, Object obj, u9f u9fVar) {
        jwe jweVar = (jwe) this.a;
        jweVar.c(i, 3);
        u9fVar.c((nqe) obj, jweVar.a);
        jweVar.c(i, 4);
    }

    @Override
    public final void h(pfa pfaVar, boolean z) {
        uuf uufVar = new uuf(new cl8(4));
        rn2 rn2Var = (rn2) this.a;
        rn2.L(rn2Var, uufVar);
        juf jufVar = (juf) rn2Var.e;
        n4f.h(jufVar);
        jufVar.a((ne1) pfaVar);
    }

    @Override
    public final void j(pfa pfaVar, int i) {
        ne1 ne1Var = (ne1) pfaVar;
        cl8 cl8Var = new cl8(8);
        cl8Var.b = Integer.valueOf(i);
        uuf uufVar = new uuf(cl8Var);
        rn2 rn2Var = (rn2) this.a;
        rn2.L(rn2Var, uufVar);
        rn2Var.N();
    }

    @Override
    public final void m(pfa pfaVar, int i) {
        ne1 ne1Var = (ne1) pfaVar;
        cl8 cl8Var = new cl8(5);
        cl8Var.b = Integer.valueOf(i);
        uuf uufVar = new uuf(cl8Var);
        rn2 rn2Var = (rn2) this.a;
        rn2.L(rn2Var, uufVar);
        rn2Var.N();
    }

    @Override
    public final void o(pfa pfaVar, String str) {
        uuf uufVar = new uuf(new cl8(7));
        rn2 rn2Var = (rn2) this.a;
        rn2.L(rn2Var, uufVar);
        juf jufVar = (juf) rn2Var.e;
        n4f.h(jufVar);
        jufVar.a((ne1) pfaVar);
        juf jufVar2 = (juf) rn2Var.e;
        n4f.h(jufVar2);
        String str2 = jufVar2.k;
        if (str2 == null) {
            jufVar2.k = str;
        } else if (!TextUtils.equals(str, str2)) {
            jufVar2.b(4);
        }
    }

    @Override
    public final void p(pfa pfaVar, String str) {
        uuf uufVar = new uuf(new cl8(4));
        rn2 rn2Var = (rn2) this.a;
        rn2.L(rn2Var, uufVar);
        juf jufVar = (juf) rn2Var.e;
        n4f.h(jufVar);
        jufVar.a((ne1) pfaVar);
        juf jufVar2 = (juf) rn2Var.e;
        n4f.h(jufVar2);
        String str2 = jufVar2.k;
        if (str2 == null) {
            jufVar2.k = str;
        } else if (!TextUtils.equals(str, str2)) {
            jufVar2.b(4);
        }
    }
}
