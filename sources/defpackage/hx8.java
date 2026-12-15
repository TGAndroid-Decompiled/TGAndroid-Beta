package defpackage;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.RectF;
import android.os.Build;
import android.text.Editable;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Map;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.StickersActivity;
public final class hx8 implements jm0, b55, vqc, zn9, er9, uo9, bb4, gpc, l4a, e55, bua, fna, fob, o7a, c6a, ig8 {
    public final byte a;
    public Object b;

    public hx8(byte b) {
        this.a = b;
        switch (b) {
            case 4:
                return;
            case 21:
                this.b = new ktf((byte) 17);
                return;
            case 24:
                this.b = new SparseArray();
                return;
            default:
                this.b = new ui9((byte) 22);
                return;
        }
    }

    @Override
    public final int A0() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        xm0 xm0Var = profileActivity.a6;
        return hp2.f(profileActivity.n2(), 352321535, xm0Var.a(xm0Var.d));
    }

    @Override
    public final float B() {
        int h;
        switch (this.a) {
            case 19:
                h = oh0.h(((g9b) this.b).c0);
                break;
            default:
                h = oh0.h(((nrb) this.b).c0);
                break;
        }
        return o40.d(9.66f, h, 0);
    }

    @Override
    public final void C() {
        ((bb4) this.b).C();
    }

    @Override
    public final View C1(int i) {
        return ((mg9) this.b).q(i);
    }

    @Override
    public final int D() {
        switch (this.a) {
            case 19:
                return ((g9b) this.b).d0;
            default:
                return ((nrb) this.b).d0;
        }
    }

    @Override
    public final void E(fr9 fr9Var, View view) {
        pp9 pp9Var = (pp9) this.b;
        q06 K = q06.K(pp9Var, view);
        K.h0 = true;
        pp9Var.getParentActivity();
        pp9Var.getResourceProvider();
        pp9Var.y0 = tr9.b(K, pp9Var, fr9Var, false);
    }

    @Override
    public final yvb E0() {
        switch (this.a) {
            case 8:
                ar9 ar9Var = ((pn9) this.b).P;
                if (ar9Var == null) {
                    return null;
                }
                return ar9Var.a.getTextSelectionHelper();
            default:
                zq9 zq9Var = ((ds9) this.b).O;
                if (zq9Var == null) {
                    return null;
                }
                return zq9Var.a.getTextSelectionHelper();
        }
    }

    @Override
    public final void F() {
        pp9 pp9Var = (pp9) this.b;
        int i = 0;
        pp9Var.A0(false, true);
        int i2 = pp9Var.J0;
        if (i2 != 2) {
            i = i2;
        }
        pp9Var.D0(i, true);
    }

    @Override
    public final q06 G(View view) {
        return q06.K((pp9) this.b, view);
    }

    @Override
    public final void H() {
        pp9 pp9Var = (pp9) this.b;
        pp9Var.F0();
        xk3 xk3Var = pp9Var.z0;
        if (xk3Var == null) {
            return;
        }
        xk3Var.setLocked(pp9Var.k0());
    }

    @Override
    public final void I(vo9 vo9Var, int i, int i2) {
        oq9 oq9Var;
        yvb textSelectionHelper;
        pu9 pu9Var = (pu9) this.b;
        if (!pu9Var.H && i != i2 && (oq9Var = pu9Var.F) != null && (textSelectionHelper = oq9Var.a.getTextSelectionHelper()) != null) {
            if (!textSelectionHelper.w() || textSelectionHelper.W != pu9Var) {
                pu9Var.post(new q01(this, vo9Var, i2, textSelectionHelper, i, (byte) 5));
            }
        }
    }

    @Override
    public final void J(float f, float f2, float f3, float f4, Canvas canvas) {
        k19 k19Var = (k19) this.b;
        RectF rectF = k19Var.q;
        f55 f55Var = k19Var.h;
        if (k19Var.b == null) {
            return;
        }
        f55Var.d(k19Var.f);
        rectF.set(f, f2, f3, f4);
        f55Var.a(0.0f, 0.0f, 1.0f, canvas, rectF);
    }

    @Override
    public final float J0() {
        return -1.0f;
    }

    @Override
    public final void K(dr9 dr9Var, View view) {
        pp9 pp9Var = (pp9) this.b;
        q06 K = q06.K(pp9Var, view);
        K.h0 = true;
        pp9Var.y0 = tr9.c(K, pp9Var, pp9Var.getParentActivity(), pp9Var.getResourceProvider(), dr9Var, false);
    }

    @Override
    public final float K0() {
        return -1.0f;
    }

    @Override
    public final int K1() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        xm0 xm0Var = profileActivity.a6;
        return vxb.p1(profileActivity.n2(), xm0Var.a(xm0Var.e));
    }

    @Override
    public final int L(View view) {
        return mg9.y(view) - ((ViewGroup.MarginLayoutParams) ((ng9) view.getLayoutParams())).topMargin;
    }

    @Override
    public final void L0(CharSequence charSequence) {
        switch (this.a) {
            case 8:
                ar9 ar9Var = ((pn9) this.b).P;
                if (ar9Var != null && charSequence != null && charSequence.length() > 0) {
                    ar9Var.a.B4(charSequence.toString());
                    return;
                }
                return;
            default:
                zq9 zq9Var = ((ds9) this.b).O;
                if (zq9Var != null && charSequence != null && charSequence.length() > 0) {
                    zq9Var.a.B4(charSequence.toString());
                    return;
                }
                return;
        }
    }

    @Override
    public final int M() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        xm0 xm0Var = profileActivity.a6;
        return hp2.f(profileActivity.n2(), 553648127, xm0Var.a(xm0Var.c));
    }

    @Override
    public final void N() {
        try {
            Intent intent = new Intent("android.intent.action.PICK");
            intent.setType("image/*");
            ((Activity) ((mo2) this.b).c).startActivityForResult(intent, 11);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final int O0() {
        mg9 mg9Var = (mg9) this.b;
        return mg9Var.n - mg9Var.B();
    }

    @Override
    public final boolean O1(boolean z) {
        return false;
    }

    public final boolean P() {
        ghd ghdVar = ((tgd) this.b).d;
        if (ghdVar != null && ghdVar.f()) {
            return true;
        }
        return false;
    }

    @Override
    public final xvb P0() {
        switch (this.a) {
            case 8:
                return (pn9) this.b;
            default:
                return (ds9) this.b;
        }
    }

    public final void Q(int i) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        View childAt = recyclerView.getChildAt(i);
        if (childAt != null) {
            recyclerView.t(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeViewAt(i);
    }

    @Override
    public final void S() {
        ((StickersActivity) this.b).f0();
    }

    @Override
    public final ro6 S0() {
        return null;
    }

    @Override
    public final boolean T1(int i) {
        if (i == ((nna) this.b).r) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean U(vo9 vo9Var) {
        return false;
    }

    @Override
    public final void U0(CharSequence charSequence) {
        oq9 oq9Var = ((pu9) this.b).F;
        if (oq9Var != null && charSequence != null && charSequence.length() > 0) {
            oq9Var.a.B4(charSequence.toString());
        }
    }

    @Override
    public final int U1(View view) {
        return mg9.v(view) + ((ViewGroup.MarginLayoutParams) ((ng9) view.getLayoutParams())).bottomMargin;
    }

    @Override
    public final wl0 V0() {
        switch (this.a) {
            case 8:
                return ((pn9) this.b).a;
            default:
                return ((ds9) this.b).a;
        }
    }

    @Override
    public final boolean Y0() {
        switch (this.a) {
            case 8:
                ar9 ar9Var = ((pn9) this.b).P;
                if (ar9Var == null || !ar9Var.a.c5()) {
                    return false;
                }
                return true;
            default:
                zq9 zq9Var = ((ds9) this.b).O;
                if (zq9Var == null || !zq9Var.a.c5()) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final boolean a(float f) {
        int[] iArr;
        pp9 pp9Var = (pp9) this.b;
        FrameLayout frameLayout = pp9Var.w0;
        boolean z = false;
        if (frameLayout != null) {
            frameLayout.getLocationOnScreen(new int[2]);
            if (f >= iArr[1]) {
                z = true;
            }
        }
        pp9Var.A0(z, true);
        return z;
    }

    @Override
    public final void b(cv9 cv9Var, String str) {
        pp9 pp9Var = (pp9) this.b;
        q7c q7cVar = pp9Var.A0;
        if (q7cVar == null) {
            q7cVar = new q7c(new qn9(this, (byte) 2), pp9Var.getResourceProvider());
            pp9Var.A0 = q7cVar;
        }
        q7cVar.e(cv9Var, str);
    }

    public final defpackage.ym9 c(defpackage.vj2 r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hx8.c(vj2):ym9");
    }

    @Override
    public final float c1() {
        return 0.0f;
    }

    @Override
    public final void d(vo9 vo9Var) {
        switch (this.a) {
            case 8:
                ar9 ar9Var = ((pn9) this.b).P;
                if (ar9Var != null) {
                    gr9 gr9Var = ar9Var.a;
                    gr9Var.p4(vo9Var);
                    gr9Var.q3.r(vo9Var, true);
                    return;
                }
                return;
            case 9:
            default:
                oq9 oq9Var = ((pu9) this.b).F;
                if (oq9Var != null) {
                    gr9 gr9Var2 = oq9Var.a;
                    gr9Var2.p4(vo9Var);
                    gr9Var2.q3.r(vo9Var, true);
                    return;
                }
                return;
            case 10:
                zq9 zq9Var = ((ds9) this.b).O;
                if (zq9Var != null) {
                    gr9 gr9Var3 = zq9Var.a;
                    gr9Var3.p4(vo9Var);
                    gr9Var3.q3.r(vo9Var, true);
                    return;
                }
                return;
        }
    }

    @Override
    public final void d1(int i, int i2) {
        tp9 tp9Var;
        tp9 tp9Var2;
        switch (this.a) {
            case 8:
                ar9 ar9Var = ((pn9) this.b).P;
                if (ar9Var != null && (tp9Var = ar9Var.a.S3) != null) {
                    tp9Var.f(i, i2);
                    return;
                }
                return;
            default:
                zq9 zq9Var = ((ds9) this.b).O;
                if (zq9Var != null && (tp9Var2 = zq9Var.a.S3) != null) {
                    tp9Var2.f(i, i2);
                    return;
                }
                return;
        }
    }

    @Override
    public final long e() {
        return ((un7) this.b).i0;
    }

    @Override
    public final void f(ArrayList arrayList) {
        mo2 mo2Var = (mo2) this.b;
        try {
            if (!arrayList.isEmpty()) {
                mga mgaVar = (mga) arrayList.get(0);
                if (mgaVar.c != null) {
                    File A = uf4.A(4);
                    mo2Var.f = new File(A, Utilities.b.nextInt() + ".jpg");
                    Point e1 = bm.e1();
                    Bitmap H = pt5.H(mgaVar.c, null, (float) e1.x, (float) e1.y, true);
                    H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream((File) mo2Var.f));
                    ((h6d) mo2Var.e).b((File) mo2Var.f, H, true);
                }
            }
        } catch (Throwable th) {
            zf4.g(th, true);
        }
    }

    @Override
    public final void finish() {
        Point point = bm.q;
        if (point.x > point.y) {
            ((o9c) this.b).w0.finishPreviewFragment();
        }
    }

    public final orc g(Class cls) {
        String str;
        String a;
        uk2 a2 = oh9.a(cls);
        ym9 ym9Var = (ym9) this.b;
        Map map = uk2.b;
        Class cls2 = a2.a;
        cls2.getClass();
        if (cls2.isAnonymousClass() || cls2.isLocalClass()) {
            str = null;
        } else if (cls2.isArray()) {
            Class<?> componentType = cls2.getComponentType();
            if (componentType.isPrimitive() && (a = x6e.a(componentType.getName())) != null) {
                str = a.concat("Array");
            } else {
                str = null;
            }
            if (str == null) {
                str = "kotlin.Array";
            }
        } else {
            String a3 = x6e.a(cls2.getName());
            if (a3 == null) {
                str = cls2.getCanonicalName();
            } else {
                str = a3;
            }
        }
        if (str != null) {
            return ym9Var.t(a2, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(str));
        }
        ei6.j("Local and anonymous classes can not be ViewModels");
        return null;
    }

    @Override
    public final int g1() {
        return 0;
    }

    @Override
    public final CharSequence getContentDescription() {
        return null;
    }

    @Override
    public final void h(float f) {
        Point point = bm.q;
        if (point.x > point.y) {
            ((o9c) this.b).w0.movePreviewFragment(f);
        }
    }

    @Override
    public final int h0() {
        return ((mg9) this.b).F();
    }

    @Override
    public final int h1() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        xm0 xm0Var = profileActivity.a6;
        return vxb.p1(profileActivity.n2(), xm0Var.a(xm0Var.b));
    }

    @Override
    public final void i(int i) {
        ((pp9) this.b).r0(74, i);
    }

    @Override
    public final boolean j() {
        if (((d7a) this.b).W.i != null) {
            return true;
        }
        return false;
    }

    @Override
    public final int j0() {
        return 0;
    }

    @Override
    public final void k(boolean z, float f) {
        p0c p0cVar = (p0c) this.b;
        p0cVar.n1 = f;
        p0cVar.q1();
    }

    @Override
    public final boolean l() {
        pu9 pu9Var = (pu9) this.b;
        oq9 oq9Var = pu9Var.F;
        if (oq9Var != null && pu9Var.a != null) {
            return oq9Var.a.c5();
        }
        return false;
    }

    @Override
    public final void l1(Editable editable) {
        pu9 pu9Var = (pu9) this.b;
        wl0 wl0Var = pu9Var.a;
        if (wl0Var != null) {
            wl0Var.s = true;
            wl0Var.r = pu9Var.r.r2;
        }
        pu9Var.w();
        oq9 oq9Var = pu9Var.F;
        if (oq9Var != null && pu9Var.a != null) {
            oq9Var.a();
        }
    }

    @Override
    public final void m(int i, int i2, float f, float f2, Matrix matrix) {
        boolean z;
        un7 un7Var = (un7) this.b;
        if (un7Var.t != null) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            float intrinsicWidth = un7Var.getIntrinsicWidth();
            float intrinsicHeight = un7Var.getIntrinsicHeight();
            float max = Math.max(f / intrinsicWidth, f2 / intrinsicHeight);
            float f3 = intrinsicHeight * max;
            float f4 = (f2 - f3) / 2.0f;
            ((un7) this.b).e(i, i2, f4, intrinsicWidth * max, f4 + f3, matrix);
            return;
        }
        un7Var.e(i, i2, 0.0f, f, f2, matrix);
    }

    @Override
    public final wbc m0(int i, int i2) {
        wbc m0 = ((bb4) this.b).m0(i, i2);
        if (i2 != 1) {
            return m0;
        }
        return new ts4(m0);
    }

    @Override
    public final void m1() {
        switch (this.a) {
            case 8:
                ar9 ar9Var = ((pn9) this.b).P;
                if (ar9Var != null) {
                    gr9 gr9Var = ar9Var.a;
                    tp9 tp9Var = gr9Var.S3;
                    if (tp9Var != null) {
                        tp9Var.g();
                    }
                    gr9Var.q3.onContentChanged();
                    return;
                }
                return;
            default:
                zq9 zq9Var = ((ds9) this.b).O;
                if (zq9Var != null) {
                    gr9 gr9Var2 = zq9Var.a;
                    tp9 tp9Var2 = gr9Var2.S3;
                    if (tp9Var2 != null) {
                        tp9Var2.g();
                    }
                    gr9Var2.q3.onContentChanged();
                    return;
                }
                return;
        }
    }

    @Override
    public final void n() {
        int i;
        pp9 pp9Var = (pp9) this.b;
        uq9 uq9Var = pp9Var.Q.w3;
        if (uq9Var != null && uq9Var.w() && pp9Var.Q.L4()) {
            i = 1;
        } else {
            i = 0;
        }
        pp9Var.D0(i, true);
        pp9Var.E0();
        pp9Var.C0();
    }

    @Override
    public final void n2() {
        switch (this.a) {
            case 8:
                ar9 ar9Var = ((pn9) this.b).P;
                if (ar9Var != null) {
                    ar9Var.a.d4();
                    return;
                }
                return;
            default:
                zq9 zq9Var = ((ds9) this.b).O;
                if (zq9Var != null) {
                    zq9Var.a.d4();
                    return;
                }
                return;
        }
    }

    @Override
    public final void o() {
        pp9 pp9Var = (pp9) this.b;
        pp9Var.J0 = pp9Var.L0;
        pp9Var.A0(false, false);
        pp9Var.D0(2, true);
    }

    @Override
    public final void onContentChanged() {
        pp9 pp9Var = (pp9) this.b;
        if (pp9Var.z0 != null) {
            boolean p3 = pp9Var.Q.p3();
            pp9Var.M0 = p3;
            pp9Var.z0.h(p3);
            pp9Var.z0.invalidate();
        }
        xk3 xk3Var = pp9Var.z0;
        if (xk3Var != null) {
            xk3Var.setLocked(pp9Var.k0());
        }
        Runnable runnable = pp9Var.N0;
        bm.r(runnable);
        bm.g3(runnable, 1000L);
    }

    @Override
    public final void p() {
        switch (this.a) {
            case 8:
                pn9 pn9Var = (pn9) this.b;
                ar9 ar9Var = pn9Var.P;
                if (ar9Var != null) {
                    ar9Var.a.a4(pn9Var.a);
                    return;
                }
                return;
            default:
                ds9 ds9Var = (ds9) this.b;
                zq9 zq9Var = ds9Var.O;
                if (zq9Var != null) {
                    zq9Var.a.a4(ds9Var.a);
                    return;
                }
                return;
        }
    }

    @Override
    public final int p0() {
        return 0;
    }

    @Override
    public final void q(boolean z) {
        switch (this.a) {
            case 19:
                g9b g9bVar = (g9b) this.b;
                on0 on0Var = g9bVar.Z;
                if (on0Var != null) {
                    on0Var.a(z, true);
                }
                e75 e75Var = g9bVar.s;
                if (e75Var != null) {
                    e75Var.invalidate();
                    return;
                }
                return;
            default:
                nrb nrbVar = (nrb) this.b;
                on0 on0Var2 = nrbVar.Z;
                if (on0Var2 != null) {
                    on0Var2.a(z, true);
                }
                e75 e75Var2 = nrbVar.s;
                if (e75Var2 != null) {
                    e75Var2.invalidate();
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean q0() {
        ((StickersActivity) this.b).f0();
        return true;
    }

    @Override
    public final void s(int i) {
        nna nnaVar = (nna) this.b;
        qna qnaVar = nnaVar.L;
        nnaVar.s = i;
        if (nnaVar.w != i) {
            nnaVar.d.clear();
        }
        int i2 = nnaVar.K;
        if (nnaVar.b() == 0 && !nnaVar.e.e() && !nnaVar.J) {
            qnaVar.H1.e(false, true);
        } else {
            qnaVar.o2.b(i2);
        }
        nnaVar.f();
        int i3 = qna.P2;
        qnaVar.y0(true);
    }

    @Override
    public final boolean s0(vo9 vo9Var) {
        return false;
    }

    @Override
    public final ro6 u1() {
        return null;
    }

    @Override
    public final void v(boolean z, float[] fArr) {
        ((d7a) this.b).W.d(z, fArr);
    }

    @Override
    public final void w(wl0 wl0Var) {
        pp9 pp9Var = (pp9) this.b;
        if (wl0Var != null && (wl0Var.b instanceof TL_iv.pageBlockMap) && bm.K1(pp9Var)) {
            b32 b32Var = new b32(pp9Var.getParentActivity(), pp9Var, false, false, false, pp9Var.getResourceProvider());
            b32Var.d3 = new iuf((byte) 24);
            b32Var.Q0 = true;
            b32Var.B2.setVisibility(8);
            b32Var.v4 = new bd8(pp9Var, wl0Var, b32Var, (byte) 6);
            b32Var.v0();
            b32Var.show();
        }
    }

    @Override
    public final void w0(u7a u7aVar) {
        ((bb4) this.b).w0(u7aVar);
    }

    @Override
    public final void y(ji3 ji3Var) {
        s9c s9cVar = ((o9c) this.b).w0;
        HashSet hashSet = s9c.s1;
        s9cVar.R0(ji3Var);
    }

    @Override
    public final void z(int i, int i2) {
        tp9 tp9Var;
        pu9 pu9Var = (pu9) this.b;
        oq9 oq9Var = pu9Var.F;
        if (oq9Var != null && pu9Var.a != null && (tp9Var = oq9Var.a.S3) != null) {
            tp9Var.f(i, i2);
        }
    }

    @Override
    public final void A() {
    }

    @Override
    public final void u() {
    }

    @Override
    public final void v0() {
    }

    @Override
    public final void F1(vo9 vo9Var) {
    }

    @Override
    public final void l2(ArrayList arrayList) {
    }

    @Override
    public final void x(int i) {
    }

    @Override
    public final void r(vo9 vo9Var, boolean z) {
    }

    public hx8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public hx8(View view) {
        this.a = (byte) 18;
        if (Build.VERSION.SDK_INT >= 30) {
            ?? fv8Var = new fv8(view, (byte) 17);
            fv8Var.c = view;
            this.b = fv8Var;
            return;
        }
        this.b = new fv8(view, (byte) 17);
    }

    public hx8(src srcVar, rrc rrcVar) {
        this(srcVar, rrcVar, v43.b);
        this.a = (byte) 26;
        srcVar.getClass();
    }

    public hx8(src srcVar, rrc rrcVar, x43 x43Var) {
        this.a = (byte) 26;
        srcVar.getClass();
        rrcVar.getClass();
        x43Var.getClass();
        this.b = new ym9(srcVar, rrcVar, x43Var);
    }

    public hx8(et4 et4Var) {
        this(et4Var.f(), et4Var.c(), et4Var.d());
        this.a = (byte) 26;
        et4Var.getClass();
    }
}
