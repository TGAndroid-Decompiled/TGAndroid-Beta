package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class h05 extends View {
    public final j05 a;
    public String b;

    public h05(Context context) {
        super(context);
        j05 j05Var = new j05(this, 1.0f);
        this.a = j05Var;
        j05Var.setCallback(this);
    }

    public final void a(int i, int i2) {
        ((Paint) this.a.b).setShader(new LinearGradient(0.0f, 0.0f, gl.M(48.0f), gl.M(48.0f), new int[]{i, i2}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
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
        j05 j05Var = this.a;
        j05Var.setBounds(0, 0, width, height);
        j05Var.draw(canvas);
    }

    public CharSequence getText() {
        return this.b;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(gl.M(50.0f), gl.M(50.0f));
    }

    public void setBackdrop(TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop) {
        this.a.e(stargiftattributebackdrop, false, false);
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
