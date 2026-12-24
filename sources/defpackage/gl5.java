package defpackage;

import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Shader;
import org.telegram.ui.LaunchActivity;
public final class gl5 extends p5b {
    public LinearGradient R0;
    public int S0;
    public final Matrix T0;
    public float U0;
    public float V0;
    public float W0;
    public float X0;
    public float Y0;
    public long Z0;
    public final yl5 a1;

    public gl5(yl5 yl5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.a1 = yl5Var;
        this.T0 = new Matrix();
        this.U0 = -1.0f;
    }

    @Override
    public final void d(int i) {
        super.d(i);
        int textWidth = getTextWidth();
        if (textWidth != this.S0) {
            float f = textWidth;
            this.Y0 = 1.3f * f;
            float f2 = f * 2.0f;
            int v0 = l8c.v0(null, l8c.Rh, false);
            int v02 = l8c.v0(null, l8c.Th, false);
            int i2 = l8c.Sh;
            this.R0 = new LinearGradient(0.0f, getTextHeight(), f2, 0.0f, new int[]{v0, v02, l8c.v0(null, i2, false), l8c.v0(null, i2, false)}, new float[]{0.0f, 0.38f, 0.76f, 1.0f}, Shader.TileMode.CLAMP);
            getPaint().setShader(this.R0);
            this.S0 = textWidth;
        }
    }

    @Override
    public final void onDraw(android.graphics.Canvas r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gl5.onDraw(android.graphics.Canvas):void");
    }
}
