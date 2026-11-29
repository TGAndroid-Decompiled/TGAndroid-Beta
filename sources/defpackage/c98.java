package defpackage;

import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
public final class c98 extends a2d {
    public static final byte[] e = {0, 0, -1, -1};
    public int c;
    public ee d;

    public static byte[] a(byte[] r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c98.a(byte[]):byte[]");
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
                throw new z1d(42, b10.i("Failed to compress the message: ", e2.getMessage()), e2);
            }
        }
        return bArr;
    }

    public final byte[] c(byte[] bArr) {
        ee eeVar = new ee(bArr.length + 4, (byte) 3);
        eeVar.n0(bArr);
        eeVar.n0(e);
        ee eeVar2 = this.d;
        if (eeVar2 == null) {
            eeVar2 = new ee(0, (byte) 3);
            this.d = eeVar2;
        }
        int i = eeVar2.b;
        try {
            df3.a(eeVar, eeVar2);
            ee eeVar3 = this.d;
            byte[] s0 = eeVar3.s0(i, eeVar3.b);
            ee eeVar4 = this.d;
            if (((ByteBuffer) eeVar4.c).capacity() > 0) {
                int i2 = eeVar4.b;
                byte[] s02 = eeVar4.s0(i2, i2);
                ByteBuffer wrap = ByteBuffer.wrap(s02);
                eeVar4.c = wrap;
                wrap.position(s02.length);
                eeVar4.b = s02.length;
            }
            return s0;
        } catch (Exception e2) {
            throw new z1d(43, b10.i("Failed to decompress the message: ", e2.getMessage()), e2);
        }
    }
}
