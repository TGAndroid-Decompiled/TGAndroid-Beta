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
                vub.h(xtb.G8, (stb) obj, v7Var);
                f30Var.Q0(false);
                r7 r7Var = f30Var.K1;
                r7Var.setDimMenu(0.15f);
                r7Var.U(v7Var, null);
                zg7.f1().edit().putInt("speedhint", -15).apply();
                return true;
            case 2:
                cy5 cy5Var = (cy5) obj2;
                ((ui3) obj).run();
                if (cy5Var.O) {
                    cy5Var.v();
                }
                return true;
            case 3:
                xq7 xq7Var = (xq7) obj2;
                if (ol.g(((yq7) obj).f)) {
                    b41.b0(xq7Var).k(false).j();
                }
                return true;
            case 4:
                ob8 ob8Var = (ob8) obj2;
                hib hibVar = (hib) obj;
                u98 u98Var = ob8Var.t3;
                if (u98Var != null) {
                    ol.r(u98Var);
                    ob8Var.t3 = null;
                }
                mka.G(true);
                fk5 fk5Var = ob8Var.B0;
                if (fk5Var != null) {
                    fk5Var.f(true);
                }
                r99 r99Var = ob8Var.l3;
                if (r99Var == null) {
                    r99 r99Var2 = new r99(2, ob8Var.w2, new nv0(ob8Var.v0, (byte) 7), ob8Var.getContext(), LaunchActivity.Q());
                    ob8Var.l3 = r99Var2;
                    r99Var2.setPadding(0, 0, 0, ol.M(22.0f));
                    ob8Var.addView(ob8Var.l3, ob8Var.getChildCount() - 1, tye.d(-2, 74.0f, 53, 0.0f, 0.0f, 12.0f, 64.0f));
                    ob8Var.l3.setVisibility(8);
                    ob8Var.l3.setDelegate(new sa8(ob8Var));
                    ob8Var.l3.m(null, null, true);
                } else {
                    ob8Var.bringChildToFront(r99Var);
                    ob8Var.l3.k();
                }
                ob8Var.l3.setFragment(LaunchActivity.Q());
                hibVar.s.dispatchTouchEvent(ol.S());
                ob8Var.Y0(true);
                return true;
            case 5:
                PhotoViewer photoViewer = (PhotoViewer) obj2;
                w73 w73Var = (w73) obj;
                Drawable[] drawableArr = PhotoViewer.e9;
                t87 t87Var = photoViewer.S4;
                if (t87Var == null) {
                    return false;
                }
                if (ol.g(t87Var.T0)) {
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
                y6b y6bVar = (y6b) obj2;
                m86 m86Var = (m86) obj;
                z6b z6bVar = y6bVar.d;
                kn4 kn4Var = y6bVar.a;
                if (!kn4Var.c) {
                    return false;
                }
                z6bVar.f();
                ArrayList arrayList = z6bVar.n;
                mg0 mg0Var = z6bVar.c;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ((y6b) arrayList.get(i)).a.setChecked(false);
                    ((y6b) arrayList.get(i)).b.n = false;
                    if (z6bVar.r.c > 0 && i < mg0Var.d.size()) {
                        ((m86) mg0Var.d.get(i)).n = false;
                    }
                }
                kn4Var.setChecked(true);
                m86Var.n = true;
                z6bVar.b.z();
                if (z6bVar.r.c > 0) {
                    ((m86) mg0Var.d.get(y6bVar.c)).n = true;
                    mg0Var.z();
                }
                return true;
        }
    }
}
