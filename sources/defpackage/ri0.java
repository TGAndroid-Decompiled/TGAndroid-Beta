package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
public final class ri0 extends View {
    public Bitmap a;
    public Bitmap b;
    public Paint c;
    public byte d;
    public int e;
    public qi0 f;

    public int getRating() {
        return this.e;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        Bitmap bitmap;
        Paint paint = this.c;
        for (int i2 = 0; i2 < this.d; i2++) {
            if (i2 < this.e) {
                i = brb.m5;
            } else {
                i = brb.t5;
            }
            paint.setColor(brb.w0(null, i, false));
            if (i2 < this.e) {
                bitmap = this.a;
            } else {
                bitmap = this.b;
            }
            canvas.drawBitmap(bitmap, hm.L(48.0f) * i2, 0.0f, paint);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        byte b = this.d;
        setMeasuredDimension(mk9.y(16.0f, b - 1, hm.L(32.0f) * b), hm.L(32.0f));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        int i2;
        float L = hm.L(-8.0f);
        boolean z = false;
        for (int i3 = 0; i3 < this.d; i3++) {
            if (motionEvent.getX() > L && motionEvent.getX() < hm.L(48.0f) + L && this.e != (i = i3 + 1)) {
                this.e = i;
                qi0 qi0Var = this.f;
                if (qi0Var != null) {
                    View view = ((en0) qi0Var).a;
                    if (i > 0) {
                        z = true;
                    }
                    view.setEnabled(z);
                    TextView textView = (TextView) view;
                    if (i < 4) {
                        i2 = 2131747949;
                    } else {
                        i2 = 2131745336;
                    }
                    textView.setText(nd6.M0(i2, null).toUpperCase());
                }
                invalidate();
                return true;
            }
            L += hm.L(48.0f);
        }
        return true;
    }

    public void setOnRatingChangeListener(qi0 qi0Var) {
        this.f = qi0Var;
    }
}
