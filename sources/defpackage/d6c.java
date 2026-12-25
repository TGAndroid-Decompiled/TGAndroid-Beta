package defpackage;

import android.opengl.GLES20;
import java.util.ArrayDeque;
import java.util.Iterator;
public final class d6c {
    public final ArrayDeque a;
    public final ArrayDeque b;
    public final byte c;
    public final boolean d;

    public d6c(int i, boolean z) {
        this.d = z;
        this.c = i;
        this.a = new ArrayDeque(i);
        this.b = new ArrayDeque(i);
    }

    public final void a(l95 l95Var, int i, int i2) {
        int i3;
        l95 l95Var2;
        int i4;
        int i5;
        ArrayDeque arrayDeque = this.a;
        tjf.q(arrayDeque.isEmpty());
        tjf.q(this.b.isEmpty());
        for (int i6 = 0; i6 < this.c; i6++) {
            if (this.d) {
                i1e.a(i, i2);
                int[] iArr = new int[1];
                GLES20.glGenTextures(1, iArr, 0);
                i1e.d();
                i3 = iArr[0];
                i1e.b(3553, i3, 9729);
                i4 = i;
                i5 = i2;
                GLES20.glTexImage2D(3553, 0, 34842, i4, i5, 0, 6408, 5131, null);
                i1e.d();
                l95Var2 = l95Var;
            } else {
                i1e.a(i, i2);
                int[] iArr2 = new int[1];
                GLES20.glGenTextures(1, iArr2, 0);
                i1e.d();
                i3 = iArr2[0];
                i1e.b(3553, i3, 9729);
                GLES20.glTexImage2D(3553, 0, 6408, i, i2, 0, 6408, 5121, null);
                i1e.d();
                l95Var2 = l95Var;
                i4 = i;
                i5 = i2;
            }
            arrayDeque.add(l95Var2.B(i3, i4, i5));
        }
    }

    public final void b() {
        Iterator e = e();
        while (true) {
            o76 o76Var = (o76) e;
            if (o76Var.hasNext()) {
                ((s95) o76Var.next()).a();
            } else {
                this.a.clear();
                this.b.clear();
                return;
            }
        }
    }

    public final void c(l95 l95Var, int i, int i2) {
        if (!((o76) e()).hasNext()) {
            a(l95Var, i, i2);
            return;
        }
        s95 s95Var = (s95) ((o76) e()).next();
        if (s95Var.c == i && s95Var.d == i2) {
            return;
        }
        b();
        a(l95Var, i, i2);
    }

    public final int d() {
        if (!((o76) e()).hasNext()) {
            return this.c;
        }
        return this.a.size();
    }

    public final Iterator e() {
        Iterable[] iterableArr = {this.a, this.b};
        for (int i = 0; i < 2; i++) {
            iterableArr[i].getClass();
        }
        return new aw4(iterableArr).iterator();
    }

    public final s95 f() {
        ArrayDeque arrayDeque = this.a;
        if (!arrayDeque.isEmpty()) {
            s95 s95Var = (s95) arrayDeque.remove();
            this.b.add(s95Var);
            return s95Var;
        }
        qac.g("Textures are all in use. Please release in-use textures before calling useTexture.");
        return null;
    }
}
