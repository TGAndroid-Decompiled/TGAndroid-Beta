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
public final class jic extends Drawable implements dm, ly, gr7 {
    public final d45 a;
    public final byte b;
    public float c;
    public final boolean d;
    public ImageReceiver e;
    public final HashSet f;
    public final vl h;
    public final iic n;
    public final ImageReceiver r;
    public final int s;
    public boolean w;
    public final TLRPC.TL_videoSizeStickerMarkup x;

    public jic(TLRPC.VideoSize videoSize, boolean z, int i) {
        int i2;
        int i3;
        int i4;
        d45 d45Var = new d45();
        this.a = d45Var;
        this.f = new HashSet();
        this.r = new ImageReceiver(null);
        this.s = yfc.t0;
        this.b = i;
        this.d = z;
        int o = yn2.o(videoSize.background_colors.get(0).intValue(), 255);
        if (videoSize.background_colors.size() > 1) {
            i2 = yn2.o(videoSize.background_colors.get(1).intValue(), 255);
        } else {
            i2 = 0;
        }
        if (videoSize.background_colors.size() > 2) {
            i3 = yn2.o(videoSize.background_colors.get(2).intValue(), 255);
        } else {
            i3 = 0;
        }
        d45Var.d(o, i2, i3, videoSize.background_colors.size() > 3 ? yn2.o(videoSize.background_colors.get(3).intValue(), 255) : 0);
        if (videoSize instanceof TLRPC.TL_videoSizeEmojiMarkup) {
            TLRPC.TL_videoSizeEmojiMarkup tL_videoSizeEmojiMarkup = (TLRPC.TL_videoSizeEmojiMarkup) videoSize;
            if (i == 1 && z) {
                i4 = 7;
            } else if (i == 2) {
                i4 = 15;
            } else {
                i4 = 8;
            }
            vl vlVar = new vl(i4, yfc.t0, tL_videoSizeEmojiMarkup.emoji_id);
            this.h = vlVar;
            vlVar.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        } else if (videoSize instanceof TLRPC.TL_videoSizeStickerMarkup) {
            this.x = (TLRPC.TL_videoSizeStickerMarkup) videoSize;
            iic iicVar = new iic(this);
            this.n = iicVar;
            iicVar.K0 = true;
            if (i == 1) {
                iicVar.N(2);
            }
            d();
        }
    }

    @Override
    public final void b(ImageReceiver imageReceiver) {
        HashSet hashSet = this.f;
        hashSet.remove(imageReceiver);
        if (hashSet.isEmpty()) {
            vl vlVar = this.h;
            if (vlVar != null) {
                vlVar.n(this);
            }
            iic iicVar = this.n;
            if (iicVar != null) {
                iicVar.K();
            }
            ImageReceiver imageReceiver2 = this.r;
            if (imageReceiver2 != null) {
                imageReceiver2.K();
            }
        }
        if (this.x != null) {
            kr7.f(this.s).n(this, kr7.B0);
        }
    }

    @Override
    public final void c(ImageReceiver imageReceiver) {
        if (imageReceiver != null) {
            this.c = imageReceiver.X0[0];
            HashSet hashSet = this.f;
            if (hashSet.isEmpty()) {
                vl vlVar = this.h;
                if (vlVar != null) {
                    vlVar.a(this);
                }
                iic iicVar = this.n;
                if (iicVar != null) {
                    iicVar.I();
                }
                ImageReceiver imageReceiver2 = this.r;
                if (imageReceiver2 != null) {
                    imageReceiver2.I();
                }
            }
            hashSet.add(imageReceiver);
            if (this.x != null) {
                kr7.f(this.s).b(this, kr7.B0);
            }
        }
    }

    public final void d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jic.d():void");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == kr7.B0 && !this.w) {
            d();
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        ImageReceiver imageReceiver;
        d45 d45Var = this.a;
        d45Var.b(getBounds().left, getBounds().top, getBounds().right, getBounds().bottom);
        Paint paint = d45Var.c;
        if (this.e != null) {
            this.c = imageReceiver.X0[0];
        }
        float f = this.c;
        if (f == 0.0f) {
            canvas.drawRect(getBounds(), paint);
        } else {
            canvas.drawRoundRect(d45Var.h, f, f, paint);
        }
        int centerX = getBounds().centerX();
        int centerY = getBounds().centerY();
        int width = ((int) (getBounds().width() * 0.7f)) >> 1;
        vl vlVar = this.h;
        if (vlVar != null) {
            ml mlVar = vlVar.k;
            if (mlVar != null) {
                mlVar.q0((int) ((width << 1) * 0.13f));
            }
            vlVar.setBounds(centerX - width, centerY - width, centerX + width, centerY + width);
            vlVar.draw(canvas);
        }
        iic iicVar = this.n;
        if (iicVar != null) {
            float f2 = width << 1;
            iicVar.q0((int) (0.13f * f2));
            iicVar.i0(centerX - width, centerY - width, f2, f2);
            iicVar.h(canvas, null);
        }
    }

    public final boolean equals(Object obj) {
        TLRPC.TL_videoSizeStickerMarkup tL_videoSizeStickerMarkup;
        if (this != obj) {
            if (obj != null && jic.class == obj.getClass()) {
                jic jicVar = (jic) obj;
                vl vlVar = jicVar.h;
                if (this.b == jicVar.b) {
                    d45 d45Var = this.a;
                    int i = d45Var.d;
                    d45 d45Var2 = jicVar.a;
                    if (i == d45Var2.d && d45Var.e == d45Var2.e && d45Var.f == d45Var2.f && d45Var.g == d45Var2.g) {
                        vl vlVar2 = this.h;
                        if (vlVar2 != null && vlVar != null) {
                            if (vlVar2.h() == vlVar.h()) {
                                return true;
                            }
                            return false;
                        }
                        TLRPC.TL_videoSizeStickerMarkup tL_videoSizeStickerMarkup2 = this.x;
                        if (tL_videoSizeStickerMarkup2 != null && (tL_videoSizeStickerMarkup = jicVar.x) != null && tL_videoSizeStickerMarkup2.stickerset.id == tL_videoSizeStickerMarkup.stickerset.id && tL_videoSizeStickerMarkup2.sticker_id == tL_videoSizeStickerMarkup.sticker_id) {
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
        vl vlVar = this.h;
        if (vlVar != null) {
            vlVar.setAlpha(i);
        }
    }

    @Override
    public final void a(r69 r69Var) {
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
