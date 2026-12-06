package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.ViewSwitcher;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
public final class vm3 extends LinearLayout {
    public float a;
    public Runnable b;
    public pv2 c;
    public boolean d;
    public ValueAnimator e;
    public final g99 f;
    public final TextView h;
    public final oub n;
    public int r;
    public int s;
    public final int w;

    public vm3(Context context) {
        super(context);
        this.r = -1;
        this.w = uic.t0;
        setGravity(17);
        setOrientation(1);
        setOnTouchListener(new i12((byte) 6));
        ?? imageView = new ImageView(context);
        this.f = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView((View) imageView, n0f.d(100, 100.0f, 17, 52.0f, 4.0f, 52.0f, 0.0f));
        imageView.setOnClickListener(new qj3(this, (byte) 2));
        TextView textView = new TextView(context);
        this.h = textView;
        xg4.w(textView, svb.m9, null, 1, 20.0f);
        textView.setGravity(17);
        addView(textView, n0f.d(-1, -2.0f, 51, 52.0f, 10.0f, 52.0f, 0.0f));
        ?? viewSwitcher = new ViewSwitcher(context);
        this.n = viewSwitcher;
        viewSwitcher.setFactory(new sm3(context, (byte) 0));
        viewSwitcher.setInAnimation(context, 2130771980);
        viewSwitcher.setOutAnimation(context, 2130771981);
        addView((View) viewSwitcher, n0f.d(-1, -2.0f, 51, 52.0f, 7.0f, 52.0f, 0.0f));
    }

    public final void a(boolean z) {
        ValueAnimator valueAnimator = this.e;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.d = true;
        if (z) {
            String M0 = fg6.M0(2131747908, null);
            if (ul.Q1() && !ul.P1()) {
                M0 = M0.replace('\n', ' ');
            }
            this.n.a(M0, true, false);
        }
        ValueAnimator duration = ValueAnimator.ofFloat(this.a, 1.0f).setDuration(250L);
        this.e = duration;
        duration.setInterpolator(lv3.d);
        this.e.addUpdateListener(new tm3(this, (byte) 0));
        this.e.addListener(new um3(this, (byte) 1));
        this.e.start();
    }

    public final void b() {
        int i;
        int i2 = 0;
        if ((getParent() instanceof View) && (((i = this.r) == 2 || i == 3 || i == 4) && ((View) getParent()).getPaddingTop() != 0)) {
            i2 = 0 - (getTop() / 2);
        }
        int i3 = this.r;
        if (i3 == 0 || i3 == 1) {
            i2 -= (int) ((1.0f - this.a) * (a.getCurrentActionBarHeight() / 2.0f));
        }
        float f = i2;
        this.f.setTranslationY(f);
        this.h.setTranslationY(f);
        this.n.setTranslationY(f);
    }

    @Override
    public final void offsetTopAndBottom(int i) {
        super.offsetTopAndBottom(i);
        b();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        b();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size;
        int size2;
        int i3 = this.r;
        if (i3 != 0 && i3 != 1) {
            if (i3 != 2 && i3 != 3 && i3 != 4) {
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ul.M(166.0f), 1073741824));
                return;
            }
            if (getParent() instanceof View) {
                View view = (View) getParent();
                size2 = view.getMeasuredHeight();
                if (view.getPaddingTop() != 0) {
                    size2 -= ul.m;
                }
            } else {
                size2 = View.MeasureSpec.getSize(i2);
            }
            if (size2 == 0) {
                size2 = (ul.q.y - a.getCurrentActionBarHeight()) - ul.m;
            }
            if (getParent() instanceof vm0) {
                size2 -= ((vm0) getParent()).g3;
            }
            ArrayList arrayList = qh7.s1(this.w).s;
            if (!arrayList.isEmpty()) {
                int M = ul.M(72.0f);
                size2 = er8.D(50.0f, (arrayList.size() + (arrayList.size() * M)) - 1, size2);
            }
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
            return;
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824);
        if (getParent() instanceof View) {
            View view2 = (View) getParent();
            size = (view2.getMeasuredHeight() - view2.getPaddingTop()) - view2.getPaddingBottom();
        } else {
            size = View.MeasureSpec.getSize(i2);
        }
        if (size == 0) {
            size = (ul.q.y - a.getCurrentActionBarHeight()) - ul.m;
        }
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec((int) (((ul.M(320.0f) - size) * this.a) + size), 1073741824));
    }

    public void setOnUtyanAnimationEndListener(Runnable runnable) {
        this.b = runnable;
    }

    public void setOnUtyanAnimationUpdateListener(pv2 pv2Var) {
        this.c = pv2Var;
    }
}
