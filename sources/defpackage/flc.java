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
public final class flc extends Drawable implements rm, ez, ut7 {
    public final n55 a;
    public final byte b;
    public float c;
    public final boolean d;
    public ImageReceiver e;
    public final HashSet f;
    public final jm h;
    public final elc n;
    public final ImageReceiver r;
    public final int s;
    public boolean w;
    public final TLRPC.TL_videoSizeStickerMarkup x;

    public flc(TLRPC.VideoSize videoSize, boolean z, int i) {
        int i2;
        int i3;
        int i4;
        n55 n55Var = new n55();
        this.a = n55Var;
        this.f = new HashSet();
        this.r = new ImageReceiver(null);
        this.s = uic.t0;
        this.b = i;
        this.d = z;
        int o = qo2.o(videoSize.background_colors.get(0).intValue(), 255);
        if (videoSize.background_colors.size() > 1) {
            i2 = qo2.o(videoSize.background_colors.get(1).intValue(), 255);
        } else {
            i2 = 0;
        }
        if (videoSize.background_colors.size() > 2) {
            i3 = qo2.o(videoSize.background_colors.get(2).intValue(), 255);
        } else {
            i3 = 0;
        }
        n55Var.d(o, i2, i3, videoSize.background_colors.size() > 3 ? qo2.o(videoSize.background_colors.get(3).intValue(), 255) : 0);
        if (videoSize instanceof TLRPC.TL_videoSizeEmojiMarkup) {
            TLRPC.TL_videoSizeEmojiMarkup tL_videoSizeEmojiMarkup = (TLRPC.TL_videoSizeEmojiMarkup) videoSize;
            if (i == 1 && z) {
                i4 = 7;
            } else if (i == 2) {
                i4 = 15;
            } else {
                i4 = 8;
            }
            jm jmVar = new jm(i4, uic.t0, tL_videoSizeEmojiMarkup.emoji_id);
            this.h = jmVar;
            jmVar.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        } else if (videoSize instanceof TLRPC.TL_videoSizeStickerMarkup) {
            this.x = (TLRPC.TL_videoSizeStickerMarkup) videoSize;
            elc elcVar = new elc(this);
            this.n = elcVar;
            elcVar.K0 = true;
            if (i == 1) {
                elcVar.N(2);
            }
            d();
        }
    }

    @Override
    public final void b(ImageReceiver imageReceiver) {
        HashSet hashSet = this.f;
        hashSet.remove(imageReceiver);
        if (hashSet.isEmpty()) {
            jm jmVar = this.h;
            if (jmVar != null) {
                jmVar.n(this);
            }
            elc elcVar = this.n;
            if (elcVar != null) {
                elcVar.K();
            }
            ImageReceiver imageReceiver2 = this.r;
            if (imageReceiver2 != null) {
                imageReceiver2.K();
            }
        }
        if (this.x != null) {
            yt7.f(this.s).n(this, yt7.D0);
        }
    }

    @Override
    public final void c(ImageReceiver imageReceiver) {
        if (imageReceiver != null) {
            this.c = imageReceiver.X0[0];
            HashSet hashSet = this.f;
            if (hashSet.isEmpty()) {
                jm jmVar = this.h;
                if (jmVar != null) {
                    jmVar.a(this);
                }
                elc elcVar = this.n;
                if (elcVar != null) {
                    elcVar.I();
                }
                ImageReceiver imageReceiver2 = this.r;
                if (imageReceiver2 != null) {
                    imageReceiver2.I();
                }
            }
            hashSet.add(imageReceiver);
            if (this.x != null) {
                yt7.f(this.s).b(this, yt7.D0);
            }
        }
    }

    public final void d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.flc.d():void");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.D0 && !this.w) {
            d();
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        ImageReceiver imageReceiver;
        n55 n55Var = this.a;
        n55Var.b(getBounds().left, getBounds().top, getBounds().right, getBounds().bottom);
        Paint paint = n55Var.c;
        if (this.e != null) {
            this.c = imageReceiver.X0[0];
        }
        float f = this.c;
        if (f == 0.0f) {
            canvas.drawRect(getBounds(), paint);
        } else {
            canvas.drawRoundRect(n55Var.h, f, f, paint);
        }
        int centerX = getBounds().centerX();
        int centerY = getBounds().centerY();
        int width = ((int) (getBounds().width() * 0.7f)) >> 1;
        jm jmVar = this.h;
        if (jmVar != null) {
            am amVar = jmVar.k;
            if (amVar != null) {
                amVar.q0((int) ((width << 1) * 0.13f));
            }
            jmVar.setBounds(centerX - width, centerY - width, centerX + width, centerY + width);
            jmVar.draw(canvas);
        }
        elc elcVar = this.n;
        if (elcVar != null) {
            float f2 = width << 1;
            elcVar.q0((int) (0.13f * f2));
            elcVar.i0(centerX - width, centerY - width, f2, f2);
            elcVar.h(canvas, null);
        }
    }

    public final boolean equals(Object obj) {
        TLRPC.TL_videoSizeStickerMarkup tL_videoSizeStickerMarkup;
        if (this != obj) {
            if (obj != null && flc.class == obj.getClass()) {
                flc flcVar = (flc) obj;
                jm jmVar = flcVar.h;
                if (this.b == flcVar.b) {
                    n55 n55Var = this.a;
                    int i = n55Var.d;
                    n55 n55Var2 = flcVar.a;
                    if (i == n55Var2.d && n55Var.e == n55Var2.e && n55Var.f == n55Var2.f && n55Var.g == n55Var2.g) {
                        jm jmVar2 = this.h;
                        if (jmVar2 != null && jmVar != null) {
                            if (jmVar2.h() == jmVar.h()) {
                                return true;
                            }
                            return false;
                        }
                        TLRPC.TL_videoSizeStickerMarkup tL_videoSizeStickerMarkup2 = this.x;
                        if (tL_videoSizeStickerMarkup2 != null && (tL_videoSizeStickerMarkup = flcVar.x) != null && tL_videoSizeStickerMarkup2.stickerset.id == tL_videoSizeStickerMarkup.stickerset.id && tL_videoSizeStickerMarkup2.sticker_id == tL_videoSizeStickerMarkup.sticker_id) {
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
        jm jmVar = this.h;
        if (jmVar != null) {
            jmVar.setAlpha(i);
        }
    }

    @Override
    public final void a(g99 g99Var) {
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
