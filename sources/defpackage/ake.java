package defpackage;
public final class ake extends Exception {
    public ake(java.lang.Throwable r3, long r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ake.<init>(java.lang.Throwable, long):void");
    }

    public static ake a(Exception exc, long j) {
        if (exc instanceof ake) {
            return (ake) exc;
        }
        return new ake(exc, j);
    }

    public ake(String str) {
        super(str.concat(" @UNSET"));
    }

    public ake(Throwable th) {
        this(th, -9223372036854775807L);
    }
}
