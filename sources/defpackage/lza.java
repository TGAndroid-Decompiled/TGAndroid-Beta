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
public final class lza extends uq2 {
    public gn E;
    public final float F;
    public fz2 G;
    public int H;
    public int I;
    public final Paint J;
    public int K;
    public byte L;
    private final Path c;
    public final RectF d;
    public final x4b e;
    public final short f;
    public final View h;
    public final ImageReceiver n;
    public final tl r;
    public RadialGradient s;
    public final Matrix w;
    public final upb x;
    public final upb y;

    public lza(View view, TL_stars.StarGift starGift, int i, float f) {
        super(view);
        float f2;
        String G;
        int i2;
        float f3;
        int i3;
        float f4;
        i9d i9dVar;
        int i4;
        PointF pointF;
        this.c = new Path();
        this.d = new RectF();
        this.w = new Matrix();
        this.J = new Paint(1);
        this.K = gl.M(16.0f);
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
        tl tlVar = new tl(gl.M(f2), view, false);
        this.r = tlVar;
        this.f = i;
        if (starGift instanceof TL_stars.TL_starGift) {
            float f5 = i;
            m4b.e1(imageReceiver, starGift.sticker, (int) (0.75f * f5));
            String str = starGift.title;
            upb upbVar = new upb(str == null ? "Gift" : str, 16.0f, gl.o());
            this.x = upbVar;
            upbVar.m(-1);
            float f6 = i - 30;
            upbVar.o(gl.M(f6));
            Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
            upbVar.a();
            upbVar.l(1);
            if (starGift.sold_out) {
                G = ue6.M0(2131749905, null);
            } else {
                G = ue6.G(starGift.availability_total, "Gift2SoldAuctionPreviewGifts", new Object[0]);
            }
            upb upbVar2 = new upb(G, 13.0f, null);
            this.y = upbVar2;
            upbVar2.o(gl.M(f6));
            upbVar2.a();
            upbVar2.l(1);
            x4b x4bVar = new x4b(1, 40);
            this.e = x4bVar;
            float f7 = 0.45f * f5;
            x4bVar.f(-gl.M(f7), -gl.M(f7), gl.M(f7), gl.M(f5 * 0.25f));
            float M = gl.M(30.0f);
            RectF rectF = x4bVar.c;
            int width = (int) rectF.width();
            int height = (int) rectF.height();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            i9d i9dVar2 = Utilities.c;
            PointF pointF2 = new PointF(gl.V1(i9dVar2.nextFloat(), 0, width), gl.V1(i9dVar2.nextFloat(), 0, height));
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
                        double V1 = gl.V1(i9dVar.nextFloat(), 1, 2) * M;
                        double V12 = gl.V1(Utilities.c.nextFloat(), i5, 360);
                        PointF pointF4 = new PointF((float) ((Math.cos(Math.toRadians(V12)) * V1) + pointF3.x), (float) ((Math.sin(Math.toRadians(V12)) * V1) + pointF3.y));
                        int M2 = gl.M(15.0f) / 2;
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
                                            if (aze.a(pointF5.x, pointF5.y, pointF4.x, pointF4.y) < f3) {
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
            ArrayList arrayList3 = x4bVar.b;
            int size2 = size - arrayList3.size();
            for (int i15 = 0; i15 < size2; i15++) {
                arrayList3.add(new w4b(x4bVar));
            }
            int size3 = arrayList.size();
            x4bVar.j = size3;
            if (x4bVar.l != null) {
                i7c i7cVar = new i7c(size3);
                x4bVar.l = i7cVar;
                Bitmap bitmap = x4bVar.d;
                float width2 = bitmap.getWidth();
                float height2 = bitmap.getHeight();
                int i16 = 0;
                while (i16 < i7cVar.b) {
                    int i17 = i16;
                    i7c.d((float[]) i7cVar.d, i17, 0.0f, 0.0f, width2, height2);
                    i16 = i17 + 1;
                }
            }
            long currentTimeMillis = System.currentTimeMillis();
            for (int i18 = 0; i18 < x4bVar.j; i18++) {
                w4b w4bVar = (w4b) arrayList3.get(i18);
                PointF pointF6 = (PointF) arrayList.get(i18);
                x4bVar.c(w4bVar, currentTimeMillis, true);
                w4bVar.a = pointF6.x + rectF.left;
                w4bVar.b = pointF6.y + rectF.top;
                w4bVar.h = gl.S1(0.4f, 1.0f, Utilities.c.nextFloat());
                w4bVar.e *= 1.25f;
            }
        } else if (starGift != null) {
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) j2b.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class);
            TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) j2b.i(starGift.attributes, TL_stars.starGiftAttributePattern.class);
            TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) j2b.i(starGift.attributes, TL_stars.starGiftAttributeModel.class);
            if (stargiftattributepattern != null) {
                tlVar.i(stargiftattributepattern.document, false);
            }
            if (stargiftattributebackdrop != null) {
                this.s = new RadialGradient(0.0f, 0.0f, gl.O(i) / 2.0f, new int[]{stargiftattributebackdrop.center_color | (-16777216), stargiftattributebackdrop.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                tlVar.k(Integer.valueOf(stargiftattributebackdrop.pattern_color | (-16777216)));
            }
            if (stargiftattributemodel != null) {
                m4b.e1(imageReceiver, stargiftattributemodel.document, (int) (i * 0.75f));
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
            int currentTime = ConnectionsManager.getInstance(dgc.t0).getCurrentTime();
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
        fz2 fz2Var = this.G;
        if (fz2Var != null) {
            fz2Var.b();
        }
    }

    public final void c(int i) {
        upb upbVar = this.y;
        if (upbVar != null) {
            upbVar.m(i | (-16777216));
        }
    }

    public final void d(int i, int i2) {
        int i3;
        this.I = i;
        this.H = i2;
        if (this.G == null) {
            this.G = new fz2(new ioa(this, (byte) 4));
        }
        int currentTime = ConnectionsManager.getInstance(dgc.t0).getCurrentTime();
        if (currentTime < i) {
            i3 = i - currentTime;
        } else {
            i3 = i2 - currentTime;
        }
        this.G.a(i3);
        if (this.E == null) {
            gn gnVar = new gn(false, false, false);
            this.E = gnVar;
            gnVar.u(-1);
            this.E.w(gl.M(12.0f));
            this.E.setCallback(new in(this, (byte) 11));
        }
        f();
    }

    @Override
    public final void draw(Canvas canvas) {
        upb upbVar;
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
        wva.a(canvas, this.L, this.r, rectF.width(), rectF.height(), 1.0f, this.F);
        x4b x4bVar = this.e;
        if (x4bVar != null) {
            x4bVar.b(canvas, -1, 1.0f);
        }
        canvas.restore();
        upb upbVar2 = this.x;
        ImageReceiver imageReceiver = this.n;
        if (upbVar2 != null && (upbVar = this.y) != null) {
            if (this.E != null) {
                Paint paint2 = this.J;
                paint2.setColor(1342177280);
                canvas.drawRoundRect(rectF.left + gl.M(6.0f), gl.M(6.0f) + rectF.top, rectF.left + gl.M(20.0f) + Math.max(this.E.c(), gl.M(3.0f)), rectF.top + gl.M(23.0f), gl.M(8.5f), gl.M(8.5f), paint2);
                canvas.save();
                canvas.translate(rectF.left + gl.M(13.0f), rectF.top + gl.M(14.0f));
                this.E.draw(canvas);
                canvas.restore();
            }
            float min = Math.min(rectF.width(), rectF.height()) * 0.6f;
            imageReceiver.i0(rectF.centerX() - (min / 2.0f), (rectF.height() * 0.12f) + rectF.top, min, min);
            imageReceiver.h(canvas, null);
            upbVar2.e(canvas, rectF.centerX() - (upbVar2.j() / 2.0f), rectF.bottom - gl.M(50.0f));
            upbVar.e(canvas, rectF.centerX() - (upbVar.j() / 2.0f), rectF.bottom - gl.M(30.0f));
        } else {
            float min2 = Math.min(rectF.width(), rectF.height()) * 0.75f;
            float f2 = min2 / 2.0f;
            imageReceiver.i0(rectF.centerX() - f2, rectF.centerY() - f2, min2, min2);
            imageReceiver.h(canvas, null);
        }
        canvas.restore();
    }

    public final void e(int i, int i2) {
        RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, gl.O(this.f) / 2.0f, new int[]{i | (-16777216), i2 | (-16777216)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        this.s = radialGradient;
        ((Paint) this.b).setShader(radialGradient);
    }

    public final void f() {
        upb upbVar;
        int currentTime = ConnectionsManager.getInstance(dgc.t0).getCurrentTime();
        int i = this.H;
        if (currentTime > i) {
            this.E.t(ue6.M0(2131750319, null), true, true);
        } else {
            int i2 = this.I;
            gn gnVar = this.E;
            if (currentTime < i2) {
                gnVar.t(ue6.a0(null, null, 2131750318, gl.h0(i2 - currentTime, true, false)), true, true);
            } else {
                gnVar.t(gl.h0(i - currentTime, true, false), true, true);
            }
        }
        if (currentTime > this.H && (upbVar = this.y) != null) {
            upbVar.p(ue6.M0(2131749905, null));
        }
    }

    @Override
    public final int getIntrinsicHeight() {
        return gl.M(this.f);
    }

    @Override
    public final int getIntrinsicWidth() {
        return gl.M(this.f);
    }
}
