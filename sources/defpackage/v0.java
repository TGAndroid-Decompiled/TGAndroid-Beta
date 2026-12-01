package defpackage;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.PopupWindow;
import java.util.ArrayList;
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
                s20 s20Var = (s20) obj2;
                float f = MediaController.z().r0;
                v7 v7Var = s20Var.M1;
                v7Var.e(false, f);
                aub.h(ctb.G8, (ysb) obj, v7Var);
                s20Var.Q0(false);
                r7 r7Var = s20Var.K1;
                r7Var.setDimMenu(0.15f);
                r7Var.U(v7Var, null);
                fg7.f1().edit().putInt("speedhint", -15).apply();
                return true;
            case 2:
                ix5 ix5Var = (ix5) obj2;
                ((bi3) obj).run();
                if (ix5Var.O) {
                    ix5Var.v();
                }
                return true;
            case 3:
                gq7 gq7Var = (gq7) obj2;
                if (gl.g(((hq7) obj).f)) {
                    p31.b0(gq7Var).k(false).j();
                }
                return true;
            case 4:
                xa8 xa8Var = (xa8) obj2;
                nhb nhbVar = (nhb) obj;
                d98 d98Var = xa8Var.p3;
                if (d98Var != null) {
                    gl.r(d98Var);
                    xa8Var.p3 = null;
                }
                vja.G(true);
                lj5 lj5Var = xa8Var.x0;
                if (lj5Var != null) {
                    lj5Var.f(true);
                }
                y89 y89Var = xa8Var.h3;
                if (y89Var == null) {
                    y89 y89Var2 = new y89(2, xa8Var.s2, new bv0(xa8Var.r0, (byte) 7), xa8Var.getContext(), LaunchActivity.Q());
                    xa8Var.h3 = y89Var2;
                    y89Var2.setPadding(0, 0, 0, gl.M(22.0f));
                    xa8Var.addView(xa8Var.h3, xa8Var.getChildCount() - 1, uxe.d(-2, 74.0f, 53, 0.0f, 0.0f, 12.0f, 64.0f));
                    xa8Var.h3.setVisibility(8);
                    xa8Var.h3.setDelegate(new ba8(xa8Var));
                    xa8Var.h3.m(null, null, true);
                } else {
                    xa8Var.bringChildToFront(y89Var);
                    xa8Var.h3.k();
                }
                xa8Var.h3.setFragment(LaunchActivity.Q());
                nhbVar.s.dispatchTouchEvent(gl.S());
                xa8Var.W0(true);
                return true;
            case 5:
                PhotoViewer photoViewer = (PhotoViewer) obj2;
                d73 d73Var = (d73) obj;
                Drawable[] drawableArr = PhotoViewer.e9;
                a87 a87Var = photoViewer.S4;
                if (a87Var == null) {
                    return false;
                }
                if (gl.g(a87Var.T0)) {
                    new p31(a21.a(photoViewer.F), d73Var).k(false).j();
                }
                return true;
            case 6:
                final ProfileActivity profileActivity = (ProfileActivity) obj2;
                ImageView imageView = (ImageView) obj;
                RectF rectF = ProfileActivity.Z6;
                m8 b2 = pd0.b(profileActivity, imageView, profileActivity.a(), profileActivity.g1, profileActivity.A0);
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
                                RectF rectF2 = ProfileActivity.Z6;
                                profileActivity2.P1(0.0f);
                                return;
                            default:
                                RectF rectF3 = ProfileActivity.Z6;
                                profileActivity2.P1(0.0f);
                                return;
                        }
                    }
                });
                profileActivity.x0 = imageView;
                profileActivity.P1(0.3f);
                UndoView undoView = profileActivity.M;
                if (undoView != null) {
                    undoView.d(1, true);
                }
                return true;
            case 7:
                final ProfileActivity profileActivity2 = (ProfileActivity) obj2;
                View view2 = (View) obj;
                RectF rectF2 = ProfileActivity.Z6;
                m8 b3 = pd0.b(profileActivity2, view2, profileActivity2.a(), profileActivity2.g1, profileActivity2.A0);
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
                                RectF rectF22 = ProfileActivity.Z6;
                                profileActivity22.P1(0.0f);
                                return;
                            default:
                                RectF rectF3 = ProfileActivity.Z6;
                                profileActivity22.P1(0.0f);
                                return;
                        }
                    }
                });
                profileActivity2.x0 = view2;
                profileActivity2.P1(0.3f);
                UndoView undoView2 = profileActivity2.M;
                if (undoView2 != null) {
                    undoView2.d(1, true);
                }
                return true;
            default:
                e6b e6bVar = (e6b) obj2;
                s76 s76Var = (s76) obj;
                f6b f6bVar = e6bVar.d;
                rm4 rm4Var = e6bVar.a;
                if (!rm4Var.c) {
                    return false;
                }
                f6bVar.f();
                ArrayList arrayList = f6bVar.n;
                zf0 zf0Var = f6bVar.c;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ((e6b) arrayList.get(i)).a.setChecked(false);
                    ((e6b) arrayList.get(i)).b.n = false;
                    if (f6bVar.r.c > 0 && i < zf0Var.d.size()) {
                        ((s76) zf0Var.d.get(i)).n = false;
                    }
                }
                rm4Var.setChecked(true);
                s76Var.n = true;
                f6bVar.b.z();
                if (f6bVar.r.c > 0) {
                    ((s76) zf0Var.d.get(e6bVar.c)).n = true;
                    zf0Var.z();
                }
                return true;
        }
    }
}
