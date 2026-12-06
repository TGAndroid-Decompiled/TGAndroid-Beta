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
import org.telegram.ui.o;
public final class gs9 {
    public int A;
    public final int B;
    public int C;
    public nvb D;
    public qd2 E;
    public kd2 F;
    public z51 G;
    public Paint H;
    public hsb I;
    public lf6 J;
    public final RectF K;
    public boolean L;
    public int M;
    public float N;
    public boolean O;
    public gs9 P;
    public View Q;
    public zwa R;
    public int S;
    public int T;
    public zm U;
    public float V;
    public cr9 W;
    public int X;
    public IdentityHashMap Y;
    public final int a;
    public final k97 b;
    public TL_iv.RichMessage c;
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
    public nn7 r;
    public boolean s;
    public float t;
    public boolean u;
    public boolean v;
    public final TextPaint w;
    public final TextPaint x;
    public final ai9 y;
    public final uo3 z;

    public gs9(int i, int i2, nvb nvbVar) {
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
        this.y = new ai9(null);
        this.z = new uo3((byte) 8);
        this.K = new RectF();
        this.b = null;
        this.a = i;
        this.B = i2;
        this.D = nvbVar;
        int i3 = fma.R0;
        this.M = i3;
        this.N = ul.p;
        textPaint.setTextSize(ul.M(i3));
        textPaint2.setTextSize(ul.M(this.M));
    }

    public static float J(int i, int i2, float[] fArr) {
        float f = 0.0f;
        while (i < i2) {
            f += fArr[i];
            i++;
        }
        return 1000.0f / Math.max(1.0E-4f, f);
    }

