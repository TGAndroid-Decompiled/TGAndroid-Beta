package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
public final class qj0 extends View {
    public Bitmap a;
    public Bitmap b;
    public Paint c;
    public byte d;
    public int e;
    public pj0 f;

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
                i = aje.g5;
            } else {
                i = aje.n5;
            }
            paint.setColor(aje.v0(null, i, false));
            if (i2 < this.e) {
                bitmap = this.a;
            } else {
                bitmap = this.b;
            }
            canvas.drawBitmap(bitmap, nm.M(48.0f) * i2, 0.0f, paint);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        byte b = this.d;
        setMeasuredDimension(g59.x(16.0f, b - 1, nm.M(32.0f) * b), nm.M(32.0f));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        int i2;
        float M = nm.M(-8.0f);
        boolean z = false;
        for (int i3 = 0; i3 < this.d; i3++) {
            if (motionEvent.getX() > M && motionEvent.getX() < nm.M(48.0f) + M && this.e != (i = i3 + 1)) {
                this.e = i;
                pj0 pj0Var = this.f;
                if (pj0Var != null) {
                    View view = ((eo0) pj0Var).a;
                    if (i > 0) {
                        z = true;
                    }
                    view.setEnabled(z);
                    TextView textView = (TextView) view;
                    if (i < 4) {
                        i2 = 2131747819;
                    } else {
                        i2 = 2131745196;
                    }
                    textView.setText(ki6.M0(i2, null).toUpperCase());
                }
                invalidate();
                return true;
            }
            M += nm.M(48.0f);
        }
        return true;
    }

    public void setOnRatingChangeListener(pj0 pj0Var) {
        this.f = pj0Var;
    }
}
