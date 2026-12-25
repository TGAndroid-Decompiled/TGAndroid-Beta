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
public abstract class lpb {
    public static gd5 b;
    public static gd5 c;
    public static gd5 d;
    public static Paint e;
    public static RectF f;
    public static Paint g;
    public static Paint h;
    public static t3c i;
    public static int j;
    public static BitmapDrawable m;
    public static final gd5[] a = new gd5[2];
    public static final Paint[] k = new Paint[2];
    public static final int[] l = new int[2];
    public static final RectF n = new RectF();
    public static final rx o = new rx((byte) 10);
    public static final RectF p = new RectF();
    private static final Path q = new Path();
    public static final Matrix r = new Matrix();
    public static final PathMeasure s = new PathMeasure();
    private static final Path t = new Path();

    public static void a(q4b q4bVar) {
        String M0 = uo6.M0(2131743249, null);
        if (M0.indexOf("…") > 0) {
            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(M0);
            quc qucVar = new quc();
            valueOf.setSpan(qucVar, valueOf.length() - 1, valueOf.length(), 0);
            qucVar.a = q4bVar;
            qucVar.n = true;
            q4bVar.l(valueOf, false);
            return;
        }
        q4bVar.l(M0, false);
    }

    public static void b(TL_stories.StoryItem storyItem, TLRPC.User user) {
        if (user != null && storyItem.dialogId == yuc.h(yuc.w0).n && !v(storyItem)) {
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

    public static void c(z6c z6cVar) {
        if (e == null) {
            Paint paint = new Paint(1);
            e = paint;
            paint.setStyle(Paint.Style.STROKE);
            e.setStrokeWidth(cn.O(1.3f));
            e.setStrokeCap(Paint.Cap.ROUND);
        }
        int u0 = d7c.u0(d7c.X5, z6cVar);
        if (j != u0) {
            j = u0;
            float B = cn.B(u0);
            if (B < 0.721f) {
                int i2 = (B > 0.25f ? 1 : (B == 0.25f ? 0 : -1));
                Paint paint2 = e;
                if (i2 < 0) {
                    paint2.setColor(mr2.f(0.2f, u0, -1));
                    return;
                } else {
                    paint2.setColor(mr2.f(0.44f, u0, -1));
                    return;
                }
            }
            e.setColor(mr2.f(0.2f, u0, -16777216));
        }
    }

    public static void d(z6c z6cVar, boolean z) {
        int i2;
        Paint[] paintArr = k;
        if (paintArr[z ? 1 : 0] == null) {
            Paint paint = new Paint(1);
            paintArr[z ? 1 : 0] = paint;
            paint.setStyle(Paint.Style.STROKE);
            paintArr[z ? 1 : 0].setStrokeWidth(cn.O(1.3f));
            paintArr[z ? 1 : 0].setStrokeCap(Paint.Cap.ROUND);
        }
        if (!z) {
            i2 = d7c.m8;
        } else {
            i2 = d7c.G8;
        }
        int u0 = d7c.u0(i2, z6cVar);
        int[] iArr = l;
        if (iArr[z ? 1 : 0] != u0) {
            iArr[z ? 1 : 0] = u0;
            float B = cn.B(u0);
            if (B < 0.721f) {
                if (B < 0.25f) {
                    paintArr[z ? 1 : 0].setColor(mr2.f(0.2f, u0, -1));
                    return;
                } else {
                    paintArr[z ? 1 : 0].setColor(mr2.f(0.44f, u0, -1));
                    return;
                }
            }
            paintArr[z ? 1 : 0].setColor(mr2.f(0.2f, u0, -16777216));
        }
    }

    public static SpannableStringBuilder e(Object[] objArr, int i2, boolean z) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "d ").append((CharSequence) uo6.a0(null, null, i2, objArr));
        nr2 nr2Var = new nr2(2131232248, 0);
        if (z) {
            nr2Var.L = 0.8f;
            nr2Var.M = 0.8f;
        } else {
            nr2Var.n = -1;
        }
        spannableStringBuilder.setSpan(nr2Var, 0, 1, 0);
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder f() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "d ").append((CharSequence) uo6.M0(2131744188, null));
        spannableStringBuilder.setSpan(new nr2(2131232263, 0), 0, 1, 0);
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

