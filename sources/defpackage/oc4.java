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
    public final uj2 e;
    public final oi7 f;
    public final int h;
    public float n;
    public float r;
    public float s;
    public boolean w;
    public boolean x;
    public boolean y;

    public oc4(Context context, tq7 tq7Var, stb stbVar, oi7 oi7Var) {
        super(context);
        int i;
        boolean z;
        this.E = -1;
        this.c = tq7Var;
        this.f = oi7Var;
        this.h = ViewConfiguration.get(context).getScaledTouchSlop();
        addView(tq7Var, sye.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        int M = pl.M(20.0f);
        int i2 = wtb.d6;
        ShapeDrawable b0 = wtb.b0(M, wtb.v0(i2, stbVar));
        qub M2 = uub.M(i2);
        frameLayout.setBackground(b0);
        r4 r4Var = null;
        uub.j(frameLayout, b0, M2, null, stbVar);
        frameLayout.setElevation(pl.M(4.0f));
        addView(frameLayout, sye.e(40, 40, 49));
        uj2 uj2Var = new uj2(context);
        this.e = uj2Var;
        float f = uj2Var.c.getDisplayMetrics().density;
        float f2 = 2.5f * f;
        sj2 sj2Var = uj2Var.a;
        sj2Var.h = f2;
        sj2Var.b.setStrokeWidth(f2);
        sj2Var.q = 7.5f * f;
        sj2Var.a(0);
        sj2Var.r = (int) (10.0f * f);
        sj2Var.s = (int) (5.0f * f);
        uj2Var.invalidateSelf();
        float M3 = pl.M(2.25f);
        sj2Var.h = M3;
        sj2Var.b.setStrokeWidth(M3);
        uj2Var.invalidateSelf();
        this.a = stbVar;
        int v0 = wtb.v0(wtb.Fi, stbVar);
        this.b = v0;
        sj2Var.i = new int[]{v0};
        sj2Var.a(0);
        sj2Var.a(0);
        uj2Var.invalidateSelf();
        ImageView imageView = new ImageView(context);
        imageView.setImageDrawable(uj2Var);
        frameLayout.addView(imageView, sye.e(32, 32, 17));
        frameLayout.setImportantForAccessibility(2);
        String M0 = qf6.M0(2131746054, null);
        y54 y54Var = new y54((mq7) this, oi7Var, (byte) 1);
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
            s4 s4Var = new s4(null, i, M0, y54Var, null);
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
        frameLayout.setTranslationY(-pl.M(48.0f));
        frameLayout.setAlpha(0.0f);
        this.e.stop();
        this.s = 0.0f;
        this.c.setTranslationY(0.0f);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.y) {
            uj2 uj2Var = this.e;
            if (!uj2Var.d.isRunning()) {
                uj2Var.start();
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
                this.s = Math.min(pl.M(112.0f), Math.max(0.0f, ((motionEvent.getY(findPointerIndex) - this.r) - this.h) * 0.5f));
                FrameLayout frameLayout = this.d;
                frameLayout.animate().cancel();
                frameLayout.setVisibility(0);
                frameLayout.setAlpha(Math.min(1.0f, this.s / pl.M(48.0f)));
                frameLayout.setTranslationY((this.s - pl.M(40.0f)) / 2.0f);
                tq7 tq7Var = this.c;
                tq7Var.animate().cancel();
                tq7Var.setTranslationY(this.s);
                float max = (Math.max(Math.min(1.0f, this.s / pl.M(72.0f)) - 0.4f, 0.0f) * 5.0f) / 3.0f;
                uj2 uj2Var = this.e;
                sj2 sj2Var = uj2Var.a;
                sj2 sj2Var2 = uj2Var.a;
                if (!sj2Var.n) {
                    sj2Var.n = true;
                }
                uj2Var.invalidateSelf();
                if (max != sj2Var2.p) {
                    sj2Var2.p = max;
                }
                uj2Var.invalidateSelf();
                sj2Var2.e = 0.0f;
                sj2Var2.f = 0.8f * max;
                uj2Var.invalidateSelf();
                sj2Var2.g = dq1.h(max, 0.4f, -0.25f, 0.5f, Math.max(0.0f, this.s - pl.M(72.0f)) / pl.M(80.0f));
                uj2Var.invalidateSelf();
                return true;
            }
        }
        if (this.s >= pl.M(72.0f)) {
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
            frameLayout.animate().translationY(pl.M(16.0f)).alpha(1.0f).setDuration(180L).start();
            tq7Var.animate().translationY(pl.M(72.0f)).setDuration(180L).start();
            return;
        }
        tq7Var.animate().translationY(0.0f).setDuration(180L).start();
        frameLayout.animate().translationY(-pl.M(20.0f)).alpha(0.0f).setDuration(180L).withEndAction(new yx3(this, (byte) 15)).start();
    }

    @Override
    public final void updateColors() {
        uj2 uj2Var = this.e;
        if (uj2Var != null) {
            try {
                int v0 = wtb.v0(wtb.Fi, this.a);
                if (v0 != this.b) {
                    this.b = v0;
                    int[] iArr = {v0};
                    sj2 sj2Var = uj2Var.a;
                    sj2Var.i = iArr;
                    sj2Var.a(0);
                    sj2Var.a(0);
                    uj2Var.invalidateSelf();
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
