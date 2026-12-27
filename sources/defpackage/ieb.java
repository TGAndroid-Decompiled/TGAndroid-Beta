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
public final class ieb implements q8 {
    public float A;
    public float B;
    public eod C;
    public final RectF D;
    private final Path E;
    public final Paint F;
    public final hjb G;
    public final p71 H;
    public final p71 I;
    public final p71 J;
    public final RectF K;
    public boolean L;
    public int M;
    public boolean N;
    public int O;
    public int P;
    public TLRPC.TL_messageActionStarGiftUnique Q;
    public vh7 R;
    public boolean S;
    public final bg4 T;
    public y65 U;
    public y65 V;
    public final int a;
    public final View b;
    public final krd c;
    public final ImageReceiver d;
    public final nn e;
    public int g;
    public RadialGradient h;
    public final u85 j;
    public TL_stars.starGiftAttributeBackdrop k;
    public TL_stars.starGiftAttributePattern l;
    public TL_stars.starGiftAttributeModel m;
    public boolean p;
    public float q;
    public eod r;
    public float s;
    public eod t;
    public float u;
    public float v;
    public float x;
    public final h75 y;
    public boolean z;
    public final Paint f = new Paint(1);
    public final Matrix i = new Matrix();
    public final RectF n = new RectF();
    private final Path o = new Path();
    public final ArrayList w = new ArrayList();

    public ieb(int i, krd krdVar, View view) {
        h75 h75Var = new h75();
        this.y = h75Var;
        this.D = new RectF();
        this.E = new Path();
        this.F = new Paint();
        this.G = new hjb(1, 25);
        this.K = new RectF();
        this.T = new bg4(0, new qha(this, (byte) 13), d93.h, 320L);
        this.a = i;
        this.b = view;
        this.c = krdVar;
        this.j = new u85(view, 1.0f);
        this.H = new p71(view);
        this.I = new p71(view);
        this.J = new p71(view);
        this.d = new ImageReceiver(view);
        this.e = new nn(an.M(28.0f), view);
        h75Var.r = view;
        h75Var.d.o0(view);
    }

    public final void a(defpackage.vh7 r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ieb.a(vh7, boolean):void");
    }

