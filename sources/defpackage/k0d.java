package defpackage;

import org.webrtc.RendererCommon;
public final class k0d {
    public float a;
    public float b;

    public static float a(RendererCommon.ScalingType scalingType) {
        int i = j0d.a[scalingType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    return 0.5625f;
                }
                ze8.h();
                return 0.0f;
            }
            return 0.0f;
        }
        return 1.0f;
    }

    public final android.graphics.Point b(boolean r8, int r9, int r10, int r11, int r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k0d.b(boolean, int, int, int, int):android.graphics.Point");
    }
}
