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
                ane.h(yle.A8, (ule) obj, v7Var);
                j40Var.R0(false);
                r7 r7Var = j40Var.N1;
                r7Var.setDimMenu(0.15f);
                r7Var.V(v7Var, null);
                mk7.h1().edit().putInt("speedhint", -15).apply();
                return true;
            case 2:
                x25 x25Var = (x25) obj2;
                String str = (String) obj;
                x25Var.getClass();
                try {
                    view.performHapticFeedback(0);
                } catch (Throwable unused) {
                }
                n25 n25Var = (n25) x25Var.a.b;
                n25Var.x.e(str);
                if (str.equalsIgnoreCase(n25Var.z)) {
                    n25Var.z = null;
                }
                n25Var.m();
                return true;
            case 3:
                x25 x25Var2 = (x25) obj2;
                u25 u25Var = (u25) obj;
                x25Var2.getClass();
                try {
                    view.performHapticFeedback(0);
                } catch (Throwable unused2) {
                }
                be3 be3Var = x25Var2.a;
                long j = u25Var.a;
                n25 n25Var2 = (n25) be3Var.b;
                mq4 mq4Var = n25Var2.x;
                HashMap b2 = mq4Var.b();
                if (b2.remove(Long.valueOf(j)) != null) {
                    mq4Var.f(b2);
                }
                n25Var2.m();
                return true;
            case 4:
                h16 h16Var = (h16) obj2;
                ((ah3) obj).run();
                if (h16Var.Q) {
                    h16Var.v();
                }
                return true;
            case 5:
                xu7 xu7Var = (xu7) obj2;
                if (nm.g(((yu7) obj).f)) {
                    v41.b0(xu7Var).k(false).j();
                }
                return true;
            case 6:
                tg8 tg8Var = (tg8) obj2;
                lmb lmbVar = (lmb) obj;
                bf8 bf8Var = tg8Var.d3;
                if (bf8Var != null) {
                    nm.r(bf8Var);
                    tg8Var.d3 = null;
                }
                apa.I(true);
                an5 an5Var = tg8Var.l0;
                if (an5Var != null) {
                    an5Var.f(true);
                }
                ne9 ne9Var = tg8Var.V2;
                if (ne9Var == null) {
                    ne9 ne9Var2 = new ne9(2, tg8Var.g2, new gw0(tg8Var.f0, (byte) 7), tg8Var.getContext(), LaunchActivity.R());
                    tg8Var.V2 = ne9Var2;
                    ne9Var2.setPadding(0, 0, 0, nm.M(22.0f));
                    tg8Var.addView(tg8Var.V2, tg8Var.getChildCount() - 1, euh.d(-2, 74.0f, 53, 0.0f, 0.0f, 12.0f, 64.0f));
                    tg8Var.V2.setVisibility(8);
                    tg8Var.V2.setDelegate(new zf8(tg8Var));
                    tg8Var.V2.m(null, null, true);
                } else {
                    tg8Var.bringChildToFront(ne9Var);
                    tg8Var.V2.k();
                }
                tg8Var.V2.setFragment(LaunchActivity.R());
                lmbVar.s.dispatchTouchEvent(nm.S());
                tg8Var.Q0(true);
                return true;
            case 7:
                PhotoViewer photoViewer = (PhotoViewer) obj2;
                y73 y73Var = (y73) obj;
                Drawable[] drawableArr = PhotoViewer.m9;
                dc7 dc7Var = photoViewer.V4;
                if (dc7Var == null) {
                    return false;
                }
                if (nm.g(dc7Var.T0)) {
                    new v41(i31.a(photoViewer.I), y73Var).k(false).j();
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
                cbb cbbVar = (cbb) obj2;
                nb6 nb6Var = (nb6) obj;
                dbb dbbVar = cbbVar.d;
                kp4 kp4Var = cbbVar.a;
                if (!kp4Var.c) {
                    return false;
                }
                dbbVar.f();
                ArrayList arrayList = dbbVar.n;
                nh0 nh0Var = dbbVar.c;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ((cbb) arrayList.get(i)).a.setChecked(false);
                    ((cbb) arrayList.get(i)).b.n = false;
                    if (dbbVar.r.c > 0 && i < nh0Var.d.size()) {
                        ((nb6) nh0Var.d.get(i)).n = false;
                    }
                }
                kp4Var.setChecked(true);
                nb6Var.n = true;
                dbbVar.b.z();
                if (dbbVar.r.c > 0) {
                    ((nb6) nh0Var.d.get(cbbVar.c)).n = true;
                    nh0Var.z();
                }
                return true;
        }
    }
}
