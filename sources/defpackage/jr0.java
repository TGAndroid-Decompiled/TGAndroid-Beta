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
public final class jr0 extends Drawable {
    public final RectF a = new RectF();
    public final int b;
    public final krd c;
    public final gra d;
    public final eod e;
    public final eod f;
    public final Drawable g;
    public final Drawable h;
    public int i;
    public int j;
    public final Paint k;
    public int l;

    public jr0(Context context, int i, krd krdVar, gra graVar) {
        Paint paint = new Paint(1);
        this.k = paint;
        this.b = i;
        this.c = krdVar;
        this.d = graVar;
        eod eodVar = new eod(qo6.M0(2131753023, null), 14.0f, an.o());
        this.e = eodVar;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        eodVar.a();
        eod eodVar2 = new eod("", 13.0f, null);
        this.f = eodVar2;
        eodVar2.l(4);
        eodVar2.a();
        this.g = context.getResources().getDrawable(2131231183).mutate();
        Drawable e = w50.e(context, 2131230875);
        this.h = e;
        e.setAlpha(153);
        paint.setColor(-16777216);
        paint.setAlpha(30);
    }

    @Override
    public final void draw(Canvas canvas) {
        int i;
        int i2;
        krd krdVar = this.c;
        if (ord.h1(krdVar)) {
            int u0 = ord.u0(ord.za, krdVar);
            i = ord.u0(ord.Aa, krdVar);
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
        canvas.drawRoundRect(rectF, an.M(16.0f), an.M(16.0f), b);
        canvas.save();
        canvas.translate(0.0f, rectF.top + an.M(17.0f));
        canvas.drawCircle(rectF.centerX(), an.M(35.0f), an.M(35.0f), this.k);
        int centerX = (int) (rectF.centerX() - an.M(20.0f));
        int M = an.M(15.0f);
        drawable2.setBounds(centerX, M, an.M(40.0f) + centerX, an.M(40.0f) + M);
        drawable2.draw(canvas);
        canvas.translate(0.0f, an.M(70.0f));
        canvas.translate(0.0f, an.M(14.0f));
        float centerX2 = rectF.centerX();
        eod eodVar = this.e;
        this.e.c(centerX2 - (eodVar.j() / 2.0f), eodVar.h() / 2.0f, 1.0f, i2, canvas);
        canvas.translate(0.0f, eodVar.h());
        canvas.translate(0.0f, an.M(4.0f));
        float centerX3 = rectF.centerX();
        eod eodVar2 = this.f;
        this.f.c(centerX3 - (eodVar2.j() / 2.0f), 0.0f, 1.0f, i2, canvas);
        canvas.translate(0.0f, eodVar2.h());
        canvas.translate(0.0f, an.M(2.0f));
        drawable.setBounds((int) (rectF.centerX() - an.M(10.0f)), 0, (int) (rectF.centerX() + an.M(10.0f)), an.M(20.0f));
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
