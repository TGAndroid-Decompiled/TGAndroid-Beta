package defpackage;

import org.webrtc.RendererCommon;
public final class m7d {
    public float a;
    public float b;

    public static float a(RendererCommon.ScalingType scalingType) {
        int i = l7d.a[scalingType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    return 0.5625f;
                }
                ce8.d();
                return 0.0f;
            }
            return 0.0f;
        }
        return 1.0f;
    }

    public final android.graphics.Point b(boolean r8, int r9, int r10, int r11, int r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m7d.b(boolean, int, int, int, int):android.graphics.Point");
    }
}
