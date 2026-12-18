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
public final class aq3 extends FrameLayout implements c6c {
    public final LinearLayout a;
    public final LinearLayout b;
    public final bn c;
    public final mi6 d;
    public final ImageView e;
    public final ImageView f;
    public final xf0 h;
    public final de0 n;
    public boolean r;

    public aq3(Context context) {
        super(context);
        int i;
        int M;
        int i2;
        int i3;
        setWillNotDraw(false);
        setPadding(cm.M(9.0f), cm.M(5.0f), cm.M(9.0f), cm.M(7.0f));
        de0 de0Var = new de0(context, false);
        this.n = de0Var;
        de0Var.setStepFactor(0.56790125f);
        de0Var.setVisibility(8);
        de0Var.setCount(0);
        xf0 xf0Var = new xf0(context);
        this.h = xf0Var;
        xf0Var.setVisibility(8);
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(1);
        if (on6.a0) {
            i = cm.M(24.0f);
        } else {
            i = 0;
        }
        if (on6.a0) {
            M = 0;
        } else {
            M = cm.M(24.0f);
        }
        linearLayout.setPadding(i, 0, M, 0);
        bn bnVar = new bn(context);
        this.c = bnVar;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        bnVar.setEllipsize(truncateAt);
        bnVar.setTextSize(1, 14.0f);
        bnVar.setTypeface(cm.o());
        bnVar.setMaxLines(5);
        if (on6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        linearLayout.addView(bnVar, zdf.p(-2, -2, 0.0f, i2 | 48));
        mi6 mi6Var = new mi6(context, null);
        this.d = mi6Var;
        mi6Var.setTextSize(1, 13.0f);
        mi6Var.setEllipsize(truncateAt);
        mi6Var.setMaxLines(5);
        linearLayout.addView(mi6Var, zdf.p(-1, -2, 0.0f, 48));
        v18.i(bnVar);
        v18.i(mi6Var);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.a = linearLayout2;
        linearLayout2.setOrientation(0);
        if (on6.a0) {
            linearLayout2.addView(linearLayout, zdf.d(-1, -1.0f, 16, 7.0f, 0.0f, 7.0f, 0.0f));
            linearLayout2.addView(de0Var, zdf.d(0, -1.0f, 16, 0.0f, 0.0f, -2.0f, 0.0f));
            linearLayout2.addView(xf0Var, zdf.d(36, 36.0f, 21, 0.0f, 0.0f, -2.0f, 0.0f));
        } else {
            linearLayout2.addView(xf0Var, zdf.d(36, 36.0f, 19, -2.0f, 0.0f, 0.0f, 0.0f));
            linearLayout2.addView(de0Var, zdf.d(0, -1.0f, 16, -2.0f, 0.0f, 0.0f, 0.0f));
            linearLayout2.addView(linearLayout, zdf.d(-1, -1.0f, 16, 7.0f, 0.0f, 7.0f, 0.0f));
        }
        addView(linearLayout2, zdf.c(-1.0f, -1));
        linearLayout2.setClipChildren(false);
        linearLayout2.setClipToPadding(false);
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setImageResource(2131230875);
        if (on6.a0) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        addView(imageView, zdf.d(16, 16.0f, i3 | 16, 4.0f, 0.0f, 4.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setImageResource(2131232110);
        imageView2.setPadding(cm.M(6.0f), cm.M(6.0f), cm.M(6.0f), cm.M(6.0f));
        addView(imageView2, zdf.d(36, 36.0f, (on6.a0 ? 3 : 5) | 16, -4.0f, 0.0f, -4.0f, 0.0f));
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
        de0 de0Var = this.n;
        if (min != de0Var.a.n) {
            z = true;
        } else {
            z = false;
        }
        if (min <= 1) {
            de0Var.setAvatarsTextSize(cm.M(22.0f));
            de0Var.setSize(cm.M(36.0f));
        } else {
            de0Var.setAvatarsTextSize(cm.M(20.0f));
            de0Var.setSize(cm.M(30.0f));
        }
        de0Var.setCount(min);
        if (min <= 0) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        de0Var.setVisibility(i2);
        ViewGroup.LayoutParams layoutParams = de0Var.getLayoutParams();
        if (min <= 1) {
            M = cm.M(36.0f);
        } else {
            M = cm.M(fr1.i(min, 1, 18, 30));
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
                de0Var.b(i3, i, tLObject);
            }
        }
        de0Var.a(false);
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
        bn bnVar = this.c;
        bnVar.setVisibility(i);
        bnVar.setText(charSequence);
        bnVar.setCompoundDrawables(null, null, null, null);
        this.d.setText(charSequence2);
        if (z) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        this.e.setVisibility(i2);
        this.f.setVisibility(8);
        if (z) {
            i3 = cm.M(24.0f);
        } else {
            i3 = 0;
        }
        if (on6.a0) {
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
        Point point = cm.q;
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
        super.setOnClickListener(new tj3(this, onClickListener, (byte) 7));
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
            i = j6c.k7;
        } else {
            i = j6c.A6;
        }
        this.c.setTextColor(j6c.v0(null, i, false));
        int i2 = j6c.s6;
        int v0 = j6c.v0(null, i2, false);
        mi6 mi6Var = this.d;
        mi6Var.setTextColor(v0);
        mi6Var.setLinkTextColor(j6c.v0(null, j6c.Rc, false));
        int v02 = j6c.v0(null, i2, false);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.e.setColorFilter(v02, mode);
        int v03 = j6c.v0(null, i2, false);
        ImageView imageView = this.f;
        imageView.setColorFilter(v03, mode);
        imageView.setBackground(b6c.c(null, b6c.b(j6c.v0(null, b6c.a, false))));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void setCompact(boolean z) {
    }
}
