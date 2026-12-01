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
                cub.h(etb.G8, (atb) obj, v7Var);
                s20Var.Q0(false);
                r7 r7Var = s20Var.K1;
                r7Var.setDimMenu(0.15f);
                r7Var.U(v7Var, null);
                fg7.f1().edit().putInt("speedhint", -15).apply();
                return true;
            case 2:
                hx5 hx5Var = (hx5) obj2;
                ((bi3) obj).run();
                if (hx5Var.O) {
                    hx5Var.v();
                }
                return true;
            case 3:
                hq7 hq7Var = (hq7) obj2;
                if (gl.g(((iq7) obj).f)) {
                    p31.b0(hq7Var).k(false).j();
                }
                return true;
            case 4:
                ya8 ya8Var = (ya8) obj2;
                ohb ohbVar = (ohb) obj;
                e98 e98Var = ya8Var.p3;
                if (e98Var != null) {
                    gl.r(e98Var);
                    ya8Var.p3 = null;
                }
                wja.G(true);
                kj5 kj5Var = ya8Var.x0;
                if (kj5Var != null) {
                    kj5Var.f(true);
                }
                a99 a99Var = ya8Var.h3;
                if (a99Var == null) {
                    a99 a99Var2 = new a99(2, ya8Var.s2, new bv0(ya8Var.r0, (byte) 7), ya8Var.getContext(), LaunchActivity.Q());
                    ya8Var.h3 = a99Var2;
                    a99Var2.setPadding(0, 0, 0, gl.M(22.0f));
                    ya8Var.addView(ya8Var.h3, ya8Var.getChildCount() - 1, vxe.d(-2, 74.0f, 53, 0.0f, 0.0f, 12.0f, 64.0f));
                    ya8Var.h3.setVisibility(8);
                    ya8Var.h3.setDelegate(new ca8(ya8Var));
                    ya8Var.h3.m(null, null, true);
                } else {
                    ya8Var.bringChildToFront(a99Var);
                    ya8Var.h3.k();
                }
                ya8Var.h3.setFragment(LaunchActivity.Q());
                ohbVar.s.dispatchTouchEvent(gl.S());
                ya8Var.W0(true);
                return true;
            case 5:
                PhotoViewer photoViewer = (PhotoViewer) obj2;
                d73 d73Var = (d73) obj;
                Drawable[] drawableArr = PhotoViewer.e9;
                z77 z77Var = photoViewer.S4;
                if (z77Var == null) {
                    return false;
                }
                if (gl.g(z77Var.T0)) {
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
                                profileActivity2.Q1(0.0f);
                                return;
                            default:
                                RectF rectF3 = ProfileActivity.Z6;
                                profileActivity2.Q1(0.0f);
                                return;
                        }
                    }
                });
                profileActivity.x0 = imageView;
                profileActivity.Q1(0.3f);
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
                                profileActivity22.Q1(0.0f);
                                return;
                            default:
                                RectF rectF3 = ProfileActivity.Z6;
                                profileActivity22.Q1(0.0f);
                                return;
                        }
                    }
                });
                profileActivity2.x0 = view2;
                profileActivity2.Q1(0.3f);
                UndoView undoView2 = profileActivity2.M;
                if (undoView2 != null) {
                    undoView2.d(1, true);
                }
                return true;
            default:
                f6b f6bVar = (f6b) obj2;
                r76 r76Var = (r76) obj;
                g6b g6bVar = f6bVar.d;
                qm4 qm4Var = f6bVar.a;
                if (!qm4Var.c) {
                    return false;
                }
                g6bVar.f();
                ArrayList arrayList = g6bVar.n;
                zf0 zf0Var = g6bVar.c;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ((f6b) arrayList.get(i)).a.setChecked(false);
                    ((f6b) arrayList.get(i)).b.n = false;
                    if (g6bVar.r.c > 0 && i < zf0Var.d.size()) {
                        ((r76) zf0Var.d.get(i)).n = false;
                    }
                }
                qm4Var.setChecked(true);
                r76Var.n = true;
                g6bVar.b.z();
                if (g6bVar.r.c > 0) {
                    ((r76) zf0Var.d.get(f6bVar.c)).n = true;
                    zf0Var.z();
                }
                return true;
        }
    }
}
