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
                p30 p30Var = (p30) obj2;
                float f = MediaController.y().r0;
                x7 x7Var = p30Var.M1;
                x7Var.e(false, f);
                r1c.h(p0c.A8, (k0c) obj, x7Var);
                p30Var.R0(false);
                t7 t7Var = p30Var.K1;
                t7Var.setDimMenu(0.15f);
                t7Var.U(x7Var, null);
                pk7.f1().edit().putInt("speedhint", -15).apply();
                return true;
            case 2:
                c25 c25Var = (c25) obj2;
                String str = (String) obj;
                c25Var.getClass();
                try {
                    view.performHapticFeedback(0);
                } catch (Throwable unused) {
                }
                s15 s15Var = (s15) c25Var.a.b;
                s15Var.x.E(str);
                if (str.equalsIgnoreCase(s15Var.z)) {
                    s15Var.z = null;
                }
                s15Var.m();
                return true;
            case 3:
                c25 c25Var2 = (c25) obj2;
                z15 z15Var = (z15) obj;
                c25Var2.getClass();
                try {
                    view.performHapticFeedback(0);
                } catch (Throwable unused2) {
                }
                en4 en4Var = c25Var2.a;
                long j = z15Var.a;
                s15 s15Var2 = (s15) en4Var.b;
                pr4 pr4Var = s15Var2.x;
                HashMap s = pr4Var.s();
                if (s.remove(Long.valueOf(j)) != null) {
                    pr4Var.F(s);
                }
                s15Var2.m();
                return true;
            case 4:
                g16 g16Var = (g16) obj2;
                ((qy2) obj).run();
                if (g16Var.Q) {
                    g16Var.v();
                }
                return true;
            case 5:
                su7 su7Var = (su7) obj2;
                if (bm.g(((tu7) obj).f)) {
                    j41.b0(su7Var).k(false).j();
                }
                return true;
            case 6:
                vg8 vg8Var = (vg8) obj2;
                qob qobVar = (qob) obj;
                cf8 cf8Var = vg8Var.a3;
                if (cf8Var != null) {
                    bm.r(cf8Var);
                    vg8Var.a3 = null;
                }
                hqa.I(true);
                in5 in5Var = vg8Var.i0;
                if (in5Var != null) {
                    in5Var.f(true);
                }
                hf9 hf9Var = vg8Var.S2;
                if (hf9Var == null) {
                    hf9 hf9Var2 = new hf9(2, vg8Var.d2, new uv0(vg8Var.c0, (byte) 7), vg8Var.getContext(), LaunchActivity.R());
                    vg8Var.S2 = hf9Var2;
                    hf9Var2.setPadding(0, 0, 0, bm.M(22.0f));
                    vg8Var.addView(vg8Var.S2, vg8Var.getChildCount() - 1, n6f.d(-2, 74.0f, 53, 0.0f, 0.0f, 12.0f, 64.0f));
                    vg8Var.S2.setVisibility(8);
                    vg8Var.S2.setDelegate(new bg8(vg8Var));
                    vg8Var.S2.m(null, null, true);
                } else {
                    vg8Var.bringChildToFront(hf9Var);
                    vg8Var.S2.k();
                }
                vg8Var.S2.setFragment(LaunchActivity.R());
                qobVar.s.dispatchTouchEvent(bm.S());
                vg8Var.Q0(true);
                return true;
            case 7:
                PhotoViewer photoViewer = (PhotoViewer) obj2;
                n83 n83Var = (n83) obj;
                Drawable[] drawableArr = PhotoViewer.f9;
                fc7 fc7Var = photoViewer.S4;
                if (fc7Var == null) {
                    return false;
                }
                if (bm.g(fc7Var.T0)) {
                    new j41(u21.a(photoViewer.F), n83Var).k(false).j();
                }
                return true;
            case 8:
                final ProfileActivity profileActivity = (ProfileActivity) obj2;
                ImageView imageView = (ImageView) obj;
                RectF rectF = ProfileActivity.g7;
                o8 b2 = oe0.b(profileActivity, imageView, profileActivity.a(), profileActivity.g1, profileActivity.A0);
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
                                RectF rectF2 = ProfileActivity.g7;
                                profileActivity2.V1(0.0f);
                                return;
                            default:
                                RectF rectF3 = ProfileActivity.g7;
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
                RectF rectF2 = ProfileActivity.g7;
                o8 b3 = oe0.b(profileActivity2, view2, profileActivity2.a(), profileActivity2.g1, profileActivity2.A0);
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
                                RectF rectF22 = ProfileActivity.g7;
                                profileActivity22.V1(0.0f);
                                return;
                            default:
                                RectF rectF3 = ProfileActivity.g7;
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
                ycb ycbVar = (ycb) obj2;
                tb6 tb6Var = (tb6) obj;
                zcb zcbVar = ycbVar.d;
                oo4 oo4Var = ycbVar.a;
                if (!oo4Var.c) {
                    return false;
                }
                zcbVar.f();
                ArrayList arrayList = zcbVar.n;
                xg0 xg0Var = zcbVar.c;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ((ycb) arrayList.get(i)).a.setChecked(false);
                    ((ycb) arrayList.get(i)).b.n = false;
                    if (zcbVar.r.c > 0 && i < xg0Var.d.size()) {
                        ((tb6) xg0Var.d.get(i)).n = false;
                    }
                }
                oo4Var.setChecked(true);
                tb6Var.n = true;
                zcbVar.b.z();
                if (zcbVar.r.c > 0) {
                    ((tb6) xg0Var.d.get(ycbVar.c)).n = true;
                    xg0Var.z();
                }
                return true;
        }
    }
}
