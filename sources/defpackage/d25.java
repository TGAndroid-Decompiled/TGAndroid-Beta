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
public final class d25 {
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
    public kg0 L;
    public k97 M;
    public boolean N;
    public SpannableStringBuilder R;
    public int S;
    public int T;
    public ab6 U;
    public ImageReceiver[] a;
    public uc0[] b;
    public final qd2 c;
    public ImageReceiver d;
    public d99 e;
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

    public d25(qd2 qd2Var) {
        this.c = qd2Var;
    }

    public final boolean a(MotionEvent motionEvent) {
        StaticLayout staticLayout;
        int i;
        k97 k97Var = this.M;
        if (k97Var != null && k97Var.x3()) {
            ab6 ab6Var = this.U;
            qd2 qd2Var = this.c;
            if (ab6Var == null) {
                this.U = new ab6(qd2Var);
            }
            int action = motionEvent.getAction();
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            if ((action == 1 || action == 0) && this.R != null && (staticLayout = this.t) != null && (i = y - this.S) > 0) {
                int offsetForHorizontal = this.t.getOffsetForHorizontal(staticLayout.getLineForVertical(i - ul.M(10.0f)), x - this.T);
                ClickableSpan[] clickableSpanArr = (ClickableSpan[]) this.R.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                if (clickableSpanArr.length != 0) {
                    if (action == 1) {
                        this.U.e(true);
                        clickableSpanArr[0].onClick(qd2Var);
                        return true;
                    }
                    eb6 eb6Var = new eb6(clickableSpanArr[0], null, x, y, 0);
                    this.U.a(eb6Var, null);
                    try {
                        int spanStart = this.R.getSpanStart(clickableSpanArr[0]);
                        ta6 b = eb6Var.b();
                        b.e(this.t, spanStart, this.T, this.S);
                        this.t.getSelectionPath(spanStart, this.R.getSpanEnd(clickableSpanArr[0]), b);
                        return true;
                    } catch (Exception e) {
                        if4.g(e, true);
                        return true;
                    }
                }
                this.U.e(true);
                qd2Var.invalidate();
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
                    if (qd2Var.getDelegate() != null) {
                        qd2Var.getDelegate().g0(qd2Var, this.O);
                    }
                    qd2Var.playSoundEffect(0);
                    c(false);
                    this.P = false;
                }
                if (this.Q) {
                    this.Q = false;
                    k97 k97Var2 = this.M;
                    if (k97Var2 != null && k97Var2.k != null) {
                        ro0.e(k97Var2, new og2(k97Var2, (byte) 6), new en0((byte) 1));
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

    public final void b(Canvas canvas, int i, int i2, nvb nvbVar) {
        float f;
        TextPaint textPaint;
        float f2;
        float f3;
        gh7 gh7Var;
        int w0;
        int i3;
        k97 k97Var = this.M;
        if (k97Var != null && k97Var.x3()) {
            kg0 kg0Var = this.L;
            qd2 qd2Var = this.c;
            ur5 ur5Var = null;
            if (kg0Var == null) {
                int x0 = svb.x0(null, svb.i6, false);
                this.K = x0;
                kg0 Y = svb.Y(x0, 12, 12);
                this.L = Y;
                Y.setCallback(qd2Var);
            }
            this.y.setColor(svb.o2.getColor());
            this.z.setColor(svb.x0(null, svb.q5, false));
            this.A.setColor(svb.o2.getColor());
            boolean P3 = this.M.P3();
            TextPaint textPaint2 = this.x;
            if (P3) {
                int i4 = svb.Ob;
                textPaint2.setColor(svb.w0(i4, nvbVar));
                this.B.setColor(svb.w0(i4, nvbVar));
                this.C.setColor(svb.w0(svb.Rb, nvbVar));
            } else {
                int i5 = svb.Bd;
                textPaint2.setColor(svb.w0(i5, nvbVar));
                this.B.setColor(svb.w0(i5, nvbVar));
                this.C.setColor(svb.w0(svb.Ld, nvbVar));
            }
            if (this.N) {
                this.B.setColor(svb.w0(svb.Uk, nvbVar));
            }
            canvas.save();
            int M = i2 - ul.M(4.0f);
            float f4 = M;
            canvas.translate(f4, i);
            this.I.set(M, i, this.m + M, this.l + i);
            canvas.saveLayer(0.0f, 0.0f, this.m, this.l, this.D, 31);
            this.d.h(canvas, null);
            float f5 = this.m / 2.0f;
            float M2 = ul.M(106.0f);
            int M3 = ul.M(12.0f) + this.H.width();
            int M4 = ul.M(10.0f) + this.H.height();
            this.F.set(f5 - ((ul.M(2.0f) + M3) / 2.0f), M2 - ((ul.M(2.0f) + M4) / 2.0f), ((ul.M(2.0f) + M3) / 2.0f) + f5, ((ul.M(2.0f) + M4) / 2.0f) + M2);
            canvas.drawRoundRect(this.F, ul.M(11.0f), ul.M(11.0f), this.E);
            float f6 = M3 / 2.0f;
            float f7 = M4 / 2.0f;
            this.F.set(f5 - f6, M2 - f7, f5 + f6, M2 + f7);
            canvas.drawRoundRect(this.F, ul.M(10.0f), ul.M(10.0f), this.B);
            Drawable drawable = this.p;
            if (drawable != null) {
                drawable.setBounds(ul.M(5.0f) + ((int) this.F.left), ((int) this.F.centerY()) - ul.M(6.96f), ul.M(21.24f) + ((int) this.F.left), ul.M(6.96f) + ((int) this.F.centerY()));
                this.p.draw(canvas);
            }
            String str = this.q;
            float centerX = this.F.centerX();
            if (this.N) {
                f = 8.0f;
            } else {
                f = 0.0f;
            }
            float M5 = centerX + ul.M(f);
            float centerY = this.F.centerY() + ul.M(4.0f);
            if (this.N) {
                textPaint = this.w;
            } else {
                textPaint = this.v;
            }
            canvas.drawText(str, M5, centerY, textPaint);
            canvas.restore();
            canvas.translate(0.0f, ul.M(128.0f));
            int M6 = ul.M(128.0f) + i;
            this.S = this.n + M6;
            this.T = (int) ((this.r / 2.0f) + f4);
            canvas.save();
            canvas.translate(this.r / 2.0f, 0.0f);
            this.s.draw(canvas);
            canvas.translate(0.0f, this.n);
            this.t.draw(canvas);
            canvas.restore();
            float f8 = 6.0f;
            canvas.translate(0.0f, ul.M(6.0f) + this.o);
            int w = to9.w(6.0f, this.o, M6);
            int i6 = 0;
            int i7 = 0;
            while (true) {
                boolean[] zArr = this.k;
                if (i6 >= zArr.length) {
                    break;
                } else if (zArr[i6]) {
                    canvas.save();
                    int i8 = i6;
                    float f9 = 0.0f;
                    while (true) {
                        f3 = f8;
                        f9 += this.h[i8] + ul.M(40.0f);
                        i8++;
                        boolean[] zArr2 = this.k;
                        if (i8 >= zArr2.length || this.i[i8] || !zArr2[i8]) {
                            break;
                        }
                        f8 = f3;
                    }
                    float f10 = f5 - (f9 / 2.0f);
                    canvas.translate(f10, 0.0f);
                    int i9 = ((int) f10) + M;
                    int i10 = i6;
                    while (true) {
                        TLRPC.User user = this.g[i10];
                        if (this.M.P3()) {
                            w0 = svb.w0(svb.Ob, nvbVar);
                        } else {
                            int f11 = ijc.f(user);
                            if (f11 < 7) {
                                w0 = svb.w0(svb.r8[f11], nvbVar);
                            } else {
                                hh7 hh7Var = qh7.s1(uic.t0).H3;
                                if (hh7Var == null) {
                                    gh7Var = ur5Var;
                                } else {
                                    gh7Var = hh7Var.d(f11);
                                }
                                if (gh7Var != 0) {
                                    w0 = gh7Var.f();
                                } else {
                                    w0 = svb.w0(svb.r8[0], nvbVar);
                                }
                            }
                        }
                        int i11 = this.O;
                        if (i11 >= 0 && i11 == i10) {
                            i3 = w0;
                        } else {
                            i3 = i7;
                        }
                        this.x.setColor(w0);
                        this.C.setColor(w0);
                        this.C.setAlpha(25);
                        this.a[i10].h(canvas, ur5Var);
                        CharSequence charSequence = this.f[i10];
                        int i12 = i9;
                        canvas.drawText(charSequence, 0, charSequence.length(), ul.M(30.0f), ul.M(16.0f), this.x);
                        this.G.set(0.0f, 0.0f, this.h[i10] + ul.M(40.0f), ul.M(24.0f));
                        canvas.drawRoundRect(this.G, ul.M(12.0f), ul.M(12.0f), this.C);
                        float f12 = i12;
                        this.j[i10].set(i12, w, (int) (this.G.width() + f12), ul.M(24.0f) + w);
                        canvas.translate(this.G.width() + ul.M(f3), 0.0f);
                        i9 = (int) (this.G.width() + ul.M(f3) + f12);
                        i10++;
                        boolean[] zArr3 = this.k;
                        if (i10 >= zArr3.length || this.i[i10] || !zArr3[i10]) {
                            break;
                        }
                        i7 = i3;
                        ur5Var = null;
                    }
                    canvas.restore();
                    canvas.translate(0.0f, ul.M(30.0f));
                    w += ul.M(30.0f);
                    i6 = i10;
                    i7 = i3;
                    ur5Var = null;
                    f8 = f3;
                } else {
                    i6++;
                    ur5Var = null;
                }
            }
            canvas.translate(0.0f, ul.M(f8));
            canvas.save();
            canvas.translate(this.r / 2.0f, 0.0f);
            this.u.draw(canvas);
            canvas.restore();
            canvas.restore();
            if (this.O >= 0) {
                if (svb.I.o()) {
                    f2 = 0.12f;
                } else {
                    f2 = 0.1f;
                }
                int r1 = svb.r1(f2, i7);
                if (this.K != r1) {
                    kg0 kg0Var2 = this.L;
                    this.K = r1;
                    svb.H1(kg0Var2, r1, true);
                }
                this.L.setBounds(this.j[this.O]);
                this.L.setCallback(qd2Var);
            }
            ab6 ab6Var = this.U;
            if (ab6Var != null && ab6Var.g(canvas)) {
                qd2Var.invalidate();
            }
        }
    }

    public final void c(boolean z) {
        k97 k97Var = this.M;
        if (k97Var != null && k97Var.x3() && this.L != null) {
            ab6 ab6Var = this.U;
            if (ab6Var != null) {
                ab6Var.e(true);
            }
            kg0 kg0Var = this.L;
            qd2 qd2Var = this.c;
            if (z) {
                kg0Var.setCallback(new bo(this, (byte) 6));
                this.L.setState(this.J);
                qd2Var.invalidate();
                return;
            }
            kg0Var.setState(StateSet.NOTHING);
            qd2Var.invalidate();
        }
    }

    public final void d(int i, k97 k97Var) {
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
        if (k97Var.x3()) {
            this.M = k97Var;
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
                imageReceiver.A1 = true;
                Paint paint = this.E;
                PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
                paint.setXfermode(new PorterDuffXfermode(mode));
                this.v.setTypeface(ul.o());
                this.v.setXfermode(new PorterDuffXfermode(mode));
                this.v.setTextSize(ul.M(12.0f));
                TextPaint textPaint = this.v;
                Paint.Align align = Paint.Align.CENTER;
                textPaint.setTextAlign(align);
                this.w.setTypeface(ul.o());
                this.w.setTextSize(ul.M(12.0f));
                this.w.setTextAlign(align);
                this.w.setColor(-1);
                this.x.setTypeface(ul.o());
                this.x.setTextSize(ul.M(13.0f));
                this.A.setTextSize(ul.M(13.0f));
                this.y.setTextSize(ul.M(14.0f));
                this.z.setTextSize(ul.M(14.0f));
                this.z.setTextAlign(align);
            }
            if (this.a == null) {
                this.a = new ImageReceiver[10];
                this.b = new uc0[10];
                this.k = new boolean[10];
                int i2 = 0;
                while (true) {
                    ImageReceiver[] imageReceiverArr = this.a;
                    if (i2 >= imageReceiverArr.length) {
                        break;
                    }
                    imageReceiverArr[i2] = new ImageReceiver(this.c);
                    ImageReceiver imageReceiver2 = this.a[i2];
                    imageReceiver2.A1 = true;
                    imageReceiver2.q0(ul.M(12.0f));
                    this.b[i2] = new uc0((nvb) null);
                    this.b[i2].s(ul.M(18.0f));
                    this.j[i2] = new Rect();
                    i2++;
                }
            }
            this.d.v0 = false;
            d99 d99Var = this.e;
            if (d99Var == null) {
                d99Var = new d99(2131624041, ul.M(120.0f), ul.M(120.0f));
                this.e = d99Var;
            }
            this.d.g0(d99Var);
            TLRPC.TL_messageMediaGiveawayResults tL_messageMediaGiveawayResults = (TLRPC.TL_messageMediaGiveawayResults) k97Var.k.media;
            int size = tL_messageMediaGiveawayResults.winners.size();
            ImageReceiver[] imageReceiverArr2 = this.a;
            if (imageReceiverArr2.length < size) {
                int length = imageReceiverArr2.length;
                this.a = (ImageReceiver[]) Arrays.copyOf(imageReceiverArr2, size);
                this.b = (uc0[]) Arrays.copyOf(this.b, size);
                this.k = Arrays.copyOf(this.k, size);
                this.f = (CharSequence[]) Arrays.copyOf(this.f, size);
                this.h = Arrays.copyOf(this.h, size);
                this.i = Arrays.copyOf(this.i, size);
                this.j = (Rect[]) Arrays.copyOf(this.j, size);
                this.g = (TLRPC.User[]) Arrays.copyOf(this.g, size);
                for (int i3 = length - 1; i3 < size; i3++) {
                    this.a[i3] = new ImageReceiver(this.c);
                    ImageReceiver imageReceiver3 = this.a[i3];
                    imageReceiver3.A1 = true;
                    imageReceiver3.q0(ul.M(12.0f));
                    this.b[i3] = new uc0((nvb) null);
                    this.b[i3].s(ul.M(18.0f));
                    this.j[i3] = new Rect();
                }
            }
            int M = ul.M(90.0f);
            int M2 = ul.M(230.0f);
            SpannableStringBuilder U2 = ul.U2(fg6.M0(2131753372, "BoostingGiveawayResultsMsgWinnersSelected"));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(U2);
            spannableStringBuilder.setSpan(new RelativeSizeSpan(1.05f), 0, U2.length(), 33);
            this.R = new SpannableStringBuilder();
            SpannableStringBuilder P2 = ul.P2(fg6.J0(tL_messageMediaGiveawayResults.winners_count, "BoostingGiveawayResultsMsgWinnersTitle"), svb.Xc, 0, new c25(this, k97Var, tL_messageMediaGiveawayResults, (byte) 0), null);
            this.R.append((CharSequence) ul.I2(P2, ul.U2("**" + tL_messageMediaGiveawayResults.winners_count + "**"), "%1$d"));
            this.R.append((CharSequence) "\n\n");
            this.R.setSpan(new RelativeSizeSpan(0.4f), this.R.length() - 1, this.R.length(), 33);
            SpannableStringBuilder U22 = ul.U2(fg6.J0(tL_messageMediaGiveawayResults.winners_count, "BoostingGiveawayResultsMsgWinners"));
            this.R.append((CharSequence) U22);
            this.R.setSpan(new RelativeSizeSpan(1.05f), P2.length() + 2, U22.length() + P2.length() + 2, 33);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            if (tL_messageMediaGiveawayResults.winners_count != tL_messageMediaGiveawayResults.winners.size()) {
                spannableStringBuilder2.append((CharSequence) ul.U2(fg6.G(tL_messageMediaGiveawayResults.winners_count - tL_messageMediaGiveawayResults.winners.size(), "BoostingGiveawayResultsMsgAllAndMoreWinners", new Object[0])));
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
                spannableStringBuilder2.append((CharSequence) fg6.H(' ', "BoostingStarsGiveawayResultsMsgAllWinnersReceivedLinks", (int) tL_messageMediaGiveawayResults.stars));
            } else {
                spannableStringBuilder2.append((CharSequence) fg6.M0(2131753374, null));
            }
            TextPaint textPaint2 = this.y;
            Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            this.s = d8b.c(spannableStringBuilder, textPaint2, M2, alignment, ul.M(2.0f), truncateAt, M2, 10, true);
            this.t = d8b.c(this.R, this.y, M2, alignment, ul.M(2.0f), truncateAt, M2, 10, true);
            this.u = d8b.c(spannableStringBuilder2, this.y, M2, alignment, ul.M(3.0f), truncateAt, M2, 10, true);
            int max = Math.max(i, M2);
            this.r = max - M2;
            float f2 = max;
            float f3 = M;
            float f4 = f3 / 2.0f;
            this.d.i0((f2 / 2.0f) - f4, ul.M(70.0f) - f4, f3, f3);
            StaticLayout staticLayout = this.s;
            int M3 = ul.M(5.0f) + staticLayout.getLineBottom(staticLayout.getLineCount() - 1);
            this.n = M3;
            StaticLayout staticLayout2 = this.t;
            this.o = staticLayout2.getLineBottom(staticLayout2.getLineCount() - 1) + M3;
            StaticLayout staticLayout3 = this.u;
            int lineBottom = this.l + this.o + staticLayout3.getLineBottom(staticLayout3.getLineCount() - 1);
            this.l = lineBottom;
            this.l = ul.M(128.0f) + lineBottom;
            this.m = max;
            if (this.N) {
                if (this.p == null) {
                    this.p = f10.e(a.b, 2131231129);
                }
                str = fg6.E((int) tL_messageMediaGiveawayResults.stars, ',');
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
                rect.right = ul.M(20.0f) + rect.right;
            }
            Arrays.fill(this.k, false);
            this.l = ul.M(30.0f) + this.l;
            ArrayList arrayList = new ArrayList(tL_messageMediaGiveawayResults.winners.size());
            ArrayList<Long> arrayList2 = tL_messageMediaGiveawayResults.winners;
            int size2 = arrayList2.size();
            int i4 = 0;
            while (i4 < size2) {
                Long l = arrayList2.get(i4);
                i4++;
                Long l2 = l;
                if (qh7.s1(uic.t0).X1(l2) != null) {
                    arrayList.add(l2);
                }
            }
            int i5 = 0;
            float f6 = 0.0f;
            while (i5 < arrayList.size()) {
                Long l3 = (Long) arrayList.get(i5);
                long longValue = l3.longValue();
                TLRPC.User X1 = qh7.s1(uic.t0).X1(l3);
                if (X1 != null) {
                    this.k[i5] = true;
                    this.g[i5] = X1;
                    f = f5;
                    this.f[i5] = TextUtils.ellipsize(yx3.m(ijc.r(X1), this.x.getFontMetricsInt(), false, null, 0), this.x, 0.8f * f2, TextUtils.TruncateAt.END);
                    float[] fArr = this.h;
                    TextPaint textPaint3 = this.x;
                    CharSequence charSequence = this.f[i5];
                    fArr[i5] = textPaint3.measureText(charSequence, 0, charSequence.length());
                    float M4 = this.h[i5] + ul.M(40.0f);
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
                            this.l = ul.M(30.0f) + this.l;
                            f6 = M4;
                        }
                    } else {
                        zArr[i5] = false;
                    }
                    this.b[i5].q(X1);
                    this.a[i5].U(X1, this.b[i5], null);
                    this.a[i5].i0(0.0f, 0.0f, ul.M(24.0f), ul.M(24.0f));
                } else {
                    f = f5;
                    this.g[i5] = null;
                    this.k[i5] = false;
                    this.f[i5] = "";
                    this.i[i5] = false;
                    this.h[i5] = ul.M(f);
                    this.b[i5].j(longValue, "", "", null);
                }
                i5++;
                f5 = f;
            }
        }
    }
}
