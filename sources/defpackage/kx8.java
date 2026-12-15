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
public final class kx8 implements jm0, d55, drc, co9, hr9, xo9, db4, npc, o4a, g55, eua, ina, mob, r7a, f6a, lg8 {
    public final byte a;
    public Object b;

    public kx8(byte b) {
        this.a = b;
        switch (b) {
            case 4:
                return;
            case 21:
                this.b = new utf((byte) 17);
                return;
            case 24:
                this.b = new SparseArray();
                return;
            default:
                this.b = new xi9((byte) 22);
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
                h = oh0.h(((j9b) this.b).c0);
                break;
            default:
                h = oh0.h(((urb) this.b).c0);
                break;
        }
        return o40.d(9.66f, h, 0);
    }

    @Override
    public final void C() {
        ((db4) this.b).C();
    }

    @Override
    public final View C1(int i) {
        return ((pg9) this.b).q(i);
    }

    @Override
    public final int D() {
        switch (this.a) {
            case 19:
                return ((j9b) this.b).d0;
            default:
                return ((urb) this.b).d0;
        }
    }

    @Override
    public final void E(ir9 ir9Var, View view) {
        tp9 tp9Var = (tp9) this.b;
        s06 K = s06.K(tp9Var, view);
        K.h0 = true;
        tp9Var.getParentActivity();
        tp9Var.getResourceProvider();
        tp9Var.y0 = wr9.b(K, tp9Var, ir9Var, false);
    }

    @Override
    public final fwb E0() {
        switch (this.a) {
            case 8:
                dr9 dr9Var = ((sn9) this.b).P;
                if (dr9Var == null) {
                    return null;
                }
                return dr9Var.a.getTextSelectionHelper();
            default:
                cr9 cr9Var = ((gs9) this.b).O;
                if (cr9Var == null) {
                    return null;
                }
                return cr9Var.a.getTextSelectionHelper();
        }
    }

    @Override
    public final void F() {
        tp9 tp9Var = (tp9) this.b;
        int i = 0;
        tp9Var.A0(false, true);
        int i2 = tp9Var.J0;
        if (i2 != 2) {
            i = i2;
        }
        tp9Var.D0(i, true);
    }

    @Override
    public final s06 G(View view) {
        return s06.K((tp9) this.b, view);
    }

    @Override
    public final void H() {
        tp9 tp9Var = (tp9) this.b;
        tp9Var.F0();
        yk3 yk3Var = tp9Var.z0;
        if (yk3Var == null) {
            return;
        }
        yk3Var.setLocked(tp9Var.k0());
    }

    @Override
    public final void I(yo9 yo9Var, int i, int i2) {
        rq9 rq9Var;
        fwb textSelectionHelper;
        su9 su9Var = (su9) this.b;
        if (!su9Var.H && i != i2 && (rq9Var = su9Var.F) != null && (textSelectionHelper = rq9Var.a.getTextSelectionHelper()) != null) {
            if (!textSelectionHelper.w() || textSelectionHelper.W != su9Var) {
                su9Var.post(new q01(this, yo9Var, i2, textSelectionHelper, i, (byte) 5));
            }
        }
    }

    @Override
    public final void J(float f, float f2, float f3, float f4, Canvas canvas) {
        n19 n19Var = (n19) this.b;
        RectF rectF = n19Var.q;
        h55 h55Var = n19Var.h;
        if (n19Var.b == null) {
            return;
        }
        h55Var.d(n19Var.f);
        rectF.set(f, f2, f3, f4);
        h55Var.a(0.0f, 0.0f, 1.0f, canvas, rectF);
    }

    @Override
    public final float J0() {
        return -1.0f;
    }

    @Override
    public final void K(gr9 gr9Var, View view) {
        tp9 tp9Var = (tp9) this.b;
        s06 K = s06.K(tp9Var, view);
        K.h0 = true;
        tp9Var.y0 = wr9.c(K, tp9Var, tp9Var.getParentActivity(), tp9Var.getResourceProvider(), gr9Var, false);
    }

    @Override
    public final float K0() {
        return -1.0f;
    }

