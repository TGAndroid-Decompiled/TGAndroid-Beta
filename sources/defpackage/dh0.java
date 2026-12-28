package defpackage;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
public abstract class dh0 implements q40 {
    public m40 b;
    public m40 c;
    public m40 d;
    public m40 e;
    public ByteBuffer f;
    public ByteBuffer g;
    public boolean h;

    public dh0() {
        ByteBuffer byteBuffer = q40.a;
        this.f = byteBuffer;
        this.g = byteBuffer;
        m40 m40Var = m40.e;
        this.d = m40Var;
        this.e = m40Var;
        this.b = m40Var;
        this.c = m40Var;
    }

    public m40 a(m40 m40Var) {
        if (m40Var.c == 2) {
            if (m40Var.a == -1) {
                return m40.e;
            }
            return m40Var;
        }
        throw new p40(m40Var);
    }

    @Override
    public boolean c() {
        if (this.h && this.g == q40.a) {
            return true;
        }
        return false;
    }

    @Override
    public ByteBuffer d() {
        ByteBuffer byteBuffer = this.g;
        this.g = q40.a;
        return byteBuffer;
    }

    @Override
    public final void e(o40 o40Var) {
        this.g = q40.a;
        this.h = false;
        this.b = this.d;
        this.c = this.e;
        b();
    }

    @Override
    public final m40 g(m40 m40Var) {
        this.d = m40Var;
        this.e = a(m40Var);
        if (isActive()) {
            return this.e;
        }
        return m40.e;
    }

    @Override
    public final void h() {
        this.h = true;
        j();
    }

    @Override
    public boolean isActive() {
        if (this.e != m40.e) {
            return true;
        }
        return false;
    }

    public final ByteBuffer l(int i) {
        if (this.f.capacity() < i) {
            this.f = ByteBuffer.allocateDirect(i).order(ByteOrder.nativeOrder());
        } else {
            this.f.clear();
        }
        ByteBuffer byteBuffer = this.f;
        this.g = byteBuffer;
        return byteBuffer;
    }

    @Override
    public final void reset() {
        ByteBuffer byteBuffer = q40.a;
        this.g = byteBuffer;
        this.h = false;
        this.f = byteBuffer;
        m40 m40Var = m40.e;
        this.d = m40Var;
        this.e = m40Var;
        this.b = m40Var;
        this.c = m40Var;
        k();
    }

    public void b() {
    }

    public void j() {
    }

    public void k() {
    }

    @Override
    public long i(long j) {
        return j;
    }
}
