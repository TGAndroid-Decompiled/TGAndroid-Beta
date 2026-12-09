package defpackage;

import java.nio.ByteBuffer;
public final class ii0 extends bc3 {
    public long r;
    public int s;
    public byte w;

    @Override
    public final void clear() {
        super.clear();
        this.s = 0;
    }

    public final boolean d(bc3 bc3Var) {
        ByteBuffer byteBuffer;
        p5f.f(!bc3Var.getFlag(1073741824));
        p5f.f(!bc3Var.hasSupplementalData());
        p5f.f(!bc3Var.isEndOfStream());
        if (e()) {
            if (this.s < this.w) {
                ByteBuffer byteBuffer2 = bc3Var.c;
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
            this.e = bc3Var.e;
            if (bc3Var.isKeyFrame()) {
                setFlags(1);
            }
        }
        ByteBuffer byteBuffer3 = bc3Var.c;
        if (byteBuffer3 != null) {
            b(byteBuffer3.remaining());
            this.c.put(byteBuffer3);
        }
        this.r = bc3Var.e;
        return true;
    }

    public final boolean e() {
        if (this.s > 0) {
            return true;
        }
        return false;
    }
}
