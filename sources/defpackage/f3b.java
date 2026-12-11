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
public final class f3b {
    public float A;
    public float B;
    public ysb C;
    public final RectF D;
    private final Path E;
    public final Paint F;
    public final e8b G;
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
    public ca7 R;
    public boolean S;
    public final ab4 T;
    public c15 U;
    public c15 V;
    public final int a;
    public final View b;
    public final ewb c;
    public final ImageReceiver d;
    public final nm e;
    public int g;
    public RadialGradient h;
    public final x25 j;
    public TL_stars.starGiftAttributeBackdrop k;
    public TL_stars.starGiftAttributePattern l;
    public TL_stars.starGiftAttributeModel m;
    public boolean p;
    public float q;
    public ysb r;
    public float s;
    public ysb t;
    public float u;
    public float v;
    public float x;
    public final k15 y;
    public boolean z;
    public final Paint f = new Paint(1);
    public final Matrix i = new Matrix();
    public final RectF n = new RectF();
    private final Path o = new Path();
    public final ArrayList w = new ArrayList();

    public f3b(int i, ewb ewbVar, View view) {
        k15 k15Var = new k15();
        this.y = k15Var;
        this.D = new RectF();
        this.E = new Path();
        this.F = new Paint();
        this.G = new e8b(1, 25);
        this.K = new RectF();
        this.T = new ab4(0, new una(this, (byte) 7), r63.h, 320L);
        this.a = i;
        this.b = view;
        this.c = ewbVar;
        this.j = new x25(view, 1.0f);
        this.H = new e61(view);
        this.I = new e61(view);
        this.J = new e61(view);
        this.d = new ImageReceiver(view);
        this.e = new nm(am.M(28.0f), view);
        k15Var.r = view;
        k15Var.d.p0(view);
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
        x25 x25Var = this.j;
        if (z && x25Var != null) {
            int i = this.M;
            int i2 = hxb.b;
            if (i != i2) {
                this.M = i2;
                try {
                    x25Var.f(jwb.w0(jwb.q7, this.c));
                } catch (Exception e) {
                    lf4.g(e, true);
                }
            }
        }
        ab4 ab4Var = this.T;
        float f = ab4Var.f;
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
        this.o.addRoundRect(rectF, am.M(14.0f), am.M(14.0f), Path.Direction.CW);
        canvas.save();
        float a = this.I.a(0.0125f);
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        canvas.save();
        canvas.clipPath(this.o);
        canvas.drawPaint(paint);
        canvas.save();
        canvas.translate(f2, am.M(65.0f));
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = this.k;
        nm nmVar = this.e;
        if (stargiftattributebackdrop2 != null) {
            nmVar.k(Integer.valueOf(stargiftattributebackdrop2.pattern_color | (-16777216)));
        }
        bza.a(canvas, 1, nmVar, rectF.width(), rectF.height(), 1.0f, 1.1f);
        canvas.restore();
        ImageReceiver imageReceiver = this.d;
        imageReceiver.i0(f2 - (am.M(110.0f) / 2.0f), am.M(10.0f), am.M(110.0f), am.M(110.0f));
        imageReceiver.h(canvas, null);
        int r1 = jwb.r1(0.6f, -1);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop3 = this.k;
        if (stargiftattributebackdrop3 != null) {
            r1 = stargiftattributebackdrop3.text_color | (-16777216);
        }
        int i3 = r1;
        this.r.p = ab4Var.f - am.M(12.0f);
        ysb ysbVar = this.r;
        ysbVar.c(f2 - (ysbVar.c / 2.0f), this.q, 1.0f, -1, canvas);
        this.t.p = ab4Var.f - am.M(12.0f);
        ysb ysbVar2 = this.t;
        Canvas canvas2 = canvas;
        int i4 = i3;
        ysbVar2.c(f2 - (ysbVar2.c / 2.0f), this.s, 1.0f, i4, canvas2);
        if (this.z) {
            k15 k15Var = this.y;
            int i5 = k15Var.t;
            int i6 = k15Var.u;
            int i7 = (int) (f2 - (i5 / 2.0f));
            int i8 = (int) this.x;
            int i9 = i5 + i7;
            k15Var.setBounds(i7, i8, i9, i8 + i6);
            float f3 = this.x;
            RectF rectF2 = this.K;
            rectF2.set(i7, f3, i9, i6 + f3);
            float a2 = this.J.a(0.04f);
            canvas2.save();
            canvas2.scale(a2, a2, rectF2.centerX(), rectF2.centerY());
            k15Var.draw(canvas2);
            canvas2.restore();
        } else {
            float f4 = 9.0f;
            float M = this.u + am.M(9.0f) + this.v;
            ArrayList arrayList = this.w;
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                int i11 = i10 + 1;
                e3b e3bVar = (e3b) arrayList.get(i10);
                ysb ysbVar3 = e3bVar.b;
                float f5 = f2 - (M / 2.0f);
                float f6 = f4;
                ysbVar3.c((f5 + this.u) - ysbVar3.c, e3bVar.a, 1.0f, i4, canvas2);
                canvas2 = canvas;
                e3bVar.c.c(f5 + this.u + am.M(f6), e3bVar.a, 1.0f, -1, canvas2);
                i4 = i4;
                i10 = i11;
                f4 = f6;
            }
        }
        int i12 = i4;
        if (!this.p) {
            float A = ku2.A(this.C.c, am.M(30.0f), 2.0f, f2);
            float f7 = this.A;
            float e2 = ah4.e(this.C.c, am.M(30.0f), 2.0f, f2);
            float f8 = this.A + this.B;
            RectF rectF3 = this.D;
            rectF3.set(A, f7, e2, f8);
            this.E.rewind();
            Path path = this.E;
            float f9 = this.B / 2.0f;
            path.addRoundRect(rectF3, f9, f9, Path.Direction.CW);
            int r12 = jwb.r1(0.13f, -16777216);
            Paint paint2 = this.F;
            paint2.setColor(r12);
            float a3 = this.H.a(0.075f);
            canvas2.scale(a3, a3, rectF3.centerX(), rectF3.centerY());
            canvas2.drawPath(this.E, paint2);
            canvas2.restore();
            x25Var.setBounds(((int) rectF.right) - am.M(46.67f), ((int) rectF.top) - am.M(1.33f), am.M(1.33f) + ((int) rectF.right), am.M(46.67f) + ((int) rectF.top));
            x25Var.y = i12;
            x25Var.draw(canvas2);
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
        e8b e8bVar = this.G;
        e8bVar.g(rectF2);
        e8bVar.d();
        e8bVar.a(canvas, jwb.r1(0.7f, -1));
        this.C.c(rectF2.left + am.M(15.0f), rectF2.centerY(), 1.0f, -1, canvas);
        canvas.restore();
        View view = this.b;
        if (view instanceof mm1) {
            ((mm1) view).T();
        } else {
            view.invalidate();
        }
    }

