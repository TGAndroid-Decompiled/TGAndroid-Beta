package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.text.style.StyleSpan;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.CheckBoxBase;
public abstract class i1a implements jw7 {
    public boolean H;
    public int I;
    public int J;
    public TLObject K;
    public boolean M;
    public p71 N;
    public lw7 O;
    public String P;
    public boolean Q;
    public o1a R;
    public float S;
    public int T;
    public float U;
    public int V;
    public int Y;
    public int Z;
    public final m2a a;
    public int a0;
    public final Rect b;
    public View b0;
    public final int c;
    public StaticLayout d;
    public float e;
    public int f;
    public int h;
    public int n;
    public CheckBoxBase r;
    public float s;
    public int w;
    public boolean x;
    public boolean y;
    public final RectF L = new RectF();
    public boolean W = true;
    public boolean X = true;

    public i1a(m2a m2aVar, Rect rect, int i) {
        this.a = m2aVar;
        this.b = new Rect(rect);
        this.c = (i - rect.left) - rect.right;
    }

    public static CharSequence i0(CharSequence charSequence) {
        if (!(charSequence instanceof Spanned)) {
            return charSequence;
        }
        Spanned spanned = (Spanned) charSequence;
        vpd[] vpdVarArr = (vpd[]) spanned.getSpans(0, spanned.length(), vpd.class);
        if (vpdVarArr != null && vpdVarArr.length != 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            Arrays.sort(vpdVarArr, new ko(spanned, (byte) 2));
            for (vpd vpdVar : vpdVarArr) {
                int spanStart = spanned.getSpanStart(vpdVar);
                int spanEnd = spanned.getSpanEnd(vpdVar);
                if (spanStart >= 0 && spanEnd >= 0 && spanStart <= spanEnd && spanEnd <= spannableStringBuilder.length()) {
                    String str = vpdVar.a;
                    if (str == null) {
                        str = "";
                    }
                    spannableStringBuilder.replace(spanStart, spanEnd, (CharSequence) str);
                }
            }
            return spannableStringBuilder;
        }
        return charSequence;
    }

