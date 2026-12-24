package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.RadialProgress2;
import org.telegram.ui.o;
public final class aw extends View implements gx3, l6c {
    public int H;
    public int I;
    public int J;
    public int K;
    public byte L;
    public boolean M;
    public final int N;
    public TL_iv.pageBlockAudio O;
    public TLRPC.Document P;
    public fi7 Q;
    public final iv5 a;
    public final dz b;
    public ay c;
    public ay d;
    public final RadialProgress2 e;
    public final zga f;
    public boolean h;
    public int n;
    public final int r;
    public int s;
    public String w;
    public ay x;
    public StaticLayout y;

    public aw(Activity activity, iv5 iv5Var, dz dzVar) {
        super(activity);
        this.r = cn.M(58.0f);
        this.a = iv5Var;
        this.b = dzVar;
        RadialProgress2 radialProgress2 = new RadialProgress2(this, null);
        this.e = radialProgress2;
        radialProgress2.setCircleRadius(cn.M(24.0f));
        this.N = ix3.q(((o) iv5Var).b0).k();
        zga zgaVar = new zga(this);
        this.f = zgaVar;
        zgaVar.h = new l0(this, (byte) 21);
    }

    private int getIconForCurrentState() {
        byte b = this.L;
        if (b == 1) {
            return 1;
        }
        if (b == 2) {
            return 2;
        }
        if (b == 3) {
            return 3;
        }
        return 0;
    }

    @Override
    public final void G(boolean z) {
        a(true);
    }

    @Override
    public final void S(String str) {
        this.e.n(true, 1.0f);
        a(true);
    }

    public final void a(boolean z) {
        int i = ((o) this.a).b0;
        String t = ok4.t(null, this.P);
        ok4.I(i);
        boolean exists = ok4.M(this.P, null, true, true).exists();
        boolean isEmpty = TextUtils.isEmpty(t);
        RadialProgress2 radialProgress2 = this.e;
        if (isEmpty) {
            radialProgress2.setIcon(4, false, false);
            return;
        }
        if (exists) {
            ix3.q(i).v(this);
            boolean H = MediaController.x().H(this.Q);
            if (H && (!H || !MediaController.x().G())) {
                this.L = (byte) 1;
            } else {
                this.L = (byte) 0;
            }
            radialProgress2.setIcon(getIconForCurrentState(), false, z);
        } else {
            ix3.q(i).a(t, null, this);
            if (!ok4.I(i).V(t)) {
                this.L = (byte) 2;
                radialProgress2.n(z, 0.0f);
                radialProgress2.setIcon(getIconForCurrentState(), false, z);
            } else {
                this.L = (byte) 3;
                Float s = wz5.z().s(t);
                if (s != null) {
                    radialProgress2.n(z, s.floatValue());
                } else {
                    radialProgress2.n(z, 0.0f);
                }
                radialProgress2.setIcon(getIconForCurrentState(), true, z);
            }
        }
        b();
    }

    public final void b() {
        fi7 fi7Var;
        int i;
        if (this.P != null && (fi7Var = this.Q) != null) {
            zga zgaVar = this.f;
            if (!zgaVar.e) {
                zgaVar.g(fi7Var.b0);
            }
            if (MediaController.x().H(this.Q)) {
                i = this.Q.i0;
            } else {
                int i2 = 0;
                while (true) {
                    if (i2 < this.P.attributes.size()) {
                        TLRPC.DocumentAttribute documentAttribute = this.P.attributes.get(i2);
                        if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                            i = (int) documentAttribute.duration;
                            break;
                        }
                        i2++;
                    } else {
                        i = 0;
                        break;
                    }
                }
            }
            String h0 = cn.h0(i, false, false);
            String str = this.w;
            if (str == null || !str.equals(h0)) {
                this.w = h0;
                TextPaint textPaint = o.j1;
                textPaint.setTextSize(cn.M(16.0f));
                this.y = new StaticLayout(h0, textPaint, (int) Math.ceil(textPaint.measureText(h0)), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            }
            TextPaint textPaint2 = o.j1;
            ((o) this.a).getClass();
            textPaint2.setColor(l8c.v0(null, l8c.A6, false));
            invalidate();
        }
    }

