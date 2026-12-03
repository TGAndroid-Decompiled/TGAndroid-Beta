package defpackage;

import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
public final class sb8 extends j5d {
    public static final byte[] e = {0, 0, -1, -1};
    public int c;
    public ld d;

    public static byte[] a(byte[] r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sb8.a(byte[]):byte[]");
    }

    public final byte[] b(byte[] bArr) {
        int i = this.c;
        if (i == 32768 || bArr.length < i) {
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                Deflater deflater = new Deflater(-1, true);
                DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream, deflater);
                deflaterOutputStream.write(bArr, 0, bArr.length);
                deflaterOutputStream.close();
                deflater.end();
                return a(byteArrayOutputStream.toByteArray());
            } catch (Exception e2) {
                throw new i5d(42, z00.i("Failed to compress the message: ", e2.getMessage()), e2);
            }
        }
        return bArr;
    }

    public final byte[] c(byte[] bArr) {
        ld ldVar = new ld(bArr.length + 4, (byte) 3);
        ldVar.o0(bArr);
        ldVar.o0(e);
        ld ldVar2 = this.d;
        if (ldVar2 == null) {
            ldVar2 = new ld(0, (byte) 3);
            this.d = ldVar2;
        }
        int i = ldVar2.b;
        try {
            tf3.a(ldVar, ldVar2);
            ld ldVar3 = this.d;
            byte[] s0 = ldVar3.s0(i, ldVar3.b);
            ld ldVar4 = this.d;
            if (((ByteBuffer) ldVar4.c).capacity() > 0) {
                int i2 = ldVar4.b;
                byte[] s02 = ldVar4.s0(i2, i2);
                ByteBuffer wrap = ByteBuffer.wrap(s02);
                ldVar4.c = wrap;
                wrap.position(s02.length);
                ldVar4.b = s02.length;
            }
            return s0;
        } catch (Exception e2) {
            throw new i5d(43, z00.i("Failed to decompress the message: ", e2.getMessage()), e2);
        }
    }
}
