package defpackage;

import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
public final class gf8 extends lwf {
    public static final byte[] e = {0, 0, -1, -1};
    public int c;
    public ne d;

    public static byte[] a(byte[] r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gf8.a(byte[]):byte[]");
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
                throw new kwf(42, h50.i("Failed to compress the message: ", e2.getMessage()), e2);
            }
        }
        return bArr;
    }

    public final byte[] c(byte[] bArr) {
        ne neVar = new ne(bArr.length + 4, (byte) 3);
        neVar.P(bArr);
        neVar.P(e);
        ne neVar2 = this.d;
        if (neVar2 == null) {
            neVar2 = new ne(0, (byte) 3);
            this.d = neVar2;
        }
        int i = neVar2.b;
        try {
            eh3.a(neVar, neVar2);
            ne neVar3 = this.d;
            byte[] X = neVar3.X(i, neVar3.b);
            ne neVar4 = this.d;
            if (((ByteBuffer) neVar4.c).capacity() > 0) {
                int i2 = neVar4.b;
                byte[] X2 = neVar4.X(i2, i2);
                ByteBuffer wrap = ByteBuffer.wrap(X2);
                neVar4.c = wrap;
                wrap.position(X2.length);
                neVar4.b = X2.length;
            }
            return X;
        } catch (Exception e2) {
            throw new kwf(43, h50.i("Failed to decompress the message: ", e2.getMessage()), e2);
        }
    }
}