    public static String M(TL_iv.pageBlockOrderedList pageblockorderedlist, TL_iv.PageListOrderedItem pageListOrderedItem, int i) {
        if (!TextUtils.isEmpty(pageListOrderedItem.num)) {
            boolean endsWith = pageListOrderedItem.num.endsWith(".");
            String str = pageListOrderedItem.num;
            if (endsWith) {
                return str;
            }
            return xg4.o(str, ".");
        } else if (TLObject.hasFlag(pageListOrderedItem.flags, 8)) {
            return to9.l(new StringBuilder(), pageListOrderedItem.value, ".");
        } else {
            if (TLObject.hasFlag(pageblockorderedlist.flags, 1)) {
                StringBuilder sb = new StringBuilder();
                int i2 = pageblockorderedlist.start;
                if (pageblockorderedlist.reversed) {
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
        if (i > 0 && (arrayList.get(i - 1) instanceof TL_iv.pageBlockParagraph)) {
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
            arrayList.add((zq9) arrayList2.get(arrayList.size()));
        }
    }

    public static SpannableStringBuilder Z(CharSequence charSequence) {
        ds9[] ds9VarArr;
        int i;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        for (ds9 ds9Var : (ds9[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ds9.class)) {
            int spanStart = spannableStringBuilder.getSpanStart(ds9Var);
            int spanEnd = spannableStringBuilder.getSpanEnd(ds9Var);
            if (spanEnd > spanStart) {
                int i2 = ds9Var.b;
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
                    spannableStringBuilder.setSpan(new kub(obj, 0), spanStart, spanEnd, 33);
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
            vp9.g(sb2, Z);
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
            if (((Boolean) xg4.l(1, arrayList)).booleanValue()) {
                str = "</ol>";
            } else {
                str = "</ul>";
            }
            sb.append(str);
        }
    }

    public static defpackage.c97[] e(float[] r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gs9.e(float[]):c97[]");
    }

    public static int q(TL_iv.PageBlock pageBlock) {
        if (pageBlock instanceof TL_iv.pageBlockHeading1) {
            return 1;
        }
        if (pageBlock instanceof TL_iv.pageBlockHeading2) {
            return 2;
        }
        if (pageBlock instanceof TL_iv.pageBlockHeading3) {
            return 3;
        }
        if (pageBlock instanceof TL_iv.pageBlockHeading4) {
            return 4;
        }
        if (pageBlock instanceof TL_iv.pageBlockHeading5) {
            return 5;
        }
        if (pageBlock instanceof TL_iv.pageBlockHeading6) {
            return 6;
        }
        if ((pageBlock instanceof TL_iv.pageBlockBlockquote) || (pageBlock instanceof TL_iv.pageBlockBlockquoteBlocks)) {
            return 9;
        }
        if (pageBlock instanceof TL_iv.pageBlockPullquote) {
            return 12;
        }
        if (pageBlock instanceof TL_iv.pageBlockFooter) {
            return 7;
        }
        return 0;
    }

    public static String w(TL_iv.RichText richText) {
        StringBuilder sb = new StringBuilder();
        x(richText, sb);
        return sb.toString();
    }

    public static void x(TL_iv.RichText richText, StringBuilder sb) {
        if (richText instanceof TL_iv.textPlain) {
            sb.append(((TL_iv.textPlain) richText).text);
        } else if (richText instanceof TL_iv.textDiff) {
            TL_iv.textDiff textdiff = (TL_iv.textDiff) richText;
            if (!mt9.j(textdiff.text)) {
                x(textdiff.text, sb);
            } else if (!mt9.j(textdiff.old_text)) {
                x(textdiff.old_text, sb);
            }
        } else if (richText instanceof TL_iv.textConcat) {
            for (int i = 0; i < richText.texts.size(); i++) {
                x(richText.texts.get(i), sb);
            }
        } else {
            TL_iv.RichText richText2 = richText.text;
            if (richText2 != null) {
                x(richText2, sb);
            }
        }
    }

    public static jub y(int i) {
        ?? obj = new Object();
        obj.a = i;
        return obj;
    }

    public static boolean z(TLRPC.PeerColor peerColor) {
        if ((peerColor instanceof TLRPC.TL_peerColorCollectible) || ((peerColor instanceof TLRPC.TL_peerColor) && (peerColor.flags & 1) != 0)) {
            return true;
        }
        return false;
    }

    public final boolean A() {
        qd2 qd2Var = this.E;
        if (qd2Var != null && qd2Var.jb > 0) {
            return true;
        }
        return false;
    }

    public final boolean B() {
        qm qmVar;
        if (E()) {
            int i = 0;
            while (true) {
                ArrayList arrayList = this.n;
                if (i >= arrayList.size()) {
                    break;
                }
                dub dubVar = (dub) arrayList.get(i);
                if ((dubVar instanceof fs9) && (qmVar = ((fs9) dubVar).F) != null && !qmVar.a.isEmpty()) {
                    return true;
                }
                i++;
            }
        }
        return false;
    }

    public final boolean C() {
        k97 k97Var = this.b;
        if (k97Var != null && k97Var.Q2() && !k97Var.P3()) {
            return true;
        }
        return false;
    }

    public final boolean D() {
        k97 k97Var = this.b;
        if (k97Var != null && k97Var.P3()) {
            return true;
        }
        return false;
    }

    public final boolean E() {
        nn7 nn7Var = this.r;
        if (nn7Var != null && nn7Var.h) {
            return false;
        }
        return true;
    }

    public final boolean F() {
        qd2 qd2Var = this.E;
        if (qd2Var != null && qd2Var.J2()) {
            return true;
        }
        return false;
    }

    public final boolean G() {
        dub[] M;
        cr9 cr9Var = this.W;
        if (cr9Var != null && (M = cr9Var.M()) != null) {
            for (dub dubVar : M) {
                if (dubVar instanceof fs9) {
                    fs9 fs9Var = (fs9) dubVar;
                    if (fs9Var.N != null || fs9Var.R != null) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean H() {
        TL_iv.RichMessage richMessage = this.c;
        if (richMessage != null && richMessage.rtl) {
            return true;
        }
        return false;
    }

    public final void I(gs9 gs9Var) {
        boolean z;
        boolean z2;
        float f;
        String str;
        String str2;
        TL_iv.pageBlockGroup pageblockgroup;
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
                cr9 cr9Var = (cr9) arrayList.get(i5);
                View view2 = cr9Var.Y;
                if (view2 != null && view2 == view) {
                    cr9Var.W();
                    CheckBoxBase checkBoxBase = cr9Var.r;
                    if (checkBoxBase != null) {
                        checkBoxBase.l = false;
                    }
                    cr9Var.Y = null;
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
        this.M = fma.R0;
        this.N = ul.p;
        this.w.setTextSize(ul.M(fma.R0));
        this.x.setTextSize(ul.M(fma.R0));
        this.d = false;
        this.c = null;
        k97 k97Var = this.b;
        if (k97Var != null && k97Var.k != null && k97Var.E0() != null) {
            TL_iv.RichMessage E0 = k97Var.E0();
            this.c = E0;
            this.d = E0.part;
            this.P = gs9Var;
            ArrayList arrayList2 = new ArrayList(this.c.blocks.size());
            ArrayList arrayList3 = new ArrayList(this.c.blocks.size());
            for (int i6 = 0; i6 < this.c.blocks.size(); i6++) {
                TL_iv.PageBlock pageBlock = this.c.blocks.get(i6);
                if (pageBlock instanceof TL_iv.pageBlockGroup) {
                    TL_iv.pageBlockGroup pageblockgroup2 = (TL_iv.pageBlockGroup) pageBlock;
                    ArrayList<TL_iv.PageBlock> unwrap = TL_iv.pageBlockGroup.unwrap(pageblockgroup2.blocks);
                    if (unwrap != null) {
                        for (int i7 = 0; i7 < unwrap.size(); i7++) {
                            arrayList2.add(unwrap.get(i7));
                            arrayList3.add(pageblockgroup2);
                        }
                    }
                } else {
                    arrayList2.add(pageBlock);
                    arrayList3.add(null);
                }
            }
            HashMap hashMap = new HashMap();
            int i8 = 0;
            TL_iv.pageBlockGroup pageblockgroup3 = null;
            String str3 = null;
            String str4 = "after:";
            while (i8 < arrayList2.size()) {
                TL_iv.PageBlock pageBlock2 = (TL_iv.PageBlock) arrayList2.get(i8);
                TL_iv.pageBlockGroup pageblockgroup4 = (TL_iv.pageBlockGroup) arrayList3.get(i8);
                if (pageblockgroup4 == pageblockgroup3 && i8 != 0) {
                    pageblockgroup = pageblockgroup3;
                    str2 = str4;
                } else {
                    if (pageblockgroup4 != null && pageblockgroup4.id != null) {
                        String str5 = "group:" + pageblockgroup4.id;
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
                    pageblockgroup = pageblockgroup4;
                }
                int size = arrayList.size();
                String str6 = str3;
                cr9 j = j(pageBlock2, 0, new Rect(), 0, N(i8, arrayList2));
                for (int i9 = size; i9 < arrayList.size(); i9++) {
                    ((cr9) arrayList.get(i9)).M = str6;
                    cr9 cr9Var2 = (cr9) arrayList.get(i9);
                    if (pageblockgroup4 != null && pageblockgroup4.no_animate) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    cr9Var2.N = z4;
                }
                if ((j instanceof wr9) && (((z3 = pageBlock2 instanceof TL_iv.pageBlockParagraph)) || o.H(pageBlock2))) {
                    wr9 wr9Var = (wr9) j;
                    if (i8 == 0 && z3) {
                        i2 = 0;
                    } else {
                        i2 = wr9Var.c0;
                    }
                    if (i8 == arrayList2.size() - 1) {
                        i3 = 0;
                    } else {
                        i3 = wr9Var.d0;
                    }
                    wr9Var.k0(i2, i3);
                }
                i8++;
                str3 = str6;
                pageblockgroup3 = pageblockgroup;
                str4 = str2;
                i4 = 0;
            }
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                cr9 cr9Var3 = (cr9) arrayList.get(i10);
                if ((cr9Var3 instanceof wr9) && cr9Var3.w > 0) {
                    if (i10 > 0 && ((cr9) arrayList.get(i10 - 1)).w > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    int i11 = i10 + 1;
                    if (i11 < arrayList.size() && ((cr9) arrayList.get(i11)).w > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    wr9 wr9Var2 = (wr9) cr9Var3;
                    float f2 = 6.0f;
                    if (z) {
                        f = 3.0f;
                    } else {
                        f = 6.0f;
                    }
                    int M = ul.M(f);
                    if (z2) {
                        f2 = 3.0f;
                    }
                    wr9Var2.k0(M, ul.M(f2));
                }
            }
            this.P = null;
            if (this.r != null) {
                for (int i12 = 0; i12 < arrayList.size(); i12++) {
                    ((cr9) arrayList.get(i12)).L = this.r;
                }
                this.r.k(p());
            }
            if (view != null) {
                for (int i13 = 0; i13 < arrayList.size(); i13++) {
                    ((cr9) arrayList.get(i13)).o(view);
                }
            }
            P();
            W();
        }
    }

    public final boolean K(TL_iv.RichMessage richMessage, int i) {
        if (this.c == richMessage && this.M == fma.R0 && Math.abs(this.N - ul.p) <= 0.1f && i == this.B) {
            return false;
        }
        return true;
    }

    public final boolean L(android.view.MotionEvent r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gs9.L(android.view.MotionEvent):boolean");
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
                zq9 zq9Var = (zq9) obj;
                if (i >= zq9Var.a && i <= zq9Var.b) {
                    arrayList.add(zq9Var);
                }
            }
            Collections.sort(arrayList, new ir7((byte) 17));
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
            this.C = Math.max(this.C, ((cr9) arrayList.get(i)).L());
            i++;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            cr9 cr9Var = (cr9) arrayList.get(i2);
            if (cr9Var instanceof vr9) {
                vr9 vr9Var = (vr9) cr9Var;
                int i3 = this.C;
                int i4 = vr9Var.h0;
                int i5 = vr9Var.g0;
                Rect rect = vr9Var.b;
                int max = Math.max(i4, Math.min(i5, Math.max(0, (i3 - rect.left) - rect.right)));
                vr9Var.i0 = max;
                rqb rqbVar = vr9Var.a0;
                rqbVar.setRenderWidth(max);
                vr9Var.j0 = rqbVar.getRenderHeight();
            }
        }
        StringBuilder sb = new StringBuilder();
        int i6 = 0;
        for (int i7 = 0; i7 < arrayList.size(); i7++) {
            cr9 cr9Var2 = (cr9) arrayList.get(i7);
            boolean T = cr9Var2.T();
            cr9Var2.P = i6;
            cr9Var2.Q = 0;
            cr9Var2.T = T;
            Rect rect2 = cr9Var2.b;
            cr9Var2.a0(rect2.left, rect2.top + i6, i7);
            if (T) {
                dub[] M = cr9Var2.M();
                if (M != null) {
                    for (dub dubVar : M) {
                        if (dubVar != null && dubVar.a() != null) {
                            if (sb.length() > 0) {
                                sb.append('\n');
                            }
                            arrayList3.add(Integer.valueOf(sb.length()));
                            arrayList4.add(Integer.valueOf(i7));
                            arrayList2.add(dubVar);
                            CharSequence text = dubVar.a().getText();
                            if (text != null) {
                                sb.append(text);
                            }
                        }
                    }
                }
                int J = cr9Var2.J();
                cr9Var2.Q = J;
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
                    cr9 cr9Var = (cr9) arrayList.get(i3);
                    if (cr9Var instanceof ir9) {
                        ir9 ir9Var = (ir9) cr9Var;
                        fs9 fs9Var = ir9Var.a0;
                        fs9Var.c = (ul.M(53.0f) + (ir9Var.V - ir9Var.a.S)) - fs9Var.f;
                    }
                    i3++;
                } else {
                    return;
                }
            }
        }
    }

    public final void S(qd2 qd2Var, kd2 kd2Var) {
        this.E = qd2Var;
        this.F = kd2Var;
    }

    public final void T(CharacterStyle characterStyle, SpannableStringBuilder spannableStringBuilder, int i, int i2) {
        if (characterStyle instanceof ds9) {
            int i3 = ((ds9) characterStyle).b;
            ds9[] ds9VarArr = (ds9[]) spannableStringBuilder.getSpans(i, i2, ds9.class);
            if (ds9VarArr != null && ds9VarArr.length > 0) {
                Arrays.sort(ds9VarArr, Comparator$CC.comparingInt(new ap1(spannableStringBuilder, (byte) 2)));
                for (int i4 = 0; i4 < ds9VarArr.length; i4++) {
                    int spanStart = spannableStringBuilder.getSpanStart(ds9VarArr[i4]);
                    int spanEnd = spannableStringBuilder.getSpanEnd(ds9VarArr[i4]);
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
            spannableStringBuilder.setSpan(new ds9(this, i3, z), i, nextSpanTransition, 33);
            i = nextSpanTransition;
        }
    }

    public final void V(nn7 nn7Var) {
        this.r = nn7Var;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.g;
            if (i < arrayList.size()) {
                ((cr9) arrayList.get(i)).L = nn7Var;
                arrayList.get(i);
                ((cr9) arrayList.get(i)).getClass();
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
                ((cr9) arrayList.get(i)).e0();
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
        cr9 cr9Var = (cr9) arrayList.get(0);
        if (!(cr9Var instanceof pr9) && !(cr9Var instanceof bs9) && !(cr9Var instanceof hr9) && !(cr9Var instanceof tr9) && !(cr9Var instanceof nt9)) {
            return false;
        }
        return true;
    }

    public final void a0(int i) {
        fs9 fs9Var;
        View view;
        boolean z;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.n;
            if (i2 < arrayList.size()) {
                dub dubVar = (dub) arrayList.get(i2);
                if ((dubVar instanceof fs9) && (view = (fs9Var = (fs9) dubVar).T) != null) {
                    um.release(view, fs9Var.F);
                    fs9Var.F = null;
                    View view2 = fs9Var.T;
                    if (fs9Var.a.v && !fs9Var.w) {
                        z = true;
                    } else {
                        z = false;
                    }
                    fs9Var.F = um.update(i, view2, z, (qm) null, fs9Var.b);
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
                    ((cr9) arrayList.get(i)).o(view);
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final void c(org.telegram.tgnet.TLRPC.Chat r10, org.telegram.tgnet.TLRPC.User r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gs9.c(org.telegram.tgnet.TLRPC$Chat, org.telegram.tgnet.TLRPC$User):void");
    }

    public final void f(View view) {
        View view2 = this.Q;
        if (view2 == view && view2 != null) {
            zwa zwaVar = this.R;
            if (zwaVar != null) {
                zwaVar.b(view);
                this.R = null;
            }
            this.Q = null;
            int i = 0;
            while (true) {
                ArrayList arrayList = this.g;
                if (i >= arrayList.size()) {
                    break;
                }
                cr9 cr9Var = (cr9) arrayList.get(i);
                View view3 = cr9Var.Y;
                if (view3 != null && view3 == view) {
                    cr9Var.W();
                    CheckBoxBase checkBoxBase = cr9Var.r;
                    if (checkBoxBase != null) {
                        checkBoxBase.l = false;
                    }
                    cr9Var.Y = null;
                }
                i++;
            }
            if (view == this.E) {
                this.E = null;
                this.F = null;
            }
        }
    }

    public final void g(Canvas canvas, int i, int i2, xd2 xd2Var) {
        int i3;
        boolean z;
        float f;
        float f2;
        gs9 gs9Var;
        xd2 xd2Var2;
        int i4;
        int i5;
        boolean z2;
        kd2 kd2Var;
        R(i, i2);
        if (D()) {
            i3 = svb.Yc;
        } else {
            i3 = svb.Xc;
        }
        this.w.linkColor = svb.w0(i3, this.D);
        boolean z3 = this.d;
        int min = Math.min(this.A, ul.M(900.0f));
        if (z3) {
            canvas.saveLayerAlpha(-i, 0.0f, this.C + i2, min, 255, 31);
        }
        qd2 qd2Var = this.E;
        boolean z4 = false;
        if (qd2Var != null && qd2Var.Gc > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            float f3 = qd2Var.Ec - qd2Var.t0;
            f2 = qd2Var.Gc + f3;
            f = f3;
            xd2Var2 = xd2Var;
            gs9Var = this;
        } else {
            f = 0.0f;
            f2 = 0.0f;
            gs9Var = this;
            xd2Var2 = xd2Var;
        }
        gs9Var.h(canvas, xd2Var2, z, f, f2);
        if (z3) {
            RectF rectF = ul.P;
            rectF.set(-i, min - ul.M(32.0f), this.C + i2, min);
            this.z.r(canvas, rectF, 3, 1.0f);
            canvas.restore();
            if (D()) {
                i4 = svb.Ob;
            } else {
                i4 = svb.Bd;
            }
            int w0 = svb.w0(i4, this.D);
            if (this.I == null) {
                this.I = new hsb(fg6.M0(2131745012, null), 16.0f, ul.o());
            }
            z51 z51Var = this.G;
            if (z51Var == null) {
                this.G = new z51(this.Q, 1.5f, 2.0f);
            } else {
                View view = z51Var.a;
                View view2 = this.Q;
                if (view != view2) {
                    z51Var.a = view2;
                }
            }
            Paint paint = this.H;
            if (paint == null) {
                paint = new Paint(1);
                this.H = paint;
            }
            paint.setColor(svb.r1(0.1f, w0));
            float f4 = this.I.c;
            int i6 = this.C;
            float f5 = (((i6 + i5) + this.T) / 2.0f) - this.S;
            float M = ul.M(4.0f) + min;
            float M2 = (((this.C + this.S) + this.T) - ul.M(24.0f)) / 2.0f;
            RectF rectF2 = this.K;
            rectF2.set(f5 - M2, M, f5 + M2, ul.M(42.0f) + M);
            qd2 qd2Var2 = this.E;
            if (qd2Var2 != null && (kd2Var = this.F) != null && kd2Var.n1(qd2Var2, 7)) {
                z2 = true;
            } else {
                z2 = false;
            }
            lf6 lf6Var = this.J;
            if (lf6Var != null && !z2 && !lf6Var.c() && !this.J.d()) {
                this.J.a();
            }
            lf6 lf6Var2 = this.J;
            if (lf6Var2 == null) {
                if (z2) {
                    lf6 lf6Var3 = new lf6();
                    this.J = lf6Var3;
                    lf6Var3.x.setStrokeWidth(ul.M(1.25f));
                    this.J.D = true;
                }
            } else if (z2 && (lf6Var2.c() || this.J.d())) {
                lf6 lf6Var4 = this.J;
                lf6Var4.b = -1L;
                lf6Var4.c = -1L;
            }
            lf6 lf6Var5 = this.J;
            if (lf6Var5 != null) {
                lf6Var5.g(svb.r1(0.1f, w0), svb.r1(0.3f, w0), svb.r1(0.3f, w0), svb.r1(1.2f, w0));
            }
            float a = this.G.a(0.075f);
            if (a != 1.0f) {
                z4 = true;
            }
            if (z4) {
                canvas.save();
                canvas.scale(a, a, rectF2.centerX(), rectF2.centerY());
            }
            canvas.drawRoundRect(rectF2, ul.M(8.0f), ul.M(8.0f), this.H);
            lf6 lf6Var6 = this.J;
            if (lf6Var6 != null && !lf6Var6.c()) {
                this.J.e(rectF2);
                this.J.j(8.0f);
                this.J.draw(canvas);
                View view3 = this.Q;
                if (view3 != null) {
                    view3.invalidate();
                }
            }
            this.I.c(rectF2.centerX() - (f4 / 2.0f), rectF2.centerY(), 1.0f, w0, canvas);
            if (z4) {
                canvas.restore();
            }
        }
    }

    public final void h(Canvas canvas, xd2 xd2Var, boolean z, float f, float f2) {
        boolean z2;
        float f3;
        View view;
        float f4;
        float f5;
        boolean z3;
        boolean z4;
        float f6;
        float f7;
        float T1;
        Canvas canvas2;
        ir9 ir9Var;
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
                zq9 zq9Var = (zq9) arrayList.get(i6);
                int r = r(zq9Var.a, xd2Var);
                int i8 = zq9Var.b;
                ArrayList arrayList2 = this.g;
                float f19 = 4.0f;
                if (i8 >= 0 && i8 < arrayList2.size() && xd2Var != null && (this.s || this.u)) {
                    float max = Math.max(f17, Math.min(1.0f, xd2Var.L1));
                    cr9 cr9Var = (cr9) arrayList2.get(i8);
                    int d = f10.d(4.0f, cr9Var.b.bottom, i5);
                    float f20 = cr9Var.R + cr9Var.S;
                    if (cr9Var.U) {
                        i4 = d;
                    } else {
                        i4 = i5;
                    }
                    float f21 = f20 - i4;
                    float f22 = cr9Var.P + cr9Var.Q;
                    if (!cr9Var.T) {
                        d = i5;
                    }
                    i3 = Math.round(ul.T1(f21, f22 - d, max));
                } else {
                    int i9 = i5;
                    int i10 = i9;
                    while (true) {
                        if (i9 < arrayList2.size()) {
                            cr9 cr9Var2 = (cr9) arrayList2.get(i9);
                            boolean T = cr9Var2.T();
                            Rect rect = cr9Var2.b;
                            if (T) {
                                float f23 = f19;
                                if (xd2Var != null && (this.s || this.u)) {
                                    J2 = ul.W1(Math.max(f17, Math.min(1.0f, xd2Var.L1)), cr9Var2.S, cr9Var2.Q);
                                } else {
                                    J2 = cr9Var2.J();
                                }
                                int i11 = J2 + i10;
                                if (i9 == i8 && rect.bottom > ul.M(f23)) {
                                    f16 = f23;
                                    i11 = to9.f(f16, rect.bottom, i11);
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
                int i12 = zq9Var.b;
                ArrayList arrayList3 = this.g;
                float f24 = 1.0f;
                for (int i13 = zq9Var.a; i13 < Math.min(i12 + 1, arrayList3.size()); i13++) {
                    cr9 cr9Var3 = (cr9) arrayList3.get(i13);
                    if (cr9Var3.T()) {
                        f24 *= cr9Var3.A();
                    }
                }
                int M = ul.M(3.0f) * zq9Var.d;
                int i14 = zq9Var.e + M;
                int i15 = M + zq9Var.f;
                if (i3 - r > i14 + i15) {
                    r += i14;
                    i3 -= i15;
                }
                RectF rectF = ul.P;
                rectF.set(zq9Var.c, r, this.C - ul.M(zq9Var.d * 12), i3);
                canvas3.save();
                canvas3.scale(f24, f24, rectF.centerX(), rectF.centerY());
                float floor = (float) Math.floor(fma.T0 / 3.0f);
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
            cr9 cr9Var4 = (cr9) this.g.get(i16);
            if ((cr9Var4 instanceof rr9) && (cr9Var4.T || cr9Var4.U)) {
                rr9 rr9Var = (rr9) cr9Var4;
                int r2 = rr9Var.Z.r();
                fs9 fs9Var = rr9Var.a0;
                if (fs9Var != null) {
                    i2 = fs9Var.r();
                } else {
                    i2 = 0;
                }
                int max2 = Math.max(r2, i2);
                if (max2 > 0) {
                    if (xd2Var != null && (this.s || this.u)) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (z5) {
                        f11 = Math.max(0.0f, Math.min(f18, xd2Var.L1));
                    } else {
                        f11 = f18;
                    }
                    if (z5) {
                        if (rr9Var.U) {
                            f14 = f18;
                        } else {
                            f14 = 0.0f;
                        }
                        if (rr9Var.T) {
                            f15 = f18;
                        } else {
                            f15 = 0.0f;
                        }
                        f12 = ul.T1(f14, f15, f11);
                    } else if (rr9Var.T) {
                        f12 = f18;
                    } else {
                        f12 = 0.0f;
                    }
                    if (f12 > 0.0f) {
                        float f25 = ((this.C + this.T) - this.S) / 2.0f;
                        float f26 = max2 / 2.0f;
                        float M2 = (f25 - f26) - ul.M(30.0f);
                        float M3 = f25 + f26 + ul.M(30.0f);
                        if (z5) {
                            f13 = ul.T1(rr9Var.R, rr9Var.P, f11);
                            J = ul.W1(f11, rr9Var.S, rr9Var.Q);
                        } else {
                            f13 = rr9Var.P;
                            J = rr9Var.J();
                        }
                        float M4 = ul.M(8.0f) + f13;
                        float M5 = (f13 + J) - ul.M(8.0f);
                        if (M5 > M4) {
                            RectF rectF2 = ul.P;
                            rectF2.set(M2, M4, M3, M5);
                            float floor2 = (float) Math.floor(fma.T0 / 2.0f);
                            this.y.d(canvas3, rectF2, floor2, floor2, floor2, f12, false, false);
                            Drawable drawable = this.i;
                            if (drawable == null) {
                                drawable = a.b.getDrawable(2131231973).mutate();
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
                            this.i.setBounds(ul.M(8.0f) + i17, ul.M(7.0f) + i18, to9.w(8.0f, i17, intrinsicWidth), to9.w(7.0f, i18, intrinsicHeight));
                            canvas3.scale(-1.0f, -1.0f, this.i.getBounds().centerX(), this.i.getBounds().centerY());
                            this.i.draw(canvas3);
                            canvas3.restore();
                            canvas3.save();
                            canvas3.clipRect(M2, M4, M3, M5);
                            int i19 = (int) M3;
                            int i20 = (int) M5;
                            this.i.setBounds(ez6.x(8.0f, i19, intrinsicWidth), ez6.x(7.0f, i20, intrinsicHeight), i19 - ul.M(8.0f), i20 - ul.M(7.0f));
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
        k97 k97Var = this.b;
        if (!this.O && (k97Var == null || !qh7.s1(this.a).l4.A(k97Var))) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!z2 && this.U == null) {
            this.V = 0.0f;
        } else {
            zm zmVar = this.U;
            if (zmVar == null) {
                zm zmVar2 = new zm(0L, 350L, n63.h);
                this.U = zmVar2;
                zmVar = zmVar2;
            }
            if (z2) {
                f3 = 1.0f;
            } else {
                f3 = 0.0f;
            }
            float e = zmVar.e(false, f3);
            this.V = e;
            if (e > 0.0f && (view = this.Q) != null) {
                view.invalidate();
            }
        }
        if (xd2Var != null && (this.s || this.u)) {
            f4 = 1.0f;
            f5 = Math.max(0.0f, Math.min(1.0f, xd2Var.L1));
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
                cr9 cr9Var5 = (cr9) arrayList4.get(i22);
                if (cr9Var5 instanceof ir9) {
                    ir9 ir9Var2 = (ir9) cr9Var5;
                    ir9Var2.g0 = ul.T1(ir9Var2.R, ir9Var2.P, f5) + ir9Var2.J();
                    int i23 = i22 + 1;
                    while (true) {
                        if (i23 < arrayList4.size()) {
                            cr9 cr9Var6 = (cr9) arrayList4.get(i23);
                            do {
                                cr9Var6 = cr9Var6.O;
                                if (cr9Var6 == null) {
                                    f10 = ul.T1(((cr9) arrayList4.get(i23)).R, ((cr9) arrayList4.get(i23)).P, f5);
                                    break;
                                }
                            } while (cr9Var6 != ir9Var2);
                            i23++;
                        } else {
                            f10 = Float.MAX_VALUE;
                            break;
                        }
                    }
                    ir9Var2.h0 = f10;
                }
            }
        }
        ArrayList arrayList5 = this.g;
        for (int i24 = 0; i24 < arrayList5.size(); i24++) {
            cr9 cr9Var7 = (cr9) arrayList5.get(i24);
            if (cr9Var7 instanceof xr9) {
                xr9 xr9Var = (xr9) cr9Var7;
                if (xr9Var.k0) {
                    f8 = 1.0f;
                } else {
                    f8 = 0.0f;
                }
                if (xr9Var.j0) {
                    f9 = 1.0f;
                } else {
                    f9 = 0.0f;
                }
                xr9Var.l0 = ul.T1(f8, f9, f5);
                xr9Var.m0 = ul.W1(f5, xr9Var.S, xr9Var.Q);
            }
        }
        int i25 = 0;
        while (i25 < this.g.size()) {
            cr9 cr9Var8 = (cr9) this.g.get(i25);
            if (cr9Var8.T || cr9Var8.U) {
                float T12 = ul.T1(cr9Var8.R, cr9Var8.P, f5);
                boolean z7 = cr9Var8 instanceof jr9;
                if (z7) {
                    T1 = 1.0f;
                } else {
                    if (cr9Var8.U) {
                        f6 = 1.0f;
                    } else {
                        f6 = 0.0f;
                    }
                    if (cr9Var8.T) {
                        f7 = 1.0f;
                    } else {
                        f7 = 0.0f;
                    }
                    T1 = ul.T1(f6, f7, f5);
                }
                if (T1 > 0.0f) {
                    int J3 = cr9Var8.J();
                    if (!z3 || (J3 + T12 > f && T12 < f2)) {
                        canvas3.save();
                        if (z4 && (ir9Var = cr9Var8.O) != null && !z7) {
                            float f27 = -3.4028235E38f;
                            float f28 = Float.MAX_VALUE;
                            for (ir9Var = cr9Var8.O; ir9Var != null; ir9Var = ir9Var.O) {
                                f27 = Math.max(f27, ir9Var.g0);
                                f28 = Math.min(f28, ir9Var.h0);
                            }
                            if (f28 <= f27) {
                                canvas3.restore();
                            } else {
                                canvas3.clipRect(-this.S, f27, this.C + this.T, f28);
                            }
                        }
                        canvas3.translate(0.0f, T12);
                        if (T1 < 1.0f) {
                            canvas2 = canvas3;
                            int saveLayerAlpha = canvas2.saveLayerAlpha(-this.S, 0.0f, this.C + this.T, J3, (int) (T1 * 255.0f), 31);
                            cr9Var8.u(canvas2);
                            canvas2.restoreToCount(saveLayerAlpha);
                        } else {
                            canvas2 = canvas3;
                            cr9Var8.u(canvas2);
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
        if (E()) {
            int i = 0;
            while (true) {
                ArrayList arrayList = this.g;
                if (i < arrayList.size()) {
                    cr9 cr9Var = (cr9) arrayList.get(i);
                    if (cr9Var.T) {
                        canvas.save();
                        canvas.translate(0.0f, cr9Var.P);
                        cr9Var.t(canvas, colorFilter);
                        canvas.restore();
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final cr9 j(TL_iv.PageBlock pageBlock, int i, Rect rect, int i2, boolean z) {
        int M;
        int i3;
        int i4;
        w8d w8dVar;
        int i5;
        TLRPC.Document s;
        SpannableStringBuilder spannableStringBuilder;
        boolean z2;
        boolean z3;
        boolean z4;
        int i6;
        int i7;
        SpannableStringBuilder spannableStringBuilder2;
        TL_iv.pageBlockBlockquote pageblockblockquote;
        yr9 yr9Var;
        int i8;
        int i9;
        TextPaint textPaint;
        int i10;
        int i11;
        int i12;
        gs9 gs9Var;
        TL_iv.TL_pageListItemBlocks tL_pageListItemBlocks;
        int M2;
        cr9 cr9Var;
        boolean z5;
        TL_iv.PageBlock pageBlock2;
        gs9 gs9Var2;
        boolean N;
        gs9 gs9Var3 = this;
        Rect rect2 = rect;
        int i13 = rect2.left + rect2.right;
        int i14 = gs9Var3.B;
        if (i13 < i14) {
            boolean z6 = false;
            int i15 = 0;
            if (pageBlock instanceof TL_iv.pageBlockGroup) {
                ArrayList<TL_iv.PageBlock> unwrap = TL_iv.pageBlockGroup.unwrap(((TL_iv.pageBlockGroup) pageBlock).blocks);
                if (unwrap != null) {
                    cr9 cr9Var2 = null;
                    while (i15 < unwrap.size()) {
                        TL_iv.PageBlock pageBlock3 = unwrap.get(i15);
                        if (i15 == 0) {
                            gs9 gs9Var4 = gs9Var3;
                            pageBlock2 = pageBlock3;
                            gs9Var2 = gs9Var4;
                            N = z;
                        } else {
                            gs9 gs9Var5 = gs9Var3;
                            pageBlock2 = pageBlock3;
                            gs9Var2 = gs9Var5;
                            N = N(i15, unwrap);
                        }
                        cr9 j = gs9Var2.j(pageBlock2, i, rect2, i2, N);
                        gs9 gs9Var6 = gs9Var2;
                        if (j != null) {
                            cr9Var2 = j;
                        }
                        i15++;
                        gs9Var3 = gs9Var6;
                        rect2 = rect;
                    }
                    return cr9Var2;
                }
            } else {
                int i16 = i2;
                boolean z7 = pageBlock instanceof TL_iv.pageBlockThinking;
                ArrayList arrayList = gs9Var3.g;
                if (z7) {
                    zr9 zr9Var = new zr9(gs9Var3, new Rect(), i14, gs9Var3.l(pageBlock.text, 0));
                    arrayList.add(zr9Var);
                    return zr9Var;
                } else if (!o.H(pageBlock) && !(pageBlock instanceof TL_iv.pageBlockFooter) && !(pageBlock instanceof TL_iv.pageBlockParagraph)) {
                    if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
                        TL_iv.pageBlockPreformatted pageblockpreformatted = (TL_iv.pageBlockPreformatted) pageBlock;
                        gs9 gs9Var7 = gs9Var3.P;
                        if (gs9Var7 != null) {
                            ArrayList arrayList2 = gs9Var7.g;
                            int size = arrayList2.size();
                            int i17 = 0;
                            while (i17 < size) {
                                Object obj = arrayList2.get(i17);
                                i17++;
                                cr9 cr9Var3 = (cr9) obj;
                                if (qr9.class.isInstance(cr9Var3) && (cr9Var3 instanceof qr9)) {
                                    String str = ((qr9) cr9Var3).q0;
                                    String w = w(pageBlock.text);
                                    if (str != null && str.length() <= w.length() && w.length() > 0) {
                                        z5 = w.startsWith(str);
                                    } else {
                                        z5 = false;
                                    }
                                    if (z5) {
                                        cr9Var = (cr9) qr9.class.cast(cr9Var3);
                                        break;
                                    }
                                }
                            }
                        }
                        cr9Var = null;
                        qr9 qr9Var = new qr9(gs9Var3, rect, gs9Var3.B, pageblockpreformatted, (qr9) cr9Var);
                        qr9Var.G = 2131754040;
                        arrayList.add(qr9Var);
                        return qr9Var;
                    }
                    gs9 gs9Var8 = gs9Var3;
                    boolean z8 = pageBlock instanceof TL_iv.pageBlockList;
                    TextPaint textPaint2 = gs9Var8.x;
                    if (z8) {
                        TL_iv.pageBlockList pageblocklist = (TL_iv.pageBlockList) pageBlock;
                        int i18 = i + 1;
                        textPaint2.setTextSize(ul.M(fma.R0));
                        int M3 = ul.M(16.0f);
                        for (int i19 = 0; i19 < pageblocklist.items.size(); i19++) {
                            if (pageblocklist.items.get(i19).checkbox) {
                                M2 = ul.M(26.0f);
                            } else {
                                M2 = ul.M(16.0f);
                            }
                            M3 = Math.max(M3, M2);
                        }
                        Rect rect3 = new Rect(rect);
                        if (gs9Var8.H()) {
                            rect3.right += M3;
                        } else {
                            rect3.left += M3;
                        }
                        int i20 = 0;
                        while (i20 < pageblocklist.items.size()) {
                            TL_iv.PageListItem pageListItem = pageblocklist.items.get(i20);
                            String str2 = "•◦▪";
                            if (pageListItem instanceof TL_iv.TL_pageListItemText) {
                                TL_iv.TL_pageListItemText tL_pageListItemText = (TL_iv.TL_pageListItemText) pageListItem;
                                wr9 wr9Var = new wr9(gs9Var8, new Rect(rect3), i14, gs9Var8.l(tL_pageListItemText.text, i16));
                                wr9Var.n = M3;
                                if (tL_pageListItemText.checkbox) {
                                    wr9Var.c0(tL_pageListItemText, tL_pageListItemText.checked);
                                } else {
                                    wr9Var.d0("•◦▪".charAt(i % 3) + "");
                                }
                                boolean z9 = tL_pageListItemText.checkbox;
                                boolean z10 = tL_pageListItemText.checked;
                                wr9Var.w = i18;
                                wr9Var.x = z6;
                                wr9Var.y = z9;
                                wr9Var.E = z10;
                                arrayList.add(wr9Var);
                            } else if (pageListItem instanceof TL_iv.TL_pageListItemBlocks) {
                                TL_iv.TL_pageListItemBlocks tL_pageListItemBlocks2 = (TL_iv.TL_pageListItemBlocks) pageListItem;
                                if (!tL_pageListItemBlocks2.blocks.isEmpty()) {
                                    boolean z11 = z6;
                                    boolean z12 = z11 ? 1 : 0;
                                    int i21 = z11;
                                    while (i21 < tL_pageListItemBlocks2.blocks.size()) {
                                        String str3 = str2;
                                        int i22 = i21;
                                        cr9 j2 = j(tL_pageListItemBlocks2.blocks.get(i21), i18, new Rect(rect3), i16, N(i21, tL_pageListItemBlocks2.blocks));
                                        int i23 = i18;
                                        if (j2 != null && !z12) {
                                            j2.n = M3;
                                            if (tL_pageListItemBlocks2.checkbox) {
                                                j2.c0(tL_pageListItemBlocks2, tL_pageListItemBlocks2.checked);
                                            } else {
                                                j2.d0(str3.charAt(i % 3) + "");
                                            }
                                            boolean z13 = tL_pageListItemBlocks2.checkbox;
                                            boolean z14 = tL_pageListItemBlocks2.checked;
                                            j2.w = i23;
                                            tL_pageListItemBlocks = tL_pageListItemBlocks2;
                                            j2.x = false;
                                            j2.y = z13;
                                            j2.E = z14;
                                            z12 = true;
                                        } else {
                                            tL_pageListItemBlocks = tL_pageListItemBlocks2;
                                        }
                                        i18 = i23;
                                        i21 = i22 + 1;
                                        gs9Var8 = this;
                                        tL_pageListItemBlocks2 = tL_pageListItemBlocks;
                                        str2 = str3;
                                        z12 = z12;
                                    }
                                    i12 = i18;
                                    gs9Var = gs9Var8;
                                    int size2 = arrayList.size();
                                    for (int size3 = arrayList.size(); size3 < size2; size3++) {
                                        cr9 cr9Var4 = (cr9) arrayList.get(size3);
                                        if (cr9Var4.w == 0) {
                                            cr9Var4.w = i12;
                                            cr9Var4.x = false;
                                        }
                                    }
                                    i20++;
                                    gs9Var8 = gs9Var;
                                    z6 = false;
                                    i18 = i12;
                                }
                            }
                            i12 = i18;
                            gs9Var = gs9Var8;
                            i20++;
                            gs9Var8 = gs9Var;
                            z6 = false;
                            i18 = i12;
                        }
                    } else {
                        gs9 gs9Var9 = gs9Var8;
                        boolean z15 = true;
                        if (pageBlock instanceof TL_iv.pageBlockOrderedList) {
                            TL_iv.pageBlockOrderedList pageblockorderedlist = (TL_iv.pageBlockOrderedList) pageBlock;
                            int i24 = i + 1;
                            textPaint2.setTextSize(ul.M(fma.R0));
                            new TextPaint(textPaint2).setTypeface(ul.o());
                            int M4 = ul.M(16.0f);
                            for (int i25 = 0; i25 < pageblockorderedlist.items.size(); i25++) {
                                TL_iv.PageListOrderedItem pageListOrderedItem = pageblockorderedlist.items.get(i25);
                                String M5 = M(pageblockorderedlist, pageListOrderedItem, i25);
                                if (pageListOrderedItem.checkbox) {
                                    i11 = ul.M(26.0f);
                                } else {
                                    i11 = 0;
                                }
                                M4 = Math.max(M4, ul.M(8.0f) + ((int) Math.ceil(textPaint.measureText(M5))) + i11);
                            }
                            Rect rect4 = new Rect(rect);
                            if (gs9Var9.H()) {
                                rect4.right += M4;
                            } else {
                                rect4.left += M4;
                            }
                            int i26 = 0;
                            while (i26 < pageblockorderedlist.items.size()) {
                                TL_iv.PageListOrderedItem pageListOrderedItem2 = pageblockorderedlist.items.get(i26);
                                if (pageListOrderedItem2 instanceof TL_iv.TL_pageListOrderedItemText) {
                                    TL_iv.TL_pageListOrderedItemText tL_pageListOrderedItemText = (TL_iv.TL_pageListOrderedItemText) pageListOrderedItem2;
                                    wr9 wr9Var2 = new wr9(gs9Var9, new Rect(rect4), i14, gs9Var9.l(tL_pageListOrderedItemText.text, i16));
                                    wr9Var2.n = M4;
                                    wr9Var2.d0(M(pageblockorderedlist, tL_pageListOrderedItemText, i26));
                                    if (tL_pageListOrderedItemText.checkbox) {
                                        wr9Var2.c0(tL_pageListOrderedItemText, tL_pageListOrderedItemText.checked);
                                    }
                                    boolean z16 = tL_pageListOrderedItemText.checkbox;
                                    boolean z17 = tL_pageListOrderedItemText.checked;
                                    wr9Var2.w = i24;
                                    wr9Var2.x = z15;
                                    wr9Var2.y = z16;
                                    wr9Var2.E = z17;
                                    arrayList.add(wr9Var2);
                                } else if (pageListOrderedItem2 instanceof TL_iv.TL_pageListOrderedItemBlocks) {
                                    TL_iv.TL_pageListOrderedItemBlocks tL_pageListOrderedItemBlocks = (TL_iv.TL_pageListOrderedItemBlocks) pageListOrderedItem2;
                                    if (!tL_pageListOrderedItemBlocks.blocks.isEmpty()) {
                                        boolean z18 = false;
                                        int i27 = 0;
                                        while (i27 < tL_pageListOrderedItemBlocks.blocks.size()) {
                                            gs9 gs9Var10 = gs9Var9;
                                            int i28 = i24;
                                            cr9 j3 = gs9Var10.j(tL_pageListOrderedItemBlocks.blocks.get(i27), i28, new Rect(rect4), i16, N(i27, tL_pageListOrderedItemBlocks.blocks));
                                            gs9Var9 = gs9Var10;
                                            i24 = i28;
                                            int i29 = i16;
                                            if (j3 != null && !z18) {
                                                j3.n = M4;
                                                if (tL_pageListOrderedItemBlocks.checkbox) {
                                                    j3.c0(tL_pageListOrderedItemBlocks, tL_pageListOrderedItemBlocks.checked);
                                                }
                                                j3.d0(M(pageblockorderedlist, tL_pageListOrderedItemBlocks, i26));
                                                if (tL_pageListOrderedItemBlocks.checkbox) {
                                                    j3.c0(tL_pageListOrderedItemBlocks, tL_pageListOrderedItemBlocks.checked);
                                                }
                                                boolean z19 = tL_pageListOrderedItemBlocks.checkbox;
                                                boolean z20 = tL_pageListOrderedItemBlocks.checked;
                                                j3.w = i24;
                                                j3.x = true;
                                                j3.y = z19;
                                                j3.E = z20;
                                                z18 = true;
                                            }
                                            i27++;
                                            i16 = i29;
                                        }
                                        i10 = i16;
                                        int size4 = arrayList.size();
                                        for (int size5 = arrayList.size(); size5 < size4; size5++) {
                                            cr9 cr9Var5 = (cr9) arrayList.get(size5);
                                            if (cr9Var5.w == 0) {
                                                cr9Var5.w = i24;
                                                cr9Var5.x = true;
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
                        boolean z21 = pageBlock instanceof TL_iv.pageBlockBlockquote;
                        ArrayList arrayList3 = gs9Var9.h;
                        if (z21) {
                            int i31 = rect.left;
                            int size6 = arrayList.size();
                            TL_iv.pageBlockBlockquote pageblockblockquote2 = (TL_iv.pageBlockBlockquote) pageBlock;
                            SpannableStringBuilder l = gs9Var9.l(pageBlock.text, Q(i30, q(pageBlock)));
                            TL_iv.RichText richText = pageblockblockquote2.caption;
                            if (richText != null && !TextUtils.isEmpty(w(richText))) {
                                spannableStringBuilder2 = gs9Var9.l(pageblockblockquote2.caption, Q(i30, 11));
                            } else {
                                spannableStringBuilder2 = null;
                            }
                            if (pageblockblockquote2.collapsed) {
                                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(l);
                                if (spannableStringBuilder2 != null) {
                                    spannableStringBuilder3.append('\n');
                                    i9 = spannableStringBuilder3.length();
                                    spannableStringBuilder3.append((CharSequence) spannableStringBuilder2);
                                } else {
                                    i9 = -1;
                                }
                                int i32 = i9;
                                ?? xr9Var = new xr9(gs9Var9, new Rect(ul.M(12.0f) + rect.left, ul.M(4.0f) + rect.top, ul.M(20.0f) + rect.right, ul.M(4.0f) + rect.bottom), gs9Var9.B, pageblockblockquote2, spannableStringBuilder3);
                                pageblockblockquote = pageblockblockquote2;
                                xr9Var.e0 = i32;
                                xr9Var.k0(ul.M(8.0f), ul.M(8.0f));
                                yr9Var = xr9Var;
                            } else {
                                pageblockblockquote = pageblockblockquote2;
                                yr9Var = new yr9(gs9Var9, new Rect(ul.M(12.0f) + rect.left, ul.M(12.0f) + rect.top, ul.M(12.0f) + rect.right, ul.M(14.0f) + rect.bottom), gs9Var9.B, l, spannableStringBuilder2, Layout.Alignment.ALIGN_NORMAL);
                            }
                            yr9Var.G = 2131753981;
                            arrayList.add(yr9Var);
                            int size7 = arrayList.size() - 1;
                            int M6 = ul.M(8.0f);
                            if (pageblockblockquote.collapsed) {
                                i8 = ul.M(8.0f);
                            } else {
                                i8 = 0;
                            }
                            arrayList3.add(new zq9(size6, size7, i31, i, M6, i8));
                            return yr9Var;
                        }
                        ArrayList arrayList4 = arrayList;
                        if (pageBlock instanceof TL_iv.pageBlockBlockquoteBlocks) {
                            int i33 = rect.left;
                            int i34 = i + 1;
                            float f = 6.0f;
                            int size8 = arrayList4.size();
                            TL_iv.pageBlockBlockquoteBlocks pageblockblockquoteblocks = (TL_iv.pageBlockBlockquoteBlocks) pageBlock;
                            TL_iv.RichText richText2 = pageblockblockquoteblocks.caption;
                            if (richText2 != null && !TextUtils.isEmpty(w(richText2))) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            int i35 = 0;
                            while (i35 < pageblockblockquoteblocks.blocks.size()) {
                                if (i35 == 0) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (i35 == pageblockblockquoteblocks.blocks.size() - 1) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                float f2 = f;
                                TL_iv.PageBlock pageBlock4 = pageblockblockquoteblocks.blocks.get(i35);
                                int M7 = ul.M(12.0f) + rect.left;
                                int i36 = rect.top;
                                if (z3) {
                                    i6 = ul.M(4.0f);
                                } else {
                                    i6 = 0;
                                }
                                int i37 = i36 + i6;
                                int M8 = ul.M(12.0f) + rect.right;
                                ArrayList arrayList5 = arrayList4;
                                int i38 = rect.bottom;
                                if (z4 && !z2) {
                                    i7 = ul.M(4.0f);
                                } else {
                                    i7 = 0;
                                }
                                j(pageBlock4, i34, new Rect(M7, i37, M8, i38 + i7), Q(i30, 9), N(i35, pageblockblockquoteblocks.blocks));
                                i35++;
                                i30 = i30;
                                arrayList4 = arrayList5;
                                f = f2;
                            }
                            int i39 = i30;
                            float f3 = f;
                            ArrayList arrayList6 = arrayList4;
                            if (arrayList6.size() > size8) {
                                ((cr9) arrayList6.get(size8)).F = 2131753981;
                            }
                            if (z2) {
                                wr9 wr9Var3 = new wr9(this, new Rect(ul.M(12.0f) + rect.left, rect.top, ul.M(12.0f) + rect.right, ul.M(f3) + rect.bottom), i14, new SpannableStringBuilder(l(pageblockblockquoteblocks.caption, Q(i39, 11))));
                                wr9Var3.e0 = 0;
                                wr9Var3.k0(ul.M(2.0f), 0);
                                arrayList6.add(wr9Var3);
                            }
                            arrayList3.add(new zq9(size8, arrayList6.size() - 1, i33, i, 0, 0));
                            return null;
                        } else if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                            TL_iv.pageBlockPullquote pageblockpullquote = (TL_iv.pageBlockPullquote) pageBlock;
                            SpannableStringBuilder l2 = l(pageBlock.text, Q(i30, q(pageBlock)));
                            TL_iv.RichText richText3 = pageblockpullquote.caption;
                            if (richText3 != null && !TextUtils.isEmpty(w(richText3))) {
                                spannableStringBuilder = l(pageblockpullquote.caption, Q(i30, 11));
                            } else {
                                spannableStringBuilder = null;
                            }
                            yr9 yr9Var2 = new yr9(this, new Rect(ul.M(30.0f) + rect.left, ul.M(16.0f) + rect.top, ul.M(30.0f) + rect.right, ul.M(16.0f) + rect.bottom), this.B, l2, spannableStringBuilder, Layout.Alignment.ALIGN_CENTER);
                            yr9Var2.G = 2131753982;
                            arrayList4.add(yr9Var2);
                            return yr9Var2;
                        } else if (pageBlock instanceof TL_iv.pageBlockButtonRow) {
                            er9 er9Var = new er9(this, rect, i14, (TL_iv.pageBlockButtonRow) pageBlock);
                            er9Var.G = 2131754867;
                            arrayList4.add(er9Var);
                            return er9Var;
                        } else if (pageBlock instanceof TL_iv.pageBlockTable) {
                            try {
                                vr9 vr9Var = new vr9(this, rect, i14, (TL_iv.pageBlockTable) pageBlock);
                                vr9Var.G = 2131754850;
                                arrayList4.add(vr9Var);
                                return vr9Var;
                            } catch (IllegalArgumentException unused) {
                                return null;
                            }
                        } else if (pageBlock instanceof TL_iv.pageBlockMath) {
                            nr9 nr9Var = new nr9(this, rect, i14, (TL_iv.pageBlockMath) pageBlock);
                            arrayList4.add(nr9Var);
                            return nr9Var;
                        } else if (pageBlock instanceof TL_iv.pageBlockDivider) {
                            kr9 kr9Var = new kr9(this, rect, i14);
                            arrayList4.add(kr9Var);
                            return kr9Var;
                        } else if (pageBlock instanceof TL_iv.pageBlockPhoto) {
                            TL_iv.pageBlockPhoto pageblockphoto = (TL_iv.pageBlockPhoto) pageBlock;
                            pr9 pr9Var = new pr9(this, rect, this.B, pageblockphoto, arrayList4.isEmpty());
                            arrayList4.add(pr9Var);
                            k(pageblockphoto.caption, rect, i30);
                            return pr9Var;
                        } else if (pageBlock instanceof TL_iv.pageBlockVideo) {
                            TL_iv.pageBlockVideo pageblockvideo = (TL_iv.pageBlockVideo) pageBlock;
                            bs9 bs9Var = new bs9(this, rect, this.B, pageblockvideo, arrayList4.isEmpty());
                            arrayList4.add(bs9Var);
                            k(pageblockvideo.caption, rect, i30);
                            return bs9Var;
                        } else if (pageBlock instanceof TL_iv.pageBlockCollage) {
                            TL_iv.pageBlockCollage pageblockcollage = (TL_iv.pageBlockCollage) pageBlock;
                            hr9 hr9Var = new hr9(this, rect, this.B, pageblockcollage, arrayList4.isEmpty());
                            arrayList4.add(hr9Var);
                            k(pageblockcollage.caption, rect, i30);
                            return hr9Var;
                        } else if (pageBlock instanceof TL_iv.pageBlockSlideshow) {
                            TL_iv.pageBlockSlideshow pageblockslideshow = (TL_iv.pageBlockSlideshow) pageBlock;
                            tr9 tr9Var = new tr9(this, rect, this.B, pageblockslideshow, arrayList4.isEmpty());
                            arrayList4.add(tr9Var);
                            k(pageblockslideshow.caption, rect, i30);
                            return tr9Var;
                        } else if (pageBlock instanceof TL_iv.pageBlockMap) {
                            TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) pageBlock;
                            mr9 mr9Var = new mr9(this, rect, i14, pageblockmap);
                            arrayList4.add(mr9Var);
                            k(pageblockmap.caption, rect, i30);
                            return mr9Var;
                        } else if (pageBlock instanceof TL_iv.pageBlockAudio) {
                            TL_iv.pageBlockAudio pageblockaudio = (TL_iv.pageBlockAudio) pageBlock;
                            HashMap hashMap = this.m;
                            if (((k97) hashMap.get(pageblockaudio)) == null && (s = s(pageblockaudio.audio_id)) != null) {
                                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                tL_message.out = true;
                                int i40 = -Long.valueOf(pageblockaudio.audio_id).hashCode();
                                pageblockaudio.mid = i40;
                                tL_message.id = i40;
                                k97 k97Var = this.b;
                                tL_message.realId = k97Var.M1();
                                tL_message.dialog_id = k97.B0(k97Var.k);
                                TLRPC.Peer peer = k97Var.k.peer_id;
                                tL_message.peer_id = peer;
                                int i41 = this.a;
                                if (peer == null) {
                                    TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                    tL_message.peer_id = tL_peerUser;
                                    tL_peerUser.user_id = uic.h(i41).e();
                                }
                                TLRPC.TL_peerUser tL_peerUser2 = new TLRPC.TL_peerUser();
                                tL_message.from_id = tL_peerUser2;
                                tL_peerUser2.user_id = uic.h(i41).e();
                                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                tL_message.message = "";
                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                tL_message.media = tL_messageMediaDocument;
                                tL_messageMediaDocument.flags |= 3;
                                tL_messageMediaDocument.document = s;
                                tL_message.flags |= 768;
                                k97 k97Var2 = new k97(i41, tL_message, false, true);
                                this.l.add(k97Var2);
                                hashMap.put(pageblockaudio, k97Var2);
                            }
                            br9 br9Var = new br9(this, rect, i14, pageblockaudio);
                            arrayList4.add(br9Var);
                            k(pageblockaudio.caption, rect, i30);
                            return br9Var;
                        } else if (pageBlock instanceof TL_iv.pageBlockDocument) {
                            TL_iv.pageBlockDocument pageblockdocument = (TL_iv.pageBlockDocument) pageBlock;
                            lr9 lr9Var = new lr9(this, rect, i14, pageblockdocument);
                            arrayList4.add(lr9Var);
                            k(pageblockdocument.caption, rect, i30);
                            return lr9Var;
                        } else if (pageBlock instanceof TL_iv.pageBlockCover) {
                            return j(((TL_iv.pageBlockCover) pageBlock).cover, i, rect, i30, false);
                        } else {
                            if (pageBlock instanceof TL_iv.pageBlockAnchor) {
                                String str4 = ((TL_iv.pageBlockAnchor) pageBlock).name;
                                if (str4 == null) {
                                    return null;
                                }
                                this.j.put(str4.toLowerCase(), Integer.valueOf(arrayList4.size()));
                                return null;
                            }
                            if (pageBlock instanceof TL_iv.pageBlockEmbed) {
                                TL_iv.pageBlockEmbed pageblockembed = (TL_iv.pageBlockEmbed) pageBlock;
                                AtomicInteger atomicInteger = nt9.v0;
                                if (pageblockembed.html != null && z8d.m(pageblockembed.url)) {
                                    if (z8d.m(pageblockembed.url)) {
                                        String str5 = pageblockembed.url;
                                        int k0 = i14 + (nt9.k0() << 1);
                                        if (z8d.m(str5)) {
                                            w8dVar = (w8d) z8d.a.get(str5);
                                        } else {
                                            w8dVar = null;
                                        }
                                        if (w8dVar != null && (i5 = w8dVar.e) != 0) {
                                            k0 = Math.min(k0, ul.M(Math.max(200, i5)));
                                        }
                                        i14 = k0 - (nt9.k0() << 1);
                                    }
                                    nt9 nt9Var = new nt9(this, rect, i14, pageblockembed, arrayList4.isEmpty());
                                    arrayList4.add(nt9Var);
                                    k(pageblockembed.caption, rect, i30);
                                    return nt9Var;
                                }
                            }
                            if (pageBlock instanceof TL_iv.pageBlockUnsupported) {
                                if (v1e.a(i30, 9)) {
                                    i4 = ul.M(6.0f);
                                } else if (i > 0) {
                                    i4 = ul.M(4.0f);
                                } else {
                                    i4 = 0;
                                }
                                as9 as9Var = new as9(this, new Rect((rect.left + i4) - ul.M(7.0f), Math.max(ul.M(14.0f), rect.top), (rect.right + i4) - ul.M(7.0f), Math.max(ul.M(14.0f), rect.bottom)), this.B, arrayList4.size(), i);
                                this.e.add(as9Var);
                                if (i == 0) {
                                    this.f.add(as9Var);
                                }
                                arrayList4.add(as9Var);
                                return as9Var;
                            } else if (pageBlock instanceof TL_iv.pageBlockDetails) {
                                TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) pageBlock;
                                ir9 ir9Var = new ir9(this, rect, this.B, pageblockdetails, l(pageblockdetails.title, i30 & (-17)));
                                arrayList4.add(ir9Var);
                                for (int i42 = 0; i42 < pageblockdetails.blocks.size(); i42++) {
                                    j(pageblockdetails.blocks.get(i42), i + 1, rect, i30, N(i42, pageblockdetails.blocks));
                                }
                                arrayList4.add(new jr9(this, new Rect(rect.left, 0, rect.right, 0), i14));
                                for (int size9 = arrayList4.size(); size9 < arrayList4.size(); size9++) {
                                    cr9 cr9Var6 = (cr9) arrayList4.get(size9);
                                    if (cr9Var6.O == null) {
                                        cr9Var6.O = ir9Var;
                                    }
                                }
                                return ir9Var;
                            } else {
                                boolean z22 = j21.a;
                                return null;
                            }
                        }
                    }
                } else {
                    boolean H = o.H(pageBlock);
                    wr9 wr9Var4 = new wr9(gs9Var3, rect, i14, gs9Var3.l(pageBlock.text, Q(i16, q(pageBlock))));
                    if (H) {
                        wr9Var4.k0(ul.M(10.0f), ul.M(6.0f));
                    } else if (pageBlock instanceof TL_iv.pageBlockParagraph) {
                        if (z) {
                            M = 0;
                        } else {
                            M = ul.M(6.0f);
                        }
                        wr9Var4.k0(M, ul.M(6.0f));
                    }
                    if (pageBlock instanceof TL_iv.pageBlockHeading1) {
                        i3 = 2131754015;
                    } else if (pageBlock instanceof TL_iv.pageBlockHeading2) {
                        i3 = 2131754014;
                    } else if (pageBlock instanceof TL_iv.pageBlockHeading3) {
                        i3 = 2131754013;
                    } else if (pageBlock instanceof TL_iv.pageBlockHeading4) {
                        i3 = 2131754012;
                    } else if (pageBlock instanceof TL_iv.pageBlockHeading5) {
                        i3 = 2131754011;
                    } else if (pageBlock instanceof TL_iv.pageBlockHeading6) {
                        i3 = 2131754010;
                    } else if (pageBlock instanceof TL_iv.pageBlockFooter) {
                        i3 = 2131754017;
                    } else {
                        i3 = 0;
                    }
                    wr9Var4.G = i3;
                    arrayList.add(wr9Var4);
                    return wr9Var4;
                }
            }
        }
        return null;
    }

    public final void k(TL_iv.PageCaption pageCaption, Rect rect, int i) {
        boolean z;
        SpannableStringBuilder spannableStringBuilder;
        if (pageCaption != null) {
            TL_iv.RichText richText = pageCaption.text;
            boolean z2 = false;
            if (richText != null && !(richText instanceof TL_iv.textEmpty)) {
                z = true;
            } else {
                z = false;
            }
            TL_iv.RichText richText2 = pageCaption.credit;
            if (richText2 != null && !(richText2 instanceof TL_iv.textEmpty)) {
                z2 = true;
            }
            if (!z && !z2) {
                return;
            }
            int Q = Q(i, 10);
            SpannableStringBuilder spannableStringBuilder2 = null;
            if (z) {
                spannableStringBuilder = l(pageCaption.text, Q);
            } else {
                spannableStringBuilder = null;
            }
            if (z2) {
                spannableStringBuilder2 = l(pageCaption.credit, Q);
            }
            this.g.add(new gr9(this, rect, this.B, spannableStringBuilder, spannableStringBuilder2));
        }
    }

    public final SpannableStringBuilder l(TL_iv.RichText richText, int i) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (i == 0) {
            m(richText, spannableStringBuilder, 0);
        } else {
            n(richText, spannableStringBuilder, i, new ds9(this, i, false));
        }
        if (richText != null && spannableStringBuilder.length() > 0) {
            spannableStringBuilder.setSpan(new ar9(richText, i), 0, spannableStringBuilder.length(), 33);
        }
        return spannableStringBuilder;
    }

    public final void m(TL_iv.RichText richText, SpannableStringBuilder spannableStringBuilder, int i) {
        CharSequence charSequence;
        Object size;
        int length = spannableStringBuilder.length();
        if (!(richText instanceof TL_iv.textEmpty)) {
            if (richText instanceof TL_iv.textPlain) {
                spannableStringBuilder.append(((TL_iv.textPlain) richText).text);
            } else {
                if (richText instanceof TL_iv.textDiff) {
                    TL_iv.textDiff textdiff = (TL_iv.textDiff) richText;
                    boolean j = mt9.j(textdiff.text);
                    boolean j2 = mt9.j(textdiff.old_text);
                    if (j) {
                        if (!j2) {
                            n(textdiff.old_text, spannableStringBuilder, i, new kub(y(8192), 0));
                        }
                    } else {
                        TL_iv.RichText richText2 = textdiff.text;
                        if (j2) {
                            n(richText2, spannableStringBuilder, i, new kub(y(4096), 0));
                        } else {
                            n(richText2, spannableStringBuilder, i, new lxa());
                        }
                    }
                } else if (richText instanceof TL_iv.textBold) {
                    int i2 = i | 16;
                    n(richText.text, spannableStringBuilder, i2, new ds9(this, i2, false));
                } else if (richText instanceof TL_iv.textItalic) {
                    int i3 = i | 32;
                    n(richText.text, spannableStringBuilder, i3, new ds9(this, i3, false));
                } else if (richText instanceof TL_iv.textUnderline) {
                    int i4 = i | 64;
                    n(richText.text, spannableStringBuilder, i4, new ds9(this, i4, false));
                } else if (richText instanceof TL_iv.textStrike) {
                    int i5 = i | 128;
                    n(richText.text, spannableStringBuilder, i5, new ds9(this, i5, false));
                } else if (richText instanceof TL_iv.textFixed) {
                    int i6 = i | 256;
                    n(richText.text, spannableStringBuilder, i6, new ds9(this, i6, false));
                } else if (richText instanceof TL_iv.textUrl) {
                    n(richText.text, spannableStringBuilder, i, new egc(((TL_iv.textUrl) richText).url, y(1024)));
                } else if (richText instanceof TL_iv.textEmail) {
                    TL_iv.RichText richText3 = richText.text;
                    n(richText3, spannableStringBuilder, i, new egc("mailto:" + ((TL_iv.textEmail) richText).email, y(1024)));
                } else if (richText instanceof TL_iv.textConcat) {
                    for (int i7 = 0; i7 < richText.texts.size(); i7++) {
                        m(richText.texts.get(i7), spannableStringBuilder, i);
                    }
                } else if (richText instanceof TL_iv.textSubscript) {
                    int i8 = i | 2048;
                    n(richText.text, spannableStringBuilder, i8, new ds9(this, i8, false));
                } else if (richText instanceof TL_iv.textSuperscript) {
                    int i9 = i | 4096;
                    n(richText.text, spannableStringBuilder, i9, new ds9(this, i9, false));
                } else if (richText instanceof TL_iv.textMarked) {
                    int i10 = i | 8192;
                    n(richText.text, spannableStringBuilder, i10, new ds9(this, i10, false));
                } else if (richText instanceof TL_iv.textPhone) {
                    TL_iv.textPhone textphone = (TL_iv.textPhone) richText;
                    String i11 = ud8.i(textphone.phone, false);
                    if (textphone.phone.startsWith("+")) {
                        i11 = f10.i("+", i11);
                    }
                    n(richText.text, spannableStringBuilder, i, new egc(f10.i("tel:", i11), y(1024)));
                } else if (richText instanceof TL_iv.textAnchor) {
                    TL_iv.textAnchor textanchor = (TL_iv.textAnchor) richText;
                    String str = textanchor.name;
                    if (str != null) {
                        String lowerCase = str.toLowerCase();
                        if (!(textanchor.text instanceof TL_iv.textEmpty)) {
                            this.k.put(lowerCase, textanchor);
                        } else {
                            HashMap hashMap = this.j;
                            if (!hashMap.containsKey(lowerCase)) {
                                hashMap.put(lowerCase, Integer.valueOf(this.g.size()));
                            }
                        }
                    }
                    TL_iv.RichText richText4 = richText.text;
                    String str2 = textanchor.name;
                    if (str2 != null) {
                        str2.toLowerCase();
                    }
                    n(richText4, spannableStringBuilder, i, new e87((byte) 3));
                } else {
                    int i12 = 4;
                    if (richText instanceof TL_iv.textMath) {
                        TL_iv.textMath textmath = (TL_iv.textMath) richText;
                        if (textmath.bitmap == null && !textmath.tried) {
                            textmath.tried = true;
                            c46 a = c46.a(textmath.source, ul.M(this.M + 4), true);
                            if (a != null) {
                                textmath.w = a.b;
                                textmath.h = a.c;
                                textmath.depth = a.d;
                                textmath.bitmap = a.a;
                            }
                        }
                        if (textmath.bitmap != null) {
                            int length2 = spannableStringBuilder.length();
                            spannableStringBuilder.append(" ");
                            int length3 = spannableStringBuilder.length();
                            spannableStringBuilder.setSpan(new etb(null, textmath.bitmap, textmath.w, textmath.h, svb.w0(svb.G6, this.D), textmath.depth), length2, length3, 33);
                            String str3 = textmath.source;
                            if (str3 != null && !str3.isEmpty()) {
                                spannableStringBuilder.setSpan(new ytb(textmath.source), length2, length3, 33);
                            }
                        }
                    } else {
                        float f = 1.2f;
                        if (richText instanceof TL_iv.textCustomEmoji) {
                            TL_iv.textCustomEmoji textcustomemoji = (TL_iv.textCustomEmoji) richText;
                            if (TextUtils.isEmpty(textcustomemoji.alt)) {
                                charSequence = "😀";
                            } else {
                                charSequence = textcustomemoji.alt;
                            }
                            int length4 = spannableStringBuilder.length();
                            spannableStringBuilder.append(charSequence);
                            int length5 = spannableStringBuilder.length();
                            boolean a2 = v1e.a(i, 13);
                            int i13 = i & 15;
                            if (i13 >= 1 && i13 <= 6) {
                                TextPaint textPaint = new TextPaint(this.w);
                                new ds9(this, i, true).a(textPaint);
                                size = new um(textcustomemoji.document_id, 0.85f, textPaint.getFontMetricsInt());
                            } else {
                                long j3 = textcustomemoji.document_id;
                                if (a2) {
                                    f = 1.0f;
                                }
                                um umVar = new um(j3, f, (Paint.FontMetricsInt) null);
                                int i14 = this.M + 4;
                                if (a2) {
                                    i12 = -2;
                                }
                                size = umVar.setSize(ul.M(i14 + i12));
                            }
                            spannableStringBuilder.setSpan(size, length4, length5, 33);
                        } else if (richText instanceof TL_iv.textSpoiler) {
                            n(richText.text, spannableStringBuilder, i, new kub(y(256), 0));
                        } else if (richText instanceof TL_iv.textMention) {
                            TLRPC.TL_messageEntityMention tL_messageEntityMention = new TLRPC.TL_messageEntityMention();
                            ?? obj = new Object();
                            obj.d = tL_messageEntityMention;
                            n(richText.text, spannableStringBuilder, i, new cgc(w(richText), (jub) obj));
                        } else if (richText instanceof TL_iv.textHashtag) {
                            TLRPC.TL_messageEntityHashtag tL_messageEntityHashtag = new TLRPC.TL_messageEntityHashtag();
                            ?? obj2 = new Object();
                            obj2.d = tL_messageEntityHashtag;
                            n(richText.text, spannableStringBuilder, i, new cgc(w(richText), (jub) obj2));
                        } else if (richText instanceof TL_iv.textBotCommand) {
                            n(richText.text, spannableStringBuilder, i, new zfc(w(richText), D() ? 1 : 0, null));
                        } else if (richText instanceof TL_iv.textCashtag) {
                            TLRPC.TL_messageEntityCashtag tL_messageEntityCashtag = new TLRPC.TL_messageEntityCashtag();
                            ?? obj3 = new Object();
                            obj3.d = tL_messageEntityCashtag;
                            n(richText.text, spannableStringBuilder, i, new cgc(w(richText), (jub) obj3));
                        } else if (richText instanceof TL_iv.textAutoUrl) {
                            n(richText.text, spannableStringBuilder, i, new egc(w(richText), y(1024)));
                        } else if (richText instanceof TL_iv.textAutoEmail) {
                            n(richText.text, spannableStringBuilder, i, new egc("mailto:".concat(w(richText)), y(1024)));
                        } else if (richText instanceof TL_iv.textAutoPhone) {
                            String w = w(richText);
                            String i15 = ud8.i(w, false);
                            if (w.startsWith("+")) {
                                i15 = f10.i("+", i15);
                            }
                            n(richText.text, spannableStringBuilder, i, new egc(f10.i("tel:", i15), y(1024)));
                        } else if (richText instanceof TL_iv.textTonAddress) {
                            n(richText.text, spannableStringBuilder, i, new cgc("tonaddress:".concat(w(richText)), (jub) null));
                        } else if (richText instanceof TL_iv.textBankCard) {
                            n(richText.text, spannableStringBuilder, i, new cgc("card:".concat(w(richText)), (jub) null));
                        } else if (richText instanceof TL_iv.textMentionName) {
                            n(richText.text, spannableStringBuilder, i, new fgc(String.valueOf(((TL_iv.textMentionName) richText).user_id), D() ? 1 : 0, null));
                        } else if (richText instanceof TL_iv.textDate) {
                            TL_iv.textDate textdate = (TL_iv.textDate) richText;
                            TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = new TLRPC.TL_messageEntityFormattedDate();
                            tL_messageEntityFormattedDate.relative = textdate.relative;
                            tL_messageEntityFormattedDate.short_time = textdate.short_time;
                            tL_messageEntityFormattedDate.long_time = textdate.long_time;
                            tL_messageEntityFormattedDate.short_date = textdate.short_date;
                            tL_messageEntityFormattedDate.long_date = textdate.long_date;
                            tL_messageEntityFormattedDate.day_of_week = textdate.day_of_week;
                            tL_messageEntityFormattedDate.date = textdate.date;
                            int i16 = i | 512;
                            TL_iv.RichText richText5 = richText.text;
                            ds9 ds9Var = new ds9(this, i16, false);
                            rr4 rr4Var = new rr4(w(richText), null, tL_messageEntityFormattedDate);
                            int length6 = spannableStringBuilder.length();
                            m(richText5, spannableStringBuilder, i16);
                            if (spannableStringBuilder.length() > length6) {
                                T(ds9Var, spannableStringBuilder, length6, spannableStringBuilder.length());
                                T(rr4Var, spannableStringBuilder, length6, spannableStringBuilder.length());
                            }
                        } else if (richText instanceof TL_iv.textButton) {
                            int length7 = spannableStringBuilder.length();
                            spannableStringBuilder.append("*");
                            fr9 fr9Var = new fr9(this, this.B, (TL_iv.textButton) richText, null);
                            fr9Var.d = 1.2f;
                            spannableStringBuilder.setSpan(fr9Var, length7, spannableStringBuilder.length(), 33);
                        }
                    }
                }
            }
        }
        IdentityHashMap identityHashMap = this.Y;
        if (identityHashMap != null && richText != null) {
            identityHashMap.put(richText, new int[]{length, spannableStringBuilder.length()});
        }
    }

    public final void n(TL_iv.RichText richText, SpannableStringBuilder spannableStringBuilder, int i, CharacterStyle characterStyle) {
        int length = spannableStringBuilder.length();
        m(richText, spannableStringBuilder, i);
        if (spannableStringBuilder.length() > length) {
            T(characterStyle, spannableStringBuilder, length, spannableStringBuilder.length());
        }
    }

    public final SpannableStringBuilder o(TL_iv.RichText richText, int i, IdentityHashMap identityHashMap) {
        IdentityHashMap identityHashMap2 = this.Y;
        this.Y = identityHashMap;
        try {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            m(richText, spannableStringBuilder, i);
            return spannableStringBuilder;
        } finally {
            this.Y = identityHashMap2;
        }
    }

    public final ArrayList p() {
        ArrayList arrayList = this.g;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (int i = 0; i < arrayList.size(); i++) {
            ((cr9) arrayList.get(i)).q(arrayList2);
        }
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            ((ln7) arrayList2.get(i2)).getClass();
        }
        return arrayList2;
    }

    public final int r(int i, xd2 xd2Var) {
        int J;
        ArrayList arrayList = this.g;
        if (i >= 0 && i < arrayList.size() && xd2Var != null && (this.s || this.u)) {
            float max = Math.max(0.0f, Math.min(1.0f, xd2Var.L1));
            cr9 cr9Var = (cr9) arrayList.get(i);
            return Math.round(ul.T1(cr9Var.R, cr9Var.P, max));
        }
        int i2 = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            cr9 cr9Var2 = (cr9) arrayList.get(i3);
            boolean T = cr9Var2.T();
            if (i3 == i) {
                return i2;
            }
            if (T) {
                if (xd2Var != null && (this.s || this.u)) {
                    J = ul.W1(Math.max(0.0f, Math.min(1.0f, xd2Var.L1)), cr9Var2.S, cr9Var2.Q);
                } else {
                    J = cr9Var2.J();
                }
                i2 = J + i2;
            }
        }
        return this.A;
    }

    public final TLRPC.Document s(long j) {
        TL_iv.RichMessage richMessage = this.c;
        if (richMessage == null) {
            return null;
        }
        ArrayList<TLRPC.Document> arrayList = richMessage.documents;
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
        if (this.d && this.A > ul.M(900.0f)) {
            return ul.M(950.0f);
        }
        int i2 = this.A;
        if (this.d) {
            i = ul.M(50.0f);
        } else {
            i = 0;
        }
        return i2 + i;
    }

    public final TLRPC.Photo u(long j) {
        TL_iv.RichMessage richMessage = this.c;
        if (richMessage == null) {
            return null;
        }
        ArrayList<TLRPC.Photo> arrayList = richMessage.photos;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gs9.v(int, int):java.lang.String");
    }

    public gs9(k97 k97Var, int i, gs9 gs9Var) {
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
        this.y = new ai9(null);
        this.z = new uo3((byte) 8);
        this.K = new RectF();
        this.b = k97Var;
        this.B = i;
        this.a = k97Var.K1;
        I(gs9Var);
    }
}
