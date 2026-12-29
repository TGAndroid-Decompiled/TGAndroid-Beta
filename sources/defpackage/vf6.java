package defpackage;

import android.animation.LayoutTransition;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.graphics.Canvas;
import android.graphics.RenderNode;
import android.os.SystemClock;
import android.text.SpannableStringBuilder;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.LaunchActivity;
public final class vf6 extends LinearLayout {
    public final ArrayList a;
    public RenderNode b;
    public float c;
    public xf5 d;
    public Runnable e;
    public int f;
    public final yy5 h;

    public vf6(LaunchActivity launchActivity) {
        super(launchActivity);
        this.a = new ArrayList();
        this.h = new yy5(this, (byte) 12);
        setOrientation(1);
        setGravity(80);
        setPadding(nm.M(22.0f), 0, nm.M(22.0f), 0);
        setClipToPadding(false);
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.enableTransitionType(4);
        layoutTransition.setDuration(320L);
        i63 i63Var = i63.h;
        layoutTransition.setInterpolator(4, i63Var);
        layoutTransition.setInterpolator(0, i63Var);
        layoutTransition.setInterpolator(1, i63Var);
        Property property = View.ALPHA;
        layoutTransition.setAnimator(2, ObjectAnimator.ofPropertyValuesHolder(null, PropertyValuesHolder.ofFloat(property, 0.0f, 1.0f), PropertyValuesHolder.ofFloat(View.SCALE_X, 0.6f, 1.0f), PropertyValuesHolder.ofFloat(View.SCALE_Y, 0.6f, 1.0f)));
        layoutTransition.setInterpolator(2, i63Var);
        layoutTransition.setAnimator(3, ObjectAnimator.ofFloat((Object) null, property, 1.0f, 0.0f));
        layoutTransition.setStartDelay(2, 0L);
        layoutTransition.setStartDelay(0, 0L);
        layoutTransition.setStartDelay(3, 0L);
        layoutTransition.setStartDelay(1, 0L);
        setLayoutTransition(layoutTransition);
    }

    public final void a(int i, long j, long j2, String str, boolean z) {
        uf6 uf6Var;
        String str2;
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                uf6Var = (uf6) obj;
                if (uf6Var.a == j2) {
                    break;
                }
            } else {
                uf6Var = null;
                break;
            }
        }
        if (uf6Var == null) {
            if (!str.trim().isEmpty()) {
                uf6Var = new uf6(this, getContext(), j2);
                TLObject f2 = mk7.w1(i).f2(j);
                if (f2 instanceof k2d) {
                    str2 = faf.k((k2d) f2, true);
                } else if (f2 instanceof bxb) {
                    str2 = ((bxb) f2).title;
                } else {
                    str2 = "";
                }
                sd0 sd0Var = new sd0((ule) null);
                sd0Var.q(f2);
                uf6Var.d.S(f2, sd0Var, null);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str2);
                spannableStringBuilder.setSpan(new s6f(nm.o()), 0, spannableStringBuilder.length(), 33);
                spannableStringBuilder.append((CharSequence) "  ");
                uf6Var.x = spannableStringBuilder.length();
                uf6Var.e.setText(spannableStringBuilder, TextView.BufferType.EDITABLE);
                arrayList.add(uf6Var);
                addView(uf6Var, euh.k(0.0f, 6.0f, 0.0f, 0.0f, -1, -2));
                while (arrayList.size() > 3) {
                    View view = (uf6) arrayList.get(0);
                    arrayList.remove(view);
                    removeView(view);
                }
            } else {
                return;
            }
        }
        uf6Var.f.e(uf6Var.x, -1, str.trim());
        uf6Var.b = z;
        uf6Var.c = SystemClock.uptimeMillis();
        Runnable runnable = this.h;
        removeCallbacks(runnable);
        if (!arrayList.isEmpty()) {
            postDelayed(runnable, 500L);
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        float height = getHeight();
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && childAt.getAlpha() > 0.0f) {
                height = Math.min(height, childAt.getY() - nm.M(6.0f));
            }
        }
        int max = Math.max(0, Math.round(getHeight() - height));
        if (max != this.f) {
            this.f = max;
            Runnable runnable = this.e;
            if (runnable != null) {
                post(runnable);
            }
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    public int getContentHeight() {
        return this.f;
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.h);
    }

    public void setOnContentHeightChanged(Runnable runnable) {
        this.e = runnable;
    }
}
