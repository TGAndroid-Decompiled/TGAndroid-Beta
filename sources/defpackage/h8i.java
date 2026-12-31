package defpackage;
public final class h8i implements gai {
    public final zqh a;
    public final uci b;
    public final fyh c;

    public h8i(uci uciVar, fyh fyhVar, zqh zqhVar) {
        this.b = uciVar;
        fyhVar.getClass();
        this.c = fyhVar;
        this.a = zqhVar;
    }

    @Override
    public final boolean a(Object obj) {
        this.c.getClass();
        os2.u(obj);
        throw null;
    }

    @Override
    public final void b(Object obj) {
        this.b.getClass();
        ((w0i) obj).zzb.e = false;
        this.c.getClass();
        os2.u(obj);
        throw null;
    }

    @Override
    public final void c(Object obj, byte[] bArr, int i, int i2, kog kogVar) {
        w0i w0iVar = (w0i) obj;
        if (w0iVar.zzb == yci.f) {
            w0iVar.zzb = yci.b();
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final boolean d(w0i w0iVar, w0i w0iVar2) {
        this.b.getClass();
        if (!w0iVar.zzb.equals(w0iVar2.zzb)) {
            return false;
        }
        return true;
    }

    @Override
    public final void e(Object obj, kig kigVar) {
        this.c.getClass();
        os2.u(obj);
        throw null;
    }

    @Override
    public final void f(w0i w0iVar, w0i w0iVar2) {
        oai.h(this.b, w0iVar, w0iVar2);
    }

    @Override
    public final int g(w0i w0iVar) {
        this.b.getClass();
        return w0iVar.zzb.hashCode();
    }

    @Override
    public final Object zza() {
        return ((s0i) ((w0i) this.a).d(5)).e();
    }

    @Override
    public final int zzb(Object obj) {
        this.b.getClass();
        yci yciVar = ((w0i) obj).zzb;
        int i = yciVar.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < yciVar.a; i3++) {
            i2 += uwh.i(3, (bwh) yciVar.c[i3]) + uwh.s(2, yciVar.b[i3] >>> 3) + (uwh.t(8) << 1);
        }
        yciVar.d = i2;
        return i2;
    }
}
