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
public final class b7 implements View.OnTouchListener {
    public final byte a;
    public final Object b;

    public b7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        m8 m8Var;
        m8 m8Var2;
        a16 a16Var;
        m8 m8Var3;
        m8 m8Var4;
        byte b;
        float f;
        float f2;
        gba gbaVar;
        byte b2 = this.a;
        Object obj = this.b;
        switch (b2) {
            case 0:
                r7 r7Var = (r7) obj;
                if (motionEvent.getActionMasked() == 0 && (m8Var = r7Var.d) != null && m8Var.isShowing()) {
                    view.getHitRect(r7Var.M);
                    if (!r7Var.M.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        r7Var.d.d(true);
                    }
                }
                return false;
            case 1:
                l lVar = (l) obj;
                if (motionEvent.getActionMasked() == 0 && (m8Var2 = lVar.L) != null && m8Var2.isShowing()) {
                    view.getHitRect(lVar.H0);
                    if (!lVar.H0.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        lVar.L.d(true);
                    }
                }
                return false;
            case 2:
                n52 n52Var = (n52) obj;
                if (motionEvent.getActionMasked() == 1 && !view.hasFocus()) {
                    n52Var.r0();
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
                m8 m8Var5 = (m8) ((g9) obj).b;
                if (motionEvent.getActionMasked() == 1 && m8Var5 != null && m8Var5.isShowing()) {
                    Rect rect = nm.Q;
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
                h16 h16Var = (h16) ((WeakReference) obj).get();
                if (h16Var != null && (a16Var = h16Var.m) != null && a16Var.isShowing()) {
                    if (view.getParent() != null) {
                        view.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    int actionMasked = motionEvent.getActionMasked();
                    if (actionMasked == 2) {
                        h16Var.e0((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
                    } else if (actionMasked == 1) {
                        h16Var.e0((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
                        View view2 = h16Var.L0;
                        if (view2 != null) {
                            h16Var.L0 = null;
                            view2.setPressed(false);
                            view2.performClick();
                        }
                        view.setOnTouchListener(null);
                        h16Var.K0 = null;
                    } else if (actionMasked == 3) {
                        View view3 = h16Var.L0;
                        if (view3 != null) {
                            view3.setPressed(false);
                            h16Var.L0 = null;
                        }
                        view.setOnTouchListener(null);
                        h16Var.K0 = null;
                    }
                    return true;
                }
                view.setOnTouchListener(null);
                return false;
            case 7:
                u56 u56Var = (u56) obj;
                if (motionEvent.getActionMasked() == 0 && (m8Var3 = u56Var.w1) != null && m8Var3.isShowing()) {
                    view.getHitRect(u56Var.y1);
                    if (!u56Var.y1.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        u56Var.w1.d(true);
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
                l97 l97Var = (l97) obj;
                l97Var.getClass();
                return oy2.e().i(motionEvent, l97Var.getListView(), l97Var.x, null, l97Var.a);
            case 10:
                wc7 wc7Var = (wc7) obj;
                if (motionEvent.getAction() == 1) {
                    wc7Var.g0.a(true);
                }
                return true;
            case 11:
                q78 q78Var = (q78) obj;
                if (motionEvent.getActionMasked() == 0 && (m8Var4 = q78Var.n1) != null && m8Var4.isShowing()) {
                    view.getHitRect(q78Var.p1);
                    if (!q78Var.p1.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        q78Var.n1.d(true);
                    }
                }
                return false;
            case 12:
                gi8 gi8Var = (gi8) obj;
                float x3 = motionEvent.getX();
                float y3 = motionEvent.getY();
                int M = nm.M(14.0f);
                if (motionEvent.getAction() == 0) {
                    float f3 = gi8Var.f;
                    float f4 = M;
                    float f5 = f3 - f4;
                    int i5 = (f5 > x3 ? 1 : (f5 == x3 ? 0 : -1));
                    if (i5 < 0 && f3 + f4 > x3) {
                        float f6 = gi8Var.h;
                        if (f6 - f4 < y3 && f6 + f4 > y3) {
                            gi8Var.n = (byte) 1;
                            gi8Var.requestDisallowInterceptTouchEvent(true);
                            gi8Var.r = x3;
                            gi8Var.s = y3;
                        }
                    }
                    float f7 = gi8Var.d;
                    int i6 = ((f5 + f7) > x3 ? 1 : ((f5 + f7) == x3 ? 0 : -1));
                    if (i6 < 0 && f3 + f4 + f7 > x3) {
                        float f8 = gi8Var.h;
                        if (f8 - f4 < y3 && f8 + f4 > y3) {
                            gi8Var.n = (byte) 2;
                            gi8Var.requestDisallowInterceptTouchEvent(true);
                            gi8Var.r = x3;
                            gi8Var.s = y3;
                        }
                    }
                    if (i5 < 0 && f3 + f4 > x3) {
                        float f9 = gi8Var.h;
                        float f10 = gi8Var.e;
                        if ((f9 - f4) + f10 < y3 && f9 + f4 + f10 > y3) {
                            gi8Var.n = (byte) 3;
                            gi8Var.requestDisallowInterceptTouchEvent(true);
                            gi8Var.r = x3;
                            gi8Var.s = y3;
                        }
                    }
                    if (i6 < 0 && f3 + f4 + f7 > x3) {
                        float f11 = gi8Var.h;
                        float f12 = gi8Var.e;
                        if ((f11 - f4) + f12 < y3 && f11 + f4 + f12 > y3) {
                            gi8Var.n = (byte) 4;
                            gi8Var.requestDisallowInterceptTouchEvent(true);
                            gi8Var.r = x3;
                            gi8Var.s = y3;
                        }
                    }
                    if (f3 < x3 && f3 + f7 > x3) {
                        float f13 = gi8Var.h;
                        if (f13 < y3 && f13 + gi8Var.e > y3) {
                            gi8Var.n = (byte) 5;
                            gi8Var.requestDisallowInterceptTouchEvent(true);
                            gi8Var.r = x3;
                            gi8Var.s = y3;
                        }
                    }
                    gi8Var.n = (byte) 0;
                    gi8Var.r = x3;
                    gi8Var.s = y3;
                } else if (motionEvent.getAction() == 1) {
                    gi8Var.n = (byte) 0;
                } else if (motionEvent.getAction() == 2 && (b = gi8Var.n) != 0) {
                    float f14 = x3 - gi8Var.r;
                    float f15 = y3 - gi8Var.s;
                    if (b == 5) {
                        float f16 = gi8Var.f + f14;
                        gi8Var.f = f16;
                        float f17 = gi8Var.h + f15;
                        gi8Var.h = f17;
                        int i7 = gi8Var.y;
                        float f18 = i7;
                        if (f16 < f18) {
                            gi8Var.f = f18;
                        } else {
                            float f19 = gi8Var.d;
                            float f20 = i7 + gi8Var.w;
                            if (f16 + f19 > f20) {
                                gi8Var.f = f20 - f19;
                            }
                        }
                        int i8 = gi8Var.H;
                        float f21 = i8;
                        if (f17 < f21) {
                            gi8Var.h = f21;
                        } else {
                            float f22 = gi8Var.e;
                            float f23 = i8 + gi8Var.x;
                            if (f17 + f22 > f23) {
                                gi8Var.h = f23 - f22;
                            }
                        }
                    } else if (b == 1) {
                        float f24 = gi8Var.d;
                        if (f24 - f14 < 160.0f) {
                            f14 = f24 - 160.0f;
                        }
                        float f25 = gi8Var.f;
                        float f26 = gi8Var.y;
                        if (f25 + f14 < f26) {
                            f14 = f26 - f25;
                        }
                        if (!gi8Var.K) {
                            float f27 = gi8Var.h;
                            float f28 = gi8Var.H;
                            if (f27 + f14 < f28) {
                                f14 = f28 - f27;
                            }
                            gi8Var.f = f25 + f14;
                            gi8Var.h = f27 + f14;
                            gi8Var.d = f24 - f14;
                            gi8Var.e -= f14;
                        } else {
                            float f29 = gi8Var.e;
                            if (f29 - f15 < 160.0f) {
                                f15 = f29 - 160.0f;
                            }
                            float f30 = gi8Var.h;
                            float f31 = gi8Var.H;
                            if (f30 + f15 < f31) {
                                f15 = f31 - f30;
                            }
                            gi8Var.f = f25 + f14;
                            gi8Var.h = f30 + f15;
                            gi8Var.d = f24 - f14;
                            gi8Var.e = f29 - f15;
                        }
                    } else if (b == 2) {
                        float f32 = gi8Var.d;
                        if (f32 + f14 < 160.0f) {
                            f14 = -(f32 - 160.0f);
                        }
                        float f33 = gi8Var.f;
                        float f34 = gi8Var.y + gi8Var.w;
                        if (f33 + f32 + f14 > f34) {
                            f14 = (f34 - f33) - f32;
                        }
                        if (!gi8Var.K) {
                            float f35 = gi8Var.h;
                            float f36 = gi8Var.H;
                            if (f35 - f14 < f36) {
                                f14 = f35 - f36;
                            }
                            gi8Var.h = f35 - f14;
                            gi8Var.d = f32 + f14;
                            gi8Var.e += f14;
                        } else {
                            float f37 = gi8Var.e;
                            if (f37 - f15 < 160.0f) {
                                f15 = f37 - 160.0f;
                            }
                            float f38 = gi8Var.h;
                            float f39 = gi8Var.H;
                            if (f38 + f15 < f39) {
                                f15 = f39 - f38;
                            }
                            gi8Var.h = f38 + f15;
                            gi8Var.d = f32 + f14;
                            gi8Var.e = f37 - f15;
                        }
                    } else if (b == 3) {
                        float f40 = gi8Var.d;
                        if (f40 - f14 < 160.0f) {
                            f14 = f40 - 160.0f;
                        }
                        float f41 = gi8Var.f;
                        float f42 = gi8Var.y;
                        if (f41 + f14 < f42) {
                            f14 = f42 - f41;
                        }
                        boolean z = gi8Var.K;
                        float f43 = gi8Var.h;
                        if (!z) {
                            float f44 = f43 + f40;
                            int i9 = gi8Var.H;
                            int i10 = gi8Var.x;
                            if (f44 - f14 > i9 + i10) {
                                f14 = (f44 - i9) - i10;
                            }
                            gi8Var.f = f41 + f14;
                            gi8Var.d = f40 - f14;
                            gi8Var.e -= f14;
                        } else {
                            float f45 = gi8Var.e;
                            float f46 = gi8Var.H + gi8Var.x;
                            if (f43 + f45 + f15 > f46) {
                                f15 = (f46 - f43) - f45;
                            }
                            gi8Var.f = f41 + f14;
                            gi8Var.d = f40 - f14;
                            float f47 = f45 + f15;
                            gi8Var.e = f47;
                            if (f47 < 160.0f) {
                                gi8Var.e = 160.0f;
                            }
                        }
                    } else if (b == 4) {
                        float f48 = gi8Var.f;
                        float f49 = gi8Var.d;
                        float f50 = gi8Var.y + gi8Var.w;
                        if (f48 + f49 + f14 > f50) {
                            f14 = (f50 - f48) - f49;
                        }
                        boolean z2 = gi8Var.K;
                        float f51 = gi8Var.h;
                        if (!z2) {
                            float f52 = gi8Var.H + gi8Var.x;
                            if (f51 + f49 + f14 > f52) {
                                f14 = (f52 - f51) - f49;
                            }
                            f = f49 + f14;
                            gi8Var.d = f;
                            f2 = gi8Var.e + f14;
                            gi8Var.e = f2;
                        } else {
                            float f53 = gi8Var.e;
                            float f54 = gi8Var.H + gi8Var.x;
                            if (f51 + f53 + f15 > f54) {
                                f15 = (f54 - f51) - f53;
                            }
                            f = f49 + f14;
                            gi8Var.d = f;
                            f2 = f53 + f15;
                            gi8Var.e = f2;
                        }
                        if (f < 160.0f) {
                            gi8Var.d = 160.0f;
                        }
                        if (f2 < 160.0f) {
                            gi8Var.e = 160.0f;
                        }
                    }
                    gi8Var.r = x3;
                    gi8Var.s = y3;
                    gi8Var.invalidate();
                }
                return true;
            case 13:
                ns8 ns8Var = (ns8) obj;
                if (ns8Var.X == null || motionEvent.getAction() != 0) {
                    return false;
                }
                Drawable backgroundDrawable = ((ActionBarPopupWindow$ActionBarPopupWindowLayout) ns8Var.X).getBackgroundDrawable();
                RectF rectF = nm.P;
                rectF.set(backgroundDrawable.getBounds());
                rectF.offset(ns8Var.X.getX(), ns8Var.X.getY());
                if (rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                    return false;
                }
                ns8Var.b(true);
                return true;
            case 14:
                qba qbaVar = (qba) obj;
                if (motionEvent.getAction() != 0 || (gbaVar = qbaVar.Y1) == null) {
                    return false;
                }
                gbaVar.run();
                return true;
            case 15:
                meb mebVar = (meb) obj;
                if (mebVar.K1) {
                    return false;
                }
                return oy2.e().i(motionEvent, mebVar.l1, mebVar.A1, mebVar.f2, mebVar.K0);
            default:
                pre preVar = (pre) obj;
                if (preVar.W == null || motionEvent.getAction() != 0) {
                    return false;
                }
                Drawable backgroundDrawable2 = ((ActionBarPopupWindow$ActionBarPopupWindowLayout) preVar.W).getBackgroundDrawable();
                RectF rectF2 = nm.P;
                rectF2.set(backgroundDrawable2.getBounds());
                rectF2.offset(preVar.W.getX(), preVar.W.getY());
                if (rectF2.contains(motionEvent.getX(), motionEvent.getY())) {
                    return false;
                }
                preVar.b(true);
                return true;
        }
    }
}
