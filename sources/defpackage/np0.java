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
public final class np0 extends Drawable {
    public final RectF a = new RectF();
    public final int b;
    public final stb c;
    public final nqb d;
    public final nqb e;
    public final Drawable f;
    public final Drawable g;
    public int h;
    public int i;
    public final Paint j;
    public int k;

    public np0(int i, stb stbVar, Context context) {
        Paint paint = new Paint(1);
        this.j = paint;
        this.b = i;
        this.c = stbVar;
        nqb nqbVar = new nqb(qf6.M0(2131753053, null), 14.0f, pl.o());
        this.d = nqbVar;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        nqbVar.a();
        nqb nqbVar2 = new nqb("", 13.0f, null);
        this.e = nqbVar2;
        nqbVar2.l(4);
        nqbVar2.a();
        this.f = context.getResources().getDrawable(2131231182).mutate();
        Drawable e = a10.e(context, 2131230874);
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
        stb stbVar = this.c;
        if (wtb.g1(stbVar)) {
            int v0 = wtb.v0(wtb.Fa, stbVar);
            i = wtb.v0(wtb.Ga, stbVar);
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
        Paint U0 = wtb.U0("paintChatActionBackground", stbVar);
        RectF rectF = this.a;
        canvas.drawRoundRect(rectF, pl.M(16.0f), pl.M(16.0f), U0);
        if (stbVar != null) {
            b1 = stbVar.h();
        } else {
            b1 = wtb.b1();
        }
        if (b1) {
            canvas.drawRoundRect(rectF, pl.M(16.0f), pl.M(16.0f), wtb.U0("paintChatActionBackgroundDarken", stbVar));
        }
        canvas.save();
        canvas.translate(0.0f, rectF.top + pl.M(17.0f));
        canvas.drawCircle(rectF.centerX(), pl.M(35.0f), pl.M(35.0f), this.j);
        int centerX = (int) (rectF.centerX() - pl.M(20.0f));
        int M = pl.M(15.0f);
        drawable2.setBounds(centerX, M, pl.M(40.0f) + centerX, pl.M(40.0f) + M);
        drawable2.draw(canvas);
        canvas.translate(0.0f, pl.M(70.0f));
        canvas.translate(0.0f, pl.M(14.0f));
        float centerX2 = rectF.centerX();
        nqb nqbVar = this.d;
        this.d.c(centerX2 - (nqbVar.j() / 2.0f), nqbVar.h() / 2.0f, 1.0f, i2, canvas);
        canvas.translate(0.0f, nqbVar.h());
        canvas.translate(0.0f, pl.M(4.0f));
        float centerX3 = rectF.centerX();
        nqb nqbVar2 = this.e;
        this.e.c(centerX3 - (nqbVar2.j() / 2.0f), 0.0f, 1.0f, i2, canvas);
        canvas.translate(0.0f, nqbVar2.h());
        canvas.translate(0.0f, pl.M(2.0f));
        drawable.setBounds((int) (rectF.centerX() - pl.M(10.0f)), 0, (int) (rectF.centerX() + pl.M(10.0f)), pl.M(20.0f));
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
