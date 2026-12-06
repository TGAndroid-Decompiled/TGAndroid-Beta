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
                l30 l30Var = (l30) obj2;
                float f = MediaController.z().r0;
                x7 x7Var = l30Var.M1;
                x7Var.e(false, f);
                qwb.h(svb.G8, (nvb) obj, x7Var);
                l30Var.Q0(false);
                t7 t7Var = l30Var.K1;
                t7Var.setDimMenu(0.15f);
                t7Var.U(x7Var, null);
                qh7.f1().edit().putInt("speedhint", -15).apply();
                return true;
            case 2:
                sy5 sy5Var = (sy5) obj2;
                ((aj3) obj).run();
                if (sy5Var.Q) {
                    sy5Var.v();
                }
                return true;
            case 3:
                rr7 rr7Var = (rr7) obj2;
                if (ul.g(((sr7) obj).f)) {
                    h41.b0(rr7Var).k(false).j();
                }
                return true;
            case 4:
                dd8 dd8Var = (dd8) obj2;
                dkb dkbVar = (dkb) obj;
                kb8 kb8Var = dd8Var.Z2;
                if (kb8Var != null) {
                    ul.r(kb8Var);
                    dd8Var.Z2 = null;
                }
                fma.G(true);
                uk5 uk5Var = dd8Var.h0;
                if (uk5Var != null) {
                    uk5Var.f(true);
                }
                ib9 ib9Var = dd8Var.R2;
                if (ib9Var == null) {
                    ib9 ib9Var2 = new ib9(2, dd8Var.c2, new tv0(dd8Var.b0, (byte) 7), dd8Var.getContext(), LaunchActivity.Q());
                    dd8Var.R2 = ib9Var2;
                    ib9Var2.setPadding(0, 0, 0, ul.M(22.0f));
                    dd8Var.addView(dd8Var.R2, dd8Var.getChildCount() - 1, n0f.d(-2, 74.0f, 53, 0.0f, 0.0f, 12.0f, 64.0f));
                    dd8Var.R2.setVisibility(8);
                    dd8Var.R2.setDelegate(new jc8(dd8Var));
                    dd8Var.R2.m(null, null, true);
                } else {
                    dd8Var.bringChildToFront(ib9Var);
                    dd8Var.R2.k();
                }
                dd8Var.R2.setFragment(LaunchActivity.Q());
                dkbVar.s.dispatchTouchEvent(ul.S());
                dd8Var.Q0(true);
                return true;
            case 5:
                PhotoViewer photoViewer = (PhotoViewer) obj2;
                b83 b83Var = (b83) obj;
                Drawable[] drawableArr = PhotoViewer.e9;
                k97 k97Var = photoViewer.S4;
                if (k97Var == null) {
                    return false;
                }
                if (ul.g(k97Var.T0)) {
                    new h41(s21.a(photoViewer.F), b83Var).k(false).j();
                }
                return true;
            case 6:
                final ProfileActivity profileActivity = (ProfileActivity) obj2;
                ImageView imageView = (ImageView) obj;
                RectF rectF = ProfileActivity.s7;
                o8 b2 = ie0.b(profileActivity, imageView, profileActivity.a(), profileActivity.g1, profileActivity.A0);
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
            case 7:
                final ProfileActivity profileActivity2 = (ProfileActivity) obj2;
                View view2 = (View) obj;
                RectF rectF2 = ProfileActivity.s7;
                o8 b3 = ie0.b(profileActivity2, view2, profileActivity2.a(), profileActivity2.g1, profileActivity2.A0);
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
                u8b u8bVar = (u8b) obj2;
                c96 c96Var = (c96) obj;
                v8b v8bVar = u8bVar.d;
                vn4 vn4Var = u8bVar.a;
                if (!vn4Var.c) {
                    return false;
                }
                v8bVar.f();
                ArrayList arrayList = v8bVar.n;
                sg0 sg0Var = v8bVar.c;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ((u8b) arrayList.get(i)).a.setChecked(false);
                    ((u8b) arrayList.get(i)).b.n = false;
                    if (v8bVar.r.c > 0 && i < sg0Var.d.size()) {
                        ((c96) sg0Var.d.get(i)).n = false;
                    }
                }
                vn4Var.setChecked(true);
                c96Var.n = true;
                v8bVar.b.z();
                if (v8bVar.r.c > 0) {
                    ((c96) sg0Var.d.get(u8bVar.c)).n = true;
                    sg0Var.z();
                }
                return true;
        }
    }
}
