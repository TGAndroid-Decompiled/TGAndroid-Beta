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
                g30 g30Var = (g30) obj2;
                float f = MediaController.z().r0;
                v7 v7Var = g30Var.M1;
                v7Var.e(false, f);
                uub.h(wtb.G8, (stb) obj, v7Var);
                g30Var.Q0(false);
                r7 r7Var = g30Var.K1;
                r7Var.setDimMenu(0.15f);
                r7Var.U(v7Var, null);
                ah7.f1().edit().putInt("speedhint", -15).apply();
                return true;
            case 2:
                dy5 dy5Var = (dy5) obj2;
                ((vi3) obj).run();
                if (dy5Var.O) {
                    dy5Var.v();
                }
                return true;
            case 3:
                xq7 xq7Var = (xq7) obj2;
                if (pl.g(((yq7) obj).f)) {
                    c41.b0(xq7Var).k(false).j();
                }
                return true;
            case 4:
                ob8 ob8Var = (ob8) obj2;
                hib hibVar = (hib) obj;
                u98 u98Var = ob8Var.t3;
                if (u98Var != null) {
                    pl.r(u98Var);
                    ob8Var.t3 = null;
                }
                mka.G(true);
                gk5 gk5Var = ob8Var.B0;
                if (gk5Var != null) {
                    gk5Var.f(true);
                }
                s99 s99Var = ob8Var.l3;
                if (s99Var == null) {
                    s99 s99Var2 = new s99(2, ob8Var.w2, new ov0(ob8Var.v0, (byte) 7), ob8Var.getContext(), LaunchActivity.Q());
                    ob8Var.l3 = s99Var2;
                    s99Var2.setPadding(0, 0, 0, pl.M(22.0f));
                    ob8Var.addView(ob8Var.l3, ob8Var.getChildCount() - 1, sye.d(-2, 74.0f, 53, 0.0f, 0.0f, 12.0f, 64.0f));
                    ob8Var.l3.setVisibility(8);
                    ob8Var.l3.setDelegate(new sa8(ob8Var));
                    ob8Var.l3.m(null, null, true);
                } else {
                    ob8Var.bringChildToFront(s99Var);
                    ob8Var.l3.k();
                }
                ob8Var.l3.setFragment(LaunchActivity.Q());
                hibVar.s.dispatchTouchEvent(pl.S());
                ob8Var.Y0(true);
                return true;
            case 5:
                PhotoViewer photoViewer = (PhotoViewer) obj2;
                x73 x73Var = (x73) obj;
                Drawable[] drawableArr = PhotoViewer.e9;
                u87 u87Var = photoViewer.S4;
                if (u87Var == null) {
                    return false;
                }
                if (pl.g(u87Var.T0)) {
                    new c41(n21.a(photoViewer.F), x73Var).k(false).j();
                }
                return true;
            case 6:
                final ProfileActivity profileActivity = (ProfileActivity) obj2;
                ImageView imageView = (ImageView) obj;
                RectF rectF = ProfileActivity.a7;
                m8 b2 = de0.b(profileActivity, imageView, profileActivity.a(), profileActivity.g1, profileActivity.A0);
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
                                RectF rectF2 = ProfileActivity.a7;
                                profileActivity2.Q1(0.0f);
                                return;
                            default:
                                RectF rectF3 = ProfileActivity.a7;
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
                RectF rectF2 = ProfileActivity.a7;
                m8 b3 = de0.b(profileActivity2, view2, profileActivity2.a(), profileActivity2.g1, profileActivity2.A0);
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
                                RectF rectF22 = ProfileActivity.a7;
                                profileActivity22.Q1(0.0f);
                                return;
                            default:
                                RectF rectF3 = ProfileActivity.a7;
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
                y6b y6bVar = (y6b) obj2;
                n86 n86Var = (n86) obj;
                z6b z6bVar = y6bVar.d;
                ln4 ln4Var = y6bVar.a;
                if (!ln4Var.c) {
                    return false;
                }
                z6bVar.f();
                ArrayList arrayList = z6bVar.n;
                ng0 ng0Var = z6bVar.c;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ((y6b) arrayList.get(i)).a.setChecked(false);
                    ((y6b) arrayList.get(i)).b.n = false;
                    if (z6bVar.r.c > 0 && i < ng0Var.d.size()) {
                        ((n86) ng0Var.d.get(i)).n = false;
                    }
                }
                ln4Var.setChecked(true);
                n86Var.n = true;
                z6bVar.b.z();
                if (z6bVar.r.c > 0) {
                    ((n86) ng0Var.d.get(y6bVar.c)).n = true;
                    ng0Var.z();
                }
                return true;
        }
    }
}
