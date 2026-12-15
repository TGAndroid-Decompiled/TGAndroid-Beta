package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
public final class k4b extends FrameLayout {
    public final byte a;
    public final Object b;
    public final Object c;

    public k4b(Context context) {
        super(context);
        this.a = (byte) 0;
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        addView(imageView, x2f.d(24, 24.0f, 49, 0.0f, 8.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTypeface(bm.o());
        textView.setTextSize(1, 12.0f);
        textView.setTextColor(-1);
        textView.setGravity(17);
        addView(textView, x2f.d(-1, -2.0f, 49, 4.0f, 35.0f, 4.0f, 0.0f));
    }

    public final void a(int i, CharSequence charSequence, boolean z) {
        ImageView imageView = (ImageView) this.b;
        if (z) {
            bm.O3(imageView, i);
        } else {
            imageView.setImageResource(i);
        }
        ((TextView) this.c).setText(charSequence);
        requestLayout();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 4:
                super.dispatchDraw(canvas);
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        switch (this.a) {
            case 4:
                z0d z0dVar = (z0d) this.c;
                if (view == z0dVar.A0 && z0dVar.G) {
                    int save = canvas.save();
                    canvas.concat(z0dVar.J);
                    boolean drawChild = super.drawChild(canvas, view, j);
                    canvas.restoreToCount(save);
                    return drawChild;
                }
                return super.drawChild(canvas, view, j);
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    @Override
    public final void invalidate() {
        switch (this.a) {
            case 2:
                super.invalidate();
                m7 m7Var = ((p0c) this.c).v0;
                if (m7Var != null) {
                    m7Var.invalidate();
                    return;
                }
                return;
            default:
                super.invalidate();
                return;
        }
    }

    @Override
    public final void onAttachedToWindow() {
        switch (this.a) {
            case 4:
                super.onAttachedToWindow();
                getViewTreeObserver().addOnPreDrawListener((nd) this.b);
                return;
            default:
                super.onAttachedToWindow();
                return;
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        switch (this.a) {
            case 4:
                getViewTreeObserver().removeOnPreDrawListener((nd) this.b);
                super.onDetachedFromWindow();
                return;
            default:
                super.onDetachedFromWindow();
                return;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 1:
                int intrinsicHeight = vxb.c3.getIntrinsicHeight();
                vxb.c3.setBounds(0, 0, getMeasuredWidth(), intrinsicHeight);
                vxb.c3.draw(canvas);
                Paint paint = (Paint) obj;
                paint.setColor(((p0c) obj2).getThemedColor(vxb.De));
                canvas.drawRect(0.0f, intrinsicHeight, getMeasuredWidth(), getMeasuredHeight(), paint);
                return;
            case 2:
                int[] iArr = (int[]) obj;
                p0c p0cVar = (p0c) obj2;
                if (!bm.D) {
                    getLocationInWindow(iArr);
                    float translationY = p0cVar.u0.getTranslationY();
                    int i = iArr[1];
                    if (translationY != i) {
                        p0cVar.u0.setTranslationY(-i);
                        p0cVar.v0.invalidate();
                    }
                    if (SystemClock.elapsedRealtime() < p0cVar.R) {
                        invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                canvas.save();
                evc evcVar = ((fvc) obj2).b;
                canvas.scale(evcVar.getScaleX(), evcVar.getScaleY(), evcVar.getPivotX() + evcVar.getLeft(), evcVar.getPivotY() + evcVar.getTop());
                Drawable drawable = (Drawable) obj;
                drawable.setBounds(evcVar.getLeft() - bm.M(2.0f), evcVar.getTop() - bm.M(2.0f), bm.M(2.0f) + evcVar.getRight(), bm.M(2.0f) + evcVar.getBottom());
                drawable.draw(canvas);
                canvas.restore();
                super.onDraw(canvas);
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z;
        int i3;
        int i4;
        float f;
        boolean z2;
        float f2;
        float f3;
        StaticLayout staticLayout;
        float f4;
        switch (this.a) {
            case 0:
                float f5 = 8.0f;
                int size = View.MeasureSpec.getSize(i) - bm.M(8.0f);
                TextView textView = (TextView) this.c;
                CharSequence text = textView.getText();
                if (size > 0 && !TextUtils.isEmpty(text)) {
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) textView.getLayoutParams();
                    TextPaint textPaint = new TextPaint(textView.getPaint());
                    textPaint.setTextSize(bm.M(12.0f));
                    float measureText = textPaint.measureText(text, 0, text.length());
                    float f6 = size;
                    if (measureText > f6) {
                        textPaint.setTextSize(bm.M(11.0f));
                        String[] split = text.toString().split("\\s+");
                        int length = split.length;
                        int i5 = 0;
                        while (true) {
                            if (i5 < length) {
                                if (textPaint.measureText(split[i5]) > f6) {
                                    staticLayout = null;
                                    z = true;
                                    f4 = 12.0f;
                                    i3 = 2;
                                } else {
                                    i5++;
                                }
                            } else {
                                f4 = 12.0f;
                                z = true;
                                i3 = 2;
                                staticLayout = new StaticLayout(text, textPaint, size, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                            }
                        }
                        if (staticLayout != null && staticLayout.getLineCount() <= i3) {
                            i4 = i3;
                            f = 11.0f;
                        } else {
                            f = Math.max(8.0f, (f6 * f4) / measureText);
                            i4 = z ? 1 : 0;
                        }
                    } else {
                        z = true;
                        i3 = 2;
                        i4 = 1;
                        f = 12.0f;
                    }
                    textView.setTextSize(z ? 1 : 0, f);
                    textView.setMaxLines(i4);
                    if (i4 == z) {
                        z2 = z ? 1 : 0;
                    } else {
                        z2 = false;
                    }
                    textView.setSingleLine(z2);
                    if (i4 == i3) {
                        f2 = 0.85f;
                    } else {
                        f2 = 1.0f;
                    }
                    textView.setLineSpacing(0.0f, f2);
                    if (i4 == i3) {
                        z = false;
                    }
                    textView.setIncludeFontPadding(z);
                    if (i4 == i3) {
                        f3 = 29.0f;
                    } else {
                        f3 = 35.0f;
                    }
                    layoutParams.topMargin = bm.M(f3);
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ((ImageView) this.b).getLayoutParams();
                    if (i4 == i3) {
                        f5 = 4.0f;
                    }
                    layoutParams2.topMargin = bm.M(f5);
                }
                super.onMeasure(i, i2);
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    public k4b(z0d z0dVar, Context context) {
        super(context);
        this.a = (byte) 4;
        this.c = z0dVar;
        this.b = new nd(this, (byte) 10);
    }

    public k4b(p0c p0cVar, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 2:
                this.c = p0cVar;
                super(context);
                this.b = new int[2];
                return;
            default:
                this.c = p0cVar;
                this.b = new Paint();
                return;
        }
    }

    public k4b(fvc fvcVar, Context context, Drawable drawable) {
        super(context);
        this.a = (byte) 3;
        this.c = fvcVar;
        this.b = drawable;
    }
}
