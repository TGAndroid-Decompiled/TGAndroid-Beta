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
public final class tu extends View implements qs3, stb {
    public int E;
    public int F;
    public int G;
    public int H;
    public byte I;
    public boolean J;
    public final int K;
    public TL_iv.pageBlockAudio L;
    public TLRPC.Document M;
    public k97 N;
    public final gn5 a;
    public final vx b;
    public tw c;
    public tw d;
    public final RadialProgress2 e;
    public final u5a f;
    public boolean h;
    public int n;
    public final int r;
    public int s;
    public String w;
    public tw x;
    public StaticLayout y;

    public tu(Activity activity, gn5 gn5Var, vx vxVar) {
        super(activity);
        this.r = ul.M(58.0f);
        this.a = gn5Var;
        this.b = vxVar;
        RadialProgress2 radialProgress2 = new RadialProgress2(this, null);
        this.e = radialProgress2;
        radialProgress2.setCircleRadius(ul.M(24.0f));
        this.K = ss3.q(((o) gn5Var).Y).k();
        u5a u5aVar = new u5a(this);
        this.f = u5aVar;
        u5aVar.h = new m0(this, (byte) 18);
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
    public final void C(boolean z) {
        a(true);
    }

    @Override
    public final void O(String str) {
        this.e.o(true, 1.0f);
        a(true);
    }

    public final void a(boolean z) {
        int i = ((o) this.a).Y;
        String s = df4.s(null, this.M);
        df4.H(i);
        boolean exists = df4.L(this.M, null, true, true).exists();
        boolean isEmpty = TextUtils.isEmpty(s);
        RadialProgress2 radialProgress2 = this.e;
        if (isEmpty) {
            radialProgress2.setIcon(4, false, false);
            return;
        }
        if (exists) {
            ss3.q(i).v(this);
            boolean H = MediaController.z().H(this.N);
            if (H && (!H || !MediaController.z().G())) {
                this.I = (byte) 1;
            } else {
                this.I = (byte) 0;
            }
            radialProgress2.setIcon(getIconForCurrentState(), false, z);
        } else {
            ss3.q(i).a(s, null, this);
            if (!df4.H(i).U(s)) {
                this.I = (byte) 2;
                radialProgress2.o(z, 0.0f);
                radialProgress2.setIcon(getIconForCurrentState(), false, z);
            } else {
                this.I = (byte) 3;
                Float s2 = rr5.z().s(s);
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
        k97 k97Var;
        int i;
        if (this.M != null && (k97Var = this.N) != null) {
            u5a u5aVar = this.f;
            if (!u5aVar.e) {
                u5aVar.g(k97Var.b0);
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
            String h0 = ul.h0(i, false, false);
            String str = this.w;
            if (str == null || !str.equals(h0)) {
                this.w = h0;
                TextPaint textPaint = o.g1;
                textPaint.setTextSize(ul.M(16.0f));
                this.y = new StaticLayout(h0, textPaint, (int) Math.ceil(textPaint.measureText(h0)), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            }
            TextPaint textPaint2 = o.g1;
            ((o) this.a).getClass();
            textPaint2.setColor(svb.x0(null, svb.G6, false));
            invalidate();
        }
    }

    public k97 getMessageObject() {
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
    public final void j(ArrayList arrayList) {
        tw twVar = this.x;
        if (twVar != null) {
            arrayList.add(twVar);
        }
        tw twVar2 = this.c;
        if (twVar2 != null) {
            arrayList.add(twVar2);
        }
        tw twVar3 = this.d;
        if (twVar3 != null) {
            arrayList.add(twVar3);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a(false);
        tw twVar = this.x;
        if (twVar != null) {
            twVar.k(this);
        }
        tw twVar2 = this.c;
        if (twVar2 != null) {
            twVar2.k(this);
        }
        tw twVar3 = this.d;
        if (twVar3 != null) {
            twVar3.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ss3.q(((o) this.a).Y).v(this);
        tw twVar = this.x;
        if (twVar != null) {
            twVar.h(this);
        }
        tw twVar2 = this.c;
        if (twVar2 != null) {
            twVar2.h(this);
        }
        tw twVar3 = this.d;
        if (twVar3 != null) {
            twVar3.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.L == null) {
            return;
        }
        int i = svb.Ze;
        int i2 = svb.af;
        int i3 = svb.ld;
        int i4 = svb.md;
        RadialProgress2 radialProgress2 = this.e;
        radialProgress2.g(i, i2, i3, i4);
        int i5 = svb.se;
        gn5 gn5Var = this.a;
        ((o) gn5Var).getClass();
        radialProgress2.d = svb.v0(i5);
        radialProgress2.draw(canvas);
        canvas.save();
        canvas.translate(this.E, this.F);
        int i6 = svb.le;
        ((o) gn5Var).getClass();
        int v0 = svb.v0(i6);
        int i7 = svb.me;
        ((o) gn5Var).getClass();
        int v02 = svb.v0(i7);
        int i8 = svb.oe;
        ((o) gn5Var).getClass();
        int v03 = svb.v0(i8);
        ((o) gn5Var).getClass();
        int v04 = svb.v0(i8);
        int i9 = svb.ne;
        ((o) gn5Var).getClass();
        int v05 = svb.v0(i9);
        u5a u5aVar = this.f;
        u5aVar.f(v0, v02, v03, v04, v05);
        u5aVar.b(canvas);
        canvas.restore();
        if (this.y != null) {
            canvas.save();
            canvas.translate(ul.M(54.0f) + this.G, ul.M(6.0f) + this.F);
            this.y.draw(canvas);
            canvas.restore();
        }
        int i10 = 0;
        if (this.x != null) {
            canvas.save();
            this.x.s = ul.M(54.0f) + this.G;
            this.x.w = this.F - ul.M(16.0f);
            tw twVar = this.x;
            canvas.translate(twVar.s, twVar.w);
            o.s(gn5Var, canvas, this, 0);
            this.x.d(canvas, this);
            canvas.restore();
            i10 = 1;
        }
        tw twVar2 = this.c;
        int i11 = this.r;
        if (twVar2 != null) {
            canvas.save();
            tw twVar3 = this.c;
            int i12 = this.n;
            twVar3.s = i12;
            twVar3.w = i11;
            canvas.translate(i12, i11);
            o.s(gn5Var, canvas, this, i10);
            this.c.d(canvas, this);
            canvas.restore();
            i10++;
        }
        if (this.d != null) {
            canvas.save();
            tw twVar4 = this.d;
            int i13 = this.n;
            twVar4.s = i13;
            int i14 = this.s;
            twVar4.w = i11 + i14;
            canvas.translate(i13, i11 + i14);
            o.s(gn5Var, canvas, this, i10);
            this.d.d(canvas, this);
            canvas.restore();
        }
        o.r(canvas, gn5Var, this.L, getMeasuredHeight());
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder(fg6.M0(2131754869, null));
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
        int M2 = ul.M(54.0f);
        TL_iv.pageBlockAudio pageblockaudio = this.L;
        if (pageblockaudio != null) {
            int i4 = pageblockaudio.level;
            if (i4 > 0) {
                M = ul.M(18.0f) + ul.M(i4 * 14);
                this.n = M;
            } else {
                M = ul.M(18.0f);
                this.n = M;
            }
            int M3 = (size - M) - ul.M(18.0f);
            int M4 = ul.M(44.0f);
            this.G = ul.M(16.0f);
            int M5 = ul.M(5.0f);
            this.H = M5;
            int i5 = this.G;
            this.e.p(i5, M5, i5 + M4, M5 + M4);
            TL_iv.pageBlockAudio pageblockaudio2 = this.L;
            tw m = o.m(this.a, this, null, pageblockaudio2.caption.text, M3, this.r, pageblockaudio2, this.b);
            this.c = m;
            if (m != null) {
                int height = this.c.d.getHeight() + ul.M(8.0f);
                this.s = height;
                M2 = to9.w(8.0f, height, M2);
            }
            i3 = M2;
            TL_iv.pageBlockAudio pageblockaudio3 = this.L;
            TL_iv.RichText richText = pageblockaudio3.caption.credit;
            int i6 = this.r + this.s;
            if (this.b.H) {
                alignment = d8b.a();
            } else {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            }
            Layout.Alignment alignment2 = alignment;
            tw n = o.n(this.a, this, null, richText, M3, i6, pageblockaudio3, alignment2, 0, this.b);
            this.d = n;
            if (n != null) {
                i3 += this.d.d.getHeight() + ul.M(4.0f);
            }
            if (!this.h && this.L.level <= 0) {
                i3 += ul.M(8.0f);
            }
            String x1 = this.N.x1(false);
            String z1 = this.N.z1(false);
            int w = to9.w(50.0f, this.G, M4);
            this.E = w;
            int M6 = (size - w) - ul.M(18.0f);
            if (TextUtils.isEmpty(z1) && TextUtils.isEmpty(x1)) {
                this.x = null;
                this.F = ((M4 - ul.M(30.0f)) / 2) + this.H;
            } else {
                if (!TextUtils.isEmpty(z1) && !TextUtils.isEmpty(x1)) {
                    spannableStringBuilder = new SpannableStringBuilder(xg4.p(x1, " - ", z1));
                } else if (!TextUtils.isEmpty(z1)) {
                    spannableStringBuilder = new SpannableStringBuilder(z1);
                } else {
                    spannableStringBuilder = new SpannableStringBuilder(x1);
                }
                if (!TextUtils.isEmpty(x1)) {
                    spannableStringBuilder.setSpan(new vfc(ul.o()), 0, x1.length(), 18);
                }
                CharSequence ellipsize = TextUtils.ellipsize(spannableStringBuilder, svb.O2, M6, TextUtils.TruncateAt.END);
                tw twVar = new tw(this.a);
                this.x = twVar;
                twVar.d = new StaticLayout(ellipsize, o.g1, M6, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                this.x.n = this.L;
                this.F = ul.M(11.0f) + ((M4 - ul.M(30.0f)) / 2) + this.H;
            }
            this.f.h(M6, ul.M(30.0f));
        } else {
            i3 = 1;
        }
        setMeasuredDimension(size, i3);
        b();
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tu.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void m(long j, long j2) {
    }
}
