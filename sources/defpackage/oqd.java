package defpackage;

import android.opengl.GLES20;
import java.util.ArrayDeque;
import java.util.Iterator;
public final class oqd {
    public final ArrayDeque a;
    public final ArrayDeque b;
    public final byte c;
    public final boolean d;

    public oqd(int i, boolean z) {
        this.d = z;
        this.c = i;
        this.a = new ArrayDeque(i);
        this.b = new ArrayDeque(i);
    }

    public final void a(h95 h95Var, int i, int i2) {
        int i3;
        h95 h95Var2;
        int i4;
        int i5;
        ArrayDeque arrayDeque = this.a;
        i4h.q(arrayDeque.isEmpty());
        i4h.q(this.b.isEmpty());
        for (int i6 = 0; i6 < this.c; i6++) {
            if (this.d) {
                ylf.a(i, i2);
                int[] iArr = new int[1];
                GLES20.glGenTextures(1, iArr, 0);
                ylf.d();
                i3 = iArr[0];
                ylf.b(3553, i3, 9729);
                i4 = i;
                i5 = i2;
                GLES20.glTexImage2D(3553, 0, 34842, i4, i5, 0, 6408, 5131, null);
                ylf.d();
                h95Var2 = h95Var;
            } else {
                ylf.a(i, i2);
                int[] iArr2 = new int[1];
                GLES20.glGenTextures(1, iArr2, 0);
                ylf.d();
                i3 = iArr2[0];
                ylf.b(3553, i3, 9729);
                GLES20.glTexImage2D(3553, 0, 6408, i, i2, 0, 6408, 5121, null);
                ylf.d();
                h95Var2 = h95Var;
                i4 = i;
                i5 = i2;
            }
            arrayDeque.add(h95Var2.u(i3, i4, i5));
        }
    }

    public final void b() {
        Iterator e = e();
        while (true) {
            j76 j76Var = (j76) e;
            if (j76Var.hasNext()) {
                ((o95) j76Var.next()).a();
            } else {
                this.a.clear();
                this.b.clear();
                return;
            }
        }
    }

    public final void c(h95 h95Var, int i, int i2) {
        if (!((j76) e()).hasNext()) {
            a(h95Var, i, i2);
            return;
        }
        o95 o95Var = (o95) ((j76) e()).next();
        if (o95Var.c == i && o95Var.d == i2) {
            return;
        }
        b();
        a(h95Var, i, i2);
    }

    public final int d() {
        if (!((j76) e()).hasNext()) {
            return this.c;
        }
        return this.a.size();
    }

    public final Iterator e() {
        Iterable[] iterableArr = {this.a, this.b};
        for (int i = 0; i < 2; i++) {
            iterableArr[i].getClass();
        }
        return new wv4(iterableArr).iterator();
    }

    public final o95 f() {
        ArrayDeque arrayDeque = this.a;
        if (!arrayDeque.isEmpty()) {
            o95 o95Var = (o95) arrayDeque.remove();
            this.b.add(o95Var);
            return o95Var;
        }
        dld.b("Textures are all in use. Please release in-use textures before calling useTexture.");
        return null;
    }
}
