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
public final class au extends View implements qr3, arb {
    public int E;
    public int F;
    public int G;
    public int H;
    public byte I;
    public boolean J;
    public final int K;
    public TL_iv.pageBlockAudio L;
    public TLRPC.Document M;
    public z77 N;
    public final xl5 a;
    public final cx b;
    public aw c;
    public aw d;
    public final RadialProgress2 e;
    public final i3a f;
    public boolean h;
    public int n;
    public final int r;
    public int s;
    public String w;
    public aw x;
    public StaticLayout y;

    public au(Activity activity, xl5 xl5Var, cx cxVar) {
        super(activity);
        this.r = gl.M(58.0f);
        this.a = xl5Var;
        this.b = cxVar;
        RadialProgress2 radialProgress2 = new RadialProgress2(this, null);
        this.e = radialProgress2;
        radialProgress2.setCircleRadius(gl.M(24.0f));
        this.K = sr3.q(((o) xl5Var).Y).k();
        i3a i3aVar = new i3a(this);
        this.f = i3aVar;
        i3aVar.h = new m0(this, (byte) 19);
    }

    private int getIconForCurrentState() {
        byte b = this.I;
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
    public final void B(boolean z) {
        a(true);
    }

    @Override
    public final void N(String str) {
        this.e.o(true, 1.0f);
        a(true);
    }

    public final void a(boolean z) {
        int i = ((o) this.a).Y;
        String s = ud4.s(null, this.M);
        ud4.H(i);
        boolean exists = ud4.L(this.M, null, true, true).exists();
        boolean isEmpty = TextUtils.isEmpty(s);
        RadialProgress2 radialProgress2 = this.e;
        if (isEmpty) {
            radialProgress2.setIcon(4, false, false);
            return;
        }
        if (exists) {
            sr3.q(i).v(this);
            boolean H = MediaController.z().H(this.N);
            if (H && (!H || !MediaController.z().G())) {
                this.I = (byte) 1;
            } else {
                this.I = (byte) 0;
            }
            radialProgress2.setIcon(getIconForCurrentState(), false, z);
        } else {
            sr3.q(i).a(s, null, this);
            if (!ud4.H(i).U(s)) {
                this.I = (byte) 2;
                radialProgress2.o(z, 0.0f);
                radialProgress2.setIcon(getIconForCurrentState(), false, z);
            } else {
                this.I = (byte) 3;
                Float s2 = hq5.z().s(s);
                if (s2 != null) {
                    radialProgress2.o(z, s2.floatValue());
                } else {
                    radialProgress2.o(z, 0.0f);
                }
                radialProgress2.setIcon(getIconForCurrentState(), true, z);
            }
        }
        b();
    }

    public final void b() {
        z77 z77Var;
        int i;
        if (this.M != null && (z77Var = this.N) != null) {
            i3a i3aVar = this.f;
            if (!i3aVar.e) {
                i3aVar.g(z77Var.b0);
            }
            if (MediaController.z().H(this.N)) {
                i = this.N.i0;
            } else {
                int i2 = 0;
                while (true) {
                    if (i2 < this.M.attributes.size()) {
                        TLRPC.DocumentAttribute documentAttribute = this.M.attributes.get(i2);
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
            String h0 = gl.h0(i, false, false);
            String str = this.w;
            if (str == null || !str.equals(h0)) {
                this.w = h0;
                TextPaint textPaint = o.g1;
                textPaint.setTextSize(gl.M(16.0f));
                this.y = new StaticLayout(h0, textPaint, (int) Math.ceil(textPaint.measureText(h0)), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            }
            TextPaint textPaint2 = o.g1;
            ((o) this.a).getClass();
            textPaint2.setColor(zsb.w0(null, zsb.G6, false));
            invalidate();
        }
    }

    public z77 getMessageObject() {
        return this.N;
    }

    @Override
    public int getObserverTag() {
        return this.K;
    }

    @Override
    public final void h(long j, long j2) {
        this.e.o(true, Math.min(1.0f, ((float) j) / ((float) j2)));
        if (this.I != 3) {
            a(true);
        }
    }

    @Override
    public final void k(ArrayList arrayList) {
        aw awVar = this.x;
        if (awVar != null) {
            arrayList.add(awVar);
        }
        aw awVar2 = this.c;
        if (awVar2 != null) {
            arrayList.add(awVar2);
        }
        aw awVar3 = this.d;
        if (awVar3 != null) {
            arrayList.add(awVar3);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a(false);
        aw awVar = this.x;
        if (awVar != null) {
            awVar.k(this);
        }
        aw awVar2 = this.c;
        if (awVar2 != null) {
            awVar2.k(this);
        }
        aw awVar3 = this.d;
        if (awVar3 != null) {
            awVar3.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        sr3.q(((o) this.a).Y).v(this);
        aw awVar = this.x;
        if (awVar != null) {
            awVar.h(this);
        }
        aw awVar2 = this.c;
        if (awVar2 != null) {
            awVar2.h(this);
        }
        aw awVar3 = this.d;
        if (awVar3 != null) {
            awVar3.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.L == null) {
            return;
        }
        int i = zsb.Ze;
        int i2 = zsb.af;
        int i3 = zsb.ld;
        int i4 = zsb.md;
        RadialProgress2 radialProgress2 = this.e;
        radialProgress2.g(i, i2, i3, i4);
        int i5 = zsb.se;
        xl5 xl5Var = this.a;
        ((o) xl5Var).getClass();
        radialProgress2.d = zsb.u0(i5);
        radialProgress2.draw(canvas);
        canvas.save();
        canvas.translate(this.E, this.F);
        int i6 = zsb.le;
        ((o) xl5Var).getClass();
        int u0 = zsb.u0(i6);
        int i7 = zsb.me;
        ((o) xl5Var).getClass();
        int u02 = zsb.u0(i7);
        int i8 = zsb.oe;
        ((o) xl5Var).getClass();
        int u03 = zsb.u0(i8);
        ((o) xl5Var).getClass();
        int u04 = zsb.u0(i8);
        int i9 = zsb.ne;
        ((o) xl5Var).getClass();
        int u05 = zsb.u0(i9);
        i3a i3aVar = this.f;
        i3aVar.f(u0, u02, u03, u04, u05);
        i3aVar.b(canvas);
        canvas.restore();
        if (this.y != null) {
            canvas.save();
            canvas.translate(gl.M(54.0f) + this.G, gl.M(6.0f) + this.F);
            this.y.draw(canvas);
            canvas.restore();
        }
        int i10 = 0;
        if (this.x != null) {
            canvas.save();
            this.x.s = gl.M(54.0f) + this.G;
            this.x.w = this.F - gl.M(16.0f);
            aw awVar = this.x;
            canvas.translate(awVar.s, awVar.w);
            o.s(xl5Var, canvas, this, 0);
            this.x.d(canvas, this);
            canvas.restore();
            i10 = 1;
        }
        aw awVar2 = this.c;
        int i11 = this.r;
        if (awVar2 != null) {
            canvas.save();
            aw awVar3 = this.c;
            int i12 = this.n;
            awVar3.s = i12;
            awVar3.w = i11;
            canvas.translate(i12, i11);
            o.s(xl5Var, canvas, this, i10);
            this.c.d(canvas, this);
            canvas.restore();
            i10++;
        }
        if (this.d != null) {
            canvas.save();
            aw awVar4 = this.d;
            int i13 = this.n;
            awVar4.s = i13;
            int i14 = this.s;
            awVar4.w = i11 + i14;
            canvas.translate(i13, i11 + i14);
            o.s(xl5Var, canvas, this, i10);
            this.d.d(canvas, this);
            canvas.restore();
        }
        o.r(canvas, xl5Var, this.L, getMeasuredHeight());
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder(ue6.M0(2131754869, null));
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
        int M2 = gl.M(54.0f);
        TL_iv.pageBlockAudio pageblockaudio = this.L;
        if (pageblockaudio != null) {
            int i4 = pageblockaudio.level;
            if (i4 > 0) {
                M = gl.M(18.0f) + gl.M(i4 * 14);
                this.n = M;
            } else {
                M = gl.M(18.0f);
                this.n = M;
            }
            int M3 = (size - M) - gl.M(18.0f);
            int M4 = gl.M(44.0f);
            this.G = gl.M(16.0f);
            int M5 = gl.M(5.0f);
            this.H = M5;
            int i5 = this.G;
            this.e.p(i5, M5, i5 + M4, M5 + M4);
            TL_iv.pageBlockAudio pageblockaudio2 = this.L;
            aw m = o.m(this.a, this, null, pageblockaudio2.caption.text, M3, this.r, pageblockaudio2, this.b);
            this.c = m;
            if (m != null) {
                int height = this.c.d.getHeight() + gl.M(8.0f);
                this.s = height;
                M2 = jm9.v(8.0f, height, M2);
            }
            i3 = M2;
            TL_iv.pageBlockAudio pageblockaudio3 = this.L;
            TL_iv.RichText richText = pageblockaudio3.caption.credit;
            int i6 = this.r + this.s;
            if (this.b.H) {
                alignment = j5b.a();
            } else {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            }
            Layout.Alignment alignment2 = alignment;
            aw n = o.n(this.a, this, null, richText, M3, i6, pageblockaudio3, alignment2, 0, this.b);
            this.d = n;
            if (n != null) {
                i3 += this.d.d.getHeight() + gl.M(4.0f);
            }
            if (!this.h && this.L.level <= 0) {
                i3 += gl.M(8.0f);
            }
            String w1 = this.N.w1(false);
            String y1 = this.N.y1(false);
            int v = jm9.v(50.0f, this.G, M4);
            this.E = v;
            int M6 = (size - v) - gl.M(18.0f);
            if (TextUtils.isEmpty(y1) && TextUtils.isEmpty(w1)) {
                this.x = null;
                this.F = ((M4 - gl.M(30.0f)) / 2) + this.H;
            } else {
                if (!TextUtils.isEmpty(y1) && !TextUtils.isEmpty(w1)) {
                    spannableStringBuilder = new SpannableStringBuilder(nf4.q(w1, " - ", y1));
                } else if (!TextUtils.isEmpty(y1)) {
                    spannableStringBuilder = new SpannableStringBuilder(y1);
                } else {
                    spannableStringBuilder = new SpannableStringBuilder(w1);
                }
                if (!TextUtils.isEmpty(w1)) {
                    spannableStringBuilder.setSpan(new zcc(gl.o()), 0, w1.length(), 18);
                }
                CharSequence ellipsize = TextUtils.ellipsize(spannableStringBuilder, zsb.O2, M6, TextUtils.TruncateAt.END);
                aw awVar = new aw(this.a);
                this.x = awVar;
                awVar.d = new StaticLayout(ellipsize, o.g1, M6, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                this.x.n = this.L;
                this.F = gl.M(11.0f) + ((M4 - gl.M(30.0f)) / 2) + this.H;
            }
            this.f.h(M6, gl.M(30.0f));
        } else {
            i3 = 1;
        }
        setMeasuredDimension(size, i3);
        b();
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.au.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void l(long j, long j2) {
    }
}
