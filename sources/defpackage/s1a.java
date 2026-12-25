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
public final class s1a {
    public int A;
    public final int B;
    public int C;
    public z6c D;
    public dg2 E;
    public wf2 F;
    public t71 G;
    public Paint H;
    public t3c I;
    public ao6 J;
    public final RectF K;
    public boolean L;
    public int M;
    public float N;
    public boolean O;
    public s1a P;
    public View Q;
    public y7b R;
    public int S;
    public int T;
    public io U;
    public float V;
    public o0a W;
    public int X;
    public IdentityHashMap Y;
    public final int a;
    public final qh7 b;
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
    public bw7 r;
    public boolean s;
    public float t;
    public boolean u;
    public boolean v;
    public final TextPaint w;
    public final TextPaint x;
    public final sr9 y;
    public final z63 z;

    public s1a(int i, int i2, z6c z6cVar) {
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
        this.y = new sr9(null);
        this.z = new z63((byte) 13);
        this.K = new RectF();
        this.b = null;
        this.a = i;
        this.B = i2;
        this.D = z6cVar;
        int i3 = xwa.S0;
        this.M = i3;
        this.N = cn.p;
        textPaint.setTextSize(cn.M(i3));
        textPaint2.setTextSize(cn.M(this.M));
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
            return pl4.q(str, ".");
        } else if (TLObject.hasFlag(pageListOrderedItem.flags, 8)) {
            return bxb.j(new StringBuilder(), pageListOrderedItem.value, ".");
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
            arrayList.add((l0a) arrayList2.get(arrayList.size()));
        }
    }

    public static SpannableStringBuilder Z(CharSequence charSequence) {
        p1a[] p1aVarArr;
        int i;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        for (p1a p1aVar : (p1a[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), p1a.class)) {
            int spanStart = spannableStringBuilder.getSpanStart(p1aVar);
            int spanEnd = spannableStringBuilder.getSpanEnd(p1aVar);
            if (spanEnd > spanStart) {
                int i2 = p1aVar.b;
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
                    spannableStringBuilder.setSpan(new w5c(obj, 0), spanStart, spanEnd, 33);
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
            hz9.g(sb2, Z);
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
            if (((Boolean) pl4.n(1, arrayList)).booleanValue()) {
                str = "</ol>";
            } else {
                str = "</ul>";
            }
            sb.append(str);
        }
    }

    public static defpackage.ih7[] e(float[] r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s1a.e(float[]):ih7[]");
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
            if (!x2a.j(textdiff.text)) {
                x(textdiff.text, sb);
            } else if (!x2a.j(textdiff.old_text)) {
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

    public static v5c y(int i) {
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
        dg2 dg2Var = this.E;
        if (dg2Var != null && dg2Var.tb > 0) {
            return true;
        }
        return false;
    }

    public final boolean B() {
        yn ynVar;
        if (E()) {
            int i = 0;
            while (true) {
                ArrayList arrayList = this.n;
                if (i >= arrayList.size()) {
                    break;
                }
                p5c p5cVar = (p5c) arrayList.get(i);
                if ((p5cVar instanceof r1a) && (ynVar = ((r1a) p5cVar).I) != null && !ynVar.a.isEmpty()) {
                    return true;
                }
                i++;
            }
        }
        return false;
    }

    public final boolean C() {
        qh7 qh7Var = this.b;
        if (qh7Var != null) {
            qh7Var.getClass();
            if (xwa.B0 && !qh7Var.a4()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean D() {
        qh7 qh7Var = this.b;
        if (qh7Var != null && qh7Var.a4()) {
            return true;
        }
        return false;
    }

    public final boolean E() {
        bw7 bw7Var = this.r;
        if (bw7Var != null && bw7Var.h) {
            return false;
        }
        return true;
    }

    public final boolean F() {
        dg2 dg2Var = this.E;
        if (dg2Var != null && dg2Var.V2()) {
            return true;
        }
        return false;
    }

    public final boolean G() {
        p5c[] M;
        o0a o0aVar = this.W;
        if (o0aVar != null && (M = o0aVar.M()) != null) {
            for (p5c p5cVar : M) {
                if (p5cVar instanceof r1a) {
                    r1a r1aVar = (r1a) p5cVar;
                    if (r1aVar.Q != null || r1aVar.U != null) {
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

    public final void I(s1a s1aVar) {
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
                o0a o0aVar = (o0a) arrayList.get(i5);
                View view2 = o0aVar.b0;
                if (view2 != null && view2 == view) {
                    o0aVar.W();
                    CheckBoxBase checkBoxBase = o0aVar.r;
                    if (checkBoxBase != null) {
                        checkBoxBase.l = false;
                    }
                    o0aVar.b0 = null;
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
        this.M = xwa.S0;
        this.N = cn.p;
        this.w.setTextSize(cn.M(xwa.S0));
        this.x.setTextSize(cn.M(xwa.S0));
        this.d = false;
        this.c = null;
        qh7 qh7Var = this.b;
        if (qh7Var != null && qh7Var.k != null && qh7Var.H0() != null) {
            TL_iv.RichMessage H0 = qh7Var.H0();
            this.c = H0;
            this.d = H0.part;
            this.P = s1aVar;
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
                o0a j = j(pageBlock2, 0, new Rect(), 0, N(i8, arrayList2));
                for (int i9 = size; i9 < arrayList.size(); i9++) {
                    ((o0a) arrayList.get(i9)).P = str6;
                    o0a o0aVar2 = (o0a) arrayList.get(i9);
                    if (pageblockgroup4 != null && pageblockgroup4.no_animate) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    o0aVar2.Q = z4;
                }
                if ((j instanceof i1a) && (((z3 = pageBlock2 instanceof TL_iv.pageBlockParagraph)) || o.H(pageBlock2))) {
                    i1a i1aVar = (i1a) j;
                    if (i8 == 0 && z3) {
                        i2 = 0;
                    } else {
                        i2 = i1aVar.f0;
                    }
                    if (i8 == arrayList2.size() - 1) {
                        i3 = 0;
                    } else {
                        i3 = i1aVar.g0;
                    }
                    i1aVar.k0(i2, i3);
                }
                i8++;
                str3 = str6;
                pageblockgroup3 = pageblockgroup;
                str4 = str2;
                i4 = 0;
            }
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                o0a o0aVar3 = (o0a) arrayList.get(i10);
                if ((o0aVar3 instanceof i1a) && o0aVar3.w > 0) {
                    if (i10 > 0 && ((o0a) arrayList.get(i10 - 1)).w > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    int i11 = i10 + 1;
                    if (i11 < arrayList.size() && ((o0a) arrayList.get(i11)).w > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    i1a i1aVar2 = (i1a) o0aVar3;
                    float f2 = 6.0f;
                    if (z) {
                        f = 3.0f;
                    } else {
                        f = 6.0f;
                    }
                    int M = cn.M(f);
                    if (z2) {
                        f2 = 3.0f;
                    }
                    i1aVar2.k0(M, cn.M(f2));
                }
            }
            this.P = null;
            if (this.r != null) {
                for (int i12 = 0; i12 < arrayList.size(); i12++) {
                    ((o0a) arrayList.get(i12)).O = this.r;
                }
                this.r.k(p());
            }
            if (view != null) {
                for (int i13 = 0; i13 < arrayList.size(); i13++) {
                    ((o0a) arrayList.get(i13)).o(view);
                }
            }
            P();
            W();
        }
    }

    public final boolean K(TL_iv.RichMessage richMessage, int i) {
        if (this.c == richMessage && this.M == xwa.S0 && Math.abs(this.N - cn.p) <= 0.1f && i == this.B) {
            return false;
        }
        return true;
    }

    public final boolean L(android.view.MotionEvent r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s1a.L(android.view.MotionEvent):boolean");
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
                l0a l0aVar = (l0a) obj;
                if (i >= l0aVar.a && i <= l0aVar.b) {
                    arrayList.add(l0aVar);
                }
            }
            Collections.sort(arrayList, new iv7((byte) 22));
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
            this.C = Math.max(this.C, ((o0a) arrayList.get(i)).L());
            i++;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            o0a o0aVar = (o0a) arrayList.get(i2);
            if (o0aVar instanceof h1a) {
                h1a h1aVar = (h1a) o0aVar;
                int i3 = this.C;
                int i4 = h1aVar.k0;
                int i5 = h1aVar.j0;
                Rect rect = h1aVar.b;
                int max = Math.max(i4, Math.min(i5, Math.max(0, (i3 - rect.left) - rect.right)));
                h1aVar.l0 = max;
                e2c e2cVar = h1aVar.d0;
                e2cVar.setRenderWidth(max);
                h1aVar.m0 = e2cVar.getRenderHeight();
            }
        }
        StringBuilder sb = new StringBuilder();
        int i6 = 0;
        for (int i7 = 0; i7 < arrayList.size(); i7++) {
            o0a o0aVar2 = (o0a) arrayList.get(i7);
            boolean T = o0aVar2.T();
            o0aVar2.S = i6;
            o0aVar2.T = 0;
            o0aVar2.W = T;
            Rect rect2 = o0aVar2.b;
            o0aVar2.a0(rect2.left, rect2.top + i6, i7);
            if (T) {
                p5c[] M = o0aVar2.M();
                if (M != null) {
                    for (p5c p5cVar : M) {
                        if (p5cVar != null && p5cVar.a() != null) {
                            if (sb.length() > 0) {
                                sb.append('\n');
                            }
                            arrayList3.add(Integer.valueOf(sb.length()));
                            arrayList4.add(Integer.valueOf(i7));
                            arrayList2.add(p5cVar);
                            CharSequence text = p5cVar.a().getText();
                            if (text != null) {
                                sb.append(text);
                            }
                        }
                    }
                }
                int J = o0aVar2.J();
                o0aVar2.T = J;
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
                    o0a o0aVar = (o0a) arrayList.get(i3);
                    if (o0aVar instanceof u0a) {
                        u0a u0aVar = (u0a) o0aVar;
                        r1a r1aVar = u0aVar.d0;
                        r1aVar.c = (cn.M(53.0f) + (u0aVar.Y - u0aVar.a.S)) - r1aVar.f;
                    }
                    i3++;
                } else {
                    return;
                }
            }
        }
    }

    public final void S(dg2 dg2Var, wf2 wf2Var) {
        this.E = dg2Var;
        this.F = wf2Var;
    }

    public final void T(CharacterStyle characterStyle, SpannableStringBuilder spannableStringBuilder, int i, int i2) {
        if (characterStyle instanceof p1a) {
            int i3 = ((p1a) characterStyle).b;
            p1a[] p1aVarArr = (p1a[]) spannableStringBuilder.getSpans(i, i2, p1a.class);
            if (p1aVarArr != null && p1aVarArr.length > 0) {
                Arrays.sort(p1aVarArr, Comparator$CC.comparingInt(new nq1(spannableStringBuilder, (byte) 2)));
                for (int i4 = 0; i4 < p1aVarArr.length; i4++) {
                    int spanStart = spannableStringBuilder.getSpanStart(p1aVarArr[i4]);
                    int spanEnd = spannableStringBuilder.getSpanEnd(p1aVarArr[i4]);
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
            spannableStringBuilder.setSpan(new p1a(this, i3, z), i, nextSpanTransition, 33);
            i = nextSpanTransition;
        }
    }

    public final void V(bw7 bw7Var) {
        this.r = bw7Var;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.g;
            if (i < arrayList.size()) {
                ((o0a) arrayList.get(i)).O = bw7Var;
                arrayList.get(i);
                ((o0a) arrayList.get(i)).getClass();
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
                ((o0a) arrayList.get(i)).e0();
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
        o0a o0aVar = (o0a) arrayList.get(0);
        if (!(o0aVar instanceof b1a) && !(o0aVar instanceof n1a) && !(o0aVar instanceof t0a) && !(o0aVar instanceof f1a) && !(o0aVar instanceof y2a)) {
            return false;
        }
        return true;
    }

    public final void a0(int i) {
        r1a r1aVar;
        View view;
        boolean z;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.n;
            if (i2 < arrayList.size()) {
                p5c p5cVar = (p5c) arrayList.get(i2);
                if ((p5cVar instanceof r1a) && (view = (r1aVar = (r1a) p5cVar).W) != null) {
                    co.release(view, r1aVar.I);
                    r1aVar.I = null;
                    View view2 = r1aVar.W;
                    if (r1aVar.a.v && !r1aVar.w) {
                        z = true;
                    } else {
                        z = false;
                    }
                    r1aVar.I = co.update(i, view2, z, (yn) null, r1aVar.b);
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
                    ((o0a) arrayList.get(i)).o(view);
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final void c(org.telegram.tgnet.TLRPC.Chat r10, org.telegram.tgnet.TLRPC.User r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s1a.c(org.telegram.tgnet.TLRPC$Chat, org.telegram.tgnet.TLRPC$User):void");
    }

    public final void f(View view) {
        View view2 = this.Q;
        if (view2 == view && view2 != null) {
            y7b y7bVar = this.R;
            if (y7bVar != null) {
                y7bVar.b(view);
                this.R = null;
            }
            this.Q = null;
            int i = 0;
            while (true) {
                ArrayList arrayList = this.g;
                if (i >= arrayList.size()) {
                    break;
                }
                o0a o0aVar = (o0a) arrayList.get(i);
                View view3 = o0aVar.b0;
                if (view3 != null && view3 == view) {
                    o0aVar.W();
                    CheckBoxBase checkBoxBase = o0aVar.r;
                    if (checkBoxBase != null) {
                        checkBoxBase.l = false;
                    }
                    o0aVar.b0 = null;
                }
                i++;
            }
            if (view == this.E) {
                this.E = null;
                this.F = null;
            }
        }
    }

    public final void g(Canvas canvas, int i, int i2, kg2 kg2Var) {
        int i3;
        boolean z;
        float f;
        float f2;
        s1a s1aVar;
        kg2 kg2Var2;
        int i4;
        int i5;
        boolean z2;
        wf2 wf2Var;
        R(i, i2);
        if (D()) {
            i3 = d7c.Sc;
        } else {
            i3 = d7c.Rc;
        }
        this.w.linkColor = d7c.u0(i3, this.D);
        boolean z3 = this.d;
        int min = Math.min(this.A, cn.M(900.0f));
        if (z3) {
            canvas.saveLayerAlpha(-i, 0.0f, this.C + i2, min, 255, 31);
        }
        dg2 dg2Var = this.E;
        boolean z4 = false;
        if (dg2Var != null && dg2Var.cd > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            float f3 = dg2Var.ad - dg2Var.x0;
            f2 = dg2Var.cd + f3;
            f = f3;
            kg2Var2 = kg2Var;
            s1aVar = this;
        } else {
            f = 0.0f;
            f2 = 0.0f;
            s1aVar = this;
            kg2Var2 = kg2Var;
        }
        s1aVar.h(canvas, kg2Var2, z, f, f2);
        if (z3) {
            RectF rectF = cn.P;
            rectF.set(-i, min - cn.M(32.0f), this.C + i2, min);
            this.z.l(canvas, rectF, 3, 1.0f);
            canvas.restore();
            if (D()) {
                i4 = d7c.Ib;
            } else {
                i4 = d7c.vd;
            }
            int u0 = d7c.u0(i4, this.D);
            if (this.I == null) {
                this.I = new t3c(uo6.M0(2131744895, null), 16.0f, cn.o());
            }
            t71 t71Var = this.G;
            if (t71Var == null) {
                this.G = new t71(this.Q, 1.5f, 2.0f);
            } else {
                View view = t71Var.a;
                View view2 = this.Q;
                if (view != view2) {
                    t71Var.a = view2;
                }
            }
            Paint paint = this.H;
            if (paint == null) {
                paint = new Paint(1);
                this.H = paint;
            }
            paint.setColor(d7c.q1(0.1f, u0));
            float f4 = this.I.c;
            int i6 = this.C;
            float f5 = (((i6 + i5) + this.T) / 2.0f) - this.S;
            float M = cn.M(4.0f) + min;
            float M2 = (((this.C + this.S) + this.T) - cn.M(24.0f)) / 2.0f;
            RectF rectF2 = this.K;
            rectF2.set(f5 - M2, M, f5 + M2, cn.M(42.0f) + M);
            dg2 dg2Var2 = this.E;
            if (dg2Var2 != null && (wf2Var = this.F) != null && wf2Var.f1(dg2Var2, 7)) {
                z2 = true;
            } else {
                z2 = false;
            }
            ao6 ao6Var = this.J;
            if (ao6Var != null && !z2 && !ao6Var.c() && !this.J.d()) {
                this.J.a();
            }
            ao6 ao6Var2 = this.J;
            if (ao6Var2 == null) {
                if (z2) {
                    ao6 ao6Var3 = new ao6();
                    this.J = ao6Var3;
                    ao6Var3.x.setStrokeWidth(cn.M(1.25f));
                    this.J.D = true;
                }
            } else if (z2 && (ao6Var2.c() || this.J.d())) {
                ao6 ao6Var4 = this.J;
                ao6Var4.b = -1L;
                ao6Var4.c = -1L;
            }
            ao6 ao6Var5 = this.J;
            if (ao6Var5 != null) {
                ao6Var5.h(d7c.q1(0.1f, u0), d7c.q1(0.3f, u0), d7c.q1(0.3f, u0), d7c.q1(1.2f, u0));
            }
            float a = this.G.a(0.075f);
            if (a != 1.0f) {
                z4 = true;
            }
            if (z4) {
                canvas.save();
                canvas.scale(a, a, rectF2.centerX(), rectF2.centerY());
            }
            canvas.drawRoundRect(rectF2, cn.M(8.0f), cn.M(8.0f), this.H);
            ao6 ao6Var6 = this.J;
            if (ao6Var6 != null && !ao6Var6.c()) {
                this.J.f(rectF2);
                this.J.k(8.0f);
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

    public final void h(Canvas canvas, kg2 kg2Var, boolean z, float f, float f2) {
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
        u0a u0aVar;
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
                l0a l0aVar = (l0a) arrayList.get(i6);
                int r = r(l0aVar.a, kg2Var);
                int i8 = l0aVar.b;
                ArrayList arrayList2 = this.g;
                float f19 = 4.0f;
                if (i8 >= 0 && i8 < arrayList2.size() && kg2Var != null && (this.s || this.u)) {
                    float max = Math.max(f17, Math.min(1.0f, kg2Var.N1));
                    o0a o0aVar = (o0a) arrayList2.get(i8);
                    int d = y50.d(4.0f, o0aVar.b.bottom, i5);
                    float f20 = o0aVar.U + o0aVar.V;
                    if (o0aVar.X) {
                        i4 = d;
                    } else {
                        i4 = i5;
                    }
                    float f21 = f20 - i4;
                    float f22 = o0aVar.S + o0aVar.T;
                    if (!o0aVar.W) {
                        d = i5;
                    }
                    i3 = Math.round(cn.V1(f21, f22 - d, max));
                } else {
                    int i9 = i5;
                    int i10 = i9;
                    while (true) {
                        if (i9 < arrayList2.size()) {
                            o0a o0aVar2 = (o0a) arrayList2.get(i9);
                            boolean T = o0aVar2.T();
                            Rect rect = o0aVar2.b;
                            if (T) {
                                float f23 = f19;
                                if (kg2Var != null && (this.s || this.u)) {
                                    J2 = cn.Y1(Math.max(f17, Math.min(1.0f, kg2Var.N1)), o0aVar2.V, o0aVar2.T);
                                } else {
                                    J2 = o0aVar2.J();
                                }
                                int i11 = J2 + i10;
                                if (i9 == i8 && rect.bottom > cn.M(f23)) {
                                    f16 = f23;
                                    i11 = hd9.f(f16, rect.bottom, i11);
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
                int i12 = l0aVar.b;
                ArrayList arrayList3 = this.g;
                float f24 = 1.0f;
                for (int i13 = l0aVar.a; i13 < Math.min(i12 + 1, arrayList3.size()); i13++) {
                    o0a o0aVar3 = (o0a) arrayList3.get(i13);
                    if (o0aVar3.T()) {
                        f24 *= o0aVar3.A();
                    }
                }
                int M = cn.M(3.0f) * l0aVar.d;
                int i14 = l0aVar.e + M;
                int i15 = M + l0aVar.f;
                if (i3 - r > i14 + i15) {
                    r += i14;
                    i3 -= i15;
                }
                RectF rectF = cn.P;
                rectF.set(l0aVar.c, r, this.C - cn.M(l0aVar.d * 12), i3);
                canvas3.save();
                canvas3.scale(f24, f24, rectF.centerX(), rectF.centerY());
                float floor = (float) Math.floor(xwa.U0 / 3.0f);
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
            o0a o0aVar4 = (o0a) this.g.get(i16);
            if ((o0aVar4 instanceof d1a) && (o0aVar4.W || o0aVar4.X)) {
                d1a d1aVar = (d1a) o0aVar4;
                int r2 = d1aVar.c0.r();
                r1a r1aVar = d1aVar.d0;
                if (r1aVar != null) {
                    i2 = r1aVar.r();
                } else {
                    i2 = 0;
                }
                int max2 = Math.max(r2, i2);
                if (max2 > 0) {
                    if (kg2Var != null && (this.s || this.u)) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (z5) {
                        f11 = Math.max(0.0f, Math.min(f18, kg2Var.N1));
                    } else {
                        f11 = f18;
                    }
                    if (z5) {
                        if (d1aVar.X) {
                            f14 = f18;
                        } else {
                            f14 = 0.0f;
                        }
                        if (d1aVar.W) {
                            f15 = f18;
                        } else {
                            f15 = 0.0f;
                        }
                        f12 = cn.V1(f14, f15, f11);
                    } else if (d1aVar.W) {
                        f12 = f18;
                    } else {
                        f12 = 0.0f;
                    }
                    if (f12 > 0.0f) {
                        float f25 = ((this.C + this.T) - this.S) / 2.0f;
                        float f26 = max2 / 2.0f;
                        float M2 = (f25 - f26) - cn.M(30.0f);
                        float M3 = f25 + f26 + cn.M(30.0f);
                        if (z5) {
                            f13 = cn.V1(d1aVar.U, d1aVar.S, f11);
                            J = cn.Y1(f11, d1aVar.V, d1aVar.T);
                        } else {
                            f13 = d1aVar.S;
                            J = d1aVar.J();
                        }
                        float M4 = cn.M(8.0f) + f13;
                        float M5 = (f13 + J) - cn.M(8.0f);
                        if (M5 > M4) {
                            RectF rectF2 = cn.P;
                            rectF2.set(M2, M4, M3, M5);
                            float floor2 = (float) Math.floor(xwa.U0 / 2.0f);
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
                            this.i.setBounds(cn.M(8.0f) + i17, cn.M(7.0f) + i18, hd9.v(8.0f, i17, intrinsicWidth), hd9.v(7.0f, i18, intrinsicHeight));
                            canvas3.scale(-1.0f, -1.0f, this.i.getBounds().centerX(), this.i.getBounds().centerY());
                            this.i.draw(canvas3);
                            canvas3.restore();
                            canvas3.save();
                            canvas3.clipRect(M2, M4, M3, M5);
                            int i19 = (int) M3;
                            int i20 = (int) M5;
                            this.i.setBounds(jz6.z(8.0f, i19, intrinsicWidth), jz6.z(7.0f, i20, intrinsicHeight), i19 - cn.M(8.0f), i20 - cn.M(7.0f));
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
        qh7 qh7Var = this.b;
        if (!this.O && (qh7Var == null || !cq7.w1(this.a).o4.A(qh7Var))) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!z2 && this.U == null) {
            this.V = 0.0f;
        } else {
            io ioVar = this.U;
            if (ioVar == null) {
                io ioVar2 = new io(0L, 350L, k93.h);
                this.U = ioVar2;
                ioVar = ioVar2;
            }
            if (z2) {
                f3 = 1.0f;
            } else {
                f3 = 0.0f;
            }
            float f27 = ioVar.f(false, f3);
            this.V = f27;
            if (f27 > 0.0f && (view = this.Q) != null) {
                view.invalidate();
            }
        }
        if (kg2Var != null && (this.s || this.u)) {
            f4 = 1.0f;
            f5 = Math.max(0.0f, Math.min(1.0f, kg2Var.N1));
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
                o0a o0aVar5 = (o0a) arrayList4.get(i22);
                if (o0aVar5 instanceof u0a) {
                    u0a u0aVar2 = (u0a) o0aVar5;
                    u0aVar2.j0 = cn.V1(u0aVar2.U, u0aVar2.S, f5) + u0aVar2.J();
                    int i23 = i22 + 1;
                    while (true) {
                        if (i23 < arrayList4.size()) {
                            o0a o0aVar6 = (o0a) arrayList4.get(i23);
                            do {
                                o0aVar6 = o0aVar6.R;
                                if (o0aVar6 == null) {
                                    f10 = cn.V1(((o0a) arrayList4.get(i23)).U, ((o0a) arrayList4.get(i23)).S, f5);
                                    break;
                                }
                            } while (o0aVar6 != u0aVar2);
                            i23++;
                        } else {
                            f10 = Float.MAX_VALUE;
                            break;
                        }
                    }
                    u0aVar2.k0 = f10;
                }
            }
        }
        ArrayList arrayList5 = this.g;
        for (int i24 = 0; i24 < arrayList5.size(); i24++) {
            o0a o0aVar7 = (o0a) arrayList5.get(i24);
            if (o0aVar7 instanceof j1a) {
                j1a j1aVar = (j1a) o0aVar7;
                if (j1aVar.n0) {
                    f8 = 1.0f;
                } else {
                    f8 = 0.0f;
                }
                if (j1aVar.m0) {
                    f9 = 1.0f;
                } else {
                    f9 = 0.0f;
                }
                j1aVar.o0 = cn.V1(f8, f9, f5);
                j1aVar.p0 = cn.Y1(f5, j1aVar.V, j1aVar.T);
            }
        }
        int i25 = 0;
        while (i25 < this.g.size()) {
            o0a o0aVar8 = (o0a) this.g.get(i25);
            if (o0aVar8.W || o0aVar8.X) {
                float V12 = cn.V1(o0aVar8.U, o0aVar8.S, f5);
                boolean z7 = o0aVar8 instanceof v0a;
                if (z7) {
                    V1 = 1.0f;
                } else {
                    if (o0aVar8.X) {
                        f6 = 1.0f;
                    } else {
                        f6 = 0.0f;
                    }
                    if (o0aVar8.W) {
                        f7 = 1.0f;
                    } else {
                        f7 = 0.0f;
                    }
                    V1 = cn.V1(f6, f7, f5);
                }
                if (V1 > 0.0f) {
                    int J3 = o0aVar8.J();
                    if (!z3 || (J3 + V12 > f && V12 < f2)) {
                        canvas3.save();
                        if (z4 && (u0aVar = o0aVar8.R) != null && !z7) {
                            float f28 = -3.4028235E38f;
                            float f29 = Float.MAX_VALUE;
                            for (u0aVar = o0aVar8.R; u0aVar != null; u0aVar = u0aVar.R) {
                                f28 = Math.max(f28, u0aVar.j0);
                                f29 = Math.min(f29, u0aVar.k0);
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
                            o0aVar8.u(canvas2);
                            canvas2.restoreToCount(saveLayerAlpha);
                        } else {
                            canvas2 = canvas3;
                            o0aVar8.u(canvas2);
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
                    o0a o0aVar = (o0a) arrayList.get(i);
                    if (o0aVar.W) {
                        canvas.save();
                        canvas.translate(0.0f, o0aVar.S);
                        o0aVar.t(canvas, colorFilter);
                        canvas.restore();
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final o0a j(TL_iv.PageBlock pageBlock, int i, Rect rect, int i2, boolean z) {
        int M;
        int i3;
        int i4;
        dnd dndVar;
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
        k1a k1aVar;
        int i8;
        int i9;
        TextPaint textPaint;
        int i10;
        int i11;
        int i12;
        s1a s1aVar;
        TL_iv.TL_pageListItemBlocks tL_pageListItemBlocks;
        int M2;
        o0a o0aVar;
        boolean z5;
        TL_iv.PageBlock pageBlock2;
        s1a s1aVar2;
        boolean N;
        s1a s1aVar3 = this;
        Rect rect2 = rect;
        int i13 = rect2.left + rect2.right;
        int i14 = s1aVar3.B;
        if (i13 < i14) {
            boolean z6 = false;
            int i15 = 0;
            if (pageBlock instanceof TL_iv.pageBlockGroup) {
                ArrayList<TL_iv.PageBlock> unwrap = TL_iv.pageBlockGroup.unwrap(((TL_iv.pageBlockGroup) pageBlock).blocks);
                if (unwrap != null) {
                    o0a o0aVar2 = null;
                    while (i15 < unwrap.size()) {
                        TL_iv.PageBlock pageBlock3 = unwrap.get(i15);
                        if (i15 == 0) {
                            s1a s1aVar4 = s1aVar3;
                            pageBlock2 = pageBlock3;
                            s1aVar2 = s1aVar4;
                            N = z;
                        } else {
                            s1a s1aVar5 = s1aVar3;
                            pageBlock2 = pageBlock3;
                            s1aVar2 = s1aVar5;
                            N = N(i15, unwrap);
                        }
                        o0a j = s1aVar2.j(pageBlock2, i, rect2, i2, N);
                        s1a s1aVar6 = s1aVar2;
                        if (j != null) {
                            o0aVar2 = j;
                        }
                        i15++;
                        s1aVar3 = s1aVar6;
                        rect2 = rect;
                    }
                    return o0aVar2;
                }
            } else {
                int i16 = i2;
                boolean z7 = pageBlock instanceof TL_iv.pageBlockThinking;
                ArrayList arrayList = s1aVar3.g;
                if (z7) {
                    l1a l1aVar = new l1a(s1aVar3, new Rect(), i14, s1aVar3.l(pageBlock.text, 0));
                    arrayList.add(l1aVar);
                    return l1aVar;
                } else if (!o.H(pageBlock) && !(pageBlock instanceof TL_iv.pageBlockFooter) && !(pageBlock instanceof TL_iv.pageBlockParagraph)) {
                    if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
                        TL_iv.pageBlockPreformatted pageblockpreformatted = (TL_iv.pageBlockPreformatted) pageBlock;
                        s1a s1aVar7 = s1aVar3.P;
                        if (s1aVar7 != null) {
                            ArrayList arrayList2 = s1aVar7.g;
                            int size = arrayList2.size();
                            int i17 = 0;
                            while (i17 < size) {
                                Object obj = arrayList2.get(i17);
                                i17++;
                                o0a o0aVar3 = (o0a) obj;
                                if (c1a.class.isInstance(o0aVar3) && (o0aVar3 instanceof c1a)) {
                                    String str = ((c1a) o0aVar3).t0;
                                    String w = w(pageBlock.text);
                                    if (str != null && str.length() <= w.length() && w.length() > 0) {
                                        z5 = w.startsWith(str);
                                    } else {
                                        z5 = false;
                                    }
                                    if (z5) {
                                        o0aVar = (o0a) c1a.class.cast(o0aVar3);
                                        break;
                                    }
                                }
                            }
                        }
                        o0aVar = null;
                        c1a c1aVar = new c1a(s1aVar3, rect, s1aVar3.B, pageblockpreformatted, (c1a) o0aVar);
                        c1aVar.J = 2131754008;
                        arrayList.add(c1aVar);
                        return c1aVar;
                    }
                    s1a s1aVar8 = s1aVar3;
                    boolean z8 = pageBlock instanceof TL_iv.pageBlockList;
                    TextPaint textPaint2 = s1aVar8.x;
                    if (z8) {
                        TL_iv.pageBlockList pageblocklist = (TL_iv.pageBlockList) pageBlock;
                        int i18 = i + 1;
                        textPaint2.setTextSize(cn.M(xwa.S0));
                        int M3 = cn.M(16.0f);
                        for (int i19 = 0; i19 < pageblocklist.items.size(); i19++) {
                            if (pageblocklist.items.get(i19).checkbox) {
                                M2 = cn.M(26.0f);
                            } else {
                                M2 = cn.M(16.0f);
                            }
                            M3 = Math.max(M3, M2);
                        }
                        Rect rect3 = new Rect(rect);
                        if (s1aVar8.H()) {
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
                                i1a i1aVar = new i1a(s1aVar8, new Rect(rect3), i14, s1aVar8.l(tL_pageListItemText.text, i16));
                                i1aVar.n = M3;
                                if (tL_pageListItemText.checkbox) {
                                    i1aVar.c0(tL_pageListItemText, tL_pageListItemText.checked);
                                } else {
                                    i1aVar.d0("•◦▪".charAt(i % 3) + "");
                                }
                                boolean z9 = tL_pageListItemText.checkbox;
                                boolean z10 = tL_pageListItemText.checked;
                                i1aVar.w = i18;
                                i1aVar.x = z6;
                                i1aVar.y = z9;
                                i1aVar.H = z10;
                                arrayList.add(i1aVar);
                            } else if (pageListItem instanceof TL_iv.TL_pageListItemBlocks) {
                                TL_iv.TL_pageListItemBlocks tL_pageListItemBlocks2 = (TL_iv.TL_pageListItemBlocks) pageListItem;
                                if (!tL_pageListItemBlocks2.blocks.isEmpty()) {
                                    boolean z11 = z6;
                                    boolean z12 = z11 ? 1 : 0;
                                    int i21 = z11;
                                    while (i21 < tL_pageListItemBlocks2.blocks.size()) {
                                        String str3 = str2;
                                        int i22 = i21;
                                        o0a j2 = j(tL_pageListItemBlocks2.blocks.get(i21), i18, new Rect(rect3), i16, N(i21, tL_pageListItemBlocks2.blocks));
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
                                            j2.H = z14;
                                            z12 = true;
                                        } else {
                                            tL_pageListItemBlocks = tL_pageListItemBlocks2;
                                        }
                                        i18 = i23;
                                        i21 = i22 + 1;
                                        s1aVar8 = this;
                                        tL_pageListItemBlocks2 = tL_pageListItemBlocks;
                                        str2 = str3;
                                        z12 = z12;
                                    }
                                    i12 = i18;
                                    s1aVar = s1aVar8;
                                    int size2 = arrayList.size();
                                    for (int size3 = arrayList.size(); size3 < size2; size3++) {
                                        o0a o0aVar4 = (o0a) arrayList.get(size3);
                                        if (o0aVar4.w == 0) {
                                            o0aVar4.w = i12;
                                            o0aVar4.x = false;
                                        }
                                    }
                                    i20++;
                                    s1aVar8 = s1aVar;
                                    z6 = false;
                                    i18 = i12;
                                }
                            }
                            i12 = i18;
                            s1aVar = s1aVar8;
                            i20++;
                            s1aVar8 = s1aVar;
                            z6 = false;
                            i18 = i12;
                        }
                    } else {
                        s1a s1aVar9 = s1aVar8;
                        boolean z15 = true;
                        if (pageBlock instanceof TL_iv.pageBlockOrderedList) {
                            TL_iv.pageBlockOrderedList pageblockorderedlist = (TL_iv.pageBlockOrderedList) pageBlock;
                            int i24 = i + 1;
                            textPaint2.setTextSize(cn.M(xwa.S0));
                            new TextPaint(textPaint2).setTypeface(cn.o());
                            int M4 = cn.M(16.0f);
                            for (int i25 = 0; i25 < pageblockorderedlist.items.size(); i25++) {
                                TL_iv.PageListOrderedItem pageListOrderedItem = pageblockorderedlist.items.get(i25);
                                String M5 = M(pageblockorderedlist, pageListOrderedItem, i25);
                                if (pageListOrderedItem.checkbox) {
                                    i11 = cn.M(26.0f);
                                } else {
                                    i11 = 0;
                                }
                                M4 = Math.max(M4, cn.M(8.0f) + ((int) Math.ceil(textPaint.measureText(M5))) + i11);
                            }
                            Rect rect4 = new Rect(rect);
                            if (s1aVar9.H()) {
                                rect4.right += M4;
                            } else {
                                rect4.left += M4;
                            }
                            int i26 = 0;
                            while (i26 < pageblockorderedlist.items.size()) {
                                TL_iv.PageListOrderedItem pageListOrderedItem2 = pageblockorderedlist.items.get(i26);
                                if (pageListOrderedItem2 instanceof TL_iv.TL_pageListOrderedItemText) {
                                    TL_iv.TL_pageListOrderedItemText tL_pageListOrderedItemText = (TL_iv.TL_pageListOrderedItemText) pageListOrderedItem2;
                                    i1a i1aVar2 = new i1a(s1aVar9, new Rect(rect4), i14, s1aVar9.l(tL_pageListOrderedItemText.text, i16));
                                    i1aVar2.n = M4;
                                    i1aVar2.d0(M(pageblockorderedlist, tL_pageListOrderedItemText, i26));
                                    if (tL_pageListOrderedItemText.checkbox) {
                                        i1aVar2.c0(tL_pageListOrderedItemText, tL_pageListOrderedItemText.checked);
                                    }
                                    boolean z16 = tL_pageListOrderedItemText.checkbox;
                                    boolean z17 = tL_pageListOrderedItemText.checked;
                                    i1aVar2.w = i24;
                                    i1aVar2.x = z15;
                                    i1aVar2.y = z16;
                                    i1aVar2.H = z17;
                                    arrayList.add(i1aVar2);
                                } else if (pageListOrderedItem2 instanceof TL_iv.TL_pageListOrderedItemBlocks) {
                                    TL_iv.TL_pageListOrderedItemBlocks tL_pageListOrderedItemBlocks = (TL_iv.TL_pageListOrderedItemBlocks) pageListOrderedItem2;
                                    if (!tL_pageListOrderedItemBlocks.blocks.isEmpty()) {
                                        boolean z18 = false;
                                        int i27 = 0;
                                        while (i27 < tL_pageListOrderedItemBlocks.blocks.size()) {
                                            s1a s1aVar10 = s1aVar9;
                                            int i28 = i24;
                                            o0a j3 = s1aVar10.j(tL_pageListOrderedItemBlocks.blocks.get(i27), i28, new Rect(rect4), i16, N(i27, tL_pageListOrderedItemBlocks.blocks));
                                            s1aVar9 = s1aVar10;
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
                                                j3.H = z20;
                                                z18 = true;
                                            }
                                            i27++;
                                            i16 = i29;
                                        }
                                        i10 = i16;
                                        int size4 = arrayList.size();
                                        for (int size5 = arrayList.size(); size5 < size4; size5++) {
                                            o0a o0aVar5 = (o0a) arrayList.get(size5);
                                            if (o0aVar5.w == 0) {
                                                o0aVar5.w = i24;
                                                o0aVar5.x = true;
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
                        ArrayList arrayList3 = s1aVar9.h;
                        if (z21) {
                            int i31 = rect.left;
                            int size6 = arrayList.size();
                            TL_iv.pageBlockBlockquote pageblockblockquote2 = (TL_iv.pageBlockBlockquote) pageBlock;
                            SpannableStringBuilder l = s1aVar9.l(pageBlock.text, Q(i30, q(pageBlock)));
                            TL_iv.RichText richText = pageblockblockquote2.caption;
                            if (richText != null && !TextUtils.isEmpty(w(richText))) {
                                spannableStringBuilder2 = s1aVar9.l(pageblockblockquote2.caption, Q(i30, 11));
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
                                ?? j1aVar = new j1a(s1aVar9, new Rect(cn.M(12.0f) + rect.left, cn.M(4.0f) + rect.top, cn.M(20.0f) + rect.right, cn.M(4.0f) + rect.bottom), s1aVar9.B, pageblockblockquote2, spannableStringBuilder3);
                                pageblockblockquote = pageblockblockquote2;
                                j1aVar.h0 = i32;
                                j1aVar.k0(cn.M(8.0f), cn.M(8.0f));
                                k1aVar = j1aVar;
                            } else {
                                pageblockblockquote = pageblockblockquote2;
                                k1aVar = new k1a(s1aVar9, new Rect(cn.M(12.0f) + rect.left, cn.M(12.0f) + rect.top, cn.M(12.0f) + rect.right, cn.M(14.0f) + rect.bottom), s1aVar9.B, l, spannableStringBuilder2, Layout.Alignment.ALIGN_NORMAL);
                            }
                            k1aVar.J = 2131753949;
                            arrayList.add(k1aVar);
                            int size7 = arrayList.size() - 1;
                            int M6 = cn.M(8.0f);
                            if (pageblockblockquote.collapsed) {
                                i8 = cn.M(8.0f);
                            } else {
                                i8 = 0;
                            }
                            arrayList3.add(new l0a(size6, size7, i31, i, M6, i8));
                            return k1aVar;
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
                                int M7 = cn.M(12.0f) + rect.left;
                                int i36 = rect.top;
                                if (z3) {
                                    i6 = cn.M(4.0f);
                                } else {
                                    i6 = 0;
                                }
                                int i37 = i36 + i6;
                                int M8 = cn.M(12.0f) + rect.right;
                                ArrayList arrayList5 = arrayList4;
                                int i38 = rect.bottom;
                                if (z4 && !z2) {
                                    i7 = cn.M(4.0f);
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
                                ((o0a) arrayList6.get(size8)).I = 2131753949;
                            }
                            if (z2) {
                                i1a i1aVar3 = new i1a(this, new Rect(cn.M(12.0f) + rect.left, rect.top, cn.M(12.0f) + rect.right, cn.M(f3) + rect.bottom), i14, new SpannableStringBuilder(l(pageblockblockquoteblocks.caption, Q(i39, 11))));
                                i1aVar3.h0 = 0;
                                i1aVar3.k0(cn.M(2.0f), 0);
                                arrayList6.add(i1aVar3);
                            }
                            arrayList3.add(new l0a(size8, arrayList6.size() - 1, i33, i, 0, 0));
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
                            k1a k1aVar2 = new k1a(this, new Rect(cn.M(30.0f) + rect.left, cn.M(16.0f) + rect.top, cn.M(30.0f) + rect.right, cn.M(16.0f) + rect.bottom), this.B, l2, spannableStringBuilder, Layout.Alignment.ALIGN_CENTER);
                            k1aVar2.J = 2131753950;
                            arrayList4.add(k1aVar2);
                            return k1aVar2;
                        } else if (pageBlock instanceof TL_iv.pageBlockButtonRow) {
                            q0a q0aVar = new q0a(this, rect, i14, (TL_iv.pageBlockButtonRow) pageBlock);
                            q0aVar.J = 2131754867;
                            arrayList4.add(q0aVar);
                            return q0aVar;
                        } else if (pageBlock instanceof TL_iv.pageBlockTable) {
                            try {
                                h1a h1aVar = new h1a(this, rect, i14, (TL_iv.pageBlockTable) pageBlock);
                                h1aVar.J = 2131754850;
                                arrayList4.add(h1aVar);
                                return h1aVar;
                            } catch (IllegalArgumentException unused) {
                                return null;
                            }
                        } else if (pageBlock instanceof TL_iv.pageBlockMath) {
                            z0a z0aVar = new z0a(this, rect, i14, (TL_iv.pageBlockMath) pageBlock);
                            arrayList4.add(z0aVar);
                            return z0aVar;
                        } else if (pageBlock instanceof TL_iv.pageBlockDivider) {
                            w0a w0aVar = new w0a(this, rect, i14);
                            arrayList4.add(w0aVar);
                            return w0aVar;
                        } else if (pageBlock instanceof TL_iv.pageBlockPhoto) {
                            TL_iv.pageBlockPhoto pageblockphoto = (TL_iv.pageBlockPhoto) pageBlock;
                            b1a b1aVar = new b1a(this, rect, this.B, pageblockphoto, arrayList4.isEmpty());
                            arrayList4.add(b1aVar);
                            k(pageblockphoto.caption, rect, i30);
                            return b1aVar;
                        } else if (pageBlock instanceof TL_iv.pageBlockVideo) {
                            TL_iv.pageBlockVideo pageblockvideo = (TL_iv.pageBlockVideo) pageBlock;
                            n1a n1aVar = new n1a(this, rect, this.B, pageblockvideo, arrayList4.isEmpty());
                            arrayList4.add(n1aVar);
                            k(pageblockvideo.caption, rect, i30);
                            return n1aVar;
                        } else if (pageBlock instanceof TL_iv.pageBlockCollage) {
                            TL_iv.pageBlockCollage pageblockcollage = (TL_iv.pageBlockCollage) pageBlock;
                            t0a t0aVar = new t0a(this, rect, this.B, pageblockcollage, arrayList4.isEmpty());
                            arrayList4.add(t0aVar);
                            k(pageblockcollage.caption, rect, i30);
                            return t0aVar;
                        } else if (pageBlock instanceof TL_iv.pageBlockSlideshow) {
                            TL_iv.pageBlockSlideshow pageblockslideshow = (TL_iv.pageBlockSlideshow) pageBlock;
                            f1a f1aVar = new f1a(this, rect, this.B, pageblockslideshow, arrayList4.isEmpty());
                            arrayList4.add(f1aVar);
                            k(pageblockslideshow.caption, rect, i30);
                            return f1aVar;
                        } else if (pageBlock instanceof TL_iv.pageBlockMap) {
                            TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) pageBlock;
                            y0a y0aVar = new y0a(this, rect, i14, pageblockmap);
                            arrayList4.add(y0aVar);
                            k(pageblockmap.caption, rect, i30);
                            return y0aVar;
                        } else if (pageBlock instanceof TL_iv.pageBlockAudio) {
                            TL_iv.pageBlockAudio pageblockaudio = (TL_iv.pageBlockAudio) pageBlock;
                            HashMap hashMap = this.m;
                            if (((qh7) hashMap.get(pageblockaudio)) == null && (s = s(pageblockaudio.audio_id)) != null) {
                                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                tL_message.out = true;
                                int i40 = -Long.valueOf(pageblockaudio.audio_id).hashCode();
                                pageblockaudio.mid = i40;
                                tL_message.id = i40;
                                qh7 qh7Var = this.b;
                                tL_message.realId = qh7Var.P1();
                                tL_message.dialog_id = qh7.E0(qh7Var.k);
                                TLRPC.Peer peer = qh7Var.k.peer_id;
                                tL_message.peer_id = peer;
                                int i41 = this.a;
                                if (peer == null) {
                                    TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                    tL_message.peer_id = tL_peerUser;
                                    tL_peerUser.user_id = yuc.h(i41).e();
                                }
                                TLRPC.TL_peerUser tL_peerUser2 = new TLRPC.TL_peerUser();
                                tL_message.from_id = tL_peerUser2;
                                tL_peerUser2.user_id = yuc.h(i41).e();
                                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                tL_message.message = "";
                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                tL_message.media = tL_messageMediaDocument;
                                tL_messageMediaDocument.flags |= 3;
                                tL_messageMediaDocument.document = s;
                                tL_message.flags |= 768;
                                qh7 qh7Var2 = new qh7(i41, tL_message, false, true);
                                this.l.add(qh7Var2);
                                hashMap.put(pageblockaudio, qh7Var2);
                            }
                            n0a n0aVar = new n0a(this, rect, i14, pageblockaudio);
                            arrayList4.add(n0aVar);
                            k(pageblockaudio.caption, rect, i30);
                            return n0aVar;
                        } else if (pageBlock instanceof TL_iv.pageBlockDocument) {
                            TL_iv.pageBlockDocument pageblockdocument = (TL_iv.pageBlockDocument) pageBlock;
                            x0a x0aVar = new x0a(this, rect, i14, pageblockdocument);
                            arrayList4.add(x0aVar);
                            k(pageblockdocument.caption, rect, i30);
                            return x0aVar;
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
                                AtomicInteger atomicInteger = y2a.y0;
                                if (pageblockembed.html != null && gnd.m(pageblockembed.url)) {
                                    if (gnd.m(pageblockembed.url)) {
                                        String str5 = pageblockembed.url;
                                        int k0 = i14 + (y2a.k0() << 1);
                                        if (gnd.m(str5)) {
                                            dndVar = (dnd) gnd.a.get(str5);
                                        } else {
                                            dndVar = null;
                                        }
                                        if (dndVar != null && (i5 = dndVar.e) != 0) {
                                            k0 = Math.min(k0, cn.M(Math.max(200, i5)));
                                        }
                                        i14 = k0 - (y2a.k0() << 1);
                                    }
                                    y2a y2aVar = new y2a(this, rect, i14, pageblockembed, arrayList4.isEmpty());
                                    arrayList4.add(y2aVar);
                                    k(pageblockembed.caption, rect, i30);
                                    return y2aVar;
                                }
                            }
                            if (pageBlock instanceof TL_iv.pageBlockUnsupported) {
                                if (pge.a(i30, 9)) {
                                    i4 = cn.M(6.0f);
                                } else if (i > 0) {
                                    i4 = cn.M(4.0f);
                                } else {
                                    i4 = 0;
                                }
                                m1a m1aVar = new m1a(this, new Rect((rect.left + i4) - cn.M(7.0f), Math.max(cn.M(14.0f), rect.top), (rect.right + i4) - cn.M(7.0f), Math.max(cn.M(14.0f), rect.bottom)), this.B, arrayList4.size(), i);
                                this.e.add(m1aVar);
                                if (i == 0) {
                                    this.f.add(m1aVar);
                                }
                                arrayList4.add(m1aVar);
                                return m1aVar;
                            } else if (pageBlock instanceof TL_iv.pageBlockDetails) {
                                TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) pageBlock;
                                u0a u0aVar = new u0a(this, rect, this.B, pageblockdetails, l(pageblockdetails.title, i30 & (-17)));
                                arrayList4.add(u0aVar);
                                for (int i42 = 0; i42 < pageblockdetails.blocks.size(); i42++) {
                                    j(pageblockdetails.blocks.get(i42), i + 1, rect, i30, N(i42, pageblockdetails.blocks));
                                }
                                arrayList4.add(new v0a(this, new Rect(rect.left, 0, rect.right, 0), i14));
                                for (int size9 = arrayList4.size(); size9 < arrayList4.size(); size9++) {
                                    o0a o0aVar6 = (o0a) arrayList4.get(size9);
                                    if (o0aVar6.R == null) {
                                        o0aVar6.R = u0aVar;
                                    }
                                }
                                return u0aVar;
                            } else {
                                boolean z22 = e41.a;
                                return null;
                            }
                        }
                    }
                } else {
                    boolean H = o.H(pageBlock);
                    i1a i1aVar4 = new i1a(s1aVar3, rect, i14, s1aVar3.l(pageBlock.text, Q(i16, q(pageBlock))));
                    if (H) {
                        i1aVar4.k0(cn.M(10.0f), cn.M(6.0f));
                    } else if (pageBlock instanceof TL_iv.pageBlockParagraph) {
                        if (z) {
                            M = 0;
                        } else {
                            M = cn.M(6.0f);
                        }
                        i1aVar4.k0(M, cn.M(6.0f));
                    }
                    if (pageBlock instanceof TL_iv.pageBlockHeading1) {
                        i3 = 2131753983;
                    } else if (pageBlock instanceof TL_iv.pageBlockHeading2) {
                        i3 = 2131753982;
                    } else if (pageBlock instanceof TL_iv.pageBlockHeading3) {
                        i3 = 2131753981;
                    } else if (pageBlock instanceof TL_iv.pageBlockHeading4) {
                        i3 = 2131753980;
                    } else if (pageBlock instanceof TL_iv.pageBlockHeading5) {
                        i3 = 2131753979;
                    } else if (pageBlock instanceof TL_iv.pageBlockHeading6) {
                        i3 = 2131753978;
                    } else if (pageBlock instanceof TL_iv.pageBlockFooter) {
                        i3 = 2131753985;
                    } else {
                        i3 = 0;
                    }
                    i1aVar4.J = i3;
                    arrayList.add(i1aVar4);
                    return i1aVar4;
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
            this.g.add(new s0a(this, new Rect(rect.left, cn.M(6.0f) + rect.top, rect.right, rect.bottom), this.B, spannableStringBuilder, spannableStringBuilder2));
        }
    }

    public final SpannableStringBuilder l(TL_iv.RichText richText, int i) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (i == 0) {
            m(richText, spannableStringBuilder, 0);
        } else {
            n(richText, spannableStringBuilder, i, new p1a(this, i, false));
        }
        if (richText != null && spannableStringBuilder.length() > 0) {
            spannableStringBuilder.setSpan(new m0a(richText, i), 0, spannableStringBuilder.length(), 33);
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
                    boolean j = x2a.j(textdiff.text);
                    boolean j2 = x2a.j(textdiff.old_text);
                    if (j) {
                        if (!j2) {
                            n(textdiff.old_text, spannableStringBuilder, i, new w5c(y(8192), 0));
                        }
                    } else {
                        TL_iv.RichText richText2 = textdiff.text;
                        if (j2) {
                            n(richText2, spannableStringBuilder, i, new w5c(y(4096), 0));
                        } else {
                            n(richText2, spannableStringBuilder, i, new j8b());
                        }
                    }
                } else if (richText instanceof TL_iv.textBold) {
                    int i2 = i | 16;
                    n(richText.text, spannableStringBuilder, i2, new p1a(this, i2, false));
                } else if (richText instanceof TL_iv.textItalic) {
                    int i3 = i | 32;
                    n(richText.text, spannableStringBuilder, i3, new p1a(this, i3, false));
                } else if (richText instanceof TL_iv.textUnderline) {
                    int i4 = i | 64;
                    n(richText.text, spannableStringBuilder, i4, new p1a(this, i4, false));
                } else if (richText instanceof TL_iv.textStrike) {
                    int i5 = i | 128;
                    n(richText.text, spannableStringBuilder, i5, new p1a(this, i5, false));
                } else if (richText instanceof TL_iv.textFixed) {
                    int i6 = i | 256;
                    n(richText.text, spannableStringBuilder, i6, new p1a(this, i6, false));
                } else if (richText instanceof TL_iv.textUrl) {
                    n(richText.text, spannableStringBuilder, i, new esc(((TL_iv.textUrl) richText).url, y(1024)));
                } else if (richText instanceof TL_iv.textEmail) {
                    TL_iv.RichText richText3 = richText.text;
                    n(richText3, spannableStringBuilder, i, new esc("mailto:" + ((TL_iv.textEmail) richText).email, y(1024)));
                } else if (richText instanceof TL_iv.textConcat) {
                    for (int i7 = 0; i7 < richText.texts.size(); i7++) {
                        m(richText.texts.get(i7), spannableStringBuilder, i);
                    }
                } else if (richText instanceof TL_iv.textSubscript) {
                    int i8 = i | 2048;
                    n(richText.text, spannableStringBuilder, i8, new p1a(this, i8, false));
                } else if (richText instanceof TL_iv.textSuperscript) {
                    int i9 = i | 4096;
                    n(richText.text, spannableStringBuilder, i9, new p1a(this, i9, false));
                } else if (richText instanceof TL_iv.textMarked) {
                    int i10 = i | 8192;
                    n(richText.text, spannableStringBuilder, i10, new p1a(this, i10, false));
                } else if (richText instanceof TL_iv.textPhone) {
                    TL_iv.textPhone textphone = (TL_iv.textPhone) richText;
                    String i11 = an8.i(textphone.phone, false);
                    if (textphone.phone.startsWith("+")) {
                        i11 = y50.i("+", i11);
                    }
                    n(richText.text, spannableStringBuilder, i, new esc(y50.i("tel:", i11), y(1024)));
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
                    n(richText4, spannableStringBuilder, i, new lg7((byte) 3));
                } else {
                    int i12 = 4;
                    if (richText instanceof TL_iv.textMath) {
                        TL_iv.textMath textmath = (TL_iv.textMath) richText;
                        if (textmath.bitmap == null && !textmath.tried) {
                            textmath.tried = true;
                            rc6 a = rc6.a(textmath.source, cn.M(this.M + 4), true);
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
                            spannableStringBuilder.setSpan(new q4c(null, textmath.bitmap, textmath.w, textmath.h, d7c.u0(d7c.A6, this.D), textmath.depth), length2, length3, 33);
                            String str3 = textmath.source;
                            if (str3 != null && !str3.isEmpty()) {
                                spannableStringBuilder.setSpan(new k5c(textmath.source), length2, length3, 33);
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
                            boolean a2 = pge.a(i, 13);
                            int i13 = i & 15;
                            if (i13 >= 1 && i13 <= 6) {
                                TextPaint textPaint = new TextPaint(this.w);
                                new p1a(this, i, true).a(textPaint);
                                size = new co(textcustomemoji.document_id, 0.85f, textPaint.getFontMetricsInt());
                            } else {
                                long j3 = textcustomemoji.document_id;
                                if (a2) {
                                    f = 1.0f;
                                }
                                co coVar = new co(j3, f, (Paint.FontMetricsInt) null);
                                int i14 = this.M + 4;
                                if (a2) {
                                    i12 = -2;
                                }
                                size = coVar.setSize(cn.M(i14 + i12));
                            }
                            spannableStringBuilder.setSpan(size, length4, length5, 33);
                        } else if (richText instanceof TL_iv.textSpoiler) {
                            n(richText.text, spannableStringBuilder, i, new w5c(y(256), 0));
                        } else if (richText instanceof TL_iv.textMention) {
                            TLRPC.TL_messageEntityMention tL_messageEntityMention = new TLRPC.TL_messageEntityMention();
                            ?? obj = new Object();
                            obj.d = tL_messageEntityMention;
                            n(richText.text, spannableStringBuilder, i, new csc(w(richText), (v5c) obj));
                        } else if (richText instanceof TL_iv.textHashtag) {
                            TLRPC.TL_messageEntityHashtag tL_messageEntityHashtag = new TLRPC.TL_messageEntityHashtag();
                            ?? obj2 = new Object();
                            obj2.d = tL_messageEntityHashtag;
                            n(richText.text, spannableStringBuilder, i, new csc(w(richText), (v5c) obj2));
                        } else if (richText instanceof TL_iv.textBotCommand) {
                            n(richText.text, spannableStringBuilder, i, new zrc(w(richText), D() ? 1 : 0, null));
                        } else if (richText instanceof TL_iv.textCashtag) {
                            TLRPC.TL_messageEntityCashtag tL_messageEntityCashtag = new TLRPC.TL_messageEntityCashtag();
                            ?? obj3 = new Object();
                            obj3.d = tL_messageEntityCashtag;
                            n(richText.text, spannableStringBuilder, i, new csc(w(richText), (v5c) obj3));
                        } else if (richText instanceof TL_iv.textAutoUrl) {
                            n(richText.text, spannableStringBuilder, i, new esc(w(richText), y(1024)));
                        } else if (richText instanceof TL_iv.textAutoEmail) {
                            n(richText.text, spannableStringBuilder, i, new esc("mailto:".concat(w(richText)), y(1024)));
                        } else if (richText instanceof TL_iv.textAutoPhone) {
                            String w = w(richText);
                            String i15 = an8.i(w, false);
                            if (w.startsWith("+")) {
                                i15 = y50.i("+", i15);
                            }
                            n(richText.text, spannableStringBuilder, i, new esc(y50.i("tel:", i15), y(1024)));
                        } else if (richText instanceof TL_iv.textTonAddress) {
                            n(richText.text, spannableStringBuilder, i, new csc("tonaddress:".concat(w(richText)), (v5c) null));
                        } else if (richText instanceof TL_iv.textBankCard) {
                            n(richText.text, spannableStringBuilder, i, new csc("card:".concat(w(richText)), (v5c) null));
                        } else if (richText instanceof TL_iv.textMentionName) {
                            n(richText.text, spannableStringBuilder, i, new fsc(String.valueOf(((TL_iv.textMentionName) richText).user_id), D() ? 1 : 0, null));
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
                            p1a p1aVar = new p1a(this, i16, false);
                            jx4 jx4Var = new jx4(w(richText), null, tL_messageEntityFormattedDate);
                            int length6 = spannableStringBuilder.length();
                            m(richText5, spannableStringBuilder, i16);
                            if (spannableStringBuilder.length() > length6) {
                                T(p1aVar, spannableStringBuilder, length6, spannableStringBuilder.length());
                                T(jx4Var, spannableStringBuilder, length6, spannableStringBuilder.length());
                            }
                        } else if (richText instanceof TL_iv.textButton) {
                            int length7 = spannableStringBuilder.length();
                            spannableStringBuilder.append("*");
                            r0a r0aVar = new r0a(this, this.B, (TL_iv.textButton) richText, null);
                            r0aVar.d = 1.2f;
                            spannableStringBuilder.setSpan(r0aVar, length7, spannableStringBuilder.length(), 33);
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
            ((o0a) arrayList.get(i)).q(arrayList2);
        }
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            ((zv7) arrayList2.get(i2)).getClass();
        }
        return arrayList2;
    }

    public final int r(int i, kg2 kg2Var) {
        int J;
        ArrayList arrayList = this.g;
        if (i >= 0 && i < arrayList.size() && kg2Var != null && (this.s || this.u)) {
            float max = Math.max(0.0f, Math.min(1.0f, kg2Var.N1));
            o0a o0aVar = (o0a) arrayList.get(i);
            return Math.round(cn.V1(o0aVar.U, o0aVar.S, max));
        }
        int i2 = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            o0a o0aVar2 = (o0a) arrayList.get(i3);
            boolean T = o0aVar2.T();
            if (i3 == i) {
                return i2;
            }
            if (T) {
                if (kg2Var != null && (this.s || this.u)) {
                    J = cn.Y1(Math.max(0.0f, Math.min(1.0f, kg2Var.N1)), o0aVar2.V, o0aVar2.T);
                } else {
                    J = o0aVar2.J();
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
        if (this.d && this.A > cn.M(900.0f)) {
            return cn.M(950.0f);
        }
        int i2 = this.A;
        if (this.d) {
            i = cn.M(50.0f);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s1a.v(int, int):java.lang.String");
    }

    public s1a(qh7 qh7Var, int i, s1a s1aVar) {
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
        this.y = new sr9(null);
        this.z = new z63((byte) 13);
        this.K = new RectF();
        this.b = qh7Var;
        this.B = i;
        this.a = qh7Var.K1;
        I(s1aVar);
    }
}
