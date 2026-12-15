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
                gzb.h(eyb.A8, (ayb) obj, x7Var);
                p30Var.Q0(false);
                t7 t7Var = p30Var.K1;
                t7Var.setDimMenu(0.15f);
                t7Var.U(x7Var, null);
                mj7.f1().edit().putInt("speedhint", -15).apply();
                return true;
            case 2:
                t15 t15Var = (t15) obj2;
                String str = (String) obj;
                t15Var.getClass();
                try {
                    view.performHapticFeedback(0);
                } catch (Throwable unused) {
                }
                j15 j15Var = (j15) t15Var.a.b;
                j15Var.x.y(str);
                if (str.equalsIgnoreCase(j15Var.z)) {
                    j15Var.z = null;
                }
                j15Var.m();
                return true;
            case 3:
                t15 t15Var2 = (t15) obj2;
                q15 q15Var = (q15) obj;
                t15Var2.getClass();
                try {
                    view.performHapticFeedback(0);
                } catch (Throwable unused2) {
                }
                pd3 pd3Var = t15Var2.a;
                long j = q15Var.a;
                j15 j15Var2 = (j15) pd3Var.b;
                xl4 xl4Var = j15Var2.x;
                HashMap r = xl4Var.r();
                if (r.remove(Long.valueOf(j)) != null) {
                    xl4Var.C(r);
                }
                j15Var2.m();
                return true;
            case 4:
                t06 t06Var = (t06) obj2;
                ((ty2) obj).run();
                if (t06Var.Q) {
                    t06Var.v();
                }
                return true;
            case 5:
                nt7 nt7Var = (nt7) obj2;
                if (bm.g(((ot7) obj).f)) {
                    m41.b0(nt7Var).k(false).j();
                }
                return true;
            case 6:
                ff8 ff8Var = (ff8) obj2;
                qmb qmbVar = (qmb) obj;
                md8 md8Var = ff8Var.a3;
                if (md8Var != null) {
                    bm.r(md8Var);
                    ff8Var.a3 = null;
                }
                hoa.G(true);
                vm5 vm5Var = ff8Var.i0;
                if (vm5Var != null) {
                    vm5Var.f(true);
                }
                kd9 kd9Var = ff8Var.S2;
                if (kd9Var == null) {
                    kd9 kd9Var2 = new kd9(2, ff8Var.d2, new yv0(ff8Var.c0, (byte) 7), ff8Var.getContext(), LaunchActivity.Q());
                    ff8Var.S2 = kd9Var2;
                    kd9Var2.setPadding(0, 0, 0, bm.M(22.0f));
                    ff8Var.addView(ff8Var.S2, ff8Var.getChildCount() - 1, j3f.d(-2, 74.0f, 53, 0.0f, 0.0f, 12.0f, 64.0f));
                    ff8Var.S2.setVisibility(8);
                    ff8Var.S2.setDelegate(new ke8(ff8Var));
                    ff8Var.S2.m(null, null, true);
                } else {
                    ff8Var.bringChildToFront(kd9Var);
                    ff8Var.S2.k();
                }
                ff8Var.S2.setFragment(LaunchActivity.Q());
                qmbVar.s.dispatchTouchEvent(bm.S());
                ff8Var.Q0(true);
                return true;
            case 7:
                PhotoViewer photoViewer = (PhotoViewer) obj2;
                s83 s83Var = (s83) obj;
                Drawable[] drawableArr = PhotoViewer.f9;
                bb7 bb7Var = photoViewer.S4;
                if (bb7Var == null) {
                    return false;
                }
                if (bm.g(bb7Var.T0)) {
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
                cbb cbbVar = (cbb) obj2;
                fb6 fb6Var = (fb6) obj;
                dbb dbbVar = cbbVar.d;
                qo4 qo4Var = cbbVar.a;
                if (!qo4Var.c) {
                    return false;
                }
                dbbVar.f();
                ArrayList arrayList = dbbVar.n;
                xg0 xg0Var = dbbVar.c;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ((cbb) arrayList.get(i)).a.setChecked(false);
                    ((cbb) arrayList.get(i)).b.n = false;
                    if (dbbVar.r.c > 0 && i < xg0Var.d.size()) {
                        ((fb6) xg0Var.d.get(i)).n = false;
                    }
                }
                qo4Var.setChecked(true);
                fb6Var.n = true;
                dbbVar.b.z();
                if (dbbVar.r.c > 0) {
                    ((fb6) xg0Var.d.get(cbbVar.c)).n = true;
                    xg0Var.z();
                }
                return true;
        }
    }
}
