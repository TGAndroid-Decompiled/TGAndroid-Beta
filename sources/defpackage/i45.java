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
public final class i45 {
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
    public tx9 L;
    public fc7 M;
    public boolean N;
    public SpannableStringBuilder R;
    public int S;
    public int T;
    public rd6 U;
    public ImageReceiver[] a;
    public ad0[] b;
    public final yd2 c;
    public ImageReceiver d;
    public cd9 e;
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

    public i45(yd2 yd2Var) {
        this.c = yd2Var;
    }

    public final boolean a(MotionEvent motionEvent) {
        StaticLayout staticLayout;
        int i;
        fc7 fc7Var = this.M;
        if (fc7Var != null && fc7Var.G3()) {
            rd6 rd6Var = this.U;
            yd2 yd2Var = this.c;
            if (rd6Var == null) {
                this.U = new rd6(yd2Var);
            }
            int action = motionEvent.getAction();
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            if ((action == 1 || action == 0) && this.R != null && (staticLayout = this.t) != null && (i = y - this.S) > 0) {
                int offsetForHorizontal = this.t.getOffsetForHorizontal(staticLayout.getLineForVertical(i - bm.M(10.0f)), x - this.T);
                ClickableSpan[] clickableSpanArr = (ClickableSpan[]) this.R.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                if (clickableSpanArr.length != 0) {
                    if (action == 1) {
                        this.U.e(true);
                        clickableSpanArr[0].onClick(yd2Var);
                        return true;
                    }
                    vd6 vd6Var = new vd6(clickableSpanArr[0], null, x, y, 0);
                    this.U.a(vd6Var, null);
                    try {
                        int spanStart = this.R.getSpanStart(clickableSpanArr[0]);
                        kd6 b = vd6Var.b();
                        b.e(this.t, spanStart, this.T, this.S);
                        this.t.getSelectionPath(spanStart, this.R.getSpanEnd(clickableSpanArr[0]), b);
                        return true;
                    } catch (Exception e) {
                        zf4.g(e, true);
                        return true;
                    }
                }
                this.U.e(true);
                yd2Var.invalidate();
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
                    if (yd2Var.getDelegate() != null) {
                        yd2Var.getDelegate().l0(yd2Var, this.O);
                    }
                    yd2Var.playSoundEffect(0);
                    c(false);
                    this.P = false;
                }
                if (this.Q) {
                    this.Q = false;
                    fc7 fc7Var2 = this.M;
                    if (fc7Var2 != null && fc7Var2.k != null) {
                        vo0.e(fc7Var2, new ah2(fc7Var2, (byte) 6), new hn0((byte) 1));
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

    public final void b(Canvas canvas, int i, int i2, k0c k0cVar) {
        float f;
        TextPaint textPaint;
        float f2;
        boolean[] zArr;
        fk7 d;
        int u0;
        int i3;
        float f3;
        fc7 fc7Var = this.M;
        if (fc7Var != null && fc7Var.G3()) {
            tx9 tx9Var = this.L;
            yd2 yd2Var = this.c;
            if (tx9Var == null) {
                int v0 = p0c.v0(null, p0c.c6, false);
                this.K = v0;
                tx9 W = p0c.W(v0, 12, 12);
                this.L = W;
                W.setCallback(yd2Var);
            }
            this.y.setColor(p0c.i2.getColor());
            this.z.setColor(p0c.v0(null, p0c.k5, false));
            this.A.setColor(p0c.i2.getColor());
            boolean Y3 = this.M.Y3();
            TextPaint textPaint2 = this.x;
            if (Y3) {
                int i4 = p0c.Ib;
                textPaint2.setColor(p0c.u0(i4, k0cVar));
                this.B.setColor(p0c.u0(i4, k0cVar));
                this.C.setColor(p0c.u0(p0c.Lb, k0cVar));
            } else {
                int i5 = p0c.vd;
                textPaint2.setColor(p0c.u0(i5, k0cVar));
                this.B.setColor(p0c.u0(i5, k0cVar));
                this.C.setColor(p0c.u0(p0c.Fd, k0cVar));
            }
            if (this.N) {
                this.B.setColor(p0c.u0(p0c.Ok, k0cVar));
            }
            canvas.save();
            int M = i2 - bm.M(4.0f);
            float f4 = M;
            canvas.translate(f4, i);
            this.I.set(M, i, this.m + M, this.l + i);
            canvas.saveLayer(0.0f, 0.0f, this.m, this.l, this.D, 31);
            this.d.g(canvas);
            float f5 = this.m / 2.0f;
            float M2 = bm.M(106.0f);
            int M3 = bm.M(12.0f) + this.H.width();
            int M4 = bm.M(10.0f) + this.H.height();
            this.F.set(f5 - ((bm.M(2.0f) + M3) / 2.0f), M2 - ((bm.M(2.0f) + M4) / 2.0f), ((bm.M(2.0f) + M3) / 2.0f) + f5, ((bm.M(2.0f) + M4) / 2.0f) + M2);
            canvas.drawRoundRect(this.F, bm.M(11.0f), bm.M(11.0f), this.E);
            float f6 = M3 / 2.0f;
            float f7 = M4 / 2.0f;
            this.F.set(f5 - f6, M2 - f7, f5 + f6, M2 + f7);
            canvas.drawRoundRect(this.F, bm.M(10.0f), bm.M(10.0f), this.B);
            Drawable drawable = this.p;
            if (drawable != null) {
                drawable.setBounds(bm.M(5.0f) + ((int) this.F.left), ((int) this.F.centerY()) - bm.M(6.96f), bm.M(21.24f) + ((int) this.F.left), bm.M(6.96f) + ((int) this.F.centerY()));
                this.p.draw(canvas);
            }
            String str = this.q;
            float centerX = this.F.centerX();
            if (this.N) {
                f = 8.0f;
            } else {
                f = 0.0f;
            }
            float M5 = centerX + bm.M(f);
            float centerY = this.F.centerY() + bm.M(4.0f);
            if (this.N) {
                textPaint = this.w;
            } else {
                textPaint = this.v;
            }
            canvas.drawText(str, M5, centerY, textPaint);
            canvas.restore();
            canvas.translate(0.0f, bm.M(128.0f));
            int M6 = bm.M(128.0f) + i;
            this.S = this.n + M6;
            this.T = (int) ((this.r / 2.0f) + f4);
            canvas.save();
            canvas.translate(this.r / 2.0f, 0.0f);
            this.s.draw(canvas);
            canvas.translate(0.0f, this.n);
            this.t.draw(canvas);
            canvas.restore();
            float f8 = 6.0f;
            canvas.translate(0.0f, bm.M(6.0f) + this.o);
            int w = nu9.w(6.0f, this.o, M6);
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
                        f9 += this.h[i8] + bm.M(40.0f);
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
                        if (this.M.Y3()) {
                            u0 = p0c.u0(p0c.Ib, k0cVar);
                        } else {
                            int f11 = moc.f(user);
                            if (f11 < 7) {
                                u0 = p0c.u0(p0c.l8[f11], k0cVar);
                            } else {
                                gk7 gk7Var = pk7.u1(znc.t0).H3;
                                if (gk7Var == null) {
                                    d = null;
                                } else {
                                    d = gk7Var.d(f11);
                                }
                                if (d != null) {
                                    u0 = d.f();
                                } else {
                                    u0 = p0c.u0(p0c.l8[0], k0cVar);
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
                        canvas.drawText(charSequence, 0, charSequence.length(), bm.M(30.0f), bm.M(16.0f), this.x);
                        this.G.set(0.0f, 0.0f, this.h[i10] + bm.M(40.0f), bm.M(24.0f));
                        canvas.drawRoundRect(this.G, bm.M(12.0f), bm.M(12.0f), this.C);
                        float f12 = i12;
                        this.j[i10].set(i12, w, (int) (this.G.width() + f12), bm.M(24.0f) + w);
                        canvas.translate(this.G.width() + bm.M(f3), 0.0f);
                        i9 = (int) (this.G.width() + bm.M(f3) + f12);
                        i10++;
                        boolean[] zArr3 = this.k;
                        if (i10 >= zArr3.length || this.i[i10] || !zArr3[i10]) {
                            break;
                        }
                        f8 = f3;
                        i7 = i3;
                    }
                    canvas.restore();
                    canvas.translate(0.0f, bm.M(30.0f));
                    w += bm.M(30.0f);
                    f8 = f3;
                    i6 = i10;
                    i7 = i3;
                } else {
                    i6++;
                }
            }
            canvas.translate(0.0f, bm.M(f8));
            canvas.save();
            canvas.translate(this.r / 2.0f, 0.0f);
            this.u.draw(canvas);
            canvas.restore();
            canvas.restore();
            if (this.O >= 0) {
                if (p0c.I.o()) {
                    f2 = 0.12f;
                } else {
                    f2 = 0.1f;
                }
                int p1 = p0c.p1(f2, i7);
                if (this.K != p1) {
                    tx9 tx9Var2 = this.L;
                    this.K = p1;
                    p0c.F1(tx9Var2, p1, true);
                }
                this.L.setBounds(this.j[this.O]);
                this.L.setCallback(yd2Var);
            }
            rd6 rd6Var = this.U;
            if (rd6Var != null && rd6Var.g(canvas)) {
                yd2Var.invalidate();
            }
        }
    }

    public final void c(boolean z) {
        fc7 fc7Var = this.M;
        if (fc7Var != null && fc7Var.G3() && this.L != null) {
            rd6 rd6Var = this.U;
            if (rd6Var != null) {
                rd6Var.e(true);
            }
            tx9 tx9Var = this.L;
            yd2 yd2Var = this.c;
            if (z) {
                tx9Var.setCallback(new ko(this, (byte) 6));
                this.L.setState(this.J);
                yd2Var.invalidate();
                return;
            }
            tx9Var.setState(StateSet.NOTHING);
            yd2Var.invalidate();
        }
    }

    public final void d(int i, fc7 fc7Var) {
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
        if (fc7Var.G3()) {
            this.M = fc7Var;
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
                imageReceiver.z1 = true;
                Paint paint = this.E;
                PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
                paint.setXfermode(new PorterDuffXfermode(mode));
                this.v.setTypeface(bm.o());
                this.v.setXfermode(new PorterDuffXfermode(mode));
                this.v.setTextSize(bm.M(12.0f));
                TextPaint textPaint = this.v;
                Paint.Align align = Paint.Align.CENTER;
                textPaint.setTextAlign(align);
                this.w.setTypeface(bm.o());
                this.w.setTextSize(bm.M(12.0f));
                this.w.setTextAlign(align);
                this.w.setColor(-1);
                this.x.setTypeface(bm.o());
                this.x.setTextSize(bm.M(13.0f));
                this.A.setTextSize(bm.M(13.0f));
                this.y.setTextSize(bm.M(14.0f));
                this.z.setTextSize(bm.M(14.0f));
                this.z.setTextAlign(align);
            }
            if (this.a == null) {
                this.a = new ImageReceiver[10];
                this.b = new ad0[10];
                this.k = new boolean[10];
                int i2 = 0;
                while (true) {
                    ImageReceiver[] imageReceiverArr = this.a;
                    if (i2 >= imageReceiverArr.length) {
                        break;
                    }
                    imageReceiverArr[i2] = new ImageReceiver(this.c);
                    ImageReceiver imageReceiver2 = this.a[i2];
                    imageReceiver2.z1 = true;
                    imageReceiver2.o0(bm.M(12.0f));
                    this.b[i2] = new ad0((k0c) null);
                    this.b[i2].s(bm.M(18.0f));
                    this.j[i2] = new Rect();
                    i2++;
                }
            }
            this.d.v0 = false;
            cd9 cd9Var = this.e;
            if (cd9Var == null) {
                cd9Var = new cd9(2131624042, bm.M(120.0f), bm.M(120.0f));
                this.e = cd9Var;
            }
            this.d.e0(cd9Var);
            TLRPC.TL_messageMediaGiveawayResults tL_messageMediaGiveawayResults = (TLRPC.TL_messageMediaGiveawayResults) fc7Var.k.media;
            int size = tL_messageMediaGiveawayResults.winners.size();
            ImageReceiver[] imageReceiverArr2 = this.a;
            if (imageReceiverArr2.length < size) {
                int length = imageReceiverArr2.length;
                this.a = (ImageReceiver[]) Arrays.copyOf(imageReceiverArr2, size);
                this.b = (ad0[]) Arrays.copyOf(this.b, size);
                this.k = Arrays.copyOf(this.k, size);
                this.f = (CharSequence[]) Arrays.copyOf(this.f, size);
                this.h = Arrays.copyOf(this.h, size);
                this.i = Arrays.copyOf(this.i, size);
                this.j = (Rect[]) Arrays.copyOf(this.j, size);
                this.g = (TLRPC.User[]) Arrays.copyOf(this.g, size);
                for (int i3 = length - 1; i3 < size; i3++) {
                    this.a[i3] = new ImageReceiver(this.c);
                    ImageReceiver imageReceiver3 = this.a[i3];
                    imageReceiver3.z1 = true;
                    imageReceiver3.o0(bm.M(12.0f));
                    this.b[i3] = new ad0((k0c) null);
                    this.b[i3].s(bm.M(18.0f));
                    this.j[i3] = new Rect();
                }
            }
            int M = bm.M(90.0f);
            int M2 = bm.M(230.0f);
            SpannableStringBuilder W2 = bm.W2(wi6.M0(2131753373, "BoostingGiveawayResultsMsgWinnersSelected"));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(W2);
            spannableStringBuilder.setSpan(new RelativeSizeSpan(1.05f), 0, W2.length(), 33);
            this.R = new SpannableStringBuilder();
            SpannableStringBuilder R2 = bm.R2(wi6.J0(tL_messageMediaGiveawayResults.winners_count, "BoostingGiveawayResultsMsgWinnersTitle"), p0c.Rc, 0, new h45(this, fc7Var, tL_messageMediaGiveawayResults, (byte) 0), null);
            this.R.append((CharSequence) bm.K2(R2, bm.W2("**" + tL_messageMediaGiveawayResults.winners_count + "**"), "%1$d"));
            this.R.append((CharSequence) "\n\n");
            this.R.setSpan(new RelativeSizeSpan(0.4f), this.R.length() - 1, this.R.length(), 33);
            SpannableStringBuilder W22 = bm.W2(wi6.J0(tL_messageMediaGiveawayResults.winners_count, "BoostingGiveawayResultsMsgWinners"));
            this.R.append((CharSequence) W22);
            this.R.setSpan(new RelativeSizeSpan(1.05f), R2.length() + 2, W22.length() + R2.length() + 2, 33);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            if (tL_messageMediaGiveawayResults.winners_count != tL_messageMediaGiveawayResults.winners.size()) {
                spannableStringBuilder2.append((CharSequence) bm.W2(wi6.G(tL_messageMediaGiveawayResults.winners_count - tL_messageMediaGiveawayResults.winners.size(), "BoostingGiveawayResultsMsgAllAndMoreWinners", new Object[0])));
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
                spannableStringBuilder2.append((CharSequence) wi6.H(' ', "BoostingStarsGiveawayResultsMsgAllWinnersReceivedLinks", (int) tL_messageMediaGiveawayResults.stars));
            } else {
                spannableStringBuilder2.append((CharSequence) wi6.M0(2131753375, null));
            }
            TextPaint textPaint2 = this.y;
            Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            this.s = gcb.c(spannableStringBuilder, textPaint2, M2, alignment, bm.M(2.0f), truncateAt, M2, 10, true);
            this.t = gcb.c(this.R, this.y, M2, alignment, bm.M(2.0f), truncateAt, M2, 10, true);
            this.u = gcb.c(spannableStringBuilder2, this.y, M2, alignment, bm.M(3.0f), truncateAt, M2, 10, true);
            int max = Math.max(i, M2);
            this.r = max - M2;
            float f2 = max;
            float f3 = M;
            float f4 = f3 / 2.0f;
            this.d.g0((f2 / 2.0f) - f4, bm.M(70.0f) - f4, f3, f3);
            StaticLayout staticLayout = this.s;
            int M3 = bm.M(5.0f) + staticLayout.getLineBottom(staticLayout.getLineCount() - 1);
            this.n = M3;
            StaticLayout staticLayout2 = this.t;
            this.o = staticLayout2.getLineBottom(staticLayout2.getLineCount() - 1) + M3;
            StaticLayout staticLayout3 = this.u;
            int lineBottom = this.l + this.o + staticLayout3.getLineBottom(staticLayout3.getLineCount() - 1);
            this.l = lineBottom;
            this.l = bm.M(128.0f) + lineBottom;
            this.m = max;
            if (this.N) {
                if (this.p == null) {
                    this.p = o40.e(a.b, 2131231129);
                }
                str = wi6.E((int) tL_messageMediaGiveawayResults.stars, ',');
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
                rect.right = bm.M(20.0f) + rect.right;
            }
            Arrays.fill(this.k, false);
            this.l = bm.M(30.0f) + this.l;
            ArrayList arrayList = new ArrayList(tL_messageMediaGiveawayResults.winners.size());
            ArrayList<Long> arrayList2 = tL_messageMediaGiveawayResults.winners;
            int size2 = arrayList2.size();
            int i4 = 0;
            while (i4 < size2) {
                Long l = arrayList2.get(i4);
                i4++;
                Long l2 = l;
                if (pk7.u1(znc.t0).Z1(l2) != null) {
                    arrayList.add(l2);
                }
            }
            int i5 = 0;
            float f6 = 0.0f;
            while (i5 < arrayList.size()) {
                Long l3 = (Long) arrayList.get(i5);
                long longValue = l3.longValue();
                TLRPC.User Z1 = pk7.u1(znc.t0).Z1(l3);
                if (Z1 != null) {
                    this.k[i5] = true;
                    this.g[i5] = Z1;
                    f = f5;
                    this.f[i5] = TextUtils.ellipsize(sy3.m(moc.r(Z1), this.x.getFontMetricsInt(), false, null, 0), this.x, 0.8f * f2, TextUtils.TruncateAt.END);
                    float[] fArr = this.h;
                    TextPaint textPaint3 = this.x;
                    CharSequence charSequence = this.f[i5];
                    fArr[i5] = textPaint3.measureText(charSequence, 0, charSequence.length());
                    float M4 = this.h[i5] + bm.M(40.0f);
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
                            this.l = bm.M(30.0f) + this.l;
                            f6 = M4;
                        }
                    } else {
                        zArr[i5] = false;
                    }
                    this.b[i5].q(Z1);
                    this.a[i5].S(Z1, this.b[i5], null);
                    this.a[i5].g0(0.0f, 0.0f, bm.M(24.0f), bm.M(24.0f));
                } else {
                    f = f5;
                    this.g[i5] = null;
                    this.k[i5] = false;
                    this.f[i5] = "";
                    this.i[i5] = false;
                    this.h[i5] = bm.M(f);
                    this.b[i5].j(longValue, "", "", null);
                }
                i5++;
                f5 = f;
            }
        }
    }
}
