package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
public final class ap0 extends Drawable {
    public final RectF a = new RectF();
    public final int b;
    public final ysb c;
    public final spb d;
    public final spb e;
    public final Drawable f;
    public final Drawable g;
    public int h;
    public int i;
    public final Paint j;
    public int k;

    public ap0(int i, ysb ysbVar, Context context) {
        Paint paint = new Paint(1);
        this.j = paint;
        this.b = i;
        this.c = ysbVar;
        spb spbVar = new spb(ve6.M0(2131753053, null), 14.0f, gl.o());
        this.d = spbVar;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        spbVar.a();
        spb spbVar2 = new spb("", 13.0f, null);
        this.e = spbVar2;
        spbVar2.l(4);
        spbVar2.a();
        this.f = context.getResources().getDrawable(2131231182).mutate();
        Drawable e = m00.e(context, 2131230874);
        this.g = e;
        e.setAlpha(153);
        paint.setColor(-16777216);
        paint.setAlpha(30);
    }

    @Override
    public final void draw(Canvas canvas) {
        int i;
        int i2;
        boolean b1;
        ysb ysbVar = this.c;
        if (ctb.g1(ysbVar)) {
            int v0 = ctb.v0(ctb.Fa, ysbVar);
            i = ctb.v0(ctb.Ga, ysbVar);
            i2 = v0;
        } else {
            i = -1;
            i2 = -1;
        }
        int i3 = this.k;
        Drawable drawable = this.g;
        Drawable drawable2 = this.f;
        if (i3 != i || drawable2.getColorFilter() == null) {
            this.k = i;
            int i4 = this.k;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            drawable2.setColorFilter(new PorterDuffColorFilter(i4, mode));
            drawable.setColorFilter(new PorterDuffColorFilter(this.k, mode));
        }
        Paint U0 = ctb.U0("paintChatActionBackground", ysbVar);
        RectF rectF = this.a;
        canvas.drawRoundRect(rectF, gl.M(16.0f), gl.M(16.0f), U0);
        if (ysbVar != null) {
            b1 = ysbVar.h();
        } else {
            b1 = ctb.b1();
        }
        if (b1) {
            canvas.drawRoundRect(rectF, gl.M(16.0f), gl.M(16.0f), ctb.U0("paintChatActionBackgroundDarken", ysbVar));
        }
        canvas.save();
        canvas.translate(0.0f, rectF.top + gl.M(17.0f));
        canvas.drawCircle(rectF.centerX(), gl.M(35.0f), gl.M(35.0f), this.j);
        int centerX = (int) (rectF.centerX() - gl.M(20.0f));
        int M = gl.M(15.0f);
        drawable2.setBounds(centerX, M, gl.M(40.0f) + centerX, gl.M(40.0f) + M);
        drawable2.draw(canvas);
        canvas.translate(0.0f, gl.M(70.0f));
        canvas.translate(0.0f, gl.M(14.0f));
        float centerX2 = rectF.centerX();
        spb spbVar = this.d;
        this.d.c(centerX2 - (spbVar.j() / 2.0f), spbVar.h() / 2.0f, 1.0f, i2, canvas);
        canvas.translate(0.0f, spbVar.h());
        canvas.translate(0.0f, gl.M(4.0f));
        float centerX3 = rectF.centerX();
        spb spbVar2 = this.e;
        this.e.c(centerX3 - (spbVar2.j() / 2.0f), 0.0f, 1.0f, i2, canvas);
        canvas.translate(0.0f, spbVar2.h());
        canvas.translate(0.0f, gl.M(2.0f));
        drawable.setBounds((int) (rectF.centerX() - gl.M(10.0f)), 0, (int) (rectF.centerX() + gl.M(10.0f)), gl.M(20.0f));
        drawable.draw(canvas);
        canvas.restore();
    }

    @Override
    public final int getOpacity() {
        return 0;
    }

    @Override
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.a.set(rect);
    }

    @Override
    public final void setAlpha(int i) {
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
