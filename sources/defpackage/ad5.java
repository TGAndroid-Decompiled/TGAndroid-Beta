package defpackage;

import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Shader;
import org.telegram.ui.LaunchActivity;
public final class ad5 extends tta {
    public LinearGradient O0;
    public int P0;
    public final Matrix Q0;
    public float R0;
    public float S0;
    public float T0;
    public float U0;
    public float V0;
    public long W0;
    public final td5 X0;

    public ad5(td5 td5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.X0 = td5Var;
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
            int x0 = svb.x0(null, svb.Xh, false);
            int x02 = svb.x0(null, svb.Zh, false);
            int i2 = svb.Yh;
            this.O0 = new LinearGradient(0.0f, getTextHeight(), f2, 0.0f, new int[]{x0, x02, svb.x0(null, i2, false), svb.x0(null, i2, false)}, new float[]{0.0f, 0.38f, 0.76f, 1.0f}, Shader.TileMode.CLAMP);
            getPaint().setShader(this.O0);
            this.P0 = textWidth;
        }
    }

    @Override
    public final void onDraw(android.graphics.Canvas r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ad5.onDraw(android.graphics.Canvas):void");
    }
}
