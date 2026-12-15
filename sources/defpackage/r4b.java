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
public final class r4b implements q8 {
    public float A;
    public float B;
    public mub C;
    public final RectF D;
    private final Path E;
    public final Paint F;
    public final r9b G;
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
    public xa7 R;
    public boolean S;
    public final ob4 T;
    public r15 U;
    public r15 V;
    public final int a;
    public final View b;
    public final rxb c;
    public final ImageReceiver d;
    public final om e;
    public int g;
    public RadialGradient h;
    public final k35 j;
    public TL_stars.starGiftAttributeBackdrop k;
    public TL_stars.starGiftAttributePattern l;
    public TL_stars.starGiftAttributeModel m;
    public boolean p;
    public float q;
    public mub r;
    public float s;
    public mub t;
    public float u;
    public float v;
    public float x;
    public final z15 y;
    public boolean z;
    public final Paint f = new Paint(1);
    public final Matrix i = new Matrix();
    public final RectF n = new RectF();
    private final Path o = new Path();
    public final ArrayList w = new ArrayList();

    public r4b(int i, rxb rxbVar, View view) {
        z15 z15Var = new z15();
        this.y = z15Var;
        this.D = new RectF();
        this.E = new Path();
        this.F = new Paint();
        this.G = new r9b(1, 25);
        this.K = new RectF();
        this.T = new ob4(0, new jpa(this, (byte) 6), f73.h, 320L);
        this.a = i;
        this.b = view;
        this.c = rxbVar;
        this.j = new k35(view, 1.0f);
        this.H = new e61(view);
        this.I = new e61(view);
        this.J = new e61(view);
        this.d = new ImageReceiver(view);
        this.e = new om(bm.M(28.0f), view);
        z15Var.r = view;
        z15Var.d.p0(view);
    }

    public final void a(defpackage.xa7 r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r4b.a(xa7, boolean):void");
    }

