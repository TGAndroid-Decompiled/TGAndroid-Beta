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
                z30 z30Var = (z30) obj2;
                float f = MediaController.x().u0;
                x7 x7Var = z30Var.P1;
                x7Var.e(false, f);
                m7c.h(j6c.A8, (f6c) obj, x7Var);
                z30Var.Q0(false);
                t7 t7Var = z30Var.N1;
                t7Var.setDimMenu(0.15f);
                t7Var.U(x7Var, null);
                ep7.f1().edit().putInt("speedhint", -15).apply();
                return true;
            case 2:
                w55 w55Var = (w55) obj2;
                String str = (String) obj;
                w55Var.getClass();
                try {
                    view.performHapticFeedback(0);
                } catch (Throwable unused) {
                }
                m55 m55Var = (m55) w55Var.a.b;
                m55Var.x.U0(str);
                if (str.equalsIgnoreCase(m55Var.z)) {
                    m55Var.z = null;
                }
                m55Var.m();
                return true;
            case 3:
                w55 w55Var2 = (w55) obj2;
                t55 t55Var = (t55) obj;
                w55Var2.getClass();
                try {
                    view.performHapticFeedback(0);
                } catch (Throwable unused2) {
                }
                br4 br4Var = w55Var2.a;
                long j = t55Var.a;
                m55 m55Var2 = (m55) br4Var.b;
                hn4 hn4Var = m55Var2.x;
                HashMap I0 = hn4Var.I0();
                if (I0.remove(Long.valueOf(j)) != null) {
                    hn4Var.W0(I0);
                }
                m55Var2.m();
                return true;
            case 4:
                y56 y56Var = (y56) obj2;
                ((gj3) obj).run();
                if (y56Var.Q) {
                    y56Var.v();
                }
                return true;
            case 5:
                pz7 pz7Var = (pz7) obj2;
                if (cm.g(((qz7) obj).f)) {
                    d51.b0(pz7Var).k(false).j();
                }
                return true;
            case 6:
                xl8 xl8Var = (xl8) obj2;
                kub kubVar = (kub) obj;
                dk8 dk8Var = xl8Var.d3;
                if (dk8Var != null) {
                    cm.r(dk8Var);
                    xl8Var.d3 = null;
                }
                hwa.G(true);
                pr5 pr5Var = xl8Var.l0;
                if (pr5Var != null) {
                    pr5Var.f(true);
                }
                hk9 hk9Var = xl8Var.V2;
                if (hk9Var == null) {
                    hk9 hk9Var2 = new hk9(2, xl8Var.g2, new mw0(xl8Var.f0, (byte) 7), xl8Var.getContext(), LaunchActivity.Q());
                    xl8Var.V2 = hk9Var2;
                    hk9Var2.setPadding(0, 0, 0, cm.M(22.0f));
                    xl8Var.addView(xl8Var.V2, xl8Var.getChildCount() - 1, zdf.d(-2, 74.0f, 53, 0.0f, 0.0f, 12.0f, 64.0f));
                    xl8Var.V2.setVisibility(8);
                    xl8Var.V2.setDelegate(new dl8(xl8Var));
                    xl8Var.V2.m(null, null, true);
                } else {
                    xl8Var.bringChildToFront(hk9Var);
                    xl8Var.V2.k();
                }
                xl8Var.V2.setFragment(LaunchActivity.Q());
                kubVar.s.dispatchTouchEvent(cm.S());
                xl8Var.Q0(true);
                return true;
            case 7:
                PhotoViewer photoViewer = (PhotoViewer) obj2;
                y93 y93Var = (y93) obj;
                Drawable[] drawableArr = PhotoViewer.i9;
                ug7 ug7Var = photoViewer.V4;
                if (ug7Var == null) {
                    return false;
                }
                if (cm.g(ug7Var.T0)) {
                    new d51(p31.a(photoViewer.I), y93Var).k(false).j();
                }
                return true;
            case 8:
                final ProfileActivity profileActivity = (ProfileActivity) obj2;
                ImageView imageView = (ImageView) obj;
                RectF rectF = ProfileActivity.v7;
                o8 b2 = ze0.b(profileActivity, imageView, profileActivity.a(), profileActivity.j1, profileActivity.D0);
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
                                RectF rectF2 = ProfileActivity.v7;
                                profileActivity2.d2(0.0f);
                                return;
                            default:
                                RectF rectF3 = ProfileActivity.v7;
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
                RectF rectF2 = ProfileActivity.v7;
                o8 b3 = ze0.b(profileActivity2, view2, profileActivity2.a(), profileActivity2.j1, profileActivity2.D0);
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
                                RectF rectF22 = ProfileActivity.v7;
                                profileActivity22.d2(0.0f);
                                return;
                            default:
                                RectF rectF3 = ProfileActivity.v7;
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
                xib xibVar = (xib) obj2;
                lg6 lg6Var = (lg6) obj;
                yib yibVar = xibVar.d;
                is4 is4Var = xibVar.a;
                if (!is4Var.c) {
                    return false;
                }
                yibVar.f();
                ArrayList arrayList = yibVar.n;
                ih0 ih0Var = yibVar.c;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ((xib) arrayList.get(i)).a.setChecked(false);
                    ((xib) arrayList.get(i)).b.n = false;
                    if (yibVar.r.c > 0 && i < ih0Var.d.size()) {
                        ((lg6) ih0Var.d.get(i)).n = false;
                    }
                }
                is4Var.setChecked(true);
                lg6Var.n = true;
                yibVar.b.z();
                if (yibVar.r.c > 0) {
                    ((lg6) ih0Var.d.get(xibVar.c)).n = true;
                    ih0Var.z();
                }
                return true;
        }
    }
}
