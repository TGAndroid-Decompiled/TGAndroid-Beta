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
                nrb.h(pqb.G8, (kqb) obj, v7Var);
                i20Var.W0(false);
                r7 r7Var = i20Var.O1;
                r7Var.setDimMenu(0.15f);
                r7Var.U(v7Var, null);
                ce7.f1().edit().putInt("speedhint", -15).apply();
                return true;
            case 2:
                gv5 gv5Var = (gv5) obj2;
                ((fe3) obj).run();
                if (gv5Var.O) {
                    gv5Var.v();
                }
                return true;
            case 3:
                m88 m88Var = (m88) obj2;
                cfb cfbVar = (cfb) obj;
                t68 t68Var = m88Var.j3;
                if (t68Var != null) {
                    gl.r(t68Var);
                    m88Var.j3 = null;
                }
                kha.G(true);
                jh5 jh5Var = m88Var.r0;
                if (jh5Var != null) {
                    jh5Var.f(true);
                }
                q69 q69Var = m88Var.b3;
                if (q69Var == null) {
                    q69 q69Var2 = new q69(2, m88Var.m2, new pu0(m88Var.l0, (byte) 7), m88Var.getContext(), LaunchActivity.Q());
                    m88Var.b3 = q69Var2;
                    q69Var2.setPadding(0, 0, 0, gl.M(22.0f));
                    m88Var.addView(m88Var.b3, m88Var.getChildCount() - 1, que.d(-2, 74.0f, 53, 0.0f, 0.0f, 12.0f, 64.0f));
                    m88Var.b3.setVisibility(8);
                    m88Var.b3.setDelegate(new r78(m88Var));
                    m88Var.b3.m(null, null, true);
                } else {
                    m88Var.bringChildToFront(q69Var);
                    m88Var.b3.k();
                }
                m88Var.b3.setFragment(LaunchActivity.Q());
                cfbVar.s.dispatchTouchEvent(gl.S());
                m88Var.W0(true);
                return true;
            case 4:
                PhotoViewer photoViewer = (PhotoViewer) obj2;
                g63 g63Var = (g63) obj;
                Drawable[] drawableArr = PhotoViewer.d9;
                y57 y57Var = photoViewer.S4;
                if (y57Var == null) {
                    return false;
                }
                if (gl.g(y57Var.T0)) {
                    new e31(p11.a(photoViewer.F), g63Var).k(false).j();
                }
                return true;
            case 5:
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
            case 6:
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
                t3b t3bVar = (t3b) obj2;
                r56 r56Var = (r56) obj;
                u3b u3bVar = t3bVar.d;
                ol4 ol4Var = t3bVar.a;
                if (!ol4Var.c) {
                    return false;
                }
                u3bVar.f();
                ArrayList arrayList = u3bVar.n;
                pf0 pf0Var = u3bVar.c;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ((t3b) arrayList.get(i)).a.setChecked(false);
                    ((t3b) arrayList.get(i)).b.n = false;
                    if (u3bVar.r.c > 0 && i < pf0Var.d.size()) {
                        ((r56) pf0Var.d.get(i)).n = false;
                    }
                }
                ol4Var.setChecked(true);
                r56Var.n = true;
                u3bVar.b.z();
                if (u3bVar.r.c > 0) {
                    ((r56) pf0Var.d.get(t3bVar.c)).n = true;
                    pf0Var.z();
                }
                return true;
        }
    }
}
