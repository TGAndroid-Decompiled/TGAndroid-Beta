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
                i20 i20Var = (i20) obj2;
                float f = MediaController.z().r0;
                v7 v7Var = i20Var.Q1;
                v7Var.e(false, f);
                vsb.h(xrb.G8, (trb) obj, v7Var);
                i20Var.W0(false);
                r7 r7Var = i20Var.O1;
                r7Var.setDimMenu(0.15f);
                r7Var.U(v7Var, null);
                ef7.f1().edit().putInt("speedhint", -15).apply();
                return true;
            case 2:
                jw5 jw5Var = (jw5) obj2;
                ((ie3) obj).run();
                if (jw5Var.O) {
                    jw5Var.v();
                }
                return true;
            case 3:
                ep7 ep7Var = (ep7) obj2;
                if (hl.g(((fp7) obj).f)) {
                    e31.b0(ep7Var).k(false).j();
                }
                return true;
            case 4:
                t98 t98Var = (t98) obj2;
                jgb jgbVar = (jgb) obj;
                a88 a88Var = t98Var.p3;
                if (a88Var != null) {
                    hl.r(a88Var);
                    t98Var.p3 = null;
                }
                qia.G(true);
                ni5 ni5Var = t98Var.x0;
                if (ni5Var != null) {
                    ni5Var.f(true);
                }
                w79 w79Var = t98Var.h3;
                if (w79Var == null) {
                    w79 w79Var2 = new w79(2, t98Var.s2, new pu0(t98Var.r0, (byte) 7), t98Var.getContext(), LaunchActivity.Q());
                    t98Var.h3 = w79Var2;
                    w79Var2.setPadding(0, 0, 0, hl.M(22.0f));
                    t98Var.addView(t98Var.h3, t98Var.getChildCount() - 1, rwe.d(-2, 74.0f, 53, 0.0f, 0.0f, 12.0f, 64.0f));
                    t98Var.h3.setVisibility(8);
                    t98Var.h3.setDelegate(new y88(t98Var));
                    t98Var.h3.m(null, null, true);
                } else {
                    t98Var.bringChildToFront(w79Var);
                    t98Var.h3.k();
                }
                t98Var.h3.setFragment(LaunchActivity.Q());
                jgbVar.s.dispatchTouchEvent(hl.S());
                t98Var.W0(true);
                return true;
            case 5:
                PhotoViewer photoViewer = (PhotoViewer) obj2;
                j63 j63Var = (j63) obj;
                Drawable[] drawableArr = PhotoViewer.e9;
                a77 a77Var = photoViewer.S4;
                if (a77Var == null) {
                    return false;
                }
                if (hl.g(a77Var.T0)) {
                    new e31(p11.a(photoViewer.F), j63Var).k(false).j();
                }
                return true;
            case 6:
                final ProfileActivity profileActivity = (ProfileActivity) obj2;
                ImageView imageView = (ImageView) obj;
                RectF rectF = ProfileActivity.Z6;
                m8 b2 = fd0.b(profileActivity, imageView, profileActivity.a(), profileActivity.g1, profileActivity.A0);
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
                m8 b3 = fd0.b(profileActivity2, view2, profileActivity2.a(), profileActivity2.g1, profileActivity2.A0);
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
                z4b z4bVar = (z4b) obj2;
                v66 v66Var = (v66) obj;
                a5b a5bVar = z4bVar.d;
                tl4 tl4Var = z4bVar.a;
                if (!tl4Var.c) {
                    return false;
                }
                a5bVar.f();
                ArrayList arrayList = a5bVar.n;
                pf0 pf0Var = a5bVar.c;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ((z4b) arrayList.get(i)).a.setChecked(false);
                    ((z4b) arrayList.get(i)).b.n = false;
                    if (a5bVar.r.c > 0 && i < pf0Var.d.size()) {
                        ((v66) pf0Var.d.get(i)).n = false;
                    }
                }
                tl4Var.setChecked(true);
                v66Var.n = true;
                a5bVar.b.z();
                if (a5bVar.r.c > 0) {
                    ((v66) pf0Var.d.get(z4bVar.c)).n = true;
                    pf0Var.z();
                }
                return true;
        }
    }
}
