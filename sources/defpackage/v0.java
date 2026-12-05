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
                w7 w7Var = g30Var.M1;
                w7Var.e(false, f);
                jwb.h(lvb.G8, (hvb) obj, w7Var);
                g30Var.Q0(false);
                s7 s7Var = g30Var.K1;
                s7Var.setDimMenu(0.15f);
                s7Var.U(w7Var, null);
                kh7.f1().edit().putInt("speedhint", -15).apply();
                return true;
            case 2:
                ny5 ny5Var = (ny5) obj2;
                ((ui3) obj).run();
                if (ny5Var.P) {
                    ny5Var.v();
                }
                return true;
            case 3:
                lr7 lr7Var = (lr7) obj2;
                if (pl.g(((mr7) obj).f)) {
                    c41.b0(lr7Var).k(false).j();
                }
                return true;
            case 4:
                wc8 wc8Var = (wc8) obj2;
                ujb ujbVar = (ujb) obj;
                db8 db8Var = wc8Var.t3;
                if (db8Var != null) {
                    pl.r(db8Var);
                    wc8Var.t3 = null;
                }
                tla.G(true);
                ok5 ok5Var = wc8Var.B0;
                if (ok5Var != null) {
                    ok5Var.f(true);
                }
                za9 za9Var = wc8Var.l3;
                if (za9Var == null) {
                    za9 za9Var2 = new za9(2, wc8Var.w2, new ov0(wc8Var.v0, (byte) 7), wc8Var.getContext(), LaunchActivity.Q());
                    wc8Var.l3 = za9Var2;
                    za9Var2.setPadding(0, 0, 0, pl.M(22.0f));
                    wc8Var.addView(wc8Var.l3, wc8Var.getChildCount() - 1, j0f.d(-2, 74.0f, 53, 0.0f, 0.0f, 12.0f, 64.0f));
                    wc8Var.l3.setVisibility(8);
                    wc8Var.l3.setDelegate(new cc8(wc8Var));
                    wc8Var.l3.m(null, null, true);
                } else {
                    wc8Var.bringChildToFront(za9Var);
                    wc8Var.l3.k();
                }
                wc8Var.l3.setFragment(LaunchActivity.Q());
                ujbVar.s.dispatchTouchEvent(pl.S());
                wc8Var.Y0(true);
                return true;
            case 5:
                PhotoViewer photoViewer = (PhotoViewer) obj2;
                w73 w73Var = (w73) obj;
                Drawable[] drawableArr = PhotoViewer.e9;
                e97 e97Var = photoViewer.S4;
                if (e97Var == null) {
                    return false;
                }
                if (pl.g(e97Var.T0)) {
                    new c41(n21.a(photoViewer.F), w73Var).k(false).j();
                }
                return true;
            case 6:
                final ProfileActivity profileActivity = (ProfileActivity) obj2;
                ImageView imageView = (ImageView) obj;
                RectF rectF = ProfileActivity.a7;
                n8 b2 = de0.b(profileActivity, imageView, profileActivity.a(), profileActivity.g1, profileActivity.A0);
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
                n8 b3 = de0.b(profileActivity2, view2, profileActivity2.a(), profileActivity2.g1, profileActivity2.A0);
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
                l8b l8bVar = (l8b) obj2;
                x86 x86Var = (x86) obj;
                m8b m8bVar = l8bVar.d;
                un4 un4Var = l8bVar.a;
                if (!un4Var.c) {
                    return false;
                }
                m8bVar.f();
                ArrayList arrayList = m8bVar.n;
                ng0 ng0Var = m8bVar.c;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ((l8b) arrayList.get(i)).a.setChecked(false);
                    ((l8b) arrayList.get(i)).b.n = false;
                    if (m8bVar.r.c > 0 && i < ng0Var.d.size()) {
                        ((x86) ng0Var.d.get(i)).n = false;
                    }
                }
                un4Var.setChecked(true);
                x86Var.n = true;
                m8bVar.b.z();
                if (m8bVar.r.c > 0) {
                    ((x86) ng0Var.d.get(l8bVar.c)).n = true;
                    ng0Var.z();
                }
                return true;
        }
    }
}
