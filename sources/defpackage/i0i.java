package defpackage;

import java.math.BigInteger;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
public abstract class i0i {
    public static byte[] a(BigInteger bigInteger) {
        byte[] byteArray = bigInteger.toByteArray();
        if (byteArray.length > 256) {
            byte[] bArr = new byte[256];
            System.arraycopy(byteArray, 1, bArr, 0, 256);
            return bArr;
        } else if (byteArray.length < 256) {
            byte[] bArr2 = new byte[256];
            System.arraycopy(byteArray, 0, bArr2, 256 - byteArray.length, byteArray.length);
            for (int i = 0; i < 256 - byteArray.length; i++) {
                bArr2[i] = 0;
            }
            return bArr2;
        } else {
            return byteArray;
        }
    }

    public static byte[] b(byte[] bArr, okc okcVar) {
        byte[] bArr2 = okcVar.p;
        int i = okcVar.g;
        Pattern pattern = Utilities.a;
        if (!ConnectionsManager.native_isGoodPrime(bArr2, i)) {
            return null;
        }
        BigInteger valueOf = BigInteger.valueOf(okcVar.g);
        a(valueOf);
        return a(valueOf.modPow(new BigInteger(1, c(bArr, okcVar)), new BigInteger(1, okcVar.p)));
    }

    public static byte[] c(byte[] bArr, okc okcVar) {
        byte[] bArr2 = okcVar.salt1;
        byte[] r = Utilities.r(bArr2, bArr, bArr2);
        byte[] bArr3 = okcVar.salt2;
        byte[] m = Utilities.m(Utilities.r(bArr3, r, bArr3), okcVar.salt1);
        byte[] bArr4 = okcVar.salt2;
        return Utilities.r(bArr4, m, bArr4);
    }

    public static p5c d(byte[] bArr, long j, byte[] bArr2, okc okcVar) {
        byte[] a;
        if (bArr != null && bArr2 != null && bArr2.length != 0) {
            byte[] bArr3 = okcVar.p;
            int i = okcVar.g;
            Pattern pattern = Utilities.a;
            if (ConnectionsManager.native_isGoodPrime(bArr3, i)) {
                BigInteger valueOf = BigInteger.valueOf(okcVar.g);
                byte[] a2 = a(valueOf);
                BigInteger bigInteger = new BigInteger(1, okcVar.p);
                BigInteger bigInteger2 = new BigInteger(1, Utilities.r(okcVar.p, a2));
                BigInteger bigInteger3 = new BigInteger(1, bArr);
                byte[] bArr4 = new byte[256];
                Utilities.b.nextBytes(bArr4);
                BigInteger bigInteger4 = new BigInteger(1, bArr4);
                byte[] a3 = a(valueOf.modPow(bigInteger4, bigInteger));
                BigInteger bigInteger5 = new BigInteger(1, bArr2);
                BigInteger bigInteger6 = BigInteger.ZERO;
                if (bigInteger5.compareTo(bigInteger6) > 0 && bigInteger5.compareTo(bigInteger) < 0) {
                    byte[] a4 = a(bigInteger5);
                    BigInteger bigInteger7 = new BigInteger(1, Utilities.r(a3, a4));
                    if (bigInteger7.compareTo(bigInteger6) == 0) {
                        return null;
                    }
                    BigInteger subtract = bigInteger5.subtract(bigInteger2.multiply(valueOf.modPow(bigInteger3, bigInteger)).mod(bigInteger));
                    if (subtract.compareTo(bigInteger6) < 0) {
                        subtract = subtract.add(bigInteger);
                    }
                    if (!Utilities.x(subtract, bigInteger)) {
                        return null;
                    }
                    byte[] o = Utilities.o(a.length, a(subtract.modPow(bigInteger4.add(bigInteger7.multiply(bigInteger3)), bigInteger)), 0);
                    byte[] p = Utilities.p(okcVar.p);
                    byte[] o2 = Utilities.o(a2.length, a2, 0);
                    for (int i2 = 0; i2 < p.length; i2++) {
                        p[i2] = (byte) (o2[i2] ^ p[i2]);
                    }
                    ?? tLObject = new TLObject();
                    tLObject.M1 = Utilities.r(p, Utilities.p(okcVar.salt1), Utilities.p(okcVar.salt2), a3, a4, o);
                    tLObject.A = a3;
                    tLObject.srp_id = j;
                    return tLObject;
                }
                return null;
            }
            return null;
        }
        return null;
    }
}
