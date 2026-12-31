package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.RelativeSizeSpan;
import android.util.StateSet;
import android.view.MotionEvent;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
public final class h25 {
    public static final HashMap Y;
    public StaticLayout A;
    public TextPaint B;
    public TextPaint C;
    public TextPaint D;
    public TextPaint E;
    public TextPaint F;
    public Paint G;
    public TextPaint H;
    public Paint I;
    public Paint J;
    public Paint K;
    public Paint L;
    public RectF M;
    public RectF N;
    public Rect O;
    public Rect P;
    public int[] Q;
    public int R;
    public rq9 S;
    public z77 T;
    public boolean U;
    public ImageReceiver[] a;
    public nd0[] b;
    public final hc2 c;
    public ImageReceiver d;
    public CharSequence[] e;
    public iqb[] f;
    public float[] g;
    public boolean[] h;
    public Rect[] i;
    public boolean[] j;
    public int m;
    public float n;
    public String o;
    public int p;
    public int q;
    public int r;
    public int s;
    public Drawable t;
    public String u;
    public int v;
    public StaticLayout w;
    public StaticLayout x;
    public StaticLayout y;
    public StaticLayout z;
    public int k = 0;
    public int l = 0;
    public int V = -1;
    public boolean W = false;
    public boolean X = false;

    static {
        HashMap hashMap = new HashMap();
        Y = hashMap;
        c50.s(1, hashMap, "1⃣", 3, "2⃣");
        c50.s(6, hashMap, "3⃣", 12, "4⃣");
        hashMap.put(24, "5⃣");
    }

    public h25(hc2 hc2Var) {
        this.c = hc2Var;
    }

