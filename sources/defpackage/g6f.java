package defpackage;
public final class g6f implements f8f {
    public final yoe a;
    public final vaf b;
    public final ewe c;

    public g6f(vaf vafVar, ewe eweVar, yoe yoeVar) {
        this.b = vafVar;
        eweVar.getClass();
        this.c = eweVar;
        this.a = yoeVar;
    }

    @Override
    public final boolean a(Object obj) {
        this.c.getClass();
        wt2.u(obj);
        throw null;
    }

    @Override
    public final void b(Object obj) {
        this.b.getClass();
        ((vye) obj).zzb.e = false;
        this.c.getClass();
        wt2.u(obj);
        throw null;
    }

    @Override
    public final void c(Object obj, byte[] bArr, int i, int i2, emd emdVar) {
        vye vyeVar = (vye) obj;
        if (vyeVar.zzb == zaf.f) {
            vyeVar.zzb = zaf.b();
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final void d(Object obj, yc9 yc9Var) {
        this.c.getClass();
        wt2.u(obj);
        throw null;
    }

    @Override
    public final void e(vye vyeVar, vye vyeVar2) {
        o8f.h(this.b, vyeVar, vyeVar2);
    }

    @Override
    public final boolean f(vye vyeVar, vye vyeVar2) {
        this.b.getClass();
        if (!vyeVar.zzb.equals(vyeVar2.zzb)) {
            return false;
        }
        return true;
    }

    @Override
    public final int g(vye vyeVar) {
        this.b.getClass();
        return vyeVar.zzb.hashCode();
    }

    @Override
    public final Object zza() {
        return ((rye) ((vye) this.a).d(5)).e();
    }

    @Override
    public final int zzb(Object obj) {
        this.b.getClass();
        zaf zafVar = ((vye) obj).zzb;
        int i = zafVar.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < zafVar.a; i3++) {
            i2 += tue.i(3, (aue) zafVar.c[i3]) + tue.s(2, zafVar.b[i3] >>> 3) + (tue.t(8) << 1);
        }
        zafVar.d = i2;
        return i2;
    }
}
