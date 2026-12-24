package defpackage;

import java.nio.ByteBuffer;
public final class ji0 extends ic3 {
    public long r;
    public int s;
    public byte w;

    @Override
    public final void clear() {
        super.clear();
        this.s = 0;
    }

    public final boolean h(ic3 ic3Var) {
        ByteBuffer byteBuffer;
        uaf.f(!ic3Var.getFlag(1073741824));
        uaf.f(!ic3Var.hasSupplementalData());
        uaf.f(!ic3Var.isEndOfStream());
        if (i()) {
            if (this.s < this.w) {
                ByteBuffer byteBuffer2 = ic3Var.c;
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
            this.e = ic3Var.e;
            if (ic3Var.isKeyFrame()) {
                setFlags(1);
            }
        }
        ByteBuffer byteBuffer3 = ic3Var.c;
        if (byteBuffer3 != null) {
            c(byteBuffer3.remaining());
            this.c.put(byteBuffer3);
        }
        this.r = ic3Var.e;
        return true;
    }

    public final boolean i() {
        if (this.s > 0) {
            return true;
        }
        return false;
    }
}
