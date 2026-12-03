package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.widget.TextView;
public final class k08 extends TextView {
    public boolean a;
    public Drawable b;

    public k08(Context context) {
        super(context);
        setTextColor(-1);
        setTextSize(1, 14.0f);
        setCurrent(false);
        setEllipsize(TextUtils.TruncateAt.END);
        setSingleLine();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        canvas.save();
        canvas.translate(0.0f, pl.M(-1.0f));
        super.onDraw(canvas);
        canvas.restore();
        if (this.a) {
            int D = op8.D(16.0f, getHeight(), 2);
            boolean z = qf6.a0;
            Drawable drawable = this.b;
            if (z) {
                drawable.setBounds(pl.M(7.0f), D, pl.M(23.0f), pl.M(16.0f) + D);
            } else {
                drawable.setBounds(getWidth() - pl.M(23.0f), D, getWidth() - pl.M(7.0f), pl.M(16.0f) + D);
            }
            this.b.draw(canvas);
        }
    }

    public void setCurrent(boolean z) {
        float f;
        this.a = z;
        if (z) {
            float f2 = 12.0f;
            if (qf6.a0) {
                f = 27.0f;
            } else {
                f = 12.0f;
            }
            int M = pl.M(f);
            int M2 = pl.M(6.0f);
            if (!qf6.a0) {
                f2 = 27.0f;
            }
            setPadding(M, M2, pl.M(f2), pl.M(6.0f));
            setBackground(otb.d(0, otb.b(1090519039), pl.M(32.0f)));
        } else {
            setPadding(pl.M(24.0f), pl.M(14.0f), pl.M(24.0f), pl.M(14.0f));
            setBackground(otb.d(0, otb.b(-14145495), 0.0f));
        }
        if (this.a && this.b == null) {
            Drawable drawable = getContext().getDrawable(2131232542);
            this.b = drawable;
            drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        }
        invalidate();
    }
}
