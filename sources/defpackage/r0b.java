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
public final class r0b {
    public float A;
    public float B;
    public mqb C;
    public final RectF D;
    private final Path E;
    public final Paint F;
    public final p5b G;
    public final t51 H;
    public final t51 I;
    public final t51 J;
    public final RectF K;
    public boolean L;
    public int M;
    public boolean N;
    public int O;
    public int P;
    public TLRPC.TL_messageActionStarGiftUnique Q;
    public s87 R;
    public boolean S;
    public final ta4 T;
    public iz4 U;
    public iz4 V;
    public final int a;
    public final View b;
    public final rtb c;
    public final ImageReceiver d;
    public final bm e;
    public int g;
    public RadialGradient h;
    public final d15 j;
    public TL_stars.starGiftAttributeBackdrop k;
    public TL_stars.starGiftAttributePattern l;
    public TL_stars.starGiftAttributeModel m;
    public boolean p;
    public float q;
    public mqb r;
    public float s;
    public mqb t;
    public float u;
    public float v;
    public float x;
    public final qz4 y;
    public boolean z;
    public final Paint f = new Paint(1);
    public final Matrix i = new Matrix();
    public final RectF n = new RectF();
    private final Path o = new Path();
    public final ArrayList w = new ArrayList();

    public r0b(int i, rtb rtbVar, View view) {
        qz4 qz4Var = new qz4();
        this.y = qz4Var;
        this.D = new RectF();
        this.E = new Path();
        this.F = new Paint();
        this.G = new p5b(1, 25);
        this.K = new RectF();
        this.T = new ta4(0, new woa(this, (byte) 5), j63.h, 320L);
        this.a = i;
        this.b = view;
        this.c = rtbVar;
        this.j = new d15(view, 1.0f);
        this.H = new t51(view);
        this.I = new t51(view);
        this.J = new t51(view);
        this.d = new ImageReceiver(view);
        this.e = new bm(ol.M(28.0f), view);
        qz4Var.r = view;
        qz4Var.d.p0(view);
    }

    public final void a() {
        this.S = true;
        if (this.Q != null) {
            this.d.I();
            this.e.a();
            this.y.d.I();
        }
    }

