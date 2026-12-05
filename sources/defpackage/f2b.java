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
public final class f2b {
    public float A;
    public float B;
    public asb C;
    public final RectF D;
    private final Path E;
    public final Paint F;
    public final e7b G;
    public final u51 H;
    public final u51 I;
    public final u51 J;
    public final RectF K;
    public boolean L;
    public int M;
    public boolean N;
    public int O;
    public int P;
    public TLRPC.TL_messageActionStarGiftUnique Q;
    public e97 R;
    public boolean S;
    public final ta4 T;
    public sz4 U;
    public sz4 V;
    public final int a;
    public final View b;
    public final hvb c;
    public final ImageReceiver d;
    public final cm e;
    public int g;
    public RadialGradient h;
    public final n15 j;
    public TL_stars.starGiftAttributeBackdrop k;
    public TL_stars.starGiftAttributePattern l;
    public TL_stars.starGiftAttributeModel m;
    public boolean p;
    public float q;
    public asb r;
    public float s;
    public asb t;
    public float u;
    public float v;
    public float x;
    public final a05 y;
    public boolean z;
    public final Paint f = new Paint(1);
    public final Matrix i = new Matrix();
    public final RectF n = new RectF();
    private final Path o = new Path();
    public final ArrayList w = new ArrayList();

