package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class ey0 extends FrameLayout {
    public final nm a;
    public final ImageView b;
    public final ImageView c;
    public final byte d;
    public boolean e;
    public boolean f;

    public ey0(int i, rtb rtbVar, Context context) {
        super(context);
        int i2;
        int i3;
        this.f = false;
        this.d = i;
        if (i != 4) {
            setBackgroundDrawable(wtb.K0(rtbVar, false));
        }
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        uub.s(imageView, wtb.J5, rtbVar, PorterDuff.Mode.MULTIPLY);
        if (of6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        addView(imageView, sye.e(56, 48, i2 | 16));
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setScaleType(scaleType);
        uub.s(imageView2, wtb.h7, rtbVar, PorterDuff.Mode.SRC_IN);
        if (of6.a0) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        addView(imageView2, sye.e(56, 48, i3 | 16));
        nm nmVar = new nm(context);
        this.a = nmVar;
        nmVar.setLines(1);
        nmVar.setSingleLine(true);
        nmVar.setGravity(1);
        nmVar.setEllipsize(TextUtils.TruncateAt.END);
        if (i != 0 && i != 4) {
            if (i == 1) {
                nmVar.setGravity(17);
                uub.X(nmVar, wtb.j5, rtbVar);
                nmVar.setTextSize(1, 14.0f);
                nmVar.setTypeface(ol.o());
                addView(nmVar, sye.c(-1.0f, -1));
                return;
            } else if (i == 2) {
                nmVar.setGravity(17);
                uub.X(nmVar, wtb.Ji, rtbVar);
                nmVar.setTextSize(1, 14.0f);
                nmVar.setTypeface(ol.o());
                nmVar.setBackground(ntb.e(wtb.v0(wtb.Fi, rtbVar), 6.0f));
                addView(nmVar, sye.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
                return;
            } else {
                return;
            }
        }
        uub.X(nmVar, wtb.j5, rtbVar);
        nmVar.setTextSize(1, 16.0f);
        addView(nmVar, sye.e(-2, -2, (of6.a0 ? 5 : 3) | 16));
    }

    public final void a(CharSequence charSequence, int i, Drawable drawable, boolean z) {
        float f;
        float f2;
        int M;
        int i2;
        float f3;
        nm nmVar = this.a;
        nmVar.setText(charSequence);
        float f4 = 16.0f;
        float f5 = 21.0f;
        ImageView imageView = this.b;
        if (i == 0 && drawable == null) {
            imageView.setVisibility(4);
            if (z) {
                f3 = 21.0f;
            } else {
                f3 = 16.0f;
            }
            int M2 = ol.M(f3);
            if (z) {
                f4 = 21.0f;
            }
            nmVar.setPadding(M2, 0, ol.M(f4), 0);
            return;
        }
        if (drawable != null) {
            imageView.setImageDrawable(drawable);
        } else {
            imageView.setImageResource(i);
        }
        imageView.setVisibility(0);
        boolean z2 = of6.a0;
        if (z) {
            if (z2) {
                f2 = 21.0f;
            } else {
                f2 = 72.0f;
            }
            int M3 = ol.M(f2);
            if (of6.a0) {
                f5 = 72.0f;
            }
            nmVar.setPadding(M3, 0, ol.M(f5), 0);
            if (of6.a0) {
                M = 0;
            } else {
                M = ol.M(5.0f);
            }
            if (of6.a0) {
                i2 = ol.M(5.0f);
            } else {
                i2 = 5;
            }
            imageView.setPadding(M, 0, i2, 0);
            return;
        }
        if (z2) {
            f = 16.0f;
        } else {
            f = 72.0f;
        }
        int M4 = ol.M(f);
        if (of6.a0) {
            f4 = 72.0f;
        }
        nmVar.setPadding(M4, 0, ol.M(f4), 0);
        imageView.setPadding(0, 0, 0, 0);
    }

    public ImageView getImageView() {
        return this.b;
    }

    public nm getTextView() {
        return this.a;
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.f) {
            accessibilityNodeInfo.setSelected(true);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        byte b = this.d;
        if (b == 2) {
            i3 = 80;
        } else {
            i3 = 48;
        }
        if (b == 0) {
            i = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824);
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ol.M(i3), 1073741824));
    }

    public void setChecked(boolean z) {
        int i;
        this.e = z;
        if (z) {
            i = 2131231009;
        } else {
            i = 0;
        }
        this.c.setImageResource(i);
    }

    public void setGravity(int i) {
        this.a.setGravity(i);
    }

    public void setIconColor(int i) {
        this.b.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
    }

    public void setTextColor(int i) {
        this.a.setTextColor(i);
    }
}
