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
public final class i95 {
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
    public k3a L;
    public qh7 M;
    public boolean N;
    public SpannableStringBuilder R;
    public int S;
    public int T;
    public qj6 U;
    public ImageReceiver[] a;
    public le0[] b;
    public final dg2 c;
    public ImageReceiver d;
    public vi9 e;
    public CharSequence[] f;
    public TLRPC.User[] g;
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

    public i95(dg2 dg2Var) {
        this.c = dg2Var;
    }

    public final boolean a(MotionEvent motionEvent) {
        StaticLayout staticLayout;
        int i;
        qh7 qh7Var = this.M;
        if (qh7Var != null && qh7Var.I3()) {
            qj6 qj6Var = this.U;
            dg2 dg2Var = this.c;
            if (qj6Var == null) {
                this.U = new qj6(dg2Var);
            }
            int action = motionEvent.getAction();
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            if ((action == 1 || action == 0) && this.R != null && (staticLayout = this.t) != null && (i = y - this.S) > 0) {
                int offsetForHorizontal = this.t.getOffsetForHorizontal(staticLayout.getLineForVertical(i - cn.M(10.0f)), x - this.T);
                ClickableSpan[] clickableSpanArr = (ClickableSpan[]) this.R.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                if (clickableSpanArr.length != 0) {
                    if (action == 1) {
                        this.U.e(true);
                        clickableSpanArr[0].onClick(dg2Var);
                        return true;
                    }
                    uj6 uj6Var = new uj6(clickableSpanArr[0], null, x, y, 0);
                    this.U.a(uj6Var, null);
                    try {
                        int spanStart = this.R.getSpanStart(clickableSpanArr[0]);
                        jj6 b = uj6Var.b();
                        b.e(this.t, spanStart, this.T, this.S);
                        this.t.getSelectionPath(spanStart, this.R.getSpanEnd(clickableSpanArr[0]), b);
                        return true;
                    } catch (Exception e) {
                        rk4.g(e, true);
                        return true;
                    }
                }
                this.U.e(true);
                dg2Var.invalidate();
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
                    if (dg2Var.getDelegate() != null) {
                        dg2Var.getDelegate().d0(dg2Var, this.O);
                    }
                    dg2Var.playSoundEffect(0);
                    c(false);
                    this.P = false;
                }
                if (this.Q) {
                    this.Q = false;
                    qh7 qh7Var2 = this.M;
                    if (qh7Var2 != null && qh7Var2.k != null) {
                        mq0.e(qh7Var2, new fj2(qh7Var2, (byte) 5), new zo0((byte) 1));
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

    public final void b(Canvas canvas, int i, int i2, z6c z6cVar) {
        float f;
        TextPaint textPaint;
        float f2;
        boolean[] zArr;
        sp7 d;
        int u0;
        int i3;
        float f3;
        qh7 qh7Var = this.M;
        if (qh7Var != null && qh7Var.I3()) {
            k3a k3aVar = this.L;
            dg2 dg2Var = this.c;
            if (k3aVar == null) {
                int v0 = d7c.v0(null, d7c.c6, false);
                this.K = v0;
                k3a W = d7c.W(v0, 12, 12);
                this.L = W;
                W.setCallback(dg2Var);
            }
            this.y.setColor(d7c.i2.getColor());
            this.z.setColor(d7c.v0(null, d7c.k5, false));
            this.A.setColor(d7c.i2.getColor());
            boolean a4 = this.M.a4();
            TextPaint textPaint2 = this.x;
            if (a4) {
                int i4 = d7c.Ib;
                textPaint2.setColor(d7c.u0(i4, z6cVar));
                this.B.setColor(d7c.u0(i4, z6cVar));
                this.C.setColor(d7c.u0(d7c.Lb, z6cVar));
            } else {
                int i5 = d7c.vd;
                textPaint2.setColor(d7c.u0(i5, z6cVar));
                this.B.setColor(d7c.u0(i5, z6cVar));
                this.C.setColor(d7c.u0(d7c.Fd, z6cVar));
            }
            if (this.N) {
                this.B.setColor(d7c.u0(d7c.Ok, z6cVar));
            }
            canvas.save();
            int M = i2 - cn.M(4.0f);
            float f4 = M;
            canvas.translate(f4, i);
            this.I.set(M, i, this.m + M, this.l + i);
            canvas.saveLayer(0.0f, 0.0f, this.m, this.l, this.D, 31);
            this.d.g(canvas);
            float f5 = this.m / 2.0f;
            float M2 = cn.M(106.0f);
            int M3 = cn.M(12.0f) + this.H.width();
            int M4 = cn.M(10.0f) + this.H.height();
            this.F.set(f5 - ((cn.M(2.0f) + M3) / 2.0f), M2 - ((cn.M(2.0f) + M4) / 2.0f), ((cn.M(2.0f) + M3) / 2.0f) + f5, ((cn.M(2.0f) + M4) / 2.0f) + M2);
            canvas.drawRoundRect(this.F, cn.M(11.0f), cn.M(11.0f), this.E);
            float f6 = M3 / 2.0f;
            float f7 = M4 / 2.0f;
            this.F.set(f5 - f6, M2 - f7, f5 + f6, M2 + f7);
            canvas.drawRoundRect(this.F, cn.M(10.0f), cn.M(10.0f), this.B);
            Drawable drawable = this.p;
            if (drawable != null) {
                drawable.setBounds(cn.M(5.0f) + ((int) this.F.left), ((int) this.F.centerY()) - cn.M(6.96f), cn.M(21.24f) + ((int) this.F.left), cn.M(6.96f) + ((int) this.F.centerY()));
                this.p.draw(canvas);
            }
            String str = this.q;
            float centerX = this.F.centerX();
            if (this.N) {
                f = 8.0f;
            } else {
                f = 0.0f;
            }
            float M5 = centerX + cn.M(f);
            float centerY = this.F.centerY() + cn.M(4.0f);
            if (this.N) {
                textPaint = this.w;
            } else {
                textPaint = this.v;
            }
            canvas.drawText(str, M5, centerY, textPaint);
            canvas.restore();
            canvas.translate(0.0f, cn.M(128.0f));
            int M6 = cn.M(128.0f) + i;
            this.S = this.n + M6;
            this.T = (int) ((this.r / 2.0f) + f4);
            canvas.save();
            canvas.translate(this.r / 2.0f, 0.0f);
            this.s.draw(canvas);
            canvas.translate(0.0f, this.n);
            this.t.draw(canvas);
            canvas.restore();
            float f8 = 6.0f;
            canvas.translate(0.0f, cn.M(6.0f) + this.o);
            int v = hd9.v(6.0f, this.o, M6);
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
                        f9 += this.h[i8] + cn.M(40.0f);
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
                        TLRPC.User user = this.g[i10];
                        if (this.M.a4()) {
                            u0 = d7c.u0(d7c.Ib, z6cVar);
                        } else {
                            int f11 = lvc.f(user);
                            if (f11 < 7) {
                                u0 = d7c.u0(d7c.l8[f11], z6cVar);
                            } else {
                                tp7 tp7Var = cq7.w1(yuc.w0).K3;
                                if (tp7Var == null) {
                                    d = null;
                                } else {
                                    d = tp7Var.d(f11);
                                }
                                if (d != null) {
                                    u0 = d.f();
                                } else {
                                    u0 = d7c.u0(d7c.l8[0], z6cVar);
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
                        canvas.drawText(charSequence, 0, charSequence.length(), cn.M(30.0f), cn.M(16.0f), this.x);
                        this.G.set(0.0f, 0.0f, this.h[i10] + cn.M(40.0f), cn.M(24.0f));
                        canvas.drawRoundRect(this.G, cn.M(12.0f), cn.M(12.0f), this.C);
                        float f12 = i12;
                        this.j[i10].set(i12, v, (int) (this.G.width() + f12), cn.M(24.0f) + v);
                        canvas.translate(this.G.width() + cn.M(f3), 0.0f);
                        i9 = (int) (this.G.width() + cn.M(f3) + f12);
                        i10++;
                        boolean[] zArr3 = this.k;
                        if (i10 >= zArr3.length || this.i[i10] || !zArr3[i10]) {
                            break;
                        }
                        f8 = f3;
                        i7 = i3;
                    }
                    canvas.restore();
                    canvas.translate(0.0f, cn.M(30.0f));
                    v += cn.M(30.0f);
                    f8 = f3;
                    i6 = i10;
                    i7 = i3;
                } else {
                    i6++;
                }
            }
            canvas.translate(0.0f, cn.M(f8));
            canvas.save();
            canvas.translate(this.r / 2.0f, 0.0f);
            this.u.draw(canvas);
            canvas.restore();
            canvas.restore();
            if (this.O >= 0) {
                if (d7c.I.o()) {
                    f2 = 0.12f;
                } else {
                    f2 = 0.1f;
                }
                int q1 = d7c.q1(f2, i7);
                if (this.K != q1) {
                    k3a k3aVar2 = this.L;
                    this.K = q1;
                    d7c.G1(k3aVar2, q1, true);
                }
                this.L.setBounds(this.j[this.O]);
                this.L.setCallback(dg2Var);
            }
            qj6 qj6Var = this.U;
            if (qj6Var != null && qj6Var.g(canvas)) {
                dg2Var.invalidate();
            }
        }
    }

    public final void c(boolean z) {
        qh7 qh7Var = this.M;
        if (qh7Var != null && qh7Var.I3() && this.L != null) {
            qj6 qj6Var = this.U;
            if (qj6Var != null) {
                qj6Var.e(true);
            }
            k3a k3aVar = this.L;
            dg2 dg2Var = this.c;
            if (z) {
                k3aVar.setCallback(new lp(this, (byte) 6));
                this.L.setState(this.J);
                dg2Var.invalidate();
                return;
            }
            k3aVar.setState(StateSet.NOTHING);
            dg2Var.invalidate();
        }
    }

    public final void d(int i, qh7 qh7Var) {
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
        if (qh7Var.I3()) {
            this.M = qh7Var;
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
                this.g = new TLRPC.User[10];
                this.h = new float[10];
                this.i = new boolean[10];
                this.j = new Rect[10];
                ImageReceiver imageReceiver = new ImageReceiver(this.c);
                this.d = imageReceiver;
                imageReceiver.C1 = true;
                Paint paint = this.E;
                PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
                paint.setXfermode(new PorterDuffXfermode(mode));
                this.v.setTypeface(cn.o());
                this.v.setXfermode(new PorterDuffXfermode(mode));
                this.v.setTextSize(cn.M(12.0f));
                TextPaint textPaint = this.v;
                Paint.Align align = Paint.Align.CENTER;
                textPaint.setTextAlign(align);
                this.w.setTypeface(cn.o());
                this.w.setTextSize(cn.M(12.0f));
                this.w.setTextAlign(align);
                this.w.setColor(-1);
                this.x.setTypeface(cn.o());
                this.x.setTextSize(cn.M(13.0f));
                this.A.setTextSize(cn.M(13.0f));
                this.y.setTextSize(cn.M(14.0f));
                this.z.setTextSize(cn.M(14.0f));
                this.z.setTextAlign(align);
            }
            if (this.a == null) {
                this.a = new ImageReceiver[10];
                this.b = new le0[10];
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
                    imageReceiver2.p0(cn.M(12.0f));
                    this.b[i2] = new le0((z6c) null);
                    this.b[i2].s(cn.M(18.0f));
                    this.j[i2] = new Rect();
                    i2++;
                }
            }
            this.d.y0 = false;
            vi9 vi9Var = this.e;
            if (vi9Var == null) {
                vi9Var = new vi9(2131624056, cn.M(120.0f), cn.M(120.0f));
                this.e = vi9Var;
            }
            this.d.f0(vi9Var);
            TLRPC.TL_messageMediaGiveawayResults tL_messageMediaGiveawayResults = (TLRPC.TL_messageMediaGiveawayResults) qh7Var.k.media;
            int size = tL_messageMediaGiveawayResults.winners.size();
            ImageReceiver[] imageReceiverArr2 = this.a;
            if (imageReceiverArr2.length < size) {
                int length = imageReceiverArr2.length;
                this.a = (ImageReceiver[]) Arrays.copyOf(imageReceiverArr2, size);
                this.b = (le0[]) Arrays.copyOf(this.b, size);
                this.k = Arrays.copyOf(this.k, size);
                this.f = (CharSequence[]) Arrays.copyOf(this.f, size);
                this.h = Arrays.copyOf(this.h, size);
                this.i = Arrays.copyOf(this.i, size);
                this.j = (Rect[]) Arrays.copyOf(this.j, size);
                this.g = (TLRPC.User[]) Arrays.copyOf(this.g, size);
                for (int i3 = length - 1; i3 < size; i3++) {
                    this.a[i3] = new ImageReceiver(this.c);
                    ImageReceiver imageReceiver3 = this.a[i3];
                    imageReceiver3.C1 = true;
                    imageReceiver3.p0(cn.M(12.0f));
                    this.b[i3] = new le0((z6c) null);
                    this.b[i3].s(cn.M(18.0f));
                    this.j[i3] = new Rect();
                }
            }
            int M = cn.M(90.0f);
            int M2 = cn.M(230.0f);
            SpannableStringBuilder W2 = cn.W2(uo6.M0(2131753341, "BoostingGiveawayResultsMsgWinnersSelected"));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(W2);
            spannableStringBuilder.setSpan(new RelativeSizeSpan(1.05f), 0, W2.length(), 33);
            this.R = new SpannableStringBuilder();
            SpannableStringBuilder R2 = cn.R2(uo6.J0(tL_messageMediaGiveawayResults.winners_count, "BoostingGiveawayResultsMsgWinnersTitle"), d7c.Rc, 0, new h95(this, qh7Var, tL_messageMediaGiveawayResults, (byte) 0), null);
            this.R.append((CharSequence) cn.K2(R2, cn.W2("**" + tL_messageMediaGiveawayResults.winners_count + "**"), "%1$d"));
            this.R.append((CharSequence) "\n\n");
            this.R.setSpan(new RelativeSizeSpan(0.4f), this.R.length() - 1, this.R.length(), 33);
            SpannableStringBuilder W22 = cn.W2(uo6.J0(tL_messageMediaGiveawayResults.winners_count, "BoostingGiveawayResultsMsgWinners"));
            this.R.append((CharSequence) W22);
            this.R.setSpan(new RelativeSizeSpan(1.05f), R2.length() + 2, W22.length() + R2.length() + 2, 33);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            if (tL_messageMediaGiveawayResults.winners_count != tL_messageMediaGiveawayResults.winners.size()) {
                spannableStringBuilder2.append((CharSequence) cn.W2(uo6.G(tL_messageMediaGiveawayResults.winners_count - tL_messageMediaGiveawayResults.winners.size(), "BoostingGiveawayResultsMsgAllAndMoreWinners", new Object[0])));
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
                spannableStringBuilder2.append((CharSequence) uo6.H(' ', "BoostingStarsGiveawayResultsMsgAllWinnersReceivedLinks", (int) tL_messageMediaGiveawayResults.stars));
            } else {
                spannableStringBuilder2.append((CharSequence) uo6.M0(2131753343, null));
            }
            TextPaint textPaint2 = this.y;
            Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            this.s = fjb.c(spannableStringBuilder, textPaint2, M2, alignment, cn.M(2.0f), truncateAt, M2, 10, true);
            this.t = fjb.c(this.R, this.y, M2, alignment, cn.M(2.0f), truncateAt, M2, 10, true);
            this.u = fjb.c(spannableStringBuilder2, this.y, M2, alignment, cn.M(3.0f), truncateAt, M2, 10, true);
            int max = Math.max(i, M2);
            this.r = max - M2;
            float f2 = max;
            float f3 = M;
            float f4 = f3 / 2.0f;
            this.d.h0((f2 / 2.0f) - f4, cn.M(70.0f) - f4, f3, f3);
            StaticLayout staticLayout = this.s;
            int M3 = cn.M(5.0f) + staticLayout.getLineBottom(staticLayout.getLineCount() - 1);
            this.n = M3;
            StaticLayout staticLayout2 = this.t;
            this.o = staticLayout2.getLineBottom(staticLayout2.getLineCount() - 1) + M3;
            StaticLayout staticLayout3 = this.u;
            int lineBottom = this.l + this.o + staticLayout3.getLineBottom(staticLayout3.getLineCount() - 1);
            this.l = lineBottom;
            this.l = cn.M(128.0f) + lineBottom;
            this.m = max;
            if (this.N) {
                if (this.p == null) {
                    this.p = y50.e(a.b, 2131231130);
                }
                str = uo6.E((int) tL_messageMediaGiveawayResults.stars, ',');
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
                rect.right = cn.M(20.0f) + rect.right;
            }
            Arrays.fill(this.k, false);
            this.l = cn.M(30.0f) + this.l;
            ArrayList arrayList = new ArrayList(tL_messageMediaGiveawayResults.winners.size());
            ArrayList<Long> arrayList2 = tL_messageMediaGiveawayResults.winners;
            int size2 = arrayList2.size();
            int i4 = 0;
            while (i4 < size2) {
                Long l = arrayList2.get(i4);
                i4++;
                Long l2 = l;
                if (cq7.w1(yuc.w0).b2(l2) != null) {
                    arrayList.add(l2);
                }
            }
            int i5 = 0;
            float f6 = 0.0f;
            while (i5 < arrayList.size()) {
                Long l3 = (Long) arrayList.get(i5);
                long longValue = l3.longValue();
                TLRPC.User b2 = cq7.w1(yuc.w0).b2(l3);
                if (b2 != null) {
                    this.k[i5] = true;
                    this.g[i5] = b2;
                    f = f5;
                    this.f[i5] = TextUtils.ellipsize(s24.m(lvc.r(b2), this.x.getFontMetricsInt(), false, null, 0), this.x, 0.8f * f2, TextUtils.TruncateAt.END);
                    float[] fArr = this.h;
                    TextPaint textPaint3 = this.x;
                    CharSequence charSequence = this.f[i5];
                    fArr[i5] = textPaint3.measureText(charSequence, 0, charSequence.length());
                    float M4 = this.h[i5] + cn.M(40.0f);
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
                            this.l = cn.M(30.0f) + this.l;
                            f6 = M4;
                        }
                    } else {
                        zArr[i5] = false;
                    }
                    this.b[i5].q(b2);
                    this.a[i5].T(b2, this.b[i5], null);
                    this.a[i5].h0(0.0f, 0.0f, cn.M(24.0f), cn.M(24.0f));
                } else {
                    f = f5;
                    this.g[i5] = null;
                    this.k[i5] = false;
                    this.f[i5] = "";
                    this.i[i5] = false;
                    this.h[i5] = cn.M(f);
                    this.b[i5].j(longValue, "", "", null);
                }
                i5++;
                f5 = f;
            }
        }
    }
}
