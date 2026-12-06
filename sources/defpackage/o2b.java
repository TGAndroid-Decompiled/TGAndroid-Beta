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
public final class o2b {
    public float A;
    public float B;
    public hsb C;
    public final RectF D;
    private final Path E;
    public final Paint F;
    public final n7b G;
    public final z51 H;
    public final z51 I;
    public final z51 J;
    public final RectF K;
    public boolean L;
    public int M;
    public boolean N;
    public int O;
    public int P;
    public TLRPC.TL_messageActionStarGiftUnique Q;
    public k97 R;
    public boolean S;
    public final xa4 T;
    public yz4 U;
    public yz4 V;
    public final int a;
    public final View b;
    public final nvb c;
    public final ImageReceiver d;
    public final hm e;
    public int g;
    public RadialGradient h;
    public final t15 j;
    public TL_stars.starGiftAttributeBackdrop k;
    public TL_stars.starGiftAttributePattern l;
    public TL_stars.starGiftAttributeModel m;
    public boolean p;
    public float q;
    public hsb r;
    public float s;
    public hsb t;
    public float u;
    public float v;
    public float x;
    public final g05 y;
    public boolean z;
    public final Paint f = new Paint(1);
    public final Matrix i = new Matrix();
    public final RectF n = new RectF();
    private final Path o = new Path();
    public final ArrayList w = new ArrayList();

    public o2b(int i, nvb nvbVar, View view) {
        g05 g05Var = new g05();
        this.y = g05Var;
        this.D = new RectF();
        this.E = new Path();
        this.F = new Paint();
        this.G = new n7b(1, 25);
        this.K = new RectF();
        this.T = new xa4(0, new rqa(this, (byte) 5), n63.h, 320L);
        this.a = i;
        this.b = view;
        this.c = nvbVar;
        this.j = new t15(view, 1.0f);
        this.H = new z51(view);
        this.I = new z51(view);
        this.J = new z51(view);
        this.d = new ImageReceiver(view);
        this.e = new hm(ul.M(28.0f), view);
        g05Var.r = view;
        g05Var.d.p0(view);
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
        t15 t15Var = this.j;
        if (z && t15Var != null) {
            int i = this.M;
            int i2 = qwb.b;
            if (i != i2) {
                this.M = i2;
                try {
                    t15Var.f(svb.w0(svb.q7, this.c));
                } catch (Exception e) {
                    if4.g(e, true);
                }
            }
        }
        xa4 xa4Var = this.T;
        float f = xa4Var.f;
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
        this.o.addRoundRect(rectF, ul.M(14.0f), ul.M(14.0f), Path.Direction.CW);
        canvas.save();
        float a = this.I.a(0.0125f);
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        canvas.save();
        canvas.clipPath(this.o);
        canvas.drawPaint(paint);
        canvas.save();
        canvas.translate(f2, ul.M(65.0f));
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = this.k;
        hm hmVar = this.e;
        if (stargiftattributebackdrop2 != null) {
            hmVar.k(Integer.valueOf(stargiftattributebackdrop2.pattern_color | (-16777216)));
        }
        lya.a(canvas, 1, hmVar, rectF.width(), rectF.height(), 1.0f, 1.1f);
        canvas.restore();
        ImageReceiver imageReceiver = this.d;
        imageReceiver.i0(f2 - (ul.M(110.0f) / 2.0f), ul.M(10.0f), ul.M(110.0f), ul.M(110.0f));
        imageReceiver.h(canvas, null);
        int r1 = svb.r1(0.6f, -1);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop3 = this.k;
        if (stargiftattributebackdrop3 != null) {
            r1 = stargiftattributebackdrop3.text_color | (-16777216);
        }
        int i3 = r1;
        this.r.p = xa4Var.f - ul.M(12.0f);
        hsb hsbVar = this.r;
        hsbVar.c(f2 - (hsbVar.c / 2.0f), this.q, 1.0f, -1, canvas);
        this.t.p = xa4Var.f - ul.M(12.0f);
        hsb hsbVar2 = this.t;
        Canvas canvas2 = canvas;
        int i4 = i3;
        hsbVar2.c(f2 - (hsbVar2.c / 2.0f), this.s, 1.0f, i4, canvas2);
        if (this.z) {
            g05 g05Var = this.y;
            int i5 = g05Var.t;
            int i6 = g05Var.u;
            int i7 = (int) (f2 - (i5 / 2.0f));
            int i8 = (int) this.x;
            int i9 = i5 + i7;
            g05Var.setBounds(i7, i8, i9, i8 + i6);
            float f3 = this.x;
            RectF rectF2 = this.K;
            rectF2.set(i7, f3, i9, i6 + f3);
            float a2 = this.J.a(0.04f);
            canvas2.save();
            canvas2.scale(a2, a2, rectF2.centerX(), rectF2.centerY());
            g05Var.draw(canvas2);
            canvas2.restore();
        } else {
            float f4 = 9.0f;
            float M = this.u + ul.M(9.0f) + this.v;
            ArrayList arrayList = this.w;
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                int i11 = i10 + 1;
                n2b n2bVar = (n2b) arrayList.get(i10);
                hsb hsbVar3 = n2bVar.b;
                float f5 = f2 - (M / 2.0f);
                float f6 = f4;
                hsbVar3.c((f5 + this.u) - hsbVar3.c, n2bVar.a, 1.0f, i4, canvas2);
                canvas2 = canvas;
                n2bVar.c.c(f5 + this.u + ul.M(f6), n2bVar.a, 1.0f, -1, canvas2);
                i4 = i4;
                i10 = i11;
                f4 = f6;
            }
        }
        int i12 = i4;
        if (!this.p) {
            float A = gu2.A(this.C.c, ul.M(30.0f), 2.0f, f2);
            float f7 = this.A;
            float e2 = xg4.e(this.C.c, ul.M(30.0f), 2.0f, f2);
            float f8 = this.A + this.B;
            RectF rectF3 = this.D;
            rectF3.set(A, f7, e2, f8);
            this.E.rewind();
            Path path = this.E;
            float f9 = this.B / 2.0f;
            path.addRoundRect(rectF3, f9, f9, Path.Direction.CW);
            int r12 = svb.r1(0.13f, -16777216);
            Paint paint2 = this.F;
            paint2.setColor(r12);
            float a3 = this.H.a(0.075f);
            canvas2.scale(a3, a3, rectF3.centerX(), rectF3.centerY());
            canvas2.drawPath(this.E, paint2);
            canvas2.restore();
            t15Var.setBounds(((int) rectF.right) - ul.M(46.67f), ((int) rectF.top) - ul.M(1.33f), ul.M(1.33f) + ((int) rectF.right), ul.M(46.67f) + ((int) rectF.top));
            t15Var.y = i12;
            t15Var.draw(canvas2);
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
        n7b n7bVar = this.G;
        n7bVar.g(rectF2);
        n7bVar.d();
        n7bVar.a(canvas, svb.r1(0.7f, -1));
        this.C.c(rectF2.left + ul.M(15.0f), rectF2.centerY(), 1.0f, -1, canvas);
        canvas.restore();
        View view = this.b;
        if (view instanceof km1) {
            ((km1) view).V();
        } else {
            view.invalidate();
        }
    }

