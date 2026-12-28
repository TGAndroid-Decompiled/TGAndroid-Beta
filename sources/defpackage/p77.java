package defpackage;

import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import java.io.File;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import org.json.JSONObject;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.Stories.ProfileStoriesView;
import org.telegram.ui.m;
public final class p77 implements u3a, nw3, ud1, ac1, lb8, lm8, x53, f3a, adf, jne, mkb, rdf, ok, du5, yb4, acf, rfa, x65 {
    public final byte a;
    public final Object b;

    public p77(String str, Charset charset) {
        byte[] bytes;
        int i;
        int i2;
        this.a = (byte) 1;
        mw3 mw3Var = new mw3(str, charset);
        int i3 = 0;
        int i4 = -1;
        if (!str.isEmpty()) {
            CharsetEncoder[] charsetEncoderArr = mw3Var.a;
            if (charsetEncoderArr.length != 1) {
                int length = str.length();
                tm7[][] tm7VarArr = (tm7[][]) Array.newInstance(tm7.class, length + 1, charsetEncoderArr.length);
                G(str, mw3Var, tm7VarArr, 0, null);
                for (int i5 = 1; i5 <= length; i5++) {
                    for (int i6 = 0; i6 < charsetEncoderArr.length; i6++) {
                        tm7 tm7Var = tm7VarArr[i5][i6];
                        if (tm7Var != null && i5 < length) {
                            G(str, mw3Var, tm7VarArr, i5, tm7Var);
                        }
                    }
                    for (int i7 = 0; i7 < charsetEncoderArr.length; i7++) {
                        tm7VarArr[i5 - 1][i7] = null;
                    }
                }
                int i8 = Integer.MAX_VALUE;
                for (int i9 = 0; i9 < charsetEncoderArr.length; i9++) {
                    tm7 tm7Var2 = tm7VarArr[length][i9];
                    if (tm7Var2 != null && (i2 = tm7Var2.f) < i8) {
                        i4 = i9;
                        i8 = i2;
                    }
                }
                if (i4 >= 0) {
                    ArrayList arrayList = new ArrayList();
                    tm7 tm7Var3 = tm7VarArr[length][i4];
                    while (tm7Var3 != null) {
                        tm7 tm7Var4 = tm7Var3.e;
                        int i10 = tm7Var3.d;
                        if (tm7Var3.c) {
                            arrayList.add(0, 1000);
                        } else {
                            byte b = tm7Var3.b;
                            int i11 = tm7Var3.a;
                            if (b == 2) {
                                bytes = str.substring(i11, i11 + 2).getBytes(charsetEncoderArr[i10].charset());
                            } else {
                                bytes = String.valueOf(str.charAt(i11)).getBytes(charsetEncoderArr[i10].charset());
                            }
                            for (int length2 = bytes.length - 1; length2 >= 0; length2--) {
                                arrayList.add(0, Integer.valueOf(bytes[length2] & 255));
                            }
                        }
                        if (tm7Var4 == null) {
                            i = 0;
                        } else {
                            i = tm7Var4.d;
                        }
                        if (i != i10) {
                            arrayList.add(0, Integer.valueOf(yl1.a(charsetEncoderArr[i10].charset()).a[0] + 256));
                        }
                        tm7Var3 = tm7Var4;
                    }
                    int size = arrayList.size();
                    int[] iArr = new int[size];
                    while (i3 < size) {
                        iArr[i3] = ((Integer) arrayList.get(i3)).intValue();
                        i3++;
                    }
                    this.b = iArr;
                    return;
                }
                vce.b(ss6.o("Failed to encode \"", str, "\""));
                throw null;
            }
        }
        this.b = new int[str.length()];
        while (i3 < ((int[]) this.b).length) {
            char charAt = str.charAt(i3);
            int[] iArr2 = (int[]) this.b;
            if (charAt == 65535) {
                charAt = 1000;
            }
            iArr2[i3] = charAt;
            i3++;
        }
    }

    public static void G(java.lang.String r13, defpackage.mw3 r14, defpackage.tm7[][] r15, int r16, defpackage.tm7 r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p77.G(java.lang.String, mw3, tm7[][], int, tm7):void");
    }

    @Override
    public final long B() {
        return ((wn7) this.b).i0;
    }

    @Override
    public final String B0() {
        return null;
    }

    @Override
    public final void C(int i, int i2, boolean z) {
        ((xo9) this.b).E0(i, i2, z);
    }

    @Override
    public final int E() {
        return ((vf9) this.b).C();
    }

    @Override
    public final long E0() {
        kgb kgbVar = ((bjb) this.b).R1;
        if (kgbVar == null) {
            return 0L;
        }
        return kgbVar.Z * ((float) kgbVar.h0);
    }

    @Override
    public final void F(float f) {
        av8 av8Var = (av8) this.b;
        kgb kgbVar = av8Var.d;
        if (kgbVar == null) {
            return;
        }
        kgbVar.s0 = f;
        kgbVar.j = true;
        av8Var.y(true);
    }

