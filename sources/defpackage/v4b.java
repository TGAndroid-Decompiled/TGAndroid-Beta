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
public final class v4b implements q8 {
    public float A;
    public float B;
    public vub C;
    public final RectF D;
    private final Path E;
    public final Paint F;
    public final v9b G;
    public final e61 H;
    public final e61 I;
    public final e61 J;
    public final RectF K;
    public boolean L;
    public int M;
    public boolean N;
    public int O;
    public int P;
    public TLRPC.TL_messageActionStarGiftUnique Q;
    public bb7 R;
    public boolean S;
    public final rb4 T;
    public u15 U;
    public u15 V;
    public final int a;
    public final View b;
    public final ayb c;
    public final ImageReceiver d;
    public final om e;
    public int g;
    public RadialGradient h;
    public final n35 j;
    public TL_stars.starGiftAttributeBackdrop k;
    public TL_stars.starGiftAttributePattern l;
    public TL_stars.starGiftAttributeModel m;
    public boolean p;
    public float q;
    public vub r;
    public float s;
    public vub t;
    public float u;
    public float v;
    public float x;
    public final c25 y;
    public boolean z;
    public final Paint f = new Paint(1);
    public final Matrix i = new Matrix();
    public final RectF n = new RectF();
    private final Path o = new Path();
    public final ArrayList w = new ArrayList();

    public v4b(int i, ayb aybVar, View view) {
        c25 c25Var = new c25();
        this.y = c25Var;
        this.D = new RectF();
        this.E = new Path();
        this.F = new Paint();
        this.G = new v9b(1, 25);
        this.K = new RectF();
        this.T = new rb4(0, new npa(this, (byte) 6), f73.h, 320L);
        this.a = i;
        this.b = view;
        this.c = aybVar;
        this.j = new n35(view, 1.0f);
        this.H = new e61(view);
        this.I = new e61(view);
        this.J = new e61(view);
        this.d = new ImageReceiver(view);
        this.e = new om(bm.M(28.0f), view);
        c25Var.r = view;
        c25Var.d.p0(view);
    }

    public final void a(defpackage.bb7 r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v4b.a(bb7, boolean):void");
    }

