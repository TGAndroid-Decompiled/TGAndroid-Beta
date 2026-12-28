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
import org.telegram.tgnet.tl.TL_stories;
public abstract class teb {
    public static a95 b;
    public static a95 c;
    public static a95 d;
    public static Paint e;
    public static RectF f;
    public static Paint g;
    public static Paint h;
    public static qfe i;
    public static int j;
    public static BitmapDrawable m;
    public static final a95[] a = new a95[2];
    public static final Paint[] k = new Paint[2];
    public static final int[] l = new int[2];
    public static final RectF n = new RectF();
    public static final bx o = new bx((byte) 10);
    public static final RectF p = new RectF();
    private static final Path q = new Path();
    public static final Matrix r = new Matrix();
    public static final PathMeasure s = new PathMeasure();
    private static final Path t = new Path();

    public static void a(hua huaVar) {
        String M0 = ki6.M0(2131743249, null);
        if (M0.indexOf("…") > 0) {
            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(M0);
            u5f u5fVar = new u5f();
            valueOf.setSpan(u5fVar, valueOf.length() - 1, valueOf.length(), 0);
            u5fVar.a = huaVar;
            u5fVar.n = true;
            huaVar.l(valueOf, false);
            return;
        }
        huaVar.l(M0, false);
    }

    public static void b(TL_stories.StoryItem storyItem, qzc qzcVar) {
        if (qzcVar != null && storyItem.dialogId == b6f.h(b6f.w0).n && !v(storyItem)) {
            dsc dscVar = storyItem.views;
            if (dscVar == null) {
                dscVar = new dsc();
                storyItem.views = dscVar;
            }
            if (dscVar.views_count == 0) {
                dscVar.views_count = 1;
                dscVar.recent_viewers.add(Long.valueOf(qzcVar.id));
            }
        }
    }

    public static void c(wie wieVar) {
        if (e == null) {
            Paint paint = new Paint(1);
            e = paint;
            paint.setStyle(Paint.Style.STROKE);
            e.setStrokeWidth(nm.O(1.3f));
            e.setStrokeCap(Paint.Cap.ROUND);
        }
        int u0 = aje.u0(aje.X5, wieVar);
        if (j != u0) {
            j = u0;
            float B = nm.B(u0);
            if (B < 0.721f) {
                int i2 = (B > 0.25f ? 1 : (B == 0.25f ? 0 : -1));
                Paint paint2 = e;
                if (i2 < 0) {
                    paint2.setColor(ro2.f(0.2f, u0, -1));
                    return;
                } else {
                    paint2.setColor(ro2.f(0.44f, u0, -1));
                    return;
                }
            }
            e.setColor(ro2.f(0.2f, u0, -16777216));
        }
    }

    public static void d(wie wieVar, boolean z) {
        int i2;
        Paint[] paintArr = k;
        if (paintArr[z ? 1 : 0] == null) {
            Paint paint = new Paint(1);
            paintArr[z ? 1 : 0] = paint;
            paint.setStyle(Paint.Style.STROKE);
            paintArr[z ? 1 : 0].setStrokeWidth(nm.O(1.3f));
            paintArr[z ? 1 : 0].setStrokeCap(Paint.Cap.ROUND);
        }
        if (!z) {
            i2 = aje.m8;
        } else {
            i2 = aje.G8;
        }
        int u0 = aje.u0(i2, wieVar);
        int[] iArr = l;
        if (iArr[z ? 1 : 0] != u0) {
            iArr[z ? 1 : 0] = u0;
            float B = nm.B(u0);
            if (B < 0.721f) {
                if (B < 0.25f) {
                    paintArr[z ? 1 : 0].setColor(ro2.f(0.2f, u0, -1));
                    return;
                } else {
                    paintArr[z ? 1 : 0].setColor(ro2.f(0.44f, u0, -1));
                    return;
                }
            }
            paintArr[z ? 1 : 0].setColor(ro2.f(0.2f, u0, -16777216));
        }
    }

