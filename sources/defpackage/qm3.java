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
public final class qm3 extends FrameLayout implements evb {
    public final LinearLayout a;
    public final LinearLayout b;
    public final om c;
    public final ya6 d;
    public final ImageView e;
    public final ImageView f;
    public final bf0 h;
    public final hd0 n;
    public boolean r;

    public qm3(Context context) {
        super(context);
        int i;
        int M;
        int i2;
        int i3;
        setWillNotDraw(false);
        setPadding(pl.M(9.0f), pl.M(5.0f), pl.M(9.0f), pl.M(7.0f));
        hd0 hd0Var = new hd0(context, false);
        this.n = hd0Var;
        hd0Var.setStepFactor(0.56790125f);
        hd0Var.setVisibility(8);
        hd0Var.setCount(0);
        bf0 bf0Var = new bf0(context);
        this.h = bf0Var;
        bf0Var.setVisibility(8);
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(1);
        if (ag6.a0) {
            i = pl.M(24.0f);
        } else {
            i = 0;
        }
        if (ag6.a0) {
            M = 0;
        } else {
            M = pl.M(24.0f);
        }
        linearLayout.setPadding(i, 0, M, 0);
        om omVar = new om(context);
        this.c = omVar;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        omVar.setEllipsize(truncateAt);
        omVar.setTextSize(1, 14.0f);
        omVar.setTypeface(pl.o());
        omVar.setMaxLines(5);
        if (ag6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        linearLayout.addView(omVar, j0f.p(-2, -2, 0.0f, i2 | 48));
        ya6 ya6Var = new ya6(context, null);
        this.d = ya6Var;
        ya6Var.setTextSize(1, 13.0f);
        ya6Var.setEllipsize(truncateAt);
        ya6Var.setMaxLines(5);
        linearLayout.addView(ya6Var, j0f.p(-1, -2, 0.0f, 48));
        rt7.i(omVar);
        rt7.i(ya6Var);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.a = linearLayout2;
        linearLayout2.setOrientation(0);
        if (ag6.a0) {
            linearLayout2.addView(linearLayout, j0f.d(-1, -1.0f, 16, 7.0f, 0.0f, 7.0f, 0.0f));
            linearLayout2.addView(hd0Var, j0f.d(0, -1.0f, 16, 0.0f, 0.0f, -2.0f, 0.0f));
            linearLayout2.addView(bf0Var, j0f.d(36, 36.0f, 21, 0.0f, 0.0f, -2.0f, 0.0f));
        } else {
            linearLayout2.addView(bf0Var, j0f.d(36, 36.0f, 19, -2.0f, 0.0f, 0.0f, 0.0f));
            linearLayout2.addView(hd0Var, j0f.d(0, -1.0f, 16, -2.0f, 0.0f, 0.0f, 0.0f));
            linearLayout2.addView(linearLayout, j0f.d(-1, -1.0f, 16, 7.0f, 0.0f, 7.0f, 0.0f));
        }
        addView(linearLayout2, j0f.c(-1.0f, -1));
        linearLayout2.setClipChildren(false);
        linearLayout2.setClipToPadding(false);
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setImageResource(2131230875);
        if (ag6.a0) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        addView(imageView, j0f.d(16, 16.0f, i3 | 16, 4.0f, 0.0f, 4.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setImageResource(2131232104);
        imageView2.setPadding(pl.M(6.0f), pl.M(6.0f), pl.M(6.0f), pl.M(6.0f));
        addView(imageView2, j0f.d(36, 36.0f, (ag6.a0 ? 3 : 5) | 16, -4.0f, 0.0f, -4.0f, 0.0f));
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
        hd0 hd0Var = this.n;
        if (min != hd0Var.a.n) {
            z = true;
        } else {
            z = false;
        }
        if (min <= 1) {
            hd0Var.setAvatarsTextSize(pl.M(22.0f));
            hd0Var.setSize(pl.M(36.0f));
        } else {
            hd0Var.setAvatarsTextSize(pl.M(20.0f));
            hd0Var.setSize(pl.M(30.0f));
        }
        hd0Var.setCount(min);
        if (min <= 0) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        hd0Var.setVisibility(i2);
        ViewGroup.LayoutParams layoutParams = hd0Var.getLayoutParams();
        if (min <= 1) {
            M = pl.M(36.0f);
        } else {
            M = pl.M(cq1.i(min, 1, 18, 30));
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
                hd0Var.b(i3, i, tLObject);
            }
        }
        hd0Var.a(false);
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
        om omVar = this.c;
        omVar.setVisibility(i);
        omVar.setText(charSequence);
        omVar.setCompoundDrawables(null, null, null, null);
        this.d.setText(charSequence2);
        if (z) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        this.e.setVisibility(i2);
        this.f.setVisibility(8);
        if (z) {
            i3 = pl.M(24.0f);
        } else {
            i3 = 0;
        }
        if (ag6.a0) {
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
        Point point = pl.q;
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
            i = lvb.q7;
        } else {
            i = lvb.G6;
        }
        this.c.setTextColor(lvb.w0(null, i, false));
        int i2 = lvb.y6;
        int w0 = lvb.w0(null, i2, false);
        ya6 ya6Var = this.d;
        ya6Var.setTextColor(w0);
        ya6Var.setLinkTextColor(lvb.w0(null, lvb.Xc, false));
        int w02 = lvb.w0(null, i2, false);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.e.setColorFilter(w02, mode);
        int w03 = lvb.w0(null, i2, false);
        ImageView imageView = this.f;
        imageView.setColorFilter(w03, mode);
        imageView.setBackground(dvb.c(null, dvb.b(lvb.w0(null, dvb.a, false))));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void setCompact(boolean z) {
    }
}
