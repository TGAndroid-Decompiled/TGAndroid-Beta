package defpackage;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
public abstract class hg0 implements s30 {
    public o30 b;
    public o30 c;
    public o30 d;
    public o30 e;
    public ByteBuffer f;
    public ByteBuffer g;
    public boolean h;

    public hg0() {
        ByteBuffer byteBuffer = s30.a;
        this.f = byteBuffer;
        this.g = byteBuffer;
        o30 o30Var = o30.e;
        this.d = o30Var;
        this.e = o30Var;
        this.b = o30Var;
        this.c = o30Var;
    }

    @Override
    public boolean a() {
        if (this.h && this.g == s30.a) {
            return true;
        }
        return false;
    }

    @Override
    public ByteBuffer b() {
        ByteBuffer byteBuffer = this.g;
        this.g = s30.a;
        return byteBuffer;
    }

    @Override
    public final void c(q30 q30Var) {
        this.g = s30.a;
        this.h = false;
        this.b = this.d;
        this.c = this.e;
        i();
    }

    @Override
    public final o30 e(o30 o30Var) {
        this.d = o30Var;
        this.e = h(o30Var);
        if (isActive()) {
            return this.e;
        }
        return o30.e;
    }

    @Override
    public final void f() {
        this.h = true;
        j();
    }

    public o30 h(o30 o30Var) {
        if (o30Var.c == 2) {
            if (o30Var.a == -1) {
                return o30.e;
            }
            return o30Var;
        }
        throw new r30(o30Var);
    }

    @Override
    public boolean isActive() {
        if (this.e != o30.e) {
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
        ByteBuffer byteBuffer = s30.a;
        this.g = byteBuffer;
        this.h = false;
        this.f = byteBuffer;
        o30 o30Var = o30.e;
        this.d = o30Var;
        this.e = o30Var;
        this.b = o30Var;
        this.c = o30Var;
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
