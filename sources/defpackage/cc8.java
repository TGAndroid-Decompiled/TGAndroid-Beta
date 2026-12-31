package defpackage;

import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
public final class cc8 extends z7g {
    public static final byte[] e = {0, 0, -1, -1};
    public int c;
    public pe d;

    public static byte[] a(byte[] r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cc8.a(byte[]):byte[]");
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
                throw new y7g(42, c50.i("Failed to compress the message: ", e2.getMessage()), e2);
            }
        }
        return bArr;
    }

    public final byte[] c(byte[] bArr) {
        pe peVar = new pe(bArr.length + 4, (byte) 3);
        peVar.S(bArr);
        peVar.S(e);
        pe peVar2 = this.d;
        if (peVar2 == null) {
            peVar2 = new pe(0, (byte) 3);
            this.d = peVar2;
        }
        int i = peVar2.b;
        try {
            of3.a(peVar, peVar2);
            pe peVar3 = this.d;
            byte[] X = peVar3.X(i, peVar3.b);
            pe peVar4 = this.d;
            if (((ByteBuffer) peVar4.c).capacity() > 0) {
                int i2 = peVar4.b;
                byte[] X2 = peVar4.X(i2, i2);
                ByteBuffer wrap = ByteBuffer.wrap(X2);
                peVar4.c = wrap;
                wrap.position(X2.length);
                peVar4.b = X2.length;
            }
            return X;
        } catch (Exception e2) {
            throw new y7g(43, c50.i("Failed to decompress the message: ", e2.getMessage()), e2);
        }
    }
}