    public static void h(long j2, Canvas canvas, ImageReceiver imageReceiver, ipb ipbVar) {
        boolean z;
        boolean J = cq7.w1(yuc.w0).S1().J(j2);
        if (yuc.h(yuc.w0).e() != j2 && J) {
            z = true;
        } else {
            z = false;
        }
        i(j2, canvas, imageReceiver, z, ipbVar);
    }

    public static void i(long r30, android.graphics.Canvas r32, org.telegram.messenger.ImageReceiver r33, boolean r34, defpackage.ipb r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lpb.i(long, android.graphics.Canvas, org.telegram.messenger.ImageReceiver, boolean, ipb):void");
    }

    public static void j(Canvas canvas, ipb ipbVar, Paint paint, boolean z) {
        RectF rectF = n;
        if (z) {
            RectF rectF2 = p;
            rectF2.set(rectF);
            rectF2.inset(cn.M(0.5f), cn.M(0.5f));
            canvas.drawRoundRect(rectF2, cn.M(18.0f), cn.M(18.0f), paint);
            return;
        }
        float f2 = ipbVar.f;
        if (f2 == 0.0f) {
            canvas.drawCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, paint);
        } else {
            canvas.drawArc(rectF, (f2 / 2.0f) + 360.0f, 360.0f - f2, false, paint);
        }
    }

    public static void k(float f2, float f3, Canvas canvas, RectF rectF, boolean z) {
        Canvas canvas2;
        if (i == null) {
            i = new t3c(uo6.M0(2131748464, null), 9.66f, cn.o());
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
        h.setColor(d7c.q1(f2, d7c.v0(null, d7c.Xk, false)));
        float Y1 = cn.Y1(f3, cn.M(4.66f), cn.M(7.0f));
        float Y12 = cn.Y1(f3, cn.M(15.0f), cn.M(18.0f));
        float M = cn.M(2.0f);
        canvas.save();
        float j2 = ((i.j() + Y1) + Y1) / 2.0f;
        float f4 = 0.8f * Y12;
        float f5 = Y12 * 0.2f;
        f.set((rectF.centerX() - j2) - M, (rectF.bottom - f4) - M, rectF.centerX() + j2 + M, rectF.bottom + f5 + M);
        float V1 = cn.V1(0.7f, 1.0f, f2);
        canvas.scale(V1, V1, f.centerX(), f.centerY());
        RectF rectF2 = f;
        cn.i3(rectF2, f2, rectF2.centerX(), rectF2.centerY());
        RectF rectF3 = f;
        canvas.drawRoundRect(rectF3, rectF3.height() / 2.0f, f.height() / 2.0f, g);
        if (z) {
            f.set(rectF.centerX() - j2, rectF.bottom - f4, rectF.centerX() + j2, rectF.bottom + f5);
            RectF rectF4 = f;
            canvas.drawRoundRect(rectF4, rectF4.height() / 2.0f, f.height() / 2.0f, h);
            t3c t3cVar = i;
            RectF rectF5 = f;
            canvas2 = canvas;
            t3cVar.c(rectF5.left + Y1, rectF5.centerY(), f2, -1, canvas2);
        } else {
            canvas2 = canvas;
        }
        canvas2.restore();
    }

    public static void l(Canvas canvas, RectF rectF, Paint paint, float f2, float f3, ipb ipbVar, boolean z) {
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
        } else if (ipbVar.k) {
            boolean z2 = ipbVar.m;
            if (!z2 && !ipbVar.l) {
                int i2 = (f2 > 90.0f ? 1 : (f2 == 90.0f ? 0 : -1));
                float f6 = ipbVar.f;
                if (i2 < 0) {
                    g(canvas, rectF, paint, f2, f3, (-f6) / 2.0f, f6 / 2.0f);
                } else {
                    g(canvas, rectF, paint, f2, f3, ((-f6) / 2.0f) + 180.0f, (f6 / 2.0f) + 180.0f);
                }
            } else if (ipbVar.l) {
                float f7 = ipbVar.f;
                g(canvas, rectF, paint, f2, f3, ((-f7) / 2.0f) + 180.0f, (f7 / 2.0f) + 180.0f);
            } else if (z2) {
                float f8 = ipbVar.f;
                g(canvas, rectF, paint, f2, f3, (-f8) / 2.0f, f8 / 2.0f);
            } else {
                canvas.drawArc(rectF, f2, f3 - f2, false, paint);
            }
        } else if (ipbVar.l) {
            float f9 = ipbVar.f;
            g(canvas, rectF, paint, f2, f3, ((-f9) / 2.0f) + 180.0f, (f9 / 2.0f) + 180.0f);
        } else if (f2 < 90.0f) {
            g(canvas, rectF, paint, f2, f3, ipbVar.g, ipbVar.h);
        } else {
            g(canvas, rectF, paint, f2, f3, -ipbVar.i, ipbVar.j);
        }
    }

    public static void m(android.graphics.Canvas r23, defpackage.uob r24, org.telegram.messenger.ImageReceiver r25, defpackage.ipb r26, android.graphics.Paint r27, android.graphics.Paint r28, android.graphics.Paint r29, android.graphics.Paint r30, boolean r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lpb.m(android.graphics.Canvas, uob, org.telegram.messenger.ImageReceiver, ipb, android.graphics.Paint, android.graphics.Paint, android.graphics.Paint, android.graphics.Paint, boolean):void");
    }

    public static defpackage.iy0 n(org.telegram.tgnet.tl.TL_stories.PeerStories r18, java.lang.Runnable r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lpb.n(org.telegram.tgnet.tl.TL_stories$PeerStories, java.lang.Runnable):iy0");
    }

    public static Paint o(ImageReceiver imageReceiver) {
        if (b == null) {
            gd5 gd5Var = new gd5();
            b = gd5Var;
            gd5Var.a = true;
            gd5Var.b = true;
            gd5Var.d(d7c.v0(null, d7c.Uk, false), d7c.v0(null, d7c.Vk, false), 0, 0);
            b.c.setStrokeWidth(cn.O(2.0f));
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
            textPaint.setColor(mr2.p(-16777216, 100));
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
            gd5 gd5Var = new gd5();
            c = gd5Var;
            gd5Var.a = true;
            gd5Var.b = true;
            gd5Var.d(d7c.v0(null, d7c.Wk, false), d7c.v0(null, d7c.Xk, false), 0, 0);
            c.c.setStrokeWidth(cn.O(2.0f));
            c.c.setStyle(Paint.Style.STROKE);
            c.c.setStrokeCap(Paint.Cap.ROUND);
        }
        c.b(imageReceiver.O0, imageReceiver.P0, imageReceiver.v(), imageReceiver.w());
        return c.c;
    }

    public static int r(uob uobVar, long j2) {
        TLRPC.TL_recentStory tL_recentStory;
        TLRPC.TL_recentStory tL_recentStory2;
        int i2 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
        if (i2 == 0) {
            return 0;
        }
        int i3 = yuc.w0;
        if (i2 > 0) {
            TLRPC.User b2 = cq7.w1(i3).b2(Long.valueOf(j2));
            if (j2 == yuc.h(yuc.w0).n || b2 == null || (tL_recentStory2 = b2.stories_max_id) == null || tL_recentStory2.max_id <= 0 || b2.stories_unavailable) {
                return 0;
            }
            int i4 = uobVar.f.get(j2, 0);
            TLRPC.TL_recentStory tL_recentStory3 = b2.stories_max_id;
            if (tL_recentStory3.live) {
                return 3;
            }
            if (tL_recentStory3.max_id <= i4) {
                return 2;
            }
            return 1;
        }
        TLRPC.Chat O0 = cq7.w1(i3).O0(Long.valueOf(-j2));
        if (O0 == null || (tL_recentStory = O0.stories_max_id) == null || tL_recentStory.max_id <= 0 || O0.stories_unavailable) {
            return 0;
        }
        int i5 = uobVar.f.get(j2, 0);
        TLRPC.TL_recentStory tL_recentStory4 = O0.stories_max_id;
        if (tL_recentStory4.live) {
            return 3;
        }
        if (tL_recentStory4.max_id <= i5) {
            return 2;
        }
        return 1;
    }

    public static String s() {
        int max = (int) (Math.max(cn.f1().x, cn.f1().y) / cn.p);
        return pl4.o(max, max, "_");
    }

    public static Paint t(ImageReceiver imageReceiver, boolean z) {
        gd5[] gd5VarArr = a;
        if (gd5VarArr[z ? 1 : 0] == null) {
            gd5 gd5Var = new gd5();
            gd5VarArr[z ? 1 : 0] = gd5Var;
            gd5Var.a = true;
            gd5Var.b = true;
            if (z) {
                gd5Var.d(d7c.v0(null, d7c.Sk, false), d7c.v0(null, d7c.Tk, false), 0, 0);
            } else {
                gd5Var.d(d7c.v0(null, d7c.Qk, false), d7c.v0(null, d7c.Rk, false), 0, 0);
            }
            gd5VarArr[z ? 1 : 0].c.setStrokeWidth(cn.O(2.0f));
            gd5VarArr[z ? 1 : 0].c.setStyle(Paint.Style.STROKE);
            gd5VarArr[z ? 1 : 0].c.setStrokeCap(Paint.Cap.ROUND);
        }
        gd5VarArr[z ? 1 : 0].b(imageReceiver.O0, imageReceiver.P0, imageReceiver.v(), imageReceiver.w());
        return gd5VarArr[z ? 1 : 0].c;
    }

    public static CharSequence u(TextView textView, boolean z) {
        String M0;
        if (z) {
            M0 = uo6.M0(2131744122, null);
        } else {
            M0 = uo6.M0(2131743249, null);
        }
        if (M0.indexOf("…") > 0) {
            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(M0);
            quc qucVar = new quc();
            valueOf.setSpan(qucVar, valueOf.length() - 1, valueOf.length(), 0);
            qucVar.a = textView;
            qucVar.n = false;
            return valueOf;
        }
        return M0;
    }

    public static boolean v(TL_stories.StoryItem storyItem) {
        if (storyItem == null || ConnectionsManager.getInstance(yuc.w0).getCurrentTime() <= storyItem.expire_date + 86400) {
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
                imageReceiver.Y(tz5.c(mk4.y(document.thumbs, Integer.MAX_VALUE, false, null, false), storyItem.media.document), "320_320", null, null, sz5.i(storyItem.media.document.thumbs), 0L, null, storyItem, 0);
                imageReceiver.a(new svb(storyItem));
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
            createBitmap.eraseColor(mr2.f(0.2f, -16777216, -1));
            imageReceiver.e0(createBitmap);
            imageReceiver.a(new svb(storyItem2));
        } else if (photo != null && (arrayList = photo.sizes) != null) {
            TL_stories.StoryItem storyItem3 = storyItem2;
            imageReceiver.X(null, null, tz5.i(mk4.y(arrayList, Integer.MAX_VALUE, false, null, false), photo), "320_320", null, null, sz5.i(photo.sizes), 0L, null, storyItem3, 0);
            imageReceiver.a(new svb(storyItem3));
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
            imageReceiver.Y(tz5.c(mk4.y(document.thumbs, 1000, false, null, false), storyItem.media.document), "100_100", null, null, sz5.i(storyItem.media.document.thumbs), 0L, null, storyItem, 0);
            return;
        }
        TLRPC.Photo photo = messageMedia.photo;
        if (photo != null && (arrayList = photo.sizes) != null) {
            imageReceiver.X(null, null, tz5.i(mk4.y(arrayList, 1000, false, null, false), photo), "100_100", null, null, sz5.i(photo.sizes), 0L, null, storyItem, 0);
        } else {
            imageReceiver.f();
        }
    }
}
