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
public final class g95 {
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
    public k3a S;
    public qh7 T;
    public boolean U;
    public ImageReceiver[] a;
    public le0[] b;
    public final dg2 c;
    public ImageReceiver d;
    public CharSequence[] e;
    public TLRPC.Chat[] f;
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
        y50.s(1, hashMap, "1⃣", 3, "2⃣");
        y50.s(6, hashMap, "3⃣", 12, "4⃣");
        hashMap.put(24, "5⃣");
    }

    public g95(dg2 dg2Var) {
        this.c = dg2Var;
    }

    public final boolean a(MotionEvent motionEvent) {
        qh7 qh7Var = this.T;
        if (qh7Var != null && qh7Var.G3()) {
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
                    dg2 dg2Var = this.c;
                    if (dg2Var.getDelegate() != null) {
                        dg2Var.getDelegate().d0(dg2Var, this.V);
                    }
                    dg2Var.playSoundEffect(0);
                    c(false);
                    this.W = false;
                }
                if (this.X) {
                    this.X = false;
                    qh7 qh7Var2 = this.T;
                    if (qh7Var2 != null && qh7Var2.k != null) {
                        mq0.e(qh7Var2, new fj2(qh7Var2, (byte) 5), new zo0((byte) 1));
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

    public final void b(Canvas canvas, int i, int i2, z6c z6cVar) {
        float f;
        TextPaint textPaint;
        float f2;
        float f3;
        float f4;
        sp7 d;
        int u0;
        int i3;
        Canvas canvas2 = canvas;
        qh7 qh7Var = this.T;
        if (qh7Var != null && qh7Var.G3()) {
            k3a k3aVar = this.S;
            dg2 dg2Var = this.c;
            int i4 = 0;
            if (k3aVar == null) {
                int v0 = d7c.v0(null, d7c.c6, false);
                this.R = v0;
                k3a W = d7c.W(v0, 12, 12);
                this.S = W;
                W.setCallback(dg2Var);
            }
            this.E.setColor(d7c.i2.getColor());
            this.F.setColor(d7c.q1(0.45f, d7c.i2.getColor()));
            this.G.setColor(d7c.q1(0.15f, d7c.i2.getColor()));
            this.H.setColor(d7c.i2.getColor());
            boolean a4 = this.T.a4();
            TextPaint textPaint2 = this.D;
            if (a4) {
                int i5 = d7c.Ib;
                textPaint2.setColor(d7c.u0(i5, z6cVar));
                this.I.setColor(d7c.u0(i5, z6cVar));
                this.J.setColor(d7c.u0(d7c.Lb, z6cVar));
            } else {
                int i6 = d7c.vd;
                textPaint2.setColor(d7c.u0(i6, z6cVar));
                this.I.setColor(d7c.u0(i6, z6cVar));
                this.J.setColor(d7c.u0(d7c.Fd, z6cVar));
            }
            if (this.U) {
                this.I.setColor(d7c.u0(d7c.Ok, z6cVar));
            }
            canvas2.save();
            int M = i2 - cn.M(4.0f);
            canvas2.translate(M, i);
            this.P.set(M, i, this.l + M, this.k + i);
            canvas2.saveLayer(0.0f, 0.0f, this.l, this.k, this.K, 31);
            this.d.g(canvas2);
            float f5 = this.l / 2.0f;
            float M2 = cn.M(106.0f);
            int M3 = cn.M(12.0f) + this.O.width();
            int M4 = cn.M(10.0f) + this.O.height();
            this.M.set(f5 - ((cn.M(2.0f) + M3) / 2.0f), M2 - ((cn.M(2.0f) + M4) / 2.0f), ((cn.M(2.0f) + M3) / 2.0f) + f5, ((cn.M(2.0f) + M4) / 2.0f) + M2);
            canvas2.drawRoundRect(this.M, cn.M(11.0f), cn.M(11.0f), this.L);
            float f6 = M3 / 2.0f;
            float f7 = M4 / 2.0f;
            this.M.set(f5 - f6, M2 - f7, f5 + f6, M2 + f7);
            canvas2.drawRoundRect(this.M, cn.M(10.0f), cn.M(10.0f), this.I);
            Drawable drawable = this.t;
            if (drawable != null) {
                drawable.setBounds(cn.M(5.0f) + ((int) this.M.left), ((int) this.M.centerY()) - cn.M(6.96f), cn.M(21.24f) + ((int) this.M.left), cn.M(6.96f) + ((int) this.M.centerY()));
                this.t.draw(canvas2);
            }
            String str = this.u;
            float centerX = this.M.centerX();
            if (this.U) {
                f = 8.0f;
            } else {
                f = 0.0f;
            }
            float M5 = centerX + cn.M(f);
            float centerY = this.M.centerY() + cn.M(4.0f);
            if (this.U) {
                textPaint = this.C;
            } else {
                textPaint = this.B;
            }
            canvas2.drawText(str, M5, centerY, textPaint);
            canvas2.restore();
            canvas2.translate(0.0f, cn.M(128.0f));
            int M6 = cn.M(128.0f) + i;
            canvas2.save();
            canvas2.translate(this.v / 2.0f, 0.0f);
            this.w.draw(canvas2);
            canvas2.translate(0.0f, this.p);
            float f8 = 6.0f;
            if (this.x != null) {
                canvas2.restore();
                canvas2.save();
                float M7 = (this.p + this.m) - cn.M(6.0f);
                float f9 = this.l / 2.0f;
                canvas2.drawText(this.o, f9, M7, this.F);
                f2 = 16.0f;
                canvas2.drawLine(cn.M(17.0f), M7 - cn.M(4.0f), (f9 - (this.n / 2.0f)) - cn.M(6.0f), M7 - cn.M(4.0f), this.G);
                canvas2 = canvas;
                canvas2.drawLine(cn.M(6.0f) + (this.n / 2.0f) + f9, M7 - cn.M(4.0f), this.l - cn.M(16.0f), M7 - cn.M(4.0f), this.G);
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
            canvas2.translate(0.0f, cn.M(6.0f) + this.q);
            int v = hd9.v(6.0f, this.q, M6);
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
                        f10 += this.g[i9] + cn.M(40.0f);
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
                        TLRPC.Chat chat = this.f[i11];
                        if (this.T.a4()) {
                            u0 = d7c.u0(d7c.Ib, z6cVar);
                        } else {
                            int F = fh2.F(chat);
                            if (F < 7) {
                                u0 = d7c.u0(d7c.l8[F], z6cVar);
                            } else {
                                tp7 tp7Var = cq7.w1(yuc.w0).K3;
                                if (tp7Var == null) {
                                    d = null;
                                } else {
                                    d = tp7Var.d(F);
                                }
                                if (d != null) {
                                    u0 = d.e(i4, z6cVar);
                                } else {
                                    u0 = d7c.u0(d7c.l8[i4], z6cVar);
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
                        canvas2.drawText(charSequence, 0, charSequence.length(), cn.M(30.0f), cn.M(f2), this.D);
                        this.N.set(0.0f, 0.0f, this.g[i11] + cn.M(40.0f), cn.M(24.0f));
                        canvas2.drawRoundRect(this.N, cn.M(12.0f), cn.M(12.0f), this.J);
                        float f12 = i13;
                        this.i[i11].set(i13, v, (int) (this.N.width() + f12), cn.M(24.0f) + v);
                        canvas2.translate(this.N.width() + cn.M(f4), 0.0f);
                        i10 = (int) (this.N.width() + cn.M(f4) + f12);
                        i11++;
                        boolean[] zArr3 = this.j;
                        if (i11 >= zArr3.length || this.h[i11] || !zArr3[i11]) {
                            break;
                        }
                        i8 = i3;
                        i4 = 0;
                    }
                    canvas2.restore();
                    canvas2.translate(0.0f, cn.M(30.0f));
                    v += cn.M(30.0f);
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
                canvas2.translate((this.l - this.A.getWidth()) / 2.0f, cn.M(4.0f));
                this.A.draw(canvas2);
                canvas2.restore();
                canvas2.translate(0.0f, this.s);
            }
            canvas2.translate(0.0f, cn.M(f13));
            canvas2.save();
            canvas2.translate(this.v / 2.0f, 0.0f);
            this.z.draw(canvas2);
            canvas2.restore();
            canvas2.restore();
            if (this.V >= 0) {
                if (d7c.I.o()) {
                    f3 = 0.12f;
                } else {
                    f3 = 0.1f;
                }
                int q1 = d7c.q1(f3, i8);
                if (this.R != q1) {
                    k3a k3aVar2 = this.S;
                    this.R = q1;
                    d7c.G1(k3aVar2, q1, true);
                }
                this.S.setBounds(this.i[this.V]);
                this.S.setCallback(dg2Var);
            }
        }
    }

    public final void c(boolean z) {
        k3a k3aVar;
        qh7 qh7Var = this.T;
        if (qh7Var != null && qh7Var.G3() && (k3aVar = this.S) != null) {
            dg2 dg2Var = this.c;
            if (z) {
                k3aVar.setCallback(new lp(this, (byte) 5));
                this.S.setState(this.Q);
                dg2Var.invalidate();
                return;
            }
            k3aVar.setState(StateSet.NOTHING);
            dg2Var.invalidate();
        }
    }

    public final void d(int i, int i2, qh7 qh7Var) {
        float f;
        boolean z;
        float f2;
        TLRPC.Document document;
        boolean z2;
        String str;
        boolean z3;
        int M;
        TLRPC.Peer peer;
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
        if (qh7Var.G3()) {
            this.T = qh7Var;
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
                this.f = new TLRPC.Chat[10];
                this.g = new float[10];
                this.h = new boolean[10];
                this.i = new Rect[10];
                ImageReceiver imageReceiver = new ImageReceiver(this.c);
                this.d = imageReceiver;
                imageReceiver.C1 = true;
                Paint paint = this.L;
                PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
                paint.setXfermode(new PorterDuffXfermode(mode));
                this.B.setTypeface(cn.o());
                this.B.setXfermode(new PorterDuffXfermode(mode));
                this.B.setTextSize(cn.M(12.0f));
                TextPaint textPaint = this.B;
                Paint.Align align = Paint.Align.CENTER;
                textPaint.setTextAlign(align);
                this.C.setTypeface(cn.o());
                this.C.setTextSize(cn.M(12.0f));
                this.C.setTextAlign(align);
                this.C.setColor(-1);
                this.D.setTypeface(cn.o());
                this.D.setTextSize(cn.M(13.0f));
                this.H.setTextSize(cn.M(13.0f));
                this.E.setTextSize(cn.M(14.0f));
                this.F.setTextSize(cn.M(14.0f));
                this.F.setTextAlign(align);
            }
            float f4 = 18.0f;
            if (this.a == null) {
                this.a = new ImageReceiver[10];
                this.b = new le0[10];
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
                    imageReceiver2.p0(cn.M(12.0f));
                    this.b[i4] = new le0((z6c) null);
                    this.b[i4].s(cn.M(18.0f));
                    this.i[i4] = new Rect();
                    i4++;
                }
            }
            TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway = (TLRPC.TL_messageMediaGiveaway) qh7Var.k.media;
            String str5 = yuc.h(yuc.w0).f0;
            int i5 = yuc.w0;
            if (str5 == null) {
                i57.e0(i5).C();
                f = 12.0f;
                z = true;
                f2 = 18.0f;
            } else {
                TLRPC.TL_messages_stickerSet r0 = i57.e0(i5).r0(str5);
                if (r0 == null) {
                    r0 = i57.e0(yuc.w0).p0(str5);
                }
                if (r0 != null) {
                    String str6 = (String) Y.get(Integer.valueOf(tL_messageMediaGiveaway.months));
                    ArrayList<TLRPC.TL_stickerPack> arrayList = r0.packs;
                    int size = arrayList.size();
                    document = null;
                    int i6 = 0;
                    while (true) {
                        if (i6 < size) {
                            TLRPC.TL_stickerPack tL_stickerPack = arrayList.get(i6);
                            i6++;
                            TLRPC.TL_stickerPack tL_stickerPack2 = tL_stickerPack;
                            f = f3;
                            if (Objects.equals(tL_stickerPack2.emoticon, str6)) {
                                ArrayList<Long> arrayList2 = tL_stickerPack2.documents;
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
                    jzb d = fw3.d(document.thumbs, d7c.W6, 0.2f, z5);
                    if (d != null) {
                        d.d = 512;
                        d.e = 512;
                    }
                    this.d.c0(tz5.b(document), "160_160_firstframe", d, "tgs", r0, 1);
                } else {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = r0;
                    i57 e0 = i57.e0(yuc.w0);
                    if (tL_messages_stickerSet == null) {
                        z2 = z;
                    } else {
                        z2 = false;
                    }
                    e0.f1(str5, false, z2);
                }
            }
            TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway2 = (TLRPC.TL_messageMediaGiveaway) qh7Var.k.media;
            if ((tL_messageMediaGiveaway2.flags & 32) != 0) {
                z3 = z;
            } else {
                z3 = false;
            }
            this.U = z3;
            int size4 = tL_messageMediaGiveaway2.channels.size();
            ImageReceiver[] imageReceiverArr2 = this.a;
            if (imageReceiverArr2.length < size4) {
                int length = imageReceiverArr2.length;
                this.a = (ImageReceiver[]) Arrays.copyOf(imageReceiverArr2, size4);
                this.b = (le0[]) Arrays.copyOf(this.b, size4);
                this.j = Arrays.copyOf(this.j, size4);
                this.e = (CharSequence[]) Arrays.copyOf(this.e, size4);
                this.g = Arrays.copyOf(this.g, size4);
                this.h = Arrays.copyOf(this.h, size4);
                this.i = (Rect[]) Arrays.copyOf(this.i, size4);
                this.f = (TLRPC.Chat[]) Arrays.copyOf(this.f, size4);
                int i11 = length - 1;
                while (i11 < size4) {
                    this.a[i11] = new ImageReceiver(this.c);
                    ImageReceiver imageReceiver3 = this.a[i11];
                    imageReceiver3.C1 = z;
                    imageReceiver3.p0(cn.M(f));
                    this.b[i11] = new le0((z6c) null);
                    this.b[i11].s(cn.M(f2));
                    this.i[i11] = new Rect();
                    i11++;
                    z = true;
                }
            }
            int M2 = cn.M(148.0f);
            if (cn.S1()) {
                M = cn.S0() - cn.M(80.0f);
            } else {
                M = i - cn.M(80.0f);
            }
            int i12 = M;
            cq7 w1 = cq7.w1(yuc.w0);
            boolean x3 = qh7.x3(qh7Var.k);
            TLRPC.Message message = qh7Var.k;
            if (x3) {
                peer = message.fwd_from.from_id;
            } else {
                peer = message.peer_id;
            }
            boolean V = fh2.V(w1.O0(Long.valueOf(-qh7.F1(peer))));
            SpannableStringBuilder W2 = cn.W2(uo6.M0(2131753348, null));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(W2);
            spannableStringBuilder.setSpan(new RelativeSizeSpan(1.05f), 0, W2.length(), 33);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            if (this.U) {
                spannableStringBuilder2.append((CharSequence) cn.W2(uo6.H(',', "BoostingStarsGiveawayMsgInfoPlural1", (int) tL_messageMediaGiveaway2.stars)));
                spannableStringBuilder2.append((CharSequence) "\n");
                spannableStringBuilder2.append((CharSequence) cn.W2(uo6.G(tL_messageMediaGiveaway2.quantity, "BoostingStarsGiveawayMsgInfoPlural2", new Object[0])));
            } else {
                spannableStringBuilder2.append((CharSequence) cn.W2(uo6.H(',', "BoostingGiveawayMsgInfoPlural1", tL_messageMediaGiveaway2.quantity)));
                spannableStringBuilder2.append((CharSequence) "\n");
                spannableStringBuilder2.append((CharSequence) cn.W2(uo6.G(tL_messageMediaGiveaway2.quantity, "BoostingGiveawayMsgInfoPlural2", uo6.G(tL_messageMediaGiveaway2.months, "BoldMonths", new Object[0]))));
            }
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
            spannableStringBuilder3.append((CharSequence) spannableStringBuilder2);
            spannableStringBuilder3.append((CharSequence) "\n\n");
            spannableStringBuilder3.setSpan(new RelativeSizeSpan(0.4f), spannableStringBuilder3.length() - 1, spannableStringBuilder3.length(), 33);
            SpannableStringBuilder W22 = cn.W2(uo6.M0(2131753365, "BoostingGiveawayMsgParticipants"));
            spannableStringBuilder3.append((CharSequence) W22);
            spannableStringBuilder3.setSpan(new RelativeSizeSpan(1.05f), spannableStringBuilder2.length() + 2, W22.length() + spannableStringBuilder2.length() + 2, 33);
            spannableStringBuilder3.append((CharSequence) "\n");
            if (tL_messageMediaGiveaway2.only_new_subscribers) {
                if (V) {
                    str4 = "BoostingGiveawayMsgNewSubsPlural";
                } else {
                    str4 = "BoostingGiveawayMsgNewSubsGroupPlural";
                }
                spannableStringBuilder3.append((CharSequence) uo6.G(tL_messageMediaGiveaway2.channels.size(), str4, new Object[0]));
            } else {
                if (V) {
                    str2 = "BoostingGiveawayMsgAllSubsPlural";
                } else {
                    str2 = "BoostingGiveawayMsgAllSubsGroupPlural";
                }
                spannableStringBuilder3.append((CharSequence) uo6.G(tL_messageMediaGiveaway2.channels.size(), str2, new Object[0]));
            }
            SpannableStringBuilder W23 = cn.W2(uo6.M0(2131753123, "BoostingWinnersDate"));
            SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(W23);
            spannableStringBuilder4.setSpan(new RelativeSizeSpan(1.05f), 0, W23.length(), 33);
            Date date = new Date(tL_messageMediaGiveaway2.until_date * 1000);
            String format = uo6.D0().r0().format(date);
            String format2 = uo6.D0().o0().format(date);
            spannableStringBuilder4.append((CharSequence) "\n");
            spannableStringBuilder4.append((CharSequence) uo6.a0("formatDateAtTime", null, 2131742129, format, format2));
            TextPaint textPaint2 = this.E;
            Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            this.w = fjb.c(spannableStringBuilder, textPaint2, i12, alignment, cn.M(2.0f), truncateAt, i12, 10, true);
            this.y = fjb.c(spannableStringBuilder3, this.E, i12, alignment, cn.M(2.0f), truncateAt, i12, 10, true);
            this.z = fjb.c(spannableStringBuilder4, this.E, i12, alignment, cn.M(3.0f), truncateAt, i12, 10, true);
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
            if (i13 < cn.M(180.0f)) {
                i13 = cn.M(180.0f);
            }
            int i17 = i13;
            String str7 = tL_messageMediaGiveaway2.prize_description;
            if (str7 != null && !str7.isEmpty()) {
                StaticLayout c = fjb.c(s24.m(cn.W2(uo6.G(tL_messageMediaGiveaway2.quantity, "BoostingGiveawayMsgPrizes", tL_messageMediaGiveaway2.prize_description)), this.H.getFontMetricsInt(), false, null, 0), this.E, i17, Layout.Alignment.ALIGN_CENTER, cn.M(2.0f), TextUtils.TruncateAt.END, i17, 20, true);
                this.x = c;
                this.m = cn.M(22.0f) + c.getLineBottom(c.getLineCount() - 1);
                String M0 = uo6.M0(2131753361, null);
                this.o = M0;
                this.n = this.F.measureText(M0, 0, M0.length());
            }
            if (tL_messageMediaGiveaway2.countries_iso2.size() > 0) {
                ArrayList arrayList5 = new ArrayList();
                ArrayList<String> arrayList6 = tL_messageMediaGiveaway2.countries_iso2;
                int size5 = arrayList6.size();
                int i18 = 0;
                while (i18 < size5) {
                    String str8 = arrayList6.get(i18);
                    i18++;
                    String str9 = str8;
                    String displayCountry = new Locale("", str9).getDisplayCountry(Locale.getDefault());
                    String E0 = uo6.E0(str9);
                    SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder();
                    if (E0 != null) {
                        spannableStringBuilder5.append((CharSequence) E0).append((CharSequence) " ");
                    }
                    spannableStringBuilder5.append((CharSequence) displayCountry);
                    arrayList5.add(spannableStringBuilder5);
                }
                if (!arrayList5.isEmpty()) {
                    this.A = fjb.c(s24.m(cn.W2(uo6.a0("BoostingGiveAwayFromCountries", null, 2131753448, TextUtils.join(", ", arrayList5))), this.H.getFontMetricsInt(), false, null, 0), this.H, i17, Layout.Alignment.ALIGN_CENTER, 0.0f, TextUtils.TruncateAt.END, i17, 10, true);
                }
            }
            int max = Math.max(i2, Math.min(cn.M(38.0f) + i17, i12));
            this.v = max - i12;
            float f5 = max;
            float f6 = M2;
            float f7 = f6 / 2.0f;
            this.d.h0((f5 / 2.0f) - f7, cn.M(42.0f) - f7, f6, f6);
            int M3 = cn.M(5.0f) + this.w.getLineBottom(staticLayout.getLineCount() - 1);
            this.p = M3;
            this.q = this.y.getLineBottom(staticLayout2.getLineCount() - 1) + M3 + this.m;
            this.r = this.z.getLineBottom(staticLayout3.getLineCount() - 1);
            StaticLayout staticLayout4 = this.A;
            if (staticLayout4 != null) {
                i3 = staticLayout4.getLineBottom(staticLayout4.getLineCount() - 1) + cn.M(f);
            } else {
                i3 = 0;
            }
            this.s = i3;
            int i19 = this.k + this.q + i3 + this.r;
            this.k = i19;
            this.k = cn.M(128.0f) + i19;
            this.l = max;
            if (this.U) {
                if (this.t == null) {
                    this.t = y50.e(a.b, 2131231130);
                }
                str3 = uo6.E((int) tL_messageMediaGiveaway2.stars, ',');
                this.u = str3;
            } else {
                this.t = null;
                str3 = "x" + tL_messageMediaGiveaway2.quantity;
                this.u = str3;
            }
            this.B.getTextBounds(str3, 0, str3.length(), this.O);
            if (tL_messageMediaGiveaway2.stars != 0) {
                Rect rect = this.O;
                rect.right = cn.M(20.0f) + rect.right;
            }
            Arrays.fill(this.j, false);
            this.k = cn.M(30.0f) + this.k;
            ArrayList arrayList7 = new ArrayList(tL_messageMediaGiveaway2.channels.size());
            ArrayList<Long> arrayList8 = tL_messageMediaGiveaway2.channels;
            int size6 = arrayList8.size();
            int i20 = 0;
            while (i20 < size6) {
                Long l2 = arrayList8.get(i20);
                i20++;
                Long l3 = l2;
                if (cq7.w1(yuc.w0).O0(l3) != null) {
                    arrayList7.add(l3);
                }
            }
            float f8 = 0.0f;
            for (int i21 = 0; i21 < arrayList7.size(); i21++) {
                Long l4 = (Long) arrayList7.get(i21);
                long longValue2 = l4.longValue();
                TLRPC.Chat O0 = cq7.w1(yuc.w0).O0(l4);
                if (O0 != null) {
                    this.j[i21] = true;
                    this.f[i21] = O0;
                    this.e[i21] = TextUtils.ellipsize(s24.m(O0.title, this.D.getFontMetricsInt(), false, null, 0), this.D, 0.8f * f5, TextUtils.TruncateAt.END);
                    float[] fArr = this.g;
                    TextPaint textPaint3 = this.D;
                    CharSequence charSequence = this.e[i21];
                    fArr[i21] = textPaint3.measureText(charSequence, 0, charSequence.length());
                    float M4 = this.g[i21] + cn.M(40.0f);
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
                            this.k = cn.M(30.0f) + this.k;
                            f8 = M4;
                        }
                    } else {
                        zArr[i21] = false;
                    }
                    this.b[i21].p(O0);
                    this.a[i21].T(O0, this.b[i21], null);
                    this.a[i21].h0(0.0f, 0.0f, cn.M(24.0f), cn.M(24.0f));
                } else {
                    this.f[i21] = null;
                    this.j[i21] = false;
                    this.e[i21] = "";
                    this.h[i21] = false;
                    this.g[i21] = cn.M(20.0f);
                    this.b[i21].j(longValue2, "", "", null);
                }
            }
        }
    }
}
