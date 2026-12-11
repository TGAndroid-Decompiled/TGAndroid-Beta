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
public abstract class fd4 extends FrameLayout implements bwb {
    public int E;
    public final ewb a;
    public int b;
    public final hs7 c;
    public final FrameLayout d;
    public final ck2 e;
    public final jh7 f;
    public final int h;
    public float n;
    public float r;
    public float s;
    public boolean w;
    public boolean x;
    public boolean y;

    public fd4(Context context, hs7 hs7Var, ewb ewbVar, jh7 jh7Var) {
        super(context);
        int i;
        boolean z;
        this.E = -1;
        this.c = hs7Var;
        this.f = jh7Var;
        this.h = ViewConfiguration.get(context).getScaledTouchSlop();
        addView(hs7Var, b1f.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        int M = am.M(20.0f);
        int i2 = jwb.d6;
        ShapeDrawable b0 = jwb.b0(M, jwb.w0(i2, ewbVar));
        dxb M2 = hxb.M(i2);
        frameLayout.setBackground(b0);
        r4 r4Var = null;
        hxb.j(frameLayout, b0, M2, null, ewbVar);
        frameLayout.setElevation(am.M(4.0f));
        addView(frameLayout, b1f.e(40, 40, 49));
        ck2 ck2Var = new ck2(context);
        this.e = ck2Var;
        float f = ck2Var.c.getDisplayMetrics().density;
        float f2 = 2.5f * f;
        ak2 ak2Var = ck2Var.a;
        ak2Var.h = f2;
        ak2Var.b.setStrokeWidth(f2);
        ak2Var.q = 7.5f * f;
        ak2Var.a(0);
        ak2Var.r = (int) (10.0f * f);
        ak2Var.s = (int) (5.0f * f);
        ck2Var.invalidateSelf();
        float M3 = am.M(2.25f);
        ak2Var.h = M3;
        ak2Var.b.setStrokeWidth(M3);
        ck2Var.invalidateSelf();
        this.a = ewbVar;
        int w0 = jwb.w0(jwb.Di, ewbVar);
        this.b = w0;
        ak2Var.i = new int[]{w0};
        ak2Var.a(0);
        ak2Var.a(0);
        ck2Var.invalidateSelf();
        ImageView imageView = new ImageView(context);
        imageView.setImageDrawable(ck2Var);
        frameLayout.addView(imageView, b1f.e(32, 32, 17));
        frameLayout.setImportantForAccessibility(2);
        String M0 = jh6.M0(2131745998, null);
        e64 e64Var = new e64((bs7) this, jh7Var, (byte) 1);
        ArrayList f3 = qpc.f(hs7Var);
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
                    int[] iArr = qpc.d;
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
            s4 s4Var = new s4(null, i, M0, e64Var, null);
            View.AccessibilityDelegate e = qpc.e(hs7Var);
            if (e != null) {
                if (e instanceof q4) {
                    r4Var = ((q4) e).a;
                } else {
                    r4Var = new r4(e);
                }
            }
            qpc.l(hs7Var, r4Var == null ? new r4() : r4Var);
            int a = s4Var.a();
            ArrayList f4 = qpc.f(hs7Var);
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
            qpc.f(hs7Var).add(s4Var);
            qpc.h(0, hs7Var);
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
        frameLayout.setTranslationY(-am.M(48.0f));
        frameLayout.setAlpha(0.0f);
        this.e.stop();
        this.s = 0.0f;
        this.c.setTranslationY(0.0f);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.y) {
            ck2 ck2Var = this.e;
            if (!ck2Var.d.isRunning()) {
                ck2Var.start();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fd4.onInterceptTouchEvent(android.view.MotionEvent):boolean");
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
                this.s = Math.min(am.M(112.0f), Math.max(0.0f, ((motionEvent.getY(findPointerIndex) - this.r) - this.h) * 0.5f));
                FrameLayout frameLayout = this.d;
                frameLayout.animate().cancel();
                frameLayout.setVisibility(0);
                frameLayout.setAlpha(Math.min(1.0f, this.s / am.M(48.0f)));
                frameLayout.setTranslationY((this.s - am.M(40.0f)) / 2.0f);
                hs7 hs7Var = this.c;
                hs7Var.animate().cancel();
                hs7Var.setTranslationY(this.s);
                float max = (Math.max(Math.min(1.0f, this.s / am.M(72.0f)) - 0.4f, 0.0f) * 5.0f) / 3.0f;
                ck2 ck2Var = this.e;
                ak2 ak2Var = ck2Var.a;
                ak2 ak2Var2 = ck2Var.a;
                if (!ak2Var.n) {
                    ak2Var.n = true;
                }
                ck2Var.invalidateSelf();
                if (max != ak2Var2.p) {
                    ak2Var2.p = max;
                }
                ck2Var.invalidateSelf();
                ak2Var2.e = 0.0f;
                ak2Var2.f = 0.8f * max;
                ck2Var.invalidateSelf();
                ak2Var2.g = kq1.i(max, 0.4f, -0.25f, 0.5f, Math.max(0.0f, this.s - am.M(72.0f)) / am.M(80.0f));
                ck2Var.invalidateSelf();
                return true;
            }
        }
        if (this.s >= am.M(72.0f)) {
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
        hs7 hs7Var = this.c;
        hs7Var.animate().cancel();
        if (z) {
            frameLayout.setVisibility(0);
            if (!z2) {
                this.e.start();
            }
            frameLayout.animate().translationY(am.M(16.0f)).alpha(1.0f).setDuration(180L).start();
            hs7Var.animate().translationY(am.M(72.0f)).setDuration(180L).start();
            return;
        }
        hs7Var.animate().translationY(0.0f).setDuration(180L).start();
        frameLayout.animate().translationY(-am.M(20.0f)).alpha(0.0f).setDuration(180L).withEndAction(new fy3(this, (byte) 16)).start();
    }

    @Override
    public final void updateColors() {
        ck2 ck2Var = this.e;
        if (ck2Var != null) {
            try {
                int w0 = jwb.w0(jwb.Di, this.a);
                if (w0 != this.b) {
                    this.b = w0;
                    int[] iArr = {w0};
                    ak2 ak2Var = ck2Var.a;
                    ak2Var.i = iArr;
                    ak2Var.a(0);
                    ak2Var.a(0);
                    ck2Var.invalidateSelf();
                }
            } catch (Exception e) {
                lf4.g(e, true);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
