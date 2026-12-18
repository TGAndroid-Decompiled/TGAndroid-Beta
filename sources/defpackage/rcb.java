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
public final class rcb implements q8 {
    public float A;
    public float B;
    public y2c C;
    public final RectF D;
    private final Path E;
    public final Paint F;
    public final qhb G;
    public final v61 H;
    public final v61 I;
    public final v61 J;
    public final RectF K;
    public boolean L;
    public int M;
    public boolean N;
    public int O;
    public int P;
    public TLRPC.TL_messageActionStarGiftUnique Q;
    public ug7 R;
    public boolean S;
    public final ef4 T;
    public x55 U;
    public x55 V;
    public final int a;
    public final View b;
    public final f6c c;
    public final ImageReceiver d;
    public final pm e;
    public int g;
    public RadialGradient h;
    public final r75 j;
    public TL_stars.starGiftAttributeBackdrop k;
    public TL_stars.starGiftAttributePattern l;
    public TL_stars.starGiftAttributeModel m;
    public boolean p;
    public float q;
    public y2c r;
    public float s;
    public y2c t;
    public float u;
    public float v;
    public float x;
    public final f65 y;
    public boolean z;
    public final Paint f = new Paint(1);
    public final Matrix i = new Matrix();
    public final RectF n = new RectF();
    private final Path o = new Path();
    public final ArrayList w = new ArrayList();

    public rcb(int i, f6c f6cVar, View view) {
        f65 f65Var = new f65();
        this.y = f65Var;
        this.D = new RectF();
        this.E = new Path();
        this.F = new Paint();
        this.G = new qhb(1, 25);
        this.K = new RectF();
        this.T = new ef4(0, new uva(this, (byte) 8), i83.h, 320L);
        this.a = i;
        this.b = view;
        this.c = f6cVar;
        this.j = new r75(view, 1.0f);
        this.H = new v61(view);
        this.I = new v61(view);
        this.J = new v61(view);
        this.d = new ImageReceiver(view);
        this.e = new pm(cm.M(28.0f), view);
        f65Var.r = view;
        f65Var.d.o0(view);
    }

    public final void a(defpackage.ug7 r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rcb.a(ug7, boolean):void");
    }

