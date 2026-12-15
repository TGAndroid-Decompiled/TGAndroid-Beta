package defpackage;

import java.util.Comparator;
public final class sne implements Comparator {
    public static final sne a;
    public static final sne[] b;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        b = new sne[]{r0};
    }

    public static sne[] values() {
        return (sne[]) b.clone();
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = (byte[]) obj2;
        int min = Math.min(bArr.length, bArr2.length);
        for (int i = 0; i < min; i++) {
            int i2 = (bArr[i] & 255) - (bArr2[i] & 255);
            if (i2 != 0) {
                return i2;
            }
        }
        return bArr.length - bArr2.length;
    }

    @Override
    public final String toString() {
        return "UnsignedBytes.lexicographicalComparator() (pure Java version)";
    }
}
