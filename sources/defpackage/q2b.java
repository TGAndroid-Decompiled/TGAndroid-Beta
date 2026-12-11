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
public final class q2b extends qr2 {
    public ho E;
    public final float F;
    public f03 G;
    public int H;
    public int I;
    public final Paint J;
    public int K;
    public byte L;
    private final Path c;
    public final RectF d;
    public final e8b e;
    public final short f;
    public final View h;
    public final ImageReceiver n;
    public final nm r;
    public RadialGradient s;
    public final Matrix w;
    public final ysb x;
    public final ysb y;

    public q2b(View view, TL_stars.StarGift starGift, int i, float f) {
        super(view);
        float f2;
        String G;
        int i2;
        float f3;
        int i3;
        float f4;
        mcd mcdVar;
        int i4;
        PointF pointF;
        this.c = new Path();
        this.d = new RectF();
        this.w = new Matrix();
        this.J = new Paint(1);
        this.K = am.M(16.0f);
        this.L = (byte) 0;
        this.h = view;
        this.F = f;
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.n = imageReceiver;
        if (i > 180) {
            f2 = 24.0f;
        } else {
            f2 = 18.0f;
        }
        nm nmVar = new nm(am.M(f2), view, false);
        this.r = nmVar;
        this.f = i;
        if (starGift instanceof TL_stars.TL_starGift) {
            float f5 = i;
            t7b.f1(imageReceiver, starGift.sticker, (int) (0.75f * f5));
            String str = starGift.title;
            ysb ysbVar = new ysb(str == null ? "Gift" : str, 16.0f, am.o());
            this.x = ysbVar;
            ysbVar.m(-1);
            float f6 = i - 30;
            ysbVar.o(am.M(f6));
            Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
            ysbVar.a();
            ysbVar.l(1);
            if (starGift.sold_out) {
                G = jh6.M0(2131749908, null);
            } else {
                G = jh6.G(starGift.availability_total, "Gift2SoldAuctionPreviewGifts", new Object[0]);
            }
            ysb ysbVar2 = new ysb(G, 13.0f, null);
            this.y = ysbVar2;
            ysbVar2.o(am.M(f6));
            ysbVar2.a();
            ysbVar2.l(1);
            e8b e8bVar = new e8b(1, 40);
            this.e = e8bVar;
            float f7 = 0.45f * f5;
            e8bVar.f(-am.M(f7), -am.M(f7), am.M(f7), am.M(f5 * 0.25f));
            float M = am.M(30.0f);
            RectF rectF = e8bVar.c;
            int width = (int) rectF.width();
            int height = (int) rectF.height();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            mcd mcdVar2 = Utilities.c;
            PointF pointF2 = new PointF(am.X1(mcdVar2.nextFloat(), 0, width), am.X1(mcdVar2.nextFloat(), 0, height));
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
                        double X1 = am.X1(mcdVar.nextFloat(), 1, 2) * M;
                        double X12 = am.X1(Utilities.c.nextFloat(), i5, 360);
                        PointF pointF4 = new PointF((float) ((Math.cos(Math.toRadians(X12)) * X1) + pointF3.x), (float) ((Math.sin(Math.toRadians(X12)) * X1) + pointF3.y));
                        int M2 = am.M(15.0f) / 2;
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
                                            if (e2f.a(pointF5.x, pointF5.y, pointF4.x, pointF4.y) < f3) {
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
            ArrayList arrayList3 = e8bVar.b;
            int size2 = size - arrayList3.size();
            for (int i15 = 0; i15 < size2; i15++) {
                arrayList3.add(new d8b(e8bVar));
            }
            int size3 = arrayList.size();
            e8bVar.j = size3;
            if (e8bVar.l != null) {
                jac jacVar = new jac(size3);
                e8bVar.l = jacVar;
                Bitmap bitmap = e8bVar.d;
                float width2 = bitmap.getWidth();
                float height2 = bitmap.getHeight();
                int i16 = 0;
                while (i16 < jacVar.b) {
                    int i17 = i16;
                    jac.d((float[]) jacVar.d, i17, 0.0f, 0.0f, width2, height2);
                    i16 = i17 + 1;
                }
            }
            long currentTimeMillis = System.currentTimeMillis();
            for (int i18 = 0; i18 < e8bVar.j; i18++) {
                d8b d8bVar = (d8b) arrayList3.get(i18);
                PointF pointF6 = (PointF) arrayList.get(i18);
                e8bVar.c(d8bVar, currentTimeMillis, true);
                d8bVar.a = pointF6.x + rectF.left;
                d8bVar.b = pointF6.y + rectF.top;
                d8bVar.h = am.U1(0.4f, 1.0f, Utilities.c.nextFloat());
                d8bVar.e *= 1.25f;
            }
        } else if (starGift != null) {
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) o5b.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class);
            TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) o5b.i(starGift.attributes, TL_stars.starGiftAttributePattern.class);
            TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) o5b.i(starGift.attributes, TL_stars.starGiftAttributeModel.class);
            if (stargiftattributepattern != null) {
                nmVar.i(stargiftattributepattern.document, false);
            }
            if (stargiftattributebackdrop != null) {
                this.s = new RadialGradient(0.0f, 0.0f, am.O(i) / 2.0f, new int[]{stargiftattributebackdrop.center_color | (-16777216), stargiftattributebackdrop.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                nmVar.k(Integer.valueOf(stargiftattributebackdrop.pattern_color | (-16777216)));
            }
            if (stargiftattributemodel != null) {
                t7b.f1(imageReceiver, stargiftattributemodel.document, (int) (i * 0.75f));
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
        this.n.I();
        if (this.G != null) {
            int currentTime = ConnectionsManager.getInstance(djc.t0).getCurrentTime();
            int i = this.I;
            if (currentTime >= i) {
                i = this.H;
            }
            this.G.a(i - currentTime);
        }
    }

    @Override
    public final void b() {
        this.r.b();
        this.n.K();
        f03 f03Var = this.G;
        if (f03Var != null) {
            f03Var.b();
        }
    }

    public final void c(int i) {
        ysb ysbVar = this.y;
        if (ysbVar != null) {
            ysbVar.m(i | (-16777216));
        }
    }

    public final void d(int i, int i2) {
        int i3;
        this.I = i;
        this.H = i2;
        if (this.G == null) {
            this.G = new f03(new una(this, (byte) 6));
        }
        int currentTime = ConnectionsManager.getInstance(djc.t0).getCurrentTime();
        if (currentTime < i) {
            i3 = i - currentTime;
        } else {
            i3 = i2 - currentTime;
        }
        this.G.a(i3);
        if (this.E == null) {
            ho hoVar = new ho(false, false, false);
            this.E = hoVar;
            hoVar.u(-1);
            this.E.w(am.M(12.0f));
            this.E.setCallback(new jo(this, (byte) 11));
        }
        f();
    }

    @Override
    public final void draw(Canvas canvas) {
        ysb ysbVar;
        Paint paint = (Paint) this.b;
        Rect bounds = getBounds();
        RectF rectF = this.d;
        rectF.set(bounds);
        canvas.save();
        this.c.rewind();
        Path path = this.c;
        float f = this.K;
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
        bza.a(canvas, this.L, this.r, rectF.width(), rectF.height(), 1.0f, this.F);
        e8b e8bVar = this.e;
        if (e8bVar != null) {
            e8bVar.b(canvas, -1, 1.0f);
        }
        canvas.restore();
        ysb ysbVar2 = this.x;
        ImageReceiver imageReceiver = this.n;
        if (ysbVar2 != null && (ysbVar = this.y) != null) {
            if (this.E != null) {
                Paint paint2 = this.J;
                paint2.setColor(1342177280);
                canvas.drawRoundRect(rectF.left + am.M(6.0f), am.M(6.0f) + rectF.top, rectF.left + am.M(20.0f) + Math.max(this.E.c(), am.M(3.0f)), rectF.top + am.M(23.0f), am.M(8.5f), am.M(8.5f), paint2);
                canvas.save();
                canvas.translate(rectF.left + am.M(13.0f), rectF.top + am.M(14.0f));
                this.E.draw(canvas);
                canvas.restore();
            }
            float min = Math.min(rectF.width(), rectF.height()) * 0.6f;
            imageReceiver.i0(rectF.centerX() - (min / 2.0f), (rectF.height() * 0.12f) + rectF.top, min, min);
            imageReceiver.h(canvas, null);
            ysbVar2.e(canvas, rectF.centerX() - (ysbVar2.j() / 2.0f), rectF.bottom - am.M(50.0f));
            ysbVar.e(canvas, rectF.centerX() - (ysbVar.j() / 2.0f), rectF.bottom - am.M(30.0f));
        } else {
            float min2 = Math.min(rectF.width(), rectF.height()) * 0.75f;
            float f2 = min2 / 2.0f;
            imageReceiver.i0(rectF.centerX() - f2, rectF.centerY() - f2, min2, min2);
            imageReceiver.h(canvas, null);
        }
        canvas.restore();
    }

    public final void e(int i, int i2) {
        RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, am.O(this.f) / 2.0f, new int[]{i | (-16777216), i2 | (-16777216)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        this.s = radialGradient;
        ((Paint) this.b).setShader(radialGradient);
    }

    public final void f() {
        ysb ysbVar;
        int currentTime = ConnectionsManager.getInstance(djc.t0).getCurrentTime();
        int i = this.H;
        if (currentTime > i) {
            this.E.t(jh6.M0(2131750321, null), true, true);
        } else {
            int i2 = this.I;
            ho hoVar = this.E;
            if (currentTime < i2) {
                hoVar.t(jh6.a0(null, null, 2131750320, am.h0(i2 - currentTime, true, false)), true, true);
            } else {
                hoVar.t(am.h0(i - currentTime, true, false), true, true);
            }
        }
        if (currentTime > this.H && (ysbVar = this.y) != null) {
            ysbVar.p(jh6.M0(2131749908, null));
        }
    }

    @Override
    public final int getIntrinsicHeight() {
        return am.M(this.f);
    }

    @Override
    public final int getIntrinsicWidth() {
        return am.M(this.f);
    }
}
