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
                p30 p30Var = (p30) obj2;
                float f = MediaController.y().r0;
                x7 x7Var = p30Var.M1;
                x7Var.e(false, f);
                hxb.h(jwb.G8, (ewb) obj, x7Var);
                p30Var.Q0(false);
                t7 t7Var = p30Var.K1;
                t7Var.setDimMenu(0.15f);
                t7Var.U(x7Var, null);
                li7.f1().edit().putInt("speedhint", -15).apply();
                return true;
            case 2:
                b15 b15Var = (b15) obj2;
                String str = (String) obj;
                b15Var.getClass();
                try {
                    view.performHapticFeedback(0);
                } catch (Throwable unused) {
                }
                q05 q05Var = (q05) b15Var.a.b;
                q05Var.x.e(str);
                if (str.equalsIgnoreCase(q05Var.z)) {
                    q05Var.z = null;
                }
                q05Var.m();
                return true;
            case 3:
                b15 b15Var2 = (b15) obj2;
                x05 x05Var = (x05) obj;
                b15Var2.getClass();
                try {
                    view.performHapticFeedback(0);
                } catch (Throwable unused2) {
                }
                w64 w64Var = b15Var2.a;
                long j = x05Var.a;
                q05 q05Var2 = (q05) w64Var.b;
                a15 a15Var = q05Var2.x;
                HashMap b2 = a15Var.b();
                if (b2.remove(Long.valueOf(j)) != null) {
                    a15Var.f(b2);
                }
                q05Var2.m();
                return true;
            case 4:
                uz5 uz5Var = (uz5) obj2;
                ((fg3) obj).run();
                if (uz5Var.Q) {
                    uz5Var.v();
                }
                return true;
            case 5:
                ms7 ms7Var = (ms7) obj2;
                if (am.g(((ns7) obj).f)) {
                    m41.b0(ms7Var).k(false).j();
                }
                return true;
            case 6:
                zd8 zd8Var = (zd8) obj2;
                ukb ukbVar = (ukb) obj;
                gc8 gc8Var = zd8Var.Z2;
                if (gc8Var != null) {
                    am.r(gc8Var);
                    zd8Var.Z2 = null;
                }
                uma.G(true);
                xl5 xl5Var = zd8Var.h0;
                if (xl5Var != null) {
                    xl5Var.f(true);
                }
                ec9 ec9Var = zd8Var.R2;
                if (ec9Var == null) {
                    ec9 ec9Var2 = new ec9(2, zd8Var.c2, new yv0(zd8Var.b0, (byte) 7), zd8Var.getContext(), LaunchActivity.Q());
                    zd8Var.R2 = ec9Var2;
                    ec9Var2.setPadding(0, 0, 0, am.M(22.0f));
                    zd8Var.addView(zd8Var.R2, zd8Var.getChildCount() - 1, b1f.d(-2, 74.0f, 53, 0.0f, 0.0f, 12.0f, 64.0f));
                    zd8Var.R2.setVisibility(8);
                    zd8Var.R2.setDelegate(new ed8(zd8Var));
                    zd8Var.R2.m(null, null, true);
                } else {
                    zd8Var.bringChildToFront(ec9Var);
                    zd8Var.R2.k();
                }
                zd8Var.R2.setFragment(LaunchActivity.Q());
                ukbVar.s.dispatchTouchEvent(am.S());
                zd8Var.Q0(true);
                return true;
            case 7:
                PhotoViewer photoViewer = (PhotoViewer) obj2;
                e83 e83Var = (e83) obj;
                Drawable[] drawableArr = PhotoViewer.f9;
                ca7 ca7Var = photoViewer.S4;
                if (ca7Var == null) {
                    return false;
                }
                if (am.g(ca7Var.T0)) {
                    new m41(x21.a(photoViewer.F), e83Var).k(false).j();
                }
                return true;
            case 8:
                final ProfileActivity profileActivity = (ProfileActivity) obj2;
                ImageView imageView = (ImageView) obj;
                RectF rectF = ProfileActivity.s7;
                o8 b3 = ne0.b(profileActivity, imageView, profileActivity.a(), profileActivity.g1, profileActivity.A0);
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
                                RectF rectF2 = ProfileActivity.s7;
                                profileActivity2.W1(0.0f);
                                return;
                            default:
                                RectF rectF3 = ProfileActivity.s7;
                                profileActivity2.W1(0.0f);
                                return;
                        }
                    }
                });
                profileActivity.x0 = imageView;
                profileActivity.W1(0.3f);
                UndoView undoView = profileActivity.M;
                if (undoView != null) {
                    undoView.d(1, true);
                }
                return true;
            case 9:
                final ProfileActivity profileActivity2 = (ProfileActivity) obj2;
                View view2 = (View) obj;
                RectF rectF2 = ProfileActivity.s7;
                o8 b4 = ne0.b(profileActivity2, view2, profileActivity2.a(), profileActivity2.g1, profileActivity2.A0);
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
                                RectF rectF22 = ProfileActivity.s7;
                                profileActivity22.W1(0.0f);
                                return;
                            default:
                                RectF rectF3 = ProfileActivity.s7;
                                profileActivity22.W1(0.0f);
                                return;
                        }
                    }
                });
                profileActivity2.x0 = view2;
                profileActivity2.W1(0.3f);
                UndoView undoView2 = profileActivity2.M;
                if (undoView2 != null) {
                    undoView2.d(1, true);
                }
                return true;
            default:
                l9b l9bVar = (l9b) obj2;
                ga6 ga6Var = (ga6) obj;
                m9b m9bVar = l9bVar.d;
                zn4 zn4Var = l9bVar.a;
                if (!zn4Var.c) {
                    return false;
                }
                m9bVar.f();
                ArrayList arrayList = m9bVar.n;
                xg0 xg0Var = m9bVar.c;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ((l9b) arrayList.get(i)).a.setChecked(false);
                    ((l9b) arrayList.get(i)).b.n = false;
                    if (m9bVar.r.c > 0 && i < xg0Var.d.size()) {
                        ((ga6) xg0Var.d.get(i)).n = false;
                    }
                }
                zn4Var.setChecked(true);
                ga6Var.n = true;
                m9bVar.b.z();
                if (m9bVar.r.c > 0) {
                    ((ga6) xg0Var.d.get(l9bVar.c)).n = true;
                    xg0Var.z();
                }
                return true;
        }
    }
}