    public final boolean a(MotionEvent motionEvent) {
        z77 z77Var = this.T;
        if (z77Var != null && z77Var.I3()) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            if (motionEvent.getAction() == 0) {
                int i = 0;
                while (true) {
                    Rect[] rectArr = this.i;
                    if (i < rectArr.length) {
                        if (rectArr[i].contains(x, y)) {
                            this.V = i;
                            this.S.setHotspot(x, y);
                            this.W = true;
                            c(true);
                            return true;
                        }
                        i++;
                    } else if (this.P.contains(x, y)) {
                        this.X = true;
                        return true;
                    }
                }
            } else if (motionEvent.getAction() == 1) {
                if (this.W) {
                    hc2 hc2Var = this.c;
                    if (hc2Var.getDelegate() != null) {
                        hc2Var.getDelegate().f0(hc2Var, this.V);
                    }
                    hc2Var.playSoundEffect(0);
                    c(false);
                    this.W = false;
                }
                if (this.X) {
                    this.X = false;
                    z77 z77Var2 = this.T;
                    if (z77Var2 != null && z77Var2.k != null) {
                        fp0.e(z77Var2, new af2(z77Var2, (byte) 5), new un0((byte) 1));
                        return false;
                    }
                }
            } else if (motionEvent.getAction() != 2 && motionEvent.getAction() == 3) {
                if (this.W) {
                    c(false);
                }
                this.W = false;
                this.X = false;
            }
        }
        return false;
    }

    public final void b(Canvas canvas, int i, int i2, wue wueVar) {
        float f;
        TextPaint textPaint;
        float f2;
        float f3;
        float f4;
        wf7 g;
        int u0;
        int i3;
        Canvas canvas2 = canvas;
        z77 z77Var = this.T;
        if (z77Var != null && z77Var.I3()) {
            rq9 rq9Var = this.S;
            hc2 hc2Var = this.c;
            int i4 = 0;
            if (rq9Var == null) {
                int v0 = ave.v0(null, ave.c6, false);
                this.R = v0;
                rq9 W = ave.W(v0, 12, 12);
                this.S = W;
                W.setCallback(hc2Var);
            }
            this.E.setColor(ave.i2.getColor());
            this.F.setColor(ave.q1(0.45f, ave.i2.getColor()));
            this.G.setColor(ave.q1(0.15f, ave.i2.getColor()));
            this.H.setColor(ave.i2.getColor());
            boolean c4 = this.T.c4();
            TextPaint textPaint2 = this.D;
            if (c4) {
                int i5 = ave.Ib;
                textPaint2.setColor(ave.u0(i5, wueVar));
                this.I.setColor(ave.u0(i5, wueVar));
                this.J.setColor(ave.u0(ave.Lb, wueVar));
            } else {
                int i6 = ave.vd;
                textPaint2.setColor(ave.u0(i6, wueVar));
                this.I.setColor(ave.u0(i6, wueVar));
                this.J.setColor(ave.u0(ave.Fd, wueVar));
            }
            if (this.U) {
                this.I.setColor(ave.u0(ave.Ok, wueVar));
            }
            canvas2.save();
            int M = i2 - pm.M(4.0f);
            canvas2.translate(M, i);
            this.P.set(M, i, this.l + M, this.k + i);
            canvas2.saveLayer(0.0f, 0.0f, this.l, this.k, this.K, 31);
            this.d.g(canvas2);
            float f5 = this.l / 2.0f;
            float M2 = pm.M(106.0f);
            int M3 = pm.M(12.0f) + this.O.width();
            int M4 = pm.M(10.0f) + this.O.height();
            this.M.set(f5 - ((pm.M(2.0f) + M3) / 2.0f), M2 - ((pm.M(2.0f) + M4) / 2.0f), ((pm.M(2.0f) + M3) / 2.0f) + f5, ((pm.M(2.0f) + M4) / 2.0f) + M2);
            canvas2.drawRoundRect(this.M, pm.M(11.0f), pm.M(11.0f), this.L);
            float f6 = M3 / 2.0f;
            float f7 = M4 / 2.0f;
            this.M.set(f5 - f6, M2 - f7, f5 + f6, M2 + f7);
            canvas2.drawRoundRect(this.M, pm.M(10.0f), pm.M(10.0f), this.I);
            Drawable drawable = this.t;
            if (drawable != null) {
                drawable.setBounds(pm.M(5.0f) + ((int) this.M.left), ((int) this.M.centerY()) - pm.M(6.96f), pm.M(21.24f) + ((int) this.M.left), pm.M(6.96f) + ((int) this.M.centerY()));
                this.t.draw(canvas2);
            }
            String str = this.u;
            float centerX = this.M.centerX();
            if (this.U) {
                f = 8.0f;
            } else {
                f = 0.0f;
            }
            float M5 = centerX + pm.M(f);
            float centerY = this.M.centerY() + pm.M(4.0f);
            if (this.U) {
                textPaint = this.C;
            } else {
                textPaint = this.B;
            }
            canvas2.drawText(str, M5, centerY, textPaint);
            canvas2.restore();
            canvas2.translate(0.0f, pm.M(128.0f));
            int M6 = pm.M(128.0f) + i;
            canvas2.save();
            canvas2.translate(this.v / 2.0f, 0.0f);
            this.w.draw(canvas2);
            canvas2.translate(0.0f, this.p);
            float f8 = 6.0f;
            if (this.x != null) {
                canvas2.restore();
                canvas2.save();
                float M7 = (this.p + this.m) - pm.M(6.0f);
                float f9 = this.l / 2.0f;
                canvas2.drawText(this.o, f9, M7, this.F);
                f2 = 16.0f;
                canvas2.drawLine(pm.M(17.0f), M7 - pm.M(4.0f), (f9 - (this.n / 2.0f)) - pm.M(6.0f), M7 - pm.M(4.0f), this.G);
                canvas2 = canvas;
                canvas2.drawLine(pm.M(6.0f) + (this.n / 2.0f) + f9, M7 - pm.M(4.0f), this.l - pm.M(16.0f), M7 - pm.M(4.0f), this.G);
                canvas2.translate((this.l - this.x.getWidth()) / 2.0f, this.p);
                this.x.draw(canvas2);
                canvas2.restore();
                canvas2.save();
                canvas2.translate(this.v / 2.0f, this.m + this.p);
            } else {
                f2 = 16.0f;
            }
            this.y.draw(canvas2);
            canvas2.restore();
            canvas2.translate(0.0f, pm.M(6.0f) + this.q);
            int v = dd8.v(6.0f, this.q, M6);
            int i7 = 0;
            int i8 = 0;
            while (true) {
                boolean[] zArr = this.j;
                if (i7 >= zArr.length) {
                    break;
                } else if (zArr[i7]) {
                    canvas2.save();
                    int i9 = i7;
                    float f10 = 0.0f;
                    while (true) {
                        f4 = f8;
                        f10 += this.g[i9] + pm.M(40.0f);
                        i9++;
                        boolean[] zArr2 = this.j;
                        if (i9 >= zArr2.length || this.h[i9] || !zArr2[i9]) {
                            break;
                        }
                        f8 = f4;
                    }
                    float f11 = f5 - (f10 / 2.0f);
                    canvas2.translate(f11, 0.0f);
                    int i10 = ((int) f11) + M;
                    int i11 = i7;
                    while (true) {
                        iqb iqbVar = this.f[i11];
                        if (this.T.c4()) {
                            u0 = ave.u0(ave.Ib, wueVar);
                        } else {
                            int F = gd2.F(iqbVar);
                            if (F < 7) {
                                u0 = ave.u0(ave.l8[F], wueVar);
                            } else {
                                a01 a01Var = gg7.w1(zhf.w0).K3;
                                if (a01Var == null) {
                                    g = null;
                                } else {
                                    g = a01Var.g(F);
                                }
                                if (g != null) {
                                    u0 = g.e(i4, wueVar);
                                } else {
                                    u0 = ave.u0(ave.l8[i4], wueVar);
                                }
                            }
                        }
                        int i12 = this.V;
                        if (i12 >= 0 && i12 == i11) {
                            i3 = u0;
                        } else {
                            i3 = i8;
                        }
                        this.D.setColor(u0);
                        this.J.setColor(u0);
                        this.J.setAlpha(25);
                        this.a[i11].g(canvas2);
                        CharSequence charSequence = this.e[i11];
                        int i13 = i10;
                        canvas2.drawText(charSequence, 0, charSequence.length(), pm.M(30.0f), pm.M(f2), this.D);
                        this.N.set(0.0f, 0.0f, this.g[i11] + pm.M(40.0f), pm.M(24.0f));
                        canvas2.drawRoundRect(this.N, pm.M(12.0f), pm.M(12.0f), this.J);
                        float f12 = i13;
                        this.i[i11].set(i13, v, (int) (this.N.width() + f12), pm.M(24.0f) + v);
                        canvas2.translate(this.N.width() + pm.M(f4), 0.0f);
                        i10 = (int) (this.N.width() + pm.M(f4) + f12);
                        i11++;
                        boolean[] zArr3 = this.j;
                        if (i11 >= zArr3.length || this.h[i11] || !zArr3[i11]) {
                            break;
                        }
                        i8 = i3;
                        i4 = 0;
                    }
                    canvas2.restore();
                    canvas2.translate(0.0f, pm.M(30.0f));
                    v += pm.M(30.0f);
                    i7 = i11;
                    i8 = i3;
                    i4 = 0;
                    f8 = f4;
                } else {
                    i7++;
                    i4 = 0;
                }
            }
            float f13 = f8;
            if (this.A != null) {
                canvas2.save();
                canvas2.translate((this.l - this.A.getWidth()) / 2.0f, pm.M(4.0f));
                this.A.draw(canvas2);
                canvas2.restore();
                canvas2.translate(0.0f, this.s);
            }
            canvas2.translate(0.0f, pm.M(f13));
            canvas2.save();
            canvas2.translate(this.v / 2.0f, 0.0f);
            this.z.draw(canvas2);
            canvas2.restore();
            canvas2.restore();
            if (this.V >= 0) {
                if (ave.I.o()) {
                    f3 = 0.12f;
                } else {
                    f3 = 0.1f;
                }
                int q1 = ave.q1(f3, i8);
                if (this.R != q1) {
                    rq9 rq9Var2 = this.S;
                    this.R = q1;
                    ave.G1(rq9Var2, q1, true);
                }
                this.S.setBounds(this.i[this.V]);
                this.S.setCallback(hc2Var);
            }
        }
    }

    public final void c(boolean z) {
        rq9 rq9Var;
        z77 z77Var = this.T;
        if (z77Var != null && z77Var.I3() && (rq9Var = this.S) != null) {
            hc2 hc2Var = this.c;
            if (z) {
                rq9Var.setCallback(new yo(this, (byte) 5));
                this.S.setState(this.Q);
                hc2Var.invalidate();
                return;
            }
            rq9Var.setState(StateSet.NOTHING);
            hc2Var.invalidate();
        }
    }

    public final void d(int i, int i2, z77 z77Var) {
        float f;
        boolean z;
        float f2;
        TLRPC.Document document;
        boolean z2;
        String str;
        boolean z3;
        int M;
        bnc bncVar;
        String str2;
        StaticLayout staticLayout;
        StaticLayout staticLayout2;
        StaticLayout staticLayout3;
        int i3;
        String str3;
        boolean z4;
        String str4;
        this.T = null;
        this.w = null;
        this.x = null;
        this.y = null;
        this.z = null;
        this.A = null;
        boolean z5 = false;
        this.k = 0;
        this.l = 0;
        this.m = 0;
        this.n = 0.0f;
        if (z77Var.I3()) {
            this.T = z77Var;
            float f3 = 12.0f;
            boolean z6 = true;
            if (this.B == null) {
                this.B = new TextPaint(1);
                this.C = new TextPaint(1);
                this.D = new TextPaint(1);
                this.E = new TextPaint(1);
                this.F = new TextPaint(1);
                this.G = new Paint(1);
                this.H = new TextPaint(1);
                this.I = new Paint(1);
                this.J = new Paint(1);
                this.K = new Paint();
                this.L = new Paint();
                this.M = new RectF();
                this.N = new RectF();
                this.O = new Rect();
                this.P = new Rect();
                this.Q = new int[]{16842910, 16842919};
                this.e = new CharSequence[10];
                this.f = new iqb[10];
                this.g = new float[10];
                this.h = new boolean[10];
                this.i = new Rect[10];
                ImageReceiver imageReceiver = new ImageReceiver(this.c);
                this.d = imageReceiver;
                imageReceiver.C1 = true;
                Paint paint = this.L;
                PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
                paint.setXfermode(new PorterDuffXfermode(mode));
                this.B.setTypeface(pm.o());
                this.B.setXfermode(new PorterDuffXfermode(mode));
                this.B.setTextSize(pm.M(12.0f));
                TextPaint textPaint = this.B;
                Paint.Align align = Paint.Align.CENTER;
                textPaint.setTextAlign(align);
                this.C.setTypeface(pm.o());
                this.C.setTextSize(pm.M(12.0f));
                this.C.setTextAlign(align);
                this.C.setColor(-1);
                this.D.setTypeface(pm.o());
                this.D.setTextSize(pm.M(13.0f));
                this.H.setTextSize(pm.M(13.0f));
                this.E.setTextSize(pm.M(14.0f));
                this.F.setTextSize(pm.M(14.0f));
                this.F.setTextAlign(align);
            }
            float f4 = 18.0f;
            if (this.a == null) {
                this.a = new ImageReceiver[10];
                this.b = new nd0[10];
                this.j = new boolean[10];
                int i4 = 0;
                while (true) {
                    ImageReceiver[] imageReceiverArr = this.a;
                    if (i4 >= imageReceiverArr.length) {
                        break;
                    }
                    imageReceiverArr[i4] = new ImageReceiver(this.c);
                    ImageReceiver imageReceiver2 = this.a[i4];
                    imageReceiver2.C1 = true;
                    imageReceiver2.o0(pm.M(12.0f));
                    this.b[i4] = new nd0((wue) null);
                    this.b[i4].s(pm.M(18.0f));
                    this.i[i4] = new Rect();
                    i4++;
                }
            }
            agc agcVar = (agc) z77Var.k.media;
            String str5 = zhf.h(zhf.w0).f0;
            int i5 = zhf.w0;
            if (str5 == null) {
                cw6.e0(i5).C();
                f = 12.0f;
                z = true;
                f2 = 18.0f;
            } else {
                dpd r0 = cw6.e0(i5).r0(str5);
                if (r0 == null) {
                    r0 = cw6.e0(zhf.w0).p0(str5);
                }
                if (r0 != null) {
                    String str6 = (String) Y.get(Integer.valueOf(agcVar.months));
                    ArrayList<qzc> arrayList = r0.packs;
                    int size = arrayList.size();
                    document = null;
                    int i6 = 0;
                    while (true) {
                        if (i6 < size) {
                            qzc qzcVar = arrayList.get(i6);
                            i6++;
                            qzc qzcVar2 = qzcVar;
                            f = f3;
                            if (Objects.equals(qzcVar2.emoticon, str6)) {
                                ArrayList<Long> arrayList2 = qzcVar2.documents;
                                int size2 = arrayList2.size();
                                f2 = f4;
                                int i7 = z5;
                                while (true) {
                                    if (i7 < size2) {
                                        Long l = arrayList2.get(i7);
                                        int i8 = i7 + 1;
                                        long longValue = l.longValue();
                                        ArrayList<TLRPC.Document> arrayList3 = r0.documents;
                                        int size3 = arrayList3.size();
                                        z = z6;
                                        int i9 = z5;
                                        while (true) {
                                            if (i9 < size3) {
                                                TLRPC.Document document2 = arrayList3.get(i9);
                                                int i10 = i9 + 1;
                                                TLRPC.Document document3 = document2;
                                                ArrayList<TLRPC.Document> arrayList4 = arrayList3;
                                                str = str6;
                                                if (document3.id == longValue) {
                                                    document = document3;
                                                    break;
                                                }
                                                str6 = str;
                                                arrayList3 = arrayList4;
                                                i9 = i10;
                                            } else {
                                                str = str6;
                                                break;
                                            }
                                        }
                                        if (document != null) {
                                            break;
                                        }
                                        z6 = z;
                                        str6 = str;
                                        z5 = false;
                                        i7 = i8;
                                    } else {
                                        str = str6;
                                        z = z6;
                                        break;
                                    }
                                }
                            } else {
                                str = str6;
                                z = z6;
                                f2 = f4;
                            }
                            if (document != null) {
                                break;
                            }
                            f3 = f;
                            f4 = f2;
                            z6 = z;
                            str6 = str;
                            z5 = false;
                        } else {
                            f = f3;
                            z = z6;
                            f2 = f4;
                            break;
                        }
                    }
                    if (document == null && !r0.documents.isEmpty()) {
                        z5 = false;
                        document = r0.documents.get(0);
                    } else {
                        z5 = false;
                    }
                } else {
                    f = 12.0f;
                    z = true;
                    f2 = 18.0f;
                    document = null;
                }
                if (document != null) {
                    ijb d = lr3.d(document.thumbs, ave.W6, 0.2f, z5);
                    if (d != null) {
                        d.d = 512;
                        d.e = 512;
                    }
                    this.d.b0(tq5.c(document), "160_160_firstframe", d, "tgs", r0, 1);
                } else {
                    dpd dpdVar = r0;
                    cw6 e0 = cw6.e0(zhf.w0);
                    if (dpdVar == null) {
                        z2 = z;
                    } else {
                        z2 = false;
                    }
                    e0.f1(str5, false, z2);
                }
            }
            agc agcVar2 = (agc) z77Var.k.media;
            if ((agcVar2.flags & 32) != 0) {
                z3 = z;
            } else {
                z3 = false;
            }
            this.U = z3;
            int size4 = agcVar2.channels.size();
            ImageReceiver[] imageReceiverArr2 = this.a;
            if (imageReceiverArr2.length < size4) {
                int length = imageReceiverArr2.length;
                this.a = (ImageReceiver[]) Arrays.copyOf(imageReceiverArr2, size4);
                this.b = (nd0[]) Arrays.copyOf(this.b, size4);
                this.j = Arrays.copyOf(this.j, size4);
                this.e = (CharSequence[]) Arrays.copyOf(this.e, size4);
                this.g = Arrays.copyOf(this.g, size4);
                this.h = Arrays.copyOf(this.h, size4);
                this.i = (Rect[]) Arrays.copyOf(this.i, size4);
                this.f = (iqb[]) Arrays.copyOf(this.f, size4);
                int i11 = length - 1;
                while (i11 < size4) {
                    this.a[i11] = new ImageReceiver(this.c);
                    ImageReceiver imageReceiver3 = this.a[i11];
                    imageReceiver3.C1 = z;
                    imageReceiver3.o0(pm.M(f));
                    this.b[i11] = new nd0((wue) null);
                    this.b[i11].s(pm.M(f2));
                    this.i[i11] = new Rect();
                    i11++;
                    z = true;
                }
            }
            int M2 = pm.M(148.0f);
            if (pm.S1()) {
                M = pm.S0() - pm.M(80.0f);
            } else {
                M = i - pm.M(80.0f);
            }
            int i12 = M;
            gg7 w1 = gg7.w1(zhf.w0);
            boolean z32 = z77.z3(z77Var.k);
            fac facVar = z77Var.k;
            if (z32) {
                bncVar = facVar.fwd_from.from_id;
            } else {
                bncVar = facVar.peer_id;
            }
            boolean V = gd2.V(w1.O0(Long.valueOf(-z77.G1(bncVar))));
            SpannableStringBuilder X2 = pm.X2(rf6.M0(2131753348, null));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(X2);
            spannableStringBuilder.setSpan(new RelativeSizeSpan(1.05f), 0, X2.length(), 33);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            if (this.U) {
                spannableStringBuilder2.append((CharSequence) pm.X2(rf6.H(',', "BoostingStarsGiveawayMsgInfoPlural1", (int) agcVar2.stars)));
                spannableStringBuilder2.append((CharSequence) "\n");
                spannableStringBuilder2.append((CharSequence) pm.X2(rf6.G(agcVar2.quantity, "BoostingStarsGiveawayMsgInfoPlural2", new Object[0])));
            } else {
                spannableStringBuilder2.append((CharSequence) pm.X2(rf6.H(',', "BoostingGiveawayMsgInfoPlural1", agcVar2.quantity)));
                spannableStringBuilder2.append((CharSequence) "\n");
                spannableStringBuilder2.append((CharSequence) pm.X2(rf6.G(agcVar2.quantity, "BoostingGiveawayMsgInfoPlural2", rf6.G(agcVar2.months, "BoldMonths", new Object[0]))));
            }
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
            spannableStringBuilder3.append((CharSequence) spannableStringBuilder2);
            spannableStringBuilder3.append((CharSequence) "\n\n");
            spannableStringBuilder3.setSpan(new RelativeSizeSpan(0.4f), spannableStringBuilder3.length() - 1, spannableStringBuilder3.length(), 33);
            SpannableStringBuilder X22 = pm.X2(rf6.M0(2131753365, "BoostingGiveawayMsgParticipants"));
            spannableStringBuilder3.append((CharSequence) X22);
            spannableStringBuilder3.setSpan(new RelativeSizeSpan(1.05f), spannableStringBuilder2.length() + 2, X22.length() + spannableStringBuilder2.length() + 2, 33);
            spannableStringBuilder3.append((CharSequence) "\n");
            if (agcVar2.only_new_subscribers) {
                if (V) {
                    str4 = "BoostingGiveawayMsgNewSubsPlural";
                } else {
                    str4 = "BoostingGiveawayMsgNewSubsGroupPlural";
                }
                spannableStringBuilder3.append((CharSequence) rf6.G(agcVar2.channels.size(), str4, new Object[0]));
            } else {
                if (V) {
                    str2 = "BoostingGiveawayMsgAllSubsPlural";
                } else {
                    str2 = "BoostingGiveawayMsgAllSubsGroupPlural";
                }
                spannableStringBuilder3.append((CharSequence) rf6.G(agcVar2.channels.size(), str2, new Object[0]));
            }
            SpannableStringBuilder X23 = pm.X2(rf6.M0(2131753123, "BoostingWinnersDate"));
            SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(X23);
            spannableStringBuilder4.setSpan(new RelativeSizeSpan(1.05f), 0, X23.length(), 33);
            Date date = new Date(agcVar2.until_date * 1000);
            String format = rf6.D0().r0().format(date);
            String format2 = rf6.D0().o0().format(date);
            spannableStringBuilder4.append((CharSequence) "\n");
            spannableStringBuilder4.append((CharSequence) rf6.a0("formatDateAtTime", null, 2131742092, format, format2));
            TextPaint textPaint2 = this.E;
            Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            this.w = o3b.c(spannableStringBuilder, textPaint2, i12, alignment, pm.M(2.0f), truncateAt, i12, 10, true);
            this.y = o3b.c(spannableStringBuilder3, this.E, i12, alignment, pm.M(2.0f), truncateAt, i12, 10, true);
            this.z = o3b.c(spannableStringBuilder4, this.E, i12, alignment, pm.M(3.0f), truncateAt, i12, 10, true);
            int i13 = 0;
            for (int i14 = 0; i14 < this.w.getLineCount(); i14++) {
                i13 = (int) Math.max(i13, Math.ceil(this.w.getLineWidth(i14)));
            }
            for (int i15 = 0; i15 < this.y.getLineCount(); i15++) {
                i13 = (int) Math.max(i13, Math.ceil(this.y.getLineWidth(i15)));
            }
            for (int i16 = 0; i16 < this.z.getLineCount(); i16++) {
                i13 = (int) Math.max(i13, Math.ceil(this.z.getLineWidth(i16)));
            }
            if (i13 < pm.M(180.0f)) {
                i13 = pm.M(180.0f);
            }
            int i17 = i13;
            String str7 = agcVar2.prize_description;
            if (str7 != null && !str7.isEmpty()) {
                StaticLayout c = o3b.c(wx3.m(pm.X2(rf6.G(agcVar2.quantity, "BoostingGiveawayMsgPrizes", agcVar2.prize_description)), this.H.getFontMetricsInt(), false, null, 0), this.E, i17, Layout.Alignment.ALIGN_CENTER, pm.M(2.0f), TextUtils.TruncateAt.END, i17, 20, true);
                this.x = c;
                this.m = pm.M(22.0f) + c.getLineBottom(c.getLineCount() - 1);
                String M0 = rf6.M0(2131753361, null);
                this.o = M0;
                this.n = this.F.measureText(M0, 0, M0.length());
            }
            if (agcVar2.countries_iso2.size() > 0) {
                ArrayList arrayList5 = new ArrayList();
                ArrayList<String> arrayList6 = agcVar2.countries_iso2;
                int size5 = arrayList6.size();
                int i18 = 0;
                while (i18 < size5) {
                    String str8 = arrayList6.get(i18);
                    i18++;
                    String str9 = str8;
                    String displayCountry = new Locale("", str9).getDisplayCountry(Locale.getDefault());
                    String E0 = rf6.E0(str9);
                    SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder();
                    if (E0 != null) {
                        spannableStringBuilder5.append((CharSequence) E0).append((CharSequence) " ");
                    }
                    spannableStringBuilder5.append((CharSequence) displayCountry);
                    arrayList5.add(spannableStringBuilder5);
                }
                if (!arrayList5.isEmpty()) {
                    this.A = o3b.c(wx3.m(pm.X2(rf6.a0("BoostingGiveAwayFromCountries", null, 2131753448, TextUtils.join(", ", arrayList5))), this.H.getFontMetricsInt(), false, null, 0), this.H, i17, Layout.Alignment.ALIGN_CENTER, 0.0f, TextUtils.TruncateAt.END, i17, 10, true);
                }
            }
            int max = Math.max(i2, Math.min(pm.M(38.0f) + i17, i12));
            this.v = max - i12;
            float f5 = max;
            float f6 = M2;
            float f7 = f6 / 2.0f;
            this.d.g0((f5 / 2.0f) - f7, pm.M(42.0f) - f7, f6, f6);
            int M3 = pm.M(5.0f) + this.w.getLineBottom(staticLayout.getLineCount() - 1);
            this.p = M3;
            this.q = this.y.getLineBottom(staticLayout2.getLineCount() - 1) + M3 + this.m;
            this.r = this.z.getLineBottom(staticLayout3.getLineCount() - 1);
            StaticLayout staticLayout4 = this.A;
            if (staticLayout4 != null) {
                i3 = staticLayout4.getLineBottom(staticLayout4.getLineCount() - 1) + pm.M(f);
            } else {
                i3 = 0;
            }
            this.s = i3;
            int i19 = this.k + this.q + i3 + this.r;
            this.k = i19;
            this.k = pm.M(128.0f) + i19;
            this.l = max;
            if (this.U) {
                if (this.t == null) {
                    this.t = c50.e(a.b, 2131231130);
                }
                str3 = rf6.E((int) agcVar2.stars, ',');
                this.u = str3;
            } else {
                this.t = null;
                str3 = "x" + agcVar2.quantity;
                this.u = str3;
            }
            this.B.getTextBounds(str3, 0, str3.length(), this.O);
            if (agcVar2.stars != 0) {
                Rect rect = this.O;
                rect.right = pm.M(20.0f) + rect.right;
            }
            Arrays.fill(this.j, false);
            this.k = pm.M(30.0f) + this.k;
            ArrayList arrayList7 = new ArrayList(agcVar2.channels.size());
            ArrayList<Long> arrayList8 = agcVar2.channels;
            int size6 = arrayList8.size();
            int i20 = 0;
            while (i20 < size6) {
                Long l2 = arrayList8.get(i20);
                i20++;
                Long l3 = l2;
                if (gg7.w1(zhf.w0).O0(l3) != null) {
                    arrayList7.add(l3);
                }
            }
            float f8 = 0.0f;
            for (int i21 = 0; i21 < arrayList7.size(); i21++) {
                Long l4 = (Long) arrayList7.get(i21);
                long longValue2 = l4.longValue();
                iqb O0 = gg7.w1(zhf.w0).O0(l4);
                if (O0 != null) {
                    this.j[i21] = true;
                    this.f[i21] = O0;
                    this.e[i21] = TextUtils.ellipsize(wx3.m(O0.title, this.D.getFontMetricsInt(), false, null, 0), this.D, 0.8f * f5, TextUtils.TruncateAt.END);
                    float[] fArr = this.g;
                    TextPaint textPaint3 = this.D;
                    CharSequence charSequence = this.e[i21];
                    fArr[i21] = textPaint3.measureText(charSequence, 0, charSequence.length());
                    float M4 = this.g[i21] + pm.M(40.0f);
                    f8 += M4;
                    boolean[] zArr = this.h;
                    if (i21 > 0) {
                        if (f8 > 0.9f * f5) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        zArr[i21] = z4;
                        if (z4) {
                            this.k = pm.M(30.0f) + this.k;
                            f8 = M4;
                        }
                    } else {
                        zArr[i21] = false;
                    }
                    this.b[i21].o(O0);
                    this.a[i21].S(O0, this.b[i21], null);
                    this.a[i21].g0(0.0f, 0.0f, pm.M(24.0f), pm.M(24.0f));
                } else {
                    this.f[i21] = null;
                    this.j[i21] = false;
                    this.e[i21] = "";
                    this.h[i21] = false;
                    this.g[i21] = pm.M(20.0f);
                    this.b[i21].j(longValue2, "", "", null);
                }
            }
        }
    }
}
