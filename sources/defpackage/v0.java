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
                f30 f30Var = (f30) obj2;
                float f = MediaController.y().r0;
                v7 v7Var = f30Var.M1;
                v7Var.e(false, f);
                uub.h(wtb.G8, (rtb) obj, v7Var);
                f30Var.Q0(false);
                r7 r7Var = f30Var.K1;
                r7Var.setDimMenu(0.15f);
                r7Var.U(v7Var, null);
                yg7.f1().edit().putInt("speedhint", -15).apply();
                return true;
            case 2:
                by5 by5Var = (by5) obj2;
                ((ui3) obj).run();
                if (by5Var.O) {
                    by5Var.v();
                }
                return true;
            case 3:
                wq7 wq7Var = (wq7) obj2;
                if (ol.g(((xq7) obj).f)) {
                    b41.b0(wq7Var).k(false).j();
                }
                return true;
            case 4:
                nb8 nb8Var = (nb8) obj2;
                gib gibVar = (gib) obj;
                t98 t98Var = nb8Var.t3;
                if (t98Var != null) {
                    ol.r(t98Var);
                    nb8Var.t3 = null;
                }
                lka.G(true);
                ek5 ek5Var = nb8Var.B0;
                if (ek5Var != null) {
                    ek5Var.f(true);
                }
                q99 q99Var = nb8Var.l3;
                if (q99Var == null) {
                    q99 q99Var2 = new q99(2, nb8Var.w2, new nv0(nb8Var.v0, (byte) 7), nb8Var.getContext(), LaunchActivity.Q());
                    nb8Var.l3 = q99Var2;
                    q99Var2.setPadding(0, 0, 0, ol.M(22.0f));
                    nb8Var.addView(nb8Var.l3, nb8Var.getChildCount() - 1, sye.d(-2, 74.0f, 53, 0.0f, 0.0f, 12.0f, 64.0f));
                    nb8Var.l3.setVisibility(8);
                    nb8Var.l3.setDelegate(new ra8(nb8Var));
                    nb8Var.l3.m(null, null, true);
                } else {
                    nb8Var.bringChildToFront(q99Var);
                    nb8Var.l3.k();
                }
                nb8Var.l3.setFragment(LaunchActivity.Q());
                gibVar.s.dispatchTouchEvent(ol.S());
                nb8Var.Y0(true);
                return true;
            case 5:
                PhotoViewer photoViewer = (PhotoViewer) obj2;
                w73 w73Var = (w73) obj;
                Drawable[] drawableArr = PhotoViewer.e9;
                s87 s87Var = photoViewer.S4;
                if (s87Var == null) {
                    return false;
                }
                if (ol.g(s87Var.T0)) {
                    new b41(m21.a(photoViewer.F), w73Var).k(false).j();
                }
                return true;
            case 6:
                final ProfileActivity profileActivity = (ProfileActivity) obj2;
                ImageView imageView = (ImageView) obj;
                RectF rectF = ProfileActivity.Z6;
                m8 b2 = ce0.b(profileActivity, imageView, profileActivity.a(), profileActivity.g1, profileActivity.A0);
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
                m8 b3 = ce0.b(profileActivity2, view2, profileActivity2.a(), profileActivity2.g1, profileActivity2.A0);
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
                x6b x6bVar = (x6b) obj2;
                l86 l86Var = (l86) obj;
                y6b y6bVar = x6bVar.d;
                jn4 jn4Var = x6bVar.a;
                if (!jn4Var.c) {
                    return false;
                }
                y6bVar.f();
                ArrayList arrayList = y6bVar.n;
                mg0 mg0Var = y6bVar.c;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ((x6b) arrayList.get(i)).a.setChecked(false);
                    ((x6b) arrayList.get(i)).b.n = false;
                    if (y6bVar.r.c > 0 && i < mg0Var.d.size()) {
                        ((l86) mg0Var.d.get(i)).n = false;
                    }
                }
                jn4Var.setChecked(true);
                l86Var.n = true;
                y6bVar.b.z();
                if (y6bVar.r.c > 0) {
                    ((l86) mg0Var.d.get(x6bVar.c)).n = true;
                    mg0Var.z();
                }
                return true;
        }
    }
}
