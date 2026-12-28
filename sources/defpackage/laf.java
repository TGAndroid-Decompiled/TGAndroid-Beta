package defpackage;
public final class laf extends Exception {
    public laf(java.lang.Throwable r3, long r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.laf.<init>(java.lang.Throwable, long):void");
    }

    public static laf a(Exception exc, long j) {
        if (exc instanceof laf) {
            return (laf) exc;
        }
        return new laf(exc, j);
    }

    public laf(String str) {
        super(str.concat(" @UNSET"));
    }

    public laf(Throwable th) {
        this(th, -9223372036854775807L);
    }
}
