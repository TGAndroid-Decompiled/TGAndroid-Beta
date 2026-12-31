package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.widget.TextView;
public final class o18 extends TextView {
    public boolean a;
    public Drawable b;

    public o18(Context context) {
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
        canvas.translate(0.0f, pm.M(-1.0f));
        super.onDraw(canvas);
        canvas.restore();
        if (this.a) {
            int E = qp8.E(16.0f, getHeight(), 2);
            boolean z = rf6.a0;
            Drawable drawable = this.b;
            if (z) {
                drawable.setBounds(pm.M(7.0f), E, pm.M(23.0f), pm.M(16.0f) + E);
            } else {
                drawable.setBounds(getWidth() - pm.M(23.0f), E, getWidth() - pm.M(7.0f), pm.M(16.0f) + E);
            }
            this.b.draw(canvas);
        }
    }

    public void setCurrent(boolean z) {
        float f;
        this.a = z;
        if (z) {
            float f2 = 12.0f;
            if (rf6.a0) {
                f = 27.0f;
            } else {
                f = 12.0f;
            }
            int M = pm.M(f);
            int M2 = pm.M(6.0f);
            if (!rf6.a0) {
                f2 = 27.0f;
            }
            setPadding(M, M2, pm.M(f2), pm.M(6.0f));
            setBackground(sue.d(0, sue.b(1090519039), pm.M(32.0f)));
        } else {
            setPadding(pm.M(24.0f), pm.M(14.0f), pm.M(24.0f), pm.M(14.0f));
            setBackground(sue.d(0, sue.b(-14145495), 0.0f));
        }
        if (this.a && this.b == null) {
            Drawable drawable = getContext().getDrawable(2131232553);
            this.b = drawable;
            drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        }
        invalidate();
    }
}
