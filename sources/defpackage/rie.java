package defpackage;

import java.util.Comparator;
public final class rie implements Comparator {
    public static final rie a;
    public static final rie[] b;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        b = new rie[]{r0};
    }

    public static rie[] values() {
        return (rie[]) b.clone();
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
