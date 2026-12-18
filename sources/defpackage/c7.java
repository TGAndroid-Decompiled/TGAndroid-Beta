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
        r56 r56Var;
        o8 o8Var3;
        o8 o8Var4;
        byte b;
        float f;
        float f2;
        yha yhaVar;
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
                o oVar = (o) obj;
                if (motionEvent.getActionMasked() == 0 && (o8Var2 = oVar.L) != null && o8Var2.isShowing()) {
                    view.getHitRect(oVar.H0);
                    if (!oVar.H0.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        oVar.L.d(true);
                    }
                }
                return false;
            case 2:
                w62 w62Var = (w62) obj;
                if (motionEvent.getActionMasked() == 1 && !view.hasFocus()) {
                    w62Var.q0();
                }
                return false;
            case 3:
                n03 n03Var = (n03) obj;
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 6 || motionEvent.getAction() == 3) {
                    if (n03Var.n) {
                        n03Var.c();
                    } else {
                        n03Var.b();
                    }
                }
                return true;
            case 4:
                o8 o8Var5 = (o8) ((i9) obj).b;
                if (motionEvent.getActionMasked() == 1 && o8Var5 != null && o8Var5.isShowing()) {
                    Rect rect = cm.Q;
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
                y56 y56Var = (y56) ((WeakReference) obj).get();
                if (y56Var != null && (r56Var = y56Var.m) != null && r56Var.isShowing()) {
                    if (view.getParent() != null) {
                        view.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    int actionMasked = motionEvent.getActionMasked();
                    if (actionMasked == 2) {
                        y56Var.e0((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
                    } else if (actionMasked == 1) {
                        y56Var.e0((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
                        View view2 = y56Var.I0;
                        if (view2 != null) {
                            y56Var.I0 = null;
                            view2.setPressed(false);
                            view2.performClick();
                        }
                        view.setOnTouchListener(null);
                        y56Var.H0 = null;
                    } else if (actionMasked == 3) {
                        View view3 = y56Var.I0;
                        if (view3 != null) {
                            view3.setPressed(false);
                            y56Var.I0 = null;
                        }
                        view.setOnTouchListener(null);
                        y56Var.H0 = null;
                    }
                    return true;
                }
                view.setOnTouchListener(null);
                return false;
            case 7:
                ra6 ra6Var = (ra6) obj;
                if (motionEvent.getActionMasked() == 0 && (o8Var3 = ra6Var.v1) != null && o8Var3.isShowing()) {
                    view.getHitRect(ra6Var.x1);
                    if (!ra6Var.x1.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        ra6Var.v1.d(true);
                    }
                }
                return false;
            case 8:
                LaunchActivity launchActivity = (LaunchActivity) obj;
                String str = LaunchActivity.G1;
                if (launchActivity.s0.getFragmentStack().isEmpty() || motionEvent.getAction() != 1) {
                    return false;
                }
                float x2 = motionEvent.getX();
                float y2 = motionEvent.getY();
                int[] iArr2 = new int[2];
                launchActivity.t0.getView().getLocationOnScreen(iArr2);
                int i3 = iArr2[0];
                int i4 = iArr2[1];
                if (launchActivity.t0.h()) {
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
                            actionBarLayout2.b0(actionBarLayout2.getFragmentStack().get(0), false);
                        } else {
                            actionBarLayout2.j(true, false);
                        }
                    }
                }
                return true;
            case 9:
                zd7 zd7Var = (zd7) obj;
                zd7Var.getClass();
                return n03.e().i(motionEvent, zd7Var.getListView(), zd7Var.x, null, zd7Var.a);
            case 10:
                ph7 ph7Var = (ph7) obj;
                if (motionEvent.getAction() == 1) {
                    ph7Var.g0.a(true);
                }
                return true;
            case 11:
                ic8 ic8Var = (ic8) obj;
                if (motionEvent.getActionMasked() == 0 && (o8Var4 = ic8Var.l1) != null && o8Var4.isShowing()) {
                    view.getHitRect(ic8Var.n1);
                    if (!ic8Var.n1.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        ic8Var.l1.d(true);
                    }
                }
                return false;
            case 12:
                on8 on8Var = (on8) obj;
                float x3 = motionEvent.getX();
                float y3 = motionEvent.getY();
                int M = cm.M(14.0f);
                if (motionEvent.getAction() == 0) {
                    float f3 = on8Var.f;
                    float f4 = M;
                    float f5 = f3 - f4;
                    int i5 = (f5 > x3 ? 1 : (f5 == x3 ? 0 : -1));
                    if (i5 < 0 && f3 + f4 > x3) {
                        float f6 = on8Var.h;
                        if (f6 - f4 < y3 && f6 + f4 > y3) {
                            on8Var.n = (byte) 1;
                            on8Var.requestDisallowInterceptTouchEvent(true);
                            on8Var.r = x3;
                            on8Var.s = y3;
                        }
                    }
                    float f7 = on8Var.d;
                    int i6 = ((f5 + f7) > x3 ? 1 : ((f5 + f7) == x3 ? 0 : -1));
                    if (i6 < 0 && f3 + f4 + f7 > x3) {
                        float f8 = on8Var.h;
                        if (f8 - f4 < y3 && f8 + f4 > y3) {
                            on8Var.n = (byte) 2;
                            on8Var.requestDisallowInterceptTouchEvent(true);
                            on8Var.r = x3;
                            on8Var.s = y3;
                        }
                    }
                    if (i5 < 0 && f3 + f4 > x3) {
                        float f9 = on8Var.h;
                        float f10 = on8Var.e;
                        if ((f9 - f4) + f10 < y3 && f9 + f4 + f10 > y3) {
                            on8Var.n = (byte) 3;
                            on8Var.requestDisallowInterceptTouchEvent(true);
                            on8Var.r = x3;
                            on8Var.s = y3;
                        }
                    }
                    if (i6 < 0 && f3 + f4 + f7 > x3) {
                        float f11 = on8Var.h;
                        float f12 = on8Var.e;
                        if ((f11 - f4) + f12 < y3 && f11 + f4 + f12 > y3) {
                            on8Var.n = (byte) 4;
                            on8Var.requestDisallowInterceptTouchEvent(true);
                            on8Var.r = x3;
                            on8Var.s = y3;
                        }
                    }
                    if (f3 < x3 && f3 + f7 > x3) {
                        float f13 = on8Var.h;
                        if (f13 < y3 && f13 + on8Var.e > y3) {
                            on8Var.n = (byte) 5;
                            on8Var.requestDisallowInterceptTouchEvent(true);
                            on8Var.r = x3;
                            on8Var.s = y3;
                        }
                    }
                    on8Var.n = (byte) 0;
                    on8Var.r = x3;
                    on8Var.s = y3;
                } else if (motionEvent.getAction() == 1) {
                    on8Var.n = (byte) 0;
                } else if (motionEvent.getAction() == 2 && (b = on8Var.n) != 0) {
                    float f14 = x3 - on8Var.r;
                    float f15 = y3 - on8Var.s;
                    if (b == 5) {
                        float f16 = on8Var.f + f14;
                        on8Var.f = f16;
                        float f17 = on8Var.h + f15;
                        on8Var.h = f17;
                        int i7 = on8Var.y;
                        float f18 = i7;
                        if (f16 < f18) {
                            on8Var.f = f18;
                        } else {
                            float f19 = on8Var.d;
                            float f20 = i7 + on8Var.w;
                            if (f16 + f19 > f20) {
                                on8Var.f = f20 - f19;
                            }
                        }
                        int i8 = on8Var.H;
                        float f21 = i8;
                        if (f17 < f21) {
                            on8Var.h = f21;
                        } else {
                            float f22 = on8Var.e;
                            float f23 = i8 + on8Var.x;
                            if (f17 + f22 > f23) {
                                on8Var.h = f23 - f22;
                            }
                        }
                    } else if (b == 1) {
                        float f24 = on8Var.d;
                        if (f24 - f14 < 160.0f) {
                            f14 = f24 - 160.0f;
                        }
                        float f25 = on8Var.f;
                        float f26 = on8Var.y;
                        if (f25 + f14 < f26) {
                            f14 = f26 - f25;
                        }
                        if (!on8Var.K) {
                            float f27 = on8Var.h;
                            float f28 = on8Var.H;
                            if (f27 + f14 < f28) {
                                f14 = f28 - f27;
                            }
                            on8Var.f = f25 + f14;
                            on8Var.h = f27 + f14;
                            on8Var.d = f24 - f14;
                            on8Var.e -= f14;
                        } else {
                            float f29 = on8Var.e;
                            if (f29 - f15 < 160.0f) {
                                f15 = f29 - 160.0f;
                            }
                            float f30 = on8Var.h;
                            float f31 = on8Var.H;
                            if (f30 + f15 < f31) {
                                f15 = f31 - f30;
                            }
                            on8Var.f = f25 + f14;
                            on8Var.h = f30 + f15;
                            on8Var.d = f24 - f14;
                            on8Var.e = f29 - f15;
                        }
                    } else if (b == 2) {
                        float f32 = on8Var.d;
                        if (f32 + f14 < 160.0f) {
                            f14 = -(f32 - 160.0f);
                        }
                        float f33 = on8Var.f;
                        float f34 = on8Var.y + on8Var.w;
                        if (f33 + f32 + f14 > f34) {
                            f14 = (f34 - f33) - f32;
                        }
                        if (!on8Var.K) {
                            float f35 = on8Var.h;
                            float f36 = on8Var.H;
                            if (f35 - f14 < f36) {
                                f14 = f35 - f36;
                            }
                            on8Var.h = f35 - f14;
                            on8Var.d = f32 + f14;
                            on8Var.e += f14;
                        } else {
                            float f37 = on8Var.e;
                            if (f37 - f15 < 160.0f) {
                                f15 = f37 - 160.0f;
                            }
                            float f38 = on8Var.h;
                            float f39 = on8Var.H;
                            if (f38 + f15 < f39) {
                                f15 = f39 - f38;
                            }
                            on8Var.h = f38 + f15;
                            on8Var.d = f32 + f14;
                            on8Var.e = f37 - f15;
                        }
                    } else if (b == 3) {
                        float f40 = on8Var.d;
                        if (f40 - f14 < 160.0f) {
                            f14 = f40 - 160.0f;
                        }
                        float f41 = on8Var.f;
                        float f42 = on8Var.y;
                        if (f41 + f14 < f42) {
                            f14 = f42 - f41;
                        }
                        boolean z = on8Var.K;
                        float f43 = on8Var.h;
                        if (!z) {
                            float f44 = f43 + f40;
                            int i9 = on8Var.H;
                            int i10 = on8Var.x;
                            if (f44 - f14 > i9 + i10) {
                                f14 = (f44 - i9) - i10;
                            }
                            on8Var.f = f41 + f14;
                            on8Var.d = f40 - f14;
                            on8Var.e -= f14;
                        } else {
                            float f45 = on8Var.e;
                            float f46 = on8Var.H + on8Var.x;
                            if (f43 + f45 + f15 > f46) {
                                f15 = (f46 - f43) - f45;
                            }
                            on8Var.f = f41 + f14;
                            on8Var.d = f40 - f14;
                            float f47 = f45 + f15;
                            on8Var.e = f47;
                            if (f47 < 160.0f) {
                                on8Var.e = 160.0f;
                            }
                        }
                    } else if (b == 4) {
                        float f48 = on8Var.f;
                        float f49 = on8Var.d;
                        float f50 = on8Var.y + on8Var.w;
                        if (f48 + f49 + f14 > f50) {
                            f14 = (f50 - f48) - f49;
                        }
                        boolean z2 = on8Var.K;
                        float f51 = on8Var.h;
                        if (!z2) {
                            float f52 = on8Var.H + on8Var.x;
                            if (f51 + f49 + f14 > f52) {
                                f14 = (f52 - f51) - f49;
                            }
                            f = f49 + f14;
                            on8Var.d = f;
                            f2 = on8Var.e + f14;
                            on8Var.e = f2;
                        } else {
                            float f53 = on8Var.e;
                            float f54 = on8Var.H + on8Var.x;
                            if (f51 + f53 + f15 > f54) {
                                f15 = (f54 - f51) - f53;
                            }
                            f = f49 + f14;
                            on8Var.d = f;
                            f2 = f53 + f15;
                            on8Var.e = f2;
                        }
                        if (f < 160.0f) {
                            on8Var.d = 160.0f;
                        }
                        if (f2 < 160.0f) {
                            on8Var.e = 160.0f;
                        }
                    }
                    on8Var.r = x3;
                    on8Var.s = y3;
                    on8Var.invalidate();
                }
                return true;
            case 13:
                xx8 xx8Var = (xx8) obj;
                if (xx8Var.X == null || motionEvent.getAction() != 0) {
                    return false;
                }
                Drawable backgroundDrawable = ((ActionBarPopupWindow$ActionBarPopupWindowLayout) xx8Var.X).getBackgroundDrawable();
                RectF rectF = cm.P;
                rectF.set(backgroundDrawable.getBounds());
                rectF.offset(xx8Var.X.getX(), xx8Var.X.getY());
                if (rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                    return false;
                }
                xx8Var.b(true);
                return true;
            case 14:
                iia iiaVar = (iia) obj;
                if (motionEvent.getAction() != 0 || (yhaVar = iiaVar.Y1) == null) {
                    return false;
                }
                yhaVar.run();
                return true;
            case 15:
                lmb lmbVar = (lmb) obj;
                if (lmbVar.K1) {
                    return false;
                }
                return n03.e().i(motionEvent, lmbVar.l1, lmbVar.A1, lmbVar.f2, lmbVar.K0);
            default:
                ecc eccVar = (ecc) obj;
                if (eccVar.W == null || motionEvent.getAction() != 0) {
                    return false;
                }
                Drawable backgroundDrawable2 = ((ActionBarPopupWindow$ActionBarPopupWindowLayout) eccVar.W).getBackgroundDrawable();
                RectF rectF2 = cm.P;
                rectF2.set(backgroundDrawable2.getBounds());
                rectF2.offset(eccVar.W.getX(), eccVar.W.getY());
                if (rectF2.contains(motionEvent.getX(), motionEvent.getY())) {
                    return false;
                }
                eccVar.b(true);
                return true;
        }
    }
}
