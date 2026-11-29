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
                i30 i30Var = (i30) obj2;
                float f = MediaController.z().r0;
                v7 v7Var = i30Var.Q1;
                v7Var.e(false, f);
                asb.h(brb.G8, (wqb) obj, v7Var);
                i30Var.W0(false);
                r7 r7Var = i30Var.O1;
                r7Var.setDimMenu(0.15f);
                r7Var.U(v7Var, null);
                ye7.g1().edit().putInt("speedhint", -15).apply();
                return true;
            case 2:
                bw5 bw5Var = (bw5) obj2;
                ((ye3) obj).run();
                if (bw5Var.J) {
                    bw5Var.u();
                }
                return true;
            case 3:
                x88 x88Var = (x88) obj2;
                lfb lfbVar = (lfb) obj;
                c78 c78Var = x88Var.p3;
                if (c78Var != null) {
                    hm.r(c78Var);
                    x88Var.p3 = null;
                }
                rha.G(true);
                ei5 ei5Var = x88Var.x0;
                if (ei5Var != null) {
                    ei5Var.f(true);
                }
                x69 x69Var = x88Var.h3;
                if (x69Var == null) {
                    x69 x69Var2 = new x69(2, x88Var.s2, new pv0(x88Var.r0, (byte) 7), x88Var.getContext(), LaunchActivity.Q());
                    x88Var.h3 = x69Var2;
                    x69Var2.setPadding(0, 0, 0, hm.L(22.0f));
                    x88Var.addView(x88Var.h3, x88Var.getChildCount() - 1, dve.d(-2, 74.0f, 53, 0.0f, 0.0f, 12.0f, 64.0f));
                    x88Var.h3.setVisibility(8);
                    x88Var.h3.setDelegate(new b88(x88Var));
                    x88Var.h3.m(null, null, true);
                } else {
                    x88Var.bringChildToFront(x69Var);
                    x88Var.h3.k();
                }
                x88Var.h3.setFragment(LaunchActivity.Q());
                lfbVar.s.dispatchTouchEvent(hm.R());
                x88Var.W0(true);
                return true;
            case 4:
                PhotoViewer photoViewer = (PhotoViewer) obj2;
                f73 f73Var = (f73) obj;
                Drawable[] drawableArr = PhotoViewer.e9;
                s67 s67Var = photoViewer.S4;
                if (s67Var == null) {
                    return false;
                }
                if (hm.g(s67Var.T0)) {
                    new d41(o21.a(photoViewer.F), f73Var).k(false).j();
                }
                return true;
            case 5:
                final ProfileActivity profileActivity = (ProfileActivity) obj2;
                ImageView imageView = (ImageView) obj;
                RectF rectF = ProfileActivity.e7;
                m8 b2 = fe0.b(profileActivity, imageView, profileActivity.a(), profileActivity.g1, profileActivity.A0);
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
                                RectF rectF2 = ProfileActivity.e7;
                                profileActivity2.R1(0.0f);
                                return;
                            default:
                                RectF rectF3 = ProfileActivity.e7;
                                profileActivity2.R1(0.0f);
                                return;
                        }
                    }
                });
                profileActivity.x0 = imageView;
                profileActivity.R1(0.3f);
                UndoView undoView = profileActivity.M;
                if (undoView != null) {
                    undoView.d(1, true);
                }
                return true;
            case 6:
                final ProfileActivity profileActivity2 = (ProfileActivity) obj2;
                View view2 = (View) obj;
                RectF rectF2 = ProfileActivity.e7;
                m8 b3 = fe0.b(profileActivity2, view2, profileActivity2.a(), profileActivity2.g1, profileActivity2.A0);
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
                                RectF rectF22 = ProfileActivity.e7;
                                profileActivity22.R1(0.0f);
                                return;
                            default:
                                RectF rectF3 = ProfileActivity.e7;
                                profileActivity22.R1(0.0f);
                                return;
                        }
                    }
                });
                profileActivity2.x0 = view2;
                profileActivity2.R1(0.3f);
                UndoView undoView2 = profileActivity2.M;
                if (undoView2 != null) {
                    undoView2.d(1, true);
                }
                return true;
            default:
                z3b z3bVar = (z3b) obj2;
                m66 m66Var = (m66) obj;
                a4b a4bVar = z3bVar.d;
                wl4 wl4Var = z3bVar.a;
                if (!wl4Var.c) {
                    return false;
                }
                a4bVar.f();
                ArrayList arrayList = a4bVar.n;
                pg0 pg0Var = a4bVar.c;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ((z3b) arrayList.get(i)).a.setChecked(false);
                    ((z3b) arrayList.get(i)).b.n = false;
                    if (a4bVar.r.c > 0 && i < pg0Var.d.size()) {
                        ((m66) pg0Var.d.get(i)).n = false;
                    }
                }
                wl4Var.setChecked(true);
                m66Var.n = true;
                a4bVar.b.z();
                if (a4bVar.r.c > 0) {
                    ((m66) pg0Var.d.get(z3bVar.c)).n = true;
                    pg0Var.z();
                }
                return true;
        }
    }
}
