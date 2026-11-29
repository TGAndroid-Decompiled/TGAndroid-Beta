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
public final class uxa {
    public float A;
    public float B;
    public qnb C;
    public final RectF D;
    private final Path E;
    public final Paint F;
    public final s2b G;
    public final v51 H;
    public final v51 I;
    public final v51 J;
    public final RectF K;
    public boolean L;
    public int M;
    public boolean N;
    public int O;
    public int P;
    public TLRPC.TL_messageActionStarGiftUnique Q;
    public s67 R;
    public boolean S;
    public final w94 T;
    public sx4 U;
    public sx4 V;
    public final int a;
    public final View b;
    public final wqb c;
    public final ImageReceiver d;
    public final um e;
    public int g;
    public RadialGradient h;
    public final oz4 j;
    public TL_stars.starGiftAttributeBackdrop k;
    public TL_stars.starGiftAttributePattern l;
    public TL_stars.starGiftAttributeModel m;
    public boolean p;
    public float q;
    public qnb r;
    public float s;
    public qnb t;
    public float u;
    public float v;
    public float x;
    public final by4 y;
    public boolean z;
    public final Paint f = new Paint(1);
    public final Matrix i = new Matrix();
    public final RectF n = new RectF();
    private final Path o = new Path();
    public final ArrayList w = new ArrayList();

    public uxa(int i, wqb wqbVar, View view) {
        by4 by4Var = new by4();
        this.y = by4Var;
        this.D = new RectF();
        this.E = new Path();
        this.F = new Paint();
        this.G = new s2b(1, 25);
        this.K = new RectF();
        this.T = new w94(0, new eha(this, (byte) 8), r53.h, 320L);
        this.a = i;
        this.b = view;
        this.c = wqbVar;
        this.j = new oz4(view, 1.0f);
        this.H = new v51(view);
        this.I = new v51(view);
        this.J = new v51(view);
        this.d = new ImageReceiver(view);
        this.e = new um(hm.L(28.0f), view);
        by4Var.r = view;
        by4Var.d.p0(view);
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
        oz4 oz4Var = this.j;
        if (z && oz4Var != null) {
            int i = this.M;
            int i2 = asb.b;
            if (i != i2) {
                this.M = i2;
                try {
                    oz4Var.f(brb.v0(brb.q7, this.c));
                } catch (Exception e) {
                    fd4.g(e, true);
                }
            }
        }
        w94 w94Var = this.T;
        float f = w94Var.f;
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
        this.o.addRoundRect(rectF, hm.L(14.0f), hm.L(14.0f), Path.Direction.CW);
        canvas.save();
        float a = this.I.a(0.0125f);
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        canvas.save();
        canvas.clipPath(this.o);
        canvas.drawPaint(paint);
        canvas.save();
        canvas.translate(f2, hm.L(65.0f));
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = this.k;
        um umVar = this.e;
        if (stargiftattributebackdrop2 != null) {
            umVar.k(Integer.valueOf(stargiftattributebackdrop2.pattern_color | (-16777216)));
        }
        sta.a(canvas, 1, umVar, rectF.width(), rectF.height(), 1.0f, 1.1f);
        canvas.restore();
        ImageReceiver imageReceiver = this.d;
        imageReceiver.i0(f2 - (hm.L(110.0f) / 2.0f), hm.L(10.0f), hm.L(110.0f), hm.L(110.0f));
        imageReceiver.h(canvas, null);
        int p1 = brb.p1(0.6f, -1);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop3 = this.k;
        if (stargiftattributebackdrop3 != null) {
            p1 = stargiftattributebackdrop3.text_color | (-16777216);
        }
        int i3 = p1;
        this.r.p = w94Var.f - hm.L(12.0f);
        qnb qnbVar = this.r;
        qnbVar.c(f2 - (qnbVar.c / 2.0f), this.q, 1.0f, -1, canvas);
        this.t.p = w94Var.f - hm.L(12.0f);
        qnb qnbVar2 = this.t;
        Canvas canvas2 = canvas;
        int i4 = i3;
        qnbVar2.c(f2 - (qnbVar2.c / 2.0f), this.s, 1.0f, i4, canvas2);
        if (this.z) {
            by4 by4Var = this.y;
            int i5 = by4Var.t;
            int i6 = by4Var.u;
            int i7 = (int) (f2 - (i5 / 2.0f));
            int i8 = (int) this.x;
            int i9 = i5 + i7;
            by4Var.setBounds(i7, i8, i9, i8 + i6);
            float f3 = this.x;
            RectF rectF2 = this.K;
            rectF2.set(i7, f3, i9, i6 + f3);
            float a2 = this.J.a(0.04f);
            canvas2.save();
            canvas2.scale(a2, a2, rectF2.centerX(), rectF2.centerY());
            by4Var.draw(canvas2);
            canvas2.restore();
        } else {
            float f4 = 9.0f;
            float L = this.u + hm.L(9.0f) + this.v;
            ArrayList arrayList = this.w;
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                int i11 = i10 + 1;
                txa txaVar = (txa) arrayList.get(i10);
                qnb qnbVar3 = txaVar.b;
                float f5 = f2 - (L / 2.0f);
                float f6 = f4;
                qnbVar3.c((f5 + this.u) - qnbVar3.c, txaVar.a, 1.0f, i4, canvas2);
                canvas2 = canvas;
                txaVar.c.c(f5 + this.u + hm.L(f6), txaVar.a, 1.0f, -1, canvas2);
                i4 = i4;
                i10 = i11;
                f4 = f6;
            }
        }
        int i12 = i4;
        if (!this.p) {
            float f7 = this.A;
            float e2 = te4.e(this.C.c, hm.L(30.0f), 2.0f, f2);
            float f8 = this.A + this.B;
            RectF rectF3 = this.D;
            rectF3.set(f2 - ((this.C.c + hm.L(30.0f)) / 2.0f), f7, e2, f8);
            this.E.rewind();
            Path path = this.E;
            float f9 = this.B / 2.0f;
            path.addRoundRect(rectF3, f9, f9, Path.Direction.CW);
            int p12 = brb.p1(0.13f, -16777216);
            Paint paint2 = this.F;
            paint2.setColor(p12);
            float a3 = this.H.a(0.075f);
            canvas2.scale(a3, a3, rectF3.centerX(), rectF3.centerY());
            canvas2.drawPath(this.E, paint2);
            canvas2.restore();
            oz4Var.setBounds(((int) rectF.right) - hm.L(46.67f), ((int) rectF.top) - hm.L(1.33f), hm.L(1.33f) + ((int) rectF.right), hm.L(46.67f) + ((int) rectF.top));
            oz4Var.y = i12;
            oz4Var.draw(canvas2);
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
        s2b s2bVar = this.G;
        s2bVar.g(rectF2);
        s2bVar.d();
        s2bVar.a(canvas, brb.p1(0.7f, -1));
        this.C.c(rectF2.left + hm.L(15.0f), rectF2.centerY(), 1.0f, -1, canvas);
        canvas.restore();
        View view = this.b;
        if (view instanceof dm1) {
            ((dm1) view).V();
        } else {
            view.invalidate();
        }
    }

