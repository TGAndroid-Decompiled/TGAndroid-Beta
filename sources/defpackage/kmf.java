package defpackage;
public final class kmf extends Exception {
    public kmf(java.lang.Throwable r3, long r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kmf.<init>(java.lang.Throwable, long):void");
    }

    public static kmf a(Exception exc, long j) {
        if (exc instanceof kmf) {
            return (kmf) exc;
        }
        return new kmf(exc, j);
    }

    public kmf(String str) {
        super(str.concat(" @UNSET"));
    }

    public kmf(Throwable th) {
        this(th, -9223372036854775807L);
    }
}
