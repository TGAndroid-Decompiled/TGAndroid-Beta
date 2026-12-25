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
public abstract class li4 extends FrameLayout implements w6c {
    public int H;
    public final z6c a;
    public int b;
    public final j08 c;
    public final FrameLayout d;
    public final sm2 e;
    public final pr7 f;
    public final int h;
    public float n;
    public float r;
    public float s;
    public boolean w;
    public boolean x;
    public boolean y;

    public li4(Context context, j08 j08Var, z6c z6cVar, pr7 pr7Var) {
        super(context);
        int i;
        boolean z;
        this.H = -1;
        this.c = j08Var;
        this.f = pr7Var;
        this.h = ViewConfiguration.get(context).getScaledTouchSlop();
        addView(j08Var, eff.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        int M = cn.M(20.0f);
        int i2 = d7c.X5;
        ShapeDrawable Z = d7c.Z(M, d7c.u0(i2, z6cVar));
        b8c M2 = f8c.M(i2);
        frameLayout.setBackground(Z);
        r4 r4Var = null;
        f8c.j(frameLayout, Z, M2, null, z6cVar);
        frameLayout.setElevation(cn.M(4.0f));
        addView(frameLayout, eff.e(40, 40, 49));
        sm2 sm2Var = new sm2(context);
        this.e = sm2Var;
        float f = sm2Var.c.getDisplayMetrics().density;
        float f2 = 2.5f * f;
        qm2 qm2Var = sm2Var.a;
        qm2Var.h = f2;
        qm2Var.b.setStrokeWidth(f2);
        qm2Var.q = 7.5f * f;
        qm2Var.a(0);
        qm2Var.r = (int) (10.0f * f);
        qm2Var.s = (int) (5.0f * f);
        sm2Var.invalidateSelf();
        float M3 = cn.M(2.25f);
        qm2Var.h = M3;
        qm2Var.b.setStrokeWidth(M3);
        sm2Var.invalidateSelf();
        this.a = z6cVar;
        int u0 = d7c.u0(d7c.xi, z6cVar);
        this.b = u0;
        qm2Var.i = new int[]{u0};
        qm2Var.a(0);
        qm2Var.a(0);
        sm2Var.invalidateSelf();
        ImageView imageView = new ImageView(context);
        imageView.setImageDrawable(sm2Var);
        frameLayout.addView(imageView, eff.e(32, 32, 17));
        frameLayout.setImportantForAccessibility(2);
        String M0 = uo6.M0(2131745904, null);
        v44 v44Var = new v44((d08) this, pr7Var, (byte) 2);
        ArrayList f3 = b3d.f(j08Var);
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
                    int[] iArr = b3d.d;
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
            s4 s4Var = new s4(null, i, M0, v44Var, null);
            View.AccessibilityDelegate e = b3d.e(j08Var);
            if (e != null) {
                if (e instanceof q4) {
                    r4Var = ((q4) e).a;
                } else {
                    r4Var = new r4(e);
                }
            }
            b3d.l(j08Var, r4Var == null ? new r4() : r4Var);
            int a = s4Var.a();
            ArrayList f4 = b3d.f(j08Var);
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
            b3d.f(j08Var).add(s4Var);
            b3d.h(0, j08Var);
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
            sm2 sm2Var = this.e;
            if (!sm2Var.d.isRunning()) {
                sm2Var.start();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.li4.onInterceptTouchEvent(android.view.MotionEvent):boolean");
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
                j08 j08Var = this.c;
                j08Var.animate().cancel();
                j08Var.setTranslationY(this.s);
                float max = (Math.max(Math.min(1.0f, this.s / cn.M(72.0f)) - 0.4f, 0.0f) * 5.0f) / 3.0f;
                sm2 sm2Var = this.e;
                qm2 qm2Var = sm2Var.a;
                qm2 qm2Var2 = sm2Var.a;
                if (!qm2Var.n) {
                    qm2Var.n = true;
                }
                sm2Var.invalidateSelf();
                if (max != qm2Var2.p) {
                    qm2Var2.p = max;
                }
                sm2Var.invalidateSelf();
                qm2Var2.e = 0.0f;
                qm2Var2.f = 0.8f * max;
                sm2Var.invalidateSelf();
                qm2Var2.g = bs1.g(max, 0.4f, -0.25f, 0.5f, Math.max(0.0f, this.s - cn.M(72.0f)) / cn.M(80.0f));
                sm2Var.invalidateSelf();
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
        j08 j08Var = this.c;
        j08Var.animate().cancel();
        if (z) {
            frameLayout.setVisibility(0);
            if (!z2) {
                this.e.start();
            }
            frameLayout.animate().translationY(cn.M(16.0f)).alpha(1.0f).setDuration(180L).start();
            j08Var.animate().translationY(cn.M(72.0f)).setDuration(180L).start();
            return;
        }
        j08Var.animate().translationY(0.0f).setDuration(180L).start();
        frameLayout.animate().translationY(-cn.M(20.0f)).alpha(0.0f).setDuration(180L).withEndAction(new b24(this, (byte) 21)).start();
    }

    @Override
    public final void updateColors() {
        sm2 sm2Var = this.e;
        if (sm2Var != null) {
            try {
                int u0 = d7c.u0(d7c.xi, this.a);
                if (u0 != this.b) {
                    this.b = u0;
                    int[] iArr = {u0};
                    qm2 qm2Var = sm2Var.a;
                    qm2Var.i = iArr;
                    qm2Var.a(0);
                    qm2Var.a(0);
                    sm2Var.invalidateSelf();
                }
            } catch (Exception e) {
                rk4.g(e, true);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
