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
import org.telegram.ui.Components.CheckBoxBase;
public abstract class bs9 implements fp7 {
    public boolean H;
    public int I;
    public int J;
    public TLObject K;
    public boolean M;
    public l61 N;
    public hp7 O;
    public String P;
    public boolean Q;
    public hs9 R;
    public float S;
    public int T;
    public float U;
    public int V;
    public int Y;
    public int Z;
    public final ft9 a;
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

    public bs9(ft9 ft9Var, Rect rect, int i) {
        this.a = ft9Var;
        this.b = new Rect(rect);
        this.c = (i - rect.left) - rect.right;
    }

    public static CharSequence i0(CharSequence charSequence) {
        if (!(charSequence instanceof Spanned)) {
            return charSequence;
        }
        Spanned spanned = (Spanned) charSequence;
        hhe[] hheVarArr = (hhe[]) spanned.getSpans(0, spanned.length(), hhe.class);
        if (hheVarArr != null && hheVarArr.length != 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            Arrays.sort(hheVarArr, new wn(spanned, (byte) 2));
            for (hhe hheVar : hheVarArr) {
                int spanStart = spanned.getSpanStart(hheVar);
                int spanEnd = spanned.getSpanEnd(hheVar);
                if (spanStart >= 0 && spanEnd >= 0 && spanStart <= spanEnd && spanEnd <= spannableStringBuilder.length()) {
                    String str = hheVar.a;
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

    public static void m(SpannableStringBuilder spannableStringBuilder, et9 et9Var, et9[] et9VarArr) {
        StaticLayout staticLayout;
        StaticLayout staticLayout2;
        if (et9Var != null && (staticLayout2 = et9Var.b) != null && !TextUtils.isEmpty(staticLayout2.getText())) {
            spannableStringBuilder.append(i0(staticLayout2.getText()));
        } else if (et9VarArr != null) {
            for (et9 et9Var2 : et9VarArr) {
                if (et9Var2 != null && (staticLayout = et9Var2.b) != null && !TextUtils.isEmpty(staticLayout.getText())) {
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

    public final RectF F() {
        ft9 ft9Var = this.a;
        float textY = ft9Var.E.getTextY() + this.S;
        Rect rect = this.b;
        float f = textY + rect.top;
        return new RectF(nm.M(4.0f) + (ft9Var.E.getTextX() - ft9Var.S), f, ((ft9Var.E.getTextX() + ft9Var.C) + ft9Var.T) - nm.M(4.0f), ((J() + f) - rect.top) - rect.bottom);
    }

    public final boolean G() {
        TLObject tLObject = this.K;
        if (tLObject instanceof hhc) {
            return ((hhc) tLObject).checked;
        }
        if (tLObject instanceof mhc) {
            return ((mhc) tLObject).checked;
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
        return nm.M(62.0f) + rect.top + rect.bottom;
    }

    public int K() {
        return L();
    }

    public int L() {
        Rect rect = this.b;
        return rect.left + this.c + rect.right;
    }

    public mhe[] M() {
        return null;
    }

    public final boolean N(int i) {
        if (this.r != null && i == 0 && G()) {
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
        if ((this.r == null || i != 0) && (this instanceof hs9)) {
            return true;
        }
        return false;
    }

    public boolean Q() {
        return false;
    }

    public final boolean R() {
        int indexOf;
        ft9 ft9Var = this.a;
        if (ft9Var.h.isEmpty() || (indexOf = ft9Var.g.indexOf(this)) < 0) {
            return false;
        }
        for (int i = 0; i < ft9Var.h.size(); i++) {
            yr9 yr9Var = (yr9) ft9Var.h.get(i);
            if (indexOf >= yr9Var.a && indexOf <= yr9Var.b) {
                return true;
            }
        }
        return false;
    }

    public final boolean S() {
        hs9 hs9Var = this.R;
        if (hs9Var == null) {
            return true;
        }
        if (!hs9Var.c0.open) {
            return false;
        }
        return hs9Var.S();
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
        mhe[] M = M();
        if (M != null) {
            for (mhe mheVar : M) {
                if (mheVar instanceof et9) {
                    et9 et9Var = (et9) mheVar;
                    et9Var.c = i - et9Var.f;
                    et9Var.d = i2;
                    et9Var.e = i3;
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
            checkBoxBase.h(aje.Ql, aje.t5, aje.e7);
            this.r.d(10);
            this.r.k(true);
            this.r.i(nm.M(5.0f));
        }
        this.r.f(-1, z, false);
        h0();
    }

    public final void d0(String str) {
        CharSequence text;
        String str2;
        int i;
        Layout.Alignment alignment;
        ft9 ft9Var = this.a;
        ft9Var.x.setTextSize(nm.M(fna.S0));
        Layout a = a();
        if (a == null) {
            text = null;
        } else {
            text = a.getText();
        }
        if (!TextUtils.isEmpty(str) && (text instanceof Spanned) && text.length() > 0) {
            for (ct9 ct9Var : (ct9[]) ((Spanned) text).getSpans(0, 1, ct9.class)) {
                if (TLObject.hasFlag(ct9Var.b, 16)) {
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
            boolean H = ft9Var.H();
            Rect rect = this.b;
            if (H) {
                i = rect.right;
            } else {
                i = rect.left;
            }
            i2 = Math.max(i, nm.M(ft9Var.M + 4));
        }
        int i3 = i2;
        TextPaint textPaint = ft9Var.x;
        if (ft9Var.H()) {
            alignment = Layout.Alignment.ALIGN_NORMAL;
        } else {
            alignment = Layout.Alignment.ALIGN_OPPOSITE;
        }
        this.d = new StaticLayout(str2, textPaint, i3, alignment, 1.0f, 0.0f, false);
        this.f = nm.M(ft9Var.M + 4);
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
        ft9 ft9Var = this.a;
        if (!gj7.w1(ft9Var.a).K4()) {
            new lt8(43, ft9Var.D, ft9Var.E.getContext()).show();
            return;
        }
        boolean z = !G();
        TLObject tLObject = this.K;
        if (tLObject instanceof hhc) {
            ((hhc) tLObject).checked = z;
        } else if (tLObject instanceof mhc) {
            ((mhc) tLObject).checked = z;
        }
        View view = ft9Var.Q;
        if (view != null) {
            this.r.a = view;
        }
        this.r.f(-1, z, true);
        View view2 = ft9Var.Q;
        if (view2 != null) {
            view2.invalidate();
        }
        View view3 = ft9Var.Q;
        if (view3 != null) {
            view3.performHapticFeedback(3, 2);
        }
        ft9Var.F.U1(ft9Var.E, new dc8(this, z, (byte) 5));
    }

    @Override
    public final String g() {
        return this.P;
    }

    public final boolean g0(android.view.MotionEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bs9.g0(android.view.MotionEvent):boolean");
    }

    public final void h0() {
        StaticLayout staticLayout = this.d;
        Rect rect = this.b;
        ft9 ft9Var = this.a;
        if (staticLayout != null) {
            if (a() != null && a().getLineCount() > 0 && this.d.getLineCount() > 0) {
                this.e = (a().getLineBaseline(0) + I()) - this.d.getLineBaseline(0);
            } else {
                this.e = (Math.min(nm.M(ft9Var.M + 14), (J() - rect.top) - rect.bottom) - this.d.getHeight()) / 2.0f;
            }
        }
        if (this.r != null) {
            if (a() != null && a().getLineCount() > 0) {
                this.s = (a().getLineBaseline(0) + I()) - (nm.M(20.0f) * 0.7f);
                return;
            }
            this.s = (Math.min(nm.M(ft9Var.M + 14), (J() - rect.top) - rect.bottom) - nm.M(20.0f)) / 2.0f;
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
        ft9 ft9Var;
        od2 od2Var;
        hd2 hd2Var;
        if (this.r != null && this.K != null && (od2Var = (ft9Var = this.a).E) != null && (hd2Var = ft9Var.F) != null && hd2Var.x0(od2Var)) {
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
        ft9 ft9Var = this.a;
        boolean H = ft9Var.H();
        TextPaint textPaint = ft9Var.x;
        float M = (((ft9Var.C + ft9Var.T) - nm.M(14.0f)) - rect.right) - rect.left;
        if (this.d != null) {
            textPaint.setTextSize(nm.M(fna.S0));
            if (ft9Var.D()) {
                i3 = aje.Qc;
            } else {
                i3 = aje.Pc;
            }
            textPaint.setColor(aje.u0(i3, ft9Var.D));
            canvas.save();
            int i4 = 0;
            if (!this.x && !this.y) {
                float O2 = nm.O(5.0f);
                if (H) {
                    O = (this.n + M) - nm.O(0.5f);
                    f3 = O2 / 2.0f;
                } else {
                    O = (O2 / 2.0f) + nm.O(0.5f);
                    f3 = this.n;
                }
                canvas.drawCircle(O - f3, (this.e + this.d.getLineBaseline(0)) - (nm.M(fna.S0) * 0.35f), O2 / 2.0f, textPaint);
            } else if (H) {
                float M2 = (nm.M(0.0f) + M) - this.f;
                if (this.r != null) {
                    i4 = nm.M(26.0f);
                }
                canvas.translate(M2 + i4, this.e);
                this.d.draw(canvas);
            } else {
                canvas.translate((nm.M(0.0f) - this.n) - this.f, this.e);
                this.d.draw(canvas);
            }
            canvas.restore();
        }
        if (this.r != null) {
            if (H) {
                i2 = (int) (M + nm.M(6.0f));
            } else {
                i2 = -nm.M(26.0f);
            }
            this.L.set(i2 - nm.M(6.0f), this.s - nm.M(6.0f), nm.M(6.0f) + nm.M(20.0f) + i2, this.s + nm.M(20.0f) + nm.M(6.0f));
            View view = ft9Var.Q;
            if (view != null) {
                CheckBoxBase checkBoxBase = this.r;
                if (checkBoxBase.a == null) {
                    checkBoxBase.a = view;
                }
            }
            l61 l61Var = this.N;
            if (l61Var != null) {
                f2 = l61Var.a(0.1f);
            } else {
                f2 = 1.0f;
            }
            canvas.save();
            canvas.scale(f2, f2, nm.M(10.0f) + i2, this.s + nm.M(10.0f));
            this.r.e(i2, (int) this.s, nm.M(20.0f), nm.M(20.0f));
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
        et9 et9Var;
        jn jnVar;
        mhe[] M = M();
        if (M == null) {
            return false;
        }
        boolean z = false;
        for (mhe mheVar : M) {
            if ((mheVar instanceof et9) && (jnVar = (et9Var = (et9) mheVar).I) != null && !jnVar.a.isEmpty()) {
                canvas.save();
                canvas.translate(et9Var.c, et9Var.d - this.S);
                nn.drawAnimatedEmojis(canvas, et9Var.b, et9Var.I, 0.0f, et9Var.x, 0.0f, 0.0f, 0.0f, 1.0f, colorFilter);
                canvas.restore();
                z = true;
            }
        }
        return z;
    }

    public void u(Canvas canvas) {
        int i;
        hp7 hp7Var = this.O;
        if (hp7Var != null && hp7Var.h && hp7Var.d(this) >= 0) {
            if (hp7Var.i(this)) {
                float f = 0.0f;
                if (hp7Var.g(this)) {
                    if (hp7Var.g(this)) {
                        i = hp7Var.e;
                    } else {
                        i = -1;
                    }
                    if (hp7Var.g(this)) {
                        f = hp7Var.f;
                    }
                    s(canvas, i, f);
                    return;
                }
                float c = hp7Var.c(this);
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

    public boolean v(CharacterStyle characterStyle, int i, tr9 tr9Var) {
        et9 et9Var;
        mhe[] M = M();
        if (M != null) {
            for (mhe mheVar : M) {
                if (mheVar instanceof et9) {
                    if (((et9) mheVar).o(characterStyle, tr9Var)) {
                        Rect rect = this.b;
                        tr9Var.e = rect.left - et9Var.f;
                        tr9Var.f = i + rect.top;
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
        ft9 ft9Var = this.a;
        int i4 = ft9Var.C + ft9Var.T;
        int min = Math.min(i4, Math.max(rect.left, -ft9Var.S));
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
            return ki6.M0(2131754899, null);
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
            M0 = ki6.M0(i, null);
        }
        int i2 = this.J;
        if (i2 != 0) {
            str = ki6.M0(i2, null);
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