    @Override
    public final void g(ArrayList arrayList) {
        ay ayVar = this.x;
        if (ayVar != null) {
            arrayList.add(ayVar);
        }
        ay ayVar2 = this.c;
        if (ayVar2 != null) {
            arrayList.add(ayVar2);
        }
        ay ayVar3 = this.d;
        if (ayVar3 != null) {
            arrayList.add(ayVar3);
        }
    }

    public fi7 getMessageObject() {
        return this.Q;
    }

    @Override
    public int getObserverTag() {
        return this.N;
    }

    @Override
    public final void i(long j, long j2) {
        this.e.n(true, Math.min(1.0f, ((float) j) / ((float) j2)));
        if (this.L != 3) {
            a(true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a(false);
        ay ayVar = this.x;
        if (ayVar != null) {
            ayVar.k(this);
        }
        ay ayVar2 = this.c;
        if (ayVar2 != null) {
            ayVar2.k(this);
        }
        ay ayVar3 = this.d;
        if (ayVar3 != null) {
            ayVar3.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ix3.q(((o) this.a).b0).v(this);
        ay ayVar = this.x;
        if (ayVar != null) {
            ayVar.h(this);
        }
        ay ayVar2 = this.c;
        if (ayVar2 != null) {
            ayVar2.h(this);
        }
        ay ayVar3 = this.d;
        if (ayVar3 != null) {
            ayVar3.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.O == null) {
            return;
        }
        int i = l8c.Te;
        int i2 = l8c.Ue;
        int i3 = l8c.fd;
        int i4 = l8c.gd;
        RadialProgress2 radialProgress2 = this.e;
        radialProgress2.f(i, i2, i3, i4);
        int i5 = l8c.me;
        iv5 iv5Var = this.a;
        ((o) iv5Var).getClass();
        radialProgress2.d = l8c.t0(i5);
        radialProgress2.draw(canvas);
        canvas.save();
        canvas.translate(this.H, this.I);
        int i6 = l8c.fe;
        ((o) iv5Var).getClass();
        int t0 = l8c.t0(i6);
        int i7 = l8c.ge;
        ((o) iv5Var).getClass();
        int t02 = l8c.t0(i7);
        int i8 = l8c.ie;
        ((o) iv5Var).getClass();
        int t03 = l8c.t0(i8);
        ((o) iv5Var).getClass();
        int t04 = l8c.t0(i8);
        int i9 = l8c.he;
        ((o) iv5Var).getClass();
        int t05 = l8c.t0(i9);
        zga zgaVar = this.f;
        zgaVar.f(t0, t02, t03, t04, t05);
        zgaVar.b(canvas);
        canvas.restore();
        if (this.y != null) {
            canvas.save();
            canvas.translate(cn.M(54.0f) + this.J, cn.M(6.0f) + this.I);
            this.y.draw(canvas);
            canvas.restore();
        }
        int i10 = 0;
        if (this.x != null) {
            canvas.save();
            this.x.s = cn.M(54.0f) + this.J;
            this.x.w = this.I - cn.M(16.0f);
            ay ayVar = this.x;
            canvas.translate(ayVar.s, ayVar.w);
            o.s(iv5Var, canvas, this, 0);
            this.x.d(canvas, this);
            canvas.restore();
            i10 = 1;
        }
        ay ayVar2 = this.c;
        int i11 = this.r;
        if (ayVar2 != null) {
            canvas.save();
            ay ayVar3 = this.c;
            int i12 = this.n;
            ayVar3.s = i12;
            ayVar3.w = i11;
            canvas.translate(i12, i11);
            o.s(iv5Var, canvas, this, i10);
            this.c.d(canvas, this);
            canvas.restore();
            i10++;
        }
        if (this.d != null) {
            canvas.save();
            ay ayVar4 = this.d;
            int i13 = this.n;
            ayVar4.s = i13;
            int i14 = this.s;
            ayVar4.w = i11 + i14;
            canvas.translate(i13, i11 + i14);
            o.s(iv5Var, canvas, this, i10);
            this.d.d(canvas, this);
            canvas.restore();
        }
        o.r(canvas, iv5Var, this.O, getMeasuredHeight());
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder(xo6.M0(2131754869, null));
        if (this.x != null) {
            sb.append(", ");
            sb.append(this.x.d.getText());
        }
        if (this.c != null) {
            sb.append(", ");
            sb.append(this.c.d.getText());
        }
        if (this.d != null) {
            sb.append(", ");
            sb.append(this.d.d.getText());
        }
        accessibilityNodeInfo.setText(sb);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int M;
        Layout.Alignment alignment;
        SpannableStringBuilder spannableStringBuilder;
        int size = View.MeasureSpec.getSize(i);
        int M2 = cn.M(54.0f);
        TL_iv.pageBlockAudio pageblockaudio = this.O;
        if (pageblockaudio != null) {
            int i4 = pageblockaudio.level;
            if (i4 > 0) {
                M = cn.M(18.0f) + cn.M(i4 * 14);
                this.n = M;
            } else {
                M = cn.M(18.0f);
                this.n = M;
            }
            int M3 = (size - M) - cn.M(18.0f);
            int M4 = cn.M(44.0f);
            this.J = cn.M(16.0f);
            int M5 = cn.M(5.0f);
            this.K = M5;
            int i5 = this.J;
            this.e.o(i5, M5, i5 + M4, M5 + M4);
            TL_iv.pageBlockAudio pageblockaudio2 = this.O;
            ay m = o.m(this.a, this, null, pageblockaudio2.caption.text, M3, this.r, pageblockaudio2, this.b);
            this.c = m;
            if (m != null) {
                int height = this.c.d.getHeight() + cn.M(8.0f);
                this.s = height;
                M2 = dg9.w(8.0f, height, M2);
            }
            i3 = M2;
            TL_iv.pageBlockAudio pageblockaudio3 = this.O;
            TL_iv.RichText richText = pageblockaudio3.caption.credit;
            int i6 = this.r + this.s;
            if (this.b.K) {
                alignment = ekb.a();
            } else {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            }
            Layout.Alignment alignment2 = alignment;
            ay n = o.n(this.a, this, null, richText, M3, i6, pageblockaudio3, alignment2, 0, this.b);
            this.d = n;
            if (n != null) {
                i3 += this.d.d.getHeight() + cn.M(4.0f);
            }
            if (!this.h && this.O.level <= 0) {
                i3 += cn.M(8.0f);
            }
            String A1 = this.Q.A1(false);
            String C1 = this.Q.C1(false);
            int w = dg9.w(50.0f, this.J, M4);
            this.H = w;
            int M6 = (size - w) - cn.M(18.0f);
            if (TextUtils.isEmpty(C1) && TextUtils.isEmpty(A1)) {
                this.x = null;
                this.I = ((M4 - cn.M(30.0f)) / 2) + this.K;
            } else {
                if (!TextUtils.isEmpty(C1) && !TextUtils.isEmpty(A1)) {
                    spannableStringBuilder = new SpannableStringBuilder(rl4.r(A1, " - ", C1));
                } else if (!TextUtils.isEmpty(C1)) {
                    spannableStringBuilder = new SpannableStringBuilder(C1);
                } else {
                    spannableStringBuilder = new SpannableStringBuilder(A1);
                }
                if (!TextUtils.isEmpty(A1)) {
                    spannableStringBuilder.setSpan(new etc(cn.o()), 0, A1.length(), 18);
                }
                CharSequence ellipsize = TextUtils.ellipsize(spannableStringBuilder, l8c.I2, M6, TextUtils.TruncateAt.END);
                ay ayVar = new ay(this.a);
                this.x = ayVar;
                ayVar.d = new StaticLayout(ellipsize, o.j1, M6, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                this.x.n = this.O;
                this.I = cn.M(11.0f) + ((M4 - cn.M(30.0f)) / 2) + this.K;
            }
            this.f.h(M6, cn.M(30.0f));
        } else {
            i3 = 1;
        }
        setMeasuredDimension(size, i3);
        b();
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aw.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void n(long j, long j2) {
    }
}
