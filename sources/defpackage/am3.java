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
public final class am3 extends FrameLayout implements tqb {
    public final LinearLayout a;
    public final LinearLayout b;
    public final gn c;
    public final n86 d;
    public final ImageView e;
    public final ImageView f;
    public final df0 h;
    public final jd0 n;
    public boolean r;

    public am3(Context context) {
        super(context);
        int i;
        int L;
        int i2;
        int i3;
        setWillNotDraw(false);
        setPadding(hm.L(9.0f), hm.L(5.0f), hm.L(9.0f), hm.L(7.0f));
        jd0 jd0Var = new jd0(context, false);
        this.n = jd0Var;
        jd0Var.setStepFactor(0.56790125f);
        jd0Var.setVisibility(8);
        jd0Var.setCount(0);
        df0 df0Var = new df0(context);
        this.h = df0Var;
        df0Var.setVisibility(8);
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(1);
        if (nd6.a0) {
            i = hm.L(24.0f);
        } else {
            i = 0;
        }
        if (nd6.a0) {
            L = 0;
        } else {
            L = hm.L(24.0f);
        }
        linearLayout.setPadding(i, 0, L, 0);
        gn gnVar = new gn(context);
        this.c = gnVar;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        gnVar.setEllipsize(truncateAt);
        gnVar.setTextSize(1, 14.0f);
        gnVar.setTypeface(hm.o());
        gnVar.setMaxLines(5);
        if (nd6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        linearLayout.addView(gnVar, dve.p(-2, -2, 0.0f, i2 | 48));
        n86 n86Var = new n86(context, null);
        this.d = n86Var;
        n86Var.setTextSize(1, 13.0f);
        n86Var.setEllipsize(truncateAt);
        n86Var.setMaxLines(5);
        linearLayout.addView(n86Var, dve.p(-1, -2, 0.0f, 48));
        op7.i(gnVar);
        op7.i(n86Var);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.a = linearLayout2;
        linearLayout2.setOrientation(0);
        if (nd6.a0) {
            linearLayout2.addView(linearLayout, dve.d(-1, -1.0f, 16, 7.0f, 0.0f, 7.0f, 0.0f));
            linearLayout2.addView(jd0Var, dve.d(0, -1.0f, 16, 0.0f, 0.0f, -2.0f, 0.0f));
            linearLayout2.addView(df0Var, dve.d(36, 36.0f, 21, 0.0f, 0.0f, -2.0f, 0.0f));
        } else {
            linearLayout2.addView(df0Var, dve.d(36, 36.0f, 19, -2.0f, 0.0f, 0.0f, 0.0f));
            linearLayout2.addView(jd0Var, dve.d(0, -1.0f, 16, -2.0f, 0.0f, 0.0f, 0.0f));
            linearLayout2.addView(linearLayout, dve.d(-1, -1.0f, 16, 7.0f, 0.0f, 7.0f, 0.0f));
        }
        addView(linearLayout2, dve.c(-1.0f, -1));
        linearLayout2.setClipChildren(false);
        linearLayout2.setClipToPadding(false);
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setImageResource(2131230873);
        if (nd6.a0) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        addView(imageView, dve.d(16, 16.0f, i3 | 16, 4.0f, 0.0f, 4.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setImageResource(2131232102);
        imageView2.setPadding(hm.L(6.0f), hm.L(6.0f), hm.L(6.0f), hm.L(6.0f));
        addView(imageView2, dve.d(36, 36.0f, (nd6.a0 ? 3 : 5) | 16, -4.0f, 0.0f, -4.0f, 0.0f));
        imageView2.setVisibility(8);
        setClipToPadding(false);
        setClipChildren(false);
        updateColors();
    }

    public final void a(int i, ArrayList arrayList) {
        int size;
        boolean z;
        int i2;
        int L;
        TLObject tLObject;
        if (arrayList == null) {
            size = 0;
        } else {
            size = arrayList.size();
        }
        int min = Math.min(3, size);
        jd0 jd0Var = this.n;
        if (min != jd0Var.a.n) {
            z = true;
        } else {
            z = false;
        }
        if (min <= 1) {
            jd0Var.setAvatarsTextSize(hm.L(22.0f));
            jd0Var.setSize(hm.L(36.0f));
        } else {
            jd0Var.setAvatarsTextSize(hm.L(20.0f));
            jd0Var.setSize(hm.L(30.0f));
        }
        jd0Var.setCount(min);
        if (min <= 0) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        jd0Var.setVisibility(i2);
        ViewGroup.LayoutParams layoutParams = jd0Var.getLayoutParams();
        if (min <= 1) {
            L = hm.L(36.0f);
        } else {
            L = hm.L(bq1.h(min, 1, 18, 30));
        }
        layoutParams.width = L;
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
                jd0Var.b(i3, i, tLObject);
            }
        }
        jd0Var.a(false);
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
        gn gnVar = this.c;
        gnVar.setVisibility(i);
        gnVar.setText(charSequence);
        gnVar.setCompoundDrawables(null, null, null, null);
        this.d.setText(charSequence2);
        if (z) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        this.e.setVisibility(i2);
        this.f.setVisibility(8);
        if (z) {
            i3 = hm.L(24.0f);
        } else {
            i3 = 0;
        }
        if (nd6.a0) {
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
        Point point = hm.q;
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
        super.setOnClickListener(new sf3(this, onClickListener, (byte) 7));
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
            i = brb.q7;
        } else {
            i = brb.G6;
        }
        this.c.setTextColor(brb.w0(null, i, false));
        int i2 = brb.y6;
        int w0 = brb.w0(null, i2, false);
        n86 n86Var = this.d;
        n86Var.setTextColor(w0);
        n86Var.setLinkTextColor(brb.w0(null, brb.Xc, false));
        int w02 = brb.w0(null, i2, false);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.e.setColorFilter(w02, mode);
        int w03 = brb.w0(null, i2, false);
        ImageView imageView = this.f;
        imageView.setColorFilter(w03, mode);
        imageView.setBackground(sqb.c(null, sqb.b(brb.w0(null, sqb.a, false))));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void setCompact(boolean z) {
    }
}
