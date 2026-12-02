package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.HashSet;
public abstract class oc4 extends FrameLayout implements ptb {
    public int E;
    public final stb a;
    public int b;
    public final tq7 c;
    public final FrameLayout d;
    public final tj2 e;
    public final ni7 f;
    public final int h;
    public float n;
    public float r;
    public float s;
    public boolean w;
    public boolean x;
    public boolean y;

    public oc4(Context context, tq7 tq7Var, stb stbVar, ni7 ni7Var) {
        super(context);
        int i;
        boolean z;
        this.E = -1;
        this.c = tq7Var;
        this.f = ni7Var;
        this.h = ViewConfiguration.get(context).getScaledTouchSlop();
        addView(tq7Var, tye.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        int M = ol.M(20.0f);
        int i2 = xtb.d6;
        ShapeDrawable b0 = xtb.b0(M, xtb.v0(i2, stbVar));
        rub M2 = vub.M(i2);
        frameLayout.setBackground(b0);
        r4 r4Var = null;
        vub.j(frameLayout, b0, M2, null, stbVar);
        frameLayout.setElevation(ol.M(4.0f));
        addView(frameLayout, tye.e(40, 40, 49));
        tj2 tj2Var = new tj2(context);
        this.e = tj2Var;
        float f = tj2Var.c.getDisplayMetrics().density;
        float f2 = 2.5f * f;
        rj2 rj2Var = tj2Var.a;
        rj2Var.h = f2;
        rj2Var.b.setStrokeWidth(f2);
        rj2Var.q = 7.5f * f;
        rj2Var.a(0);
        rj2Var.r = (int) (10.0f * f);
        rj2Var.s = (int) (5.0f * f);
        tj2Var.invalidateSelf();
        float M3 = ol.M(2.25f);
        rj2Var.h = M3;
        rj2Var.b.setStrokeWidth(M3);
        tj2Var.invalidateSelf();
        this.a = stbVar;
        int v0 = xtb.v0(xtb.Fi, stbVar);
        this.b = v0;
        rj2Var.i = new int[]{v0};
        rj2Var.a(0);
        rj2Var.a(0);
        tj2Var.invalidateSelf();
        ImageView imageView = new ImageView(context);
        imageView.setImageDrawable(tj2Var);
        frameLayout.addView(imageView, tye.e(32, 32, 17));
        frameLayout.setImportantForAccessibility(2);
        String M0 = pf6.M0(2131746054, null);
        x54 x54Var = new x54((mq7) this, ni7Var, (byte) 1);
        ArrayList f3 = knc.f(tq7Var);
        int i3 = 0;
        while (true) {
            if (i3 < f3.size()) {
                if (TextUtils.equals(M0, ((AccessibilityNodeInfo.AccessibilityAction) ((s4) f3.get(i3)).a).getLabel())) {
                    i = ((s4) f3.get(i3)).a();
                    break;
                }
                i3++;
            } else {
                int i4 = -1;
                int i5 = 0;
                while (true) {
                    int[] iArr = knc.d;
                    if (i5 >= 32 || i4 != -1) {
                        break;
                    }
                    int i6 = iArr[i5];
                    boolean z2 = true;
                    for (int i7 = 0; i7 < f3.size(); i7++) {
                        if (((s4) f3.get(i7)).a() != i6) {
                            z = true;
                        } else {
                            z = false;
                        }
                        z2 &= z;
                    }
                    if (z2) {
                        i4 = i6;
                    }
                    i5++;
                }
                i = i4;
            }
        }
        if (i != -1) {
            s4 s4Var = new s4(null, i, M0, x54Var, null);
            View.AccessibilityDelegate e = knc.e(tq7Var);
            if (e != null) {
                if (e instanceof q4) {
                    r4Var = ((q4) e).a;
                } else {
                    r4Var = new r4(e);
                }
            }
            knc.l(tq7Var, r4Var == null ? new r4() : r4Var);
            int a = s4Var.a();
            ArrayList f4 = knc.f(tq7Var);
            int i8 = 0;
            while (true) {
                if (i8 >= f4.size()) {
                    break;
                } else if (((s4) f4.get(i8)).a() == a) {
                    f4.remove(i8);
                    break;
                } else {
                    i8++;
                }
            }
            knc.f(tq7Var).add(s4Var);
            knc.h(0, tq7Var);
        }
        b();
    }

    public final void a(boolean z) {
        this.w = false;
        this.x = false;
        this.E = -1;
        getParent().requestDisallowInterceptTouchEvent(false);
        if (z) {
            setRefreshing(true);
            this.f.run();
            return;
        }
        setRefreshing(false);
    }

    public final void b() {
        FrameLayout frameLayout = this.d;
        frameLayout.setVisibility(4);
        frameLayout.setTranslationY(-ol.M(48.0f));
        frameLayout.setAlpha(0.0f);
        this.e.stop();
        this.s = 0.0f;
        this.c.setTranslationY(0.0f);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.y) {
            tj2 tj2Var = this.e;
            if (!tj2Var.d.isRunning()) {
                tj2Var.start();
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        this.e.stop();
        this.d.animate().cancel();
        this.c.animate().cancel();
        this.w = false;
        this.x = false;
        this.E = -1;
        if (!this.y) {
            b();
        }
        super.onDetachedFromWindow();
    }

    @Override
    public boolean onInterceptTouchEvent(android.view.MotionEvent r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oc4.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.x) {
            return super.onTouchEvent(motionEvent);
        }
        int findPointerIndex = motionEvent.findPointerIndex(this.E);
        int actionMasked = motionEvent.getActionMasked();
        boolean z = false;
        if (actionMasked != 1) {
            if (actionMasked != 2) {
                if (actionMasked != 3 && actionMasked != 5 && actionMasked != 6) {
                    return true;
                }
                a(false);
                return true;
            } else if (findPointerIndex < 0) {
                a(false);
                return true;
            } else {
                this.s = Math.min(ol.M(112.0f), Math.max(0.0f, ((motionEvent.getY(findPointerIndex) - this.r) - this.h) * 0.5f));
                FrameLayout frameLayout = this.d;
                frameLayout.animate().cancel();
                frameLayout.setVisibility(0);
                frameLayout.setAlpha(Math.min(1.0f, this.s / ol.M(48.0f)));
                frameLayout.setTranslationY((this.s - ol.M(40.0f)) / 2.0f);
                tq7 tq7Var = this.c;
                tq7Var.animate().cancel();
                tq7Var.setTranslationY(this.s);
                float max = (Math.max(Math.min(1.0f, this.s / ol.M(72.0f)) - 0.4f, 0.0f) * 5.0f) / 3.0f;
                tj2 tj2Var = this.e;
                rj2 rj2Var = tj2Var.a;
                rj2 rj2Var2 = tj2Var.a;
                if (!rj2Var.n) {
                    rj2Var.n = true;
                }
                tj2Var.invalidateSelf();
                if (max != rj2Var2.p) {
                    rj2Var2.p = max;
                }
                tj2Var.invalidateSelf();
                rj2Var2.e = 0.0f;
                rj2Var2.f = 0.8f * max;
                tj2Var.invalidateSelf();
                rj2Var2.g = cq1.g(max, 0.4f, -0.25f, 0.5f, Math.max(0.0f, this.s - ol.M(72.0f)) / ol.M(80.0f));
                tj2Var.invalidateSelf();
                return true;
            }
        }
        if (this.s >= ol.M(72.0f)) {
            z = true;
        }
        a(z);
        return true;
    }

    public void setIndicatorTop(int i) {
        FrameLayout frameLayout = this.d;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
        if (layoutParams.topMargin == i) {
            return;
        }
        layoutParams.topMargin = i;
        frameLayout.requestLayout();
    }

    public void setRefreshing(boolean z) {
        boolean z2 = this.y;
        this.y = z;
        FrameLayout frameLayout = this.d;
        frameLayout.animate().cancel();
        tq7 tq7Var = this.c;
        tq7Var.animate().cancel();
        if (z) {
            frameLayout.setVisibility(0);
            if (!z2) {
                this.e.start();
            }
            frameLayout.animate().translationY(ol.M(16.0f)).alpha(1.0f).setDuration(180L).start();
            tq7Var.animate().translationY(ol.M(72.0f)).setDuration(180L).start();
            return;
        }
        tq7Var.animate().translationY(0.0f).setDuration(180L).start();
        frameLayout.animate().translationY(-ol.M(20.0f)).alpha(0.0f).setDuration(180L).withEndAction(new xx3(this, (byte) 15)).start();
    }

    @Override
    public final void updateColors() {
        tj2 tj2Var = this.e;
        if (tj2Var != null) {
            try {
                int v0 = xtb.v0(xtb.Fi, this.a);
                if (v0 != this.b) {
                    this.b = v0;
                    int[] iArr = {v0};
                    rj2 rj2Var = tj2Var.a;
                    rj2Var.i = iArr;
                    rj2Var.a(0);
                    rj2Var.a(0);
                    tj2Var.invalidateSelf();
                }
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
