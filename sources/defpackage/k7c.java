package defpackage;

import android.opengl.GLES20;
import java.util.ArrayDeque;
import java.util.Iterator;
public final class k7c {
    public final ArrayDeque a;
    public final ArrayDeque b;
    public final byte c;
    public final boolean d;

    public k7c(int i, boolean z) {
        this.d = z;
        this.c = i;
        this.a = new ArrayDeque(i);
        this.b = new ArrayDeque(i);
    }

    public final void a(n95 n95Var, int i, int i2) {
        int i3;
        n95 n95Var2;
        int i4;
        int i5;
        ArrayDeque arrayDeque = this.a;
        alf.q(arrayDeque.isEmpty());
        alf.q(this.b.isEmpty());
        for (int i6 = 0; i6 < this.c; i6++) {
            if (this.d) {
                q2e.a(i, i2);
                int[] iArr = new int[1];
                GLES20.glGenTextures(1, iArr, 0);
                q2e.d();
                i3 = iArr[0];
                q2e.b(3553, i3, 9729);
                i4 = i;
                i5 = i2;
                GLES20.glTexImage2D(3553, 0, 34842, i4, i5, 0, 6408, 5131, null);
                q2e.d();
                n95Var2 = n95Var;
            } else {
                q2e.a(i, i2);
                int[] iArr2 = new int[1];
                GLES20.glGenTextures(1, iArr2, 0);
                q2e.d();
                i3 = iArr2[0];
                q2e.b(3553, i3, 9729);
                GLES20.glTexImage2D(3553, 0, 6408, i, i2, 0, 6408, 5121, null);
                q2e.d();
                n95Var2 = n95Var;
                i4 = i;
                i5 = i2;
            }
            arrayDeque.add(n95Var2.B(i3, i4, i5));
        }
    }

    public final void b() {
        Iterator e = e();
        while (true) {
            r76 r76Var = (r76) e;
            if (r76Var.hasNext()) {
                ((u95) r76Var.next()).a();
            } else {
                this.a.clear();
                this.b.clear();
                return;
            }
        }
    }

    public final void c(n95 n95Var, int i, int i2) {
        if (!((r76) e()).hasNext()) {
            a(n95Var, i, i2);
            return;
        }
        u95 u95Var = (u95) ((r76) e()).next();
        if (u95Var.c == i && u95Var.d == i2) {
            return;
        }
        b();
        a(n95Var, i, i2);
    }

    public final int d() {
        if (!((r76) e()).hasNext()) {
            return this.c;
        }
        return this.a.size();
    }

    public final Iterator e() {
        Iterable[] iterableArr = {this.a, this.b};
        for (int i = 0; i < 2; i++) {
            iterableArr[i].getClass();
        }
        return new cw4(iterableArr).iterator();
    }

    public final u95 f() {
        ArrayDeque arrayDeque = this.a;
        if (!arrayDeque.isEmpty()) {
            u95 u95Var = (u95) arrayDeque.remove();
            this.b.add(u95Var);
            return u95Var;
        }
        w5c.h("Textures are all in use. Please release in-use textures before calling useTexture.");
        return null;
    }
}
