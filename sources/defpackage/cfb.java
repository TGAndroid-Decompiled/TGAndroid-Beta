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
public abstract class cfb {
    public static r65 b;
    public static r65 c;
    public static r65 d;
    public static Paint e;
    public static RectF f;
    public static Paint g;
    public static Paint h;
    public static ysb i;
    public static int j;
    public static BitmapDrawable m;
    public static final r65[] a = new r65[2];
    public static final Paint[] k = new Paint[2];
    public static final int[] l = new int[2];
    public static final RectF n = new RectF();
    public static final ow o = new ow((byte) 10);
    public static final RectF p = new RectF();
    private static final Path q = new Path();
    public static final Matrix r = new Matrix();
    public static final PathMeasure s = new PathMeasure();
    private static final Path t = new Path();

    public static void a(kua kuaVar) {
        String M0 = jh6.M0(2131743374, null);
        if (M0.indexOf("…") > 0) {
            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(M0);
            vic vicVar = new vic();
            valueOf.setSpan(vicVar, valueOf.length() - 1, valueOf.length(), 0);
            vicVar.a = kuaVar;
            vicVar.n = true;
            kuaVar.l(valueOf, false);
            return;
        }
        kuaVar.l(M0, false);
    }

    public static void b(TL_stories.StoryItem storyItem, TLRPC.User user) {
        if (user != null && storyItem.dialogId == djc.h(djc.t0).n && !v(storyItem)) {
            TL_stories.StoryViews storyViews = storyItem.views;
            if (storyViews == null) {
                storyViews = new TL_stories.TL_storyViews();
                storyItem.views = storyViews;
            }
            if (storyViews.views_count == 0) {
                storyViews.views_count = 1;
                storyViews.recent_viewers.add(Long.valueOf(user.id));
            }
        }
    }

    public static void c(ewb ewbVar) {
        if (e == null) {
            Paint paint = new Paint(1);
            e = paint;
            paint.setStyle(Paint.Style.STROKE);
            e.setStrokeWidth(am.O(1.3f));
            e.setStrokeCap(Paint.Cap.ROUND);
        }
        int w0 = jwb.w0(jwb.d6, ewbVar);
        if (j != w0) {
            j = w0;
            float B = am.B(w0);
            if (B < 0.721f) {
                int i2 = (B > 0.25f ? 1 : (B == 0.25f ? 0 : -1));
                Paint paint2 = e;
                if (i2 < 0) {
                    paint2.setColor(vo2.f(0.2f, w0, -1));
                    return;
                } else {
                    paint2.setColor(vo2.f(0.44f, w0, -1));
                    return;
                }
            }
            e.setColor(vo2.f(0.2f, w0, -16777216));
        }
    }

    public static void d(ewb ewbVar, boolean z) {
        int i2;
        Paint[] paintArr = k;
        if (paintArr[z ? 1 : 0] == null) {
            Paint paint = new Paint(1);
            paintArr[z ? 1 : 0] = paint;
            paint.setStyle(Paint.Style.STROKE);
            paintArr[z ? 1 : 0].setStrokeWidth(am.O(1.3f));
            paintArr[z ? 1 : 0].setStrokeCap(Paint.Cap.ROUND);
        }
        if (!z) {
            i2 = jwb.s8;
        } else {
            i2 = jwb.M8;
        }
        int w0 = jwb.w0(i2, ewbVar);
        int[] iArr = l;
        if (iArr[z ? 1 : 0] != w0) {
            iArr[z ? 1 : 0] = w0;
            float B = am.B(w0);
            if (B < 0.721f) {
                if (B < 0.25f) {
                    paintArr[z ? 1 : 0].setColor(vo2.f(0.2f, w0, -1));
                    return;
                } else {
                    paintArr[z ? 1 : 0].setColor(vo2.f(0.44f, w0, -1));
                    return;
                }
            }
            paintArr[z ? 1 : 0].setColor(vo2.f(0.2f, w0, -16777216));
        }
    }

