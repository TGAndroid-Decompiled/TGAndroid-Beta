package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.widget.TextView;
public final class dc8 extends TextView {
    public boolean a;
    public Drawable b;

    public dc8(Context context) {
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
        canvas.translate(0.0f, cn.M(-1.0f));
        super.onDraw(canvas);
        canvas.restore();
        if (this.a) {
            int E = j19.E(16.0f, getHeight(), 2);
            boolean z = xo6.a0;
            Drawable drawable = this.b;
            if (z) {
                drawable.setBounds(cn.M(7.0f), E, cn.M(23.0f), cn.M(16.0f) + E);
            } else {
                drawable.setBounds(getWidth() - cn.M(23.0f), E, getWidth() - cn.M(7.0f), cn.M(16.0f) + E);
            }
            this.b.draw(canvas);
        }
    }

    public void setCurrent(boolean z) {
        float f;
        this.a = z;
        if (z) {
            float f2 = 12.0f;
            if (xo6.a0) {
                f = 27.0f;
            } else {
                f = 12.0f;
            }
            int M = cn.M(f);
            int M2 = cn.M(6.0f);
            if (!xo6.a0) {
                f2 = 27.0f;
            }
            setPadding(M, M2, cn.M(f2), cn.M(6.0f));
            setBackground(d8c.d(0, d8c.b(1090519039), cn.M(32.0f)));
        } else {
            setPadding(cn.M(24.0f), cn.M(14.0f), cn.M(24.0f), cn.M(14.0f));
            setBackground(d8c.d(0, d8c.b(-14145495), 0.0f));
        }
        if (this.a && this.b == null) {
            Drawable drawable = getContext().getDrawable(2131232553);
            this.b = drawable;
            drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        }
        invalidate();
    }
}
