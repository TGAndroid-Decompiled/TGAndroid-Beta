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
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.o;
public final class pn9 {
    public int A;
    public final int B;
    public int C;
    public kqb D;
    public ec2 E;
    public yb2 F;
    public w41 G;
    public Paint H;
    public enb I;
    public zb6 J;
    public final RectF K;
    public boolean L;
    public int M;
    public float N;
    public boolean O;
    public pn9 P;
    public View Q;
    public yra R;
    public int S;
    public int T;
    public lm U;
    public float V;
    public lm9 W;
    public int X;
    public IdentityHashMap Y;
    public final int a;
    public final y57 b;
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
    public ek7 r;
    public boolean s;
    public float t;
    public boolean u;
    public boolean v;
    public final TextPaint w;
    public final TextPaint x;
    public final id9 y;
    public final zm3 z;

    public pn9(int i, int i2, kqb kqbVar) {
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
        this.y = new id9(null);
        this.z = new zm3((byte) 7);
        this.K = new RectF();
        this.b = null;
        this.a = i;
        this.B = i2;
        this.D = kqbVar;
        int i3 = kha.S0;
        this.M = i3;
        this.N = gl.p;
        textPaint.setTextSize(gl.M(i3));
        textPaint2.setTextSize(gl.M(this.M));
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
            return me4.o(str, ".");
        } else if (TLObject.hasFlag(pageListOrderedItem.flags, 8)) {
            return ck9.l(new StringBuilder(), pageListOrderedItem.value, ".");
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

    public static boolean N(int i, List list) {
        if (i > 0 && (list.get(i - 1) instanceof TL_iv.pageBlockParagraph)) {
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
            arrayList.add((im9) arrayList2.get(arrayList.size()));
        }
    }

    public static SpannableStringBuilder Z(CharSequence charSequence) {
        mn9[] mn9VarArr;
        int i;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        for (mn9 mn9Var : (mn9[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), mn9.class)) {
            int spanStart = spannableStringBuilder.getSpanStart(mn9Var);
            int spanEnd = spannableStringBuilder.getSpanEnd(mn9Var);
            if (spanEnd > spanStart) {
                int i2 = mn9Var.b;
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
                    spannableStringBuilder.setSpan(new ipb(obj, 0), spanStart, spanEnd, 33);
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
            el9.g(sb2, Z);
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
            if (((Boolean) me4.l(1, arrayList)).booleanValue()) {
                str = "</ol>";
            } else {
                str = "</ul>";
            }
            sb.append(str);
        }
    }

    public static defpackage.q57[] e(float[] r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pn9.e(float[]):q57[]");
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
            if (!uo9.j(textdiff.text)) {
                x(textdiff.text, sb);
            } else if (!uo9.j(textdiff.old_text)) {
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

    public static hpb y(int i) {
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
        ec2 ec2Var = this.E;
        if (ec2Var != null && ec2Var.hb > 0) {
            return true;
        }
        return false;
    }

    public final boolean B() {
        cm cmVar;
        if (E()) {
            int i = 0;
            while (true) {
                ArrayList arrayList = this.n;
                if (i >= arrayList.size()) {
                    break;
                }
                apb apbVar = (apb) arrayList.get(i);
                if ((apbVar instanceof on9) && (cmVar = ((on9) apbVar).F) != null && !cmVar.a.isEmpty()) {
                    return true;
                }
                i++;
            }
        }
        return false;
    }

    public final boolean C() {
        y57 y57Var = this.b;
        if (y57Var != null && y57Var.P2() && !y57Var.O3()) {
            return true;
        }
        return false;
    }

    public final boolean D() {
        y57 y57Var = this.b;
        if (y57Var != null && y57Var.O3()) {
            return true;
        }
        return false;
    }

    public final boolean E() {
        ek7 ek7Var = this.r;
        if (ek7Var != null && ek7Var.h) {
            return false;
        }
        return true;
    }

    public final boolean F() {
        ec2 ec2Var = this.E;
        if (ec2Var != null && ec2Var.L2()) {
            return true;
        }
        return false;
    }

    public final boolean G() {
        apb[] K;
        lm9 lm9Var = this.W;
        if (lm9Var != null && (K = lm9Var.K()) != null) {
            for (apb apbVar : K) {
                if (apbVar instanceof on9) {
                    on9 on9Var = (on9) apbVar;
                    if (on9Var.N != null || on9Var.R != null) {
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

    public final void I(pn9 pn9Var) {
        boolean z;
        boolean z2;
        float f;
        boolean z3;
        int i;
        int i2;
        this.A = 0;
        this.C = 0;
        View view = this.Q;
        ArrayList arrayList = this.g;
        if (view != null) {
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                lm9 lm9Var = (lm9) arrayList.get(i3);
                View view2 = lm9Var.W;
                if (view2 != null && view2 == view) {
                    lm9Var.U();
                    CheckBoxBase checkBoxBase = lm9Var.r;
                    if (checkBoxBase != null) {
                        checkBoxBase.l = false;
                    }
                    lm9Var.W = null;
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
        this.M = kha.S0;
        this.N = gl.p;
        this.w.setTextSize(gl.M(kha.S0));
        this.x.setTextSize(gl.M(kha.S0));
        this.d = false;
        this.c = null;
        y57 y57Var = this.b;
        if (y57Var != null && y57Var.k != null && y57Var.E0() != null) {
            TL_iv.RichMessage E0 = y57Var.E0();
            this.c = E0;
            this.d = E0.part;
            this.P = pn9Var;
            int i4 = 0;
            while (i4 < this.c.blocks.size()) {
                TL_iv.PageBlock pageBlock = this.c.blocks.get(i4);
                pn9 pn9Var2 = this;
                lm9 j = pn9Var2.j(pageBlock, 0, new Rect(), 0, N(i4, this.c.blocks));
                if ((j instanceof fn9) && (((z3 = pageBlock instanceof TL_iv.pageBlockParagraph)) || o.H(pageBlock))) {
                    fn9 fn9Var = (fn9) j;
                    if (i4 == 0 && z3) {
                        i = 0;
                    } else {
                        i = fn9Var.a0;
                    }
                    if (i4 == pn9Var2.c.blocks.size() - 1) {
                        i2 = 0;
                    } else {
                        i2 = fn9Var.b0;
                    }
                    fn9Var.i0(i, i2);
                }
                i4++;
                this = pn9Var2;
            }
            pn9 pn9Var3 = this;
            for (int i5 = 0; i5 < arrayList.size(); i5++) {
                lm9 lm9Var2 = (lm9) arrayList.get(i5);
                if ((lm9Var2 instanceof fn9) && lm9Var2.w > 0) {
                    if (i5 > 0 && ((lm9) arrayList.get(i5 - 1)).w > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    int i6 = i5 + 1;
                    if (i6 < arrayList.size() && ((lm9) arrayList.get(i6)).w > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    fn9 fn9Var2 = (fn9) lm9Var2;
                    float f2 = 6.0f;
                    if (z) {
                        f = 3.0f;
                    } else {
                        f = 6.0f;
                    }
                    int M = gl.M(f);
                    if (z2) {
                        f2 = 3.0f;
                    }
                    fn9Var2.i0(M, gl.M(f2));
                }
            }
            pn9Var3.P = null;
            if (pn9Var3.r != null) {
                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                    ((lm9) arrayList.get(i7)).L = pn9Var3.r;
                }
                pn9Var3.r.k(pn9Var3.p());
            }
            if (view != null) {
                for (int i8 = 0; i8 < arrayList.size(); i8++) {
                    ((lm9) arrayList.get(i8)).m(view);
                }
            }
            pn9Var3.P();
            pn9Var3.W();
        }
    }

    public final boolean K(TL_iv.RichMessage richMessage, int i) {
        if (this.c == richMessage && this.M == kha.S0 && Math.abs(this.N - gl.p) <= 0.1f && i == this.B) {
            return false;
        }
        return true;
    }

    public final boolean L(android.view.MotionEvent r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pn9.L(android.view.MotionEvent):boolean");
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
                im9 im9Var = (im9) obj;
                if (i >= im9Var.a && i <= im9Var.b) {
                    arrayList.add(im9Var);
                }
            }
            Collections.sort(arrayList, new sn7((byte) 16));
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
            this.C = Math.max(this.C, ((lm9) arrayList.get(i)).J());
            i++;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            lm9 lm9Var = (lm9) arrayList.get(i2);
            if (lm9Var instanceof en9) {
                en9 en9Var = (en9) lm9Var;
                int i3 = this.C;
                int i4 = en9Var.f0;
                int i5 = en9Var.e0;
                Rect rect = en9Var.b;
                int max = Math.max(i4, Math.min(i5, Math.max(0, (i3 - rect.left) - rect.right)));
                en9Var.g0 = max;
                olb olbVar = en9Var.Y;
                olbVar.setRenderWidth(max);
                en9Var.h0 = olbVar.getRenderHeight();
            }
        }
        StringBuilder sb = new StringBuilder();
        int i6 = 0;
        for (int i7 = 0; i7 < arrayList.size(); i7++) {
            lm9 lm9Var2 = (lm9) arrayList.get(i7);
            boolean R = lm9Var2.R();
            lm9Var2.N = i6;
            lm9Var2.O = 0;
            lm9Var2.R = R;
            Rect rect2 = lm9Var2.b;
            lm9Var2.Y(rect2.left, rect2.top + i6, i7);
            if (R) {
                apb[] K = lm9Var2.K();
                if (K != null) {
                    for (apb apbVar : K) {
                        if (apbVar != null && apbVar.a() != null) {
                            if (sb.length() > 0) {
                                sb.append('\n');
                            }
                            arrayList3.add(Integer.valueOf(sb.length()));
                            arrayList4.add(Integer.valueOf(i7));
                            arrayList2.add(apbVar);
                            CharSequence text = apbVar.a().getText();
                            if (text != null) {
                                sb.append(text);
                            }
                        }
                    }
                }
                int H = lm9Var2.H();
                lm9Var2.O = H;
                i6 += H;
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
                    lm9 lm9Var = (lm9) arrayList.get(i3);
                    if (lm9Var instanceof rm9) {
                        rm9 rm9Var = (rm9) lm9Var;
                        on9 on9Var = rm9Var.Y;
                        on9Var.c = (gl.M(53.0f) + (rm9Var.T - rm9Var.a.S)) - on9Var.f;
                    }
                    i3++;
                } else {
                    return;
                }
            }
        }
    }

    public final void S(ec2 ec2Var, yb2 yb2Var) {
        this.E = ec2Var;
        this.F = yb2Var;
    }

    public final void T(CharacterStyle characterStyle, SpannableStringBuilder spannableStringBuilder, int i, int i2) {
        if (characterStyle instanceof mn9) {
            int i3 = ((mn9) characterStyle).b;
            mn9[] mn9VarArr = (mn9[]) spannableStringBuilder.getSpans(i, i2, mn9.class);
            if (mn9VarArr != null && mn9VarArr.length > 0) {
                Arrays.sort(mn9VarArr, Comparator$CC.comparingInt(new mn1(spannableStringBuilder, (byte) 2)));
                for (int i4 = 0; i4 < mn9VarArr.length; i4++) {
                    int spanStart = spannableStringBuilder.getSpanStart(mn9VarArr[i4]);
                    int spanEnd = spannableStringBuilder.getSpanEnd(mn9VarArr[i4]);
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
            spannableStringBuilder.setSpan(new mn9(this, i3, z), i, nextSpanTransition, 33);
            i = nextSpanTransition;
        }
    }

    public final void V(ek7 ek7Var) {
        this.r = ek7Var;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.g;
            if (i < arrayList.size()) {
                ((lm9) arrayList.get(i)).L = ek7Var;
                arrayList.get(i);
                ((lm9) arrayList.get(i)).getClass();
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
                ((lm9) arrayList.get(i)).c0();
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
        lm9 lm9Var = (lm9) arrayList.get(0);
        if (!(lm9Var instanceof ym9) && !(lm9Var instanceof kn9) && !(lm9Var instanceof qm9) && !(lm9Var instanceof cn9) && !(lm9Var instanceof vo9)) {
            return false;
        }
        return true;
    }

    public final void a0(int i) {
        on9 on9Var;
        View view;
        boolean z;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.n;
            if (i2 < arrayList.size()) {
                apb apbVar = (apb) arrayList.get(i2);
                if ((apbVar instanceof on9) && (view = (on9Var = (on9) apbVar).T) != null) {
                    gm.release(view, on9Var.F);
                    on9Var.F = null;
                    View view2 = on9Var.T;
                    if (on9Var.a.v && !on9Var.w) {
                        z = true;
                    } else {
                        z = false;
                    }
                    on9Var.F = gm.update(i, view2, z, (cm) null, on9Var.b);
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
                    ((lm9) arrayList.get(i)).m(view);
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final void c(org.telegram.tgnet.TLRPC.Chat r10, org.telegram.tgnet.TLRPC.User r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pn9.c(org.telegram.tgnet.TLRPC$Chat, org.telegram.tgnet.TLRPC$User):void");
    }

    public final void f(View view) {
        View view2 = this.Q;
        if (view2 == view && view2 != null) {
            yra yraVar = this.R;
            if (yraVar != null) {
                yraVar.b(view);
                this.R = null;
            }
            this.Q = null;
            int i = 0;
            while (true) {
                ArrayList arrayList = this.g;
                if (i >= arrayList.size()) {
                    break;
                }
                lm9 lm9Var = (lm9) arrayList.get(i);
                View view3 = lm9Var.W;
                if (view3 != null && view3 == view) {
                    lm9Var.U();
                    CheckBoxBase checkBoxBase = lm9Var.r;
                    if (checkBoxBase != null) {
                        checkBoxBase.l = false;
                    }
                    lm9Var.W = null;
                }
                i++;
            }
            if (view == this.E) {
                this.E = null;
                this.F = null;
            }
        }
    }

    public final void g(Canvas canvas, int i, int i2, lc2 lc2Var) {
        int i3;
        boolean z;
        float f;
        float f2;
        pn9 pn9Var;
        lc2 lc2Var2;
        int i4;
        int i5;
        boolean z2;
        yb2 yb2Var;
        R(i, i2);
        if (D()) {
            i3 = pqb.Yc;
        } else {
            i3 = pqb.Xc;
        }
        this.w.linkColor = pqb.v0(i3, this.D);
        boolean z3 = this.d;
        int min = Math.min(this.A, gl.M(900.0f));
        if (z3) {
            canvas.saveLayerAlpha(-i, 0.0f, this.C + i2, min, 255, 31);
        }
        ec2 ec2Var = this.E;
        boolean z4 = false;
        if (ec2Var != null && ec2Var.Fc > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            float f3 = ec2Var.Dc - ec2Var.u0;
            f2 = ec2Var.Fc + f3;
            f = f3;
            lc2Var2 = lc2Var;
            pn9Var = this;
        } else {
            f = 0.0f;
            f2 = 0.0f;
            pn9Var = this;
            lc2Var2 = lc2Var;
        }
        pn9Var.h(canvas, lc2Var2, z, f, f2);
        if (z3) {
            RectF rectF = gl.P;
            rectF.set(-i, min - gl.M(32.0f), this.C + i2, min);
            this.z.r(canvas, rectF, 3, 1.0f);
            canvas.restore();
            if (D()) {
                i4 = pqb.Ob;
            } else {
                i4 = pqb.Bd;
            }
            int v0 = pqb.v0(i4, this.D);
            if (this.I == null) {
                this.I = new enb(sc6.M0(2131745059, null), 16.0f, gl.o());
            }
            w41 w41Var = this.G;
            if (w41Var == null) {
                this.G = new w41(this.Q, 1.5f, 2.0f);
            } else {
                View view = w41Var.a;
                View view2 = this.Q;
                if (view != view2) {
                    w41Var.a = view2;
                }
            }
            Paint paint = this.H;
            if (paint == null) {
                paint = new Paint(1);
                this.H = paint;
            }
            paint.setColor(pqb.p1(0.1f, v0));
            float f4 = this.I.c;
            int i6 = this.C;
            float f5 = (((i6 + i5) + this.T) / 2.0f) - this.S;
            float M = gl.M(4.0f) + min;
            float M2 = (((this.C + this.S) + this.T) - gl.M(24.0f)) / 2.0f;
            RectF rectF2 = this.K;
            rectF2.set(f5 - M2, M, f5 + M2, gl.M(42.0f) + M);
            ec2 ec2Var2 = this.E;
            if (ec2Var2 != null && (yb2Var = this.F) != null && yb2Var.k1(ec2Var2, 7)) {
                z2 = true;
            } else {
                z2 = false;
            }
            zb6 zb6Var = this.J;
            if (zb6Var != null && !z2 && !zb6Var.c() && !this.J.d()) {
                this.J.a();
            }
            zb6 zb6Var2 = this.J;
            if (zb6Var2 == null) {
                if (z2) {
                    zb6 zb6Var3 = new zb6();
                    this.J = zb6Var3;
                    zb6Var3.x.setStrokeWidth(gl.M(1.25f));
                    this.J.D = true;
                }
            } else if (z2 && (zb6Var2.c() || this.J.d())) {
                zb6 zb6Var4 = this.J;
                zb6Var4.b = -1L;
                zb6Var4.c = -1L;
            }
            zb6 zb6Var5 = this.J;
            if (zb6Var5 != null) {
                zb6Var5.g(pqb.p1(0.1f, v0), pqb.p1(0.3f, v0), pqb.p1(0.3f, v0), pqb.p1(1.2f, v0));
            }
            float a = this.G.a(0.075f);
            if (a != 1.0f) {
                z4 = true;
            }
            if (z4) {
                canvas.save();
                canvas.scale(a, a, rectF2.centerX(), rectF2.centerY());
            }
            canvas.drawRoundRect(rectF2, gl.M(8.0f), gl.M(8.0f), this.H);
            zb6 zb6Var6 = this.J;
            if (zb6Var6 != null && !zb6Var6.c()) {
                this.J.e(rectF2);
                this.J.j(8.0f);
                this.J.draw(canvas);
                View view3 = this.Q;
                if (view3 != null) {
                    view3.invalidate();
                }
            }
            this.I.c(rectF2.centerX() - (f4 / 2.0f), rectF2.centerY(), 1.0f, v0, canvas);
            if (z4) {
                canvas.restore();
            }
        }
    }

    public final void h(Canvas canvas, lc2 lc2Var, boolean z, float f, float f2) {
        boolean z2;
        float f3;
        View view;
        float f4;
        float f5;
        boolean z3;
        boolean z4;
        float f6;
        float f7;
        float S1;
        Canvas canvas2;
        rm9 rm9Var;
        float f8;
        float f9;
        float f10;
        int i;
        int i2;
        boolean z5;
        float f11;
        float f12;
        float f13;
        int H;
        float f14;
        float f15;
        int i3;
        float f16;
        int H2;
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
                im9 im9Var = (im9) arrayList.get(i6);
                int r = r(im9Var.a, lc2Var);
                int i8 = im9Var.b;
                ArrayList arrayList2 = this.g;
                float f19 = 4.0f;
                if (i8 >= 0 && i8 < arrayList2.size() && lc2Var != null && (this.s || this.u)) {
                    float max = Math.max(f17, Math.min(1.0f, lc2Var.L1));
                    lm9 lm9Var = (lm9) arrayList2.get(i8);
                    int d = b00.d(4.0f, lm9Var.b.bottom, i5);
                    float f20 = lm9Var.P + lm9Var.Q;
                    if (lm9Var.S) {
                        i4 = d;
                    } else {
                        i4 = i5;
                    }
                    float f21 = f20 - i4;
                    float f22 = lm9Var.N + lm9Var.O;
                    if (!lm9Var.R) {
                        d = i5;
                    }
                    i3 = Math.round(gl.S1(f21, f22 - d, max));
                } else {
                    int i9 = i5;
                    int i10 = i9;
                    while (true) {
                        if (i9 < arrayList2.size()) {
                            lm9 lm9Var2 = (lm9) arrayList2.get(i9);
                            boolean R = lm9Var2.R();
                            Rect rect = lm9Var2.b;
                            if (R) {
                                float f23 = f19;
                                if (lc2Var != null && (this.s || this.u)) {
                                    H2 = gl.V1(Math.max(f17, Math.min(1.0f, lc2Var.L1)), lm9Var2.Q, lm9Var2.O);
                                } else {
                                    H2 = lm9Var2.H();
                                }
                                int i11 = H2 + i10;
                                if (i9 == i8 && rect.bottom > gl.M(f23)) {
                                    f16 = f23;
                                    i11 = ck9.f(f16, rect.bottom, i11);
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
                int i12 = im9Var.b;
                ArrayList arrayList3 = this.g;
                float f24 = 1.0f;
                for (int i13 = im9Var.a; i13 < Math.min(i12 + 1, arrayList3.size()); i13++) {
                    lm9 lm9Var3 = (lm9) arrayList3.get(i13);
                    if (lm9Var3.R()) {
                        f24 *= lm9Var3.y();
                    }
                }
                int M = gl.M(3.0f) * im9Var.d;
                int i14 = im9Var.e + M;
                int i15 = M + im9Var.f;
                if (i3 - r > i14 + i15) {
                    r += i14;
                    i3 -= i15;
                }
                RectF rectF = gl.P;
                rectF.set(im9Var.c, r, this.C - gl.M(im9Var.d * 12), i3);
                canvas3.save();
                canvas3.scale(f24, f24, rectF.centerX(), rectF.centerY());
                float floor = (float) Math.floor(kha.U0 / 3.0f);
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
            lm9 lm9Var4 = (lm9) this.g.get(i16);
            if ((lm9Var4 instanceof an9) && (lm9Var4.R || lm9Var4.S)) {
                an9 an9Var = (an9) lm9Var4;
                int r2 = an9Var.X.r();
                on9 on9Var = an9Var.Y;
                if (on9Var != null) {
                    i2 = on9Var.r();
                } else {
                    i2 = 0;
                }
                int max2 = Math.max(r2, i2);
                if (max2 > 0) {
                    if (lc2Var != null && (this.s || this.u)) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (z5) {
                        f11 = Math.max(0.0f, Math.min(f18, lc2Var.L1));
                    } else {
                        f11 = f18;
                    }
                    if (z5) {
                        if (an9Var.S) {
                            f14 = f18;
                        } else {
                            f14 = 0.0f;
                        }
                        if (an9Var.R) {
                            f15 = f18;
                        } else {
                            f15 = 0.0f;
                        }
                        f12 = gl.S1(f14, f15, f11);
                    } else if (an9Var.R) {
                        f12 = f18;
                    } else {
                        f12 = 0.0f;
                    }
                    if (f12 > 0.0f) {
                        float f25 = ((this.C + this.T) - this.S) / 2.0f;
                        float f26 = max2 / 2.0f;
                        float M2 = (f25 - f26) - gl.M(30.0f);
                        float M3 = f25 + f26 + gl.M(30.0f);
                        if (z5) {
                            f13 = gl.S1(an9Var.P, an9Var.N, f11);
                            H = gl.V1(f11, an9Var.Q, an9Var.O);
                        } else {
                            f13 = an9Var.N;
                            H = an9Var.H();
                        }
                        float M4 = gl.M(8.0f) + f13;
                        float M5 = (f13 + H) - gl.M(8.0f);
                        if (M5 > M4) {
                            RectF rectF2 = gl.P;
                            rectF2.set(M2, M4, M3, M5);
                            float floor2 = (float) Math.floor(kha.U0 / 2.0f);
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
                            this.i.setBounds(gl.M(8.0f) + i17, gl.M(7.0f) + i18, ck9.w(8.0f, i17, intrinsicWidth), ck9.w(7.0f, i18, intrinsicHeight));
                            canvas3.scale(-1.0f, -1.0f, this.i.getBounds().centerX(), this.i.getBounds().centerY());
                            this.i.draw(canvas3);
                            canvas3.restore();
                            canvas3.save();
                            canvas3.clipRect(M2, M4, M3, M5);
                            int i19 = (int) M3;
                            int i20 = (int) M5;
                            this.i.setBounds(uv6.x(8.0f, i19, intrinsicWidth), uv6.x(7.0f, i20, intrinsicHeight), i19 - gl.M(8.0f), i20 - gl.M(7.0f));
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
        y57 y57Var = this.b;
        if (!this.O && (y57Var == null || !ce7.s1(this.a).j4.z(y57Var))) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!z2 && this.U == null) {
            this.V = 0.0f;
        } else {
            lm lmVar = this.U;
            if (lmVar == null) {
                lm lmVar2 = new lm(0L, 350L, t43.h);
                this.U = lmVar2;
                lmVar = lmVar2;
            }
            if (z2) {
                f3 = 1.0f;
            } else {
                f3 = 0.0f;
            }
            float e = lmVar.e(false, f3);
            this.V = e;
            if (e > 0.0f && (view = this.Q) != null) {
                view.invalidate();
            }
        }
        if (lc2Var != null && (this.s || this.u)) {
            f4 = 1.0f;
            f5 = Math.max(0.0f, Math.min(1.0f, lc2Var.L1));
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
                lm9 lm9Var5 = (lm9) arrayList4.get(i22);
                if (lm9Var5 instanceof rm9) {
                    rm9 rm9Var2 = (rm9) lm9Var5;
                    rm9Var2.e0 = gl.S1(rm9Var2.P, rm9Var2.N, f5) + rm9Var2.H();
                    int i23 = i22 + 1;
                    while (true) {
                        if (i23 < arrayList4.size()) {
                            lm9 lm9Var6 = (lm9) arrayList4.get(i23);
                            do {
                                lm9Var6 = lm9Var6.M;
                                if (lm9Var6 == null) {
                                    f10 = gl.S1(((lm9) arrayList4.get(i23)).P, ((lm9) arrayList4.get(i23)).N, f5);
                                    break;
                                }
                            } while (lm9Var6 != rm9Var2);
                            i23++;
                        } else {
                            f10 = Float.MAX_VALUE;
                            break;
                        }
                    }
                    rm9Var2.f0 = f10;
                }
            }
        }
        ArrayList arrayList5 = this.g;
        for (int i24 = 0; i24 < arrayList5.size(); i24++) {
            lm9 lm9Var7 = (lm9) arrayList5.get(i24);
            if (lm9Var7 instanceof gn9) {
                gn9 gn9Var = (gn9) lm9Var7;
                if (gn9Var.i0) {
                    f8 = 1.0f;
                } else {
                    f8 = 0.0f;
                }
                if (gn9Var.h0) {
                    f9 = 1.0f;
                } else {
                    f9 = 0.0f;
                }
                gn9Var.j0 = gl.S1(f8, f9, f5);
                gn9Var.k0 = gl.V1(f5, gn9Var.Q, gn9Var.O);
            }
        }
        int i25 = 0;
        while (i25 < this.g.size()) {
            lm9 lm9Var8 = (lm9) this.g.get(i25);
            if (lm9Var8.R || lm9Var8.S) {
                float S12 = gl.S1(lm9Var8.P, lm9Var8.N, f5);
                boolean z7 = lm9Var8 instanceof sm9;
                if (z7) {
                    S1 = 1.0f;
                } else {
                    if (lm9Var8.S) {
                        f6 = 1.0f;
                    } else {
                        f6 = 0.0f;
                    }
                    if (lm9Var8.R) {
                        f7 = 1.0f;
                    } else {
                        f7 = 0.0f;
                    }
                    S1 = gl.S1(f6, f7, f5);
                }
                if (S1 > 0.0f) {
                    int H3 = lm9Var8.H();
                    if (!z3 || (H3 + S12 > f && S12 < f2)) {
                        canvas3.save();
                        if (z4 && (rm9Var = lm9Var8.M) != null && !z7) {
                            float f27 = -3.4028235E38f;
                            float f28 = Float.MAX_VALUE;
                            for (rm9Var = lm9Var8.M; rm9Var != null; rm9Var = rm9Var.M) {
                                f27 = Math.max(f27, rm9Var.e0);
                                f28 = Math.min(f28, rm9Var.f0);
                            }
                            if (f28 <= f27) {
                                canvas3.restore();
                            } else {
                                canvas3.clipRect(-this.S, f27, this.C + this.T, f28);
                            }
                        }
                        canvas3.translate(0.0f, S12);
                        if (S1 < 1.0f) {
                            canvas2 = canvas3;
                            int saveLayerAlpha = canvas2.saveLayerAlpha(-this.S, 0.0f, this.C + this.T, H3, (int) (S1 * 255.0f), 31);
                            lm9Var8.s(canvas2);
                            canvas2.restoreToCount(saveLayerAlpha);
                        } else {
                            canvas2 = canvas3;
                            lm9Var8.s(canvas2);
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
                    lm9 lm9Var = (lm9) arrayList.get(i);
                    if (lm9Var.R) {
                        canvas.save();
                        canvas.translate(0.0f, lm9Var.N);
                        lm9Var.r(canvas, colorFilter);
                        canvas.restore();
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final lm9 j(TL_iv.PageBlock pageBlock, int i, Rect rect, int i2, boolean z) {
        int M;
        int i3;
        int i4;
        e3d e3dVar;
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
        hn9 hn9Var;
        int i8;
        int i9;
        TextPaint textPaint;
        int i10;
        int i11;
        int i12;
        pn9 pn9Var;
        int M2;
        lm9 lm9Var;
        boolean z5;
        pn9 pn9Var2 = this;
        int i13 = i2;
        int i14 = rect.left + rect.right;
        int i15 = pn9Var2.B;
        if (i14 >= i15) {
            return null;
        }
        boolean z6 = pageBlock instanceof TL_iv.pageBlockThinking;
        int i16 = 0;
        ArrayList arrayList = pn9Var2.g;
        if (z6) {
            in9 in9Var = new in9(pn9Var2, new Rect(), i15, pn9Var2.l(pageBlock.text, 0));
            arrayList.add(in9Var);
            return in9Var;
        } else if (!o.H(pageBlock) && !(pageBlock instanceof TL_iv.pageBlockFooter) && !(pageBlock instanceof TL_iv.pageBlockParagraph)) {
            if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
                TL_iv.pageBlockPreformatted pageblockpreformatted = (TL_iv.pageBlockPreformatted) pageBlock;
                pn9 pn9Var3 = pn9Var2.P;
                if (pn9Var3 == null) {
                    lm9Var = null;
                } else {
                    ArrayList arrayList2 = pn9Var3.g;
                    int size = arrayList2.size();
                    int i17 = 0;
                    while (true) {
                        if (i17 < size) {
                            Object obj = arrayList2.get(i17);
                            i17++;
                            lm9 lm9Var2 = (lm9) obj;
                            if (zm9.class.isInstance(lm9Var2) && (lm9Var2 instanceof zm9)) {
                                String str = ((zm9) lm9Var2).o0;
                                String w = w(pageBlock.text);
                                if (str != null && str.length() <= w.length() && w.length() > 0) {
                                    z5 = w.startsWith(str);
                                } else {
                                    z5 = false;
                                }
                                if (z5) {
                                    lm9Var = (lm9) zm9.class.cast(lm9Var2);
                                    break;
                                }
                            }
                        } else {
                            lm9Var = null;
                            break;
                        }
                    }
                }
                zm9 zm9Var = new zm9(pn9Var2, rect, pn9Var2.B, pageblockpreformatted, (zm9) lm9Var);
                zm9Var.G = 2131754040;
                arrayList.add(zm9Var);
                return zm9Var;
            }
            boolean z7 = pageBlock instanceof TL_iv.pageBlockList;
            TextPaint textPaint2 = pn9Var2.x;
            if (z7) {
                TL_iv.pageBlockList pageblocklist = (TL_iv.pageBlockList) pageBlock;
                int i18 = i + 1;
                textPaint2.setTextSize(gl.M(kha.S0));
                int M3 = gl.M(16.0f);
                for (int i19 = 0; i19 < pageblocklist.items.size(); i19++) {
                    if (pageblocklist.items.get(i19).checkbox) {
                        M2 = gl.M(26.0f);
                    } else {
                        M2 = gl.M(16.0f);
                    }
                    M3 = Math.max(M3, M2);
                }
                Rect rect2 = new Rect(rect);
                if (pn9Var2.H()) {
                    rect2.right += M3;
                } else {
                    rect2.left += M3;
                }
                int i20 = 0;
                while (i20 < pageblocklist.items.size()) {
                    TL_iv.PageListItem pageListItem = pageblocklist.items.get(i20);
                    if (pageListItem instanceof TL_iv.TL_pageListItemText) {
                        TL_iv.TL_pageListItemText tL_pageListItemText = (TL_iv.TL_pageListItemText) pageListItem;
                        fn9 fn9Var = new fn9(pn9Var2, new Rect(rect2), i15, pn9Var2.l(tL_pageListItemText.text, i13));
                        fn9Var.n = M3;
                        if (tL_pageListItemText.checkbox) {
                            fn9Var.a0(tL_pageListItemText, tL_pageListItemText.checked);
                        } else {
                            fn9Var.b0("•◦▪".charAt(i % 3) + "");
                        }
                        boolean z8 = tL_pageListItemText.checkbox;
                        boolean z9 = tL_pageListItemText.checked;
                        fn9Var.w = i18;
                        fn9Var.x = false;
                        fn9Var.y = z8;
                        fn9Var.E = z9;
                        arrayList.add(fn9Var);
                    } else if (pageListItem instanceof TL_iv.TL_pageListItemBlocks) {
                        TL_iv.TL_pageListItemBlocks tL_pageListItemBlocks = (TL_iv.TL_pageListItemBlocks) pageListItem;
                        if (!tL_pageListItemBlocks.blocks.isEmpty()) {
                            int size2 = arrayList.size();
                            int i21 = 0;
                            boolean z10 = false;
                            while (i21 < tL_pageListItemBlocks.blocks.size()) {
                                int i22 = i21;
                                lm9 j = j(tL_pageListItemBlocks.blocks.get(i21), i18, new Rect(rect2), i13, N(i21, tL_pageListItemBlocks.blocks));
                                int i23 = i18;
                                if (j != null && !z10) {
                                    j.n = M3;
                                    if (tL_pageListItemBlocks.checkbox) {
                                        j.a0(tL_pageListItemBlocks, tL_pageListItemBlocks.checked);
                                    } else {
                                        j.b0("•◦▪".charAt(i % 3) + "");
                                    }
                                    boolean z11 = tL_pageListItemBlocks.checkbox;
                                    boolean z12 = tL_pageListItemBlocks.checked;
                                    j.w = i23;
                                    j.x = false;
                                    j.y = z11;
                                    j.E = z12;
                                    z10 = true;
                                }
                                i18 = i23;
                                i21 = i22 + 1;
                                pn9Var2 = this;
                            }
                            i12 = i18;
                            pn9Var = pn9Var2;
                            int size3 = arrayList.size();
                            for (int i24 = size2; i24 < size3; i24++) {
                                lm9 lm9Var3 = (lm9) arrayList.get(i24);
                                if (lm9Var3.w == 0) {
                                    lm9Var3.w = i12;
                                    lm9Var3.x = false;
                                }
                            }
                            i20++;
                            pn9Var2 = pn9Var;
                            i18 = i12;
                        }
                    }
                    i12 = i18;
                    pn9Var = pn9Var2;
                    i20++;
                    pn9Var2 = pn9Var;
                    i18 = i12;
                }
                return null;
            }
            pn9 pn9Var4 = pn9Var2;
            boolean z13 = true;
            if (pageBlock instanceof TL_iv.pageBlockOrderedList) {
                TL_iv.pageBlockOrderedList pageblockorderedlist = (TL_iv.pageBlockOrderedList) pageBlock;
                int i25 = i + 1;
                textPaint2.setTextSize(gl.M(kha.S0));
                new TextPaint(textPaint2).setTypeface(gl.o());
                int M4 = gl.M(16.0f);
                for (int i26 = 0; i26 < pageblockorderedlist.items.size(); i26++) {
                    TL_iv.PageListOrderedItem pageListOrderedItem = pageblockorderedlist.items.get(i26);
                    String M5 = M(pageblockorderedlist, pageListOrderedItem, i26);
                    if (pageListOrderedItem.checkbox) {
                        i11 = gl.M(26.0f);
                    } else {
                        i11 = 0;
                    }
                    M4 = Math.max(M4, gl.M(8.0f) + ((int) Math.ceil(textPaint.measureText(M5))) + i11);
                }
                Rect rect3 = new Rect(rect);
                if (pn9Var4.H()) {
                    rect3.right += M4;
                } else {
                    rect3.left += M4;
                }
                int i27 = 0;
                while (i27 < pageblockorderedlist.items.size()) {
                    TL_iv.PageListOrderedItem pageListOrderedItem2 = pageblockorderedlist.items.get(i27);
                    if (pageListOrderedItem2 instanceof TL_iv.TL_pageListOrderedItemText) {
                        TL_iv.TL_pageListOrderedItemText tL_pageListOrderedItemText = (TL_iv.TL_pageListOrderedItemText) pageListOrderedItem2;
                        fn9 fn9Var2 = new fn9(pn9Var4, new Rect(rect3), i15, pn9Var4.l(tL_pageListOrderedItemText.text, i13));
                        fn9Var2.n = M4;
                        fn9Var2.b0(M(pageblockorderedlist, tL_pageListOrderedItemText, i27));
                        if (tL_pageListOrderedItemText.checkbox) {
                            fn9Var2.a0(tL_pageListOrderedItemText, tL_pageListOrderedItemText.checked);
                        }
                        boolean z14 = tL_pageListOrderedItemText.checkbox;
                        boolean z15 = tL_pageListOrderedItemText.checked;
                        fn9Var2.w = i25;
                        fn9Var2.x = z13;
                        fn9Var2.y = z14;
                        fn9Var2.E = z15;
                        arrayList.add(fn9Var2);
                    } else if (pageListOrderedItem2 instanceof TL_iv.TL_pageListOrderedItemBlocks) {
                        TL_iv.TL_pageListOrderedItemBlocks tL_pageListOrderedItemBlocks = (TL_iv.TL_pageListOrderedItemBlocks) pageListOrderedItem2;
                        if (!tL_pageListOrderedItemBlocks.blocks.isEmpty()) {
                            int i28 = i16;
                            int i29 = i28;
                            while (i28 < tL_pageListOrderedItemBlocks.blocks.size()) {
                                pn9 pn9Var5 = pn9Var4;
                                int i30 = i25;
                                int i31 = i28;
                                lm9 j2 = pn9Var5.j(tL_pageListOrderedItemBlocks.blocks.get(i28), i30, new Rect(rect3), i13, N(i28, tL_pageListOrderedItemBlocks.blocks));
                                pn9Var4 = pn9Var5;
                                i25 = i30;
                                int i32 = i13;
                                if (j2 != null && i29 == 0) {
                                    j2.n = M4;
                                    if (tL_pageListOrderedItemBlocks.checkbox) {
                                        j2.a0(tL_pageListOrderedItemBlocks, tL_pageListOrderedItemBlocks.checked);
                                    }
                                    j2.b0(M(pageblockorderedlist, tL_pageListOrderedItemBlocks, i27));
                                    if (tL_pageListOrderedItemBlocks.checkbox) {
                                        j2.a0(tL_pageListOrderedItemBlocks, tL_pageListOrderedItemBlocks.checked);
                                    }
                                    boolean z16 = tL_pageListOrderedItemBlocks.checkbox;
                                    boolean z17 = tL_pageListOrderedItemBlocks.checked;
                                    j2.w = i25;
                                    j2.x = true;
                                    j2.y = z16;
                                    j2.E = z17;
                                    i29 = 1;
                                }
                                i28 = i31 + 1;
                                i13 = i32;
                            }
                            i10 = i13;
                            int size4 = arrayList.size();
                            for (int size5 = arrayList.size(); size5 < size4; size5++) {
                                lm9 lm9Var4 = (lm9) arrayList.get(size5);
                                if (lm9Var4.w == 0) {
                                    lm9Var4.w = i25;
                                    lm9Var4.x = true;
                                }
                            }
                            i27++;
                            i13 = i10;
                            z13 = true;
                            i16 = 0;
                        }
                    }
                    i10 = i13;
                    i27++;
                    i13 = i10;
                    z13 = true;
                    i16 = 0;
                }
                return null;
            }
            int i33 = i13;
            boolean z18 = pageBlock instanceof TL_iv.pageBlockBlockquote;
            ArrayList arrayList3 = pn9Var4.h;
            if (z18) {
                int i34 = rect.left;
                int size6 = arrayList.size();
                TL_iv.pageBlockBlockquote pageblockblockquote2 = (TL_iv.pageBlockBlockquote) pageBlock;
                SpannableStringBuilder l = pn9Var4.l(pageBlock.text, Q(i33, q(pageBlock)));
                TL_iv.RichText richText = pageblockblockquote2.caption;
                if (richText != null && !TextUtils.isEmpty(w(richText))) {
                    spannableStringBuilder2 = pn9Var4.l(pageblockblockquote2.caption, Q(i33, 11));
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
                    int i35 = i9;
                    ?? gn9Var = new gn9(pn9Var4, new Rect(gl.M(12.0f) + rect.left, gl.M(4.0f) + rect.top, gl.M(20.0f) + rect.right, gl.M(4.0f) + rect.bottom), pn9Var4.B, pageblockblockquote2, spannableStringBuilder3);
                    pageblockblockquote = pageblockblockquote2;
                    gn9Var.c0 = i35;
                    gn9Var.i0(gl.M(8.0f), gl.M(8.0f));
                    hn9Var = gn9Var;
                } else {
                    pageblockblockquote = pageblockblockquote2;
                    hn9Var = new hn9(pn9Var4, new Rect(gl.M(12.0f) + rect.left, gl.M(12.0f) + rect.top, gl.M(12.0f) + rect.right, gl.M(14.0f) + rect.bottom), pn9Var4.B, l, spannableStringBuilder2, Layout.Alignment.ALIGN_NORMAL);
                }
                hn9Var.G = 2131753981;
                arrayList.add(hn9Var);
                int size7 = arrayList.size() - 1;
                int M6 = gl.M(8.0f);
                if (pageblockblockquote.collapsed) {
                    i8 = gl.M(8.0f);
                } else {
                    i8 = 0;
                }
                arrayList3.add(new im9(size6, size7, i34, i, M6, i8));
                return hn9Var;
            } else if (pageBlock instanceof TL_iv.pageBlockBlockquoteBlocks) {
                int i36 = rect.left;
                int i37 = i + 1;
                int size8 = arrayList.size();
                TL_iv.pageBlockBlockquoteBlocks pageblockblockquoteblocks = (TL_iv.pageBlockBlockquoteBlocks) pageBlock;
                TL_iv.RichText richText2 = pageblockblockquoteblocks.caption;
                if (richText2 != null && !TextUtils.isEmpty(w(richText2))) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                int i38 = 0;
                while (i38 < pageblockblockquoteblocks.blocks.size()) {
                    if (i38 == 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (i38 == pageblockblockquoteblocks.blocks.size() - 1) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    TL_iv.PageBlock pageBlock2 = pageblockblockquoteblocks.blocks.get(i38);
                    int M7 = gl.M(12.0f) + rect.left;
                    int i39 = rect.top;
                    if (z3) {
                        i6 = gl.M(4.0f);
                    } else {
                        i6 = 0;
                    }
                    int i40 = i39 + i6;
                    int M8 = gl.M(12.0f) + rect.right;
                    int i41 = i37;
                    int i42 = rect.bottom;
                    if (z4 && !z2) {
                        i7 = gl.M(4.0f);
                    } else {
                        i7 = 0;
                    }
                    j(pageBlock2, i41, new Rect(M7, i40, M8, i42 + i7), Q(i33, 9), N(i38, pageblockblockquoteblocks.blocks));
                    i38++;
                    i33 = i33;
                    pageblockblockquoteblocks = pageblockblockquoteblocks;
                    i37 = i41;
                }
                TL_iv.pageBlockBlockquoteBlocks pageblockblockquoteblocks2 = pageblockblockquoteblocks;
                int i43 = i33;
                if (arrayList.size() > size8) {
                    ((lm9) arrayList.get(size8)).F = 2131753981;
                }
                if (z2) {
                    fn9 fn9Var3 = new fn9(this, new Rect(gl.M(12.0f) + rect.left, rect.top, gl.M(12.0f) + rect.right, gl.M(6.0f) + rect.bottom), i15, new SpannableStringBuilder(l(pageblockblockquoteblocks2.caption, Q(i43, 11))));
                    fn9Var3.c0 = 0;
                    fn9Var3.i0(gl.M(2.0f), 0);
                    arrayList.add(fn9Var3);
                }
                arrayList3.add(new im9(size8, arrayList.size() - 1, i36, i, 0, 0));
                return null;
            } else if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                TL_iv.pageBlockPullquote pageblockpullquote = (TL_iv.pageBlockPullquote) pageBlock;
                SpannableStringBuilder l2 = l(pageBlock.text, Q(i33, q(pageBlock)));
                TL_iv.RichText richText3 = pageblockpullquote.caption;
                if (richText3 != null && !TextUtils.isEmpty(w(richText3))) {
                    spannableStringBuilder = l(pageblockpullquote.caption, Q(i33, 11));
                } else {
                    spannableStringBuilder = null;
                }
                hn9 hn9Var2 = new hn9(this, new Rect(gl.M(30.0f) + rect.left, gl.M(16.0f) + rect.top, gl.M(30.0f) + rect.right, gl.M(16.0f) + rect.bottom), this.B, l2, spannableStringBuilder, Layout.Alignment.ALIGN_CENTER);
                hn9Var2.G = 2131753982;
                arrayList.add(hn9Var2);
                return hn9Var2;
            } else if (pageBlock instanceof TL_iv.pageBlockButtonRow) {
                nm9 nm9Var = new nm9(this, rect, i15, (TL_iv.pageBlockButtonRow) pageBlock);
                nm9Var.G = 2131754867;
                arrayList.add(nm9Var);
                return nm9Var;
            } else if (pageBlock instanceof TL_iv.pageBlockTable) {
                try {
                    en9 en9Var = new en9(this, rect, i15, (TL_iv.pageBlockTable) pageBlock);
                    en9Var.G = 2131754850;
                    arrayList.add(en9Var);
                    return en9Var;
                } catch (IllegalArgumentException unused) {
                    return null;
                }
            } else if (pageBlock instanceof TL_iv.pageBlockMath) {
                wm9 wm9Var = new wm9(this, rect, i15, (TL_iv.pageBlockMath) pageBlock);
                arrayList.add(wm9Var);
                return wm9Var;
            } else if (pageBlock instanceof TL_iv.pageBlockDivider) {
                tm9 tm9Var = new tm9(this, rect, i15);
                arrayList.add(tm9Var);
                return tm9Var;
            } else if (pageBlock instanceof TL_iv.pageBlockPhoto) {
                TL_iv.pageBlockPhoto pageblockphoto = (TL_iv.pageBlockPhoto) pageBlock;
                ym9 ym9Var = new ym9(this, rect, this.B, pageblockphoto, arrayList.isEmpty());
                arrayList.add(ym9Var);
                k(pageblockphoto.caption, rect, i33);
                return ym9Var;
            } else if (pageBlock instanceof TL_iv.pageBlockVideo) {
                TL_iv.pageBlockVideo pageblockvideo = (TL_iv.pageBlockVideo) pageBlock;
                kn9 kn9Var = new kn9(this, rect, this.B, pageblockvideo, arrayList.isEmpty());
                arrayList.add(kn9Var);
                k(pageblockvideo.caption, rect, i33);
                return kn9Var;
            } else if (pageBlock instanceof TL_iv.pageBlockCollage) {
                TL_iv.pageBlockCollage pageblockcollage = (TL_iv.pageBlockCollage) pageBlock;
                qm9 qm9Var = new qm9(this, rect, this.B, pageblockcollage, arrayList.isEmpty());
                arrayList.add(qm9Var);
                k(pageblockcollage.caption, rect, i33);
                return qm9Var;
            } else if (pageBlock instanceof TL_iv.pageBlockSlideshow) {
                TL_iv.pageBlockSlideshow pageblockslideshow = (TL_iv.pageBlockSlideshow) pageBlock;
                cn9 cn9Var = new cn9(this, rect, this.B, pageblockslideshow, arrayList.isEmpty());
                arrayList.add(cn9Var);
                k(pageblockslideshow.caption, rect, i33);
                return cn9Var;
            } else if (pageBlock instanceof TL_iv.pageBlockMap) {
                TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) pageBlock;
                vm9 vm9Var = new vm9(this, rect, i15, pageblockmap);
                arrayList.add(vm9Var);
                k(pageblockmap.caption, rect, i33);
                return vm9Var;
            } else if (pageBlock instanceof TL_iv.pageBlockAudio) {
                TL_iv.pageBlockAudio pageblockaudio = (TL_iv.pageBlockAudio) pageBlock;
                HashMap hashMap = this.m;
                if (((y57) hashMap.get(pageblockaudio)) == null && (s = s(pageblockaudio.audio_id)) != null) {
                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                    tL_message.out = true;
                    int i44 = -Long.valueOf(pageblockaudio.audio_id).hashCode();
                    pageblockaudio.mid = i44;
                    tL_message.id = i44;
                    y57 y57Var = this.b;
                    tL_message.realId = y57Var.L1();
                    tL_message.dialog_id = y57.B0(y57Var.k);
                    TLRPC.Peer peer = y57Var.k.peer_id;
                    tL_message.peer_id = peer;
                    int i45 = this.a;
                    if (peer == null) {
                        TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                        tL_message.peer_id = tL_peerUser;
                        tL_peerUser.user_id = pdc.h(i45).e();
                    }
                    TLRPC.TL_peerUser tL_peerUser2 = new TLRPC.TL_peerUser();
                    tL_message.from_id = tL_peerUser2;
                    tL_peerUser2.user_id = pdc.h(i45).e();
                    tL_message.date = (int) (System.currentTimeMillis() / 1000);
                    tL_message.message = "";
                    TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                    tL_message.media = tL_messageMediaDocument;
                    tL_messageMediaDocument.flags |= 3;
                    tL_messageMediaDocument.document = s;
                    tL_message.flags |= 768;
                    y57 y57Var2 = new y57(i45, tL_message, false, true);
                    this.l.add(y57Var2);
                    hashMap.put(pageblockaudio, y57Var2);
                }
                km9 km9Var = new km9(this, rect, i15, pageblockaudio);
                arrayList.add(km9Var);
                k(pageblockaudio.caption, rect, i33);
                return km9Var;
            } else if (pageBlock instanceof TL_iv.pageBlockDocument) {
                TL_iv.pageBlockDocument pageblockdocument = (TL_iv.pageBlockDocument) pageBlock;
                um9 um9Var = new um9(this, rect, i15, pageblockdocument);
                arrayList.add(um9Var);
                k(pageblockdocument.caption, rect, i33);
                return um9Var;
            } else if (pageBlock instanceof TL_iv.pageBlockCover) {
                return j(((TL_iv.pageBlockCover) pageBlock).cover, i, rect, i33, false);
            } else {
                if (pageBlock instanceof TL_iv.pageBlockAnchor) {
                    String str2 = ((TL_iv.pageBlockAnchor) pageBlock).name;
                    if (str2 == null) {
                        return null;
                    }
                    this.j.put(str2.toLowerCase(), Integer.valueOf(arrayList.size()));
                    return null;
                }
                if (pageBlock instanceof TL_iv.pageBlockEmbed) {
                    TL_iv.pageBlockEmbed pageblockembed = (TL_iv.pageBlockEmbed) pageBlock;
                    AtomicInteger atomicInteger = vo9.t0;
                    if (pageblockembed.html != null && h3d.m(pageblockembed.url)) {
                        if (h3d.m(pageblockembed.url)) {
                            String str3 = pageblockembed.url;
                            int i0 = i15 + (vo9.i0() << 1);
                            if (h3d.m(str3)) {
                                e3dVar = (e3d) h3d.a.get(str3);
                            } else {
                                e3dVar = null;
                            }
                            if (e3dVar != null && (i5 = e3dVar.e) != 0) {
                                i0 = Math.min(i0, gl.M(Math.max(200, i5)));
                            }
                            i15 = i0 - (vo9.i0() << 1);
                        }
                        vo9 vo9Var = new vo9(this, rect, i15, pageblockembed, arrayList.isEmpty());
                        arrayList.add(vo9Var);
                        k(pageblockembed.caption, rect, i33);
                        return vo9Var;
                    }
                }
                if (pageBlock instanceof TL_iv.pageBlockUnsupported) {
                    if (svd.a(i33, 9)) {
                        i4 = gl.M(6.0f);
                    } else if (i > 0) {
                        i4 = gl.M(4.0f);
                    } else {
                        i4 = 0;
                    }
                    jn9 jn9Var = new jn9(this, new Rect((rect.left + i4) - gl.M(7.0f), Math.max(gl.M(14.0f), rect.top), (rect.right + i4) - gl.M(7.0f), Math.max(gl.M(14.0f), rect.bottom)), this.B, arrayList.size(), i);
                    this.e.add(jn9Var);
                    if (i == 0) {
                        this.f.add(jn9Var);
                    }
                    arrayList.add(jn9Var);
                    return jn9Var;
                } else if (pageBlock instanceof TL_iv.pageBlockDetails) {
                    TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) pageBlock;
                    rm9 rm9Var = new rm9(this, rect, this.B, pageblockdetails, l(pageblockdetails.title, i33 & (-17)));
                    arrayList.add(rm9Var);
                    for (int i46 = 0; i46 < pageblockdetails.blocks.size(); i46++) {
                        j(pageblockdetails.blocks.get(i46), i + 1, rect, i33, N(i46, pageblockdetails.blocks));
                    }
                    arrayList.add(new sm9(this, new Rect(rect.left, 0, rect.right, 0), i15));
                    for (int size9 = arrayList.size(); size9 < arrayList.size(); size9++) {
                        lm9 lm9Var5 = (lm9) arrayList.get(size9);
                        if (lm9Var5.M == null) {
                            lm9Var5.M = rm9Var;
                        }
                    }
                    return rm9Var;
                } else {
                    boolean z19 = g11.a;
                    return null;
                }
            }
        } else {
            boolean H = o.H(pageBlock);
            fn9 fn9Var4 = new fn9(pn9Var2, rect, i15, pn9Var2.l(pageBlock.text, Q(i13, q(pageBlock))));
            if (H) {
                fn9Var4.i0(gl.M(10.0f), gl.M(6.0f));
            } else if (pageBlock instanceof TL_iv.pageBlockParagraph) {
                if (z) {
                    M = 0;
                } else {
                    M = gl.M(6.0f);
                }
                fn9Var4.i0(M, gl.M(6.0f));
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
            fn9Var4.G = i3;
            arrayList.add(fn9Var4);
            return fn9Var4;
        }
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
            this.g.add(new pm9(this, rect, this.B, spannableStringBuilder, spannableStringBuilder2));
        }
    }

    public final SpannableStringBuilder l(TL_iv.RichText richText, int i) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (i == 0) {
            m(richText, spannableStringBuilder, 0);
        } else {
            n(richText, spannableStringBuilder, i, new mn9(this, i, false));
        }
        if (richText != null && spannableStringBuilder.length() > 0) {
            spannableStringBuilder.setSpan(new jm9(richText, i), 0, spannableStringBuilder.length(), 33);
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
                    boolean j = uo9.j(textdiff.text);
                    boolean j2 = uo9.j(textdiff.old_text);
                    if (j) {
                        if (!j2) {
                            n(textdiff.old_text, spannableStringBuilder, i, new ipb(y(8192), 0));
                        }
                    } else {
                        TL_iv.RichText richText2 = textdiff.text;
                        if (j2) {
                            n(richText2, spannableStringBuilder, i, new ipb(y(4096), 0));
                        } else {
                            n(richText2, spannableStringBuilder, i, new jsa());
                        }
                    }
                } else if (richText instanceof TL_iv.textBold) {
                    int i2 = i | 16;
                    n(richText.text, spannableStringBuilder, i2, new mn9(this, i2, false));
                } else if (richText instanceof TL_iv.textItalic) {
                    int i3 = i | 32;
                    n(richText.text, spannableStringBuilder, i3, new mn9(this, i3, false));
                } else if (richText instanceof TL_iv.textUnderline) {
                    int i4 = i | 64;
                    n(richText.text, spannableStringBuilder, i4, new mn9(this, i4, false));
                } else if (richText instanceof TL_iv.textStrike) {
                    int i5 = i | 128;
                    n(richText.text, spannableStringBuilder, i5, new mn9(this, i5, false));
                } else if (richText instanceof TL_iv.textFixed) {
                    int i6 = i | 256;
                    n(richText.text, spannableStringBuilder, i6, new mn9(this, i6, false));
                } else if (richText instanceof TL_iv.textUrl) {
                    n(richText.text, spannableStringBuilder, i, new zac(((TL_iv.textUrl) richText).url, y(1024)));
                } else if (richText instanceof TL_iv.textEmail) {
                    TL_iv.RichText richText3 = richText.text;
                    n(richText3, spannableStringBuilder, i, new zac("mailto:" + ((TL_iv.textEmail) richText).email, y(1024)));
                } else if (richText instanceof TL_iv.textConcat) {
                    for (int i7 = 0; i7 < richText.texts.size(); i7++) {
                        m(richText.texts.get(i7), spannableStringBuilder, i);
                    }
                } else if (richText instanceof TL_iv.textSubscript) {
                    int i8 = i | 2048;
                    n(richText.text, spannableStringBuilder, i8, new mn9(this, i8, false));
                } else if (richText instanceof TL_iv.textSuperscript) {
                    int i9 = i | 4096;
                    n(richText.text, spannableStringBuilder, i9, new mn9(this, i9, false));
                } else if (richText instanceof TL_iv.textMarked) {
                    int i10 = i | 8192;
                    n(richText.text, spannableStringBuilder, i10, new mn9(this, i10, false));
                } else if (richText instanceof TL_iv.textPhone) {
                    TL_iv.textPhone textphone = (TL_iv.textPhone) richText;
                    String h = d98.h(textphone.phone, false);
                    if (textphone.phone.startsWith("+")) {
                        h = b00.i("+", h);
                    }
                    n(richText.text, spannableStringBuilder, i, new zac(b00.i("tel:", h), y(1024)));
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
                    n(richText4, spannableStringBuilder, i, new t47((byte) 3));
                } else {
                    int i11 = 4;
                    if (richText instanceof TL_iv.textMath) {
                        TL_iv.textMath textmath = (TL_iv.textMath) richText;
                        if (textmath.bitmap == null && !textmath.tried) {
                            textmath.tried = true;
                            s06 a = s06.a(textmath.source, gl.M(this.M + 4), true);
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
                            spannableStringBuilder.setSpan(new bob(null, textmath.bitmap, textmath.w, textmath.h, pqb.v0(pqb.G6, this.D), textmath.depth), length2, length3, 33);
                            String str3 = textmath.source;
                            if (str3 != null && !str3.isEmpty()) {
                                spannableStringBuilder.setSpan(new vob(textmath.source), length2, length3, 33);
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
                            boolean a2 = svd.a(i, 13);
                            int i12 = i & 15;
                            if (i12 >= 1 && i12 <= 6) {
                                TextPaint textPaint = new TextPaint(this.w);
                                new mn9(this, i, true).a(textPaint);
                                size = new gm(textcustomemoji.document_id, 0.85f, textPaint.getFontMetricsInt());
                            } else {
                                long j3 = textcustomemoji.document_id;
                                if (a2) {
                                    f = 1.0f;
                                }
                                gm gmVar = new gm(j3, f, (Paint.FontMetricsInt) null);
                                int i13 = this.M + 4;
                                if (a2) {
                                    i11 = -2;
                                }
                                size = gmVar.setSize(gl.M(i13 + i11));
                            }
                            spannableStringBuilder.setSpan(size, length4, length5, 33);
                        } else if (richText instanceof TL_iv.textSpoiler) {
                            n(richText.text, spannableStringBuilder, i, new ipb(y(256), 0));
                        } else if (richText instanceof TL_iv.textMention) {
                            TLRPC.TL_messageEntityMention tL_messageEntityMention = new TLRPC.TL_messageEntityMention();
                            ?? obj = new Object();
                            obj.d = tL_messageEntityMention;
                            n(richText.text, spannableStringBuilder, i, new xac(w(richText), (hpb) obj));
                        } else if (richText instanceof TL_iv.textHashtag) {
                            TLRPC.TL_messageEntityHashtag tL_messageEntityHashtag = new TLRPC.TL_messageEntityHashtag();
                            ?? obj2 = new Object();
                            obj2.d = tL_messageEntityHashtag;
                            n(richText.text, spannableStringBuilder, i, new xac(w(richText), (hpb) obj2));
                        } else if (richText instanceof TL_iv.textBotCommand) {
                            n(richText.text, spannableStringBuilder, i, new uac(w(richText), D() ? 1 : 0, null));
                        } else if (richText instanceof TL_iv.textCashtag) {
                            TLRPC.TL_messageEntityCashtag tL_messageEntityCashtag = new TLRPC.TL_messageEntityCashtag();
                            ?? obj3 = new Object();
                            obj3.d = tL_messageEntityCashtag;
                            n(richText.text, spannableStringBuilder, i, new xac(w(richText), (hpb) obj3));
                        } else if (richText instanceof TL_iv.textAutoUrl) {
                            n(richText.text, spannableStringBuilder, i, new zac(w(richText), y(1024)));
                        } else if (richText instanceof TL_iv.textAutoEmail) {
                            n(richText.text, spannableStringBuilder, i, new zac("mailto:".concat(w(richText)), y(1024)));
                        } else if (richText instanceof TL_iv.textAutoPhone) {
                            String w = w(richText);
                            String h2 = d98.h(w, false);
                            if (w.startsWith("+")) {
                                h2 = b00.i("+", h2);
                            }
                            n(richText.text, spannableStringBuilder, i, new zac(b00.i("tel:", h2), y(1024)));
                        } else if (richText instanceof TL_iv.textTonAddress) {
                            n(richText.text, spannableStringBuilder, i, new xac("tonaddress:".concat(w(richText)), (hpb) null));
                        } else if (richText instanceof TL_iv.textBankCard) {
                            n(richText.text, spannableStringBuilder, i, new xac("card:".concat(w(richText)), (hpb) null));
                        } else if (richText instanceof TL_iv.textMentionName) {
                            n(richText.text, spannableStringBuilder, i, new abc(String.valueOf(((TL_iv.textMentionName) richText).user_id), D() ? 1 : 0, null));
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
                            int i14 = i | 512;
                            TL_iv.RichText richText5 = richText.text;
                            mn9 mn9Var = new mn9(this, i14, false);
                            lp4 lp4Var = new lp4(w(richText), null, tL_messageEntityFormattedDate);
                            int length6 = spannableStringBuilder.length();
                            m(richText5, spannableStringBuilder, i14);
                            if (spannableStringBuilder.length() > length6) {
                                T(mn9Var, spannableStringBuilder, length6, spannableStringBuilder.length());
                                T(lp4Var, spannableStringBuilder, length6, spannableStringBuilder.length());
                            }
                        } else if (richText instanceof TL_iv.textButton) {
                            int length7 = spannableStringBuilder.length();
                            spannableStringBuilder.append("*");
                            om9 om9Var = new om9(this, this.B, (TL_iv.textButton) richText, null);
                            om9Var.d = 1.2f;
                            spannableStringBuilder.setSpan(om9Var, length7, spannableStringBuilder.length(), 33);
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
            ((lm9) arrayList.get(i)).o(arrayList2);
        }
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            ((ck7) arrayList2.get(i2)).getClass();
        }
        return arrayList2;
    }

    public final int r(int i, lc2 lc2Var) {
        int H;
        ArrayList arrayList = this.g;
        if (i >= 0 && i < arrayList.size() && lc2Var != null && (this.s || this.u)) {
            float max = Math.max(0.0f, Math.min(1.0f, lc2Var.L1));
            lm9 lm9Var = (lm9) arrayList.get(i);
            return Math.round(gl.S1(lm9Var.P, lm9Var.N, max));
        }
        int i2 = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            lm9 lm9Var2 = (lm9) arrayList.get(i3);
            boolean R = lm9Var2.R();
            if (i3 == i) {
                return i2;
            }
            if (R) {
                if (lc2Var != null && (this.s || this.u)) {
                    H = gl.V1(Math.max(0.0f, Math.min(1.0f, lc2Var.L1)), lm9Var2.Q, lm9Var2.O);
                } else {
                    H = lm9Var2.H();
                }
                i2 = H + i2;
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
        if (this.d && this.A > gl.M(900.0f)) {
            return gl.M(950.0f);
        }
        int i2 = this.A;
        if (this.d) {
            i = gl.M(50.0f);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pn9.v(int, int):java.lang.String");
    }

    public pn9(y57 y57Var, int i, pn9 pn9Var) {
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
        this.y = new id9(null);
        this.z = new zm3((byte) 7);
        this.K = new RectF();
        this.b = y57Var;
        this.B = i;
        this.a = y57Var.K1;
        I(pn9Var);
    }
}
