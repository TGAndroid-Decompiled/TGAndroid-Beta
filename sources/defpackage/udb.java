package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.text.Layout;
import android.view.View;
import java.lang.reflect.Array;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;
public final class udb extends cu2 {
    public hp H;
    public final float I;
    public r23 J;
    public int K;
    public int L;
    public final Paint M;
    public int N;
    public byte O;
    private final Path c;
    public final RectF d;
    public hjb e;
    public final short f;
    public final View h;
    public final ImageReceiver n;
    public final nn r;
    public RadialGradient s;
    public final Matrix w;
    public eod x;
    public eod y;

    public udb(View view, TL_stars.StarGift starGift, int i, float f) {
        super(view);
        float f2;
        String G;
        PointF[][] pointFArr;
        int i2;
        float f3;
        int i3;
        float f4;
        int i4;
        int i5;
        PointF pointF;
        int i6;
        int i7;
        this.c = new Path();
        this.d = new RectF();
        this.w = new Matrix();
        this.M = new Paint(1);
        this.N = an.M(16.0f);
        this.O = (byte) 0;
        this.h = view;
        this.I = f;
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.n = imageReceiver;
        if (i > 180) {
            f2 = 24.0f;
        } else {
            f2 = 18.0f;
        }
        nn nnVar = new nn(an.M(f2), view, false);
        this.r = nnVar;
        this.f = i;
        if (starGift instanceof TL_stars.TL_starGift) {
            float f5 = i;
            wib.m1(imageReceiver, starGift.sticker, (int) (0.75f * f5));
            String str = starGift.title;
            eod eodVar = new eod(str == null ? "Gift" : str, 16.0f, an.o());
            this.x = eodVar;
            eodVar.m(-1);
            float f6 = i - 30;
            this.x.o(an.M(f6));
            eod eodVar2 = this.x;
            Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
            eodVar2.a();
            this.x.l(1);
            if (starGift.sold_out) {
                G = qo6.M0(2131749833, null);
            } else {
                G = qo6.G(starGift.availability_total, "Gift2SoldAuctionPreviewGifts", new Object[0]);
            }
            eod eodVar3 = new eod(G, 13.0f, null);
            this.y = eodVar3;
            eodVar3.o(an.M(f6));
            this.y.a();
            this.y.l(1);
            hjb hjbVar = new hjb(1, 40);
            this.e = hjbVar;
            float f7 = 0.45f * f5;
            hjbVar.f(-an.M(f7), -an.M(f7), an.M(f7), an.M(f5 * 0.25f));
            hjb hjbVar2 = this.e;
            Bitmap bitmap = hjbVar2.d;
            ArrayList arrayList = hjbVar2.b;
            float M = an.M(30.0f);
            RectF rectF = hjbVar2.c;
            int width = (int) rectF.width();
            int height = (int) rectF.height();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            xaf xafVar = Utilities.c;
            int i8 = 1;
            PointF pointF2 = new PointF(an.Y1(xafVar.nextFloat(), 0, width), an.Y1(xafVar.nextFloat(), 0, height));
            float floor = (float) Math.floor(M / 1.4142135623730951d);
            int ceil = (int) Math.ceil(width / floor);
            int i9 = ceil + 1;
            int i10 = 0;
            int ceil2 = (int) Math.ceil(height / floor);
            int i11 = ceil2 + 1;
            PointF[][] pointFArr2 = (PointF[][]) Array.newInstance(PointF.class, i9, i11);
            int i12 = 0;
            while (true) {
                pointFArr = pointFArr2;
                if (i12 >= i9) {
                    break;
                }
                for (int i13 = 0; i13 < i11; i13++) {
                    pointFArr[i12][i13] = null;
                }
                i12++;
                pointFArr2 = pointFArr;
            }
            float f8 = M;
            pointFArr[(int) Math.floor(pointF2.x / floor)][(int) Math.floor(pointF2.y / floor)] = pointF2;
            arrayList2.add(pointF2);
            arrayList3.add(pointF2);
            while (!arrayList3.isEmpty()) {
                int i14 = i8;
                if (arrayList3.size() > i14) {
                    i2 = Utilities.c.nextInt(arrayList3.size() - i14);
                } else {
                    i2 = i10;
                }
                PointF pointF3 = (PointF) arrayList3.get(i2);
                int i15 = i10;
                while (true) {
                    if (i15 < 15) {
                        xaf xafVar2 = Utilities.c;
                        f3 = f8;
                        int i16 = i15;
                        i4 = height;
                        f4 = floor;
                        double Y1 = an.Y1(xafVar2.nextFloat(), 1, 2) * f3;
                        PointF pointF4 = new PointF((float) ((Math.cos(Math.toRadians(r7)) * Y1) + pointF3.x), (float) ((Math.sin(Math.toRadians(r7)) * Y1) + pointF3.y));
                        int M2 = an.M(15.0f) / 2;
                        float f9 = pointF4.x;
                        float f10 = M2;
                        if (f9 >= f10 && f9 < width - M2) {
                            float f11 = pointF4.y;
                            if (f11 >= f10 && f11 < i4 - M2) {
                                int floor2 = (int) Math.floor(f9 / f4);
                                int floor3 = (int) Math.floor(pointF4.y / f4);
                                int min = Math.min(floor2 + 1, ceil);
                                pointF = pointF3;
                                int max = Math.max(floor3 - 1, 0);
                                int min2 = Math.min(floor3 + 1, ceil2);
                                for (int max2 = Math.max(floor2 - 1, 0); max2 <= min; max2++) {
                                    int i17 = max;
                                    while (i17 <= min2) {
                                        int i18 = min;
                                        PointF pointF5 = pointFArr[max2][i17];
                                        i5 = ceil2;
                                        if (pointF5 != null) {
                                            i6 = max;
                                            i7 = min2;
                                            if (w0h.a(pointF5.x, pointF5.y, pointF4.x, pointF4.y) < f3) {
                                                break;
                                            }
                                        } else {
                                            i6 = max;
                                            i7 = min2;
                                        }
                                        i17++;
                                        ceil2 = i5;
                                        min = i18;
                                        max = i6;
                                        min2 = i7;
                                    }
                                }
                                i3 = ceil2;
                                arrayList2.add(pointF4);
                                pointFArr[(int) Math.floor(pointF4.x / f4)][(int) Math.floor(pointF4.y / f4)] = pointF4;
                                arrayList3.add(pointF4);
                                break;
                            }
                        }
                        i5 = ceil2;
                        pointF = pointF3;
                        i15 = i16 + 1;
                        f8 = f3;
                        height = i4;
                        floor = f4;
                        pointF3 = pointF;
                        ceil2 = i5;
                        i10 = 0;
                    } else {
                        f3 = f8;
                        i3 = ceil2;
                        f4 = floor;
                        i4 = height;
                        arrayList3.remove(i2);
                        break;
                    }
                }
                f8 = f3;
                height = i4;
                floor = f4;
                ceil2 = i3;
                i10 = 0;
                i8 = 1;
            }
            int size = arrayList2.size() - arrayList.size();
            for (int i19 = 0; i19 < size; i19++) {
                arrayList.add(new gjb(hjbVar2));
            }
            int size2 = arrayList2.size();
            hjbVar2.j = size2;
            if (hjbVar2.l != null) {
                wx6 wx6Var = new wx6(size2);
                hjbVar2.l = wx6Var;
                float width2 = bitmap.getWidth();
                float height2 = bitmap.getHeight();
                int i20 = 0;
                while (i20 < wx6Var.b) {
                    int i21 = i20;
                    wx6.d(0.0f, 0.0f, width2, height2, i21, (float[]) wx6Var.d);
                    i20 = i21 + 1;
                }
            }
            long currentTimeMillis = System.currentTimeMillis();
            for (int i22 = 0; i22 < hjbVar2.j; i22++) {
                gjb gjbVar = (gjb) arrayList.get(i22);
                PointF pointF6 = (PointF) arrayList2.get(i22);
                hjbVar2.c(gjbVar, currentTimeMillis, true);
                gjbVar.a = pointF6.x + rectF.left;
                gjbVar.b = pointF6.y + rectF.top;
                gjbVar.h = an.V1(0.4f, 1.0f, Utilities.c.nextFloat());
                gjbVar.e *= 1.25f;
            }
        } else if (starGift != null) {
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) sgb.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class);
            TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) sgb.i(starGift.attributes, TL_stars.starGiftAttributePattern.class);
            TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) sgb.i(starGift.attributes, TL_stars.starGiftAttributeModel.class);
            if (stargiftattributepattern != null) {
                nnVar.i(stargiftattributepattern.document, false);
            }
            if (stargiftattributebackdrop != null) {
                this.s = new RadialGradient(0.0f, 0.0f, an.O(i) / 2.0f, new int[]{stargiftattributebackdrop.center_color | (-16777216), stargiftattributebackdrop.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                nnVar.k(Integer.valueOf(stargiftattributebackdrop.pattern_color | (-16777216)));
            }
            if (stargiftattributemodel != null) {
                wib.m1(imageReceiver, stargiftattributemodel.document, (int) (i * 0.75f));
            }
        }
        ((Paint) this.b).setShader(this.s);
        if (view.isAttachedToWindow()) {
            a();
        }
    }

    @Override
    public final void a() {
        this.r.a();
        this.n.H();
        if (this.J != null) {
            int currentTime = ConnectionsManager.getInstance(mfe.w0).getCurrentTime();
            int i = this.L;
            if (currentTime >= i) {
                i = this.K;
            }
            this.J.a(i - currentTime);
        }
    }

    @Override
    public final void b() {
        this.r.b();
        this.n.J();
        r23 r23Var = this.J;
        if (r23Var != null) {
            r23Var.b();
        }
    }

    public final void c(int i) {
        eod eodVar = this.y;
        if (eodVar != null) {
            eodVar.m(i | (-16777216));
        }
    }

    public final void d(int i, int i2) {
        int i3;
        this.L = i;
        this.K = i2;
        if (this.J == null) {
            this.J = new r23(new qha(this, (byte) 12));
        }
        int currentTime = ConnectionsManager.getInstance(mfe.w0).getCurrentTime();
        if (currentTime < i) {
            i3 = i - currentTime;
        } else {
            i3 = i2 - currentTime;
        }
        this.J.a(i3);
        if (this.H == null) {
            hp hpVar = new hp(false, false, false);
            this.H = hpVar;
            hpVar.u(-1);
            this.H.w(an.M(12.0f));
            this.H.setCallback(new jp(this, (byte) 11));
        }
        g();
    }

    @Override
    public final void draw(Canvas canvas) {
        Paint paint = (Paint) this.b;
        Rect bounds = getBounds();
        RectF rectF = this.d;
        rectF.set(bounds);
        canvas.save();
        this.c.rewind();
        Path path = this.c;
        float f = this.N;
        path.addRoundRect(rectF, f, f, Path.Direction.CW);
        canvas.clipPath(this.c);
        if (this.s != null) {
            Matrix matrix = this.w;
            matrix.reset();
            matrix.postTranslate(rectF.centerX(), rectF.centerY());
            this.s.setLocalMatrix(matrix);
            paint.setShader(this.s);
        }
        canvas.drawPaint(paint);
        canvas.save();
        canvas.translate(rectF.centerX(), rectF.centerY());
        z9b.a(canvas, this.O, this.r, rectF.width(), rectF.height(), 1.0f, this.I);
        hjb hjbVar = this.e;
        if (hjbVar != null) {
            hjbVar.b(canvas, -1, 1.0f);
        }
        canvas.restore();
        eod eodVar = this.x;
        ImageReceiver imageReceiver = this.n;
        if (eodVar != null && this.y != null) {
            if (this.H != null) {
                Paint paint2 = this.M;
                paint2.setColor(1342177280);
                canvas.drawRoundRect(rectF.left + an.M(6.0f), an.M(6.0f) + rectF.top, rectF.left + an.M(20.0f) + Math.max(this.H.c(), an.M(3.0f)), rectF.top + an.M(23.0f), an.M(8.5f), an.M(8.5f), paint2);
                canvas.save();
                canvas.translate(rectF.left + an.M(13.0f), rectF.top + an.M(14.0f));
                this.H.draw(canvas);
                canvas.restore();
            }
            float min = Math.min(rectF.width(), rectF.height()) * 0.6f;
            imageReceiver.h0(rectF.centerX() - (min / 2.0f), (rectF.height() * 0.12f) + rectF.top, min, min);
            imageReceiver.g(canvas);
            this.x.e(canvas, rectF.centerX() - (this.x.j() / 2.0f), rectF.bottom - an.M(50.0f));
            this.y.e(canvas, rectF.centerX() - (this.y.j() / 2.0f), rectF.bottom - an.M(30.0f));
        } else {
            float min2 = Math.min(rectF.width(), rectF.height()) * 0.75f;
            float f2 = min2 / 2.0f;
            imageReceiver.h0(rectF.centerX() - f2, rectF.centerY() - f2, min2, min2);
            imageReceiver.g(canvas);
        }
        canvas.restore();
    }

    public final void e(int i, int i2) {
        RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, an.O(this.f) / 2.0f, new int[]{i | (-16777216), i2 | (-16777216)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        this.s = radialGradient;
        ((Paint) this.b).setShader(radialGradient);
    }

    public final void f() {
        this.x = null;
        this.y = null;
        this.e = null;
    }

    public final void g() {
        eod eodVar;
        int currentTime = ConnectionsManager.getInstance(mfe.w0).getCurrentTime();
        int i = this.K;
        if (currentTime > i) {
            this.H.t(qo6.M0(2131750246, null), true, true);
        } else {
            int i2 = this.L;
            hp hpVar = this.H;
            if (currentTime < i2) {
                hpVar.t(qo6.a0(null, null, 2131750245, an.h0(i2 - currentTime, true, false)), true, true);
            } else {
                hpVar.t(an.h0(i - currentTime, true, false), true, true);
            }
        }
        if (currentTime > this.K && (eodVar = this.y) != null) {
            eodVar.p(qo6.M0(2131749833, null));
        }
    }

    @Override
    public final int getIntrinsicHeight() {
        return an.M(this.f);
    }

    @Override
    public final int getIntrinsicWidth() {
        return an.M(this.f);
    }
}
