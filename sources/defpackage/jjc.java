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
public final class jjc extends Drawable implements lm, yy, as7 {
    public final y45 a;
    public final byte b;
    public float c;
    public final boolean d;
    public ImageReceiver e;
    public final HashSet f;
    public final dm h;
    public final ijc n;
    public final ImageReceiver r;
    public final int s;
    public boolean w;
    public final TLRPC.TL_videoSizeStickerMarkup x;

    public jjc(TLRPC.VideoSize videoSize, boolean z, int i) {
        int i2;
        int i3;
        int i4;
        y45 y45Var = new y45();
        this.a = y45Var;
        this.f = new HashSet();
        this.r = new ImageReceiver(null);
        this.s = ygc.t0;
        this.b = i;
        this.d = z;
        int o = lo2.o(videoSize.background_colors.get(0).intValue(), 255);
        if (videoSize.background_colors.size() > 1) {
            i2 = lo2.o(videoSize.background_colors.get(1).intValue(), 255);
        } else {
            i2 = 0;
        }
        if (videoSize.background_colors.size() > 2) {
            i3 = lo2.o(videoSize.background_colors.get(2).intValue(), 255);
        } else {
            i3 = 0;
        }
        y45Var.d(o, i2, i3, videoSize.background_colors.size() > 3 ? lo2.o(videoSize.background_colors.get(3).intValue(), 255) : 0);
        if (videoSize instanceof TLRPC.TL_videoSizeEmojiMarkup) {
            TLRPC.TL_videoSizeEmojiMarkup tL_videoSizeEmojiMarkup = (TLRPC.TL_videoSizeEmojiMarkup) videoSize;
            if (i == 1 && z) {
                i4 = 7;
            } else if (i == 2) {
                i4 = 15;
            } else {
                i4 = 8;
            }
            dm dmVar = new dm(i4, ygc.t0, tL_videoSizeEmojiMarkup.emoji_id);
            this.h = dmVar;
            dmVar.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        } else if (videoSize instanceof TLRPC.TL_videoSizeStickerMarkup) {
            this.x = (TLRPC.TL_videoSizeStickerMarkup) videoSize;
            ijc ijcVar = new ijc(this);
            this.n = ijcVar;
            ijcVar.K0 = true;
            if (i == 1) {
                ijcVar.N(2);
            }
            d();
        }
    }

    @Override
    public final void b(ImageReceiver imageReceiver) {
        HashSet hashSet = this.f;
        hashSet.remove(imageReceiver);
        if (hashSet.isEmpty()) {
            dm dmVar = this.h;
            if (dmVar != null) {
                dmVar.n(this);
            }
            ijc ijcVar = this.n;
            if (ijcVar != null) {
                ijcVar.K();
            }
            ImageReceiver imageReceiver2 = this.r;
            if (imageReceiver2 != null) {
                imageReceiver2.K();
            }
        }
        if (this.x != null) {
            es7.f(this.s).n(this, es7.B0);
        }
    }

    @Override
    public final void c(ImageReceiver imageReceiver) {
        if (imageReceiver != null) {
            this.c = imageReceiver.X0[0];
            HashSet hashSet = this.f;
            if (hashSet.isEmpty()) {
                dm dmVar = this.h;
                if (dmVar != null) {
                    dmVar.a(this);
                }
                ijc ijcVar = this.n;
                if (ijcVar != null) {
                    ijcVar.I();
                }
                ImageReceiver imageReceiver2 = this.r;
                if (imageReceiver2 != null) {
                    imageReceiver2.I();
                }
            }
            hashSet.add(imageReceiver);
            if (this.x != null) {
                es7.f(this.s).b(this, es7.B0);
            }
        }
    }

    public final void d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jjc.d():void");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.B0 && !this.w) {
            d();
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        ImageReceiver imageReceiver;
        y45 y45Var = this.a;
        y45Var.b(getBounds().left, getBounds().top, getBounds().right, getBounds().bottom);
        Paint paint = y45Var.c;
        if (this.e != null) {
            this.c = imageReceiver.X0[0];
        }
        float f = this.c;
        if (f == 0.0f) {
            canvas.drawRect(getBounds(), paint);
        } else {
            canvas.drawRoundRect(y45Var.h, f, f, paint);
        }
        int centerX = getBounds().centerX();
        int centerY = getBounds().centerY();
        int width = ((int) (getBounds().width() * 0.7f)) >> 1;
        dm dmVar = this.h;
        if (dmVar != null) {
            ul ulVar = dmVar.k;
            if (ulVar != null) {
                ulVar.q0((int) ((width << 1) * 0.13f));
            }
            dmVar.setBounds(centerX - width, centerY - width, centerX + width, centerY + width);
            dmVar.draw(canvas);
        }
        ijc ijcVar = this.n;
        if (ijcVar != null) {
            float f2 = width << 1;
            ijcVar.q0((int) (0.13f * f2));
            ijcVar.i0(centerX - width, centerY - width, f2, f2);
            ijcVar.h(canvas, null);
        }
    }

    public final boolean equals(Object obj) {
        TLRPC.TL_videoSizeStickerMarkup tL_videoSizeStickerMarkup;
        if (this != obj) {
            if (obj != null && jjc.class == obj.getClass()) {
                jjc jjcVar = (jjc) obj;
                dm dmVar = jjcVar.h;
                if (this.b == jjcVar.b) {
                    y45 y45Var = this.a;
                    int i = y45Var.d;
                    y45 y45Var2 = jjcVar.a;
                    if (i == y45Var2.d && y45Var.e == y45Var2.e && y45Var.f == y45Var2.f && y45Var.g == y45Var2.g) {
                        dm dmVar2 = this.h;
                        if (dmVar2 != null && dmVar != null) {
                            if (dmVar2.h() == dmVar.h()) {
                                return true;
                            }
                            return false;
                        }
                        TLRPC.TL_videoSizeStickerMarkup tL_videoSizeStickerMarkup2 = this.x;
                        if (tL_videoSizeStickerMarkup2 != null && (tL_videoSizeStickerMarkup = jjcVar.x) != null && tL_videoSizeStickerMarkup2.stickerset.id == tL_videoSizeStickerMarkup.stickerset.id && tL_videoSizeStickerMarkup2.sticker_id == tL_videoSizeStickerMarkup.sticker_id) {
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
        dm dmVar = this.h;
        if (dmVar != null) {
            dmVar.setAlpha(i);
        }
    }

    @Override
    public final void a(o79 o79Var) {
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
