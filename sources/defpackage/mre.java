package defpackage;

import java.io.IOException;
public final class mre extends IOException {
    public mre(java.lang.String r3, java.lang.IndexOutOfBoundsException r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mre.<init>(java.lang.String, java.lang.IndexOutOfBoundsException):void");
    }

    public mre(IndexOutOfBoundsException indexOutOfBoundsException) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.", indexOutOfBoundsException);
    }
}
