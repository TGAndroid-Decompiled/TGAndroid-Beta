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
public final class dcb extends ht2 {
    public jo H;
    public final float I;
    public x13 J;
    public int K;
    public int L;
    public final Paint M;
    public int N;
    public byte O;
    private final Path c;
    public final RectF d;
    public final qhb e;
    public final short f;
    public final View h;
    public final ImageReceiver n;
    public final pm r;
    public RadialGradient s;
    public final Matrix w;
    public final y2c x;
    public final y2c y;

    public dcb(View view, TL_stars.StarGift starGift, int i, float f) {
        super(view);
        float f2;
        String G;
        int i2;
        float f3;
        int i3;
        float f4;
        dpd dpdVar;
        int i4;
        PointF pointF;
        this.c = new Path();
        this.d = new RectF();
        this.w = new Matrix();
        this.M = new Paint(1);
        this.N = cm.M(16.0f);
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
        pm pmVar = new pm(cm.M(f2), view, false);
        this.r = pmVar;
        this.f = i;
        if (starGift instanceof TL_stars.TL_starGift) {
            float f5 = i;
            fhb.m1(imageReceiver, starGift.sticker, (int) (0.75f * f5));
            String str = starGift.title;
            y2c y2cVar = new y2c(str == null ? "Gift" : str, 16.0f, cm.o());
            this.x = y2cVar;
            y2cVar.m(-1);
            float f6 = i - 30;
            y2cVar.o(cm.M(f6));
            Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
            y2cVar.a();
            y2cVar.l(1);
            if (starGift.sold_out) {
                G = on6.M0(2131749880, null);
            } else {
                G = on6.G(starGift.availability_total, "Gift2SoldAuctionPreviewGifts", new Object[0]);
            }
            y2c y2cVar2 = new y2c(G, 13.0f, null);
            this.y = y2cVar2;
            y2cVar2.o(cm.M(f6));
            y2cVar2.a();
            y2cVar2.l(1);
            qhb qhbVar = new qhb(1, 40);
            this.e = qhbVar;
            float f7 = 0.45f * f5;
            qhbVar.f(-cm.M(f7), -cm.M(f7), cm.M(f7), cm.M(f5 * 0.25f));
            float M = cm.M(30.0f);
            RectF rectF = qhbVar.c;
            int width = (int) rectF.width();
            int height = (int) rectF.height();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            dpd dpdVar2 = Utilities.c;
            PointF pointF2 = new PointF(cm.X1(dpdVar2.nextFloat(), 0, width), cm.X1(dpdVar2.nextFloat(), 0, height));
            float floor = (float) Math.floor(M / 1.4142135623730951d);
            int i5 = 0;
            int ceil = (int) Math.ceil(width / floor);
            int i6 = ceil + 1;
            int ceil2 = (int) Math.ceil(height / floor);
            int i7 = ceil2 + 1;
            PointF[][] pointFArr = (PointF[][]) Array.newInstance(PointF.class, i6, i7);
            for (int i8 = 0; i8 < i6; i8++) {
                for (int i9 = 0; i9 < i7; i9++) {
                    pointFArr[i8][i9] = null;
                }
            }
            pointFArr[(int) Math.floor(pointF2.x / floor)][(int) Math.floor(pointF2.y / floor)] = pointF2;
            arrayList.add(pointF2);
            arrayList2.add(pointF2);
            while (!arrayList2.isEmpty()) {
                if (arrayList2.size() > 1) {
                    i2 = Utilities.c.nextInt(arrayList2.size() - 1);
                } else {
                    i2 = i5;
                }
                PointF pointF3 = (PointF) arrayList2.get(i2);
                int i10 = i5;
                while (true) {
                    if (i10 < 15) {
                        f4 = floor;
                        int i11 = i10;
                        double X1 = cm.X1(dpdVar.nextFloat(), 1, 2) * M;
                        double X12 = cm.X1(Utilities.c.nextFloat(), i5, 360);
                        PointF pointF4 = new PointF((float) ((Math.cos(Math.toRadians(X12)) * X1) + pointF3.x), (float) ((Math.sin(Math.toRadians(X12)) * X1) + pointF3.y));
                        int M2 = cm.M(15.0f) / 2;
                        float f8 = pointF4.x;
                        float f9 = M2;
                        if (f8 >= f9 && f8 < width - M2) {
                            float f10 = pointF4.y;
                            if (f10 >= f9 && f10 < height - M2) {
                                int floor2 = (int) Math.floor(f8 / f4);
                                int floor3 = (int) Math.floor(pointF4.y / f4);
                                int min = Math.min(floor2 + 1, ceil);
                                f3 = M;
                                int max = Math.max(floor3 - 1, 0);
                                int min2 = Math.min(floor3 + 1, ceil2);
                                for (int max2 = Math.max(floor2 - 1, 0); max2 <= min; max2++) {
                                    int i12 = max;
                                    while (i12 <= min2) {
                                        int i13 = min;
                                        PointF pointF5 = pointFArr[max2][i12];
                                        int i14 = max;
                                        if (pointF5 != null) {
                                            i4 = ceil;
                                            pointF = pointF3;
                                            if (cff.a(pointF5.x, pointF5.y, pointF4.x, pointF4.y) < f3) {
                                                break;
                                            }
                                        } else {
                                            i4 = ceil;
                                            pointF = pointF3;
                                        }
                                        i12++;
                                        max = i14;
                                        min = i13;
                                        ceil = i4;
                                        pointF3 = pointF;
                                    }
                                }
                                i3 = ceil;
                                arrayList.add(pointF4);
                                pointFArr[(int) Math.floor(pointF4.x / f4)][(int) Math.floor(pointF4.y / f4)] = pointF4;
                                arrayList2.add(pointF4);
                                break;
                            }
                        }
                        f3 = M;
                        i4 = ceil;
                        pointF = pointF3;
                        i10 = i11 + 1;
                        floor = f4;
                        M = f3;
                        ceil = i4;
                        pointF3 = pointF;
                        i5 = 0;
                    } else {
                        f3 = M;
                        i3 = ceil;
                        f4 = floor;
                        arrayList2.remove(i2);
                        break;
                    }
                }
                floor = f4;
                M = f3;
                ceil = i3;
                i5 = 0;
            }
            int size = arrayList.size();
            ArrayList arrayList3 = qhbVar.b;
            int size2 = size - arrayList3.size();
            for (int i15 = 0; i15 < size2; i15++) {
                arrayList3.add(new phb(qhbVar));
            }
            int size3 = arrayList.size();
            qhbVar.j = size3;
            if (qhbVar.l != null) {
                sw6 sw6Var = new sw6(size3);
                qhbVar.l = sw6Var;
                Bitmap bitmap = qhbVar.d;
                float width2 = bitmap.getWidth();
                float height2 = bitmap.getHeight();
                int i16 = 0;
                while (i16 < sw6Var.b) {
                    int i17 = i16;
                    sw6.d((float[]) sw6Var.d, i17, 0.0f, 0.0f, width2, height2);
                    i16 = i17 + 1;
                }
            }
            long currentTimeMillis = System.currentTimeMillis();
            for (int i18 = 0; i18 < qhbVar.j; i18++) {
                phb phbVar = (phb) arrayList3.get(i18);
                PointF pointF6 = (PointF) arrayList.get(i18);
                qhbVar.c(phbVar, currentTimeMillis, true);
                phbVar.a = pointF6.x + rectF.left;
                phbVar.b = pointF6.y + rectF.top;
                phbVar.h = cm.U1(0.4f, 1.0f, Utilities.c.nextFloat());
                phbVar.e *= 1.25f;
            }
        } else if (starGift != null) {
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) afb.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class);
            TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) afb.i(starGift.attributes, TL_stars.starGiftAttributePattern.class);
            TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) afb.i(starGift.attributes, TL_stars.starGiftAttributeModel.class);
            if (stargiftattributepattern != null) {
                pmVar.i(stargiftattributepattern.document, false);
            }
            if (stargiftattributebackdrop != null) {
                this.s = new RadialGradient(0.0f, 0.0f, cm.O(i) / 2.0f, new int[]{stargiftattributebackdrop.center_color | (-16777216), stargiftattributebackdrop.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                pmVar.k(Integer.valueOf(stargiftattributebackdrop.pattern_color | (-16777216)));
            }
            if (stargiftattributemodel != null) {
                fhb.m1(imageReceiver, stargiftattributemodel.document, (int) (i * 0.75f));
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
            int currentTime = ConnectionsManager.getInstance(ztc.w0).getCurrentTime();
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
        x13 x13Var = this.J;
        if (x13Var != null) {
            x13Var.b();
        }
    }

    public final void c(int i) {
        y2c y2cVar = this.y;
        if (y2cVar != null) {
            y2cVar.m(i | (-16777216));
        }
    }

    public final void d(int i, int i2) {
        int i3;
        this.L = i;
        this.K = i2;
        if (this.J == null) {
            this.J = new x13(new uva(this, (byte) 7));
        }
        int currentTime = ConnectionsManager.getInstance(ztc.w0).getCurrentTime();
        if (currentTime < i) {
            i3 = i - currentTime;
        } else {
            i3 = i2 - currentTime;
        }
        this.J.a(i3);
        if (this.H == null) {
            jo joVar = new jo(false, false, false);
            this.H = joVar;
            joVar.u(-1);
            this.H.w(cm.M(12.0f));
            this.H.setCallback(new lo(this, (byte) 11));
        }
        f();
    }

    @Override
    public final void draw(Canvas canvas) {
        y2c y2cVar;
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
        k8b.a(canvas, this.O, this.r, rectF.width(), rectF.height(), 1.0f, this.I);
        qhb qhbVar = this.e;
        if (qhbVar != null) {
            qhbVar.b(canvas, -1, 1.0f);
        }
        canvas.restore();
        y2c y2cVar2 = this.x;
        ImageReceiver imageReceiver = this.n;
        if (y2cVar2 != null && (y2cVar = this.y) != null) {
            if (this.H != null) {
                Paint paint2 = this.M;
                paint2.setColor(1342177280);
                canvas.drawRoundRect(rectF.left + cm.M(6.0f), cm.M(6.0f) + rectF.top, rectF.left + cm.M(20.0f) + Math.max(this.H.c(), cm.M(3.0f)), rectF.top + cm.M(23.0f), cm.M(8.5f), cm.M(8.5f), paint2);
                canvas.save();
                canvas.translate(rectF.left + cm.M(13.0f), rectF.top + cm.M(14.0f));
                this.H.draw(canvas);
                canvas.restore();
            }
            float min = Math.min(rectF.width(), rectF.height()) * 0.6f;
            imageReceiver.h0(rectF.centerX() - (min / 2.0f), (rectF.height() * 0.12f) + rectF.top, min, min);
            imageReceiver.g(canvas);
            y2cVar2.e(canvas, rectF.centerX() - (y2cVar2.j() / 2.0f), rectF.bottom - cm.M(50.0f));
            y2cVar.e(canvas, rectF.centerX() - (y2cVar.j() / 2.0f), rectF.bottom - cm.M(30.0f));
        } else {
            float min2 = Math.min(rectF.width(), rectF.height()) * 0.75f;
            float f2 = min2 / 2.0f;
            imageReceiver.h0(rectF.centerX() - f2, rectF.centerY() - f2, min2, min2);
            imageReceiver.g(canvas);
        }
        canvas.restore();
    }

    public final void e(int i, int i2) {
        RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, cm.O(this.f) / 2.0f, new int[]{i | (-16777216), i2 | (-16777216)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        this.s = radialGradient;
        ((Paint) this.b).setShader(radialGradient);
    }

    public final void f() {
        y2c y2cVar;
        int currentTime = ConnectionsManager.getInstance(ztc.w0).getCurrentTime();
        int i = this.K;
        if (currentTime > i) {
            this.H.t(on6.M0(2131750293, null), true, true);
        } else {
            int i2 = this.L;
            jo joVar = this.H;
            if (currentTime < i2) {
                joVar.t(on6.a0(null, null, 2131750292, cm.h0(i2 - currentTime, true, false)), true, true);
            } else {
                joVar.t(cm.h0(i - currentTime, true, false), true, true);
            }
        }
        if (currentTime > this.K && (y2cVar = this.y) != null) {
            y2cVar.p(on6.M0(2131749880, null));
        }
    }

    @Override
    public final int getIntrinsicHeight() {
        return cm.M(this.f);
    }

    @Override
    public final int getIntrinsicWidth() {
        return cm.M(this.f);
    }
}