    public static void m(SpannableStringBuilder spannableStringBuilder, l2a l2aVar, l2a[] l2aVarArr) {
        StaticLayout staticLayout;
        StaticLayout staticLayout2;
        if (l2aVar != null && (staticLayout2 = l2aVar.b) != null && !TextUtils.isEmpty(staticLayout2.getText())) {
            spannableStringBuilder.append(i0(staticLayout2.getText()));
        } else if (l2aVarArr != null) {
            for (l2a l2aVar2 : l2aVarArr) {
                if (l2aVar2 != null && (staticLayout = l2aVar2.b) != null && !TextUtils.isEmpty(staticLayout.getText())) {
                    if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != '\n') {
                        spannableStringBuilder.append('\n');
                    }
                    spannableStringBuilder.append(i0(staticLayout.getText()));
                }
            }
        }
    }

    public float A() {
        return 1.0f;
    }

    public void B(int i, Rect rect) {
        int i2 = this.b.left;
        float f = this.S;
        rect.set(i2, (int) f, this.c + i2, (int) (f + J()));
    }

    public int C() {
        return 0;
    }

    public CharSequence D() {
        return null;
    }

    public CharSequence E(int i) {
        return null;
    }

    public final RectF G() {
        m2a m2aVar = this.a;
        float textY = m2aVar.E.getTextY() + this.S;
        Rect rect = this.b;
        float f = textY + rect.top;
        return new RectF(an.M(4.0f) + (m2aVar.E.getTextX() - m2aVar.S), f, ((m2aVar.E.getTextX() + m2aVar.C) + m2aVar.T) - an.M(4.0f), ((J() + f) - rect.top) - rect.bottom);
    }

    public final boolean H() {
        TLObject tLObject = this.K;
        if (tLObject instanceof TL_iv.PageListItem) {
            return ((TL_iv.PageListItem) tLObject).checked;
        }
        if (tLObject instanceof TL_iv.PageListOrderedItem) {
            return ((TL_iv.PageListOrderedItem) tLObject).checked;
        }
        CheckBoxBase checkBoxBase = this.r;
        if (checkBoxBase != null && checkBoxBase.q) {
            return true;
        }
        return false;
    }

    public int I() {
        return 0;
    }

    public int J() {
        Rect rect = this.b;
        return an.M(62.0f) + rect.top + rect.bottom;
    }

    public int K() {
        return L();
    }

    public int L() {
        Rect rect = this.b;
        return rect.left + this.c + rect.right;
    }

    public aqd[] M() {
        return null;
    }

    public final boolean N(int i) {
        if (this.r != null && i == 0 && H()) {
            return true;
        }
        return false;
    }

    public final boolean O(int i) {
        if (this.r != null && i == 0 && !p()) {
            return false;
        }
        return true;
    }

    public final boolean P(int i) {
        if ((this.r == null || i != 0) && (this instanceof o1a)) {
            return true;
        }
        return false;
    }

    public boolean Q() {
        return false;
    }

    public final boolean R() {
        int indexOf;
        m2a m2aVar = this.a;
        if (m2aVar.h.isEmpty() || (indexOf = m2aVar.g.indexOf(this)) < 0) {
            return false;
        }
        for (int i = 0; i < m2aVar.h.size(); i++) {
            f1a f1aVar = (f1a) m2aVar.h.get(i);
            if (indexOf >= f1aVar.a && indexOf <= f1aVar.b) {
                return true;
            }
        }
        return false;
    }

    public final boolean T() {
        o1a o1aVar = this.R;
        if (o1aVar == null) {
            return true;
        }
        if (!o1aVar.c0.open) {
            return false;
        }
        return o1aVar.T();
    }

    public boolean V(int i, View view) {
        return false;
    }

    public void Y(Canvas canvas, int i, float f) {
        X(canvas);
    }

    public boolean Z(MotionEvent motionEvent) {
        return false;
    }

    @Override
    public Layout a() {
        return null;
    }

    public void a0(int i, int i2, int i3) {
        this.Y = i;
        this.Z = i2;
        this.a0 = i3;
        aqd[] M = M();
        if (M != null) {
            for (aqd aqdVar : M) {
                if (aqdVar instanceof l2a) {
                    l2a l2aVar = (l2a) aqdVar;
                    l2aVar.c = i - l2aVar.f;
                    l2aVar.d = i2;
                    l2aVar.e = i3;
                }
            }
        }
    }

    public final void b(boolean z) {
        b0(z);
    }

    public final void b0(boolean z) {
        View view = this.b0;
        if (view != null) {
            for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
                parent.requestDisallowInterceptTouchEvent(z);
            }
        }
    }

    public final void c0(TLObject tLObject, boolean z) {
        this.K = tLObject;
        if (this.r == null) {
            CheckBoxBase checkBoxBase = new CheckBoxBase(20, this.a.D, null);
            this.r = checkBoxBase;
            checkBoxBase.h(ord.Ql, ord.t5, ord.e7);
            this.r.d(10);
            this.r.k(true);
            this.r.i(an.M(5.0f));
        }
        this.r.f(-1, z, false);
        h0();
    }

    public final void d0(String str) {
        CharSequence text;
        String str2;
        int i;
        Layout.Alignment alignment;
        m2a m2aVar = this.a;
        m2aVar.x.setTextSize(an.M(pxa.S0));
        Layout a = a();
        if (a == null) {
            text = null;
        } else {
            text = a.getText();
        }
        if (!TextUtils.isEmpty(str) && (text instanceof Spanned) && text.length() > 0) {
            for (j2a j2aVar : (j2a[]) ((Spanned) text).getSpans(0, 1, j2a.class)) {
                if (TLObject.hasFlag(j2aVar.b, 16)) {
                    SpannableString spannableString = new SpannableString(str);
                    spannableString.setSpan(new StyleSpan(1), 0, spannableString.length(), 33);
                    str2 = spannableString;
                    break;
                }
            }
        }
        str2 = str;
        int i2 = this.n;
        if (i2 <= 0) {
            boolean H = m2aVar.H();
            Rect rect = this.b;
            if (H) {
                i = rect.right;
            } else {
                i = rect.left;
            }
            i2 = Math.max(i, an.M(m2aVar.M + 4));
        }
        int i3 = i2;
        TextPaint textPaint = m2aVar.x;
        if (m2aVar.H()) {
            alignment = Layout.Alignment.ALIGN_NORMAL;
        } else {
            alignment = Layout.Alignment.ALIGN_OPPOSITE;
        }
        this.d = new StaticLayout(str2, textPaint, i3, alignment, 1.0f, 0.0f, false);
        this.f = an.M(m2aVar.M + 4);
        this.h = 0;
        for (int i4 = 0; i4 < this.d.getLineCount(); i4++) {
            this.f = Math.min(this.f, (int) this.d.getLineLeft(i4));
            this.h = Math.max(this.h, (int) this.d.getLineRight(i4));
        }
        h0();
    }

    @Override
    public final boolean e() {
        return this.Q;
    }

    public void e0() {
        this.U = this.S;
        this.V = this.T;
        this.X = this.W;
    }

    @Override
    public final View f() {
        return null;
    }

    public final void f0() {
        if (!p()) {
            return;
        }
        m2a m2aVar = this.a;
        if (!kq7.w1(m2aVar.a).K4()) {
            new w19(43, m2aVar.D, m2aVar.E.getContext()).show();
            return;
        }
        boolean z = !H();
        TLObject tLObject = this.K;
        if (tLObject instanceof TL_iv.PageListItem) {
            ((TL_iv.PageListItem) tLObject).checked = z;
        } else if (tLObject instanceof TL_iv.PageListOrderedItem) {
            ((TL_iv.PageListOrderedItem) tLObject).checked = z;
        }
        View view = m2aVar.Q;
        if (view != null) {
            this.r.a = view;
        }
        this.r.f(-1, z, true);
        View view2 = m2aVar.Q;
        if (view2 != null) {
            view2.invalidate();
        }
        View view3 = m2aVar.Q;
        if (view3 != null) {
            view3.performHapticFeedback(3, 2);
        }
        m2aVar.F.W(m2aVar.E, new vc8((byte) 6, this, z));
    }

    @Override
    public final String g() {
        return this.P;
    }

    public final boolean g0(android.view.MotionEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i1a.g0(android.view.MotionEvent):boolean");
    }

    public final void h0() {
        StaticLayout staticLayout = this.d;
        Rect rect = this.b;
        m2a m2aVar = this.a;
        if (staticLayout != null) {
            if (a() != null && a().getLineCount() > 0 && this.d.getLineCount() > 0) {
                this.e = (a().getLineBaseline(0) + I()) - this.d.getLineBaseline(0);
            } else {
                this.e = (Math.min(an.M(m2aVar.M + 14), (J() - rect.top) - rect.bottom) - this.d.getHeight()) / 2.0f;
            }
        }
        if (this.r != null) {
            if (a() != null && a().getLineCount() > 0) {
                this.s = (a().getLineBaseline(0) + I()) - (an.M(20.0f) * 0.7f);
                return;
            }
            this.s = (Math.min(an.M(m2aVar.M + 14), (J() - rect.top) - rect.bottom) - an.M(20.0f)) / 2.0f;
        }
    }

    public final void o(View view) {
        View view2 = this.b0;
        if (view2 == view) {
            return;
        }
        if (view2 != null) {
            W();
            CheckBoxBase checkBoxBase = this.r;
            if (checkBoxBase != null) {
                checkBoxBase.l = false;
            }
            this.b0 = null;
        }
        this.b0 = view;
        CheckBoxBase checkBoxBase2 = this.r;
        if (checkBoxBase2 != null) {
            checkBoxBase2.a = view;
            checkBoxBase2.l = true;
        }
        U();
    }

    public final boolean p() {
        m2a m2aVar;
        wf2 wf2Var;
        pf2 pf2Var;
        if (this.r != null && this.K != null && (wf2Var = (m2aVar = this.a).E) != null && (pf2Var = m2aVar.F) != null && pf2Var.u0(wf2Var)) {
            return true;
        }
        return false;
    }

    public void q(ArrayList arrayList) {
        arrayList.add(this);
    }

    public void r(Canvas canvas) {
        s(canvas, Integer.MIN_VALUE, 0.0f);
    }

    public final void s(Canvas canvas, int i, float f) {
        int i2;
        float f2;
        int i3;
        float O;
        float f3;
        canvas.save();
        Rect rect = this.b;
        canvas.translate(rect.left, rect.top);
        m2a m2aVar = this.a;
        boolean H = m2aVar.H();
        TextPaint textPaint = m2aVar.x;
        float M = (((m2aVar.C + m2aVar.T) - an.M(14.0f)) - rect.right) - rect.left;
        if (this.d != null) {
            textPaint.setTextSize(an.M(pxa.S0));
            if (m2aVar.D()) {
                i3 = ord.Qc;
            } else {
                i3 = ord.Pc;
            }
            textPaint.setColor(ord.u0(i3, m2aVar.D));
            canvas.save();
            int i4 = 0;
            if (!this.x && !this.y) {
                float O2 = an.O(5.0f);
                if (H) {
                    O = (this.n + M) - an.O(0.5f);
                    f3 = O2 / 2.0f;
                } else {
                    O = (O2 / 2.0f) + an.O(0.5f);
                    f3 = this.n;
                }
                canvas.drawCircle(O - f3, (this.e + this.d.getLineBaseline(0)) - (an.M(pxa.S0) * 0.35f), O2 / 2.0f, textPaint);
            } else if (H) {
                float M2 = (an.M(0.0f) + M) - this.f;
                if (this.r != null) {
                    i4 = an.M(26.0f);
                }
                canvas.translate(M2 + i4, this.e);
                this.d.draw(canvas);
            } else {
                canvas.translate((an.M(0.0f) - this.n) - this.f, this.e);
                this.d.draw(canvas);
            }
            canvas.restore();
        }
        if (this.r != null) {
            if (H) {
                i2 = (int) (M + an.M(6.0f));
            } else {
                i2 = -an.M(26.0f);
            }
            this.L.set(i2 - an.M(6.0f), this.s - an.M(6.0f), an.M(6.0f) + an.M(20.0f) + i2, this.s + an.M(20.0f) + an.M(6.0f));
            View view = m2aVar.Q;
            if (view != null) {
                CheckBoxBase checkBoxBase = this.r;
                if (checkBoxBase.a == null) {
                    checkBoxBase.a = view;
                }
            }
            p71 p71Var = this.N;
            if (p71Var != null) {
                f2 = p71Var.a(0.1f);
            } else {
                f2 = 1.0f;
            }
            canvas.save();
            canvas.scale(f2, f2, an.M(10.0f) + i2, this.s + an.M(10.0f));
            this.r.e(i2, (int) this.s, an.M(20.0f), an.M(20.0f));
            this.r.a(canvas);
            canvas.restore();
        }
        if (i == Integer.MIN_VALUE) {
            X(canvas);
        } else {
            Y(canvas, i, f);
        }
        canvas.restore();
    }

    public boolean t(Canvas canvas, ColorFilter colorFilter) {
        l2a l2aVar;
        wn wnVar;
        aqd[] M = M();
        if (M == null) {
            return false;
        }
        boolean z = false;
        for (aqd aqdVar : M) {
            if ((aqdVar instanceof l2a) && (wnVar = (l2aVar = (l2a) aqdVar).I) != null && !wnVar.a.isEmpty()) {
                canvas.save();
                canvas.translate(l2aVar.c, l2aVar.d - this.S);
                ao.drawAnimatedEmojis(canvas, l2aVar.b, l2aVar.I, 0.0f, l2aVar.x, 0.0f, 0.0f, 0.0f, 1.0f, colorFilter);
                canvas.restore();
                z = true;
            }
        }
        return z;
    }

    public void u(Canvas canvas) {
        int i;
        lw7 lw7Var = this.O;
        if (lw7Var != null && lw7Var.h && lw7Var.d(this) >= 0) {
            if (lw7Var.i(this)) {
                float f = 0.0f;
                if (lw7Var.g(this)) {
                    if (lw7Var.g(this)) {
                        i = lw7Var.e;
                    } else {
                        i = -1;
                    }
                    if (lw7Var.g(this)) {
                        f = lw7Var.f;
                    }
                    s(canvas, i, f);
                    return;
                }
                float c = lw7Var.c(this);
                if (c <= 0.0f) {
                    return;
                }
                if (c < 1.0f) {
                    Rect rect = this.b;
                    int saveLayerAlpha = canvas.saveLayerAlpha(0.0f, 0.0f, rect.left + this.c + rect.right, J(), (int) (c * 255.0f));
                    r(canvas);
                    canvas.restoreToCount(saveLayerAlpha);
                    return;
                }
            } else {
                return;
            }
        }
        r(canvas);
    }

    public boolean v(CharacterStyle characterStyle, int i, a1a a1aVar) {
        l2a l2aVar;
        aqd[] M = M();
        if (M != null) {
            for (aqd aqdVar : M) {
                if (aqdVar instanceof l2a) {
                    if (((l2a) aqdVar).o(characterStyle, a1aVar)) {
                        Rect rect = this.b;
                        a1aVar.e = rect.left - l2aVar.f;
                        a1aVar.f = i + rect.top;
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public boolean w() {
        if (K() >= L()) {
            return true;
        }
        return false;
    }

    public final void x(int i, Rect rect) {
        int i2;
        CheckBoxBase checkBoxBase = this.r;
        if (checkBoxBase != null && i == 0) {
            int i3 = this.b.left;
            float f = this.S;
            rect.set(i3, (int) f, this.c + i3, (int) (f + J()));
        } else {
            if (checkBoxBase == null) {
                i2 = 0;
            } else {
                i2 = 1;
            }
            B(i - i2, rect);
        }
        m2a m2aVar = this.a;
        int i4 = m2aVar.C + m2aVar.T;
        int min = Math.min(i4, Math.max(rect.left, -m2aVar.S));
        rect.left = min;
        rect.right = Math.max(min, Math.min(rect.right, i4));
    }

    public final CharSequence y(int i) {
        int i2;
        CharSequence charSequence;
        StaticLayout staticLayout;
        CheckBoxBase checkBoxBase = this.r;
        if (checkBoxBase != null && i == 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (this.x && (staticLayout = this.d) != null) {
                charSequence = staticLayout.getText();
            } else {
                charSequence = null;
            }
            CharSequence z = z();
            if (!TextUtils.isEmpty(charSequence)) {
                spannableStringBuilder.append(charSequence).append(' ');
            }
            if (!TextUtils.isEmpty(z)) {
                spannableStringBuilder.append(z).append(", ");
            }
            l(spannableStringBuilder);
            if (spannableStringBuilder.length() > 0) {
                return spannableStringBuilder;
            }
            return qo6.M0(2131754899, null);
        }
        if (checkBoxBase == null) {
            i2 = 0;
        } else {
            i2 = 1;
        }
        return E(i - i2);
    }

    public CharSequence z() {
        String M0;
        int i = this.I;
        String str = null;
        if (i == 0) {
            M0 = null;
        } else {
            M0 = qo6.M0(i, null);
        }
        int i2 = this.J;
        if (i2 != 0) {
            str = qo6.M0(i2, null);
        }
        if (TextUtils.isEmpty(M0)) {
            return str;
        }
        if (TextUtils.isEmpty(str)) {
            return M0;
        }
        return TextUtils.concat(M0, ", ", str);
    }

    public void U() {
    }

    public void W() {
    }

    public void X(Canvas canvas) {
    }

    public void l(SpannableStringBuilder spannableStringBuilder) {
    }
}
