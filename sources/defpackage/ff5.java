package defpackage;

import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Shader;
import org.telegram.ui.LaunchActivity;
public final class ff5 extends yva {
    public LinearGradient O0;
    public int P0;
    public final Matrix Q0;
    public float R0;
    public float S0;
    public float T0;
    public float U0;
    public float V0;
    public long W0;
    public final xf5 X0;

    public ff5(xf5 xf5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.X0 = xf5Var;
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
            int v0 = gyb.v0(null, gyb.Rh, false);
            int v02 = gyb.v0(null, gyb.Th, false);
            int i2 = gyb.Sh;
            this.O0 = new LinearGradient(0.0f, getTextHeight(), f2, 0.0f, new int[]{v0, v02, gyb.v0(null, i2, false), gyb.v0(null, i2, false)}, new float[]{0.0f, 0.38f, 0.76f, 1.0f}, Shader.TileMode.CLAMP);
            getPaint().setShader(this.O0);
            this.P0 = textWidth;
        }
    }

    @Override
    public final void onDraw(android.graphics.Canvas r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ff5.onDraw(android.graphics.Canvas):void");
    }
}
