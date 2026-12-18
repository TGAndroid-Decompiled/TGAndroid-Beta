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
public final class b85 {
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
    public w2a L;
    public ug7 M;
    public boolean N;
    public SpannableStringBuilder R;
    public int S;
    public int T;
    public ji6 U;
    public ImageReceiver[] a;
    public ld0[] b;
    public final bf2 c;
    public ImageReceiver d;
    public bi9 e;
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

    public b85(bf2 bf2Var) {
        this.c = bf2Var;
    }

    public final boolean a(MotionEvent motionEvent) {
        StaticLayout staticLayout;
        int i;
        ug7 ug7Var = this.M;
        if (ug7Var != null && ug7Var.B3()) {
            ji6 ji6Var = this.U;
            bf2 bf2Var = this.c;
            if (ji6Var == null) {
                this.U = new ji6(bf2Var);
            }
            int action = motionEvent.getAction();
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            if ((action == 1 || action == 0) && this.R != null && (staticLayout = this.t) != null && (i = y - this.S) > 0) {
                int offsetForHorizontal = this.t.getOffsetForHorizontal(staticLayout.getLineForVertical(i - cm.M(10.0f)), x - this.T);
                ClickableSpan[] clickableSpanArr = (ClickableSpan[]) this.R.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                if (clickableSpanArr.length != 0) {
                    if (action == 1) {
                        this.U.e(true);
                        clickableSpanArr[0].onClick(bf2Var);
                        return true;
                    }
                    ni6 ni6Var = new ni6(clickableSpanArr[0], null, x, y, 0);
                    this.U.a(ni6Var, null);
                    try {
                        int spanStart = this.R.getSpanStart(clickableSpanArr[0]);
                        ci6 b = ni6Var.b();
                        b.e(this.t, spanStart, this.T, this.S);
                        this.t.getSelectionPath(spanStart, this.R.getSpanEnd(clickableSpanArr[0]), b);
                        return true;
                    } catch (Exception e) {
                        pj4.g(e, true);
                        return true;
                    }
                }
                this.U.e(true);
                bf2Var.invalidate();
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
                    if (bf2Var.getDelegate() != null) {
                        bf2Var.getDelegate().f0(bf2Var, this.O);
                    }
                    bf2Var.playSoundEffect(0);
                    c(false);
                    this.P = false;
                }
                if (this.Q) {
                    this.Q = false;
                    ug7 ug7Var2 = this.M;
                    if (ug7Var2 != null && ug7Var2.k != null) {
                        np0.e(ug7Var2, new di2(ug7Var2, (byte) 5), new ao0((byte) 1));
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

    public final void b(Canvas canvas, int i, int i2, f6c f6cVar) {
        float f;
        TextPaint textPaint;
        float f2;
        boolean[] zArr;
        uo7 d;
        int u0;
        int i3;
        float f3;
        ug7 ug7Var = this.M;
        if (ug7Var != null && ug7Var.B3()) {
            w2a w2aVar = this.L;
            bf2 bf2Var = this.c;
            if (w2aVar == null) {
                int v0 = j6c.v0(null, j6c.c6, false);
                this.K = v0;
                w2a V = j6c.V(v0, 12, 12);
                this.L = V;
                V.setCallback(bf2Var);
            }
            this.y.setColor(j6c.i2.getColor());
            this.z.setColor(j6c.v0(null, j6c.k5, false));
            this.A.setColor(j6c.i2.getColor());
            boolean T3 = this.M.T3();
            TextPaint textPaint2 = this.x;
            if (T3) {
                int i4 = j6c.Ib;
                textPaint2.setColor(j6c.u0(i4, f6cVar));
                this.B.setColor(j6c.u0(i4, f6cVar));
                this.C.setColor(j6c.u0(j6c.Lb, f6cVar));
            } else {
                int i5 = j6c.vd;
                textPaint2.setColor(j6c.u0(i5, f6cVar));
                this.B.setColor(j6c.u0(i5, f6cVar));
                this.C.setColor(j6c.u0(j6c.Fd, f6cVar));
            }
            if (this.N) {
                this.B.setColor(j6c.u0(j6c.Ok, f6cVar));
            }
            canvas.save();
            int M = i2 - cm.M(4.0f);
            float f4 = M;
            canvas.translate(f4, i);
            this.I.set(M, i, this.m + M, this.l + i);
            canvas.saveLayer(0.0f, 0.0f, this.m, this.l, this.D, 31);
            this.d.g(canvas);
            float f5 = this.m / 2.0f;
            float M2 = cm.M(106.0f);
            int M3 = cm.M(12.0f) + this.H.width();
            int M4 = cm.M(10.0f) + this.H.height();
            this.F.set(f5 - ((cm.M(2.0f) + M3) / 2.0f), M2 - ((cm.M(2.0f) + M4) / 2.0f), ((cm.M(2.0f) + M3) / 2.0f) + f5, ((cm.M(2.0f) + M4) / 2.0f) + M2);
            canvas.drawRoundRect(this.F, cm.M(11.0f), cm.M(11.0f), this.E);
            float f6 = M3 / 2.0f;
            float f7 = M4 / 2.0f;
            this.F.set(f5 - f6, M2 - f7, f5 + f6, M2 + f7);
            canvas.drawRoundRect(this.F, cm.M(10.0f), cm.M(10.0f), this.B);
            Drawable drawable = this.p;
            if (drawable != null) {
                drawable.setBounds(cm.M(5.0f) + ((int) this.F.left), ((int) this.F.centerY()) - cm.M(6.96f), cm.M(21.24f) + ((int) this.F.left), cm.M(6.96f) + ((int) this.F.centerY()));
                this.p.draw(canvas);
            }
            String str = this.q;
            float centerX = this.F.centerX();
            if (this.N) {
                f = 8.0f;
            } else {
                f = 0.0f;
            }
            float M5 = centerX + cm.M(f);
            float centerY = this.F.centerY() + cm.M(4.0f);
            if (this.N) {
                textPaint = this.w;
            } else {
                textPaint = this.v;
            }
            canvas.drawText(str, M5, centerY, textPaint);
            canvas.restore();
            canvas.translate(0.0f, cm.M(128.0f));
            int M6 = cm.M(128.0f) + i;
            this.S = this.n + M6;
            this.T = (int) ((this.r / 2.0f) + f4);
            canvas.save();
            canvas.translate(this.r / 2.0f, 0.0f);
            this.s.draw(canvas);
            canvas.translate(0.0f, this.n);
            this.t.draw(canvas);
            canvas.restore();
            float f8 = 6.0f;
            canvas.translate(0.0f, cm.M(6.0f) + this.o);
            int w = le9.w(6.0f, this.o, M6);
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
                        f9 += this.h[i8] + cm.M(40.0f);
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
                        if (this.M.T3()) {
                            u0 = j6c.u0(j6c.Ib, f6cVar);
                        } else {
                            int f11 = muc.f(user);
                            if (f11 < 7) {
                                u0 = j6c.u0(j6c.l8[f11], f6cVar);
                            } else {
                                vo7 vo7Var = ep7.s1(ztc.w0).K3;
                                if (vo7Var == null) {
                                    d = null;
                                } else {
                                    d = vo7Var.d(f11);
                                }
                                if (d != null) {
                                    u0 = d.f();
                                } else {
                                    u0 = j6c.u0(j6c.l8[0], f6cVar);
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
                        canvas.drawText(charSequence, 0, charSequence.length(), cm.M(30.0f), cm.M(16.0f), this.x);
                        this.G.set(0.0f, 0.0f, this.h[i10] + cm.M(40.0f), cm.M(24.0f));
                        canvas.drawRoundRect(this.G, cm.M(12.0f), cm.M(12.0f), this.C);
                        float f12 = i12;
                        this.j[i10].set(i12, w, (int) (this.G.width() + f12), cm.M(24.0f) + w);
                        canvas.translate(this.G.width() + cm.M(f3), 0.0f);
                        i9 = (int) (this.G.width() + cm.M(f3) + f12);
                        i10++;
                        boolean[] zArr3 = this.k;
                        if (i10 >= zArr3.length || this.i[i10] || !zArr3[i10]) {
                            break;
                        }
                        f8 = f3;
                        i7 = i3;
                    }
                    canvas.restore();
                    canvas.translate(0.0f, cm.M(30.0f));
                    w += cm.M(30.0f);
                    f8 = f3;
                    i6 = i10;
                    i7 = i3;
                } else {
                    i6++;
                }
            }
            canvas.translate(0.0f, cm.M(f8));
            canvas.save();
            canvas.translate(this.r / 2.0f, 0.0f);
            this.u.draw(canvas);
            canvas.restore();
            canvas.restore();
            if (this.O >= 0) {
                if (j6c.I.o()) {
                    f2 = 0.12f;
                } else {
                    f2 = 0.1f;
                }
                int p1 = j6c.p1(f2, i7);
                if (this.K != p1) {
                    w2a w2aVar2 = this.L;
                    this.K = p1;
                    j6c.F1(w2aVar2, p1, true);
                }
                this.L.setBounds(this.j[this.O]);
                this.L.setCallback(bf2Var);
            }
            ji6 ji6Var = this.U;
            if (ji6Var != null && ji6Var.g(canvas)) {
                bf2Var.invalidate();
            }
        }
    }

    public final void c(boolean z) {
        ug7 ug7Var = this.M;
        if (ug7Var != null && ug7Var.B3() && this.L != null) {
            ji6 ji6Var = this.U;
            if (ji6Var != null) {
                ji6Var.e(true);
            }
            w2a w2aVar = this.L;
            bf2 bf2Var = this.c;
            if (z) {
                w2aVar.setCallback(new lo(this, (byte) 6));
                this.L.setState(this.J);
                bf2Var.invalidate();
                return;
            }
            w2aVar.setState(StateSet.NOTHING);
            bf2Var.invalidate();
        }
    }

    public final void d(int i, ug7 ug7Var) {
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
        if (ug7Var.B3()) {
            this.M = ug7Var;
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
                this.v.setTypeface(cm.o());
                this.v.setXfermode(new PorterDuffXfermode(mode));
                this.v.setTextSize(cm.M(12.0f));
                TextPaint textPaint = this.v;
                Paint.Align align = Paint.Align.CENTER;
                textPaint.setTextAlign(align);
                this.w.setTypeface(cm.o());
                this.w.setTextSize(cm.M(12.0f));
                this.w.setTextAlign(align);
                this.w.setColor(-1);
                this.x.setTypeface(cm.o());
                this.x.setTextSize(cm.M(13.0f));
                this.A.setTextSize(cm.M(13.0f));
                this.y.setTextSize(cm.M(14.0f));
                this.z.setTextSize(cm.M(14.0f));
                this.z.setTextAlign(align);
            }
            if (this.a == null) {
                this.a = new ImageReceiver[10];
                this.b = new ld0[10];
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
                    imageReceiver2.p0(cm.M(12.0f));
                    this.b[i2] = new ld0((f6c) null);
                    this.b[i2].s(cm.M(18.0f));
                    this.j[i2] = new Rect();
                    i2++;
                }
            }
            this.d.y0 = false;
            bi9 bi9Var = this.e;
            if (bi9Var == null) {
                bi9Var = new bi9(2131624055, cm.M(120.0f), cm.M(120.0f));
                this.e = bi9Var;
            }
            this.d.f0(bi9Var);
            TLRPC.TL_messageMediaGiveawayResults tL_messageMediaGiveawayResults = (TLRPC.TL_messageMediaGiveawayResults) ug7Var.k.media;
            int size = tL_messageMediaGiveawayResults.winners.size();
            ImageReceiver[] imageReceiverArr2 = this.a;
            if (imageReceiverArr2.length < size) {
                int length = imageReceiverArr2.length;
                this.a = (ImageReceiver[]) Arrays.copyOf(imageReceiverArr2, size);
                this.b = (ld0[]) Arrays.copyOf(this.b, size);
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
                    imageReceiver3.p0(cm.M(12.0f));
                    this.b[i3] = new ld0((f6c) null);
                    this.b[i3].s(cm.M(18.0f));
                    this.j[i3] = new Rect();
                }
            }
            int M = cm.M(90.0f);
            int M2 = cm.M(230.0f);
            SpannableStringBuilder V2 = cm.V2(on6.M0(2131753373, "BoostingGiveawayResultsMsgWinnersSelected"));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(V2);
            spannableStringBuilder.setSpan(new RelativeSizeSpan(1.05f), 0, V2.length(), 33);
            this.R = new SpannableStringBuilder();
            SpannableStringBuilder Q2 = cm.Q2(on6.J0(tL_messageMediaGiveawayResults.winners_count, "BoostingGiveawayResultsMsgWinnersTitle"), j6c.Rc, 0, new a85(this, ug7Var, tL_messageMediaGiveawayResults, (byte) 0), null);
            this.R.append((CharSequence) cm.J2(Q2, cm.V2("**" + tL_messageMediaGiveawayResults.winners_count + "**"), "%1$d"));
            this.R.append((CharSequence) "\n\n");
            this.R.setSpan(new RelativeSizeSpan(0.4f), this.R.length() - 1, this.R.length(), 33);
            SpannableStringBuilder V22 = cm.V2(on6.J0(tL_messageMediaGiveawayResults.winners_count, "BoostingGiveawayResultsMsgWinners"));
            this.R.append((CharSequence) V22);
            this.R.setSpan(new RelativeSizeSpan(1.05f), Q2.length() + 2, V22.length() + Q2.length() + 2, 33);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            if (tL_messageMediaGiveawayResults.winners_count != tL_messageMediaGiveawayResults.winners.size()) {
                spannableStringBuilder2.append((CharSequence) cm.V2(on6.G(tL_messageMediaGiveawayResults.winners_count - tL_messageMediaGiveawayResults.winners.size(), "BoostingGiveawayResultsMsgAllAndMoreWinners", new Object[0])));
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
                spannableStringBuilder2.append((CharSequence) on6.H(' ', "BoostingStarsGiveawayResultsMsgAllWinnersReceivedLinks", (int) tL_messageMediaGiveawayResults.stars));
            } else {
                spannableStringBuilder2.append((CharSequence) on6.M0(2131753375, null));
            }
            TextPaint textPaint2 = this.y;
            Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            this.s = gib.c(spannableStringBuilder, textPaint2, M2, alignment, cm.M(2.0f), truncateAt, M2, 10, true);
            this.t = gib.c(this.R, this.y, M2, alignment, cm.M(2.0f), truncateAt, M2, 10, true);
            this.u = gib.c(spannableStringBuilder2, this.y, M2, alignment, cm.M(3.0f), truncateAt, M2, 10, true);
            int max = Math.max(i, M2);
            this.r = max - M2;
            float f2 = max;
            float f3 = M;
            float f4 = f3 / 2.0f;
            this.d.h0((f2 / 2.0f) - f4, cm.M(70.0f) - f4, f3, f3);
            StaticLayout staticLayout = this.s;
            int M3 = cm.M(5.0f) + staticLayout.getLineBottom(staticLayout.getLineCount() - 1);
            this.n = M3;
            StaticLayout staticLayout2 = this.t;
            this.o = staticLayout2.getLineBottom(staticLayout2.getLineCount() - 1) + M3;
            StaticLayout staticLayout3 = this.u;
            int lineBottom = this.l + this.o + staticLayout3.getLineBottom(staticLayout3.getLineCount() - 1);
            this.l = lineBottom;
            this.l = cm.M(128.0f) + lineBottom;
            this.m = max;
            if (this.N) {
                if (this.p == null) {
                    this.p = y40.e(a.b, 2131231129);
                }
                str = on6.E((int) tL_messageMediaGiveawayResults.stars, ',');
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
                rect.right = cm.M(20.0f) + rect.right;
            }
            Arrays.fill(this.k, false);
            this.l = cm.M(30.0f) + this.l;
            ArrayList arrayList = new ArrayList(tL_messageMediaGiveawayResults.winners.size());
            ArrayList<Long> arrayList2 = tL_messageMediaGiveawayResults.winners;
            int size2 = arrayList2.size();
            int i4 = 0;
            while (i4 < size2) {
                Long l = arrayList2.get(i4);
                i4++;
                Long l2 = l;
                if (ep7.s1(ztc.w0).X1(l2) != null) {
                    arrayList.add(l2);
                }
            }
            int i5 = 0;
            float f6 = 0.0f;
            while (i5 < arrayList.size()) {
                Long l3 = (Long) arrayList.get(i5);
                long longValue = l3.longValue();
                TLRPC.User X1 = ep7.s1(ztc.w0).X1(l3);
                if (X1 != null) {
                    this.k[i5] = true;
                    this.g[i5] = X1;
                    f = f5;
                    this.f[i5] = TextUtils.ellipsize(m14.m(muc.r(X1), this.x.getFontMetricsInt(), false, null, 0), this.x, 0.8f * f2, TextUtils.TruncateAt.END);
                    float[] fArr = this.h;
                    TextPaint textPaint3 = this.x;
                    CharSequence charSequence = this.f[i5];
                    fArr[i5] = textPaint3.measureText(charSequence, 0, charSequence.length());
                    float M4 = this.h[i5] + cm.M(40.0f);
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
                            this.l = cm.M(30.0f) + this.l;
                            f6 = M4;
                        }
                    } else {
                        zArr[i5] = false;
                    }
                    this.b[i5].q(X1);
                    this.a[i5].T(X1, this.b[i5], null);
                    this.a[i5].h0(0.0f, 0.0f, cm.M(24.0f), cm.M(24.0f));
                } else {
                    f = f5;
                    this.g[i5] = null;
                    this.k[i5] = false;
                    this.f[i5] = "";
                    this.i[i5] = false;
                    this.h[i5] = cm.M(f);
                    this.b[i5].j(longValue, "", "", null);
                }
                i5++;
                f5 = f;
            }
        }
    }
}
