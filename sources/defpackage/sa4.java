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
public final class sa4 extends FrameLayout implements hqb {
    public int E;
    public final kqb a;
    public int b;
    public final vn7 c;
    public final FrameLayout d;
    public final mi2 e;
    public final vf7 f;
    public final int h;
    public float n;
    public float r;
    public float s;
    public boolean w;
    public boolean x;
    public boolean y;

    public sa4(Context context, vn7 vn7Var, kqb kqbVar, vf7 vf7Var) {
        super(context);
        int i;
        boolean z;
        this.E = -1;
        this.c = vn7Var;
        this.f = vf7Var;
        this.h = ViewConfiguration.get(context).getScaledTouchSlop();
        addView(vn7Var, que.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        int M = gl.M(20.0f);
        int i2 = pqb.d6;
        ShapeDrawable b0 = pqb.b0(M, pqb.v0(i2, kqbVar));
        jrb M2 = nrb.M(i2);
        frameLayout.setBackground(b0);
        r4 r4Var = null;
        nrb.j(frameLayout, b0, M2, null, kqbVar);
        frameLayout.setElevation(gl.M(4.0f));
        addView(frameLayout, que.e(40, 40, 49));
        mi2 mi2Var = new mi2(context);
        this.e = mi2Var;
        float f = mi2Var.c.getDisplayMetrics().density;
        float f2 = 2.5f * f;
        ki2 ki2Var = mi2Var.a;
        ki2Var.h = f2;
        ki2Var.b.setStrokeWidth(f2);
        ki2Var.q = 7.5f * f;
        ki2Var.a(0);
        ki2Var.r = (int) (10.0f * f);
        ki2Var.s = (int) (5.0f * f);
        mi2Var.invalidateSelf();
        float M3 = gl.M(2.25f);
        ki2Var.h = M3;
        ki2Var.b.setStrokeWidth(M3);
        mi2Var.invalidateSelf();
        this.a = kqbVar;
        int v0 = pqb.v0(pqb.Fi, kqbVar);
        this.b = v0;
        ki2Var.i = new int[]{v0};
        ki2Var.a(0);
        ki2Var.a(0);
        mi2Var.invalidateSelf();
        ImageView imageView = new ImageView(context);
        imageView.setImageDrawable(mi2Var);
        frameLayout.addView(imageView, que.e(32, 32, 17));
        frameLayout.setImportantForAccessibility(2);
        String M0 = sc6.M0(2131746059, null);
        d44 d44Var = new d44(this, vf7Var, (byte) 1);
        ArrayList f3 = zjc.f(vn7Var);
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
                    int[] iArr = zjc.d;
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
            s4 s4Var = new s4(null, i, M0, d44Var, null);
            View.AccessibilityDelegate e = zjc.e(vn7Var);
            if (e != null) {
                if (e instanceof q4) {
                    r4Var = ((q4) e).a;
                } else {
                    r4Var = new r4(e);
                }
            }
            zjc.l(vn7Var, r4Var == null ? new r4() : r4Var);
            int a = s4Var.a();
            ArrayList f4 = zjc.f(vn7Var);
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
            zjc.f(vn7Var).add(s4Var);
            zjc.h(0, vn7Var);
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
        frameLayout.setTranslationY(-gl.M(48.0f));
        frameLayout.setAlpha(0.0f);
        this.e.stop();
        this.s = 0.0f;
        this.c.setTranslationY(0.0f);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.y) {
            mi2 mi2Var = this.e;
            if (!mi2Var.d.isRunning()) {
                mi2Var.start();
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
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sa4.onInterceptTouchEvent(android.view.MotionEvent):boolean");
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
                this.s = Math.min(gl.M(112.0f), Math.max(0.0f, ((motionEvent.getY(findPointerIndex) - this.r) - this.h) * 0.5f));
                FrameLayout frameLayout = this.d;
                frameLayout.animate().cancel();
                frameLayout.setVisibility(0);
                frameLayout.setAlpha(Math.min(1.0f, this.s / gl.M(48.0f)));
                frameLayout.setTranslationY((this.s - gl.M(40.0f)) / 2.0f);
                vn7 vn7Var = this.c;
                vn7Var.animate().cancel();
                vn7Var.setTranslationY(this.s);
                float max = (Math.max(Math.min(1.0f, this.s / gl.M(72.0f)) - 0.4f, 0.0f) * 5.0f) / 3.0f;
                mi2 mi2Var = this.e;
                ki2 ki2Var = mi2Var.a;
                ki2 ki2Var2 = mi2Var.a;
                if (!ki2Var.n) {
                    ki2Var.n = true;
                }
                mi2Var.invalidateSelf();
                if (max != ki2Var2.p) {
                    ki2Var2.p = max;
                }
                mi2Var.invalidateSelf();
                ki2Var2.e = 0.0f;
                ki2Var2.f = 0.8f * max;
                mi2Var.invalidateSelf();
                ki2Var2.g = dp1.g(max, 0.4f, -0.25f, 0.5f, Math.max(0.0f, this.s - gl.M(72.0f)) / gl.M(80.0f));
                mi2Var.invalidateSelf();
                return true;
            }
        }
        if (this.s >= gl.M(72.0f)) {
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
        vn7 vn7Var = this.c;
        vn7Var.animate().cancel();
        if (z) {
            frameLayout.setVisibility(0);
            if (!z2) {
                this.e.start();
            }
            frameLayout.animate().translationY(gl.M(16.0f)).alpha(1.0f).setDuration(180L).start();
            vn7Var.animate().translationY(gl.M(72.0f)).setDuration(180L).start();
            return;
        }
        vn7Var.animate().translationY(0.0f).setDuration(180L).start();
        frameLayout.animate().translationY(-gl.M(20.0f)).alpha(0.0f).setDuration(180L).withEndAction(new uw3(this, (byte) 13)).start();
    }

    @Override
    public final void updateColors() {
        mi2 mi2Var = this.e;
        if (mi2Var != null) {
            try {
                int v0 = pqb.v0(pqb.Fi, this.a);
                if (v0 != this.b) {
                    this.b = v0;
                    int[] iArr = {v0};
                    ki2 ki2Var = mi2Var.a;
                    ki2Var.i = iArr;
                    ki2Var.a(0);
                    ki2Var.a(0);
                    mi2Var.invalidateSelf();
                }
            } catch (Exception e) {
                yc4.g(e, true);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
