package defpackage;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
public abstract class of0 implements z20 {
    public v20 b;
    public v20 c;
    public v20 d;
    public v20 e;
    public ByteBuffer f;
    public ByteBuffer g;
    public boolean h;

    public of0() {
        ByteBuffer byteBuffer = z20.a;
        this.f = byteBuffer;
        this.g = byteBuffer;
        v20 v20Var = v20.e;
        this.d = v20Var;
        this.e = v20Var;
        this.b = v20Var;
        this.c = v20Var;
    }

    @Override
    public boolean a() {
        if (this.h && this.g == z20.a) {
            return true;
        }
        return false;
    }

    @Override
    public ByteBuffer b() {
        ByteBuffer byteBuffer = this.g;
        this.g = z20.a;
        return byteBuffer;
    }

    @Override
    public final void c(x20 x20Var) {
        this.g = z20.a;
        this.h = false;
        this.b = this.d;
        this.c = this.e;
        i();
    }

    @Override
    public final v20 e(v20 v20Var) {
        this.d = v20Var;
        this.e = h(v20Var);
        if (isActive()) {
            return this.e;
        }
        return v20.e;
    }

    @Override
    public final void f() {
        this.h = true;
        j();
    }

    public v20 h(v20 v20Var) {
        if (v20Var.c == 2) {
            if (v20Var.a == -1) {
                return v20.e;
            }
            return v20Var;
        }
        throw new y20(v20Var);
    }

    @Override
    public boolean isActive() {
        if (this.e != v20.e) {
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
        ByteBuffer byteBuffer = z20.a;
        this.g = byteBuffer;
        this.h = false;
        this.f = byteBuffer;
        v20 v20Var = v20.e;
        this.d = v20Var;
        this.e = v20Var;
        this.b = v20Var;
        this.c = v20Var;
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
