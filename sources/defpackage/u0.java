package defpackage;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.PopupWindow;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
public final class u0 implements View.OnLongClickListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public u0(Object obj, Object obj2, byte b) {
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
                y0 y0Var = (y0) obj;
                q qVar = ((z0) obj2).w;
                if (qVar == null) {
                    return false;
                }
                return ((Boolean) qVar.a(y0Var)).booleanValue();
            case 1:
                j40 j40Var = (j40) obj2;
                float f = MediaController.x().u0;
                v7 v7Var = j40Var.P1;
                v7Var.e(false, f);
                cke.h(aje.A8, (wie) obj, v7Var);
                j40Var.R0(false);
                r7 r7Var = j40Var.N1;
                r7Var.setDimMenu(0.15f);
                r7Var.U(v7Var, null);
                gj7.h1().edit().putInt("speedhint", -15).apply();
                return true;
            case 2:
                w25 w25Var = (w25) obj2;
                String str = (String) obj;
                w25Var.getClass();
                try {
                    view.performHapticFeedback(0);
                } catch (Throwable unused) {
                }
                m25 m25Var = (m25) w25Var.a.b;
                m25Var.x.e(str);
                if (str.equalsIgnoreCase(m25Var.z)) {
                    m25Var.z = null;
                }
                m25Var.m();
                return true;
            case 3:
                w25 w25Var2 = (w25) obj2;
                t25 t25Var = (t25) obj;
                w25Var2.getClass();
                try {
                    view.performHapticFeedback(0);
                } catch (Throwable unused2) {
                }
                ae3 ae3Var = w25Var2.a;
                long j = t25Var.a;
                m25 m25Var2 = (m25) ae3Var.b;
                lq4 lq4Var = m25Var2.x;
                HashMap b2 = lq4Var.b();
                if (b2.remove(Long.valueOf(j)) != null) {
                    lq4Var.f(b2);
                }
                m25Var2.m();
                return true;
            case 4:
                g16 g16Var = (g16) obj2;
                ((zg3) obj).run();
                if (g16Var.Q) {
                    g16Var.v();
                }
                return true;
            case 5:
                st7 st7Var = (st7) obj2;
                if (nm.g(((tt7) obj).f)) {
                    u41.b0(st7Var).k(false).j();
                }
                return true;
            case 6:
                bf8 bf8Var = (bf8) obj2;
                qkb qkbVar = (qkb) obj;
                id8 id8Var = bf8Var.d3;
                if (id8Var != null) {
                    nm.r(id8Var);
                    bf8Var.d3 = null;
                }
                fna.I(true);
                ym5 ym5Var = bf8Var.l0;
                if (ym5Var != null) {
                    ym5Var.f(true);
                }
                vc9 vc9Var = bf8Var.V2;
                if (vc9Var == null) {
                    vc9 vc9Var2 = new vc9(2, bf8Var.g2, new gw0(bf8Var.f0, (byte) 7), bf8Var.getContext(), LaunchActivity.R());
                    bf8Var.V2 = vc9Var2;
                    vc9Var2.setPadding(0, 0, 0, nm.M(22.0f));
                    bf8Var.addView(bf8Var.V2, bf8Var.getChildCount() - 1, nqh.d(-2, 74.0f, 53, 0.0f, 0.0f, 12.0f, 64.0f));
                    bf8Var.V2.setVisibility(8);
                    bf8Var.V2.setDelegate(new he8(bf8Var));
                    bf8Var.V2.m(null, null, true);
                } else {
                    bf8Var.bringChildToFront(vc9Var);
                    bf8Var.V2.k();
                }
                bf8Var.V2.setFragment(LaunchActivity.R());
                qkbVar.s.dispatchTouchEvent(nm.S());
                bf8Var.Q0(true);
                return true;
            case 7:
                PhotoViewer photoViewer = (PhotoViewer) obj2;
                x73 x73Var = (x73) obj;
                Drawable[] drawableArr = PhotoViewer.i9;
                xa7 xa7Var = photoViewer.V4;
                if (xa7Var == null) {
                    return false;
                }
                if (nm.g(xa7Var.T0)) {
                    new u41(h31.a(photoViewer.I), x73Var).k(false).j();
                }
                return true;
            case 8:
                final ProfileActivity profileActivity = (ProfileActivity) obj2;
                ImageView imageView = (ImageView) obj;
                RectF rectF = ProfileActivity.o7;
                m8 b3 = ef0.b(profileActivity, imageView, profileActivity.a(), profileActivity.j1, profileActivity.D0);
                if (b3 == null) {
                    return false;
                }
                b3.setOnDismissListener(new PopupWindow.OnDismissListener() {
                    @Override
                    public final void onDismiss() {
                        byte b4 = r2;
                        ProfileActivity profileActivity2 = profileActivity;
                        switch (b4) {
                            case 0:
                                RectF rectF2 = ProfileActivity.o7;
                                profileActivity2.d2(0.0f);
                                return;
                            default:
                                RectF rectF3 = ProfileActivity.o7;
                                profileActivity2.d2(0.0f);
                                return;
                        }
                    }
                });
                profileActivity.A0 = imageView;
                profileActivity.d2(0.3f);
                UndoView undoView = profileActivity.P;
                if (undoView != null) {
                    undoView.d(1, true);
                }
                return true;
            case 9:
                final ProfileActivity profileActivity2 = (ProfileActivity) obj2;
                View view2 = (View) obj;
                RectF rectF2 = ProfileActivity.o7;
                m8 b4 = ef0.b(profileActivity2, view2, profileActivity2.a(), profileActivity2.j1, profileActivity2.D0);
                if (b4 == null) {
                    return false;
                }
                b4.setOnDismissListener(new PopupWindow.OnDismissListener() {
                    @Override
                    public final void onDismiss() {
                        byte b42 = r2;
                        ProfileActivity profileActivity22 = profileActivity2;
                        switch (b42) {
                            case 0:
                                RectF rectF22 = ProfileActivity.o7;
                                profileActivity22.d2(0.0f);
                                return;
                            default:
                                RectF rectF3 = ProfileActivity.o7;
                                profileActivity22.d2(0.0f);
                                return;
                        }
                    }
                });
                profileActivity2.A0 = view2;
                profileActivity2.d2(0.3f);
                UndoView undoView2 = profileActivity2.P;
                if (undoView2 != null) {
                    undoView2.d(1, true);
                }
                return true;
            default:
                j9b j9bVar = (j9b) obj2;
                jb6 jb6Var = (jb6) obj;
                k9b k9bVar = j9bVar.d;
                jp4 jp4Var = j9bVar.a;
                if (!jp4Var.c) {
                    return false;
                }
                k9bVar.f();
                ArrayList arrayList = k9bVar.n;
                nh0 nh0Var = k9bVar.c;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ((j9b) arrayList.get(i)).a.setChecked(false);
                    ((j9b) arrayList.get(i)).b.n = false;
                    if (k9bVar.r.c > 0 && i < nh0Var.d.size()) {
                        ((jb6) nh0Var.d.get(i)).n = false;
                    }
                }
                jp4Var.setChecked(true);
                jb6Var.n = true;
                k9bVar.b.z();
                if (k9bVar.r.c > 0) {
                    ((jb6) nh0Var.d.get(j9bVar.c)).n = true;
                    nh0Var.z();
                }
                return true;
        }
    }
}
