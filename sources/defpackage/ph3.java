package defpackage;

import java.nio.ByteBuffer;
public final class ph3 extends vva implements wob {
    public final String r;
    public final fpb s;

    public ph3(String str, fpb fpbVar) {
        super(new bpb[2], new cpb[2]);
        this.r = str;
        q(1024);
        this.s = fpbVar;
    }

    @Override
    public final xb3 f() {
        return new bpb();
    }

    @Override
    public final zb3 g() {
        return new awa(this);
    }

    @Override
    public final String getName() {
        return this.r;
    }

    @Override
    public final vb3 h(Throwable th) {
        return new Exception("Unexpected decode error", th);
    }

    @Override
    public final vb3 i(xb3 xb3Var, zb3 zb3Var, boolean z) {
        bpb bpbVar = (bpb) xb3Var;
        cpb cpbVar = (cpb) zb3Var;
        try {
            ByteBuffer byteBuffer = bpbVar.c;
            byteBuffer.getClass();
            byte[] array = byteBuffer.array();
            int limit = byteBuffer.limit();
            fpb fpbVar = this.s;
            if (z) {
                fpbVar.reset();
            }
            vob q = fpbVar.q(0, limit, array);
            long j = bpbVar.e;
            long j2 = bpbVar.r;
            cpbVar.timeUs = j;
            cpbVar.a = q;
            if (j2 != Long.MAX_VALUE) {
                j = j2;
            }
            cpbVar.b = j;
            cpbVar.shouldBeSkipped = false;
            return null;
        } catch (xob e) {
            return e;
        }
    }

    @Override
    public final void b(long j) {
    }
}
