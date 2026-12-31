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
public final class nxa extends yp2 {
    public wo H;
    public final float I;
    public jy2 J;
    public int K;
    public int L;
    public final Paint M;
    public int N;
    public byte O;
    private final Path c;
    public final RectF d;
    public y2b e;
    public final short f;
    public final View h;
    public final ImageReceiver n;
    public final cn r;
    public RadialGradient s;
    public final Matrix w;
    public ore x;
    public ore y;

    public nxa(View view, fwc fwcVar, int i, float f) {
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
        this.N = pm.M(16.0f);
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
        cn cnVar = new cn(pm.M(f2), view, false);
        this.r = cnVar;
        this.f = i;
        if (fwcVar instanceof mxc) {
            float f5 = i;
            n2b.n1(imageReceiver, fwcVar.sticker, (int) (0.75f * f5));
            String str = fwcVar.title;
            ore oreVar = new ore(str == null ? "Gift" : str, 16.0f, pm.o());
            this.x = oreVar;
            oreVar.m(-1);
            float f6 = i - 30;
            this.x.o(pm.M(f6));
            ore oreVar2 = this.x;
            Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
            oreVar2.a();
            this.x.l(1);
            if (fwcVar.sold_out) {
                G = rf6.M0(2131749833, null);
            } else {
                G = rf6.G(fwcVar.availability_total, "Gift2SoldAuctionPreviewGifts", new Object[0]);
            }
            ore oreVar3 = new ore(G, 13.0f, null);
            this.y = oreVar3;
            oreVar3.o(pm.M(f6));
            this.y.a();
            this.y.l(1);
            y2b y2bVar = new y2b(1, 40);
            this.e = y2bVar;
            float f7 = 0.45f * f5;
            y2bVar.f(-pm.M(f7), -pm.M(f7), pm.M(f7), pm.M(f5 * 0.25f));
            y2b y2bVar2 = this.e;
            Bitmap bitmap = y2bVar2.d;
            ArrayList arrayList = y2bVar2.b;
            float M = pm.M(30.0f);
            RectF rectF = y2bVar2.c;
            int width = (int) rectF.width();
            int height = (int) rectF.height();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            rcg rcgVar = Utilities.c;
            int i8 = 1;
            PointF pointF2 = new PointF(pm.Y1(rcgVar.nextFloat(), 0, width), pm.Y1(rcgVar.nextFloat(), 0, height));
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
                        rcg rcgVar2 = Utilities.c;
                        f3 = f8;
                        int i16 = i15;
                        i4 = height;
                        f4 = floor;
                        double Y1 = pm.Y1(rcgVar2.nextFloat(), 1, 2) * f3;
                        PointF pointF4 = new PointF((float) ((Math.cos(Math.toRadians(r7)) * Y1) + pointF3.x), (float) ((Math.sin(Math.toRadians(r7)) * Y1) + pointF3.y));
                        int M2 = pm.M(15.0f) / 2;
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
                                            if (n3i.a(pointF5.x, pointF5.y, pointF4.x, pointF4.y) < f3) {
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
                arrayList.add(new x2b(y2bVar2));
            }
            int size2 = arrayList2.size();
            y2bVar2.j = size2;
            if (y2bVar2.l != null) {
                mo6 mo6Var = new mo6(size2, (byte) 3);
                y2bVar2.l = mo6Var;
                float width2 = bitmap.getWidth();
                float height2 = bitmap.getHeight();
                int i20 = 0;
                while (i20 < mo6Var.b) {
                    int i21 = i20;
                    mo6.b(0.0f, 0.0f, width2, height2, i21, (float[]) mo6Var.d);
                    i20 = i21 + 1;
                }
            }
            long currentTimeMillis = System.currentTimeMillis();
            for (int i22 = 0; i22 < y2bVar2.j; i22++) {
                x2b x2bVar = (x2b) arrayList.get(i22);
                PointF pointF6 = (PointF) arrayList2.get(i22);
                y2bVar2.c(x2bVar, currentTimeMillis, true);
                x2bVar.a = pointF6.x + rectF.left;
                x2bVar.b = pointF6.y + rectF.top;
                x2bVar.h = pm.V1(0.4f, 1.0f, Utilities.c.nextFloat());
                x2bVar.e *= 1.25f;
            }
        } else if (fwcVar != null) {
            twc twcVar = (twc) l0b.i(fwcVar.attributes, twc.class);
            zwc zwcVar = (zwc) l0b.i(fwcVar.attributes, zwc.class);
            vwc vwcVar = (vwc) l0b.i(fwcVar.attributes, vwc.class);
            if (zwcVar != null) {
                cnVar.i(zwcVar.document, false);
            }
            if (twcVar != null) {
                this.s = new RadialGradient(0.0f, 0.0f, pm.O(i) / 2.0f, new int[]{twcVar.center_color | (-16777216), twcVar.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                cnVar.k(Integer.valueOf(twcVar.pattern_color | (-16777216)));
            }
            if (vwcVar != null) {
                n2b.n1(imageReceiver, vwcVar.document, (int) (i * 0.75f));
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
            int currentTime = ConnectionsManager.getInstance(zhf.w0).getCurrentTime();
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
        jy2 jy2Var = this.J;
        if (jy2Var != null) {
            jy2Var.b();
        }
    }

    public final void c(int i) {
        ore oreVar = this.y;
        if (oreVar != null) {
            oreVar.m(i | (-16777216));
        }
    }

    public final void d(int i, int i2) {
        int i3;
        this.L = i;
        this.K = i2;
        if (this.J == null) {
            this.J = new jy2(new uv9(this, (byte) 17));
        }
        int currentTime = ConnectionsManager.getInstance(zhf.w0).getCurrentTime();
        if (currentTime < i) {
            i3 = i - currentTime;
        } else {
            i3 = i2 - currentTime;
        }
        this.J.a(i3);
        if (this.H == null) {
            wo woVar = new wo(false, false, false);
            this.H = woVar;
            woVar.u(-1);
            this.H.w(pm.M(12.0f));
            this.H.setCallback(new yo(this, (byte) 11));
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
        aua.a(canvas, this.O, this.r, rectF.width(), rectF.height(), 1.0f, this.I);
        y2b y2bVar = this.e;
        if (y2bVar != null) {
            y2bVar.b(canvas, -1, 1.0f);
        }
        canvas.restore();
        ore oreVar = this.x;
        ImageReceiver imageReceiver = this.n;
        if (oreVar != null && this.y != null) {
            if (this.H != null) {
                Paint paint2 = this.M;
                paint2.setColor(1342177280);
                canvas.drawRoundRect(rectF.left + pm.M(6.0f), pm.M(6.0f) + rectF.top, rectF.left + pm.M(20.0f) + Math.max(this.H.c(), pm.M(3.0f)), rectF.top + pm.M(23.0f), pm.M(8.5f), pm.M(8.5f), paint2);
                canvas.save();
                canvas.translate(rectF.left + pm.M(13.0f), rectF.top + pm.M(14.0f));
                this.H.draw(canvas);
                canvas.restore();
            }
            float min = Math.min(rectF.width(), rectF.height()) * 0.6f;
            imageReceiver.g0(rectF.centerX() - (min / 2.0f), (rectF.height() * 0.12f) + rectF.top, min, min);
            imageReceiver.g(canvas);
            this.x.e(canvas, rectF.centerX() - (this.x.j() / 2.0f), rectF.bottom - pm.M(50.0f));
            this.y.e(canvas, rectF.centerX() - (this.y.j() / 2.0f), rectF.bottom - pm.M(30.0f));
        } else {
            float min2 = Math.min(rectF.width(), rectF.height()) * 0.75f;
            float f2 = min2 / 2.0f;
            imageReceiver.g0(rectF.centerX() - f2, rectF.centerY() - f2, min2, min2);
            imageReceiver.g(canvas);
        }
        canvas.restore();
    }

    public final void e(int i, int i2) {
        RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, pm.O(this.f) / 2.0f, new int[]{i | (-16777216), i2 | (-16777216)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        this.s = radialGradient;
        ((Paint) this.b).setShader(radialGradient);
    }

    public final void f() {
        this.x = null;
        this.y = null;
        this.e = null;
    }

    public final void g() {
        ore oreVar;
        int currentTime = ConnectionsManager.getInstance(zhf.w0).getCurrentTime();
        int i = this.K;
        if (currentTime > i) {
            this.H.t(rf6.M0(2131750246, null), true, true);
        } else {
            int i2 = this.L;
            wo woVar = this.H;
            if (currentTime < i2) {
                woVar.t(rf6.a0(null, null, 2131750245, pm.h0(i2 - currentTime, true, false)), true, true);
            } else {
                woVar.t(pm.h0(i - currentTime, true, false), true, true);
            }
        }
        if (currentTime > this.K && (oreVar = this.y) != null) {
            oreVar.p(rf6.M0(2131749833, null));
        }
    }

    @Override
    public final int getIntrinsicHeight() {
        return pm.M(this.f);
    }

    @Override
    public final int getIntrinsicWidth() {
        return pm.M(this.f);
    }
}