    @Override
    public final void b(Canvas canvas) {
        boolean z = this.L;
        r75 r75Var = this.j;
        if (z && r75Var != null) {
            int i = this.M;
            int i2 = m7c.b;
            if (i != i2) {
                this.M = i2;
                try {
                    r75Var.f(j6c.u0(j6c.k7, this.c));
                } catch (Exception e) {
                    pj4.g(e, true);
                }
            }
        }
        ef4 ef4Var = this.T;
        float f = ef4Var.f;
        float f2 = f / 2.0f;
        RectF rectF = this.n;
        rectF.set(0.0f, 0.0f, f, this.P);
        int height = ((int) (rectF.height() + rectF.width())) / 2;
        if (this.k != null && (this.h == null || this.g != height)) {
            this.g = height;
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = this.k;
            this.h = new RadialGradient(0.0f, 0.0f, height, new int[]{stargiftattributebackdrop.center_color | (-16777216), stargiftattributebackdrop.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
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
        this.o.addRoundRect(rectF, cm.M(14.0f), cm.M(14.0f), Path.Direction.CW);
        canvas.save();
        float a = this.I.a(0.0125f);
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        canvas.save();
        canvas.clipPath(this.o);
        canvas.drawPaint(paint);
        canvas.save();
        canvas.translate(f2, cm.M(65.0f));
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = this.k;
        pm pmVar = this.e;
        if (stargiftattributebackdrop2 != null) {
            pmVar.k(Integer.valueOf(stargiftattributebackdrop2.pattern_color | (-16777216)));
        }
        k8b.a(canvas, 1, pmVar, rectF.width(), rectF.height(), 1.0f, 1.1f);
        canvas.restore();
        ImageReceiver imageReceiver = this.d;
        imageReceiver.h0(f2 - (cm.M(110.0f) / 2.0f), cm.M(10.0f), cm.M(110.0f), cm.M(110.0f));
        imageReceiver.g(canvas);
        int p1 = j6c.p1(0.6f, -1);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop3 = this.k;
        if (stargiftattributebackdrop3 != null) {
            p1 = stargiftattributebackdrop3.text_color | (-16777216);
        }
        int i3 = p1;
        this.r.p = ef4Var.f - cm.M(12.0f);
        y2c y2cVar = this.r;
        y2cVar.c(f2 - (y2cVar.c / 2.0f), this.q, 1.0f, -1, canvas);
        this.t.p = ef4Var.f - cm.M(12.0f);
        y2c y2cVar2 = this.t;
        Canvas canvas2 = canvas;
        int i4 = i3;
        y2cVar2.c(f2 - (y2cVar2.c / 2.0f), this.s, 1.0f, i4, canvas2);
        if (this.z) {
            f65 f65Var = this.y;
            int i5 = f65Var.t;
            int i6 = f65Var.u;
            int i7 = (int) (f2 - (i5 / 2.0f));
            int i8 = (int) this.x;
            int i9 = i5 + i7;
            f65Var.setBounds(i7, i8, i9, i8 + i6);
            float f3 = this.x;
            RectF rectF2 = this.K;
            rectF2.set(i7, f3, i9, i6 + f3);
            float a2 = this.J.a(0.04f);
            canvas2.save();
            canvas2.scale(a2, a2, rectF2.centerX(), rectF2.centerY());
            f65Var.draw(canvas2);
            canvas2.restore();
        } else {
            float f4 = 9.0f;
            float M = this.u + cm.M(9.0f) + this.v;
            ArrayList arrayList = this.w;
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                int i11 = i10 + 1;
                qcb qcbVar = (qcb) arrayList.get(i10);
                y2c y2cVar3 = qcbVar.b;
                float f5 = f2 - (M / 2.0f);
                float f6 = f4;
                y2cVar3.c((f5 + this.u) - y2cVar3.c, qcbVar.a, 1.0f, i4, canvas2);
                canvas2 = canvas;
                qcbVar.c.c(f5 + this.u + cm.M(f6), qcbVar.a, 1.0f, -1, canvas2);
                i4 = i4;
                i10 = i11;
                f4 = f6;
            }
        }
        int i12 = i4;
        if (!this.p) {
            float B = xv2.B(this.C.c, cm.M(30.0f), 2.0f, f2);
            float f7 = this.A;
            float x = nk4.x(this.C.c, cm.M(30.0f), 2.0f, f2);
            float f8 = this.A + this.B;
            RectF rectF3 = this.D;
            rectF3.set(B, f7, x, f8);
            this.E.rewind();
            Path path = this.E;
            float f9 = this.B / 2.0f;
            path.addRoundRect(rectF3, f9, f9, Path.Direction.CW);
            int p12 = j6c.p1(0.13f, -16777216);
            Paint paint2 = this.F;
            paint2.setColor(p12);
            float a3 = this.H.a(0.075f);
            canvas2.scale(a3, a3, rectF3.centerX(), rectF3.centerY());
            canvas2.drawPath(this.E, paint2);
            canvas2.restore();
            r75Var.setBounds(((int) rectF.right) - cm.M(46.67f), ((int) rectF.top) - cm.M(1.33f), cm.M(1.33f) + ((int) rectF.right), cm.M(46.67f) + ((int) rectF.top));
            r75Var.y = i12;
            r75Var.draw(canvas2);
        }
        canvas2.restore();
    }

    @Override
    public final void c() {
        this.S = false;
        this.d.J();
        this.e.b();
        f65 f65Var = this.y;
        f65Var.d.J();
        cn.release((View) null, f65Var.q);
        f65Var.q = null;
    }

    @Override
    public final void d(RectF rectF) {
        rectF.set(-cm.M(4.0f), -cm.M(4.0f), this.T.f + cm.M(4.0f), this.P + cm.M(4.0f));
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
        qhb qhbVar = this.G;
        qhbVar.g(rectF2);
        qhbVar.d();
        qhbVar.a(canvas, j6c.p1(0.7f, -1));
        this.C.c(rectF2.left + cm.M(15.0f), rectF2.centerY(), 1.0f, -1, canvas);
        canvas.restore();
        View view = this.b;
        if (view instanceof hn1) {
            ((hn1) view).X();
        } else {
            view.invalidate();
        }
    }

    @Override
    public final float f(int i) {
        int M;
        if (this.p) {
            M = cm.M(4.0f);
        } else {
            M = cm.M(16.0f) + i;
        }
        return M;
    }

    @Override
    public final boolean g(float r18, float r19, android.view.MotionEvent r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rcb.g(float, float, android.view.MotionEvent):boolean");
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
        return cm.M(f);
    }

    @Override
    public final void k(Canvas canvas, RectF rectF, Paint paint, Paint paint2) {
        canvas.drawRoundRect(rectF, cm.M(16.0f), cm.M(16.0f), paint);
    }

    public final void l(ug7 ug7Var, TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        long B0;
        y2c y2cVar;
        float f;
        y2c y2cVar2;
        int i;
        float f2;
        int M;
        TLObject b2;
        int i2;
        float f3 = this.O;
        boolean T3 = ug7Var.T3();
        boolean z = !tL_messageActionStarGiftUnique.upgrade;
        int i3 = this.a;
        if (z == T3) {
            B0 = ztc.h(i3).e();
        } else {
            B0 = ug7.B0(ug7Var.k);
        }
        TLRPC.Peer peer = tL_messageActionStarGiftUnique.from_id;
        if (peer != null) {
            B0 = gl3.n(peer);
        }
        String s = gl3.s(B0);
        float M2 = cm.M(10.0f) + 0.0f + cm.M(110.0f) + cm.M(9.33f);
        int i4 = 0;
        if (this.p) {
            y2cVar = new y2c(tL_starGiftUnique.title, 14.0f, cm.o());
            this.r = y2cVar;
        } else if (tL_messageActionStarGiftUnique.peer == null && !muc.C(ug7.B0(ug7Var.k))) {
            if (ug7.B0(ug7Var.k) == ztc.h(i3).e()) {
                if (tL_starGiftUnique.crafted) {
                    y2cVar = new y2c(on6.M0(2131750388, null), 14.0f, cm.o());
                    this.r = y2cVar;
                } else if (tL_messageActionStarGiftUnique.resale_amount != null) {
                    y2cVar = new y2c(on6.M0(2131750375, null), 14.0f, cm.o());
                    this.r = y2cVar;
                } else {
                    y2cVar = new y2c(on6.M0(2131750353, null), 14.0f, cm.o());
                    this.r = y2cVar;
                }
            } else {
                y2c y2cVar3 = new y2c(on6.a0(null, null, 2131749805, s), 14.0f, cm.o());
                this.r = y2cVar3;
                y2cVar = y2cVar3;
            }
        } else {
            y2cVar = new y2c(on6.M0(2131749804, null), 14.0f, cm.o());
            this.r = y2cVar;
        }
        this.q = (y2cVar.h() / 2.0f) + M2;
        float h = this.r.h() + M2 + cm.M(3.0f);
        if (this.p) {
            f = 2.0f;
            y2cVar2 = new y2c(on6.H(',', "Gift2CollectionNumber", tL_starGiftUnique.num), 12.0f, cm.o());
            this.t = y2cVar2;
            i = i3;
        } else {
            f = 2.0f;
            StringBuilder sb = new StringBuilder();
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            i = i3;
            y2cVar2 = new y2c(ny6.k(tL_starGiftUnique.num, ',', sb), 12.0f, null);
            this.t = y2cVar2;
        }
        this.s = (y2cVar2.h() / f) + h;
        float h2 = this.t.h() + h;
        if (this.p) {
            f2 = 14.0f;
        } else {
            f2 = 11.0f;
        }
        float M3 = h2 + cm.M(f2);
        ArrayList arrayList = this.w;
        arrayList.clear();
        this.u = 0.0f;
        this.v = 0.0f;
        TLRPC.TL_textWithEntities tL_textWithEntities = tL_messageActionStarGiftUnique.message;
        f65 f65Var = this.y;
        if (tL_textWithEntities != null) {
            TextPaint textPaint = f65Var.c;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities.text);
            ug7.b(spannableStringBuilder, tL_textWithEntities.entities, false, false, false, false, 0);
            Spannable H5 = ug7.H5(m14.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0), tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
            if (tL_messageActionStarGiftUnique.name_hidden) {
                b2 = null;
            } else if (tL_messageActionStarGiftUnique.from_id != null) {
                b2 = ep7.s1(i).b2(gl3.n(tL_messageActionStarGiftUnique.from_id));
            } else {
                b2 = ep7.s1(i).b2(ug7Var.a1());
            }
            this.z = true;
            f65Var.c(b2);
            f65Var.m = H5;
            f65Var.s = -1;
            f65Var.b(((int) f3) - cm.M(24.0f));
            if (!this.N) {
                StaticLayout staticLayout = f65Var.n;
                if (staticLayout != null) {
                    i2 = staticLayout.getLineCount();
                } else {
                    i2 = 0;
                }
                if (i2 > 3) {
                    this.N = true;
                    StaticLayout staticLayout2 = f65Var.n;
                    if (staticLayout2 != null) {
                        i4 = staticLayout2.getLineCount();
                    }
                    this.O = (int) ((Math.min(0.4f, (i4 - 3) * 0.1f) + 1.0f) * this.O);
                    l(ug7Var, tL_messageActionStarGiftUnique, tL_starGiftUnique);
                    return;
                }
            }
            float M4 = M3 + cm.M(4.0f);
            this.x = M4;
            M3 = M4 + f65Var.u + cm.M(3.0f);
        } else {
            this.z = false;
            f65Var.c(null);
            f65Var.m = null;
            f65Var.s = -1;
            if (this.m != null) {
                if (!arrayList.isEmpty()) {
                    M3 += cm.M(6.0f);
                }
                qcb qcbVar = new qcb(M3, on6.M0(2131750314, null), this.m.name);
                arrayList.add(qcbVar);
                float f4 = f3 * 0.5f;
                y2c y2cVar4 = qcbVar.b;
                y2cVar4.p = f4;
                this.u = Math.max(this.u, y2cVar4.c);
                y2c y2cVar5 = qcbVar.c;
                y2cVar5.p = f4;
                this.v = Math.max(this.v, y2cVar5.c);
                M3 += qcbVar.a();
            }
            if (this.k != null) {
                if (!arrayList.isEmpty()) {
                    M3 += cm.M(6.0f);
                }
                qcb qcbVar2 = new qcb(M3, on6.M0(2131750315, null), this.k.name);
                arrayList.add(qcbVar2);
                float f5 = f3 * 0.5f;
                y2c y2cVar6 = qcbVar2.b;
                y2cVar6.p = f5;
                this.u = Math.max(this.u, y2cVar6.c);
                y2c y2cVar7 = qcbVar2.c;
                y2cVar7.p = f5;
                this.v = Math.max(this.v, y2cVar7.c);
                M3 = qcbVar2.a() + M3;
            }
            if (this.l != null) {
                if (!arrayList.isEmpty()) {
                    M3 += cm.M(6.0f);
                }
                qcb qcbVar3 = new qcb(M3, on6.M0(2131750307, null), this.l.name);
                arrayList.add(qcbVar3);
                float f6 = f3 * 0.5f;
                y2c y2cVar8 = qcbVar3.b;
                y2cVar8.p = f6;
                this.u = Math.max(this.u, y2cVar8.c);
                y2c y2cVar9 = qcbVar3.c;
                y2cVar9.p = f6;
                this.v = Math.max(this.v, y2cVar9.c);
                M3 += qcbVar3.a();
            }
        }
        float M5 = M3 + cm.M(11.66f);
        if (!this.p) {
            this.A = M5;
            this.C = new y2c(on6.M0(2131749801, null), 14.0f, cm.o());
            float M6 = cm.M(30.0f);
            this.B = M6;
            M5 += M6;
            M = cm.M(11.0f);
        } else {
            M = cm.M(10.0f);
        }
        this.P = (int) (M5 + M);
    }

    public final void m(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, String str) {
        Spanned spanned;
        int i;
        float f = this.O;
        float M = cm.M(10.0f) + 0.0f + cm.M(110.0f) + cm.M(9.33f);
        int i2 = 0;
        TLObject tLObject = null;
        y2c y2cVar = new y2c(on6.a0(null, null, 2131749805, gl3.s(j)), 14.0f, cm.o());
        this.r = y2cVar;
        this.q = (y2cVar.h() / 2.0f) + M;
        float h = this.r.h() + M + cm.M(3.0f);
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        y2c y2cVar2 = new y2c(ny6.k(tL_starGiftUnique.num, ',', sb), 12.0f, null);
        this.t = y2cVar2;
        this.s = (y2cVar2.h() / 2.0f) + h;
        float h2 = this.t.h() + h + cm.M(11.0f);
        this.w.clear();
        this.u = 0.0f;
        this.v = 0.0f;
        f65 f65Var = this.y;
        TextPaint textPaint = f65Var.c;
        if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities.text);
            ug7.b(spannableStringBuilder, tL_textWithEntities.entities, false, false, false, false, 0);
            spanned = ug7.H5(m14.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0), tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
        } else {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(on6.M0(2131749639, null));
            spannableStringBuilder2.setSpan(new ForegroundColorSpan(-1593835521), 0, spannableStringBuilder2.length(), 33);
            spanned = spannableStringBuilder2;
        }
        if (j != 0) {
            tLObject = ep7.s1(this.a).b2(j);
        }
        this.z = true;
        f65Var.c(tLObject);
        f65Var.m = spanned;
        f65Var.s = -1;
        f65Var.b(((int) f) - cm.M(24.0f));
        if (!this.N) {
            StaticLayout staticLayout = f65Var.n;
            if (staticLayout != null) {
                i = staticLayout.getLineCount();
            } else {
                i = 0;
            }
            if (i > 3) {
                this.N = true;
                StaticLayout staticLayout2 = f65Var.n;
                if (staticLayout2 != null) {
                    i2 = staticLayout2.getLineCount();
                }
                this.O = (int) ((Math.min(0.4f, (i2 - 3) * 0.1f) + 1.0f) * this.O);
                m(tL_starGiftUnique, j, tL_textWithEntities, str);
                return;
            }
        }
        float M2 = h2 + cm.M(4.0f);
        this.x = M2;
        float M3 = M2 + f65Var.u + cm.M(3.0f) + cm.M(11.66f);
        this.A = M3;
        this.C = new y2c(str, 14.0f, cm.o());
        float M4 = cm.M(30.0f);
        this.B = M4;
        this.P = (int) (M3 + M4 + cm.M(11.0f));
    }
}
