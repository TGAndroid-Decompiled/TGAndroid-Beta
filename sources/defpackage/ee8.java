package defpackage;

import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
public final class ee8 extends r7d {
    public static final byte[] e = {0, 0, -1, -1};
    public int c;
    public pd d;

    public static byte[] a(byte[] r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ee8.a(byte[]):byte[]");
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
                throw new q7d(42, j10.i("Failed to compress the message: ", e2.getMessage()), e2);
            }
        }
        return bArr;
    }

    public final byte[] c(byte[] bArr) {
        pd pdVar = new pd(bArr.length + 4, (byte) 3);
        pdVar.o0(bArr);
        pdVar.o0(e);
        pd pdVar2 = this.d;
        if (pdVar2 == null) {
            pdVar2 = new pd(0, (byte) 3);
            this.d = pdVar2;
        }
        int i = pdVar2.b;
        try {
            cg3.a(pdVar, pdVar2);
            pd pdVar3 = this.d;
            byte[] s0 = pdVar3.s0(i, pdVar3.b);
            pd pdVar4 = this.d;
            if (((ByteBuffer) pdVar4.c).capacity() > 0) {
                int i2 = pdVar4.b;
                byte[] s02 = pdVar4.s0(i2, i2);
                ByteBuffer wrap = ByteBuffer.wrap(s02);
                pdVar4.c = wrap;
                wrap.position(s02.length);
                pdVar4.b = s02.length;
            }
            return s0;
        } catch (Exception e2) {
            throw new q7d(43, j10.i("Failed to decompress the message: ", e2.getMessage()), e2);
        }
    }
}
