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
public abstract class jh4 extends FrameLayout implements c6c {
    public int H;
    public final f6c a;
    public int b;
    public final kz7 c;
    public final FrameLayout d;
    public final rl2 e;
    public final do7 f;
    public final int h;
    public float n;
    public float r;
    public float s;
    public boolean w;
    public boolean x;
    public boolean y;

    public jh4(Context context, kz7 kz7Var, f6c f6cVar, do7 do7Var) {
        super(context);
        int i;
        boolean z;
        this.H = -1;
        this.c = kz7Var;
        this.f = do7Var;
        this.h = ViewConfiguration.get(context).getScaledTouchSlop();
        addView(kz7Var, zdf.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        int M = cm.M(20.0f);
        int i2 = j6c.X5;
        ShapeDrawable Y = j6c.Y(M, j6c.u0(i2, f6cVar));
        i7c M2 = m7c.M(i2);
        frameLayout.setBackground(Y);
        r4 r4Var = null;
        m7c.j(frameLayout, Y, M2, null, f6cVar);
        frameLayout.setElevation(cm.M(4.0f));
        addView(frameLayout, zdf.e(40, 40, 49));
        rl2 rl2Var = new rl2(context);
        this.e = rl2Var;
        float f = rl2Var.c.getDisplayMetrics().density;
        float f2 = 2.5f * f;
        pl2 pl2Var = rl2Var.a;
        pl2Var.h = f2;
        pl2Var.b.setStrokeWidth(f2);
        pl2Var.q = 7.5f * f;
        pl2Var.a(0);
        pl2Var.r = (int) (10.0f * f);
        pl2Var.s = (int) (5.0f * f);
        rl2Var.invalidateSelf();
        float M3 = cm.M(2.25f);
        pl2Var.h = M3;
        pl2Var.b.setStrokeWidth(M3);
        rl2Var.invalidateSelf();
        this.a = f6cVar;
        int u0 = j6c.u0(j6c.xi, f6cVar);
        this.b = u0;
        pl2Var.i = new int[]{u0};
        pl2Var.a(0);
        pl2Var.a(0);
        rl2Var.invalidateSelf();
        ImageView imageView = new ImageView(context);
        imageView.setImageDrawable(rl2Var);
        frameLayout.addView(imageView, zdf.e(32, 32, 17));
        frameLayout.setImportantForAccessibility(2);
        String M0 = on6.M0(2131745946, null);
        p34 p34Var = new p34((ez7) this, do7Var, (byte) 2);
        ArrayList f3 = c2d.f(kz7Var);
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
                    int[] iArr = c2d.d;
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
            s4 s4Var = new s4(null, i, M0, p34Var, null);
            View.AccessibilityDelegate e = c2d.e(kz7Var);
            if (e != null) {
                if (e instanceof q4) {
                    r4Var = ((q4) e).a;
                } else {
                    r4Var = new r4(e);
                }
            }
            c2d.l(kz7Var, r4Var == null ? new r4() : r4Var);
            int a = s4Var.a();
            ArrayList f4 = c2d.f(kz7Var);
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
            c2d.f(kz7Var).add(s4Var);
            c2d.h(0, kz7Var);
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
        frameLayout.setTranslationY(-cm.M(48.0f));
        frameLayout.setAlpha(0.0f);
        this.e.stop();
        this.s = 0.0f;
        this.c.setTranslationY(0.0f);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.y) {
            rl2 rl2Var = this.e;
            if (!rl2Var.d.isRunning()) {
                rl2Var.start();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jh4.onInterceptTouchEvent(android.view.MotionEvent):boolean");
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
                this.s = Math.min(cm.M(112.0f), Math.max(0.0f, ((motionEvent.getY(findPointerIndex) - this.r) - this.h) * 0.5f));
                FrameLayout frameLayout = this.d;
                frameLayout.animate().cancel();
                frameLayout.setVisibility(0);
                frameLayout.setAlpha(Math.min(1.0f, this.s / cm.M(48.0f)));
                frameLayout.setTranslationY((this.s - cm.M(40.0f)) / 2.0f);
                kz7 kz7Var = this.c;
                kz7Var.animate().cancel();
                kz7Var.setTranslationY(this.s);
                float max = (Math.max(Math.min(1.0f, this.s / cm.M(72.0f)) - 0.4f, 0.0f) * 5.0f) / 3.0f;
                rl2 rl2Var = this.e;
                pl2 pl2Var = rl2Var.a;
                pl2 pl2Var2 = rl2Var.a;
                if (!pl2Var.n) {
                    pl2Var.n = true;
                }
                rl2Var.invalidateSelf();
                if (max != pl2Var2.p) {
                    pl2Var2.p = max;
                }
                rl2Var.invalidateSelf();
                pl2Var2.e = 0.0f;
                pl2Var2.f = 0.8f * max;
                rl2Var.invalidateSelf();
                pl2Var2.g = fr1.g(max, 0.4f, -0.25f, 0.5f, Math.max(0.0f, this.s - cm.M(72.0f)) / cm.M(80.0f));
                rl2Var.invalidateSelf();
                return true;
            }
        }
        if (this.s >= cm.M(72.0f)) {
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
        kz7 kz7Var = this.c;
        kz7Var.animate().cancel();
        if (z) {
            frameLayout.setVisibility(0);
            if (!z2) {
                this.e.start();
            }
            frameLayout.animate().translationY(cm.M(16.0f)).alpha(1.0f).setDuration(180L).start();
            kz7Var.animate().translationY(cm.M(72.0f)).setDuration(180L).start();
            return;
        }
        kz7Var.animate().translationY(0.0f).setDuration(180L).start();
        frameLayout.animate().translationY(-cm.M(20.0f)).alpha(0.0f).setDuration(180L).withEndAction(new b24(this, (byte) 16)).start();
    }

    @Override
    public final void updateColors() {
        rl2 rl2Var = this.e;
        if (rl2Var != null) {
            try {
                int u0 = j6c.u0(j6c.xi, this.a);
                if (u0 != this.b) {
                    this.b = u0;
                    int[] iArr = {u0};
                    pl2 pl2Var = rl2Var.a;
                    pl2Var.i = iArr;
                    pl2Var.a(0);
                    pl2Var.a(0);
                    rl2Var.invalidateSelf();
                }
            } catch (Exception e) {
                pj4.g(e, true);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
