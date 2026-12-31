package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public abstract class h9b {
    public static g65 b;
    public static g65 c;
    public static g65 d;
    public static Paint e;
    public static RectF f;
    public static Paint g;
    public static Paint h;
    public static ore i;
    public static int j;
    public static BitmapDrawable m;
    public static final g65[] a = new g65[2];
    public static final Paint[] k = new Paint[2];
    public static final int[] l = new int[2];
    public static final RectF n = new RectF();
    public static final yw o = new yw((byte) 10);
    public static final RectF p = new RectF();
    private static final Path q = new Path();
    public static final Matrix r = new Matrix();
    public static final PathMeasure s = new PathMeasure();
    private static final Path t = new Path();

    public static void a(kpa kpaVar) {
        String M0 = rf6.M0(2131743213, null);
        if (M0.indexOf("…") > 0) {
            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(M0);
            qhf qhfVar = new qhf();
            valueOf.setSpan(qhfVar, valueOf.length() - 1, valueOf.length(), 0);
            qhfVar.a = kpaVar;
            qhfVar.n = true;
            kpaVar.l(valueOf, false);
            return;
        }
        kpaVar.l(M0, false);
    }

    public static void b(e0d e0dVar, s8d s8dVar) {
        if (s8dVar != null && e0dVar.dialogId == zhf.h(zhf.w0).n && !v(e0dVar)) {
            x0d x0dVar = e0dVar.views;
            if (x0dVar == null) {
                x0dVar = new x0d();
                e0dVar.views = x0dVar;
            }
            if (x0dVar.views_count == 0) {
                x0dVar.views_count = 1;
                x0dVar.recent_viewers.add(Long.valueOf(s8dVar.id));
            }
        }
    }

    public static void c(wue wueVar) {
        if (e == null) {
            Paint paint = new Paint(1);
            e = paint;
            paint.setStyle(Paint.Style.STROKE);
            e.setStrokeWidth(pm.O(1.3f));
            e.setStrokeCap(Paint.Cap.ROUND);
        }
        int u0 = ave.u0(ave.X5, wueVar);
        if (j != u0) {
            j = u0;
            float B = pm.B(u0);
            if (B < 0.721f) {
                int i2 = (B > 0.25f ? 1 : (B == 0.25f ? 0 : -1));
                Paint paint2 = e;
                if (i2 < 0) {
                    paint2.setColor(en2.f(0.2f, u0, -1));
                    return;
                } else {
                    paint2.setColor(en2.f(0.44f, u0, -1));
                    return;
                }
            }
            e.setColor(en2.f(0.2f, u0, -16777216));
        }
    }

    public static void d(wue wueVar, boolean z) {
        int i2;
        Paint[] paintArr = k;
        if (paintArr[z ? 1 : 0] == null) {
            Paint paint = new Paint(1);
            paintArr[z ? 1 : 0] = paint;
            paint.setStyle(Paint.Style.STROKE);
            paintArr[z ? 1 : 0].setStrokeWidth(pm.O(1.3f));
            paintArr[z ? 1 : 0].setStrokeCap(Paint.Cap.ROUND);
        }
        if (!z) {
            i2 = ave.m8;
        } else {
            i2 = ave.G8;
        }
        int u0 = ave.u0(i2, wueVar);
        int[] iArr = l;
        if (iArr[z ? 1 : 0] != u0) {
            iArr[z ? 1 : 0] = u0;
            float B = pm.B(u0);
            if (B < 0.721f) {
                if (B < 0.25f) {
                    paintArr[z ? 1 : 0].setColor(en2.f(0.2f, u0, -1));
                    return;
                } else {
                    paintArr[z ? 1 : 0].setColor(en2.f(0.44f, u0, -1));
                    return;
                }
            }
            paintArr[z ? 1 : 0].setColor(en2.f(0.2f, u0, -16777216));
        }
    }

    public static SpannableStringBuilder e(Object[] objArr, int i2, boolean z) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "d ").append((CharSequence) rf6.a0(null, null, i2, objArr));
        fn2 fn2Var = new fn2(2131232248, 0);
        if (z) {
            fn2Var.L = 0.8f;
            fn2Var.M = 0.8f;
        } else {
            fn2Var.n = -1;
        }
        spannableStringBuilder.setSpan(fn2Var, 0, 1, 0);
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder f() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "d ").append((CharSequence) rf6.M0(2131744153, null));
        spannableStringBuilder.setSpan(new fn2(2131232263, 0), 0, 1, 0);
        return spannableStringBuilder;
    }

    public static void g(Canvas canvas, RectF rectF, Paint paint, float f2, float f3, float f4, float f5) {
        float f6;
        boolean z;
        float f7 = f3 - f2;
        if (f2 < f4 && f3 < f4 + f7) {
            f6 = f2;
            canvas.drawArc(rectF, f6, Math.min(f3, f4) - f2, false, paint);
            z = true;
        } else {
            f6 = f2;
            z = false;
        }
        float max = Math.max(f6, f5);
        float min = Math.min(f3, f4 + 360.0f);
        if (min < max) {
            if (!z) {
                if (f6 <= f4 || f3 >= f5) {
                    canvas.drawArc(rectF, f6, f7, false, paint);
                    return;
                }
                return;
            }
            return;
        }
        canvas.drawArc(rectF, max, min - max, false, paint);
    }

    public static void h(long j2, Canvas canvas, ImageReceiver imageReceiver, f9b f9bVar) {
        boolean z;
        boolean J = gg7.w1(zhf.w0).S1().J(j2);
        if (zhf.h(zhf.w0).e() != j2 && J) {
            z = true;
        } else {
            z = false;
        }
        i(j2, canvas, imageReceiver, z, f9bVar);
    }

    public static void i(long r30, android.graphics.Canvas r32, org.telegram.messenger.ImageReceiver r33, boolean r34, defpackage.f9b r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h9b.i(long, android.graphics.Canvas, org.telegram.messenger.ImageReceiver, boolean, f9b):void");
    }

    public static void j(Canvas canvas, f9b f9bVar, Paint paint, boolean z) {
        RectF rectF = n;
        if (z) {
            RectF rectF2 = p;
            rectF2.set(rectF);
            rectF2.inset(pm.M(0.5f), pm.M(0.5f));
            canvas.drawRoundRect(rectF2, pm.M(18.0f), pm.M(18.0f), paint);
            return;
        }
        float f2 = f9bVar.f;
        if (f2 == 0.0f) {
            canvas.drawCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, paint);
        } else {
            canvas.drawArc(rectF, (f2 / 2.0f) + 360.0f, 360.0f - f2, false, paint);
        }
    }

    public static void k(float f2, float f3, Canvas canvas, RectF rectF, boolean z) {
        Canvas canvas2;
        if (i == null) {
            i = new ore(rf6.M0(2131748461, null), 9.66f, pm.o());
        }
        if (g == null) {
            Paint paint = new Paint(1);
            g = paint;
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        }
        if (h == null) {
            h = new Paint(1);
        }
        if (f == null) {
            f = new RectF();
        }
        h.setColor(ave.q1(f2, ave.v0(null, ave.Xk, false)));
        float Y1 = pm.Y1(f3, pm.M(4.66f), pm.M(7.0f));
        float Y12 = pm.Y1(f3, pm.M(15.0f), pm.M(18.0f));
        float M = pm.M(2.0f);
        canvas.save();
        float j2 = ((i.j() + Y1) + Y1) / 2.0f;
        float f4 = 0.8f * Y12;
        float f5 = Y12 * 0.2f;
        f.set((rectF.centerX() - j2) - M, (rectF.bottom - f4) - M, rectF.centerX() + j2 + M, rectF.bottom + f5 + M);
        float V1 = pm.V1(0.7f, 1.0f, f2);
        canvas.scale(V1, V1, f.centerX(), f.centerY());
        RectF rectF2 = f;
        pm.j3(rectF2, f2, rectF2.centerX(), rectF2.centerY());
        RectF rectF3 = f;
        canvas.drawRoundRect(rectF3, rectF3.height() / 2.0f, f.height() / 2.0f, g);
        if (z) {
            f.set(rectF.centerX() - j2, rectF.bottom - f4, rectF.centerX() + j2, rectF.bottom + f5);
            RectF rectF4 = f;
            canvas.drawRoundRect(rectF4, rectF4.height() / 2.0f, f.height() / 2.0f, h);
            ore oreVar = i;
            RectF rectF5 = f;
            canvas2 = canvas;
            oreVar.c(rectF5.left + Y1, rectF5.centerY(), f2, -1, canvas2);
        } else {
            canvas2 = canvas;
        }
        canvas2.restore();
    }

    public static void l(Canvas canvas, RectF rectF, Paint paint, float f2, float f3, f9b f9bVar, boolean z) {
        if (z) {
            float height = rectF.height() * 0.32f;
            float f4 = ((((int) f2) / 90) * 90) + 90;
            float f5 = (-199.0f) + f4;
            Path path = q;
            path.rewind();
            path.addRoundRect(rectF, height, height, Path.Direction.CW);
            Matrix matrix = r;
            matrix.reset();
            matrix.postRotate(f4, rectF.centerX(), rectF.centerY());
            path.transform(matrix);
            PathMeasure pathMeasure = s;
            pathMeasure.setPath(path, false);
            float length = pathMeasure.getLength();
            Path path2 = t;
            path2.reset();
            pathMeasure.getSegment(((f2 - f5) / 360.0f) * length, length * ((f3 - f5) / 360.0f), path2, true);
            path2.rLineTo(0.0f, 0.0f);
            canvas.drawPath(path2, paint);
        } else if (f9bVar.k) {
            boolean z2 = f9bVar.m;
            if (!z2 && !f9bVar.l) {
                int i2 = (f2 > 90.0f ? 1 : (f2 == 90.0f ? 0 : -1));
                float f6 = f9bVar.f;
                if (i2 < 0) {
                    g(canvas, rectF, paint, f2, f3, (-f6) / 2.0f, f6 / 2.0f);
                } else {
                    g(canvas, rectF, paint, f2, f3, ((-f6) / 2.0f) + 180.0f, (f6 / 2.0f) + 180.0f);
                }
            } else if (f9bVar.l) {
                float f7 = f9bVar.f;
                g(canvas, rectF, paint, f2, f3, ((-f7) / 2.0f) + 180.0f, (f7 / 2.0f) + 180.0f);
            } else if (z2) {
                float f8 = f9bVar.f;
                g(canvas, rectF, paint, f2, f3, (-f8) / 2.0f, f8 / 2.0f);
            } else {
                canvas.drawArc(rectF, f2, f3 - f2, false, paint);
            }
        } else if (f9bVar.l) {
            float f9 = f9bVar.f;
            g(canvas, rectF, paint, f2, f3, ((-f9) / 2.0f) + 180.0f, (f9 / 2.0f) + 180.0f);
        } else if (f2 < 90.0f) {
            g(canvas, rectF, paint, f2, f3, f9bVar.g, f9bVar.h);
        } else {
            g(canvas, rectF, paint, f2, f3, -f9bVar.i, f9bVar.j);
        }
    }

    public static void m(android.graphics.Canvas r23, defpackage.t8b r24, org.telegram.messenger.ImageReceiver r25, defpackage.f9b r26, android.graphics.Paint r27, android.graphics.Paint r28, android.graphics.Paint r29, android.graphics.Paint r30, boolean r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h9b.m(android.graphics.Canvas, t8b, org.telegram.messenger.ImageReceiver, f9b, android.graphics.Paint, android.graphics.Paint, android.graphics.Paint, android.graphics.Paint, boolean):void");
    }

    public static defpackage.uw0 n(defpackage.qnc r18, java.lang.Runnable r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h9b.n(qnc, java.lang.Runnable):uw0");
    }

    public static Paint o(ImageReceiver imageReceiver) {
        if (b == null) {
            g65 g65Var = new g65();
            b = g65Var;
            g65Var.a = true;
            g65Var.b = true;
            g65Var.d(ave.v0(null, ave.Uk, false), ave.v0(null, ave.Vk, false), 0, 0);
            b.c.setStrokeWidth(pm.O(2.0f));
            b.c.setStyle(Paint.Style.STROKE);
            b.c.setStrokeCap(Paint.Cap.ROUND);
        }
        b.b(imageReceiver.O0, imageReceiver.P0, imageReceiver.v(), imageReceiver.w());
        return b.c;
    }

    public static Drawable p() {
        BitmapDrawable bitmapDrawable = m;
        if (bitmapDrawable == null) {
            Bitmap createBitmap = Bitmap.createBitmap(360, 180, Bitmap.Config.ARGB_8888);
            createBitmap.eraseColor(-7829368);
            Canvas canvas = new Canvas(createBitmap);
            TextPaint textPaint = new TextPaint(1);
            textPaint.setTextSize(15.0f);
            textPaint.setTextAlign(Paint.Align.CENTER);
            textPaint.setColor(en2.p(-16777216, 100));
            canvas.drawText("expired", 180.0f, 86.0f, textPaint);
            canvas.drawText("story", 180.0f, 106.0f, textPaint);
            BitmapDrawable bitmapDrawable2 = new BitmapDrawable(createBitmap);
            m = bitmapDrawable2;
            return bitmapDrawable2;
        }
        return bitmapDrawable;
    }

    public static Paint q(ImageReceiver imageReceiver) {
        if (c == null) {
            g65 g65Var = new g65();
            c = g65Var;
            g65Var.a = true;
            g65Var.b = true;
            g65Var.d(ave.v0(null, ave.Wk, false), ave.v0(null, ave.Xk, false), 0, 0);
            c.c.setStrokeWidth(pm.O(2.0f));
            c.c.setStyle(Paint.Style.STROKE);
            c.c.setStrokeCap(Paint.Cap.ROUND);
        }
        c.b(imageReceiver.O0, imageReceiver.P0, imageReceiver.v(), imageReceiver.w());
        return c.c;
    }

    public static int r(t8b t8bVar, long j2) {
        grc grcVar;
        grc grcVar2;
        int i2 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
        if (i2 == 0) {
            return 0;
        }
        int i3 = zhf.w0;
        if (i2 > 0) {
            s8d b2 = gg7.w1(i3).b2(Long.valueOf(j2));
            if (j2 == zhf.h(zhf.w0).n || b2 == null || (grcVar2 = b2.stories_max_id) == null || grcVar2.max_id <= 0 || b2.stories_unavailable) {
                return 0;
            }
            int i4 = t8bVar.f.get(j2, 0);
            grc grcVar3 = b2.stories_max_id;
            if (grcVar3.live) {
                return 3;
            }
            if (grcVar3.max_id <= i4) {
                return 2;
            }
            return 1;
        }
        iqb O0 = gg7.w1(i3).O0(Long.valueOf(-j2));
        if (O0 == null || (grcVar = O0.stories_max_id) == null || grcVar.max_id <= 0 || O0.stories_unavailable) {
            return 0;
        }
        int i5 = t8bVar.f.get(j2, 0);
        grc grcVar4 = O0.stories_max_id;
        if (grcVar4.live) {
            return 3;
        }
        if (grcVar4.max_id <= i5) {
            return 2;
        }
        return 1;
    }

    public static String s() {
        int max = (int) (Math.max(pm.f1().x, pm.f1().y) / pm.p);
        return of4.p(max, max, "_");
    }

    public static Paint t(ImageReceiver imageReceiver, boolean z) {
        g65[] g65VarArr = a;
        if (g65VarArr[z ? 1 : 0] == null) {
            g65 g65Var = new g65();
            g65VarArr[z ? 1 : 0] = g65Var;
            g65Var.a = true;
            g65Var.b = true;
            if (z) {
                g65Var.d(ave.v0(null, ave.Sk, false), ave.v0(null, ave.Tk, false), 0, 0);
            } else {
                g65Var.d(ave.v0(null, ave.Qk, false), ave.v0(null, ave.Rk, false), 0, 0);
            }
            g65VarArr[z ? 1 : 0].c.setStrokeWidth(pm.O(2.0f));
            g65VarArr[z ? 1 : 0].c.setStyle(Paint.Style.STROKE);
            g65VarArr[z ? 1 : 0].c.setStrokeCap(Paint.Cap.ROUND);
        }
        g65VarArr[z ? 1 : 0].b(imageReceiver.O0, imageReceiver.P0, imageReceiver.v(), imageReceiver.w());
        return g65VarArr[z ? 1 : 0].c;
    }

    public static CharSequence u(TextView textView, boolean z) {
        String M0;
        if (z) {
            M0 = rf6.M0(2131744086, null);
        } else {
            M0 = rf6.M0(2131743213, null);
        }
        if (M0.indexOf("…") > 0) {
            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(M0);
            qhf qhfVar = new qhf();
            valueOf.setSpan(qhfVar, valueOf.length() - 1, valueOf.length(), 0);
            qhfVar.a = textView;
            qhfVar.n = false;
            return valueOf;
        }
        return M0;
    }

    public static boolean v(e0d e0dVar) {
        if (e0dVar == null || ConnectionsManager.getInstance(zhf.w0).getCurrentTime() <= e0dVar.expire_date + 86400) {
            return false;
        }
        return true;
    }

    public static boolean w(int i2, e0d e0dVar) {
        if (ConnectionsManager.getInstance(i2).getCurrentTime() > e0dVar.expire_date) {
            return true;
        }
        return false;
    }

    public static void x(ImageReceiver imageReceiver, e0d e0dVar) {
        e0d e0dVar2;
        TLRPC.Photo photo;
        ArrayList<TLRPC.PhotoSize> arrayList;
        if (e0dVar == null) {
            return;
        }
        mfc mfcVar = e0dVar.media;
        if (mfcVar != null) {
            TLRPC.Document document = mfcVar.document;
            if (document != null) {
                imageReceiver.X(tq5.d(le4.y(document.thumbs, Integer.MAX_VALUE, false, null, false), e0dVar.media.document), "320_320", null, null, sq5.i(e0dVar.media.document.thumbs), 0L, null, e0dVar, 0);
                imageReceiver.a(new hfb(e0dVar));
                return;
            }
            e0dVar2 = e0dVar;
            photo = mfcVar.photo;
        } else {
            e0dVar2 = e0dVar;
            photo = null;
        }
        if (mfcVar instanceof lgc) {
            Bitmap createBitmap = Bitmap.createBitmap(10, 10, Bitmap.Config.ARGB_8888);
            createBitmap.eraseColor(en2.f(0.2f, -16777216, -1));
            imageReceiver.d0(createBitmap);
            imageReceiver.a(new hfb(e0dVar2));
        } else if (photo != null && (arrayList = photo.sizes) != null) {
            e0d e0dVar3 = e0dVar2;
            imageReceiver.W(null, null, tq5.j(le4.y(arrayList, Integer.MAX_VALUE, false, null, false), photo), "320_320", null, null, sq5.i(photo.sizes), 0L, null, e0dVar3, 0);
            imageReceiver.a(new hfb(e0dVar3));
        } else {
            imageReceiver.f();
        }
    }

    public static void y(ImageReceiver imageReceiver, e0d e0dVar) {
        ArrayList<TLRPC.PhotoSize> arrayList;
        if (e0dVar == null) {
            return;
        }
        mfc mfcVar = e0dVar.media;
        TLRPC.Document document = mfcVar.document;
        if (document != null) {
            imageReceiver.X(tq5.d(le4.y(document.thumbs, 1000, false, null, false), e0dVar.media.document), "100_100", null, null, sq5.i(e0dVar.media.document.thumbs), 0L, null, e0dVar, 0);
            return;
        }
        TLRPC.Photo photo = mfcVar.photo;
        if (photo != null && (arrayList = photo.sizes) != null) {
            imageReceiver.W(null, null, tq5.j(le4.y(arrayList, 1000, false, null, false), photo), "100_100", null, null, sq5.i(photo.sizes), 0L, null, e0dVar, 0);
        } else {
            imageReceiver.f();
        }
    }
}
