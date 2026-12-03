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
public final class ou extends View implements ls3, yrb {
    public int E;
    public int F;
    public int G;
    public int H;
    public byte I;
    public boolean J;
    public final int K;
    public TL_iv.pageBlockAudio L;
    public TLRPC.Document M;
    public u87 N;
    public final tm5 a;
    public final qx b;
    public ow c;
    public ow d;
    public final RadialProgress2 e;
    public final c4a f;
    public boolean h;
    public int n;
    public final int r;
    public int s;
    public String w;
    public ow x;
    public StaticLayout y;

    public ou(Activity activity, tm5 tm5Var, qx qxVar) {
        super(activity);
        this.r = pl.M(58.0f);
        this.a = tm5Var;
        this.b = qxVar;
        RadialProgress2 radialProgress2 = new RadialProgress2(this, null);
        this.e = radialProgress2;
        radialProgress2.setCircleRadius(pl.M(24.0f));
        this.K = ns3.q(((o) tm5Var).Y).k();
        c4a c4aVar = new c4a(this);
        this.f = c4aVar;
        c4aVar.h = new m0(this, (byte) 19);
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
    public final void O(String str) {
        this.e.o(true, 1.0f);
        a(true);
    }

    public final void a(boolean z) {
        int i = ((o) this.a).Y;
        String s = qe4.s(null, this.M);
        qe4.H(i);
        boolean exists = qe4.L(this.M, null, true, true).exists();
        boolean isEmpty = TextUtils.isEmpty(s);
        RadialProgress2 radialProgress2 = this.e;
        if (isEmpty) {
            radialProgress2.setIcon(4, false, false);
            return;
        }
        if (exists) {
            ns3.q(i).v(this);
            boolean H = MediaController.z().H(this.N);
            if (H && (!H || !MediaController.z().G())) {
                this.I = (byte) 1;
            } else {
                this.I = (byte) 0;
            }
            radialProgress2.setIcon(getIconForCurrentState(), false, z);
        } else {
            ns3.q(i).a(s, null, this);
            if (!qe4.H(i).U(s)) {
                this.I = (byte) 2;
                radialProgress2.o(z, 0.0f);
                radialProgress2.setIcon(getIconForCurrentState(), false, z);
            } else {
                this.I = (byte) 3;
                Float s2 = dr5.z().s(s);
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
        u87 u87Var;
        int i;
        if (this.M != null && (u87Var = this.N) != null) {
            c4a c4aVar = this.f;
            if (!c4aVar.e) {
                c4aVar.g(u87Var.b0);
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
            String h0 = pl.h0(i, false, false);
            String str = this.w;
            if (str == null || !str.equals(h0)) {
                this.w = h0;
                TextPaint textPaint = o.g1;
                textPaint.setTextSize(pl.M(16.0f));
                this.y = new StaticLayout(h0, textPaint, (int) Math.ceil(textPaint.measureText(h0)), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            }
            TextPaint textPaint2 = o.g1;
            ((o) this.a).getClass();
            textPaint2.setColor(wtb.w0(null, wtb.G6, false));
            invalidate();
        }
    }

    public u87 getMessageObject() {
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
        ow owVar = this.x;
        if (owVar != null) {
            arrayList.add(owVar);
        }
        ow owVar2 = this.c;
        if (owVar2 != null) {
            arrayList.add(owVar2);
        }
        ow owVar3 = this.d;
        if (owVar3 != null) {
            arrayList.add(owVar3);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a(false);
        ow owVar = this.x;
        if (owVar != null) {
            owVar.k(this);
        }
        ow owVar2 = this.c;
        if (owVar2 != null) {
            owVar2.k(this);
        }
        ow owVar3 = this.d;
        if (owVar3 != null) {
            owVar3.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ns3.q(((o) this.a).Y).v(this);
        ow owVar = this.x;
        if (owVar != null) {
            owVar.h(this);
        }
        ow owVar2 = this.c;
        if (owVar2 != null) {
            owVar2.h(this);
        }
        ow owVar3 = this.d;
        if (owVar3 != null) {
            owVar3.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.L == null) {
            return;
        }
        int i = wtb.Ze;
        int i2 = wtb.af;
        int i3 = wtb.ld;
        int i4 = wtb.md;
        RadialProgress2 radialProgress2 = this.e;
        radialProgress2.g(i, i2, i3, i4);
        int i5 = wtb.se;
        tm5 tm5Var = this.a;
        ((o) tm5Var).getClass();
        radialProgress2.d = wtb.u0(i5);
        radialProgress2.draw(canvas);
        canvas.save();
        canvas.translate(this.E, this.F);
        int i6 = wtb.le;
        ((o) tm5Var).getClass();
        int u0 = wtb.u0(i6);
        int i7 = wtb.me;
        ((o) tm5Var).getClass();
        int u02 = wtb.u0(i7);
        int i8 = wtb.oe;
        ((o) tm5Var).getClass();
        int u03 = wtb.u0(i8);
        ((o) tm5Var).getClass();
        int u04 = wtb.u0(i8);
        int i9 = wtb.ne;
        ((o) tm5Var).getClass();
        int u05 = wtb.u0(i9);
        c4a c4aVar = this.f;
        c4aVar.f(u0, u02, u03, u04, u05);
        c4aVar.b(canvas);
        canvas.restore();
        if (this.y != null) {
            canvas.save();
            canvas.translate(pl.M(54.0f) + this.G, pl.M(6.0f) + this.F);
            this.y.draw(canvas);
            canvas.restore();
        }
        int i10 = 0;
        if (this.x != null) {
            canvas.save();
            this.x.s = pl.M(54.0f) + this.G;
            this.x.w = this.F - pl.M(16.0f);
            ow owVar = this.x;
            canvas.translate(owVar.s, owVar.w);
            o.s(tm5Var, canvas, this, 0);
            this.x.d(canvas, this);
            canvas.restore();
            i10 = 1;
        }
        ow owVar2 = this.c;
        int i11 = this.r;
        if (owVar2 != null) {
            canvas.save();
            ow owVar3 = this.c;
            int i12 = this.n;
            owVar3.s = i12;
            owVar3.w = i11;
            canvas.translate(i12, i11);
            o.s(tm5Var, canvas, this, i10);
            this.c.d(canvas, this);
            canvas.restore();
            i10++;
        }
        if (this.d != null) {
            canvas.save();
            ow owVar4 = this.d;
            int i13 = this.n;
            owVar4.s = i13;
            int i14 = this.s;
            owVar4.w = i11 + i14;
            canvas.translate(i13, i11 + i14);
            o.s(tm5Var, canvas, this, i10);
            this.d.d(canvas, this);
            canvas.restore();
        }
        o.r(canvas, tm5Var, this.L, getMeasuredHeight());
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder(qf6.M0(2131754869, null));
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
        int M2 = pl.M(54.0f);
        TL_iv.pageBlockAudio pageblockaudio = this.L;
        if (pageblockaudio != null) {
            int i4 = pageblockaudio.level;
            if (i4 > 0) {
                M = pl.M(18.0f) + pl.M(i4 * 14);
                this.n = M;
            } else {
                M = pl.M(18.0f);
                this.n = M;
            }
            int M3 = (size - M) - pl.M(18.0f);
            int M4 = pl.M(44.0f);
            this.G = pl.M(16.0f);
            int M5 = pl.M(5.0f);
            this.H = M5;
            int i5 = this.G;
            this.e.p(i5, M5, i5 + M4, M5 + M4);
            TL_iv.pageBlockAudio pageblockaudio2 = this.L;
            ow m = o.m(this.a, this, null, pageblockaudio2.caption.text, M3, this.r, pageblockaudio2, this.b);
            this.c = m;
            if (m != null) {
                int height = this.c.d.getHeight() + pl.M(8.0f);
                this.s = height;
                M2 = ep9.v(8.0f, height, M2);
            }
            i3 = M2;
            TL_iv.pageBlockAudio pageblockaudio3 = this.L;
            TL_iv.RichText richText = pageblockaudio3.caption.credit;
            int i6 = this.r + this.s;
            if (this.b.H) {
                alignment = g6b.a();
            } else {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            }
            Layout.Alignment alignment2 = alignment;
            ow n = o.n(this.a, this, null, richText, M3, i6, pageblockaudio3, alignment2, 0, this.b);
            this.d = n;
            if (n != null) {
                i3 += this.d.d.getHeight() + pl.M(4.0f);
            }
            if (!this.h && this.L.level <= 0) {
                i3 += pl.M(8.0f);
            }
            String x1 = this.N.x1(false);
            String z1 = this.N.z1(false);
            int v = ep9.v(50.0f, this.G, M4);
            this.E = v;
            int M6 = (size - v) - pl.M(18.0f);
            if (TextUtils.isEmpty(z1) && TextUtils.isEmpty(x1)) {
                this.x = null;
                this.F = ((M4 - pl.M(30.0f)) / 2) + this.H;
            } else {
                if (!TextUtils.isEmpty(z1) && !TextUtils.isEmpty(x1)) {
                    spannableStringBuilder = new SpannableStringBuilder(en4.p(x1, " - ", z1));
                } else if (!TextUtils.isEmpty(z1)) {
                    spannableStringBuilder = new SpannableStringBuilder(z1);
                } else {
                    spannableStringBuilder = new SpannableStringBuilder(x1);
                }
                if (!TextUtils.isEmpty(x1)) {
                    spannableStringBuilder.setSpan(new zdc(pl.o()), 0, x1.length(), 18);
                }
                CharSequence ellipsize = TextUtils.ellipsize(spannableStringBuilder, wtb.O2, M6, TextUtils.TruncateAt.END);
                ow owVar = new ow(this.a);
                this.x = owVar;
                owVar.d = new StaticLayout(ellipsize, o.g1, M6, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                this.x.n = this.L;
                this.F = pl.M(11.0f) + ((M4 - pl.M(30.0f)) / 2) + this.H;
            }
            this.f.h(M6, pl.M(30.0f));
        } else {
            i3 = 1;
        }
        setMeasuredDimension(size, i3);
        b();
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ou.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void m(long j, long j2) {
    }
}
