package defpackage;

import java.nio.ByteBuffer;
public final class hf3 {
    public final long a;
    public final long b;
    public final Comparable c;

    public hf3(long j, long j2, String str) {
        this.a = j;
        this.b = j2;
        this.c = str;
    }

    public hf3(ByteBuffer byteBuffer, long j, long j2) {
        this.c = byteBuffer;
        this.a = j;
        this.b = j2;
    }
}
