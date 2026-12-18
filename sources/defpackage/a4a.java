package defpackage;

import org.telegram.tgnet.tl.TL_videomessage;
public abstract class a4a {
    public static void a(int i, int i2, int i3, int[] iArr) {
        float f = i2 / 480.0f;
        if (i == 0) {
            int round = Math.round(f * 48.0f);
            iArr[0] = round;
            iArr[1] = round;
            iArr[2] = i2;
            return;
        }
        int round2 = Math.round(224.0f * f);
        int round3 = Math.round(f * 16.0f);
        iArr[0] = (i3 - round2) - round3;
        iArr[1] = round3;
        iArr[2] = round2;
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
