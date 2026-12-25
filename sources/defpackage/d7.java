package defpackage;

import android.animation.ValueAnimator;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.o;
public final class d7 implements TextWatcher {
    public final byte a;
    public final Object b;

    public d7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        ib ibVar;
        long j;
        oqb oqbVar;
        Object[] objArr;
        long j2;
        long j3;
        ArrayList arrayList;
        int[] iArr;
        int i;
        int i2;
        boolean z;
        String str;
        float f;
        String str2;
        int i3;
        long j4 = 0;
        float f2 = 0.0f;
        String str3 = null;
        boolean z2 = false;
        boolean z3 = false;
        r14 = false;
        boolean z4 = false;
        int i4 = 0;
        z2 = false;
        z2 = false;
        boolean z5 = true;
        switch (this.a) {
            case 0:
                return;
            case 1:
                String trim = editable.toString().trim();
                fd fdVar = ((bd) this.b).w;
                if (!TextUtils.equals(trim, fdVar.K)) {
                    fdVar.K = trim;
                    cn.r(fdVar.U);
                    cn.h3(fdVar.U, 300L);
                    return;
                }
                return;
            case 2:
                o oVar = (o) this.b;
                if (oVar.l0.d0 && (ibVar = oVar.m0) != null) {
                    if (editable != null) {
                        str3 = editable.toString();
                    }
                    ibVar.setInput(str3);
                    return;
                }
                return;
            case 3:
                vv0 vv0Var = (vv0) this.b;
                iv0 iv0Var = vv0Var.w0;
                TLRPC.TL_payments_starsRevenueStats h = fw0.g(vv0.l0(vv0Var)).h(vv0Var.b, false);
                if (h == null) {
                    j = 0;
                } else {
                    j = h.status.available_balance.amount;
                }
                if (!TextUtils.isEmpty(editable)) {
                    j4 = Long.parseLong(editable.toString());
                }
                vv0Var.c0 = j4;
                if (j4 > j) {
                    vv0Var.c0 = j;
                    vv0Var.a0 = true;
                    vv0Var.d0.setText(Long.toString(j));
                    ad adVar = vv0Var.d0;
                    adVar.setSelection(adVar.getText().length());
                    vv0Var.a0 = false;
                }
                if (vv0Var.c0 != j) {
                    z5 = false;
                }
                vv0Var.b0 = z5;
                cn.r(iv0Var);
                iv0Var.run();
                if (!vv0Var.a0) {
                    vv0Var.b0 = false;
                    return;
                }
                return;
            case 4:
                ve1 ve1Var = (ve1) this.b;
                if (ve1Var.f.getEditText().getLineCount() > 2 && editable != null && !TextUtils.isEmpty(editable.toString().trim())) {
                    z2 = true;
                }
                ve1Var.F(z2);
                return;
            case 5:
                nf1 nf1Var = (nf1) this.b;
                if (!nf1Var.K0 && nf1Var.J0 && (oqbVar = nf1Var.H0) != null) {
                    oqbVar.c = new SpannableStringBuilder(editable);
                    oqb oqbVar2 = nf1Var.H0;
                    long[] jArr = rqb.L;
                    ArrayList arrayList2 = new ArrayList();
                    int i5 = -1;
                    for (int i6 = 0; i6 <= editable.length(); i6++) {
                        if (i6 != editable.length() && !Character.isWhitespace(editable.charAt(i6))) {
                            if (i5 < 0) {
                                i5 = i6;
                            }
                        } else if (i5 >= 0) {
                            arrayList2.add(Integer.valueOf(i5));
                            arrayList2.add(Integer.valueOf(i6));
                            i5 = -1;
                        }
                    }
                    int size = arrayList2.size() / 2;
                    int[] iArr2 = oqbVar2.d;
                    if (iArr2 != null && iArr2.length == (size << 2)) {
                        objArr = 1;
                    } else {
                        objArr = null;
                    }
                    if (iArr2 != null && iArr2.length >= 4) {
                        j2 = iArr2[2];
                    } else {
                        j2 = oqbVar2.a;
                    }
                    if (iArr2 != null && iArr2.length >= 4) {
                        j3 = iArr2[iArr2.length - 1];
                    } else {
                        j3 = oqbVar2.b;
                    }
                    long max = Math.max(j2, j3);
                    int[] iArr3 = new int[size << 2];
                    while (i4 < size) {
                        int i7 = i4 << 2;
                        int i8 = i4 << 1;
                        iArr3[i7] = ((Integer) arrayList2.get(i8)).intValue();
                        iArr3[i7 + 1] = ((Integer) arrayList2.get(i8 + 1)).intValue();
                        int i9 = i7 + 2;
                        if (objArr != null) {
                            arrayList = arrayList2;
                            i = iArr2[i9];
                            iArr = iArr2;
                        } else {
                            arrayList = arrayList2;
                            iArr = iArr2;
                            i = (int) ((((max - j2) * i4) / size) + j2);
                        }
                        iArr3[i9] = i;
                        int i10 = i7 + 3;
                        if (objArr != null) {
                            i2 = iArr[i10];
                        } else {
                            i2 = (int) ((((i4 + 1) * (max - j2)) / size) + j2);
                        }
                        iArr3[i10] = i2;
                        i4++;
                        arrayList2 = arrayList;
                        iArr2 = iArr;
                    }
                    oqbVar2.d = iArr3;
                    nf1Var.H0.e = true;
                    return;
                }
                return;
            case 6:
                yh1 yh1Var = ((sh1) this.b).c;
                if (yh1Var.r.startsWith("@")) {
                    yh1Var.r = yh1Var.r.substring(1);
                }
                if (yh1Var.r.length() > 0) {
                    String str4 = "https://" + cq7.w1(yh1.i0(yh1Var)).S2 + "/" + yh1Var.r;
                    String a0 = uo6.a0("UsernameHelpLink", null, 2131743108, str4);
                    int indexOf = a0.indexOf(str4);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                    if (indexOf >= 0) {
                        spannableStringBuilder.setSpan(new q1((byte) 1, str4, yh1Var), indexOf, str4.length() + indexOf, 33);
                        return;
                    }
                    return;
                }
                return;
            case 7:
                TextUtils.isEmpty(((i52) this.b).S);
                ((i52) this.b).S = editable.toString().trim();
                cn.r(((i52) this.b).p0);
                if (!TextUtils.isEmpty(((i52) this.b).S)) {
                    i52 i52Var = (i52) this.b;
                    String str5 = i52Var.S;
                    if (str5 != null && str5.length() >= 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    i52Var.o0 = z;
                    i52 i52Var2 = (i52) this.b;
                    if (!TextUtils.equals(i52Var2.n0, i52Var2.S)) {
                        ((i52) this.b).d0.clear();
                        i52 i52Var3 = (i52) this.b;
                        i52Var3.q0 = 0;
                        i52Var3.r0 = false;
                    }
                    cn.h3(((i52) this.b).p0, 1500L);
                }
                cn.r(((i52) this.b).u0);
                if (!TextUtils.isEmpty(((i52) this.b).S)) {
                    i52 i52Var4 = (i52) this.b;
                    String str6 = i52Var4.S;
                    i52Var4.B0 = (str6 == null || str6.length() < 3 || TextUtils.isEmpty(cq7.w1(((i52) this.b).d.Q2).r4.X.f)) ? false : false;
                    i52 i52Var5 = (i52) this.b;
                    if (!TextUtils.equals(i52Var5.t0, i52Var5.S)) {
                        ((i52) this.b).e0.clear();
                        ((i52) this.b).v0 = false;
                    }
                    cn.h3(((i52) this.b).u0, 1500L);
                }
                ((i52) this.b).g0();
                return;
            case 8:
                String obj = editable.toString();
                boolean isEmpty = obj.isEmpty();
                l62 l62Var = (l62) this.b;
                if (!isEmpty) {
                    aa4 aa4Var = l62Var.V;
                    if (aa4Var != null) {
                        aa4Var.setText(uo6.M0(2131747736, null));
                    }
                } else {
                    zn9 adapter = l62Var.O.getAdapter();
                    l62 l62Var2 = (l62) this.b;
                    if (adapter != l62Var2.T) {
                        int c0 = l62.c0(l62Var2);
                        ((l62) this.b).V.setText(uo6.M0(2131747792, null));
                        ((l62) this.b).V.c();
                        l62 l62Var3 = (l62) this.b;
                        l62Var3.O.setAdapter(l62Var3.T);
                        ((l62) this.b).T.f();
                        if (c0 > 0) {
                            ((l62) this.b).P.g1(0, -c0);
                        }
                    }
                }
                h62 h62Var = ((l62) this.b).U;
                if (h62Var != null) {
                    if (h62Var.f != null) {
                        Utilities.g.a(h62Var.f);
                        h62Var.f = null;
                    }
                    int i11 = h62Var.h + 1;
                    h62Var.h = i11;
                    nv3 nv3Var = Utilities.g;
                    g62 g62Var = new g62(h62Var, obj, i11, (byte) 0);
                    h62Var.f = g62Var;
                    nv3Var.c(g62Var, 300L);
                    return;
                }
                return;
            case 9:
                String obj2 = editable.toString();
                boolean isEmpty2 = obj2.isEmpty();
                ya2 ya2Var = (ya2) this.b;
                ew ewVar = ya2Var.O;
                aa4 aa4Var2 = ya2Var.T;
                va2 va2Var = ya2Var.R;
                if (!isEmpty2) {
                    if (aa4Var2 != null) {
                        aa4Var2.setText(uo6.M0(2131747736, null));
                    }
                } else if (ewVar.getAdapter() != va2Var) {
                    int c02 = ya2.c0(ya2Var);
                    aa4Var2.c();
                    ewVar.setAdapter(va2Var);
                    va2Var.f();
                    if (c02 > 0) {
                        ya2Var.P.g1(0, -c02);
                    }
                }
                wa2 wa2Var = ya2Var.S;
                if (wa2Var != null) {
                    ya2 ya2Var2 = wa2Var.f;
                    ew ewVar2 = ya2Var2.O;
                    ArrayList arrayList3 = wa2Var.d;
                    arrayList3.clear();
                    wa2Var.e = obj2;
                    String M3 = cn.M3(obj2);
                    if (M3.startsWith("/")) {
                        M3 = M3.substring(1);
                    }
                    ArrayList arrayList4 = vh9.f(yuc.w0).b;
                    for (int i12 = 0; i12 < arrayList4.size(); i12++) {
                        uh9 uh9Var = (uh9) arrayList4.get(i12);
                        if (!vh9.g(uh9Var.b)) {
                            String M32 = cn.M3(uh9Var.b);
                            if (M32.startsWith(M3) || M32.contains(" ".concat(M3))) {
                                arrayList3.add(uh9Var);
                            }
                        }
                    }
                    zn9 adapter2 = ewVar2.getAdapter();
                    wa2 wa2Var2 = ya2Var2.S;
                    if (adapter2 != wa2Var2) {
                        ewVar2.setAdapter(wa2Var2);
                    }
                    wa2Var.f();
                    return;
                }
                return;
            case 10:
                id2 id2Var = (id2) this.b;
                id2Var.r.j(5L, id2Var.w.getText().toString(), null, null);
                ge0 ge0Var = id2Var.e;
                if (ge0Var != null) {
                    ge0Var.invalidate();
                    return;
                }
                return;
            case 11:
                ((xd2) this.b).i0();
                return;
            case 12:
                ai2 ai2Var = (ai2) this.b;
                bi2 bi2Var = ai2Var.e;
                if (!ai2Var.d) {
                    bi2Var.W = editable.toString();
                    vo9 N = bi2Var.b.N(bi2Var.y0);
                    if (N != null) {
                        bi2Var.z0(N.a);
                        return;
                    }
                    return;
                }
                return;
            case 13:
                bl2 bl2Var = (bl2) this.b;
                bl2Var.y = false;
                uk2 uk2Var = bl2Var.J;
                cn.r(uk2Var);
                if (TextUtils.isEmpty(bl2Var.f.getText())) {
                    bl2Var.H = null;
                    bl2Var.d.b();
                } else {
                    bl2Var.y = true;
                    cn.h3(uk2Var, 800L);
                }
                bl2Var.c.j3.O(true);
                bl2Var.n0();
                return;
            case 14:
                return;
            case 15:
                ((os2) this.b).g0();
                return;
            case 16:
                n33 n33Var = (n33) this.b;
                n33Var.O0();
                n33Var.W1 = editable.toString();
                n33Var.X1.O(true);
                return;
            case 17:
                st3 st3Var = (st3) this.b;
                if (!st3Var.P) {
                    byte b = st3Var.r;
                    if (b == 1) {
                        st3Var.R = st3Var.Q.length();
                        st3Var.L = editable.length();
                        if (editable.length() > 0 && !Character.isWhitespace(editable.charAt(editable.length() - 1))) {
                            z4 = true;
                        }
                        st3Var.S = z4;
                        return;
                    } else if (b == 3 && TextUtils.isEmpty(editable)) {
                        st3Var.n();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 18:
                r04 r04Var = (r04) this.b;
                if (r04Var.b2 != r04Var.getLineCount()) {
                    if (!r04Var.c2 && r04Var.getMeasuredWidth() > 0) {
                        r04Var.H(r04Var.b2, r04Var.getLineCount());
                    }
                    r04Var.b2 = r04Var.getLineCount();
                    return;
                }
                return;
            case 19:
                ((bo7) this.b).run();
                return;
            case 20:
                u34 u34Var = (u34) this.b;
                ImageView imageView = u34Var.r;
                n7 n7Var = u34Var.e;
                if (!u34Var.s) {
                    u34Var.d(false);
                    String obj3 = n7Var.getText().toString();
                    if (TextUtils.isEmpty(obj3)) {
                        str = null;
                    } else {
                        str = obj3;
                    }
                    vwc vwcVar = u34Var.x;
                    if (vwcVar != null) {
                        vwcVar.a(str, -1);
                    }
                    t34 t34Var = u34Var.h;
                    if (t34Var != null) {
                        t34Var.R1(null);
                        u34Var.h.S1(TextUtils.isEmpty(obj3), true);
                    }
                    if (n7Var != null) {
                        n7Var.animate().cancel();
                        ViewPropertyAnimator translationX = n7Var.animate().translationX(0.0f);
                        k93 k93Var = k93.h;
                        translationX.setInterpolator(k93Var).start();
                        if (imageView != null && u34Var.n != (!TextUtils.isEmpty(n7Var.getText()))) {
                            u34Var.n = !u34Var.n;
                            imageView.animate().cancel();
                            if (u34Var.n) {
                                imageView.setVisibility(0);
                            }
                            ViewPropertyAnimator animate = imageView.animate();
                            float f3 = 0.7f;
                            if (u34Var.n) {
                                f = 1.0f;
                            } else {
                                f = 0.7f;
                            }
                            ViewPropertyAnimator scaleX = animate.scaleX(f);
                            if (u34Var.n) {
                                f3 = 1.0f;
                            }
                            ViewPropertyAnimator scaleY = scaleX.scaleY(f3);
                            if (u34Var.n) {
                                f2 = 1.0f;
                            }
                            ViewPropertyAnimator duration = scaleY.alpha(f2).withEndAction(new b24(this, (byte) 7)).setInterpolator(k93Var).setDuration(320L);
                            if (u34Var.n) {
                                j4 = 240;
                            }
                            duration.setStartDelay(j4).start();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 21:
                b94 b94Var = (b94) this.b;
                b94Var.g(false);
                z84 z84Var = b94Var.d;
                String obj4 = z84Var.getText().toString();
                b94Var.b(obj4, true);
                a94 a94Var = b94Var.r;
                if (a94Var != null) {
                    a94Var.R1(null);
                    a94Var.S1(TextUtils.isEmpty(obj4), true);
                }
                b94Var.f(!TextUtils.isEmpty(obj4));
                if (z84Var != null) {
                    z84Var.clearAnimation();
                    z84Var.animate().translationX(0.0f).setInterpolator(k93.h).start();
                }
                b94Var.c(false);
                return;
            case 22:
                xa4 xa4Var = ((ya4) this.b).c;
                if (xa4Var != null) {
                    String trim2 = editable.toString().trim();
                    yq0 yq0Var = ((qq0) xa4Var).a;
                    yq0Var.p2 = trim2;
                    yq0Var.b1(false, false);
                    yq0Var.b1(true, true);
                    return;
                }
                return;
            case 23:
                eo4 eo4Var = ((bo4) this.b).e;
                if (!TextUtils.equals(editable, eo4Var.x)) {
                    eo4Var.n = !TextUtils.isEmpty(editable);
                    eo4Var.x = co.onlyEmojiSpans(editable);
                    un4 un4Var = eo4Var.M;
                    if (un4Var != null) {
                        un4Var.e(co.cloneSpans(eo4Var.x, -1, un4Var.s.getPaint().getFontMetricsInt(), 0.5f), true);
                    }
                    vn4 vn4Var = eo4Var.N;
                    if (vn4Var != null) {
                        nk nkVar = vn4Var.r;
                        if (eo4.v0(eo4Var.x)) {
                            if (eo4Var.y) {
                                i3 = 2131750658;
                            } else {
                                i3 = 2131750657;
                            }
                            str2 = uo6.M0(i3, null);
                        } else {
                            str2 = null;
                        }
                        nkVar.setText(str2);
                    }
                    if (eo4Var.s && TextUtils.isEmpty(eo4Var.x)) {
                        eo4.k0(eo4Var).setTitle(uo6.M0(2131750651, null));
                    } else {
                        eo4.m0(eo4Var).setTitle(co.cloneSpans(eo4Var.x, -1, eo4.l0(eo4Var).getTitleFontMetricsInt()));
                    }
                }
                eo4Var.s0(true);
                return;
            case 24:
                mz4 mz4Var = (mz4) this.b;
                if (!mz4Var.K.isEmpty() && editable.length() > 0 && mz4Var.N >= 0) {
                    mz4Var.N = -1;
                    mz4Var.f();
                }
                mz4Var.b();
                return;
            case 25:
                String lowerCase = editable.toString().trim().toLowerCase();
                g65 g65Var = (g65) this.b;
                if (!lowerCase.equals(g65Var.w1)) {
                    if (g65Var.Q1 > 0) {
                        z5 = false;
                    }
                    g65Var.w1 = lowerCase;
                    g65Var.A0();
                    bi6 bi6Var = g65Var.O1;
                    if (bi6Var != null) {
                        int i13 = g65Var.E1;
                        if (!z5) {
                            i13 -= g65Var.Q1;
                        }
                        bi6Var.g1(0, -i13);
                        return;
                    }
                    return;
                }
                return;
            case 26:
                q65 q65Var = (q65) this.b;
                q65Var.y = editable.toString();
                h65 h65Var = q65Var.J;
                cn.r(h65Var);
                cn.h3(h65Var, 250L);
                q65Var.m();
                return;
            case 27:
                ap5 ap5Var = (ap5) this.b;
                if (ap5Var.f.r.length() != 0) {
                    yo5 yo5Var = ap5Var.w;
                    boolean z6 = yo5Var.n;
                    if (!z6) {
                        ap5Var.X = true;
                        ap5Var.W = true;
                        if (!z6) {
                            yo5Var.n = true;
                            yo5Var.f();
                        }
                        ap5Var.n.setFastScrollVisible(false);
                        ap5Var.n.setVerticalScrollBarEnabled(true);
                    }
                    ap5Var.w.L(ap5Var.f.r.getText().toString());
                    ap5Var.s.e(true, false);
                    return;
                }
                ap5Var.X = false;
                ap5Var.W = false;
                yo5 yo5Var2 = ap5Var.w;
                if (yo5Var2.n) {
                    yo5Var2.n = false;
                    yo5Var2.f();
                }
                ap5Var.w.L(null);
                ap5Var.n.setFastScrollVisible(true);
                ap5Var.n.setVerticalScrollBarEnabled(false);
                ap5Var.C0(0);
                return;
            case 28:
                y3b y3bVar = ((fp5) this.b).w;
                if (editable.length() > 0) {
                    z3 = true;
                }
                y3bVar.a(z3, true);
                return;
            default:
                aq6 aq6Var = (aq6) this.b;
                if (!aq6Var.c) {
                    aq6Var.H = false;
                    aq6Var.y = editable.toString();
                    aq6Var.g0(true);
                    return;
                }
                return;
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        String charSequence2;
        boolean z;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                return;
            case 6:
                sh1 sh1Var = (sh1) obj;
                yh1 yh1Var = sh1Var.c;
                String str = yh1Var.r;
                if (charSequence == null) {
                    charSequence2 = "";
                } else {
                    charSequence2 = charSequence.toString();
                }
                yh1Var.r = charSequence2;
                yh1 yh1Var2 = sh1Var.c;
                uh1 uh1Var = yh1Var2.I;
                if (uh1Var != null && str != null) {
                    uh1Var.b(yh1Var2.r);
                    return;
                }
                return;
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
                return;
            case 14:
                no2 no2Var = (no2) obj;
                if (charSequence.length() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                no2Var.b2 = z;
                no2Var.Z1 = 0.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                no2Var.e2 = ofFloat;
                ofFloat.addUpdateListener(new av1(no2Var, (byte) 16));
                boolean z2 = no2Var.b2;
                ValueAnimator valueAnimator = no2Var.e2;
                if (!z2) {
                    y50.p(1.5f, valueAnimator);
                    no2Var.e2.setDuration(350L);
                } else {
                    valueAnimator.setDuration(220L);
                }
                no2Var.e2.start();
                no2Var.m();
                return;
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            default:
                return;
        }
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        String charSequence2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                t7 t7Var = (t7) obj;
                p7 p7Var = t7Var.L;
                if (p7Var != null) {
                    p7Var.l(t7Var.e);
                }
                t7Var.k();
                if (!t7Var.k0.isEmpty() && !TextUtils.isEmpty(t7Var.e.getText()) && t7Var.l0 >= 0) {
                    t7Var.l0 = -1;
                    t7Var.E();
                    return;
                }
                return;
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                return;
            case 6:
                sh1 sh1Var = (sh1) obj;
                yh1 yh1Var = sh1Var.c;
                String str = yh1Var.r;
                if (charSequence == null) {
                    charSequence2 = "";
                } else {
                    charSequence2 = charSequence.toString();
                }
                yh1Var.r = charSequence2;
                yh1 yh1Var2 = sh1Var.c;
                uh1 uh1Var = yh1Var2.I;
                if (uh1Var != null && str != null) {
                    uh1Var.b(yh1Var2.r);
                }
                if (!yh1Var.n) {
                    yh1Var.j0(yh1Var.r);
                    return;
                }
                return;
            case 7:
            case 8:
            case 9:
            case 10:
                return;
            case 11:
                xd2 xd2Var = (xd2) obj;
                if (!xd2Var.q0) {
                    String obj2 = xd2Var.b.getText().toString();
                    uh1 uh1Var2 = xd2Var.S;
                    if (uh1Var2 != null) {
                        uh1Var2.b(obj2);
                    }
                    xd2Var.j0(obj2);
                    return;
                }
                return;
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            default:
                return;
        }
    }

    private final void a(Editable editable) {
    }

    private final void b(Editable editable) {
    }

    private final void A(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void B(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void C(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void D(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void E(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void F(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void G(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void H(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void I(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void J(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void K(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void L(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void M(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void N(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void O(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void P(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void Q(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void R(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void S(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void T(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void U(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void V(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void W(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void X(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void Y(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void Z(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void a0(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void b0(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void c(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void c0(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void d(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void d0(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void e(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void e0(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void f(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void g(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void h(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void i(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void j(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void k(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void l(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void m(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void n(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void o(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void p(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void q(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void r(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void s(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void t(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void u(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void v(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void w(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void x(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void y(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void z(int i, int i2, int i3, CharSequence charSequence) {
    }
}
