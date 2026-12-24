package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class dzc extends Drawable implements zn, q00, f38 {
    public final jd5 a;
    public final byte b;
    public float c;
    public final boolean d;
    public ImageReceiver e;
    public final HashSet f;
    public final rn h;
    public final czc n;
    public final ImageReceiver r;
    public final int s;
    public boolean w;
    public final TLRPC.TL_videoSizeStickerMarkup x;

    public dzc(TLRPC.VideoSize videoSize, boolean z, int i) {
        int i2;
        int i3;
        int i4;
        jd5 jd5Var = new jd5();
        this.a = jd5Var;
        this.f = new HashSet();
        this.r = new ImageReceiver(null);
        this.s = hwc.w0;
        this.b = i;
        this.d = z;
        int p = or2.p(videoSize.background_colors.get(0).intValue(), 255);
        if (videoSize.background_colors.size() > 1) {
            i2 = or2.p(videoSize.background_colors.get(1).intValue(), 255);
        } else {
            i2 = 0;
        }
        if (videoSize.background_colors.size() > 2) {
            i3 = or2.p(videoSize.background_colors.get(2).intValue(), 255);
        } else {
            i3 = 0;
        }
        jd5Var.d(p, i2, i3, videoSize.background_colors.size() > 3 ? or2.p(videoSize.background_colors.get(3).intValue(), 255) : 0);
        if (videoSize instanceof TLRPC.TL_videoSizeEmojiMarkup) {
            TLRPC.TL_videoSizeEmojiMarkup tL_videoSizeEmojiMarkup = (TLRPC.TL_videoSizeEmojiMarkup) videoSize;
            if (i == 1 && z) {
                i4 = 7;
            } else if (i == 2) {
                i4 = 15;
            } else {
                i4 = 8;
            }
            rn rnVar = new rn(i4, hwc.w0, tL_videoSizeEmojiMarkup.emoji_id);
            this.h = rnVar;
            rnVar.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        } else if (videoSize instanceof TLRPC.TL_videoSizeStickerMarkup) {
            this.x = (TLRPC.TL_videoSizeStickerMarkup) videoSize;
            czc czcVar = new czc(this);
            this.n = czcVar;
            czcVar.N0 = true;
            if (i == 1) {
                czcVar.M(2);
            }
            d();
        }
    }

    @Override
    public final void b(ImageReceiver imageReceiver) {
        HashSet hashSet = this.f;
        hashSet.remove(imageReceiver);
        if (hashSet.isEmpty()) {
            rn rnVar = this.h;
            if (rnVar != null) {
                rnVar.n(this);
            }
            czc czcVar = this.n;
            if (czcVar != null) {
                czcVar.J();
            }
            ImageReceiver imageReceiver2 = this.r;
            if (imageReceiver2 != null) {
                imageReceiver2.J();
            }
        }
        if (this.x != null) {
            j38.f(this.s).n(this, j38.D0);
        }
    }

    @Override
    public final void c(ImageReceiver imageReceiver) {
        if (imageReceiver != null) {
            this.c = imageReceiver.a1[0];
            HashSet hashSet = this.f;
            if (hashSet.isEmpty()) {
                rn rnVar = this.h;
                if (rnVar != null) {
                    rnVar.a(this);
                }
                czc czcVar = this.n;
                if (czcVar != null) {
                    czcVar.H();
                }
                ImageReceiver imageReceiver2 = this.r;
                if (imageReceiver2 != null) {
                    imageReceiver2.H();
                }
            }
            hashSet.add(imageReceiver);
            if (this.x != null) {
                j38.f(this.s).b(this, j38.D0);
            }
        }
    }

    public final void d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dzc.d():void");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.D0 && !this.w) {
            d();
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        ImageReceiver imageReceiver;
        jd5 jd5Var = this.a;
        jd5Var.b(getBounds().left, getBounds().top, getBounds().right, getBounds().bottom);
        Paint paint = jd5Var.c;
        if (this.e != null) {
            this.c = imageReceiver.a1[0];
        }
        float f = this.c;
        if (f == 0.0f) {
            canvas.drawRect(getBounds(), paint);
        } else {
            canvas.drawRoundRect(jd5Var.h, f, f, paint);
        }
        int centerX = getBounds().centerX();
        int centerY = getBounds().centerY();
        int width = ((int) (getBounds().width() * 0.7f)) >> 1;
        rn rnVar = this.h;
        if (rnVar != null) {
            in inVar = rnVar.k;
            if (inVar != null) {
                inVar.p0((int) ((width << 1) * 0.13f));
            }
            rnVar.setBounds(centerX - width, centerY - width, centerX + width, centerY + width);
            rnVar.draw(canvas);
        }
        czc czcVar = this.n;
        if (czcVar != null) {
            float f2 = width << 1;
            czcVar.p0((int) (0.13f * f2));
            czcVar.h0(centerX - width, centerY - width, f2, f2);
            czcVar.g(canvas);
        }
    }

    public final boolean equals(Object obj) {
        TLRPC.TL_videoSizeStickerMarkup tL_videoSizeStickerMarkup;
        if (this != obj) {
            if (obj != null && dzc.class == obj.getClass()) {
                dzc dzcVar = (dzc) obj;
                rn rnVar = dzcVar.h;
                if (this.b == dzcVar.b) {
                    jd5 jd5Var = this.a;
                    int i = jd5Var.d;
                    jd5 jd5Var2 = dzcVar.a;
                    if (i == jd5Var2.d && jd5Var.e == jd5Var2.e && jd5Var.f == jd5Var2.f && jd5Var.g == jd5Var2.g) {
                        rn rnVar2 = this.h;
                        if (rnVar2 != null && rnVar != null) {
                            if (rnVar2.h() == rnVar.h()) {
                                return true;
                            }
                            return false;
                        }
                        TLRPC.TL_videoSizeStickerMarkup tL_videoSizeStickerMarkup2 = this.x;
                        if (tL_videoSizeStickerMarkup2 != null && (tL_videoSizeStickerMarkup = dzcVar.x) != null && tL_videoSizeStickerMarkup2.stickerset.id == tL_videoSizeStickerMarkup.stickerset.id && tL_videoSizeStickerMarkup2.sticker_id == tL_videoSizeStickerMarkup.sticker_id) {
                            return true;
                        }
                        return false;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    @Override
    public final int getOpacity() {
        return 0;
    }

    @Override
    public final void invalidate() {
        Iterator it = this.f.iterator();
        while (it.hasNext()) {
            ((ImageReceiver) it.next()).invalidate();
        }
    }

    @Override
    public final void setAlpha(int i) {
        this.a.c.setAlpha(i);
        rn rnVar = this.h;
        if (rnVar != null) {
            rnVar.setAlpha(i);
        }
    }

    @Override
    public final void a(yj9 yj9Var) {
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
