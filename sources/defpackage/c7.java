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
        q94 q94Var;
        float f2;
        l06 l06Var;
        o8 o8Var3;
        o8 o8Var4;
        byte b;
        float f3;
        float f4;
        aaa aaaVar;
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
                        fy9 fy9Var = rVar.Q;
                        if (fy9Var != null && i3 == 5) {
                            boolean z2 = rVar.l0;
                            rVar.l0 = !z2;
                            fy9.v();
                            if (fy9Var.b0 == 5 && (q94Var = fy9Var.X) != null) {
                                if (!z2) {
                                    f2 = 0.0f;
                                } else {
                                    f2 = 1.0f;
                                }
                                q94Var.R(f2);
                            }
                            xoc xocVar = rVar.V;
                            if (xocVar != null) {
                                xocVar.t = rVar.l0;
                            }
                            imageView.animate().cancel();
                            ViewPropertyAnimator animate = imageView.animate();
                            if (rVar.l0) {
                                f5 = 1.0f;
                            }
                            ct8.t(animate, f5, 180L);
                        }
                    }
                } else {
                    if (motionEvent.getActionMasked() == 5 && motionEvent.getPointerCount() == 2) {
                        ey9 ey9Var = rVar.S;
                        if (ey9Var.a == 3 && !ey9Var.f) {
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
                            xx9 xx9Var = rVar.T;
                            if (xx9Var == null) {
                                f = 1.0f;
                            } else {
                                f = xx9Var.c;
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
                s06 s06Var = (s06) ((WeakReference) obj).get();
                if (s06Var != null && (l06Var = s06Var.m) != null && l06Var.isShowing()) {
                    if (view.getParent() != null) {
                        view.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    int actionMasked2 = motionEvent.getActionMasked();
                    if (actionMasked2 == 2) {
                        s06Var.e0((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
                    } else if (actionMasked2 == 1) {
                        s06Var.e0((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
                        View view2 = s06Var.I0;
                        if (view2 != null) {
                            s06Var.I0 = null;
                            view2.setPressed(false);
                            view2.performClick();
                        }
                        view.setOnTouchListener(null);
                        s06Var.H0 = null;
                    } else if (actionMasked2 == 3) {
                        View view3 = s06Var.I0;
                        if (view3 != null) {
                            view3.setPressed(false);
                            s06Var.I0 = null;
                        }
                        view.setOnTouchListener(null);
                        s06Var.H0 = null;
                    }
                    return true;
                }
                view.setOnTouchListener(null);
                return false;
            case 8:
                j56 j56Var = (j56) obj;
                if (motionEvent.getActionMasked() == 0 && (o8Var3 = j56Var.s1) != null && o8Var3.isShowing()) {
                    view.getHitRect(j56Var.u1);
                    if (!j56Var.u1.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        j56Var.s1.d(true);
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
                g87 g87Var = (g87) obj;
                g87Var.getClass();
                return iz2.e().i(motionEvent, g87Var.getListView(), g87Var.x, null, g87Var.a);
            case 11:
                wb7 wb7Var = (wb7) obj;
                if (motionEvent.getAction() == 1) {
                    wb7Var.d0.a(true);
                }
                return true;
            case 12:
                r58 r58Var = (r58) obj;
                if (motionEvent.getActionMasked() == 0 && (o8Var4 = r58Var.i1) != null && o8Var4.isShowing()) {
                    view.getHitRect(r58Var.k1);
                    if (!r58Var.k1.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        r58Var.i1.d(true);
                    }
                }
                return false;
            case 13:
                vg8 vg8Var = (vg8) obj;
                float x3 = motionEvent.getX();
                float y3 = motionEvent.getY();
                int M = bm.M(14.0f);
                if (motionEvent.getAction() == 0) {
                    float f6 = vg8Var.f;
                    float f7 = M;
                    float f8 = f6 - f7;
                    int i6 = (f8 > x3 ? 1 : (f8 == x3 ? 0 : -1));
                    if (i6 < 0 && f6 + f7 > x3) {
                        float f9 = vg8Var.h;
                        if (f9 - f7 < y3 && f9 + f7 > y3) {
                            vg8Var.n = (byte) 1;
                            vg8Var.requestDisallowInterceptTouchEvent(true);
                            vg8Var.r = x3;
                            vg8Var.s = y3;
                        }
                    }
                    float f10 = vg8Var.d;
                    int i7 = ((f8 + f10) > x3 ? 1 : ((f8 + f10) == x3 ? 0 : -1));
                    if (i7 < 0 && f6 + f7 + f10 > x3) {
                        float f11 = vg8Var.h;
                        if (f11 - f7 < y3 && f11 + f7 > y3) {
                            vg8Var.n = (byte) 2;
                            vg8Var.requestDisallowInterceptTouchEvent(true);
                            vg8Var.r = x3;
                            vg8Var.s = y3;
                        }
                    }
                    if (i6 < 0 && f6 + f7 > x3) {
                        float f12 = vg8Var.h;
                        float f13 = vg8Var.e;
                        if ((f12 - f7) + f13 < y3 && f12 + f7 + f13 > y3) {
                            vg8Var.n = (byte) 3;
                            vg8Var.requestDisallowInterceptTouchEvent(true);
                            vg8Var.r = x3;
                            vg8Var.s = y3;
                        }
                    }
                    if (i7 < 0 && f6 + f7 + f10 > x3) {
                        float f14 = vg8Var.h;
                        float f15 = vg8Var.e;
                        if ((f14 - f7) + f15 < y3 && f14 + f7 + f15 > y3) {
                            vg8Var.n = (byte) 4;
                            vg8Var.requestDisallowInterceptTouchEvent(true);
                            vg8Var.r = x3;
                            vg8Var.s = y3;
                        }
                    }
                    if (f6 < x3 && f6 + f10 > x3) {
                        float f16 = vg8Var.h;
                        if (f16 < y3 && f16 + vg8Var.e > y3) {
                            vg8Var.n = (byte) 5;
                            vg8Var.requestDisallowInterceptTouchEvent(true);
                            vg8Var.r = x3;
                            vg8Var.s = y3;
                        }
                    }
                    vg8Var.n = (byte) 0;
                    vg8Var.r = x3;
                    vg8Var.s = y3;
                } else if (motionEvent.getAction() == 1) {
                    vg8Var.n = (byte) 0;
                } else if (motionEvent.getAction() == 2 && (b = vg8Var.n) != 0) {
                    float f17 = x3 - vg8Var.r;
                    float f18 = y3 - vg8Var.s;
                    if (b == 5) {
                        float f19 = vg8Var.f + f17;
                        vg8Var.f = f19;
                        float f20 = vg8Var.h + f18;
                        vg8Var.h = f20;
                        int i8 = vg8Var.y;
                        float f21 = i8;
                        if (f19 < f21) {
                            vg8Var.f = f21;
                        } else {
                            float f22 = vg8Var.d;
                            float f23 = i8 + vg8Var.w;
                            if (f19 + f22 > f23) {
                                vg8Var.f = f23 - f22;
                            }
                        }
                        int i9 = vg8Var.E;
                        float f24 = i9;
                        if (f20 < f24) {
                            vg8Var.h = f24;
                        } else {
                            float f25 = vg8Var.e;
                            float f26 = i9 + vg8Var.x;
                            if (f20 + f25 > f26) {
                                vg8Var.h = f26 - f25;
                            }
                        }
                    } else if (b == 1) {
                        float f27 = vg8Var.d;
                        if (f27 - f17 < 160.0f) {
                            f17 = f27 - 160.0f;
                        }
                        float f28 = vg8Var.f;
                        float f29 = vg8Var.y;
                        if (f28 + f17 < f29) {
                            f17 = f29 - f28;
                        }
                        if (!vg8Var.H) {
                            float f30 = vg8Var.h;
                            float f31 = vg8Var.E;
                            if (f30 + f17 < f31) {
                                f17 = f31 - f30;
                            }
                            vg8Var.f = f28 + f17;
                            vg8Var.h = f30 + f17;
                            vg8Var.d = f27 - f17;
                            vg8Var.e -= f17;
                        } else {
                            float f32 = vg8Var.e;
                            if (f32 - f18 < 160.0f) {
                                f18 = f32 - 160.0f;
                            }
                            float f33 = vg8Var.h;
                            float f34 = vg8Var.E;
                            if (f33 + f18 < f34) {
                                f18 = f34 - f33;
                            }
                            vg8Var.f = f28 + f17;
                            vg8Var.h = f33 + f18;
                            vg8Var.d = f27 - f17;
                            vg8Var.e = f32 - f18;
                        }
                    } else if (b == 2) {
                        float f35 = vg8Var.d;
                        if (f35 + f17 < 160.0f) {
                            f17 = -(f35 - 160.0f);
                        }
                        float f36 = vg8Var.f;
                        float f37 = vg8Var.y + vg8Var.w;
                        if (f36 + f35 + f17 > f37) {
                            f17 = (f37 - f36) - f35;
                        }
                        if (!vg8Var.H) {
                            float f38 = vg8Var.h;
                            float f39 = vg8Var.E;
                            if (f38 - f17 < f39) {
                                f17 = f38 - f39;
                            }
                            vg8Var.h = f38 - f17;
                            vg8Var.d = f35 + f17;
                            vg8Var.e += f17;
                        } else {
                            float f40 = vg8Var.e;
                            if (f40 - f18 < 160.0f) {
                                f18 = f40 - 160.0f;
                            }
                            float f41 = vg8Var.h;
                            float f42 = vg8Var.E;
                            if (f41 + f18 < f42) {
                                f18 = f42 - f41;
                            }
                            vg8Var.h = f41 + f18;
                            vg8Var.d = f35 + f17;
                            vg8Var.e = f40 - f18;
                        }
                    } else if (b == 3) {
                        float f43 = vg8Var.d;
                        if (f43 - f17 < 160.0f) {
                            f17 = f43 - 160.0f;
                        }
                        float f44 = vg8Var.f;
                        float f45 = vg8Var.y;
                        if (f44 + f17 < f45) {
                            f17 = f45 - f44;
                        }
                        boolean z3 = vg8Var.H;
                        float f46 = vg8Var.h;
                        if (!z3) {
                            float f47 = f46 + f43;
                            int i10 = vg8Var.E;
                            int i11 = vg8Var.x;
                            if (f47 - f17 > i10 + i11) {
                                f17 = (f47 - i10) - i11;
                            }
                            vg8Var.f = f44 + f17;
                            vg8Var.d = f43 - f17;
                            vg8Var.e -= f17;
                        } else {
                            float f48 = vg8Var.e;
                            float f49 = vg8Var.E + vg8Var.x;
                            if (f46 + f48 + f18 > f49) {
                                f18 = (f49 - f46) - f48;
                            }
                            vg8Var.f = f44 + f17;
                            vg8Var.d = f43 - f17;
                            float f50 = f48 + f18;
                            vg8Var.e = f50;
                            if (f50 < 160.0f) {
                                vg8Var.e = 160.0f;
                            }
                        }
                    } else if (b == 4) {
                        float f51 = vg8Var.f;
                        float f52 = vg8Var.d;
                        float f53 = vg8Var.y + vg8Var.w;
                        if (f51 + f52 + f17 > f53) {
                            f17 = (f53 - f51) - f52;
                        }
                        boolean z4 = vg8Var.H;
                        float f54 = vg8Var.h;
                        if (!z4) {
                            float f55 = vg8Var.E + vg8Var.x;
                            if (f54 + f52 + f17 > f55) {
                                f17 = (f55 - f54) - f52;
                            }
                            f3 = f52 + f17;
                            vg8Var.d = f3;
                            f4 = vg8Var.e + f17;
                            vg8Var.e = f4;
                        } else {
                            float f56 = vg8Var.e;
                            float f57 = vg8Var.E + vg8Var.x;
                            if (f54 + f56 + f18 > f57) {
                                f18 = (f57 - f54) - f56;
                            }
                            f3 = f52 + f17;
                            vg8Var.d = f3;
                            f4 = f56 + f18;
                            vg8Var.e = f4;
                        }
                        if (f3 < 160.0f) {
                            vg8Var.d = 160.0f;
                        }
                        if (f4 < 160.0f) {
                            vg8Var.e = 160.0f;
                        }
                    }
                    vg8Var.r = x3;
                    vg8Var.s = y3;
                    vg8Var.invalidate();
                }
                return true;
            case 14:
                dr8 dr8Var = (dr8) obj;
                if (dr8Var.U == null || motionEvent.getAction() != 0) {
                    return false;
                }
                Drawable backgroundDrawable = ((ActionBarPopupWindow$ActionBarPopupWindowLayout) dr8Var.U).getBackgroundDrawable();
                RectF rectF = bm.P;
                rectF.set(backgroundDrawable.getBounds());
                rectF.offset(dr8Var.U.getX(), dr8Var.U.getY());
                if (rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                    return false;
                }
                dr8Var.b(true);
                return true;
            case 15:
                maa maaVar = (maa) obj;
                if (motionEvent.getAction() != 0 || (aaaVar = maaVar.V1) == null) {
                    return false;
                }
                aaaVar.run();
                return true;
            case 16:
                peb pebVar = (peb) obj;
                if (pebVar.H1) {
                    return false;
                }
                return iz2.e().i(motionEvent, pebVar.i1, pebVar.x1, pebVar.c2, pebVar.H0);
            default:
                s3c s3cVar = (s3c) obj;
                if (s3cVar.T == null || motionEvent.getAction() != 0) {
                    return false;
                }
                Drawable backgroundDrawable2 = ((ActionBarPopupWindow$ActionBarPopupWindowLayout) s3cVar.T).getBackgroundDrawable();
                RectF rectF2 = bm.P;
                rectF2.set(backgroundDrawable2.getBounds());
                rectF2.offset(s3cVar.T.getX(), s3cVar.T.getY());
                if (rectF2.contains(motionEvent.getX(), motionEvent.getY())) {
                    return false;
                }
                s3cVar.b(true);
                return true;
        }
    }
}
