package defpackage;
public final class hef extends Exception {
    public hef(java.lang.Throwable r3, long r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hef.<init>(java.lang.Throwable, long):void");
    }

    public static hef a(Exception exc, long j) {
        if (exc instanceof hef) {
            return (hef) exc;
        }
        return new hef(exc, j);
    }

    public hef(String str) {
        super(str.concat(" @UNSET"));
    }

    public hef(Throwable th) {
        this(th, -9223372036854775807L);
    }
}
