package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.widget.TextView;
public final class s28 extends TextView {
    public boolean a;
    public Drawable b;

    public s28(Context context) {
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
        canvas.translate(0.0f, am.M(-1.0f));
        super.onDraw(canvas);
        canvas.restore();
        if (this.a) {
            int E = zr8.E(16.0f, getHeight(), 2);
            boolean z = jh6.a0;
            Drawable drawable = this.b;
            if (z) {
                drawable.setBounds(am.M(7.0f), E, am.M(23.0f), am.M(16.0f) + E);
            } else {
                drawable.setBounds(getWidth() - am.M(23.0f), E, getWidth() - am.M(7.0f), am.M(16.0f) + E);
            }
            this.b.draw(canvas);
        }
    }

    public void setCurrent(boolean z) {
        float f;
        this.a = z;
        if (z) {
            float f2 = 12.0f;
            if (jh6.a0) {
                f = 27.0f;
            } else {
                f = 12.0f;
            }
            int M = am.M(f);
            int M2 = am.M(6.0f);
            if (!jh6.a0) {
                f2 = 27.0f;
            }
            setPadding(M, M2, am.M(f2), am.M(6.0f));
            setBackground(awb.d(0, awb.b(1090519039), am.M(32.0f)));
        } else {
            setPadding(am.M(24.0f), am.M(14.0f), am.M(24.0f), am.M(14.0f));
            setBackground(awb.d(0, awb.b(-14145495), 0.0f));
        }
        if (this.a && this.b == null) {
            Drawable drawable = getContext().getDrawable(2131232548);
            this.b = drawable;
            drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        }
        invalidate();
    }
}
