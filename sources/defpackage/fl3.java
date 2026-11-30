package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
public final class fl3 extends FrameLayout implements qrb {
    public final LinearLayout a;
    public final LinearLayout b;
    public final gm c;
    public final v86 d;
    public final ImageView e;
    public final ImageView f;
    public final de0 h;
    public final jc0 n;
    public boolean r;

    public fl3(Context context) {
        super(context);
        int i;
        int M;
        int i2;
        int i3;
        setWillNotDraw(false);
        setPadding(hl.M(9.0f), hl.M(5.0f), hl.M(9.0f), hl.M(7.0f));
        jc0 jc0Var = new jc0(context, false);
        this.n = jc0Var;
        jc0Var.setStepFactor(0.56790125f);
        jc0Var.setVisibility(8);
        jc0Var.setCount(0);
        de0 de0Var = new de0(context);
        this.h = de0Var;
        de0Var.setVisibility(8);
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(1);
        if (xd6.a0) {
            i = hl.M(24.0f);
        } else {
            i = 0;
        }
        if (xd6.a0) {
            M = 0;
        } else {
            M = hl.M(24.0f);
        }
        linearLayout.setPadding(i, 0, M, 0);
        gm gmVar = new gm(context);
        this.c = gmVar;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        gmVar.setEllipsize(truncateAt);
        gmVar.setTextSize(1, 14.0f);
        gmVar.setTypeface(hl.o());
        gmVar.setMaxLines(5);
        if (xd6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        linearLayout.addView(gmVar, rwe.p(-2, -2, 0.0f, i2 | 48));
        v86 v86Var = new v86(context, null);
        this.d = v86Var;
        v86Var.setTextSize(1, 13.0f);
        v86Var.setEllipsize(truncateAt);
        v86Var.setMaxLines(5);
        linearLayout.addView(v86Var, rwe.p(-1, -2, 0.0f, 48));
        lq7.i(gmVar);
        lq7.i(v86Var);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.a = linearLayout2;
        linearLayout2.setOrientation(0);
        if (xd6.a0) {
            linearLayout2.addView(linearLayout, rwe.d(-1, -1.0f, 16, 7.0f, 0.0f, 7.0f, 0.0f));
            linearLayout2.addView(jc0Var, rwe.d(0, -1.0f, 16, 0.0f, 0.0f, -2.0f, 0.0f));
            linearLayout2.addView(de0Var, rwe.d(36, 36.0f, 21, 0.0f, 0.0f, -2.0f, 0.0f));
        } else {
            linearLayout2.addView(de0Var, rwe.d(36, 36.0f, 19, -2.0f, 0.0f, 0.0f, 0.0f));
            linearLayout2.addView(jc0Var, rwe.d(0, -1.0f, 16, -2.0f, 0.0f, 0.0f, 0.0f));
            linearLayout2.addView(linearLayout, rwe.d(-1, -1.0f, 16, 7.0f, 0.0f, 7.0f, 0.0f));
        }
        addView(linearLayout2, rwe.c(-1.0f, -1));
        linearLayout2.setClipChildren(false);
        linearLayout2.setClipToPadding(false);
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setImageResource(2131230875);
        if (xd6.a0) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        addView(imageView, rwe.d(16, 16.0f, i3 | 16, 4.0f, 0.0f, 4.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setImageResource(2131232104);
        imageView2.setPadding(hl.M(6.0f), hl.M(6.0f), hl.M(6.0f), hl.M(6.0f));
        addView(imageView2, rwe.d(36, 36.0f, (xd6.a0 ? 3 : 5) | 16, -4.0f, 0.0f, -4.0f, 0.0f));
        imageView2.setVisibility(8);
        setClipToPadding(false);
        setClipChildren(false);
        updateColors();
    }

    public final void a(int i, ArrayList arrayList) {
        int size;
        boolean z;
        int i2;
        int M;
        TLObject tLObject;
        if (arrayList == null) {
            size = 0;
        } else {
            size = arrayList.size();
        }
        int min = Math.min(3, size);
        jc0 jc0Var = this.n;
        if (min != jc0Var.a.n) {
            z = true;
        } else {
            z = false;
        }
        if (min <= 1) {
            jc0Var.setAvatarsTextSize(hl.M(22.0f));
            jc0Var.setSize(hl.M(36.0f));
        } else {
            jc0Var.setAvatarsTextSize(hl.M(20.0f));
            jc0Var.setSize(hl.M(30.0f));
        }
        jc0Var.setCount(min);
        if (min <= 0) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        jc0Var.setVisibility(i2);
        ViewGroup.LayoutParams layoutParams = jc0Var.getLayoutParams();
        if (min <= 1) {
            M = hl.M(36.0f);
        } else {
            M = hl.M(dp1.h(min, 1, 18, 30));
        }
        layoutParams.width = M;
        if (z) {
            this.a.requestLayout();
        }
        if (arrayList != null) {
            for (int i3 = 0; i3 < 3; i3++) {
                if (i3 >= arrayList.size()) {
                    tLObject = null;
                } else {
                    tLObject = (TLObject) arrayList.get(i3);
                }
                jc0Var.b(i3, i, tLObject);
            }
        }
        jc0Var.a(false);
    }

    public final void b(CharSequence charSequence, CharSequence charSequence2) {
        c(charSequence, charSequence2, true, false);
    }

    public final void c(CharSequence charSequence, CharSequence charSequence2, boolean z, boolean z2) {
        int i;
        int i2;
        int i3;
        int i4;
        this.r = z2;
        if (TextUtils.isEmpty(charSequence)) {
            i = 8;
        } else {
            i = 0;
        }
        gm gmVar = this.c;
        gmVar.setVisibility(i);
        gmVar.setText(charSequence);
        gmVar.setCompoundDrawables(null, null, null, null);
        this.d.setText(charSequence2);
        if (z) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        this.e.setVisibility(i2);
        this.f.setVisibility(8);
        if (z) {
            i3 = hl.M(24.0f);
        } else {
            i3 = 0;
        }
        if (xd6.a0) {
            i4 = i3;
            i3 = 0;
        } else {
            i4 = 0;
        }
        this.b.setPadding(i4, 0, i3, 0);
        updateColors();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        Point point = hl.q;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(point.y, Integer.MIN_VALUE));
        LinearLayout linearLayout = this.b;
        linearLayout.measure(View.MeasureSpec.makeMeasureSpec(linearLayout.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(point.y, Integer.MIN_VALUE));
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + getPaddingTop() + linearLayout.getMeasuredHeight(), 1073741824));
        this.f.setTranslationY((getPaddingBottom() - getPaddingTop()) / 2.0f);
        this.n.setTranslationY((getPaddingBottom() - getPaddingTop()) / 2.0f);
        this.h.setTranslationY((getPaddingBottom() - getPaddingTop()) / 2.0f);
        this.e.setTranslationY((getPaddingBottom() - getPaddingTop()) / 2.0f);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (getAlpha() < 0.5f) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override
    public void setOnClickListener(View.OnClickListener onClickListener) {
        super.setOnClickListener(new ve3(this, onClickListener, (byte) 7));
    }

    public void setOnCloseListener(View.OnClickListener onClickListener) {
        this.e.setVisibility(4);
        ImageView imageView = this.f;
        imageView.setVisibility(0);
        imageView.setOnClickListener(onClickListener);
    }

    @Override
    public final void updateColors() {
        int i;
        if (this.r) {
            i = xrb.q7;
        } else {
            i = xrb.G6;
        }
        this.c.setTextColor(xrb.w0(null, i, false));
        int i2 = xrb.y6;
        int w0 = xrb.w0(null, i2, false);
        v86 v86Var = this.d;
        v86Var.setTextColor(w0);
        v86Var.setLinkTextColor(xrb.w0(null, xrb.Xc, false));
        int w02 = xrb.w0(null, i2, false);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.e.setColorFilter(w02, mode);
        int w03 = xrb.w0(null, i2, false);
        ImageView imageView = this.f;
        imageView.setColorFilter(w03, mode);
        imageView.setBackground(prb.c(null, prb.b(xrb.w0(null, prb.a, false))));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void setCompact(boolean z) {
    }
}
