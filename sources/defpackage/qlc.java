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
public final class qlc extends Drawable implements xm, iz, nu7 {
    public final r65 a;
    public final byte b;
    public float c;
    public final boolean d;
    public ImageReceiver e;
    public final HashSet f;
    public final pm h;
    public final plc n;
    public final ImageReceiver r;
    public final int s;
    public boolean w;
    public final TLRPC.TL_videoSizeStickerMarkup x;

    public qlc(TLRPC.VideoSize videoSize, boolean z, int i) {
        int i2;
        int i3;
        int i4;
        r65 r65Var = new r65();
        this.a = r65Var;
        this.f = new HashSet();
        this.r = new ImageReceiver(null);
        this.s = djc.t0;
        this.b = i;
        this.d = z;
        int o = vo2.o(videoSize.background_colors.get(0).intValue(), 255);
        if (videoSize.background_colors.size() > 1) {
            i2 = vo2.o(videoSize.background_colors.get(1).intValue(), 255);
        } else {
            i2 = 0;
        }
        if (videoSize.background_colors.size() > 2) {
            i3 = vo2.o(videoSize.background_colors.get(2).intValue(), 255);
        } else {
            i3 = 0;
        }
        r65Var.d(o, i2, i3, videoSize.background_colors.size() > 3 ? vo2.o(videoSize.background_colors.get(3).intValue(), 255) : 0);
        if (videoSize instanceof TLRPC.TL_videoSizeEmojiMarkup) {
            TLRPC.TL_videoSizeEmojiMarkup tL_videoSizeEmojiMarkup = (TLRPC.TL_videoSizeEmojiMarkup) videoSize;
            if (i == 1 && z) {
                i4 = 7;
            } else if (i == 2) {
                i4 = 15;
            } else {
                i4 = 8;
            }
            pm pmVar = new pm(i4, djc.t0, tL_videoSizeEmojiMarkup.emoji_id);
            this.h = pmVar;
            pmVar.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        } else if (videoSize instanceof TLRPC.TL_videoSizeStickerMarkup) {
            this.x = (TLRPC.TL_videoSizeStickerMarkup) videoSize;
            plc plcVar = new plc(this);
            this.n = plcVar;
            plcVar.K0 = true;
            if (i == 1) {
                plcVar.N(2);
            }
            d();
        }
    }

    @Override
    public final void b(ImageReceiver imageReceiver) {
        HashSet hashSet = this.f;
        hashSet.remove(imageReceiver);
        if (hashSet.isEmpty()) {
            pm pmVar = this.h;
            if (pmVar != null) {
                pmVar.n(this);
            }
            plc plcVar = this.n;
            if (plcVar != null) {
                plcVar.K();
            }
            ImageReceiver imageReceiver2 = this.r;
            if (imageReceiver2 != null) {
                imageReceiver2.K();
            }
        }
        if (this.x != null) {
            ru7.f(this.s).n(this, ru7.D0);
        }
    }

    @Override
    public final void c(ImageReceiver imageReceiver) {
        if (imageReceiver != null) {
            this.c = imageReceiver.X0[0];
            HashSet hashSet = this.f;
            if (hashSet.isEmpty()) {
                pm pmVar = this.h;
                if (pmVar != null) {
                    pmVar.a(this);
                }
                plc plcVar = this.n;
                if (plcVar != null) {
                    plcVar.I();
                }
                ImageReceiver imageReceiver2 = this.r;
                if (imageReceiver2 != null) {
                    imageReceiver2.I();
                }
            }
            hashSet.add(imageReceiver);
            if (this.x != null) {
                ru7.f(this.s).b(this, ru7.D0);
            }
        }
    }

    public final void d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qlc.d():void");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ru7.D0 && !this.w) {
            d();
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        ImageReceiver imageReceiver;
        r65 r65Var = this.a;
        r65Var.b(getBounds().left, getBounds().top, getBounds().right, getBounds().bottom);
        Paint paint = r65Var.c;
        if (this.e != null) {
            this.c = imageReceiver.X0[0];
        }
        float f = this.c;
        if (f == 0.0f) {
            canvas.drawRect(getBounds(), paint);
        } else {
            canvas.drawRoundRect(r65Var.h, f, f, paint);
        }
        int centerX = getBounds().centerX();
        int centerY = getBounds().centerY();
        int width = ((int) (getBounds().width() * 0.7f)) >> 1;
        pm pmVar = this.h;
        if (pmVar != null) {
            gm gmVar = pmVar.k;
            if (gmVar != null) {
                gmVar.q0((int) ((width << 1) * 0.13f));
            }
            pmVar.setBounds(centerX - width, centerY - width, centerX + width, centerY + width);
            pmVar.draw(canvas);
        }
        plc plcVar = this.n;
        if (plcVar != null) {
            float f2 = width << 1;
            plcVar.q0((int) (0.13f * f2));
            plcVar.i0(centerX - width, centerY - width, f2, f2);
            plcVar.h(canvas, null);
        }
    }

    public final boolean equals(Object obj) {
        TLRPC.TL_videoSizeStickerMarkup tL_videoSizeStickerMarkup;
        if (this != obj) {
            if (obj != null && qlc.class == obj.getClass()) {
                qlc qlcVar = (qlc) obj;
                pm pmVar = qlcVar.h;
                if (this.b == qlcVar.b) {
                    r65 r65Var = this.a;
                    int i = r65Var.d;
                    r65 r65Var2 = qlcVar.a;
                    if (i == r65Var2.d && r65Var.e == r65Var2.e && r65Var.f == r65Var2.f && r65Var.g == r65Var2.g) {
                        pm pmVar2 = this.h;
                        if (pmVar2 != null && pmVar != null) {
                            if (pmVar2.h() == pmVar.h()) {
                                return true;
                            }
                            return false;
                        }
                        TLRPC.TL_videoSizeStickerMarkup tL_videoSizeStickerMarkup2 = this.x;
                        if (tL_videoSizeStickerMarkup2 != null && (tL_videoSizeStickerMarkup = qlcVar.x) != null && tL_videoSizeStickerMarkup2.stickerset.id == tL_videoSizeStickerMarkup.stickerset.id && tL_videoSizeStickerMarkup2.sticker_id == tL_videoSizeStickerMarkup.sticker_id) {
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
        pm pmVar = this.h;
        if (pmVar != null) {
            pmVar.setAlpha(i);
        }
    }

    @Override
    public final void a(ca9 ca9Var) {
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
