package defpackage;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
public abstract class cg0 implements n30 {
    public j30 b;
    public j30 c;
    public j30 d;
    public j30 e;
    public ByteBuffer f;
    public ByteBuffer g;
    public boolean h;

    public cg0() {
        ByteBuffer byteBuffer = n30.a;
        this.f = byteBuffer;
        this.g = byteBuffer;
        j30 j30Var = j30.e;
        this.d = j30Var;
        this.e = j30Var;
        this.b = j30Var;
        this.c = j30Var;
    }

    @Override
    public boolean a() {
        if (this.h && this.g == n30.a) {
            return true;
        }
        return false;
    }

    @Override
    public ByteBuffer b() {
        ByteBuffer byteBuffer = this.g;
        this.g = n30.a;
        return byteBuffer;
    }

    @Override
    public final void c(l30 l30Var) {
        this.g = n30.a;
        this.h = false;
        this.b = this.d;
        this.c = this.e;
        i();
    }

    @Override
    public final j30 e(j30 j30Var) {
        this.d = j30Var;
        this.e = h(j30Var);
        if (isActive()) {
            return this.e;
        }
        return j30.e;
    }

    @Override
    public final void f() {
        this.h = true;
        j();
    }

    public j30 h(j30 j30Var) {
        if (j30Var.c == 2) {
            if (j30Var.a == -1) {
                return j30.e;
            }
            return j30Var;
        }
        throw new m30(j30Var);
    }

    @Override
    public boolean isActive() {
        if (this.e != j30.e) {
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
        ByteBuffer byteBuffer = n30.a;
        this.g = byteBuffer;
        this.h = false;
        this.f = byteBuffer;
        j30 j30Var = j30.e;
        this.d = j30Var;
        this.e = j30Var;
        this.b = j30Var;
        this.c = j30Var;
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
