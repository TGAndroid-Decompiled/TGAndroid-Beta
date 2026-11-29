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
public abstract class nd5 extends FrameLayout implements tqb {
    public yoa a;
    public yoa b;
    public ImageView c;
    public ImageView d;
    public byte e;
    public boolean f;
    public int h;
    public byte n;
    public Paint r;

    public final void a(int i, int i2) {
        yoa yoaVar = this.a;
        asb.q(yoaVar);
        ImageView imageView = this.c;
        asb.q(imageView);
        yoaVar.setTextColor(i2);
        yoaVar.setTag(null);
        imageView.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
        imageView.setTag(null);
    }

    public final void b(int i, String str, boolean z) {
        this.a.l(str, false);
        yoa yoaVar = this.b;
        yoaVar.l(null, false);
        ImageView imageView = this.c;
        imageView.setImageResource(i);
        imageView.setVisibility(0);
        yoaVar.setVisibility(8);
        this.d.setVisibility(8);
        imageView.setPadding(0, hm.L(7.0f), 0, 0);
        this.f = z;
        setWillNotDraw(!z);
    }

    public yoa getTextView() {
        return this.a;
    }

    public ImageView getValueImageView() {
        return this.d;
    }

    public yoa getValueTextView() {
        return this.b;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        float L;
        int i;
        ImageView imageView = this.c;
        if (this.f) {
            float f2 = 20.0f;
            if (nd6.a0) {
                L = 0.0f;
            } else {
                if (imageView.getVisibility() == 0) {
                    f = 68.0f;
                } else {
                    f = 20.0f;
                }
                L = hm.L(f);
            }
            float f3 = L;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (nd6.a0) {
                if (imageView.getVisibility() == 0) {
                    f2 = 68.0f;
                }
                i = hm.L(f2);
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
        int L;
        int measuredWidth;
        int measuredWidth2;
        float f2;
        byte b = this.n;
        byte b2 = this.e;
        yoa yoaVar = this.a;
        ImageView imageView = this.d;
        ImageView imageView2 = this.c;
        int i6 = i4 - i2;
        int i7 = i3 - i;
        yoa yoaVar2 = this.b;
        int textHeight = (i6 - yoaVar2.getTextHeight()) / 2;
        if (nd6.a0) {
            i5 = hm.L(b2);
        } else {
            i5 = 0;
        }
        yoaVar2.layout(i5, textHeight, yoaVar2.getMeasuredWidth() + i5, yoaVar2.getMeasuredHeight() + textHeight);
        int textHeight2 = (i6 - yoaVar.getTextHeight()) / 2;
        if (nd6.a0) {
            int measuredWidth3 = getMeasuredWidth() - yoaVar.getMeasuredWidth();
            if (imageView2.getVisibility() == 0) {
                f2 = this.h;
            } else {
                f2 = b2;
            }
            L = measuredWidth3 - hm.L(f2);
        } else {
            if (imageView2.getVisibility() == 0) {
                f = this.h;
            } else {
                f = b2;
            }
            L = hm.L(f);
        }
        yoaVar.layout(L, textHeight2, yoaVar.getMeasuredWidth() + L, yoaVar.getMeasuredHeight() + textHeight2);
        if (imageView2.getVisibility() == 0) {
            int L2 = hm.L(5.0f);
            if (!nd6.a0) {
                measuredWidth2 = hm.L(b);
            } else {
                measuredWidth2 = (i7 - imageView2.getMeasuredWidth()) - hm.L(b);
            }
            imageView2.layout(measuredWidth2, L2, imageView2.getMeasuredWidth() + measuredWidth2, imageView2.getMeasuredHeight() + L2);
        }
        if (imageView.getVisibility() == 0) {
            int measuredHeight = (i6 - imageView.getMeasuredHeight()) / 2;
            if (nd6.a0) {
                measuredWidth = hm.L(23.0f);
            } else {
                measuredWidth = (i7 - imageView.getMeasuredWidth()) - hm.L(23.0f);
            }
            imageView.layout(measuredWidth, measuredHeight, imageView.getMeasuredWidth() + measuredWidth, imageView.getMeasuredHeight() + measuredHeight);
        }
    }

    @Override
    public void onMeasure(int i, int i2) {
        ImageView imageView = this.d;
        int size = View.MeasureSpec.getSize(i);
        int L = hm.L(48.0f);
        yoa yoaVar = this.b;
        byte b = this.e;
        yoaVar.measure(um8.f(b, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(hm.L(20.0f), 1073741824));
        this.a.measure(View.MeasureSpec.makeMeasureSpec((size - hm.L(b + 71)) - yoaVar.getTextWidth(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(hm.L(20.0f), 1073741824));
        ImageView imageView2 = this.c;
        if (imageView2.getVisibility() == 0) {
            imageView2.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(L, Integer.MIN_VALUE));
        }
        if (imageView.getVisibility() == 0) {
            imageView.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(L, Integer.MIN_VALUE));
        }
        setMeasuredDimension(size, hm.L(50.0f) + (this.f ? 1 : 0));
    }

    public void setOffsetFromImage(int i) {
        this.h = i;
    }

    public void setTextColor(int i) {
        yoa yoaVar = this.a;
        asb.q(yoaVar);
        yoaVar.setTextColor(i);
    }

    @Override
    public final void updateColors() {
        try {
            this.r.setColor(brb.w0(null, brb.Xg, false));
            invalidate();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
