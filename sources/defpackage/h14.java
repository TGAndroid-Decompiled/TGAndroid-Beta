package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.text.Layout;
import android.text.TextPaint;
import org.telegram.ui.Components.EditTextBoldCursor;
public class h14 extends EditTextBoldCursor {
    public final Canvas Q1;
    public final TextPaint R1;
    public final Paint S1;
    public Bitmap T1;
    public boolean U1;
    public int V1;
    public float W1;
    public int X1;
    public final h23 Y1;
    public RectF[] Z1;
    public RectF a2;
    public boolean b2;
    public float c2;
    public boolean d2;
    public int[] e2;
    public long f2;
    public int g2;
    public Paint h2;
    private final Path i2;
    public final RectF j2;
    public final RectF k2;

    public h14(Context context) {
        super(context);
        this.Q1 = new Canvas();
        TextPaint textPaint = new TextPaint(1);
        this.R1 = textPaint;
        this.S1 = new Paint(1);
        this.Y1 = new h23();
        this.g2 = Integer.MIN_VALUE;
        this.i2 = new Path();
        this.j2 = new RectF();
        this.k2 = new RectF();
        this.V1 = 0;
        setInputType(getInputType() | 655360);
        this.U1 = true;
        this.b2 = true;
        setFrameRoundRadius(cn.M(16.0f));
        textPaint.setStyle(Paint.Style.FILL_AND_STROKE);
    }

    private void setFrameRoundRadius(float f) {
        if (Math.abs(this.c2 - f) > 0.1f) {
            this.c2 = f;
            this.S1.setPathEffect(new CornerPathEffect(f));
        }
    }

    public final boolean B(long j) {
        this.f2 = j;
        if (this.e2 == null) {
            return false;
        }
        int C = C(j);
        if (C < 0) {
            C = -1;
        } else if (j - this.e2[(C << 2) + 2] < 240) {
            C = -2;
        }
        if (C == this.g2 && C != -2) {
            return false;
        }
        this.g2 = C;
        invalidate();
        return true;
    }

    public final int C(long j) {
        int i;
        int i2 = -1;
        int i3 = 0;
        while (true) {
            int i4 = i3;
            i = i2;
            i2 = i4;
            int i5 = i2 << 2;
            int i6 = i5 + 3;
            int[] iArr = this.e2;
            if (i6 >= iArr.length || iArr[i5 + 2] > j) {
                break;
            }
            i3 = i2 + 1;
        }
        return i;
    }

    public final boolean D(Layout layout, int i, RectF rectF) {
        int[] iArr = this.e2;
        int i2 = i << 2;
        int i3 = iArr[i2];
        int i4 = iArr[i2 + 1];
        if (i3 >= 0 && i3 < i4 && i4 <= layout.getText().length()) {
            this.i2.rewind();
            layout.getSelectionPath(i3, i4, this.i2);
            this.i2.computeBounds(rectF, false);
            if (!rectF.isEmpty()) {
                Paint.FontMetrics fontMetrics = getPaint().getFontMetrics();
                float lineBaseline = layout.getLineBaseline(layout.getLineForOffset(i3));
                float textSize = getTextSize() * 0.14f;
                rectF.set(rectF.left - textSize, ((fontMetrics.ascent * 0.86f) + lineBaseline) - textSize, rectF.right + textSize, ax2.i(fontMetrics.descent, 0.9f, lineBaseline, textSize));
                return true;
            }
        }
        return false;
    }

    @Override
    public final void onDraw(android.graphics.Canvas r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h14.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        if (i != i3) {
            this.b2 = true;
            invalidate();
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i > 0 && i2 > 0) {
            this.U1 = true;
            this.b2 = true;
            Bitmap bitmap = this.T1;
            if (bitmap != null) {
                bitmap.recycle();
            }
            this.T1 = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
            return;
        }
        this.T1 = null;
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        this.U1 = true;
        this.b2 = true;
    }

    public void setFrameColor(int i) {
        int i2 = this.X1;
        if (i2 == 0 && i != 0) {
            setPadding(cn.M(19.0f), cn.M(7.0f), cn.M(19.0f), cn.M(7.0f));
            setCursorColor(-1);
        } else if (i2 != 0 && i == 0) {
            setPadding(cn.M(7.0f), cn.M(7.0f), cn.M(7.0f), cn.M(7.0f));
            setCursorColor(-1);
        }
        this.X1 = i;
        if (i != 0) {
            float B = cn.B(i);
            if (B == 0.0f) {
                B = Color.red(this.X1) / 255.0f;
            }
            if (B > 0.87d) {
                setTextColor(-16777216);
            } else {
                setTextColor(-1);
            }
            this.b2 = true;
        }
        this.U1 = true;
        invalidate();
    }

    @Override
    public void setGravity(int i) {
        super.setGravity(i);
        this.U1 = true;
        this.b2 = true;
        invalidate();
    }

    public void setSpokenWords(int[] iArr) {
        if (this.e2 == iArr) {
            return;
        }
        this.e2 = iArr;
        this.g2 = Integer.MIN_VALUE;
        invalidate();
    }

    public void setStrokeColor(int i) {
        this.V1 = i;
        this.U1 = true;
        invalidate();
    }

    public void setStrokeWidth(float f) {
        this.W1 = f;
        this.U1 = true;
        invalidate();
    }

    public void setTallFrame(boolean z) {
        if (this.d2 == z) {
            return;
        }
        this.d2 = z;
        this.b2 = true;
        invalidate();
    }
}
