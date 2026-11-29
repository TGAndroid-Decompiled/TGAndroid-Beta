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
public final class bv extends View implements qr3, bpb {
    public int E;
    public int F;
    public int G;
    public int H;
    public byte I;
    public boolean J;
    public final int K;
    public TL_iv.pageBlockAudio L;
    public TLRPC.Document M;
    public s67 N;
    public final rk5 a;
    public final ey b;
    public bx c;
    public bx d;
    public final RadialProgress2 e;
    public final k1a f;
    public boolean h;
    public int n;
    public final int r;
    public int s;
    public String w;
    public bx x;
    public StaticLayout y;

    public bv(Activity activity, rk5 rk5Var, ey eyVar) {
        super(activity);
        this.r = hm.L(58.0f);
        this.a = rk5Var;
        this.b = eyVar;
        RadialProgress2 radialProgress2 = new RadialProgress2(this, null);
        this.e = radialProgress2;
        radialProgress2.setCircleRadius(hm.L(24.0f));
        this.K = sr3.q(((o) rk5Var).Y).k();
        k1a k1aVar = new k1a(this);
        this.f = k1aVar;
        k1aVar.h = new m0(this, (byte) 21);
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
    public final void A(boolean z) {
        a(true);
    }

    @Override
    public final void N(String str) {
        this.e.o(true, 1.0f);
        a(true);
    }

    public final void a(boolean z) {
        int i = ((o) this.a).Y;
        String r = ad4.r(null, this.M);
        ad4.G(i);
        boolean exists = ad4.J(this.M, null, true, true).exists();
        boolean isEmpty = TextUtils.isEmpty(r);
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
            sr3.q(i).a(r, null, this);
            if (!ad4.G(i).S(r)) {
                this.I = (byte) 2;
                radialProgress2.o(z, 0.0f);
                radialProgress2.setIcon(getIconForCurrentState(), false, z);
            } else {
                this.I = (byte) 3;
                Float s = dp5.z().s(r);
                if (s != null) {
                    radialProgress2.o(z, s.floatValue());
                } else {
                    radialProgress2.o(z, 0.0f);
                }
                radialProgress2.setIcon(getIconForCurrentState(), true, z);
            }
        }
        b();
    }

