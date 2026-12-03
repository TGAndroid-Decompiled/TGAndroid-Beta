package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
public final class d15 extends View {
    public final f15 a;
    public String b;

    public d15(Context context) {
        super(context);
        f15 f15Var = new f15(this, 1.0f);
        this.a = f15Var;
        f15Var.setCallback(this);
    }

    public final void a(int i, int i2) {
        ((Paint) this.a.b).setShader(new LinearGradient(0.0f, 0.0f, pl.M(48.0f), pl.M(48.0f), new int[]{i, i2}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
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
        f15 f15Var = this.a;
        f15Var.setBounds(0, 0, width, height);
        f15Var.draw(canvas);
    }

    public CharSequence getText() {
        return this.b;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(pl.M(50.0f), pl.M(50.0f));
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
