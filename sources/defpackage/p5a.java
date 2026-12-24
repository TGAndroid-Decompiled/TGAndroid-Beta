package defpackage;

import org.telegram.tgnet.tl.TL_videomessage;
public abstract class p5a {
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

    public static TL_videomessage.TL_videoMessageMappedTrack b(int i, int i2, int i3) {
        TL_videomessage.TL_videoMessageMappedTrack tL_videoMessageMappedTrack = new TL_videomessage.TL_videoMessageMappedTrack();
        TL_videomessage.TL_rect tL_rect = new TL_videomessage.TL_rect();
        tL_videoMessageMappedTrack.rect = tL_rect;
        tL_rect.x = i * 10;
        tL_rect.y = i2 * 10;
        int i4 = i3 * 10;
        tL_rect.w = i4;
        tL_rect.h = i4;
        return tL_videoMessageMappedTrack;
    }
}
