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
public final class fr3 extends FrameLayout implements e8c {
    public final LinearLayout a;
    public final LinearLayout b;
    public final bo c;
    public final vj6 d;
    public final ImageView e;
    public final ImageView f;
    public final yg0 h;
    public final df0 n;
    public boolean r;

    public fr3(Context context) {
        super(context);
        int i;
        int M;
        int i2;
        int i3;
        setWillNotDraw(false);
        setPadding(cn.M(9.0f), cn.M(5.0f), cn.M(9.0f), cn.M(7.0f));
        df0 df0Var = new df0(context, false);
        this.n = df0Var;
        df0Var.setStepFactor(0.56790125f);
        df0Var.setVisibility(8);
        df0Var.setCount(0);
        yg0 yg0Var = new yg0(context);
        this.h = yg0Var;
        yg0Var.setVisibility(8);
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(1);
        if (xo6.a0) {
            i = cn.M(24.0f);
        } else {
            i = 0;
        }
        if (xo6.a0) {
            M = 0;
        } else {
            M = cn.M(24.0f);
        }
        linearLayout.setPadding(i, 0, M, 0);
        bo boVar = new bo(context);
        this.c = boVar;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        boVar.setEllipsize(truncateAt);
        boVar.setTextSize(1, 14.0f);
        boVar.setTypeface(cn.o());
        boVar.setMaxLines(5);
        if (xo6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        linearLayout.addView(boVar, mgf.p(-2, -2, 0.0f, i2 | 48));
        vj6 vj6Var = new vj6(context, null);
        this.d = vj6Var;
        vj6Var.setTextSize(1, 13.0f);
        vj6Var.setEllipsize(truncateAt);
        vj6Var.setMaxLines(5);
        linearLayout.addView(vj6Var, mgf.p(-1, -2, 0.0f, 48));
        j38.i(boVar);
        j38.i(vj6Var);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.a = linearLayout2;
        linearLayout2.setOrientation(0);
        if (xo6.a0) {
            linearLayout2.addView(linearLayout, mgf.d(-1, -1.0f, 16, 7.0f, 0.0f, 7.0f, 0.0f));
            linearLayout2.addView(df0Var, mgf.d(0, -1.0f, 16, 0.0f, 0.0f, -2.0f, 0.0f));
            linearLayout2.addView(yg0Var, mgf.d(36, 36.0f, 21, 0.0f, 0.0f, -2.0f, 0.0f));
        } else {
            linearLayout2.addView(yg0Var, mgf.d(36, 36.0f, 19, -2.0f, 0.0f, 0.0f, 0.0f));
            linearLayout2.addView(df0Var, mgf.d(0, -1.0f, 16, -2.0f, 0.0f, 0.0f, 0.0f));
            linearLayout2.addView(linearLayout, mgf.d(-1, -1.0f, 16, 7.0f, 0.0f, 7.0f, 0.0f));
        }
        addView(linearLayout2, mgf.c(-1.0f, -1));
        linearLayout2.setClipChildren(false);
        linearLayout2.setClipToPadding(false);
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setImageResource(2131230876);
        if (xo6.a0) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        addView(imageView, mgf.d(16, 16.0f, i3 | 16, 4.0f, 0.0f, 4.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setImageResource(2131232111);
        imageView2.setPadding(cn.M(6.0f), cn.M(6.0f), cn.M(6.0f), cn.M(6.0f));
        addView(imageView2, mgf.d(36, 36.0f, (xo6.a0 ? 3 : 5) | 16, -4.0f, 0.0f, -4.0f, 0.0f));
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
        df0 df0Var = this.n;
        if (min != df0Var.a.n) {
            z = true;
        } else {
            z = false;
        }
        if (min <= 1) {
            df0Var.setAvatarsTextSize(cn.M(22.0f));
            df0Var.setSize(cn.M(36.0f));
        } else {
            df0Var.setAvatarsTextSize(cn.M(20.0f));
            df0Var.setSize(cn.M(30.0f));
        }
        df0Var.setCount(min);
        if (min <= 0) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        df0Var.setVisibility(i2);
        ViewGroup.LayoutParams layoutParams = df0Var.getLayoutParams();
        if (min <= 1) {
            M = cn.M(36.0f);
        } else {
            M = cn.M(ds1.i(min, 1, 18, 30));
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
                df0Var.b(i3, i, tLObject);
            }
        }
        df0Var.a(false);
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
        bo boVar = this.c;
        boVar.setVisibility(i);
        boVar.setText(charSequence);
        boVar.setCompoundDrawables(null, null, null, null);
        this.d.setText(charSequence2);
        if (z) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        this.e.setVisibility(i2);
        this.f.setVisibility(8);
        if (z) {
            i3 = cn.M(24.0f);
        } else {
            i3 = 0;
        }
        if (xo6.a0) {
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
        Point point = cn.q;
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
        super.setOnClickListener(new yk3(this, onClickListener, (byte) 7));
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
            i = l8c.k7;
        } else {
            i = l8c.A6;
        }
        this.c.setTextColor(l8c.v0(null, i, false));
        int i2 = l8c.s6;
        int v0 = l8c.v0(null, i2, false);
        vj6 vj6Var = this.d;
        vj6Var.setTextColor(v0);
        vj6Var.setLinkTextColor(l8c.v0(null, l8c.Rc, false));
        int v02 = l8c.v0(null, i2, false);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.e.setColorFilter(v02, mode);
        int v03 = l8c.v0(null, i2, false);
        ImageView imageView = this.f;
        imageView.setColorFilter(v03, mode);
        imageView.setBackground(d8c.c(null, d8c.b(l8c.v0(null, d8c.a, false))));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void setCompact(boolean z) {
    }
}
