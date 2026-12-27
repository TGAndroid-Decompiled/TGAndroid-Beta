package defpackage;

import java.nio.ByteBuffer;
public final class s9a extends ki0 {
    public int d;

    @Override
    public final void b(ByteBuffer byteBuffer) {
        this.d = ayg.a(byteBuffer.get());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && s9a.class == obj.getClass() && this.d == ((s9a) obj).d) {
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
