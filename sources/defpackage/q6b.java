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
public final class q6b implements q8 {
    public float A;
    public float B;
    public dxb C;
    public final RectF D;
    private final Path E;
    public final Paint F;
    public final qbb G;
    public final b61 H;
    public final b61 I;
    public final b61 J;
    public final RectF K;
    public boolean L;
    public int M;
    public boolean N;
    public int O;
    public int P;
    public TLRPC.TL_messageActionStarGiftUnique Q;
    public fc7 R;
    public boolean S;
    public final ob4 T;
    public d25 U;
    public d25 V;
    public final int a;
    public final View b;
    public final k0c c;
    public final ImageReceiver d;
    public final om e;
    public int g;
    public RadialGradient h;
    public final x35 j;
    public TL_stars.starGiftAttributeBackdrop k;
    public TL_stars.starGiftAttributePattern l;
    public TL_stars.starGiftAttributeModel m;
    public boolean p;
    public float q;
    public dxb r;
    public float s;
    public dxb t;
    public float u;
    public float v;
    public float x;
    public final l25 y;
    public boolean z;
    public final Paint f = new Paint(1);
    public final Matrix i = new Matrix();
    public final RectF n = new RectF();
    private final Path o = new Path();
    public final ArrayList w = new ArrayList();

    public q6b(int i, k0c k0cVar, View view) {
        l25 l25Var = new l25();
        this.y = l25Var;
        this.D = new RectF();
        this.E = new Path();
        this.F = new Paint();
        this.G = new qbb(1, 25);
        this.K = new RectF();
        this.T = new ob4(0, new eea(this, (byte) 10), a73.h, 320L);
        this.a = i;
        this.b = view;
        this.c = k0cVar;
        this.j = new x35(view, 1.0f);
        this.H = new b61(view);
        this.I = new b61(view);
        this.J = new b61(view);
        this.d = new ImageReceiver(view);
        this.e = new om(bm.M(28.0f), view);
        l25Var.r = view;
        l25Var.d.n0(view);
    }

    public final void a(defpackage.fc7 r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q6b.a(fc7, boolean):void");
    }

