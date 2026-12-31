package defpackage;

import android.opengl.GLES20;
import java.util.ArrayDeque;
import java.util.Iterator;
public final class aue {
    public final ArrayDeque a;
    public final ArrayDeque b;
    public final byte c;
    public final boolean d;

    public aue(int i, boolean z) {
        this.d = z;
        this.c = i;
        this.a = new ArrayDeque(i);
        this.b = new ArrayDeque(i);
    }

    public final void a(m25 m25Var, int i, int i2) {
        int i3;
        m25 m25Var2;
        int i4;
        int i5;
        ArrayDeque arrayDeque = this.a;
        a7i.q(arrayDeque.isEmpty());
        a7i.q(this.b.isEmpty());
        for (int i6 = 0; i6 < this.c; i6++) {
            if (this.d) {
                wng.a(i, i2);
                int[] iArr = new int[1];
                GLES20.glGenTextures(1, iArr, 0);
                wng.d();
                i3 = iArr[0];
                wng.b(3553, i3, 9729);
                i4 = i;
                i5 = i2;
                GLES20.glTexImage2D(3553, 0, 34842, i4, i5, 0, 6408, 5131, null);
                wng.d();
                m25Var2 = m25Var;
            } else {
                wng.a(i, i2);
                int[] iArr2 = new int[1];
                GLES20.glGenTextures(1, iArr2, 0);
                wng.d();
                i3 = iArr2[0];
                wng.b(3553, i3, 9729);
                GLES20.glTexImage2D(3553, 0, 6408, i, i2, 0, 6408, 5121, null);
                wng.d();
                m25Var2 = m25Var;
                i4 = i;
                i5 = i2;
            }
            arrayDeque.add(m25Var2.z(i3, i4, i5));
        }
    }

    public final void b() {
        Iterator e = e();
        while (true) {
            hy5 hy5Var = (hy5) e;
            if (hy5Var.hasNext()) {
                ((t25) hy5Var.next()).a();
            } else {
                this.a.clear();
                this.b.clear();
                return;
            }
        }
    }

    public final void c(m25 m25Var, int i, int i2) {
        if (!((hy5) e()).hasNext()) {
            a(m25Var, i, i2);
            return;
        }
        t25 t25Var = (t25) ((hy5) e()).next();
        if (t25Var.c == i && t25Var.d == i2) {
            return;
        }
        b();
        a(m25Var, i, i2);
    }

    public final int d() {
        if (!((hy5) e()).hasNext()) {
            return this.c;
        }
        return this.a.size();
    }

    public final Iterator e() {
        Iterable[] iterableArr = {this.a, this.b};
        for (int i = 0; i < 2; i++) {
            iterableArr[i].getClass();
        }
        mp4 mp4Var = new mp4(iterableArr.length, iterableArr);
        ?? obj = new Object();
        obj.b = gy5.e;
        obj.c = mp4Var;
        return obj;
    }

    public final t25 f() {
        ArrayDeque arrayDeque = this.a;
        if (!arrayDeque.isEmpty()) {
            t25 t25Var = (t25) arrayDeque.remove();
            this.b.add(t25Var);
            return t25Var;
        }
        une.b("Textures are all in use. Please release in-use textures before calling useTexture.");
        return null;
    }
}
