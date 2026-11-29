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
public final class kgc extends Drawable implements en, zy, kp7 {
    public final g35 a;
    public final byte b;
    public float c;
    public final boolean d;
    public ImageReceiver e;
    public final HashSet f;
    public final wm h;
    public final jgc n;
    public final ImageReceiver r;
    public final int s;
    public boolean w;
    public final TLRPC.TL_videoSizeStickerMarkup x;

    public kgc(TLRPC.VideoSize videoSize, boolean z, int i) {
        int i2;
        int i3;
        int i4;
        g35 g35Var = new g35();
        this.a = g35Var;
        this.f = new HashSet();
        this.r = new ImageReceiver(null);
        this.s = aec.t0;
        this.b = i;
        this.d = z;
        int p = co2.p(videoSize.background_colors.get(0).intValue(), 255);
        if (videoSize.background_colors.size() > 1) {
            i2 = co2.p(videoSize.background_colors.get(1).intValue(), 255);
        } else {
            i2 = 0;
        }
        if (videoSize.background_colors.size() > 2) {
            i3 = co2.p(videoSize.background_colors.get(2).intValue(), 255);
        } else {
            i3 = 0;
        }
        g35Var.d(p, i2, i3, videoSize.background_colors.size() > 3 ? co2.p(videoSize.background_colors.get(3).intValue(), 255) : 0);
        if (videoSize instanceof TLRPC.TL_videoSizeEmojiMarkup) {
            TLRPC.TL_videoSizeEmojiMarkup tL_videoSizeEmojiMarkup = (TLRPC.TL_videoSizeEmojiMarkup) videoSize;
            if (i == 1 && z) {
                i4 = 7;
            } else if (i == 2) {
                i4 = 15;
            } else {
                i4 = 8;
            }
            wm wmVar = new wm(i4, aec.t0, tL_videoSizeEmojiMarkup.emoji_id);
            this.h = wmVar;
            wmVar.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        } else if (videoSize instanceof TLRPC.TL_videoSizeStickerMarkup) {
            this.x = (TLRPC.TL_videoSizeStickerMarkup) videoSize;
            jgc jgcVar = new jgc(this);
            this.n = jgcVar;
            jgcVar.K0 = true;
            if (i == 1) {
                jgcVar.N(2);
            }
            d();
        }
    }

    @Override
    public final void b(ImageReceiver imageReceiver) {
        HashSet hashSet = this.f;
        hashSet.remove(imageReceiver);
        if (hashSet.isEmpty()) {
            wm wmVar = this.h;
            if (wmVar != null) {
                wmVar.n(this);
            }
            jgc jgcVar = this.n;
            if (jgcVar != null) {
                jgcVar.K();
            }
            ImageReceiver imageReceiver2 = this.r;
            if (imageReceiver2 != null) {
                imageReceiver2.K();
            }
        }
        if (this.x != null) {
            op7.f(this.s).n(this, op7.B0);
        }
    }

    @Override
    public final void c(ImageReceiver imageReceiver) {
        if (imageReceiver != null) {
            this.c = imageReceiver.X0[0];
            HashSet hashSet = this.f;
            if (hashSet.isEmpty()) {
                wm wmVar = this.h;
                if (wmVar != null) {
                    wmVar.a(this);
                }
                jgc jgcVar = this.n;
                if (jgcVar != null) {
                    jgcVar.I();
                }
                ImageReceiver imageReceiver2 = this.r;
                if (imageReceiver2 != null) {
                    imageReceiver2.I();
                }
            }
            hashSet.add(imageReceiver);
            if (this.x != null) {
                op7.f(this.s).b(this, op7.B0);
            }
        }
    }

    public final void d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kgc.d():void");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.B0 && !this.w) {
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
        wm wmVar = this.h;
        if (wmVar != null) {
            nm nmVar = wmVar.k;
            if (nmVar != null) {
                nmVar.q0((int) ((width << 1) * 0.13f));
            }
            wmVar.setBounds(centerX - width, centerY - width, centerX + width, centerY + width);
            wmVar.draw(canvas);
        }
        jgc jgcVar = this.n;
        if (jgcVar != null) {
            float f2 = width << 1;
            jgcVar.q0((int) (0.13f * f2));
            jgcVar.i0(centerX - width, centerY - width, f2, f2);
            jgcVar.h(canvas, null);
        }
    }

    public final boolean equals(Object obj) {
        TLRPC.TL_videoSizeStickerMarkup tL_videoSizeStickerMarkup;
        if (this != obj) {
            if (obj != null && kgc.class == obj.getClass()) {
                kgc kgcVar = (kgc) obj;
                wm wmVar = kgcVar.h;
                if (this.b == kgcVar.b) {
                    g35 g35Var = this.a;
                    int i = g35Var.d;
                    g35 g35Var2 = kgcVar.a;
                    if (i == g35Var2.d && g35Var.e == g35Var2.e && g35Var.f == g35Var2.f && g35Var.g == g35Var2.g) {
                        wm wmVar2 = this.h;
                        if (wmVar2 != null && wmVar != null) {
                            if (wmVar2.h() == wmVar.h()) {
                                return true;
                            }
                            return false;
                        }
                        TLRPC.TL_videoSizeStickerMarkup tL_videoSizeStickerMarkup2 = this.x;
                        if (tL_videoSizeStickerMarkup2 != null && (tL_videoSizeStickerMarkup = kgcVar.x) != null && tL_videoSizeStickerMarkup2.stickerset.id == tL_videoSizeStickerMarkup.stickerset.id && tL_videoSizeStickerMarkup2.sticker_id == tL_videoSizeStickerMarkup.sticker_id) {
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
        wm wmVar = this.h;
        if (wmVar != null) {
            wmVar.setAlpha(i);
        }
    }

    @Override
    public final void a(t49 t49Var) {
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
