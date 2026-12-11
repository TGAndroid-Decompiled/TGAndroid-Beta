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
public final class i35 {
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
    public pg0 L;
    public ca7 M;
    public boolean N;
    public SpannableStringBuilder R;
    public int S;
    public int T;
    public ec6 U;
    public ImageReceiver[] a;
    public zc0[] b;
    public final td2 c;
    public ImageReceiver d;
    public z99 e;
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

    public i35(td2 td2Var) {
        this.c = td2Var;
    }

    public final boolean a(MotionEvent motionEvent) {
        StaticLayout staticLayout;
        int i;
        ca7 ca7Var = this.M;
        if (ca7Var != null && ca7Var.x3()) {
            ec6 ec6Var = this.U;
            td2 td2Var = this.c;
            if (ec6Var == null) {
                this.U = new ec6(td2Var);
            }
            int action = motionEvent.getAction();
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            if ((action == 1 || action == 0) && this.R != null && (staticLayout = this.t) != null && (i = y - this.S) > 0) {
                int offsetForHorizontal = this.t.getOffsetForHorizontal(staticLayout.getLineForVertical(i - am.M(10.0f)), x - this.T);
                ClickableSpan[] clickableSpanArr = (ClickableSpan[]) this.R.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                if (clickableSpanArr.length != 0) {
                    if (action == 1) {
                        this.U.e(true);
                        clickableSpanArr[0].onClick(td2Var);
                        return true;
                    }
                    ic6 ic6Var = new ic6(clickableSpanArr[0], null, x, y, 0);
                    this.U.a(ic6Var, null);
                    try {
                        int spanStart = this.R.getSpanStart(clickableSpanArr[0]);
                        xb6 b = ic6Var.b();
                        b.e(this.t, spanStart, this.T, this.S);
                        this.t.getSelectionPath(spanStart, this.R.getSpanEnd(clickableSpanArr[0]), b);
                        return true;
                    } catch (Exception e) {
                        lf4.g(e, true);
                        return true;
                    }
                }
                this.U.e(true);
                td2Var.invalidate();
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
                    if (td2Var.getDelegate() != null) {
                        td2Var.getDelegate().g0(td2Var, this.O);
                    }
                    td2Var.playSoundEffect(0);
                    c(false);
                    this.P = false;
                }
                if (this.Q) {
                    this.Q = false;
                    ca7 ca7Var2 = this.M;
                    if (ca7Var2 != null && ca7Var2.k != null) {
                        xo0.e(ca7Var2, new rg2(ca7Var2, (byte) 6), new jn0((byte) 1));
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

    public final void b(Canvas canvas, int i, int i2, ewb ewbVar) {
        float f;
        TextPaint textPaint;
        float f2;
        float f3;
        ai7 ai7Var;
        int w0;
        int i3;
        ca7 ca7Var = this.M;
        if (ca7Var != null && ca7Var.x3()) {
            pg0 pg0Var = this.L;
            td2 td2Var = this.c;
            xs5 xs5Var = null;
            if (pg0Var == null) {
                int x0 = jwb.x0(null, jwb.i6, false);
                this.K = x0;
                pg0 Y = jwb.Y(x0, 12, 12);
                this.L = Y;
                Y.setCallback(td2Var);
            }
            this.y.setColor(jwb.o2.getColor());
            this.z.setColor(jwb.x0(null, jwb.q5, false));
            this.A.setColor(jwb.o2.getColor());
            boolean P3 = this.M.P3();
            TextPaint textPaint2 = this.x;
            if (P3) {
                int i4 = jwb.Ob;
                textPaint2.setColor(jwb.w0(i4, ewbVar));
                this.B.setColor(jwb.w0(i4, ewbVar));
                this.C.setColor(jwb.w0(jwb.Rb, ewbVar));
            } else {
                int i5 = jwb.Bd;
                textPaint2.setColor(jwb.w0(i5, ewbVar));
                this.B.setColor(jwb.w0(i5, ewbVar));
                this.C.setColor(jwb.w0(jwb.Ld, ewbVar));
            }
            if (this.N) {
                this.B.setColor(jwb.w0(jwb.Uk, ewbVar));
            }
            canvas.save();
            int M = i2 - am.M(4.0f);
            float f4 = M;
            canvas.translate(f4, i);
            this.I.set(M, i, this.m + M, this.l + i);
            canvas.saveLayer(0.0f, 0.0f, this.m, this.l, this.D, 31);
            this.d.h(canvas, null);
            float f5 = this.m / 2.0f;
            float M2 = am.M(106.0f);
            int M3 = am.M(12.0f) + this.H.width();
            int M4 = am.M(10.0f) + this.H.height();
            this.F.set(f5 - ((am.M(2.0f) + M3) / 2.0f), M2 - ((am.M(2.0f) + M4) / 2.0f), ((am.M(2.0f) + M3) / 2.0f) + f5, ((am.M(2.0f) + M4) / 2.0f) + M2);
            canvas.drawRoundRect(this.F, am.M(11.0f), am.M(11.0f), this.E);
            float f6 = M3 / 2.0f;
            float f7 = M4 / 2.0f;
            this.F.set(f5 - f6, M2 - f7, f5 + f6, M2 + f7);
            canvas.drawRoundRect(this.F, am.M(10.0f), am.M(10.0f), this.B);
            Drawable drawable = this.p;
            if (drawable != null) {
                drawable.setBounds(am.M(5.0f) + ((int) this.F.left), ((int) this.F.centerY()) - am.M(6.96f), am.M(21.24f) + ((int) this.F.left), am.M(6.96f) + ((int) this.F.centerY()));
                this.p.draw(canvas);
            }
            String str = this.q;
            float centerX = this.F.centerX();
            if (this.N) {
                f = 8.0f;
            } else {
                f = 0.0f;
            }
            float M5 = centerX + am.M(f);
            float centerY = this.F.centerY() + am.M(4.0f);
            if (this.N) {
                textPaint = this.w;
            } else {
                textPaint = this.v;
            }
            canvas.drawText(str, M5, centerY, textPaint);
            canvas.restore();
            canvas.translate(0.0f, am.M(128.0f));
            int M6 = am.M(128.0f) + i;
            this.S = this.n + M6;
            this.T = (int) ((this.r / 2.0f) + f4);
            canvas.save();
            canvas.translate(this.r / 2.0f, 0.0f);
            this.s.draw(canvas);
            canvas.translate(0.0f, this.n);
            this.t.draw(canvas);
            canvas.restore();
            float f8 = 6.0f;
            canvas.translate(0.0f, am.M(6.0f) + this.o);
            int w = gp9.w(6.0f, this.o, M6);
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
                        f9 += this.h[i8] + am.M(40.0f);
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
                            w0 = jwb.w0(jwb.Ob, ewbVar);
                        } else {
                            int f11 = rjc.f(user);
                            if (f11 < 7) {
                                w0 = jwb.w0(jwb.r8[f11], ewbVar);
                            } else {
                                bi7 bi7Var = li7.s1(djc.t0).H3;
                                if (bi7Var == null) {
                                    ai7Var = xs5Var;
                                } else {
                                    ai7Var = bi7Var.d(f11);
                                }
                                if (ai7Var != 0) {
                                    w0 = ai7Var.f();
                                } else {
                                    w0 = jwb.w0(jwb.r8[0], ewbVar);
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
                        this.a[i10].h(canvas, xs5Var);
                        CharSequence charSequence = this.f[i10];
                        int i12 = i9;
                        canvas.drawText(charSequence, 0, charSequence.length(), am.M(30.0f), am.M(16.0f), this.x);
                        this.G.set(0.0f, 0.0f, this.h[i10] + am.M(40.0f), am.M(24.0f));
                        canvas.drawRoundRect(this.G, am.M(12.0f), am.M(12.0f), this.C);
                        float f12 = i12;
                        this.j[i10].set(i12, w, (int) (this.G.width() + f12), am.M(24.0f) + w);
                        canvas.translate(this.G.width() + am.M(f3), 0.0f);
                        i9 = (int) (this.G.width() + am.M(f3) + f12);
                        i10++;
                        boolean[] zArr3 = this.k;
                        if (i10 >= zArr3.length || this.i[i10] || !zArr3[i10]) {
                            break;
                        }
                        i7 = i3;
                        xs5Var = null;
                    }
                    canvas.restore();
                    canvas.translate(0.0f, am.M(30.0f));
                    w += am.M(30.0f);
                    i6 = i10;
                    i7 = i3;
                    xs5Var = null;
                    f8 = f3;
                } else {
                    i6++;
                    xs5Var = null;
                }
            }
            canvas.translate(0.0f, am.M(f8));
            canvas.save();
            canvas.translate(this.r / 2.0f, 0.0f);
            this.u.draw(canvas);
            canvas.restore();
            canvas.restore();
            if (this.O >= 0) {
                if (jwb.I.o()) {
                    f2 = 0.12f;
                } else {
                    f2 = 0.1f;
                }
                int r1 = jwb.r1(f2, i7);
                if (this.K != r1) {
                    pg0 pg0Var2 = this.L;
                    this.K = r1;
                    jwb.H1(pg0Var2, r1, true);
                }
                this.L.setBounds(this.j[this.O]);
                this.L.setCallback(td2Var);
            }
            ec6 ec6Var = this.U;
            if (ec6Var != null && ec6Var.g(canvas)) {
                td2Var.invalidate();
            }
        }
    }

    public final void c(boolean z) {
        ca7 ca7Var = this.M;
        if (ca7Var != null && ca7Var.x3() && this.L != null) {
            ec6 ec6Var = this.U;
            if (ec6Var != null) {
                ec6Var.e(true);
            }
            pg0 pg0Var = this.L;
            td2 td2Var = this.c;
            if (z) {
                pg0Var.setCallback(new jo(this, (byte) 6));
                this.L.setState(this.J);
                td2Var.invalidate();
                return;
            }
            pg0Var.setState(StateSet.NOTHING);
            td2Var.invalidate();
        }
    }

    public final void d(int i, ca7 ca7Var) {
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
        if (ca7Var.x3()) {
            this.M = ca7Var;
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
                this.v.setTypeface(am.o());
                this.v.setXfermode(new PorterDuffXfermode(mode));
                this.v.setTextSize(am.M(12.0f));
                TextPaint textPaint = this.v;
                Paint.Align align = Paint.Align.CENTER;
                textPaint.setTextAlign(align);
                this.w.setTypeface(am.o());
                this.w.setTextSize(am.M(12.0f));
                this.w.setTextAlign(align);
                this.w.setColor(-1);
                this.x.setTypeface(am.o());
                this.x.setTextSize(am.M(13.0f));
                this.A.setTextSize(am.M(13.0f));
                this.y.setTextSize(am.M(14.0f));
                this.z.setTextSize(am.M(14.0f));
                this.z.setTextAlign(align);
            }
            if (this.a == null) {
                this.a = new ImageReceiver[10];
                this.b = new zc0[10];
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
                    imageReceiver2.q0(am.M(12.0f));
                    this.b[i2] = new zc0((ewb) null);
                    this.b[i2].s(am.M(18.0f));
                    this.j[i2] = new Rect();
                    i2++;
                }
            }
            this.d.v0 = false;
            z99 z99Var = this.e;
            if (z99Var == null) {
                z99Var = new z99(2131624041, am.M(120.0f), am.M(120.0f));
                this.e = z99Var;
            }
            this.d.g0(z99Var);
            TLRPC.TL_messageMediaGiveawayResults tL_messageMediaGiveawayResults = (TLRPC.TL_messageMediaGiveawayResults) ca7Var.k.media;
            int size = tL_messageMediaGiveawayResults.winners.size();
            ImageReceiver[] imageReceiverArr2 = this.a;
            if (imageReceiverArr2.length < size) {
                int length = imageReceiverArr2.length;
                this.a = (ImageReceiver[]) Arrays.copyOf(imageReceiverArr2, size);
                this.b = (zc0[]) Arrays.copyOf(this.b, size);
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
                    imageReceiver3.q0(am.M(12.0f));
                    this.b[i3] = new zc0((ewb) null);
                    this.b[i3].s(am.M(18.0f));
                    this.j[i3] = new Rect();
                }
            }
            int M = am.M(90.0f);
            int M2 = am.M(230.0f);
            SpannableStringBuilder V2 = am.V2(jh6.M0(2131753373, "BoostingGiveawayResultsMsgWinnersSelected"));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(V2);
            spannableStringBuilder.setSpan(new RelativeSizeSpan(1.05f), 0, V2.length(), 33);
            this.R = new SpannableStringBuilder();
            SpannableStringBuilder Q2 = am.Q2(jh6.J0(tL_messageMediaGiveawayResults.winners_count, "BoostingGiveawayResultsMsgWinnersTitle"), jwb.Xc, 0, new h35(this, ca7Var, tL_messageMediaGiveawayResults, (byte) 0), null);
            this.R.append((CharSequence) am.J2(Q2, am.V2("**" + tL_messageMediaGiveawayResults.winners_count + "**"), "%1$d"));
            this.R.append((CharSequence) "\n\n");
            this.R.setSpan(new RelativeSizeSpan(0.4f), this.R.length() - 1, this.R.length(), 33);
            SpannableStringBuilder V22 = am.V2(jh6.J0(tL_messageMediaGiveawayResults.winners_count, "BoostingGiveawayResultsMsgWinners"));
            this.R.append((CharSequence) V22);
            this.R.setSpan(new RelativeSizeSpan(1.05f), Q2.length() + 2, V22.length() + Q2.length() + 2, 33);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            if (tL_messageMediaGiveawayResults.winners_count != tL_messageMediaGiveawayResults.winners.size()) {
                spannableStringBuilder2.append((CharSequence) am.V2(jh6.G(tL_messageMediaGiveawayResults.winners_count - tL_messageMediaGiveawayResults.winners.size(), "BoostingGiveawayResultsMsgAllAndMoreWinners", new Object[0])));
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
                spannableStringBuilder2.append((CharSequence) jh6.H(' ', "BoostingStarsGiveawayResultsMsgAllWinnersReceivedLinks", (int) tL_messageMediaGiveawayResults.stars));
            } else {
                spannableStringBuilder2.append((CharSequence) jh6.M0(2131753375, null));
            }
            TextPaint textPaint2 = this.y;
            Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            this.s = u8b.c(spannableStringBuilder, textPaint2, M2, alignment, am.M(2.0f), truncateAt, M2, 10, true);
            this.t = u8b.c(this.R, this.y, M2, alignment, am.M(2.0f), truncateAt, M2, 10, true);
            this.u = u8b.c(spannableStringBuilder2, this.y, M2, alignment, am.M(3.0f), truncateAt, M2, 10, true);
            int max = Math.max(i, M2);
            this.r = max - M2;
            float f2 = max;
            float f3 = M;
            float f4 = f3 / 2.0f;
            this.d.i0((f2 / 2.0f) - f4, am.M(70.0f) - f4, f3, f3);
            StaticLayout staticLayout = this.s;
            int M3 = am.M(5.0f) + staticLayout.getLineBottom(staticLayout.getLineCount() - 1);
            this.n = M3;
            StaticLayout staticLayout2 = this.t;
            this.o = staticLayout2.getLineBottom(staticLayout2.getLineCount() - 1) + M3;
            StaticLayout staticLayout3 = this.u;
            int lineBottom = this.l + this.o + staticLayout3.getLineBottom(staticLayout3.getLineCount() - 1);
            this.l = lineBottom;
            this.l = am.M(128.0f) + lineBottom;
            this.m = max;
            if (this.N) {
                if (this.p == null) {
                    this.p = j10.e(a.b, 2131231129);
                }
                str = jh6.E((int) tL_messageMediaGiveawayResults.stars, ',');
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
                rect.right = am.M(20.0f) + rect.right;
            }
            Arrays.fill(this.k, false);
            this.l = am.M(30.0f) + this.l;
            ArrayList arrayList = new ArrayList(tL_messageMediaGiveawayResults.winners.size());
            ArrayList<Long> arrayList2 = tL_messageMediaGiveawayResults.winners;
            int size2 = arrayList2.size();
            int i4 = 0;
            while (i4 < size2) {
                Long l = arrayList2.get(i4);
                i4++;
                Long l2 = l;
                if (li7.s1(djc.t0).X1(l2) != null) {
                    arrayList.add(l2);
                }
            }
            int i5 = 0;
            float f6 = 0.0f;
            while (i5 < arrayList.size()) {
                Long l3 = (Long) arrayList.get(i5);
                long longValue = l3.longValue();
                TLRPC.User X1 = li7.s1(djc.t0).X1(l3);
                if (X1 != null) {
                    this.k[i5] = true;
                    this.g[i5] = X1;
                    f = f5;
                    this.f[i5] = TextUtils.ellipsize(ay3.m(rjc.r(X1), this.x.getFontMetricsInt(), false, null, 0), this.x, 0.8f * f2, TextUtils.TruncateAt.END);
                    float[] fArr = this.h;
                    TextPaint textPaint3 = this.x;
                    CharSequence charSequence = this.f[i5];
                    fArr[i5] = textPaint3.measureText(charSequence, 0, charSequence.length());
                    float M4 = this.h[i5] + am.M(40.0f);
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
                            this.l = am.M(30.0f) + this.l;
                            f6 = M4;
                        }
                    } else {
                        zArr[i5] = false;
                    }
                    this.b[i5].q(X1);
                    this.a[i5].U(X1, this.b[i5], null);
                    this.a[i5].i0(0.0f, 0.0f, am.M(24.0f), am.M(24.0f));
                } else {
                    f = f5;
                    this.g[i5] = null;
                    this.k[i5] = false;
                    this.f[i5] = "";
                    this.i[i5] = false;
                    this.h[i5] = am.M(f);
                    this.b[i5].j(longValue, "", "", null);
                }
                i5++;
                f5 = f;
            }
        }
    }
}