    public static SpannableStringBuilder e(Object[] objArr, int i2, boolean z) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "d ").append((CharSequence) jh6.a0(null, null, i2, objArr));
        wo2 wo2Var = new wo2(2131232243, 0);
        if (z) {
            wo2Var.I = 0.8f;
            wo2Var.J = 0.8f;
        } else {
            wo2Var.n = -1;
        }
        spannableStringBuilder.setSpan(wo2Var, 0, 1, 0);
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder f() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "d ").append((CharSequence) jh6.M0(2131744311, null));
        spannableStringBuilder.setSpan(new wo2(2131232258, 0), 0, 1, 0);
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

    public static void h(long j2, Canvas canvas, ImageReceiver imageReceiver, zeb zebVar) {
        boolean z;
        boolean J = li7.s1(djc.t0).O1().J(j2);
        if (djc.h(djc.t0).e() != j2 && J) {
            z = true;
        } else {
            z = false;
        }
        i(j2, canvas, imageReceiver, z, zebVar);
    }

    public static void i(long r30, android.graphics.Canvas r32, org.telegram.messenger.ImageReceiver r33, boolean r34, defpackage.zeb r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cfb.i(long, android.graphics.Canvas, org.telegram.messenger.ImageReceiver, boolean, zeb):void");
    }

    public static void j(Canvas canvas, zeb zebVar, Paint paint, boolean z) {
        RectF rectF = n;
        if (z) {
            RectF rectF2 = p;
            rectF2.set(rectF);
            rectF2.inset(am.M(0.5f), am.M(0.5f));
            canvas.drawRoundRect(rectF2, am.M(18.0f), am.M(18.0f), paint);
            return;
        }
        float f2 = zebVar.f;
        if (f2 == 0.0f) {
            canvas.drawCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, paint);
        } else {
            canvas.drawArc(rectF, (f2 / 2.0f) + 360.0f, 360.0f - f2, false, paint);
        }
    }

    public static void k(float f2, float f3, Canvas canvas, RectF rectF, boolean z) {
        Canvas canvas2;
        if (i == null) {
            i = new ysb(jh6.M0(2131748552, null), 9.66f, am.o());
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
        h.setColor(jwb.r1(f2, jwb.x0(null, jwb.dl, false)));
        float X1 = am.X1(f3, am.M(4.66f), am.M(7.0f));
        float X12 = am.X1(f3, am.M(15.0f), am.M(18.0f));
        float M = am.M(2.0f);
        canvas.save();
        float j2 = ((i.j() + X1) + X1) / 2.0f;
        float f4 = 0.8f * X12;
        float f5 = X12 * 0.2f;
        f.set((rectF.centerX() - j2) - M, (rectF.bottom - f4) - M, rectF.centerX() + j2 + M, rectF.bottom + f5 + M);
        float U1 = am.U1(0.7f, 1.0f, f2);
        canvas.scale(U1, U1, f.centerX(), f.centerY());
        RectF rectF2 = f;
        am.h3(rectF2, f2, rectF2.centerX(), rectF2.centerY());
        RectF rectF3 = f;
        canvas.drawRoundRect(rectF3, rectF3.height() / 2.0f, f.height() / 2.0f, g);
        if (z) {
            f.set(rectF.centerX() - j2, rectF.bottom - f4, rectF.centerX() + j2, rectF.bottom + f5);
            RectF rectF4 = f;
            canvas.drawRoundRect(rectF4, rectF4.height() / 2.0f, f.height() / 2.0f, h);
            ysb ysbVar = i;
            RectF rectF5 = f;
            canvas2 = canvas;
            ysbVar.c(rectF5.left + X1, rectF5.centerY(), f2, -1, canvas2);
        } else {
            canvas2 = canvas;
        }
        canvas2.restore();
    }

    public static void l(Canvas canvas, RectF rectF, Paint paint, float f2, float f3, zeb zebVar, boolean z) {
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
        } else if (zebVar.k) {
            boolean z2 = zebVar.m;
            if (!z2 && !zebVar.l) {
                int i2 = (f2 > 90.0f ? 1 : (f2 == 90.0f ? 0 : -1));
                float f6 = zebVar.f;
                if (i2 < 0) {
                    g(canvas, rectF, paint, f2, f3, (-f6) / 2.0f, f6 / 2.0f);
                } else {
                    g(canvas, rectF, paint, f2, f3, ((-f6) / 2.0f) + 180.0f, (f6 / 2.0f) + 180.0f);
                }
            } else if (zebVar.l) {
                float f7 = zebVar.f;
                g(canvas, rectF, paint, f2, f3, ((-f7) / 2.0f) + 180.0f, (f7 / 2.0f) + 180.0f);
            } else if (z2) {
                float f8 = zebVar.f;
                g(canvas, rectF, paint, f2, f3, (-f8) / 2.0f, f8 / 2.0f);
            } else {
                canvas.drawArc(rectF, f2, f3 - f2, false, paint);
            }
        } else if (zebVar.l) {
            float f9 = zebVar.f;
            g(canvas, rectF, paint, f2, f3, ((-f9) / 2.0f) + 180.0f, (f9 / 2.0f) + 180.0f);
        } else if (f2 < 90.0f) {
            g(canvas, rectF, paint, f2, f3, zebVar.g, zebVar.h);
        } else {
            g(canvas, rectF, paint, f2, f3, -zebVar.i, zebVar.j);
        }
    }

    public static void m(android.graphics.Canvas r23, defpackage.meb r24, org.telegram.messenger.ImageReceiver r25, defpackage.zeb r26, android.graphics.Paint r27, android.graphics.Paint r28, android.graphics.Paint r29, android.graphics.Paint r30, boolean r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cfb.m(android.graphics.Canvas, meb, org.telegram.messenger.ImageReceiver, zeb, android.graphics.Paint, android.graphics.Paint, android.graphics.Paint, android.graphics.Paint, boolean):void");
    }

    public static defpackage.ww0 n(org.telegram.tgnet.tl.TL_stories.PeerStories r18, java.lang.Runnable r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cfb.n(org.telegram.tgnet.tl.TL_stories$PeerStories, java.lang.Runnable):ww0");
    }

    public static Paint o(ImageReceiver imageReceiver) {
        if (b == null) {
            r65 r65Var = new r65();
            b = r65Var;
            r65Var.a = true;
            r65Var.b = true;
            r65Var.d(jwb.x0(null, jwb.al, false), jwb.x0(null, jwb.bl, false), 0, 0);
            b.c.setStrokeWidth(am.O(2.0f));
            b.c.setStyle(Paint.Style.STROKE);
            b.c.setStrokeCap(Paint.Cap.ROUND);
        }
        b.b(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), imageReceiver.x());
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
            textPaint.setColor(vo2.o(-16777216, 100));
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
            r65 r65Var = new r65();
            c = r65Var;
            r65Var.a = true;
            r65Var.b = true;
            r65Var.d(jwb.x0(null, jwb.cl, false), jwb.x0(null, jwb.dl, false), 0, 0);
            c.c.setStrokeWidth(am.O(2.0f));
            c.c.setStyle(Paint.Style.STROKE);
            c.c.setStrokeCap(Paint.Cap.ROUND);
        }
        c.b(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), imageReceiver.x());
        return c.c;
    }

    public static int r(meb mebVar, long j2) {
        TLRPC.TL_recentStory tL_recentStory;
        TLRPC.TL_recentStory tL_recentStory2;
        int i2 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
        if (i2 == 0) {
            return 0;
        }
        int i3 = djc.t0;
        if (i2 > 0) {
            TLRPC.User X1 = li7.s1(i3).X1(Long.valueOf(j2));
            if (j2 == djc.h(djc.t0).n || X1 == null || (tL_recentStory2 = X1.stories_max_id) == null || tL_recentStory2.max_id <= 0 || X1.stories_unavailable) {
                return 0;
            }
            int i4 = mebVar.f.get(j2, 0);
            TLRPC.TL_recentStory tL_recentStory3 = X1.stories_max_id;
            if (tL_recentStory3.live) {
                return 3;
            }
            if (tL_recentStory3.max_id <= i4) {
                return 2;
            }
            return 1;
        }
        TLRPC.Chat M0 = li7.s1(i3).M0(Long.valueOf(-j2));
        if (M0 == null || (tL_recentStory = M0.stories_max_id) == null || tL_recentStory.max_id <= 0 || M0.stories_unavailable) {
            return 0;
        }
        int i5 = mebVar.f.get(j2, 0);
        TLRPC.TL_recentStory tL_recentStory4 = M0.stories_max_id;
        if (tL_recentStory4.live) {
            return 3;
        }
        if (tL_recentStory4.max_id <= i5) {
            return 2;
        }
        return 1;
    }

    public static String s() {
        int max = (int) (Math.max(am.e1().x, am.e1().y) / am.p);
        return ah4.m(max, max, "_");
    }

    public static Paint t(ImageReceiver imageReceiver, boolean z) {
        r65[] r65VarArr = a;
        if (r65VarArr[z ? 1 : 0] == null) {
            r65 r65Var = new r65();
            r65VarArr[z ? 1 : 0] = r65Var;
            r65Var.a = true;
            r65Var.b = true;
            if (z) {
                r65Var.d(jwb.x0(null, jwb.Yk, false), jwb.x0(null, jwb.Zk, false), 0, 0);
            } else {
                r65Var.d(jwb.x0(null, jwb.Wk, false), jwb.x0(null, jwb.Xk, false), 0, 0);
            }
            r65VarArr[z ? 1 : 0].c.setStrokeWidth(am.O(2.0f));
            r65VarArr[z ? 1 : 0].c.setStyle(Paint.Style.STROKE);
            r65VarArr[z ? 1 : 0].c.setStrokeCap(Paint.Cap.ROUND);
        }
        r65VarArr[z ? 1 : 0].b(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), imageReceiver.x());
        return r65VarArr[z ? 1 : 0].c;
    }

    public static CharSequence u(TextView textView, boolean z) {
        String M0;
        if (z) {
            M0 = jh6.M0(2131744245, null);
        } else {
            M0 = jh6.M0(2131743374, null);
        }
        if (M0.indexOf("…") > 0) {
            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(M0);
            vic vicVar = new vic();
            valueOf.setSpan(vicVar, valueOf.length() - 1, valueOf.length(), 0);
            vicVar.a = textView;
            vicVar.n = false;
            return valueOf;
        }
        return M0;
    }

    public static boolean v(TL_stories.StoryItem storyItem) {
        if (storyItem == null || ConnectionsManager.getInstance(djc.t0).getCurrentTime() <= storyItem.expire_date + 86400) {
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
                imageReceiver.Z(vs5.c(gf4.x(document.thumbs, Integer.MAX_VALUE, false, null, false), storyItem.media.document), "320_320", null, null, us5.i(storyItem.media.document.thumbs), 0L, null, storyItem, 0);
                imageReceiver.a(new zkb(storyItem));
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
            createBitmap.eraseColor(vo2.f(0.2f, -16777216, -1));
            imageReceiver.f0(createBitmap);
            imageReceiver.a(new zkb(storyItem2));
        } else if (photo != null && (arrayList = photo.sizes) != null) {
            TL_stories.StoryItem storyItem3 = storyItem2;
            imageReceiver.Y(null, null, vs5.i(gf4.x(arrayList, Integer.MAX_VALUE, false, null, false), photo), "320_320", null, null, us5.i(photo.sizes), 0L, null, storyItem3, 0);
            imageReceiver.a(new zkb(storyItem3));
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
            imageReceiver.Z(vs5.c(gf4.x(document.thumbs, 1000, false, null, false), storyItem.media.document), "100_100", null, null, us5.i(storyItem.media.document.thumbs), 0L, null, storyItem, 0);
            return;
        }
        TLRPC.Photo photo = messageMedia.photo;
        if (photo != null && (arrayList = photo.sizes) != null) {
            imageReceiver.Y(null, null, vs5.i(gf4.x(arrayList, 1000, false, null, false), photo), "100_100", null, null, us5.i(photo.sizes), 0L, null, storyItem, 0);
        } else {
            imageReceiver.f();
        }
    }
}