    public final float d() {
        return this.T.f;
    }

    public final boolean e(float r18, float r19, android.view.MotionEvent r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uxa.e(float, float, android.view.MotionEvent):boolean");
    }

    public final void f(defpackage.s67 r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uxa.f(s67, boolean):void");
    }

    public final void g(s67 s67Var, TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        long B0;
        qnb qnbVar;
        float f;
        qnb qnbVar2;
        int i;
        float f2;
        int L;
        TLObject c2;
        int i2;
        float f3 = this.O;
        boolean O3 = s67Var.O3();
        boolean z = !tL_messageActionStarGiftUnique.upgrade;
        int i3 = this.a;
        if (z == O3) {
            B0 = aec.h(i3).e();
        } else {
            B0 = s67.B0(s67Var.k);
        }
        TLRPC.Peer peer = tL_messageActionStarGiftUnique.from_id;
        if (peer != null) {
            B0 = fh3.n(peer);
        }
        String s = fh3.s(B0);
        float L2 = hm.L(10.0f) + 0.0f + hm.L(110.0f) + hm.L(9.33f);
        int i4 = 0;
        if (this.p) {
            qnbVar = new qnb(tL_starGiftUnique.title, 14.0f, hm.o());
            this.r = qnbVar;
        } else if (tL_messageActionStarGiftUnique.peer == null && !nec.C(s67.B0(s67Var.k))) {
            if (s67.B0(s67Var.k) == aec.h(i3).e()) {
                if (tL_starGiftUnique.crafted) {
                    qnbVar = new qnb(nd6.M0(2131750390, null), 14.0f, hm.o());
                    this.r = qnbVar;
                } else if (tL_messageActionStarGiftUnique.resale_amount != null) {
                    qnbVar = new qnb(nd6.M0(2131750377, null), 14.0f, hm.o());
                    this.r = qnbVar;
                } else {
                    qnbVar = new qnb(nd6.M0(2131750355, null), 14.0f, hm.o());
                    this.r = qnbVar;
                }
            } else {
                qnb qnbVar3 = new qnb(nd6.a0(null, null, 2131749806, s), 14.0f, hm.o());
                this.r = qnbVar3;
                qnbVar = qnbVar3;
            }
        } else {
            qnbVar = new qnb(nd6.M0(2131749805, null), 14.0f, hm.o());
            this.r = qnbVar;
        }
        this.q = (qnbVar.h() / 2.0f) + L2;
        float h = this.r.h() + L2 + hm.L(3.0f);
        if (this.p) {
            f = 2.0f;
            qnbVar2 = new qnb(nd6.H(',', "Gift2CollectionNumber", tL_starGiftUnique.num), 12.0f, hm.o());
            this.t = qnbVar2;
            i = i3;
        } else {
            f = 2.0f;
            StringBuilder sb = new StringBuilder();
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            i = i3;
            qnbVar2 = new qnb(ow6.m(tL_starGiftUnique.num, ',', sb), 12.0f, null);
            this.t = qnbVar2;
        }
        this.s = (qnbVar2.h() / f) + h;
        float h2 = this.t.h() + h;
        if (this.p) {
            f2 = 14.0f;
        } else {
            f2 = 11.0f;
        }
        float L3 = h2 + hm.L(f2);
        ArrayList arrayList = this.w;
        arrayList.clear();
        this.u = 0.0f;
        this.v = 0.0f;
        TLRPC.TL_textWithEntities tL_textWithEntities = tL_messageActionStarGiftUnique.message;
        by4 by4Var = this.y;
        if (tL_textWithEntities != null) {
            TextPaint textPaint = by4Var.c;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities.text);
            s67.b(spannableStringBuilder, tL_textWithEntities.entities, false, false, false, false, 0);
            Spannable A5 = s67.A5(uw3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0), tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
            if (tL_messageActionStarGiftUnique.name_hidden) {
                c2 = null;
            } else if (tL_messageActionStarGiftUnique.from_id != null) {
                c2 = ye7.t1(i).c2(fh3.n(tL_messageActionStarGiftUnique.from_id));
            } else {
                c2 = ye7.t1(i).c2(s67Var.Z0());
            }
            this.z = true;
            by4Var.c(c2);
            by4Var.m = A5;
            by4Var.s = -1;
            by4Var.b(((int) f3) - hm.L(24.0f));
            if (!this.N) {
                StaticLayout staticLayout = by4Var.n;
                if (staticLayout != null) {
                    i2 = staticLayout.getLineCount();
                } else {
                    i2 = 0;
                }
                if (i2 > 3) {
                    this.N = true;
                    StaticLayout staticLayout2 = by4Var.n;
                    if (staticLayout2 != null) {
                        i4 = staticLayout2.getLineCount();
                    }
                    this.O = (int) ((Math.min(0.4f, (i4 - 3) * 0.1f) + 1.0f) * this.O);
                    g(s67Var, tL_messageActionStarGiftUnique, tL_starGiftUnique);
                    return;
                }
            }
            float L4 = L3 + hm.L(4.0f);
            this.x = L4;
            L3 = L4 + by4Var.u + hm.L(3.0f);
        } else {
            this.z = false;
            by4Var.c(null);
            by4Var.m = null;
            by4Var.s = -1;
            if (this.m != null) {
                if (!arrayList.isEmpty()) {
                    L3 += hm.L(6.0f);
                }
                txa txaVar = new txa(L3, nd6.M0(2131750316, null), this.m.name);
                arrayList.add(txaVar);
                float f4 = f3 * 0.5f;
                qnb qnbVar4 = txaVar.b;
                qnbVar4.p = f4;
                this.u = Math.max(this.u, qnbVar4.c);
                qnb qnbVar5 = txaVar.c;
                qnbVar5.p = f4;
                this.v = Math.max(this.v, qnbVar5.c);
                L3 += txaVar.a();
            }
            if (this.k != null) {
                if (!arrayList.isEmpty()) {
                    L3 += hm.L(6.0f);
                }
                txa txaVar2 = new txa(L3, nd6.M0(2131750317, null), this.k.name);
                arrayList.add(txaVar2);
                float f5 = f3 * 0.5f;
                qnb qnbVar6 = txaVar2.b;
                qnbVar6.p = f5;
                this.u = Math.max(this.u, qnbVar6.c);
                qnb qnbVar7 = txaVar2.c;
                qnbVar7.p = f5;
                this.v = Math.max(this.v, qnbVar7.c);
                L3 = txaVar2.a() + L3;
            }
            if (this.l != null) {
                if (!arrayList.isEmpty()) {
                    L3 += hm.L(6.0f);
                }
                txa txaVar3 = new txa(L3, nd6.M0(2131750309, null), this.l.name);
                arrayList.add(txaVar3);
                float f6 = f3 * 0.5f;
                qnb qnbVar8 = txaVar3.b;
                qnbVar8.p = f6;
                this.u = Math.max(this.u, qnbVar8.c);
                qnb qnbVar9 = txaVar3.c;
                qnbVar9.p = f6;
                this.v = Math.max(this.v, qnbVar9.c);
                L3 += txaVar3.a();
            }
        }
        float L5 = L3 + hm.L(11.66f);
        if (!this.p) {
            this.A = L5;
            this.C = new qnb(nd6.M0(2131749802, null), 14.0f, hm.o());
            float L6 = hm.L(30.0f);
            this.B = L6;
            L5 += L6;
            L = hm.L(11.0f);
        } else {
            L = hm.L(10.0f);
        }
        this.P = (int) (L5 + L);
    }

    public final void h(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, String str) {
        Spanned spanned;
        int i;
        float f = this.O;
        float L = hm.L(10.0f) + 0.0f + hm.L(110.0f) + hm.L(9.33f);
        int i2 = 0;
        TLObject tLObject = null;
        qnb qnbVar = new qnb(nd6.a0(null, null, 2131749806, fh3.s(j)), 14.0f, hm.o());
        this.r = qnbVar;
        this.q = (qnbVar.h() / 2.0f) + L;
        float h = this.r.h() + L + hm.L(3.0f);
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        qnb qnbVar2 = new qnb(ow6.m(tL_starGiftUnique.num, ',', sb), 12.0f, null);
        this.t = qnbVar2;
        this.s = (qnbVar2.h() / 2.0f) + h;
        float h2 = this.t.h() + h + hm.L(11.0f);
        this.w.clear();
        this.u = 0.0f;
        this.v = 0.0f;
        by4 by4Var = this.y;
        TextPaint textPaint = by4Var.c;
        if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities.text);
            s67.b(spannableStringBuilder, tL_textWithEntities.entities, false, false, false, false, 0);
            spanned = s67.A5(uw3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0), tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
        } else {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(nd6.M0(2131749661, null));
            spannableStringBuilder2.setSpan(new ForegroundColorSpan(-1593835521), 0, spannableStringBuilder2.length(), 33);
            spanned = spannableStringBuilder2;
        }
        if (j != 0) {
            tLObject = ye7.t1(this.a).c2(j);
        }
        this.z = true;
        by4Var.c(tLObject);
        by4Var.m = spanned;
        by4Var.s = -1;
        by4Var.b(((int) f) - hm.L(24.0f));
        if (!this.N) {
            StaticLayout staticLayout = by4Var.n;
            if (staticLayout != null) {
                i = staticLayout.getLineCount();
            } else {
                i = 0;
            }
            if (i > 3) {
                this.N = true;
                StaticLayout staticLayout2 = by4Var.n;
                if (staticLayout2 != null) {
                    i2 = staticLayout2.getLineCount();
                }
                this.O = (int) ((Math.min(0.4f, (i2 - 3) * 0.1f) + 1.0f) * this.O);
                h(tL_starGiftUnique, j, tL_textWithEntities, str);
                return;
            }
        }
        float L2 = h2 + hm.L(4.0f);
        this.x = L2;
        float L3 = L2 + by4Var.u + hm.L(3.0f) + hm.L(11.66f);
        this.A = L3;
        this.C = new qnb(str, 14.0f, hm.o());
        float L4 = hm.L(30.0f);
        this.B = L4;
        this.P = (int) (L3 + L4 + hm.L(11.0f));
    }
}