    public final float d() {
        return this.T.f;
    }

    public final boolean e(float r18, float r19, android.view.MotionEvent r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f3b.e(float, float, android.view.MotionEvent):boolean");
    }

    public final void f(defpackage.ca7 r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f3b.f(ca7, boolean):void");
    }

    public final void g(ca7 ca7Var, TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        long B0;
        ysb ysbVar;
        float f;
        ysb ysbVar2;
        int i;
        float f2;
        int M;
        TLObject b2;
        int i2;
        float f3 = this.O;
        boolean P3 = ca7Var.P3();
        boolean z = !tL_messageActionStarGiftUnique.upgrade;
        int i3 = this.a;
        if (z == P3) {
            B0 = djc.h(i3).e();
        } else {
            B0 = ca7.B0(ca7Var.k);
        }
        TLRPC.Peer peer = tL_messageActionStarGiftUnique.from_id;
        if (peer != null) {
            B0 = fi3.n(peer);
        }
        String s = fi3.s(B0);
        float M2 = am.M(10.0f) + 0.0f + am.M(110.0f) + am.M(9.33f);
        int i4 = 0;
        if (this.p) {
            ysbVar = new ysb(tL_starGiftUnique.title, 14.0f, am.o());
            this.r = ysbVar;
        } else if (tL_messageActionStarGiftUnique.peer == null && !rjc.C(ca7.B0(ca7Var.k))) {
            if (ca7.B0(ca7Var.k) == djc.h(i3).e()) {
                if (tL_starGiftUnique.crafted) {
                    ysbVar = new ysb(jh6.M0(2131750416, null), 14.0f, am.o());
                    this.r = ysbVar;
                } else if (tL_messageActionStarGiftUnique.resale_amount != null) {
                    ysbVar = new ysb(jh6.M0(2131750403, null), 14.0f, am.o());
                    this.r = ysbVar;
                } else {
                    ysbVar = new ysb(jh6.M0(2131750381, null), 14.0f, am.o());
                    this.r = ysbVar;
                }
            } else {
                ysb ysbVar3 = new ysb(jh6.a0(null, null, 2131749833, s), 14.0f, am.o());
                this.r = ysbVar3;
                ysbVar = ysbVar3;
            }
        } else {
            ysbVar = new ysb(jh6.M0(2131749832, null), 14.0f, am.o());
            this.r = ysbVar;
        }
        this.q = (ysbVar.h() / 2.0f) + M2;
        float h = this.r.h() + M2 + am.M(3.0f);
        if (this.p) {
            f = 2.0f;
            ysbVar2 = new ysb(jh6.H(',', "Gift2CollectionNumber", tL_starGiftUnique.num), 12.0f, am.o());
            this.t = ysbVar2;
            i = i3;
        } else {
            f = 2.0f;
            StringBuilder sb = new StringBuilder();
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            i = i3;
            ysbVar2 = new ysb(xz6.m(tL_starGiftUnique.num, ',', sb), 12.0f, null);
            this.t = ysbVar2;
        }
        this.s = (ysbVar2.h() / f) + h;
        float h2 = this.t.h() + h;
        if (this.p) {
            f2 = 14.0f;
        } else {
            f2 = 11.0f;
        }
        float M3 = h2 + am.M(f2);
        ArrayList arrayList = this.w;
        arrayList.clear();
        this.u = 0.0f;
        this.v = 0.0f;
        TLRPC.TL_textWithEntities tL_textWithEntities = tL_messageActionStarGiftUnique.message;
        k15 k15Var = this.y;
        if (tL_textWithEntities != null) {
            TextPaint textPaint = k15Var.c;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities.text);
            ca7.b(spannableStringBuilder, tL_textWithEntities.entities, false, false, false, false, 0);
            Spannable D5 = ca7.D5(ay3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0), tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
            if (tL_messageActionStarGiftUnique.name_hidden) {
                b2 = null;
            } else if (tL_messageActionStarGiftUnique.from_id != null) {
                b2 = li7.s1(i).b2(fi3.n(tL_messageActionStarGiftUnique.from_id));
            } else {
                b2 = li7.s1(i).b2(ca7Var.a1());
            }
            this.z = true;
            k15Var.c(b2);
            k15Var.m = D5;
            k15Var.s = -1;
            k15Var.b(((int) f3) - am.M(24.0f));
            if (!this.N) {
                StaticLayout staticLayout = k15Var.n;
                if (staticLayout != null) {
                    i2 = staticLayout.getLineCount();
                } else {
                    i2 = 0;
                }
                if (i2 > 3) {
                    this.N = true;
                    StaticLayout staticLayout2 = k15Var.n;
                    if (staticLayout2 != null) {
                        i4 = staticLayout2.getLineCount();
                    }
                    this.O = (int) ((Math.min(0.4f, (i4 - 3) * 0.1f) + 1.0f) * this.O);
                    g(ca7Var, tL_messageActionStarGiftUnique, tL_starGiftUnique);
                    return;
                }
            }
            float M4 = M3 + am.M(4.0f);
            this.x = M4;
            M3 = M4 + k15Var.u + am.M(3.0f);
        } else {
            this.z = false;
            k15Var.c(null);
            k15Var.m = null;
            k15Var.s = -1;
            if (this.m != null) {
                if (!arrayList.isEmpty()) {
                    M3 += am.M(6.0f);
                }
                e3b e3bVar = new e3b(M3, jh6.M0(2131750342, null), this.m.name);
                arrayList.add(e3bVar);
                float f4 = f3 * 0.5f;
                ysb ysbVar4 = e3bVar.b;
                ysbVar4.p = f4;
                this.u = Math.max(this.u, ysbVar4.c);
                ysb ysbVar5 = e3bVar.c;
                ysbVar5.p = f4;
                this.v = Math.max(this.v, ysbVar5.c);
                M3 += e3bVar.a();
            }
            if (this.k != null) {
                if (!arrayList.isEmpty()) {
                    M3 += am.M(6.0f);
                }
                e3b e3bVar2 = new e3b(M3, jh6.M0(2131750343, null), this.k.name);
                arrayList.add(e3bVar2);
                float f5 = f3 * 0.5f;
                ysb ysbVar6 = e3bVar2.b;
                ysbVar6.p = f5;
                this.u = Math.max(this.u, ysbVar6.c);
                ysb ysbVar7 = e3bVar2.c;
                ysbVar7.p = f5;
                this.v = Math.max(this.v, ysbVar7.c);
                M3 = e3bVar2.a() + M3;
            }
            if (this.l != null) {
                if (!arrayList.isEmpty()) {
                    M3 += am.M(6.0f);
                }
                e3b e3bVar3 = new e3b(M3, jh6.M0(2131750335, null), this.l.name);
                arrayList.add(e3bVar3);
                float f6 = f3 * 0.5f;
                ysb ysbVar8 = e3bVar3.b;
                ysbVar8.p = f6;
                this.u = Math.max(this.u, ysbVar8.c);
                ysb ysbVar9 = e3bVar3.c;
                ysbVar9.p = f6;
                this.v = Math.max(this.v, ysbVar9.c);
                M3 += e3bVar3.a();
            }
        }
        float M5 = M3 + am.M(11.66f);
        if (!this.p) {
            this.A = M5;
            this.C = new ysb(jh6.M0(2131749829, null), 14.0f, am.o());
            float M6 = am.M(30.0f);
            this.B = M6;
            M5 += M6;
            M = am.M(11.0f);
        } else {
            M = am.M(10.0f);
        }
        this.P = (int) (M5 + M);
    }

    public final void h(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, String str) {
        Spanned spanned;
        int i;
        float f = this.O;
        float M = am.M(10.0f) + 0.0f + am.M(110.0f) + am.M(9.33f);
        int i2 = 0;
        TLObject tLObject = null;
        ysb ysbVar = new ysb(jh6.a0(null, null, 2131749833, fi3.s(j)), 14.0f, am.o());
        this.r = ysbVar;
        this.q = (ysbVar.h() / 2.0f) + M;
        float h = this.r.h() + M + am.M(3.0f);
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        ysb ysbVar2 = new ysb(xz6.m(tL_starGiftUnique.num, ',', sb), 12.0f, null);
        this.t = ysbVar2;
        this.s = (ysbVar2.h() / 2.0f) + h;
        float h2 = this.t.h() + h + am.M(11.0f);
        this.w.clear();
        this.u = 0.0f;
        this.v = 0.0f;
        k15 k15Var = this.y;
        TextPaint textPaint = k15Var.c;
        if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities.text);
            ca7.b(spannableStringBuilder, tL_textWithEntities.entities, false, false, false, false, 0);
            spanned = ca7.D5(ay3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0), tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
        } else {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(jh6.M0(2131749672, null));
            spannableStringBuilder2.setSpan(new ForegroundColorSpan(-1593835521), 0, spannableStringBuilder2.length(), 33);
            spanned = spannableStringBuilder2;
        }
        if (j != 0) {
            tLObject = li7.s1(this.a).b2(j);
        }
        this.z = true;
        k15Var.c(tLObject);
        k15Var.m = spanned;
        k15Var.s = -1;
        k15Var.b(((int) f) - am.M(24.0f));
        if (!this.N) {
            StaticLayout staticLayout = k15Var.n;
            if (staticLayout != null) {
                i = staticLayout.getLineCount();
            } else {
                i = 0;
            }
            if (i > 3) {
                this.N = true;
                StaticLayout staticLayout2 = k15Var.n;
                if (staticLayout2 != null) {
                    i2 = staticLayout2.getLineCount();
                }
                this.O = (int) ((Math.min(0.4f, (i2 - 3) * 0.1f) + 1.0f) * this.O);
                h(tL_starGiftUnique, j, tL_textWithEntities, str);
                return;
            }
        }
        float M2 = h2 + am.M(4.0f);
        this.x = M2;
        float M3 = M2 + k15Var.u + am.M(3.0f) + am.M(11.66f);
        this.A = M3;
        this.C = new ysb(str, 14.0f, am.o());
        float M4 = am.M(30.0f);
        this.B = M4;
        this.P = (int) (M3 + M4 + am.M(11.0f));
    }
}
