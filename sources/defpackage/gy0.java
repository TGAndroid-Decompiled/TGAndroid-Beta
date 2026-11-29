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
public final class gy0 extends FrameLayout {
    public final gn a;
    public final ImageView b;
    public final ImageView c;
    public final byte d;
    public boolean e;
    public boolean f;

    public gy0(int i, wqb wqbVar, Context context) {
        super(context);
        int i2;
        int i3;
        this.f = false;
        this.d = i;
        if (i != 4) {
            setBackgroundDrawable(brb.K0(wqbVar, false));
        }
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        asb.s(imageView, brb.J5, wqbVar, PorterDuff.Mode.MULTIPLY);
        if (nd6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        addView(imageView, dve.e(56, 48, i2 | 16));
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setScaleType(scaleType);
        asb.s(imageView2, brb.h7, wqbVar, PorterDuff.Mode.SRC_IN);
        if (nd6.a0) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        addView(imageView2, dve.e(56, 48, i3 | 16));
        gn gnVar = new gn(context);
        this.a = gnVar;
        gnVar.setLines(1);
        gnVar.setSingleLine(true);
        gnVar.setGravity(1);
        gnVar.setEllipsize(TextUtils.TruncateAt.END);
        if (i != 0 && i != 4) {
            if (i == 1) {
                gnVar.setGravity(17);
                asb.X(gnVar, brb.j5, wqbVar);
                gnVar.setTextSize(1, 14.0f);
                gnVar.setTypeface(hm.o());
                addView(gnVar, dve.c(-1.0f, -1));
                return;
            } else if (i == 2) {
                gnVar.setGravity(17);
                asb.X(gnVar, brb.Ji, wqbVar);
                gnVar.setTextSize(1, 14.0f);
                gnVar.setTypeface(hm.o());
                gnVar.setBackground(sqb.e(brb.v0(brb.Fi, wqbVar), 6.0f));
                addView(gnVar, dve.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
                return;
            } else {
                return;
            }
        }
        asb.X(gnVar, brb.j5, wqbVar);
        gnVar.setTextSize(1, 16.0f);
        addView(gnVar, dve.e(-2, -2, (nd6.a0 ? 5 : 3) | 16));
    }

    public final void a(CharSequence charSequence, int i, Drawable drawable, boolean z) {
        float f;
        float f2;
        int L;
        int i2;
        float f3;
        gn gnVar = this.a;
        gnVar.setText(charSequence);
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
            int L2 = hm.L(f3);
            if (z) {
                f4 = 21.0f;
            }
            gnVar.setPadding(L2, 0, hm.L(f4), 0);
            return;
        }
        if (drawable != null) {
            imageView.setImageDrawable(drawable);
        } else {
            imageView.setImageResource(i);
        }
        imageView.setVisibility(0);
        boolean z2 = nd6.a0;
        if (z) {
            if (z2) {
                f2 = 21.0f;
            } else {
                f2 = 72.0f;
            }
            int L3 = hm.L(f2);
            if (nd6.a0) {
                f5 = 72.0f;
            }
            gnVar.setPadding(L3, 0, hm.L(f5), 0);
            if (nd6.a0) {
                L = 0;
            } else {
                L = hm.L(5.0f);
            }
            if (nd6.a0) {
                i2 = hm.L(5.0f);
            } else {
                i2 = 5;
            }
            imageView.setPadding(L, 0, i2, 0);
            return;
        }
        if (z2) {
            f = 16.0f;
        } else {
            f = 72.0f;
        }
        int L4 = hm.L(f);
        if (nd6.a0) {
            f4 = 72.0f;
        }
        gnVar.setPadding(L4, 0, hm.L(f4), 0);
        imageView.setPadding(0, 0, 0, 0);
    }

    public ImageView getImageView() {
        return this.b;
    }

    public gn getTextView() {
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hm.L(i3), 1073741824));
    }

    public void setChecked(boolean z) {
        int i;
        this.e = z;
        if (z) {
            i = 2131231007;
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