    @Override
    public final void F0(ae1 ae1Var) {
        ((bjb) this.b).U(ae1Var);
    }

    @Override
    public final void F1(ArrayList arrayList) {
        x77 x77Var = (x77) this.b;
        String str = x77Var.d0;
        if (str != null) {
            x77Var.U(str, x77Var.g0, x77Var.h0, x77Var.f0, x77Var.e0);
        }
    }

    @Override
    public final void H(boolean z) {
        av8 av8Var = (av8) this.b;
        if (av8Var.i()) {
            av8Var.I.getClass();
        }
        av8Var.x(-4, z);
    }

    @Override
    public final ae1 I() {
        u58 u58Var = ((bjb) this.b).v0;
        for (int i = 0; i < u58Var.getChildCount(); i++) {
            if (u58Var.getChildAt(i) instanceof ae1) {
                return (ae1) u58Var.getChildAt(i);
            }
        }
        return null;
    }

    @Override
    public final void K(float f, int i) {
        ArrayList arrayList;
        av8 av8Var = (av8) this.b;
        kgb kgbVar = av8Var.d;
        if (kgbVar != null && (arrayList = kgbVar.T) != null && i >= 0 && i < arrayList.size()) {
            ((kgb) av8Var.d.T.get(i)).P = f;
        }
    }

    @Override
    public final void K0(long j) {
        ea4 ea4Var;
        mjb mjbVar = ((bjb) this.b).M1;
        if (mjbVar != null) {
            ccf ccfVar = mjbVar.e;
            if (ccfVar != null && ((ea4Var = ccfVar.d) == null || !ea4Var.c0())) {
                return;
            }
            mjbVar.m(j);
        }
    }

    @Override
    public final int L() {
        vf9 vf9Var = (vf9) this.b;
        return vf9Var.m - vf9Var.D();
    }

    @Override
    public final xo6 L0() {
        return null;
    }

    @Override
    public final TextureView M() {
        return null;
    }

    @Override
    public final void M0(n74 n74Var) {
        ((bjb) this.b).v0(n74Var);
    }

    @Override
    public final void N(h7e h7eVar) {
        m mVar = (m) this.b;
        mVar.M0 = h7eVar;
        mVar.P0(h7eVar.info);
    }