    @Override
    public final void b(Canvas canvas) {
        boolean z = this.L;
        k35 k35Var = this.j;
        if (z && k35Var != null) {
            int i = this.M;
            int i2 = xyb.b;
            if (i != i2) {
                this.M = i2;
                try {
                    k35Var.f(vxb.u0(vxb.k7, this.c));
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
        l0b.a(canvas, 1, omVar, rectF.width(), rectF.height(), 1.0f, 1.1f);
        canvas.restore();
        ImageReceiver imageReceiver = this.d;
        imageReceiver.i0(f2 - (bm.M(110.0f) / 2.0f), bm.M(10.0f), bm.M(110.0f), bm.M(110.0f));
        imageReceiver.h(canvas, null);
        int p1 = vxb.p1(0.6f, -1);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop3 = this.k;
        if (stargiftattributebackdrop3 != null) {
            p1 = stargiftattributebackdrop3.text_color | (-16777216);
        }
        int i3 = p1;
        this.r.p = ob4Var.f - bm.M(12.0f);
        mub mubVar = this.r;
        mubVar.c(f2 - (mubVar.c / 2.0f), this.q, 1.0f, -1, canvas);
        this.t.p = ob4Var.f - bm.M(12.0f);
        mub mubVar2 = this.t;
        Canvas canvas2 = canvas;
        int i4 = i3;
        mubVar2.c(f2 - (mubVar2.c / 2.0f), this.s, 1.0f, i4, canvas2);
        if (this.z) {
            z15 z15Var = this.y;
            int i5 = z15Var.t;
            int i6 = z15Var.u;
            int i7 = (int) (f2 - (i5 / 2.0f));
            int i8 = (int) this.x;
            int i9 = i5 + i7;
            z15Var.setBounds(i7, i8, i9, i8 + i6);
            float f3 = this.x;
            RectF rectF2 = this.K;
            rectF2.set(i7, f3, i9, i6 + f3);
            float a2 = this.J.a(0.04f);
            canvas2.save();
            canvas2.scale(a2, a2, rectF2.centerX(), rectF2.centerY());
            z15Var.draw(canvas2);
            canvas2.restore();
        } else {
            float f4 = 9.0f;
            float M = this.u + bm.M(9.0f) + this.v;
            ArrayList arrayList = this.w;
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                int i11 = i10 + 1;
                q4b q4bVar = (q4b) arrayList.get(i10);
                mub mubVar3 = q4bVar.b;
                float f5 = f2 - (M / 2.0f);
                float f6 = f4;
                mubVar3.c((f5 + this.u) - mubVar3.c, q4bVar.a, 1.0f, i4, canvas2);
                canvas2 = canvas;
                q4bVar.c.c(f5 + this.u + bm.M(f6), q4bVar.a, 1.0f, -1, canvas2);
                i4 = i4;
                i10 = i11;
                f4 = f6;
            }
        }
        int i12 = i4;
        if (!this.p) {
            float A = zu2.A(this.C.c, bm.M(30.0f), 2.0f, f2);
            float f7 = this.A;
            float f8 = go4.f(this.C.c, bm.M(30.0f), 2.0f, f2);
            float f9 = this.A + this.B;
            RectF rectF3 = this.D;
            rectF3.set(A, f7, f8, f9);
            this.E.rewind();
            Path path = this.E;
            float f10 = this.B / 2.0f;
            path.addRoundRect(rectF3, f10, f10, Path.Direction.CW);
            int p12 = vxb.p1(0.13f, -16777216);
            Paint paint2 = this.F;
            paint2.setColor(p12);
            float a3 = this.H.a(0.075f);
            canvas2.scale(a3, a3, rectF3.centerX(), rectF3.centerY());
            canvas2.drawPath(this.E, paint2);
            canvas2.restore();
            k35Var.setBounds(((int) rectF.right) - bm.M(46.67f), ((int) rectF.top) - bm.M(1.33f), bm.M(1.33f) + ((int) rectF.right), bm.M(46.67f) + ((int) rectF.top));
            k35Var.y = i12;
            k35Var.draw(canvas2);
        }
        canvas2.restore();
    }

    @Override
    public final void c() {
        this.S = false;
        this.d.K();
        this.e.b();
        z15 z15Var = this.y;
        z15Var.d.K();
        bn.release((View) null, z15Var.q);
        z15Var.q = null;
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
        r9b r9bVar = this.G;
        r9bVar.g(rectF2);
        r9bVar.d();
        r9bVar.a(canvas, vxb.p1(0.7f, -1));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r4b.g(float, float, android.view.MotionEvent):boolean");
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

    public final void l(xa7 xa7Var, TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        long B0;
        mub mubVar;
        float f;
        mub mubVar2;
        int i;
        float f2;
        int M;
        TLObject b2;
        int i2;
        float f3 = this.O;
        boolean Q3 = xa7Var.Q3();
        boolean z = !tL_messageActionStarGiftUnique.upgrade;
        int i3 = this.a;
        if (z == Q3) {
            B0 = wkc.h(i3).e();
        } else {
            B0 = xa7.B0(xa7Var.k);
        }
        TLRPC.Peer peer = tL_messageActionStarGiftUnique.from_id;
        if (peer != null) {
            B0 = ri3.n(peer);
        }
        String s = ri3.s(B0);
        float M2 = bm.M(10.0f) + 0.0f + bm.M(110.0f) + bm.M(9.33f);
        int i4 = 0;
        if (this.p) {
            mubVar = new mub(tL_starGiftUnique.title, 14.0f, bm.o());
            this.r = mubVar;
        } else if (tL_messageActionStarGiftUnique.peer == null && !klc.C(xa7.B0(xa7Var.k))) {
            if (xa7.B0(xa7Var.k) == wkc.h(i3).e()) {
                if (tL_starGiftUnique.crafted) {
                    mubVar = new mub(fi6.M0(2131750412, null), 14.0f, bm.o());
                    this.r = mubVar;
                } else if (tL_messageActionStarGiftUnique.resale_amount != null) {
                    mubVar = new mub(fi6.M0(2131750399, null), 14.0f, bm.o());
                    this.r = mubVar;
                } else {
                    mubVar = new mub(fi6.M0(2131750377, null), 14.0f, bm.o());
                    this.r = mubVar;
                }
            } else {
                mub mubVar3 = new mub(fi6.a0(null, null, 2131749829, s), 14.0f, bm.o());
                this.r = mubVar3;
                mubVar = mubVar3;
            }
        } else {
            mubVar = new mub(fi6.M0(2131749828, null), 14.0f, bm.o());
            this.r = mubVar;
        }
        this.q = (mubVar.h() / 2.0f) + M2;
        float h = this.r.h() + M2 + bm.M(3.0f);
        if (this.p) {
            f = 2.0f;
            mubVar2 = new mub(fi6.H(',', "Gift2CollectionNumber", tL_starGiftUnique.num), 12.0f, bm.o());
            this.t = mubVar2;
            i = i3;
        } else {
            f = 2.0f;
            StringBuilder sb = new StringBuilder();
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            i = i3;
            mubVar2 = new mub(a37.m(tL_starGiftUnique.num, ',', sb), 12.0f, null);
            this.t = mubVar2;
        }
        this.s = (mubVar2.h() / f) + h;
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
        z15 z15Var = this.y;
        if (tL_textWithEntities != null) {
            TextPaint textPaint = z15Var.c;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities.text);
            xa7.b(spannableStringBuilder, tL_textWithEntities.entities, false, false, false, false, 0);
            Spannable E5 = xa7.E5(oy3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0), tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
            if (tL_messageActionStarGiftUnique.name_hidden) {
                b2 = null;
            } else if (tL_messageActionStarGiftUnique.from_id != null) {
                b2 = ij7.s1(i).b2(ri3.n(tL_messageActionStarGiftUnique.from_id));
            } else {
                b2 = ij7.s1(i).b2(xa7Var.a1());
            }
            this.z = true;
            z15Var.c(b2);
            z15Var.m = E5;
            z15Var.s = -1;
            z15Var.b(((int) f3) - bm.M(24.0f));
            if (!this.N) {
                StaticLayout staticLayout = z15Var.n;
                if (staticLayout != null) {
                    i2 = staticLayout.getLineCount();
                } else {
                    i2 = 0;
                }
                if (i2 > 3) {
                    this.N = true;
                    StaticLayout staticLayout2 = z15Var.n;
                    if (staticLayout2 != null) {
                        i4 = staticLayout2.getLineCount();
                    }
                    this.O = (int) ((Math.min(0.4f, (i4 - 3) * 0.1f) + 1.0f) * this.O);
                    l(xa7Var, tL_messageActionStarGiftUnique, tL_starGiftUnique);
                    return;
                }
            }
            float M4 = M3 + bm.M(4.0f);
            this.x = M4;
            M3 = M4 + z15Var.u + bm.M(3.0f);
        } else {
            this.z = false;
            z15Var.c(null);
            z15Var.m = null;
            z15Var.s = -1;
            if (this.m != null) {
                if (!arrayList.isEmpty()) {
                    M3 += bm.M(6.0f);
                }
                q4b q4bVar = new q4b(M3, fi6.M0(2131750338, null), this.m.name);
                arrayList.add(q4bVar);
                float f4 = f3 * 0.5f;
                mub mubVar4 = q4bVar.b;
                mubVar4.p = f4;
                this.u = Math.max(this.u, mubVar4.c);
                mub mubVar5 = q4bVar.c;
                mubVar5.p = f4;
                this.v = Math.max(this.v, mubVar5.c);
                M3 += q4bVar.a();
            }
            if (this.k != null) {
                if (!arrayList.isEmpty()) {
                    M3 += bm.M(6.0f);
                }
                q4b q4bVar2 = new q4b(M3, fi6.M0(2131750339, null), this.k.name);
                arrayList.add(q4bVar2);
                float f5 = f3 * 0.5f;
                mub mubVar6 = q4bVar2.b;
                mubVar6.p = f5;
                this.u = Math.max(this.u, mubVar6.c);
                mub mubVar7 = q4bVar2.c;
                mubVar7.p = f5;
                this.v = Math.max(this.v, mubVar7.c);
                M3 = q4bVar2.a() + M3;
            }
            if (this.l != null) {
                if (!arrayList.isEmpty()) {
                    M3 += bm.M(6.0f);
                }
                q4b q4bVar3 = new q4b(M3, fi6.M0(2131750331, null), this.l.name);
                arrayList.add(q4bVar3);
                float f6 = f3 * 0.5f;
                mub mubVar8 = q4bVar3.b;
                mubVar8.p = f6;
                this.u = Math.max(this.u, mubVar8.c);
                mub mubVar9 = q4bVar3.c;
                mubVar9.p = f6;
                this.v = Math.max(this.v, mubVar9.c);
                M3 += q4bVar3.a();
            }
        }
        float M5 = M3 + bm.M(11.66f);
        if (!this.p) {
            this.A = M5;
            this.C = new mub(fi6.M0(2131749825, null), 14.0f, bm.o());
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
        mub mubVar = new mub(fi6.a0(null, null, 2131749829, ri3.s(j)), 14.0f, bm.o());
        this.r = mubVar;
        this.q = (mubVar.h() / 2.0f) + M;
        float h = this.r.h() + M + bm.M(3.0f);
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        mub mubVar2 = new mub(a37.m(tL_starGiftUnique.num, ',', sb), 12.0f, null);
        this.t = mubVar2;
        this.s = (mubVar2.h() / 2.0f) + h;
        float h2 = this.t.h() + h + bm.M(11.0f);
        this.w.clear();
        this.u = 0.0f;
        this.v = 0.0f;
        z15 z15Var = this.y;
        TextPaint textPaint = z15Var.c;
        if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities.text);
            xa7.b(spannableStringBuilder, tL_textWithEntities.entities, false, false, false, false, 0);
            spanned = xa7.E5(oy3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0), tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
        } else {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(fi6.M0(2131749663, null));
            spannableStringBuilder2.setSpan(new ForegroundColorSpan(-1593835521), 0, spannableStringBuilder2.length(), 33);
            spanned = spannableStringBuilder2;
        }
        if (j != 0) {
            tLObject = ij7.s1(this.a).b2(j);
        }
        this.z = true;
        z15Var.c(tLObject);
        z15Var.m = spanned;
        z15Var.s = -1;
        z15Var.b(((int) f) - bm.M(24.0f));
        if (!this.N) {
            StaticLayout staticLayout = z15Var.n;
            if (staticLayout != null) {
                i = staticLayout.getLineCount();
            } else {
                i = 0;
            }
            if (i > 3) {
                this.N = true;
                StaticLayout staticLayout2 = z15Var.n;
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
        float M3 = M2 + z15Var.u + bm.M(3.0f) + bm.M(11.66f);
        this.A = M3;
        this.C = new mub(str, 14.0f, bm.o());
        float M4 = bm.M(30.0f);
        this.B = M4;
        this.P = (int) (M3 + M4 + bm.M(11.0f));
    }
}