    public static SpannableStringBuilder e(Object[] objArr, int i2, boolean z) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "d ").append((CharSequence) ki6.a0(null, null, i2, objArr));
        so2 so2Var = new so2(2131232248, 0);
        if (z) {
            so2Var.L = 0.8f;
            so2Var.M = 0.8f;
        } else {
            so2Var.n = -1;
        }
        spannableStringBuilder.setSpan(so2Var, 0, 1, 0);
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder f() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "d ").append((CharSequence) ki6.M0(2131744188, null));
        spannableStringBuilder.setSpan(new so2(2131232263, 0), 0, 1, 0);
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

    public static void h(long j2, Canvas canvas, ImageReceiver imageReceiver, qeb qebVar) {
        boolean z;
        boolean J = gj7.w1(b6f.w0).S1().J(j2);
        if (b6f.h(b6f.w0).e() != j2 && J) {
            z = true;
        } else {
            z = false;
        }
        i(j2, canvas, imageReceiver, z, qebVar);
    }

    public static void i(long r30, android.graphics.Canvas r32, org.telegram.messenger.ImageReceiver r33, boolean r34, defpackage.qeb r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.teb.i(long, android.graphics.Canvas, org.telegram.messenger.ImageReceiver, boolean, qeb):void");
    }

    public static void j(Canvas canvas, qeb qebVar, Paint paint, boolean z) {
        RectF rectF = n;
        if (z) {
            RectF rectF2 = p;
            rectF2.set(rectF);
            rectF2.inset(nm.M(0.5f), nm.M(0.5f));
            canvas.drawRoundRect(rectF2, nm.M(18.0f), nm.M(18.0f), paint);
            return;
        }
        float f2 = qebVar.f;
        if (f2 == 0.0f) {
            canvas.drawCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, paint);
        } else {
            canvas.drawArc(rectF, (f2 / 2.0f) + 360.0f, 360.0f - f2, false, paint);
        }
    }

    public static void k(float f2, float f3, Canvas canvas, RectF rectF, boolean z) {
        Canvas canvas2;
        if (i == null) {
            i = new qfe(ki6.M0(2131748464, null), 9.66f, nm.o());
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
        h.setColor(aje.q1(f2, aje.v0(null, aje.Xk, false)));
        float Y1 = nm.Y1(f3, nm.M(4.66f), nm.M(7.0f));
        float Y12 = nm.Y1(f3, nm.M(15.0f), nm.M(18.0f));
        float M = nm.M(2.0f);
        canvas.save();
        float j2 = ((i.j() + Y1) + Y1) / 2.0f;
        float f4 = 0.8f * Y12;
        float f5 = Y12 * 0.2f;
        f.set((rectF.centerX() - j2) - M, (rectF.bottom - f4) - M, rectF.centerX() + j2 + M, rectF.bottom + f5 + M);
        float V1 = nm.V1(0.7f, 1.0f, f2);
        canvas.scale(V1, V1, f.centerX(), f.centerY());
        RectF rectF2 = f;
        nm.j3(rectF2, f2, rectF2.centerX(), rectF2.centerY());
        RectF rectF3 = f;
        canvas.drawRoundRect(rectF3, rectF3.height() / 2.0f, f.height() / 2.0f, g);
        if (z) {
            f.set(rectF.centerX() - j2, rectF.bottom - f4, rectF.centerX() + j2, rectF.bottom + f5);
            RectF rectF4 = f;
            canvas.drawRoundRect(rectF4, rectF4.height() / 2.0f, f.height() / 2.0f, h);
            qfe qfeVar = i;
            RectF rectF5 = f;
            canvas2 = canvas;
            qfeVar.c(rectF5.left + Y1, rectF5.centerY(), f2, -1, canvas2);
        } else {
            canvas2 = canvas;
        }
        canvas2.restore();
    }

    public static void l(Canvas canvas, RectF rectF, Paint paint, float f2, float f3, qeb qebVar, boolean z) {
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
        } else if (qebVar.k) {
            boolean z2 = qebVar.m;
            if (!z2 && !qebVar.l) {
                int i2 = (f2 > 90.0f ? 1 : (f2 == 90.0f ? 0 : -1));
                float f6 = qebVar.f;
                if (i2 < 0) {
                    g(canvas, rectF, paint, f2, f3, (-f6) / 2.0f, f6 / 2.0f);
                } else {
                    g(canvas, rectF, paint, f2, f3, ((-f6) / 2.0f) + 180.0f, (f6 / 2.0f) + 180.0f);
                }
            } else if (qebVar.l) {
                float f7 = qebVar.f;
                g(canvas, rectF, paint, f2, f3, ((-f7) / 2.0f) + 180.0f, (f7 / 2.0f) + 180.0f);
            } else if (z2) {
                float f8 = qebVar.f;
                g(canvas, rectF, paint, f2, f3, (-f8) / 2.0f, f8 / 2.0f);
            } else {
                canvas.drawArc(rectF, f2, f3 - f2, false, paint);
            }
        } else if (qebVar.l) {
            float f9 = qebVar.f;
            g(canvas, rectF, paint, f2, f3, ((-f9) / 2.0f) + 180.0f, (f9 / 2.0f) + 180.0f);
        } else if (f2 < 90.0f) {
            g(canvas, rectF, paint, f2, f3, qebVar.g, qebVar.h);
        } else {
            g(canvas, rectF, paint, f2, f3, -qebVar.i, qebVar.j);
        }
    }

    public static void m(android.graphics.Canvas r23, defpackage.deb r24, org.telegram.messenger.ImageReceiver r25, defpackage.qeb r26, android.graphics.Paint r27, android.graphics.Paint r28, android.graphics.Paint r29, android.graphics.Paint r30, boolean r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.teb.m(android.graphics.Canvas, deb, org.telegram.messenger.ImageReceiver, qeb, android.graphics.Paint, android.graphics.Paint, android.graphics.Paint, android.graphics.Paint, boolean):void");
    }

    public static defpackage.ex0 n(defpackage.nic r18, java.lang.Runnable r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.teb.n(nic, java.lang.Runnable):ex0");
    }

    public static Paint o(ImageReceiver imageReceiver) {
        if (b == null) {
            a95 a95Var = new a95();
            b = a95Var;
            a95Var.a = true;
            a95Var.b = true;
            a95Var.d(aje.v0(null, aje.Uk, false), aje.v0(null, aje.Vk, false), 0, 0);
            b.c.setStrokeWidth(nm.O(2.0f));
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
            textPaint.setColor(ro2.p(-16777216, 100));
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
            a95 a95Var = new a95();
            c = a95Var;
            a95Var.a = true;
            a95Var.b = true;
            a95Var.d(aje.v0(null, aje.Wk, false), aje.v0(null, aje.Xk, false), 0, 0);
            c.c.setStrokeWidth(nm.O(2.0f));
            c.c.setStyle(Paint.Style.STROKE);
            c.c.setStrokeCap(Paint.Cap.ROUND);
        }
        c.b(imageReceiver.O0, imageReceiver.P0, imageReceiver.v(), imageReceiver.w());
        return c.c;
    }

    public static int r(deb debVar, long j2) {
        llc llcVar;
        llc llcVar2;
        int i2 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
        if (i2 == 0) {
            return 0;
        }
        int i3 = b6f.w0;
        if (i2 > 0) {
            qzc b2 = gj7.w1(i3).b2(Long.valueOf(j2));
            if (j2 == b6f.h(b6f.w0).n || b2 == null || (llcVar2 = b2.stories_max_id) == null || llcVar2.max_id <= 0 || b2.stories_unavailable) {
                return 0;
            }
            int i4 = debVar.f.get(j2, 0);
            llc llcVar3 = b2.stories_max_id;
            if (llcVar3.live) {
                return 3;
            }
            if (llcVar3.max_id <= i4) {
                return 2;
            }
            return 1;
        }
        tub O0 = gj7.w1(i3).O0(Long.valueOf(-j2));
        if (O0 == null || (llcVar = O0.stories_max_id) == null || llcVar.max_id <= 0 || O0.stories_unavailable) {
            return 0;
        }
        int i5 = debVar.f.get(j2, 0);
        llc llcVar4 = O0.stories_max_id;
        if (llcVar4.live) {
            return 3;
        }
        if (llcVar4.max_id <= i5) {
            return 2;
        }
        return 1;
    }

    public static String s() {
        int max = (int) (Math.max(nm.f1().x, nm.f1().y) / nm.p);
        return rh4.o(max, max, "_");
    }

    public static Paint t(ImageReceiver imageReceiver, boolean z) {
        a95[] a95VarArr = a;
        if (a95VarArr[z ? 1 : 0] == null) {
            a95 a95Var = new a95();
            a95VarArr[z ? 1 : 0] = a95Var;
            a95Var.a = true;
            a95Var.b = true;
            if (z) {
                a95Var.d(aje.v0(null, aje.Sk, false), aje.v0(null, aje.Tk, false), 0, 0);
            } else {
                a95Var.d(aje.v0(null, aje.Qk, false), aje.v0(null, aje.Rk, false), 0, 0);
            }
            a95VarArr[z ? 1 : 0].c.setStrokeWidth(nm.O(2.0f));
            a95VarArr[z ? 1 : 0].c.setStyle(Paint.Style.STROKE);
            a95VarArr[z ? 1 : 0].c.setStrokeCap(Paint.Cap.ROUND);
        }
        a95VarArr[z ? 1 : 0].b(imageReceiver.O0, imageReceiver.P0, imageReceiver.v(), imageReceiver.w());
        return a95VarArr[z ? 1 : 0].c;
    }

    public static CharSequence u(TextView textView, boolean z) {
        String M0;
        if (z) {
            M0 = ki6.M0(2131744122, null);
        } else {
            M0 = ki6.M0(2131743249, null);
        }
        if (M0.indexOf("…") > 0) {
            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(M0);
            u5f u5fVar = new u5f();
            valueOf.setSpan(u5fVar, valueOf.length() - 1, valueOf.length(), 0);
            u5fVar.a = textView;
            u5fVar.n = false;
            return valueOf;
        }
        return M0;
    }

    public static boolean v(TL_stories.StoryItem storyItem) {
        if (storyItem == null || ConnectionsManager.getInstance(b6f.w0).getCurrentTime() <= storyItem.expire_date + 86400) {
            return false;
        }
        return true;
    }

    public static boolean w(int i2, TL_stories.StoryItem storyItem) {
        if (ConnectionsManager.getInstance(i2).getCurrentTime() > storyItem.expire_date) {
            return true;
        }
        return false;
    }

    public static void x(ImageReceiver imageReceiver, TL_stories.StoryItem storyItem) {
        TL_stories.StoryItem storyItem2;
        TLRPC.Photo photo;
        ArrayList<TLRPC.PhotoSize> arrayList;
        if (storyItem == null) {
            return;
        }
        TLRPC.MessageMedia messageMedia = storyItem.media;
        if (messageMedia != null) {
            TLRPC.Document document = messageMedia.document;
            if (document != null) {
                imageReceiver.X(yt5.c(og4.y(document.thumbs, Integer.MAX_VALUE, false, null, false), storyItem.media.document), "320_320", null, null, xt5.i(storyItem.media.document.thumbs), 0L, null, storyItem, 0);
                imageReceiver.a(new vkb(storyItem));
                return;
            }
            storyItem2 = storyItem;
            photo = messageMedia.photo;
        } else {
            storyItem2 = storyItem;
            photo = null;
        }
        if (messageMedia instanceof TLRPC.TL_messageMediaUnsupported) {
            Bitmap createBitmap = Bitmap.createBitmap(10, 10, Bitmap.Config.ARGB_8888);
            createBitmap.eraseColor(ro2.f(0.2f, -16777216, -1));
            imageReceiver.d0(createBitmap);
            imageReceiver.a(new vkb(storyItem2));
        } else if (photo != null && (arrayList = photo.sizes) != null) {
            TL_stories.StoryItem storyItem3 = storyItem2;
            imageReceiver.W(null, null, yt5.i(og4.y(arrayList, Integer.MAX_VALUE, false, null, false), photo), "320_320", null, null, xt5.i(photo.sizes), 0L, null, storyItem3, 0);
            imageReceiver.a(new vkb(storyItem3));
        } else {
            imageReceiver.f();
        }
    }

    public static void y(ImageReceiver imageReceiver, TL_stories.StoryItem storyItem) {
        ArrayList<TLRPC.PhotoSize> arrayList;
        if (storyItem == null) {
            return;
        }
        TLRPC.MessageMedia messageMedia = storyItem.media;
        TLRPC.Document document = messageMedia.document;
        if (document != null) {
            imageReceiver.X(yt5.c(og4.y(document.thumbs, 1000, false, null, false), storyItem.media.document), "100_100", null, null, xt5.i(storyItem.media.document.thumbs), 0L, null, storyItem, 0);
            return;
        }
        TLRPC.Photo photo = messageMedia.photo;
        if (photo != null && (arrayList = photo.sizes) != null) {
            imageReceiver.W(null, null, yt5.i(og4.y(arrayList, 1000, false, null, false), photo), "100_100", null, null, xt5.i(photo.sizes), 0L, null, storyItem, 0);
        } else {
            imageReceiver.f();
        }
    }
}
