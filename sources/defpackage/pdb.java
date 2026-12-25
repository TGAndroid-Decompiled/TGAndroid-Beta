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
public final class pdb implements q8 {
    public float A;
    public float B;
    public t3c C;
    public final RectF D;
    private final Path E;
    public final Paint F;
    public final pib G;
    public final t71 H;
    public final t71 I;
    public final t71 J;
    public final RectF K;
    public boolean L;
    public int M;
    public boolean N;
    public int O;
    public int P;
    public TLRPC.TL_messageActionStarGiftUnique Q;
    public qh7 R;
    public boolean S;
    public final gg4 T;
    public b75 U;
    public b75 V;
    public final int a;
    public final View b;
    public final z6c c;
    public final ImageReceiver d;
    public final pn e;
    public int g;
    public RadialGradient h;
    public final y85 j;
    public TL_stars.starGiftAttributeBackdrop k;
    public TL_stars.starGiftAttributePattern l;
    public TL_stars.starGiftAttributeModel m;
    public boolean p;
    public float q;
    public t3c r;
    public float s;
    public t3c t;
    public float u;
    public float v;
    public float x;
    public final k75 y;
    public boolean z;
    public final Paint f = new Paint(1);
    public final Matrix i = new Matrix();
    public final RectF n = new RectF();
    private final Path o = new Path();
    public final ArrayList w = new ArrayList();

    public pdb(int i, z6c z6cVar, View view) {
        k75 k75Var = new k75();
        this.y = k75Var;
        this.D = new RectF();
        this.E = new Path();
        this.F = new Paint();
        this.G = new pib(1, 25);
        this.K = new RectF();
        this.T = new gg4(0, new cka(this, (byte) 11), k93.h, 320L);
        this.a = i;
        this.b = view;
        this.c = z6cVar;
        this.j = new y85(view, 1.0f);
        this.H = new t71(view);
        this.I = new t71(view);
        this.J = new t71(view);
        this.d = new ImageReceiver(view);
        this.e = new pn(cn.M(28.0f), view);
        k75Var.r = view;
        k75Var.d.o0(view);
    }

    public final void a(defpackage.qh7 r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pdb.a(qh7, boolean):void");
    }

