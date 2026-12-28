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
import android.text.style.ClickableSpan;
import android.text.style.RelativeSizeSpan;
import android.util.StateSet;
import android.view.MotionEvent;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
public final class c55 {
    public TextPaint A;
    public Paint B;
    public Paint C;
    public Paint D;
    public Paint E;
    public RectF F;
    public RectF G;
    public Rect H;
    public Rect I;
    public int[] J;
    public int K;
    public wu9 L;
    public xa7 M;
    public boolean N;
    public SpannableStringBuilder R;
    public int S;
    public int T;
    public hd6 U;
    public ImageReceiver[] a;
    public sd0[] b;
    public final od2 c;
    public ImageReceiver d;
    public pa9 e;
    public CharSequence[] f;
    public qzc[] g;
    public float[] h;
    public boolean[] i;
    public Rect[] j;
    public boolean[] k;
    public int n;
    public int o;
    public Drawable p;
    public String q;
    public int r;
    public StaticLayout s;
    public StaticLayout t;
    public StaticLayout u;
    public TextPaint v;
    public TextPaint w;
    public TextPaint x;
    public TextPaint y;
    public TextPaint z;
    public int l = 0;
    public int m = 0;
    public int O = -1;
    public boolean P = false;
    public boolean Q = false;

    public c55(od2 od2Var) {
        this.c = od2Var;
    }

    public final boolean a(MotionEvent motionEvent) {
        StaticLayout staticLayout;
        int i;
        xa7 xa7Var = this.M;
        if (xa7Var != null && xa7Var.J3()) {
            hd6 hd6Var = this.U;
            od2 od2Var = this.c;
            if (hd6Var == null) {
                this.U = new hd6(od2Var);
            }
            int action = motionEvent.getAction();
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            if ((action == 1 || action == 0) && this.R != null && (staticLayout = this.t) != null && (i = y - this.S) > 0) {
                int offsetForHorizontal = this.t.getOffsetForHorizontal(staticLayout.getLineForVertical(i - nm.M(10.0f)), x - this.T);
                ClickableSpan[] clickableSpanArr = (ClickableSpan[]) this.R.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                if (clickableSpanArr.length != 0) {
                    if (action == 1) {
                        this.U.e(true);
                        clickableSpanArr[0].onClick(od2Var);
                        return true;
                    }
                    ld6 ld6Var = new ld6(clickableSpanArr[0], null, x, y, 0);
                    this.U.a(ld6Var, null);
                    try {
                        int spanStart = this.R.getSpanStart(clickableSpanArr[0]);
                        ad6 b = ld6Var.b();
                        b.e(this.t, spanStart, this.T, this.S);
                        this.t.getSelectionPath(spanStart, this.R.getSpanEnd(clickableSpanArr[0]), b);
                        return true;
                    } catch (Exception e) {
                        tg4.g(e, true);
                        return true;
                    }
                }
                this.U.e(true);
                od2Var.invalidate();
            }
            if (action == 0) {
                int i2 = 0;
                while (true) {
                    Rect[] rectArr = this.j;
                    if (i2 < rectArr.length) {
                        if (rectArr[i2].contains(x, y)) {
                            this.O = i2;
                            this.L.setHotspot(x, y);
                            this.P = true;
                            c(true);
                            return true;
                        }
                        i2++;
                    } else if (this.I.contains(x, y)) {
                        this.Q = true;
                        return true;
                    }
                }
            } else if (action == 1) {
                if (this.P) {
                    if (od2Var.getDelegate() != null) {
                        od2Var.getDelegate().f0(od2Var, this.O);
                    }
                    od2Var.playSoundEffect(0);
                    c(false);
                    this.P = false;
                }
                if (this.Q) {
                    this.Q = false;
                    xa7 xa7Var2 = this.M;
                    if (xa7Var2 != null && xa7Var2.k != null) {
                        mp0.e(xa7Var2, new mg2(xa7Var2, (byte) 5), new ao0((byte) 1));
                        return false;
                    }
                }
            } else if (action != 2 && action == 3) {
                this.U.e(true);
                if (this.P) {
                    c(false);
                }
                this.P = false;
                this.Q = false;
            }
        }
        return false;
    }

