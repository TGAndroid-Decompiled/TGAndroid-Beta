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
public final class b01 extends FrameLayout {
    public final bo a;
    public final ImageView b;
    public final ImageView c;
    public final byte d;
    public boolean e;
    public boolean f;

    public b01(int i, z6c z6cVar, Context context) {
        super(context);
        int i2;
        int i3;
        this.f = false;
        this.d = i;
        if (i != 4) {
            setBackgroundDrawable(d7c.K0(z6cVar, false));
        }
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        f8c.s(imageView, d7c.D5, z6cVar, PorterDuff.Mode.MULTIPLY);
        if (uo6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        addView(imageView, eff.e(56, 48, i2 | 16));
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setScaleType(scaleType);
        f8c.s(imageView2, d7c.b7, z6cVar, PorterDuff.Mode.SRC_IN);
        if (uo6.a0) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        addView(imageView2, eff.e(56, 48, i3 | 16));
        bo boVar = new bo(context);
        this.a = boVar;
        boVar.setLines(1);
        boVar.setSingleLine(true);
        boVar.setGravity(1);
        boVar.setEllipsize(TextUtils.TruncateAt.END);
        if (i != 0 && i != 4) {
            if (i == 1) {
                boVar.setGravity(17);
                f8c.X(boVar, d7c.d5, z6cVar);
                boVar.setTextSize(1, 14.0f);
                boVar.setTypeface(cn.o());
                addView(boVar, eff.c(-1.0f, -1));
                return;
            } else if (i == 2) {
                boVar.setGravity(17);
                f8c.X(boVar, d7c.Bi, z6cVar);
                boVar.setTextSize(1, 14.0f);
                boVar.setTypeface(cn.o());
                boVar.setBackground(v6c.e(d7c.u0(d7c.xi, z6cVar), 6.0f));
                addView(boVar, eff.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
                return;
            } else {
                return;
            }
        }
        f8c.X(boVar, d7c.d5, z6cVar);
        boVar.setTextSize(1, 16.0f);
        addView(boVar, eff.e(-2, -2, (uo6.a0 ? 5 : 3) | 16));
    }

    public final void a(CharSequence charSequence, int i, Drawable drawable, boolean z) {
        float f;
        float f2;
        int M;
        int i2;
        float f3;
        bo boVar = this.a;
        boVar.setText(charSequence);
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
            int M2 = cn.M(f3);
            if (z) {
                f4 = 21.0f;
            }
            boVar.setPadding(M2, 0, cn.M(f4), 0);
            return;
        }
        if (drawable != null) {
            imageView.setImageDrawable(drawable);
        } else {
            imageView.setImageResource(i);
        }
        imageView.setVisibility(0);
        boolean z2 = uo6.a0;
        if (z) {
            if (z2) {
                f2 = 21.0f;
            } else {
                f2 = 72.0f;
            }
            int M3 = cn.M(f2);
            if (uo6.a0) {
                f5 = 72.0f;
            }
            boVar.setPadding(M3, 0, cn.M(f5), 0);
            if (uo6.a0) {
                M = 0;
            } else {
                M = cn.M(5.0f);
            }
            if (uo6.a0) {
                i2 = cn.M(5.0f);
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
        int M4 = cn.M(f);
        if (uo6.a0) {
            f4 = 72.0f;
        }
        boVar.setPadding(M4, 0, cn.M(f4), 0);
        imageView.setPadding(0, 0, 0, 0);
    }

    public ImageView getImageView() {
        return this.b;
    }

    public bo getTextView() {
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(i3), 1073741824));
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
