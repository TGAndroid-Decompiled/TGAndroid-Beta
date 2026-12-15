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
public final class mn3 extends FrameLayout implements oxb {
    public final LinearLayout a;
    public final LinearLayout b;
    public final an c;
    public final dd6 d;
    public final ImageView e;
    public final ImageView f;
    public final mf0 h;
    public final sd0 n;
    public boolean r;

    public mn3(Context context) {
        super(context);
        int i;
        int M;
        int i2;
        int i3;
        setWillNotDraw(false);
        setPadding(bm.M(9.0f), bm.M(5.0f), bm.M(9.0f), bm.M(7.0f));
        sd0 sd0Var = new sd0(context, false);
        this.n = sd0Var;
        sd0Var.setStepFactor(0.56790125f);
        sd0Var.setVisibility(8);
        sd0Var.setCount(0);
        mf0 mf0Var = new mf0(context);
        this.h = mf0Var;
        mf0Var.setVisibility(8);
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(1);
        if (fi6.a0) {
            i = bm.M(24.0f);
        } else {
            i = 0;
        }
        if (fi6.a0) {
            M = 0;
        } else {
            M = bm.M(24.0f);
        }
        linearLayout.setPadding(i, 0, M, 0);
        an anVar = new an(context);
        this.c = anVar;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        anVar.setEllipsize(truncateAt);
        anVar.setTextSize(1, 14.0f);
        anVar.setTypeface(bm.o());
        anVar.setMaxLines(5);
        if (fi6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        linearLayout.addView(anVar, x2f.p(-2, -2, 0.0f, i2 | 48));
        dd6 dd6Var = new dd6(context, null);
        this.d = dd6Var;
        dd6Var.setTextSize(1, 13.0f);
        dd6Var.setEllipsize(truncateAt);
        dd6Var.setMaxLines(5);
        linearLayout.addView(dd6Var, x2f.p(-1, -2, 0.0f, 48));
        ov7.i(anVar);
        ov7.i(dd6Var);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.a = linearLayout2;
        linearLayout2.setOrientation(0);
        if (fi6.a0) {
            linearLayout2.addView(linearLayout, x2f.d(-1, -1.0f, 16, 7.0f, 0.0f, 7.0f, 0.0f));
            linearLayout2.addView(sd0Var, x2f.d(0, -1.0f, 16, 0.0f, 0.0f, -2.0f, 0.0f));
            linearLayout2.addView(mf0Var, x2f.d(36, 36.0f, 21, 0.0f, 0.0f, -2.0f, 0.0f));
        } else {
            linearLayout2.addView(mf0Var, x2f.d(36, 36.0f, 19, -2.0f, 0.0f, 0.0f, 0.0f));
            linearLayout2.addView(sd0Var, x2f.d(0, -1.0f, 16, -2.0f, 0.0f, 0.0f, 0.0f));
            linearLayout2.addView(linearLayout, x2f.d(-1, -1.0f, 16, 7.0f, 0.0f, 7.0f, 0.0f));
        }
        addView(linearLayout2, x2f.c(-1.0f, -1));
        linearLayout2.setClipChildren(false);
        linearLayout2.setClipToPadding(false);
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setImageResource(2131230875);
        if (fi6.a0) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        addView(imageView, x2f.d(16, 16.0f, i3 | 16, 4.0f, 0.0f, 4.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setImageResource(2131232106);
        imageView2.setPadding(bm.M(6.0f), bm.M(6.0f), bm.M(6.0f), bm.M(6.0f));
        addView(imageView2, x2f.d(36, 36.0f, (fi6.a0 ? 3 : 5) | 16, -4.0f, 0.0f, -4.0f, 0.0f));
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
        sd0 sd0Var = this.n;
        if (min != sd0Var.a.n) {
            z = true;
        } else {
            z = false;
        }
        if (min <= 1) {
            sd0Var.setAvatarsTextSize(bm.M(22.0f));
            sd0Var.setSize(bm.M(36.0f));
        } else {
            sd0Var.setAvatarsTextSize(bm.M(20.0f));
            sd0Var.setSize(bm.M(30.0f));
        }
        sd0Var.setCount(min);
        if (min <= 0) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        sd0Var.setVisibility(i2);
        ViewGroup.LayoutParams layoutParams = sd0Var.getLayoutParams();
        if (min <= 1) {
            M = bm.M(36.0f);
        } else {
            M = bm.M(ds1.l(min, 1, 18, 30));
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
                sd0Var.b(i3, i, tLObject);
            }
        }
        sd0Var.a(false);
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
        an anVar = this.c;
        anVar.setVisibility(i);
        anVar.setText(charSequence);
        anVar.setCompoundDrawables(null, null, null, null);
        this.d.setText(charSequence2);
        if (z) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        this.e.setVisibility(i2);
        this.f.setVisibility(8);
        if (z) {
            i3 = bm.M(24.0f);
        } else {
            i3 = 0;
        }
        if (fi6.a0) {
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
        Point point = bm.q;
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
        super.setOnClickListener(new eh3(this, onClickListener, (byte) 7));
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
            i = vxb.k7;
        } else {
            i = vxb.A6;
        }
        this.c.setTextColor(vxb.v0(null, i, false));
        int i2 = vxb.s6;
        int v0 = vxb.v0(null, i2, false);
        dd6 dd6Var = this.d;
        dd6Var.setTextColor(v0);
        dd6Var.setLinkTextColor(vxb.v0(null, vxb.Rc, false));
        int v02 = vxb.v0(null, i2, false);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.e.setColorFilter(v02, mode);
        int v03 = vxb.v0(null, i2, false);
        ImageView imageView = this.f;
        imageView.setColorFilter(v03, mode);
        imageView.setBackground(nxb.c(null, nxb.b(vxb.v0(null, nxb.a, false))));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void setCompact(boolean z) {
    }
}
