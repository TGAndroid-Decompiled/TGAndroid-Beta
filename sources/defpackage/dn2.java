package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.RectF;
import android.net.Uri;
import android.view.TextureView;
import org.telegram.messenger.ImageReceiver;
public final class dn2 {
    public int a;
    public final sn b;
    public final ImageReceiver c;
    public cn2 d;
    public TextureView e;
    public boolean f;
    public tm2 h;
    public boolean m;
    public kgb n;
    public ValueAnimator o;
    public final en2 p;
    public volatile long g = -1;
    public boolean i = false;
    public final RectF j = new RectF();
    public final RectF k = new RectF();
    public float l = 1.0f;

    public dn2(en2 en2Var) {
        this.p = en2Var;
        this.b = new sn(en2Var, 0L, 1200L, h63.g);
        this.c = new ImageReceiver(en2Var);
    }

    public final void a(kgb kgbVar) {
        String str;
        float f;
        cn2 cn2Var = this.d;
        if (cn2Var != null) {
            cn2Var.pause();
            this.d.release(null);
            this.d = null;
        }
        TextureView textureView = this.e;
        if (textureView != null) {
            nm.F2(textureView);
            this.e = null;
        }
        this.f = false;
        this.n = kgbVar;
        StringBuilder sb = new StringBuilder();
        Point point = nm.q;
        sb.append((int) Math.ceil(point.x / nm.p));
        sb.append("_");
        sb.append((int) Math.ceil(point.y / nm.p));
        if (kgbVar != null && kgbVar.K) {
            str = "_g";
        } else {
            str = "";
        }
        String k = h50.k(sb, str, "_exif");
        kgb kgbVar2 = this.n;
        en2 en2Var = this.p;
        ImageReceiver imageReceiver = this.c;
        if (kgbVar2 == null) {
            imageReceiver.f();
        } else if (kgbVar2.K) {
            Bitmap bitmap = kgbVar2.M0;
            if (bitmap != null) {
                imageReceiver.d0(bitmap);
            } else {
                Bitmap bitmap2 = kgbVar2.b1;
                if (bitmap2 != null) {
                    imageReceiver.d0(bitmap2);
                } else {
                    String str2 = kgbVar2.N;
                    if (str2 != null) {
                        imageReceiver.c0(str2, k, null, null, 0L);
                    } else {
                        imageReceiver.f();
                    }
                }
            }
            TextureView textureView2 = new TextureView(en2Var.getContext());
            this.e = textureView2;
            en2Var.addView(textureView2);
            cn2 cn2Var2 = new cn2(this, (byte) 0);
            this.d = cn2Var2;
            cn2Var2.allowMultipleInstances(true);
            this.d.with(this.e);
            this.d.preparePlayer(Uri.fromFile(this.n.L), false, 1.0f);
            cn2 cn2Var3 = this.d;
            if (!en2Var.z0) {
                kgb kgbVar3 = this.n;
                if (!kgbVar3.Y && en2Var.r0) {
                    f = kgbVar3.P;
                    cn2Var3.setVolume(f);
                    if (!en2Var.r0 && !en2Var.u0) {
                        this.d.pause();
                    } else {
                        this.d.play();
                    }
                }
            }
            f = 0.0f;
            cn2Var3.setVolume(f);
            if (!en2Var.r0) {
            }
            this.d.play();
        } else {
            imageReceiver.c0(kgbVar2.L.getAbsolutePath(), k, null, null, 0L);
        }
        en2Var.invalidate();
    }

    public final void b(tm2 tm2Var, boolean z) {
        tm2 tm2Var2 = this.h;
        if (tm2Var != null) {
            this.h = tm2Var;
        }
        ValueAnimator valueAnimator = this.o;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.o = null;
        }
        RectF rectF = this.k;
        en2 en2Var = this.p;
        if (z) {
            boolean z2 = this.i;
            RectF rectF2 = this.j;
            if (!z2) {
                en2Var.k(rectF2, tm2Var);
            } else {
                nm.Z1(this.l, rectF2, rectF, rectF2);
            }
            if (tm2Var == null) {
                en2Var.k(rectF, tm2Var2);
            } else {
                en2Var.j(rectF, tm2Var);
            }
            this.l = 0.0f;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.o = ofFloat;
            ofFloat.addUpdateListener(new bg0(this, (byte) 2));
            this.o.addListener(new ch2(this, (byte) 3));
            this.o.setInterpolator(h63.h);
            this.o.setDuration(360L);
            this.o.start();
        } else {
            en2Var.j(rectF, tm2Var);
            this.l = 1.0f;
        }
        en2Var.invalidate();
        this.i = true;
    }
}