    @Override
    public final void b(Canvas canvas) {
        boolean z = this.L;
        y85 y85Var = this.j;
        if (z && y85Var != null) {
            int i = this.M;
            int i2 = f8c.b;
            if (i != i2) {
                this.M = i2;
                try {
                    y85Var.f(d7c.u0(d7c.k7, this.c));
                } catch (Exception e) {
                    rk4.g(e, true);
                }
            }
        }
        gg4 gg4Var = this.T;
        float f = gg4Var.f;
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
        this.o.addRoundRect(rectF, cn.M(14.0f), cn.M(14.0f), Path.Direction.CW);
        canvas.save();
        float a = this.I.a(0.0125f);
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        canvas.save();
        canvas.clipPath(this.o);
        canvas.drawPaint(paint);
        canvas.save();
        canvas.translate(f2, cn.M(65.0f));
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = this.k;
        pn pnVar = this.e;
        if (stargiftattributebackdrop2 != null) {
            pnVar.k(Integer.valueOf(stargiftattributebackdrop2.pattern_color | (-16777216)));
        }
        h9b.a(canvas, 1, pnVar, rectF.width(), rectF.height(), 1.0f, 1.1f);
        canvas.restore();
        ImageReceiver imageReceiver = this.d;
        imageReceiver.h0(f2 - (cn.M(110.0f) / 2.0f), cn.M(10.0f), cn.M(110.0f), cn.M(110.0f));
        imageReceiver.g(canvas);
        int q1 = d7c.q1(0.6f, -1);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop3 = this.k;
        if (stargiftattributebackdrop3 != null) {
            q1 = stargiftattributebackdrop3.text_color | (-16777216);
        }
        int i3 = q1;
        this.r.p = gg4Var.f - cn.M(12.0f);
        t3c t3cVar = this.r;
        t3cVar.c(f2 - (t3cVar.c / 2.0f), this.q, 1.0f, -1, canvas);
        this.t.p = gg4Var.f - cn.M(12.0f);
        t3c t3cVar2 = this.t;
        Canvas canvas2 = canvas;
        int i4 = i3;
        t3cVar2.c(f2 - (t3cVar2.c / 2.0f), this.s, 1.0f, i4, canvas2);
        if (this.z) {
            k75 k75Var = this.y;
            int i5 = k75Var.t;
            int i6 = k75Var.u;
            int i7 = (int) (f2 - (i5 / 2.0f));
            int i8 = (int) this.x;
            int i9 = i5 + i7;
            k75Var.setBounds(i7, i8, i9, i8 + i6);
            float f3 = this.x;
            RectF rectF2 = this.K;
            rectF2.set(i7, f3, i9, i6 + f3);
            float a2 = this.J.a(0.04f);
            canvas2.save();
            canvas2.scale(a2, a2, rectF2.centerX(), rectF2.centerY());
            k75Var.draw(canvas2);
            canvas2.restore();
        } else {
            float f4 = 9.0f;
            float M = this.u + cn.M(9.0f) + this.v;
            ArrayList arrayList = this.w;
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                int i11 = i10 + 1;
                odb odbVar = (odb) arrayList.get(i10);
                t3c t3cVar3 = odbVar.b;
                float f5 = f2 - (M / 2.0f);
                float f6 = f4;
                t3cVar3.c((f5 + this.u) - t3cVar3.c, odbVar.a, 1.0f, i4, canvas2);
                canvas2 = canvas;
                odbVar.c.c(f5 + this.u + cn.M(f6), odbVar.a, 1.0f, -1, canvas2);
                i4 = i4;
                i10 = i11;
                f4 = f6;
            }
        }
        int i12 = i4;
        if (!this.p) {
            float B = yw2.B(this.C.c, cn.M(30.0f), 2.0f, f2);
            float f7 = this.A;
            float x = pl4.x(this.C.c, cn.M(30.0f), 2.0f, f2);
            float f8 = this.A + this.B;
            RectF rectF3 = this.D;
            rectF3.set(B, f7, x, f8);
            this.E.rewind();
            Path path = this.E;
            float f9 = this.B / 2.0f;
            path.addRoundRect(rectF3, f9, f9, Path.Direction.CW);
            int q12 = d7c.q1(0.13f, -16777216);
            Paint paint2 = this.F;
            paint2.setColor(q12);
            float a3 = this.H.a(0.075f);
            canvas2.scale(a3, a3, rectF3.centerX(), rectF3.centerY());
            canvas2.drawPath(this.E, paint2);
            canvas2.restore();
            y85Var.setBounds(((int) rectF.right) - cn.M(46.67f), ((int) rectF.top) - cn.M(1.33f), cn.M(1.33f) + ((int) rectF.right), cn.M(46.67f) + ((int) rectF.top));
            y85Var.y = i12;
            y85Var.draw(canvas2);
        }
        canvas2.restore();
    }

    @Override
    public final void c() {
        this.S = false;
        this.d.J();
        this.e.b();
        k75 k75Var = this.y;
        k75Var.d.J();
        co.release((View) null, k75Var.q);
        k75Var.q = null;
    }

    @Override
    public final void d(RectF rectF) {
        rectF.set(-cn.M(4.0f), -cn.M(4.0f), this.T.f + cn.M(4.0f), this.P + cn.M(4.0f));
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
        pib pibVar = this.G;
        pibVar.g(rectF2);
        pibVar.d();
        pibVar.a(canvas, d7c.q1(0.7f, -1));
        this.C.c(rectF2.left + cn.M(15.0f), rectF2.centerY(), 1.0f, -1, canvas);
        canvas.restore();
        View view = this.b;
        if (view instanceof do1) {
            ((do1) view).V();
        } else {
            view.invalidate();
        }
    }

    @Override
    public final float f(int i) {
        int M;
        if (this.p) {
            M = cn.M(4.0f);
        } else {
            M = cn.M(16.0f) + i;
        }
        return M;
    }

    @Override
    public final boolean g(float r18, float r19, android.view.MotionEvent r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pdb.g(float, float, android.view.MotionEvent):boolean");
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
        return cn.M(f);
    }

    @Override
    public final void k(Canvas canvas, RectF rectF, Paint paint, Paint paint2) {
        canvas.drawRoundRect(rectF, cn.M(16.0f), cn.M(16.0f), paint);
    }

    public final void l(qh7 qh7Var, TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        long E0;
        t3c t3cVar;
        float f;
        t3c t3cVar2;
        int i;
        float f2;
        int M;
        TLObject f22;
        int i2;
        float f3 = this.O;
        boolean a4 = qh7Var.a4();
        boolean z = !tL_messageActionStarGiftUnique.upgrade;
        int i3 = this.a;
        if (z == a4) {
            E0 = yuc.h(i3).e();
        } else {
            E0 = qh7.E0(qh7Var.k);
        }
        TLRPC.Peer peer = tL_messageActionStarGiftUnique.from_id;
        if (peer != null) {
            E0 = im3.n(peer);
        }
        String s = im3.s(E0);
        float M2 = cn.M(10.0f) + 0.0f + cn.M(110.0f) + cn.M(9.33f);
        int i4 = 0;
        if (this.p) {
            t3cVar = new t3c(tL_starGiftUnique.title, 14.0f, cn.o());
            this.r = t3cVar;
        } else if (tL_messageActionStarGiftUnique.peer == null && !lvc.C(qh7.E0(qh7Var.k))) {
            if (qh7.E0(qh7Var.k) == yuc.h(i3).e()) {
                if (tL_starGiftUnique.crafted) {
                    t3cVar = new t3c(uo6.M0(2131750341, null), 14.0f, cn.o());
                    this.r = t3cVar;
                } else if (tL_messageActionStarGiftUnique.resale_amount != null) {
                    t3cVar = new t3c(uo6.M0(2131750328, null), 14.0f, cn.o());
                    this.r = t3cVar;
                } else {
                    t3cVar = new t3c(uo6.M0(2131750306, null), 14.0f, cn.o());
                    this.r = t3cVar;
                }
            } else {
                t3c t3cVar3 = new t3c(uo6.a0(null, null, 2131749758, s), 14.0f, cn.o());
                this.r = t3cVar3;
                t3cVar = t3cVar3;
            }
        } else {
            t3cVar = new t3c(uo6.M0(2131749757, null), 14.0f, cn.o());
            this.r = t3cVar;
        }
        this.q = (t3cVar.h() / 2.0f) + M2;
        float h = this.r.h() + M2 + cn.M(3.0f);
        if (this.p) {
            f = 2.0f;
            t3cVar2 = new t3c(uo6.H(',', "Gift2CollectionNumber", tL_starGiftUnique.num), 12.0f, cn.o());
            this.t = t3cVar2;
            i = i3;
        } else {
            f = 2.0f;
            StringBuilder sb = new StringBuilder();
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            i = i3;
            t3cVar2 = new t3c(jz6.l(tL_starGiftUnique.num, ',', sb), 12.0f, null);
            this.t = t3cVar2;
        }
        this.s = (t3cVar2.h() / f) + h;
        float h2 = this.t.h() + h;
        if (this.p) {
            f2 = 14.0f;
        } else {
            f2 = 11.0f;
        }
        float M3 = h2 + cn.M(f2);
        ArrayList arrayList = this.w;
        arrayList.clear();
        this.u = 0.0f;
        this.v = 0.0f;
        TLRPC.TL_textWithEntities tL_textWithEntities = tL_messageActionStarGiftUnique.message;
        k75 k75Var = this.y;
        if (tL_textWithEntities != null) {
            TextPaint textPaint = k75Var.c;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities.text);
            qh7.b(spannableStringBuilder, tL_textWithEntities.entities, false, false, false, false, 0);
            Spannable O5 = qh7.O5(s24.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0), tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
            if (tL_messageActionStarGiftUnique.name_hidden) {
                f22 = null;
            } else if (tL_messageActionStarGiftUnique.from_id != null) {
                f22 = cq7.w1(i).f2(im3.n(tL_messageActionStarGiftUnique.from_id));
            } else {
                f22 = cq7.w1(i).f2(qh7Var.d1());
            }
            this.z = true;
            k75Var.c(f22);
            k75Var.m = O5;
            k75Var.s = -1;
            k75Var.b(((int) f3) - cn.M(24.0f));
            if (!this.N) {
                StaticLayout staticLayout = k75Var.n;
                if (staticLayout != null) {
                    i2 = staticLayout.getLineCount();
                } else {
                    i2 = 0;
                }
                if (i2 > 3) {
                    this.N = true;
                    StaticLayout staticLayout2 = k75Var.n;
                    if (staticLayout2 != null) {
                        i4 = staticLayout2.getLineCount();
                    }
                    this.O = (int) ((Math.min(0.4f, (i4 - 3) * 0.1f) + 1.0f) * this.O);
                    l(qh7Var, tL_messageActionStarGiftUnique, tL_starGiftUnique);
                    return;
                }
            }
            float M4 = M3 + cn.M(4.0f);
            this.x = M4;
            M3 = M4 + k75Var.u + cn.M(3.0f);
        } else {
            this.z = false;
            k75Var.c(null);
            k75Var.m = null;
            k75Var.s = -1;
            if (this.m != null) {
                if (!arrayList.isEmpty()) {
                    M3 += cn.M(6.0f);
                }
                odb odbVar = new odb(M3, uo6.M0(2131750267, null), this.m.name);
                arrayList.add(odbVar);
                float f4 = f3 * 0.5f;
                t3c t3cVar4 = odbVar.b;
                t3cVar4.p = f4;
                this.u = Math.max(this.u, t3cVar4.c);
                t3c t3cVar5 = odbVar.c;
                t3cVar5.p = f4;
                this.v = Math.max(this.v, t3cVar5.c);
                M3 += odbVar.a();
            }
            if (this.k != null) {
                if (!arrayList.isEmpty()) {
                    M3 += cn.M(6.0f);
                }
                odb odbVar2 = new odb(M3, uo6.M0(2131750268, null), this.k.name);
                arrayList.add(odbVar2);
                float f5 = f3 * 0.5f;
                t3c t3cVar6 = odbVar2.b;
                t3cVar6.p = f5;
                this.u = Math.max(this.u, t3cVar6.c);
                t3c t3cVar7 = odbVar2.c;
                t3cVar7.p = f5;
                this.v = Math.max(this.v, t3cVar7.c);
                M3 = odbVar2.a() + M3;
            }
            if (this.l != null) {
                if (!arrayList.isEmpty()) {
                    M3 += cn.M(6.0f);
                }
                odb odbVar3 = new odb(M3, uo6.M0(2131750260, null), this.l.name);
                arrayList.add(odbVar3);
                float f6 = f3 * 0.5f;
                t3c t3cVar8 = odbVar3.b;
                t3cVar8.p = f6;
                this.u = Math.max(this.u, t3cVar8.c);
                t3c t3cVar9 = odbVar3.c;
                t3cVar9.p = f6;
                this.v = Math.max(this.v, t3cVar9.c);
                M3 += odbVar3.a();
            }
        }
        float M5 = M3 + cn.M(11.66f);
        if (!this.p) {
            this.A = M5;
            this.C = new t3c(uo6.M0(2131749754, null), 14.0f, cn.o());
            float M6 = cn.M(30.0f);
            this.B = M6;
            M5 += M6;
            M = cn.M(11.0f);
        } else {
            M = cn.M(10.0f);
        }
        this.P = (int) (M5 + M);
    }

    public final void m(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, String str) {
        Spanned spanned;
        int i;
        float f = this.O;
        float M = cn.M(10.0f) + 0.0f + cn.M(110.0f) + cn.M(9.33f);
        int i2 = 0;
        TLObject tLObject = null;
        t3c t3cVar = new t3c(uo6.a0(null, null, 2131749758, im3.s(j)), 14.0f, cn.o());
        this.r = t3cVar;
        this.q = (t3cVar.h() / 2.0f) + M;
        float h = this.r.h() + M + cn.M(3.0f);
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        t3c t3cVar2 = new t3c(jz6.l(tL_starGiftUnique.num, ',', sb), 12.0f, null);
        this.t = t3cVar2;
        this.s = (t3cVar2.h() / 2.0f) + h;
        float h2 = this.t.h() + h + cn.M(11.0f);
        this.w.clear();
        this.u = 0.0f;
        this.v = 0.0f;
        k75 k75Var = this.y;
        TextPaint textPaint = k75Var.c;
        if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities.text);
            qh7.b(spannableStringBuilder, tL_textWithEntities.entities, false, false, false, false, 0);
            spanned = qh7.O5(s24.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0), tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
        } else {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(uo6.M0(2131749596, null));
            spannableStringBuilder2.setSpan(new ForegroundColorSpan(-1593835521), 0, spannableStringBuilder2.length(), 33);
            spanned = spannableStringBuilder2;
        }
        if (j != 0) {
            tLObject = cq7.w1(this.a).f2(j);
        }
        this.z = true;
        k75Var.c(tLObject);
        k75Var.m = spanned;
        k75Var.s = -1;
        k75Var.b(((int) f) - cn.M(24.0f));
        if (!this.N) {
            StaticLayout staticLayout = k75Var.n;
            if (staticLayout != null) {
                i = staticLayout.getLineCount();
            } else {
                i = 0;
            }
            if (i > 3) {
                this.N = true;
                StaticLayout staticLayout2 = k75Var.n;
                if (staticLayout2 != null) {
                    i2 = staticLayout2.getLineCount();
                }
                this.O = (int) ((Math.min(0.4f, (i2 - 3) * 0.1f) + 1.0f) * this.O);
                m(tL_starGiftUnique, j, tL_textWithEntities, str);
                return;
            }
        }
        float M2 = h2 + cn.M(4.0f);
        this.x = M2;
        float M3 = M2 + k75Var.u + cn.M(3.0f) + cn.M(11.66f);
        this.A = M3;
        this.C = new t3c(str, 14.0f, cn.o());
        float M4 = cn.M(30.0f);
        this.B = M4;
        this.P = (int) (M3 + M4 + cn.M(11.0f));
    }
}
