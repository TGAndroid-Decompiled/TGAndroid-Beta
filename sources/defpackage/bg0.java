package defpackage;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
public abstract class bg0 implements m30 {
    public i30 b;
    public i30 c;
    public i30 d;
    public i30 e;
    public ByteBuffer f;
    public ByteBuffer g;
    public boolean h;

    public bg0() {
        ByteBuffer byteBuffer = m30.a;
        this.f = byteBuffer;
        this.g = byteBuffer;
        i30 i30Var = i30.e;
        this.d = i30Var;
        this.e = i30Var;
        this.b = i30Var;
        this.c = i30Var;
    }

    @Override
    public boolean a() {
        if (this.h && this.g == m30.a) {
            return true;
        }
        return false;
    }

    @Override
    public ByteBuffer b() {
        ByteBuffer byteBuffer = this.g;
        this.g = m30.a;
        return byteBuffer;
    }

    @Override
    public final void c(k30 k30Var) {
        this.g = m30.a;
        this.h = false;
        this.b = this.d;
        this.c = this.e;
        i();
    }

    @Override
    public final i30 e(i30 i30Var) {
        this.d = i30Var;
        this.e = h(i30Var);
        if (isActive()) {
            return this.e;
        }
        return i30.e;
    }

    @Override
    public final void f() {
        this.h = true;
        j();
    }

    public i30 h(i30 i30Var) {
        if (i30Var.c == 2) {
            if (i30Var.a == -1) {
                return i30.e;
            }
            return i30Var;
        }
        throw new l30(i30Var);
    }

    @Override
    public boolean isActive() {
        if (this.e != i30.e) {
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
        ByteBuffer byteBuffer = m30.a;
        this.g = byteBuffer;
        this.h = false;
        this.f = byteBuffer;
        i30 i30Var = i30.e;
        this.d = i30Var;
        this.e = i30Var;
        this.b = i30Var;
        this.c = i30Var;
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
