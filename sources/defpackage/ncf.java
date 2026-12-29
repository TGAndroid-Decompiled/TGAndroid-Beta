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
public final class ncf extends Drawable implements kn, zz, ax7 {
    public final b95 a;
    public final byte b;
    public float c;
    public final boolean d;
    public ImageReceiver e;
    public final HashSet f;
    public final cn h;
    public final mcf n;
    public final ImageReceiver r;
    public final int s;
    public boolean w;
    public final TLRPC.TL_videoSizeStickerMarkup x;

    public ncf(TLRPC.VideoSize videoSize, boolean z, int i) {
        int i2;
        int i3;
        int i4;
        b95 b95Var = new b95();
        this.a = b95Var;
        this.f = new HashSet();
        this.r = new ImageReceiver(null);
        this.s = t9f.w0;
        this.b = i;
        this.d = z;
        int p = so2.p(videoSize.background_colors.get(0).intValue(), 255);
        if (videoSize.background_colors.size() > 1) {
            i2 = so2.p(videoSize.background_colors.get(1).intValue(), 255);
        } else {
            i2 = 0;
        }
        if (videoSize.background_colors.size() > 2) {
            i3 = so2.p(videoSize.background_colors.get(2).intValue(), 255);
        } else {
            i3 = 0;
        }
        b95Var.d(p, i2, i3, videoSize.background_colors.size() > 3 ? so2.p(videoSize.background_colors.get(3).intValue(), 255) : 0);
        if (videoSize instanceof TLRPC.TL_videoSizeEmojiMarkup) {
            TLRPC.TL_videoSizeEmojiMarkup tL_videoSizeEmojiMarkup = (TLRPC.TL_videoSizeEmojiMarkup) videoSize;
            if (i == 1 && z) {
                i4 = 7;
            } else if (i == 2) {
                i4 = 15;
            } else {
                i4 = 8;
            }
            cn cnVar = new cn(i4, t9f.w0, tL_videoSizeEmojiMarkup.emoji_id);
            this.h = cnVar;
            cnVar.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        } else if (videoSize instanceof TLRPC.TL_videoSizeStickerMarkup) {
            this.x = (TLRPC.TL_videoSizeStickerMarkup) videoSize;
            mcf mcfVar = new mcf(this);
            this.n = mcfVar;
            mcfVar.N0 = true;
            if (i == 1) {
                mcfVar.M(2);
            }
            d();
        }
    }

    @Override
    public final void b(ImageReceiver imageReceiver) {
        HashSet hashSet = this.f;
        hashSet.remove(imageReceiver);
        if (hashSet.isEmpty()) {
            cn cnVar = this.h;
            if (cnVar != null) {
                cnVar.n(this);
            }
            mcf mcfVar = this.n;
            if (mcfVar != null) {
                mcfVar.J();
            }
            ImageReceiver imageReceiver2 = this.r;
            if (imageReceiver2 != null) {
                imageReceiver2.J();
            }
        }
        if (this.x != null) {
            ex7.f(this.s).n(this, ex7.D0);
        }
    }

    @Override
    public final void c(ImageReceiver imageReceiver) {
        if (imageReceiver != null) {
            this.c = imageReceiver.a1[0];
            HashSet hashSet = this.f;
            if (hashSet.isEmpty()) {
                cn cnVar = this.h;
                if (cnVar != null) {
                    cnVar.a(this);
                }
                mcf mcfVar = this.n;
                if (mcfVar != null) {
                    mcfVar.H();
                }
                ImageReceiver imageReceiver2 = this.r;
                if (imageReceiver2 != null) {
                    imageReceiver2.H();
                }
            }
            hashSet.add(imageReceiver);
            if (this.x != null) {
                ex7.f(this.s).b(this, ex7.D0);
            }
        }
    }

    public final void d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ncf.d():void");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.D0 && !this.w) {
            d();
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        ImageReceiver imageReceiver;
        b95 b95Var = this.a;
        b95Var.b(getBounds().left, getBounds().top, getBounds().right, getBounds().bottom);
        Paint paint = b95Var.c;
        if (this.e != null) {
            this.c = imageReceiver.a1[0];
        }
        float f = this.c;
        if (f == 0.0f) {
            canvas.drawRect(getBounds(), paint);
        } else {
            canvas.drawRoundRect(b95Var.h, f, f, paint);
        }
        int centerX = getBounds().centerX();
        int centerY = getBounds().centerY();
        int width = ((int) (getBounds().width() * 0.7f)) >> 1;
        cn cnVar = this.h;
        if (cnVar != null) {
            tm tmVar = cnVar.k;
            if (tmVar != null) {
                tmVar.o0((int) ((width << 1) * 0.13f));
            }
            cnVar.setBounds(centerX - width, centerY - width, centerX + width, centerY + width);
            cnVar.draw(canvas);
        }
        mcf mcfVar = this.n;
        if (mcfVar != null) {
            float f2 = width << 1;
            mcfVar.o0((int) (0.13f * f2));
            mcfVar.g0(centerX - width, centerY - width, f2, f2);
            mcfVar.g(canvas);
        }
    }

    public final boolean equals(Object obj) {
        TLRPC.TL_videoSizeStickerMarkup tL_videoSizeStickerMarkup;
        if (this != obj) {
            if (obj != null && ncf.class == obj.getClass()) {
                ncf ncfVar = (ncf) obj;
                cn cnVar = ncfVar.h;
                if (this.b == ncfVar.b) {
                    b95 b95Var = this.a;
                    int i = b95Var.d;
                    b95 b95Var2 = ncfVar.a;
                    if (i == b95Var2.d && b95Var.e == b95Var2.e && b95Var.f == b95Var2.f && b95Var.g == b95Var2.g) {
                        cn cnVar2 = this.h;
                        if (cnVar2 != null && cnVar != null) {
                            if (cnVar2.h() == cnVar.h()) {
                                return true;
                            }
                            return false;
                        }
                        TLRPC.TL_videoSizeStickerMarkup tL_videoSizeStickerMarkup2 = this.x;
                        if (tL_videoSizeStickerMarkup2 != null && (tL_videoSizeStickerMarkup = ncfVar.x) != null && tL_videoSizeStickerMarkup2.stickerset.id == tL_videoSizeStickerMarkup.stickerset.id && tL_videoSizeStickerMarkup2.sticker_id == tL_videoSizeStickerMarkup.sticker_id) {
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
        cn cnVar = this.h;
        if (cnVar != null) {
            cnVar.setAlpha(i);
        }
    }

    @Override
    public final void a(lc9 lc9Var) {
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
