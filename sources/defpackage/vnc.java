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
public final class vnc extends Drawable implements ym, jz, qv7 {
    public final m75 a;
    public final byte b;
    public float c;
    public final boolean d;
    public ImageReceiver e;
    public final HashSet f;
    public final qm h;
    public final unc n;
    public final ImageReceiver r;
    public final int s;
    public boolean w;
    public final TLRPC.TL_videoSizeStickerMarkup x;

    public vnc(TLRPC.VideoSize videoSize, boolean z, int i) {
        int i2;
        int i3;
        int i4;
        m75 m75Var = new m75();
        this.a = m75Var;
        this.f = new HashSet();
        this.r = new ImageReceiver(null);
        this.s = ilc.t0;
        this.b = i;
        this.d = z;
        int o = hp2.o(videoSize.background_colors.get(0).intValue(), 255);
        if (videoSize.background_colors.size() > 1) {
            i2 = hp2.o(videoSize.background_colors.get(1).intValue(), 255);
        } else {
            i2 = 0;
        }
        if (videoSize.background_colors.size() > 2) {
            i3 = hp2.o(videoSize.background_colors.get(2).intValue(), 255);
        } else {
            i3 = 0;
        }
        m75Var.d(o, i2, i3, videoSize.background_colors.size() > 3 ? hp2.o(videoSize.background_colors.get(3).intValue(), 255) : 0);
        if (videoSize instanceof TLRPC.TL_videoSizeEmojiMarkup) {
            TLRPC.TL_videoSizeEmojiMarkup tL_videoSizeEmojiMarkup = (TLRPC.TL_videoSizeEmojiMarkup) videoSize;
            if (i == 1 && z) {
                i4 = 7;
            } else if (i == 2) {
                i4 = 15;
            } else {
                i4 = 8;
            }
            qm qmVar = new qm(i4, ilc.t0, tL_videoSizeEmojiMarkup.emoji_id);
            this.h = qmVar;
            qmVar.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        } else if (videoSize instanceof TLRPC.TL_videoSizeStickerMarkup) {
            this.x = (TLRPC.TL_videoSizeStickerMarkup) videoSize;
            unc uncVar = new unc(this);
            this.n = uncVar;
            uncVar.K0 = true;
            if (i == 1) {
                uncVar.N(2);
            }
            d();
        }
    }

    @Override
    public final void b(ImageReceiver imageReceiver) {
        HashSet hashSet = this.f;
        hashSet.remove(imageReceiver);
        if (hashSet.isEmpty()) {
            qm qmVar = this.h;
            if (qmVar != null) {
                qmVar.n(this);
            }
            unc uncVar = this.n;
            if (uncVar != null) {
                uncVar.K();
            }
            ImageReceiver imageReceiver2 = this.r;
            if (imageReceiver2 != null) {
                imageReceiver2.K();
            }
        }
        if (this.x != null) {
            uv7.f(this.s).n(this, uv7.D0);
        }
    }

    @Override
    public final void c(ImageReceiver imageReceiver) {
        if (imageReceiver != null) {
            this.c = imageReceiver.X0[0];
            HashSet hashSet = this.f;
            if (hashSet.isEmpty()) {
                qm qmVar = this.h;
                if (qmVar != null) {
                    qmVar.a(this);
                }
                unc uncVar = this.n;
                if (uncVar != null) {
                    uncVar.I();
                }
                ImageReceiver imageReceiver2 = this.r;
                if (imageReceiver2 != null) {
                    imageReceiver2.I();
                }
            }
            hashSet.add(imageReceiver);
            if (this.x != null) {
                uv7.f(this.s).b(this, uv7.D0);
            }
        }
    }

    public final void d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vnc.d():void");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == uv7.D0 && !this.w) {
            d();
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        ImageReceiver imageReceiver;
        m75 m75Var = this.a;
        m75Var.b(getBounds().left, getBounds().top, getBounds().right, getBounds().bottom);
        Paint paint = m75Var.c;
        if (this.e != null) {
            this.c = imageReceiver.X0[0];
        }
        float f = this.c;
        if (f == 0.0f) {
            canvas.drawRect(getBounds(), paint);
        } else {
            canvas.drawRoundRect(m75Var.h, f, f, paint);
        }
        int centerX = getBounds().centerX();
        int centerY = getBounds().centerY();
        int width = ((int) (getBounds().width() * 0.7f)) >> 1;
        qm qmVar = this.h;
        if (qmVar != null) {
            hm hmVar = qmVar.k;
            if (hmVar != null) {
                hmVar.q0((int) ((width << 1) * 0.13f));
            }
            qmVar.setBounds(centerX - width, centerY - width, centerX + width, centerY + width);
            qmVar.draw(canvas);
        }
        unc uncVar = this.n;
        if (uncVar != null) {
            float f2 = width << 1;
            uncVar.q0((int) (0.13f * f2));
            uncVar.i0(centerX - width, centerY - width, f2, f2);
            uncVar.h(canvas, null);
        }
    }

    public final boolean equals(Object obj) {
        TLRPC.TL_videoSizeStickerMarkup tL_videoSizeStickerMarkup;
        if (this != obj) {
            if (obj != null && vnc.class == obj.getClass()) {
                vnc vncVar = (vnc) obj;
                qm qmVar = vncVar.h;
                if (this.b == vncVar.b) {
                    m75 m75Var = this.a;
                    int i = m75Var.d;
                    m75 m75Var2 = vncVar.a;
                    if (i == m75Var2.d && m75Var.e == m75Var2.e && m75Var.f == m75Var2.f && m75Var.g == m75Var2.g) {
                        qm qmVar2 = this.h;
                        if (qmVar2 != null && qmVar != null) {
                            if (qmVar2.h() == qmVar.h()) {
                                return true;
                            }
                            return false;
                        }
                        TLRPC.TL_videoSizeStickerMarkup tL_videoSizeStickerMarkup2 = this.x;
                        if (tL_videoSizeStickerMarkup2 != null && (tL_videoSizeStickerMarkup = vncVar.x) != null && tL_videoSizeStickerMarkup2.stickerset.id == tL_videoSizeStickerMarkup.stickerset.id && tL_videoSizeStickerMarkup2.sticker_id == tL_videoSizeStickerMarkup.sticker_id) {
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
        qm qmVar = this.h;
        if (qmVar != null) {
            qmVar.setAlpha(i);
        }
    }

    @Override
    public final void a(jb9 jb9Var) {
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
