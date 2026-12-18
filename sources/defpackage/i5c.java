package defpackage;

import android.opengl.GLES20;
import java.util.ArrayDeque;
import java.util.Iterator;
public final class i5c {
    public final ArrayDeque a;
    public final ArrayDeque b;
    public final byte c;
    public final boolean d;

    public i5c(int i, boolean z) {
        this.d = z;
        this.c = i;
        this.a = new ArrayDeque(i);
        this.b = new ArrayDeque(i);
    }

    public final void a(e85 e85Var, int i, int i2) {
        int i3;
        e85 e85Var2;
        int i4;
        int i5;
        ArrayDeque arrayDeque = this.a;
        nif.q(arrayDeque.isEmpty());
        nif.q(this.b.isEmpty());
        for (int i6 = 0; i6 < this.c; i6++) {
            if (this.d) {
                c0e.a(i, i2);
                int[] iArr = new int[1];
                GLES20.glGenTextures(1, iArr, 0);
                c0e.d();
                i3 = iArr[0];
                c0e.b(3553, i3, 9729);
                i4 = i;
                i5 = i2;
                GLES20.glTexImage2D(3553, 0, 34842, i4, i5, 0, 6408, 5131, null);
                c0e.d();
                e85Var2 = e85Var;
            } else {
                c0e.a(i, i2);
                int[] iArr2 = new int[1];
                GLES20.glGenTextures(1, iArr2, 0);
                c0e.d();
                i3 = iArr2[0];
                c0e.b(3553, i3, 9729);
                GLES20.glTexImage2D(3553, 0, 6408, i, i2, 0, 6408, 5121, null);
                c0e.d();
                e85Var2 = e85Var;
                i4 = i;
                i5 = i2;
            }
            arrayDeque.add(e85Var2.w(i3, i4, i5));
        }
    }

    public final void b() {
        Iterator e = e();
        while (true) {
            j66 j66Var = (j66) e;
            if (j66Var.hasNext()) {
                ((l85) j66Var.next()).a();
            } else {
                this.a.clear();
                this.b.clear();
                return;
            }
        }
    }

    public final void c(e85 e85Var, int i, int i2) {
        if (!((j66) e()).hasNext()) {
            a(e85Var, i, i2);
            return;
        }
        l85 l85Var = (l85) ((j66) e()).next();
        if (l85Var.c == i && l85Var.d == i2) {
            return;
        }
        b();
        a(e85Var, i, i2);
    }

    public final int d() {
        if (!((j66) e()).hasNext()) {
            return this.c;
        }
        return this.a.size();
    }

    public final Iterator e() {
        Iterable[] iterableArr = {this.a, this.b};
        for (int i = 0; i < 2; i++) {
            iterableArr[i].getClass();
        }
        return new yu4(iterableArr).iterator();
    }

    public final l85 f() {
        ArrayDeque arrayDeque = this.a;
        if (!arrayDeque.isEmpty()) {
            l85 l85Var = (l85) arrayDeque.remove();
            this.b.add(l85Var);
            return l85Var;
        }
        wzb.b("Textures are all in use. Please release in-use textures before calling useTexture.");
        return null;
    }
}
