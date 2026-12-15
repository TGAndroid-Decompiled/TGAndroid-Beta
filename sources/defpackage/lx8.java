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
public final class lx8 implements jm0, e55, frc, do9, ir9, yo9, eb4, ppc, p4a, h55, fua, jna, pob, s7a, g6a, mg8 {
    public final byte a;
    public Object b;

    public lx8(byte b) {
        this.a = b;
        switch (b) {
            case 4:
                return;
            case 21:
                this.b = new wtf((byte) 17);
                return;
            case 24:
                this.b = new SparseArray();
                return;
            default:
                this.b = new yi9((byte) 22);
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
                h = oh0.h(((k9b) this.b).c0);
                break;
            default:
                h = oh0.h(((yrb) this.b).c0);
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
        return ((qg9) this.b).q(i);
    }

    @Override
    public final int D() {
        switch (this.a) {
            case 19:
                return ((k9b) this.b).d0;
            default:
                return ((yrb) this.b).d0;
        }
    }

    @Override
    public final void E(jr9 jr9Var, View view) {
        up9 up9Var = (up9) this.b;
        t06 K = t06.K(up9Var, view);
        K.h0 = true;
        up9Var.getParentActivity();
        up9Var.getResourceProvider();
        up9Var.y0 = xr9.b(K, up9Var, jr9Var, false);
    }

    @Override
    public final hwb E0() {
        switch (this.a) {
            case 8:
                er9 er9Var = ((tn9) this.b).P;
                if (er9Var == null) {
                    return null;
                }
                return er9Var.a.getTextSelectionHelper();
            default:
                dr9 dr9Var = ((hs9) this.b).O;
                if (dr9Var == null) {
                    return null;
                }
                return dr9Var.a.getTextSelectionHelper();
        }
    }

    @Override
    public final void F() {
        up9 up9Var = (up9) this.b;
        int i = 0;
        up9Var.A0(false, true);
        int i2 = up9Var.J0;
        if (i2 != 2) {
            i = i2;
        }
        up9Var.D0(i, true);
    }

    @Override
    public final t06 G(View view) {
        return t06.K((up9) this.b, view);
    }

    @Override
    public final void H() {
        up9 up9Var = (up9) this.b;
        up9Var.F0();
        yk3 yk3Var = up9Var.z0;
        if (yk3Var == null) {
            return;
        }
        yk3Var.setLocked(up9Var.k0());
    }

    @Override
    public final void I(zo9 zo9Var, int i, int i2) {
        sq9 sq9Var;
        hwb textSelectionHelper;
        tu9 tu9Var = (tu9) this.b;
        if (!tu9Var.H && i != i2 && (sq9Var = tu9Var.F) != null && (textSelectionHelper = sq9Var.a.getTextSelectionHelper()) != null) {
            if (!textSelectionHelper.w() || textSelectionHelper.W != tu9Var) {
                tu9Var.post(new q01(this, zo9Var, i2, textSelectionHelper, i, (byte) 5));
            }
        }
    }

    @Override
    public final void J(float f, float f2, float f3, float f4, Canvas canvas) {
        o19 o19Var = (o19) this.b;
        RectF rectF = o19Var.q;
        i55 i55Var = o19Var.h;
        if (o19Var.b == null) {
            return;
        }
        i55Var.d(o19Var.f);
        rectF.set(f, f2, f3, f4);
        i55Var.a(0.0f, 0.0f, 1.0f, canvas, rectF);
    }

    @Override
    public final float J0() {
        return -1.0f;
    }

    @Override
    public final void K(hr9 hr9Var, View view) {
        up9 up9Var = (up9) this.b;
        t06 K = t06.K(up9Var, view);
        K.h0 = true;
        up9Var.y0 = xr9.c(K, up9Var, up9Var.getParentActivity(), up9Var.getResourceProvider(), hr9Var, false);
    }

    @Override
    public final float K0() {
        return -1.0f;
    }

    @Override
    public final int K1() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        xm0 xm0Var = profileActivity.a6;
        return eyb.p1(profileActivity.n2(), xm0Var.a(xm0Var.e));
    }