    public final void b(Canvas canvas, int i, int i2, wie wieVar) {
        float f;
        TextPaint textPaint;
        float f2;
        boolean[] zArr;
        xi7 g;
        int u0;
        int i3;
        float f3;
        xa7 xa7Var = this.M;
        if (xa7Var != null && xa7Var.J3()) {
            wu9 wu9Var = this.L;
            od2 od2Var = this.c;
            if (wu9Var == null) {
                int v0 = aje.v0(null, aje.c6, false);
                this.K = v0;
                wu9 W = aje.W(v0, 12, 12);
                this.L = W;
                W.setCallback(od2Var);
            }
            this.y.setColor(aje.i2.getColor());
            this.z.setColor(aje.v0(null, aje.k5, false));
            this.A.setColor(aje.i2.getColor());
            boolean b4 = this.M.b4();
            TextPaint textPaint2 = this.x;
            if (b4) {
                int i4 = aje.Ib;
                textPaint2.setColor(aje.u0(i4, wieVar));
                this.B.setColor(aje.u0(i4, wieVar));
                this.C.setColor(aje.u0(aje.Lb, wieVar));
            } else {
                int i5 = aje.vd;
                textPaint2.setColor(aje.u0(i5, wieVar));
                this.B.setColor(aje.u0(i5, wieVar));
                this.C.setColor(aje.u0(aje.Fd, wieVar));
            }
            if (this.N) {
                this.B.setColor(aje.u0(aje.Ok, wieVar));
            }
            canvas.save();
            int M = i2 - nm.M(4.0f);
            float f4 = M;
            canvas.translate(f4, i);
            this.I.set(M, i, this.m + M, this.l + i);
            canvas.saveLayer(0.0f, 0.0f, this.m, this.l, this.D, 31);
            this.d.g(canvas);
            float f5 = this.m / 2.0f;
            float M2 = nm.M(106.0f);
            int M3 = nm.M(12.0f) + this.H.width();
            int M4 = nm.M(10.0f) + this.H.height();
            this.F.set(f5 - ((nm.M(2.0f) + M3) / 2.0f), M2 - ((nm.M(2.0f) + M4) / 2.0f), ((nm.M(2.0f) + M3) / 2.0f) + f5, ((nm.M(2.0f) + M4) / 2.0f) + M2);
            canvas.drawRoundRect(this.F, nm.M(11.0f), nm.M(11.0f), this.E);
            float f6 = M3 / 2.0f;
            float f7 = M4 / 2.0f;
            this.F.set(f5 - f6, M2 - f7, f5 + f6, M2 + f7);
            canvas.drawRoundRect(this.F, nm.M(10.0f), nm.M(10.0f), this.B);
            Drawable drawable = this.p;
            if (drawable != null) {
                drawable.setBounds(nm.M(5.0f) + ((int) this.F.left), ((int) this.F.centerY()) - nm.M(6.96f), nm.M(21.24f) + ((int) this.F.left), nm.M(6.96f) + ((int) this.F.centerY()));
                this.p.draw(canvas);
            }
            String str = this.q;
            float centerX = this.F.centerX();
            if (this.N) {
                f = 8.0f;
            } else {
                f = 0.0f;
            }
            float M5 = centerX + nm.M(f);
            float centerY = this.F.centerY() + nm.M(4.0f);
            if (this.N) {
                textPaint = this.w;
            } else {
                textPaint = this.v;
            }
            canvas.drawText(str, M5, centerY, textPaint);
            canvas.restore();
            canvas.translate(0.0f, nm.M(128.0f));
            int M6 = nm.M(128.0f) + i;
            this.S = this.n + M6;
            this.T = (int) ((this.r / 2.0f) + f4);
            canvas.save();
            canvas.translate(this.r / 2.0f, 0.0f);
            this.s.draw(canvas);
            canvas.translate(0.0f, this.n);
            this.t.draw(canvas);
            canvas.restore();
            float f8 = 6.0f;
            canvas.translate(0.0f, nm.M(6.0f) + this.o);
            int v = g59.v(6.0f, this.o, M6);
            int i6 = 0;
            int i7 = 0;
            while (true) {
                boolean[] zArr2 = this.k;
                if (i6 >= zArr2.length) {
                    break;
                } else if (zArr2[i6]) {
                    canvas.save();
                    int i8 = i6;
                    float f9 = 0.0f;
                    do {
                        f9 += this.h[i8] + nm.M(40.0f);
                        i8++;
                        zArr = this.k;
                        if (i8 >= zArr.length || this.i[i8]) {
                            break;
                        }
                    } while (zArr[i8]);
                    float f10 = f5 - (f9 / 2.0f);
                    canvas.translate(f10, 0.0f);
                    int i9 = ((int) f10) + M;
                    int i10 = i6;
                    while (true) {
                        qzc qzcVar = this.g[i10];
                        if (this.M.b4()) {
                            u0 = aje.u0(aje.Ib, wieVar);
                        } else {
                            int f11 = n6f.f(qzcVar);
                            if (f11 < 7) {
                                u0 = aje.u0(aje.l8[f11], wieVar);
                            } else {
                                l01 l01Var = gj7.w1(b6f.w0).K3;
                                if (l01Var == null) {
                                    g = null;
                                } else {
                                    g = l01Var.g(f11);
                                }
                                if (g != null) {
                                    u0 = g.f();
                                } else {
                                    u0 = aje.u0(aje.l8[0], wieVar);
                                }
                            }
                        }
                        int i11 = this.O;
                        if (i11 >= 0 && i11 == i10) {
                            i3 = u0;
                        } else {
                            i3 = i7;
                        }
                        this.x.setColor(u0);
                        this.C.setColor(u0);
                        this.C.setAlpha(25);
                        this.a[i10].g(canvas);
                        CharSequence charSequence = this.f[i10];
                        int i12 = i9;
                        f3 = f8;
                        canvas.drawText(charSequence, 0, charSequence.length(), nm.M(30.0f), nm.M(16.0f), this.x);
                        this.G.set(0.0f, 0.0f, this.h[i10] + nm.M(40.0f), nm.M(24.0f));
                        canvas.drawRoundRect(this.G, nm.M(12.0f), nm.M(12.0f), this.C);
                        float f12 = i12;
                        this.j[i10].set(i12, v, (int) (this.G.width() + f12), nm.M(24.0f) + v);
                        canvas.translate(this.G.width() + nm.M(f3), 0.0f);
                        i9 = (int) (this.G.width() + nm.M(f3) + f12);
                        i10++;
                        boolean[] zArr3 = this.k;
                        if (i10 >= zArr3.length || this.i[i10] || !zArr3[i10]) {
                            break;
                        }
                        f8 = f3;
                        i7 = i3;
                    }
                    canvas.restore();
                    canvas.translate(0.0f, nm.M(30.0f));
                    v += nm.M(30.0f);
                    f8 = f3;
                    i6 = i10;
                    i7 = i3;
                } else {
                    i6++;
                }
            }
            canvas.translate(0.0f, nm.M(f8));
            canvas.save();
            canvas.translate(this.r / 2.0f, 0.0f);
            this.u.draw(canvas);
            canvas.restore();
            canvas.restore();
            if (this.O >= 0) {
                if (aje.I.o()) {
                    f2 = 0.12f;
                } else {
                    f2 = 0.1f;
                }
                int q1 = aje.q1(f2, i7);
                if (this.K != q1) {
                    wu9 wu9Var2 = this.L;
                    this.K = q1;
                    aje.G1(wu9Var2, q1, true);
                }
                this.L.setBounds(this.j[this.O]);
                this.L.setCallback(od2Var);
            }
            hd6 hd6Var = this.U;
            if (hd6Var != null && hd6Var.g(canvas)) {
                od2Var.invalidate();
            }
        }
    }

