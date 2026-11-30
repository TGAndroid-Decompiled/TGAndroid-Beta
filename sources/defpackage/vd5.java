package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
public abstract class vd5 extends FrameLayout implements qrb {
    public xpa a;
    public xpa b;
    public ImageView c;
    public ImageView d;
    public byte e;
    public boolean f;
    public int h;
    public byte n;
    public Paint r;

    public final void a(int i, int i2) {
        xpa xpaVar = this.a;
        vsb.q(xpaVar);
        ImageView imageView = this.c;
        vsb.q(imageView);
        xpaVar.setTextColor(i2);
        xpaVar.setTag(null);
        imageView.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
        imageView.setTag(null);
    }

    public final void b(int i, String str, boolean z) {
        this.a.l(str, false);
        xpa xpaVar = this.b;
        xpaVar.l(null, false);
        ImageView imageView = this.c;
        imageView.setImageResource(i);
        imageView.setVisibility(0);
        xpaVar.setVisibility(8);
        this.d.setVisibility(8);
        imageView.setPadding(0, hl.M(7.0f), 0, 0);
        this.f = z;
        setWillNotDraw(!z);
    }

    public xpa getTextView() {
        return this.a;
    }

    public ImageView getValueImageView() {
        return this.d;
    }

    public xpa getValueTextView() {
        return this.b;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        float M;
        int i;
        ImageView imageView = this.c;
        if (this.f) {
            float f2 = 20.0f;
            if (xd6.a0) {
                M = 0.0f;
            } else {
                if (imageView.getVisibility() == 0) {
                    f = 68.0f;
                } else {
                    f = 20.0f;
                }
                M = hl.M(f);
            }
            float f3 = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (xd6.a0) {
                if (imageView.getVisibility() == 0) {
                    f2 = 68.0f;
                }
                i = hl.M(f2);
            } else {
                i = 0;
            }
            canvas.drawLine(f3, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, this.r);
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        CharSequence text = this.a.getText();
        if (!TextUtils.isEmpty(text)) {
            CharSequence text2 = this.b.getText();
            if (!TextUtils.isEmpty(text2)) {
                accessibilityNodeInfo.setText(((Object) text) + ": " + ((Object) text2));
                return;
            }
            accessibilityNodeInfo.setText(text);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        float f;
        int M;
        int measuredWidth;
        int measuredWidth2;
        float f2;
        byte b = this.n;
        byte b2 = this.e;
        xpa xpaVar = this.a;
        ImageView imageView = this.d;
        ImageView imageView2 = this.c;
        int i6 = i4 - i2;
        int i7 = i3 - i;
        xpa xpaVar2 = this.b;
        int textHeight = (i6 - xpaVar2.getTextHeight()) / 2;
        if (xd6.a0) {
            i5 = hl.M(b2);
        } else {
            i5 = 0;
        }
        xpaVar2.layout(i5, textHeight, xpaVar2.getMeasuredWidth() + i5, xpaVar2.getMeasuredHeight() + textHeight);
        int textHeight2 = (i6 - xpaVar.getTextHeight()) / 2;
        if (xd6.a0) {
            int measuredWidth3 = getMeasuredWidth() - xpaVar.getMeasuredWidth();
            if (imageView2.getVisibility() == 0) {
                f2 = this.h;
            } else {
                f2 = b2;
            }
            M = measuredWidth3 - hl.M(f2);
        } else {
            if (imageView2.getVisibility() == 0) {
                f = this.h;
            } else {
                f = b2;
            }
            M = hl.M(f);
        }
        xpaVar.layout(M, textHeight2, xpaVar.getMeasuredWidth() + M, xpaVar.getMeasuredHeight() + textHeight2);
        if (imageView2.getVisibility() == 0) {
            int M2 = hl.M(5.0f);
            if (!xd6.a0) {
                measuredWidth2 = hl.M(b);
            } else {
                measuredWidth2 = (i7 - imageView2.getMeasuredWidth()) - hl.M(b);
            }
            imageView2.layout(measuredWidth2, M2, imageView2.getMeasuredWidth() + measuredWidth2, imageView2.getMeasuredHeight() + M2);
        }
        if (imageView.getVisibility() == 0) {
            int measuredHeight = (i6 - imageView.getMeasuredHeight()) / 2;
            if (xd6.a0) {
                measuredWidth = hl.M(23.0f);
            } else {
                measuredWidth = (i7 - imageView.getMeasuredWidth()) - hl.M(23.0f);
            }
            imageView.layout(measuredWidth, measuredHeight, imageView.getMeasuredWidth() + measuredWidth, imageView.getMeasuredHeight() + measuredHeight);
        }
    }

    @Override
    public void onMeasure(int i, int i2) {
        ImageView imageView = this.d;
        int size = View.MeasureSpec.getSize(i);
        int M = hl.M(48.0f);
        xpa xpaVar = this.b;
        byte b = this.e;
        xpaVar.measure(tn8.f(b, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(hl.M(20.0f), 1073741824));
        this.a.measure(View.MeasureSpec.makeMeasureSpec((size - hl.M(b + 71)) - xpaVar.getTextWidth(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(hl.M(20.0f), 1073741824));
        ImageView imageView2 = this.c;
        if (imageView2.getVisibility() == 0) {
            imageView2.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(M, Integer.MIN_VALUE));
        }
        if (imageView.getVisibility() == 0) {
            imageView.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(M, Integer.MIN_VALUE));
        }
        setMeasuredDimension(size, hl.M(50.0f) + (this.f ? 1 : 0));
    }

    public void setOffsetFromImage(int i) {
        this.h = i;
    }

    public void setTextColor(int i) {
        xpa xpaVar = this.a;
        vsb.q(xpaVar);
        xpaVar.setTextColor(i);
    }

    @Override
    public final void updateColors() {
        try {
            this.r.setColor(xrb.w0(null, xrb.Xg, false));
            invalidate();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
