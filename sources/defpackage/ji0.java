package defpackage;

import java.nio.ByteBuffer;
public final class ji0 extends nc3 {
    public long r;
    public int s;
    public byte w;

    @Override
    public final void clear() {
        super.clear();
        this.s = 0;
    }

    public final boolean f(nc3 nc3Var) {
        ByteBuffer byteBuffer;
        m7f.f(!nc3Var.getFlag(1073741824));
        m7f.f(!nc3Var.hasSupplementalData());
        m7f.f(!nc3Var.isEndOfStream());
        if (i()) {
            if (this.s < this.w) {
                ByteBuffer byteBuffer2 = nc3Var.c;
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
            this.e = nc3Var.e;
            if (nc3Var.isKeyFrame()) {
                setFlags(1);
            }
        }
        ByteBuffer byteBuffer3 = nc3Var.c;
        if (byteBuffer3 != null) {
            c(byteBuffer3.remaining());
            this.c.put(byteBuffer3);
        }
        this.r = nc3Var.e;
        return true;
    }

    public final boolean i() {
        if (this.s > 0) {
            return true;
        }
        return false;
    }
}
