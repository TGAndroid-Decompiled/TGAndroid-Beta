package defpackage;
public final class ehe implements oie {
    public final ezd a;
    public final odd b;

    public ehe(odd oddVar, ezd ezdVar) {
        wjd wjdVar = o5e.a;
        this.b = oddVar;
        this.a = ezdVar;
    }

    @Override
    public final void a(Object obj, byte[] bArr, int i, int i2, um6 um6Var) {
        p9e p9eVar = (p9e) obj;
        if (p9eVar.zzc == wle.f) {
            p9eVar.zzc = wle.b();
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final boolean b(p9e p9eVar, p9e p9eVar2) {
        if (!p9eVar.zzc.equals(p9eVar2.zzc)) {
            return false;
        }
        return true;
    }

    @Override
    public final int c(p9e p9eVar) {
        return p9eVar.zzc.hashCode();
    }

    @Override
    public final boolean d(Object obj) {
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final int e(p9e p9eVar) {
        wle wleVar = p9eVar.zzc;
        int i = wleVar.d;
        if (i == -1) {
            int i2 = 0;
            for (int i3 = 0; i3 < wleVar.a; i3++) {
                int b = p3e.b(wleVar.b[i3] >>> 3) + p3e.b(16);
                int b2 = p3e.b(24);
                int j = ((m2e) wleVar.c[i3]).j();
                i2 += (p3e.b(8) << 1) + b + mqb.g(j, j, b2);
            }
            wleVar.d = i2;
            return i2;
        }
        return i;
    }

    @Override
    public final void f(Object obj, ltd ltdVar) {
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final p9e zze() {
        ezd ezdVar = this.a;
        if (ezdVar instanceof p9e) {
            return (p9e) ((p9e) ezdVar).d(4);
        }
        r7e r7eVar = (r7e) ((p9e) ezdVar).d(5);
        boolean m = r7eVar.b.m();
        p9e p9eVar = r7eVar.b;
        if (!m) {
            return p9eVar;
        }
        p9eVar.getClass();
        whe.c.a(p9eVar.getClass()).zzf(p9eVar);
        p9eVar.j();
        return r7eVar.b;
    }

    @Override
    public final void zzf(Object obj) {
        this.b.getClass();
        wle wleVar = ((p9e) obj).zzc;
        if (wleVar.e) {
            wleVar.e = false;
        }
        wjd wjdVar = o5e.a;
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final void zzg(Object obj, Object obj2) {
        cje.o(obj, obj2);
    }
}