    @Override
    public final void b(Canvas canvas) {
        boolean z = this.L;
        u85 u85Var = this.j;
        if (z && u85Var != null) {
            int i = this.M;
            int i2 = qsd.b;
            if (i != i2) {
                this.M = i2;
                try {
                    u85Var.f(ord.u0(ord.k7, this.c));
                } catch (Exception e) {
                    mk4.g(e, true);
                }
            }
        }
        bg4 bg4Var = this.T;
        float f = bg4Var.f;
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
        this.o.addRoundRect(rectF, an.M(14.0f), an.M(14.0f), Path.Direction.CW);
        canvas.save();
        float a = this.I.a(0.0125f);
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        canvas.save();
        canvas.clipPath(this.o);
        canvas.drawPaint(paint);
        canvas.save();
        canvas.translate(f2, an.M(65.0f));
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = this.k;
        nn nnVar = this.e;
        if (stargiftattributebackdrop2 != null) {
            nnVar.k(Integer.valueOf(stargiftattributebackdrop2.pattern_color | (-16777216)));
        }
        z9b.a(canvas, 1, nnVar, rectF.width(), rectF.height(), 1.0f, 1.1f);
        canvas.restore();
        ImageReceiver imageReceiver = this.d;
        imageReceiver.h0(f2 - (an.M(110.0f) / 2.0f), an.M(10.0f), an.M(110.0f), an.M(110.0f));
        imageReceiver.g(canvas);
        int q1 = ord.q1(0.6f, -1);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop3 = this.k;
        if (stargiftattributebackdrop3 != null) {
            q1 = stargiftattributebackdrop3.text_color | (-16777216);
        }
        int i3 = q1;
        this.r.p = bg4Var.f - an.M(12.0f);
        eod eodVar = this.r;
        eodVar.c(f2 - (eodVar.c / 2.0f), this.q, 1.0f, -1, canvas);
        this.t.p = bg4Var.f - an.M(12.0f);
        eod eodVar2 = this.t;
        Canvas canvas2 = canvas;
        int i4 = i3;
        eodVar2.c(f2 - (eodVar2.c / 2.0f), this.s, 1.0f, i4, canvas2);
        if (this.z) {
            h75 h75Var = this.y;
            int i5 = h75Var.t;
            int i6 = h75Var.u;
            int i7 = (int) (f2 - (i5 / 2.0f));
            int i8 = (int) this.x;
            int i9 = i5 + i7;
            h75Var.setBounds(i7, i8, i9, i8 + i6);
            float f3 = this.x;
            RectF rectF2 = this.K;
            rectF2.set(i7, f3, i9, i6 + f3);
            float a2 = this.J.a(0.04f);
            canvas2.save();
            canvas2.scale(a2, a2, rectF2.centerX(), rectF2.centerY());
            h75Var.draw(canvas2);
            canvas2.restore();
        } else {
            float f4 = 9.0f;
            float M = this.u + an.M(9.0f) + this.v;
            ArrayList arrayList = this.w;
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                int i11 = i10 + 1;
                heb hebVar = (heb) arrayList.get(i10);
                eod eodVar3 = hebVar.b;
                float f5 = f2 - (M / 2.0f);
                float f6 = f4;
                eodVar3.c((f5 + this.u) - eodVar3.c, hebVar.a, 1.0f, i4, canvas2);
                canvas2 = canvas;
                hebVar.c.c(f5 + this.u + an.M(f6), hebVar.a, 1.0f, -1, canvas2);
                i4 = i4;
                i10 = i11;
                f4 = f6;
            }
        }
        int i12 = i4;
        if (!this.p) {
            float B = sw2.B(this.C.c, an.M(30.0f), 2.0f, f2);
            float f7 = this.A;
            float x = kl4.x(this.C.c, an.M(30.0f), 2.0f, f2);
            float f8 = this.A + this.B;
            RectF rectF3 = this.D;
            rectF3.set(B, f7, x, f8);
            this.E.rewind();
            Path path = this.E;
            float f9 = this.B / 2.0f;
            path.addRoundRect(rectF3, f9, f9, Path.Direction.CW);
            int q12 = ord.q1(0.13f, -16777216);
            Paint paint2 = this.F;
            paint2.setColor(q12);
            float a3 = this.H.a(0.075f);
            canvas2.scale(a3, a3, rectF3.centerX(), rectF3.centerY());
            canvas2.drawPath(this.E, paint2);
            canvas2.restore();
            u85Var.setBounds(((int) rectF.right) - an.M(46.67f), ((int) rectF.top) - an.M(1.33f), an.M(1.33f) + ((int) rectF.right), an.M(46.67f) + ((int) rectF.top));
            u85Var.y = i12;
            u85Var.draw(canvas2);
        }
        canvas2.restore();
    }

    @Override
    public final void c() {
        this.S = false;
        this.d.J();
        this.e.b();
        h75 h75Var = this.y;
        h75Var.d.J();
        ao.release((View) null, h75Var.q);
        h75Var.q = null;
    }

    @Override
    public final void d(RectF rectF) {
        rectF.set(-an.M(4.0f), -an.M(4.0f), this.T.f + an.M(4.0f), this.P + an.M(4.0f));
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
        hjb hjbVar = this.G;
        hjbVar.g(rectF2);
        hjbVar.d();
        hjbVar.a(canvas, ord.q1(0.7f, -1));
        this.C.c(rectF2.left + an.M(15.0f), rectF2.centerY(), 1.0f, -1, canvas);
        canvas.restore();
        View view = this.b;
        if (view instanceof zn1) {
            ((zn1) view).V();
        } else {
            view.invalidate();
        }
    }

    @Override
    public final float f(int i) {
        int M;
        if (this.p) {
            M = an.M(4.0f);
        } else {
            M = an.M(16.0f) + i;
        }
        return M;
    }

    @Override
    public final boolean g(float r18, float r19, android.view.MotionEvent r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ieb.g(float, float, android.view.MotionEvent):boolean");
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
        return an.M(f);
    }

    @Override
    public final void k(Canvas canvas, RectF rectF, Paint paint, Paint paint2) {
        canvas.drawRoundRect(rectF, an.M(16.0f), an.M(16.0f), paint);
    }

    public final void l(vh7 vh7Var, TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        long E0;
        eod eodVar;
        float f;
        eod eodVar2;
        int i;
        float f2;
        int M;
        TLObject f22;
        int i2;
        float f3 = this.O;
        boolean a4 = vh7Var.a4();
        boolean z = !tL_messageActionStarGiftUnique.upgrade;
        int i3 = this.a;
        if (z == a4) {
            E0 = mfe.h(i3).e();
        } else {
            E0 = vh7.E0(vh7Var.k);
        }
        TLRPC.Peer peer = tL_messageActionStarGiftUnique.from_id;
        if (peer != null) {
            E0 = dm3.n(peer);
        }
        String s = dm3.s(E0);
        float M2 = an.M(10.0f) + 0.0f + an.M(110.0f) + an.M(9.33f);
        int i4 = 0;
        if (this.p) {
            eodVar = new eod(tL_starGiftUnique.title, 14.0f, an.o());
            this.r = eodVar;
        } else if (tL_messageActionStarGiftUnique.peer == null && !zfe.C(vh7.E0(vh7Var.k))) {
            if (vh7.E0(vh7Var.k) == mfe.h(i3).e()) {
                if (tL_starGiftUnique.crafted) {
                    eodVar = new eod(qo6.M0(2131750341, null), 14.0f, an.o());
                    this.r = eodVar;
                } else if (tL_messageActionStarGiftUnique.resale_amount != null) {
                    eodVar = new eod(qo6.M0(2131750328, null), 14.0f, an.o());
                    this.r = eodVar;
                } else {
                    eodVar = new eod(qo6.M0(2131750306, null), 14.0f, an.o());
                    this.r = eodVar;
                }
            } else {
                eod eodVar3 = new eod(qo6.a0(null, null, 2131749758, s), 14.0f, an.o());
                this.r = eodVar3;
                eodVar = eodVar3;
            }
        } else {
            eodVar = new eod(qo6.M0(2131749757, null), 14.0f, an.o());
            this.r = eodVar;
        }
        this.q = (eodVar.h() / 2.0f) + M2;
        float h = this.r.h() + M2 + an.M(3.0f);
        if (this.p) {
            f = 2.0f;
            eodVar2 = new eod(qo6.H(',', "Gift2CollectionNumber", tL_starGiftUnique.num), 12.0f, an.o());
            this.t = eodVar2;
            i = i3;
        } else {
            f = 2.0f;
            StringBuilder sb = new StringBuilder();
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            i = i3;
            eodVar2 = new eod(qz6.l(tL_starGiftUnique.num, ',', sb), 12.0f, null);
            this.t = eodVar2;
        }
        this.s = (eodVar2.h() / f) + h;
        float h2 = this.t.h() + h;
        if (this.p) {
            f2 = 14.0f;
        } else {
            f2 = 11.0f;
        }
        float M3 = h2 + an.M(f2);
        ArrayList arrayList = this.w;
        arrayList.clear();
        this.u = 0.0f;
        this.v = 0.0f;
        TLRPC.TL_textWithEntities tL_textWithEntities = tL_messageActionStarGiftUnique.message;
        h75 h75Var = this.y;
        if (tL_textWithEntities != null) {
            TextPaint textPaint = h75Var.c;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities.text);
            vh7.b(spannableStringBuilder, tL_textWithEntities.entities, false, false, false, false, 0);
            Spannable O5 = vh7.O5(p24.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0), tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
            if (tL_messageActionStarGiftUnique.name_hidden) {
                f22 = null;
            } else if (tL_messageActionStarGiftUnique.from_id != null) {
                f22 = kq7.w1(i).f2(dm3.n(tL_messageActionStarGiftUnique.from_id));
            } else {
                f22 = kq7.w1(i).f2(vh7Var.d1());
            }
            this.z = true;
            h75Var.c(f22);
            h75Var.m = O5;
            h75Var.s = -1;
            h75Var.b(((int) f3) - an.M(24.0f));
            if (!this.N) {
                StaticLayout staticLayout = h75Var.n;
                if (staticLayout != null) {
                    i2 = staticLayout.getLineCount();
                } else {
                    i2 = 0;
                }
                if (i2 > 3) {
                    this.N = true;
                    StaticLayout staticLayout2 = h75Var.n;
                    if (staticLayout2 != null) {
                        i4 = staticLayout2.getLineCount();
                    }
                    this.O = (int) ((Math.min(0.4f, (i4 - 3) * 0.1f) + 1.0f) * this.O);
                    l(vh7Var, tL_messageActionStarGiftUnique, tL_starGiftUnique);
                    return;
                }
            }
            float M4 = M3 + an.M(4.0f);
            this.x = M4;
            M3 = M4 + h75Var.u + an.M(3.0f);
        } else {
            this.z = false;
            h75Var.c(null);
            h75Var.m = null;
            h75Var.s = -1;
            if (this.m != null) {
                if (!arrayList.isEmpty()) {
                    M3 += an.M(6.0f);
                }
                heb hebVar = new heb(M3, qo6.M0(2131750267, null), this.m.name);
                arrayList.add(hebVar);
                float f4 = f3 * 0.5f;
                eod eodVar4 = hebVar.b;
                eodVar4.p = f4;
                this.u = Math.max(this.u, eodVar4.c);
                eod eodVar5 = hebVar.c;
                eodVar5.p = f4;
                this.v = Math.max(this.v, eodVar5.c);
                M3 += hebVar.a();
            }
            if (this.k != null) {
                if (!arrayList.isEmpty()) {
                    M3 += an.M(6.0f);
                }
                heb hebVar2 = new heb(M3, qo6.M0(2131750268, null), this.k.name);
                arrayList.add(hebVar2);
                float f5 = f3 * 0.5f;
                eod eodVar6 = hebVar2.b;
                eodVar6.p = f5;
                this.u = Math.max(this.u, eodVar6.c);
                eod eodVar7 = hebVar2.c;
                eodVar7.p = f5;
                this.v = Math.max(this.v, eodVar7.c);
                M3 = hebVar2.a() + M3;
            }
            if (this.l != null) {
                if (!arrayList.isEmpty()) {
                    M3 += an.M(6.0f);
                }
                heb hebVar3 = new heb(M3, qo6.M0(2131750260, null), this.l.name);
                arrayList.add(hebVar3);
                float f6 = f3 * 0.5f;
                eod eodVar8 = hebVar3.b;
                eodVar8.p = f6;
                this.u = Math.max(this.u, eodVar8.c);
                eod eodVar9 = hebVar3.c;
                eodVar9.p = f6;
                this.v = Math.max(this.v, eodVar9.c);
                M3 += hebVar3.a();
            }
        }
        float M5 = M3 + an.M(11.66f);
        if (!this.p) {
            this.A = M5;
            this.C = new eod(qo6.M0(2131749754, null), 14.0f, an.o());
            float M6 = an.M(30.0f);
            this.B = M6;
            M5 += M6;
            M = an.M(11.0f);
        } else {
            M = an.M(10.0f);
        }
        this.P = (int) (M5 + M);
    }

    public final void m(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, String str) {
        Spanned spanned;
        int i;
        float f = this.O;
        float M = an.M(10.0f) + 0.0f + an.M(110.0f) + an.M(9.33f);
        int i2 = 0;
        TLObject tLObject = null;
        eod eodVar = new eod(qo6.a0(null, null, 2131749758, dm3.s(j)), 14.0f, an.o());
        this.r = eodVar;
        this.q = (eodVar.h() / 2.0f) + M;
        float h = this.r.h() + M + an.M(3.0f);
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        eod eodVar2 = new eod(qz6.l(tL_starGiftUnique.num, ',', sb), 12.0f, null);
        this.t = eodVar2;
        this.s = (eodVar2.h() / 2.0f) + h;
        float h2 = this.t.h() + h + an.M(11.0f);
        this.w.clear();
        this.u = 0.0f;
        this.v = 0.0f;
        h75 h75Var = this.y;
        TextPaint textPaint = h75Var.c;
        if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities.text);
            vh7.b(spannableStringBuilder, tL_textWithEntities.entities, false, false, false, false, 0);
            spanned = vh7.O5(p24.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0), tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
        } else {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(qo6.M0(2131749596, null));
            spannableStringBuilder2.setSpan(new ForegroundColorSpan(-1593835521), 0, spannableStringBuilder2.length(), 33);
            spanned = spannableStringBuilder2;
        }
        if (j != 0) {
            tLObject = kq7.w1(this.a).f2(j);
        }
        this.z = true;
        h75Var.c(tLObject);
        h75Var.m = spanned;
        h75Var.s = -1;
        h75Var.b(((int) f) - an.M(24.0f));
        if (!this.N) {
            StaticLayout staticLayout = h75Var.n;
            if (staticLayout != null) {
                i = staticLayout.getLineCount();
            } else {
                i = 0;
            }
            if (i > 3) {
                this.N = true;
                StaticLayout staticLayout2 = h75Var.n;
                if (staticLayout2 != null) {
                    i2 = staticLayout2.getLineCount();
                }
                this.O = (int) ((Math.min(0.4f, (i2 - 3) * 0.1f) + 1.0f) * this.O);
                m(tL_starGiftUnique, j, tL_textWithEntities, str);
                return;
            }
        }
        float M2 = h2 + an.M(4.0f);
        this.x = M2;
        float M3 = M2 + h75Var.u + an.M(3.0f) + an.M(11.66f);
        this.A = M3;
        this.C = new eod(str, 14.0f, an.o());
        float M4 = an.M(30.0f);
        this.B = M4;
        this.P = (int) (M3 + M4 + an.M(11.0f));
    }
}
