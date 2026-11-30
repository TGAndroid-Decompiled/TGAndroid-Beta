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
public final class uya {
    public float A;
    public float B;
    public mob C;
    public final RectF D;
    private final Path E;
    public final Paint F;
    public final s3b G;
    public final w41 H;
    public final w41 I;
    public final w41 J;
    public final RectF K;
    public boolean L;
    public int M;
    public boolean N;
    public int O;
    public int P;
    public TLRPC.TL_messageActionStarGiftUnique Q;
    public a77 R;
    public boolean S;
    public final e94 T;
    public sx4 U;
    public sx4 V;
    public final int a;
    public final View b;
    public final trb c;
    public final ImageReceiver d;
    public final ul e;
    public int g;
    public RadialGradient h;
    public final nz4 j;
    public TL_stars.starGiftAttributeBackdrop k;
    public TL_stars.starGiftAttributePattern l;
    public TL_stars.starGiftAttributeModel m;
    public boolean p;
    public float q;
    public mob r;
    public float s;
    public mob t;
    public float u;
    public float v;
    public float x;
    public final ay4 y;
    public boolean z;
    public final Paint f = new Paint(1);
    public final Matrix i = new Matrix();
    public final RectF n = new RectF();
    private final Path o = new Path();
    public final ArrayList w = new ArrayList();

    public uya(int i, trb trbVar, View view) {
        ay4 ay4Var = new ay4();
        this.y = ay4Var;
        this.D = new RectF();
        this.E = new Path();
        this.F = new Paint();
        this.G = new s3b(1, 25);
        this.K = new RectF();
        this.T = new e94(0, new bna(this, (byte) 5), v43.h, 320L);
        this.a = i;
        this.b = view;
        this.c = trbVar;
        this.j = new nz4(view, 1.0f);
        this.H = new w41(view);
        this.I = new w41(view);
        this.J = new w41(view);
        this.d = new ImageReceiver(view);
        this.e = new ul(hl.M(28.0f), view);
        ay4Var.r = view;
        ay4Var.d.p0(view);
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
        nz4 nz4Var = this.j;
        if (z && nz4Var != null) {
            int i = this.M;
            int i2 = vsb.b;
            if (i != i2) {
                this.M = i2;
                try {
                    nz4Var.f(xrb.v0(xrb.q7, this.c));
                } catch (Exception e) {
                    ed4.g(e, true);
                }
            }
        }
        e94 e94Var = this.T;
        float f = e94Var.f;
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
        this.o.addRoundRect(rectF, hl.M(14.0f), hl.M(14.0f), Path.Direction.CW);
        canvas.save();
        float a = this.I.a(0.0125f);
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        canvas.save();
        canvas.clipPath(this.o);
        canvas.drawPaint(paint);
        canvas.save();
        canvas.translate(f2, hl.M(65.0f));
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = this.k;
        ul ulVar = this.e;
        if (stargiftattributebackdrop2 != null) {
            ulVar.k(Integer.valueOf(stargiftattributebackdrop2.pattern_color | (-16777216)));
        }
        rua.a(canvas, 1, ulVar, rectF.width(), rectF.height(), 1.0f, 1.1f);
        canvas.restore();
        ImageReceiver imageReceiver = this.d;
        imageReceiver.i0(f2 - (hl.M(110.0f) / 2.0f), hl.M(10.0f), hl.M(110.0f), hl.M(110.0f));
        imageReceiver.h(canvas, null);
        int p1 = xrb.p1(0.6f, -1);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop3 = this.k;
        if (stargiftattributebackdrop3 != null) {
            p1 = stargiftattributebackdrop3.text_color | (-16777216);
        }
        int i3 = p1;
        this.r.p = e94Var.f - hl.M(12.0f);
        mob mobVar = this.r;
        mobVar.c(f2 - (mobVar.c / 2.0f), this.q, 1.0f, -1, canvas);
        this.t.p = e94Var.f - hl.M(12.0f);
        mob mobVar2 = this.t;
        Canvas canvas2 = canvas;
        int i4 = i3;
        mobVar2.c(f2 - (mobVar2.c / 2.0f), this.s, 1.0f, i4, canvas2);
        if (this.z) {
            ay4 ay4Var = this.y;
            int i5 = ay4Var.t;
            int i6 = ay4Var.u;
            int i7 = (int) (f2 - (i5 / 2.0f));
            int i8 = (int) this.x;
            int i9 = i5 + i7;
            ay4Var.setBounds(i7, i8, i9, i8 + i6);
            float f3 = this.x;
            RectF rectF2 = this.K;
            rectF2.set(i7, f3, i9, i6 + f3);
            float a2 = this.J.a(0.04f);
            canvas2.save();
            canvas2.scale(a2, a2, rectF2.centerX(), rectF2.centerY());
            ay4Var.draw(canvas2);
            canvas2.restore();
        } else {
            float f4 = 9.0f;
            float M = this.u + hl.M(9.0f) + this.v;
            ArrayList arrayList = this.w;
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                int i11 = i10 + 1;
                tya tyaVar = (tya) arrayList.get(i10);
                mob mobVar3 = tyaVar.b;
                float f5 = f2 - (M / 2.0f);
                float f6 = f4;
                mobVar3.c((f5 + this.u) - mobVar3.c, tyaVar.a, 1.0f, i4, canvas2);
                canvas2 = canvas;
                tyaVar.c.c(f5 + this.u + hl.M(f6), tyaVar.a, 1.0f, -1, canvas2);
                i4 = i4;
                i10 = i11;
                f4 = f6;
            }
        }
        int i12 = i4;
        if (!this.p) {
            float B = ls2.B(this.C.c, hl.M(30.0f), 2.0f, f2);
            float f7 = this.A;
            float e2 = se4.e(this.C.c, hl.M(30.0f), 2.0f, f2);
            float f8 = this.A + this.B;
            RectF rectF3 = this.D;
            rectF3.set(B, f7, e2, f8);
            this.E.rewind();
            Path path = this.E;
            float f9 = this.B / 2.0f;
            path.addRoundRect(rectF3, f9, f9, Path.Direction.CW);
            int p12 = xrb.p1(0.13f, -16777216);
            Paint paint2 = this.F;
            paint2.setColor(p12);
            float a3 = this.H.a(0.075f);
            canvas2.scale(a3, a3, rectF3.centerX(), rectF3.centerY());
            canvas2.drawPath(this.E, paint2);
            canvas2.restore();
            nz4Var.setBounds(((int) rectF.right) - hl.M(46.67f), ((int) rectF.top) - hl.M(1.33f), hl.M(1.33f) + ((int) rectF.right), hl.M(46.67f) + ((int) rectF.top));
            nz4Var.y = i12;
            nz4Var.draw(canvas2);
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
        s3b s3bVar = this.G;
        s3bVar.g(rectF2);
        s3bVar.d();
        s3bVar.a(canvas, xrb.p1(0.7f, -1));
        this.C.c(rectF2.left + hl.M(15.0f), rectF2.centerY(), 1.0f, -1, canvas);
        canvas.restore();
        View view = this.b;
        if (view instanceof fl1) {
            ((fl1) view).V();
        } else {
            view.invalidate();
        }
    }

