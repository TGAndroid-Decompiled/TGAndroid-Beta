package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.view.View;
public final class r45 extends View {
    public final u45 a;
    public String b;

    public r45(Context context) {
        super(context);
        u45 u45Var = new u45(this, 1.0f);
        this.a = u45Var;
        u45Var.setCallback(this);
    }

    public final void a(int i, int i2) {
        ((Paint) this.a.b).setShader(new LinearGradient(0.0f, 0.0f, nm.M(48.0f), nm.M(48.0f), new int[]{i, i2}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
    }

    public final void b(String str, boolean z) {
        int i;
        this.b = str;
        if (z) {
            i = 10;
        } else {
            i = 11;
        }
        this.a.h(i, str, z);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int width = getWidth();
        int height = getHeight();
        u45 u45Var = this.a;
        u45Var.setBounds(0, 0, width, height);
        u45Var.draw(canvas);
    }

    public CharSequence getText() {
        return this.b;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(nm.M(50.0f), nm.M(50.0f));
    }

    public void setBackdrop(jsc jscVar) {
        this.a.e(jscVar, false, false);
        invalidate();
    }

    public void setColor(int i) {
        this.a.f(i);
    }

    public void setStrokeColor(int i) {
        this.a.r.setColor(i);
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (this.a != drawable && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
