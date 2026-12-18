package defpackage;
public final class kyc extends Exception {
    public kyc(java.lang.Throwable r3, long r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kyc.<init>(java.lang.Throwable, long):void");
    }

    public static kyc a(Exception exc, long j) {
        if (exc instanceof kyc) {
            return (kyc) exc;
        }
        return new kyc(exc, j);
    }

    public kyc(String str) {
        super(str.concat(" @UNSET"));
    }

    public kyc(Throwable th) {
        this(th, -9223372036854775807L);
    }
}
