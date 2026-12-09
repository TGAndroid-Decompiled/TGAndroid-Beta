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
public final class v0 implements View.OnLongClickListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public v0(Object obj, Object obj2, byte b) {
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
                z0 z0Var = (z0) obj;
                r rVar = ((a1) obj2).w;
                if (rVar == null) {
                    return false;
                }
                return ((Boolean) rVar.a(z0Var)).booleanValue();
            case 1:
                q30 q30Var = (q30) obj2;
                float f = MediaController.z().r0;
                x7 x7Var = q30Var.M1;
                x7Var.e(false, f);
                lxb.h(nwb.G8, (iwb) obj, x7Var);
                q30Var.Q0(false);
                t7 t7Var = q30Var.K1;
                t7Var.setDimMenu(0.15f);
                t7Var.U(x7Var, null);
                xi7.f1().edit().putInt("speedhint", -15).apply();
                return true;
            case 2:
                b15 b15Var = (b15) obj2;
                String str = (String) obj;
                b15Var.getClass();
                try {
                    view.performHapticFeedback(0);
                } catch (Throwable unused) {
                }
                q05 q05Var = (q05) b15Var.a.b;
                q05Var.x.e(str);
                q05Var.m();
                return true;
            case 3:
                b15 b15Var2 = (b15) obj2;
                x05 x05Var = (x05) obj;
                b15Var2.getClass();
                try {
                    view.performHapticFeedback(0);
                } catch (Throwable unused2) {
                }
                tm4 tm4Var = b15Var2.a;
                long j = x05Var.a;
                q05 q05Var2 = (q05) tm4Var.b;
                a15 a15Var = q05Var2.x;
                HashMap b2 = a15Var.b();
                if (b2.remove(Long.valueOf(j)) != null) {
                    a15Var.f(b2);
                }
                q05Var2.m();
                return true;
            case 4:
                wz5 wz5Var = (wz5) obj2;
                ((gg3) obj).run();
                if (wz5Var.Q) {
                    wz5Var.v();
                }
                return true;
            case 5:
                zs7 zs7Var = (zs7) obj2;
                if (bm.g(((at7) obj).f)) {
                    m41.b0(zs7Var).k(false).j();
                }
                return true;
            case 6:
                ie8 ie8Var = (ie8) obj2;
                zkb zkbVar = (zkb) obj;
                pc8 pc8Var = ie8Var.Z2;
                if (pc8Var != null) {
                    bm.r(pc8Var);
                    ie8Var.Z2 = null;
                }
                bna.G(true);
                yl5 yl5Var = ie8Var.h0;
                if (yl5Var != null) {
                    yl5Var.f(true);
                }
                nc9 nc9Var = ie8Var.R2;
                if (nc9Var == null) {
                    nc9 nc9Var2 = new nc9(2, ie8Var.c2, new yv0(ie8Var.b0, (byte) 7), ie8Var.getContext(), LaunchActivity.Q());
                    ie8Var.R2 = nc9Var2;
                    nc9Var2.setPadding(0, 0, 0, bm.M(22.0f));
                    ie8Var.addView(ie8Var.R2, ie8Var.getChildCount() - 1, k1f.d(-2, 74.0f, 53, 0.0f, 0.0f, 12.0f, 64.0f));
                    ie8Var.R2.setVisibility(8);
                    ie8Var.R2.setDelegate(new nd8(ie8Var));
                    ie8Var.R2.m(null, null, true);
                } else {
                    ie8Var.bringChildToFront(nc9Var);
                    ie8Var.R2.k();
                }
                ie8Var.R2.setFragment(LaunchActivity.Q());
                zkbVar.s.dispatchTouchEvent(bm.S());
                ie8Var.Q0(true);
                return true;
            case 7:
                PhotoViewer photoViewer = (PhotoViewer) obj2;
                g83 g83Var = (g83) obj;
                Drawable[] drawableArr = PhotoViewer.f9;
                pa7 pa7Var = photoViewer.S4;
                if (pa7Var == null) {
                    return false;
                }
                if (bm.g(pa7Var.T0)) {
                    new m41(x21.a(photoViewer.F), g83Var).k(false).j();
                }
                return true;
            case 8:
                final ProfileActivity profileActivity = (ProfileActivity) obj2;
                ImageView imageView = (ImageView) obj;
                RectF rectF = ProfileActivity.s7;
                o8 b3 = ne0.b(profileActivity, imageView, profileActivity.a(), profileActivity.g1, profileActivity.A0);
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
                                RectF rectF2 = ProfileActivity.s7;
                                profileActivity2.V1(0.0f);
                                return;
                            default:
                                RectF rectF3 = ProfileActivity.s7;
                                profileActivity2.V1(0.0f);
                                return;
                        }
                    }
                });
                profileActivity.x0 = imageView;
                profileActivity.V1(0.3f);
                UndoView undoView = profileActivity.M;
                if (undoView != null) {
                    undoView.d(1, true);
                }
                return true;
            case 9:
                final ProfileActivity profileActivity2 = (ProfileActivity) obj2;
                View view2 = (View) obj;
                RectF rectF2 = ProfileActivity.s7;
                o8 b4 = ne0.b(profileActivity2, view2, profileActivity2.a(), profileActivity2.g1, profileActivity2.A0);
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
                                RectF rectF22 = ProfileActivity.s7;
                                profileActivity22.V1(0.0f);
                                return;
                            default:
                                RectF rectF3 = ProfileActivity.s7;
                                profileActivity22.V1(0.0f);
                                return;
                        }
                    }
                });
                profileActivity2.x0 = view2;
                profileActivity2.V1(0.3f);
                UndoView undoView2 = profileActivity2.M;
                if (undoView2 != null) {
                    undoView2.d(1, true);
                }
                return true;
            default:
                q9b q9bVar = (q9b) obj2;
                ia6 ia6Var = (ia6) obj;
                r9b r9bVar = q9bVar.d;
                ao4 ao4Var = q9bVar.a;
                if (!ao4Var.c) {
                    return false;
                }
                r9bVar.f();
                ArrayList arrayList = r9bVar.n;
                xg0 xg0Var = r9bVar.c;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ((q9b) arrayList.get(i)).a.setChecked(false);
                    ((q9b) arrayList.get(i)).b.n = false;
                    if (r9bVar.r.c > 0 && i < xg0Var.d.size()) {
                        ((ia6) xg0Var.d.get(i)).n = false;
                    }
                }
                ao4Var.setChecked(true);
                ia6Var.n = true;
                r9bVar.b.z();
                if (r9bVar.r.c > 0) {
                    ((ia6) xg0Var.d.get(q9bVar.c)).n = true;
                    xg0Var.z();
                }
                return true;
        }
    }
}
