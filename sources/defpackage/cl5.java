package defpackage;

import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Shader;
import org.telegram.ui.LaunchActivity;
public final class cl5 extends q4b {
    public LinearGradient R0;
    public int S0;
    public final Matrix T0;
    public float U0;
    public float V0;
    public float W0;
    public float X0;
    public float Y0;
    public long Z0;
    public final ul5 a1;

    public cl5(ul5 ul5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.a1 = ul5Var;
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
            int v0 = d7c.v0(null, d7c.Rh, false);
            int v02 = d7c.v0(null, d7c.Th, false);
            int i2 = d7c.Sh;
            this.R0 = new LinearGradient(0.0f, getTextHeight(), f2, 0.0f, new int[]{v0, v02, d7c.v0(null, i2, false), d7c.v0(null, i2, false)}, new float[]{0.0f, 0.38f, 0.76f, 1.0f}, Shader.TileMode.CLAMP);
            getPaint().setShader(this.R0);
            this.S0 = textWidth;
        }
    }

    @Override
    public final void onDraw(android.graphics.Canvas r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cl5.onDraw(android.graphics.Canvas):void");
    }
}
