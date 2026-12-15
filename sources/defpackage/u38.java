package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.widget.TextView;
public final class u38 extends TextView {
    public boolean a;
    public Drawable b;

    public u38(Context context) {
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
        canvas.translate(0.0f, bm.M(-1.0f));
        super.onDraw(canvas);
        canvas.restore();
        if (this.a) {
            int E = zs8.E(16.0f, getHeight(), 2);
            boolean z = fi6.a0;
            Drawable drawable = this.b;
            if (z) {
                drawable.setBounds(bm.M(7.0f), E, bm.M(23.0f), bm.M(16.0f) + E);
            } else {
                drawable.setBounds(getWidth() - bm.M(23.0f), E, getWidth() - bm.M(7.0f), bm.M(16.0f) + E);
            }
            this.b.draw(canvas);
        }
    }

    public void setCurrent(boolean z) {
        float f;
        this.a = z;
        if (z) {
            float f2 = 12.0f;
            if (fi6.a0) {
                f = 27.0f;
            } else {
                f = 12.0f;
            }
            int M = bm.M(f);
            int M2 = bm.M(6.0f);
            if (!fi6.a0) {
                f2 = 27.0f;
            }
            setPadding(M, M2, bm.M(f2), bm.M(6.0f));
            setBackground(nxb.d(0, nxb.b(1090519039), bm.M(32.0f)));
        } else {
            setPadding(bm.M(24.0f), bm.M(14.0f), bm.M(24.0f), bm.M(14.0f));
            setBackground(nxb.d(0, nxb.b(-14145495), 0.0f));
        }
        if (this.a && this.b == null) {
            Drawable drawable = getContext().getDrawable(2131232548);
            this.b = drawable;
            drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        }
        invalidate();
    }
}
