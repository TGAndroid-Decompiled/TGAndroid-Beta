package defpackage;

import java.nio.ByteBuffer;
public final class di0 extends wb3 {
    public long r;
    public int s;
    public byte w;

    @Override
    public final void clear() {
        super.clear();
        this.s = 0;
    }

    public final boolean h(wb3 wb3Var) {
        ByteBuffer byteBuffer;
        u4f.f(!wb3Var.getFlag(1073741824));
        u4f.f(!wb3Var.hasSupplementalData());
        u4f.f(!wb3Var.isEndOfStream());
        if (i()) {
            if (this.s < this.w) {
                ByteBuffer byteBuffer2 = wb3Var.c;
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
            this.e = wb3Var.e;
            if (wb3Var.isKeyFrame()) {
                setFlags(1);
            }
        }
        ByteBuffer byteBuffer3 = wb3Var.c;
        if (byteBuffer3 != null) {
            c(byteBuffer3.remaining());
            this.c.put(byteBuffer3);
        }
        this.r = wb3Var.e;
        return true;
    }

    public final boolean i() {
        if (this.s > 0) {
            return true;
        }
        return false;
    }
}
