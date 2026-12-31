package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ExternalActionActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.l;
public final class d7 implements View.OnTouchListener {
    public final byte a;
    public final Object b;

    public d7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        o8 o8Var;
        o8 o8Var2;
        px5 px5Var;
        o8 o8Var3;
        o8 o8Var4;
        byte b;
        float f;
        float f2;
        g5a g5aVar;
        byte b2 = this.a;
        Object obj = this.b;
        switch (b2) {
            case 0:
                t7 t7Var = (t7) obj;
                if (motionEvent.getActionMasked() == 0 && (o8Var = t7Var.d) != null && o8Var.isShowing()) {
                    view.getHitRect(t7Var.M);
                    if (!t7Var.M.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        t7Var.d.d(true);
                    }
                }
                return false;
            case 1:
                l lVar = (l) obj;
                if (motionEvent.getActionMasked() == 0 && (o8Var2 = lVar.L) != null && o8Var2.isShowing()) {
                    view.getHitRect(lVar.H0);
                    if (!lVar.H0.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        lVar.L.d(true);
                    }
                }
                return false;
            case 2:
                j42 j42Var = (j42) obj;
                if (motionEvent.getActionMasked() == 1 && !view.hasFocus()) {
                    j42Var.q0();
                }
                return false;
            case 3:
                zw2 zw2Var = (zw2) obj;
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 6 || motionEvent.getAction() == 3) {
                    if (zw2Var.n) {
                        zw2Var.c();
                    } else {
                        zw2Var.b();
                    }
                }
                return true;
            case 4:
                o8 o8Var5 = (o8) ((i9) obj).b;
                if (motionEvent.getActionMasked() == 1 && o8Var5 != null && o8Var5.isShowing()) {
                    Rect rect = pm.Q;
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
                if (externalActionActivity.d.i()) {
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
                            actionBarLayout.k(true, false);
                        }
                    }
                }
                return true;
            case 6:
                wx5 wx5Var = (wx5) ((WeakReference) obj).get();
                if (wx5Var != null && (px5Var = wx5Var.m) != null && px5Var.isShowing()) {
                    if (view.getParent() != null) {
                        view.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    int actionMasked = motionEvent.getActionMasked();
                    if (actionMasked == 2) {
                        wx5Var.e0((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
                    } else if (actionMasked == 1) {
                        wx5Var.e0((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
                        View view2 = wx5Var.L0;
                        if (view2 != null) {
                            wx5Var.L0 = null;
                            view2.setPressed(false);
                            view2.performClick();
                        }
                        view.setOnTouchListener(null);
                        wx5Var.K0 = null;
                    } else if (actionMasked == 3) {
                        View view3 = wx5Var.L0;
                        if (view3 != null) {
                            view3.setPressed(false);
                            wx5Var.L0 = null;
                        }
                        view.setOnTouchListener(null);
                        wx5Var.K0 = null;
                    }
                    return true;
                }
                view.setOnTouchListener(null);
                return false;
            case 7:
                j26 j26Var = (j26) obj;
                if (motionEvent.getActionMasked() == 0 && (o8Var3 = j26Var.w1) != null && o8Var3.isShowing()) {
                    view.getHitRect(j26Var.y1);
                    if (!j26Var.y1.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        j26Var.w1.d(true);
                    }
                }
                return false;
            case 8:
                LaunchActivity launchActivity = (LaunchActivity) obj;
                String str = LaunchActivity.I1;
                if (launchActivity.s0.getFragmentStack().isEmpty() || motionEvent.getAction() != 1) {
                    return false;
                }
                float x2 = motionEvent.getX();
                float y2 = motionEvent.getY();
                int[] iArr2 = new int[2];
                launchActivity.t0.getView().getLocationOnScreen(iArr2);
                int i3 = iArr2[0];
                int i4 = iArr2[1];
                if (launchActivity.t0.i()) {
                    return false;
                }
                if (x2 > i3 && x2 < launchActivity.t0.getView().getWidth() + i3 && y2 > i4 && y2 < launchActivity.t0.getView().getHeight() + i4) {
                    return false;
                }
                if (!launchActivity.t0.getFragmentStack().isEmpty()) {
                    while (true) {
                        int size2 = launchActivity.t0.getFragmentStack().size() - 1;
                        ActionBarLayout actionBarLayout2 = launchActivity.t0;
                        if (size2 > 0) {
                            actionBarLayout2.c0(actionBarLayout2.getFragmentStack().get(0), false);
                        } else {
                            actionBarLayout2.k(true, false);
                        }
                    }
                }
                return true;
            case 9:
                l57 l57Var = (l57) obj;
                l57Var.getClass();
                return zw2.e().i(motionEvent, l57Var.getListView(), l57Var.x, null, l57Var.a);
            case 10:
                s87 s87Var = (s87) obj;
                if (motionEvent.getAction() == 1) {
                    s87Var.g0.a(true);
                }
                return true;
            case 11:
                g38 g38Var = (g38) obj;
                if (motionEvent.getActionMasked() == 0 && (o8Var4 = g38Var.n1) != null && o8Var4.isShowing()) {
                    view.getHitRect(g38Var.p1);
                    if (!g38Var.p1.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        g38Var.n1.d(true);
                    }
                }
                return false;
            case 12:
                kd8 kd8Var = (kd8) obj;
                float x3 = motionEvent.getX();
                float y3 = motionEvent.getY();
                int M = pm.M(14.0f);
                if (motionEvent.getAction() == 0) {
                    float f3 = kd8Var.f;
                    float f4 = M;
                    float f5 = f3 - f4;
                    int i5 = (f5 > x3 ? 1 : (f5 == x3 ? 0 : -1));
                    if (i5 < 0 && f3 + f4 > x3) {
                        float f6 = kd8Var.h;
                        if (f6 - f4 < y3 && f6 + f4 > y3) {
                            kd8Var.n = (byte) 1;
                            kd8Var.requestDisallowInterceptTouchEvent(true);
                            kd8Var.r = x3;
                            kd8Var.s = y3;
                        }
                    }
                    float f7 = kd8Var.d;
                    int i6 = ((f5 + f7) > x3 ? 1 : ((f5 + f7) == x3 ? 0 : -1));
                    if (i6 < 0 && f3 + f4 + f7 > x3) {
                        float f8 = kd8Var.h;
                        if (f8 - f4 < y3 && f8 + f4 > y3) {
                            kd8Var.n = (byte) 2;
                            kd8Var.requestDisallowInterceptTouchEvent(true);
                            kd8Var.r = x3;
                            kd8Var.s = y3;
                        }
                    }
                    if (i5 < 0 && f3 + f4 > x3) {
                        float f9 = kd8Var.h;
                        float f10 = kd8Var.e;
                        if ((f9 - f4) + f10 < y3 && f9 + f4 + f10 > y3) {
                            kd8Var.n = (byte) 3;
                            kd8Var.requestDisallowInterceptTouchEvent(true);
                            kd8Var.r = x3;
                            kd8Var.s = y3;
                        }
                    }
                    if (i6 < 0 && f3 + f4 + f7 > x3) {
                        float f11 = kd8Var.h;
                        float f12 = kd8Var.e;
                        if ((f11 - f4) + f12 < y3 && f11 + f4 + f12 > y3) {
                            kd8Var.n = (byte) 4;
                            kd8Var.requestDisallowInterceptTouchEvent(true);
                            kd8Var.r = x3;
                            kd8Var.s = y3;
                        }
                    }
                    if (f3 < x3 && f3 + f7 > x3) {
                        float f13 = kd8Var.h;
                        if (f13 < y3 && f13 + kd8Var.e > y3) {
                            kd8Var.n = (byte) 5;
                            kd8Var.requestDisallowInterceptTouchEvent(true);
                            kd8Var.r = x3;
                            kd8Var.s = y3;
                        }
                    }
                    kd8Var.n = (byte) 0;
                    kd8Var.r = x3;
                    kd8Var.s = y3;
                } else if (motionEvent.getAction() == 1) {
                    kd8Var.n = (byte) 0;
                } else if (motionEvent.getAction() == 2 && (b = kd8Var.n) != 0) {
                    float f14 = x3 - kd8Var.r;
                    float f15 = y3 - kd8Var.s;
                    if (b == 5) {
                        float f16 = kd8Var.f + f14;
                        kd8Var.f = f16;
                        float f17 = kd8Var.h + f15;
                        kd8Var.h = f17;
                        int i7 = kd8Var.y;
                        float f18 = i7;
                        if (f16 < f18) {
                            kd8Var.f = f18;
                        } else {
                            float f19 = kd8Var.d;
                            float f20 = i7 + kd8Var.w;
                            if (f16 + f19 > f20) {
                                kd8Var.f = f20 - f19;
                            }
                        }
                        int i8 = kd8Var.H;
                        float f21 = i8;
                        if (f17 < f21) {
                            kd8Var.h = f21;
                        } else {
                            float f22 = kd8Var.e;
                            float f23 = i8 + kd8Var.x;
                            if (f17 + f22 > f23) {
                                kd8Var.h = f23 - f22;
                            }
                        }
                    } else if (b == 1) {
                        float f24 = kd8Var.d;
                        if (f24 - f14 < 160.0f) {
                            f14 = f24 - 160.0f;
                        }
                        float f25 = kd8Var.f;
                        float f26 = kd8Var.y;
                        if (f25 + f14 < f26) {
                            f14 = f26 - f25;
                        }
                        if (!kd8Var.K) {
                            float f27 = kd8Var.h;
                            float f28 = kd8Var.H;
                            if (f27 + f14 < f28) {
                                f14 = f28 - f27;
                            }
                            kd8Var.f = f25 + f14;
                            kd8Var.h = f27 + f14;
                            kd8Var.d = f24 - f14;
                            kd8Var.e -= f14;
                        } else {
                            float f29 = kd8Var.e;
                            if (f29 - f15 < 160.0f) {
                                f15 = f29 - 160.0f;
                            }
                            float f30 = kd8Var.h;
                            float f31 = kd8Var.H;
                            if (f30 + f15 < f31) {
                                f15 = f31 - f30;
                            }
                            kd8Var.f = f25 + f14;
                            kd8Var.h = f30 + f15;
                            kd8Var.d = f24 - f14;
                            kd8Var.e = f29 - f15;
                        }
                    } else if (b == 2) {
                        float f32 = kd8Var.d;
                        if (f32 + f14 < 160.0f) {
                            f14 = -(f32 - 160.0f);
                        }
                        float f33 = kd8Var.f;
                        float f34 = kd8Var.y + kd8Var.w;
                        if (f33 + f32 + f14 > f34) {
                            f14 = (f34 - f33) - f32;
                        }
                        if (!kd8Var.K) {
                            float f35 = kd8Var.h;
                            float f36 = kd8Var.H;
                            if (f35 - f14 < f36) {
                                f14 = f35 - f36;
                            }
                            kd8Var.h = f35 - f14;
                            kd8Var.d = f32 + f14;
                            kd8Var.e += f14;
                        } else {
                            float f37 = kd8Var.e;
                            if (f37 - f15 < 160.0f) {
                                f15 = f37 - 160.0f;
                            }
                            float f38 = kd8Var.h;
                            float f39 = kd8Var.H;
                            if (f38 + f15 < f39) {
                                f15 = f39 - f38;
                            }
                            kd8Var.h = f38 + f15;
                            kd8Var.d = f32 + f14;
                            kd8Var.e = f37 - f15;
                        }
                    } else if (b == 3) {
                        float f40 = kd8Var.d;
                        if (f40 - f14 < 160.0f) {
                            f14 = f40 - 160.0f;
                        }
                        float f41 = kd8Var.f;
                        float f42 = kd8Var.y;
                        if (f41 + f14 < f42) {
                            f14 = f42 - f41;
                        }
                        boolean z = kd8Var.K;
                        float f43 = kd8Var.h;
                        if (!z) {
                            float f44 = f43 + f40;
                            int i9 = kd8Var.H;
                            int i10 = kd8Var.x;
                            if (f44 - f14 > i9 + i10) {
                                f14 = (f44 - i9) - i10;
                            }
                            kd8Var.f = f41 + f14;
                            kd8Var.d = f40 - f14;
                            kd8Var.e -= f14;
                        } else {
                            float f45 = kd8Var.e;
                            float f46 = kd8Var.H + kd8Var.x;
                            if (f43 + f45 + f15 > f46) {
                                f15 = (f46 - f43) - f45;
                            }
                            kd8Var.f = f41 + f14;
                            kd8Var.d = f40 - f14;
                            float f47 = f45 + f15;
                            kd8Var.e = f47;
                            if (f47 < 160.0f) {
                                kd8Var.e = 160.0f;
                            }
                        }
                    } else if (b == 4) {
                        float f48 = kd8Var.f;
                        float f49 = kd8Var.d;
                        float f50 = kd8Var.y + kd8Var.w;
                        if (f48 + f49 + f14 > f50) {
                            f14 = (f50 - f48) - f49;
                        }
                        boolean z2 = kd8Var.K;
                        float f51 = kd8Var.h;
                        if (!z2) {
                            float f52 = kd8Var.H + kd8Var.x;
                            if (f51 + f49 + f14 > f52) {
                                f14 = (f52 - f51) - f49;
                            }
                            f = f49 + f14;
                            kd8Var.d = f;
                            f2 = kd8Var.e + f14;
                            kd8Var.e = f2;
                        } else {
                            float f53 = kd8Var.e;
                            float f54 = kd8Var.H + kd8Var.x;
                            if (f51 + f53 + f15 > f54) {
                                f15 = (f54 - f51) - f53;
                            }
                            f = f49 + f14;
                            kd8Var.d = f;
                            f2 = f53 + f15;
                            kd8Var.e = f2;
                        }
                        if (f < 160.0f) {
                            kd8Var.d = 160.0f;
                        }
                        if (f2 < 160.0f) {
                            kd8Var.e = 160.0f;
                        }
                    }
                    kd8Var.r = x3;
                    kd8Var.s = y3;
                    kd8Var.invalidate();
                }
                return true;
            case 13:
                sn8 sn8Var = (sn8) obj;
                if (sn8Var.X == null || motionEvent.getAction() != 0) {
                    return false;
                }
                Drawable backgroundDrawable = ((ActionBarPopupWindow$ActionBarPopupWindowLayout) sn8Var.X).getBackgroundDrawable();
                RectF rectF = pm.P;
                rectF.set(backgroundDrawable.getBounds());
                rectF.offset(sn8Var.X.getX(), sn8Var.X.getY());
                if (rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                    return false;
                }
                sn8Var.b(true);
                return true;
            case 14:
                q5a q5aVar = (q5a) obj;
                if (motionEvent.getAction() != 0 || (g5aVar = q5aVar.Y1) == null) {
                    return false;
                }
                g5aVar.run();
                return true;
            case 15:
                l7b l7bVar = (l7b) obj;
                if (l7bVar.K1) {
                    return false;
                }
                return zw2.e().i(motionEvent, l7bVar.l1, l7bVar.A1, l7bVar.f2, l7bVar.K0);
            default:
                l0f l0fVar = (l0f) obj;
                if (l0fVar.W == null || motionEvent.getAction() != 0) {
                    return false;
                }
                Drawable backgroundDrawable2 = ((ActionBarPopupWindow$ActionBarPopupWindowLayout) l0fVar.W).getBackgroundDrawable();
                RectF rectF2 = pm.P;
                rectF2.set(backgroundDrawable2.getBounds());
                rectF2.offset(l0fVar.W.getX(), l0fVar.W.getY());
                if (rectF2.contains(motionEvent.getX(), motionEvent.getY())) {
                    return false;
                }
                l0fVar.b(true);
                return true;
        }
    }
}
