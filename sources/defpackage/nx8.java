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
public final class nx8 implements jm0, g55, hrc, fo9, kr9, ap9, eb4, rpc, r4a, j55, hua, lna, rob, u7a, i6a, og8 {
    public final byte a;
    public Object b;

    public nx8(byte b) {
        this.a = b;
        switch (b) {
            case 4:
                return;
            case 21:
                this.b = new ytf((byte) 17);
                return;
            case 24:
                this.b = new SparseArray();
                return;
            default:
                this.b = new aj9((byte) 22);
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
                h = oh0.h(((m9b) this.b).c0);
                break;
            default:
                h = oh0.h(((bsb) this.b).c0);
                break;
        }
        return o40.d(9.66f, h, 0);
    }

    @Override
    public final void C() {
        ((eb4) this.b).C();
    }

    @Override
    public final View C1(int i) {
        return ((sg9) this.b).q(i);
    }

    @Override
    public final int D() {
        switch (this.a) {
            case 19:
                return ((m9b) this.b).d0;
            default:
                return ((bsb) this.b).d0;
        }
    }

    @Override
    public final void E(lr9 lr9Var, View view) {
        wp9 wp9Var = (wp9) this.b;
        v06 K = v06.K(wp9Var, view);
        K.h0 = true;
        wp9Var.getParentActivity();
        wp9Var.getResourceProvider();
        wp9Var.y0 = zr9.b(K, wp9Var, lr9Var, false);
    }

    @Override
    public final jwb E0() {
        switch (this.a) {
            case 8:
                gr9 gr9Var = ((vn9) this.b).P;
                if (gr9Var == null) {
                    return null;
                }
                return gr9Var.a.getTextSelectionHelper();
            default:
                fr9 fr9Var = ((js9) this.b).O;
                if (fr9Var == null) {
                    return null;
                }
                return fr9Var.a.getTextSelectionHelper();
        }
    }

    @Override
    public final void F() {
        wp9 wp9Var = (wp9) this.b;
        int i = 0;
        wp9Var.A0(false, true);
        int i2 = wp9Var.J0;
        if (i2 != 2) {
            i = i2;
        }
        wp9Var.D0(i, true);
    }

    @Override
    public final v06 G(View view) {
        return v06.K((wp9) this.b, view);
    }

    @Override
    public final void H() {
        wp9 wp9Var = (wp9) this.b;
        wp9Var.F0();
        yk3 yk3Var = wp9Var.z0;
        if (yk3Var == null) {
            return;
        }
        yk3Var.setLocked(wp9Var.k0());
    }

    @Override
    public final void I(bp9 bp9Var, int i, int i2) {
        uq9 uq9Var;
        jwb textSelectionHelper;
        wu9 wu9Var = (wu9) this.b;
        if (!wu9Var.H && i != i2 && (uq9Var = wu9Var.F) != null && (textSelectionHelper = uq9Var.a.getTextSelectionHelper()) != null) {
            if (!textSelectionHelper.w() || textSelectionHelper.W != wu9Var) {
                wu9Var.post(new q01(this, bp9Var, i2, textSelectionHelper, i, (byte) 5));
            }
        }
    }

    @Override
    public final void J(float f, float f2, float f3, float f4, Canvas canvas) {
        q19 q19Var = (q19) this.b;
        RectF rectF = q19Var.q;
        k55 k55Var = q19Var.h;
        if (q19Var.b == null) {
            return;
        }
        k55Var.d(q19Var.f);
        rectF.set(f, f2, f3, f4);
        k55Var.a(0.0f, 0.0f, 1.0f, canvas, rectF);
    }

    @Override
    public final float J0() {
        return -1.0f;
    }

    @Override
    public final void K(jr9 jr9Var, View view) {
        wp9 wp9Var = (wp9) this.b;
        v06 K = v06.K(wp9Var, view);
        K.h0 = true;
        wp9Var.y0 = zr9.c(K, wp9Var, wp9Var.getParentActivity(), wp9Var.getResourceProvider(), jr9Var, false);
    }

    @Override
    public final float K0() {
        return -1.0f;
    }

