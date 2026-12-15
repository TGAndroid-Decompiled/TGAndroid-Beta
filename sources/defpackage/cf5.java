package defpackage;

import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Shader;
import org.telegram.ui.LaunchActivity;
public final class cf5 extends vva {
    public LinearGradient O0;
    public int P0;
    public final Matrix Q0;
    public float R0;
    public float S0;
    public float T0;
    public float U0;
    public float V0;
    public long W0;
    public final uf5 X0;

    public cf5(uf5 uf5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.X0 = uf5Var;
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
            int v0 = cyb.v0(null, cyb.Rh, false);
            int v02 = cyb.v0(null, cyb.Th, false);
            int i2 = cyb.Sh;
            this.O0 = new LinearGradient(0.0f, getTextHeight(), f2, 0.0f, new int[]{v0, v02, cyb.v0(null, i2, false), cyb.v0(null, i2, false)}, new float[]{0.0f, 0.38f, 0.76f, 1.0f}, Shader.TileMode.CLAMP);
            getPaint().setShader(this.O0);
            this.P0 = textWidth;
        }
    }

    @Override
    public final void onDraw(android.graphics.Canvas r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cf5.onDraw(android.graphics.Canvas):void");
    }
}
