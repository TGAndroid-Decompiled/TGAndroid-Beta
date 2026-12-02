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
public final class qm3 extends FrameLayout implements ptb {
    public final LinearLayout a;
    public final LinearLayout b;
    public final nm c;
    public final na6 d;
    public final ImageView e;
    public final ImageView f;
    public final af0 h;
    public final gd0 n;
    public boolean r;

    public qm3(Context context) {
        super(context);
        int i;
        int M;
        int i2;
        int i3;
        setWillNotDraw(false);
        setPadding(ol.M(9.0f), ol.M(5.0f), ol.M(9.0f), ol.M(7.0f));
        gd0 gd0Var = new gd0(context, false);
        this.n = gd0Var;
        gd0Var.setStepFactor(0.56790125f);
        gd0Var.setVisibility(8);
        gd0Var.setCount(0);
        af0 af0Var = new af0(context);
        this.h = af0Var;
        af0Var.setVisibility(8);
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(1);
        if (pf6.a0) {
            i = ol.M(24.0f);
        } else {
            i = 0;
        }
        if (pf6.a0) {
            M = 0;
        } else {
            M = ol.M(24.0f);
        }
        linearLayout.setPadding(i, 0, M, 0);
        nm nmVar = new nm(context);
        this.c = nmVar;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        nmVar.setEllipsize(truncateAt);
        nmVar.setTextSize(1, 14.0f);
        nmVar.setTypeface(ol.o());
        nmVar.setMaxLines(5);
        if (pf6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        linearLayout.addView(nmVar, tye.p(-2, -2, 0.0f, i2 | 48));
        na6 na6Var = new na6(context, null);
        this.d = na6Var;
        na6Var.setTextSize(1, 13.0f);
        na6Var.setEllipsize(truncateAt);
        na6Var.setMaxLines(5);
        linearLayout.addView(na6Var, tye.p(-1, -2, 0.0f, 48));
        es7.i(nmVar);
        es7.i(na6Var);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.a = linearLayout2;
        linearLayout2.setOrientation(0);
        if (pf6.a0) {
            linearLayout2.addView(linearLayout, tye.d(-1, -1.0f, 16, 7.0f, 0.0f, 7.0f, 0.0f));
            linearLayout2.addView(gd0Var, tye.d(0, -1.0f, 16, 0.0f, 0.0f, -2.0f, 0.0f));
            linearLayout2.addView(af0Var, tye.d(36, 36.0f, 21, 0.0f, 0.0f, -2.0f, 0.0f));
        } else {
            linearLayout2.addView(af0Var, tye.d(36, 36.0f, 19, -2.0f, 0.0f, 0.0f, 0.0f));
            linearLayout2.addView(gd0Var, tye.d(0, -1.0f, 16, -2.0f, 0.0f, 0.0f, 0.0f));
            linearLayout2.addView(linearLayout, tye.d(-1, -1.0f, 16, 7.0f, 0.0f, 7.0f, 0.0f));
        }
        addView(linearLayout2, tye.c(-1.0f, -1));
        linearLayout2.setClipChildren(false);
        linearLayout2.setClipToPadding(false);
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setImageResource(2131230875);
        if (pf6.a0) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        addView(imageView, tye.d(16, 16.0f, i3 | 16, 4.0f, 0.0f, 4.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setImageResource(2131232104);
        imageView2.setPadding(ol.M(6.0f), ol.M(6.0f), ol.M(6.0f), ol.M(6.0f));
        addView(imageView2, tye.d(36, 36.0f, (pf6.a0 ? 3 : 5) | 16, -4.0f, 0.0f, -4.0f, 0.0f));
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
        gd0 gd0Var = this.n;
        if (min != gd0Var.a.n) {
            z = true;
        } else {
            z = false;
        }
        if (min <= 1) {
            gd0Var.setAvatarsTextSize(ol.M(22.0f));
            gd0Var.setSize(ol.M(36.0f));
        } else {
            gd0Var.setAvatarsTextSize(ol.M(20.0f));
            gd0Var.setSize(ol.M(30.0f));
        }
        gd0Var.setCount(min);
        if (min <= 0) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        gd0Var.setVisibility(i2);
        ViewGroup.LayoutParams layoutParams = gd0Var.getLayoutParams();
        if (min <= 1) {
            M = ol.M(36.0f);
        } else {
            M = ol.M(cq1.h(min, 1, 18, 30));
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
                gd0Var.b(i3, i, tLObject);
            }
        }
        gd0Var.a(false);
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
        nm nmVar = this.c;
        nmVar.setVisibility(i);
        nmVar.setText(charSequence);
        nmVar.setCompoundDrawables(null, null, null, null);
        this.d.setText(charSequence2);
        if (z) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        this.e.setVisibility(i2);
        this.f.setVisibility(8);
        if (z) {
            i3 = ol.M(24.0f);
        } else {
            i3 = 0;
        }
        if (pf6.a0) {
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
        Point point = ol.q;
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
        super.setOnClickListener(new ig3(this, onClickListener, (byte) 7));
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
            i = xtb.q7;
        } else {
            i = xtb.G6;
        }
        this.c.setTextColor(xtb.w0(null, i, false));
        int i2 = xtb.y6;
        int w0 = xtb.w0(null, i2, false);
        na6 na6Var = this.d;
        na6Var.setTextColor(w0);
        na6Var.setLinkTextColor(xtb.w0(null, xtb.Xc, false));
        int w02 = xtb.w0(null, i2, false);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.e.setColorFilter(w02, mode);
        int w03 = xtb.w0(null, i2, false);
        ImageView imageView = this.f;
        imageView.setColorFilter(w03, mode);
        imageView.setBackground(otb.c(null, otb.b(xtb.w0(null, otb.a, false))));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void setCompact(boolean z) {
    }
}
