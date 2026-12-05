package defpackage;

import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Shader;
import org.telegram.ui.LaunchActivity;
public final class uc5 extends gta {
    public LinearGradient O0;
    public int P0;
    public final Matrix Q0;
    public float R0;
    public float S0;
    public float T0;
    public float U0;
    public float V0;
    public long W0;
    public final nd5 X0;

    public uc5(nd5 nd5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.X0 = nd5Var;
        this.Q0 = new Matrix();
        this.R0 = -1.0f;
    }

    @Override
    public final void d(int i) {
        super.d(i);
        int textWidth = getTextWidth();
        if (textWidth != this.P0) {
            float f = textWidth;
            this.V0 = 1.3f * f;
            float f2 = f * 2.0f;
            int w0 = lvb.w0(null, lvb.Zh, false);
            int w02 = lvb.w0(null, lvb.bi, false);
            int i2 = lvb.ai;
            this.O0 = new LinearGradient(0.0f, getTextHeight(), f2, 0.0f, new int[]{w0, w02, lvb.w0(null, i2, false), lvb.w0(null, i2, false)}, new float[]{0.0f, 0.38f, 0.76f, 1.0f}, Shader.TileMode.CLAMP);
            getPaint().setShader(this.O0);
            this.P0 = textWidth;
        }
    }

    @Override
    public final void onDraw(android.graphics.Canvas r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uc5.onDraw(android.graphics.Canvas):void");
    }
}
