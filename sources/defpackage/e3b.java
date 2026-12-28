package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class e3b implements o8 {
    public float A;
    public float B;
    public qfe C;
    public final RectF D;
    private final Path E;
    public final Paint F;
    public final d8b G;
    public final l61 H;
    public final l61 I;
    public final l61 J;
    public final RectF K;
    public boolean L;
    public int M;
    public boolean N;
    public int O;
    public int P;
    public gec Q;
    public xa7 R;
    public boolean S;
    public final lc4 T;
    public x25 U;
    public x25 V;
    public final int a;
    public final View b;
    public final wie c;
    public final ImageReceiver d;
    public final an e;
    public int g;
    public RadialGradient h;
    public final t45 j;
    public rpc k;
    public xpc l;
    public tpc m;
    public boolean p;
    public float q;
    public qfe r;
    public float s;
    public qfe t;
    public float u;
    public float v;
    public float x;
    public final g35 y;
    public boolean z;
    public final Paint f = new Paint(1);
    public final Matrix i = new Matrix();
    public final RectF n = new RectF();
    private final Path o = new Path();
    public final ArrayList w = new ArrayList();

    public e3b(int i, wie wieVar, View view) {
        g35 g35Var = new g35();
        this.y = g35Var;
        this.D = new RectF();
        this.E = new Path();
        this.F = new Paint();
        this.G = new d8b(1, 25);
        this.K = new RectF();
        this.T = new lc4(0, new saa(this, (byte) 11), h63.h, 320L);
        this.a = i;
        this.b = view;
        this.c = wieVar;
        this.j = new t45(view, 1.0f);
        this.H = new l61(view);
        this.I = new l61(view);
        this.J = new l61(view);
        this.d = new ImageReceiver(view);
        this.e = new an(nm.M(28.0f), view);
        g35Var.r = view;
        g35Var.d.n0(view);
    }

    public final void a(defpackage.xa7 r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e3b.a(xa7, boolean):void");
    }

    @Override
    public final void b(Canvas canvas) {
        boolean z = this.L;
        t45 t45Var = this.j;
        if (z && t45Var != null) {
            int i = this.M;
            int i2 = cke.b;
            if (i != i2) {
                this.M = i2;
                try {
                    t45Var.f(aje.u0(aje.k7, this.c));
                } catch (Exception e) {
                    tg4.g(e, true);
                }
            }
        }
        lc4 lc4Var = this.T;
        float f = lc4Var.f;
        float f2 = f / 2.0f;
        RectF rectF = this.n;
        rectF.set(0.0f, 0.0f, f, this.P);
        int height = ((int) (rectF.height() + rectF.width())) / 2;
        if (this.k != null && (this.h == null || this.g != height)) {
            this.g = height;
            rpc rpcVar = this.k;
            this.h = new RadialGradient(0.0f, 0.0f, height, new int[]{rpcVar.center_color | (-16777216), rpcVar.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        }
        RadialGradient radialGradient = this.h;
        Paint paint = this.f;
        if (radialGradient != null) {
            Matrix matrix = this.i;
            matrix.reset();
            matrix.postTranslate(f2, f2);
            this.h.setLocalMatrix(matrix);
            paint.setShader(this.h);
        }
        this.o.rewind();
        this.o.addRoundRect(rectF, nm.M(14.0f), nm.M(14.0f), Path.Direction.CW);
        canvas.save();
        float a = this.I.a(0.0125f);
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        canvas.save();
        canvas.clipPath(this.o);
        canvas.drawPaint(paint);
        canvas.save();
        canvas.translate(f2, nm.M(65.0f));
        rpc rpcVar2 = this.k;
        an anVar = this.e;
        if (rpcVar2 != null) {
            anVar.k(Integer.valueOf(rpcVar2.pattern_color | (-16777216)));
        }
        xya.a(canvas, 1, anVar, rectF.width(), rectF.height(), 1.0f, 1.1f);
        canvas.restore();
        ImageReceiver imageReceiver = this.d;
        imageReceiver.g0(f2 - (nm.M(110.0f) / 2.0f), nm.M(10.0f), nm.M(110.0f), nm.M(110.0f));
        imageReceiver.g(canvas);
        int q1 = aje.q1(0.6f, -1);
        rpc rpcVar3 = this.k;
        if (rpcVar3 != null) {
            q1 = rpcVar3.text_color | (-16777216);
        }
        int i3 = q1;
        this.r.p = lc4Var.f - nm.M(12.0f);
        qfe qfeVar = this.r;
        qfeVar.c(f2 - (qfeVar.c / 2.0f), this.q, 1.0f, -1, canvas);
        this.t.p = lc4Var.f - nm.M(12.0f);
        qfe qfeVar2 = this.t;
        Canvas canvas2 = canvas;
        int i4 = i3;
        qfeVar2.c(f2 - (qfeVar2.c / 2.0f), this.s, 1.0f, i4, canvas2);
        if (this.z) {
            g35 g35Var = this.y;
            int i5 = g35Var.t;
            int i6 = g35Var.u;
            int i7 = (int) (f2 - (i5 / 2.0f));
            int i8 = (int) this.x;
            int i9 = i5 + i7;
            g35Var.setBounds(i7, i8, i9, i8 + i6);
            float f3 = this.x;
            RectF rectF2 = this.K;
            rectF2.set(i7, f3, i9, i6 + f3);
            float a2 = this.J.a(0.04f);
            canvas2.save();
            canvas2.scale(a2, a2, rectF2.centerX(), rectF2.centerY());
            g35Var.draw(canvas2);
            canvas2.restore();
        } else {
            float f4 = 9.0f;
            float M = this.u + nm.M(9.0f) + this.v;
            ArrayList arrayList = this.w;
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                int i11 = i10 + 1;
                d3b d3bVar = (d3b) arrayList.get(i10);
                qfe qfeVar3 = d3bVar.b;
                float f5 = f2 - (M / 2.0f);
                float f6 = f4;
                qfeVar3.c((f5 + this.u) - qfeVar3.c, d3bVar.a, 1.0f, i4, canvas2);
                canvas2 = canvas;
                d3bVar.c.c(f5 + this.u + nm.M(f6), d3bVar.a, 1.0f, -1, canvas2);
                i4 = i4;
                i10 = i11;
                f4 = f6;
            }
        }
        int i12 = i4;
        if (!this.p) {
            float B = du2.B(this.C.c, nm.M(30.0f), 2.0f, f2);
            float f7 = this.A;
            float x = rh4.x(this.C.c, nm.M(30.0f), 2.0f, f2);
            float f8 = this.A + this.B;
            RectF rectF3 = this.D;
            rectF3.set(B, f7, x, f8);
            this.E.rewind();
            Path path = this.E;
            float f9 = this.B / 2.0f;
            path.addRoundRect(rectF3, f9, f9, Path.Direction.CW);
            int q12 = aje.q1(0.13f, -16777216);
            Paint paint2 = this.F;
            paint2.setColor(q12);
            float a3 = this.H.a(0.075f);
            canvas2.scale(a3, a3, rectF3.centerX(), rectF3.centerY());
            canvas2.drawPath(this.E, paint2);
            canvas2.restore();
            t45Var.setBounds(((int) rectF.right) - nm.M(46.67f), ((int) rectF.top) - nm.M(1.33f), nm.M(1.33f) + ((int) rectF.right), nm.M(46.67f) + ((int) rectF.top));
            t45Var.y = i12;
            t45Var.draw(canvas2);
        }
        canvas2.restore();
    }

    @Override
    public final void c() {
        this.S = false;
        this.d.J();
        this.e.b();
        g35 g35Var = this.y;
        g35Var.d.J();
        nn.release((View) null, g35Var.q);
        g35Var.q = null;
    }

    @Override
    public final void d(RectF rectF) {
        rectF.set(-nm.M(4.0f), -nm.M(4.0f), this.T.f + nm.M(4.0f), this.P + nm.M(4.0f));
    }

    @Override
    public final void e(Canvas canvas) {
        if (this.p) {
            return;
        }
        canvas.save();
        float a = this.I.a(0.0125f);
        RectF rectF = this.n;
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        float a2 = this.H.a(0.075f);
        RectF rectF2 = this.D;
        canvas.scale(a2, a2, rectF2.centerX(), rectF2.centerY());
        canvas.clipPath(this.E);
        d8b d8bVar = this.G;
        d8bVar.g(rectF2);
        d8bVar.d();
        d8bVar.a(canvas, aje.q1(0.7f, -1));
        this.C.c(rectF2.left + nm.M(15.0f), rectF2.centerY(), 1.0f, -1, canvas);
        canvas.restore();
        View view = this.b;
        if (view instanceof om1) {
            ((om1) view).X();
        } else {
            view.invalidate();
        }
    }

    @Override
    public final float f(int i) {
        int M;
        if (this.p) {
            M = nm.M(4.0f);
        } else {
            M = nm.M(16.0f) + i;
        }
        return M;
    }

    @Override
    public final boolean g(float r18, float r19, android.view.MotionEvent r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e3b.g(float, float, android.view.MotionEvent):boolean");
    }

    @Override
    public final float getHeight() {
        return this.P;
    }

    @Override
    public final float getWidth() {
        return this.T.f;
    }

    @Override
    public final void h() {
        this.S = true;
        if (this.Q != null) {
            this.d.H();
            this.e.a();
            this.y.d.H();
        }
    }

    @Override
    public final boolean i() {
        return false;
    }

    @Override
    public final int j() {
        float f;
        if (this.p) {
            f = 4.0f;
        } else {
            f = 8.0f;
        }
        return nm.M(f);
    }

    @Override
    public final void k(Canvas canvas, RectF rectF, Paint paint, Paint paint2) {
        canvas.drawRoundRect(rectF, nm.M(16.0f), nm.M(16.0f), paint);
    }

    public final void l(xa7 xa7Var, gec gecVar, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        long E0;
        qfe qfeVar;
        float f;
        qfe qfeVar2;
        int i;
        float f2;
        int M;
        TLObject f22;
        int i2;
        float f3 = this.O;
        boolean b4 = xa7Var.b4();
        boolean z = !gecVar.upgrade;
        int i3 = this.a;
        if (z == b4) {
            E0 = b6f.h(i3).e();
        } else {
            E0 = xa7.E0(xa7Var.k);
        }
        cic cicVar = gecVar.from_id;
        if (cicVar != null) {
            E0 = fj3.n(cicVar);
        }
        String s = fj3.s(E0);
        float M2 = nm.M(10.0f) + 0.0f + nm.M(110.0f) + nm.M(9.33f);
        int i4 = 0;
        if (this.p) {
            qfeVar = new qfe(tL_starGiftUnique.title, 14.0f, nm.o());
            this.r = qfeVar;
        } else if (gecVar.peer == null && !n6f.C(xa7.E0(xa7Var.k))) {
            if (xa7.E0(xa7Var.k) == b6f.h(i3).e()) {
                if (tL_starGiftUnique.crafted) {
                    qfeVar = new qfe(ki6.M0(2131750341, null), 14.0f, nm.o());
                    this.r = qfeVar;
                } else if (gecVar.resale_amount != null) {
                    qfeVar = new qfe(ki6.M0(2131750328, null), 14.0f, nm.o());
                    this.r = qfeVar;
                } else {
                    qfeVar = new qfe(ki6.M0(2131750306, null), 14.0f, nm.o());
                    this.r = qfeVar;
                }
            } else {
                qfe qfeVar3 = new qfe(ki6.a0(null, null, 2131749758, s), 14.0f, nm.o());
                this.r = qfeVar3;
                qfeVar = qfeVar3;
            }
        } else {
            qfeVar = new qfe(ki6.M0(2131749757, null), 14.0f, nm.o());
            this.r = qfeVar;
        }
        this.q = (qfeVar.h() / 2.0f) + M2;
        float h = this.r.h() + M2 + nm.M(3.0f);
        if (this.p) {
            f = 2.0f;
            qfeVar2 = new qfe(ki6.H(',', "Gift2CollectionNumber", tL_starGiftUnique.num), 12.0f, nm.o());
            this.t = qfeVar2;
            i = i3;
        } else {
            f = 2.0f;
            StringBuilder sb = new StringBuilder();
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            i = i3;
            qfeVar2 = new qfe(ss6.m(tL_starGiftUnique.num, ',', sb), 12.0f, null);
            this.t = qfeVar2;
        }
        this.s = (qfeVar2.h() / f) + h;
        float h2 = this.t.h() + h;
        if (this.p) {
            f2 = 14.0f;
        } else {
            f2 = 11.0f;
        }
        float M3 = h2 + nm.M(f2);
        ArrayList arrayList = this.w;
        arrayList.clear();
        this.u = 0.0f;
        this.v = 0.0f;
        TLRPC.TL_textWithEntities tL_textWithEntities = gecVar.message;
        g35 g35Var = this.y;
        if (tL_textWithEntities != null) {
            TextPaint textPaint = g35Var.c;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities.text);
            xa7.b(spannableStringBuilder, tL_textWithEntities.entities, false, false, false, false, 0);
            Spannable P5 = xa7.P5(nz3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0), tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
            if (gecVar.name_hidden) {
                f22 = null;
            } else if (gecVar.from_id != null) {
                f22 = gj7.w1(i).f2(fj3.n(gecVar.from_id));
            } else {
                f22 = gj7.w1(i).f2(xa7Var.d1());
            }
            this.z = true;
            g35Var.c(f22);
            g35Var.m = P5;
            g35Var.s = -1;
            g35Var.b(((int) f3) - nm.M(24.0f));
            if (!this.N) {
                StaticLayout staticLayout = g35Var.n;
                if (staticLayout != null) {
                    i2 = staticLayout.getLineCount();
                } else {
                    i2 = 0;
                }
                if (i2 > 3) {
                    this.N = true;
                    StaticLayout staticLayout2 = g35Var.n;
                    if (staticLayout2 != null) {
                        i4 = staticLayout2.getLineCount();
                    }
                    this.O = (int) ((Math.min(0.4f, (i4 - 3) * 0.1f) + 1.0f) * this.O);
                    l(xa7Var, gecVar, tL_starGiftUnique);
                    return;
                }
            }
            float M4 = M3 + nm.M(4.0f);
            this.x = M4;
            M3 = M4 + g35Var.u + nm.M(3.0f);
        } else {
            this.z = false;
            g35Var.c(null);
            g35Var.m = null;
            g35Var.s = -1;
            if (this.m != null) {
                if (!arrayList.isEmpty()) {
                    M3 += nm.M(6.0f);
                }
                d3b d3bVar = new d3b(M3, ki6.M0(2131750267, null), this.m.name);
                arrayList.add(d3bVar);
                float f4 = f3 * 0.5f;
                qfe qfeVar4 = d3bVar.b;
                qfeVar4.p = f4;
                this.u = Math.max(this.u, qfeVar4.c);
                qfe qfeVar5 = d3bVar.c;
                qfeVar5.p = f4;
                this.v = Math.max(this.v, qfeVar5.c);
                M3 += d3bVar.a();
            }
            if (this.k != null) {
                if (!arrayList.isEmpty()) {
                    M3 += nm.M(6.0f);
                }
                d3b d3bVar2 = new d3b(M3, ki6.M0(2131750268, null), this.k.name);
                arrayList.add(d3bVar2);
                float f5 = f3 * 0.5f;
                qfe qfeVar6 = d3bVar2.b;
                qfeVar6.p = f5;
                this.u = Math.max(this.u, qfeVar6.c);
                qfe qfeVar7 = d3bVar2.c;
                qfeVar7.p = f5;
                this.v = Math.max(this.v, qfeVar7.c);
                M3 = d3bVar2.a() + M3;
            }
            if (this.l != null) {
                if (!arrayList.isEmpty()) {
                    M3 += nm.M(6.0f);
                }
                d3b d3bVar3 = new d3b(M3, ki6.M0(2131750260, null), this.l.name);
                arrayList.add(d3bVar3);
                float f6 = f3 * 0.5f;
                qfe qfeVar8 = d3bVar3.b;
                qfeVar8.p = f6;
                this.u = Math.max(this.u, qfeVar8.c);
                qfe qfeVar9 = d3bVar3.c;
                qfeVar9.p = f6;
                this.v = Math.max(this.v, qfeVar9.c);
                M3 += d3bVar3.a();
            }
        }
        float M5 = M3 + nm.M(11.66f);
        if (!this.p) {
            this.A = M5;
            this.C = new qfe(ki6.M0(2131749754, null), 14.0f, nm.o());
            float M6 = nm.M(30.0f);
            this.B = M6;
            M5 += M6;
            M = nm.M(11.0f);
        } else {
            M = nm.M(10.0f);
        }
        this.P = (int) (M5 + M);
    }

    public final void m(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, String str) {
        Spanned spanned;
        int i;
        float f = this.O;
        float M = nm.M(10.0f) + 0.0f + nm.M(110.0f) + nm.M(9.33f);
        int i2 = 0;
        TLObject tLObject = null;
        qfe qfeVar = new qfe(ki6.a0(null, null, 2131749758, fj3.s(j)), 14.0f, nm.o());
        this.r = qfeVar;
        this.q = (qfeVar.h() / 2.0f) + M;
        float h = this.r.h() + M + nm.M(3.0f);
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        qfe qfeVar2 = new qfe(ss6.m(tL_starGiftUnique.num, ',', sb), 12.0f, null);
        this.t = qfeVar2;
        this.s = (qfeVar2.h() / 2.0f) + h;
        float h2 = this.t.h() + h + nm.M(11.0f);
        this.w.clear();
        this.u = 0.0f;
        this.v = 0.0f;
        g35 g35Var = this.y;
        TextPaint textPaint = g35Var.c;
        if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities.text);
            xa7.b(spannableStringBuilder, tL_textWithEntities.entities, false, false, false, false, 0);
            spanned = xa7.P5(nz3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0), tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
        } else {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(ki6.M0(2131749596, null));
            spannableStringBuilder2.setSpan(new ForegroundColorSpan(-1593835521), 0, spannableStringBuilder2.length(), 33);
            spanned = spannableStringBuilder2;
        }
        if (j != 0) {
            tLObject = gj7.w1(this.a).f2(j);
        }
        this.z = true;
        g35Var.c(tLObject);
        g35Var.m = spanned;
        g35Var.s = -1;
        g35Var.b(((int) f) - nm.M(24.0f));
        if (!this.N) {
            StaticLayout staticLayout = g35Var.n;
            if (staticLayout != null) {
                i = staticLayout.getLineCount();
            } else {
                i = 0;
            }
            if (i > 3) {
                this.N = true;
                StaticLayout staticLayout2 = g35Var.n;
                if (staticLayout2 != null) {
                    i2 = staticLayout2.getLineCount();
                }
                this.O = (int) ((Math.min(0.4f, (i2 - 3) * 0.1f) + 1.0f) * this.O);
                m(tL_starGiftUnique, j, tL_textWithEntities, str);
                return;
            }
        }
        float M2 = h2 + nm.M(4.0f);
        this.x = M2;
        float M3 = M2 + g35Var.u + nm.M(3.0f) + nm.M(11.66f);
        this.A = M3;
        this.C = new qfe(str, 14.0f, nm.o());
        float M4 = nm.M(30.0f);
        this.B = M4;
        this.P = (int) (M3 + M4 + nm.M(11.0f));
    }
}
