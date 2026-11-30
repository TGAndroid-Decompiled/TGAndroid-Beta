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
public final class hhc extends Drawable implements em, yx, hq7 {
    public final g35 a;
    public final byte b;
    public float c;
    public final boolean d;
    public ImageReceiver e;
    public final HashSet f;
    public final wl h;
    public final ghc n;
    public final ImageReceiver r;
    public final int s;
    public boolean w;
    public final TLRPC.TL_videoSizeStickerMarkup x;

    public hhc(TLRPC.VideoSize videoSize, boolean z, int i) {
        int i2;
        int i3;
        int i4;
        g35 g35Var = new g35();
        this.a = g35Var;
        this.f = new HashSet();
        this.r = new ImageReceiver(null);
        this.s = wec.t0;
        this.b = i;
        this.d = z;
        int o = fn2.o(videoSize.background_colors.get(0).intValue(), 255);
        if (videoSize.background_colors.size() > 1) {
            i2 = fn2.o(videoSize.background_colors.get(1).intValue(), 255);
        } else {
            i2 = 0;
        }
        if (videoSize.background_colors.size() > 2) {
            i3 = fn2.o(videoSize.background_colors.get(2).intValue(), 255);
        } else {
            i3 = 0;
        }
        g35Var.d(o, i2, i3, videoSize.background_colors.size() > 3 ? fn2.o(videoSize.background_colors.get(3).intValue(), 255) : 0);
        if (videoSize instanceof TLRPC.TL_videoSizeEmojiMarkup) {
            TLRPC.TL_videoSizeEmojiMarkup tL_videoSizeEmojiMarkup = (TLRPC.TL_videoSizeEmojiMarkup) videoSize;
            if (i == 1 && z) {
                i4 = 7;
            } else if (i == 2) {
                i4 = 15;
            } else {
                i4 = 8;
            }
            wl wlVar = new wl(i4, wec.t0, tL_videoSizeEmojiMarkup.emoji_id);
            this.h = wlVar;
            wlVar.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        } else if (videoSize instanceof TLRPC.TL_videoSizeStickerMarkup) {
            this.x = (TLRPC.TL_videoSizeStickerMarkup) videoSize;
            ghc ghcVar = new ghc(this);
            this.n = ghcVar;
            ghcVar.K0 = true;
            if (i == 1) {
                ghcVar.N(2);
            }
            d();
        }
    }

    @Override
    public final void b(ImageReceiver imageReceiver) {
        HashSet hashSet = this.f;
        hashSet.remove(imageReceiver);
        if (hashSet.isEmpty()) {
            wl wlVar = this.h;
            if (wlVar != null) {
                wlVar.n(this);
            }
            ghc ghcVar = this.n;
            if (ghcVar != null) {
                ghcVar.K();
            }
            ImageReceiver imageReceiver2 = this.r;
            if (imageReceiver2 != null) {
                imageReceiver2.K();
            }
        }
        if (this.x != null) {
            lq7.f(this.s).n(this, lq7.B0);
        }
    }

    @Override
    public final void c(ImageReceiver imageReceiver) {
        if (imageReceiver != null) {
            this.c = imageReceiver.X0[0];
            HashSet hashSet = this.f;
            if (hashSet.isEmpty()) {
                wl wlVar = this.h;
                if (wlVar != null) {
                    wlVar.a(this);
                }
                ghc ghcVar = this.n;
                if (ghcVar != null) {
                    ghcVar.I();
                }
                ImageReceiver imageReceiver2 = this.r;
                if (imageReceiver2 != null) {
                    imageReceiver2.I();
                }
            }
            hashSet.add(imageReceiver);
            if (this.x != null) {
                lq7.f(this.s).b(this, lq7.B0);
            }
        }
    }

    public final void d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hhc.d():void");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.B0 && !this.w) {
            d();
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        ImageReceiver imageReceiver;
        g35 g35Var = this.a;
        g35Var.b(getBounds().left, getBounds().top, getBounds().right, getBounds().bottom);
        Paint paint = g35Var.c;
        if (this.e != null) {
            this.c = imageReceiver.X0[0];
        }
        float f = this.c;
        if (f == 0.0f) {
            canvas.drawRect(getBounds(), paint);
        } else {
            canvas.drawRoundRect(g35Var.h, f, f, paint);
        }
        int centerX = getBounds().centerX();
        int centerY = getBounds().centerY();
        int width = ((int) (getBounds().width() * 0.7f)) >> 1;
        wl wlVar = this.h;
        if (wlVar != null) {
            nl nlVar = wlVar.k;
            if (nlVar != null) {
                nlVar.q0((int) ((width << 1) * 0.13f));
            }
            wlVar.setBounds(centerX - width, centerY - width, centerX + width, centerY + width);
            wlVar.draw(canvas);
        }
        ghc ghcVar = this.n;
        if (ghcVar != null) {
            float f2 = width << 1;
            ghcVar.q0((int) (0.13f * f2));
            ghcVar.i0(centerX - width, centerY - width, f2, f2);
            ghcVar.h(canvas, null);
        }
    }

    public final boolean equals(Object obj) {
        TLRPC.TL_videoSizeStickerMarkup tL_videoSizeStickerMarkup;
        if (this != obj) {
            if (obj != null && hhc.class == obj.getClass()) {
                hhc hhcVar = (hhc) obj;
                wl wlVar = hhcVar.h;
                if (this.b == hhcVar.b) {
                    g35 g35Var = this.a;
                    int i = g35Var.d;
                    g35 g35Var2 = hhcVar.a;
                    if (i == g35Var2.d && g35Var.e == g35Var2.e && g35Var.f == g35Var2.f && g35Var.g == g35Var2.g) {
                        wl wlVar2 = this.h;
                        if (wlVar2 != null && wlVar != null) {
                            if (wlVar2.h() == wlVar.h()) {
                                return true;
                            }
                            return false;
                        }
                        TLRPC.TL_videoSizeStickerMarkup tL_videoSizeStickerMarkup2 = this.x;
                        if (tL_videoSizeStickerMarkup2 != null && (tL_videoSizeStickerMarkup = hhcVar.x) != null && tL_videoSizeStickerMarkup2.stickerset.id == tL_videoSizeStickerMarkup.stickerset.id && tL_videoSizeStickerMarkup2.sticker_id == tL_videoSizeStickerMarkup.sticker_id) {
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
        wl wlVar = this.h;
        if (wlVar != null) {
            wlVar.setAlpha(i);
        }
    }

    @Override
    public final void a(s59 s59Var) {
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
