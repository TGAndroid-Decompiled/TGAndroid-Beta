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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class em6 extends LinearLayout {
    public final ArrayList a;
    public RenderNode b;
    public float c;
    public fl5 d;
    public Runnable e;
    public int f;
    public final u46 h;

    public em6(LaunchActivity launchActivity) {
        super(launchActivity);
        this.a = new ArrayList();
        this.h = new u46(this, (byte) 10);
        setOrientation(1);
        setGravity(80);
        setPadding(cn.M(22.0f), 0, cn.M(22.0f), 0);
        setClipToPadding(false);
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.enableTransitionType(4);
        layoutTransition.setDuration(320L);
        m93 m93Var = m93.h;
        layoutTransition.setInterpolator(4, m93Var);
        layoutTransition.setInterpolator(0, m93Var);
        layoutTransition.setInterpolator(1, m93Var);
        Property property = View.ALPHA;
        layoutTransition.setAnimator(2, ObjectAnimator.ofPropertyValuesHolder(null, PropertyValuesHolder.ofFloat(property, 0.0f, 1.0f), PropertyValuesHolder.ofFloat(View.SCALE_X, 0.6f, 1.0f), PropertyValuesHolder.ofFloat(View.SCALE_Y, 0.6f, 1.0f)));
        layoutTransition.setInterpolator(2, m93Var);
        layoutTransition.setAnimator(3, ObjectAnimator.ofFloat((Object) null, property, 1.0f, 0.0f));
        layoutTransition.setStartDelay(2, 0L);
        layoutTransition.setStartDelay(0, 0L);
        layoutTransition.setStartDelay(3, 0L);
        layoutTransition.setStartDelay(1, 0L);
        setLayoutTransition(layoutTransition);
    }

    public final void a(int i, long j, long j2, String str, boolean z) {
        dm6 dm6Var;
        String str2;
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                dm6Var = (dm6) obj;
                if (dm6Var.a == j2) {
                    break;
                }
            } else {
                dm6Var = null;
                break;
            }
        }
        if (dm6Var == null) {
            if (!str.trim().isEmpty()) {
                dm6Var = new dm6(this, getContext(), j2);
                TLObject e2 = pq7.v1(i).e2(j);
                if (e2 instanceof TLRPC.User) {
                    str2 = uwc.k((TLRPC.User) e2, true);
                } else if (e2 instanceof TLRPC.Chat) {
                    str2 = ((TLRPC.Chat) e2).title;
                } else {
                    str2 = "";
                }
                le0 le0Var = new le0((h8c) null);
                le0Var.o(e2);
                dm6Var.d.T(e2, le0Var, null);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str2);
                spannableStringBuilder.setSpan(new etc(cn.o()), 0, spannableStringBuilder.length(), 33);
                spannableStringBuilder.append((CharSequence) "  ");
                dm6Var.x = spannableStringBuilder.length();
                dm6Var.e.setText(spannableStringBuilder, TextView.BufferType.EDITABLE);
                arrayList.add(dm6Var);
                addView(dm6Var, mgf.k(0.0f, 6.0f, 0.0f, 0.0f, -1, -2));
                while (arrayList.size() > 3) {
                    View view = (dm6) arrayList.get(0);
                    arrayList.remove(view);
                    removeView(view);
                }
            } else {
                return;
            }
        }
        dm6Var.f.e(dm6Var.x, -1, str.trim());
        dm6Var.b = z;
        dm6Var.c = SystemClock.uptimeMillis();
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
                height = Math.min(height, childAt.getY() - cn.M(6.0f));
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
