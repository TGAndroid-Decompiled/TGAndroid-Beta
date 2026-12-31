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
public final class dq0 extends Drawable {
    public final RectF a = new RectF();
    public final int b;
    public final wue c;
    public final qca d;
    public final ore e;
    public final ore f;
    public final Drawable g;
    public final Drawable h;
    public int i;
    public int j;
    public final Paint k;
    public int l;

    public dq0(Context context, int i, wue wueVar, qca qcaVar) {
        Paint paint = new Paint(1);
        this.k = paint;
        this.b = i;
        this.c = wueVar;
        this.d = qcaVar;
        ore oreVar = new ore(rf6.M0(2131753023, null), 14.0f, pm.o());
        this.e = oreVar;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        oreVar.a();
        ore oreVar2 = new ore("", 13.0f, null);
        this.f = oreVar2;
        oreVar2.l(4);
        oreVar2.a();
        this.g = context.getResources().getDrawable(2131231183).mutate();
        Drawable e = c50.e(context, 2131230875);
        this.h = e;
        e.setAlpha(153);
        paint.setColor(-16777216);
        paint.setAlpha(30);
    }

    @Override
    public final void draw(Canvas canvas) {
        int i;
        int i2;
        wue wueVar = this.c;
        if (ave.h1(wueVar)) {
            int u0 = ave.u0(ave.za, wueVar);
            i = ave.u0(ave.Aa, wueVar);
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
        canvas.drawRoundRect(rectF, pm.M(16.0f), pm.M(16.0f), b);
        canvas.save();
        canvas.translate(0.0f, rectF.top + pm.M(17.0f));
        canvas.drawCircle(rectF.centerX(), pm.M(35.0f), pm.M(35.0f), this.k);
        int centerX = (int) (rectF.centerX() - pm.M(20.0f));
        int M = pm.M(15.0f);
        drawable2.setBounds(centerX, M, pm.M(40.0f) + centerX, pm.M(40.0f) + M);
        drawable2.draw(canvas);
        canvas.translate(0.0f, pm.M(70.0f));
        canvas.translate(0.0f, pm.M(14.0f));
        float centerX2 = rectF.centerX();
        ore oreVar = this.e;
        this.e.c(centerX2 - (oreVar.j() / 2.0f), oreVar.h() / 2.0f, 1.0f, i2, canvas);
        canvas.translate(0.0f, oreVar.h());
        canvas.translate(0.0f, pm.M(4.0f));
        float centerX3 = rectF.centerX();
        ore oreVar2 = this.f;
        this.f.c(centerX3 - (oreVar2.j() / 2.0f), 0.0f, 1.0f, i2, canvas);
        canvas.translate(0.0f, oreVar2.h());
        canvas.translate(0.0f, pm.M(2.0f));
        drawable.setBounds((int) (rectF.centerX() - pm.M(10.0f)), 0, (int) (rectF.centerX() + pm.M(10.0f)), pm.M(20.0f));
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