    public final void c(boolean z) {
        xa7 xa7Var = this.M;
        if (xa7Var != null && xa7Var.J3() && this.L != null) {
            hd6 hd6Var = this.U;
            if (hd6Var != null) {
                hd6Var.e(true);
            }
            wu9 wu9Var = this.L;
            od2 od2Var = this.c;
            if (z) {
                wu9Var.setCallback(new wo(this, (byte) 6));
                this.L.setState(this.J);
                od2Var.invalidate();
                return;
            }
            wu9Var.setState(StateSet.NOTHING);
            od2Var.invalidate();
        }
    }

    public final void d(int i, xa7 xa7Var) {
        boolean z;
        String str;
        float f;
        boolean z2;
        this.M = null;
        this.s = null;
        this.t = null;
        this.u = null;
        this.l = 0;
        this.m = 0;
        this.N = false;
        if (xa7Var.J3()) {
            this.M = xa7Var;
            if (this.v == null) {
                this.v = new TextPaint(1);
                this.w = new TextPaint(1);
                this.x = new TextPaint(1);
                this.y = new TextPaint(1);
                this.z = new TextPaint(1);
                this.A = new TextPaint(1);
                this.B = new Paint(1);
                this.C = new Paint(1);
                this.D = new Paint();
                this.E = new Paint();
                this.F = new RectF();
                this.G = new RectF();
                this.H = new Rect();
                this.I = new Rect();
                this.J = new int[]{16842910, 16842919};
                this.f = new CharSequence[10];
                this.g = new qzc[10];
                this.h = new float[10];
                this.i = new boolean[10];
                this.j = new Rect[10];
                ImageReceiver imageReceiver = new ImageReceiver(this.c);
                this.d = imageReceiver;
                imageReceiver.C1 = true;
                Paint paint = this.E;
                PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
                paint.setXfermode(new PorterDuffXfermode(mode));
                this.v.setTypeface(nm.o());
                this.v.setXfermode(new PorterDuffXfermode(mode));
                this.v.setTextSize(nm.M(12.0f));
                TextPaint textPaint = this.v;
                Paint.Align align = Paint.Align.CENTER;
                textPaint.setTextAlign(align);
                this.w.setTypeface(nm.o());
                this.w.setTextSize(nm.M(12.0f));
                this.w.setTextAlign(align);
                this.w.setColor(-1);
                this.x.setTypeface(nm.o());
                this.x.setTextSize(nm.M(13.0f));
                this.A.setTextSize(nm.M(13.0f));
                this.y.setTextSize(nm.M(14.0f));
                this.z.setTextSize(nm.M(14.0f));
                this.z.setTextAlign(align);
            }
            if (this.a == null) {
                this.a = new ImageReceiver[10];
                this.b = new sd0[10];
                this.k = new boolean[10];
                int i2 = 0;
                while (true) {
                    ImageReceiver[] imageReceiverArr = this.a;
                    if (i2 >= imageReceiverArr.length) {
                        break;
                    }
                    imageReceiverArr[i2] = new ImageReceiver(this.c);
                    ImageReceiver imageReceiver2 = this.a[i2];
                    imageReceiver2.C1 = true;
                    imageReceiver2.o0(nm.M(12.0f));
                    this.b[i2] = new sd0((wie) null);
                    this.b[i2].s(nm.M(18.0f));
                    this.j[i2] = new Rect();
                    i2++;
                }
            }
            this.d.y0 = false;
            pa9 pa9Var = this.e;
            if (pa9Var == null) {
                pa9Var = new pa9(2131624056, nm.M(120.0f), nm.M(120.0f));
                this.e = pa9Var;
            }
            this.d.e0(pa9Var);
            TLRPC.TL_messageMediaGiveawayResults tL_messageMediaGiveawayResults = (TLRPC.TL_messageMediaGiveawayResults) xa7Var.k.media;
            int size = tL_messageMediaGiveawayResults.winners.size();
            ImageReceiver[] imageReceiverArr2 = this.a;
            if (imageReceiverArr2.length < size) {
                int length = imageReceiverArr2.length;
                this.a = (ImageReceiver[]) Arrays.copyOf(imageReceiverArr2, size);
                this.b = (sd0[]) Arrays.copyOf(this.b, size);
                this.k = Arrays.copyOf(this.k, size);
                this.f = (CharSequence[]) Arrays.copyOf(this.f, size);
                this.h = Arrays.copyOf(this.h, size);
                this.i = Arrays.copyOf(this.i, size);
                this.j = (Rect[]) Arrays.copyOf(this.j, size);
                this.g = (qzc[]) Arrays.copyOf(this.g, size);
                for (int i3 = length - 1; i3 < size; i3++) {
                    this.a[i3] = new ImageReceiver(this.c);
                    ImageReceiver imageReceiver3 = this.a[i3];
                    imageReceiver3.C1 = true;
                    imageReceiver3.o0(nm.M(12.0f));
                    this.b[i3] = new sd0((wie) null);
                    this.b[i3].s(nm.M(18.0f));
                    this.j[i3] = new Rect();
                }
            }
            int M = nm.M(90.0f);
            int M2 = nm.M(230.0f);
            SpannableStringBuilder X2 = nm.X2(ki6.M0(2131753341, "BoostingGiveawayResultsMsgWinnersSelected"));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(X2);
            spannableStringBuilder.setSpan(new RelativeSizeSpan(1.05f), 0, X2.length(), 33);
            this.R = new SpannableStringBuilder();
            SpannableStringBuilder S2 = nm.S2(ki6.J0(tL_messageMediaGiveawayResults.winners_count, "BoostingGiveawayResultsMsgWinnersTitle"), aje.Rc, 0, new b55(this, xa7Var, tL_messageMediaGiveawayResults, (byte) 0), null);
            this.R.append((CharSequence) nm.L2(S2, nm.X2("**" + tL_messageMediaGiveawayResults.winners_count + "**"), "%1$d"));
            this.R.append((CharSequence) "\n\n");
            this.R.setSpan(new RelativeSizeSpan(0.4f), this.R.length() - 1, this.R.length(), 33);
            SpannableStringBuilder X22 = nm.X2(ki6.J0(tL_messageMediaGiveawayResults.winners_count, "BoostingGiveawayResultsMsgWinners"));
            this.R.append((CharSequence) X22);
            this.R.setSpan(new RelativeSizeSpan(1.05f), S2.length() + 2, X22.length() + S2.length() + 2, 33);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            if (tL_messageMediaGiveawayResults.winners_count != tL_messageMediaGiveawayResults.winners.size()) {
                spannableStringBuilder2.append((CharSequence) nm.X2(ki6.G(tL_messageMediaGiveawayResults.winners_count - tL_messageMediaGiveawayResults.winners.size(), "BoostingGiveawayResultsMsgAllAndMoreWinners", new Object[0])));
                spannableStringBuilder2.setSpan(new RelativeSizeSpan(1.05f), 0, spannableStringBuilder2.length(), 33);
                spannableStringBuilder2.append((CharSequence) "\n");
            }
            if ((tL_messageMediaGiveawayResults.flags & 32) != 0) {
                z = true;
            } else {
                z = false;
            }
            this.N = z;
            if (z) {
                spannableStringBuilder2.append((CharSequence) ki6.H(' ', "BoostingStarsGiveawayResultsMsgAllWinnersReceivedLinks", (int) tL_messageMediaGiveawayResults.stars));
            } else {
                spannableStringBuilder2.append((CharSequence) ki6.M0(2131753343, null));
            }
            TextPaint textPaint2 = this.y;
            Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            this.s = t8b.c(spannableStringBuilder, textPaint2, M2, alignment, nm.M(2.0f), truncateAt, M2, 10, true);
            this.t = t8b.c(this.R, this.y, M2, alignment, nm.M(2.0f), truncateAt, M2, 10, true);
            this.u = t8b.c(spannableStringBuilder2, this.y, M2, alignment, nm.M(3.0f), truncateAt, M2, 10, true);
            int max = Math.max(i, M2);
            this.r = max - M2;
            float f2 = max;
            float f3 = M;
            float f4 = f3 / 2.0f;
            this.d.g0((f2 / 2.0f) - f4, nm.M(70.0f) - f4, f3, f3);
            StaticLayout staticLayout = this.s;
            int M3 = nm.M(5.0f) + staticLayout.getLineBottom(staticLayout.getLineCount() - 1);
            this.n = M3;
            StaticLayout staticLayout2 = this.t;
            this.o = staticLayout2.getLineBottom(staticLayout2.getLineCount() - 1) + M3;
            StaticLayout staticLayout3 = this.u;
            int lineBottom = this.l + this.o + staticLayout3.getLineBottom(staticLayout3.getLineCount() - 1);
            this.l = lineBottom;
            this.l = nm.M(128.0f) + lineBottom;
            this.m = max;
            if (this.N) {
                if (this.p == null) {
                    this.p = h50.e(a.b, 2131231130);
                }
                str = ki6.E((int) tL_messageMediaGiveawayResults.stars, ',');
                this.q = str;
            } else {
                this.p = null;
                str = "x" + tL_messageMediaGiveawayResults.winners_count;
                this.q = str;
            }
            this.v.getTextBounds(str, 0, str.length(), this.H);
            float f5 = 20.0f;
            if (this.N) {
                Rect rect = this.H;
                rect.right = nm.M(20.0f) + rect.right;
            }
            Arrays.fill(this.k, false);
            this.l = nm.M(30.0f) + this.l;
            ArrayList arrayList = new ArrayList(tL_messageMediaGiveawayResults.winners.size());
            ArrayList<Long> arrayList2 = tL_messageMediaGiveawayResults.winners;
            int size2 = arrayList2.size();
            int i4 = 0;
            while (i4 < size2) {
                Long l = arrayList2.get(i4);
                i4++;
                Long l2 = l;
                if (gj7.w1(b6f.w0).b2(l2) != null) {
                    arrayList.add(l2);
                }
            }
            int i5 = 0;
            float f6 = 0.0f;
            while (i5 < arrayList.size()) {
                Long l3 = (Long) arrayList.get(i5);
                long longValue = l3.longValue();
                qzc b2 = gj7.w1(b6f.w0).b2(l3);
                if (b2 != null) {
                    this.k[i5] = true;
                    this.g[i5] = b2;
                    f = f5;
                    this.f[i5] = TextUtils.ellipsize(nz3.m(n6f.r(b2), this.x.getFontMetricsInt(), false, null, 0), this.x, 0.8f * f2, TextUtils.TruncateAt.END);
                    float[] fArr = this.h;
                    TextPaint textPaint3 = this.x;
                    CharSequence charSequence = this.f[i5];
                    fArr[i5] = textPaint3.measureText(charSequence, 0, charSequence.length());
                    float M4 = this.h[i5] + nm.M(40.0f);
                    f6 += M4;
                    boolean[] zArr = this.i;
                    if (i5 > 0) {
                        if (f6 > 0.9f * f2) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        zArr[i5] = z2;
                        if (z2) {
                            this.l = nm.M(30.0f) + this.l;
                            f6 = M4;
                        }
                    } else {
                        zArr[i5] = false;
                    }
                    this.b[i5].p(b2);
                    this.a[i5].S(b2, this.b[i5], null);
                    this.a[i5].g0(0.0f, 0.0f, nm.M(24.0f), nm.M(24.0f));
                } else {
                    f = f5;
                    this.g[i5] = null;
                    this.k[i5] = false;
                    this.f[i5] = "";
                    this.i[i5] = false;
                    this.h[i5] = nm.M(f);
                    this.b[i5].j(longValue, "", "", null);
                }
                i5++;
                f5 = f;
            }
        }
    }
}
