package defpackage;

import java.nio.ByteBuffer;
public final class lc3 {
    public final long a;
    public final long b;
    public final Comparable c;

    public lc3(long j, long j2, String str) {
        this.a = j;
        this.b = j2;
        this.c = str;
    }

    public lc3(ByteBuffer byteBuffer, long j, long j2) {
        this.c = byteBuffer;
        this.a = j;
        this.b = j2;
    }
}