    @Override
    public final int K1() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        xm0 xm0Var = profileActivity.a6;
        return cyb.p1(profileActivity.n2(), xm0Var.a(xm0Var.e));
    }

    @Override
    public final int L(View view) {
        return pg9.y(view) - ((ViewGroup.MarginLayoutParams) ((qg9) view.getLayoutParams())).topMargin;
    }

    @Override
    public final void L0(CharSequence charSequence) {
        switch (this.a) {
            case 8:
                dr9 dr9Var = ((sn9) this.b).P;
                if (dr9Var != null && charSequence != null && charSequence.length() > 0) {
                    dr9Var.a.B4(charSequence.toString());
                    return;
                }
                return;
            default:
                cr9 cr9Var = ((gs9) this.b).O;
                if (cr9Var != null && charSequence != null && charSequence.length() > 0) {
                    cr9Var.a.B4(charSequence.toString());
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
            bg4.g(e, true);
        }
    }

    @Override
    public final int O0() {
        pg9 pg9Var = (pg9) this.b;
        return pg9Var.n - pg9Var.B();
    }

    @Override
    public final boolean O1(boolean z) {
        return false;
    }

    public final boolean P() {
        phd phdVar = ((chd) this.b).d;
        if (phdVar != null && phdVar.f()) {
            return true;
        }
        return false;
    }

    @Override
    public final ewb P0() {
        switch (this.a) {
            case 8:
                return (sn9) this.b;
            default:
                return (gs9) this.b;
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
    public final to6 S0() {
        return null;
    }

    @Override
    public final boolean T1(int i) {
        if (i == ((qna) this.b).r) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean U(yo9 yo9Var) {
        return false;
    }

    @Override
    public final void U0(CharSequence charSequence) {
        rq9 rq9Var = ((su9) this.b).F;
        if (rq9Var != null && charSequence != null && charSequence.length() > 0) {
            rq9Var.a.B4(charSequence.toString());
        }
    }

    @Override
    public final int U1(View view) {
        return pg9.v(view) + ((ViewGroup.MarginLayoutParams) ((qg9) view.getLayoutParams())).bottomMargin;
    }

    @Override
    public final wl0 V0() {
        switch (this.a) {
            case 8:
                return ((sn9) this.b).a;
            default:
                return ((gs9) this.b).a;
        }
    }

    @Override
    public final boolean Y0() {
        switch (this.a) {
            case 8:
                dr9 dr9Var = ((sn9) this.b).P;
                if (dr9Var == null || !dr9Var.a.c5()) {
                    return false;
                }
                return true;
            default:
                cr9 cr9Var = ((gs9) this.b).O;
                if (cr9Var == null || !cr9Var.a.c5()) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final boolean a(float f) {
        int[] iArr;
        tp9 tp9Var = (tp9) this.b;
        FrameLayout frameLayout = tp9Var.w0;
        boolean z = false;
        if (frameLayout != null) {
            frameLayout.getLocationOnScreen(new int[2]);
            if (f >= iArr[1]) {
                z = true;
            }
        }
        tp9Var.A0(z, true);
        return z;
    }

    @Override
    public final void b(fv9 fv9Var, String str) {
        tp9 tp9Var = (tp9) this.b;
        x7c x7cVar = tp9Var.A0;
        if (x7cVar == null) {
            x7cVar = new x7c(new tn9(this, (byte) 2), tp9Var.getResourceProvider());
            tp9Var.A0 = x7cVar;
        }
        x7cVar.e(fv9Var, str);
    }

    public final defpackage.bn9 c(defpackage.vj2 r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kx8.c(vj2):bn9");
    }

    @Override
    public final float c1() {
        return 0.0f;
    }

    @Override
    public final void d(yo9 yo9Var) {
        switch (this.a) {
            case 8:
                dr9 dr9Var = ((sn9) this.b).P;
                if (dr9Var != null) {
                    jr9 jr9Var = dr9Var.a;
                    jr9Var.p4(yo9Var);
                    jr9Var.q3.r(yo9Var, true);
                    return;
                }
                return;
            case 9:
            default:
                rq9 rq9Var = ((su9) this.b).F;
                if (rq9Var != null) {
                    jr9 jr9Var2 = rq9Var.a;
                    jr9Var2.p4(yo9Var);
                    jr9Var2.q3.r(yo9Var, true);
                    return;
                }
                return;
            case 10:
                cr9 cr9Var = ((gs9) this.b).O;
                if (cr9Var != null) {
                    jr9 jr9Var3 = cr9Var.a;
                    jr9Var3.p4(yo9Var);
                    jr9Var3.q3.r(yo9Var, true);
                    return;
                }
                return;
        }
    }

    @Override
    public final void d1(int i, int i2) {
        xp9 xp9Var;
        xp9 xp9Var2;
        switch (this.a) {
            case 8:
                dr9 dr9Var = ((sn9) this.b).P;
                if (dr9Var != null && (xp9Var = dr9Var.a.S3) != null) {
                    xp9Var.f(i, i2);
                    return;
                }
                return;
            default:
                cr9 cr9Var = ((gs9) this.b).O;
                if (cr9Var != null && (xp9Var2 = cr9Var.a.S3) != null) {
                    xp9Var2.f(i, i2);
                    return;
                }
                return;
        }
    }

    @Override
    public final long e() {
        return ((xn7) this.b).i0;
    }

    @Override
    public final void f(ArrayList arrayList) {
        mo2 mo2Var = (mo2) this.b;
        try {
            if (!arrayList.isEmpty()) {
                pga pgaVar = (pga) arrayList.get(0);
                if (pgaVar.c != null) {
                    File A = wf4.A(4);
                    mo2Var.f = new File(A, Utilities.b.nextInt() + ".jpg");
                    Point e1 = bm.e1();
                    Bitmap H = rt5.H(pgaVar.c, null, (float) e1.x, (float) e1.y, true);
                    H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream((File) mo2Var.f));
                    ((r6d) mo2Var.e).b((File) mo2Var.f, H, true);
                }
            }
        } catch (Throwable th) {
            bg4.g(th, true);
        }
    }

    @Override
    public final void finish() {
        Point point = bm.q;
        if (point.x > point.y) {
            ((v9c) this.b).w0.finishPreviewFragment();
        }
    }

    public final wrc g(Class cls) {
        String str;
        String a;
        uk2 a2 = rh9.a(cls);
        bn9 bn9Var = (bn9) this.b;
        Map map = uk2.b;
        Class cls2 = a2.a;
        cls2.getClass();
        if (cls2.isAnonymousClass() || cls2.isLocalClass()) {
            str = null;
        } else if (cls2.isArray()) {
            Class<?> componentType = cls2.getComponentType();
            if (componentType.isPrimitive() && (a = h7e.a(componentType.getName())) != null) {
                str = a.concat("Array");
            } else {
                str = null;
            }
            if (str == null) {
                str = "kotlin.Array";
            }
        } else {
            String a3 = h7e.a(cls2.getName());
            if (a3 == null) {
                str = cls2.getCanonicalName();
            } else {
                str = a3;
            }
        }
        if (str != null) {
            return bn9Var.t(a2, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(str));
        }
        gi6.j("Local and anonymous classes can not be ViewModels");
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
            ((v9c) this.b).w0.movePreviewFragment(f);
        }
    }

    @Override
    public final int h0() {
        return ((pg9) this.b).F();
    }

    @Override
    public final int h1() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        xm0 xm0Var = profileActivity.a6;
        return cyb.p1(profileActivity.n2(), xm0Var.a(xm0Var.b));
    }

    @Override
    public final void i(int i) {
        ((tp9) this.b).r0(74, i);
    }

    @Override
    public final boolean j() {
        if (((g7a) this.b).W.i != null) {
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
        w0c w0cVar = (w0c) this.b;
        w0cVar.n1 = f;
        w0cVar.q1();
    }

    @Override
    public final boolean l() {
        su9 su9Var = (su9) this.b;
        rq9 rq9Var = su9Var.F;
        if (rq9Var != null && su9Var.a != null) {
            return rq9Var.a.c5();
        }
        return false;
    }

    @Override
    public final void l1(Editable editable) {
        su9 su9Var = (su9) this.b;
        wl0 wl0Var = su9Var.a;
        if (wl0Var != null) {
            wl0Var.s = true;
            wl0Var.r = su9Var.r.r2;
        }
        su9Var.w();
        rq9 rq9Var = su9Var.F;
        if (rq9Var != null && su9Var.a != null) {
            rq9Var.a();
        }
    }

    @Override
    public final void m(int i, int i2, float f, float f2, Matrix matrix) {
        boolean z;
        xn7 xn7Var = (xn7) this.b;
        if (xn7Var.t != null) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            float intrinsicWidth = xn7Var.getIntrinsicWidth();
            float intrinsicHeight = xn7Var.getIntrinsicHeight();
            float max = Math.max(f / intrinsicWidth, f2 / intrinsicHeight);
            float f3 = intrinsicHeight * max;
            float f4 = (f2 - f3) / 2.0f;
            ((xn7) this.b).e(i, i2, f4, intrinsicWidth * max, f4 + f3, matrix);
            return;
        }
        xn7Var.e(i, i2, 0.0f, f, f2, matrix);
    }

    @Override
    public final dcc m0(int i, int i2) {
        dcc m0 = ((db4) this.b).m0(i, i2);
        if (i2 != 1) {
            return m0;
        }
        return new vs4(m0);
    }

    @Override
    public final void m1() {
        switch (this.a) {
            case 8:
                dr9 dr9Var = ((sn9) this.b).P;
                if (dr9Var != null) {
                    jr9 jr9Var = dr9Var.a;
                    xp9 xp9Var = jr9Var.S3;
                    if (xp9Var != null) {
                        xp9Var.g();
                    }
                    jr9Var.q3.onContentChanged();
                    return;
                }
                return;
            default:
                cr9 cr9Var = ((gs9) this.b).O;
                if (cr9Var != null) {
                    jr9 jr9Var2 = cr9Var.a;
                    xp9 xp9Var2 = jr9Var2.S3;
                    if (xp9Var2 != null) {
                        xp9Var2.g();
                    }
                    jr9Var2.q3.onContentChanged();
                    return;
                }
                return;
        }
    }

    @Override
    public final void n() {
        int i;
        tp9 tp9Var = (tp9) this.b;
        xq9 xq9Var = tp9Var.Q.w3;
        if (xq9Var != null && xq9Var.w() && tp9Var.Q.L4()) {
            i = 1;
        } else {
            i = 0;
        }
        tp9Var.D0(i, true);
        tp9Var.E0();
        tp9Var.C0();
    }

    @Override
    public final void n2() {
        switch (this.a) {
            case 8:
                dr9 dr9Var = ((sn9) this.b).P;
                if (dr9Var != null) {
                    dr9Var.a.d4();
                    return;
                }
                return;
            default:
                cr9 cr9Var = ((gs9) this.b).O;
                if (cr9Var != null) {
                    cr9Var.a.d4();
                    return;
                }
                return;
        }
    }

    @Override
    public final void o() {
        tp9 tp9Var = (tp9) this.b;
        tp9Var.J0 = tp9Var.L0;
        tp9Var.A0(false, false);
        tp9Var.D0(2, true);
    }

    @Override
    public final void onContentChanged() {
        tp9 tp9Var = (tp9) this.b;
        if (tp9Var.z0 != null) {
            boolean p3 = tp9Var.Q.p3();
            tp9Var.M0 = p3;
            tp9Var.z0.h(p3);
            tp9Var.z0.invalidate();
        }
        yk3 yk3Var = tp9Var.z0;
        if (yk3Var != null) {
            yk3Var.setLocked(tp9Var.k0());
        }
        Runnable runnable = tp9Var.N0;
        bm.r(runnable);
        bm.g3(runnable, 1000L);
    }

    @Override
    public final void p() {
        switch (this.a) {
            case 8:
                sn9 sn9Var = (sn9) this.b;
                dr9 dr9Var = sn9Var.P;
                if (dr9Var != null) {
                    dr9Var.a.a4(sn9Var.a);
                    return;
                }
                return;
            default:
                gs9 gs9Var = (gs9) this.b;
                cr9 cr9Var = gs9Var.O;
                if (cr9Var != null) {
                    cr9Var.a.a4(gs9Var.a);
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
                j9b j9bVar = (j9b) this.b;
                on0 on0Var = j9bVar.Z;
                if (on0Var != null) {
                    on0Var.a(z, true);
                }
                g75 g75Var = j9bVar.s;
                if (g75Var != null) {
                    g75Var.invalidate();
                    return;
                }
                return;
            default:
                urb urbVar = (urb) this.b;
                on0 on0Var2 = urbVar.Z;
                if (on0Var2 != null) {
                    on0Var2.a(z, true);
                }
                g75 g75Var2 = urbVar.s;
                if (g75Var2 != null) {
                    g75Var2.invalidate();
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
        qna qnaVar = (qna) this.b;
        tna tnaVar = qnaVar.L;
        qnaVar.s = i;
        if (qnaVar.w != i) {
            qnaVar.d.clear();
        }
        int i2 = qnaVar.K;
        if (qnaVar.b() == 0 && !qnaVar.e.e() && !qnaVar.J) {
            tnaVar.H1.e(false, true);
        } else {
            tnaVar.o2.b(i2);
        }
        qnaVar.f();
        int i3 = tna.P2;
        tnaVar.y0(true);
    }

    @Override
    public final boolean s0(yo9 yo9Var) {
        return false;
    }

    @Override
    public final to6 u1() {
        return null;
    }

    @Override
    public final void v(boolean z, float[] fArr) {
        ((g7a) this.b).W.d(z, fArr);
    }

    @Override
    public final void w(ki3 ki3Var) {
        z9c z9cVar = ((v9c) this.b).w0;
        HashSet hashSet = z9c.s1;
        z9cVar.R0(ki3Var);
    }

    @Override
    public final void w0(x7a x7aVar) {
        ((db4) this.b).w0(x7aVar);
    }

    @Override
    public final void x(wl0 wl0Var) {
        tp9 tp9Var = (tp9) this.b;
        if (wl0Var != null && (wl0Var.b instanceof TL_iv.pageBlockMap) && bm.K1(tp9Var)) {
            b32 b32Var = new b32(tp9Var.getParentActivity(), tp9Var, false, false, false, tp9Var.getResourceProvider());
            b32Var.d3 = new suf((byte) 24);
            b32Var.Q0 = true;
            b32Var.B2.setVisibility(8);
            b32Var.v4 = new ed8(tp9Var, wl0Var, b32Var, (byte) 6);
            b32Var.v0();
            b32Var.show();
        }
    }

    @Override
    public final void z(int i, int i2) {
        xp9 xp9Var;
        su9 su9Var = (su9) this.b;
        rq9 rq9Var = su9Var.F;
        if (rq9Var != null && su9Var.a != null && (xp9Var = rq9Var.a.S3) != null) {
            xp9Var.f(i, i2);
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
    public final void F1(yo9 yo9Var) {
    }

    @Override
    public final void l2(ArrayList arrayList) {
    }

    @Override
    public final void y(int i) {
    }

    @Override
    public final void r(yo9 yo9Var, boolean z) {
    }

    public kx8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public kx8(View view) {
        this.a = (byte) 18;
        if (Build.VERSION.SDK_INT >= 30) {
            ?? iv8Var = new iv8(view, (byte) 17);
            iv8Var.c = view;
            this.b = iv8Var;
            return;
        }
        this.b = new iv8(view, (byte) 17);
    }

    public kx8(asc ascVar, zrc zrcVar) {
        this(ascVar, zrcVar, v43.b);
        this.a = (byte) 26;
        ascVar.getClass();
    }

    public kx8(asc ascVar, zrc zrcVar, x43 x43Var) {
        this.a = (byte) 26;
        ascVar.getClass();
        zrcVar.getClass();
        x43Var.getClass();
        this.b = new bn9(ascVar, zrcVar, x43Var);
    }

    public kx8(gt4 gt4Var) {
        this(gt4Var.f(), gt4Var.c(), gt4Var.d());
        this.a = (byte) 26;
        gt4Var.getClass();
    }
}
