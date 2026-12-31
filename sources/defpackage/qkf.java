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
public final class qkf extends Drawable implements mn, vz, ss7 {
    public final g65 a;
    public final byte b;
    public float c;
    public final boolean d;
    public ImageReceiver e;
    public final HashSet f;
    public final en h;
    public final vm n;
    public final ImageReceiver r;
    public final int s;
    public boolean w;
    public final gbd x;

    public qkf(dbd dbdVar, boolean z, int i) {
        int i2;
        int i3;
        int i4;
        g65 g65Var = new g65();
        this.a = g65Var;
        this.f = new HashSet();
        this.r = new ImageReceiver(null);
        this.s = zhf.w0;
        this.b = i;
        this.d = z;
        int p = en2.p(dbdVar.background_colors.get(0).intValue(), 255);
        if (dbdVar.background_colors.size() > 1) {
            i2 = en2.p(dbdVar.background_colors.get(1).intValue(), 255);
        } else {
            i2 = 0;
        }
        if (dbdVar.background_colors.size() > 2) {
            i3 = en2.p(dbdVar.background_colors.get(2).intValue(), 255);
        } else {
            i3 = 0;
        }
        g65Var.d(p, i2, i3, dbdVar.background_colors.size() > 3 ? en2.p(dbdVar.background_colors.get(3).intValue(), 255) : 0);
        if (dbdVar instanceof fbd) {
            fbd fbdVar = (fbd) dbdVar;
            if (i == 1 && z) {
                i4 = 7;
            } else if (i == 2) {
                i4 = 15;
            } else {
                i4 = 8;
            }
            en enVar = new en(i4, zhf.w0, fbdVar.emoji_id);
            this.h = enVar;
            enVar.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        } else if (dbdVar instanceof gbd) {
            this.x = (gbd) dbdVar;
            vm vmVar = new vm(this, (byte) 6);
            this.n = vmVar;
            vmVar.N0 = true;
            if (i == 1) {
                vmVar.M(2);
            }
            d();
        }
    }

    @Override
    public final void b(ImageReceiver imageReceiver) {
        HashSet hashSet = this.f;
        hashSet.remove(imageReceiver);
        if (hashSet.isEmpty()) {
            en enVar = this.h;
            if (enVar != null) {
                enVar.n(this);
            }
            vm vmVar = this.n;
            if (vmVar != null) {
                vmVar.J();
            }
            ImageReceiver imageReceiver2 = this.r;
            if (imageReceiver2 != null) {
                imageReceiver2.J();
            }
        }
        if (this.x != null) {
            ws7.f(this.s).n(this, ws7.D0);
        }
    }

    @Override
    public final void c(ImageReceiver imageReceiver) {
        if (imageReceiver != null) {
            this.c = imageReceiver.a1[0];
            HashSet hashSet = this.f;
            if (hashSet.isEmpty()) {
                en enVar = this.h;
                if (enVar != null) {
                    enVar.a(this);
                }
                vm vmVar = this.n;
                if (vmVar != null) {
                    vmVar.H();
                }
                ImageReceiver imageReceiver2 = this.r;
                if (imageReceiver2 != null) {
                    imageReceiver2.H();
                }
            }
            hashSet.add(imageReceiver);
            if (this.x != null) {
                ws7.f(this.s).b(this, ws7.D0);
            }
        }
    }

    public final void d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qkf.d():void");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.D0 && !this.w) {
            d();
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        ImageReceiver imageReceiver;
        g65 g65Var = this.a;
        g65Var.b(getBounds().left, getBounds().top, getBounds().right, getBounds().bottom);
        Paint paint = g65Var.c;
        if (this.e != null) {
            this.c = imageReceiver.a1[0];
        }
        float f = this.c;
        if (f == 0.0f) {
            canvas.drawRect(getBounds(), paint);
        } else {
            canvas.drawRoundRect(g65Var.h, f, f, paint);
        }
        int centerX = getBounds().centerX();
        int centerY = getBounds().centerY();
        int width = ((int) (getBounds().width() * 0.7f)) >> 1;
        en enVar = this.h;
        if (enVar != null) {
            vm vmVar = enVar.k;
            if (vmVar != null) {
                vmVar.o0((int) ((width << 1) * 0.13f));
            }
            enVar.setBounds(centerX - width, centerY - width, centerX + width, centerY + width);
            enVar.draw(canvas);
        }
        vm vmVar2 = this.n;
        if (vmVar2 != null) {
            float f2 = width << 1;
            vmVar2.o0((int) (0.13f * f2));
            vmVar2.g0(centerX - width, centerY - width, f2, f2);
            vmVar2.g(canvas);
        }
    }

    public final boolean equals(Object obj) {
        gbd gbdVar;
        if (this != obj) {
            if (obj != null && qkf.class == obj.getClass()) {
                qkf qkfVar = (qkf) obj;
                en enVar = qkfVar.h;
                if (this.b == qkfVar.b) {
                    g65 g65Var = this.a;
                    int i = g65Var.d;
                    g65 g65Var2 = qkfVar.a;
                    if (i == g65Var2.d && g65Var.e == g65Var2.e && g65Var.f == g65Var2.f && g65Var.g == g65Var2.g) {
                        en enVar2 = this.h;
                        if (enVar2 != null && enVar != null) {
                            if (enVar2.h() == enVar.h()) {
                                return true;
                            }
                            return false;
                        }
                        gbd gbdVar2 = this.x;
                        if (gbdVar2 != null && (gbdVar = qkfVar.x) != null && gbdVar2.stickerset.id == gbdVar.stickerset.id && gbdVar2.sticker_id == gbdVar.sticker_id) {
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
        en enVar = this.h;
        if (enVar != null) {
            enVar.setAlpha(i);
        }
    }

    @Override
    public final void a(d79 d79Var) {
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
