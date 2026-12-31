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
public final class my0 extends FrameLayout {
    public final on a;
    public final ImageView b;
    public final ImageView c;
    public final byte d;
    public boolean e;
    public boolean f;

    public my0(int i, wue wueVar, Context context) {
        super(context);
        int i2;
        int i3;
        this.f = false;
        this.d = i;
        if (i != 4) {
            setBackgroundDrawable(ave.K0(wueVar, false));
        }
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        bwe.s(imageView, ave.D5, wueVar, PorterDuff.Mode.MULTIPLY);
        if (rf6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        addView(imageView, g2i.e(56, 48, i2 | 16));
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setScaleType(scaleType);
        bwe.s(imageView2, ave.b7, wueVar, PorterDuff.Mode.SRC_IN);
        if (rf6.a0) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        addView(imageView2, g2i.e(56, 48, i3 | 16));
        on onVar = new on(context);
        this.a = onVar;
        onVar.setLines(1);
        onVar.setSingleLine(true);
        onVar.setGravity(1);
        onVar.setEllipsize(TextUtils.TruncateAt.END);
        if (i != 0 && i != 4) {
            if (i == 1) {
                onVar.setGravity(17);
                bwe.X(onVar, ave.d5, wueVar);
                onVar.setTextSize(1, 14.0f);
                onVar.setTypeface(pm.o());
                addView(onVar, g2i.c(-1.0f, -1));
                return;
            } else if (i == 2) {
                onVar.setGravity(17);
                bwe.X(onVar, ave.Bi, wueVar);
                onVar.setTextSize(1, 14.0f);
                onVar.setTypeface(pm.o());
                onVar.setBackground(sue.e(ave.u0(ave.xi, wueVar), 6.0f));
                addView(onVar, g2i.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
                return;
            } else {
                return;
            }
        }
        bwe.X(onVar, ave.d5, wueVar);
        onVar.setTextSize(1, 16.0f);
        addView(onVar, g2i.e(-2, -2, (rf6.a0 ? 5 : 3) | 16));
    }

    public final void a(CharSequence charSequence, int i, Drawable drawable, boolean z) {
        float f;
        float f2;
        int M;
        int i2;
        float f3;
        on onVar = this.a;
        onVar.setText(charSequence);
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
            int M2 = pm.M(f3);
            if (z) {
                f4 = 21.0f;
            }
            onVar.setPadding(M2, 0, pm.M(f4), 0);
            return;
        }
        if (drawable != null) {
            imageView.setImageDrawable(drawable);
        } else {
            imageView.setImageResource(i);
        }
        imageView.setVisibility(0);
        boolean z2 = rf6.a0;
        if (z) {
            if (z2) {
                f2 = 21.0f;
            } else {
                f2 = 72.0f;
            }
            int M3 = pm.M(f2);
            if (rf6.a0) {
                f5 = 72.0f;
            }
            onVar.setPadding(M3, 0, pm.M(f5), 0);
            if (rf6.a0) {
                M = 0;
            } else {
                M = pm.M(5.0f);
            }
            if (rf6.a0) {
                i2 = pm.M(5.0f);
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
        int M4 = pm.M(f);
        if (rf6.a0) {
            f4 = 72.0f;
        }
        onVar.setPadding(M4, 0, pm.M(f4), 0);
        imageView.setPadding(0, 0, 0, 0);
    }

    public ImageView getImageView() {
        return this.b;
    }

    public on getTextView() {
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(i3), 1073741824));
    }

    public void setChecked(boolean z) {
        int i;
        this.e = z;
        if (z) {
            i = 2131231010;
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
