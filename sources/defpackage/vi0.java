package defpackage;

import java.nio.ByteBuffer;
public final class vi0 extends xd3 {
    public long r;
    public int s;
    public byte w;

    @Override
    public final void clear() {
        super.clear();
        this.s = 0;
    }

    public final boolean f(xd3 xd3Var) {
        ByteBuffer byteBuffer;
        nif.f(!xd3Var.getFlag(1073741824));
        nif.f(!xd3Var.hasSupplementalData());
        nif.f(!xd3Var.isEndOfStream());
        if (g()) {
            if (this.s < this.w) {
                ByteBuffer byteBuffer2 = xd3Var.c;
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
            this.e = xd3Var.e;
            if (xd3Var.isKeyFrame()) {
                setFlags(1);
            }
        }
        ByteBuffer byteBuffer3 = xd3Var.c;
        if (byteBuffer3 != null) {
            c(byteBuffer3.remaining());
            this.c.put(byteBuffer3);
        }
        this.r = xd3Var.e;
        return true;
    }

    public final boolean g() {
        if (this.s > 0) {
            return true;
        }
        return false;
    }
}