    public final void b() {
        s67 s67Var;
        int i;
        if (this.M != null && (s67Var = this.N) != null) {
            k1a k1aVar = this.f;
            if (!k1aVar.e) {
                k1aVar.g(s67Var.b0);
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
            String g0 = hm.g0(i, false, false);
            String str = this.w;
            if (str == null || !str.equals(g0)) {
                this.w = g0;
                TextPaint textPaint = o.g1;
                textPaint.setTextSize(hm.L(16.0f));
                this.y = new StaticLayout(g0, textPaint, (int) Math.ceil(textPaint.measureText(g0)), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            }
            TextPaint textPaint2 = o.g1;
            ((o) this.a).getClass();
            textPaint2.setColor(brb.w0(null, brb.G6, false));
            invalidate();
        }
    }

    public s67 getMessageObject() {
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
        bx bxVar = this.x;
        if (bxVar != null) {
            arrayList.add(bxVar);
        }
        bx bxVar2 = this.c;
        if (bxVar2 != null) {
            arrayList.add(bxVar2);
        }
        bx bxVar3 = this.d;
        if (bxVar3 != null) {
            arrayList.add(bxVar3);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a(false);
        bx bxVar = this.x;
        if (bxVar != null) {
            bxVar.i(this);
        }
        bx bxVar2 = this.c;
        if (bxVar2 != null) {
            bxVar2.i(this);
        }
        bx bxVar3 = this.d;
        if (bxVar3 != null) {
            bxVar3.i(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        sr3.q(((o) this.a).Y).v(this);
        bx bxVar = this.x;
        if (bxVar != null) {
            bxVar.f(this);
        }
        bx bxVar2 = this.c;
        if (bxVar2 != null) {
            bxVar2.f(this);
        }
        bx bxVar3 = this.d;
        if (bxVar3 != null) {
            bxVar3.f(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.L == null) {
            return;
        }
        int i = brb.Ze;
        int i2 = brb.af;
        int i3 = brb.ld;
        int i4 = brb.md;
        RadialProgress2 radialProgress2 = this.e;
        radialProgress2.g(i, i2, i3, i4);
        int i5 = brb.se;
        rk5 rk5Var = this.a;
        ((o) rk5Var).getClass();
        radialProgress2.d = brb.u0(i5);
        radialProgress2.draw(canvas);
        canvas.save();
        canvas.translate(this.E, this.F);
        int i6 = brb.le;
        ((o) rk5Var).getClass();
        int u0 = brb.u0(i6);
        int i7 = brb.me;
        ((o) rk5Var).getClass();
        int u02 = brb.u0(i7);
        int i8 = brb.oe;
        ((o) rk5Var).getClass();
        int u03 = brb.u0(i8);
        ((o) rk5Var).getClass();
        int u04 = brb.u0(i8);
        int i9 = brb.ne;
        ((o) rk5Var).getClass();
        int u05 = brb.u0(i9);
        k1a k1aVar = this.f;
        k1aVar.f(u0, u02, u03, u04, u05);
        k1aVar.b(canvas);
        canvas.restore();
        if (this.y != null) {
            canvas.save();
            canvas.translate(hm.L(54.0f) + this.G, hm.L(6.0f) + this.F);
            this.y.draw(canvas);
            canvas.restore();
        }
        int i10 = 0;
        if (this.x != null) {
            canvas.save();
            this.x.s = hm.L(54.0f) + this.G;
            this.x.w = this.F - hm.L(16.0f);
            bx bxVar = this.x;
            canvas.translate(bxVar.s, bxVar.w);
            o.s(rk5Var, canvas, this, 0);
            this.x.d(canvas, this);
            canvas.restore();
            i10 = 1;
        }
        bx bxVar2 = this.c;
        int i11 = this.r;
        if (bxVar2 != null) {
            canvas.save();
            bx bxVar3 = this.c;
            int i12 = this.n;
            bxVar3.s = i12;
            bxVar3.w = i11;
            canvas.translate(i12, i11);
            o.s(rk5Var, canvas, this, i10);
            this.c.d(canvas, this);
            canvas.restore();
            i10++;
        }
        if (this.d != null) {
            canvas.save();
            bx bxVar4 = this.d;
            int i13 = this.n;
            bxVar4.s = i13;
            int i14 = this.s;
            bxVar4.w = i11 + i14;
            canvas.translate(i13, i11 + i14);
            o.s(rk5Var, canvas, this, i10);
            this.d.d(canvas, this);
            canvas.restore();
        }
        o.r(canvas, rk5Var, this.L, getMeasuredHeight());
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder(nd6.M0(2131754869, null));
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
        int L;
        Layout.Alignment alignment;
        SpannableStringBuilder spannableStringBuilder;
        int size = View.MeasureSpec.getSize(i);
        int L2 = hm.L(54.0f);
        TL_iv.pageBlockAudio pageblockaudio = this.L;
        if (pageblockaudio != null) {
            int i4 = pageblockaudio.level;
            if (i4 > 0) {
                L = hm.L(18.0f) + hm.L(i4 * 14);
                this.n = L;
            } else {
                L = hm.L(18.0f);
                this.n = L;
            }
            int L3 = (size - L) - hm.L(18.0f);
            int L4 = hm.L(44.0f);
            this.G = hm.L(16.0f);
            int L5 = hm.L(5.0f);
            this.H = L5;
            int i5 = this.G;
            this.e.p(i5, L5, i5 + L4, L5 + L4);
            TL_iv.pageBlockAudio pageblockaudio2 = this.L;
            bx m = o.m(this.a, this, null, pageblockaudio2.caption.text, L3, this.r, pageblockaudio2, this.b);
            this.c = m;
            if (m != null) {
                int height = this.c.d.getHeight() + hm.L(8.0f);
                this.s = height;
                L2 = mk9.w(8.0f, height, L2);
            }
            i3 = L2;
            TL_iv.pageBlockAudio pageblockaudio3 = this.L;
            TL_iv.RichText richText = pageblockaudio3.caption.credit;
            int i6 = this.r + this.s;
            if (this.b.H) {
                alignment = i3b.a();
            } else {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            }
            Layout.Alignment alignment2 = alignment;
            bx n = o.n(this.a, this, null, richText, L3, i6, pageblockaudio3, alignment2, 0, this.b);
            this.d = n;
            if (n != null) {
                i3 += this.d.d.getHeight() + hm.L(4.0f);
            }
            if (!this.h && this.L.level <= 0) {
                i3 += hm.L(8.0f);
            }
            String w1 = this.N.w1(false);
            String y1 = this.N.y1(false);
            int w = mk9.w(50.0f, this.G, L4);
            this.E = w;
            int L6 = (size - w) - hm.L(18.0f);
            if (TextUtils.isEmpty(y1) && TextUtils.isEmpty(w1)) {
                this.x = null;
                this.F = ((L4 - hm.L(30.0f)) / 2) + this.H;
            } else {
                if (!TextUtils.isEmpty(y1) && !TextUtils.isEmpty(w1)) {
                    spannableStringBuilder = new SpannableStringBuilder(te4.p(w1, " - ", y1));
                } else if (!TextUtils.isEmpty(y1)) {
                    spannableStringBuilder = new SpannableStringBuilder(y1);
                } else {
                    spannableStringBuilder = new SpannableStringBuilder(w1);
                }
                if (!TextUtils.isEmpty(w1)) {
                    spannableStringBuilder.setSpan(new bbc(hm.o()), 0, w1.length(), 18);
                }
                CharSequence ellipsize = TextUtils.ellipsize(spannableStringBuilder, brb.O2, L6, TextUtils.TruncateAt.END);
                bx bxVar = new bx(this.a);
                this.x = bxVar;
                bxVar.d = new StaticLayout(ellipsize, o.g1, L6, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                this.x.n = this.L;
                this.F = hm.L(11.0f) + ((L4 - hm.L(30.0f)) / 2) + this.H;
            }
            this.f.h(L6, hm.L(30.0f));
        } else {
            i3 = 1;
        }
        setMeasuredDimension(size, i3);
        b();
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bv.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void l(long j, long j2) {
    }
}
