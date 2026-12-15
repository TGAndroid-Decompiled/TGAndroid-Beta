package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.r;
import org.telegram.ui.ExternalActionActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.o;
public final class c7 implements View.OnTouchListener {
    public final byte a;
    public final Object b;

    public c7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        o8 o8Var;
        o8 o8Var2;
        float f;
        r94 r94Var;
        float f2;
        m06 m06Var;
        o8 o8Var3;
        o8 o8Var4;
        byte b;
        float f3;
        float f4;
        baa baaVar;
        byte b2 = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b2) {
            case 0:
                t7 t7Var = (t7) obj;
                if (motionEvent.getActionMasked() == 0 && (o8Var = t7Var.d) != null && o8Var.isShowing()) {
                    view.getHitRect(t7Var.J);
                    if (!t7Var.J.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        t7Var.d.d(true);
                    }
                }
                return false;
            case 1:
                o oVar = (o) obj;
                if (motionEvent.getActionMasked() == 0 && (o8Var2 = oVar.I) != null && o8Var2.isShowing()) {
                    view.getHitRect(oVar.E0);
                    if (!oVar.E0.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        oVar.I.d(true);
                    }
                }
                return false;
            case 2:
                u52 u52Var = (u52) obj;
                if (motionEvent.getActionMasked() == 1 && !view.hasFocus()) {
                    u52Var.r0();
                }
                return false;
            case 3:
                iz2 iz2Var = (iz2) obj;
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 6 || motionEvent.getAction() == 3) {
                    if (iz2Var.n) {
                        iz2Var.c();
                    } else {
                        iz2Var.b();
                    }
                }
                return true;
            case 4:
                o8 o8Var5 = (o8) ((i9) obj).b;
                if (motionEvent.getActionMasked() == 1 && o8Var5 != null && o8Var5.isShowing()) {
                    Rect rect = bm.Q;
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        o8Var5.d(true);
                    }
                }
                return false;
            case 5:
                ExternalActionActivity externalActionActivity = (ExternalActionActivity) obj;
                ArrayList arrayList = ExternalActionActivity.y;
                if (externalActionActivity.c.getFragmentStack().isEmpty() || motionEvent.getAction() != 1) {
                    return false;
                }
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                int[] iArr = new int[2];
                externalActionActivity.d.getView().getLocationOnScreen(iArr);
                int i = iArr[0];
                int i2 = iArr[1];
                if (externalActionActivity.d.h()) {
                    return false;
                }
                if (x > i && x < externalActionActivity.d.getView().getWidth() + i && y > i2 && y < externalActionActivity.d.getView().getHeight() + i2) {
                    return false;
                }
                if (!externalActionActivity.d.getFragmentStack().isEmpty()) {
                    while (true) {
                        int size = externalActionActivity.d.getFragmentStack().size() - 1;
                        ActionBarLayout actionBarLayout = externalActionActivity.d;
                        if (size > 0) {
                            actionBarLayout.b0((e) actionBarLayout.getFragmentStack().get(0), false);
                        } else {
                            actionBarLayout.j(true, false);
                        }
                    }
                }
                return true;
            case 6:
                r rVar = (r) obj;
                if (rVar.Q == null || rVar.S == null) {
                    return false;
                }
                int actionMasked = motionEvent.getActionMasked();
                float f5 = 0.0f;
                if (actionMasked == 0) {
                    ValueAnimator valueAnimator = rVar.d0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    rVar.E0 = false;
                    rVar.C0 = motionEvent.getPointerId(0);
                    rVar.D0 = -1;
                    int i3 = rVar.S.a;
                    if (i3 == 5) {
                        ImageView imageView = rVar.J;
                        gy9 gy9Var = rVar.Q;
                        if (gy9Var != null && i3 == 5) {
                            boolean z2 = rVar.l0;
                            rVar.l0 = !z2;
                            gy9.v();
                            if (gy9Var.b0 == 5 && (r94Var = gy9Var.X) != null) {
                                if (!z2) {
                                    f2 = 0.0f;
                                } else {
                                    f2 = 1.0f;
                                }
                                r94Var.R(f2);
                            }
                            zoc zocVar = rVar.V;
                            if (zocVar != null) {
                                zocVar.t = rVar.l0;
                            }
                            imageView.animate().cancel();
                            ViewPropertyAnimator animate = imageView.animate();
                            if (rVar.l0) {
                                f5 = 1.0f;
                            }
                            dt8.t(animate, f5, 180L);
                        }
                    }
                } else {
                    if (motionEvent.getActionMasked() == 5 && motionEvent.getPointerCount() == 2) {
                        fy9 fy9Var = rVar.S;
                        if (fy9Var.a == 3 && !fy9Var.f) {
                            rVar.C0 = motionEvent.getPointerId(0);
                            rVar.D0 = motionEvent.getPointerId(1);
                            float hypot = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                            rVar.A0 = hypot;
                            if (hypot > 0.0f) {
                                z = true;
                            }
                            rVar.E0 = z;
                            rVar.B0 = 0.0f;
                        }
                    }
                    if (motionEvent.getActionMasked() == 2 && rVar.E0) {
                        int findPointerIndex = motionEvent.findPointerIndex(rVar.C0);
                        int findPointerIndex2 = motionEvent.findPointerIndex(rVar.D0);
                        if (findPointerIndex >= 0 && findPointerIndex2 >= 0) {
                            float hypot2 = ((float) Math.hypot(motionEvent.getX(findPointerIndex2) - motionEvent.getX(findPointerIndex), motionEvent.getY(findPointerIndex2) - motionEvent.getY(findPointerIndex))) / rVar.A0;
                            yx9 yx9Var = rVar.T;
                            if (yx9Var == null) {
                                f = 1.0f;
                            } else {
                                f = yx9Var.c;
                            }
                            float max = (Math.max(0.0f, hypot2 - 1.0f) / 1.5f) + 1.0f;
                            if (f > 1.0f) {
                                f5 = Math.max(0.0f, Math.min(1.0f, (max - 1.0f) / (f - 1.0f)));
                            }
                            rVar.B0 = f5;
                            rVar.Q.y(f5);
                        } else {
                            rVar.l();
                        }
                    } else if (motionEvent.getActionMasked() == 6 && rVar.E0) {
                        int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
                        if (pointerId == rVar.C0 || pointerId == rVar.D0) {
                            rVar.l();
                        }
                    } else if ((motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) && rVar.E0) {
                        rVar.l();
                    }
                }
                return true;
            case 7:
                t06 t06Var = (t06) ((WeakReference) obj).get();
                if (t06Var != null && (m06Var = t06Var.m) != null && m06Var.isShowing()) {
                    if (view.getParent() != null) {
                        view.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    int actionMasked2 = motionEvent.getActionMasked();
                    if (actionMasked2 == 2) {
                        t06Var.e0((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
                    } else if (actionMasked2 == 1) {
                        t06Var.e0((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
                        View view2 = t06Var.I0;
                        if (view2 != null) {
                            t06Var.I0 = null;
                            view2.setPressed(false);
                            view2.performClick();
                        }
                        view.setOnTouchListener(null);
                        t06Var.H0 = null;
                    } else if (actionMasked2 == 3) {
                        View view3 = t06Var.I0;
                        if (view3 != null) {
                            view3.setPressed(false);
                            t06Var.I0 = null;
                        }
                        view.setOnTouchListener(null);
                        t06Var.H0 = null;
                    }
                    return true;
                }
                view.setOnTouchListener(null);
                return false;
            case 8:
                k56 k56Var = (k56) obj;
                if (motionEvent.getActionMasked() == 0 && (o8Var3 = k56Var.s1) != null && o8Var3.isShowing()) {
                    view.getHitRect(k56Var.u1);
                    if (!k56Var.u1.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        k56Var.s1.d(true);
                    }
                }
                return false;
            case 9:
                LaunchActivity launchActivity = (LaunchActivity) obj;
                String str = LaunchActivity.D1;
                if (launchActivity.p0.getFragmentStack().isEmpty() || motionEvent.getAction() != 1) {
                    return false;
                }
                float x2 = motionEvent.getX();
                float y2 = motionEvent.getY();
                int[] iArr2 = new int[2];
                launchActivity.q0.getView().getLocationOnScreen(iArr2);
                int i4 = iArr2[0];
                int i5 = iArr2[1];
                if (launchActivity.q0.h()) {
                    return false;
                }
                if (x2 > i4 && x2 < launchActivity.q0.getView().getWidth() + i4 && y2 > i5 && y2 < launchActivity.q0.getView().getHeight() + i5) {
                    return false;
                }
                if (!launchActivity.q0.getFragmentStack().isEmpty()) {
                    while (true) {
                        int size2 = launchActivity.q0.getFragmentStack().size() - 1;
                        ActionBarLayout actionBarLayout2 = launchActivity.q0;
                        if (size2 > 0) {
                            actionBarLayout2.b0(actionBarLayout2.getFragmentStack().get(0), false);
                        } else {
                            actionBarLayout2.j(true, false);
                        }
                    }
                }
                return true;
            case 10:
                h87 h87Var = (h87) obj;
                h87Var.getClass();
                return iz2.e().i(motionEvent, h87Var.getListView(), h87Var.x, null, h87Var.a);
            case 11:
                xb7 xb7Var = (xb7) obj;
                if (motionEvent.getAction() == 1) {
                    xb7Var.d0.a(true);
                }
                return true;
            case 12:
                s58 s58Var = (s58) obj;
                if (motionEvent.getActionMasked() == 0 && (o8Var4 = s58Var.i1) != null && o8Var4.isShowing()) {
                    view.getHitRect(s58Var.k1);
                    if (!s58Var.k1.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        s58Var.i1.d(true);
                    }
                }
                return false;
            case 13:
                wg8 wg8Var = (wg8) obj;
                float x3 = motionEvent.getX();
                float y3 = motionEvent.getY();
                int M = bm.M(14.0f);
                if (motionEvent.getAction() == 0) {
                    float f6 = wg8Var.f;
                    float f7 = M;
                    float f8 = f6 - f7;
                    int i6 = (f8 > x3 ? 1 : (f8 == x3 ? 0 : -1));
                    if (i6 < 0 && f6 + f7 > x3) {
                        float f9 = wg8Var.h;
                        if (f9 - f7 < y3 && f9 + f7 > y3) {
                            wg8Var.n = (byte) 1;
                            wg8Var.requestDisallowInterceptTouchEvent(true);
                            wg8Var.r = x3;
                            wg8Var.s = y3;
                        }
                    }
                    float f10 = wg8Var.d;
                    int i7 = ((f8 + f10) > x3 ? 1 : ((f8 + f10) == x3 ? 0 : -1));
                    if (i7 < 0 && f6 + f7 + f10 > x3) {
                        float f11 = wg8Var.h;
                        if (f11 - f7 < y3 && f11 + f7 > y3) {
                            wg8Var.n = (byte) 2;
                            wg8Var.requestDisallowInterceptTouchEvent(true);
                            wg8Var.r = x3;
                            wg8Var.s = y3;
                        }
                    }
                    if (i6 < 0 && f6 + f7 > x3) {
                        float f12 = wg8Var.h;
                        float f13 = wg8Var.e;
                        if ((f12 - f7) + f13 < y3 && f12 + f7 + f13 > y3) {
                            wg8Var.n = (byte) 3;
                            wg8Var.requestDisallowInterceptTouchEvent(true);
                            wg8Var.r = x3;
                            wg8Var.s = y3;
                        }
                    }
                    if (i7 < 0 && f6 + f7 + f10 > x3) {
                        float f14 = wg8Var.h;
                        float f15 = wg8Var.e;
                        if ((f14 - f7) + f15 < y3 && f14 + f7 + f15 > y3) {
                            wg8Var.n = (byte) 4;
                            wg8Var.requestDisallowInterceptTouchEvent(true);
                            wg8Var.r = x3;
                            wg8Var.s = y3;
                        }
                    }
                    if (f6 < x3 && f6 + f10 > x3) {
                        float f16 = wg8Var.h;
                        if (f16 < y3 && f16 + wg8Var.e > y3) {
                            wg8Var.n = (byte) 5;
                            wg8Var.requestDisallowInterceptTouchEvent(true);
                            wg8Var.r = x3;
                            wg8Var.s = y3;
                        }
                    }
                    wg8Var.n = (byte) 0;
                    wg8Var.r = x3;
                    wg8Var.s = y3;
                } else if (motionEvent.getAction() == 1) {
                    wg8Var.n = (byte) 0;
                } else if (motionEvent.getAction() == 2 && (b = wg8Var.n) != 0) {
                    float f17 = x3 - wg8Var.r;
                    float f18 = y3 - wg8Var.s;
                    if (b == 5) {
                        float f19 = wg8Var.f + f17;
                        wg8Var.f = f19;
                        float f20 = wg8Var.h + f18;
                        wg8Var.h = f20;
                        int i8 = wg8Var.y;
                        float f21 = i8;
                        if (f19 < f21) {
                            wg8Var.f = f21;
                        } else {
                            float f22 = wg8Var.d;
                            float f23 = i8 + wg8Var.w;
                            if (f19 + f22 > f23) {
                                wg8Var.f = f23 - f22;
                            }
                        }
                        int i9 = wg8Var.E;
                        float f24 = i9;
                        if (f20 < f24) {
                            wg8Var.h = f24;
                        } else {
                            float f25 = wg8Var.e;
                            float f26 = i9 + wg8Var.x;
                            if (f20 + f25 > f26) {
                                wg8Var.h = f26 - f25;
                            }
                        }
                    } else if (b == 1) {
                        float f27 = wg8Var.d;
                        if (f27 - f17 < 160.0f) {
                            f17 = f27 - 160.0f;
                        }
                        float f28 = wg8Var.f;
                        float f29 = wg8Var.y;
                        if (f28 + f17 < f29) {
                            f17 = f29 - f28;
                        }
                        if (!wg8Var.H) {
                            float f30 = wg8Var.h;
                            float f31 = wg8Var.E;
                            if (f30 + f17 < f31) {
                                f17 = f31 - f30;
                            }
                            wg8Var.f = f28 + f17;
                            wg8Var.h = f30 + f17;
                            wg8Var.d = f27 - f17;
                            wg8Var.e -= f17;
                        } else {
                            float f32 = wg8Var.e;
                            if (f32 - f18 < 160.0f) {
                                f18 = f32 - 160.0f;
                            }
                            float f33 = wg8Var.h;
                            float f34 = wg8Var.E;
                            if (f33 + f18 < f34) {
                                f18 = f34 - f33;
                            }
                            wg8Var.f = f28 + f17;
                            wg8Var.h = f33 + f18;
                            wg8Var.d = f27 - f17;
                            wg8Var.e = f32 - f18;
                        }
                    } else if (b == 2) {
                        float f35 = wg8Var.d;
                        if (f35 + f17 < 160.0f) {
                            f17 = -(f35 - 160.0f);
                        }
                        float f36 = wg8Var.f;
                        float f37 = wg8Var.y + wg8Var.w;
                        if (f36 + f35 + f17 > f37) {
                            f17 = (f37 - f36) - f35;
                        }
                        if (!wg8Var.H) {
                            float f38 = wg8Var.h;
                            float f39 = wg8Var.E;
                            if (f38 - f17 < f39) {
                                f17 = f38 - f39;
                            }
                            wg8Var.h = f38 - f17;
                            wg8Var.d = f35 + f17;
                            wg8Var.e += f17;
                        } else {
                            float f40 = wg8Var.e;
                            if (f40 - f18 < 160.0f) {
                                f18 = f40 - 160.0f;
                            }
                            float f41 = wg8Var.h;
                            float f42 = wg8Var.E;
                            if (f41 + f18 < f42) {
                                f18 = f42 - f41;
                            }
                            wg8Var.h = f41 + f18;
                            wg8Var.d = f35 + f17;
                            wg8Var.e = f40 - f18;
                        }
                    } else if (b == 3) {
                        float f43 = wg8Var.d;
                        if (f43 - f17 < 160.0f) {
                            f17 = f43 - 160.0f;
                        }
                        float f44 = wg8Var.f;
                        float f45 = wg8Var.y;
                        if (f44 + f17 < f45) {
                            f17 = f45 - f44;
                        }
                        boolean z3 = wg8Var.H;
                        float f46 = wg8Var.h;
                        if (!z3) {
                            float f47 = f46 + f43;
                            int i10 = wg8Var.E;
                            int i11 = wg8Var.x;
                            if (f47 - f17 > i10 + i11) {
                                f17 = (f47 - i10) - i11;
                            }
                            wg8Var.f = f44 + f17;
                            wg8Var.d = f43 - f17;
                            wg8Var.e -= f17;
                        } else {
                            float f48 = wg8Var.e;
                            float f49 = wg8Var.E + wg8Var.x;
                            if (f46 + f48 + f18 > f49) {
                                f18 = (f49 - f46) - f48;
                            }
                            wg8Var.f = f44 + f17;
                            wg8Var.d = f43 - f17;
                            float f50 = f48 + f18;
                            wg8Var.e = f50;
                            if (f50 < 160.0f) {
                                wg8Var.e = 160.0f;
                            }
                        }
                    } else if (b == 4) {
                        float f51 = wg8Var.f;
                        float f52 = wg8Var.d;
                        float f53 = wg8Var.y + wg8Var.w;
                        if (f51 + f52 + f17 > f53) {
                            f17 = (f53 - f51) - f52;
                        }
                        boolean z4 = wg8Var.H;
                        float f54 = wg8Var.h;
                        if (!z4) {
                            float f55 = wg8Var.E + wg8Var.x;
                            if (f54 + f52 + f17 > f55) {
                                f17 = (f55 - f54) - f52;
                            }
                            f3 = f52 + f17;
                            wg8Var.d = f3;
                            f4 = wg8Var.e + f17;
                            wg8Var.e = f4;
                        } else {
                            float f56 = wg8Var.e;
                            float f57 = wg8Var.E + wg8Var.x;
                            if (f54 + f56 + f18 > f57) {
                                f18 = (f57 - f54) - f56;
                            }
                            f3 = f52 + f17;
                            wg8Var.d = f3;
                            f4 = f56 + f18;
                            wg8Var.e = f4;
                        }
                        if (f3 < 160.0f) {
                            wg8Var.d = 160.0f;
                        }
                        if (f4 < 160.0f) {
                            wg8Var.e = 160.0f;
                        }
                    }
                    wg8Var.r = x3;
                    wg8Var.s = y3;
                    wg8Var.invalidate();
                }
                return true;
            case 14:
                er8 er8Var = (er8) obj;
                if (er8Var.U == null || motionEvent.getAction() != 0) {
                    return false;
                }
                Drawable backgroundDrawable = ((ActionBarPopupWindow$ActionBarPopupWindowLayout) er8Var.U).getBackgroundDrawable();
                RectF rectF = bm.P;
                rectF.set(backgroundDrawable.getBounds());
                rectF.offset(er8Var.U.getX(), er8Var.U.getY());
                if (rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                    return false;
                }
                er8Var.b(true);
                return true;
            case 15:
                naa naaVar = (naa) obj;
                if (motionEvent.getAction() != 0 || (baaVar = naaVar.V1) == null) {
                    return false;
                }
                baaVar.run();
                return true;
            case 16:
                qeb qebVar = (qeb) obj;
                if (qebVar.H1) {
                    return false;
                }
                return iz2.e().i(motionEvent, qebVar.i1, qebVar.x1, qebVar.c2, qebVar.H0);
            default:
                u3c u3cVar = (u3c) obj;
                if (u3cVar.T == null || motionEvent.getAction() != 0) {
                    return false;
                }
                Drawable backgroundDrawable2 = ((ActionBarPopupWindow$ActionBarPopupWindowLayout) u3cVar.T).getBackgroundDrawable();
                RectF rectF2 = bm.P;
                rectF2.set(backgroundDrawable2.getBounds());
                rectF2.offset(u3cVar.T.getX(), u3cVar.T.getY());
                if (rectF2.contains(motionEvent.getX(), motionEvent.getY())) {
                    return false;
                }
                u3cVar.b(true);
                return true;
        }
    }
}
