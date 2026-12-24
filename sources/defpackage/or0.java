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
public final class or0 extends Drawable {
    public final RectF a = new RectF();
    public final int b;
    public final h8c c;
    public final ora d;
    public final z4c e;
    public final z4c f;
    public final Drawable g;
    public final Drawable h;
    public int i;
    public int j;
    public final Paint k;
    public int l;

    public or0(Context context, int i, h8c h8cVar, ora oraVar) {
        Paint paint = new Paint(1);
        this.k = paint;
        this.b = i;
        this.c = h8cVar;
        this.d = oraVar;
        z4c z4cVar = new z4c(xo6.M0(2131753023, null), 14.0f, cn.o());
        this.e = z4cVar;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        z4cVar.a();
        z4c z4cVar2 = new z4c("", 13.0f, null);
        this.f = z4cVar2;
        z4cVar2.l(4);
        z4cVar2.a();
        this.g = context.getResources().getDrawable(2131231183).mutate();
        Drawable e = y50.e(context, 2131230875);
        this.h = e;
        e.setAlpha(153);
        paint.setColor(-16777216);
        paint.setAlpha(30);
    }

    @Override
    public final void draw(Canvas canvas) {
        int i;
        int i2;
        h8c h8cVar = this.c;
        if (l8c.h1(h8cVar)) {
            int u0 = l8c.u0(l8c.za, h8cVar);
            i = l8c.u0(l8c.Aa, h8cVar);
            i2 = u0;
        } else {
            i = -1;
            i2 = -1;
        }
        int i3 = this.l;
        Drawable drawable = this.h;
        Drawable drawable2 = this.g;
        if (i3 != i || drawable2.getColorFilter() == null) {
            this.l = i;
            int i4 = this.l;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            drawable2.setColorFilter(new PorterDuffColorFilter(i4, mode));
            drawable.setColorFilter(new PorterDuffColorFilter(this.l, mode));
        }
        Paint b = this.d.b(1.0f, 1);
        RectF rectF = this.a;
        canvas.drawRoundRect(rectF, cn.M(16.0f), cn.M(16.0f), b);
        canvas.save();
        canvas.translate(0.0f, rectF.top + cn.M(17.0f));
        canvas.drawCircle(rectF.centerX(), cn.M(35.0f), cn.M(35.0f), this.k);
        int centerX = (int) (rectF.centerX() - cn.M(20.0f));
        int M = cn.M(15.0f);
        drawable2.setBounds(centerX, M, cn.M(40.0f) + centerX, cn.M(40.0f) + M);
        drawable2.draw(canvas);
        canvas.translate(0.0f, cn.M(70.0f));
        canvas.translate(0.0f, cn.M(14.0f));
        float centerX2 = rectF.centerX();
        z4c z4cVar = this.e;
        this.e.c(centerX2 - (z4cVar.j() / 2.0f), z4cVar.h() / 2.0f, 1.0f, i2, canvas);
        canvas.translate(0.0f, z4cVar.h());
        canvas.translate(0.0f, cn.M(4.0f));
        float centerX3 = rectF.centerX();
        z4c z4cVar2 = this.f;
        this.f.c(centerX3 - (z4cVar2.j() / 2.0f), 0.0f, 1.0f, i2, canvas);
        canvas.translate(0.0f, z4cVar2.h());
        canvas.translate(0.0f, cn.M(2.0f));
        drawable.setBounds((int) (rectF.centerX() - cn.M(10.0f)), 0, (int) (rectF.centerX() + cn.M(10.0f)), cn.M(20.0f));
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
