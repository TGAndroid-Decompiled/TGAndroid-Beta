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
                xyb.h(vxb.A8, (rxb) obj, x7Var);
                p30Var.Q0(false);
                t7 t7Var = p30Var.K1;
                t7Var.setDimMenu(0.15f);
                t7Var.U(x7Var, null);
                ij7.f1().edit().putInt("speedhint", -15).apply();
                return true;
            case 2:
                q15 q15Var = (q15) obj2;
                String str = (String) obj;
                q15Var.getClass();
                try {
                    view.performHapticFeedback(0);
                } catch (Throwable unused) {
                }
                g15 g15Var = (g15) q15Var.a.b;
                g15Var.x.y(str);
                if (str.equalsIgnoreCase(g15Var.z)) {
                    g15Var.z = null;
                }
                g15Var.m();
                return true;
            case 3:
                q15 q15Var2 = (q15) obj2;
                n15 n15Var = (n15) obj;
                q15Var2.getClass();
                try {
                    view.performHapticFeedback(0);
                } catch (Throwable unused2) {
                }
                pd3 pd3Var = q15Var2.a;
                long j = n15Var.a;
                g15 g15Var2 = (g15) pd3Var.b;
                ul4 ul4Var = g15Var2.x;
                HashMap r = ul4Var.r();
                if (r.remove(Long.valueOf(j)) != null) {
                    ul4Var.C(r);
                }
                g15Var2.m();
                return true;
            case 4:
                q06 q06Var = (q06) obj2;
                ((ty2) obj).run();
                if (q06Var.Q) {
                    q06Var.v();
                }
                return true;
            case 5:
                jt7 jt7Var = (jt7) obj2;
                if (bm.g(((kt7) obj).f)) {
                    m41.b0(jt7Var).k(false).j();
                }
                return true;
            case 6:
                bf8 bf8Var = (bf8) obj2;
                gmb gmbVar = (gmb) obj;
                id8 id8Var = bf8Var.a3;
                if (id8Var != null) {
                    bm.r(id8Var);
                    bf8Var.a3 = null;
                }
                doa.G(true);
                sm5 sm5Var = bf8Var.i0;
                if (sm5Var != null) {
                    sm5Var.f(true);
                }
                gd9 gd9Var = bf8Var.S2;
                if (gd9Var == null) {
                    gd9 gd9Var2 = new gd9(2, bf8Var.d2, new yv0(bf8Var.c0, (byte) 7), bf8Var.getContext(), LaunchActivity.Q());
                    bf8Var.S2 = gd9Var2;
                    gd9Var2.setPadding(0, 0, 0, bm.M(22.0f));
                    bf8Var.addView(bf8Var.S2, bf8Var.getChildCount() - 1, x2f.d(-2, 74.0f, 53, 0.0f, 0.0f, 12.0f, 64.0f));
                    bf8Var.S2.setVisibility(8);
                    bf8Var.S2.setDelegate(new ge8(bf8Var));
                    bf8Var.S2.m(null, null, true);
                } else {
                    bf8Var.bringChildToFront(gd9Var);
                    bf8Var.S2.k();
                }
                bf8Var.S2.setFragment(LaunchActivity.Q());
                gmbVar.s.dispatchTouchEvent(bm.S());
                bf8Var.Q0(true);
                return true;
            case 7:
                PhotoViewer photoViewer = (PhotoViewer) obj2;
                s83 s83Var = (s83) obj;
                Drawable[] drawableArr = PhotoViewer.f9;
                xa7 xa7Var = photoViewer.S4;
                if (xa7Var == null) {
                    return false;
                }
                if (bm.g(xa7Var.T0)) {
                    new m41(x21.a(photoViewer.F), s83Var).k(false).j();
                }
                return true;
            case 8:
                final ProfileActivity profileActivity = (ProfileActivity) obj2;
                ImageView imageView = (ImageView) obj;
                RectF rectF = ProfileActivity.s7;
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
                                RectF rectF2 = ProfileActivity.s7;
                                profileActivity2.W1(0.0f);
                                return;
                            default:
                                RectF rectF3 = ProfileActivity.s7;
                                profileActivity2.W1(0.0f);
                                return;
                        }
                    }
                });
                profileActivity.x0 = imageView;
                profileActivity.W1(0.3f);
                UndoView undoView = profileActivity.M;
                if (undoView != null) {
                    undoView.d(1, true);
                }
                return true;
            case 9:
                final ProfileActivity profileActivity2 = (ProfileActivity) obj2;
                View view2 = (View) obj;
                RectF rectF2 = ProfileActivity.s7;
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
                                RectF rectF22 = ProfileActivity.s7;
                                profileActivity22.W1(0.0f);
                                return;
                            default:
                                RectF rectF3 = ProfileActivity.s7;
                                profileActivity22.W1(0.0f);
                                return;
                        }
                    }
                });
                profileActivity2.x0 = view2;
                profileActivity2.W1(0.3f);
                UndoView undoView2 = profileActivity2.M;
                if (undoView2 != null) {
                    undoView2.d(1, true);
                }
                return true;
            default:
                yab yabVar = (yab) obj2;
                cb6 cb6Var = (cb6) obj;
                zab zabVar = yabVar.d;
                no4 no4Var = yabVar.a;
                if (!no4Var.c) {
                    return false;
                }
                zabVar.f();
                ArrayList arrayList = zabVar.n;
                xg0 xg0Var = zabVar.c;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ((yab) arrayList.get(i)).a.setChecked(false);
                    ((yab) arrayList.get(i)).b.n = false;
                    if (zabVar.r.c > 0 && i < xg0Var.d.size()) {
                        ((cb6) xg0Var.d.get(i)).n = false;
                    }
                }
                no4Var.setChecked(true);
                cb6Var.n = true;
                zabVar.b.z();
                if (zabVar.r.c > 0) {
                    ((cb6) xg0Var.d.get(yabVar.c)).n = true;
                    xg0Var.z();
                }
                return true;
        }
    }
}