    public final void b(Canvas canvas) {
        boolean z = this.L;
        d15 d15Var = this.j;
        if (z && d15Var != null) {
            int i = this.M;
            int i2 = uub.b;
            if (i != i2) {
                this.M = i2;
                try {
                    d15Var.f(wtb.v0(wtb.q7, this.c));
                } catch (Exception e) {
                    ue4.g(e, true);
                }
            }
        }
        ta4 ta4Var = this.T;
        float f = ta4Var.f;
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
        this.o.addRoundRect(rectF, ol.M(14.0f), ol.M(14.0f), Path.Direction.CW);
        canvas.save();
        float a = this.I.a(0.0125f);
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        canvas.save();
        canvas.clipPath(this.o);
        canvas.drawPaint(paint);
        canvas.save();
        canvas.translate(f2, ol.M(65.0f));
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = this.k;
        bm bmVar = this.e;
        if (stargiftattributebackdrop2 != null) {
            bmVar.k(Integer.valueOf(stargiftattributebackdrop2.pattern_color | (-16777216)));
        }
        owa.a(canvas, 1, bmVar, rectF.width(), rectF.height(), 1.0f, 1.1f);
        canvas.restore();
        ImageReceiver imageReceiver = this.d;
        imageReceiver.i0(f2 - (ol.M(110.0f) / 2.0f), ol.M(10.0f), ol.M(110.0f), ol.M(110.0f));
        imageReceiver.h(canvas, null);
        int p1 = wtb.p1(0.6f, -1);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop3 = this.k;
        if (stargiftattributebackdrop3 != null) {
            p1 = stargiftattributebackdrop3.text_color | (-16777216);
        }
        int i3 = p1;
        this.r.p = ta4Var.f - ol.M(12.0f);
        mqb mqbVar = this.r;
        mqbVar.c(f2 - (mqbVar.c / 2.0f), this.q, 1.0f, -1, canvas);
        this.t.p = ta4Var.f - ol.M(12.0f);
        mqb mqbVar2 = this.t;
        Canvas canvas2 = canvas;
        int i4 = i3;
        mqbVar2.c(f2 - (mqbVar2.c / 2.0f), this.s, 1.0f, i4, canvas2);
        if (this.z) {
            qz4 qz4Var = this.y;
            int i5 = qz4Var.t;
            int i6 = qz4Var.u;
            int i7 = (int) (f2 - (i5 / 2.0f));
            int i8 = (int) this.x;
            int i9 = i5 + i7;
            qz4Var.setBounds(i7, i8, i9, i8 + i6);
            float f3 = this.x;
            RectF rectF2 = this.K;
            rectF2.set(i7, f3, i9, i6 + f3);
            float a2 = this.J.a(0.04f);
            canvas2.save();
            canvas2.scale(a2, a2, rectF2.centerX(), rectF2.centerY());
            qz4Var.draw(canvas2);
            canvas2.restore();
        } else {
            float f4 = 9.0f;
            float M = this.u + ol.M(9.0f) + this.v;
            ArrayList arrayList = this.w;
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                int i11 = i10 + 1;
                q0b q0bVar = (q0b) arrayList.get(i10);
                mqb mqbVar3 = q0bVar.b;
                float f5 = f2 - (M / 2.0f);
                float f6 = f4;
                mqbVar3.c((f5 + this.u) - mqbVar3.c, q0bVar.a, 1.0f, i4, canvas2);
                canvas2 = canvas;
                q0bVar.c.c(f5 + this.u + ol.M(f6), q0bVar.a, 1.0f, -1, canvas2);
                i4 = i4;
                i10 = i11;
                f4 = f6;
            }
        }
        int i12 = i4;
        if (!this.p) {
            float B = wt2.B(this.C.c, ol.M(30.0f), 2.0f, f2);
            float f7 = this.A;
            float e2 = ig4.e(this.C.c, ol.M(30.0f), 2.0f, f2);
            float f8 = this.A + this.B;
            RectF rectF3 = this.D;
            rectF3.set(B, f7, e2, f8);
            this.E.rewind();
            Path path = this.E;
            float f9 = this.B / 2.0f;
            path.addRoundRect(rectF3, f9, f9, Path.Direction.CW);
            int p12 = wtb.p1(0.13f, -16777216);
            Paint paint2 = this.F;
            paint2.setColor(p12);
            float a3 = this.H.a(0.075f);
            canvas2.scale(a3, a3, rectF3.centerX(), rectF3.centerY());
            canvas2.drawPath(this.E, paint2);
            canvas2.restore();
            d15Var.setBounds(((int) rectF.right) - ol.M(46.67f), ((int) rectF.top) - ol.M(1.33f), ol.M(1.33f) + ((int) rectF.right), ol.M(46.67f) + ((int) rectF.top));
            d15Var.y = i12;
            d15Var.draw(canvas2);
        }
        canvas2.restore();
    }

    public final void c(Canvas canvas) {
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
        p5b p5bVar = this.G;
        p5bVar.g(rectF2);
        p5bVar.d();
        p5bVar.a(canvas, wtb.p1(0.7f, -1));
        this.C.c(rectF2.left + ol.M(15.0f), rectF2.centerY(), 1.0f, -1, canvas);
        canvas.restore();
        View view = this.b;
        if (view instanceof em1) {
            ((em1) view).W();
        } else {
            view.invalidate();
        }
    }

    public final float d() {
        return this.T.f;
    }

    public final boolean e(float r18, float r19, android.view.MotionEvent r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r0b.e(float, float, android.view.MotionEvent):boolean");
    }

    public final void f(defpackage.s87 r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r0b.f(s87, boolean):void");
    }

    public final void g(s87 s87Var, TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        long B0;
        mqb mqbVar;
        float f;
        mqb mqbVar2;
        int i;
        float f2;
        int M;
        TLObject b2;
        int i2;
        float f3 = this.O;
        boolean O3 = s87Var.O3();
        boolean z = !tL_messageActionStarGiftUnique.upgrade;
        int i3 = this.a;
        if (z == O3) {
            B0 = xgc.h(i3).e();
        } else {
            B0 = s87.B0(s87Var.k);
        }
        TLRPC.Peer peer = tL_messageActionStarGiftUnique.from_id;
        if (peer != null) {
            B0 = uh3.n(peer);
        }
        String s = uh3.s(B0);
        float M2 = ol.M(10.0f) + 0.0f + ol.M(110.0f) + ol.M(9.33f);
        int i4 = 0;
        if (this.p) {
            mqbVar = new mqb(tL_starGiftUnique.title, 14.0f, ol.o());
            this.r = mqbVar;
        } else if (tL_messageActionStarGiftUnique.peer == null && !lhc.C(s87.B0(s87Var.k))) {
            if (s87.B0(s87Var.k) == xgc.h(i3).e()) {
                if (tL_starGiftUnique.crafted) {
                    mqbVar = new mqb(of6.M0(2131750414, null), 14.0f, ol.o());
                    this.r = mqbVar;
                } else if (tL_messageActionStarGiftUnique.resale_amount != null) {
                    mqbVar = new mqb(of6.M0(2131750401, null), 14.0f, ol.o());
                    this.r = mqbVar;
                } else {
                    mqbVar = new mqb(of6.M0(2131750379, null), 14.0f, ol.o());
                    this.r = mqbVar;
                }
            } else {
                mqb mqbVar3 = new mqb(of6.a0(null, null, 2131749830, s), 14.0f, ol.o());
                this.r = mqbVar3;
                mqbVar = mqbVar3;
            }
        } else {
            mqbVar = new mqb(of6.M0(2131749829, null), 14.0f, ol.o());
            this.r = mqbVar;
        }
        this.q = (mqbVar.h() / 2.0f) + M2;
        float h = this.r.h() + M2 + ol.M(3.0f);
        if (this.p) {
            f = 2.0f;
            mqbVar2 = new mqb(of6.H(',', "Gift2CollectionNumber", tL_starGiftUnique.num), 12.0f, ol.o());
            this.t = mqbVar2;
            i = i3;
        } else {
            f = 2.0f;
            StringBuilder sb = new StringBuilder();
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            i = i3;
            mqbVar2 = new mqb(my6.m(tL_starGiftUnique.num, ',', sb), 12.0f, null);
            this.t = mqbVar2;
        }
        this.s = (mqbVar2.h() / f) + h;
        float h2 = this.t.h() + h;
        if (this.p) {
            f2 = 14.0f;
        } else {
            f2 = 11.0f;
        }
        float M3 = h2 + ol.M(f2);
        ArrayList arrayList = this.w;
        arrayList.clear();
        this.u = 0.0f;
        this.v = 0.0f;
        TLRPC.TL_textWithEntities tL_textWithEntities = tL_messageActionStarGiftUnique.message;
        qz4 qz4Var = this.y;
        if (tL_textWithEntities != null) {
            TextPaint textPaint = qz4Var.c;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities.text);
            s87.b(spannableStringBuilder, tL_textWithEntities.entities, false, false, false, false, 0);
            Spannable B5 = s87.B5(sx3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0), tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
            if (tL_messageActionStarGiftUnique.name_hidden) {
                b2 = null;
            } else if (tL_messageActionStarGiftUnique.from_id != null) {
                b2 = yg7.s1(i).b2(uh3.n(tL_messageActionStarGiftUnique.from_id));
            } else {
                b2 = yg7.s1(i).b2(s87Var.Z0());
            }
            this.z = true;
            qz4Var.c(b2);
            qz4Var.m = B5;
            qz4Var.s = -1;
            qz4Var.b(((int) f3) - ol.M(24.0f));
            if (!this.N) {
                StaticLayout staticLayout = qz4Var.n;
                if (staticLayout != null) {
                    i2 = staticLayout.getLineCount();
                } else {
                    i2 = 0;
                }
                if (i2 > 3) {
                    this.N = true;
                    StaticLayout staticLayout2 = qz4Var.n;
                    if (staticLayout2 != null) {
                        i4 = staticLayout2.getLineCount();
                    }
                    this.O = (int) ((Math.min(0.4f, (i4 - 3) * 0.1f) + 1.0f) * this.O);
                    g(s87Var, tL_messageActionStarGiftUnique, tL_starGiftUnique);
                    return;
                }
            }
            float M4 = M3 + ol.M(4.0f);
            this.x = M4;
            M3 = M4 + qz4Var.u + ol.M(3.0f);
        } else {
            this.z = false;
            qz4Var.c(null);
            qz4Var.m = null;
            qz4Var.s = -1;
            if (this.m != null) {
                if (!arrayList.isEmpty()) {
                    M3 += ol.M(6.0f);
                }
                q0b q0bVar = new q0b(M3, of6.M0(2131750340, null), this.m.name);
                arrayList.add(q0bVar);
                float f4 = f3 * 0.5f;
                mqb mqbVar4 = q0bVar.b;
                mqbVar4.p = f4;
                this.u = Math.max(this.u, mqbVar4.c);
                mqb mqbVar5 = q0bVar.c;
                mqbVar5.p = f4;
                this.v = Math.max(this.v, mqbVar5.c);
                M3 += q0bVar.a();
            }
            if (this.k != null) {
                if (!arrayList.isEmpty()) {
                    M3 += ol.M(6.0f);
                }
                q0b q0bVar2 = new q0b(M3, of6.M0(2131750341, null), this.k.name);
                arrayList.add(q0bVar2);
                float f5 = f3 * 0.5f;
                mqb mqbVar6 = q0bVar2.b;
                mqbVar6.p = f5;
                this.u = Math.max(this.u, mqbVar6.c);
                mqb mqbVar7 = q0bVar2.c;
                mqbVar7.p = f5;
                this.v = Math.max(this.v, mqbVar7.c);
                M3 = q0bVar2.a() + M3;
            }
            if (this.l != null) {
                if (!arrayList.isEmpty()) {
                    M3 += ol.M(6.0f);
                }
                q0b q0bVar3 = new q0b(M3, of6.M0(2131750333, null), this.l.name);
                arrayList.add(q0bVar3);
                float f6 = f3 * 0.5f;
                mqb mqbVar8 = q0bVar3.b;
                mqbVar8.p = f6;
                this.u = Math.max(this.u, mqbVar8.c);
                mqb mqbVar9 = q0bVar3.c;
                mqbVar9.p = f6;
                this.v = Math.max(this.v, mqbVar9.c);
                M3 += q0bVar3.a();
            }
        }
        float M5 = M3 + ol.M(11.66f);
        if (!this.p) {
            this.A = M5;
            this.C = new mqb(of6.M0(2131749826, null), 14.0f, ol.o());
            float M6 = ol.M(30.0f);
            this.B = M6;
            M5 += M6;
            M = ol.M(11.0f);
        } else {
            M = ol.M(10.0f);
        }
        this.P = (int) (M5 + M);
    }

    public final void h(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, String str) {
        Spanned spanned;
        int i;
        float f = this.O;
        float M = ol.M(10.0f) + 0.0f + ol.M(110.0f) + ol.M(9.33f);
        int i2 = 0;
        TLObject tLObject = null;
        mqb mqbVar = new mqb(of6.a0(null, null, 2131749830, uh3.s(j)), 14.0f, ol.o());
        this.r = mqbVar;
        this.q = (mqbVar.h() / 2.0f) + M;
        float h = this.r.h() + M + ol.M(3.0f);
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        mqb mqbVar2 = new mqb(my6.m(tL_starGiftUnique.num, ',', sb), 12.0f, null);
        this.t = mqbVar2;
        this.s = (mqbVar2.h() / 2.0f) + h;
        float h2 = this.t.h() + h + ol.M(11.0f);
        this.w.clear();
        this.u = 0.0f;
        this.v = 0.0f;
        qz4 qz4Var = this.y;
        TextPaint textPaint = qz4Var.c;
        if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities.text);
            s87.b(spannableStringBuilder, tL_textWithEntities.entities, false, false, false, false, 0);
            spanned = s87.B5(sx3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0), tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
        } else {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(of6.M0(2131749685, null));
            spannableStringBuilder2.setSpan(new ForegroundColorSpan(-1593835521), 0, spannableStringBuilder2.length(), 33);
            spanned = spannableStringBuilder2;
        }
        if (j != 0) {
            tLObject = yg7.s1(this.a).b2(j);
        }
        this.z = true;
        qz4Var.c(tLObject);
        qz4Var.m = spanned;
        qz4Var.s = -1;
        qz4Var.b(((int) f) - ol.M(24.0f));
        if (!this.N) {
            StaticLayout staticLayout = qz4Var.n;
            if (staticLayout != null) {
                i = staticLayout.getLineCount();
            } else {
                i = 0;
            }
            if (i > 3) {
                this.N = true;
                StaticLayout staticLayout2 = qz4Var.n;
                if (staticLayout2 != null) {
                    i2 = staticLayout2.getLineCount();
                }
                this.O = (int) ((Math.min(0.4f, (i2 - 3) * 0.1f) + 1.0f) * this.O);
                h(tL_starGiftUnique, j, tL_textWithEntities, str);
                return;
            }
        }
        float M2 = h2 + ol.M(4.0f);
        this.x = M2;
        float M3 = M2 + qz4Var.u + ol.M(3.0f) + ol.M(11.66f);
        this.A = M3;
        this.C = new mqb(str, 14.0f, ol.o());
        float M4 = ol.M(30.0f);
        this.B = M4;
        this.P = (int) (M3 + M4 + ol.M(11.0f));
    }
}
