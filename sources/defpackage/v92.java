package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
public final class v92 extends hn {
    public final Bitmap a;

    public v92(w92 w92Var) {
        super(-1L, (Paint.FontMetricsInt) null);
        Bitmap createBitmap = Bitmap.createBitmap(hm.L(24.0f), hm.L(24.0f), Bitmap.Config.ARGB_8888);
        this.a = createBitmap;
        Drawable mutate = w92Var.getParentActivity().getResources().getDrawable(2131232776).mutate();
        mutate.setBounds(0, 0, hm.L(24.0f), hm.L(24.0f));
        mutate.draw(new Canvas(createBitmap));
    }

    @Override
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        super.draw(canvas, charSequence, i, i2, f, i3, i4, i5, paint);
        canvas.save();
        canvas.translate(f, ((i3 + i5) / 2.0f) - hm.L(12.0f));
        float f2 = this.extraScale;
        canvas.scale(f2, f2, f + hm.L(12.0f), hm.L(12.0f));
        canvas.drawBitmap(this.a, 0.0f, 0.0f, (Paint) null);
        canvas.restore();
    }

    @Override
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        return hm.L(5.0f) + super.getSize(paint, charSequence, i, i2, fontMetricsInt);
    }
}