    @Override
    public final int L(View view) {
        return qg9.y(view) - ((ViewGroup.MarginLayoutParams) ((rg9) view.getLayoutParams())).topMargin;
    }

    @Override
    public final void L0(CharSequence charSequence) {
        switch (this.a) {
            case 8:
                er9 er9Var = ((tn9) this.b).P;
                if (er9Var != null && charSequence != null && charSequence.length() > 0) {
                    er9Var.a.B4(charSequence.toString());
                    return;
                }
                return;
            default:
                dr9 dr9Var = ((hs9) this.b).O;
                if (dr9Var != null && charSequence != null && charSequence.length() > 0) {
                    dr9Var.a.B4(charSequence.toString());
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
        qg9 qg9Var = (qg9) this.b;
        return qg9Var.n - qg9Var.B();
    }

    @Override
    public final boolean O1(boolean z) {
        return false;
    }

    public final boolean P() {
        rhd rhdVar = ((ehd) this.b).d;
        if (rhdVar != null && rhdVar.f()) {
            return true;
        }
        return false;
    }

    @Override
    public final gwb P0() {
        switch (this.a) {
            case 8:
                return (tn9) this.b;
            default:
                return (hs9) this.b;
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
    public final uo6 S0() {
        return null;
    }

    @Override
    public final boolean T1(int i) {
        if (i == ((rna) this.b).r) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean U(zo9 zo9Var) {
        return false;
    }

    @Override
    public final void U0(CharSequence charSequence) {
        sq9 sq9Var = ((tu9) this.b).F;
        if (sq9Var != null && charSequence != null && charSequence.length() > 0) {
            sq9Var.a.B4(charSequence.toString());
        }
    }

    @Override
    public final int U1(View view) {
        return qg9.v(view) + ((ViewGroup.MarginLayoutParams) ((rg9) view.getLayoutParams())).bottomMargin;
    }

    @Override
    public final wl0 V0() {
        switch (this.a) {
            case 8:
                return ((tn9) this.b).a;
            default:
                return ((hs9) this.b).a;
        }
    }

    @Override
    public final boolean Y0() {
        switch (this.a) {
            case 8:
                er9 er9Var = ((tn9) this.b).P;
                if (er9Var == null || !er9Var.a.c5()) {
                    return false;
                }
                return true;
            default:
                dr9 dr9Var = ((hs9) this.b).O;
                if (dr9Var == null || !dr9Var.a.c5()) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final boolean a(float f) {
        int[] iArr;
        up9 up9Var = (up9) this.b;
        FrameLayout frameLayout = up9Var.w0;
        boolean z = false;
        if (frameLayout != null) {
            frameLayout.getLocationOnScreen(new int[2]);
            if (f >= iArr[1]) {
                z = true;
            }
        }
        up9Var.A0(z, true);
        return z;
    }

    @Override
    public final void b(gv9 gv9Var, String str) {
        up9 up9Var = (up9) this.b;
        z7c z7cVar = up9Var.A0;
        if (z7cVar == null) {
            z7cVar = new z7c(new un9(this, (byte) 2), up9Var.getResourceProvider());
            up9Var.A0 = z7cVar;
        }
        z7cVar.e(gv9Var, str);
    }

    public final defpackage.cn9 c(defpackage.vj2 r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lx8.c(vj2):cn9");
    }

    @Override
    public final float c1() {
        return 0.0f;
    }

    @Override
    public final void d(zo9 zo9Var) {
        switch (this.a) {
            case 8:
                er9 er9Var = ((tn9) this.b).P;
                if (er9Var != null) {
                    kr9 kr9Var = er9Var.a;
                    kr9Var.p4(zo9Var);
                    kr9Var.q3.r(zo9Var, true);
                    return;
                }
                return;
            case 9:
            default:
                sq9 sq9Var = ((tu9) this.b).F;
                if (sq9Var != null) {
                    kr9 kr9Var2 = sq9Var.a;
                    kr9Var2.p4(zo9Var);
                    kr9Var2.q3.r(zo9Var, true);
                    return;
                }
                return;
            case 10:
                dr9 dr9Var = ((hs9) this.b).O;
                if (dr9Var != null) {
                    kr9 kr9Var3 = dr9Var.a;
                    kr9Var3.p4(zo9Var);
                    kr9Var3.q3.r(zo9Var, true);
                    return;
                }
                return;
        }
    }

    @Override
    public final void d1(int i, int i2) {
        yp9 yp9Var;
        yp9 yp9Var2;
        switch (this.a) {
            case 8:
                er9 er9Var = ((tn9) this.b).P;
                if (er9Var != null && (yp9Var = er9Var.a.S3) != null) {
                    yp9Var.f(i, i2);
                    return;
                }
                return;
            default:
                dr9 dr9Var = ((hs9) this.b).O;
                if (dr9Var != null && (yp9Var2 = dr9Var.a.S3) != null) {
                    yp9Var2.f(i, i2);
                    return;
                }
                return;
        }
    }

    @Override
    public final long e() {
        return ((yn7) this.b).i0;
    }

    @Override
    public final void f(ArrayList arrayList) {
        mo2 mo2Var = (mo2) this.b;
        try {
            if (!arrayList.isEmpty()) {
                qga qgaVar = (qga) arrayList.get(0);
                if (qgaVar.c != null) {
                    File A = xf4.A(4);
                    mo2Var.f = new File(A, Utilities.b.nextInt() + ".jpg");
                    Point e1 = bm.e1();
                    Bitmap H = st5.H(qgaVar.c, null, (float) e1.x, (float) e1.y, true);
                    H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream((File) mo2Var.f));
                    ((t6d) mo2Var.e).b((File) mo2Var.f, H, true);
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
            ((x9c) this.b).w0.finishPreviewFragment();
        }
    }

    public final yrc g(Class cls) {
        String str;
        String a;
        uk2 a2 = sh9.a(cls);
        cn9 cn9Var = (cn9) this.b;
        Map map = uk2.b;
        Class cls2 = a2.a;
        cls2.getClass();
        if (cls2.isAnonymousClass() || cls2.isLocalClass()) {
            str = null;
        } else if (cls2.isArray()) {
            Class<?> componentType = cls2.getComponentType();
            if (componentType.isPrimitive() && (a = j7e.a(componentType.getName())) != null) {
                str = a.concat("Array");
            } else {
                str = null;
            }
            if (str == null) {
                str = "kotlin.Array";
            }
        } else {
            String a3 = j7e.a(cls2.getName());
            if (a3 == null) {
                str = cls2.getCanonicalName();
            } else {
                str = a3;
            }
        }
        if (str != null) {
            return cn9Var.t(a2, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(str));
        }
        hi6.j("Local and anonymous classes can not be ViewModels");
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
            ((x9c) this.b).w0.movePreviewFragment(f);
        }
    }

    @Override
    public final int h0() {
        return ((qg9) this.b).F();
    }

    @Override
    public final int h1() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        xm0 xm0Var = profileActivity.a6;
        return eyb.p1(profileActivity.n2(), xm0Var.a(xm0Var.b));
    }

    @Override
    public final void i(int i) {
        ((up9) this.b).r0(74, i);
    }

    @Override
    public final boolean j() {
        if (((h7a) this.b).W.i != null) {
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
        y0c y0cVar = (y0c) this.b;
        y0cVar.n1 = f;
        y0cVar.q1();
    }

    @Override
    public final boolean l() {
        tu9 tu9Var = (tu9) this.b;
        sq9 sq9Var = tu9Var.F;
        if (sq9Var != null && tu9Var.a != null) {
            return sq9Var.a.c5();
        }
        return false;
    }

    @Override
    public final void l1(Editable editable) {
        tu9 tu9Var = (tu9) this.b;
        wl0 wl0Var = tu9Var.a;
        if (wl0Var != null) {
            wl0Var.s = true;
            wl0Var.r = tu9Var.r.r2;
        }
        tu9Var.w();
        sq9 sq9Var = tu9Var.F;
        if (sq9Var != null && tu9Var.a != null) {
            sq9Var.a();
        }
    }

    @Override
    public final void m(int i, int i2, float f, float f2, Matrix matrix) {
        boolean z;
        yn7 yn7Var = (yn7) this.b;
        if (yn7Var.t != null) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            float intrinsicWidth = yn7Var.getIntrinsicWidth();
            float intrinsicHeight = yn7Var.getIntrinsicHeight();
            float max = Math.max(f / intrinsicWidth, f2 / intrinsicHeight);
            float f3 = intrinsicHeight * max;
            float f4 = (f2 - f3) / 2.0f;
            ((yn7) this.b).e(i, i2, f4, intrinsicWidth * max, f4 + f3, matrix);
            return;
        }
        yn7Var.e(i, i2, 0.0f, f, f2, matrix);
    }

    @Override
    public final fcc m0(int i, int i2) {
        fcc m0 = ((eb4) this.b).m0(i, i2);
        if (i2 != 1) {
            return m0;
        }
        return new ws4(m0);
    }

    @Override
    public final void m1() {
        switch (this.a) {
            case 8:
                er9 er9Var = ((tn9) this.b).P;
                if (er9Var != null) {
                    kr9 kr9Var = er9Var.a;
                    yp9 yp9Var = kr9Var.S3;
                    if (yp9Var != null) {
                        yp9Var.g();
                    }
                    kr9Var.q3.onContentChanged();
                    return;
                }
                return;
            default:
                dr9 dr9Var = ((hs9) this.b).O;
                if (dr9Var != null) {
                    kr9 kr9Var2 = dr9Var.a;
                    yp9 yp9Var2 = kr9Var2.S3;
                    if (yp9Var2 != null) {
                        yp9Var2.g();
                    }
                    kr9Var2.q3.onContentChanged();
                    return;
                }
                return;
        }
    }

    @Override
    public final void n() {
        int i;
        up9 up9Var = (up9) this.b;
        yq9 yq9Var = up9Var.Q.w3;
        if (yq9Var != null && yq9Var.w() && up9Var.Q.L4()) {
            i = 1;
        } else {
            i = 0;
        }
        up9Var.D0(i, true);
        up9Var.E0();
        up9Var.C0();
    }

    @Override
    public final void n2() {
        switch (this.a) {
            case 8:
                er9 er9Var = ((tn9) this.b).P;
                if (er9Var != null) {
                    er9Var.a.d4();
                    return;
                }
                return;
            default:
                dr9 dr9Var = ((hs9) this.b).O;
                if (dr9Var != null) {
                    dr9Var.a.d4();
                    return;
                }
                return;
        }
    }

    @Override
    public final void o() {
        up9 up9Var = (up9) this.b;
        up9Var.J0 = up9Var.L0;
        up9Var.A0(false, false);
        up9Var.D0(2, true);
    }

    @Override
    public final void onContentChanged() {
        up9 up9Var = (up9) this.b;
        if (up9Var.z0 != null) {
            boolean p3 = up9Var.Q.p3();
            up9Var.M0 = p3;
            up9Var.z0.h(p3);
            up9Var.z0.invalidate();
        }
        yk3 yk3Var = up9Var.z0;
        if (yk3Var != null) {
            yk3Var.setLocked(up9Var.k0());
        }
        Runnable runnable = up9Var.N0;
        bm.r(runnable);
        bm.g3(runnable, 1000L);
    }

    @Override
    public final void p() {
        switch (this.a) {
            case 8:
                tn9 tn9Var = (tn9) this.b;
                er9 er9Var = tn9Var.P;
                if (er9Var != null) {
                    er9Var.a.a4(tn9Var.a);
                    return;
                }
                return;
            default:
                hs9 hs9Var = (hs9) this.b;
                dr9 dr9Var = hs9Var.O;
                if (dr9Var != null) {
                    dr9Var.a.a4(hs9Var.a);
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
                k9b k9bVar = (k9b) this.b;
                on0 on0Var = k9bVar.Z;
                if (on0Var != null) {
                    on0Var.a(z, true);
                }
                h75 h75Var = k9bVar.s;
                if (h75Var != null) {
                    h75Var.invalidate();
                    return;
                }
                return;
            default:
                yrb yrbVar = (yrb) this.b;
                on0 on0Var2 = yrbVar.Z;
                if (on0Var2 != null) {
                    on0Var2.a(z, true);
                }
                h75 h75Var2 = yrbVar.s;
                if (h75Var2 != null) {
                    h75Var2.invalidate();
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
        rna rnaVar = (rna) this.b;
        una unaVar = rnaVar.L;
        rnaVar.s = i;
        if (rnaVar.w != i) {
            rnaVar.d.clear();
        }
        int i2 = rnaVar.K;
        if (rnaVar.b() == 0 && !rnaVar.e.e() && !rnaVar.J) {
            unaVar.H1.e(false, true);
        } else {
            unaVar.o2.b(i2);
        }
        rnaVar.f();
        int i3 = una.P2;
        unaVar.y0(true);
    }

    @Override
    public final boolean s0(zo9 zo9Var) {
        return false;
    }

    @Override
    public final uo6 u1() {
        return null;
    }

    @Override
    public final void v(boolean z, float[] fArr) {
        ((h7a) this.b).W.d(z, fArr);
    }

    @Override
    public final void w(ki3 ki3Var) {
        bac bacVar = ((x9c) this.b).w0;
        HashSet hashSet = bac.s1;
        bacVar.R0(ki3Var);
    }

    @Override
    public final void w0(y7a y7aVar) {
        ((eb4) this.b).w0(y7aVar);
    }

    @Override
    public final void x(wl0 wl0Var) {
        up9 up9Var = (up9) this.b;
        if (wl0Var != null && (wl0Var.b instanceof TL_iv.pageBlockMap) && bm.K1(up9Var)) {
            b32 b32Var = new b32(up9Var.getParentActivity(), up9Var, false, false, false, up9Var.getResourceProvider());
            b32Var.d3 = new uuf((byte) 24);
            b32Var.Q0 = true;
            b32Var.B2.setVisibility(8);
            b32Var.v4 = new fd8(up9Var, wl0Var, b32Var, (byte) 6);
            b32Var.v0();
            b32Var.show();
        }
    }

    @Override
    public final void z(int i, int i2) {
        yp9 yp9Var;
        tu9 tu9Var = (tu9) this.b;
        sq9 sq9Var = tu9Var.F;
        if (sq9Var != null && tu9Var.a != null && (yp9Var = sq9Var.a.S3) != null) {
            yp9Var.f(i, i2);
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
    public final void F1(zo9 zo9Var) {
    }

    @Override
    public final void l2(ArrayList arrayList) {
    }

    @Override
    public final void y(int i) {
    }

    @Override
    public final void r(zo9 zo9Var, boolean z) {
    }

    public lx8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public lx8(View view) {
        this.a = (byte) 18;
        if (Build.VERSION.SDK_INT >= 30) {
            ?? jv8Var = new jv8(view, (byte) 17);
            jv8Var.c = view;
            this.b = jv8Var;
            return;
        }
        this.b = new jv8(view, (byte) 17);
    }

    public lx8(csc cscVar, bsc bscVar) {
        this(cscVar, bscVar, v43.b);
        this.a = (byte) 26;
        cscVar.getClass();
    }

    public lx8(csc cscVar, bsc bscVar, x43 x43Var) {
        this.a = (byte) 26;
        cscVar.getClass();
        bscVar.getClass();
        x43Var.getClass();
        this.b = new cn9(cscVar, bscVar, x43Var);
    }

    public lx8(ht4 ht4Var) {
        this(ht4Var.f(), ht4Var.c(), ht4Var.d());
        this.a = (byte) 26;
        ht4Var.getClass();
    }
}