    public final float d() {
        return this.T.f;
    }

    public final boolean e(float r18, float r19, android.view.MotionEvent r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uya.e(float, float, android.view.MotionEvent):boolean");
    }

    public final void f(defpackage.a77 r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uya.f(a77, boolean):void");
    }

    public final void g(a77 a77Var, TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        long B0;
        mob mobVar;
        float f;
        mob mobVar2;
        int i;
        float f2;
        int M;
        TLObject b2;
        int i2;
        float f3 = this.O;
        boolean O3 = a77Var.O3();
        boolean z = !tL_messageActionStarGiftUnique.upgrade;
        int i3 = this.a;
        if (z == O3) {
            B0 = wec.h(i3).e();
        } else {
            B0 = a77.B0(a77Var.k);
        }
        TLRPC.Peer peer = tL_messageActionStarGiftUnique.from_id;
        if (peer != null) {
            B0 = ig3.n(peer);
        }
        String s = ig3.s(B0);
        float M2 = hl.M(10.0f) + 0.0f + hl.M(110.0f) + hl.M(9.33f);
        int i4 = 0;
        if (this.p) {
            mobVar = new mob(tL_starGiftUnique.title, 14.0f, hl.o());
            this.r = mobVar;
        } else if (tL_messageActionStarGiftUnique.peer == null && !jfc.C(a77.B0(a77Var.k))) {
            if (a77.B0(a77Var.k) == wec.h(i3).e()) {
                if (tL_starGiftUnique.crafted) {
                    mobVar = new mob(xd6.M0(2131750414, null), 14.0f, hl.o());
                    this.r = mobVar;
                } else if (tL_messageActionStarGiftUnique.resale_amount != null) {
                    mobVar = new mob(xd6.M0(2131750401, null), 14.0f, hl.o());
                    this.r = mobVar;
                } else {
                    mobVar = new mob(xd6.M0(2131750379, null), 14.0f, hl.o());
                    this.r = mobVar;
                }
            } else {
                mob mobVar3 = new mob(xd6.a0(null, null, 2131749830, s), 14.0f, hl.o());
                this.r = mobVar3;
                mobVar = mobVar3;
            }
        } else {
            mobVar = new mob(xd6.M0(2131749829, null), 14.0f, hl.o());
            this.r = mobVar;
        }
        this.q = (mobVar.h() / 2.0f) + M2;
        float h = this.r.h() + M2 + hl.M(3.0f);
        if (this.p) {
            f = 2.0f;
            mobVar2 = new mob(xd6.H(',', "Gift2CollectionNumber", tL_starGiftUnique.num), 12.0f, hl.o());
            this.t = mobVar2;
            i = i3;
        } else {
            f = 2.0f;
            StringBuilder sb = new StringBuilder();
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            i = i3;
            mobVar2 = new mob(uv6.m(tL_starGiftUnique.num, ',', sb), 12.0f, null);
            this.t = mobVar2;
        }
        this.s = (mobVar2.h() / f) + h;
        float h2 = this.t.h() + h;
        if (this.p) {
            f2 = 14.0f;
        } else {
            f2 = 11.0f;
        }
        float M3 = h2 + hl.M(f2);
        ArrayList arrayList = this.w;
        arrayList.clear();
        this.u = 0.0f;
        this.v = 0.0f;
        TLRPC.TL_textWithEntities tL_textWithEntities = tL_messageActionStarGiftUnique.message;
        ay4 ay4Var = this.y;
        if (tL_textWithEntities != null) {
            TextPaint textPaint = ay4Var.c;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities.text);
            a77.b(spannableStringBuilder, tL_textWithEntities.entities, false, false, false, false, 0);
            Spannable A5 = a77.A5(bw3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0), tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
            if (tL_messageActionStarGiftUnique.name_hidden) {
                b2 = null;
            } else if (tL_messageActionStarGiftUnique.from_id != null) {
                b2 = ef7.s1(i).b2(ig3.n(tL_messageActionStarGiftUnique.from_id));
            } else {
                b2 = ef7.s1(i).b2(a77Var.Z0());
            }
            this.z = true;
            ay4Var.c(b2);
            ay4Var.m = A5;
            ay4Var.s = -1;
            ay4Var.b(((int) f3) - hl.M(24.0f));
            if (!this.N) {
                StaticLayout staticLayout = ay4Var.n;
                if (staticLayout != null) {
                    i2 = staticLayout.getLineCount();
                } else {
                    i2 = 0;
                }
                if (i2 > 3) {
                    this.N = true;
                    StaticLayout staticLayout2 = ay4Var.n;
                    if (staticLayout2 != null) {
                        i4 = staticLayout2.getLineCount();
                    }
                    this.O = (int) ((Math.min(0.4f, (i4 - 3) * 0.1f) + 1.0f) * this.O);
                    g(a77Var, tL_messageActionStarGiftUnique, tL_starGiftUnique);
                    return;
                }
            }
            float M4 = M3 + hl.M(4.0f);
            this.x = M4;
            M3 = M4 + ay4Var.u + hl.M(3.0f);
        } else {
            this.z = false;
            ay4Var.c(null);
            ay4Var.m = null;
            ay4Var.s = -1;
            if (this.m != null) {
                if (!arrayList.isEmpty()) {
                    M3 += hl.M(6.0f);
                }
                tya tyaVar = new tya(M3, xd6.M0(2131750340, null), this.m.name);
                arrayList.add(tyaVar);
                float f4 = f3 * 0.5f;
                mob mobVar4 = tyaVar.b;
                mobVar4.p = f4;
                this.u = Math.max(this.u, mobVar4.c);
                mob mobVar5 = tyaVar.c;
                mobVar5.p = f4;
                this.v = Math.max(this.v, mobVar5.c);
                M3 += tyaVar.a();
            }
            if (this.k != null) {
                if (!arrayList.isEmpty()) {
                    M3 += hl.M(6.0f);
                }
                tya tyaVar2 = new tya(M3, xd6.M0(2131750341, null), this.k.name);
                arrayList.add(tyaVar2);
                float f5 = f3 * 0.5f;
                mob mobVar6 = tyaVar2.b;
                mobVar6.p = f5;
                this.u = Math.max(this.u, mobVar6.c);
                mob mobVar7 = tyaVar2.c;
                mobVar7.p = f5;
                this.v = Math.max(this.v, mobVar7.c);
                M3 = tyaVar2.a() + M3;
            }
            if (this.l != null) {
                if (!arrayList.isEmpty()) {
                    M3 += hl.M(6.0f);
                }
                tya tyaVar3 = new tya(M3, xd6.M0(2131750333, null), this.l.name);
                arrayList.add(tyaVar3);
                float f6 = f3 * 0.5f;
                mob mobVar8 = tyaVar3.b;
                mobVar8.p = f6;
                this.u = Math.max(this.u, mobVar8.c);
                mob mobVar9 = tyaVar3.c;
                mobVar9.p = f6;
                this.v = Math.max(this.v, mobVar9.c);
                M3 += tyaVar3.a();
            }
        }
        float M5 = M3 + hl.M(11.66f);
        if (!this.p) {
            this.A = M5;
            this.C = new mob(xd6.M0(2131749826, null), 14.0f, hl.o());
            float M6 = hl.M(30.0f);
            this.B = M6;
            M5 += M6;
            M = hl.M(11.0f);
        } else {
            M = hl.M(10.0f);
        }
        this.P = (int) (M5 + M);
    }

    public final void h(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, String str) {
        Spanned spanned;
        int i;
        float f = this.O;
        float M = hl.M(10.0f) + 0.0f + hl.M(110.0f) + hl.M(9.33f);
        int i2 = 0;
        TLObject tLObject = null;
        mob mobVar = new mob(xd6.a0(null, null, 2131749830, ig3.s(j)), 14.0f, hl.o());
        this.r = mobVar;
        this.q = (mobVar.h() / 2.0f) + M;
        float h = this.r.h() + M + hl.M(3.0f);
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        mob mobVar2 = new mob(uv6.m(tL_starGiftUnique.num, ',', sb), 12.0f, null);
        this.t = mobVar2;
        this.s = (mobVar2.h() / 2.0f) + h;
        float h2 = this.t.h() + h + hl.M(11.0f);
        this.w.clear();
        this.u = 0.0f;
        this.v = 0.0f;
        ay4 ay4Var = this.y;
        TextPaint textPaint = ay4Var.c;
        if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities.text);
            a77.b(spannableStringBuilder, tL_textWithEntities.entities, false, false, false, false, 0);
            spanned = a77.A5(bw3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0), tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
        } else {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(xd6.M0(2131749685, null));
            spannableStringBuilder2.setSpan(new ForegroundColorSpan(-1593835521), 0, spannableStringBuilder2.length(), 33);
            spanned = spannableStringBuilder2;
        }
        if (j != 0) {
            tLObject = ef7.s1(this.a).b2(j);
        }
        this.z = true;
        ay4Var.c(tLObject);
        ay4Var.m = spanned;
        ay4Var.s = -1;
        ay4Var.b(((int) f) - hl.M(24.0f));
        if (!this.N) {
            StaticLayout staticLayout = ay4Var.n;
            if (staticLayout != null) {
                i = staticLayout.getLineCount();
            } else {
                i = 0;
            }
            if (i > 3) {
                this.N = true;
                StaticLayout staticLayout2 = ay4Var.n;
                if (staticLayout2 != null) {
                    i2 = staticLayout2.getLineCount();
                }
                this.O = (int) ((Math.min(0.4f, (i2 - 3) * 0.1f) + 1.0f) * this.O);
                h(tL_starGiftUnique, j, tL_textWithEntities, str);
                return;
            }
        }
        float M2 = h2 + hl.M(4.0f);
        this.x = M2;
        float M3 = M2 + ay4Var.u + hl.M(3.0f) + hl.M(11.66f);
        this.A = M3;
        this.C = new mob(str, 14.0f, hl.o());
        float M4 = hl.M(30.0f);
        this.B = M4;
        this.P = (int) (M3 + M4 + hl.M(11.0f));
    }
}
