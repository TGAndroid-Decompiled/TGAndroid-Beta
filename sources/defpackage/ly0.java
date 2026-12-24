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
public final class ly0 extends FrameLayout {
    public final an a;
    public final ImageView b;
    public final ImageView c;
    public final byte d;
    public boolean e;
    public boolean f;

    public ly0(int i, k0c k0cVar, Context context) {
        super(context);
        int i2;
        int i3;
        this.f = false;
        this.d = i;
        if (i != 4) {
            setBackgroundDrawable(p0c.K0(k0cVar, false));
        }
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        r1c.s(imageView, p0c.D5, k0cVar, PorterDuff.Mode.MULTIPLY);
        if (wi6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        addView(imageView, n6f.e(56, 48, i2 | 16));
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setScaleType(scaleType);
        r1c.s(imageView2, p0c.b7, k0cVar, PorterDuff.Mode.SRC_IN);
        if (wi6.a0) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        addView(imageView2, n6f.e(56, 48, i3 | 16));
        an anVar = new an(context);
        this.a = anVar;
        anVar.setLines(1);
        anVar.setSingleLine(true);
        anVar.setGravity(1);
        anVar.setEllipsize(TextUtils.TruncateAt.END);
        if (i != 0 && i != 4) {
            if (i == 1) {
                anVar.setGravity(17);
                r1c.X(anVar, p0c.d5, k0cVar);
                anVar.setTextSize(1, 14.0f);
                anVar.setTypeface(bm.o());
                addView(anVar, n6f.c(-1.0f, -1));
                return;
            } else if (i == 2) {
                anVar.setGravity(17);
                r1c.X(anVar, p0c.Bi, k0cVar);
                anVar.setTextSize(1, 14.0f);
                anVar.setTypeface(bm.o());
                anVar.setBackground(g0c.e(p0c.u0(p0c.xi, k0cVar), 6.0f));
                addView(anVar, n6f.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
                return;
            } else {
                return;
            }
        }
        r1c.X(anVar, p0c.d5, k0cVar);
        anVar.setTextSize(1, 16.0f);
        addView(anVar, n6f.e(-2, -2, (wi6.a0 ? 5 : 3) | 16));
    }

    public final void a(CharSequence charSequence, int i, Drawable drawable, boolean z) {
        float f;
        float f2;
        int M;
        int i2;
        float f3;
        an anVar = this.a;
        anVar.setText(charSequence);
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
            int M2 = bm.M(f3);
            if (z) {
                f4 = 21.0f;
            }
            anVar.setPadding(M2, 0, bm.M(f4), 0);
            return;
        }
        if (drawable != null) {
            imageView.setImageDrawable(drawable);
        } else {
            imageView.setImageResource(i);
        }
        imageView.setVisibility(0);
        boolean z2 = wi6.a0;
        if (z) {
            if (z2) {
                f2 = 21.0f;
            } else {
                f2 = 72.0f;
            }
            int M3 = bm.M(f2);
            if (wi6.a0) {
                f5 = 72.0f;
            }
            anVar.setPadding(M3, 0, bm.M(f5), 0);
            if (wi6.a0) {
                M = 0;
            } else {
                M = bm.M(5.0f);
            }
            if (wi6.a0) {
                i2 = bm.M(5.0f);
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
        int M4 = bm.M(f);
        if (wi6.a0) {
            f4 = 72.0f;
        }
        anVar.setPadding(M4, 0, bm.M(f4), 0);
        imageView.setPadding(0, 0, 0, 0);
    }

    public ImageView getImageView() {
        return this.b;
    }

    public an getTextView() {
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(i3), 1073741824));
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
