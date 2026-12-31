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
public final class hm3 extends FrameLayout implements tue {
    public final LinearLayout a;
    public final LinearLayout b;
    public final on c;
    public final aa6 d;
    public final ImageView e;
    public final ImageView f;
    public final wf0 h;
    public final de0 n;
    public boolean r;

    public hm3(Context context) {
        super(context);
        int i;
        int M;
        int i2;
        int i3;
        setWillNotDraw(false);
        setPadding(pm.M(9.0f), pm.M(5.0f), pm.M(9.0f), pm.M(7.0f));
        de0 de0Var = new de0(context, false);
        this.n = de0Var;
        de0Var.setStepFactor(0.56790125f);
        de0Var.setVisibility(8);
        de0Var.setCount(0);
        wf0 wf0Var = new wf0(context);
        this.h = wf0Var;
        wf0Var.setVisibility(8);
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(1);
        if (rf6.a0) {
            i = pm.M(24.0f);
        } else {
            i = 0;
        }
        if (rf6.a0) {
            M = 0;
        } else {
            M = pm.M(24.0f);
        }
        linearLayout.setPadding(i, 0, M, 0);
        on onVar = new on(context);
        this.c = onVar;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        onVar.setEllipsize(truncateAt);
        onVar.setTextSize(1, 14.0f);
        onVar.setTypeface(pm.o());
        onVar.setMaxLines(5);
        if (rf6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        linearLayout.addView(onVar, g2i.p(-2, -2, 0.0f, i2 | 48));
        aa6 aa6Var = new aa6(context, null);
        this.d = aa6Var;
        aa6Var.setTextSize(1, 13.0f);
        aa6Var.setEllipsize(truncateAt);
        aa6Var.setMaxLines(5);
        linearLayout.addView(aa6Var, g2i.p(-1, -2, 0.0f, 48));
        ws7.i(onVar);
        ws7.i(aa6Var);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.a = linearLayout2;
        linearLayout2.setOrientation(0);
        if (rf6.a0) {
            linearLayout2.addView(linearLayout, g2i.d(-1, -1.0f, 16, 7.0f, 0.0f, 7.0f, 0.0f));
            linearLayout2.addView(de0Var, g2i.d(0, -1.0f, 16, 0.0f, 0.0f, -2.0f, 0.0f));
            linearLayout2.addView(wf0Var, g2i.d(36, 36.0f, 21, 0.0f, 0.0f, -2.0f, 0.0f));
        } else {
            linearLayout2.addView(wf0Var, g2i.d(36, 36.0f, 19, -2.0f, 0.0f, 0.0f, 0.0f));
            linearLayout2.addView(de0Var, g2i.d(0, -1.0f, 16, -2.0f, 0.0f, 0.0f, 0.0f));
            linearLayout2.addView(linearLayout, g2i.d(-1, -1.0f, 16, 7.0f, 0.0f, 7.0f, 0.0f));
        }
        addView(linearLayout2, g2i.c(-1.0f, -1));
        linearLayout2.setClipChildren(false);
        linearLayout2.setClipToPadding(false);
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setImageResource(2131230876);
        if (rf6.a0) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        addView(imageView, g2i.d(16, 16.0f, i3 | 16, 4.0f, 0.0f, 4.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setImageResource(2131232111);
        imageView2.setPadding(pm.M(6.0f), pm.M(6.0f), pm.M(6.0f), pm.M(6.0f));
        addView(imageView2, g2i.d(36, 36.0f, (rf6.a0 ? 3 : 5) | 16, -4.0f, 0.0f, -4.0f, 0.0f));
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
            de0Var.setAvatarsTextSize(pm.M(22.0f));
            de0Var.setSize(pm.M(36.0f));
        } else {
            de0Var.setAvatarsTextSize(pm.M(20.0f));
            de0Var.setSize(pm.M(30.0f));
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
            M = pm.M(36.0f);
        } else {
            M = pm.M(vp1.i(min, 1, 18, 30));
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
        on onVar = this.c;
        onVar.setVisibility(i);
        onVar.setText(charSequence);
        onVar.setCompoundDrawables(null, null, null, null);
        this.d.setText(charSequence2);
        if (z) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        this.e.setVisibility(i2);
        this.f.setVisibility(8);
        if (z) {
            i3 = pm.M(24.0f);
        } else {
            i3 = 0;
        }
        if (rf6.a0) {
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
        Point point = pm.q;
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
        super.setOnClickListener(new ug3(this, onClickListener, (byte) 6));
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
            i = ave.k7;
        } else {
            i = ave.A6;
        }
        this.c.setTextColor(ave.v0(null, i, false));
        int i2 = ave.s6;
        int v0 = ave.v0(null, i2, false);
        aa6 aa6Var = this.d;
        aa6Var.setTextColor(v0);
        aa6Var.setLinkTextColor(ave.v0(null, ave.Rc, false));
        int v02 = ave.v0(null, i2, false);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.e.setColorFilter(v02, mode);
        int v03 = ave.v0(null, i2, false);
        ImageView imageView = this.f;
        imageView.setColorFilter(v03, mode);
        imageView.setBackground(sue.c(null, sue.b(ave.v0(null, sue.a, false))));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void setCompact(boolean z) {
    }
}
