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
public final class re2 implements m12, vf7 {
    public long a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object h;

    @Override
    public final boolean G1() {
        System.currentTimeMillis();
        return true;
    }

    @Override
    public final void I0(Object obj) {
        qe2 qe2Var = new qe2(obj, null, true, (byte) 1);
        qe2Var.a2 = (osd) this.c;
        qe2Var.a.a = (wue) this.d;
        qe2Var.u1 = (jt2) this.e;
        qe2Var.p1(this.a);
        qe2Var.N1 = new pe2((s12) this.b, (xh1) this.f, (byte) 1);
        ?? obj2 = new Object();
        obj2.a = true;
        obj2.e = true;
        ((ti1) this.h).showAsSheet(qe2Var, obj2);
    }

    @Override
    public final boolean Z() {
        return false;
    }

    @Override
    public final void a() {
        LaunchActivity launchActivity = (LaunchActivity) this.h;
        if (!launchActivity.isFinishing()) {
            sk.r0((e) c50.g(1, launchActivity.h0), null, rf6.M0(2131748717, null), null);
        }
        try {
            ((b36) this.b).run();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void h() {
        long j = this.a;
        LaunchActivity launchActivity = (LaunchActivity) this.h;
        e eVar = (e) this.d;
        try {
            ((b36) this.b).run();
        } catch (Exception e) {
            qe4.g(e, true);
        }
        if (!launchActivity.isFinishing()) {
            if (((String) this.c) == null || !(eVar instanceof wu1) || ((wu1) eVar).a() != j) {
                if (eVar instanceof wu1) {
                    wu1 wu1Var = (wu1) eVar;
                    if (wu1Var.a() == j && ((Integer) this.e) == null) {
                        pm.F3(5.0f, wu1Var.E0, null);
                        dy0.APP_ERROR.a();
                        xr1 xr1Var = wu1Var.e0;
                        for (int i = 0; i < xr1Var.getChildCount(); i++) {
                            pm.F3(5.0f, xr1Var.getChildAt(i), null);
                        }
                        a actionBar = wu1Var.getActionBar();
                        for (int i2 = 0; i2 < actionBar.getChildCount(); i2++) {
                            pm.F3(5.0f, actionBar.getChildAt(i2), null);
                        }
                    }
                }
                eVar = new wu1((Bundle) this.f);
                ((ActionBarLayout) launchActivity.O()).S(eVar);
            }
            pm.i3(new dd7(this, (String) this.c, this.a, eVar, (byte) 13), 150L);
        }
    }

    @Override
    public final void l1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        s12 s12Var = (s12) this.b;
        try {
            HashMap<Object, Object> selectedPhotos = s12Var.s1.getSelectedPhotos();
            if (!selectedPhotos.isEmpty()) {
                ds6 ds6Var = (ds6) selectedPhotos.values().iterator().next();
                String str = ds6Var.h;
                if (str == null) {
                    str = ds6Var.I;
                }
                if (str != null) {
                    File B = le4.B(4);
                    File file = new File(B, Utilities.b.nextInt() + ".jpg");
                    Point f1 = pm.f1();
                    Bitmap H = sq5.H(str, null, (float) f1.x, (float) f1.y, true);
                    H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream(file));
                    qe2 qe2Var = new qe2(new h5g(file, file, ""), H, false, (byte) 0);
                    qe2Var.a2 = (osd) this.c;
                    qe2Var.a.a = (wue) this.d;
                    qe2Var.u1 = (jt2) this.e;
                    qe2Var.q1(false, false, 0.2f);
                    qe2Var.p1(this.a);
                    qe2Var.N1 = new pe2(s12Var, (xh1) this.f, (byte) 0);
                    ?? obj = new Object();
                    obj.a = true;
                    obj.e = true;
                    ((ti1) this.h).showAsSheet(qe2Var, obj);
                    s12Var.dismiss();
                }
            }
        } catch (Throwable th) {
            qe4.g(th, true);
        }
    }

    @Override
    public final void x(o1 o1Var) {
        o1Var.run();
    }

    @Override
    public final void A0() {
    }

    @Override
    public final void n0() {
    }

    @Override
    public final void V(s8d s8dVar) {
    }

    @Override
    public final void K0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
