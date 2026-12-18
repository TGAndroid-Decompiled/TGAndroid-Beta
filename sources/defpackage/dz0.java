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
public final class dz0 extends FrameLayout {
    public final bn a;
    public final ImageView b;
    public final ImageView c;
    public final byte d;
    public boolean e;
    public boolean f;

    public dz0(int i, f6c f6cVar, Context context) {
        super(context);
        int i2;
        int i3;
        this.f = false;
        this.d = i;
        if (i != 4) {
            setBackgroundDrawable(j6c.J0(f6cVar, false));
        }
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        m7c.s(imageView, j6c.D5, f6cVar, PorterDuff.Mode.MULTIPLY);
        if (on6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        addView(imageView, zdf.e(56, 48, i2 | 16));
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setScaleType(scaleType);
        m7c.s(imageView2, j6c.b7, f6cVar, PorterDuff.Mode.SRC_IN);
        if (on6.a0) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        addView(imageView2, zdf.e(56, 48, i3 | 16));
        bn bnVar = new bn(context);
        this.a = bnVar;
        bnVar.setLines(1);
        bnVar.setSingleLine(true);
        bnVar.setGravity(1);
        bnVar.setEllipsize(TextUtils.TruncateAt.END);
        if (i != 0 && i != 4) {
            if (i == 1) {
                bnVar.setGravity(17);
                m7c.X(bnVar, j6c.d5, f6cVar);
                bnVar.setTextSize(1, 14.0f);
                bnVar.setTypeface(cm.o());
                addView(bnVar, zdf.c(-1.0f, -1));
                return;
            } else if (i == 2) {
                bnVar.setGravity(17);
                m7c.X(bnVar, j6c.Bi, f6cVar);
                bnVar.setTextSize(1, 14.0f);
                bnVar.setTypeface(cm.o());
                bnVar.setBackground(b6c.e(j6c.u0(j6c.xi, f6cVar), 6.0f));
                addView(bnVar, zdf.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
                return;
            } else {
                return;
            }
        }
        m7c.X(bnVar, j6c.d5, f6cVar);
        bnVar.setTextSize(1, 16.0f);
        addView(bnVar, zdf.e(-2, -2, (on6.a0 ? 5 : 3) | 16));
    }

    public final void a(CharSequence charSequence, int i, Drawable drawable, boolean z) {
        float f;
        float f2;
        int M;
        int i2;
        float f3;
        bn bnVar = this.a;
        bnVar.setText(charSequence);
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
            int M2 = cm.M(f3);
            if (z) {
                f4 = 21.0f;
            }
            bnVar.setPadding(M2, 0, cm.M(f4), 0);
            return;
        }
        if (drawable != null) {
            imageView.setImageDrawable(drawable);
        } else {
            imageView.setImageResource(i);
        }
        imageView.setVisibility(0);
        boolean z2 = on6.a0;
        if (z) {
            if (z2) {
                f2 = 21.0f;
            } else {
                f2 = 72.0f;
            }
            int M3 = cm.M(f2);
            if (on6.a0) {
                f5 = 72.0f;
            }
            bnVar.setPadding(M3, 0, cm.M(f5), 0);
            if (on6.a0) {
                M = 0;
            } else {
                M = cm.M(5.0f);
            }
            if (on6.a0) {
                i2 = cm.M(5.0f);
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
        int M4 = cm.M(f);
        if (on6.a0) {
            f4 = 72.0f;
        }
        bnVar.setPadding(M4, 0, cm.M(f4), 0);
        imageView.setPadding(0, 0, 0, 0);
    }

    public ImageView getImageView() {
        return this.b;
    }

    public bn getTextView() {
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cm.M(i3), 1073741824));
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
