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
public abstract class sn9 implements el7 {
    public boolean E;
    public int F;
    public int G;
    public TLObject H;
    public boolean J;
    public w41 K;
    public gl7 L;
    public String M;
    public boolean N;
    public yn9 O;
    public float P;
    public int Q;
    public float R;
    public int S;
    public int V;
    public int W;
    public int X;
    public View Y;
    public final wo9 a;
    public final Rect b;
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
    public final RectF I = new RectF();
    public boolean T = true;
    public boolean U = true;

    public sn9(wo9 wo9Var, Rect rect, int i) {
        this.a = wo9Var;
        this.b = new Rect(rect);
        this.c = (i - rect.left) - rect.right;
    }

    public static CharSequence i0(CharSequence charSequence) {
        if (!(charSequence instanceof Spanned)) {
            return charSequence;
        }
        Spanned spanned = (Spanned) charSequence;
        dqb[] dqbVarArr = (dqb[]) spanned.getSpans(0, spanned.length(), dqb.class);
        if (dqbVarArr != null && dqbVarArr.length != 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            Arrays.sort(dqbVarArr, new lb2(spanned, (byte) 1));
            for (dqb dqbVar : dqbVarArr) {
                int spanStart = spanned.getSpanStart(dqbVar);
                int spanEnd = spanned.getSpanEnd(dqbVar);
                if (spanStart >= 0 && spanEnd >= 0 && spanStart <= spanEnd && spanEnd <= spannableStringBuilder.length()) {
                    String str = dqbVar.a;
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

    public static void n(SpannableStringBuilder spannableStringBuilder, vo9 vo9Var, vo9[] vo9VarArr) {
        StaticLayout staticLayout;
        StaticLayout staticLayout2;
        if (vo9Var != null && (staticLayout2 = vo9Var.b) != null && !TextUtils.isEmpty(staticLayout2.getText())) {
            spannableStringBuilder.append(i0(staticLayout2.getText()));
        } else if (vo9VarArr != null) {
            for (vo9 vo9Var2 : vo9VarArr) {
                if (vo9Var2 != null && (staticLayout = vo9Var2.b) != null && !TextUtils.isEmpty(staticLayout.getText())) {
                    if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != '\n') {
                        spannableStringBuilder.append('\n');
                    }
                    spannableStringBuilder.append(i0(staticLayout.getText()));
                }
            }
        }
    }

    public float B() {
        return 1.0f;
    }

    public void C(int i, Rect rect) {
        int i2 = this.b.left;
        float f = this.P;
        rect.set(i2, (int) f, this.c + i2, (int) (f + J()));
    }

    public int D() {
        return 0;
    }

    public CharSequence E() {
        return null;
    }

    public CharSequence F(int i) {
        return null;
    }

    public final RectF G() {
        wo9 wo9Var = this.a;
        float textY = wo9Var.E.getTextY() + this.P;
        Rect rect = this.b;
        float f = textY + rect.top;
        return new RectF(hl.M(4.0f) + (wo9Var.E.getTextX() - wo9Var.S), f, ((wo9Var.E.getTextX() + wo9Var.C) + wo9Var.T) - hl.M(4.0f), ((J() + f) - rect.top) - rect.bottom);
    }

    public final boolean H() {
        TLObject tLObject = this.H;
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
        return hl.M(62.0f) + rect.top + rect.bottom;
    }

    public int K() {
        return L();
    }

    public int L() {
        Rect rect = this.b;
        return rect.left + this.c + rect.right;
    }

    public iqb[] N() {
        return null;
    }

    public final boolean O(int i) {
        if (this.r != null && i == 0 && H()) {
            return true;
        }
        return false;
    }

    public final boolean P(int i) {
        if (this.r != null && i == 0 && !p()) {
            return false;
        }
        return true;
    }

    public final boolean Q(int i) {
        if ((this.r == null || i != 0) && (this instanceof yn9)) {
            return true;
        }
        return false;
    }

    public boolean R() {
        return false;
    }

    public final boolean S() {
        int indexOf;
        wo9 wo9Var = this.a;
        if (wo9Var.h.isEmpty() || (indexOf = wo9Var.g.indexOf(this)) < 0) {
            return false;
        }
        for (int i = 0; i < wo9Var.h.size(); i++) {
            pn9 pn9Var = (pn9) wo9Var.h.get(i);
            if (indexOf >= pn9Var.a && indexOf <= pn9Var.b) {
                return true;
            }
        }
        return false;
    }

    public final boolean T() {
        yn9 yn9Var = this.O;
        if (yn9Var == null) {
            return true;
        }
        if (!yn9Var.Z.open) {
            return false;
        }
        return yn9Var.T();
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
        this.V = i;
        this.W = i2;
        this.X = i3;
        iqb[] N = N();
        if (N != null) {
            for (iqb iqbVar : N) {
                if (iqbVar instanceof vo9) {
                    vo9 vo9Var = (vo9) iqbVar;
                    vo9Var.c = i - vo9Var.f;
                    vo9Var.d = i2;
                    vo9Var.e = i3;
                }
            }
        }
    }

    public final void b(boolean z) {
        b0(z);
    }

    public final void b0(boolean z) {
        View view = this.Y;
        if (view != null) {
            for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
                parent.requestDisallowInterceptTouchEvent(z);
            }
        }
    }

    public final void c0(TLObject tLObject, boolean z) {
        this.H = tLObject;
        if (this.r == null) {
            CheckBoxBase checkBoxBase = new CheckBoxBase(20, this.a.D, null);
            this.r = checkBoxBase;
            checkBoxBase.h(xrb.Yl, xrb.z5, xrb.k7);
            this.r.d(10);
            this.r.k(true);
            this.r.i(hl.M(5.0f));
        }
        this.r.f(-1, z, false);
        h0();
    }

    public final void d0(String str) {
        CharSequence text;
        String str2;
        int i;
        Layout.Alignment alignment;
        wo9 wo9Var = this.a;
        wo9Var.x.setTextSize(hl.M(qia.S0));
        Layout a = a();
        if (a == null) {
            text = null;
        } else {
            text = a.getText();
        }
        if (!TextUtils.isEmpty(str) && (text instanceof Spanned) && text.length() > 0) {
            for (to9 to9Var : (to9[]) ((Spanned) text).getSpans(0, 1, to9.class)) {
                if (TLObject.hasFlag(to9Var.b, 16)) {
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
            boolean H = wo9Var.H();
            Rect rect = this.b;
            if (H) {
                i = rect.right;
            } else {
                i = rect.left;
            }
            i2 = Math.max(i, hl.M(wo9Var.M + 4));
        }
        int i3 = i2;
        TextPaint textPaint = wo9Var.x;
        if (wo9Var.H()) {
            alignment = Layout.Alignment.ALIGN_NORMAL;
        } else {
            alignment = Layout.Alignment.ALIGN_OPPOSITE;
        }
        this.d = new StaticLayout(str2, textPaint, i3, alignment, 1.0f, 0.0f, false);
        this.f = hl.M(wo9Var.M + 4);
        this.h = 0;
        for (int i4 = 0; i4 < this.d.getLineCount(); i4++) {
            this.f = Math.min(this.f, (int) this.d.getLineLeft(i4));
            this.h = Math.max(this.h, (int) this.d.getLineRight(i4));
        }
        h0();
    }

    @Override
    public final boolean e() {
        return this.N;
    }

    public void e0() {
        this.R = this.P;
        this.S = this.Q;
        this.U = this.T;
    }

    @Override
    public final View f() {
        return null;
    }

    public final void f0() {
        if (!p()) {
            return;
        }
        wo9 wo9Var = this.a;
        if (!ef7.s1(wo9Var.a).D4()) {
            new io8(43, wo9Var.D, wo9Var.E.getContext()).show();
            return;
        }
        boolean z = !H();
        TLObject tLObject = this.H;
        if (tLObject instanceof TL_iv.PageListItem) {
            ((TL_iv.PageListItem) tLObject).checked = z;
        } else if (tLObject instanceof TL_iv.PageListOrderedItem) {
            ((TL_iv.PageListOrderedItem) tLObject).checked = z;
        }
        View view = wo9Var.Q;
        if (view != null) {
            this.r.a = view;
        }
        this.r.f(-1, z, true);
        View view2 = wo9Var.Q;
        if (view2 != null) {
            view2.invalidate();
        }
        View view3 = wo9Var.Q;
        if (view3 != null) {
            view3.performHapticFeedback(3, 2);
        }
        wo9Var.F.M1(wo9Var.E, new x68((byte) 5, this, z));
    }

    @Override
    public final String g() {
        return this.M;
    }

    public final boolean g0(android.view.MotionEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sn9.g0(android.view.MotionEvent):boolean");
    }

    public final void h0() {
        StaticLayout staticLayout = this.d;
        Rect rect = this.b;
        wo9 wo9Var = this.a;
        if (staticLayout != null) {
            if (a() != null && a().getLineCount() > 0 && this.d.getLineCount() > 0) {
                this.e = (a().getLineBaseline(0) + I()) - this.d.getLineBaseline(0);
            } else {
                this.e = (Math.min(hl.M(wo9Var.M + 14), (J() - rect.top) - rect.bottom) - this.d.getHeight()) / 2.0f;
            }
        }
        if (this.r != null) {
            if (a() != null && a().getLineCount() > 0) {
                this.s = (a().getLineBaseline(0) + I()) - (hl.M(20.0f) * 0.7f);
                return;
            }
            this.s = (Math.min(hl.M(wo9Var.M + 14), (J() - rect.top) - rect.bottom) - hl.M(20.0f)) / 2.0f;
        }
    }

    public final void o(View view) {
        View view2 = this.Y;
        if (view2 == view) {
            return;
        }
        if (view2 != null) {
            W();
            CheckBoxBase checkBoxBase = this.r;
            if (checkBoxBase != null) {
                checkBoxBase.l = false;
            }
            this.Y = null;
        }
        this.Y = view;
        CheckBoxBase checkBoxBase2 = this.r;
        if (checkBoxBase2 != null) {
            checkBoxBase2.a = view;
            checkBoxBase2.l = true;
        }
        U();
    }

    public final boolean p() {
        wo9 wo9Var;
        fc2 fc2Var;
        zb2 zb2Var;
        if (this.r != null && this.H != null && (fc2Var = (wo9Var = this.a).E) != null && (zb2Var = wo9Var.F) != null && zb2Var.w0(fc2Var)) {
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
        wo9 wo9Var = this.a;
        boolean H = wo9Var.H();
        TextPaint textPaint = wo9Var.x;
        float M = (((wo9Var.C + wo9Var.T) - hl.M(14.0f)) - rect.right) - rect.left;
        if (this.d != null) {
            textPaint.setTextSize(hl.M(qia.S0));
            if (wo9Var.D()) {
                i3 = xrb.Wc;
            } else {
                i3 = xrb.Vc;
            }
            textPaint.setColor(xrb.v0(i3, wo9Var.D));
            canvas.save();
            int i4 = 0;
            if (!this.x && !this.y) {
                float O2 = hl.O(5.0f);
                if (H) {
                    O = (this.n + M) - hl.O(0.5f);
                    f3 = O2 / 2.0f;
                } else {
                    O = (O2 / 2.0f) + hl.O(0.5f);
                    f3 = this.n;
                }
                canvas.drawCircle(O - f3, (this.e + this.d.getLineBaseline(0)) - (hl.M(qia.S0) * 0.35f), O2 / 2.0f, textPaint);
            } else if (H) {
                float M2 = (hl.M(0.0f) + M) - this.f;
                if (this.r != null) {
                    i4 = hl.M(26.0f);
                }
                canvas.translate(M2 + i4, this.e);
                this.d.draw(canvas);
            } else {
                canvas.translate((hl.M(0.0f) - this.n) - this.f, this.e);
                this.d.draw(canvas);
            }
            canvas.restore();
        }
        if (this.r != null) {
            if (H) {
                i2 = (int) (M + hl.M(6.0f));
            } else {
                i2 = -hl.M(26.0f);
            }
            this.I.set(i2 - hl.M(6.0f), this.s - hl.M(6.0f), hl.M(6.0f) + hl.M(20.0f) + i2, this.s + hl.M(20.0f) + hl.M(6.0f));
            View view = wo9Var.Q;
            if (view != null) {
                CheckBoxBase checkBoxBase = this.r;
                if (checkBoxBase.a == null) {
                    checkBoxBase.a = view;
                }
            }
            w41 w41Var = this.K;
            if (w41Var != null) {
                f2 = w41Var.a(0.1f);
            } else {
                f2 = 1.0f;
            }
            canvas.save();
            canvas.scale(f2, f2, hl.M(10.0f) + i2, this.s + hl.M(10.0f));
            this.r.e(i2, (int) this.s, hl.M(20.0f), hl.M(20.0f));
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
        vo9 vo9Var;
        dm dmVar;
        iqb[] N = N();
        if (N == null) {
            return false;
        }
        boolean z = false;
        for (iqb iqbVar : N) {
            if ((iqbVar instanceof vo9) && (dmVar = (vo9Var = (vo9) iqbVar).F) != null && !dmVar.a.isEmpty()) {
                canvas.save();
                canvas.translate(vo9Var.c, vo9Var.d - this.P);
                hm.drawAnimatedEmojis(canvas, vo9Var.b, vo9Var.F, 0.0f, vo9Var.x, 0.0f, 0.0f, 0.0f, 1.0f, colorFilter);
                canvas.restore();
                z = true;
            }
        }
        return z;
    }

    public void u(Canvas canvas) {
        int i;
        gl7 gl7Var = this.L;
        if (gl7Var != null && gl7Var.h && gl7Var.d(this) >= 0) {
            if (gl7Var.i(this)) {
                float f = 0.0f;
                if (gl7Var.g(this)) {
                    if (gl7Var.g(this)) {
                        i = gl7Var.e;
                    } else {
                        i = -1;
                    }
                    if (gl7Var.g(this)) {
                        f = gl7Var.f;
                    }
                    s(canvas, i, f);
                    return;
                }
                float c = gl7Var.c(this);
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

    public boolean v(CharacterStyle characterStyle, int i, kn9 kn9Var) {
        vo9 vo9Var;
        iqb[] N = N();
        if (N != null) {
            for (iqb iqbVar : N) {
                if (iqbVar instanceof vo9) {
                    if (((vo9) iqbVar).o(characterStyle, kn9Var)) {
                        Rect rect = this.b;
                        kn9Var.e = rect.left - vo9Var.f;
                        kn9Var.f = i + rect.top;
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
            float f = this.P;
            rect.set(i3, (int) f, this.c + i3, (int) (f + J()));
        } else {
            if (checkBoxBase == null) {
                i2 = 0;
            } else {
                i2 = 1;
            }
            C(i - i2, rect);
        }
        wo9 wo9Var = this.a;
        int i4 = wo9Var.C + wo9Var.T;
        int min = Math.min(i4, Math.max(rect.left, -wo9Var.S));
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
            m(spannableStringBuilder);
            if (spannableStringBuilder.length() > 0) {
                return spannableStringBuilder;
            }
            return xd6.M0(2131754899, null);
        }
        if (checkBoxBase == null) {
            i2 = 0;
        } else {
            i2 = 1;
        }
        return F(i - i2);
    }

    public CharSequence z() {
        String M0;
        int i = this.F;
        String str = null;
        if (i == 0) {
            M0 = null;
        } else {
            M0 = xd6.M0(i, null);
        }
        int i2 = this.G;
        if (i2 != 0) {
            str = xd6.M0(i2, null);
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

    public void m(SpannableStringBuilder spannableStringBuilder) {
    }
}
