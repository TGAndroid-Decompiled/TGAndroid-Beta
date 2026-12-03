package defpackage;

import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Shader;
import org.telegram.ui.LaunchActivity;
public final class kc5 extends tra {
    public LinearGradient N0;
    public int O0;
    public final Matrix P0;
    public float Q0;
    public float R0;
    public float S0;
    public float T0;
    public float U0;
    public long V0;
    public final dd5 W0;

    public kc5(dd5 dd5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.W0 = dd5Var;
        this.P0 = new Matrix();
        this.Q0 = -1.0f;
    }

    @Override
    public final void d(int i) {
        super.d(i);
        int textWidth = getTextWidth();
        if (textWidth != this.O0) {
            float f = textWidth;
            this.U0 = 1.3f * f;
            float f2 = f * 2.0f;
            int w0 = wtb.w0(null, wtb.Zh, false);
            int w02 = wtb.w0(null, wtb.bi, false);
            int i2 = wtb.ai;
            this.N0 = new LinearGradient(0.0f, getTextHeight(), f2, 0.0f, new int[]{w0, w02, wtb.w0(null, i2, false), wtb.w0(null, i2, false)}, new float[]{0.0f, 0.38f, 0.76f, 1.0f}, Shader.TileMode.CLAMP);
            getPaint().setShader(this.N0);
            this.O0 = textWidth;
        }
    }

    @Override
    public final void onDraw(android.graphics.Canvas r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kc5.onDraw(android.graphics.Canvas):void");
    }
}
