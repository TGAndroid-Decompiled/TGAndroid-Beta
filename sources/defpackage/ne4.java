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
public abstract class ne4 extends FrameLayout implements tie {
    public int H;
    public final wie a;
    public int b;
    public final nt7 c;
    public final FrameLayout d;
    public final yj2 e;
    public final sk7 f;
    public final int h;
    public float n;
    public float r;
    public float s;
    public boolean w;
    public boolean x;
    public boolean y;

    public ne4(Context context, nt7 nt7Var, wie wieVar, sk7 sk7Var) {
        super(context);
        int i;
        boolean z;
        this.H = -1;
        this.c = nt7Var;
        this.f = sk7Var;
        this.h = ViewConfiguration.get(context).getScaledTouchSlop();
        addView(nt7Var, nqh.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        int M = nm.M(20.0f);
        int i2 = aje.X5;
        ShapeDrawable Z = aje.Z(M, aje.u0(i2, wieVar));
        yje M2 = cke.M(i2);
        frameLayout.setBackground(Z);
        r4 r4Var = null;
        cke.j(frameLayout, Z, M2, null, wieVar);
        frameLayout.setElevation(nm.M(4.0f));
        addView(frameLayout, nqh.e(40, 40, 49));
        yj2 yj2Var = new yj2(context);
        this.e = yj2Var;
        float f = yj2Var.c.getDisplayMetrics().density;
        float f2 = 2.5f * f;
        wj2 wj2Var = yj2Var.a;
        wj2Var.h = f2;
        wj2Var.b.setStrokeWidth(f2);
        wj2Var.q = 7.5f * f;
        wj2Var.a(0);
        wj2Var.r = (int) (10.0f * f);
        wj2Var.s = (int) (5.0f * f);
        yj2Var.invalidateSelf();
        float M3 = nm.M(2.25f);
        wj2Var.h = M3;
        wj2Var.b.setStrokeWidth(M3);
        yj2Var.invalidateSelf();
        this.a = wieVar;
        int u0 = aje.u0(aje.xi, wieVar);
        this.b = u0;
        wj2Var.i = new int[]{u0};
        wj2Var.a(0);
        wj2Var.a(0);
        yj2Var.invalidateSelf();
        ImageView imageView = new ImageView(context);
        imageView.setImageDrawable(yj2Var);
        frameLayout.addView(imageView, nqh.e(32, 32, 17));
        frameLayout.setImportantForAccessibility(2);
        String M0 = ki6.M0(2131745904, null);
        ix3 ix3Var = new ix3((ht7) this, sk7Var, (byte) 3);
        ArrayList f3 = fef.f(nt7Var);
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
                    int[] iArr = fef.d;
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
            s4 s4Var = new s4(null, i, M0, ix3Var, null);
            View.AccessibilityDelegate e = fef.e(nt7Var);
            if (e != null) {
                if (e instanceof q4) {
                    r4Var = ((q4) e).a;
                } else {
                    r4Var = new r4(e);
                }
            }
            fef.l(nt7Var, r4Var == null ? new r4() : r4Var);
            int a = s4Var.a();
            ArrayList f4 = fef.f(nt7Var);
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
            fef.f(nt7Var).add(s4Var);
            fef.h(0, nt7Var);
        }
        b();
    }

    public final void a(boolean z) {
        this.w = false;
        this.x = false;
        this.H = -1;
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
        frameLayout.setTranslationY(-nm.M(48.0f));
        frameLayout.setAlpha(0.0f);
        this.e.stop();
        this.s = 0.0f;
        this.c.setTranslationY(0.0f);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.y) {
            yj2 yj2Var = this.e;
            if (!yj2Var.d.isRunning()) {
                yj2Var.start();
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
        this.H = -1;
        if (!this.y) {
            b();
        }
        super.onDetachedFromWindow();
    }

    @Override
    public boolean onInterceptTouchEvent(android.view.MotionEvent r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ne4.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.x) {
            return super.onTouchEvent(motionEvent);
        }
        int findPointerIndex = motionEvent.findPointerIndex(this.H);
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
                this.s = Math.min(nm.M(112.0f), Math.max(0.0f, ((motionEvent.getY(findPointerIndex) - this.r) - this.h) * 0.5f));
                FrameLayout frameLayout = this.d;
                frameLayout.animate().cancel();
                frameLayout.setVisibility(0);
                frameLayout.setAlpha(Math.min(1.0f, this.s / nm.M(48.0f)));
                frameLayout.setTranslationY((this.s - nm.M(40.0f)) / 2.0f);
                nt7 nt7Var = this.c;
                nt7Var.animate().cancel();
                nt7Var.setTranslationY(this.s);
                float max = (Math.max(Math.min(1.0f, this.s / nm.M(72.0f)) - 0.4f, 0.0f) * 5.0f) / 3.0f;
                yj2 yj2Var = this.e;
                wj2 wj2Var = yj2Var.a;
                wj2 wj2Var2 = yj2Var.a;
                if (!wj2Var.n) {
                    wj2Var.n = true;
                }
                yj2Var.invalidateSelf();
                if (max != wj2Var2.p) {
                    wj2Var2.p = max;
                }
                yj2Var.invalidateSelf();
                wj2Var2.e = 0.0f;
                wj2Var2.f = 0.8f * max;
                yj2Var.invalidateSelf();
                wj2Var2.g = mq1.g(max, 0.4f, -0.25f, 0.5f, Math.max(0.0f, this.s - nm.M(72.0f)) / nm.M(80.0f));
                yj2Var.invalidateSelf();
                return true;
            }
        }
        if (this.s >= nm.M(72.0f)) {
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
        nt7 nt7Var = this.c;
        nt7Var.animate().cancel();
        if (z) {
            frameLayout.setVisibility(0);
            if (!z2) {
                this.e.start();
            }
            frameLayout.animate().translationY(nm.M(16.0f)).alpha(1.0f).setDuration(180L).start();
            nt7Var.animate().translationY(nm.M(72.0f)).setDuration(180L).start();
            return;
        }
        nt7Var.animate().translationY(0.0f).setDuration(180L).start();
        frameLayout.animate().translationY(-nm.M(20.0f)).alpha(0.0f).setDuration(180L).withEndAction(new wy3(this, (byte) 21)).start();
    }

    @Override
    public final void updateColors() {
        yj2 yj2Var = this.e;
        if (yj2Var != null) {
            try {
                int u0 = aje.u0(aje.xi, this.a);
                if (u0 != this.b) {
                    this.b = u0;
                    int[] iArr = {u0};
                    wj2 wj2Var = yj2Var.a;
                    wj2Var.i = iArr;
                    wj2Var.a(0);
                    wj2Var.a(0);
                    yj2Var.invalidateSelf();
                }
            } catch (Exception e) {
                tg4.g(e, true);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
