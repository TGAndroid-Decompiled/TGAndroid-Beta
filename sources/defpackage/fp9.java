package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.text.style.URLSpan;
import android.view.View;
import j$.util.Comparator$CC;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.l;
public final class fp9 {
    public int A;
    public final int B;
    public int C;
    public wue D;
    public hc2 E;
    public ac2 F;
    public a61 G;
    public Paint H;
    public ore I;
    public ge6 J;
    public final RectF K;
    public boolean L;
    public int M;
    public float N;
    public boolean O;
    public fp9 P;
    public View Q;
    public rsa R;
    public int S;
    public int T;
    public un U;
    public float V;
    public bo9 W;
    public int X;
    public IdentityHashMap Y;
    public final int a;
    public final z77 b;
    public trc c;
    public boolean d;
    public final ArrayList e;
    public final ArrayList f;
    public final ArrayList g;
    public final ArrayList h;
    public Drawable i;
    public final HashMap j;
    public final HashMap k;
    public final ArrayList l;
    public final HashMap m;
    public final ArrayList n;
    public final ArrayList o;
    public final ArrayList p;
    public CharSequence q;
    public gm7 r;
    public boolean s;
    public float t;
    public boolean u;
    public boolean v;
    public final TextPaint w;
    public final TextPaint x;
    public final pf9 y;
    public final oh2 z;

    public fp9(int i, int i2, wue wueVar) {
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.g = new ArrayList();
        this.h = new ArrayList();
        this.j = new HashMap();
        this.k = new HashMap();
        this.l = new ArrayList();
        this.m = new HashMap();
        this.n = new ArrayList();
        this.o = new ArrayList();
        this.p = new ArrayList();
        this.q = "";
        this.t = 1.0f;
        TextPaint textPaint = new TextPaint(1);
        this.w = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        this.x = textPaint2;
        this.y = new pf9(null);
        this.z = new oh2((byte) 20);
        this.K = new RectF();
        this.b = null;
        this.a = i;
        this.B = i2;
        this.D = wueVar;
        int i3 = oia.S0;
        this.M = i3;
        this.N = pm.p;
        textPaint.setTextSize(pm.M(i3));
        textPaint2.setTextSize(pm.M(this.M));
    }

    public static float J(int i, int i2, float[] fArr) {
        float f = 0.0f;
        while (i < i2) {
            f += fArr[i];
            i++;
        }
        return 1000.0f / Math.max(1.0E-4f, f);
    }

    public static String M(glc glcVar, emc emcVar, int i) {
        if (!TextUtils.isEmpty(emcVar.num)) {
            boolean endsWith = emcVar.num.endsWith(".");
            String str = emcVar.num;
            if (endsWith) {
                return str;
            }
            return of4.r(str, ".");
        } else if (TLObject.hasFlag(emcVar.flags, 8)) {
            return loa.l(new StringBuilder(), emcVar.value, ".");
        } else {
            if (TLObject.hasFlag(glcVar.flags, 1)) {
                StringBuilder sb = new StringBuilder();
                int i2 = glcVar.start;
                if (glcVar.reversed) {
                    i = -i;
                }
                sb.append(i2 + i);
                sb.append(".");
                return sb.toString();
            }
            return (i + 1) + ".";
        }
    }

    public static boolean N(int i, ArrayList arrayList) {
        if (i > 0 && (arrayList.get(i - 1) instanceof ilc)) {
            return true;
        }
        return false;
    }

    public static int Q(int i, int i2) {
        if (i2 == 0) {
            return i;
        }
        return (i & (-16)) | i2;
    }

    public static void Y(StringBuilder sb, ArrayList arrayList, ArrayList arrayList2) {
        int i = 0;
        while (i < arrayList.size() && i < arrayList2.size() && arrayList.get(i) == arrayList2.get(i)) {
            i++;
        }
        while (arrayList.size() > i) {
            sb.append("</blockquote>");
            arrayList.remove(arrayList.size() - 1);
        }
        while (arrayList.size() < arrayList2.size()) {
            sb.append("<blockquote>");
            arrayList.add((yn9) arrayList2.get(arrayList.size()));
        }
    }

    public static SpannableStringBuilder Z(CharSequence charSequence) {
        cp9[] cp9VarArr;
        int i;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        for (cp9 cp9Var : (cp9[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), cp9.class)) {
            int spanStart = spannableStringBuilder.getSpanStart(cp9Var);
            int spanEnd = spannableStringBuilder.getSpanEnd(cp9Var);
            if (spanEnd > spanStart) {
                int i2 = cp9Var.b;
                if ((i2 & 16) != 0) {
                    i = 1;
                } else {
                    i = 0;
                }
                if ((i2 & 32) != 0) {
                    i |= 2;
                }
                if ((i2 & 64) != 0) {
                    i |= 16;
                }
                if ((i2 & 128) != 0) {
                    i |= 8;
                }
                if ((i2 & 256) != 0) {
                    i |= 4;
                }
                if ((i2 & 2048) != 0) {
                    i |= 16384;
                }
                if ((i2 & 4096) != 0) {
                    i |= 32768;
                }
                if ((i2 & 8192) != 0) {
                    i |= 65536;
                }
                if (i != 0) {
                    ?? obj = new Object();
                    obj.a = i;
                    spannableStringBuilder.setSpan(new rte(obj, 0), spanStart, spanEnd, 33);
                }
            }
        }
        return spannableStringBuilder;
    }

    public static void a(StringBuilder sb, CharSequence charSequence, int i, int i2, boolean z) {
        String str;
        String str2;
        if (i2 > i) {
            SpannableStringBuilder Z = Z(charSequence.subSequence(i, i2));
            StringBuilder sb2 = new StringBuilder();
            vm9.g(sb2, Z);
            String sb3 = sb2.toString();
            if (sb3.isEmpty()) {
                return;
            }
            if (z) {
                str = "<cite>";
            } else {
                str = "<p>";
            }
            sb.append(str);
            sb.append(sb3);
            if (z) {
                str2 = "</cite>";
            } else {
                str2 = "</p>";
            }
            sb.append(str2);
        }
    }

    public static void d(StringBuilder sb, ArrayList arrayList) {
        String str;
        while (!arrayList.isEmpty()) {
            if (((Boolean) of4.o(1, arrayList)).booleanValue()) {
                str = "</ol>";
            } else {
                str = "</ul>";
            }
            sb.append(str);
        }
    }

    public static defpackage.r77[] e(float[] r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fp9.e(float[]):r77[]");
    }

    public static int q(wjc wjcVar) {
        if (wjcVar instanceof wkc) {
            return 1;
        }
        if (wjcVar instanceof xkc) {
            return 2;
        }
        if (wjcVar instanceof ykc) {
            return 3;
        }
        if (wjcVar instanceof zkc) {
            return 4;
        }
        if (wjcVar instanceof alc) {
            return 5;
        }
        if (wjcVar instanceof blc) {
            return 6;
        }
        if ((wjcVar instanceof dkc) || (wjcVar instanceof ekc)) {
            return 9;
        }
        if (wjcVar instanceof mlc) {
            return 12;
        }
        if (wjcVar instanceof tkc) {
            return 7;
        }
        return 0;
    }

    public static String w(urc urcVar) {
        StringBuilder sb = new StringBuilder();
        x(urcVar, sb);
        return sb.toString();
    }

    public static void x(urc urcVar, StringBuilder sb) {
        if (urcVar instanceof ssc) {
            sb.append(((ssc) urcVar).text_plain);
        } else if (urcVar instanceof gsc) {
            gsc gscVar = (gsc) urcVar;
            if (!eq9.j(gscVar.new_text)) {
                x(gscVar.new_text, sb);
            } else if (!eq9.j(gscVar.old_text)) {
                x(gscVar.old_text, sb);
            }
        } else if (urcVar instanceof dsc) {
            for (int i = 0; i < urcVar.texts.size(); i++) {
                x(urcVar.texts.get(i), sb);
            }
        } else {
            urc urcVar2 = urcVar.text;
            if (urcVar2 != null) {
                x(urcVar2, sb);
            }
        }
    }

    public static qte y(int i) {
        ?? obj = new Object();
        obj.a = i;
        return obj;
    }

    public static boolean z(dnc dncVar) {
        if ((dncVar instanceof gnc) || ((dncVar instanceof fnc) && (dncVar.flags & 1) != 0)) {
            return true;
        }
        return false;
    }

    public final boolean A() {
        hc2 hc2Var = this.E;
        if (hc2Var != null && hc2Var.Gb > 0) {
            return true;
        }
        return false;
    }

    public final boolean B() {
        ln lnVar;
        if (E()) {
            int i = 0;
            while (true) {
                ArrayList arrayList = this.n;
                if (i >= arrayList.size()) {
                    break;
                }
                kte kteVar = (kte) arrayList.get(i);
                if ((kteVar instanceof ep9) && (lnVar = ((ep9) kteVar).I) != null && !lnVar.a.isEmpty()) {
                    return true;
                }
                i++;
            }
        }
        return false;
    }

