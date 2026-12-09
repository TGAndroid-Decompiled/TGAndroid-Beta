package defpackage;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
public abstract class mg0 implements x30 {
    public t30 b;
    public t30 c;
    public t30 d;
    public t30 e;
    public ByteBuffer f;
    public ByteBuffer g;
    public boolean h;

    public mg0() {
        ByteBuffer byteBuffer = x30.a;
        this.f = byteBuffer;
        this.g = byteBuffer;
        t30 t30Var = t30.e;
        this.d = t30Var;
        this.e = t30Var;
        this.b = t30Var;
        this.c = t30Var;
    }

    @Override
    public boolean a() {
        if (this.h && this.g == x30.a) {
            return true;
        }
        return false;
    }

    @Override
    public ByteBuffer b() {
        ByteBuffer byteBuffer = this.g;
        this.g = x30.a;
        return byteBuffer;
    }

    @Override
    public final void c(v30 v30Var) {
        this.g = x30.a;
        this.h = false;
        this.b = this.d;
        this.c = this.e;
        i();
    }

    @Override
    public final t30 e(t30 t30Var) {
        this.d = t30Var;
        this.e = h(t30Var);
        if (isActive()) {
            return this.e;
        }
        return t30.e;
    }

    @Override
    public final void f() {
        this.h = true;
        j();
    }

    public t30 h(t30 t30Var) {
        if (t30Var.c == 2) {
            if (t30Var.a == -1) {
                return t30.e;
            }
            return t30Var;
        }
        throw new w30(t30Var);
    }

    @Override
    public boolean isActive() {
        if (this.e != t30.e) {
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
        ByteBuffer byteBuffer = x30.a;
        this.g = byteBuffer;
        this.h = false;
        this.f = byteBuffer;
        t30 t30Var = t30.e;
        this.d = t30Var;
        this.e = t30Var;
        this.b = t30Var;
        this.c = t30Var;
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
