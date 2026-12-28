package defpackage;

import android.graphics.Bitmap;
import android.graphics.Point;
import android.os.Bundle;
import android.text.Editable;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class ag2 implements p22, wi7 {
    public long a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object h;

    @Override
    public final void K0(Object obj) {
        zf2 zf2Var = new zf2(obj, null, true, (byte) 1);
        zf2Var.a2 = (ahd) this.c;
        zf2Var.a.a = (wie) this.d;
        zf2Var.u1 = (i75) this.e;
        zf2Var.p1(this.a);
        zf2Var.N1 = new yf2((v22) this.b, (mi1) this.f, (byte) 1);
        ?? obj2 = new Object();
        obj2.a = true;
        obj2.e = true;
        ((jj1) this.h).showAsSheet(zf2Var, obj2);
    }

    @Override
    public final boolean K1() {
        System.currentTimeMillis();
        return true;
    }

    @Override
    public final void a() {
        LaunchActivity launchActivity = (LaunchActivity) this.h;
        if (!launchActivity.isFinishing()) {
            qk.r0((e) h50.g(1, launchActivity.h0), null, ki6.M0(2131748717, null), null);
        }
        try {
            ((j66) this.b).run();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final boolean a0() {
        return false;
    }

    @Override
    public final void k(o1 o1Var) {
        o1Var.run();
    }

    @Override
    public final void p(boolean z) {
        long j = this.a;
        LaunchActivity launchActivity = (LaunchActivity) this.h;
        e eVar = (e) this.d;
        try {
            ((j66) this.b).run();
        } catch (Exception e) {
            tg4.g(e, true);
        }
        if (!launchActivity.isFinishing()) {
            if (((String) this.c) == null || !(eVar instanceof yv1) || ((yv1) eVar).a() != j) {
                if (eVar instanceof yv1) {
                    yv1 yv1Var = (yv1) eVar;
                    if (yv1Var.a() == j && ((Integer) this.e) == null) {
                        nm.F3(5.0f, yv1Var.E0, null);
                        oy0.APP_ERROR.a();
                        rs1 rs1Var = yv1Var.e0;
                        for (int i = 0; i < rs1Var.getChildCount(); i++) {
                            nm.F3(5.0f, rs1Var.getChildAt(i), null);
                        }
                        a actionBar = yv1Var.getActionBar();
                        for (int i2 = 0; i2 < actionBar.getChildCount(); i2++) {
                            nm.F3(5.0f, actionBar.getChildAt(i2), null);
                        }
                    }
                }
                eVar = new yv1((Bundle) this.f);
                ((ActionBarLayout) launchActivity.O()).S(eVar);
            }
            nm.i3(new kg7(this, (String) this.c, this.a, eVar, (byte) 13), 150L);
        }
    }

    @Override
    public final void r1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        v22 v22Var = (v22) this.b;
        try {
            HashMap<Object, Object> selectedPhotos = v22Var.s1.getSelectedPhotos();
            if (!selectedPhotos.isEmpty()) {
                uu6 uu6Var = (uu6) selectedPhotos.values().iterator().next();
                String str = uu6Var.h;
                if (str == null) {
                    str = uu6Var.I;
                }
                if (str != null) {
                    File B = og4.B(4);
                    File file = new File(B, Utilities.b.nextInt() + ".jpg");
                    Point f1 = nm.f1();
                    Bitmap H = xt5.H(str, null, (float) f1.x, (float) f1.y, true);
                    H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream(file));
                    zf2 zf2Var = new zf2(new rtf(file, file, ""), H, false, (byte) 0);
                    zf2Var.a2 = (ahd) this.c;
                    zf2Var.a.a = (wie) this.d;
                    zf2Var.u1 = (i75) this.e;
                    zf2Var.K1 = false;
                    zf2Var.J1 = false;
                    zf2Var.s1 = 0.2f;
                    zf2Var.p1(this.a);
                    zf2Var.N1 = new yf2(v22Var, (mi1) this.f, (byte) 0);
                    ?? obj = new Object();
                    obj.a = true;
                    obj.e = true;
                    ((jj1) this.h).showAsSheet(zf2Var, obj);
                    v22Var.dismiss();
                }
            }
        } catch (Throwable th) {
            tg4.g(th, true);
        }
    }

    @Override
    public final void B0() {
    }

    @Override
    public final void p0() {
    }

    @Override
    public final void W(qzc qzcVar) {
    }

    @Override
    public final void N0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
