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
public abstract class td4 extends FrameLayout implements oxb {
    public int E;
    public final rxb a;
    public int b;
    public final et7 c;
    public final FrameLayout d;
    public final ok2 e;
    public final gi7 f;
    public final int h;
    public float n;
    public float r;
    public float s;
    public boolean w;
    public boolean x;
    public boolean y;

    public td4(Context context, et7 et7Var, rxb rxbVar, gi7 gi7Var) {
        super(context);
        int i;
        boolean z;
        this.E = -1;
        this.c = et7Var;
        this.f = gi7Var;
        this.h = ViewConfiguration.get(context).getScaledTouchSlop();
        addView(et7Var, x2f.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        int M = bm.M(20.0f);
        int i2 = vxb.X5;
        ShapeDrawable Y = vxb.Y(M, vxb.u0(i2, rxbVar));
        tyb M2 = xyb.M(i2);
        frameLayout.setBackground(Y);
        r4 r4Var = null;
        xyb.j(frameLayout, Y, M2, null, rxbVar);
        frameLayout.setElevation(bm.M(4.0f));
        addView(frameLayout, x2f.e(40, 40, 49));
        ok2 ok2Var = new ok2(context);
        this.e = ok2Var;
        float f = ok2Var.c.getDisplayMetrics().density;
        float f2 = 2.5f * f;
        mk2 mk2Var = ok2Var.a;
        mk2Var.h = f2;
        mk2Var.b.setStrokeWidth(f2);
        mk2Var.q = 7.5f * f;
        mk2Var.a(0);
        mk2Var.r = (int) (10.0f * f);
        mk2Var.s = (int) (5.0f * f);
        ok2Var.invalidateSelf();
        float M3 = bm.M(2.25f);
        mk2Var.h = M3;
        mk2Var.b.setStrokeWidth(M3);
        ok2Var.invalidateSelf();
        this.a = rxbVar;
        int u0 = vxb.u0(vxb.xi, rxbVar);
        this.b = u0;
        mk2Var.i = new int[]{u0};
        mk2Var.a(0);
        mk2Var.a(0);
        ok2Var.invalidateSelf();
        ImageView imageView = new ImageView(context);
        imageView.setImageDrawable(ok2Var);
        frameLayout.addView(imageView, x2f.e(32, 32, 17));
        frameLayout.setImportantForAccessibility(2);
        String M0 = fi6.M0(2131745982, null);
        s64 s64Var = new s64((ys7) this, gi7Var, (byte) 1);
        ArrayList f3 = jrc.f(et7Var);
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
                    int[] iArr = jrc.d;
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
            s4 s4Var = new s4(null, i, M0, s64Var, null);
            View.AccessibilityDelegate e = jrc.e(et7Var);
            if (e != null) {
                if (e instanceof q4) {
                    r4Var = ((q4) e).a;
                } else {
                    r4Var = new r4(e);
                }
            }
            jrc.l(et7Var, r4Var == null ? new r4() : r4Var);
            int a = s4Var.a();
            ArrayList f4 = jrc.f(et7Var);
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
            jrc.f(et7Var).add(s4Var);
            jrc.h(0, et7Var);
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
        frameLayout.setTranslationY(-bm.M(48.0f));
        frameLayout.setAlpha(0.0f);
        this.e.stop();
        this.s = 0.0f;
        this.c.setTranslationY(0.0f);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.y) {
            ok2 ok2Var = this.e;
            if (!ok2Var.d.isRunning()) {
                ok2Var.start();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.td4.onInterceptTouchEvent(android.view.MotionEvent):boolean");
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
                this.s = Math.min(bm.M(112.0f), Math.max(0.0f, ((motionEvent.getY(findPointerIndex) - this.r) - this.h) * 0.5f));
                FrameLayout frameLayout = this.d;
                frameLayout.animate().cancel();
                frameLayout.setVisibility(0);
                frameLayout.setAlpha(Math.min(1.0f, this.s / bm.M(48.0f)));
                frameLayout.setTranslationY((this.s - bm.M(40.0f)) / 2.0f);
                et7 et7Var = this.c;
                et7Var.animate().cancel();
                et7Var.setTranslationY(this.s);
                float max = (Math.max(Math.min(1.0f, this.s / bm.M(72.0f)) - 0.4f, 0.0f) * 5.0f) / 3.0f;
                ok2 ok2Var = this.e;
                mk2 mk2Var = ok2Var.a;
                mk2 mk2Var2 = ok2Var.a;
                if (!mk2Var.n) {
                    mk2Var.n = true;
                }
                ok2Var.invalidateSelf();
                if (max != mk2Var2.p) {
                    mk2Var2.p = max;
                }
                ok2Var.invalidateSelf();
                mk2Var2.e = 0.0f;
                mk2Var2.f = 0.8f * max;
                ok2Var.invalidateSelf();
                mk2Var2.g = ds1.j(max, 0.4f, -0.25f, 0.5f, Math.max(0.0f, this.s - bm.M(72.0f)) / bm.M(80.0f));
                ok2Var.invalidateSelf();
                return true;
            }
        }
        if (this.s >= bm.M(72.0f)) {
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
        et7 et7Var = this.c;
        et7Var.animate().cancel();
        if (z) {
            frameLayout.setVisibility(0);
            if (!z2) {
                this.e.start();
            }
            frameLayout.animate().translationY(bm.M(16.0f)).alpha(1.0f).setDuration(180L).start();
            et7Var.animate().translationY(bm.M(72.0f)).setDuration(180L).start();
            return;
        }
        et7Var.animate().translationY(0.0f).setDuration(180L).start();
        frameLayout.animate().translationY(-bm.M(20.0f)).alpha(0.0f).setDuration(180L).withEndAction(new ty3(this, (byte) 16)).start();
    }

    @Override
    public final void updateColors() {
        ok2 ok2Var = this.e;
        if (ok2Var != null) {
            try {
                int u0 = vxb.u0(vxb.xi, this.a);
                if (u0 != this.b) {
                    this.b = u0;
                    int[] iArr = {u0};
                    mk2 mk2Var = ok2Var.a;
                    mk2Var.i = iArr;
                    mk2Var.a(0);
                    mk2Var.a(0);
                    ok2Var.invalidateSelf();
                }
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
