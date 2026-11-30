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
public final class a7 implements View.OnTouchListener {
    public final byte a;
    public final Object b;

    public a7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        m8 m8Var;
        m8 m8Var2;
        float f;
        b74 b74Var;
        float f2;
        av5 av5Var;
        m8 m8Var3;
        m8 m8Var4;
        byte b;
        float f3;
        float f4;
        n3a n3aVar;
        byte b2 = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b2) {
            case 0:
                r7 r7Var = (r7) obj;
                if (motionEvent.getActionMasked() == 0 && (m8Var = r7Var.d) != null && m8Var.isShowing()) {
                    view.getHitRect(r7Var.J);
                    if (!r7Var.J.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        r7Var.d.d(true);
                    }
                }
                return false;
            case 1:
                o oVar = (o) obj;
                if (motionEvent.getActionMasked() == 0 && (m8Var2 = oVar.I) != null && m8Var2.isShowing()) {
                    view.getHitRect(oVar.E0);
                    if (!oVar.E0.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        oVar.I.d(true);
                    }
                }
                return false;
            case 2:
                m42 m42Var = (m42) obj;
                if (motionEvent.getActionMasked() == 1 && !view.hasFocus()) {
                    m42Var.b0();
                }
                return false;
            case 3:
                ax2 ax2Var = (ax2) obj;
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 6 || motionEvent.getAction() == 3) {
                    if (ax2Var.n) {
                        ax2Var.c();
                    } else {
                        ax2Var.b();
                    }
                }
                return true;
            case 4:
                m8 m8Var5 = (m8) ((f9) obj).b;
                if (motionEvent.getActionMasked() == 1 && m8Var5 != null && m8Var5.isShowing()) {
                    Rect rect = gl.Q;
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        m8Var5.d(true);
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
                            actionBarLayout.c0((e) actionBarLayout.getFragmentStack().get(0), false);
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
                        tr9 tr9Var = rVar.Q;
                        if (tr9Var != null && i3 == 5) {
                            boolean z2 = rVar.l0;
                            rVar.l0 = !z2;
                            tr9.v();
                            if (tr9Var.b0 == 5 && (b74Var = tr9Var.X) != null) {
                                if (!z2) {
                                    f2 = 0.0f;
                                } else {
                                    f2 = 1.0f;
                                }
                                b74Var.R(f2);
                            }
                            fhc fhcVar = rVar.V;
                            if (fhcVar != null) {
                                fhcVar.t = rVar.l0;
                            }
                            imageView.animate().cancel();
                            ViewPropertyAnimator animate = imageView.animate();
                            if (rVar.l0) {
                                f5 = 1.0f;
                            }
                            km8.s(animate, f5, 180L);
                        }
                    }
                } else {
                    if (motionEvent.getActionMasked() == 5 && motionEvent.getPointerCount() == 2) {
                        sr9 sr9Var = rVar.S;
                        if (sr9Var.a == 3 && !sr9Var.f) {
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
                            lr9 lr9Var = rVar.T;
                            if (lr9Var == null) {
                                f = 1.0f;
                            } else {
                                f = lr9Var.c;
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
                gv5 gv5Var = (gv5) ((WeakReference) obj).get();
                if (gv5Var != null && (av5Var = gv5Var.m) != null && av5Var.isShowing()) {
                    if (view.getParent() != null) {
                        view.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    int actionMasked2 = motionEvent.getActionMasked();
                    if (actionMasked2 == 2) {
                        gv5Var.e0((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
                    } else if (actionMasked2 == 1) {
                        gv5Var.e0((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
                        View view2 = gv5Var.A0;
                        if (view2 != null) {
                            gv5Var.A0 = null;
                            view2.setPressed(false);
                            view2.performClick();
                        }
                        view.setOnTouchListener(null);
                        gv5Var.z0 = null;
                    } else if (actionMasked2 == 3) {
                        View view3 = gv5Var.A0;
                        if (view3 != null) {
                            view3.setPressed(false);
                            gv5Var.A0 = null;
                        }
                        view.setOnTouchListener(null);
                        gv5Var.z0 = null;
                    }
                    return true;
                }
                view.setOnTouchListener(null);
                return false;
            case 8:
                yz5 yz5Var = (yz5) obj;
                if (motionEvent.getActionMasked() == 0 && (m8Var3 = yz5Var.B1) != null && m8Var3.isShowing()) {
                    view.getHitRect(yz5Var.D1);
                    if (!yz5Var.D1.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        yz5Var.B1.d(true);
                    }
                }
                return false;
            case 9:
                LaunchActivity launchActivity = (LaunchActivity) obj;
                String str = LaunchActivity.C1;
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
                            actionBarLayout2.c0(actionBarLayout2.getFragmentStack().get(0), false);
                        } else {
                            actionBarLayout2.j(true, false);
                        }
                    }
                }
                return true;
            case 10:
                f37 f37Var = (f37) obj;
                f37Var.getClass();
                return ax2.e().i(motionEvent, f37Var.getListView(), f37Var.x, null, f37Var.a);
            case 11:
                t67 t67Var = (t67) obj;
                if (motionEvent.getAction() == 1) {
                    t67Var.d0.a(true);
                }
                return true;
            case 12:
                az7 az7Var = (az7) obj;
                if (motionEvent.getActionMasked() == 0 && (m8Var4 = az7Var.r1) != null && m8Var4.isShowing()) {
                    view.getHitRect(az7Var.t1);
                    if (!az7Var.t1.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        az7Var.r1.d(true);
                    }
                }
                return false;
            case 13:
                da8 da8Var = (da8) obj;
                float x3 = motionEvent.getX();
                float y3 = motionEvent.getY();
                int M = gl.M(14.0f);
                if (motionEvent.getAction() == 0) {
                    float f6 = da8Var.f;
                    float f7 = M;
                    float f8 = f6 - f7;
                    int i6 = (f8 > x3 ? 1 : (f8 == x3 ? 0 : -1));
                    if (i6 < 0 && f6 + f7 > x3) {
                        float f9 = da8Var.h;
                        if (f9 - f7 < y3 && f9 + f7 > y3) {
                            da8Var.n = (byte) 1;
                            da8Var.requestDisallowInterceptTouchEvent(true);
                            da8Var.r = x3;
                            da8Var.s = y3;
                        }
                    }
                    float f10 = da8Var.d;
                    int i7 = ((f8 + f10) > x3 ? 1 : ((f8 + f10) == x3 ? 0 : -1));
                    if (i7 < 0 && f6 + f7 + f10 > x3) {
                        float f11 = da8Var.h;
                        if (f11 - f7 < y3 && f11 + f7 > y3) {
                            da8Var.n = (byte) 2;
                            da8Var.requestDisallowInterceptTouchEvent(true);
                            da8Var.r = x3;
                            da8Var.s = y3;
                        }
                    }
                    if (i6 < 0 && f6 + f7 > x3) {
                        float f12 = da8Var.h;
                        float f13 = da8Var.e;
                        if ((f12 - f7) + f13 < y3 && f12 + f7 + f13 > y3) {
                            da8Var.n = (byte) 3;
                            da8Var.requestDisallowInterceptTouchEvent(true);
                            da8Var.r = x3;
                            da8Var.s = y3;
                        }
                    }
                    if (i7 < 0 && f6 + f7 + f10 > x3) {
                        float f14 = da8Var.h;
                        float f15 = da8Var.e;
                        if ((f14 - f7) + f15 < y3 && f14 + f7 + f15 > y3) {
                            da8Var.n = (byte) 4;
                            da8Var.requestDisallowInterceptTouchEvent(true);
                            da8Var.r = x3;
                            da8Var.s = y3;
                        }
                    }
                    if (f6 < x3 && f6 + f10 > x3) {
                        float f16 = da8Var.h;
                        if (f16 < y3 && f16 + da8Var.e > y3) {
                            da8Var.n = (byte) 5;
                            da8Var.requestDisallowInterceptTouchEvent(true);
                            da8Var.r = x3;
                            da8Var.s = y3;
                        }
                    }
                    da8Var.n = (byte) 0;
                    da8Var.r = x3;
                    da8Var.s = y3;
                } else if (motionEvent.getAction() == 1) {
                    da8Var.n = (byte) 0;
                } else if (motionEvent.getAction() == 2 && (b = da8Var.n) != 0) {
                    float f17 = x3 - da8Var.r;
                    float f18 = y3 - da8Var.s;
                    if (b == 5) {
                        float f19 = da8Var.f + f17;
                        da8Var.f = f19;
                        float f20 = da8Var.h + f18;
                        da8Var.h = f20;
                        int i8 = da8Var.y;
                        float f21 = i8;
                        if (f19 < f21) {
                            da8Var.f = f21;
                        } else {
                            float f22 = da8Var.d;
                            float f23 = i8 + da8Var.w;
                            if (f19 + f22 > f23) {
                                da8Var.f = f23 - f22;
                            }
                        }
                        int i9 = da8Var.E;
                        float f24 = i9;
                        if (f20 < f24) {
                            da8Var.h = f24;
                        } else {
                            float f25 = da8Var.e;
                            float f26 = i9 + da8Var.x;
                            if (f20 + f25 > f26) {
                                da8Var.h = f26 - f25;
                            }
                        }
                    } else if (b == 1) {
                        float f27 = da8Var.d;
                        if (f27 - f17 < 160.0f) {
                            f17 = f27 - 160.0f;
                        }
                        float f28 = da8Var.f;
                        float f29 = da8Var.y;
                        if (f28 + f17 < f29) {
                            f17 = f29 - f28;
                        }
                        if (!da8Var.H) {
                            float f30 = da8Var.h;
                            float f31 = da8Var.E;
                            if (f30 + f17 < f31) {
                                f17 = f31 - f30;
                            }
                            da8Var.f = f28 + f17;
                            da8Var.h = f30 + f17;
                            da8Var.d = f27 - f17;
                            da8Var.e -= f17;
                        } else {
                            float f32 = da8Var.e;
                            if (f32 - f18 < 160.0f) {
                                f18 = f32 - 160.0f;
                            }
                            float f33 = da8Var.h;
                            float f34 = da8Var.E;
                            if (f33 + f18 < f34) {
                                f18 = f34 - f33;
                            }
                            da8Var.f = f28 + f17;
                            da8Var.h = f33 + f18;
                            da8Var.d = f27 - f17;
                            da8Var.e = f32 - f18;
                        }
                    } else if (b == 2) {
                        float f35 = da8Var.d;
                        if (f35 + f17 < 160.0f) {
                            f17 = -(f35 - 160.0f);
                        }
                        float f36 = da8Var.f;
                        float f37 = da8Var.y + da8Var.w;
                        if (f36 + f35 + f17 > f37) {
                            f17 = (f37 - f36) - f35;
                        }
                        if (!da8Var.H) {
                            float f38 = da8Var.h;
                            float f39 = da8Var.E;
                            if (f38 - f17 < f39) {
                                f17 = f38 - f39;
                            }
                            da8Var.h = f38 - f17;
                            da8Var.d = f35 + f17;
                            da8Var.e += f17;
                        } else {
                            float f40 = da8Var.e;
                            if (f40 - f18 < 160.0f) {
                                f18 = f40 - 160.0f;
                            }
                            float f41 = da8Var.h;
                            float f42 = da8Var.E;
                            if (f41 + f18 < f42) {
                                f18 = f42 - f41;
                            }
                            da8Var.h = f41 + f18;
                            da8Var.d = f35 + f17;
                            da8Var.e = f40 - f18;
                        }
                    } else if (b == 3) {
                        float f43 = da8Var.d;
                        if (f43 - f17 < 160.0f) {
                            f17 = f43 - 160.0f;
                        }
                        float f44 = da8Var.f;
                        float f45 = da8Var.y;
                        if (f44 + f17 < f45) {
                            f17 = f45 - f44;
                        }
                        boolean z3 = da8Var.H;
                        float f46 = da8Var.h;
                        if (!z3) {
                            float f47 = f46 + f43;
                            int i10 = da8Var.E;
                            int i11 = da8Var.x;
                            if (f47 - f17 > i10 + i11) {
                                f17 = (f47 - i10) - i11;
                            }
                            da8Var.f = f44 + f17;
                            da8Var.d = f43 - f17;
                            da8Var.e -= f17;
                        } else {
                            float f48 = da8Var.e;
                            float f49 = da8Var.E + da8Var.x;
                            if (f46 + f48 + f18 > f49) {
                                f18 = (f49 - f46) - f48;
                            }
                            da8Var.f = f44 + f17;
                            da8Var.d = f43 - f17;
                            float f50 = f48 + f18;
                            da8Var.e = f50;
                            if (f50 < 160.0f) {
                                da8Var.e = 160.0f;
                            }
                        }
                    } else if (b == 4) {
                        float f51 = da8Var.f;
                        float f52 = da8Var.d;
                        float f53 = da8Var.y + da8Var.w;
                        if (f51 + f52 + f17 > f53) {
                            f17 = (f53 - f51) - f52;
                        }
                        boolean z4 = da8Var.H;
                        float f54 = da8Var.h;
                        if (!z4) {
                            float f55 = da8Var.E + da8Var.x;
                            if (f54 + f52 + f17 > f55) {
                                f17 = (f55 - f54) - f52;
                            }
                            f3 = f52 + f17;
                            da8Var.d = f3;
                            f4 = da8Var.e + f17;
                            da8Var.e = f4;
                        } else {
                            float f56 = da8Var.e;
                            float f57 = da8Var.E + da8Var.x;
                            if (f54 + f56 + f18 > f57) {
                                f18 = (f57 - f54) - f56;
                            }
                            f3 = f52 + f17;
                            da8Var.d = f3;
                            f4 = f56 + f18;
                            da8Var.e = f4;
                        }
                        if (f3 < 160.0f) {
                            da8Var.d = 160.0f;
                        }
                        if (f4 < 160.0f) {
                            da8Var.e = 160.0f;
                        }
                    }
                    da8Var.r = x3;
                    da8Var.s = y3;
                    da8Var.invalidate();
                }
                return true;
            case 14:
                lk8 lk8Var = (lk8) obj;
                if (lk8Var.U == null || motionEvent.getAction() != 0) {
                    return false;
                }
                Drawable backgroundDrawable = ((ActionBarPopupWindow$ActionBarPopupWindowLayout) lk8Var.U).getBackgroundDrawable();
                RectF rectF = gl.P;
                rectF.set(backgroundDrawable.getBounds());
                rectF.offset(lk8Var.U.getX(), lk8Var.U.getY());
                if (rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                    return false;
                }
                lk8Var.b(true);
                return true;
            case 15:
                y3a y3aVar = (y3a) obj;
                if (motionEvent.getAction() != 0 || (n3aVar = y3aVar.V1) == null) {
                    return false;
                }
                n3aVar.run();
                return true;
            case 16:
                i7b i7bVar = (i7b) obj;
                if (i7bVar.L1) {
                    return false;
                }
                return ax2.e().i(motionEvent, i7bVar.m1, i7bVar.B1, i7bVar.g2, i7bVar.J0);
            default:
                bwb bwbVar = (bwb) obj;
                if (bwbVar.T == null || motionEvent.getAction() != 0) {
                    return false;
                }
                Drawable backgroundDrawable2 = ((ActionBarPopupWindow$ActionBarPopupWindowLayout) bwbVar.T).getBackgroundDrawable();
                RectF rectF2 = gl.P;
                rectF2.set(backgroundDrawable2.getBounds());
                rectF2.offset(bwbVar.T.getX(), bwbVar.T.getY());
                if (rectF2.contains(motionEvent.getX(), motionEvent.getY())) {
                    return false;
                }
                bwbVar.b(true);
                return true;
        }
    }
}