    @Override
    public final int K1() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        xm0 xm0Var = profileActivity.a6;
        return gyb.p1(profileActivity.n2(), xm0Var.a(xm0Var.e));
    }

    @Override
    public final int L(View view) {
        return sg9.y(view) - ((ViewGroup.MarginLayoutParams) ((tg9) view.getLayoutParams())).topMargin;
    }

    @Override
    public final void L0(CharSequence charSequence) {
        switch (this.a) {
            case 8:
                gr9 gr9Var = ((vn9) this.b).P;
                if (gr9Var != null && charSequence != null && charSequence.length() > 0) {
                    gr9Var.a.B4(charSequence.toString());
                    return;
                }
                return;
            default:
                fr9 fr9Var = ((js9) this.b).O;
                if (fr9Var != null && charSequence != null && charSequence.length() > 0) {
                    fr9Var.a.B4(charSequence.toString());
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
            cg4.g(e, true);
        }
    }

    @Override
    public final int O0() {
        sg9 sg9Var = (sg9) this.b;
        return sg9Var.n - sg9Var.B();
    }

    @Override
    public final boolean O1(boolean z) {
        return false;
    }

    public final boolean P() {
        thd thdVar = ((ghd) this.b).d;
        if (thdVar != null && thdVar.f()) {
            return true;
        }
        return false;
    }

    @Override
    public final iwb P0() {
        switch (this.a) {
            case 8:
                return (vn9) this.b;
            default:
                return (js9) this.b;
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
    public final wo6 S0() {
        return null;
    }

    @Override
    public final boolean T1(int i) {
        if (i == ((tna) this.b).r) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean U(bp9 bp9Var) {
        return false;
    }

    @Override
    public final void U0(CharSequence charSequence) {
        uq9 uq9Var = ((wu9) this.b).F;
        if (uq9Var != null && charSequence != null && charSequence.length() > 0) {
            uq9Var.a.B4(charSequence.toString());
        }
    }

    @Override
    public final int U1(View view) {
        return sg9.v(view) + ((ViewGroup.MarginLayoutParams) ((tg9) view.getLayoutParams())).bottomMargin;
    }

    @Override
    public final wl0 V0() {
        switch (this.a) {
            case 8:
                return ((vn9) this.b).a;
            default:
                return ((js9) this.b).a;
        }
    }

    @Override
    public final boolean Y0() {
        switch (this.a) {
            case 8:
                gr9 gr9Var = ((vn9) this.b).P;
                if (gr9Var == null || !gr9Var.a.c5()) {
                    return false;
                }
                return true;
            default:
                fr9 fr9Var = ((js9) this.b).O;
                if (fr9Var == null || !fr9Var.a.c5()) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final boolean a(float f) {
        int[] iArr;
        wp9 wp9Var = (wp9) this.b;
        FrameLayout frameLayout = wp9Var.w0;
        boolean z = false;
        if (frameLayout != null) {
            frameLayout.getLocationOnScreen(new int[2]);
            if (f >= iArr[1]) {
                z = true;
            }
        }
        wp9Var.A0(z, true);
        return z;
    }

    @Override
    public final void b(jv9 jv9Var, String str) {
        wp9 wp9Var = (wp9) this.b;
        b8c b8cVar = wp9Var.A0;
        if (b8cVar == null) {
            b8cVar = new b8c(new wn9(this, (byte) 2), wp9Var.getResourceProvider());
            wp9Var.A0 = b8cVar;
        }
        b8cVar.e(jv9Var, str);
    }

    public final defpackage.en9 c(defpackage.vj2 r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nx8.c(vj2):en9");
    }

    @Override
    public final float c1() {
        return 0.0f;
    }

    @Override
    public final void d(bp9 bp9Var) {
        switch (this.a) {
            case 8:
                gr9 gr9Var = ((vn9) this.b).P;
                if (gr9Var != null) {
                    mr9 mr9Var = gr9Var.a;
                    mr9Var.p4(bp9Var);
                    mr9Var.q3.r(bp9Var, true);
                    return;
                }
                return;
            case 9:
            default:
                uq9 uq9Var = ((wu9) this.b).F;
                if (uq9Var != null) {
                    mr9 mr9Var2 = uq9Var.a;
                    mr9Var2.p4(bp9Var);
                    mr9Var2.q3.r(bp9Var, true);
                    return;
                }
                return;
            case 10:
                fr9 fr9Var = ((js9) this.b).O;
                if (fr9Var != null) {
                    mr9 mr9Var3 = fr9Var.a;
                    mr9Var3.p4(bp9Var);
                    mr9Var3.q3.r(bp9Var, true);
                    return;
                }
                return;
        }
    }

    @Override
    public final void d1(int i, int i2) {
        aq9 aq9Var;
        aq9 aq9Var2;
        switch (this.a) {
            case 8:
                gr9 gr9Var = ((vn9) this.b).P;
                if (gr9Var != null && (aq9Var = gr9Var.a.S3) != null) {
                    aq9Var.f(i, i2);
                    return;
                }
                return;
            default:
                fr9 fr9Var = ((js9) this.b).O;
                if (fr9Var != null && (aq9Var2 = fr9Var.a.S3) != null) {
                    aq9Var2.f(i, i2);
                    return;
                }
                return;
        }
    }

    @Override
    public final long e() {
        return ((ao7) this.b).i0;
    }

    @Override
    public final void f(ArrayList arrayList) {
        mo2 mo2Var = (mo2) this.b;
        try {
            if (!arrayList.isEmpty()) {
                sga sgaVar = (sga) arrayList.get(0);
                if (sgaVar.c != null) {
                    File A = xf4.A(4);
                    mo2Var.f = new File(A, Utilities.b.nextInt() + ".jpg");
                    Point e1 = bm.e1();
                    Bitmap H = ut5.H(sgaVar.c, null, (float) e1.x, (float) e1.y, true);
                    H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream((File) mo2Var.f));
                    ((v6d) mo2Var.e).b((File) mo2Var.f, H, true);
                }
            }
        } catch (Throwable th) {
            cg4.g(th, true);
        }
    }

    @Override
    public final void finish() {
        Point point = bm.q;
        if (point.x > point.y) {
            ((z9c) this.b).w0.finishPreviewFragment();
        }
    }

    public final asc g(Class cls) {
        String str;
        String a;
        uk2 a2 = uh9.a(cls);
        en9 en9Var = (en9) this.b;
        Map map = uk2.b;
        Class cls2 = a2.a;
        cls2.getClass();
        if (cls2.isAnonymousClass() || cls2.isLocalClass()) {
            str = null;
        } else if (cls2.isArray()) {
            Class<?> componentType = cls2.getComponentType();
            if (componentType.isPrimitive() && (a = l7e.a(componentType.getName())) != null) {
                str = a.concat("Array");
            } else {
                str = null;
            }
            if (str == null) {
                str = "kotlin.Array";
            }
        } else {
            String a3 = l7e.a(cls2.getName());
            if (a3 == null) {
                str = cls2.getCanonicalName();
            } else {
                str = a3;
            }
        }
        if (str != null) {
            return en9Var.t(a2, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(str));
        }
        ji6.j("Local and anonymous classes can not be ViewModels");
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
            ((z9c) this.b).w0.movePreviewFragment(f);
        }
    }

    @Override
    public final int h0() {
        return ((sg9) this.b).F();
    }

    @Override
    public final int h1() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        xm0 xm0Var = profileActivity.a6;
        return gyb.p1(profileActivity.n2(), xm0Var.a(xm0Var.b));
    }

    @Override
    public final void i(int i) {
        ((wp9) this.b).r0(74, i);
    }

    @Override
    public final boolean j() {
        if (((j7a) this.b).W.i != null) {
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
        a1c a1cVar = (a1c) this.b;
        a1cVar.n1 = f;
        a1cVar.q1();
    }

    @Override
    public final boolean l() {
        wu9 wu9Var = (wu9) this.b;
        uq9 uq9Var = wu9Var.F;
        if (uq9Var != null && wu9Var.a != null) {
            return uq9Var.a.c5();
        }
        return false;
    }

    @Override
    public final void l1(Editable editable) {
        wu9 wu9Var = (wu9) this.b;
        wl0 wl0Var = wu9Var.a;
        if (wl0Var != null) {
            wl0Var.s = true;
            wl0Var.r = wu9Var.r.r2;
        }
        wu9Var.w();
        uq9 uq9Var = wu9Var.F;
        if (uq9Var != null && wu9Var.a != null) {
            uq9Var.a();
        }
    }

    @Override
    public final void m(int i, int i2, float f, float f2, Matrix matrix) {
        boolean z;
        ao7 ao7Var = (ao7) this.b;
        if (ao7Var.t != null) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            float intrinsicWidth = ao7Var.getIntrinsicWidth();
            float intrinsicHeight = ao7Var.getIntrinsicHeight();
            float max = Math.max(f / intrinsicWidth, f2 / intrinsicHeight);
            float f3 = intrinsicHeight * max;
            float f4 = (f2 - f3) / 2.0f;
            ((ao7) this.b).e(i, i2, f4, intrinsicWidth * max, f4 + f3, matrix);
            return;
        }
        ao7Var.e(i, i2, 0.0f, f, f2, matrix);
    }

    @Override
    public final hcc m0(int i, int i2) {
        hcc m0 = ((eb4) this.b).m0(i, i2);
        if (i2 != 1) {
            return m0;
        }
        return new ws4(m0);
    }

    @Override
    public final void m1() {
        switch (this.a) {
            case 8:
                gr9 gr9Var = ((vn9) this.b).P;
                if (gr9Var != null) {
                    mr9 mr9Var = gr9Var.a;
                    aq9 aq9Var = mr9Var.S3;
                    if (aq9Var != null) {
                        aq9Var.g();
                    }
                    mr9Var.q3.onContentChanged();
                    return;
                }
                return;
            default:
                fr9 fr9Var = ((js9) this.b).O;
                if (fr9Var != null) {
                    mr9 mr9Var2 = fr9Var.a;
                    aq9 aq9Var2 = mr9Var2.S3;
                    if (aq9Var2 != null) {
                        aq9Var2.g();
                    }
                    mr9Var2.q3.onContentChanged();
                    return;
                }
                return;
        }
    }

    @Override
    public final void n() {
        int i;
        wp9 wp9Var = (wp9) this.b;
        ar9 ar9Var = wp9Var.Q.w3;
        if (ar9Var != null && ar9Var.w() && wp9Var.Q.L4()) {
            i = 1;
        } else {
            i = 0;
        }
        wp9Var.D0(i, true);
        wp9Var.E0();
        wp9Var.C0();
    }

    @Override
    public final void n2() {
        switch (this.a) {
            case 8:
                gr9 gr9Var = ((vn9) this.b).P;
                if (gr9Var != null) {
                    gr9Var.a.d4();
                    return;
                }
                return;
            default:
                fr9 fr9Var = ((js9) this.b).O;
                if (fr9Var != null) {
                    fr9Var.a.d4();
                    return;
                }
                return;
        }
    }

    @Override
    public final void o() {
        wp9 wp9Var = (wp9) this.b;
        wp9Var.J0 = wp9Var.L0;
        wp9Var.A0(false, false);
        wp9Var.D0(2, true);
    }

    @Override
    public final void onContentChanged() {
        wp9 wp9Var = (wp9) this.b;
        if (wp9Var.z0 != null) {
            boolean p3 = wp9Var.Q.p3();
            wp9Var.M0 = p3;
            wp9Var.z0.h(p3);
            wp9Var.z0.invalidate();
        }
        yk3 yk3Var = wp9Var.z0;
        if (yk3Var != null) {
            yk3Var.setLocked(wp9Var.k0());
        }
        Runnable runnable = wp9Var.N0;
        bm.r(runnable);
        bm.g3(runnable, 1000L);
    }

    @Override
    public final void p() {
        switch (this.a) {
            case 8:
                vn9 vn9Var = (vn9) this.b;
                gr9 gr9Var = vn9Var.P;
                if (gr9Var != null) {
                    gr9Var.a.a4(vn9Var.a);
                    return;
                }
                return;
            default:
                js9 js9Var = (js9) this.b;
                fr9 fr9Var = js9Var.O;
                if (fr9Var != null) {
                    fr9Var.a.a4(js9Var.a);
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
                m9b m9bVar = (m9b) this.b;
                on0 on0Var = m9bVar.Z;
                if (on0Var != null) {
                    on0Var.a(z, true);
                }
                j75 j75Var = m9bVar.s;
                if (j75Var != null) {
                    j75Var.invalidate();
                    return;
                }
                return;
            default:
                bsb bsbVar = (bsb) this.b;
                on0 on0Var2 = bsbVar.Z;
                if (on0Var2 != null) {
                    on0Var2.a(z, true);
                }
                j75 j75Var2 = bsbVar.s;
                if (j75Var2 != null) {
                    j75Var2.invalidate();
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
        tna tnaVar = (tna) this.b;
        wna wnaVar = tnaVar.L;
        tnaVar.s = i;
        if (tnaVar.w != i) {
            tnaVar.d.clear();
        }
        int i2 = tnaVar.K;
        if (tnaVar.b() == 0 && !tnaVar.e.e() && !tnaVar.J) {
            wnaVar.H1.e(false, true);
        } else {
            wnaVar.o2.b(i2);
        }
        tnaVar.f();
        int i3 = wna.P2;
        wnaVar.y0(true);
    }

    @Override
    public final boolean s0(bp9 bp9Var) {
        return false;
    }

    @Override
    public final wo6 u1() {
        return null;
    }

    @Override
    public final void v(boolean z, float[] fArr) {
        ((j7a) this.b).W.d(z, fArr);
    }

    @Override
    public final void w(ki3 ki3Var) {
        dac dacVar = ((z9c) this.b).w0;
        HashSet hashSet = dac.s1;
        dacVar.R0(ki3Var);
    }

    @Override
    public final void w0(a8a a8aVar) {
        ((eb4) this.b).w0(a8aVar);
    }

    @Override
    public final void x(wl0 wl0Var) {
        wp9 wp9Var = (wp9) this.b;
        if (wl0Var != null && (wl0Var.b instanceof TL_iv.pageBlockMap) && bm.K1(wp9Var)) {
            b32 b32Var = new b32(wp9Var.getParentActivity(), wp9Var, false, false, false, wp9Var.getResourceProvider());
            b32Var.d3 = new wuf((byte) 24);
            b32Var.Q0 = true;
            b32Var.B2.setVisibility(8);
            b32Var.v4 = new hd8(wp9Var, wl0Var, b32Var, (byte) 6);
            b32Var.v0();
            b32Var.show();
        }
    }

    @Override
    public final void z(int i, int i2) {
        aq9 aq9Var;
        wu9 wu9Var = (wu9) this.b;
        uq9 uq9Var = wu9Var.F;
        if (uq9Var != null && wu9Var.a != null && (aq9Var = uq9Var.a.S3) != null) {
            aq9Var.f(i, i2);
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
    public final void F1(bp9 bp9Var) {
    }

    @Override
    public final void l2(ArrayList arrayList) {
    }

    @Override
    public final void y(int i) {
    }

    @Override
    public final void r(bp9 bp9Var, boolean z) {
    }

    public nx8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public nx8(View view) {
        this.a = (byte) 18;
        if (Build.VERSION.SDK_INT >= 30) {
            ?? lv8Var = new lv8(view, (byte) 17);
            lv8Var.c = view;
            this.b = lv8Var;
            return;
        }
        this.b = new lv8(view, (byte) 17);
    }

    public nx8(esc escVar, dsc dscVar) {
        this(escVar, dscVar, v43.b);
        this.a = (byte) 26;
        escVar.getClass();
    }

    public nx8(esc escVar, dsc dscVar, x43 x43Var) {
        this.a = (byte) 26;
        escVar.getClass();
        dscVar.getClass();
        x43Var.getClass();
        this.b = new en9(escVar, dscVar, x43Var);
    }

    public nx8(ht4 ht4Var) {
        this(ht4Var.f(), ht4Var.c(), ht4Var.d());
        this.a = (byte) 26;
        ht4Var.getClass();
    }
}
