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
                n9c.h(l8c.A8, (h8c) obj, x7Var);
                a50Var.R0(false);
                t7 t7Var = a50Var.N1;
                t7Var.setDimMenu(0.15f);
                t7Var.U(x7Var, null);
                pq7.g1().edit().putInt("speedhint", -15).apply();
                return true;
            case 2:
                d75 d75Var = (d75) obj2;
                String str = (String) obj;
                d75Var.getClass();
                try {
                    view.performHapticFeedback(0);
                } catch (Throwable unused) {
                }
                t65 t65Var = (t65) d75Var.a.b;
                t65Var.x.R0(str);
                if (str.equalsIgnoreCase(t65Var.z)) {
                    t65Var.z = null;
                }
                t65Var.m();
                return true;
            case 3:
                d75 d75Var2 = (d75) obj2;
                a75 a75Var = (a75) obj;
                d75Var2.getClass();
                try {
                    view.performHapticFeedback(0);
                } catch (Throwable unused2) {
                }
                up4 up4Var = d75Var2.a;
                long j = a75Var.a;
                t65 t65Var2 = (t65) up4Var.b;
                lo4 lo4Var = t65Var2.x;
                HashMap G0 = lo4Var.G0();
                if (G0.remove(Long.valueOf(j)) != null) {
                    lo4Var.S0(G0);
                }
                t65Var2.m();
                return true;
            case 4:
                g76 g76Var = (g76) obj2;
                ((dk3) obj).run();
                if (g76Var.Q) {
                    g76Var.v();
                }
                return true;
            case 5:
                c18 c18Var = (c18) obj2;
                if (cn.g(((d18) obj).f)) {
                    d61.b0(c18Var).k(false).j();
                }
                return true;
            case 6:
                jn8 jn8Var = (jn8) obj2;
                lwb lwbVar = (lwb) obj;
                rl8 rl8Var = jn8Var.d3;
                if (rl8Var != null) {
                    cn.r(rl8Var);
                    jn8Var.d3 = null;
                }
                yxa.I(true);
                ws5 ws5Var = jn8Var.l0;
                if (ws5Var != null) {
                    ws5Var.f(true);
                }
                bm9 bm9Var = jn8Var.V2;
                if (bm9Var == null) {
                    bm9 bm9Var2 = new bm9(2, jn8Var.g2, new lx0(jn8Var.f0, (byte) 7), jn8Var.getContext(), LaunchActivity.R());
                    jn8Var.V2 = bm9Var2;
                    bm9Var2.setPadding(0, 0, 0, cn.M(22.0f));
                    jn8Var.addView(jn8Var.V2, jn8Var.getChildCount() - 1, mgf.d(-2, 74.0f, 53, 0.0f, 0.0f, 12.0f, 64.0f));
                    jn8Var.V2.setVisibility(8);
                    jn8Var.V2.setDelegate(new pm8(jn8Var));
                    jn8Var.V2.m(null, null, true);
                } else {
                    jn8Var.bringChildToFront(bm9Var);
                    jn8Var.V2.k();
                }
                jn8Var.V2.setFragment(LaunchActivity.R());
                lwbVar.s.dispatchTouchEvent(cn.S());
                jn8Var.Q0(true);
                return true;
            case 7:
                PhotoViewer photoViewer = (PhotoViewer) obj2;
                cb3 cb3Var = (cb3) obj;
                Drawable[] drawableArr = PhotoViewer.i9;
                fi7 fi7Var = photoViewer.V4;
                if (fi7Var == null) {
                    return false;
                }
                if (cn.g(fi7Var.T0)) {
                    new d61(p41.a(photoViewer.I), cb3Var).k(false).j();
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
                vkb vkbVar = (vkb) obj2;
                uh6 uh6Var = (uh6) obj;
                wkb wkbVar = vkbVar.d;
                ot4 ot4Var = vkbVar.a;
                if (!ot4Var.c) {
                    return false;
                }
                wkbVar.f();
                ArrayList arrayList = wkbVar.n;
                ji0 ji0Var = wkbVar.c;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ((vkb) arrayList.get(i)).a.setChecked(false);
                    ((vkb) arrayList.get(i)).b.n = false;
                    if (wkbVar.r.c > 0 && i < ji0Var.d.size()) {
                        ((uh6) ji0Var.d.get(i)).n = false;
                    }
                }
                ot4Var.setChecked(true);
                uh6Var.n = true;
                wkbVar.b.z();
                if (wkbVar.r.c > 0) {
                    ((uh6) ji0Var.d.get(vkbVar.c)).n = true;
                    ji0Var.z();
                }
                return true;
        }
    }
}