    @Override
    public final void b(Canvas canvas) {
        boolean z = this.L;
        x35 x35Var = this.j;
        if (z && x35Var != null) {
            int i = this.M;
            int i2 = r1c.b;
            if (i != i2) {
                this.M = i2;
                try {
                    x35Var.f(p0c.u0(p0c.k7, this.c));
                } catch (Exception e) {
                    zf4.g(e, true);
                }
            }
        }
        ob4 ob4Var = this.T;
        float f = ob4Var.f;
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
        l2b.a(canvas, 1, omVar, rectF.width(), rectF.height(), 1.0f, 1.1f);
        canvas.restore();
        ImageReceiver imageReceiver = this.d;
        imageReceiver.g0(f2 - (bm.M(110.0f) / 2.0f), bm.M(10.0f), bm.M(110.0f), bm.M(110.0f));
        imageReceiver.g(canvas);
        int p1 = p0c.p1(0.6f, -1);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop3 = this.k;
        if (stargiftattributebackdrop3 != null) {
            p1 = stargiftattributebackdrop3.text_color | (-16777216);
        }
        int i3 = p1;
        this.r.p = ob4Var.f - bm.M(12.0f);
        dxb dxbVar = this.r;
        dxbVar.c(f2 - (dxbVar.c / 2.0f), this.q, 1.0f, -1, canvas);
        this.t.p = ob4Var.f - bm.M(12.0f);
        dxb dxbVar2 = this.t;
        Canvas canvas2 = canvas;
        int i4 = i3;
        dxbVar2.c(f2 - (dxbVar2.c / 2.0f), this.s, 1.0f, i4, canvas2);
        if (this.z) {
            l25 l25Var = this.y;
            int i5 = l25Var.t;
            int i6 = l25Var.u;
            int i7 = (int) (f2 - (i5 / 2.0f));
            int i8 = (int) this.x;
            int i9 = i5 + i7;
            l25Var.setBounds(i7, i8, i9, i8 + i6);
            float f3 = this.x;
            RectF rectF2 = this.K;
            rectF2.set(i7, f3, i9, i6 + f3);
            float a2 = this.J.a(0.04f);
            canvas2.save();
            canvas2.scale(a2, a2, rectF2.centerX(), rectF2.centerY());
            l25Var.draw(canvas2);
            canvas2.restore();
        } else {
            float f4 = 9.0f;
            float M = this.u + bm.M(9.0f) + this.v;
            ArrayList arrayList = this.w;
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                int i11 = i10 + 1;
                p6b p6bVar = (p6b) arrayList.get(i10);
                dxb dxbVar3 = p6bVar.b;
                float f5 = f2 - (M / 2.0f);
                float f6 = f4;
                dxbVar3.c((f5 + this.u) - dxbVar3.c, p6bVar.a, 1.0f, i4, canvas2);
                canvas2 = canvas;
                p6bVar.c.c(f5 + this.u + bm.M(f6), p6bVar.a, 1.0f, -1, canvas2);
                i4 = i4;
                i10 = i11;
                f4 = f6;
            }
        }
        int i12 = i4;
        if (!this.p) {
            float A = xu2.A(this.C.c, bm.M(30.0f), 2.0f, f2);
            float f7 = this.A;
            float w = ho4.w(this.C.c, bm.M(30.0f), 2.0f, f2);
            float f8 = this.A + this.B;
            RectF rectF3 = this.D;
            rectF3.set(A, f7, w, f8);
            this.E.rewind();
            Path path = this.E;
            float f9 = this.B / 2.0f;
            path.addRoundRect(rectF3, f9, f9, Path.Direction.CW);
            int p12 = p0c.p1(0.13f, -16777216);
            Paint paint2 = this.F;
            paint2.setColor(p12);
            float a3 = this.H.a(0.075f);
            canvas2.scale(a3, a3, rectF3.centerX(), rectF3.centerY());
            canvas2.drawPath(this.E, paint2);
            canvas2.restore();
            x35Var.setBounds(((int) rectF.right) - bm.M(46.67f), ((int) rectF.top) - bm.M(1.33f), bm.M(1.33f) + ((int) rectF.right), bm.M(46.67f) + ((int) rectF.top));
            x35Var.y = i12;
            x35Var.draw(canvas2);
        }
        canvas2.restore();
    }

    @Override
    public final void c() {
        this.S = false;
        this.d.J();
        this.e.b();
        l25 l25Var = this.y;
        l25Var.d.J();
        bn.release((View) null, l25Var.q);
        l25Var.q = null;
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
        qbb qbbVar = this.G;
        qbbVar.g(rectF2);
        qbbVar.d();
        qbbVar.a(canvas, p0c.p1(0.7f, -1));
        this.C.c(rectF2.left + bm.M(15.0f), rectF2.centerY(), 1.0f, -1, canvas);
        canvas.restore();
        View view = this.b;
        if (view instanceof im1) {
            ((im1) view).X();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q6b.g(float, float, android.view.MotionEvent):boolean");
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
        return bm.M(f);
    }

    @Override
    public final void k(Canvas canvas, RectF rectF, Paint paint, Paint paint2) {
        canvas.drawRoundRect(rectF, bm.M(16.0f), bm.M(16.0f), paint);
    }

    public final void l(fc7 fc7Var, TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        long E0;
        dxb dxbVar;
        float f;
        dxb dxbVar2;
        int i;
        float f2;
        int M;
        TLObject d2;
        int i2;
        float f3 = this.O;
        boolean Y3 = fc7Var.Y3();
        boolean z = !tL_messageActionStarGiftUnique.upgrade;
        int i3 = this.a;
        if (z == Y3) {
            E0 = znc.h(i3).e();
        } else {
            E0 = fc7.E0(fc7Var.k);
        }
        TLRPC.Peer peer = tL_messageActionStarGiftUnique.from_id;
        if (peer != null) {
            E0 = qi3.n(peer);
        }
        String s = qi3.s(E0);
        float M2 = bm.M(10.0f) + 0.0f + bm.M(110.0f) + bm.M(9.33f);
        int i4 = 0;
        if (this.p) {
            dxbVar = new dxb(tL_starGiftUnique.title, 14.0f, bm.o());
            this.r = dxbVar;
        } else if (tL_messageActionStarGiftUnique.peer == null && !moc.C(fc7.E0(fc7Var.k))) {
            if (fc7.E0(fc7Var.k) == znc.h(i3).e()) {
                if (tL_starGiftUnique.crafted) {
                    dxbVar = new dxb(wi6.M0(2131750375, null), 14.0f, bm.o());
                    this.r = dxbVar;
                } else if (tL_messageActionStarGiftUnique.resale_amount != null) {
                    dxbVar = new dxb(wi6.M0(2131750362, null), 14.0f, bm.o());
                    this.r = dxbVar;
                } else {
                    dxbVar = new dxb(wi6.M0(2131750340, null), 14.0f, bm.o());
                    this.r = dxbVar;
                }
            } else {
                dxb dxbVar3 = new dxb(wi6.a0(null, null, 2131749792, s), 14.0f, bm.o());
                this.r = dxbVar3;
                dxbVar = dxbVar3;
            }
        } else {
            dxbVar = new dxb(wi6.M0(2131749791, null), 14.0f, bm.o());
            this.r = dxbVar;
        }
        this.q = (dxbVar.h() / 2.0f) + M2;
        float h = this.r.h() + M2 + bm.M(3.0f);
        if (this.p) {
            f = 2.0f;
            dxbVar2 = new dxb(wi6.H(',', "Gift2CollectionNumber", tL_starGiftUnique.num), 12.0f, bm.o());
            this.t = dxbVar2;
            i = i3;
        } else {
            f = 2.0f;
            StringBuilder sb = new StringBuilder();
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            i = i3;
            dxbVar2 = new dxb(j47.m(tL_starGiftUnique.num, ',', sb), 12.0f, null);
            this.t = dxbVar2;
        }
        this.s = (dxbVar2.h() / f) + h;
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
        l25 l25Var = this.y;
        if (tL_textWithEntities != null) {
            TextPaint textPaint = l25Var.c;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities.text);
            fc7.b(spannableStringBuilder, tL_textWithEntities.entities, false, false, false, false, 0);
            Spannable M5 = fc7.M5(sy3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0), tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
            if (tL_messageActionStarGiftUnique.name_hidden) {
                d2 = null;
            } else if (tL_messageActionStarGiftUnique.from_id != null) {
                d2 = pk7.u1(i).d2(qi3.n(tL_messageActionStarGiftUnique.from_id));
            } else {
                d2 = pk7.u1(i).d2(fc7Var.d1());
            }
            this.z = true;
            l25Var.c(d2);
            l25Var.m = M5;
            l25Var.s = -1;
            l25Var.b(((int) f3) - bm.M(24.0f));
            if (!this.N) {
                StaticLayout staticLayout = l25Var.n;
                if (staticLayout != null) {
                    i2 = staticLayout.getLineCount();
                } else {
                    i2 = 0;
                }
                if (i2 > 3) {
                    this.N = true;
                    StaticLayout staticLayout2 = l25Var.n;
                    if (staticLayout2 != null) {
                        i4 = staticLayout2.getLineCount();
                    }
                    this.O = (int) ((Math.min(0.4f, (i4 - 3) * 0.1f) + 1.0f) * this.O);
                    l(fc7Var, tL_messageActionStarGiftUnique, tL_starGiftUnique);
                    return;
                }
            }
            float M4 = M3 + bm.M(4.0f);
            this.x = M4;
            M3 = M4 + l25Var.u + bm.M(3.0f);
        } else {
            this.z = false;
            l25Var.c(null);
            l25Var.m = null;
            l25Var.s = -1;
            if (this.m != null) {
                if (!arrayList.isEmpty()) {
                    M3 += bm.M(6.0f);
                }
                p6b p6bVar = new p6b(M3, wi6.M0(2131750301, null), this.m.name);
                arrayList.add(p6bVar);
                float f4 = f3 * 0.5f;
                dxb dxbVar4 = p6bVar.b;
                dxbVar4.p = f4;
                this.u = Math.max(this.u, dxbVar4.c);
                dxb dxbVar5 = p6bVar.c;
                dxbVar5.p = f4;
                this.v = Math.max(this.v, dxbVar5.c);
                M3 += p6bVar.a();
            }
            if (this.k != null) {
                if (!arrayList.isEmpty()) {
                    M3 += bm.M(6.0f);
                }
                p6b p6bVar2 = new p6b(M3, wi6.M0(2131750302, null), this.k.name);
                arrayList.add(p6bVar2);
                float f5 = f3 * 0.5f;
                dxb dxbVar6 = p6bVar2.b;
                dxbVar6.p = f5;
                this.u = Math.max(this.u, dxbVar6.c);
                dxb dxbVar7 = p6bVar2.c;
                dxbVar7.p = f5;
                this.v = Math.max(this.v, dxbVar7.c);
                M3 = p6bVar2.a() + M3;
            }
            if (this.l != null) {
                if (!arrayList.isEmpty()) {
                    M3 += bm.M(6.0f);
                }
                p6b p6bVar3 = new p6b(M3, wi6.M0(2131750294, null), this.l.name);
                arrayList.add(p6bVar3);
                float f6 = f3 * 0.5f;
                dxb dxbVar8 = p6bVar3.b;
                dxbVar8.p = f6;
                this.u = Math.max(this.u, dxbVar8.c);
                dxb dxbVar9 = p6bVar3.c;
                dxbVar9.p = f6;
                this.v = Math.max(this.v, dxbVar9.c);
                M3 += p6bVar3.a();
            }
        }
        float M6 = M3 + bm.M(11.66f);
        if (!this.p) {
            this.A = M6;
            this.C = new dxb(wi6.M0(2131749788, null), 14.0f, bm.o());
            float M7 = bm.M(30.0f);
            this.B = M7;
            M6 += M7;
            M = bm.M(11.0f);
        } else {
            M = bm.M(10.0f);
        }
        this.P = (int) (M6 + M);
    }

    public final void m(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, String str) {
        Spanned spanned;
        int i;
        float f = this.O;
        float M = bm.M(10.0f) + 0.0f + bm.M(110.0f) + bm.M(9.33f);
        int i2 = 0;
        TLObject tLObject = null;
        dxb dxbVar = new dxb(wi6.a0(null, null, 2131749792, qi3.s(j)), 14.0f, bm.o());
        this.r = dxbVar;
        this.q = (dxbVar.h() / 2.0f) + M;
        float h = this.r.h() + M + bm.M(3.0f);
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        dxb dxbVar2 = new dxb(j47.m(tL_starGiftUnique.num, ',', sb), 12.0f, null);
        this.t = dxbVar2;
        this.s = (dxbVar2.h() / 2.0f) + h;
        float h2 = this.t.h() + h + bm.M(11.0f);
        this.w.clear();
        this.u = 0.0f;
        this.v = 0.0f;
        l25 l25Var = this.y;
        TextPaint textPaint = l25Var.c;
        if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities.text);
            fc7.b(spannableStringBuilder, tL_textWithEntities.entities, false, false, false, false, 0);
            spanned = fc7.M5(sy3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0), tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
        } else {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(wi6.M0(2131749626, null));
            spannableStringBuilder2.setSpan(new ForegroundColorSpan(-1593835521), 0, spannableStringBuilder2.length(), 33);
            spanned = spannableStringBuilder2;
        }
        if (j != 0) {
            tLObject = pk7.u1(this.a).d2(j);
        }
        this.z = true;
        l25Var.c(tLObject);
        l25Var.m = spanned;
        l25Var.s = -1;
        l25Var.b(((int) f) - bm.M(24.0f));
        if (!this.N) {
            StaticLayout staticLayout = l25Var.n;
            if (staticLayout != null) {
                i = staticLayout.getLineCount();
            } else {
                i = 0;
            }
            if (i > 3) {
                this.N = true;
                StaticLayout staticLayout2 = l25Var.n;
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
        float M3 = M2 + l25Var.u + bm.M(3.0f) + bm.M(11.66f);
        this.A = M3;
        this.C = new dxb(str, 14.0f, bm.o());
        float M4 = bm.M(30.0f);
        this.B = M4;
        this.P = (int) (M3 + M4 + bm.M(11.0f));
    }
}