    public final float d() {
        return this.T.f;
    }

    public final boolean e(float r18, float r19, android.view.MotionEvent r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o2b.e(float, float, android.view.MotionEvent):boolean");
    }

    public final void f(defpackage.k97 r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o2b.f(k97, boolean):void");
    }

    public final void g(k97 k97Var, TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        long B0;
        hsb hsbVar;
        float f;
        hsb hsbVar2;
        int i;
        float f2;
        int M;
        TLObject b2;
        int i2;
        float f3 = this.O;
        boolean P3 = k97Var.P3();
        boolean z = !tL_messageActionStarGiftUnique.upgrade;
        int i3 = this.a;
        if (z == P3) {
            B0 = uic.h(i3).e();
        } else {
            B0 = k97.B0(k97Var.k);
        }
        TLRPC.Peer peer = tL_messageActionStarGiftUnique.from_id;
        if (peer != null) {
            B0 = ai3.n(peer);
        }
        String s = ai3.s(B0);
        float M2 = ul.M(10.0f) + 0.0f + ul.M(110.0f) + ul.M(9.33f);
        int i4 = 0;
        if (this.p) {
            hsbVar = new hsb(tL_starGiftUnique.title, 14.0f, ul.o());
            this.r = hsbVar;
        } else if (tL_messageActionStarGiftUnique.peer == null && !ijc.C(k97.B0(k97Var.k))) {
            if (k97.B0(k97Var.k) == uic.h(i3).e()) {
                if (tL_starGiftUnique.crafted) {
                    hsbVar = new hsb(fg6.M0(2131750415, null), 14.0f, ul.o());
                    this.r = hsbVar;
                } else if (tL_messageActionStarGiftUnique.resale_amount != null) {
                    hsbVar = new hsb(fg6.M0(2131750402, null), 14.0f, ul.o());
                    this.r = hsbVar;
                } else {
                    hsbVar = new hsb(fg6.M0(2131750380, null), 14.0f, ul.o());
                    this.r = hsbVar;
                }
            } else {
                hsb hsbVar3 = new hsb(fg6.a0(null, null, 2131749831, s), 14.0f, ul.o());
                this.r = hsbVar3;
                hsbVar = hsbVar3;
            }
        } else {
            hsbVar = new hsb(fg6.M0(2131749830, null), 14.0f, ul.o());
            this.r = hsbVar;
        }
        this.q = (hsbVar.h() / 2.0f) + M2;
        float h = this.r.h() + M2 + ul.M(3.0f);
        if (this.p) {
            f = 2.0f;
            hsbVar2 = new hsb(fg6.H(',', "Gift2CollectionNumber", tL_starGiftUnique.num), 12.0f, ul.o());
            this.t = hsbVar2;
            i = i3;
        } else {
            f = 2.0f;
            StringBuilder sb = new StringBuilder();
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            i = i3;
            hsbVar2 = new hsb(ez6.m(tL_starGiftUnique.num, ',', sb), 12.0f, null);
            this.t = hsbVar2;
        }
        this.s = (hsbVar2.h() / f) + h;
        float h2 = this.t.h() + h;
        if (this.p) {
            f2 = 14.0f;
        } else {
            f2 = 11.0f;
        }
        float M3 = h2 + ul.M(f2);
        ArrayList arrayList = this.w;
        arrayList.clear();
        this.u = 0.0f;
        this.v = 0.0f;
        TLRPC.TL_textWithEntities tL_textWithEntities = tL_messageActionStarGiftUnique.message;
        g05 g05Var = this.y;
        if (tL_textWithEntities != null) {
            TextPaint textPaint = g05Var.c;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities.text);
            k97.b(spannableStringBuilder, tL_textWithEntities.entities, false, false, false, false, 0);
            Spannable C5 = k97.C5(yx3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0), tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
            if (tL_messageActionStarGiftUnique.name_hidden) {
                b2 = null;
            } else if (tL_messageActionStarGiftUnique.from_id != null) {
                b2 = qh7.s1(i).b2(ai3.n(tL_messageActionStarGiftUnique.from_id));
            } else {
                b2 = qh7.s1(i).b2(k97Var.a1());
            }
            this.z = true;
            g05Var.c(b2);
            g05Var.m = C5;
            g05Var.s = -1;
            g05Var.b(((int) f3) - ul.M(24.0f));
            if (!this.N) {
                StaticLayout staticLayout = g05Var.n;
                if (staticLayout != null) {
                    i2 = staticLayout.getLineCount();
                } else {
                    i2 = 0;
                }
                if (i2 > 3) {
                    this.N = true;
                    StaticLayout staticLayout2 = g05Var.n;
                    if (staticLayout2 != null) {
                        i4 = staticLayout2.getLineCount();
                    }
                    this.O = (int) ((Math.min(0.4f, (i4 - 3) * 0.1f) + 1.0f) * this.O);
                    g(k97Var, tL_messageActionStarGiftUnique, tL_starGiftUnique);
                    return;
                }
            }
            float M4 = M3 + ul.M(4.0f);
            this.x = M4;
            M3 = M4 + g05Var.u + ul.M(3.0f);
        } else {
            this.z = false;
            g05Var.c(null);
            g05Var.m = null;
            g05Var.s = -1;
            if (this.m != null) {
                if (!arrayList.isEmpty()) {
                    M3 += ul.M(6.0f);
                }
                n2b n2bVar = new n2b(M3, fg6.M0(2131750341, null), this.m.name);
                arrayList.add(n2bVar);
                float f4 = f3 * 0.5f;
                hsb hsbVar4 = n2bVar.b;
                hsbVar4.p = f4;
                this.u = Math.max(this.u, hsbVar4.c);
                hsb hsbVar5 = n2bVar.c;
                hsbVar5.p = f4;
                this.v = Math.max(this.v, hsbVar5.c);
                M3 += n2bVar.a();
            }
            if (this.k != null) {
                if (!arrayList.isEmpty()) {
                    M3 += ul.M(6.0f);
                }
                n2b n2bVar2 = new n2b(M3, fg6.M0(2131750342, null), this.k.name);
                arrayList.add(n2bVar2);
                float f5 = f3 * 0.5f;
                hsb hsbVar6 = n2bVar2.b;
                hsbVar6.p = f5;
                this.u = Math.max(this.u, hsbVar6.c);
                hsb hsbVar7 = n2bVar2.c;
                hsbVar7.p = f5;
                this.v = Math.max(this.v, hsbVar7.c);
                M3 = n2bVar2.a() + M3;
            }
            if (this.l != null) {
                if (!arrayList.isEmpty()) {
                    M3 += ul.M(6.0f);
                }
                n2b n2bVar3 = new n2b(M3, fg6.M0(2131750334, null), this.l.name);
                arrayList.add(n2bVar3);
                float f6 = f3 * 0.5f;
                hsb hsbVar8 = n2bVar3.b;
                hsbVar8.p = f6;
                this.u = Math.max(this.u, hsbVar8.c);
                hsb hsbVar9 = n2bVar3.c;
                hsbVar9.p = f6;
                this.v = Math.max(this.v, hsbVar9.c);
                M3 += n2bVar3.a();
            }
        }
        float M5 = M3 + ul.M(11.66f);
        if (!this.p) {
            this.A = M5;
            this.C = new hsb(fg6.M0(2131749827, null), 14.0f, ul.o());
            float M6 = ul.M(30.0f);
            this.B = M6;
            M5 += M6;
            M = ul.M(11.0f);
        } else {
            M = ul.M(10.0f);
        }
        this.P = (int) (M5 + M);
    }

    public final void h(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, String str) {
        Spanned spanned;
        int i;
        float f = this.O;
        float M = ul.M(10.0f) + 0.0f + ul.M(110.0f) + ul.M(9.33f);
        int i2 = 0;
        TLObject tLObject = null;
        hsb hsbVar = new hsb(fg6.a0(null, null, 2131749831, ai3.s(j)), 14.0f, ul.o());
        this.r = hsbVar;
        this.q = (hsbVar.h() / 2.0f) + M;
        float h = this.r.h() + M + ul.M(3.0f);
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        hsb hsbVar2 = new hsb(ez6.m(tL_starGiftUnique.num, ',', sb), 12.0f, null);
        this.t = hsbVar2;
        this.s = (hsbVar2.h() / 2.0f) + h;
        float h2 = this.t.h() + h + ul.M(11.0f);
        this.w.clear();
        this.u = 0.0f;
        this.v = 0.0f;
        g05 g05Var = this.y;
        TextPaint textPaint = g05Var.c;
        if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities.text);
            k97.b(spannableStringBuilder, tL_textWithEntities.entities, false, false, false, false, 0);
            spanned = k97.C5(yx3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0), tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
        } else {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(fg6.M0(2131749686, null));
            spannableStringBuilder2.setSpan(new ForegroundColorSpan(-1593835521), 0, spannableStringBuilder2.length(), 33);
            spanned = spannableStringBuilder2;
        }
        if (j != 0) {
            tLObject = qh7.s1(this.a).b2(j);
        }
        this.z = true;
        g05Var.c(tLObject);
        g05Var.m = spanned;
        g05Var.s = -1;
        g05Var.b(((int) f) - ul.M(24.0f));
        if (!this.N) {
            StaticLayout staticLayout = g05Var.n;
            if (staticLayout != null) {
                i = staticLayout.getLineCount();
            } else {
                i = 0;
            }
            if (i > 3) {
                this.N = true;
                StaticLayout staticLayout2 = g05Var.n;
                if (staticLayout2 != null) {
                    i2 = staticLayout2.getLineCount();
                }
                this.O = (int) ((Math.min(0.4f, (i2 - 3) * 0.1f) + 1.0f) * this.O);
                h(tL_starGiftUnique, j, tL_textWithEntities, str);
                return;
            }
        }
        float M2 = h2 + ul.M(4.0f);
        this.x = M2;
        float M3 = M2 + g05Var.u + ul.M(3.0f) + ul.M(11.66f);
        this.A = M3;
        this.C = new hsb(str, 14.0f, ul.o());
        float M4 = ul.M(30.0f);
        this.B = M4;
        this.P = (int) (M3 + M4 + ul.M(11.0f));
    }
}
