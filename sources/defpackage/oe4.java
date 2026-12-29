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
public abstract class oe4 extends FrameLayout implements rle {
    public int H;
    public final ule a;
    public int b;
    public final su7 c;
    public final FrameLayout d;
    public final zj2 e;
    public final yl7 f;
    public final int h;
    public float n;
    public float r;
    public float s;
    public boolean w;
    public boolean x;
    public boolean y;

    public oe4(Context context, su7 su7Var, ule uleVar, yl7 yl7Var) {
        super(context);
        int i;
        boolean z;
        this.H = -1;
        this.c = su7Var;
        this.f = yl7Var;
        this.h = ViewConfiguration.get(context).getScaledTouchSlop();
        addView(su7Var, euh.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        int M = nm.M(20.0f);
        int i2 = yle.X5;
        ShapeDrawable Z = yle.Z(M, yle.u0(i2, uleVar));
        wme M2 = ane.M(i2);
        frameLayout.setBackground(Z);
        r4 r4Var = null;
        ane.j(frameLayout, Z, M2, null, uleVar);
        frameLayout.setElevation(nm.M(4.0f));
        addView(frameLayout, euh.e(40, 40, 49));
        zj2 zj2Var = new zj2(context);
        this.e = zj2Var;
        float f = zj2Var.c.getDisplayMetrics().density;
        float f2 = 2.5f * f;
        xj2 xj2Var = zj2Var.a;
        xj2Var.h = f2;
        xj2Var.b.setStrokeWidth(f2);
        xj2Var.q = 7.5f * f;
        xj2Var.a(0);
        xj2Var.r = (int) (10.0f * f);
        xj2Var.s = (int) (5.0f * f);
        zj2Var.invalidateSelf();
        float M3 = nm.M(2.25f);
        xj2Var.h = M3;
        xj2Var.b.setStrokeWidth(M3);
        zj2Var.invalidateSelf();
        this.a = uleVar;
        int u0 = yle.u0(yle.xi, uleVar);
        this.b = u0;
        xj2Var.i = new int[]{u0};
        xj2Var.a(0);
        xj2Var.a(0);
        zj2Var.invalidateSelf();
        ImageView imageView = new ImageView(context);
        imageView.setImageDrawable(zj2Var);
        frameLayout.addView(imageView, euh.e(32, 32, 17));
        frameLayout.setImportantForAccessibility(2);
        String M0 = fj6.M0(2131745871, null);
        jx3 jx3Var = new jx3((mu7) this, yl7Var, (byte) 3);
        ArrayList f3 = cif.f(su7Var);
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
                    int[] iArr = cif.d;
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
            s4 s4Var = new s4(null, i, M0, jx3Var, null);
            View.AccessibilityDelegate e = cif.e(su7Var);
            if (e != null) {
                if (e instanceof q4) {
                    r4Var = ((q4) e).a;
                } else {
                    r4Var = new r4(e);
                }
            }
            cif.l(su7Var, r4Var == null ? new r4() : r4Var);
            int a = s4Var.a();
            ArrayList f4 = cif.f(su7Var);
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
            cif.f(su7Var).add(s4Var);
            cif.h(0, su7Var);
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
            zj2 zj2Var = this.e;
            if (!zj2Var.d.isRunning()) {
                zj2Var.start();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oe4.onInterceptTouchEvent(android.view.MotionEvent):boolean");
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
                su7 su7Var = this.c;
                su7Var.animate().cancel();
                su7Var.setTranslationY(this.s);
                float max = (Math.max(Math.min(1.0f, this.s / nm.M(72.0f)) - 0.4f, 0.0f) * 5.0f) / 3.0f;
                zj2 zj2Var = this.e;
                xj2 xj2Var = zj2Var.a;
                xj2 xj2Var2 = zj2Var.a;
                if (!xj2Var.n) {
                    xj2Var.n = true;
                }
                zj2Var.invalidateSelf();
                if (max != xj2Var2.p) {
                    xj2Var2.p = max;
                }
                zj2Var.invalidateSelf();
                xj2Var2.e = 0.0f;
                xj2Var2.f = 0.8f * max;
                zj2Var.invalidateSelf();
                xj2Var2.g = oq1.g(max, 0.4f, -0.25f, 0.5f, Math.max(0.0f, this.s - nm.M(72.0f)) / nm.M(80.0f));
                zj2Var.invalidateSelf();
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
        su7 su7Var = this.c;
        su7Var.animate().cancel();
        if (z) {
            frameLayout.setVisibility(0);
            if (!z2) {
                this.e.start();
            }
            frameLayout.animate().translationY(nm.M(16.0f)).alpha(1.0f).setDuration(180L).start();
            su7Var.animate().translationY(nm.M(72.0f)).setDuration(180L).start();
            return;
        }
        su7Var.animate().translationY(0.0f).setDuration(180L).start();
        frameLayout.animate().translationY(-nm.M(20.0f)).alpha(0.0f).setDuration(180L).withEndAction(new xy3(this, (byte) 21)).start();
    }

    @Override
    public final void updateColors() {
        zj2 zj2Var = this.e;
        if (zj2Var != null) {
            try {
                int u0 = yle.u0(yle.xi, this.a);
                if (u0 != this.b) {
                    this.b = u0;
                    int[] iArr = {u0};
                    xj2 xj2Var = zj2Var.a;
                    xj2Var.i = iArr;
                    xj2Var.a(0);
                    xj2Var.a(0);
                    zj2Var.invalidateSelf();
                }
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
