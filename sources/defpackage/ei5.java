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
public abstract class ei5 extends FrameLayout implements xxb {
    public wva a;
    public wva b;
    public ImageView c;
    public ImageView d;
    public byte e;
    public boolean f;
    public int h;
    public byte n;
    public Paint r;

    public final void a(int i, int i2) {
        wva wvaVar = this.a;
        gzb.q(wvaVar);
        ImageView imageView = this.c;
        gzb.q(imageView);
        wvaVar.setTextColor(i2);
        wvaVar.setTag(null);
        imageView.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
        imageView.setTag(null);
    }

    public final void b(int i, String str, boolean z) {
        this.a.l(str, false);
        wva wvaVar = this.b;
        wvaVar.l(null, false);
        ImageView imageView = this.c;
        imageView.setImageResource(i);
        imageView.setVisibility(0);
        wvaVar.setVisibility(8);
        this.d.setVisibility(8);
        imageView.setPadding(0, bm.M(7.0f), 0, 0);
        this.f = z;
        setWillNotDraw(!z);
    }

    public wva getTextView() {
        return this.a;
    }

    public ImageView getValueImageView() {
        return this.d;
    }

    public wva getValueTextView() {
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
            if (ii6.a0) {
                M = 0.0f;
            } else {
                if (imageView.getVisibility() == 0) {
                    f = 68.0f;
                } else {
                    f = 20.0f;
                }
                M = bm.M(f);
            }
            float f3 = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (ii6.a0) {
                if (imageView.getVisibility() == 0) {
                    f2 = 68.0f;
                }
                i = bm.M(f2);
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
        wva wvaVar = this.a;
        ImageView imageView = this.d;
        ImageView imageView2 = this.c;
        int i6 = i4 - i2;
        int i7 = i3 - i;
        wva wvaVar2 = this.b;
        int textHeight = (i6 - wvaVar2.getTextHeight()) / 2;
        if (ii6.a0) {
            i5 = bm.M(b2);
        } else {
            i5 = 0;
        }
        wvaVar2.layout(i5, textHeight, wvaVar2.getMeasuredWidth() + i5, wvaVar2.getMeasuredHeight() + textHeight);
        int textHeight2 = (i6 - wvaVar.getTextHeight()) / 2;
        if (ii6.a0) {
            int measuredWidth3 = getMeasuredWidth() - wvaVar.getMeasuredWidth();
            if (imageView2.getVisibility() == 0) {
                f2 = this.h;
            } else {
                f2 = b2;
            }
            M = measuredWidth3 - bm.M(f2);
        } else {
            if (imageView2.getVisibility() == 0) {
                f = this.h;
            } else {
                f = b2;
            }
            M = bm.M(f);
        }
        wvaVar.layout(M, textHeight2, wvaVar.getMeasuredWidth() + M, wvaVar.getMeasuredHeight() + textHeight2);
        if (imageView2.getVisibility() == 0) {
            int M2 = bm.M(5.0f);
            if (!ii6.a0) {
                measuredWidth2 = bm.M(b);
            } else {
                measuredWidth2 = (i7 - imageView2.getMeasuredWidth()) - bm.M(b);
            }
            imageView2.layout(measuredWidth2, M2, imageView2.getMeasuredWidth() + measuredWidth2, imageView2.getMeasuredHeight() + M2);
        }
        if (imageView.getVisibility() == 0) {
            int measuredHeight = (i6 - imageView.getMeasuredHeight()) / 2;
            if (ii6.a0) {
                measuredWidth = bm.M(23.0f);
            } else {
                measuredWidth = (i7 - imageView.getMeasuredWidth()) - bm.M(23.0f);
            }
            imageView.layout(measuredWidth, measuredHeight, imageView.getMeasuredWidth() + measuredWidth, imageView.getMeasuredHeight() + measuredHeight);
        }
    }

    @Override
    public void onMeasure(int i, int i2) {
        ImageView imageView = this.d;
        int size = View.MeasureSpec.getSize(i);
        int M = bm.M(48.0f);
        wva wvaVar = this.b;
        byte b = this.e;
        wvaVar.measure(dt8.f(b, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), 1073741824));
        this.a.measure(View.MeasureSpec.makeMeasureSpec((size - bm.M(b + 71)) - wvaVar.getTextWidth(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), 1073741824));
        ImageView imageView2 = this.c;
        if (imageView2.getVisibility() == 0) {
            imageView2.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(M, Integer.MIN_VALUE));
        }
        if (imageView.getVisibility() == 0) {
            imageView.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(M, Integer.MIN_VALUE));
        }
        setMeasuredDimension(size, bm.M(50.0f) + (this.f ? 1 : 0));
    }

    public void setOffsetFromImage(int i) {
        this.h = i;
    }

    public void setTextColor(int i) {
        wva wvaVar = this.a;
        gzb.q(wvaVar);
        wvaVar.setTextColor(i);
    }

    @Override
    public final void updateColors() {
        try {
            this.r.setColor(eyb.v0(null, eyb.Pg, false));
            invalidate();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
