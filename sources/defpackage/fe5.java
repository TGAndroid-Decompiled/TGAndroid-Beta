package defpackage;

import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Shader;
import org.telegram.ui.LaunchActivity;
public final class fe5 extends kua {
    public LinearGradient O0;
    public int P0;
    public final Matrix Q0;
    public float R0;
    public float S0;
    public float T0;
    public float U0;
    public float V0;
    public long W0;
    public final xe5 X0;

    public fe5(xe5 xe5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.X0 = xe5Var;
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
            int x0 = jwb.x0(null, jwb.Xh, false);
            int x02 = jwb.x0(null, jwb.Zh, false);
            int i2 = jwb.Yh;
            this.O0 = new LinearGradient(0.0f, getTextHeight(), f2, 0.0f, new int[]{x0, x02, jwb.x0(null, i2, false), jwb.x0(null, i2, false)}, new float[]{0.0f, 0.38f, 0.76f, 1.0f}, Shader.TileMode.CLAMP);
            getPaint().setShader(this.O0);
            this.P0 = textWidth;
        }
    }

    @Override
    public final void onDraw(android.graphics.Canvas r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fe5.onDraw(android.graphics.Canvas):void");
    }
}
