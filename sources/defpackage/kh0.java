package defpackage;

import java.nio.ByteBuffer;
public final class kh0 extends ya3 {
    public long r;
    public int s;
    public byte w;

    @Override
    public final void clear() {
        super.clear();
        this.s = 0;
    }

    public final boolean d(ya3 ya3Var) {
        ByteBuffer byteBuffer;
        u1f.f(!ya3Var.getFlag(1073741824));
        u1f.f(!ya3Var.hasSupplementalData());
        u1f.f(!ya3Var.isEndOfStream());
        if (e()) {
            if (this.s < this.w) {
                ByteBuffer byteBuffer2 = ya3Var.c;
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
            this.e = ya3Var.e;
            if (ya3Var.isKeyFrame()) {
                setFlags(1);
            }
        }
        ByteBuffer byteBuffer3 = ya3Var.c;
        if (byteBuffer3 != null) {
            b(byteBuffer3.remaining());
            this.c.put(byteBuffer3);
        }
        this.r = ya3Var.e;
        return true;
    }

    public final boolean e() {
        if (this.s > 0) {
            return true;
        }
        return false;
    }
}
