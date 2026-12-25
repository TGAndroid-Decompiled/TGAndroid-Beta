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
                a50 a50Var = (a50) obj2;
                float f = MediaController.x().u0;
                x7 x7Var = a50Var.P1;
                x7Var.e(false, f);
                f8c.h(d7c.A8, (z6c) obj, x7Var);
                a50Var.R0(false);
                t7 t7Var = a50Var.N1;
                t7Var.setDimMenu(0.15f);
                t7Var.U(x7Var, null);
                cq7.h1().edit().putInt("speedhint", -15).apply();
                return true;
            case 2:
                a75 a75Var = (a75) obj2;
                String str = (String) obj;
                a75Var.getClass();
                try {
                    view.performHapticFeedback(0);
                } catch (Throwable unused) {
                }
                q65 q65Var = (q65) a75Var.a.b;
                q65Var.x.R0(str);
                if (str.equalsIgnoreCase(q65Var.z)) {
                    q65Var.z = null;
                }
                q65Var.m();
                return true;
            case 3:
                a75 a75Var2 = (a75) obj2;
                x65 x65Var = (x65) obj;
                a75Var2.getClass();
                try {
                    view.performHapticFeedback(0);
                } catch (Throwable unused2) {
                }
                sp4 sp4Var = a75Var2.a;
                long j = x65Var.a;
                q65 q65Var2 = (q65) sp4Var.b;
                jo4 jo4Var = q65Var2.x;
                HashMap G0 = jo4Var.G0();
                if (G0.remove(Long.valueOf(j)) != null) {
                    jo4Var.S0(G0);
                }
                q65Var2.m();
                return true;
            case 4:
                d76 d76Var = (d76) obj2;
                ((bk3) obj).run();
                if (d76Var.Q) {
                    d76Var.v();
                }
                return true;
            case 5:
                o08 o08Var = (o08) obj2;
                if (cn.g(((p08) obj).f)) {
                    b61.b0(o08Var).k(false).j();
                }
                return true;
            case 6:
                jm8 jm8Var = (jm8) obj2;
                nvb nvbVar = (nvb) obj;
                qk8 qk8Var = jm8Var.d3;
                if (qk8Var != null) {
                    cn.r(qk8Var);
                    jm8Var.d3 = null;
                }
                xwa.I(true);
                ss5 ss5Var = jm8Var.l0;
                if (ss5Var != null) {
                    ss5Var.f(true);
                }
                bl9 bl9Var = jm8Var.V2;
                if (bl9Var == null) {
                    bl9 bl9Var2 = new bl9(2, jm8Var.g2, new kx0(jm8Var.f0, (byte) 7), jm8Var.getContext(), LaunchActivity.R());
                    jm8Var.V2 = bl9Var2;
                    bl9Var2.setPadding(0, 0, 0, cn.M(22.0f));
                    jm8Var.addView(jm8Var.V2, jm8Var.getChildCount() - 1, eff.d(-2, 74.0f, 53, 0.0f, 0.0f, 12.0f, 64.0f));
                    jm8Var.V2.setVisibility(8);
                    jm8Var.V2.setDelegate(new pl8(jm8Var));
                    jm8Var.V2.m(null, null, true);
                } else {
                    jm8Var.bringChildToFront(bl9Var);
                    jm8Var.V2.k();
                }
                jm8Var.V2.setFragment(LaunchActivity.R());
                nvbVar.s.dispatchTouchEvent(cn.S());
                jm8Var.Q0(true);
                return true;
            case 7:
                PhotoViewer photoViewer = (PhotoViewer) obj2;
                ab3 ab3Var = (ab3) obj;
                Drawable[] drawableArr = PhotoViewer.i9;
                qh7 qh7Var = photoViewer.V4;
                if (qh7Var == null) {
                    return false;
                }
                if (cn.g(qh7Var.T0)) {
                    new b61(n41.a(photoViewer.I), ab3Var).k(false).j();
                }
                return true;
            case 8:
                final ProfileActivity profileActivity = (ProfileActivity) obj2;
                ImageView imageView = (ImageView) obj;
                RectF rectF = ProfileActivity.o7;
                o8 b2 = zf0.b(profileActivity, imageView, profileActivity.a(), profileActivity.j1, profileActivity.D0);
                if (b2 == null) {
                    return false;
                }
                b2.setOnDismissListener(new PopupWindow.OnDismissListener() {
                    @Override
                    public final void onDismiss() {
                        byte b3 = r2;
                        ProfileActivity profileActivity2 = profileActivity;
                        switch (b3) {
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
                o8 b3 = zf0.b(profileActivity2, view2, profileActivity2.a(), profileActivity2.j1, profileActivity2.D0);
                if (b3 == null) {
                    return false;
                }
                b3.setOnDismissListener(new PopupWindow.OnDismissListener() {
                    @Override
                    public final void onDismiss() {
                        byte b32 = r2;
                        ProfileActivity profileActivity22 = profileActivity2;
                        switch (b32) {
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
                wjb wjbVar = (wjb) obj2;
                sh6 sh6Var = (sh6) obj;
                xjb xjbVar = wjbVar.d;
                mt4 mt4Var = wjbVar.a;
                if (!mt4Var.c) {
                    return false;
                }
                xjbVar.f();
                ArrayList arrayList = xjbVar.n;
                ji0 ji0Var = xjbVar.c;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ((wjb) arrayList.get(i)).a.setChecked(false);
                    ((wjb) arrayList.get(i)).b.n = false;
                    if (xjbVar.r.c > 0 && i < ji0Var.d.size()) {
                        ((sh6) ji0Var.d.get(i)).n = false;
                    }
                }
                mt4Var.setChecked(true);
                sh6Var.n = true;
                xjbVar.b.z();
                if (xjbVar.r.c > 0) {
                    ((sh6) ji0Var.d.get(wjbVar.c)).n = true;
                    ji0Var.z();
                }
                return true;
        }
    }
}
