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
        d74 d74Var;
        float f2;
        dw5 dw5Var;
        m8 m8Var3;
        m8 m8Var4;
        byte b;
        float f3;
        float f4;
        u4a u4aVar;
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
                    m42Var.c0();
                }
                return false;
            case 3:
                cx2 cx2Var = (cx2) obj;
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 6 || motionEvent.getAction() == 3) {
                    if (cx2Var.n) {
                        cx2Var.c();
                    } else {
                        cx2Var.b();
                    }
                }
                return true;
            case 4:
                m8 m8Var5 = (m8) ((f9) obj).b;
                if (motionEvent.getActionMasked() == 1 && m8Var5 != null && m8Var5.isShowing()) {
                    Rect rect = hl.Q;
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
                        at9 at9Var = rVar.Q;
                        if (at9Var != null && i3 == 5) {
                            boolean z2 = rVar.l0;
                            rVar.l0 = !z2;
                            at9.v();
                            if (at9Var.b0 == 5 && (d74Var = at9Var.X) != null) {
                                if (!z2) {
                                    f2 = 0.0f;
                                } else {
                                    f2 = 1.0f;
                                }
                                d74Var.R(f2);
                            }
                            nic nicVar = rVar.V;
                            if (nicVar != null) {
                                nicVar.t = rVar.l0;
                            }
                            imageView.animate().cancel();
                            ViewPropertyAnimator animate = imageView.animate();
                            if (rVar.l0) {
                                f5 = 1.0f;
                            }
                            tn8.s(animate, f5, 180L);
                        }
                    }
                } else {
                    if (motionEvent.getActionMasked() == 5 && motionEvent.getPointerCount() == 2) {
                        zs9 zs9Var = rVar.S;
                        if (zs9Var.a == 3 && !zs9Var.f) {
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
                            ss9 ss9Var = rVar.T;
                            if (ss9Var == null) {
                                f = 1.0f;
                            } else {
                                f = ss9Var.c;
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
                jw5 jw5Var = (jw5) ((WeakReference) obj).get();
                if (jw5Var != null && (dw5Var = jw5Var.m) != null && dw5Var.isShowing()) {
                    if (view.getParent() != null) {
                        view.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    int actionMasked2 = motionEvent.getActionMasked();
                    if (actionMasked2 == 2) {
                        jw5Var.e0((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
                    } else if (actionMasked2 == 1) {
                        jw5Var.e0((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
                        View view2 = jw5Var.A0;
                        if (view2 != null) {
                            jw5Var.A0 = null;
                            view2.setPressed(false);
                            view2.performClick();
                        }
                        view.setOnTouchListener(null);
                        jw5Var.z0 = null;
                    } else if (actionMasked2 == 3) {
                        View view3 = jw5Var.A0;
                        if (view3 != null) {
                            view3.setPressed(false);
                            jw5Var.A0 = null;
                        }
                        view.setOnTouchListener(null);
                        jw5Var.z0 = null;
                    }
                    return true;
                }
                view.setOnTouchListener(null);
                return false;
            case 8:
                b16 b16Var = (b16) obj;
                if (motionEvent.getActionMasked() == 0 && (m8Var3 = b16Var.H1) != null && m8Var3.isShowing()) {
                    view.getHitRect(b16Var.J1);
                    if (!b16Var.J1.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        b16Var.H1.d(true);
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
                h47 h47Var = (h47) obj;
                h47Var.getClass();
                return cx2.e().i(motionEvent, h47Var.getListView(), h47Var.x, null, h47Var.a);
            case 11:
                v77 v77Var = (v77) obj;
                if (motionEvent.getAction() == 1) {
                    v77Var.d0.a(true);
                }
                return true;
            case 12:
                h08 h08Var = (h08) obj;
                if (motionEvent.getActionMasked() == 0 && (m8Var4 = h08Var.x1) != null && m8Var4.isShowing()) {
                    view.getHitRect(h08Var.z1);
                    if (!h08Var.z1.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        h08Var.x1.d(true);
                    }
                }
                return false;
            case 13:
                kb8 kb8Var = (kb8) obj;
                float x3 = motionEvent.getX();
                float y3 = motionEvent.getY();
                int M = hl.M(14.0f);
                if (motionEvent.getAction() == 0) {
                    float f6 = kb8Var.f;
                    float f7 = M;
                    float f8 = f6 - f7;
                    int i6 = (f8 > x3 ? 1 : (f8 == x3 ? 0 : -1));
                    if (i6 < 0 && f6 + f7 > x3) {
                        float f9 = kb8Var.h;
                        if (f9 - f7 < y3 && f9 + f7 > y3) {
                            kb8Var.n = (byte) 1;
                            kb8Var.requestDisallowInterceptTouchEvent(true);
                            kb8Var.r = x3;
                            kb8Var.s = y3;
                        }
                    }
                    float f10 = kb8Var.d;
                    int i7 = ((f8 + f10) > x3 ? 1 : ((f8 + f10) == x3 ? 0 : -1));
                    if (i7 < 0 && f6 + f7 + f10 > x3) {
                        float f11 = kb8Var.h;
                        if (f11 - f7 < y3 && f11 + f7 > y3) {
                            kb8Var.n = (byte) 2;
                            kb8Var.requestDisallowInterceptTouchEvent(true);
                            kb8Var.r = x3;
                            kb8Var.s = y3;
                        }
                    }
                    if (i6 < 0 && f6 + f7 > x3) {
                        float f12 = kb8Var.h;
                        float f13 = kb8Var.e;
                        if ((f12 - f7) + f13 < y3 && f12 + f7 + f13 > y3) {
                            kb8Var.n = (byte) 3;
                            kb8Var.requestDisallowInterceptTouchEvent(true);
                            kb8Var.r = x3;
                            kb8Var.s = y3;
                        }
                    }
                    if (i7 < 0 && f6 + f7 + f10 > x3) {
                        float f14 = kb8Var.h;
                        float f15 = kb8Var.e;
                        if ((f14 - f7) + f15 < y3 && f14 + f7 + f15 > y3) {
                            kb8Var.n = (byte) 4;
                            kb8Var.requestDisallowInterceptTouchEvent(true);
                            kb8Var.r = x3;
                            kb8Var.s = y3;
                        }
                    }
                    if (f6 < x3 && f6 + f10 > x3) {
                        float f16 = kb8Var.h;
                        if (f16 < y3 && f16 + kb8Var.e > y3) {
                            kb8Var.n = (byte) 5;
                            kb8Var.requestDisallowInterceptTouchEvent(true);
                            kb8Var.r = x3;
                            kb8Var.s = y3;
                        }
                    }
                    kb8Var.n = (byte) 0;
                    kb8Var.r = x3;
                    kb8Var.s = y3;
                } else if (motionEvent.getAction() == 1) {
                    kb8Var.n = (byte) 0;
                } else if (motionEvent.getAction() == 2 && (b = kb8Var.n) != 0) {
                    float f17 = x3 - kb8Var.r;
                    float f18 = y3 - kb8Var.s;
                    if (b == 5) {
                        float f19 = kb8Var.f + f17;
                        kb8Var.f = f19;
                        float f20 = kb8Var.h + f18;
                        kb8Var.h = f20;
                        int i8 = kb8Var.y;
                        float f21 = i8;
                        if (f19 < f21) {
                            kb8Var.f = f21;
                        } else {
                            float f22 = kb8Var.d;
                            float f23 = i8 + kb8Var.w;
                            if (f19 + f22 > f23) {
                                kb8Var.f = f23 - f22;
                            }
                        }
                        int i9 = kb8Var.E;
                        float f24 = i9;
                        if (f20 < f24) {
                            kb8Var.h = f24;
                        } else {
                            float f25 = kb8Var.e;
                            float f26 = i9 + kb8Var.x;
                            if (f20 + f25 > f26) {
                                kb8Var.h = f26 - f25;
                            }
                        }
                    } else if (b == 1) {
                        float f27 = kb8Var.d;
                        if (f27 - f17 < 160.0f) {
                            f17 = f27 - 160.0f;
                        }
                        float f28 = kb8Var.f;
                        float f29 = kb8Var.y;
                        if (f28 + f17 < f29) {
                            f17 = f29 - f28;
                        }
                        if (!kb8Var.H) {
                            float f30 = kb8Var.h;
                            float f31 = kb8Var.E;
                            if (f30 + f17 < f31) {
                                f17 = f31 - f30;
                            }
                            kb8Var.f = f28 + f17;
                            kb8Var.h = f30 + f17;
                            kb8Var.d = f27 - f17;
                            kb8Var.e -= f17;
                        } else {
                            float f32 = kb8Var.e;
                            if (f32 - f18 < 160.0f) {
                                f18 = f32 - 160.0f;
                            }
                            float f33 = kb8Var.h;
                            float f34 = kb8Var.E;
                            if (f33 + f18 < f34) {
                                f18 = f34 - f33;
                            }
                            kb8Var.f = f28 + f17;
                            kb8Var.h = f33 + f18;
                            kb8Var.d = f27 - f17;
                            kb8Var.e = f32 - f18;
                        }
                    } else if (b == 2) {
                        float f35 = kb8Var.d;
                        if (f35 + f17 < 160.0f) {
                            f17 = -(f35 - 160.0f);
                        }
                        float f36 = kb8Var.f;
                        float f37 = kb8Var.y + kb8Var.w;
                        if (f36 + f35 + f17 > f37) {
                            f17 = (f37 - f36) - f35;
                        }
                        if (!kb8Var.H) {
                            float f38 = kb8Var.h;
                            float f39 = kb8Var.E;
                            if (f38 - f17 < f39) {
                                f17 = f38 - f39;
                            }
                            kb8Var.h = f38 - f17;
                            kb8Var.d = f35 + f17;
                            kb8Var.e += f17;
                        } else {
                            float f40 = kb8Var.e;
                            if (f40 - f18 < 160.0f) {
                                f18 = f40 - 160.0f;
                            }
                            float f41 = kb8Var.h;
                            float f42 = kb8Var.E;
                            if (f41 + f18 < f42) {
                                f18 = f42 - f41;
                            }
                            kb8Var.h = f41 + f18;
                            kb8Var.d = f35 + f17;
                            kb8Var.e = f40 - f18;
                        }
                    } else if (b == 3) {
                        float f43 = kb8Var.d;
                        if (f43 - f17 < 160.0f) {
                            f17 = f43 - 160.0f;
                        }
                        float f44 = kb8Var.f;
                        float f45 = kb8Var.y;
                        if (f44 + f17 < f45) {
                            f17 = f45 - f44;
                        }
                        boolean z3 = kb8Var.H;
                        float f46 = kb8Var.h;
                        if (!z3) {
                            float f47 = f46 + f43;
                            int i10 = kb8Var.E;
                            int i11 = kb8Var.x;
                            if (f47 - f17 > i10 + i11) {
                                f17 = (f47 - i10) - i11;
                            }
                            kb8Var.f = f44 + f17;
                            kb8Var.d = f43 - f17;
                            kb8Var.e -= f17;
                        } else {
                            float f48 = kb8Var.e;
                            float f49 = kb8Var.E + kb8Var.x;
                            if (f46 + f48 + f18 > f49) {
                                f18 = (f49 - f46) - f48;
                            }
                            kb8Var.f = f44 + f17;
                            kb8Var.d = f43 - f17;
                            float f50 = f48 + f18;
                            kb8Var.e = f50;
                            if (f50 < 160.0f) {
                                kb8Var.e = 160.0f;
                            }
                        }
                    } else if (b == 4) {
                        float f51 = kb8Var.f;
                        float f52 = kb8Var.d;
                        float f53 = kb8Var.y + kb8Var.w;
                        if (f51 + f52 + f17 > f53) {
                            f17 = (f53 - f51) - f52;
                        }
                        boolean z4 = kb8Var.H;
                        float f54 = kb8Var.h;
                        if (!z4) {
                            float f55 = kb8Var.E + kb8Var.x;
                            if (f54 + f52 + f17 > f55) {
                                f17 = (f55 - f54) - f52;
                            }
                            f3 = f52 + f17;
                            kb8Var.d = f3;
                            f4 = kb8Var.e + f17;
                            kb8Var.e = f4;
                        } else {
                            float f56 = kb8Var.e;
                            float f57 = kb8Var.E + kb8Var.x;
                            if (f54 + f56 + f18 > f57) {
                                f18 = (f57 - f54) - f56;
                            }
                            f3 = f52 + f17;
                            kb8Var.d = f3;
                            f4 = f56 + f18;
                            kb8Var.e = f4;
                        }
                        if (f3 < 160.0f) {
                            kb8Var.d = 160.0f;
                        }
                        if (f4 < 160.0f) {
                            kb8Var.e = 160.0f;
                        }
                    }
                    kb8Var.r = x3;
                    kb8Var.s = y3;
                    kb8Var.invalidate();
                }
                return true;
            case 14:
                ul8 ul8Var = (ul8) obj;
                if (ul8Var.U == null || motionEvent.getAction() != 0) {
                    return false;
                }
                Drawable backgroundDrawable = ((ActionBarPopupWindow$ActionBarPopupWindowLayout) ul8Var.U).getBackgroundDrawable();
                RectF rectF = hl.P;
                rectF.set(backgroundDrawable.getBounds());
                rectF.offset(ul8Var.U.getX(), ul8Var.U.getY());
                if (rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                    return false;
                }
                ul8Var.b(true);
                return true;
            case 15:
                f5a f5aVar = (f5a) obj;
                if (motionEvent.getAction() != 0 || (u4aVar = f5aVar.V1) == null) {
                    return false;
                }
                u4aVar.run();
                return true;
            case 16:
                p8b p8bVar = (p8b) obj;
                if (p8bVar.L1) {
                    return false;
                }
                return cx2.e().i(motionEvent, p8bVar.m1, p8bVar.B1, p8bVar.g2, p8bVar.J0);
            default:
                ixb ixbVar = (ixb) obj;
                if (ixbVar.T == null || motionEvent.getAction() != 0) {
                    return false;
                }
                Drawable backgroundDrawable2 = ((ActionBarPopupWindow$ActionBarPopupWindowLayout) ixbVar.T).getBackgroundDrawable();
                RectF rectF2 = hl.P;
                rectF2.set(backgroundDrawable2.getBounds());
                rectF2.offset(ixbVar.T.getX(), ixbVar.T.getY());
                if (rectF2.contains(motionEvent.getX(), motionEvent.getY())) {
                    return false;
                }
                ixbVar.b(true);
                return true;
        }
    }
}
