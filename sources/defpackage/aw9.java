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
public final class aw9 {
    public int A;
    public final int B;
    public int C;
    public k0c D;
    public yd2 E;
    public rd2 F;
    public b61 G;
    public Paint H;
    public dxb I;
    public ci6 J;
    public final RectF K;
    public boolean L;
    public int M;
    public float N;
    public boolean O;
    public aw9 P;
    public View Q;
    public c1b R;
    public int S;
    public int T;
    public gn U;
    public float V;
    public wu9 W;
    public int X;
    public IdentityHashMap Y;
    public final int a;
    public final fc7 b;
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
    public lq7 r;
    public boolean s;
    public float t;
    public boolean u;
    public boolean v;
    public final TextPaint w;
    public final TextPaint x;
    public final yl9 y;
    public final ue3 z;

    public aw9(int i, int i2, k0c k0cVar) {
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
        this.y = new yl9(null);
        this.z = new ue3((byte) 9);
        this.K = new RectF();
        this.b = null;
        this.a = i;
        this.B = i2;
        this.D = k0cVar;
        int i3 = hqa.T0;
        this.M = i3;
        this.N = bm.p;
        textPaint.setTextSize(bm.M(i3));
        textPaint2.setTextSize(bm.M(this.M));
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
            return ho4.o(str, ".");
        } else if (TLObject.hasFlag(pageListOrderedItem.flags, 8)) {
            return nu9.l(new StringBuilder(), pageListOrderedItem.value, ".");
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
            arrayList.add((tu9) arrayList2.get(arrayList.size()));
        }
    }

    public static SpannableStringBuilder Z(CharSequence charSequence) {
        xv9[] xv9VarArr;
        int i;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        for (xv9 xv9Var : (xv9[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), xv9.class)) {
            int spanStart = spannableStringBuilder.getSpanStart(xv9Var);
            int spanEnd = spannableStringBuilder.getSpanEnd(xv9Var);
            if (spanEnd > spanStart) {
                int i2 = xv9Var.b;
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
                    spannableStringBuilder.setSpan(new hzb(obj, 0), spanStart, spanEnd, 33);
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
            ot9.g(sb2, Z);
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
            if (((Boolean) ho4.l(1, arrayList)).booleanValue()) {
                str = "</ol>";
            } else {
                str = "</ul>";
            }
            sb.append(str);
        }
    }

    public static defpackage.xb7[] e(float[] r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aw9.e(float[]):xb7[]");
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
            if (!fx9.j(textdiff.text)) {
                x(textdiff.text, sb);
            } else if (!fx9.j(textdiff.old_text)) {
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

    public static gzb y(int i) {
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
        yd2 yd2Var = this.E;
        if (yd2Var != null && yd2Var.mb > 0) {
            return true;
        }
        return false;
    }

    public final boolean B() {
        xm xmVar;
        if (E()) {
            int i = 0;
            while (true) {
                ArrayList arrayList = this.n;
                if (i >= arrayList.size()) {
                    break;
                }
                azb azbVar = (azb) arrayList.get(i);
                if ((azbVar instanceof zv9) && (xmVar = ((zv9) azbVar).F) != null && !xmVar.a.isEmpty()) {
                    return true;
                }
                i++;
            }
        }
        return false;
    }

    public final boolean C() {
        fc7 fc7Var = this.b;
        if (fc7Var != null && fc7Var.Y2() && !fc7Var.Y3()) {
            return true;
        }
        return false;
    }

    public final boolean D() {
        fc7 fc7Var = this.b;
        if (fc7Var != null && fc7Var.Y3()) {
            return true;
        }
        return false;
    }

    public final boolean E() {
        lq7 lq7Var = this.r;
        if (lq7Var != null && lq7Var.h) {
            return false;
        }
        return true;
    }

    public final boolean F() {
        yd2 yd2Var = this.E;
        if (yd2Var != null && yd2Var.V2()) {
            return true;
        }
        return false;
    }

    public final boolean G() {
        azb[] M;
        wu9 wu9Var = this.W;
        if (wu9Var != null && (M = wu9Var.M()) != null) {
            for (azb azbVar : M) {
                if (azbVar instanceof zv9) {
                    zv9 zv9Var = (zv9) azbVar;
                    if (zv9Var.N != null || zv9Var.R != null) {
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

    public final void I(aw9 aw9Var) {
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
                wu9 wu9Var = (wu9) arrayList.get(i5);
                View view2 = wu9Var.Y;
                if (view2 != null && view2 == view) {
                    wu9Var.W();
                    CheckBoxBase checkBoxBase = wu9Var.r;
                    if (checkBoxBase != null) {
                        checkBoxBase.l = false;
                    }
                    wu9Var.Y = null;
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
        this.M = hqa.T0;
        this.N = bm.p;
        this.w.setTextSize(bm.M(hqa.T0));
        this.x.setTextSize(bm.M(hqa.T0));
        this.d = false;
        this.c = null;
        fc7 fc7Var = this.b;
        if (fc7Var != null && fc7Var.k != null && fc7Var.H0() != null) {
            TL_iv.RichMessage H0 = fc7Var.H0();
            this.c = H0;
            this.d = H0.part;
            this.P = aw9Var;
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
                wu9 j = j(pageBlock2, 0, new Rect(), 0, N(i8, arrayList2));
                for (int i9 = size; i9 < arrayList.size(); i9++) {
                    ((wu9) arrayList.get(i9)).M = str6;
                    wu9 wu9Var2 = (wu9) arrayList.get(i9);
                    if (pageblockgroup4 != null && pageblockgroup4.no_animate) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    wu9Var2.N = z4;
                }
                if ((j instanceof qv9) && (((z3 = pageBlock2 instanceof TL_iv.pageBlockParagraph)) || o.H(pageBlock2))) {
                    qv9 qv9Var = (qv9) j;
                    if (i8 == 0 && z3) {
                        i2 = 0;
                    } else {
                        i2 = qv9Var.c0;
                    }
                    if (i8 == arrayList2.size() - 1) {
                        i3 = 0;
                    } else {
                        i3 = qv9Var.d0;
                    }
                    qv9Var.k0(i2, i3);
                }
                i8++;
                str3 = str6;
                pageblockgroup3 = pageblockgroup;
                str4 = str2;
                i4 = 0;
            }
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                wu9 wu9Var3 = (wu9) arrayList.get(i10);
                if ((wu9Var3 instanceof qv9) && wu9Var3.w > 0) {
                    if (i10 > 0 && ((wu9) arrayList.get(i10 - 1)).w > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    int i11 = i10 + 1;
                    if (i11 < arrayList.size() && ((wu9) arrayList.get(i11)).w > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    qv9 qv9Var2 = (qv9) wu9Var3;
                    float f2 = 6.0f;
                    if (z) {
                        f = 3.0f;
                    } else {
                        f = 6.0f;
                    }
                    int M = bm.M(f);
                    if (z2) {
                        f2 = 3.0f;
                    }
                    qv9Var2.k0(M, bm.M(f2));
                }
            }
            this.P = null;
            if (this.r != null) {
                for (int i12 = 0; i12 < arrayList.size(); i12++) {
                    ((wu9) arrayList.get(i12)).L = this.r;
                }
                this.r.k(p());
            }
            if (view != null) {
                for (int i13 = 0; i13 < arrayList.size(); i13++) {
                    ((wu9) arrayList.get(i13)).o(view);
                }
            }
            P();
            W();
        }
    }

    public final boolean K(TL_iv.RichMessage richMessage, int i) {
        if (this.c == richMessage && this.M == hqa.T0 && Math.abs(this.N - bm.p) <= 0.1f && i == this.B) {
            return false;
        }
        return true;
    }

    public final boolean L(android.view.MotionEvent r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aw9.L(android.view.MotionEvent):boolean");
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
                tu9 tu9Var = (tu9) obj;
                if (i >= tu9Var.a && i <= tu9Var.b) {
                    arrayList.add(tu9Var);
                }
            }
            Collections.sort(arrayList, new wt7((byte) 21));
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
            this.C = Math.max(this.C, ((wu9) arrayList.get(i)).L());
            i++;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            wu9 wu9Var = (wu9) arrayList.get(i2);
            if (wu9Var instanceof pv9) {
                pv9 pv9Var = (pv9) wu9Var;
                int i3 = this.C;
                int i4 = pv9Var.h0;
                int i5 = pv9Var.g0;
                Rect rect = pv9Var.b;
                int max = Math.max(i4, Math.min(i5, Math.max(0, (i3 - rect.left) - rect.right)));
                pv9Var.i0 = max;
                ovb ovbVar = pv9Var.a0;
                ovbVar.setRenderWidth(max);
                pv9Var.j0 = ovbVar.getRenderHeight();
            }
        }
        StringBuilder sb = new StringBuilder();
        int i6 = 0;
        for (int i7 = 0; i7 < arrayList.size(); i7++) {
            wu9 wu9Var2 = (wu9) arrayList.get(i7);
            boolean T = wu9Var2.T();
            wu9Var2.P = i6;
            wu9Var2.Q = 0;
            wu9Var2.T = T;
            Rect rect2 = wu9Var2.b;
            wu9Var2.a0(rect2.left, rect2.top + i6, i7);
            if (T) {
                azb[] M = wu9Var2.M();
                if (M != null) {
                    for (azb azbVar : M) {
                        if (azbVar != null && azbVar.a() != null) {
                            if (sb.length() > 0) {
                                sb.append('\n');
                            }
                            arrayList3.add(Integer.valueOf(sb.length()));
                            arrayList4.add(Integer.valueOf(i7));
                            arrayList2.add(azbVar);
                            CharSequence text = azbVar.a().getText();
                            if (text != null) {
                                sb.append(text);
                            }
                        }
                    }
                }
                int J = wu9Var2.J();
                wu9Var2.Q = J;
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
                    wu9 wu9Var = (wu9) arrayList.get(i3);
                    if (wu9Var instanceof cv9) {
                        cv9 cv9Var = (cv9) wu9Var;
                        zv9 zv9Var = cv9Var.a0;
                        zv9Var.c = (bm.M(53.0f) + (cv9Var.V - cv9Var.a.S)) - zv9Var.f;
                    }
                    i3++;
                } else {
                    return;
                }
            }
        }
    }

    public final void S(yd2 yd2Var, rd2 rd2Var) {
        this.E = yd2Var;
        this.F = rd2Var;
    }

    public final void T(CharacterStyle characterStyle, SpannableStringBuilder spannableStringBuilder, int i, int i2) {
        if (characterStyle instanceof xv9) {
            int i3 = ((xv9) characterStyle).b;
            xv9[] xv9VarArr = (xv9[]) spannableStringBuilder.getSpans(i, i2, xv9.class);
            if (xv9VarArr != null && xv9VarArr.length > 0) {
                Arrays.sort(xv9VarArr, Comparator$CC.comparingInt(new wo1(spannableStringBuilder, (byte) 2)));
                for (int i4 = 0; i4 < xv9VarArr.length; i4++) {
                    int spanStart = spannableStringBuilder.getSpanStart(xv9VarArr[i4]);
                    int spanEnd = spannableStringBuilder.getSpanEnd(xv9VarArr[i4]);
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
            spannableStringBuilder.setSpan(new xv9(this, i3, z), i, nextSpanTransition, 33);
            i = nextSpanTransition;
        }
    }

    public final void V(lq7 lq7Var) {
        this.r = lq7Var;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.g;
            if (i < arrayList.size()) {
                ((wu9) arrayList.get(i)).L = lq7Var;
                arrayList.get(i);
                ((wu9) arrayList.get(i)).getClass();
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
                ((wu9) arrayList.get(i)).e0();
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
        wu9 wu9Var = (wu9) arrayList.get(0);
        if (!(wu9Var instanceof jv9) && !(wu9Var instanceof vv9) && !(wu9Var instanceof bv9) && !(wu9Var instanceof nv9) && !(wu9Var instanceof hx9)) {
            return false;
        }
        return true;
    }

    public final void a0(int i) {
        zv9 zv9Var;
        View view;
        boolean z;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.n;
            if (i2 < arrayList.size()) {
                azb azbVar = (azb) arrayList.get(i2);
                if ((azbVar instanceof zv9) && (view = (zv9Var = (zv9) azbVar).T) != null) {
                    bn.release(view, zv9Var.F);
                    zv9Var.F = null;
                    View view2 = zv9Var.T;
                    if (zv9Var.a.v && !zv9Var.w) {
                        z = true;
                    } else {
                        z = false;
                    }
                    zv9Var.F = bn.update(i, view2, z, (xm) null, zv9Var.b);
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
                    ((wu9) arrayList.get(i)).o(view);
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final void c(org.telegram.tgnet.TLRPC.Chat r10, org.telegram.tgnet.TLRPC.User r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aw9.c(org.telegram.tgnet.TLRPC$Chat, org.telegram.tgnet.TLRPC$User):void");
    }

    public final void f(View view) {
        View view2 = this.Q;
        if (view2 == view && view2 != null) {
            c1b c1bVar = this.R;
            if (c1bVar != null) {
                c1bVar.b(view);
                this.R = null;
            }
            this.Q = null;
            int i = 0;
            while (true) {
                ArrayList arrayList = this.g;
                if (i >= arrayList.size()) {
                    break;
                }
                wu9 wu9Var = (wu9) arrayList.get(i);
                View view3 = wu9Var.Y;
                if (view3 != null && view3 == view) {
                    wu9Var.W();
                    CheckBoxBase checkBoxBase = wu9Var.r;
                    if (checkBoxBase != null) {
                        checkBoxBase.l = false;
                    }
                    wu9Var.Y = null;
                }
                i++;
            }
            if (view == this.E) {
                this.E = null;
                this.F = null;
            }
        }
    }

    public final void g(Canvas canvas, int i, int i2, fe2 fe2Var) {
        int i3;
        boolean z;
        float f;
        float f2;
        aw9 aw9Var;
        fe2 fe2Var2;
        int i4;
        int i5;
        boolean z2;
        rd2 rd2Var;
        R(i, i2);
        if (D()) {
            i3 = p0c.Sc;
        } else {
            i3 = p0c.Rc;
        }
        this.w.linkColor = p0c.u0(i3, this.D);
        boolean z3 = this.d;
        int min = Math.min(this.A, bm.M(900.0f));
        if (z3) {
            canvas.saveLayerAlpha(-i, 0.0f, this.C + i2, min, 255, 31);
        }
        yd2 yd2Var = this.E;
        boolean z4 = false;
        if (yd2Var != null && yd2Var.Tc > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            float f3 = yd2Var.Rc - yd2Var.u0;
            f2 = yd2Var.Tc + f3;
            f = f3;
            fe2Var2 = fe2Var;
            aw9Var = this;
        } else {
            f = 0.0f;
            f2 = 0.0f;
            aw9Var = this;
            fe2Var2 = fe2Var;
        }
        aw9Var.h(canvas, fe2Var2, z, f, f2);
        if (z3) {
            RectF rectF = bm.P;
            rectF.set(-i, min - bm.M(32.0f), this.C + i2, min);
            this.z.q(canvas, rectF, 3, 1.0f);
            canvas.restore();
            if (D()) {
                i4 = p0c.Ib;
            } else {
                i4 = p0c.vd;
            }
            int u0 = p0c.u0(i4, this.D);
            if (this.I == null) {
                this.I = new dxb(wi6.M0(2131744923, null), 16.0f, bm.o());
            }
            b61 b61Var = this.G;
            if (b61Var == null) {
                this.G = new b61(this.Q, 1.5f, 2.0f);
            } else {
                View view = b61Var.a;
                View view2 = this.Q;
                if (view != view2) {
                    b61Var.a = view2;
                }
            }
            Paint paint = this.H;
            if (paint == null) {
                paint = new Paint(1);
                this.H = paint;
            }
            paint.setColor(p0c.p1(0.1f, u0));
            float f4 = this.I.c;
            int i6 = this.C;
            float f5 = (((i6 + i5) + this.T) / 2.0f) - this.S;
            float M = bm.M(4.0f) + min;
            float M2 = (((this.C + this.S) + this.T) - bm.M(24.0f)) / 2.0f;
            RectF rectF2 = this.K;
            rectF2.set(f5 - M2, M, f5 + M2, bm.M(42.0f) + M);
            yd2 yd2Var2 = this.E;
            if (yd2Var2 != null && (rd2Var = this.F) != null && rd2Var.s1(yd2Var2, 7)) {
                z2 = true;
            } else {
                z2 = false;
            }
            ci6 ci6Var = this.J;
            if (ci6Var != null && !z2 && !ci6Var.c() && !this.J.d()) {
                this.J.a();
            }
            ci6 ci6Var2 = this.J;
            if (ci6Var2 == null) {
                if (z2) {
                    ci6 ci6Var3 = new ci6();
                    this.J = ci6Var3;
                    ci6Var3.x.setStrokeWidth(bm.M(1.25f));
                    this.J.D = true;
                }
            } else if (z2 && (ci6Var2.c() || this.J.d())) {
                ci6 ci6Var4 = this.J;
                ci6Var4.b = -1L;
                ci6Var4.c = -1L;
            }
            ci6 ci6Var5 = this.J;
            if (ci6Var5 != null) {
                ci6Var5.h(p0c.p1(0.1f, u0), p0c.p1(0.3f, u0), p0c.p1(0.3f, u0), p0c.p1(1.2f, u0));
            }
            float a = this.G.a(0.075f);
            if (a != 1.0f) {
                z4 = true;
            }
            if (z4) {
                canvas.save();
                canvas.scale(a, a, rectF2.centerX(), rectF2.centerY());
            }
            canvas.drawRoundRect(rectF2, bm.M(8.0f), bm.M(8.0f), this.H);
            ci6 ci6Var6 = this.J;
            if (ci6Var6 != null && !ci6Var6.c()) {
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

    public final void h(Canvas canvas, fe2 fe2Var, boolean z, float f, float f2) {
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
        cv9 cv9Var;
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
                tu9 tu9Var = (tu9) arrayList.get(i6);
                int r = r(tu9Var.a, fe2Var);
                int i8 = tu9Var.b;
                ArrayList arrayList2 = this.g;
                float f19 = 4.0f;
                if (i8 >= 0 && i8 < arrayList2.size() && fe2Var != null && (this.s || this.u)) {
                    float max = Math.max(f17, Math.min(1.0f, fe2Var.L1));
                    wu9 wu9Var = (wu9) arrayList2.get(i8);
                    int d = o40.d(4.0f, wu9Var.b.bottom, i5);
                    float f20 = wu9Var.R + wu9Var.S;
                    if (wu9Var.U) {
                        i4 = d;
                    } else {
                        i4 = i5;
                    }
                    float f21 = f20 - i4;
                    float f22 = wu9Var.P + wu9Var.Q;
                    if (!wu9Var.T) {
                        d = i5;
                    }
                    i3 = Math.round(bm.V1(f21, f22 - d, max));
                } else {
                    int i9 = i5;
                    int i10 = i9;
                    while (true) {
                        if (i9 < arrayList2.size()) {
                            wu9 wu9Var2 = (wu9) arrayList2.get(i9);
                            boolean T = wu9Var2.T();
                            Rect rect = wu9Var2.b;
                            if (T) {
                                float f23 = f19;
                                if (fe2Var != null && (this.s || this.u)) {
                                    J2 = bm.Y1(Math.max(f17, Math.min(1.0f, fe2Var.L1)), wu9Var2.S, wu9Var2.Q);
                                } else {
                                    J2 = wu9Var2.J();
                                }
                                int i11 = J2 + i10;
                                if (i9 == i8 && rect.bottom > bm.M(f23)) {
                                    f16 = f23;
                                    i11 = nu9.f(f16, rect.bottom, i11);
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
                int i12 = tu9Var.b;
                ArrayList arrayList3 = this.g;
                float f24 = 1.0f;
                for (int i13 = tu9Var.a; i13 < Math.min(i12 + 1, arrayList3.size()); i13++) {
                    wu9 wu9Var3 = (wu9) arrayList3.get(i13);
                    if (wu9Var3.T()) {
                        f24 *= wu9Var3.A();
                    }
                }
                int M = bm.M(3.0f) * tu9Var.d;
                int i14 = tu9Var.e + M;
                int i15 = M + tu9Var.f;
                if (i3 - r > i14 + i15) {
                    r += i14;
                    i3 -= i15;
                }
                RectF rectF = bm.P;
                rectF.set(tu9Var.c, r, this.C - bm.M(tu9Var.d * 12), i3);
                canvas3.save();
                canvas3.scale(f24, f24, rectF.centerX(), rectF.centerY());
                float floor = (float) Math.floor(hqa.V0 / 3.0f);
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
            wu9 wu9Var4 = (wu9) this.g.get(i16);
            if ((wu9Var4 instanceof lv9) && (wu9Var4.T || wu9Var4.U)) {
                lv9 lv9Var = (lv9) wu9Var4;
                int r2 = lv9Var.Z.r();
                zv9 zv9Var = lv9Var.a0;
                if (zv9Var != null) {
                    i2 = zv9Var.r();
                } else {
                    i2 = 0;
                }
                int max2 = Math.max(r2, i2);
                if (max2 > 0) {
                    if (fe2Var != null && (this.s || this.u)) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (z5) {
                        f11 = Math.max(0.0f, Math.min(f18, fe2Var.L1));
                    } else {
                        f11 = f18;
                    }
                    if (z5) {
                        if (lv9Var.U) {
                            f14 = f18;
                        } else {
                            f14 = 0.0f;
                        }
                        if (lv9Var.T) {
                            f15 = f18;
                        } else {
                            f15 = 0.0f;
                        }
                        f12 = bm.V1(f14, f15, f11);
                    } else if (lv9Var.T) {
                        f12 = f18;
                    } else {
                        f12 = 0.0f;
                    }
                    if (f12 > 0.0f) {
                        float f25 = ((this.C + this.T) - this.S) / 2.0f;
                        float f26 = max2 / 2.0f;
                        float M2 = (f25 - f26) - bm.M(30.0f);
                        float M3 = f25 + f26 + bm.M(30.0f);
                        if (z5) {
                            f13 = bm.V1(lv9Var.R, lv9Var.P, f11);
                            J = bm.Y1(f11, lv9Var.S, lv9Var.Q);
                        } else {
                            f13 = lv9Var.P;
                            J = lv9Var.J();
                        }
                        float M4 = bm.M(8.0f) + f13;
                        float M5 = (f13 + J) - bm.M(8.0f);
                        if (M5 > M4) {
                            RectF rectF2 = bm.P;
                            rectF2.set(M2, M4, M3, M5);
                            float floor2 = (float) Math.floor(hqa.V0 / 2.0f);
                            this.y.d(canvas3, rectF2, floor2, floor2, floor2, f12, false, false);
                            Drawable drawable = this.i;
                            if (drawable == null) {
                                drawable = a.b.getDrawable(2131231979).mutate();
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
                            this.i.setBounds(bm.M(8.0f) + i17, bm.M(7.0f) + i18, nu9.w(8.0f, i17, intrinsicWidth), nu9.w(7.0f, i18, intrinsicHeight));
                            canvas3.scale(-1.0f, -1.0f, this.i.getBounds().centerX(), this.i.getBounds().centerY());
                            this.i.draw(canvas3);
                            canvas3.restore();
                            canvas3.save();
                            canvas3.clipRect(M2, M4, M3, M5);
                            int i19 = (int) M3;
                            int i20 = (int) M5;
                            this.i.setBounds(j47.x(8.0f, i19, intrinsicWidth), j47.x(7.0f, i20, intrinsicHeight), i19 - bm.M(8.0f), i20 - bm.M(7.0f));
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
        fc7 fc7Var = this.b;
        if (!this.O && (fc7Var == null || !pk7.u1(this.a).l4.A(fc7Var))) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!z2 && this.U == null) {
            this.V = 0.0f;
        } else {
            gn gnVar = this.U;
            if (gnVar == null) {
                gn gnVar2 = new gn(0L, 350L, a73.h);
                this.U = gnVar2;
                gnVar = gnVar2;
            }
            if (z2) {
                f3 = 1.0f;
            } else {
                f3 = 0.0f;
            }
            float f27 = gnVar.f(false, f3);
            this.V = f27;
            if (f27 > 0.0f && (view = this.Q) != null) {
                view.invalidate();
            }
        }
        if (fe2Var != null && (this.s || this.u)) {
            f4 = 1.0f;
            f5 = Math.max(0.0f, Math.min(1.0f, fe2Var.L1));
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
                wu9 wu9Var5 = (wu9) arrayList4.get(i22);
                if (wu9Var5 instanceof cv9) {
                    cv9 cv9Var2 = (cv9) wu9Var5;
                    cv9Var2.g0 = bm.V1(cv9Var2.R, cv9Var2.P, f5) + cv9Var2.J();
                    int i23 = i22 + 1;
                    while (true) {
                        if (i23 < arrayList4.size()) {
                            wu9 wu9Var6 = (wu9) arrayList4.get(i23);
                            do {
                                wu9Var6 = wu9Var6.O;
                                if (wu9Var6 == null) {
                                    f10 = bm.V1(((wu9) arrayList4.get(i23)).R, ((wu9) arrayList4.get(i23)).P, f5);
                                    break;
                                }
                            } while (wu9Var6 != cv9Var2);
                            i23++;
                        } else {
                            f10 = Float.MAX_VALUE;
                            break;
                        }
                    }
                    cv9Var2.h0 = f10;
                }
            }
        }
        ArrayList arrayList5 = this.g;
        for (int i24 = 0; i24 < arrayList5.size(); i24++) {
            wu9 wu9Var7 = (wu9) arrayList5.get(i24);
            if (wu9Var7 instanceof rv9) {
                rv9 rv9Var = (rv9) wu9Var7;
                if (rv9Var.k0) {
                    f8 = 1.0f;
                } else {
                    f8 = 0.0f;
                }
                if (rv9Var.j0) {
                    f9 = 1.0f;
                } else {
                    f9 = 0.0f;
                }
                rv9Var.l0 = bm.V1(f8, f9, f5);
                rv9Var.m0 = bm.Y1(f5, rv9Var.S, rv9Var.Q);
            }
        }
        int i25 = 0;
        while (i25 < this.g.size()) {
            wu9 wu9Var8 = (wu9) this.g.get(i25);
            if (wu9Var8.T || wu9Var8.U) {
                float V12 = bm.V1(wu9Var8.R, wu9Var8.P, f5);
                boolean z7 = wu9Var8 instanceof dv9;
                if (z7) {
                    V1 = 1.0f;
                } else {
                    if (wu9Var8.U) {
                        f6 = 1.0f;
                    } else {
                        f6 = 0.0f;
                    }
                    if (wu9Var8.T) {
                        f7 = 1.0f;
                    } else {
                        f7 = 0.0f;
                    }
                    V1 = bm.V1(f6, f7, f5);
                }
                if (V1 > 0.0f) {
                    int J3 = wu9Var8.J();
                    if (!z3 || (J3 + V12 > f && V12 < f2)) {
                        canvas3.save();
                        if (z4 && (cv9Var = wu9Var8.O) != null && !z7) {
                            float f28 = -3.4028235E38f;
                            float f29 = Float.MAX_VALUE;
                            for (cv9Var = wu9Var8.O; cv9Var != null; cv9Var = cv9Var.O) {
                                f28 = Math.max(f28, cv9Var.g0);
                                f29 = Math.min(f29, cv9Var.h0);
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
                            wu9Var8.u(canvas2);
                            canvas2.restoreToCount(saveLayerAlpha);
                        } else {
                            canvas2 = canvas3;
                            wu9Var8.u(canvas2);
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
                    wu9 wu9Var = (wu9) arrayList.get(i);
                    if (wu9Var.T) {
                        canvas.save();
                        canvas.translate(0.0f, wu9Var.P);
                        wu9Var.t(canvas, colorFilter);
                        canvas.restore();
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final wu9 j(TL_iv.PageBlock pageBlock, int i, Rect rect, int i2, boolean z) {
        int M;
        int i3;
        int i4;
        wed wedVar;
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
        sv9 sv9Var;
        int i8;
        int i9;
        TextPaint textPaint;
        int i10;
        int i11;
        int i12;
        aw9 aw9Var;
        TL_iv.TL_pageListItemBlocks tL_pageListItemBlocks;
        int M2;
        wu9 wu9Var;
        boolean z5;
        TL_iv.PageBlock pageBlock2;
        aw9 aw9Var2;
        boolean N;
        aw9 aw9Var3 = this;
        Rect rect2 = rect;
        int i13 = rect2.left + rect2.right;
        int i14 = aw9Var3.B;
        if (i13 < i14) {
            boolean z6 = false;
            int i15 = 0;
            if (pageBlock instanceof TL_iv.pageBlockGroup) {
                ArrayList<TL_iv.PageBlock> unwrap = TL_iv.pageBlockGroup.unwrap(((TL_iv.pageBlockGroup) pageBlock).blocks);
                if (unwrap != null) {
                    wu9 wu9Var2 = null;
                    while (i15 < unwrap.size()) {
                        TL_iv.PageBlock pageBlock3 = unwrap.get(i15);
                        if (i15 == 0) {
                            aw9 aw9Var4 = aw9Var3;
                            pageBlock2 = pageBlock3;
                            aw9Var2 = aw9Var4;
                            N = z;
                        } else {
                            aw9 aw9Var5 = aw9Var3;
                            pageBlock2 = pageBlock3;
                            aw9Var2 = aw9Var5;
                            N = N(i15, unwrap);
                        }
                        wu9 j = aw9Var2.j(pageBlock2, i, rect2, i2, N);
                        aw9 aw9Var6 = aw9Var2;
                        if (j != null) {
                            wu9Var2 = j;
                        }
                        i15++;
                        aw9Var3 = aw9Var6;
                        rect2 = rect;
                    }
                    return wu9Var2;
                }
            } else {
                int i16 = i2;
                boolean z7 = pageBlock instanceof TL_iv.pageBlockThinking;
                ArrayList arrayList = aw9Var3.g;
                if (z7) {
                    tv9 tv9Var = new tv9(aw9Var3, new Rect(), i14, aw9Var3.l(pageBlock.text, 0));
                    arrayList.add(tv9Var);
                    return tv9Var;
                } else if (!o.H(pageBlock) && !(pageBlock instanceof TL_iv.pageBlockFooter) && !(pageBlock instanceof TL_iv.pageBlockParagraph)) {
                    if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
                        TL_iv.pageBlockPreformatted pageblockpreformatted = (TL_iv.pageBlockPreformatted) pageBlock;
                        aw9 aw9Var7 = aw9Var3.P;
                        if (aw9Var7 != null) {
                            ArrayList arrayList2 = aw9Var7.g;
                            int size = arrayList2.size();
                            int i17 = 0;
                            while (i17 < size) {
                                Object obj = arrayList2.get(i17);
                                i17++;
                                wu9 wu9Var3 = (wu9) obj;
                                if (kv9.class.isInstance(wu9Var3) && (wu9Var3 instanceof kv9)) {
                                    String str = ((kv9) wu9Var3).q0;
                                    String w = w(pageBlock.text);
                                    if (str != null && str.length() <= w.length() && w.length() > 0) {
                                        z5 = w.startsWith(str);
                                    } else {
                                        z5 = false;
                                    }
                                    if (z5) {
                                        wu9Var = (wu9) kv9.class.cast(wu9Var3);
                                        break;
                                    }
                                }
                            }
                        }
                        wu9Var = null;
                        kv9 kv9Var = new kv9(aw9Var3, rect, aw9Var3.B, pageblockpreformatted, (kv9) wu9Var);
                        kv9Var.G = 2131754040;
                        arrayList.add(kv9Var);
                        return kv9Var;
                    }
                    aw9 aw9Var8 = aw9Var3;
                    boolean z8 = pageBlock instanceof TL_iv.pageBlockList;
                    TextPaint textPaint2 = aw9Var8.x;
                    if (z8) {
                        TL_iv.pageBlockList pageblocklist = (TL_iv.pageBlockList) pageBlock;
                        int i18 = i + 1;
                        textPaint2.setTextSize(bm.M(hqa.T0));
                        int M3 = bm.M(16.0f);
                        for (int i19 = 0; i19 < pageblocklist.items.size(); i19++) {
                            if (pageblocklist.items.get(i19).checkbox) {
                                M2 = bm.M(26.0f);
                            } else {
                                M2 = bm.M(16.0f);
                            }
                            M3 = Math.max(M3, M2);
                        }
                        Rect rect3 = new Rect(rect);
                        if (aw9Var8.H()) {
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
                                qv9 qv9Var = new qv9(aw9Var8, new Rect(rect3), i14, aw9Var8.l(tL_pageListItemText.text, i16));
                                qv9Var.n = M3;
                                if (tL_pageListItemText.checkbox) {
                                    qv9Var.c0(tL_pageListItemText, tL_pageListItemText.checked);
                                } else {
                                    qv9Var.d0("•◦▪".charAt(i % 3) + "");
                                }
                                boolean z9 = tL_pageListItemText.checkbox;
                                boolean z10 = tL_pageListItemText.checked;
                                qv9Var.w = i18;
                                qv9Var.x = z6;
                                qv9Var.y = z9;
                                qv9Var.E = z10;
                                arrayList.add(qv9Var);
                            } else if (pageListItem instanceof TL_iv.TL_pageListItemBlocks) {
                                TL_iv.TL_pageListItemBlocks tL_pageListItemBlocks2 = (TL_iv.TL_pageListItemBlocks) pageListItem;
                                if (!tL_pageListItemBlocks2.blocks.isEmpty()) {
                                    boolean z11 = z6;
                                    boolean z12 = z11 ? 1 : 0;
                                    int i21 = z11;
                                    while (i21 < tL_pageListItemBlocks2.blocks.size()) {
                                        String str3 = str2;
                                        int i22 = i21;
                                        wu9 j2 = j(tL_pageListItemBlocks2.blocks.get(i21), i18, new Rect(rect3), i16, N(i21, tL_pageListItemBlocks2.blocks));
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
                                        aw9Var8 = this;
                                        tL_pageListItemBlocks2 = tL_pageListItemBlocks;
                                        str2 = str3;
                                        z12 = z12;
                                    }
                                    i12 = i18;
                                    aw9Var = aw9Var8;
                                    int size2 = arrayList.size();
                                    for (int size3 = arrayList.size(); size3 < size2; size3++) {
                                        wu9 wu9Var4 = (wu9) arrayList.get(size3);
                                        if (wu9Var4.w == 0) {
                                            wu9Var4.w = i12;
                                            wu9Var4.x = false;
                                        }
                                    }
                                    i20++;
                                    aw9Var8 = aw9Var;
                                    z6 = false;
                                    i18 = i12;
                                }
                            }
                            i12 = i18;
                            aw9Var = aw9Var8;
                            i20++;
                            aw9Var8 = aw9Var;
                            z6 = false;
                            i18 = i12;
                        }
                    } else {
                        aw9 aw9Var9 = aw9Var8;
                        boolean z15 = true;
                        if (pageBlock instanceof TL_iv.pageBlockOrderedList) {
                            TL_iv.pageBlockOrderedList pageblockorderedlist = (TL_iv.pageBlockOrderedList) pageBlock;
                            int i24 = i + 1;
                            textPaint2.setTextSize(bm.M(hqa.T0));
                            new TextPaint(textPaint2).setTypeface(bm.o());
                            int M4 = bm.M(16.0f);
                            for (int i25 = 0; i25 < pageblockorderedlist.items.size(); i25++) {
                                TL_iv.PageListOrderedItem pageListOrderedItem = pageblockorderedlist.items.get(i25);
                                String M5 = M(pageblockorderedlist, pageListOrderedItem, i25);
                                if (pageListOrderedItem.checkbox) {
                                    i11 = bm.M(26.0f);
                                } else {
                                    i11 = 0;
                                }
                                M4 = Math.max(M4, bm.M(8.0f) + ((int) Math.ceil(textPaint.measureText(M5))) + i11);
                            }
                            Rect rect4 = new Rect(rect);
                            if (aw9Var9.H()) {
                                rect4.right += M4;
                            } else {
                                rect4.left += M4;
                            }
                            int i26 = 0;
                            while (i26 < pageblockorderedlist.items.size()) {
                                TL_iv.PageListOrderedItem pageListOrderedItem2 = pageblockorderedlist.items.get(i26);
                                if (pageListOrderedItem2 instanceof TL_iv.TL_pageListOrderedItemText) {
                                    TL_iv.TL_pageListOrderedItemText tL_pageListOrderedItemText = (TL_iv.TL_pageListOrderedItemText) pageListOrderedItem2;
                                    qv9 qv9Var2 = new qv9(aw9Var9, new Rect(rect4), i14, aw9Var9.l(tL_pageListOrderedItemText.text, i16));
                                    qv9Var2.n = M4;
                                    qv9Var2.d0(M(pageblockorderedlist, tL_pageListOrderedItemText, i26));
                                    if (tL_pageListOrderedItemText.checkbox) {
                                        qv9Var2.c0(tL_pageListOrderedItemText, tL_pageListOrderedItemText.checked);
                                    }
                                    boolean z16 = tL_pageListOrderedItemText.checkbox;
                                    boolean z17 = tL_pageListOrderedItemText.checked;
                                    qv9Var2.w = i24;
                                    qv9Var2.x = z15;
                                    qv9Var2.y = z16;
                                    qv9Var2.E = z17;
                                    arrayList.add(qv9Var2);
                                } else if (pageListOrderedItem2 instanceof TL_iv.TL_pageListOrderedItemBlocks) {
                                    TL_iv.TL_pageListOrderedItemBlocks tL_pageListOrderedItemBlocks = (TL_iv.TL_pageListOrderedItemBlocks) pageListOrderedItem2;
                                    if (!tL_pageListOrderedItemBlocks.blocks.isEmpty()) {
                                        boolean z18 = false;
                                        int i27 = 0;
                                        while (i27 < tL_pageListOrderedItemBlocks.blocks.size()) {
                                            aw9 aw9Var10 = aw9Var9;
                                            int i28 = i24;
                                            wu9 j3 = aw9Var10.j(tL_pageListOrderedItemBlocks.blocks.get(i27), i28, new Rect(rect4), i16, N(i27, tL_pageListOrderedItemBlocks.blocks));
                                            aw9Var9 = aw9Var10;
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
                                            wu9 wu9Var5 = (wu9) arrayList.get(size5);
                                            if (wu9Var5.w == 0) {
                                                wu9Var5.w = i24;
                                                wu9Var5.x = true;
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
                        ArrayList arrayList3 = aw9Var9.h;
                        if (z21) {
                            int i31 = rect.left;
                            int size6 = arrayList.size();
                            TL_iv.pageBlockBlockquote pageblockblockquote2 = (TL_iv.pageBlockBlockquote) pageBlock;
                            SpannableStringBuilder l = aw9Var9.l(pageBlock.text, Q(i30, q(pageBlock)));
                            TL_iv.RichText richText = pageblockblockquote2.caption;
                            if (richText != null && !TextUtils.isEmpty(w(richText))) {
                                spannableStringBuilder2 = aw9Var9.l(pageblockblockquote2.caption, Q(i30, 11));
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
                                ?? rv9Var = new rv9(aw9Var9, new Rect(bm.M(12.0f) + rect.left, bm.M(4.0f) + rect.top, bm.M(20.0f) + rect.right, bm.M(4.0f) + rect.bottom), aw9Var9.B, pageblockblockquote2, spannableStringBuilder3);
                                pageblockblockquote = pageblockblockquote2;
                                rv9Var.e0 = i32;
                                rv9Var.k0(bm.M(8.0f), bm.M(8.0f));
                                sv9Var = rv9Var;
                            } else {
                                pageblockblockquote = pageblockblockquote2;
                                sv9Var = new sv9(aw9Var9, new Rect(bm.M(12.0f) + rect.left, bm.M(12.0f) + rect.top, bm.M(12.0f) + rect.right, bm.M(14.0f) + rect.bottom), aw9Var9.B, l, spannableStringBuilder2, Layout.Alignment.ALIGN_NORMAL);
                            }
                            sv9Var.G = 2131753981;
                            arrayList.add(sv9Var);
                            int size7 = arrayList.size() - 1;
                            int M6 = bm.M(8.0f);
                            if (pageblockblockquote.collapsed) {
                                i8 = bm.M(8.0f);
                            } else {
                                i8 = 0;
                            }
                            arrayList3.add(new tu9(size6, size7, i31, i, M6, i8));
                            return sv9Var;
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
                                int M7 = bm.M(12.0f) + rect.left;
                                int i36 = rect.top;
                                if (z3) {
                                    i6 = bm.M(4.0f);
                                } else {
                                    i6 = 0;
                                }
                                int i37 = i36 + i6;
                                int M8 = bm.M(12.0f) + rect.right;
                                ArrayList arrayList5 = arrayList4;
                                int i38 = rect.bottom;
                                if (z4 && !z2) {
                                    i7 = bm.M(4.0f);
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
                                ((wu9) arrayList6.get(size8)).F = 2131753981;
                            }
                            if (z2) {
                                qv9 qv9Var3 = new qv9(this, new Rect(bm.M(12.0f) + rect.left, rect.top, bm.M(12.0f) + rect.right, bm.M(f3) + rect.bottom), i14, new SpannableStringBuilder(l(pageblockblockquoteblocks.caption, Q(i39, 11))));
                                qv9Var3.e0 = 0;
                                qv9Var3.k0(bm.M(2.0f), 0);
                                arrayList6.add(qv9Var3);
                            }
                            arrayList3.add(new tu9(size8, arrayList6.size() - 1, i33, i, 0, 0));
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
                            sv9 sv9Var2 = new sv9(this, new Rect(bm.M(30.0f) + rect.left, bm.M(16.0f) + rect.top, bm.M(30.0f) + rect.right, bm.M(16.0f) + rect.bottom), this.B, l2, spannableStringBuilder, Layout.Alignment.ALIGN_CENTER);
                            sv9Var2.G = 2131753982;
                            arrayList4.add(sv9Var2);
                            return sv9Var2;
                        } else if (pageBlock instanceof TL_iv.pageBlockButtonRow) {
                            yu9 yu9Var = new yu9(this, rect, i14, (TL_iv.pageBlockButtonRow) pageBlock);
                            yu9Var.G = 2131754867;
                            arrayList4.add(yu9Var);
                            return yu9Var;
                        } else if (pageBlock instanceof TL_iv.pageBlockTable) {
                            try {
                                pv9 pv9Var = new pv9(this, rect, i14, (TL_iv.pageBlockTable) pageBlock);
                                pv9Var.G = 2131754850;
                                arrayList4.add(pv9Var);
                                return pv9Var;
                            } catch (IllegalArgumentException unused) {
                                return null;
                            }
                        } else if (pageBlock instanceof TL_iv.pageBlockMath) {
                            hv9 hv9Var = new hv9(this, rect, i14, (TL_iv.pageBlockMath) pageBlock);
                            arrayList4.add(hv9Var);
                            return hv9Var;
                        } else if (pageBlock instanceof TL_iv.pageBlockDivider) {
                            ev9 ev9Var = new ev9(this, rect, i14);
                            arrayList4.add(ev9Var);
                            return ev9Var;
                        } else if (pageBlock instanceof TL_iv.pageBlockPhoto) {
                            TL_iv.pageBlockPhoto pageblockphoto = (TL_iv.pageBlockPhoto) pageBlock;
                            jv9 jv9Var = new jv9(this, rect, this.B, pageblockphoto, arrayList4.isEmpty());
                            arrayList4.add(jv9Var);
                            k(pageblockphoto.caption, rect, i30);
                            return jv9Var;
                        } else if (pageBlock instanceof TL_iv.pageBlockVideo) {
                            TL_iv.pageBlockVideo pageblockvideo = (TL_iv.pageBlockVideo) pageBlock;
                            vv9 vv9Var = new vv9(this, rect, this.B, pageblockvideo, arrayList4.isEmpty());
                            arrayList4.add(vv9Var);
                            k(pageblockvideo.caption, rect, i30);
                            return vv9Var;
                        } else if (pageBlock instanceof TL_iv.pageBlockCollage) {
                            TL_iv.pageBlockCollage pageblockcollage = (TL_iv.pageBlockCollage) pageBlock;
                            bv9 bv9Var = new bv9(this, rect, this.B, pageblockcollage, arrayList4.isEmpty());
                            arrayList4.add(bv9Var);
                            k(pageblockcollage.caption, rect, i30);
                            return bv9Var;
                        } else if (pageBlock instanceof TL_iv.pageBlockSlideshow) {
                            TL_iv.pageBlockSlideshow pageblockslideshow = (TL_iv.pageBlockSlideshow) pageBlock;
                            nv9 nv9Var = new nv9(this, rect, this.B, pageblockslideshow, arrayList4.isEmpty());
                            arrayList4.add(nv9Var);
                            k(pageblockslideshow.caption, rect, i30);
                            return nv9Var;
                        } else if (pageBlock instanceof TL_iv.pageBlockMap) {
                            TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) pageBlock;
                            gv9 gv9Var = new gv9(this, rect, i14, pageblockmap);
                            arrayList4.add(gv9Var);
                            k(pageblockmap.caption, rect, i30);
                            return gv9Var;
                        } else if (pageBlock instanceof TL_iv.pageBlockAudio) {
                            TL_iv.pageBlockAudio pageblockaudio = (TL_iv.pageBlockAudio) pageBlock;
                            HashMap hashMap = this.m;
                            if (((fc7) hashMap.get(pageblockaudio)) == null && (s = s(pageblockaudio.audio_id)) != null) {
                                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                tL_message.out = true;
                                int i40 = -Long.valueOf(pageblockaudio.audio_id).hashCode();
                                pageblockaudio.mid = i40;
                                tL_message.id = i40;
                                fc7 fc7Var = this.b;
                                tL_message.realId = fc7Var.P1();
                                tL_message.dialog_id = fc7.E0(fc7Var.k);
                                TLRPC.Peer peer = fc7Var.k.peer_id;
                                tL_message.peer_id = peer;
                                int i41 = this.a;
                                if (peer == null) {
                                    TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                    tL_message.peer_id = tL_peerUser;
                                    tL_peerUser.user_id = znc.h(i41).e();
                                }
                                TLRPC.TL_peerUser tL_peerUser2 = new TLRPC.TL_peerUser();
                                tL_message.from_id = tL_peerUser2;
                                tL_peerUser2.user_id = znc.h(i41).e();
                                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                tL_message.message = "";
                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                tL_message.media = tL_messageMediaDocument;
                                tL_messageMediaDocument.flags |= 3;
                                tL_messageMediaDocument.document = s;
                                tL_message.flags |= 768;
                                fc7 fc7Var2 = new fc7(i41, tL_message, false, true);
                                this.l.add(fc7Var2);
                                hashMap.put(pageblockaudio, fc7Var2);
                            }
                            vu9 vu9Var = new vu9(this, rect, i14, pageblockaudio);
                            arrayList4.add(vu9Var);
                            k(pageblockaudio.caption, rect, i30);
                            return vu9Var;
                        } else if (pageBlock instanceof TL_iv.pageBlockDocument) {
                            TL_iv.pageBlockDocument pageblockdocument = (TL_iv.pageBlockDocument) pageBlock;
                            fv9 fv9Var = new fv9(this, rect, i14, pageblockdocument);
                            arrayList4.add(fv9Var);
                            k(pageblockdocument.caption, rect, i30);
                            return fv9Var;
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
                                AtomicInteger atomicInteger = hx9.v0;
                                if (pageblockembed.html != null && zed.m(pageblockembed.url)) {
                                    if (zed.m(pageblockembed.url)) {
                                        String str5 = pageblockembed.url;
                                        int k0 = i14 + (hx9.k0() << 1);
                                        if (zed.m(str5)) {
                                            wedVar = (wed) zed.a.get(str5);
                                        } else {
                                            wedVar = null;
                                        }
                                        if (wedVar != null && (i5 = wedVar.e) != 0) {
                                            k0 = Math.min(k0, bm.M(Math.max(200, i5)));
                                        }
                                        i14 = k0 - (hx9.k0() << 1);
                                    }
                                    hx9 hx9Var = new hx9(this, rect, i14, pageblockembed, arrayList4.isEmpty());
                                    arrayList4.add(hx9Var);
                                    k(pageblockembed.caption, rect, i30);
                                    return hx9Var;
                                }
                            }
                            if (pageBlock instanceof TL_iv.pageBlockUnsupported) {
                                if (q7e.a(i30, 9)) {
                                    i4 = bm.M(6.0f);
                                } else if (i > 0) {
                                    i4 = bm.M(4.0f);
                                } else {
                                    i4 = 0;
                                }
                                uv9 uv9Var = new uv9(this, new Rect((rect.left + i4) - bm.M(7.0f), Math.max(bm.M(14.0f), rect.top), (rect.right + i4) - bm.M(7.0f), Math.max(bm.M(14.0f), rect.bottom)), this.B, arrayList4.size(), i);
                                this.e.add(uv9Var);
                                if (i == 0) {
                                    this.f.add(uv9Var);
                                }
                                arrayList4.add(uv9Var);
                                return uv9Var;
                            } else if (pageBlock instanceof TL_iv.pageBlockDetails) {
                                TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) pageBlock;
                                cv9 cv9Var = new cv9(this, rect, this.B, pageblockdetails, l(pageblockdetails.title, i30 & (-17)));
                                arrayList4.add(cv9Var);
                                for (int i42 = 0; i42 < pageblockdetails.blocks.size(); i42++) {
                                    j(pageblockdetails.blocks.get(i42), i + 1, rect, i30, N(i42, pageblockdetails.blocks));
                                }
                                arrayList4.add(new dv9(this, new Rect(rect.left, 0, rect.right, 0), i14));
                                for (int size9 = arrayList4.size(); size9 < arrayList4.size(); size9++) {
                                    wu9 wu9Var6 = (wu9) arrayList4.get(size9);
                                    if (wu9Var6.O == null) {
                                        wu9Var6.O = cv9Var;
                                    }
                                }
                                return cv9Var;
                            } else {
                                boolean z22 = l21.a;
                                return null;
                            }
                        }
                    }
                } else {
                    boolean H = o.H(pageBlock);
                    qv9 qv9Var4 = new qv9(aw9Var3, rect, i14, aw9Var3.l(pageBlock.text, Q(i16, q(pageBlock))));
                    if (H) {
                        qv9Var4.k0(bm.M(10.0f), bm.M(6.0f));
                    } else if (pageBlock instanceof TL_iv.pageBlockParagraph) {
                        if (z) {
                            M = 0;
                        } else {
                            M = bm.M(6.0f);
                        }
                        qv9Var4.k0(M, bm.M(6.0f));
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
                    qv9Var4.G = i3;
                    arrayList.add(qv9Var4);
                    return qv9Var4;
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
            this.g.add(new av9(this, new Rect(rect.left, bm.M(6.0f) + rect.top, rect.right, rect.bottom), this.B, spannableStringBuilder, spannableStringBuilder2));
        }
    }

    public final SpannableStringBuilder l(TL_iv.RichText richText, int i) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (i == 0) {
            m(richText, spannableStringBuilder, 0);
        } else {
            n(richText, spannableStringBuilder, i, new xv9(this, i, false));
        }
        if (richText != null && spannableStringBuilder.length() > 0) {
            spannableStringBuilder.setSpan(new uu9(richText, i), 0, spannableStringBuilder.length(), 33);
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
                    boolean j = fx9.j(textdiff.text);
                    boolean j2 = fx9.j(textdiff.old_text);
                    if (j) {
                        if (!j2) {
                            n(textdiff.old_text, spannableStringBuilder, i, new hzb(y(8192), 0));
                        }
                    } else {
                        TL_iv.RichText richText2 = textdiff.text;
                        if (j2) {
                            n(richText2, spannableStringBuilder, i, new hzb(y(4096), 0));
                        } else {
                            n(richText2, spannableStringBuilder, i, new n1b());
                        }
                    }
                } else if (richText instanceof TL_iv.textBold) {
                    int i2 = i | 16;
                    n(richText.text, spannableStringBuilder, i2, new xv9(this, i2, false));
                } else if (richText instanceof TL_iv.textItalic) {
                    int i3 = i | 32;
                    n(richText.text, spannableStringBuilder, i3, new xv9(this, i3, false));
                } else if (richText instanceof TL_iv.textUnderline) {
                    int i4 = i | 64;
                    n(richText.text, spannableStringBuilder, i4, new xv9(this, i4, false));
                } else if (richText instanceof TL_iv.textStrike) {
                    int i5 = i | 128;
                    n(richText.text, spannableStringBuilder, i5, new xv9(this, i5, false));
                } else if (richText instanceof TL_iv.textFixed) {
                    int i6 = i | 256;
                    n(richText.text, spannableStringBuilder, i6, new xv9(this, i6, false));
                } else if (richText instanceof TL_iv.textUrl) {
                    n(richText.text, spannableStringBuilder, i, new elc(((TL_iv.textUrl) richText).url, y(1024)));
                } else if (richText instanceof TL_iv.textEmail) {
                    TL_iv.RichText richText3 = richText.text;
                    n(richText3, spannableStringBuilder, i, new elc("mailto:" + ((TL_iv.textEmail) richText).email, y(1024)));
                } else if (richText instanceof TL_iv.textConcat) {
                    for (int i7 = 0; i7 < richText.texts.size(); i7++) {
                        m(richText.texts.get(i7), spannableStringBuilder, i);
                    }
                } else if (richText instanceof TL_iv.textSubscript) {
                    int i8 = i | 2048;
                    n(richText.text, spannableStringBuilder, i8, new xv9(this, i8, false));
                } else if (richText instanceof TL_iv.textSuperscript) {
                    int i9 = i | 4096;
                    n(richText.text, spannableStringBuilder, i9, new xv9(this, i9, false));
                } else if (richText instanceof TL_iv.textMarked) {
                    int i10 = i | 8192;
                    n(richText.text, spannableStringBuilder, i10, new xv9(this, i10, false));
                } else if (richText instanceof TL_iv.textPhone) {
                    TL_iv.textPhone textphone = (TL_iv.textPhone) richText;
                    String i11 = mh8.i(textphone.phone, false);
                    if (textphone.phone.startsWith("+")) {
                        i11 = o40.j("+", i11);
                    }
                    n(richText.text, spannableStringBuilder, i, new elc(o40.j("tel:", i11), y(1024)));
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
                    n(richText4, spannableStringBuilder, i, new za7((byte) 3));
                } else {
                    int i12 = 4;
                    if (richText instanceof TL_iv.textMath) {
                        TL_iv.textMath textmath = (TL_iv.textMath) richText;
                        if (textmath.bitmap == null && !textmath.tried) {
                            textmath.tried = true;
                            s66 a = s66.a(textmath.source, bm.M(this.M + 4), true);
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
                            spannableStringBuilder.setSpan(new ayb(null, textmath.bitmap, textmath.w, textmath.h, p0c.u0(p0c.A6, this.D), textmath.depth), length2, length3, 33);
                            String str3 = textmath.source;
                            if (str3 != null && !str3.isEmpty()) {
                                spannableStringBuilder.setSpan(new vyb(textmath.source), length2, length3, 33);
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
                            boolean a2 = q7e.a(i, 13);
                            int i13 = i & 15;
                            if (i13 >= 1 && i13 <= 6) {
                                TextPaint textPaint = new TextPaint(this.w);
                                new xv9(this, i, true).a(textPaint);
                                size = new bn(textcustomemoji.document_id, 0.85f, textPaint.getFontMetricsInt());
                            } else {
                                long j3 = textcustomemoji.document_id;
                                if (a2) {
                                    f = 1.0f;
                                }
                                bn bnVar = new bn(j3, f, (Paint.FontMetricsInt) null);
                                int i14 = this.M + 4;
                                if (a2) {
                                    i12 = -2;
                                }
                                size = bnVar.setSize(bm.M(i14 + i12));
                            }
                            spannableStringBuilder.setSpan(size, length4, length5, 33);
                        } else if (richText instanceof TL_iv.textSpoiler) {
                            n(richText.text, spannableStringBuilder, i, new hzb(y(256), 0));
                        } else if (richText instanceof TL_iv.textMention) {
                            TLRPC.TL_messageEntityMention tL_messageEntityMention = new TLRPC.TL_messageEntityMention();
                            ?? obj = new Object();
                            obj.d = tL_messageEntityMention;
                            n(richText.text, spannableStringBuilder, i, new clc(w(richText), (gzb) obj));
                        } else if (richText instanceof TL_iv.textHashtag) {
                            TLRPC.TL_messageEntityHashtag tL_messageEntityHashtag = new TLRPC.TL_messageEntityHashtag();
                            ?? obj2 = new Object();
                            obj2.d = tL_messageEntityHashtag;
                            n(richText.text, spannableStringBuilder, i, new clc(w(richText), (gzb) obj2));
                        } else if (richText instanceof TL_iv.textBotCommand) {
                            n(richText.text, spannableStringBuilder, i, new zkc(w(richText), D() ? 1 : 0, null));
                        } else if (richText instanceof TL_iv.textCashtag) {
                            TLRPC.TL_messageEntityCashtag tL_messageEntityCashtag = new TLRPC.TL_messageEntityCashtag();
                            ?? obj3 = new Object();
                            obj3.d = tL_messageEntityCashtag;
                            n(richText.text, spannableStringBuilder, i, new clc(w(richText), (gzb) obj3));
                        } else if (richText instanceof TL_iv.textAutoUrl) {
                            n(richText.text, spannableStringBuilder, i, new elc(w(richText), y(1024)));
                        } else if (richText instanceof TL_iv.textAutoEmail) {
                            n(richText.text, spannableStringBuilder, i, new elc("mailto:".concat(w(richText)), y(1024)));
                        } else if (richText instanceof TL_iv.textAutoPhone) {
                            String w = w(richText);
                            String i15 = mh8.i(w, false);
                            if (w.startsWith("+")) {
                                i15 = o40.j("+", i15);
                            }
                            n(richText.text, spannableStringBuilder, i, new elc(o40.j("tel:", i15), y(1024)));
                        } else if (richText instanceof TL_iv.textTonAddress) {
                            n(richText.text, spannableStringBuilder, i, new clc("tonaddress:".concat(w(richText)), (gzb) null));
                        } else if (richText instanceof TL_iv.textBankCard) {
                            n(richText.text, spannableStringBuilder, i, new clc("card:".concat(w(richText)), (gzb) null));
                        } else if (richText instanceof TL_iv.textMentionName) {
                            n(richText.text, spannableStringBuilder, i, new flc(String.valueOf(((TL_iv.textMentionName) richText).user_id), D() ? 1 : 0, null));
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
                            xv9 xv9Var = new xv9(this, i16, false);
                            ls4 ls4Var = new ls4(w(richText), null, tL_messageEntityFormattedDate);
                            int length6 = spannableStringBuilder.length();
                            m(richText5, spannableStringBuilder, i16);
                            if (spannableStringBuilder.length() > length6) {
                                T(xv9Var, spannableStringBuilder, length6, spannableStringBuilder.length());
                                T(ls4Var, spannableStringBuilder, length6, spannableStringBuilder.length());
                            }
                        } else if (richText instanceof TL_iv.textButton) {
                            int length7 = spannableStringBuilder.length();
                            spannableStringBuilder.append("*");
                            zu9 zu9Var = new zu9(this, this.B, (TL_iv.textButton) richText, null);
                            zu9Var.d = 1.2f;
                            spannableStringBuilder.setSpan(zu9Var, length7, spannableStringBuilder.length(), 33);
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
            ((wu9) arrayList.get(i)).q(arrayList2);
        }
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            ((jq7) arrayList2.get(i2)).getClass();
        }
        return arrayList2;
    }

    public final int r(int i, fe2 fe2Var) {
        int J;
        ArrayList arrayList = this.g;
        if (i >= 0 && i < arrayList.size() && fe2Var != null && (this.s || this.u)) {
            float max = Math.max(0.0f, Math.min(1.0f, fe2Var.L1));
            wu9 wu9Var = (wu9) arrayList.get(i);
            return Math.round(bm.V1(wu9Var.R, wu9Var.P, max));
        }
        int i2 = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            wu9 wu9Var2 = (wu9) arrayList.get(i3);
            boolean T = wu9Var2.T();
            if (i3 == i) {
                return i2;
            }
            if (T) {
                if (fe2Var != null && (this.s || this.u)) {
                    J = bm.Y1(Math.max(0.0f, Math.min(1.0f, fe2Var.L1)), wu9Var2.S, wu9Var2.Q);
                } else {
                    J = wu9Var2.J();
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
        if (this.d && this.A > bm.M(900.0f)) {
            return bm.M(950.0f);
        }
        int i2 = this.A;
        if (this.d) {
            i = bm.M(50.0f);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aw9.v(int, int):java.lang.String");
    }

    public aw9(fc7 fc7Var, int i, aw9 aw9Var) {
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
        this.y = new yl9(null);
        this.z = new ue3((byte) 9);
        this.K = new RectF();
        this.b = fc7Var;
        this.B = i;
        this.a = fc7Var.K1;
        I(aw9Var);
    }
}
