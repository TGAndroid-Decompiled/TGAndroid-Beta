package defpackage;
public final class v0d extends Exception {
    public v0d(java.lang.Throwable r3, long r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v0d.<init>(java.lang.Throwable, long):void");
    }

    public static v0d a(Exception exc, long j) {
        if (exc instanceof v0d) {
            return (v0d) exc;
        }
        return new v0d(exc, j);
    }

    public v0d(String str) {
        super(str.concat(" @UNSET"));
    }

    public v0d(Throwable th) {
        this(th, -9223372036854775807L);
    }
}
