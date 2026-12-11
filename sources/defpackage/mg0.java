package defpackage;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
public abstract class mg0 implements w30 {
    public s30 b;
    public s30 c;
    public s30 d;
    public s30 e;
    public ByteBuffer f;
    public ByteBuffer g;
    public boolean h;

    public mg0() {
        ByteBuffer byteBuffer = w30.a;
        this.f = byteBuffer;
        this.g = byteBuffer;
        s30 s30Var = s30.e;
        this.d = s30Var;
        this.e = s30Var;
        this.b = s30Var;
        this.c = s30Var;
    }

    @Override
    public boolean a() {
        if (this.h && this.g == w30.a) {
            return true;
        }
        return false;
    }

    @Override
    public ByteBuffer b() {
        ByteBuffer byteBuffer = this.g;
        this.g = w30.a;
        return byteBuffer;
    }

    @Override
    public final void c(u30 u30Var) {
        this.g = w30.a;
        this.h = false;
        this.b = this.d;
        this.c = this.e;
        i();
    }

    @Override
    public final s30 e(s30 s30Var) {
        this.d = s30Var;
        this.e = h(s30Var);
        if (isActive()) {
            return this.e;
        }
        return s30.e;
    }

    @Override
    public final void f() {
        this.h = true;
        j();
    }

    public s30 h(s30 s30Var) {
        if (s30Var.c == 2) {
            if (s30Var.a == -1) {
                return s30.e;
            }
            return s30Var;
        }
        throw new v30(s30Var);
    }

    @Override
    public boolean isActive() {
        if (this.e != s30.e) {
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
        ByteBuffer byteBuffer = w30.a;
        this.g = byteBuffer;
        this.h = false;
        this.f = byteBuffer;
        s30 s30Var = s30.e;
        this.d = s30Var;
        this.e = s30Var;
        this.b = s30Var;
        this.c = s30Var;
        k();
    }

    public void i() {
    }

    public void j() {
    }

    public void k() {
    }

    @Override
    public long g(long j) {
        return j;
    }
}
