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
public abstract class ni4 extends FrameLayout implements e8c {
    public int H;
    public final h8c a;
    public int b;
    public final x08 c;
    public final FrameLayout d;
    public final um2 e;
    public final ds7 f;
    public final int h;
    public float n;
    public float r;
    public float s;
    public boolean w;
    public boolean x;
    public boolean y;

    public ni4(Context context, x08 x08Var, h8c h8cVar, ds7 ds7Var) {
        super(context);
        int i;
        boolean z;
        this.H = -1;
        this.c = x08Var;
        this.f = ds7Var;
        this.h = ViewConfiguration.get(context).getScaledTouchSlop();
        addView(x08Var, mgf.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        int M = cn.M(20.0f);
        int i2 = l8c.X5;
        ShapeDrawable Z = l8c.Z(M, l8c.u0(i2, h8cVar));
        j9c M2 = n9c.M(i2);
        frameLayout.setBackground(Z);
        r4 r4Var = null;
        n9c.j(frameLayout, Z, M2, null, h8cVar);
        frameLayout.setElevation(cn.M(4.0f));
        addView(frameLayout, mgf.e(40, 40, 49));
        um2 um2Var = new um2(context);
        this.e = um2Var;
        float f = um2Var.c.getDisplayMetrics().density;
        float f2 = 2.5f * f;
        sm2 sm2Var = um2Var.a;
        sm2Var.h = f2;
        sm2Var.b.setStrokeWidth(f2);
        sm2Var.q = 7.5f * f;
        sm2Var.a(0);
        sm2Var.r = (int) (10.0f * f);
        sm2Var.s = (int) (5.0f * f);
        um2Var.invalidateSelf();
        float M3 = cn.M(2.25f);
        sm2Var.h = M3;
        sm2Var.b.setStrokeWidth(M3);
        um2Var.invalidateSelf();
        this.a = h8cVar;
        int u0 = l8c.u0(l8c.xi, h8cVar);
        this.b = u0;
        sm2Var.i = new int[]{u0};
        sm2Var.a(0);
        sm2Var.a(0);
        um2Var.invalidateSelf();
        ImageView imageView = new ImageView(context);
        imageView.setImageDrawable(um2Var);
        frameLayout.addView(imageView, mgf.e(32, 32, 17));
        frameLayout.setImportantForAccessibility(2);
        String M0 = xo6.M0(2131745901, null);
        x44 x44Var = new x44((r08) this, ds7Var, (byte) 2);
        ArrayList f3 = m4d.f(x08Var);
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
                    int[] iArr = m4d.d;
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
            s4 s4Var = new s4(null, i, M0, x44Var, null);
            View.AccessibilityDelegate e = m4d.e(x08Var);
            if (e != null) {
                if (e instanceof q4) {
                    r4Var = ((q4) e).a;
                } else {
                    r4Var = new r4(e);
                }
            }
            m4d.l(x08Var, r4Var == null ? new r4() : r4Var);
            int a = s4Var.a();
            ArrayList f4 = m4d.f(x08Var);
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
            m4d.f(x08Var).add(s4Var);
            m4d.h(0, x08Var);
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
        frameLayout.setTranslationY(-cn.M(48.0f));
        frameLayout.setAlpha(0.0f);
        this.e.stop();
        this.s = 0.0f;
        this.c.setTranslationY(0.0f);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.y) {
            um2 um2Var = this.e;
            if (!um2Var.d.isRunning()) {
                um2Var.start();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ni4.onInterceptTouchEvent(android.view.MotionEvent):boolean");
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
                this.s = Math.min(cn.M(112.0f), Math.max(0.0f, ((motionEvent.getY(findPointerIndex) - this.r) - this.h) * 0.5f));
                FrameLayout frameLayout = this.d;
                frameLayout.animate().cancel();
                frameLayout.setVisibility(0);
                frameLayout.setAlpha(Math.min(1.0f, this.s / cn.M(48.0f)));
                frameLayout.setTranslationY((this.s - cn.M(40.0f)) / 2.0f);
                x08 x08Var = this.c;
                x08Var.animate().cancel();
                x08Var.setTranslationY(this.s);
                float max = (Math.max(Math.min(1.0f, this.s / cn.M(72.0f)) - 0.4f, 0.0f) * 5.0f) / 3.0f;
                um2 um2Var = this.e;
                sm2 sm2Var = um2Var.a;
                sm2 sm2Var2 = um2Var.a;
                if (!sm2Var.n) {
                    sm2Var.n = true;
                }
                um2Var.invalidateSelf();
                if (max != sm2Var2.p) {
                    sm2Var2.p = max;
                }
                um2Var.invalidateSelf();
                sm2Var2.e = 0.0f;
                sm2Var2.f = 0.8f * max;
                um2Var.invalidateSelf();
                sm2Var2.g = ds1.g(max, 0.4f, -0.25f, 0.5f, Math.max(0.0f, this.s - cn.M(72.0f)) / cn.M(80.0f));
                um2Var.invalidateSelf();
                return true;
            }
        }
        if (this.s >= cn.M(72.0f)) {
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
        x08 x08Var = this.c;
        x08Var.animate().cancel();
        if (z) {
            frameLayout.setVisibility(0);
            if (!z2) {
                this.e.start();
            }
            frameLayout.animate().translationY(cn.M(16.0f)).alpha(1.0f).setDuration(180L).start();
            x08Var.animate().translationY(cn.M(72.0f)).setDuration(180L).start();
            return;
        }
        x08Var.animate().translationY(0.0f).setDuration(180L).start();
        frameLayout.animate().translationY(-cn.M(20.0f)).alpha(0.0f).setDuration(180L).withEndAction(new j24(this, (byte) 20)).start();
    }

    @Override
    public final void updateColors() {
        um2 um2Var = this.e;
        if (um2Var != null) {
            try {
                int u0 = l8c.u0(l8c.xi, this.a);
                if (u0 != this.b) {
                    this.b = u0;
                    int[] iArr = {u0};
                    sm2 sm2Var = um2Var.a;
                    sm2Var.i = iArr;
                    sm2Var.a(0);
                    sm2Var.a(0);
                    um2Var.invalidateSelf();
                }
            } catch (Exception e) {
                tk4.g(e, true);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
