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
public final class rwc extends Drawable implements zm, oz, r18 {
    public final ac5 a;
    public final byte b;
    public float c;
    public final boolean d;
    public ImageReceiver e;
    public final HashSet f;
    public final rm h;
    public final qwc n;
    public final ImageReceiver r;
    public final int s;
    public boolean w;
    public final TLRPC.TL_videoSizeStickerMarkup x;

    public rwc(TLRPC.VideoSize videoSize, boolean z, int i) {
        int i2;
        int i3;
        int i4;
        ac5 ac5Var = new ac5();
        this.a = ac5Var;
        this.f = new HashSet();
        this.r = new ImageReceiver(null);
        this.s = ztc.w0;
        this.b = i;
        this.d = z;
        int o = lq2.o(videoSize.background_colors.get(0).intValue(), 255);
        if (videoSize.background_colors.size() > 1) {
            i2 = lq2.o(videoSize.background_colors.get(1).intValue(), 255);
        } else {
            i2 = 0;
        }
        if (videoSize.background_colors.size() > 2) {
            i3 = lq2.o(videoSize.background_colors.get(2).intValue(), 255);
        } else {
            i3 = 0;
        }
        ac5Var.d(o, i2, i3, videoSize.background_colors.size() > 3 ? lq2.o(videoSize.background_colors.get(3).intValue(), 255) : 0);
        if (videoSize instanceof TLRPC.TL_videoSizeEmojiMarkup) {
            TLRPC.TL_videoSizeEmojiMarkup tL_videoSizeEmojiMarkup = (TLRPC.TL_videoSizeEmojiMarkup) videoSize;
            if (i == 1 && z) {
                i4 = 7;
            } else if (i == 2) {
                i4 = 15;
            } else {
                i4 = 8;
            }
            rm rmVar = new rm(i4, ztc.w0, tL_videoSizeEmojiMarkup.emoji_id);
            this.h = rmVar;
            rmVar.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        } else if (videoSize instanceof TLRPC.TL_videoSizeStickerMarkup) {
            this.x = (TLRPC.TL_videoSizeStickerMarkup) videoSize;
            qwc qwcVar = new qwc(this);
            this.n = qwcVar;
            qwcVar.N0 = true;
            if (i == 1) {
                qwcVar.M(2);
            }
            d();
        }
    }

    @Override
    public final void b(ImageReceiver imageReceiver) {
        HashSet hashSet = this.f;
        hashSet.remove(imageReceiver);
        if (hashSet.isEmpty()) {
            rm rmVar = this.h;
            if (rmVar != null) {
                rmVar.n(this);
            }
            qwc qwcVar = this.n;
            if (qwcVar != null) {
                qwcVar.J();
            }
            ImageReceiver imageReceiver2 = this.r;
            if (imageReceiver2 != null) {
                imageReceiver2.J();
            }
        }
        if (this.x != null) {
            v18.f(this.s).n(this, v18.D0);
        }
    }

    @Override
    public final void c(ImageReceiver imageReceiver) {
        if (imageReceiver != null) {
            this.c = imageReceiver.a1[0];
            HashSet hashSet = this.f;
            if (hashSet.isEmpty()) {
                rm rmVar = this.h;
                if (rmVar != null) {
                    rmVar.a(this);
                }
                qwc qwcVar = this.n;
                if (qwcVar != null) {
                    qwcVar.H();
                }
                ImageReceiver imageReceiver2 = this.r;
                if (imageReceiver2 != null) {
                    imageReceiver2.H();
                }
            }
            hashSet.add(imageReceiver);
            if (this.x != null) {
                v18.f(this.s).b(this, v18.D0);
            }
        }
    }

    public final void d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rwc.d():void");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.D0 && !this.w) {
            d();
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        ImageReceiver imageReceiver;
        ac5 ac5Var = this.a;
        ac5Var.b(getBounds().left, getBounds().top, getBounds().right, getBounds().bottom);
        Paint paint = ac5Var.c;
        if (this.e != null) {
            this.c = imageReceiver.a1[0];
        }
        float f = this.c;
        if (f == 0.0f) {
            canvas.drawRect(getBounds(), paint);
        } else {
            canvas.drawRoundRect(ac5Var.h, f, f, paint);
        }
        int centerX = getBounds().centerX();
        int centerY = getBounds().centerY();
        int width = ((int) (getBounds().width() * 0.7f)) >> 1;
        rm rmVar = this.h;
        if (rmVar != null) {
            im imVar = rmVar.k;
            if (imVar != null) {
                imVar.p0((int) ((width << 1) * 0.13f));
            }
            rmVar.setBounds(centerX - width, centerY - width, centerX + width, centerY + width);
            rmVar.draw(canvas);
        }
        qwc qwcVar = this.n;
        if (qwcVar != null) {
            float f2 = width << 1;
            qwcVar.p0((int) (0.13f * f2));
            qwcVar.h0(centerX - width, centerY - width, f2, f2);
            qwcVar.g(canvas);
        }
    }

    public final boolean equals(Object obj) {
        TLRPC.TL_videoSizeStickerMarkup tL_videoSizeStickerMarkup;
        if (this != obj) {
            if (obj != null && rwc.class == obj.getClass()) {
                rwc rwcVar = (rwc) obj;
                rm rmVar = rwcVar.h;
                if (this.b == rwcVar.b) {
                    ac5 ac5Var = this.a;
                    int i = ac5Var.d;
                    ac5 ac5Var2 = rwcVar.a;
                    if (i == ac5Var2.d && ac5Var.e == ac5Var2.e && ac5Var.f == ac5Var2.f && ac5Var.g == ac5Var2.g) {
                        rm rmVar2 = this.h;
                        if (rmVar2 != null && rmVar != null) {
                            if (rmVar2.h() == rmVar.h()) {
                                return true;
                            }
                            return false;
                        }
                        TLRPC.TL_videoSizeStickerMarkup tL_videoSizeStickerMarkup2 = this.x;
                        if (tL_videoSizeStickerMarkup2 != null && (tL_videoSizeStickerMarkup = rwcVar.x) != null && tL_videoSizeStickerMarkup2.stickerset.id == tL_videoSizeStickerMarkup.stickerset.id && tL_videoSizeStickerMarkup2.sticker_id == tL_videoSizeStickerMarkup.sticker_id) {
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
        rm rmVar = this.h;
        if (rmVar != null) {
            rmVar.setAlpha(i);
        }
    }

    @Override
    public final void a(ei9 ei9Var) {
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
