package defpackage;

import java.nio.ByteBuffer;
public final class kk3 extends c5b implements kyb {
    public final String r;
    public final uyb s;

    public kk3(String str, uyb uybVar) {
        super(new pyb[2], new qyb[2]);
        this.r = str;
        q(1024);
        this.s = uybVar;
    }

    @Override
    public final te3 f() {
        return new pyb();
    }

    @Override
    public final ve3 g() {
        return new h5b(this);
    }

    @Override
    public final String getName() {
        return this.r;
    }

    @Override
    public final re3 h(Throwable th) {
        return new Exception("Unexpected decode error", th);
    }

    @Override
    public final re3 i(te3 te3Var, ve3 ve3Var, boolean z) {
        pyb pybVar = (pyb) te3Var;
        qyb qybVar = (qyb) ve3Var;
        try {
            ByteBuffer byteBuffer = pybVar.c;
            byteBuffer.getClass();
            byte[] array = byteBuffer.array();
            int limit = byteBuffer.limit();
            uyb uybVar = this.s;
            if (z) {
                uybVar.reset();
            }
            jyb p = uybVar.p(0, limit, array);
            long j = pybVar.e;
            long j2 = pybVar.r;
            qybVar.timeUs = j;
            qybVar.a = p;
            if (j2 != Long.MAX_VALUE) {
                j = j2;
            }
            qybVar.b = j;
            qybVar.shouldBeSkipped = false;
            return null;
        } catch (lyb e) {
            return e;
        }
    }

    @Override
    public final void b(long j) {
    }
}
