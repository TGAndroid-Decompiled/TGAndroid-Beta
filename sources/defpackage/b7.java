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
public final class b7 implements View.OnTouchListener {
    public final byte a;
    public final Object b;

    public b7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        n8 n8Var;
        n8 n8Var2;
        float f;
        t84 t84Var;
        float f2;
        gy5 gy5Var;
        n8 n8Var3;
        n8 n8Var4;
        byte b;
        float f3;
        float f4;
        v7a v7aVar;
        byte b2 = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b2) {
            case 0:
                s7 s7Var = (s7) obj;
                if (motionEvent.getActionMasked() == 0 && (n8Var = s7Var.d) != null && n8Var.isShowing()) {
                    view.getHitRect(s7Var.J);
                    if (!s7Var.J.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        s7Var.d.d(true);
                    }
                }
                return false;
            case 1:
                o oVar = (o) obj;
                if (motionEvent.getActionMasked() == 0 && (n8Var2 = oVar.I) != null && n8Var2.isShowing()) {
                    view.getHitRect(oVar.E0);
                    if (!oVar.E0.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        oVar.I.d(true);
                    }
                }
                return false;
            case 2:
                p52 p52Var = (p52) obj;
                if (motionEvent.getActionMasked() == 1 && !view.hasFocus()) {
                    p52Var.q0();
                }
                return false;
            case 3:
                oy2 oy2Var = (oy2) obj;
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 6 || motionEvent.getAction() == 3) {
                    if (oy2Var.n) {
                        oy2Var.c();
                    } else {
                        oy2Var.b();
                    }
                }
                return true;
            case 4:
                n8 n8Var5 = (n8) ((g9) obj).b;
                if (motionEvent.getActionMasked() == 1 && n8Var5 != null && n8Var5.isShowing()) {
                    Rect rect = pl.Q;
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        n8Var5.d(true);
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
                        yv9 yv9Var = rVar.Q;
                        if (yv9Var != null && i3 == 5) {
                            boolean z2 = rVar.l0;
                            rVar.l0 = !z2;
                            yv9.v();
                            if (yv9Var.b0 == 5 && (t84Var = yv9Var.X) != null) {
                                if (!z2) {
                                    f2 = 0.0f;
                                } else {
                                    f2 = 1.0f;
                                }
                                t84Var.R(f2);
                            }
                            emc emcVar = rVar.V;
                            if (emcVar != null) {
                                emcVar.t = rVar.l0;
                            }
                            imageView.animate().cancel();
                            ViewPropertyAnimator animate = imageView.animate();
                            if (rVar.l0) {
                                f5 = 1.0f;
                            }
                            xq8.s(animate, f5, 180L);
                        }
                    }
                } else {
                    if (motionEvent.getActionMasked() == 5 && motionEvent.getPointerCount() == 2) {
                        xv9 xv9Var = rVar.S;
                        if (xv9Var.a == 3 && !xv9Var.f) {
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
                            qv9 qv9Var = rVar.T;
                            if (qv9Var == null) {
                                f = 1.0f;
                            } else {
                                f = qv9Var.c;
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
                ny5 ny5Var = (ny5) ((WeakReference) obj).get();
                if (ny5Var != null && (gy5Var = ny5Var.m) != null && gy5Var.isShowing()) {
                    if (view.getParent() != null) {
                        view.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    int actionMasked2 = motionEvent.getActionMasked();
                    if (actionMasked2 == 2) {
                        ny5Var.e0((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
                    } else if (actionMasked2 == 1) {
                        ny5Var.e0((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
                        View view2 = ny5Var.H0;
                        if (view2 != null) {
                            ny5Var.H0 = null;
                            view2.setPressed(false);
                            view2.performClick();
                        }
                        view.setOnTouchListener(null);
                        ny5Var.G0 = null;
                    } else if (actionMasked2 == 3) {
                        View view3 = ny5Var.H0;
                        if (view3 != null) {
                            view3.setPressed(false);
                            ny5Var.H0 = null;
                        }
                        view.setOnTouchListener(null);
                        ny5Var.G0 = null;
                    }
                    return true;
                }
                view.setOnTouchListener(null);
                return false;
            case 8:
                d36 d36Var = (d36) obj;
                if (motionEvent.getActionMasked() == 0 && (n8Var3 = d36Var.L1) != null && n8Var3.isShowing()) {
                    view.getHitRect(d36Var.N1);
                    if (!d36Var.N1.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        d36Var.L1.d(true);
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
                k67 k67Var = (k67) obj;
                k67Var.getClass();
                return oy2.e().i(motionEvent, k67Var.getListView(), k67Var.x, null, k67Var.a);
            case 11:
                aa7 aa7Var = (aa7) obj;
                if (motionEvent.getAction() == 1) {
                    aa7Var.d0.a(true);
                }
                return true;
            case 12:
                j38 j38Var = (j38) obj;
                if (motionEvent.getActionMasked() == 0 && (n8Var4 = j38Var.B1) != null && n8Var4.isShowing()) {
                    view.getHitRect(j38Var.D1);
                    if (!j38Var.D1.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        j38Var.B1.d(true);
                    }
                }
                return false;
            case 13:
                ne8 ne8Var = (ne8) obj;
                float x3 = motionEvent.getX();
                float y3 = motionEvent.getY();
                int M = pl.M(14.0f);
                if (motionEvent.getAction() == 0) {
                    float f6 = ne8Var.f;
                    float f7 = M;
                    float f8 = f6 - f7;
                    int i6 = (f8 > x3 ? 1 : (f8 == x3 ? 0 : -1));
                    if (i6 < 0 && f6 + f7 > x3) {
                        float f9 = ne8Var.h;
                        if (f9 - f7 < y3 && f9 + f7 > y3) {
                            ne8Var.n = (byte) 1;
                            ne8Var.requestDisallowInterceptTouchEvent(true);
                            ne8Var.r = x3;
                            ne8Var.s = y3;
                        }
                    }
                    float f10 = ne8Var.d;
                    int i7 = ((f8 + f10) > x3 ? 1 : ((f8 + f10) == x3 ? 0 : -1));
                    if (i7 < 0 && f6 + f7 + f10 > x3) {
                        float f11 = ne8Var.h;
                        if (f11 - f7 < y3 && f11 + f7 > y3) {
                            ne8Var.n = (byte) 2;
                            ne8Var.requestDisallowInterceptTouchEvent(true);
                            ne8Var.r = x3;
                            ne8Var.s = y3;
                        }
                    }
                    if (i6 < 0 && f6 + f7 > x3) {
                        float f12 = ne8Var.h;
                        float f13 = ne8Var.e;
                        if ((f12 - f7) + f13 < y3 && f12 + f7 + f13 > y3) {
                            ne8Var.n = (byte) 3;
                            ne8Var.requestDisallowInterceptTouchEvent(true);
                            ne8Var.r = x3;
                            ne8Var.s = y3;
                        }
                    }
                    if (i7 < 0 && f6 + f7 + f10 > x3) {
                        float f14 = ne8Var.h;
                        float f15 = ne8Var.e;
                        if ((f14 - f7) + f15 < y3 && f14 + f7 + f15 > y3) {
                            ne8Var.n = (byte) 4;
                            ne8Var.requestDisallowInterceptTouchEvent(true);
                            ne8Var.r = x3;
                            ne8Var.s = y3;
                        }
                    }
                    if (f6 < x3 && f6 + f10 > x3) {
                        float f16 = ne8Var.h;
                        if (f16 < y3 && f16 + ne8Var.e > y3) {
                            ne8Var.n = (byte) 5;
                            ne8Var.requestDisallowInterceptTouchEvent(true);
                            ne8Var.r = x3;
                            ne8Var.s = y3;
                        }
                    }
                    ne8Var.n = (byte) 0;
                    ne8Var.r = x3;
                    ne8Var.s = y3;
                } else if (motionEvent.getAction() == 1) {
                    ne8Var.n = (byte) 0;
                } else if (motionEvent.getAction() == 2 && (b = ne8Var.n) != 0) {
                    float f17 = x3 - ne8Var.r;
                    float f18 = y3 - ne8Var.s;
                    if (b == 5) {
                        float f19 = ne8Var.f + f17;
                        ne8Var.f = f19;
                        float f20 = ne8Var.h + f18;
                        ne8Var.h = f20;
                        int i8 = ne8Var.y;
                        float f21 = i8;
                        if (f19 < f21) {
                            ne8Var.f = f21;
                        } else {
                            float f22 = ne8Var.d;
                            float f23 = i8 + ne8Var.w;
                            if (f19 + f22 > f23) {
                                ne8Var.f = f23 - f22;
                            }
                        }
                        int i9 = ne8Var.E;
                        float f24 = i9;
                        if (f20 < f24) {
                            ne8Var.h = f24;
                        } else {
                            float f25 = ne8Var.e;
                            float f26 = i9 + ne8Var.x;
                            if (f20 + f25 > f26) {
                                ne8Var.h = f26 - f25;
                            }
                        }
                    } else if (b == 1) {
                        float f27 = ne8Var.d;
                        if (f27 - f17 < 160.0f) {
                            f17 = f27 - 160.0f;
                        }
                        float f28 = ne8Var.f;
                        float f29 = ne8Var.y;
                        if (f28 + f17 < f29) {
                            f17 = f29 - f28;
                        }
                        if (!ne8Var.H) {
                            float f30 = ne8Var.h;
                            float f31 = ne8Var.E;
                            if (f30 + f17 < f31) {
                                f17 = f31 - f30;
                            }
                            ne8Var.f = f28 + f17;
                            ne8Var.h = f30 + f17;
                            ne8Var.d = f27 - f17;
                            ne8Var.e -= f17;
                        } else {
                            float f32 = ne8Var.e;
                            if (f32 - f18 < 160.0f) {
                                f18 = f32 - 160.0f;
                            }
                            float f33 = ne8Var.h;
                            float f34 = ne8Var.E;
                            if (f33 + f18 < f34) {
                                f18 = f34 - f33;
                            }
                            ne8Var.f = f28 + f17;
                            ne8Var.h = f33 + f18;
                            ne8Var.d = f27 - f17;
                            ne8Var.e = f32 - f18;
                        }
                    } else if (b == 2) {
                        float f35 = ne8Var.d;
                        if (f35 + f17 < 160.0f) {
                            f17 = -(f35 - 160.0f);
                        }
                        float f36 = ne8Var.f;
                        float f37 = ne8Var.y + ne8Var.w;
                        if (f36 + f35 + f17 > f37) {
                            f17 = (f37 - f36) - f35;
                        }
                        if (!ne8Var.H) {
                            float f38 = ne8Var.h;
                            float f39 = ne8Var.E;
                            if (f38 - f17 < f39) {
                                f17 = f38 - f39;
                            }
                            ne8Var.h = f38 - f17;
                            ne8Var.d = f35 + f17;
                            ne8Var.e += f17;
                        } else {
                            float f40 = ne8Var.e;
                            if (f40 - f18 < 160.0f) {
                                f18 = f40 - 160.0f;
                            }
                            float f41 = ne8Var.h;
                            float f42 = ne8Var.E;
                            if (f41 + f18 < f42) {
                                f18 = f42 - f41;
                            }
                            ne8Var.h = f41 + f18;
                            ne8Var.d = f35 + f17;
                            ne8Var.e = f40 - f18;
                        }
                    } else if (b == 3) {
                        float f43 = ne8Var.d;
                        if (f43 - f17 < 160.0f) {
                            f17 = f43 - 160.0f;
                        }
                        float f44 = ne8Var.f;
                        float f45 = ne8Var.y;
                        if (f44 + f17 < f45) {
                            f17 = f45 - f44;
                        }
                        boolean z3 = ne8Var.H;
                        float f46 = ne8Var.h;
                        if (!z3) {
                            float f47 = f46 + f43;
                            int i10 = ne8Var.E;
                            int i11 = ne8Var.x;
                            if (f47 - f17 > i10 + i11) {
                                f17 = (f47 - i10) - i11;
                            }
                            ne8Var.f = f44 + f17;
                            ne8Var.d = f43 - f17;
                            ne8Var.e -= f17;
                        } else {
                            float f48 = ne8Var.e;
                            float f49 = ne8Var.E + ne8Var.x;
                            if (f46 + f48 + f18 > f49) {
                                f18 = (f49 - f46) - f48;
                            }
                            ne8Var.f = f44 + f17;
                            ne8Var.d = f43 - f17;
                            float f50 = f48 + f18;
                            ne8Var.e = f50;
                            if (f50 < 160.0f) {
                                ne8Var.e = 160.0f;
                            }
                        }
                    } else if (b == 4) {
                        float f51 = ne8Var.f;
                        float f52 = ne8Var.d;
                        float f53 = ne8Var.y + ne8Var.w;
                        if (f51 + f52 + f17 > f53) {
                            f17 = (f53 - f51) - f52;
                        }
                        boolean z4 = ne8Var.H;
                        float f54 = ne8Var.h;
                        if (!z4) {
                            float f55 = ne8Var.E + ne8Var.x;
                            if (f54 + f52 + f17 > f55) {
                                f17 = (f55 - f54) - f52;
                            }
                            f3 = f52 + f17;
                            ne8Var.d = f3;
                            f4 = ne8Var.e + f17;
                            ne8Var.e = f4;
                        } else {
                            float f56 = ne8Var.e;
                            float f57 = ne8Var.E + ne8Var.x;
                            if (f54 + f56 + f18 > f57) {
                                f18 = (f57 - f54) - f56;
                            }
                            f3 = f52 + f17;
                            ne8Var.d = f3;
                            f4 = f56 + f18;
                            ne8Var.e = f4;
                        }
                        if (f3 < 160.0f) {
                            ne8Var.d = 160.0f;
                        }
                        if (f4 < 160.0f) {
                            ne8Var.e = 160.0f;
                        }
                    }
                    ne8Var.r = x3;
                    ne8Var.s = y3;
                    ne8Var.invalidate();
                }
                return true;
            case 14:
                xo8 xo8Var = (xo8) obj;
                if (xo8Var.U == null || motionEvent.getAction() != 0) {
                    return false;
                }
                Drawable backgroundDrawable = ((ActionBarPopupWindow$ActionBarPopupWindowLayout) xo8Var.U).getBackgroundDrawable();
                RectF rectF = pl.P;
                rectF.set(backgroundDrawable.getBounds());
                rectF.offset(xo8Var.U.getX(), xo8Var.U.getY());
                if (rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                    return false;
                }
                xo8Var.b(true);
                return true;
            case 15:
                g8a g8aVar = (g8a) obj;
                if (motionEvent.getAction() != 0 || (v7aVar = g8aVar.V1) == null) {
                    return false;
                }
                v7aVar.run();
                return true;
            case 16:
                zbb zbbVar = (zbb) obj;
                if (zbbVar.H1) {
                    return false;
                }
                return oy2.e().i(motionEvent, zbbVar.i1, zbbVar.x1, zbbVar.c2, zbbVar.H0);
            default:
                y0c y0cVar = (y0c) obj;
                if (y0cVar.T == null || motionEvent.getAction() != 0) {
                    return false;
                }
                Drawable backgroundDrawable2 = ((ActionBarPopupWindow$ActionBarPopupWindowLayout) y0cVar.T).getBackgroundDrawable();
                RectF rectF2 = pl.P;
                rectF2.set(backgroundDrawable2.getBounds());
                rectF2.offset(y0cVar.T.getX(), y0cVar.T.getY());
                if (rectF2.contains(motionEvent.getX(), motionEvent.getY())) {
                    return false;
                }
                y0cVar.b(true);
                return true;
        }
    }
}