    @Override
    public final void b(Canvas canvas) {
        boolean z = this.L;
        n35 n35Var = this.j;
        if (z && n35Var != null) {
            int i = this.M;
            int i2 = gzb.b;
            if (i != i2) {
                this.M = i2;
                try {
                    n35Var.f(eyb.u0(eyb.k7, this.c));
                } catch (Exception e) {
                    cg4.g(e, true);
                }
            }
        }
        rb4 rb4Var = this.T;
        float f = rb4Var.f;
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
        this.o.addRoundRect(rectF, bm.M(14.0f), bm.M(14.0f), Path.Direction.CW);
        canvas.save();
        float a = this.I.a(0.0125f);
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        canvas.save();
        canvas.clipPath(this.o);
        canvas.drawPaint(paint);
        canvas.save();
        canvas.translate(f2, bm.M(65.0f));
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = this.k;
        om omVar = this.e;
        if (stargiftattributebackdrop2 != null) {
            omVar.k(Integer.valueOf(stargiftattributebackdrop2.pattern_color | (-16777216)));
        }
        p0b.a(canvas, 1, omVar, rectF.width(), rectF.height(), 1.0f, 1.1f);
        canvas.restore();
        ImageReceiver imageReceiver = this.d;
        imageReceiver.i0(f2 - (bm.M(110.0f) / 2.0f), bm.M(10.0f), bm.M(110.0f), bm.M(110.0f));
        imageReceiver.h(canvas, null);
        int p1 = eyb.p1(0.6f, -1);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop3 = this.k;
        if (stargiftattributebackdrop3 != null) {
            p1 = stargiftattributebackdrop3.text_color | (-16777216);
        }
        int i3 = p1;
        this.r.p = rb4Var.f - bm.M(12.0f);
        vub vubVar = this.r;
        vubVar.c(f2 - (vubVar.c / 2.0f), this.q, 1.0f, -1, canvas);
        this.t.p = rb4Var.f - bm.M(12.0f);
        vub vubVar2 = this.t;
        Canvas canvas2 = canvas;
        int i4 = i3;
        vubVar2.c(f2 - (vubVar2.c / 2.0f), this.s, 1.0f, i4, canvas2);
        if (this.z) {
            c25 c25Var = this.y;
            int i5 = c25Var.t;
            int i6 = c25Var.u;
            int i7 = (int) (f2 - (i5 / 2.0f));
            int i8 = (int) this.x;
            int i9 = i5 + i7;
            c25Var.setBounds(i7, i8, i9, i8 + i6);
            float f3 = this.x;
            RectF rectF2 = this.K;
            rectF2.set(i7, f3, i9, i6 + f3);
            float a2 = this.J.a(0.04f);
            canvas2.save();
            canvas2.scale(a2, a2, rectF2.centerX(), rectF2.centerY());
            c25Var.draw(canvas2);
            canvas2.restore();
        } else {
            float f4 = 9.0f;
            float M = this.u + bm.M(9.0f) + this.v;
            ArrayList arrayList = this.w;
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                int i11 = i10 + 1;
                u4b u4bVar = (u4b) arrayList.get(i10);
                vub vubVar3 = u4bVar.b;
                float f5 = f2 - (M / 2.0f);
                float f6 = f4;
                vubVar3.c((f5 + this.u) - vubVar3.c, u4bVar.a, 1.0f, i4, canvas2);
                canvas2 = canvas;
                u4bVar.c.c(f5 + this.u + bm.M(f6), u4bVar.a, 1.0f, -1, canvas2);
                i4 = i4;
                i10 = i11;
                f4 = f6;
            }
        }
        int i12 = i4;
        if (!this.p) {
            float A = zu2.A(this.C.c, bm.M(30.0f), 2.0f, f2);
            float f7 = this.A;
            float f8 = jo4.f(this.C.c, bm.M(30.0f), 2.0f, f2);
            float f9 = this.A + this.B;
            RectF rectF3 = this.D;
            rectF3.set(A, f7, f8, f9);
            this.E.rewind();
            Path path = this.E;
            float f10 = this.B / 2.0f;
            path.addRoundRect(rectF3, f10, f10, Path.Direction.CW);
            int p12 = eyb.p1(0.13f, -16777216);
            Paint paint2 = this.F;
            paint2.setColor(p12);
            float a3 = this.H.a(0.075f);
            canvas2.scale(a3, a3, rectF3.centerX(), rectF3.centerY());
            canvas2.drawPath(this.E, paint2);
            canvas2.restore();
            n35Var.setBounds(((int) rectF.right) - bm.M(46.67f), ((int) rectF.top) - bm.M(1.33f), bm.M(1.33f) + ((int) rectF.right), bm.M(46.67f) + ((int) rectF.top));
            n35Var.y = i12;
            n35Var.draw(canvas2);
        }
        canvas2.restore();
    }

    @Override
    public final void c() {
        this.S = false;
        this.d.K();
        this.e.b();
        c25 c25Var = this.y;
        c25Var.d.K();
        bn.release((View) null, c25Var.q);
        c25Var.q = null;
    }

    @Override
    public final void d(RectF rectF) {
        rectF.set(-bm.M(4.0f), -bm.M(4.0f), this.T.f + bm.M(4.0f), this.P + bm.M(4.0f));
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
        v9b v9bVar = this.G;
        v9bVar.g(rectF2);
        v9bVar.d();
        v9bVar.a(canvas, eyb.p1(0.7f, -1));
        this.C.c(rectF2.left + bm.M(15.0f), rectF2.centerY(), 1.0f, -1, canvas);
        canvas.restore();
        View view = this.b;
        if (view instanceof lm1) {
            ((lm1) view).Y();
        } else {
            view.invalidate();
        }
    }

    @Override
    public final float f(int i) {
        int M;
        if (this.p) {
            M = bm.M(4.0f);
        } else {
            M = bm.M(16.0f) + i;
        }
        return M;
    }

    @Override
    public final boolean g(float r18, float r19, android.view.MotionEvent r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v4b.g(float, float, android.view.MotionEvent):boolean");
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
            this.d.I();
            this.e.a();
            this.y.d.I();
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
        return bm.M(f);
    }

    @Override
    public final void k(Canvas canvas, RectF rectF, Paint paint, Paint paint2) {
        canvas.drawRoundRect(rectF, bm.M(16.0f), bm.M(16.0f), paint);
    }

    public final void l(bb7 bb7Var, TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        long B0;
        vub vubVar;
        float f;
        vub vubVar2;
        int i;
        float f2;
        int M;
        TLObject b2;
        int i2;
        float f3 = this.O;
        boolean Q3 = bb7Var.Q3();
        boolean z = !tL_messageActionStarGiftUnique.upgrade;
        int i3 = this.a;
        if (z == Q3) {
            B0 = glc.h(i3).e();
        } else {
            B0 = bb7.B0(bb7Var.k);
        }
        TLRPC.Peer peer = tL_messageActionStarGiftUnique.from_id;
        if (peer != null) {
            B0 = si3.n(peer);
        }
        String s = si3.s(B0);
        float M2 = bm.M(10.0f) + 0.0f + bm.M(110.0f) + bm.M(9.33f);
        int i4 = 0;
        if (this.p) {
            vubVar = new vub(tL_starGiftUnique.title, 14.0f, bm.o());
            this.r = vubVar;
        } else if (tL_messageActionStarGiftUnique.peer == null && !tlc.C(bb7.B0(bb7Var.k))) {
            if (bb7.B0(bb7Var.k) == glc.h(i3).e()) {
                if (tL_starGiftUnique.crafted) {
                    vubVar = new vub(ii6.M0(2131750412, null), 14.0f, bm.o());
                    this.r = vubVar;
                } else if (tL_messageActionStarGiftUnique.resale_amount != null) {
                    vubVar = new vub(ii6.M0(2131750399, null), 14.0f, bm.o());
                    this.r = vubVar;
                } else {
                    vubVar = new vub(ii6.M0(2131750377, null), 14.0f, bm.o());
                    this.r = vubVar;
                }
            } else {
                vub vubVar3 = new vub(ii6.a0(null, null, 2131749829, s), 14.0f, bm.o());
                this.r = vubVar3;
                vubVar = vubVar3;
            }
        } else {
            vubVar = new vub(ii6.M0(2131749828, null), 14.0f, bm.o());
            this.r = vubVar;
        }
        this.q = (vubVar.h() / 2.0f) + M2;
        float h = this.r.h() + M2 + bm.M(3.0f);
        if (this.p) {
            f = 2.0f;
            vubVar2 = new vub(ii6.H(',', "Gift2CollectionNumber", tL_starGiftUnique.num), 12.0f, bm.o());
            this.t = vubVar2;
            i = i3;
        } else {
            f = 2.0f;
            StringBuilder sb = new StringBuilder();
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            i = i3;
            vubVar2 = new vub(e37.m(tL_starGiftUnique.num, ',', sb), 12.0f, null);
            this.t = vubVar2;
        }
        this.s = (vubVar2.h() / f) + h;
        float h2 = this.t.h() + h;
        if (this.p) {
            f2 = 14.0f;
        } else {
            f2 = 11.0f;
        }
        float M3 = h2 + bm.M(f2);
        ArrayList arrayList = this.w;
        arrayList.clear();
        this.u = 0.0f;
        this.v = 0.0f;
        TLRPC.TL_textWithEntities tL_textWithEntities = tL_messageActionStarGiftUnique.message;
        c25 c25Var = this.y;
        if (tL_textWithEntities != null) {
            TextPaint textPaint = c25Var.c;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities.text);
            bb7.b(spannableStringBuilder, tL_textWithEntities.entities, false, false, false, false, 0);
            Spannable E5 = bb7.E5(ry3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0), tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
            if (tL_messageActionStarGiftUnique.name_hidden) {
                b2 = null;
            } else if (tL_messageActionStarGiftUnique.from_id != null) {
                b2 = mj7.s1(i).b2(si3.n(tL_messageActionStarGiftUnique.from_id));
            } else {
                b2 = mj7.s1(i).b2(bb7Var.a1());
            }
            this.z = true;
            c25Var.c(b2);
            c25Var.m = E5;
            c25Var.s = -1;
            c25Var.b(((int) f3) - bm.M(24.0f));
            if (!this.N) {
                StaticLayout staticLayout = c25Var.n;
                if (staticLayout != null) {
                    i2 = staticLayout.getLineCount();
                } else {
                    i2 = 0;
                }
                if (i2 > 3) {
                    this.N = true;
                    StaticLayout staticLayout2 = c25Var.n;
                    if (staticLayout2 != null) {
                        i4 = staticLayout2.getLineCount();
                    }
                    this.O = (int) ((Math.min(0.4f, (i4 - 3) * 0.1f) + 1.0f) * this.O);
                    l(bb7Var, tL_messageActionStarGiftUnique, tL_starGiftUnique);
                    return;
                }
            }
            float M4 = M3 + bm.M(4.0f);
            this.x = M4;
            M3 = M4 + c25Var.u + bm.M(3.0f);
        } else {
            this.z = false;
            c25Var.c(null);
            c25Var.m = null;
            c25Var.s = -1;
            if (this.m != null) {
                if (!arrayList.isEmpty()) {
                    M3 += bm.M(6.0f);
                }
                u4b u4bVar = new u4b(M3, ii6.M0(2131750338, null), this.m.name);
                arrayList.add(u4bVar);
                float f4 = f3 * 0.5f;
                vub vubVar4 = u4bVar.b;
                vubVar4.p = f4;
                this.u = Math.max(this.u, vubVar4.c);
                vub vubVar5 = u4bVar.c;
                vubVar5.p = f4;
                this.v = Math.max(this.v, vubVar5.c);
                M3 += u4bVar.a();
            }
            if (this.k != null) {
                if (!arrayList.isEmpty()) {
                    M3 += bm.M(6.0f);
                }
                u4b u4bVar2 = new u4b(M3, ii6.M0(2131750339, null), this.k.name);
                arrayList.add(u4bVar2);
                float f5 = f3 * 0.5f;
                vub vubVar6 = u4bVar2.b;
                vubVar6.p = f5;
                this.u = Math.max(this.u, vubVar6.c);
                vub vubVar7 = u4bVar2.c;
                vubVar7.p = f5;
                this.v = Math.max(this.v, vubVar7.c);
                M3 = u4bVar2.a() + M3;
            }
            if (this.l != null) {
                if (!arrayList.isEmpty()) {
                    M3 += bm.M(6.0f);
                }
                u4b u4bVar3 = new u4b(M3, ii6.M0(2131750331, null), this.l.name);
                arrayList.add(u4bVar3);
                float f6 = f3 * 0.5f;
                vub vubVar8 = u4bVar3.b;
                vubVar8.p = f6;
                this.u = Math.max(this.u, vubVar8.c);
                vub vubVar9 = u4bVar3.c;
                vubVar9.p = f6;
                this.v = Math.max(this.v, vubVar9.c);
                M3 += u4bVar3.a();
            }
        }
        float M5 = M3 + bm.M(11.66f);
        if (!this.p) {
            this.A = M5;
            this.C = new vub(ii6.M0(2131749825, null), 14.0f, bm.o());
            float M6 = bm.M(30.0f);
            this.B = M6;
            M5 += M6;
            M = bm.M(11.0f);
        } else {
            M = bm.M(10.0f);
        }
        this.P = (int) (M5 + M);
    }

    public final void m(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, String str) {
        Spanned spanned;
        int i;
        float f = this.O;
        float M = bm.M(10.0f) + 0.0f + bm.M(110.0f) + bm.M(9.33f);
        int i2 = 0;
        TLObject tLObject = null;
        vub vubVar = new vub(ii6.a0(null, null, 2131749829, si3.s(j)), 14.0f, bm.o());
        this.r = vubVar;
        this.q = (vubVar.h() / 2.0f) + M;
        float h = this.r.h() + M + bm.M(3.0f);
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        vub vubVar2 = new vub(e37.m(tL_starGiftUnique.num, ',', sb), 12.0f, null);
        this.t = vubVar2;
        this.s = (vubVar2.h() / 2.0f) + h;
        float h2 = this.t.h() + h + bm.M(11.0f);
        this.w.clear();
        this.u = 0.0f;
        this.v = 0.0f;
        c25 c25Var = this.y;
        TextPaint textPaint = c25Var.c;
        if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities.text);
            bb7.b(spannableStringBuilder, tL_textWithEntities.entities, false, false, false, false, 0);
            spanned = bb7.E5(ry3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0), tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
        } else {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(ii6.M0(2131749663, null));
            spannableStringBuilder2.setSpan(new ForegroundColorSpan(-1593835521), 0, spannableStringBuilder2.length(), 33);
            spanned = spannableStringBuilder2;
        }
        if (j != 0) {
            tLObject = mj7.s1(this.a).b2(j);
        }
        this.z = true;
        c25Var.c(tLObject);
        c25Var.m = spanned;
        c25Var.s = -1;
        c25Var.b(((int) f) - bm.M(24.0f));
        if (!this.N) {
            StaticLayout staticLayout = c25Var.n;
            if (staticLayout != null) {
                i = staticLayout.getLineCount();
            } else {
                i = 0;
            }
            if (i > 3) {
                this.N = true;
                StaticLayout staticLayout2 = c25Var.n;
                if (staticLayout2 != null) {
                    i2 = staticLayout2.getLineCount();
                }
                this.O = (int) ((Math.min(0.4f, (i2 - 3) * 0.1f) + 1.0f) * this.O);
                m(tL_starGiftUnique, j, tL_textWithEntities, str);
                return;
            }
        }
        float M2 = h2 + bm.M(4.0f);
        this.x = M2;
        float M3 = M2 + c25Var.u + bm.M(3.0f) + bm.M(11.66f);
        this.A = M3;
        this.C = new vub(str, 14.0f, bm.o());
        float M4 = bm.M(30.0f);
        this.B = M4;
        this.P = (int) (M3 + M4 + bm.M(11.0f));
    }
}
