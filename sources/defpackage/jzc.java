package defpackage;
public final class jzc extends Exception {
    public jzc(java.lang.Throwable r3, long r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jzc.<init>(java.lang.Throwable, long):void");
    }

    public static jzc a(Exception exc, long j) {
        if (exc instanceof jzc) {
            return (jzc) exc;
        }
        return new jzc(exc, j);
    }

    public jzc(String str) {
        super(str.concat(" @UNSET"));
    }

    public jzc(Throwable th) {
        this(th, -9223372036854775807L);
    }
}
