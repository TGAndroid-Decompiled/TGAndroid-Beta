package defpackage;

import org.telegram.tgnet.TLObject;
public abstract class f8i {
    public static void a(int i, int i2, int i3, int[] iArr) {
        iArr[0] = 0;
        if (i == 0) {
            iArr[1] = i3 - i2;
            iArr[2] = i2;
            return;
        }
        iArr[1] = 0;
        iArr[2] = Math.round((i2 * 224) / 480.0f);
    }

    public static uad b(int i, int i2, int i3) {
        ?? tLObject = new TLObject();
        ?? tLObject2 = new TLObject();
        tLObject.rect = tLObject2;
        tLObject2.x = i * 10;
        tLObject2.y = i2 * 10;
        int i4 = i3 * 10;
        tLObject2.w = i4;
        tLObject2.h = i4;
        return tLObject;
    }
}
