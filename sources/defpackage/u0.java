package defpackage;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.PopupWindow;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
public final class u0 implements View.OnLongClickListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public u0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final boolean onLongClick(View view) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                y0 y0Var = (y0) obj;
                q qVar = ((z0) obj2).w;
                if (qVar == null) {
                    return false;
                }
                return ((Boolean) qVar.a(y0Var)).booleanValue();
            case 1:
                y40 y40Var = (y40) obj2;
                float f = MediaController.x().u0;
                x7 x7Var = y40Var.P1;
                x7Var.e(false, f);
                qsd.h(ord.A8, (krd) obj, x7Var);
                y40Var.R0(false);
                t7 t7Var = y40Var.N1;
                t7Var.setDimMenu(0.15f);
                t7Var.U(x7Var, null);
                kq7.h1().edit().putInt("speedhint", -15).apply();
                return true;
            case 2:
                x65 x65Var = (x65) obj2;
                String str = (String) obj;
                x65Var.getClass();
                try {
                    view.performHapticFeedback(0);
                } catch (Throwable unused) {
                }
                n65 n65Var = (n65) x65Var.a.b;
                n65Var.x.e(str);
                if (str.equalsIgnoreCase(n65Var.z)) {
                    n65Var.z = null;
                }
                n65Var.m();
                return true;
            case 3:
                x65 x65Var2 = (x65) obj2;
                u65 u65Var = (u65) obj;
                x65Var2.getClass();
                try {
                    view.performHapticFeedback(0);
                } catch (Throwable unused2) {
                }
                zo4 zo4Var = x65Var2.a;
                long j = u65Var.a;
                n65 n65Var2 = (n65) zo4Var.b;
                ju4 ju4Var = n65Var2.x;
                HashMap b2 = ju4Var.b();
                if (b2.remove(Long.valueOf(j)) != null) {
                    ju4Var.f(b2);
                }
                n65Var2.m();
                return true;
            case 4:
                y66 y66Var = (y66) obj2;
                ((uj3) obj).run();
                if (y66Var.Q) {
                    y66Var.v();
                }
                return true;
            case 5:
                y08 y08Var = (y08) obj2;
                if (an.g(((z08) obj).f)) {
                    x51.b0(y08Var).k(false).j();
                }
                return true;
            case 6:
                fn8 fn8Var = (fn8) obj2;
                ewb ewbVar = (ewb) obj;
                ml8 ml8Var = fn8Var.d3;
                if (ml8Var != null) {
                    an.r(ml8Var);
                    fn8Var.d3 = null;
                }
                pxa.I(true);
                ns5 ns5Var = fn8Var.l0;
                if (ns5Var != null) {
                    ns5Var.f(true);
                }
                vl9 vl9Var = fn8Var.V2;
                if (vl9Var == null) {
                    vl9 vl9Var2 = new vl9(2, fn8Var.g2, new gx0(fn8Var.f0, (byte) 7), fn8Var.getContext(), LaunchActivity.R());
                    fn8Var.V2 = vl9Var2;
                    vl9Var2.setPadding(0, 0, 0, an.M(22.0f));
                    fn8Var.addView(fn8Var.V2, fn8Var.getChildCount() - 1, tzg.d(-2, 74.0f, 53, 0.0f, 0.0f, 12.0f, 64.0f));
                    fn8Var.V2.setVisibility(8);
                    fn8Var.V2.setDelegate(new lm8(fn8Var));
                    fn8Var.V2.m(null, null, true);
                } else {
                    fn8Var.bringChildToFront(vl9Var);
                    fn8Var.V2.k();
                }
                fn8Var.V2.setFragment(LaunchActivity.R());
                ewbVar.s.dispatchTouchEvent(an.S());
                fn8Var.Q0(true);
                return true;
            case 7:
                PhotoViewer photoViewer = (PhotoViewer) obj2;
                ua3 ua3Var = (ua3) obj;
                Drawable[] drawableArr = PhotoViewer.i9;
                vh7 vh7Var = photoViewer.V4;
                if (vh7Var == null) {
                    return false;
                }
                if (an.g(vh7Var.T0)) {
                    new x51(j41.a(photoViewer.I), ua3Var).k(false).j();
                }
                return true;
            case 8:
                final ProfileActivity profileActivity = (ProfileActivity) obj2;
                ImageView imageView = (ImageView) obj;
                RectF rectF = ProfileActivity.o7;
                o8 b3 = xf0.b(profileActivity, imageView, profileActivity.a(), profileActivity.j1, profileActivity.D0);
                if (b3 == null) {
                    return false;
                }
                b3.setOnDismissListener(new PopupWindow.OnDismissListener() {
                    @Override
                    public final void onDismiss() {
                        byte b4 = r2;
                        ProfileActivity profileActivity2 = profileActivity;
                        switch (b4) {
                            case 0:
                                RectF rectF2 = ProfileActivity.o7;
                                profileActivity2.d2(0.0f);
                                return;
                            default:
                                RectF rectF3 = ProfileActivity.o7;
                                profileActivity2.d2(0.0f);
                                return;
                        }
                    }
                });
                profileActivity.A0 = imageView;
                profileActivity.d2(0.3f);
                UndoView undoView = profileActivity.P;
                if (undoView != null) {
                    undoView.d(1, true);
                }
                return true;
            case 9:
                final ProfileActivity profileActivity2 = (ProfileActivity) obj2;
                View view2 = (View) obj;
                RectF rectF2 = ProfileActivity.o7;
                o8 b4 = xf0.b(profileActivity2, view2, profileActivity2.a(), profileActivity2.j1, profileActivity2.D0);
                if (b4 == null) {
                    return false;
                }
                b4.setOnDismissListener(new PopupWindow.OnDismissListener() {
                    @Override
                    public final void onDismiss() {
                        byte b42 = r2;
                        ProfileActivity profileActivity22 = profileActivity2;
                        switch (b42) {
                            case 0:
                                RectF rectF22 = ProfileActivity.o7;
                                profileActivity22.d2(0.0f);
                                return;
                            default:
                                RectF rectF3 = ProfileActivity.o7;
                                profileActivity22.d2(0.0f);
                                return;
                        }
                    }
                });
                profileActivity2.A0 = view2;
                profileActivity2.d2(0.3f);
                UndoView undoView2 = profileActivity2.P;
                if (undoView2 != null) {
                    undoView2.d(1, true);
                }
                return true;
            default:
                okb okbVar = (okb) obj2;
                nh6 nh6Var = (nh6) obj;
                pkb pkbVar = okbVar.d;
                ht4 ht4Var = okbVar.a;
                if (!ht4Var.c) {
                    return false;
                }
                pkbVar.f();
                ArrayList arrayList = pkbVar.n;
                gi0 gi0Var = pkbVar.c;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ((okb) arrayList.get(i)).a.setChecked(false);
                    ((okb) arrayList.get(i)).b.n = false;
                    if (pkbVar.r.c > 0 && i < gi0Var.d.size()) {
                        ((nh6) gi0Var.d.get(i)).n = false;
                    }
                }
                ht4Var.setChecked(true);
                nh6Var.n = true;
                pkbVar.b.z();
                if (pkbVar.r.c > 0) {
                    ((nh6) gi0Var.d.get(okbVar.c)).n = true;
                    gi0Var.z();
                }
                return true;
        }
    }
}
