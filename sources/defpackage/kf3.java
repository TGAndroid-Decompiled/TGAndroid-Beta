package defpackage;

import java.nio.ByteBuffer;
public final class kf3 extends uqa implements ijb {
    public final String r;
    public final rjb s;

    public kf3(String str, rjb rjbVar) {
        super(new njb[2], new ojb[2]);
        this.r = str;
        q(1024);
        this.s = rjbVar;
    }

    @Override
    public final ya3 f() {
        return new njb();
    }

    @Override
    public final ab3 g() {
        return new zqa(this);
    }

    @Override
    public final String getName() {
        return this.r;
    }

    @Override
    public final wa3 h(Throwable th) {
        return new Exception("Unexpected decode error", th);
    }

    @Override
    public final wa3 i(ya3 ya3Var, ab3 ab3Var, boolean z) {
        njb njbVar = (njb) ya3Var;
        ojb ojbVar = (ojb) ab3Var;
        try {
            ByteBuffer byteBuffer = njbVar.c;
            byteBuffer.getClass();
            byte[] array = byteBuffer.array();
            int limit = byteBuffer.limit();
            rjb rjbVar = this.s;
            if (z) {
                rjbVar.reset();
            }
            hjb s = rjbVar.s(0, limit, array);
            long j = njbVar.e;
            long j2 = njbVar.r;
            ojbVar.timeUs = j;
            ojbVar.a = s;
            if (j2 != Long.MAX_VALUE) {
                j = j2;
            }
            ojbVar.b = j;
            ojbVar.shouldBeSkipped = false;
            return null;
        } catch (jjb e) {
            return e;
        }
    }

    @Override
    public final void b(long j) {
    }
}
