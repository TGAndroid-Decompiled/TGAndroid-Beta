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
public final class jie extends Drawable implements xn, o00, a38 {
    public final dd5 a;
    public final byte b;
    public float c;
    public final boolean d;
    public ImageReceiver e;
    public final HashSet f;
    public final pn h;
    public final iie n;
    public final ImageReceiver r;
    public final int s;
    public boolean w;
    public final TLRPC.TL_videoSizeStickerMarkup x;

    public jie(TLRPC.VideoSize videoSize, boolean z, int i) {
        int i2;
        int i3;
        int i4;
        dd5 dd5Var = new dd5();
        this.a = dd5Var;
        this.f = new HashSet();
        this.r = new ImageReceiver(null);
        this.s = mfe.w0;
        this.b = i;
        this.d = z;
        int p = gr2.p(videoSize.background_colors.get(0).intValue(), 255);
        if (videoSize.background_colors.size() > 1) {
            i2 = gr2.p(videoSize.background_colors.get(1).intValue(), 255);
        } else {
            i2 = 0;
        }
        if (videoSize.background_colors.size() > 2) {
            i3 = gr2.p(videoSize.background_colors.get(2).intValue(), 255);
        } else {
            i3 = 0;
        }
        dd5Var.d(p, i2, i3, videoSize.background_colors.size() > 3 ? gr2.p(videoSize.background_colors.get(3).intValue(), 255) : 0);
        if (videoSize instanceof TLRPC.TL_videoSizeEmojiMarkup) {
            TLRPC.TL_videoSizeEmojiMarkup tL_videoSizeEmojiMarkup = (TLRPC.TL_videoSizeEmojiMarkup) videoSize;
            if (i == 1 && z) {
                i4 = 7;
            } else if (i == 2) {
                i4 = 15;
            } else {
                i4 = 8;
            }
            pn pnVar = new pn(i4, mfe.w0, tL_videoSizeEmojiMarkup.emoji_id);
            this.h = pnVar;
            pnVar.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        } else if (videoSize instanceof TLRPC.TL_videoSizeStickerMarkup) {
            this.x = (TLRPC.TL_videoSizeStickerMarkup) videoSize;
            iie iieVar = new iie(this);
            this.n = iieVar;
            iieVar.N0 = true;
            if (i == 1) {
                iieVar.M(2);
            }
            d();
        }
    }

    @Override
    public final void b(ImageReceiver imageReceiver) {
        HashSet hashSet = this.f;
        hashSet.remove(imageReceiver);
        if (hashSet.isEmpty()) {
            pn pnVar = this.h;
            if (pnVar != null) {
                pnVar.n(this);
            }
            iie iieVar = this.n;
            if (iieVar != null) {
                iieVar.J();
            }
            ImageReceiver imageReceiver2 = this.r;
            if (imageReceiver2 != null) {
                imageReceiver2.J();
            }
        }
        if (this.x != null) {
            e38.f(this.s).n(this, e38.D0);
        }
    }

    @Override
    public final void c(ImageReceiver imageReceiver) {
        if (imageReceiver != null) {
            this.c = imageReceiver.a1[0];
            HashSet hashSet = this.f;
            if (hashSet.isEmpty()) {
                pn pnVar = this.h;
                if (pnVar != null) {
                    pnVar.a(this);
                }
                iie iieVar = this.n;
                if (iieVar != null) {
                    iieVar.H();
                }
                ImageReceiver imageReceiver2 = this.r;
                if (imageReceiver2 != null) {
                    imageReceiver2.H();
                }
            }
            hashSet.add(imageReceiver);
            if (this.x != null) {
                e38.f(this.s).b(this, e38.D0);
            }
        }
    }

    public final void d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jie.d():void");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.D0 && !this.w) {
            d();
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        ImageReceiver imageReceiver;
        dd5 dd5Var = this.a;
        dd5Var.b(getBounds().left, getBounds().top, getBounds().right, getBounds().bottom);
        Paint paint = dd5Var.c;
        if (this.e != null) {
            this.c = imageReceiver.a1[0];
        }
        float f = this.c;
        if (f == 0.0f) {
            canvas.drawRect(getBounds(), paint);
        } else {
            canvas.drawRoundRect(dd5Var.h, f, f, paint);
        }
        int centerX = getBounds().centerX();
        int centerY = getBounds().centerY();
        int width = ((int) (getBounds().width() * 0.7f)) >> 1;
        pn pnVar = this.h;
        if (pnVar != null) {
            gn gnVar = pnVar.k;
            if (gnVar != null) {
                gnVar.p0((int) ((width << 1) * 0.13f));
            }
            pnVar.setBounds(centerX - width, centerY - width, centerX + width, centerY + width);
            pnVar.draw(canvas);
        }
        iie iieVar = this.n;
        if (iieVar != null) {
            float f2 = width << 1;
            iieVar.p0((int) (0.13f * f2));
            iieVar.h0(centerX - width, centerY - width, f2, f2);
            iieVar.g(canvas);
        }
    }

    public final boolean equals(Object obj) {
        TLRPC.TL_videoSizeStickerMarkup tL_videoSizeStickerMarkup;
        if (this != obj) {
            if (obj != null && jie.class == obj.getClass()) {
                jie jieVar = (jie) obj;
                pn pnVar = jieVar.h;
                if (this.b == jieVar.b) {
                    dd5 dd5Var = this.a;
                    int i = dd5Var.d;
                    dd5 dd5Var2 = jieVar.a;
                    if (i == dd5Var2.d && dd5Var.e == dd5Var2.e && dd5Var.f == dd5Var2.f && dd5Var.g == dd5Var2.g) {
                        pn pnVar2 = this.h;
                        if (pnVar2 != null && pnVar != null) {
                            if (pnVar2.h() == pnVar.h()) {
                                return true;
                            }
                            return false;
                        }
                        TLRPC.TL_videoSizeStickerMarkup tL_videoSizeStickerMarkup2 = this.x;
                        if (tL_videoSizeStickerMarkup2 != null && (tL_videoSizeStickerMarkup = jieVar.x) != null && tL_videoSizeStickerMarkup2.stickerset.id == tL_videoSizeStickerMarkup.stickerset.id && tL_videoSizeStickerMarkup2.sticker_id == tL_videoSizeStickerMarkup.sticker_id) {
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
        pn pnVar = this.h;
        if (pnVar != null) {
            pnVar.setAlpha(i);
        }
    }

    @Override
    public final void a(tj9 tj9Var) {
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
