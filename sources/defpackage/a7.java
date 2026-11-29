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
        v74 v74Var;
        float f2;
        vv5 vv5Var;
        m8 m8Var3;
        m8 m8Var4;
        byte b;
        float f3;
        float f4;
        v3a v3aVar;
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
                i52 i52Var = (i52) obj;
                if (motionEvent.getActionMasked() == 1 && !view.hasFocus()) {
                    i52Var.c0();
                }
                return false;
            case 3:
                xx2 xx2Var = (xx2) obj;
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 6 || motionEvent.getAction() == 3) {
                    if (xx2Var.n) {
                        xx2Var.c();
                    } else {
                        xx2Var.b();
                    }
                }
                return true;
            case 4:
                m8 m8Var5 = (m8) ((f9) obj).b;
                if (motionEvent.getActionMasked() == 1 && m8Var5 != null && m8Var5.isShowing()) {
                    Rect rect = hm.Q;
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
                        bs9 bs9Var = rVar.Q;
                        if (bs9Var != null && i3 == 5) {
                            boolean z2 = rVar.l0;
                            rVar.l0 = !z2;
                            bs9.v();
                            if (bs9Var.b0 == 5 && (v74Var = bs9Var.X) != null) {
                                if (!z2) {
                                    f2 = 0.0f;
                                } else {
                                    f2 = 1.0f;
                                }
                                v74Var.R(f2);
                            }
                            qhc qhcVar = rVar.V;
                            if (qhcVar != null) {
                                qhcVar.t = rVar.l0;
                            }
                            imageView.animate().cancel();
                            ViewPropertyAnimator animate = imageView.animate();
                            if (rVar.l0) {
                                f5 = 1.0f;
                            }
                            um8.s(animate, f5, 180L);
                        }
                    }
                } else {
                    if (motionEvent.getActionMasked() == 5 && motionEvent.getPointerCount() == 2) {
                        as9 as9Var = rVar.S;
                        if (as9Var.a == 3 && !as9Var.f) {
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
                            tr9 tr9Var = rVar.T;
                            if (tr9Var == null) {
                                f = 1.0f;
                            } else {
                                f = tr9Var.c;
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
                bw5 bw5Var = (bw5) ((WeakReference) obj).get();
                if (bw5Var != null && (vv5Var = bw5Var.m) != null && vv5Var.isShowing()) {
                    if (view.getParent() != null) {
                        view.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    int actionMasked2 = motionEvent.getActionMasked();
                    if (actionMasked2 == 2) {
                        bw5Var.c0((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
                    } else if (actionMasked2 == 1) {
                        bw5Var.c0((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
                        View view2 = bw5Var.v0;
                        if (view2 != null) {
                            bw5Var.v0 = null;
                            view2.setPressed(false);
                            view2.performClick();
                        }
                        view.setOnTouchListener(null);
                        bw5Var.u0 = null;
                    } else if (actionMasked2 == 3) {
                        View view3 = bw5Var.v0;
                        if (view3 != null) {
                            view3.setPressed(false);
                            bw5Var.v0 = null;
                        }
                        view.setOnTouchListener(null);
                        bw5Var.u0 = null;
                    }
                    return true;
                }
                view.setOnTouchListener(null);
                return false;
            case 8:
                t06 t06Var = (t06) obj;
                if (motionEvent.getActionMasked() == 0 && (m8Var3 = t06Var.H1) != null && m8Var3.isShowing()) {
                    view.getHitRect(t06Var.J1);
                    if (!t06Var.J1.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        t06Var.H1.d(true);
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
                z37 z37Var = (z37) obj;
                z37Var.getClass();
                return xx2.e().i(motionEvent, z37Var.getListView(), z37Var.x, null, z37Var.a);
            case 11:
                n77 n77Var = (n77) obj;
                if (motionEvent.getAction() == 1) {
                    n77Var.d0.a(true);
                }
                return true;
            case 12:
                mz7 mz7Var = (mz7) obj;
                if (motionEvent.getActionMasked() == 0 && (m8Var4 = mz7Var.x1) != null && m8Var4.isShowing()) {
                    view.getHitRect(mz7Var.z1);
                    if (!mz7Var.z1.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        mz7Var.x1.d(true);
                    }
                }
                return false;
            case 13:
                oa8 oa8Var = (oa8) obj;
                float x3 = motionEvent.getX();
                float y3 = motionEvent.getY();
                int L = hm.L(14.0f);
                if (motionEvent.getAction() == 0) {
                    float f6 = oa8Var.f;
                    float f7 = L;
                    float f8 = f6 - f7;
                    int i6 = (f8 > x3 ? 1 : (f8 == x3 ? 0 : -1));
                    if (i6 < 0 && f6 + f7 > x3) {
                        float f9 = oa8Var.h;
                        if (f9 - f7 < y3 && f9 + f7 > y3) {
                            oa8Var.n = (byte) 1;
                            oa8Var.requestDisallowInterceptTouchEvent(true);
                            oa8Var.r = x3;
                            oa8Var.s = y3;
                        }
                    }
                    float f10 = oa8Var.d;
                    int i7 = ((f8 + f10) > x3 ? 1 : ((f8 + f10) == x3 ? 0 : -1));
                    if (i7 < 0 && f6 + f7 + f10 > x3) {
                        float f11 = oa8Var.h;
                        if (f11 - f7 < y3 && f11 + f7 > y3) {
                            oa8Var.n = (byte) 2;
                            oa8Var.requestDisallowInterceptTouchEvent(true);
                            oa8Var.r = x3;
                            oa8Var.s = y3;
                        }
                    }
                    if (i6 < 0 && f6 + f7 > x3) {
                        float f12 = oa8Var.h;
                        float f13 = oa8Var.e;
                        if ((f12 - f7) + f13 < y3 && f12 + f7 + f13 > y3) {
                            oa8Var.n = (byte) 3;
                            oa8Var.requestDisallowInterceptTouchEvent(true);
                            oa8Var.r = x3;
                            oa8Var.s = y3;
                        }
                    }
                    if (i7 < 0 && f6 + f7 + f10 > x3) {
                        float f14 = oa8Var.h;
                        float f15 = oa8Var.e;
                        if ((f14 - f7) + f15 < y3 && f14 + f7 + f15 > y3) {
                            oa8Var.n = (byte) 4;
                            oa8Var.requestDisallowInterceptTouchEvent(true);
                            oa8Var.r = x3;
                            oa8Var.s = y3;
                        }
                    }
                    if (f6 < x3 && f6 + f10 > x3) {
                        float f16 = oa8Var.h;
                        if (f16 < y3 && f16 + oa8Var.e > y3) {
                            oa8Var.n = (byte) 5;
                            oa8Var.requestDisallowInterceptTouchEvent(true);
                            oa8Var.r = x3;
                            oa8Var.s = y3;
                        }
                    }
                    oa8Var.n = (byte) 0;
                    oa8Var.r = x3;
                    oa8Var.s = y3;
                } else if (motionEvent.getAction() == 1) {
                    oa8Var.n = (byte) 0;
                } else if (motionEvent.getAction() == 2 && (b = oa8Var.n) != 0) {
                    float f17 = x3 - oa8Var.r;
                    float f18 = y3 - oa8Var.s;
                    if (b == 5) {
                        float f19 = oa8Var.f + f17;
                        oa8Var.f = f19;
                        float f20 = oa8Var.h + f18;
                        oa8Var.h = f20;
                        int i8 = oa8Var.y;
                        float f21 = i8;
                        if (f19 < f21) {
                            oa8Var.f = f21;
                        } else {
                            float f22 = oa8Var.d;
                            float f23 = i8 + oa8Var.w;
                            if (f19 + f22 > f23) {
                                oa8Var.f = f23 - f22;
                            }
                        }
                        int i9 = oa8Var.E;
                        float f24 = i9;
                        if (f20 < f24) {
                            oa8Var.h = f24;
                        } else {
                            float f25 = oa8Var.e;
                            float f26 = i9 + oa8Var.x;
                            if (f20 + f25 > f26) {
                                oa8Var.h = f26 - f25;
                            }
                        }
                    } else if (b == 1) {
                        float f27 = oa8Var.d;
                        if (f27 - f17 < 160.0f) {
                            f17 = f27 - 160.0f;
                        }
                        float f28 = oa8Var.f;
                        float f29 = oa8Var.y;
                        if (f28 + f17 < f29) {
                            f17 = f29 - f28;
                        }
                        if (!oa8Var.H) {
                            float f30 = oa8Var.h;
                            float f31 = oa8Var.E;
                            if (f30 + f17 < f31) {
                                f17 = f31 - f30;
                            }
                            oa8Var.f = f28 + f17;
                            oa8Var.h = f30 + f17;
                            oa8Var.d = f27 - f17;
                            oa8Var.e -= f17;
                        } else {
                            float f32 = oa8Var.e;
                            if (f32 - f18 < 160.0f) {
                                f18 = f32 - 160.0f;
                            }
                            float f33 = oa8Var.h;
                            float f34 = oa8Var.E;
                            if (f33 + f18 < f34) {
                                f18 = f34 - f33;
                            }
                            oa8Var.f = f28 + f17;
                            oa8Var.h = f33 + f18;
                            oa8Var.d = f27 - f17;
                            oa8Var.e = f32 - f18;
                        }
                    } else if (b == 2) {
                        float f35 = oa8Var.d;
                        if (f35 + f17 < 160.0f) {
                            f17 = -(f35 - 160.0f);
                        }
                        float f36 = oa8Var.f;
                        float f37 = oa8Var.y + oa8Var.w;
                        if (f36 + f35 + f17 > f37) {
                            f17 = (f37 - f36) - f35;
                        }
                        if (!oa8Var.H) {
                            float f38 = oa8Var.h;
                            float f39 = oa8Var.E;
                            if (f38 - f17 < f39) {
                                f17 = f38 - f39;
                            }
                            oa8Var.h = f38 - f17;
                            oa8Var.d = f35 + f17;
                            oa8Var.e += f17;
                        } else {
                            float f40 = oa8Var.e;
                            if (f40 - f18 < 160.0f) {
                                f18 = f40 - 160.0f;
                            }
                            float f41 = oa8Var.h;
                            float f42 = oa8Var.E;
                            if (f41 + f18 < f42) {
                                f18 = f42 - f41;
                            }
                            oa8Var.h = f41 + f18;
                            oa8Var.d = f35 + f17;
                            oa8Var.e = f40 - f18;
                        }
                    } else if (b == 3) {
                        float f43 = oa8Var.d;
                        if (f43 - f17 < 160.0f) {
                            f17 = f43 - 160.0f;
                        }
                        float f44 = oa8Var.f;
                        float f45 = oa8Var.y;
                        if (f44 + f17 < f45) {
                            f17 = f45 - f44;
                        }
                        boolean z3 = oa8Var.H;
                        float f46 = oa8Var.h;
                        if (!z3) {
                            float f47 = f46 + f43;
                            int i10 = oa8Var.E;
                            int i11 = oa8Var.x;
                            if (f47 - f17 > i10 + i11) {
                                f17 = (f47 - i10) - i11;
                            }
                            oa8Var.f = f44 + f17;
                            oa8Var.d = f43 - f17;
                            oa8Var.e -= f17;
                        } else {
                            float f48 = oa8Var.e;
                            float f49 = oa8Var.E + oa8Var.x;
                            if (f46 + f48 + f18 > f49) {
                                f18 = (f49 - f46) - f48;
                            }
                            oa8Var.f = f44 + f17;
                            oa8Var.d = f43 - f17;
                            float f50 = f48 + f18;
                            oa8Var.e = f50;
                            if (f50 < 160.0f) {
                                oa8Var.e = 160.0f;
                            }
                        }
                    } else if (b == 4) {
                        float f51 = oa8Var.f;
                        float f52 = oa8Var.d;
                        float f53 = oa8Var.y + oa8Var.w;
                        if (f51 + f52 + f17 > f53) {
                            f17 = (f53 - f51) - f52;
                        }
                        boolean z4 = oa8Var.H;
                        float f54 = oa8Var.h;
                        if (!z4) {
                            float f55 = oa8Var.E + oa8Var.x;
                            if (f54 + f52 + f17 > f55) {
                                f17 = (f55 - f54) - f52;
                            }
                            f3 = f52 + f17;
                            oa8Var.d = f3;
                            f4 = oa8Var.e + f17;
                            oa8Var.e = f4;
                        } else {
                            float f56 = oa8Var.e;
                            float f57 = oa8Var.E + oa8Var.x;
                            if (f54 + f56 + f18 > f57) {
                                f18 = (f57 - f54) - f56;
                            }
                            f3 = f52 + f17;
                            oa8Var.d = f3;
                            f4 = f56 + f18;
                            oa8Var.e = f4;
                        }
                        if (f3 < 160.0f) {
                            oa8Var.d = 160.0f;
                        }
                        if (f4 < 160.0f) {
                            oa8Var.e = 160.0f;
                        }
                    }
                    oa8Var.r = x3;
                    oa8Var.s = y3;
                    oa8Var.invalidate();
                }
                return true;
            case 14:
                vk8 vk8Var = (vk8) obj;
                if (vk8Var.U == null || motionEvent.getAction() != 0) {
                    return false;
                }
                Drawable backgroundDrawable = ((ActionBarPopupWindow$ActionBarPopupWindowLayout) vk8Var.U).getBackgroundDrawable();
                RectF rectF = hm.P;
                rectF.set(backgroundDrawable.getBounds());
                rectF.offset(vk8Var.U.getX(), vk8Var.U.getY());
                if (rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                    return false;
                }
                vk8Var.b(true);
                return true;
            case 15:
                g4a g4aVar = (g4a) obj;
                if (motionEvent.getAction() != 0 || (v3aVar = g4aVar.V1) == null) {
                    return false;
                }
                v3aVar.run();
                return true;
            case 16:
                p7b p7bVar = (p7b) obj;
                if (p7bVar.L1) {
                    return false;
                }
                return xx2.e().i(motionEvent, p7bVar.m1, p7bVar.B1, p7bVar.g2, p7bVar.J0);
            default:
                lwb lwbVar = (lwb) obj;
                if (lwbVar.T == null || motionEvent.getAction() != 0) {
                    return false;
                }
                Drawable backgroundDrawable2 = ((ActionBarPopupWindow$ActionBarPopupWindowLayout) lwbVar.T).getBackgroundDrawable();
                RectF rectF2 = hm.P;
                rectF2.set(backgroundDrawable2.getBounds());
                rectF2.offset(lwbVar.T.getX(), lwbVar.T.getY());
                if (rectF2.contains(motionEvent.getX(), motionEvent.getY())) {
                    return false;
                }
                lwbVar.b(true);
                return true;
        }
    }
}
