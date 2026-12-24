package defpackage;

import java.nio.ByteBuffer;
public final class s2a extends bh0 {
    public int d;

    @Override
    public final void b(ByteBuffer byteBuffer) {
        this.d = p4f.a(byteBuffer.get());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && s2a.class == obj.getClass() && this.d == ((s2a) obj).d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.d;
    }

    public final String toString() {
        return "SLConfigDescriptor{predefined=" + this.d + '}';
    }
}
