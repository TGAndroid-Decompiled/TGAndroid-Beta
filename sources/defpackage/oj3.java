package defpackage;

import java.nio.ByteBuffer;
public final class oj3 extends n3b implements pwb {
    public final String r;
    public final ywb s;

    public oj3(String str, ywb ywbVar) {
        super(new uwb[2], new vwb[2]);
        this.r = str;
        q(1024);
        this.s = ywbVar;
    }

    @Override
    public final xd3 f() {
        return new uwb();
    }

    @Override
    public final zd3 g() {
        return new s3b(this);
    }

    @Override
    public final String getName() {
        return this.r;
    }

    @Override
    public final vd3 h(Throwable th) {
        return new Exception("Unexpected decode error", th);
    }

    @Override
    public final vd3 i(xd3 xd3Var, zd3 zd3Var, boolean z) {
        uwb uwbVar = (uwb) xd3Var;
        vwb vwbVar = (vwb) zd3Var;
        try {
            ByteBuffer byteBuffer = uwbVar.c;
            byteBuffer.getClass();
            byte[] array = byteBuffer.array();
            int limit = byteBuffer.limit();
            ywb ywbVar = this.s;
            if (z) {
                ywbVar.reset();
            }
            owb k = ywbVar.k(0, limit, array);
            long j = uwbVar.e;
            long j2 = uwbVar.r;
            vwbVar.timeUs = j;
            vwbVar.a = k;
            if (j2 != Long.MAX_VALUE) {
                j = j2;
            }
            vwbVar.b = j;
            vwbVar.shouldBeSkipped = false;
            return null;
        } catch (qwb e) {
            return e;
        }
    }

    @Override
    public final void b(long j) {
    }
}
