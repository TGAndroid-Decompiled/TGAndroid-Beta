package defpackage;
public abstract class q06 extends yi0 {
    static {
        yl6.a(q06.class);
    }

    public static byte[] e(String str) {
        byte[] bArr = new byte[4];
        if (str != null) {
            for (int i = 0; i < Math.min(4, str.length()); i++) {
                bArr[i] = (byte) str.charAt(i);
            }
        }
        return bArr;
    }
}