    @Override
    public final void N0(to7 to7Var) {
        u98 u98Var = (u98) this.b;
        if (!TextUtils.isEmpty(to7Var.b)) {
            u98Var.c0[0].setText(to7Var.b);
        }
        if (!TextUtils.isEmpty(to7Var.d)) {
            u98Var.c0[1].setText(to7Var.d);
        }
        if (!TextUtils.isEmpty(to7Var.c)) {
            u98Var.c0[2].setText(to7Var.c);
        }
        int i = to7Var.n;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    u98Var.x = "female";
                    u98Var.c0[4].setText(ki6.M0(2131747134, null));
                }
            } else {
                u98Var.x = "male";
                u98Var.c0[4].setText(ki6.M0(2131747073, null));
            }
        }
        if (!TextUtils.isEmpty(to7Var.m)) {
            String str = to7Var.m;
            u98Var.s = str;
            String str2 = (String) u98Var.c1.get(str);
            if (str2 != null) {
                u98Var.c0[5].setText(str2);
            }
        }
        if (!TextUtils.isEmpty(to7Var.l)) {
            String str3 = to7Var.l;
            u98Var.w = str3;
            String str4 = (String) u98Var.c1.get(str3);
            if (str4 != null) {
                u98Var.c0[6].setText(str4);
            }
        }
        int i2 = to7Var.k;
        if (i2 > 0 && to7Var.j > 0 && to7Var.i > 0) {
            u98Var.c0[3].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i2), Integer.valueOf(to7Var.j), Integer.valueOf(to7Var.i)));
        }
    }

    @Override
    public final void O(float f) {
        av8 av8Var = (av8) this.b;
        kgb kgbVar = av8Var.d;
        if (kgbVar == null) {
            return;
        }
        kgbVar.P = f;
        av8Var.b();
    }

    @Override
    public final void P() {
        vfa vfaVar = (vfa) this.b;
        HashMap hashMap = vfaVar.n;
        vfaVar.getNotificationCenter().k(yv7.T0, new HashMap(hashMap));
        hashMap.clear();
    }

    @Override
    public final void Q(Location location) {
        vfa vfaVar = (vfa) this.b;
        TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
        ?? tLObject = new TLObject();
        tL_messageMediaGeo.geo = tLObject;
        tLObject.lat = nm.c0(location.getLatitude());
        tL_messageMediaGeo.geo._long = nm.c0(location.getLongitude());
        HashMap hashMap = vfaVar.n;
        for (Map.Entry entry : hashMap.entrySet()) {
            xa7 xa7Var = (xa7) entry.getValue();
            vfaVar.q0(tfa.e(tL_messageMediaGeo, xa7.E0(xa7Var.k), xa7Var, null, null, null, true, 0));
        }
        hashMap.clear();
    }

    @Override
    public final void Q0(boolean z) {
        rg8 rg8Var = ((sg8) this.b).a;
        if (rg8Var != null) {
            ((dj8) rg8Var).b(z);
        }
    }

    @Override
    public final View R(int i) {
        return ((vf9) this.b).q(i);
    }

    @Override
    public final long S() {
        mjb mjbVar = ((bjb) this.b).M1;
        if (mjbVar != null) {
            return mjbVar.getCurrentPosition();
        }
        return 0L;
    }

    @Override
    public final void T(long j) {
        av8 av8Var = (av8) this.b;
        kgb kgbVar = av8Var.d;
        if (kgbVar == null) {
            return;
        }
        kgbVar.r0 = j;
        kgbVar.j = true;
        av8Var.y(true);
    }

    @Override
    public final boolean U(String str, tb1 tb1Var) {
        return false;
    }

    @Override
    public final FrameLayout V() {
        return (bjb) this.b;
    }

    @Override
    public final void W(int i, int i2, float f, float f2, Matrix matrix) {
        boolean z;
        Object obj = this.b;
        wn7 wn7Var = (wn7) obj;
        if (wn7Var.t != null) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            float intrinsicWidth = wn7Var.getIntrinsicWidth();
            float intrinsicHeight = wn7Var.getIntrinsicHeight();
            float max = Math.max(f / intrinsicWidth, f2 / intrinsicHeight);
            float f3 = intrinsicHeight * max;
            float f4 = (f2 - f3) / 2.0f;
            ((wn7) obj).e(i, i2, f4, intrinsicWidth * max, f4 + f3, matrix);
            return;
        }
        wn7Var.e(i, i2, 0.0f, f, f2, matrix);
    }

    @Override
    public final void X(boolean z) {
        by9 by9Var;
        xjb xjbVar = ((mjb) ((av8) this.b)).G0;
        bjb bjbVar = xjbVar.z1;
        if (bjbVar != null) {
            by9 by9Var2 = null;
            if (!z) {
                if (bjbVar.getSelectedEntity() instanceof by9) {
                    xjbVar.z1.x0(null, true);
                }
            } else if (!(bjbVar.getSelectedEntity() instanceof by9)) {
                u58 u58Var = xjbVar.z1.v0;
                int i = 0;
                int i2 = 0;
                while (true) {
                    if (i2 < u58Var.getChildCount()) {
                        View childAt = u58Var.getChildAt(i2);
                        if (childAt instanceof by9) {
                            by9Var = (by9) childAt;
                            break;
                        }
                        i2++;
                    } else {
                        by9Var = null;
                        break;
                    }
                }
                if (by9Var != null) {
                    bjb bjbVar2 = xjbVar.z1;
                    u58 u58Var2 = bjbVar2.v0;
                    while (true) {
                        if (i >= u58Var2.getChildCount()) {
                            break;
                        }
                        View childAt2 = u58Var2.getChildAt(i);
                        if (childAt2 instanceof by9) {
                            by9Var2 = (by9) childAt2;
                            break;
                        }
                        i++;
                    }
                    bjbVar2.x0(by9Var2, true);
                }
            }
        }
    }

    @Override
    public final axe X0(int i, int i2) {
        axe X0 = ((yb4) this.b).X0(i, i2);
        if (i2 != 1) {
            return X0;
        }
        return new rt4(X0);
    }

    @Override
    public final void Y(float f, int i) {
        ArrayList arrayList;
        av8 av8Var = (av8) this.b;
        kgb kgbVar = av8Var.d;
        if (kgbVar != null && (arrayList = kgbVar.T) != null && i >= 0 && i < arrayList.size()) {
            ((kgb) av8Var.d.T.get(i)).V = f;
        }
    }

    @Override
    public final void Z(float f) {
        av8 av8Var = (av8) this.b;
        kgb kgbVar = av8Var.d;
        if (kgbVar == null) {
            return;
        }
        kgbVar.F = f;
        kgbVar.j = true;
        av8Var.w(true);
    }

    @Override
    public final void Z0(f7a f7aVar) {
        ((yb4) this.b).Z0(f7aVar);
    }

    @Override
    public final void a(float f) {
        zh8 zh8Var;
        zh8 zh8Var2;
        spa spaVar;
        int i;
        int i2;
        spa spaVar2;
        byte b = this.a;
        Object obj = this.b;
        int i3 = 8;
        switch (b) {
            case 9:
                ai8 ai8Var = (ai8) obj;
                zh8[] zh8VarArr = ai8Var.n;
                int i4 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
                if (i4 != 0 || zh8VarArr[1].getVisibility() == 0) {
                    if (ai8Var.w) {
                        zh8VarArr[0].setTranslationX((-f) * zh8Var2.getMeasuredWidth());
                        zh8VarArr[1].setTranslationX(zh8VarArr[0].getMeasuredWidth() - (f * zh8VarArr[0].getMeasuredWidth()));
                    } else {
                        zh8VarArr[0].setTranslationX(zh8Var.getMeasuredWidth() * f);
                        zh8VarArr[1].setTranslationX((f * zh8VarArr[0].getMeasuredWidth()) - zh8VarArr[0].getMeasuredWidth());
                    }
                    if (i4 == 0) {
                        zh8 zh8Var3 = zh8VarArr[0];
                        zh8VarArr[0] = zh8VarArr[1];
                        zh8VarArr[1] = zh8Var3;
                        zh8Var3.setVisibility(8);
                        return;
                    }
                    return;
                }
                return;
            default:
                uqa uqaVar = (uqa) obj;
                r7 r7Var = uqaVar.e0;
                spa[] spaVarArr = uqaVar.b0;
                int i5 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
                if (i5 != 0 || spaVarArr[1].getVisibility() == 0) {
                    if (uqaVar.a1) {
                        spaVarArr[0].setTranslationX((-f) * spaVar2.getMeasuredWidth());
                        spaVarArr[1].setTranslationX(spaVarArr[0].getMeasuredWidth() - (spaVarArr[0].getMeasuredWidth() * f));
                    } else {
                        spaVarArr[0].setTranslationX(spaVar.getMeasuredWidth() * f);
                        spaVarArr[1].setTranslationX((spaVarArr[0].getMeasuredWidth() * f) - spaVarArr[0].getMeasuredWidth());
                    }
                    uqaVar.a1(uqaVar.getTabProgress());
                    float W = uqaVar.W(f);
                    uqaVar.g0 = W;
                    ImageView imageView = uqaVar.i0;
                    if (W != 0.0f && uqaVar.q() && !uqaVar.o0()) {
                        i = 0;
                    } else {
                        i = 4;
                    }
                    imageView.setVisibility(i);
                    if (r7Var != null && !uqaVar.q()) {
                        if (uqaVar.z0()) {
                            i2 = 8;
                        } else {
                            i2 = 4;
                        }
                        uqa.e(uqaVar, i2);
                        uqaVar.f0 = 0.0f;
                    } else {
                        uqaVar.f0 = uqaVar.X(f);
                        uqaVar.R1();
                    }
                    uqaVar.M1(false);
                    if (i5 == 0) {
                        spa spaVar3 = spaVarArr[0];
                        spaVarArr[0] = spaVarArr[1];
                        spaVarArr[1] = spaVar3;
                        spaVar3.setVisibility(8);
                        if (r7Var != null && uqaVar.o0 == 2) {
                            if (!uqaVar.z0()) {
                                i3 = 4;
                            }
                            uqa.e(uqaVar, i3);
                        }
                        uqaVar.o0 = (byte) 0;
                        uqaVar.w1();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void a0(xa7 xa7Var) {
        ((hkb) ((bf8) this.b).u1).f(false);
    }

    @Override
    public final void b(int i, boolean z) {
        boolean z2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 9:
                ai8 ai8Var = (ai8) obj;
                zh8[] zh8VarArr = ai8Var.n;
                if (zh8VarArr[0].e != i) {
                    if (i == ai8Var.h.getFirstTabId()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    ai8Var.e = z2;
                    zh8 zh8Var = zh8VarArr[1];
                    zh8Var.e = i;
                    zh8Var.setVisibility(0);
                    ai8Var.w0(true);
                    ai8Var.w = z;
                    r7 r7Var = ai8Var.c;
                    if (i == 0) {
                        r7Var.setSearchFieldHint(ki6.M0(2131745323, null));
                        return;
                    } else {
                        r7Var.setSearchFieldHint(ki6.M0(2131745326, null));
                        return;
                    }
                }
                return;
            default:
                uqa uqaVar = (uqa) obj;
                uqaVar.R0 = true;
                spa[] spaVarArr = uqaVar.b0;
                if (spaVarArr[0].y != i) {
                    noa noaVar = uqaVar.P;
                    if (noaVar != null && i == 8) {
                        noaVar.b.h(1.0f, 0);
                    }
                    spa spaVar = spaVarArr[1];
                    spaVar.y = i;
                    spaVar.setVisibility(0);
                    uqaVar.k0();
                    uqaVar.E1(true);
                    uqaVar.a1 = z;
                    uqaVar.Z0();
                    uqaVar.m(!uqaVar.w0(i));
                    uqaVar.M1(true);
                    return;
                }
                return;
        }
    }

    @Override
    public final int b0(View view) {
        return vf9.x(view) + ((ViewGroup.MarginLayoutParams) ((wf9) view.getLayoutParams())).rightMargin;
    }

    @Override
    public final void c0(float f) {
        av8 av8Var = (av8) this.b;
        kgb kgbVar = av8Var.d;
        if (kgbVar == null) {
            return;
        }
        kgbVar.E = f;
        kgbVar.j = true;
        av8Var.w(true);
    }

    @Override
    public final char charAt(int i) {
        int[] iArr = (int[]) this.b;
        if (i >= 0 && i < iArr.length) {
            if (!l(i)) {
                if (i >= 0 && i < iArr.length) {
                    int i2 = iArr[i];
                    if (i2 == 1000) {
                        return (char) 65535;
                    }
                    return (char) i2;
                }
                as3.f(String.valueOf(i));
                return (char) 0;
            }
            ji6.l(rh4.p(i, "value at ", " is not a character but an ECI"));
            return (char) 0;
        }
        as3.f(String.valueOf(i));
        return (char) 0;
    }

    @Override
    public final void d(int i) {
        en2 en2Var = ((av8) this.b).I;
        if (en2Var != null) {
            ArrayList arrayList = en2Var.h;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                dn2 dn2Var = (dn2) obj;
                if (dn2Var.a == i) {
                    dn2Var.b.f(true, 1.0f);
                    en2Var.invalidate();
                    return;
                }
            }
        }
    }

    @Override
    public final void d0(float f, int i) {
        ArrayList arrayList;
        av8 av8Var = (av8) this.b;
        kgb kgbVar = av8Var.d;
        if (kgbVar != null && (arrayList = kgbVar.T) != null && i >= 0 && i < arrayList.size()) {
            ((kgb) av8Var.d.T.get(i)).W = f;
        }
    }

    @Override
    public final void e(edf edfVar) {
        Iterator it = ((jo8) this.b).h.iterator();
        while (it.hasNext()) {
            go8 go8Var = (go8) it.next();
            go8Var.i.execute(new nd8(go8Var.h, edfVar, (byte) 16));
        }
    }

    public final void e0() {
        si9 si9Var = ((ui9) this.b).d;
        if (si9Var != null) {
            ri9 ri9Var = si9Var.s;
            if (ri9Var != null) {
                si9Var.cancelRunnable(ri9Var);
                si9Var.s = null;
            }
            ri9 ri9Var2 = new ri9(si9Var, (byte) 2);
            si9Var.s = ri9Var2;
            si9Var.postRunnable(ri9Var2, 1L);
        }
    }

    @Override
    public final void f() {
        int a;
        int K0;
        switch (this.a) {
            case 9:
                return;
            default:
                uqa uqaVar = (uqa) this.b;
                uqaVar.R0 = true;
                uqaVar.w();
                spa[] spaVarArr = uqaVar.b0;
                int i = spaVarArr[0].y;
                if (i != 0) {
                    if (i != 1 && i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                if (i != 5) {
                                    a = nm.M(58.0f);
                                } else {
                                    a = nm.M(60.0f);
                                }
                            }
                        } else {
                            a = nm.M(100.0f);
                        }
                    }
                    a = nm.M(56.0f);
                } else {
                    a = yqa.a(1);
                }
                spa spaVar = spaVarArr[0];
                int i2 = spaVar.y;
                poa poaVar = spaVar.s;
                if (i2 == 0) {
                    K0 = (poaVar.K0() / uqaVar.f1[0]) * a;
                } else {
                    K0 = poaVar.K0() * a;
                }
                if (K0 >= spaVarArr[0].h.getMeasuredHeight() * 1.2f) {
                    m27 m27Var = spaVarArr[0].x;
                    m27Var.b = 1;
                    m27Var.d(0, 0, false, false);
                    return;
                }
                spaVarArr[0].h.E0(0);
                return;
        }
    }

    @Override
    public final void f0(float f) {
        kgb kgbVar = ((av8) this.b).d;
        if (kgbVar == null) {
            return;
        }
        kgbVar.a0 = f;
        kgbVar.j = true;
    }

    @Override
    public final void g(float f) {
        av8 av8Var = (av8) this.b;
        kgb kgbVar = av8Var.d;
        if (kgbVar == null) {
            return;
        }
        kgbVar.u0 = f;
        kgbVar.j = true;
        av8Var.b();
    }

    @Override
    public final long g0() {
        kgb kgbVar = ((bjb) this.b).R1;
        if (kgbVar == null) {
            return 0L;
        }
        return kgbVar.a0 * ((float) kgbVar.h0);
    }

    @Override
    public final boolean h(long j, int i, int i2, int i3, nkb nkbVar) {
        ImageReceiver imageReceiver;
        z39 z39Var;
        z39 z39Var2;
        z39 z39Var3;
        z39 z39Var4;
        nkbVar.b = null;
        nkbVar.c = null;
        az8 az8Var = (az8) this.b;
        yy8 yy8Var = az8Var.h;
        ArrayList arrayList = az8Var.x;
        if (az8Var.R < 0.2f) {
            nkbVar.b = yy8Var.getImageReceiver();
            nkbVar.c = null;
            nkbVar.a = yy8Var;
            nkbVar.h = 0.0f;
            nkbVar.i = nm.q.y;
            nkbVar.g = (View) az8Var.getParent();
            nkbVar.d = az8Var.H;
            nkbVar.n = true;
            return true;
        }
        int i4 = 0;
        while (true) {
            if (i4 < arrayList.size()) {
                z39 z39Var5 = (z39) arrayList.get(i4);
                if (z39Var5.e >= 1.0f && z39Var5.a == i2) {
                    int i5 = i4 - 1;
                    if (i5 >= 0) {
                        z39Var3 = (z39) arrayList.get(i5);
                    } else {
                        z39Var3 = null;
                    }
                    int i6 = i4 - 2;
                    if (i6 >= 0) {
                        z39Var4 = (z39) arrayList.get(i6);
                    } else {
                        z39Var4 = null;
                    }
                    z39 d = ProfileStoriesView.d(z39Var3, z39Var4, z39Var5);
                    imageReceiver = z39Var5.b;
                    z39Var2 = d;
                    z39Var = z39Var5;
                } else {
                    i4++;
                }
            } else {
                imageReceiver = null;
                z39Var = null;
                z39Var2 = null;
                break;
            }
        }
        if (imageReceiver == null) {
            return false;
        }
        nkbVar.c = imageReceiver;
        nkbVar.b = null;
        nkbVar.a = az8Var;
        nkbVar.h = 0.0f;
        nkbVar.i = nm.q.y;
        nkbVar.g = (View) az8Var.getParent();
        if (z39Var != null && z39Var2 != null) {
            nkbVar.f = new qi(this, new RectF(z39Var.m), z39Var, new RectF(z39Var2.m), z39Var2);
            return true;
        }
        nkbVar.f = null;
        return true;
    }

    @Override
    public final void h0() {
        ((av8) this.b).p(null);
    }

    @Override
    public final void h1() {
        rg8 rg8Var = ((sg8) this.b).a;
        if (rg8Var != null) {
            PhotoViewer photoViewer = ((dj8) rg8Var).a;
            if (photoViewer.g2 == 1) {
                photoViewer.K2 = true;
                photoViewer.C2();
            }
        }
    }

    @Override
    public final void i(xa7 xa7Var) {
        ((hkb) ((bf8) this.b).u1).f(true);
    }

    @Override
    public final int j(View view) {
        return vf9.w(view) - ((ViewGroup.MarginLayoutParams) ((wf9) view.getLayoutParams())).leftMargin;
    }

    public final nja j0(JSONObject jSONObject) {
        q7i q7iVar;
        int i = jSONObject.getInt("settings_version");
        if (i != 3) {
            Log.e("FirebaseCrashlytics", "Could not determine SettingsJsonTransform for settings version " + i + ". Using default settings values.", null);
            q7iVar = new q7i((byte) 18);
        } else {
            q7iVar = new Object();
        }
        return q7iVar.M0((q7i) this.b, jSONObject);
    }

    @Override
    public final int k(int i) {
        int[] iArr = (int[]) this.b;
        if (i >= 0 && i < iArr.length) {
            if (l(i)) {
                return iArr[i] - 256;
            }
            ji6.l(rh4.p(i, "value at ", " is not an ECI but a character"));
            return 0;
        }
        as3.f(String.valueOf(i));
        return 0;
    }

    @Override
    public final void k0(float f) {
        av8 av8Var = (av8) this.b;
        kgb kgbVar = av8Var.d;
        if (kgbVar == null) {
            return;
        }
        kgbVar.t0 = f;
        kgbVar.j = true;
        av8Var.y(true);
    }

    @Override
    public final boolean l(int i) {
        if (i >= 0) {
            int[] iArr = (int[]) this.b;
            if (i < iArr.length) {
                int i2 = iArr[i];
                if (i2 > 255 && i2 <= 999) {
                    return true;
                }
                return false;
            }
        }
        as3.f(String.valueOf(i));
        return false;
    }

    @Override
    public final void l0() {
        rg8 rg8Var = ((sg8) this.b).a;
        if (rg8Var != null) {
            ((dj8) rg8Var).a.i0.invalidate();
        }
    }

    @Override
    public final boolean l1(int i) {
        return true;
    }

    @Override
    public final int length() {
        return ((int[]) this.b).length;
    }

    @Override
    public final void m(boolean z) {
        mjb mjbVar = ((bjb) this.b).M1;
        if (mjbVar != null) {
            mjbVar.x(-8713, z);
        }
    }

    @Override
    public final void m0(int i, long j) {
        ArrayList arrayList;
        av8 av8Var = (av8) this.b;
        kgb kgbVar = av8Var.d;
        if (kgbVar != null && (arrayList = kgbVar.T) != null && i >= 0 && i < arrayList.size()) {
            ((kgb) av8Var.d.T.get(i)).X = j;
        }
    }

    @Override
    public final void n(float f) {
        av8 av8Var = (av8) this.b;
        kgb kgbVar = av8Var.d;
        if (kgbVar == null) {
            return;
        }
        kgbVar.G = f;
        kgbVar.j = true;
        av8Var.b();
    }

    @Override
    public final void n0() {
        ((yb4) this.b).n0();
    }

    @Override
    public final FrameLayout o() {
        return ((bjb) this.b).s1;
    }

    public final void o0(kg9 kg9Var, b99 b99Var, b99 b99Var2) {
        int i;
        int i2;
        boolean z;
        kg9 W;
        int i3;
        RecyclerView recyclerView = (RecyclerView) this.b;
        recyclerView.b.l(kg9Var);
        recyclerView.h(kg9Var);
        kg9Var.q(false);
        fua fuaVar = (fua) recyclerView.g0;
        fuaVar.getClass();
        int i4 = b99Var.b;
        int i5 = b99Var.c;
        View view = kg9Var.a;
        if (b99Var2 == null) {
            i2 = view.getLeft();
            i = view.getTop();
        } else {
            int i6 = b99Var2.b;
            i = b99Var2.c;
            i2 = i6;
        }
        if (!kg9Var.j() && (i4 != i2 || i5 != i)) {
            view.layout(i2, i, view.getWidth() + i2, view.getHeight() + i);
            z = fuaVar.r(kg9Var, b99Var, i4, i5, i2, i);
        } else {
            int i7 = kg9Var.h;
            int i8 = -1;
            if (i7 != -1) {
                for (int i9 = 0; i9 < recyclerView.getChildCount(); i9++) {
                    View childAt = recyclerView.getChildAt(i9);
                    if (childAt != null && (W = recyclerView.W(childAt)) != null && !W.j() && (i3 = W.h) >= 0 && i3 < i7 && i3 > i8) {
                        i8 = i3;
                    }
                }
            }
            kg9Var.i = (kg9Var.h - i8) + (i8 * 1000);
            fuaVar.s(kg9Var, b99Var);
            z = true;
        }
        if (z) {
            recyclerView.r0();
        }
    }

    @Override
    public final void onFirstFrameRendered() {
        Iterator it = ((jo8) this.b).h.iterator();
        while (it.hasNext()) {
            go8 go8Var = (go8) it.next();
            go8Var.i.execute(new fo8(go8Var.h, (byte) 2));
        }
    }

    @Override
    public final void onRenderedFirstFrame() {
        nm.h3(new vm9(this, (byte) 27));
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        n6a n6aVar = (n6a) this.b;
        if (i == 4) {
            n6aVar.dismiss();
            return;
        }
        nm.r(n6aVar.e0);
        nm.i3(n6aVar.e0, 16L);
    }

    @Override
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override
    public final void p(ImageReceiver imageReceiver) {
        ((ns9) this.b).u0(true);
    }

    @Override
    public final void p0() {
        Iterator it = ((jo8) this.b).h.iterator();
        while (it.hasNext()) {
            go8 go8Var = (go8) it.next();
            go8Var.i.execute(new fo8(go8Var.h, (byte) 1));
        }
    }

    @Override
    public final void q(int i) {
        ((x77) this.b).f();
    }

    public final void q0(kg9 kg9Var) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        vf9 vf9Var = recyclerView.y;
        View view = kg9Var.a;
        ij2 ij2Var = recyclerView.b;
        w37 w37Var = vf9Var.a;
        f98 f98Var = (f98) w37Var.b;
        int indexOfChild = ((RecyclerView) f98Var.b).indexOfChild(view);
        if (indexOfChild >= 0) {
            if (((ti2) w37Var.c).I(indexOfChild)) {
                w37Var.s0(view);
            }
            f98Var.B(indexOfChild);
        }
        ij2Var.h(view);
    }

    @Override
    public final void r(long j, boolean z) {
        av8 av8Var = (av8) this.b;
        if (!z) {
            av8Var.m(j);
            return;
        }
        ccf ccfVar = av8Var.e;
        if (ccfVar != null) {
            ccfVar.p0(j, true);
        } else if (av8Var.i()) {
            av8Var.I.m(j, true);
        } else {
            ccf ccfVar2 = av8Var.H;
            if (ccfVar2 != null) {
                ccfVar2.p0(j, false);
            }
        }
    }

    @Override
    public final xo6 r0() {
        return null;
    }

    @Override
    public final void s(long j, int i, le8 le8Var) {
        int i2 = ProfileStoriesView.w0;
        ((az8) this.b).f(true, false);
        le8Var.run();
    }

    @Override
    public final void s0(long j) {
        av8 av8Var = (av8) this.b;
        kgb kgbVar = av8Var.d;
        if (kgbVar == null) {
            return;
        }
        kgbVar.D = j;
        kgbVar.j = true;
        av8Var.w(true);
    }

    @Override
    public final CharSequence subSequence(int i, int i2) {
        if (i >= 0 && i <= i2 && i2 <= ((int[]) this.b).length) {
            StringBuilder sb = new StringBuilder();
            while (i < i2) {
                if (!l(i)) {
                    sb.append(charAt(i));
                    i++;
                } else {
                    ji6.l(rh4.p(i, "value at ", " is not a character but an ECI"));
                    return null;
                }
            }
            return sb;
        }
        as3.f(String.valueOf(i));
        return null;
    }

    @Override
    public final boolean t0(int i, View view) {
        rzc rzcVar;
        xkc xkcVar;
        switch (this.a) {
            case 9:
                return false;
            default:
                uqa uqaVar = (uqa) this.b;
                e eVar = uqaVar.k1;
                if (eVar == null) {
                    return false;
                }
                boolean q0 = uqaVar.q0();
                if (uqa.a0(i, q0) == null) {
                    return false;
                }
                if (q0) {
                    if (!pe2.w(5, eVar.getMessagesController().O0(Long.valueOf(uqaVar.W0.id)))) {
                        return false;
                    }
                    xkcVar = uqaVar.W0.main_tab;
                } else if (uqaVar.c1 != eVar.getUserConfig().e() || (rzcVar = uqaVar.X0) == null) {
                    return false;
                } else {
                    xkcVar = rzcVar.main_tab;
                }
                if (xkcVar != null && (i == uqa.b0(xkcVar) || uqaVar.I1 == i)) {
                    return false;
                }
                g16 K = g16.K(eVar, view);
                K.Z(aje.Z(nm.M(24.0f), aje.u0(aje.X5, uqaVar.u1)));
                K.b(2131232813, ki6.M0(2131746186, null), new fa4(this, q0, i, (byte) 5), false);
                K.c0();
                return true;
        }
    }

    public final String toString() {
        switch (this.a) {
            case 1:
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < ((int[]) this.b).length; i++) {
                    if (i > 0) {
                        sb.append(", ");
                    }
                    if (l(i)) {
                        sb.append("ECI(");
                        sb.append(k(i));
                        sb.append(')');
                    } else if (charAt(i) < 128) {
                        sb.append('\'');
                        sb.append(charAt(i));
                        sb.append('\'');
                    } else {
                        sb.append((int) charAt(i));
                    }
                }
                return sb.toString();
            default:
                return super.toString();
        }
    }

    @Override
    public final void u() {
        av8 av8Var = (av8) this.b;
        av8Var.s(null, null, true);
        xjb xjbVar = ((mjb) av8Var).G0;
        mjb mjbVar = xjbVar.b1;
        if (mjbVar != null) {
            mjbVar.s(null, null, true);
        }
        bjb bjbVar = xjbVar.z1;
        if (bjbVar != null) {
            bjbVar.h0();
        }
        njb njbVar = xjbVar.g1;
        if (njbVar != null) {
            njbVar.setHasRoundVideo(false);
        }
        kgb kgbVar = xjbVar.O1;
        if (kgbVar != null) {
            File file = kgbVar.o0;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                kgbVar = xjbVar.O1;
                kgbVar.o0 = null;
            }
            if (kgbVar.p0 != null) {
                try {
                    new File(xjbVar.O1.p0).delete();
                } catch (Exception unused2) {
                }
                xjbVar.O1.p0 = null;
            }
        }
    }

    @Override
    public final void u0(cdf cdfVar) {
        Iterator it = ((jo8) this.b).h.iterator();
        while (it.hasNext()) {
            go8 go8Var = (go8) it.next();
            laf a = laf.a(cdfVar, -9223372036854775807L);
            go8Var.i.execute(new o28(go8Var, go8Var.h, a, (byte) 18));
        }
    }

    @Override
    public final boolean v(String str, String str2, boolean z, n5c n5cVar, bic bicVar) {
        return false;
    }

    @Override
    public final wie x() {
        return ((bjb) this.b).m1;
    }

    @Override
    public final ae1 y() {
        bjb bjbVar = (bjb) this.b;
        bjbVar.V1 = true;
        return bjbVar.Y();
    }

    @Override
    public final void z(boolean z, float f) {
        av8 av8Var = (av8) this.b;
        kgb kgbVar = av8Var.d;
        if (kgbVar != null) {
            kgbVar.Z = f;
            kgbVar.j = true;
            ccf ccfVar = av8Var.e;
            if (ccfVar != null && ccfVar.U() != -9223372036854775807L) {
                av8Var.m(f * ((float) av8Var.e.U()));
            }
        }
    }

    @Override
    public final void z0(boolean z) {
        ((sg8) this.b).c.setAspectLock(z);
    }

    @Override
    public final void onRenderedFirstFrame(al alVar) {
    }

    private final void i0() {
    }

    @Override
    public final void A0() {
    }

    @Override
    public final void onDismiss() {
    }

    @Override
    public final void t() {
    }

    @Override
    public final void D(String str) {
    }

    @Override
    public final void c(boolean z) {
    }

    @Override
    public final void onSeekFinished(al alVar) {
    }

    @Override
    public final void onSeekStarted(al alVar) {
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override
    public final void w(p3d p3dVar) {
    }

    @Override
    public final void J(int i, Drawable drawable) {
    }

    @Override
    public final void onError(ccf ccfVar, Exception exc) {
    }

    @Override
    public final void A(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }

    public p77(View view) {
        this.a = (byte) 29;
        if (Build.VERSION.SDK_INT >= 30) {
            ?? ph8Var = new ph8(view, (byte) 20);
            ph8Var.c = view;
            this.b = ph8Var;
            return;
        }
        this.b = new ph8(view, (byte) 20);
    }

    public p77(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
