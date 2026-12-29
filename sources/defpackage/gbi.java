package defpackage;
public abstract class gbi {
    public static s4i a;

    public static synchronized v9i a(c9i c9iVar) {
        v9i v9iVar;
        synchronized (gbi.class) {
            s4i s4iVar = a;
            if (s4iVar == null) {
                s4iVar = new s4i((byte) 2);
                a = s4iVar;
            }
            v9iVar = (v9i) s4iVar.c(c9iVar);
        }
        return v9iVar;
    }

    public static byte[] b(byte[]... bArr) {
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i >= bArr.length) {
                break;
            }
            i2 += bArr[i].length;
            i++;
        }
        byte[] bArr2 = new byte[i2];
        int i3 = 0;
        for (byte[] bArr3 : bArr) {
            int length = bArr3.length;
            System.arraycopy(bArr3, 0, bArr2, i3, length);
            i3 += length;
        }
        return bArr2;
    }

    public static synchronized v9i c() {
        v9i a2;
        synchronized (gbi.class) {
            a2 = a(new Object());
        }
        return a2;
    }
}
