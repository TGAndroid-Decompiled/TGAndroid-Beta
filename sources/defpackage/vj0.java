package defpackage;

import java.nio.ByteBuffer;
public final class vj0 extends bf3 {
    public long r;
    public int s;
    public byte w;

    @Override
    public final void clear() {
        super.clear();
        this.s = 0;
    }

    public final boolean e(bf3 bf3Var) {
        ByteBuffer byteBuffer;
        alf.f(!bf3Var.getFlag(1073741824));
        alf.f(!bf3Var.hasSupplementalData());
        alf.f(!bf3Var.isEndOfStream());
        if (f()) {
            if (this.s < this.w) {
                ByteBuffer byteBuffer2 = bf3Var.c;
                if (byteBuffer2 != null && (byteBuffer = this.c) != null) {
                    if (byteBuffer2.remaining() + byteBuffer.position() > 3072000) {
                        return false;
                    }
                }
            } else {
                return false;
            }
        }
        int i = this.s;
        this.s = i + 1;
        if (i == 0) {
            this.e = bf3Var.e;
            if (bf3Var.isKeyFrame()) {
                setFlags(1);
            }
        }
        ByteBuffer byteBuffer3 = bf3Var.c;
        if (byteBuffer3 != null) {
            b(byteBuffer3.remaining());
            this.c.put(byteBuffer3);
        }
        this.r = bf3Var.e;
        return true;
    }

    public final boolean f() {
        if (this.s > 0) {
            return true;
        }
        return false;
    }
}