    public final boolean C() {
        z77 z77Var = this.b;
        if (z77Var != null) {
            z77Var.getClass();
            if (oia.B0 && !z77Var.c4()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean D() {
        z77 z77Var = this.b;
        if (z77Var != null && z77Var.c4()) {
            return true;
        }
        return false;
    }

    public final boolean E() {
        gm7 gm7Var = this.r;
        if (gm7Var != null && gm7Var.h) {
            return false;
        }
        return true;
    }

    public final boolean F() {
        hc2 hc2Var = this.E;
        if (hc2Var != null && hc2Var.Y2()) {
            return true;
        }
        return false;
    }

    public final boolean G() {
        kte[] M;
        bo9 bo9Var = this.W;
        if (bo9Var != null && (M = bo9Var.M()) != null) {
            for (kte kteVar : M) {
                if (kteVar instanceof ep9) {
                    ep9 ep9Var = (ep9) kteVar;
                    if (ep9Var.Q != null || ep9Var.U != null) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean H() {
        trc trcVar = this.c;
        if (trcVar != null && trcVar.rtl) {
            return true;
        }
        return false;
    }

    public final void I(fp9 fp9Var) {
        boolean z;
        boolean z2;
        float f;
        String str;
        String str2;
        ukc ukcVar;
        int i;
        boolean z3;
        int i2;
        int i3;
        boolean z4;
        int i4 = 0;
        this.A = 0;
        this.C = 0;
        View view = this.Q;
        ArrayList arrayList = this.g;
        if (view != null) {
            for (int i5 = 0; i5 < arrayList.size(); i5++) {
                bo9 bo9Var = (bo9) arrayList.get(i5);
                View view2 = bo9Var.b0;
                if (view2 != null && view2 == view) {
                    bo9Var.W();
                    CheckBoxBase checkBoxBase = bo9Var.r;
                    if (checkBoxBase != null) {
                        checkBoxBase.l = false;
                    }
                    bo9Var.b0 = null;
                }
            }
        }
        this.e.clear();
        this.f.clear();
        arrayList.clear();
        this.h.clear();
        this.j.clear();
        this.k.clear();
        this.l.clear();
        this.m.clear();
        this.n.clear();
        this.o.clear();
        this.p.clear();
        this.q = "";
        this.M = oia.S0;
        this.N = pm.p;
        this.w.setTextSize(pm.M(oia.S0));
        this.x.setTextSize(pm.M(oia.S0));
        this.d = false;
        this.c = null;
        z77 z77Var = this.b;
        if (z77Var != null && z77Var.k != null && z77Var.H0() != null) {
            trc H0 = z77Var.H0();
            this.c = H0;
            this.d = H0.part;
            this.P = fp9Var;
            ArrayList arrayList2 = new ArrayList(this.c.blocks.size());
            ArrayList arrayList3 = new ArrayList(this.c.blocks.size());
            for (int i6 = 0; i6 < this.c.blocks.size(); i6++) {
                wjc wjcVar = this.c.blocks.get(i6);
                if (wjcVar instanceof ukc) {
                    ukc ukcVar2 = (ukc) wjcVar;
                    ArrayList b = qbi.b(ukcVar2.blocks);
                    if (b != null) {
                        for (int i7 = 0; i7 < b.size(); i7++) {
                            arrayList2.add((wjc) b.get(i7));
                            arrayList3.add(ukcVar2);
                        }
                    }
                } else {
                    arrayList2.add(wjcVar);
                    arrayList3.add(null);
                }
            }
            HashMap hashMap = new HashMap();
            int i8 = 0;
            ukc ukcVar3 = null;
            String str3 = null;
            String str4 = "after:";
            while (i8 < arrayList2.size()) {
                wjc wjcVar2 = (wjc) arrayList2.get(i8);
                ukc ukcVar4 = (ukc) arrayList3.get(i8);
                if (ukcVar4 == ukcVar3 && i8 != 0) {
                    ukcVar = ukcVar3;
                    str2 = str4;
                } else {
                    if (ukcVar4 != null && ukcVar4.id != null) {
                        String str5 = "group:" + ukcVar4.id;
                        if (hashMap.containsKey(str5)) {
                            i = ((Integer) hashMap.get(str5)).intValue();
                        } else {
                            i = i4;
                        }
                        hashMap.put(str5, Integer.valueOf(i + 1));
                        if (i != 0) {
                            str5 = str5 + "#" + i;
                        }
                        str4 = str5;
                        str = "after:".concat(str4);
                    } else {
                        str = str4;
                    }
                    str2 = str;
                    str3 = str4;
                    ukcVar = ukcVar4;
                }
                int size = arrayList.size();
                String str6 = str3;
                bo9 j = j(wjcVar2, 0, new Rect(), 0, N(i8, arrayList2));
                for (int i9 = size; i9 < arrayList.size(); i9++) {
                    ((bo9) arrayList.get(i9)).P = str6;
                    bo9 bo9Var2 = (bo9) arrayList.get(i9);
                    if (ukcVar4 != null && ukcVar4.no_animate) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    bo9Var2.Q = z4;
                }
                if ((j instanceof vo9) && (((z3 = wjcVar2 instanceof ilc)) || l.H(wjcVar2))) {
                    vo9 vo9Var = (vo9) j;
                    if (i8 == 0 && z3) {
                        i2 = 0;
                    } else {
                        i2 = vo9Var.f0;
                    }
                    if (i8 == arrayList2.size() - 1) {
                        i3 = 0;
                    } else {
                        i3 = vo9Var.g0;
                    }
                    vo9Var.k0(i2, i3);
                }
                i8++;
                str3 = str6;
                ukcVar3 = ukcVar;
                str4 = str2;
                i4 = 0;
            }
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                bo9 bo9Var3 = (bo9) arrayList.get(i10);
                if ((bo9Var3 instanceof vo9) && bo9Var3.w > 0) {
                    if (i10 > 0 && ((bo9) arrayList.get(i10 - 1)).w > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    int i11 = i10 + 1;
                    if (i11 < arrayList.size() && ((bo9) arrayList.get(i11)).w > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    vo9 vo9Var2 = (vo9) bo9Var3;
                    float f2 = 6.0f;
                    if (z) {
                        f = 3.0f;
                    } else {
                        f = 6.0f;
                    }
                    int M = pm.M(f);
                    if (z2) {
                        f2 = 3.0f;
                    }
                    vo9Var2.k0(M, pm.M(f2));
                }
            }
            this.P = null;
            if (this.r != null) {
                for (int i12 = 0; i12 < arrayList.size(); i12++) {
                    ((bo9) arrayList.get(i12)).O = this.r;
                }
                this.r.k(p());
            }
            if (view != null) {
                for (int i13 = 0; i13 < arrayList.size(); i13++) {
                    ((bo9) arrayList.get(i13)).o(view);
                }
            }
            P();
            W();
        }
    }

    public final boolean K(trc trcVar, int i) {
        if (this.c == trcVar && this.M == oia.S0 && Math.abs(this.N - pm.p) <= 0.1f && i == this.B) {
            return false;
        }
        return true;
    }

    public final boolean L(android.view.MotionEvent r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fp9.L(android.view.MotionEvent):boolean");
    }

    public final ArrayList O(int i) {
        ArrayList arrayList = new ArrayList();
        if (i >= 0) {
            ArrayList arrayList2 = this.h;
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                yn9 yn9Var = (yn9) obj;
                if (i >= yn9Var.a && i <= yn9Var.b) {
                    arrayList.add(yn9Var);
                }
            }
            Collections.sort(arrayList, new eh7((byte) 26));
        }
        return arrayList;
    }

    public final void P() {
        ArrayList arrayList;
        this.A = 0;
        this.C = 0;
        ArrayList arrayList2 = this.n;
        arrayList2.clear();
        ArrayList arrayList3 = this.o;
        arrayList3.clear();
        ArrayList arrayList4 = this.p;
        arrayList4.clear();
        int i = 0;
        while (true) {
            arrayList = this.g;
            if (i >= arrayList.size()) {
                break;
            }
            this.C = Math.max(this.C, ((bo9) arrayList.get(i)).L());
            i++;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            bo9 bo9Var = (bo9) arrayList.get(i2);
            if (bo9Var instanceof uo9) {
                uo9 uo9Var = (uo9) bo9Var;
                int i3 = this.C;
                int i4 = uo9Var.k0;
                int i5 = uo9Var.j0;
                Rect rect = uo9Var.b;
                int max = Math.max(i4, Math.min(i5, Math.max(0, (i3 - rect.left) - rect.right)));
                uo9Var.l0 = max;
                fqe fqeVar = uo9Var.d0;
                fqeVar.setRenderWidth(max);
                uo9Var.m0 = fqeVar.getRenderHeight();
            }
        }
        StringBuilder sb = new StringBuilder();
        int i6 = 0;
        for (int i7 = 0; i7 < arrayList.size(); i7++) {
            bo9 bo9Var2 = (bo9) arrayList.get(i7);
            boolean T = bo9Var2.T();
            bo9Var2.S = i6;
            bo9Var2.T = 0;
            bo9Var2.W = T;
            Rect rect2 = bo9Var2.b;
            bo9Var2.a0(rect2.left, rect2.top + i6, i7);
            if (T) {
                kte[] M = bo9Var2.M();
                if (M != null) {
                    for (kte kteVar : M) {
                        if (kteVar != null && kteVar.a() != null) {
                            if (sb.length() > 0) {
                                sb.append('\n');
                            }
                            arrayList3.add(Integer.valueOf(sb.length()));
                            arrayList4.add(Integer.valueOf(i7));
                            arrayList2.add(kteVar);
                            CharSequence text = kteVar.a().getText();
                            if (text != null) {
                                sb.append(text);
                            }
                        }
                    }
                }
                int J = bo9Var2.J();
                bo9Var2.T = J;
                i6 += J;
            }
        }
        this.A = i6;
        this.q = sb;
    }

    public final void R(int i, int i2) {
        if (this.S != i || this.T != i2) {
            this.S = i;
            this.T = i2;
            int i3 = 0;
            while (true) {
                ArrayList arrayList = this.g;
                if (i3 < arrayList.size()) {
                    bo9 bo9Var = (bo9) arrayList.get(i3);
                    if (bo9Var instanceof ho9) {
                        ho9 ho9Var = (ho9) bo9Var;
                        ep9 ep9Var = ho9Var.d0;
                        ep9Var.c = (pm.M(53.0f) + (ho9Var.Y - ho9Var.a.S)) - ep9Var.f;
                    }
                    i3++;
                } else {
                    return;
                }
            }
        }
    }

    public final void S(hc2 hc2Var, ac2 ac2Var) {
        this.E = hc2Var;
        this.F = ac2Var;
    }

    public final void T(CharacterStyle characterStyle, SpannableStringBuilder spannableStringBuilder, int i, int i2) {
        if (characterStyle instanceof cp9) {
            int i3 = ((cp9) characterStyle).b;
            cp9[] cp9VarArr = (cp9[]) spannableStringBuilder.getSpans(i, i2, cp9.class);
            if (cp9VarArr != null && cp9VarArr.length > 0) {
                Arrays.sort(cp9VarArr, Comparator$CC.comparingInt(new ko1(spannableStringBuilder, (byte) 2)));
                for (int i4 = 0; i4 < cp9VarArr.length; i4++) {
                    int spanStart = spannableStringBuilder.getSpanStart(cp9VarArr[i4]);
                    int spanEnd = spannableStringBuilder.getSpanEnd(cp9VarArr[i4]);
                    if (spanStart > i) {
                        U(spannableStringBuilder, i, spanStart, i3);
                    }
                    i = Math.max(i, spanEnd);
                }
                if (i < i2) {
                    U(spannableStringBuilder, i, i2, i3);
                    return;
                }
                return;
            }
            U(spannableStringBuilder, i, i2, i3);
            return;
        }
        spannableStringBuilder.setSpan(characterStyle, i, i2, 33);
    }

    public final void U(SpannableStringBuilder spannableStringBuilder, int i, int i2, int i3) {
        boolean z;
        while (i < i2) {
            int nextSpanTransition = spannableStringBuilder.nextSpanTransition(i, i2, URLSpan.class);
            if (((URLSpan[]) spannableStringBuilder.getSpans(i, nextSpanTransition, URLSpan.class)).length > 0) {
                z = true;
            } else {
                z = false;
            }
            spannableStringBuilder.setSpan(new cp9(this, i3, z), i, nextSpanTransition, 33);
            i = nextSpanTransition;
        }
    }

    public final void V(gm7 gm7Var) {
        this.r = gm7Var;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.g;
            if (i < arrayList.size()) {
                ((bo9) arrayList.get(i)).O = gm7Var;
                arrayList.get(i);
                ((bo9) arrayList.get(i)).getClass();
                i++;
            } else {
                return;
            }
        }
    }

    public final void W() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.g;
            if (i < arrayList.size()) {
                ((bo9) arrayList.get(i)).e0();
                i++;
            } else {
                return;
            }
        }
    }

    public final boolean X() {
        ArrayList arrayList = this.g;
        if (arrayList.isEmpty()) {
            return false;
        }
        bo9 bo9Var = (bo9) arrayList.get(0);
        if (!(bo9Var instanceof oo9) && !(bo9Var instanceof ap9) && !(bo9Var instanceof go9) && !(bo9Var instanceof so9) && !(bo9Var instanceof fq9)) {
            return false;
        }
        return true;
    }

    public final void a0(int i) {
        ep9 ep9Var;
        View view;
        boolean z;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.n;
            if (i2 < arrayList.size()) {
                kte kteVar = (kte) arrayList.get(i2);
                if ((kteVar instanceof ep9) && (view = (ep9Var = (ep9) kteVar).W) != null) {
                    pn.release(view, ep9Var.I);
                    ep9Var.I = null;
                    View view2 = ep9Var.W;
                    if (ep9Var.a.v && !ep9Var.w) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ep9Var.I = pn.update(i, view2, z, (ln) null, ep9Var.b);
                }
                i2++;
            } else {
                return;
            }
        }
    }

    public final void b(View view) {
        View view2 = this.Q;
        if (view != view2) {
            if (view2 != null) {
                f(view2);
            }
            this.Q = view;
            int i = 0;
            while (true) {
                ArrayList arrayList = this.g;
                if (i < arrayList.size()) {
                    ((bo9) arrayList.get(i)).o(view);
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final void c(defpackage.iqb r10, defpackage.s8d r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fp9.c(iqb, s8d):void");
    }

    public final void f(View view) {
        View view2 = this.Q;
        if (view2 == view && view2 != null) {
            rsa rsaVar = this.R;
            if (rsaVar != null) {
                rsaVar.b(view);
                this.R = null;
            }
            this.Q = null;
            int i = 0;
            while (true) {
                ArrayList arrayList = this.g;
                if (i >= arrayList.size()) {
                    break;
                }
                bo9 bo9Var = (bo9) arrayList.get(i);
                View view3 = bo9Var.b0;
                if (view3 != null && view3 == view) {
                    bo9Var.W();
                    CheckBoxBase checkBoxBase = bo9Var.r;
                    if (checkBoxBase != null) {
                        checkBoxBase.l = false;
                    }
                    bo9Var.b0 = null;
                }
                i++;
            }
            if (view == this.E) {
                this.E = null;
                this.F = null;
            }
        }
    }

    public final void g(Canvas canvas, int i, int i2, nc2 nc2Var) {
        int i3;
        boolean z;
        float f;
        float f2;
        fp9 fp9Var;
        nc2 nc2Var2;
        int i4;
        int i5;
        boolean z2;
        ac2 ac2Var;
        R(i, i2);
        if (D()) {
            i3 = ave.Sc;
        } else {
            i3 = ave.Rc;
        }
        this.w.linkColor = ave.u0(i3, this.D);
        boolean z3 = this.d;
        int min = Math.min(this.A, pm.M(900.0f));
        if (z3) {
            canvas.saveLayerAlpha(-i, 0.0f, this.C + i2, min, 255, 31);
        }
        hc2 hc2Var = this.E;
        boolean z4 = false;
        if (hc2Var != null && hc2Var.qd > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            float f3 = hc2Var.od - hc2Var.x0;
            f2 = hc2Var.qd + f3;
            f = f3;
            nc2Var2 = nc2Var;
            fp9Var = this;
        } else {
            f = 0.0f;
            f2 = 0.0f;
            fp9Var = this;
            nc2Var2 = nc2Var;
        }
        fp9Var.h(canvas, nc2Var2, z, f, f2);
        if (z3) {
            RectF rectF = pm.P;
            rectF.set(-i, min - pm.M(32.0f), this.C + i2, min);
            this.z.l(canvas, rectF, 3, 1.0f);
            canvas.restore();
            if (D()) {
                i4 = ave.Ib;
            } else {
                i4 = ave.vd;
            }
            int u0 = ave.u0(i4, this.D);
            if (this.I == null) {
                this.I = new ore(rf6.M0(2131744862, null), 16.0f, pm.o());
            }
            a61 a61Var = this.G;
            if (a61Var == null) {
                this.G = new a61(this.Q, 1.5f, 2.0f);
            } else {
                View view = a61Var.a;
                View view2 = this.Q;
                if (view != view2) {
                    a61Var.a = view2;
                }
            }
            Paint paint = this.H;
            if (paint == null) {
                paint = new Paint(1);
                this.H = paint;
            }
            paint.setColor(ave.q1(0.1f, u0));
            float f4 = this.I.c;
            int i6 = this.C;
            float f5 = (((i6 + i5) + this.T) / 2.0f) - this.S;
            float M = pm.M(4.0f) + min;
            float M2 = (((this.C + this.S) + this.T) - pm.M(24.0f)) / 2.0f;
            RectF rectF2 = this.K;
            rectF2.set(f5 - M2, M, f5 + M2, pm.M(42.0f) + M);
            hc2 hc2Var2 = this.E;
            if (hc2Var2 != null && (ac2Var = this.F) != null && ac2Var.j1(hc2Var2, 7)) {
                z2 = true;
            } else {
                z2 = false;
            }
            ge6 ge6Var = this.J;
            if (ge6Var != null && !z2 && !ge6Var.c() && !this.J.d()) {
                this.J.a();
            }
            ge6 ge6Var2 = this.J;
            if (ge6Var2 == null) {
                if (z2) {
                    ge6 ge6Var3 = new ge6();
                    this.J = ge6Var3;
                    ge6Var3.x.setStrokeWidth(pm.M(1.25f));
                    this.J.D = true;
                }
            } else if (z2 && (ge6Var2.c() || this.J.d())) {
                ge6 ge6Var4 = this.J;
                ge6Var4.b = -1L;
                ge6Var4.c = -1L;
            }
            ge6 ge6Var5 = this.J;
            if (ge6Var5 != null) {
                ge6Var5.g(ave.q1(0.1f, u0), ave.q1(0.3f, u0), ave.q1(0.3f, u0), ave.q1(1.2f, u0));
            }
            float a = this.G.a(0.075f);
            if (a != 1.0f) {
                z4 = true;
            }
            if (z4) {
                canvas.save();
                canvas.scale(a, a, rectF2.centerX(), rectF2.centerY());
            }
            canvas.drawRoundRect(rectF2, pm.M(8.0f), pm.M(8.0f), this.H);
            ge6 ge6Var6 = this.J;
            if (ge6Var6 != null && !ge6Var6.c()) {
                this.J.e(rectF2);
                this.J.j(8.0f);
                this.J.draw(canvas);
                View view3 = this.Q;
                if (view3 != null) {
                    view3.invalidate();
                }
            }
            this.I.c(rectF2.centerX() - (f4 / 2.0f), rectF2.centerY(), 1.0f, u0, canvas);
            if (z4) {
                canvas.restore();
            }
        }
    }

    public final void h(Canvas canvas, nc2 nc2Var, boolean z, float f, float f2) {
        boolean z2;
        float f3;
        View view;
        float f4;
        float f5;
        boolean z3;
        boolean z4;
        float f6;
        float f7;
        float V1;
        Canvas canvas2;
        ho9 ho9Var;
        float f8;
        float f9;
        float f10;
        int i;
        int i2;
        boolean z5;
        float f11;
        float f12;
        float f13;
        int J;
        float f14;
        float f15;
        int i3;
        float f16;
        int J2;
        int i4;
        Canvas canvas3 = canvas;
        float f17 = 0.0f;
        float f18 = 1.0f;
        int i5 = 0;
        if (!this.h.isEmpty()) {
            ArrayList arrayList = this.h;
            int size = arrayList.size();
            int i6 = 0;
            while (i6 < size) {
                int i7 = i6 + 1;
                yn9 yn9Var = (yn9) arrayList.get(i6);
                int r = r(yn9Var.a, nc2Var);
                int i8 = yn9Var.b;
                ArrayList arrayList2 = this.g;
                float f19 = 4.0f;
                if (i8 >= 0 && i8 < arrayList2.size() && nc2Var != null && (this.s || this.u)) {
                    float max = Math.max(f17, Math.min(1.0f, nc2Var.N1));
                    bo9 bo9Var = (bo9) arrayList2.get(i8);
                    int d = c50.d(4.0f, bo9Var.b.bottom, i5);
                    float f20 = bo9Var.U + bo9Var.V;
                    if (bo9Var.X) {
                        i4 = d;
                    } else {
                        i4 = i5;
                    }
                    float f21 = f20 - i4;
                    float f22 = bo9Var.S + bo9Var.T;
                    if (!bo9Var.W) {
                        d = i5;
                    }
                    i3 = Math.round(pm.V1(f21, f22 - d, max));
                } else {
                    int i9 = i5;
                    int i10 = i9;
                    while (true) {
                        if (i9 < arrayList2.size()) {
                            bo9 bo9Var2 = (bo9) arrayList2.get(i9);
                            boolean T = bo9Var2.T();
                            Rect rect = bo9Var2.b;
                            if (T) {
                                float f23 = f19;
                                if (nc2Var != null && (this.s || this.u)) {
                                    J2 = pm.Y1(Math.max(f17, Math.min(1.0f, nc2Var.N1)), bo9Var2.V, bo9Var2.T);
                                } else {
                                    J2 = bo9Var2.J();
                                }
                                int i11 = J2 + i10;
                                if (i9 == i8 && rect.bottom > pm.M(f23)) {
                                    f16 = f23;
                                    i11 = dd8.e(f16, rect.bottom, i11);
                                } else {
                                    f16 = f23;
                                }
                                i10 = i11;
                            } else {
                                f16 = f19;
                            }
                            if (i9 == i8) {
                                i3 = i10;
                                break;
                            }
                            i9++;
                            f19 = f16;
                            f17 = 0.0f;
                        } else {
                            i3 = this.A;
                            break;
                        }
                    }
                }
                int i12 = yn9Var.b;
                ArrayList arrayList3 = this.g;
                float f24 = 1.0f;
                for (int i13 = yn9Var.a; i13 < Math.min(i12 + 1, arrayList3.size()); i13++) {
                    bo9 bo9Var3 = (bo9) arrayList3.get(i13);
                    if (bo9Var3.T()) {
                        f24 *= bo9Var3.A();
                    }
                }
                int M = pm.M(3.0f) * yn9Var.d;
                int i14 = yn9Var.e + M;
                int i15 = M + yn9Var.f;
                if (i3 - r > i14 + i15) {
                    r += i14;
                    i3 -= i15;
                }
                RectF rectF = pm.P;
                rectF.set(yn9Var.c, r, this.C - pm.M(yn9Var.d * 12), i3);
                canvas3.save();
                canvas3.scale(f24, f24, rectF.centerX(), rectF.centerY());
                float floor = (float) Math.floor(oia.U0 / 3.0f);
                this.y.d(canvas3, rectF, floor, floor, floor, 1.0f, false, false);
                this.y.f(canvas3, rectF, 1.0f);
                canvas3.restore();
                size = size;
                i6 = i7;
                f17 = 0.0f;
                i5 = 0;
            }
        }
        int i16 = 0;
        while (i16 < this.g.size()) {
            bo9 bo9Var4 = (bo9) this.g.get(i16);
            if ((bo9Var4 instanceof qo9) && (bo9Var4.W || bo9Var4.X)) {
                qo9 qo9Var = (qo9) bo9Var4;
                int r2 = qo9Var.c0.r();
                ep9 ep9Var = qo9Var.d0;
                if (ep9Var != null) {
                    i2 = ep9Var.r();
                } else {
                    i2 = 0;
                }
                int max2 = Math.max(r2, i2);
                if (max2 > 0) {
                    if (nc2Var != null && (this.s || this.u)) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (z5) {
                        f11 = Math.max(0.0f, Math.min(f18, nc2Var.N1));
                    } else {
                        f11 = f18;
                    }
                    if (z5) {
                        if (qo9Var.X) {
                            f14 = f18;
                        } else {
                            f14 = 0.0f;
                        }
                        if (qo9Var.W) {
                            f15 = f18;
                        } else {
                            f15 = 0.0f;
                        }
                        f12 = pm.V1(f14, f15, f11);
                    } else if (qo9Var.W) {
                        f12 = f18;
                    } else {
                        f12 = 0.0f;
                    }
                    if (f12 > 0.0f) {
                        float f25 = ((this.C + this.T) - this.S) / 2.0f;
                        float f26 = max2 / 2.0f;
                        float M2 = (f25 - f26) - pm.M(30.0f);
                        float M3 = f25 + f26 + pm.M(30.0f);
                        if (z5) {
                            f13 = pm.V1(qo9Var.U, qo9Var.S, f11);
                            J = pm.Y1(f11, qo9Var.V, qo9Var.T);
                        } else {
                            f13 = qo9Var.S;
                            J = qo9Var.J();
                        }
                        float M4 = pm.M(8.0f) + f13;
                        float M5 = (f13 + J) - pm.M(8.0f);
                        if (M5 > M4) {
                            RectF rectF2 = pm.P;
                            rectF2.set(M2, M4, M3, M5);
                            float floor2 = (float) Math.floor(oia.U0 / 2.0f);
                            this.y.d(canvas3, rectF2, floor2, floor2, floor2, f12, false, false);
                            Drawable drawable = this.i;
                            if (drawable == null) {
                                drawable = a.b.getDrawable(2131231980).mutate();
                                this.i = drawable;
                            }
                            drawable.setColorFilter(this.y.h(), PorterDuff.Mode.SRC_IN);
                            this.i.setAlpha((int) (f12 * 255.0f));
                            int intrinsicWidth = this.i.getIntrinsicWidth();
                            int intrinsicHeight = this.i.getIntrinsicHeight();
                            canvas3.save();
                            canvas3.clipRect(M2, M4, M3, M5);
                            int i17 = (int) M2;
                            int i18 = (int) M4;
                            i = i16;
                            this.i.setBounds(pm.M(8.0f) + i17, pm.M(7.0f) + i18, dd8.v(8.0f, i17, intrinsicWidth), dd8.v(7.0f, i18, intrinsicHeight));
                            canvas3.scale(-1.0f, -1.0f, this.i.getBounds().centerX(), this.i.getBounds().centerY());
                            this.i.draw(canvas3);
                            canvas3.restore();
                            canvas3.save();
                            canvas3.clipRect(M2, M4, M3, M5);
                            int i19 = (int) M3;
                            int i20 = (int) M5;
                            this.i.setBounds(zo6.A(8.0f, i19, intrinsicWidth), zo6.A(7.0f, i20, intrinsicHeight), i19 - pm.M(8.0f), i20 - pm.M(7.0f));
                            canvas3.scale(1.0f, -1.0f, this.i.getBounds().centerX(), this.i.getBounds().centerY());
                            this.i.draw(canvas3);
                            canvas3.restore();
                            this.i.setAlpha(255);
                            i16 = i + 1;
                            f18 = 1.0f;
                        }
                    }
                }
            }
            i = i16;
            i16 = i + 1;
            f18 = 1.0f;
        }
        z77 z77Var = this.b;
        if (!this.O && (z77Var == null || !gg7.w1(this.a).o4.E(z77Var))) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!z2 && this.U == null) {
            this.V = 0.0f;
        } else {
            un unVar = this.U;
            if (unVar == null) {
                un unVar2 = new un(0L, 350L, t43.h);
                this.U = unVar2;
                unVar = unVar2;
            }
            if (z2) {
                f3 = 1.0f;
            } else {
                f3 = 0.0f;
            }
            float f27 = unVar.f(false, f3);
            this.V = f27;
            if (f27 > 0.0f && (view = this.Q) != null) {
                view.invalidate();
            }
        }
        if (nc2Var != null && (this.s || this.u)) {
            f4 = 1.0f;
            f5 = Math.max(0.0f, Math.min(1.0f, nc2Var.N1));
        } else {
            f4 = 1.0f;
            f5 = 1.0f;
        }
        this.t = f5;
        int i21 = (f5 > f4 ? 1 : (f5 == f4 ? 0 : -1));
        if (i21 >= 0) {
            this.s = false;
            this.u = false;
        }
        boolean z6 = this.s;
        if (!z6 && !this.u) {
            z3 = z;
        } else {
            z3 = false;
        }
        if (z6 && f5 < 1.0f) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (z4) {
            ArrayList arrayList4 = this.g;
            for (int i22 = 0; i22 < arrayList4.size(); i22++) {
                bo9 bo9Var5 = (bo9) arrayList4.get(i22);
                if (bo9Var5 instanceof ho9) {
                    ho9 ho9Var2 = (ho9) bo9Var5;
                    ho9Var2.j0 = pm.V1(ho9Var2.U, ho9Var2.S, f5) + ho9Var2.J();
                    int i23 = i22 + 1;
                    while (true) {
                        if (i23 < arrayList4.size()) {
                            bo9 bo9Var6 = (bo9) arrayList4.get(i23);
                            do {
                                bo9Var6 = bo9Var6.R;
                                if (bo9Var6 == null) {
                                    f10 = pm.V1(((bo9) arrayList4.get(i23)).U, ((bo9) arrayList4.get(i23)).S, f5);
                                    break;
                                }
                            } while (bo9Var6 != ho9Var2);
                            i23++;
                        } else {
                            f10 = Float.MAX_VALUE;
                            break;
                        }
                    }
                    ho9Var2.k0 = f10;
                }
            }
        }
        ArrayList arrayList5 = this.g;
        for (int i24 = 0; i24 < arrayList5.size(); i24++) {
            bo9 bo9Var7 = (bo9) arrayList5.get(i24);
            if (bo9Var7 instanceof wo9) {
                wo9 wo9Var = (wo9) bo9Var7;
                if (wo9Var.n0) {
                    f8 = 1.0f;
                } else {
                    f8 = 0.0f;
                }
                if (wo9Var.m0) {
                    f9 = 1.0f;
                } else {
                    f9 = 0.0f;
                }
                wo9Var.o0 = pm.V1(f8, f9, f5);
                wo9Var.p0 = pm.Y1(f5, wo9Var.V, wo9Var.T);
            }
        }
        int i25 = 0;
        while (i25 < this.g.size()) {
            bo9 bo9Var8 = (bo9) this.g.get(i25);
            if (bo9Var8.W || bo9Var8.X) {
                float V12 = pm.V1(bo9Var8.U, bo9Var8.S, f5);
                boolean z7 = bo9Var8 instanceof io9;
                if (z7) {
                    V1 = 1.0f;
                } else {
                    if (bo9Var8.X) {
                        f6 = 1.0f;
                    } else {
                        f6 = 0.0f;
                    }
                    if (bo9Var8.W) {
                        f7 = 1.0f;
                    } else {
                        f7 = 0.0f;
                    }
                    V1 = pm.V1(f6, f7, f5);
                }
                if (V1 > 0.0f) {
                    int J3 = bo9Var8.J();
                    if (!z3 || (J3 + V12 > f && V12 < f2)) {
                        canvas3.save();
                        if (z4 && (ho9Var = bo9Var8.R) != null && !z7) {
                            float f28 = -3.4028235E38f;
                            float f29 = Float.MAX_VALUE;
                            for (ho9Var = bo9Var8.R; ho9Var != null; ho9Var = ho9Var.R) {
                                f28 = Math.max(f28, ho9Var.j0);
                                f29 = Math.min(f29, ho9Var.k0);
                            }
                            if (f29 <= f28) {
                                canvas3.restore();
                            } else {
                                canvas3.clipRect(-this.S, f28, this.C + this.T, f29);
                            }
                        }
                        canvas3.translate(0.0f, V12);
                        if (V1 < 1.0f) {
                            canvas2 = canvas3;
                            int saveLayerAlpha = canvas2.saveLayerAlpha(-this.S, 0.0f, this.C + this.T, J3, (int) (V1 * 255.0f), 31);
                            bo9Var8.u(canvas2);
                            canvas2.restoreToCount(saveLayerAlpha);
                        } else {
                            canvas2 = canvas3;
                            bo9Var8.u(canvas2);
                        }
                        canvas2.restore();
                        i25++;
                        canvas3 = canvas2;
                    }
                }
            }
            canvas2 = canvas3;
            i25++;
            canvas3 = canvas2;
        }
        if (i21 >= 0) {
            W();
        }
    }

    public final void i(Canvas canvas, ColorFilter colorFilter) {
        float f;
        boolean z;
        float f2;
        float f3;
        float V1;
        ho9 ho9Var;
        if (E()) {
            boolean z2 = this.s;
            if (!z2 && !this.u) {
                f = 1.0f;
            } else {
                f = this.t;
            }
            if (z2 && f < 1.0f) {
                z = true;
            } else {
                z = false;
            }
            int i = 0;
            while (true) {
                ArrayList arrayList = this.g;
                if (i < arrayList.size()) {
                    bo9 bo9Var = (bo9) arrayList.get(i);
                    boolean z3 = bo9Var.W;
                    if (z3 || bo9Var.X) {
                        boolean z4 = bo9Var instanceof io9;
                        if (z4) {
                            V1 = 1.0f;
                        } else {
                            if (bo9Var.X) {
                                f2 = 1.0f;
                            } else {
                                f2 = 0.0f;
                            }
                            if (z3) {
                                f3 = 1.0f;
                            } else {
                                f3 = 0.0f;
                            }
                            V1 = pm.V1(f2, f3, f);
                        }
                        if (V1 > 0.0f) {
                            int save = canvas.save();
                            if (z && (ho9Var = bo9Var.R) != null && !z4) {
                                float f4 = -3.4028235E38f;
                                float f5 = Float.MAX_VALUE;
                                for (ho9Var = bo9Var.R; ho9Var != null; ho9Var = ho9Var.R) {
                                    f4 = Math.max(f4, ho9Var.j0);
                                    f5 = Math.min(f5, ho9Var.k0);
                                }
                                if (f5 <= f4) {
                                    canvas.restore();
                                } else {
                                    canvas.clipRect(-this.S, f4, this.C + this.T, f5);
                                }
                            }
                            canvas.translate(0.0f, pm.V1(bo9Var.U, bo9Var.S, f));
                            if (V1 < 1.0f) {
                                canvas.saveLayerAlpha(-this.S, 0.0f, this.C + this.T, bo9Var.J(), (int) (V1 * 255.0f), 31);
                            }
                            bo9Var.t(canvas, colorFilter);
                            canvas.restoreToCount(save);
                        }
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final bo9 j(wjc wjcVar, int i, Rect rect, int i2, boolean z) {
        int M;
        int i3;
        int i4;
        n9g n9gVar;
        int i5;
        TLRPC.Document s;
        SpannableStringBuilder spannableStringBuilder;
        boolean z2;
        boolean z3;
        boolean z4;
        int i6;
        int i7;
        SpannableStringBuilder spannableStringBuilder2;
        dkc dkcVar;
        xo9 xo9Var;
        int i8;
        int i9;
        TextPaint textPaint;
        int i10;
        int i11;
        int i12;
        fp9 fp9Var;
        amc amcVar;
        int M2;
        bo9 bo9Var;
        boolean z5;
        wjc wjcVar2;
        fp9 fp9Var2;
        boolean N;
        fp9 fp9Var3 = this;
        Rect rect2 = rect;
        int i13 = rect2.left + rect2.right;
        int i14 = fp9Var3.B;
        if (i13 < i14) {
            boolean z6 = false;
            int i15 = 0;
            if (wjcVar instanceof ukc) {
                ArrayList b = qbi.b(((ukc) wjcVar).blocks);
                if (b != null) {
                    bo9 bo9Var2 = null;
                    while (i15 < b.size()) {
                        wjc wjcVar3 = (wjc) b.get(i15);
                        if (i15 == 0) {
                            fp9 fp9Var4 = fp9Var3;
                            wjcVar2 = wjcVar3;
                            fp9Var2 = fp9Var4;
                            N = z;
                        } else {
                            fp9 fp9Var5 = fp9Var3;
                            wjcVar2 = wjcVar3;
                            fp9Var2 = fp9Var5;
                            N = N(i15, b);
                        }
                        bo9 j = fp9Var2.j(wjcVar2, i, rect2, i2, N);
                        fp9 fp9Var6 = fp9Var2;
                        if (j != null) {
                            bo9Var2 = j;
                        }
                        i15++;
                        fp9Var3 = fp9Var6;
                        rect2 = rect;
                    }
                    return bo9Var2;
                }
            } else {
                int i16 = i2;
                boolean z7 = wjcVar instanceof tlc;
                ArrayList arrayList = fp9Var3.g;
                if (z7) {
                    yo9 yo9Var = new yo9(fp9Var3, new Rect(), i14, fp9Var3.l(wjcVar.text, 0));
                    arrayList.add(yo9Var);
                    return yo9Var;
                } else if (!l.H(wjcVar) && !(wjcVar instanceof tkc) && !(wjcVar instanceof ilc)) {
                    if (wjcVar instanceof llc) {
                        llc llcVar = (llc) wjcVar;
                        fp9 fp9Var7 = fp9Var3.P;
                        if (fp9Var7 != null) {
                            ArrayList arrayList2 = fp9Var7.g;
                            int size = arrayList2.size();
                            int i17 = 0;
                            while (i17 < size) {
                                Object obj = arrayList2.get(i17);
                                i17++;
                                bo9 bo9Var3 = (bo9) obj;
                                if (po9.class.isInstance(bo9Var3) && (bo9Var3 instanceof po9)) {
                                    String str = ((po9) bo9Var3).t0;
                                    String w = w(wjcVar.text);
                                    if (str != null && str.length() <= w.length() && w.length() > 0) {
                                        z5 = w.startsWith(str);
                                    } else {
                                        z5 = false;
                                    }
                                    if (z5) {
                                        bo9Var = (bo9) po9.class.cast(bo9Var3);
                                        break;
                                    }
                                }
                            }
                        }
                        bo9Var = null;
                        po9 po9Var = new po9(fp9Var3, rect, fp9Var3.B, llcVar, (po9) bo9Var);
                        po9Var.J = 2131754008;
                        arrayList.add(po9Var);
                        return po9Var;
                    }
                    fp9 fp9Var8 = fp9Var3;
                    boolean z8 = wjcVar instanceof dlc;
                    TextPaint textPaint2 = fp9Var8.x;
                    if (z8) {
                        dlc dlcVar = (dlc) wjcVar;
                        int i18 = i + 1;
                        textPaint2.setTextSize(pm.M(oia.S0));
                        int M3 = pm.M(16.0f);
                        for (int i19 = 0; i19 < dlcVar.items.size(); i19++) {
                            if (dlcVar.items.get(i19).checkbox) {
                                M2 = pm.M(26.0f);
                            } else {
                                M2 = pm.M(16.0f);
                            }
                            M3 = Math.max(M3, M2);
                        }
                        Rect rect3 = new Rect(rect);
                        if (fp9Var8.H()) {
                            rect3.right += M3;
                        } else {
                            rect3.left += M3;
                        }
                        int i20 = 0;
                        while (i20 < dlcVar.items.size()) {
                            zlc zlcVar = dlcVar.items.get(i20);
                            String str2 = "•◦▪";
                            if (zlcVar instanceof cmc) {
                                cmc cmcVar = (cmc) zlcVar;
                                vo9 vo9Var = new vo9(fp9Var8, new Rect(rect3), i14, fp9Var8.l(cmcVar.text, i16));
                                vo9Var.n = M3;
                                if (cmcVar.checkbox) {
                                    vo9Var.c0(cmcVar, cmcVar.checked);
                                } else {
                                    vo9Var.d0("•◦▪".charAt(i % 3) + "");
                                }
                                boolean z9 = cmcVar.checkbox;
                                boolean z10 = cmcVar.checked;
                                vo9Var.w = i18;
                                vo9Var.x = z6;
                                vo9Var.y = z9;
                                vo9Var.H = z10;
                                arrayList.add(vo9Var);
                            } else if (zlcVar instanceof amc) {
                                amc amcVar2 = (amc) zlcVar;
                                if (!amcVar2.blocks.isEmpty()) {
                                    boolean z11 = z6;
                                    boolean z12 = z11 ? 1 : 0;
                                    int i21 = z11;
                                    while (i21 < amcVar2.blocks.size()) {
                                        String str3 = str2;
                                        int i22 = i21;
                                        bo9 j2 = j(amcVar2.blocks.get(i21), i18, new Rect(rect3), i16, N(i21, amcVar2.blocks));
                                        int i23 = i18;
                                        if (j2 != null && !z12) {
                                            j2.n = M3;
                                            if (amcVar2.checkbox) {
                                                j2.c0(amcVar2, amcVar2.checked);
                                            } else {
                                                j2.d0(str3.charAt(i % 3) + "");
                                            }
                                            boolean z13 = amcVar2.checkbox;
                                            boolean z14 = amcVar2.checked;
                                            j2.w = i23;
                                            amcVar = amcVar2;
                                            j2.x = false;
                                            j2.y = z13;
                                            j2.H = z14;
                                            z12 = true;
                                        } else {
                                            amcVar = amcVar2;
                                        }
                                        i18 = i23;
                                        i21 = i22 + 1;
                                        fp9Var8 = this;
                                        amcVar2 = amcVar;
                                        str2 = str3;
                                        z12 = z12;
                                    }
                                    i12 = i18;
                                    fp9Var = fp9Var8;
                                    int size2 = arrayList.size();
                                    for (int size3 = arrayList.size(); size3 < size2; size3++) {
                                        bo9 bo9Var4 = (bo9) arrayList.get(size3);
                                        if (bo9Var4.w == 0) {
                                            bo9Var4.w = i12;
                                            bo9Var4.x = false;
                                        }
                                    }
                                    i20++;
                                    fp9Var8 = fp9Var;
                                    z6 = false;
                                    i18 = i12;
                                }
                            }
                            i12 = i18;
                            fp9Var = fp9Var8;
                            i20++;
                            fp9Var8 = fp9Var;
                            z6 = false;
                            i18 = i12;
                        }
                    } else {
                        fp9 fp9Var9 = fp9Var8;
                        boolean z15 = true;
                        if (wjcVar instanceof glc) {
                            glc glcVar = (glc) wjcVar;
                            int i24 = i + 1;
                            textPaint2.setTextSize(pm.M(oia.S0));
                            new TextPaint(textPaint2).setTypeface(pm.o());
                            int M4 = pm.M(16.0f);
                            for (int i25 = 0; i25 < glcVar.items.size(); i25++) {
                                emc emcVar = glcVar.items.get(i25);
                                String M5 = M(glcVar, emcVar, i25);
                                if (emcVar.checkbox) {
                                    i11 = pm.M(26.0f);
                                } else {
                                    i11 = 0;
                                }
                                M4 = Math.max(M4, pm.M(8.0f) + ((int) Math.ceil(textPaint.measureText(M5))) + i11);
                            }
                            Rect rect4 = new Rect(rect);
                            if (fp9Var9.H()) {
                                rect4.right += M4;
                            } else {
                                rect4.left += M4;
                            }
                            int i26 = 0;
                            while (i26 < glcVar.items.size()) {
                                emc emcVar2 = glcVar.items.get(i26);
                                if (emcVar2 instanceof hmc) {
                                    hmc hmcVar = (hmc) emcVar2;
                                    vo9 vo9Var2 = new vo9(fp9Var9, new Rect(rect4), i14, fp9Var9.l(hmcVar.text, i16));
                                    vo9Var2.n = M4;
                                    vo9Var2.d0(M(glcVar, hmcVar, i26));
                                    if (hmcVar.checkbox) {
                                        vo9Var2.c0(hmcVar, hmcVar.checked);
                                    }
                                    boolean z16 = hmcVar.checkbox;
                                    boolean z17 = hmcVar.checked;
                                    vo9Var2.w = i24;
                                    vo9Var2.x = z15;
                                    vo9Var2.y = z16;
                                    vo9Var2.H = z17;
                                    arrayList.add(vo9Var2);
                                } else if (emcVar2 instanceof fmc) {
                                    fmc fmcVar = (fmc) emcVar2;
                                    if (!fmcVar.blocks.isEmpty()) {
                                        boolean z18 = false;
                                        int i27 = 0;
                                        while (i27 < fmcVar.blocks.size()) {
                                            fp9 fp9Var10 = fp9Var9;
                                            int i28 = i24;
                                            bo9 j3 = fp9Var10.j(fmcVar.blocks.get(i27), i28, new Rect(rect4), i16, N(i27, fmcVar.blocks));
                                            fp9Var9 = fp9Var10;
                                            i24 = i28;
                                            int i29 = i16;
                                            if (j3 != null && !z18) {
                                                j3.n = M4;
                                                if (fmcVar.checkbox) {
                                                    j3.c0(fmcVar, fmcVar.checked);
                                                }
                                                j3.d0(M(glcVar, fmcVar, i26));
                                                if (fmcVar.checkbox) {
                                                    j3.c0(fmcVar, fmcVar.checked);
                                                }
                                                boolean z19 = fmcVar.checkbox;
                                                boolean z20 = fmcVar.checked;
                                                j3.w = i24;
                                                j3.x = true;
                                                j3.y = z19;
                                                j3.H = z20;
                                                z18 = true;
                                            }
                                            i27++;
                                            i16 = i29;
                                        }
                                        i10 = i16;
                                        int size4 = arrayList.size();
                                        for (int size5 = arrayList.size(); size5 < size4; size5++) {
                                            bo9 bo9Var5 = (bo9) arrayList.get(size5);
                                            if (bo9Var5.w == 0) {
                                                bo9Var5.w = i24;
                                                bo9Var5.x = true;
                                            }
                                        }
                                        i26++;
                                        i16 = i10;
                                        z15 = true;
                                    }
                                }
                                i10 = i16;
                                i26++;
                                i16 = i10;
                                z15 = true;
                            }
                            return null;
                        }
                        int i30 = i16;
                        boolean z21 = wjcVar instanceof dkc;
                        ArrayList arrayList3 = fp9Var9.h;
                        if (z21) {
                            int i31 = rect.left;
                            int size6 = arrayList.size();
                            dkc dkcVar2 = (dkc) wjcVar;
                            SpannableStringBuilder l = fp9Var9.l(wjcVar.text, Q(i30, q(wjcVar)));
                            urc urcVar = dkcVar2.caption_text;
                            if (urcVar != null && !TextUtils.isEmpty(w(urcVar))) {
                                spannableStringBuilder2 = fp9Var9.l(dkcVar2.caption_text, Q(i30, 11));
                            } else {
                                spannableStringBuilder2 = null;
                            }
                            if (dkcVar2.collapsed) {
                                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(l);
                                if (spannableStringBuilder2 != null) {
                                    spannableStringBuilder3.append('\n');
                                    i9 = spannableStringBuilder3.length();
                                    spannableStringBuilder3.append((CharSequence) spannableStringBuilder2);
                                } else {
                                    i9 = -1;
                                }
                                int i32 = i9;
                                ?? wo9Var = new wo9(fp9Var9, new Rect(pm.M(12.0f) + rect.left, pm.M(4.0f) + rect.top, pm.M(20.0f) + rect.right, pm.M(4.0f) + rect.bottom), fp9Var9.B, dkcVar2, spannableStringBuilder3);
                                dkcVar = dkcVar2;
                                wo9Var.h0 = i32;
                                wo9Var.k0(pm.M(8.0f), pm.M(8.0f));
                                xo9Var = wo9Var;
                            } else {
                                dkcVar = dkcVar2;
                                xo9Var = new xo9(fp9Var9, new Rect(pm.M(12.0f) + rect.left, pm.M(12.0f) + rect.top, pm.M(12.0f) + rect.right, pm.M(14.0f) + rect.bottom), fp9Var9.B, l, spannableStringBuilder2, Layout.Alignment.ALIGN_NORMAL);
                            }
                            xo9Var.J = 2131753949;
                            arrayList.add(xo9Var);
                            int size7 = arrayList.size() - 1;
                            int M6 = pm.M(8.0f);
                            if (dkcVar.collapsed) {
                                i8 = pm.M(8.0f);
                            } else {
                                i8 = 0;
                            }
                            arrayList3.add(new yn9(size6, size7, i31, i, M6, i8));
                            return xo9Var;
                        }
                        ArrayList arrayList4 = arrayList;
                        if (wjcVar instanceof ekc) {
                            int i33 = rect.left;
                            int i34 = i + 1;
                            float f = 6.0f;
                            int size8 = arrayList4.size();
                            ekc ekcVar = (ekc) wjcVar;
                            urc urcVar2 = ekcVar.caption_text;
                            if (urcVar2 != null && !TextUtils.isEmpty(w(urcVar2))) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            int i35 = 0;
                            while (i35 < ekcVar.blocks.size()) {
                                if (i35 == 0) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (i35 == ekcVar.blocks.size() - 1) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                float f2 = f;
                                wjc wjcVar4 = ekcVar.blocks.get(i35);
                                int M7 = pm.M(12.0f) + rect.left;
                                int i36 = rect.top;
                                if (z3) {
                                    i6 = pm.M(4.0f);
                                } else {
                                    i6 = 0;
                                }
                                int i37 = i36 + i6;
                                int M8 = pm.M(12.0f) + rect.right;
                                ArrayList arrayList5 = arrayList4;
                                int i38 = rect.bottom;
                                if (z4 && !z2) {
                                    i7 = pm.M(4.0f);
                                } else {
                                    i7 = 0;
                                }
                                j(wjcVar4, i34, new Rect(M7, i37, M8, i38 + i7), Q(i30, 9), N(i35, ekcVar.blocks));
                                i35++;
                                i30 = i30;
                                arrayList4 = arrayList5;
                                f = f2;
                            }
                            int i39 = i30;
                            float f3 = f;
                            ArrayList arrayList6 = arrayList4;
                            if (arrayList6.size() > size8) {
                                ((bo9) arrayList6.get(size8)).I = 2131753949;
                            }
                            if (z2) {
                                vo9 vo9Var3 = new vo9(this, new Rect(pm.M(12.0f) + rect.left, rect.top, pm.M(12.0f) + rect.right, pm.M(f3) + rect.bottom), i14, new SpannableStringBuilder(l(ekcVar.caption_text, Q(i39, 11))));
                                vo9Var3.h0 = 0;
                                vo9Var3.k0(pm.M(2.0f), 0);
                                arrayList6.add(vo9Var3);
                            }
                            arrayList3.add(new yn9(size8, arrayList6.size() - 1, i33, i, 0, 0));
                            return null;
                        } else if (wjcVar instanceof mlc) {
                            mlc mlcVar = (mlc) wjcVar;
                            SpannableStringBuilder l2 = l(wjcVar.text, Q(i30, q(wjcVar)));
                            urc urcVar3 = mlcVar.caption_text;
                            if (urcVar3 != null && !TextUtils.isEmpty(w(urcVar3))) {
                                spannableStringBuilder = l(mlcVar.caption_text, Q(i30, 11));
                            } else {
                                spannableStringBuilder = null;
                            }
                            xo9 xo9Var2 = new xo9(this, new Rect(pm.M(30.0f) + rect.left, pm.M(16.0f) + rect.top, pm.M(30.0f) + rect.right, pm.M(16.0f) + rect.bottom), this.B, l2, spannableStringBuilder, Layout.Alignment.ALIGN_CENTER);
                            xo9Var2.J = 2131753950;
                            arrayList4.add(xo9Var2);
                            return xo9Var2;
                        } else if (wjcVar instanceof hkc) {
                            do9 do9Var = new do9(this, rect, i14, (hkc) wjcVar);
                            do9Var.J = 2131754867;
                            arrayList4.add(do9Var);
                            return do9Var;
                        } else if (wjcVar instanceof slc) {
                            try {
                                uo9 uo9Var = new uo9(this, rect, i14, (slc) wjcVar);
                                uo9Var.J = 2131754850;
                                arrayList4.add(uo9Var);
                                return uo9Var;
                            } catch (IllegalArgumentException unused) {
                                return null;
                            }
                        } else if (wjcVar instanceof flc) {
                            mo9 mo9Var = new mo9(this, rect, i14, (flc) wjcVar);
                            arrayList4.add(mo9Var);
                            return mo9Var;
                        } else if (wjcVar instanceof nkc) {
                            jo9 jo9Var = new jo9(this, rect, i14);
                            arrayList4.add(jo9Var);
                            return jo9Var;
                        } else if (wjcVar instanceof jlc) {
                            jlc jlcVar = (jlc) wjcVar;
                            oo9 oo9Var = new oo9(this, rect, this.B, jlcVar, arrayList4.isEmpty());
                            arrayList4.add(oo9Var);
                            k(jlcVar.caption, rect, i30);
                            return oo9Var;
                        } else if (wjcVar instanceof wlc) {
                            wlc wlcVar = (wlc) wjcVar;
                            ap9 ap9Var = new ap9(this, rect, this.B, wlcVar, arrayList4.isEmpty());
                            arrayList4.add(ap9Var);
                            k(wlcVar.caption, rect, i30);
                            return ap9Var;
                        } else if (wjcVar instanceof jkc) {
                            jkc jkcVar = (jkc) wjcVar;
                            go9 go9Var = new go9(this, rect, this.B, jkcVar, arrayList4.isEmpty());
                            arrayList4.add(go9Var);
                            k(jkcVar.caption, rect, i30);
                            return go9Var;
                        } else if (wjcVar instanceof olc) {
                            olc olcVar = (olc) wjcVar;
                            so9 so9Var = new so9(this, rect, this.B, olcVar, arrayList4.isEmpty());
                            arrayList4.add(so9Var);
                            k(olcVar.caption, rect, i30);
                            return so9Var;
                        } else if (wjcVar instanceof elc) {
                            elc elcVar = (elc) wjcVar;
                            lo9 lo9Var = new lo9(this, rect, i14, elcVar);
                            arrayList4.add(lo9Var);
                            k(elcVar.caption, rect, i30);
                            return lo9Var;
                        } else if (wjcVar instanceof zjc) {
                            zjc zjcVar = (zjc) wjcVar;
                            HashMap hashMap = this.m;
                            if (((z77) hashMap.get(zjcVar)) == null && (s = s(zjcVar.audio_id)) != null) {
                                fac facVar = new fac();
                                facVar.out = true;
                                int i40 = -Long.valueOf(zjcVar.audio_id).hashCode();
                                zjcVar.mid = i40;
                                facVar.id = i40;
                                z77 z77Var = this.b;
                                facVar.realId = z77Var.Q1();
                                facVar.dialog_id = z77.E0(z77Var.k);
                                bnc bncVar = z77Var.k.peer_id;
                                facVar.peer_id = bncVar;
                                int i41 = this.a;
                                if (bncVar == null) {
                                    ?? tLObject = new TLObject();
                                    facVar.peer_id = tLObject;
                                    tLObject.user_id = zhf.h(i41).e();
                                }
                                ?? tLObject2 = new TLObject();
                                facVar.from_id = tLObject2;
                                tLObject2.user_id = zhf.h(i41).e();
                                facVar.date = (int) (System.currentTimeMillis() / 1000);
                                facVar.message = "";
                                mfc mfcVar = new mfc();
                                facVar.media = mfcVar;
                                mfcVar.flags |= 3;
                                mfcVar.document = s;
                                facVar.flags |= 768;
                                z77 z77Var2 = new z77(i41, facVar, false, true);
                                this.l.add(z77Var2);
                                hashMap.put(zjcVar, z77Var2);
                            }
                            ao9 ao9Var = new ao9(this, rect, i14, zjcVar);
                            arrayList4.add(ao9Var);
                            k(zjcVar.caption, rect, i30);
                            return ao9Var;
                        } else if (wjcVar instanceof okc) {
                            okc okcVar = (okc) wjcVar;
                            ko9 ko9Var = new ko9(this, rect, i14, okcVar);
                            arrayList4.add(ko9Var);
                            k(okcVar.caption, rect, i30);
                            return ko9Var;
                        } else if (wjcVar instanceof lkc) {
                            return j(((lkc) wjcVar).cover, i, rect, i30, false);
                        } else {
                            if (wjcVar instanceof yjc) {
                                String str4 = ((yjc) wjcVar).name;
                                if (str4 == null) {
                                    return null;
                                }
                                this.j.put(str4.toLowerCase(), Integer.valueOf(arrayList4.size()));
                                return null;
                            }
                            if (wjcVar instanceof pkc) {
                                pkc pkcVar = (pkc) wjcVar;
                                AtomicInteger atomicInteger = fq9.y0;
                                if (pkcVar.html != null && q9g.m(pkcVar.url)) {
                                    if (q9g.m(pkcVar.url)) {
                                        String str5 = pkcVar.url;
                                        int k0 = i14 + (fq9.k0() << 1);
                                        if (q9g.m(str5)) {
                                            n9gVar = (n9g) q9g.a.get(str5);
                                        } else {
                                            n9gVar = null;
                                        }
                                        if (n9gVar != null && (i5 = n9gVar.e) != 0) {
                                            k0 = Math.min(k0, pm.M(Math.max(200, i5)));
                                        }
                                        i14 = k0 - (fq9.k0() << 1);
                                    }
                                    fq9 fq9Var = new fq9(this, rect, i14, pkcVar, arrayList4.isEmpty());
                                    arrayList4.add(fq9Var);
                                    k(pkcVar.caption, rect, i30);
                                    return fq9Var;
                                }
                            }
                            if (wjcVar instanceof vlc) {
                                if (o3h.a(i30, 9)) {
                                    i4 = pm.M(6.0f);
                                } else if (i > 0) {
                                    i4 = pm.M(4.0f);
                                } else {
                                    i4 = 0;
                                }
                                zo9 zo9Var = new zo9(this, new Rect((rect.left + i4) - pm.M(7.0f), Math.max(pm.M(14.0f), rect.top), (rect.right + i4) - pm.M(7.0f), Math.max(pm.M(14.0f), rect.bottom)), this.B, arrayList4.size(), i);
                                this.e.add(zo9Var);
                                if (i == 0) {
                                    this.f.add(zo9Var);
                                }
                                arrayList4.add(zo9Var);
                                return zo9Var;
                            } else if (wjcVar instanceof mkc) {
                                mkc mkcVar = (mkc) wjcVar;
                                ho9 ho9Var = new ho9(this, rect, this.B, mkcVar, l(mkcVar.title, i30 & (-17)));
                                arrayList4.add(ho9Var);
                                for (int i42 = 0; i42 < mkcVar.blocks.size(); i42++) {
                                    j(mkcVar.blocks.get(i42), i + 1, rect, i30, N(i42, mkcVar.blocks));
                                }
                                arrayList4.add(new io9(this, new Rect(rect.left, 0, rect.right, 0), i14));
                                for (int size9 = arrayList4.size(); size9 < arrayList4.size(); size9++) {
                                    bo9 bo9Var6 = (bo9) arrayList4.get(size9);
                                    if (bo9Var6.R == null) {
                                        bo9Var6.R = ho9Var;
                                    }
                                }
                                return ho9Var;
                            } else {
                                boolean z22 = n21.a;
                                return null;
                            }
                        }
                    }
                } else {
                    boolean H = l.H(wjcVar);
                    vo9 vo9Var4 = new vo9(fp9Var3, rect, i14, fp9Var3.l(wjcVar.text, Q(i16, q(wjcVar))));
                    if (H) {
                        vo9Var4.k0(pm.M(10.0f), pm.M(6.0f));
                    } else if (wjcVar instanceof ilc) {
                        if (z) {
                            M = 0;
                        } else {
                            M = pm.M(6.0f);
                        }
                        vo9Var4.k0(M, pm.M(6.0f));
                    }
                    if (wjcVar instanceof wkc) {
                        i3 = 2131753983;
                    } else if (wjcVar instanceof xkc) {
                        i3 = 2131753982;
                    } else if (wjcVar instanceof ykc) {
                        i3 = 2131753981;
                    } else if (wjcVar instanceof zkc) {
                        i3 = 2131753980;
                    } else if (wjcVar instanceof alc) {
                        i3 = 2131753979;
                    } else if (wjcVar instanceof blc) {
                        i3 = 2131753978;
                    } else if (wjcVar instanceof tkc) {
                        i3 = 2131753985;
                    } else {
                        i3 = 0;
                    }
                    vo9Var4.J = i3;
                    arrayList.add(vo9Var4);
                    return vo9Var4;
                }
            }
        }
        return null;
    }

    public final void k(ylc ylcVar, Rect rect, int i) {
        boolean z;
        SpannableStringBuilder spannableStringBuilder;
        if (ylcVar != null) {
            urc urcVar = ylcVar.text;
            boolean z2 = false;
            if (urcVar != null && !(urcVar instanceof isc)) {
                z = true;
            } else {
                z = false;
            }
            urc urcVar2 = ylcVar.credit;
            if (urcVar2 != null && !(urcVar2 instanceof isc)) {
                z2 = true;
            }
            if (!z && !z2) {
                return;
            }
            int Q = Q(i, 10);
            SpannableStringBuilder spannableStringBuilder2 = null;
            if (z) {
                spannableStringBuilder = l(ylcVar.text, Q);
            } else {
                spannableStringBuilder = null;
            }
            if (z2) {
                spannableStringBuilder2 = l(ylcVar.credit, Q);
            }
            this.g.add(new fo9(this, new Rect(rect.left, pm.M(6.0f) + rect.top, rect.right, rect.bottom), this.B, spannableStringBuilder, spannableStringBuilder2));
        }
    }

    public final SpannableStringBuilder l(urc urcVar, int i) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (i == 0) {
            m(urcVar, spannableStringBuilder, 0);
        } else {
            n(urcVar, spannableStringBuilder, i, new cp9(this, i, false));
        }
        if (urcVar != null && spannableStringBuilder.length() > 0) {
            spannableStringBuilder.setSpan(new zn9(urcVar, i), 0, spannableStringBuilder.length(), 33);
        }
        return spannableStringBuilder;
    }

    public final void m(urc urcVar, SpannableStringBuilder spannableStringBuilder, int i) {
        CharSequence charSequence;
        Object size;
        int length = spannableStringBuilder.length();
        if (!(urcVar instanceof isc)) {
            if (urcVar instanceof ssc) {
                spannableStringBuilder.append(((ssc) urcVar).text_plain);
            } else {
                if (urcVar instanceof gsc) {
                    gsc gscVar = (gsc) urcVar;
                    boolean j = eq9.j(gscVar.new_text);
                    boolean j2 = eq9.j(gscVar.old_text);
                    if (j) {
                        if (!j2) {
                            n(gscVar.old_text, spannableStringBuilder, i, new rte(y(8192), 0));
                        }
                    } else {
                        urc urcVar2 = gscVar.new_text;
                        if (j2) {
                            n(urcVar2, spannableStringBuilder, i, new rte(y(4096), 0));
                        } else {
                            n(urcVar2, spannableStringBuilder, i, new cta());
                        }
                    }
                } else if (urcVar instanceof asc) {
                    int i2 = i | 16;
                    n(urcVar.text, spannableStringBuilder, i2, new cp9(this, i2, false));
                } else if (urcVar instanceof msc) {
                    int i3 = i | 32;
                    n(urcVar.text, spannableStringBuilder, i3, new cp9(this, i3, false));
                } else if (urcVar instanceof ysc) {
                    int i4 = i | 64;
                    n(urcVar.text, spannableStringBuilder, i4, new cp9(this, i4, false));
                } else if (urcVar instanceof usc) {
                    int i5 = i | 128;
                    n(urcVar.text, spannableStringBuilder, i5, new cp9(this, i5, false));
                } else if (urcVar instanceof jsc) {
                    int i6 = i | 256;
                    n(urcVar.text, spannableStringBuilder, i6, new cp9(this, i6, false));
                } else if (urcVar instanceof zsc) {
                    n(urcVar.text, spannableStringBuilder, i, new gff(((zsc) urcVar).url, y(1024)));
                } else if (urcVar instanceof hsc) {
                    urc urcVar3 = urcVar.text;
                    n(urcVar3, spannableStringBuilder, i, new gff("mailto:" + ((hsc) urcVar).email, y(1024)));
                } else if (urcVar instanceof dsc) {
                    for (int i7 = 0; i7 < urcVar.texts.size(); i7++) {
                        m(urcVar.texts.get(i7), spannableStringBuilder, i);
                    }
                } else if (urcVar instanceof vsc) {
                    int i8 = i | 2048;
                    n(urcVar.text, spannableStringBuilder, i8, new cp9(this, i8, false));
                } else if (urcVar instanceof wsc) {
                    int i9 = i | 4096;
                    n(urcVar.text, spannableStringBuilder, i9, new cp9(this, i9, false));
                } else if (urcVar instanceof nsc) {
                    int i10 = i | 8192;
                    n(urcVar.text, spannableStringBuilder, i10, new cp9(this, i10, false));
                } else if (urcVar instanceof rsc) {
                    rsc rscVar = (rsc) urcVar;
                    String i11 = oc8.i(rscVar.phone, false);
                    if (rscVar.phone.startsWith("+")) {
                        i11 = c50.i("+", i11);
                    }
                    n(urcVar.text, spannableStringBuilder, i, new gff(c50.i("tel:", i11), y(1024)));
                } else if (urcVar instanceof vrc) {
                    vrc vrcVar = (vrc) urcVar;
                    String str = vrcVar.name;
                    if (str != null) {
                        String lowerCase = str.toLowerCase();
                        if (!(vrcVar.text instanceof isc)) {
                            this.k.put(lowerCase, vrcVar);
                        } else {
                            HashMap hashMap = this.j;
                            if (!hashMap.containsKey(lowerCase)) {
                                hashMap.put(lowerCase, Integer.valueOf(this.g.size()));
                            }
                        }
                    }
                    urc urcVar4 = urcVar.text;
                    String str2 = vrcVar.name;
                    if (str2 != null) {
                        str2.toLowerCase();
                    }
                    n(urcVar4, spannableStringBuilder, i, new ul2((byte) 6));
                } else {
                    int i12 = 4;
                    if (urcVar instanceof osc) {
                        osc oscVar = (osc) urcVar;
                        if (oscVar.bitmap == null && !oscVar.tried) {
                            oscVar.tried = true;
                            g36 a = g36.a(oscVar.source, pm.M(this.M + 4), true);
                            if (a != null) {
                                oscVar.w = a.b;
                                oscVar.h = a.c;
                                oscVar.depth = a.d;
                                oscVar.bitmap = a.a;
                            }
                        }
                        if (oscVar.bitmap != null) {
                            int length2 = spannableStringBuilder.length();
                            spannableStringBuilder.append(" ");
                            int length3 = spannableStringBuilder.length();
                            spannableStringBuilder.setSpan(new lse(null, oscVar.bitmap, oscVar.w, oscVar.h, ave.u0(ave.A6, this.D), oscVar.depth), length2, length3, 33);
                            String str3 = oscVar.source;
                            if (str3 != null && !str3.isEmpty()) {
                                spannableStringBuilder.setSpan(new fte(oscVar.source), length2, length3, 33);
                            }
                        }
                    } else {
                        float f = 1.2f;
                        if (urcVar instanceof esc) {
                            esc escVar = (esc) urcVar;
                            if (TextUtils.isEmpty(escVar.alt)) {
                                charSequence = "😀";
                            } else {
                                charSequence = escVar.alt;
                            }
                            int length4 = spannableStringBuilder.length();
                            spannableStringBuilder.append(charSequence);
                            int length5 = spannableStringBuilder.length();
                            boolean a2 = o3h.a(i, 13);
                            int i13 = i & 15;
                            if (i13 >= 1 && i13 <= 6) {
                                TextPaint textPaint = new TextPaint(this.w);
                                new cp9(this, i, true).a(textPaint);
                                size = new pn(escVar.document_id, 0.85f, textPaint.getFontMetricsInt());
                            } else {
                                long j3 = escVar.document_id;
                                if (a2) {
                                    f = 1.0f;
                                }
                                pn pnVar = new pn(j3, f, (Paint.FontMetricsInt) null);
                                int i14 = this.M + 4;
                                if (a2) {
                                    i12 = -2;
                                }
                                size = pnVar.setSize(pm.M(i14 + i12));
                            }
                            spannableStringBuilder.setSpan(size, length4, length5, 33);
                        } else if (urcVar instanceof tsc) {
                            n(urcVar.text, spannableStringBuilder, i, new rte(y(256), 0));
                        } else if (urcVar instanceof psc) {
                            ?? tLObject = new TLObject();
                            ?? obj = new Object();
                            obj.d = tLObject;
                            n(urcVar.text, spannableStringBuilder, i, new eff(w(urcVar), (qte) obj));
                        } else if (urcVar instanceof ksc) {
                            ?? tLObject2 = new TLObject();
                            ?? obj2 = new Object();
                            obj2.d = tLObject2;
                            n(urcVar.text, spannableStringBuilder, i, new eff(w(urcVar), (qte) obj2));
                        } else if (urcVar instanceof bsc) {
                            n(urcVar.text, spannableStringBuilder, i, new bff(w(urcVar), D() ? 1 : 0, null));
                        } else if (urcVar instanceof csc) {
                            ?? tLObject3 = new TLObject();
                            ?? obj3 = new Object();
                            obj3.d = tLObject3;
                            n(urcVar.text, spannableStringBuilder, i, new eff(w(urcVar), (qte) obj3));
                        } else if (urcVar instanceof yrc) {
                            n(urcVar.text, spannableStringBuilder, i, new gff(w(urcVar), y(1024)));
                        } else if (urcVar instanceof wrc) {
                            n(urcVar.text, spannableStringBuilder, i, new gff("mailto:".concat(w(urcVar)), y(1024)));
                        } else if (urcVar instanceof xrc) {
                            String w = w(urcVar);
                            String i15 = oc8.i(w, false);
                            if (w.startsWith("+")) {
                                i15 = c50.i("+", i15);
                            }
                            n(urcVar.text, spannableStringBuilder, i, new gff(c50.i("tel:", i15), y(1024)));
                        } else if (urcVar instanceof xsc) {
                            n(urcVar.text, spannableStringBuilder, i, new eff("tonaddress:".concat(w(urcVar)), (qte) null));
                        } else if (urcVar instanceof zrc) {
                            n(urcVar.text, spannableStringBuilder, i, new eff("card:".concat(w(urcVar)), (qte) null));
                        } else if (urcVar instanceof qsc) {
                            n(urcVar.text, spannableStringBuilder, i, new hff(String.valueOf(((qsc) urcVar).user_id), D() ? 1 : 0, null));
                        } else if (urcVar instanceof fsc) {
                            fsc fscVar = (fsc) urcVar;
                            ?? tLObject4 = new TLObject();
                            tLObject4.relative = fscVar.relative;
                            tLObject4.short_time = fscVar.short_time;
                            tLObject4.long_time = fscVar.long_time;
                            tLObject4.short_date = fscVar.short_date;
                            tLObject4.long_date = fscVar.long_date;
                            tLObject4.day_of_week = fscVar.day_of_week;
                            tLObject4.date = fscVar.date;
                            int i16 = i | 512;
                            urc urcVar5 = urcVar.text;
                            cp9 cp9Var = new cp9(this, i16, false);
                            tq4 tq4Var = new tq4(w(urcVar), null, tLObject4);
                            int length6 = spannableStringBuilder.length();
                            m(urcVar5, spannableStringBuilder, i16);
                            if (spannableStringBuilder.length() > length6) {
                                T(cp9Var, spannableStringBuilder, length6, spannableStringBuilder.length());
                                T(tq4Var, spannableStringBuilder, length6, spannableStringBuilder.length());
                            }
                        } else if (urcVar instanceof TL_iv.textButton) {
                            int length7 = spannableStringBuilder.length();
                            spannableStringBuilder.append("*");
                            eo9 eo9Var = new eo9(this, this.B, (TL_iv.textButton) urcVar, null);
                            eo9Var.d = 1.2f;
                            spannableStringBuilder.setSpan(eo9Var, length7, spannableStringBuilder.length(), 33);
                        }
                    }
                }
            }
        }
        IdentityHashMap identityHashMap = this.Y;
        if (identityHashMap != null && urcVar != null) {
            identityHashMap.put(urcVar, new int[]{length, spannableStringBuilder.length()});
        }
    }

    public final void n(urc urcVar, SpannableStringBuilder spannableStringBuilder, int i, CharacterStyle characterStyle) {
        int length = spannableStringBuilder.length();
        m(urcVar, spannableStringBuilder, i);
        if (spannableStringBuilder.length() > length) {
            T(characterStyle, spannableStringBuilder, length, spannableStringBuilder.length());
        }
    }

    public final SpannableStringBuilder o(urc urcVar, int i, IdentityHashMap identityHashMap) {
        IdentityHashMap identityHashMap2 = this.Y;
        this.Y = identityHashMap;
        try {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            m(urcVar, spannableStringBuilder, i);
            return spannableStringBuilder;
        } finally {
            this.Y = identityHashMap2;
        }
    }

    public final ArrayList p() {
        ArrayList arrayList = this.g;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (int i = 0; i < arrayList.size(); i++) {
            ((bo9) arrayList.get(i)).q(arrayList2);
        }
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            ((em7) arrayList2.get(i2)).getClass();
        }
        return arrayList2;
    }

    public final int r(int i, nc2 nc2Var) {
        int J;
        ArrayList arrayList = this.g;
        if (i >= 0 && i < arrayList.size() && nc2Var != null && (this.s || this.u)) {
            float max = Math.max(0.0f, Math.min(1.0f, nc2Var.N1));
            bo9 bo9Var = (bo9) arrayList.get(i);
            return Math.round(pm.V1(bo9Var.U, bo9Var.S, max));
        }
        int i2 = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            bo9 bo9Var2 = (bo9) arrayList.get(i3);
            boolean T = bo9Var2.T();
            if (i3 == i) {
                return i2;
            }
            if (T) {
                if (nc2Var != null && (this.s || this.u)) {
                    J = pm.Y1(Math.max(0.0f, Math.min(1.0f, nc2Var.N1)), bo9Var2.V, bo9Var2.T);
                } else {
                    J = bo9Var2.J();
                }
                i2 = J + i2;
            }
        }
        return this.A;
    }

    public final TLRPC.Document s(long j) {
        trc trcVar = this.c;
        if (trcVar == null) {
            return null;
        }
        ArrayList<TLRPC.Document> arrayList = trcVar.documents;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            TLRPC.Document document = arrayList.get(i);
            i++;
            TLRPC.Document document2 = document;
            if (document2.id == j) {
                return document2;
            }
        }
        return null;
    }

    public final int t() {
        int i;
        if (this.d && this.A > pm.M(900.0f)) {
            return pm.M(950.0f);
        }
        int i2 = this.A;
        if (this.d) {
            i = pm.M(50.0f);
        } else {
            i = 0;
        }
        return i2 + i;
    }

    public final TLRPC.Photo u(long j) {
        trc trcVar = this.c;
        if (trcVar == null) {
            return null;
        }
        ArrayList<TLRPC.Photo> arrayList = trcVar.photos;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            TLRPC.Photo photo = arrayList.get(i);
            i++;
            TLRPC.Photo photo2 = photo;
            if (photo2.id == j) {
                return photo2;
            }
        }
        return null;
    }

    public final java.lang.String v(int r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fp9.v(int, int):java.lang.String");
    }

    public fp9(z77 z77Var, int i, fp9 fp9Var) {
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.g = new ArrayList();
        this.h = new ArrayList();
        this.j = new HashMap();
        this.k = new HashMap();
        this.l = new ArrayList();
        this.m = new HashMap();
        this.n = new ArrayList();
        this.o = new ArrayList();
        this.p = new ArrayList();
        this.q = "";
        this.t = 1.0f;
        this.w = new TextPaint(1);
        this.x = new TextPaint(1);
        this.y = new pf9(null);
        this.z = new oh2((byte) 20);
        this.K = new RectF();
        this.b = z77Var;
        this.B = i;
        this.a = z77Var.K1;
        I(fp9Var);
    }
}
