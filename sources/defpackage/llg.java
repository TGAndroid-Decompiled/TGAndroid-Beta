package defpackage;
public final class llg implements vmg {
    public final o3g a;
    public final zqe b;

    public llg(zqe zqeVar, o3g o3gVar) {
        jff jffVar = x9g.a;
        this.b = zqeVar;
        this.a = o3gVar;
    }

    @Override
    public final void a(Object obj, byte[] bArr, int i, int i2, hz6 hz6Var) {
        ydg ydgVar = (ydg) obj;
        if (ydgVar.zzc == cqg.f) {
            ydgVar.zzc = cqg.b();
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final void b(Object obj, g9a g9aVar) {
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final boolean c(ydg ydgVar, ydg ydgVar2) {
        if (!ydgVar.zzc.equals(ydgVar2.zzc)) {
            return false;
        }
        return true;
    }

    @Override
    public final int d(ydg ydgVar) {
        return ydgVar.zzc.hashCode();
    }

    @Override
    public final boolean e(Object obj) {
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final int f(ydg ydgVar) {
        cqg cqgVar = ydgVar.zzc;
        int i = cqgVar.d;
        if (i == -1) {
            int i2 = 0;
            for (int i3 = 0; i3 < cqgVar.a; i3++) {
                int b = y7g.b(cqgVar.b[i3] >>> 3) + y7g.b(16);
                int b2 = y7g.b(24);
                int h = ((v6g) cqgVar.c[i3]).h();
                i2 += (y7g.b(8) << 1) + b + kuf.d(h, h, b2);
            }
            cqgVar.d = i2;
            return i2;
        }
        return i;
    }

    @Override
    public final ydg zze() {
        o3g o3gVar = this.a;
        if (o3gVar instanceof ydg) {
            return (ydg) ((ydg) o3gVar).d(4);
        }
        acg acgVar = (acg) ((ydg) o3gVar).d(5);
        boolean m = acgVar.b.m();
        ydg ydgVar = acgVar.b;
        if (!m) {
            return ydgVar;
        }
        ydgVar.getClass();
        dmg.c.a(ydgVar.getClass()).zzf(ydgVar);
        ydgVar.j();
        return acgVar.b;
    }

    @Override
    public final void zzf(Object obj) {
        this.b.getClass();
        cqg cqgVar = ((ydg) obj).zzc;
        if (cqgVar.e) {
            cqgVar.e = false;
        }
        jff jffVar = x9g.a;
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final void zzg(Object obj, Object obj2) {
        jng.o(obj, obj2);
    }
}