    public f2b(int i, hvb hvbVar, View view) {
        a05 a05Var = new a05();
        this.y = a05Var;
        this.D = new RectF();
        this.E = new Path();
        this.F = new Paint();
        this.G = new e7b(1, 25);
        this.K = new RectF();
        this.T = new ta4(0, new eqa(this, (byte) 5), j63.h, 320L);
        this.a = i;
        this.b = view;
        this.c = hvbVar;
        this.j = new n15(view, 1.0f);
        this.H = new u51(view);
        this.I = new u51(view);
        this.J = new u51(view);
        this.d = new ImageReceiver(view);
        this.e = new cm(pl.M(28.0f), view);
        a05Var.r = view;
        a05Var.d.p0(view);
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
        n15 n15Var = this.j;
        if (z && n15Var != null) {
            int i = this.M;
            int i2 = jwb.b;
            if (i != i2) {
                this.M = i2;
                try {
                    n15Var.f(lvb.v0(lvb.q7, this.c));
                } catch (Exception e) {
                    ef4.g(e, true);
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
        this.o.addRoundRect(rectF, pl.M(14.0f), pl.M(14.0f), Path.Direction.CW);
        canvas.save();
        float a = this.I.a(0.0125f);
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        canvas.save();
        canvas.clipPath(this.o);
        canvas.drawPaint(paint);
        canvas.save();
        canvas.translate(f2, pl.M(65.0f));
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = this.k;
        cm cmVar = this.e;
        if (stargiftattributebackdrop2 != null) {
            cmVar.k(Integer.valueOf(stargiftattributebackdrop2.pattern_color | (-16777216)));
        }
        cya.a(canvas, 1, cmVar, rectF.width(), rectF.height(), 1.0f, 1.1f);
        canvas.restore();
        ImageReceiver imageReceiver = this.d;
        imageReceiver.i0(f2 - (pl.M(110.0f) / 2.0f), pl.M(10.0f), pl.M(110.0f), pl.M(110.0f));
        imageReceiver.h(canvas, null);
        int p1 = lvb.p1(0.6f, -1);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop3 = this.k;
        if (stargiftattributebackdrop3 != null) {
            p1 = stargiftattributebackdrop3.text_color | (-16777216);
        }
        int i3 = p1;
        this.r.p = ta4Var.f - pl.M(12.0f);
        asb asbVar = this.r;
        asbVar.c(f2 - (asbVar.c / 2.0f), this.q, 1.0f, -1, canvas);
        this.t.p = ta4Var.f - pl.M(12.0f);
        asb asbVar2 = this.t;
        Canvas canvas2 = canvas;
        int i4 = i3;
        asbVar2.c(f2 - (asbVar2.c / 2.0f), this.s, 1.0f, i4, canvas2);
        if (this.z) {
            a05 a05Var = this.y;
            int i5 = a05Var.t;
            int i6 = a05Var.u;
            int i7 = (int) (f2 - (i5 / 2.0f));
            int i8 = (int) this.x;
            int i9 = i5 + i7;
            a05Var.setBounds(i7, i8, i9, i8 + i6);
            float f3 = this.x;
            RectF rectF2 = this.K;
            rectF2.set(i7, f3, i9, i6 + f3);
            float a2 = this.J.a(0.04f);
            canvas2.save();
            canvas2.scale(a2, a2, rectF2.centerX(), rectF2.centerY());
            a05Var.draw(canvas2);
            canvas2.restore();
        } else {
            float f4 = 9.0f;
            float M = this.u + pl.M(9.0f) + this.v;
            ArrayList arrayList = this.w;
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                int i11 = i10 + 1;
                e2b e2bVar = (e2b) arrayList.get(i10);
                asb asbVar3 = e2bVar.b;
                float f5 = f2 - (M / 2.0f);
                float f6 = f4;
                asbVar3.c((f5 + this.u) - asbVar3.c, e2bVar.a, 1.0f, i4, canvas2);
                canvas2 = canvas;
                e2bVar.c.c(f5 + this.u + pl.M(f6), e2bVar.a, 1.0f, -1, canvas2);
                i4 = i4;
                i10 = i11;
                f4 = f6;
            }
        }
        int i12 = i4;
        if (!this.p) {
            float A = zt2.A(this.C.c, pl.M(30.0f), 2.0f, f2);
            float f7 = this.A;
            float e2 = tg4.e(this.C.c, pl.M(30.0f), 2.0f, f2);
            float f8 = this.A + this.B;
            RectF rectF3 = this.D;
            rectF3.set(A, f7, e2, f8);
            this.E.rewind();
            Path path = this.E;
            float f9 = this.B / 2.0f;
            path.addRoundRect(rectF3, f9, f9, Path.Direction.CW);
            int p12 = lvb.p1(0.13f, -16777216);
            Paint paint2 = this.F;
            paint2.setColor(p12);
            float a3 = this.H.a(0.075f);
            canvas2.scale(a3, a3, rectF3.centerX(), rectF3.centerY());
            canvas2.drawPath(this.E, paint2);
            canvas2.restore();
            n15Var.setBounds(((int) rectF.right) - pl.M(46.67f), ((int) rectF.top) - pl.M(1.33f), pl.M(1.33f) + ((int) rectF.right), pl.M(46.67f) + ((int) rectF.top));
            n15Var.y = i12;
            n15Var.draw(canvas2);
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
        e7b e7bVar = this.G;
        e7bVar.g(rectF2);
        e7bVar.d();
        e7bVar.a(canvas, lvb.p1(0.7f, -1));
        this.C.c(rectF2.left + pl.M(15.0f), rectF2.centerY(), 1.0f, -1, canvas);
        canvas.restore();
        View view = this.b;
        if (view instanceof em1) {
            ((em1) view).U();
        } else {
            view.invalidate();
        }
    }

    public final float d() {
        return this.T.f;
    }

    public final boolean e(float r18, float r19, android.view.MotionEvent r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f2b.e(float, float, android.view.MotionEvent):boolean");
    }

    public final void f(defpackage.e97 r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f2b.f(e97, boolean):void");
    }

    public final void g(e97 e97Var, TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        long B0;
        asb asbVar;
        float f;
        asb asbVar2;
        int i;
        float f2;
        int M;
        TLObject b2;
        int i2;
        float f3 = this.O;
        boolean P3 = e97Var.P3();
        boolean z = !tL_messageActionStarGiftUnique.upgrade;
        int i3 = this.a;
        if (z == P3) {
            B0 = nic.h(i3).e();
        } else {
            B0 = e97.B0(e97Var.k);
        }
        TLRPC.Peer peer = tL_messageActionStarGiftUnique.from_id;
        if (peer != null) {
            B0 = uh3.n(peer);
        }
        String s = uh3.s(B0);
        float M2 = pl.M(10.0f) + 0.0f + pl.M(110.0f) + pl.M(9.33f);
        int i4 = 0;
        if (this.p) {
            asbVar = new asb(tL_starGiftUnique.title, 14.0f, pl.o());
            this.r = asbVar;
        } else if (tL_messageActionStarGiftUnique.peer == null && !bjc.C(e97.B0(e97Var.k))) {
            if (e97.B0(e97Var.k) == nic.h(i3).e()) {
                if (tL_starGiftUnique.crafted) {
                    asbVar = new asb(ag6.M0(2131750414, null), 14.0f, pl.o());
                    this.r = asbVar;
                } else if (tL_messageActionStarGiftUnique.resale_amount != null) {
                    asbVar = new asb(ag6.M0(2131750401, null), 14.0f, pl.o());
                    this.r = asbVar;
                } else {
                    asbVar = new asb(ag6.M0(2131750379, null), 14.0f, pl.o());
                    this.r = asbVar;
                }
            } else {
                asb asbVar3 = new asb(ag6.a0(null, null, 2131749830, s), 14.0f, pl.o());
                this.r = asbVar3;
                asbVar = asbVar3;
            }
        } else {
            asbVar = new asb(ag6.M0(2131749829, null), 14.0f, pl.o());
            this.r = asbVar;
        }
        this.q = (asbVar.h() / 2.0f) + M2;
        float h = this.r.h() + M2 + pl.M(3.0f);
        if (this.p) {
            f = 2.0f;
            asbVar2 = new asb(ag6.H(',', "Gift2CollectionNumber", tL_starGiftUnique.num), 12.0f, pl.o());
            this.t = asbVar2;
            i = i3;
        } else {
            f = 2.0f;
            StringBuilder sb = new StringBuilder();
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            i = i3;
            asbVar2 = new asb(wx6.m(tL_starGiftUnique.num, ',', sb), 12.0f, null);
            this.t = asbVar2;
        }
        this.s = (asbVar2.h() / f) + h;
        float h2 = this.t.h() + h;
        if (this.p) {
            f2 = 14.0f;
        } else {
            f2 = 11.0f;
        }
        float M3 = h2 + pl.M(f2);
        ArrayList arrayList = this.w;
        arrayList.clear();
        this.u = 0.0f;
        this.v = 0.0f;
        TLRPC.TL_textWithEntities tL_textWithEntities = tL_messageActionStarGiftUnique.message;
        a05 a05Var = this.y;
        if (tL_textWithEntities != null) {
            TextPaint textPaint = a05Var.c;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities.text);
            e97.b(spannableStringBuilder, tL_textWithEntities.entities, false, false, false, false, 0);
            Spannable C5 = e97.C5(ux3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0), tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
            if (tL_messageActionStarGiftUnique.name_hidden) {
                b2 = null;
            } else if (tL_messageActionStarGiftUnique.from_id != null) {
                b2 = kh7.s1(i).b2(uh3.n(tL_messageActionStarGiftUnique.from_id));
            } else {
                b2 = kh7.s1(i).b2(e97Var.a1());
            }
            this.z = true;
            a05Var.c(b2);
            a05Var.m = C5;
            a05Var.s = -1;
            a05Var.b(((int) f3) - pl.M(24.0f));
            if (!this.N) {
                StaticLayout staticLayout = a05Var.n;
                if (staticLayout != null) {
                    i2 = staticLayout.getLineCount();
                } else {
                    i2 = 0;
                }
                if (i2 > 3) {
                    this.N = true;
                    StaticLayout staticLayout2 = a05Var.n;
                    if (staticLayout2 != null) {
                        i4 = staticLayout2.getLineCount();
                    }
                    this.O = (int) ((Math.min(0.4f, (i4 - 3) * 0.1f) + 1.0f) * this.O);
                    g(e97Var, tL_messageActionStarGiftUnique, tL_starGiftUnique);
                    return;
                }
            }
            float M4 = M3 + pl.M(4.0f);
            this.x = M4;
            M3 = M4 + a05Var.u + pl.M(3.0f);
        } else {
            this.z = false;
            a05Var.c(null);
            a05Var.m = null;
            a05Var.s = -1;
            if (this.m != null) {
                if (!arrayList.isEmpty()) {
                    M3 += pl.M(6.0f);
                }
                e2b e2bVar = new e2b(M3, ag6.M0(2131750340, null), this.m.name);
                arrayList.add(e2bVar);
                float f4 = f3 * 0.5f;
                asb asbVar4 = e2bVar.b;
                asbVar4.p = f4;
                this.u = Math.max(this.u, asbVar4.c);
                asb asbVar5 = e2bVar.c;
                asbVar5.p = f4;
                this.v = Math.max(this.v, asbVar5.c);
                M3 += e2bVar.a();
            }
            if (this.k != null) {
                if (!arrayList.isEmpty()) {
                    M3 += pl.M(6.0f);
                }
                e2b e2bVar2 = new e2b(M3, ag6.M0(2131750341, null), this.k.name);
                arrayList.add(e2bVar2);
                float f5 = f3 * 0.5f;
                asb asbVar6 = e2bVar2.b;
                asbVar6.p = f5;
                this.u = Math.max(this.u, asbVar6.c);
                asb asbVar7 = e2bVar2.c;
                asbVar7.p = f5;
                this.v = Math.max(this.v, asbVar7.c);
                M3 = e2bVar2.a() + M3;
            }
            if (this.l != null) {
                if (!arrayList.isEmpty()) {
                    M3 += pl.M(6.0f);
                }
                e2b e2bVar3 = new e2b(M3, ag6.M0(2131750333, null), this.l.name);
                arrayList.add(e2bVar3);
                float f6 = f3 * 0.5f;
                asb asbVar8 = e2bVar3.b;
                asbVar8.p = f6;
                this.u = Math.max(this.u, asbVar8.c);
                asb asbVar9 = e2bVar3.c;
                asbVar9.p = f6;
                this.v = Math.max(this.v, asbVar9.c);
                M3 += e2bVar3.a();
            }
        }
        float M5 = M3 + pl.M(11.66f);
        if (!this.p) {
            this.A = M5;
            this.C = new asb(ag6.M0(2131749826, null), 14.0f, pl.o());
            float M6 = pl.M(30.0f);
            this.B = M6;
            M5 += M6;
            M = pl.M(11.0f);
        } else {
            M = pl.M(10.0f);
        }
        this.P = (int) (M5 + M);
    }

    public final void h(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, String str) {
        Spanned spanned;
        int i;
        float f = this.O;
        float M = pl.M(10.0f) + 0.0f + pl.M(110.0f) + pl.M(9.33f);
        int i2 = 0;
        TLObject tLObject = null;
        asb asbVar = new asb(ag6.a0(null, null, 2131749830, uh3.s(j)), 14.0f, pl.o());
        this.r = asbVar;
        this.q = (asbVar.h() / 2.0f) + M;
        float h = this.r.h() + M + pl.M(3.0f);
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        asb asbVar2 = new asb(wx6.m(tL_starGiftUnique.num, ',', sb), 12.0f, null);
        this.t = asbVar2;
        this.s = (asbVar2.h() / 2.0f) + h;
        float h2 = this.t.h() + h + pl.M(11.0f);
        this.w.clear();
        this.u = 0.0f;
        this.v = 0.0f;
        a05 a05Var = this.y;
        TextPaint textPaint = a05Var.c;
        if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities.text);
            e97.b(spannableStringBuilder, tL_textWithEntities.entities, false, false, false, false, 0);
            spanned = e97.C5(ux3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0), tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
        } else {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(ag6.M0(2131749685, null));
            spannableStringBuilder2.setSpan(new ForegroundColorSpan(-1593835521), 0, spannableStringBuilder2.length(), 33);
            spanned = spannableStringBuilder2;
        }
        if (j != 0) {
            tLObject = kh7.s1(this.a).b2(j);
        }
        this.z = true;
        a05Var.c(tLObject);
        a05Var.m = spanned;
        a05Var.s = -1;
        a05Var.b(((int) f) - pl.M(24.0f));
        if (!this.N) {
            StaticLayout staticLayout = a05Var.n;
            if (staticLayout != null) {
                i = staticLayout.getLineCount();
            } else {
                i = 0;
            }
            if (i > 3) {
                this.N = true;
                StaticLayout staticLayout2 = a05Var.n;
                if (staticLayout2 != null) {
                    i2 = staticLayout2.getLineCount();
                }
                this.O = (int) ((Math.min(0.4f, (i2 - 3) * 0.1f) + 1.0f) * this.O);
                h(tL_starGiftUnique, j, tL_textWithEntities, str);
                return;
            }
        }
        float M2 = h2 + pl.M(4.0f);
        this.x = M2;
        float M3 = M2 + a05Var.u + pl.M(3.0f) + pl.M(11.66f);
        this.A = M3;
        this.C = new asb(str, 14.0f, pl.o());
        float M4 = pl.M(30.0f);
        this.B = M4;
        this.P = (int) (M3 + M4 + pl.M(11.0f));
    }
}
