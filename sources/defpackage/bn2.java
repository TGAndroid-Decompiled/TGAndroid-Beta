package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.RectF;
import android.net.Uri;
import android.view.TextureView;
import org.telegram.messenger.ImageReceiver;
public final class bn2 {
    public int a;
    public final um b;
    public final ImageReceiver c;
    public an2 d;
    public TextureView e;
    public boolean f;
    public rm2 h;
    public boolean m;
    public wdb n;
    public ValueAnimator o;
    public final cn2 p;
    public volatile long g = -1;
    public boolean i = false;
    public final RectF j = new RectF();
    public final RectF k = new RectF();
    public float l = 1.0f;

    public bn2(cn2 cn2Var) {
        this.p = cn2Var;
        this.b = new um(cn2Var, 0L, 1200L, k63.g);
        this.c = new ImageReceiver(cn2Var);
    }

    public final void a(wdb wdbVar) {
        String str;
        float f;
        an2 an2Var = this.d;
        if (an2Var != null) {
            an2Var.pause();
            this.d.release(null);
            this.d = null;
        }
        TextureView textureView = this.e;
        if (textureView != null) {
            pl.D2(textureView);
            this.e = null;
        }
        this.f = false;
        this.n = wdbVar;
        StringBuilder sb = new StringBuilder();
        Point point = pl.q;
        sb.append((int) Math.ceil(point.x / pl.p));
        sb.append("_");
        sb.append((int) Math.ceil(point.y / pl.p));
        if (wdbVar != null && wdbVar.K) {
            str = "_g";
        } else {
            str = "";
        }
        String k = a10.k(sb, str, "_exif");
        wdb wdbVar2 = this.n;
        cn2 cn2Var = this.p;
        ImageReceiver imageReceiver = this.c;
        if (wdbVar2 == null) {
            imageReceiver.f();
        } else if (wdbVar2.K) {
            Bitmap bitmap = wdbVar2.M0;
            if (bitmap != null) {
                imageReceiver.f0(bitmap);
            } else {
                Bitmap bitmap2 = wdbVar2.b1;
                if (bitmap2 != null) {
                    imageReceiver.f0(bitmap2);
                } else {
                    String str2 = wdbVar2.N;
                    if (str2 != null) {
                        imageReceiver.e0(str2, k, null, null, 0L);
                    } else {
                        imageReceiver.f();
                    }
                }
            }
            TextureView textureView2 = new TextureView(cn2Var.getContext());
            this.e = textureView2;
            cn2Var.addView(textureView2);
            an2 an2Var2 = new an2(this, (byte) 0);
            this.d = an2Var2;
            an2Var2.allowMultipleInstances(true);
            this.d.with(this.e);
            this.d.preparePlayer(Uri.fromFile(this.n.L), false, 1.0f);
            an2 an2Var3 = this.d;
            if (!cn2Var.w0) {
                wdb wdbVar3 = this.n;
                if (!wdbVar3.Y && cn2Var.o0) {
                    f = wdbVar3.P;
                    an2Var3.setVolume(f);
                    if (!cn2Var.o0 && !cn2Var.r0) {
                        this.d.pause();
                    } else {
                        this.d.play();
                    }
                }
            }
            f = 0.0f;
            an2Var3.setVolume(f);
            if (!cn2Var.o0) {
            }
            this.d.play();
        } else {
            imageReceiver.e0(wdbVar2.L.getAbsolutePath(), k, null, null, 0L);
        }
        cn2Var.invalidate();
    }

    public final void b(rm2 rm2Var, boolean z) {
        rm2 rm2Var2 = this.h;
        if (rm2Var != null) {
            this.h = rm2Var;
        }
        ValueAnimator valueAnimator = this.o;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.o = null;
        }
        RectF rectF = this.k;
        cn2 cn2Var = this.p;
        if (z) {
            boolean z2 = this.i;
            RectF rectF2 = this.j;
            if (!z2) {
                cn2Var.k(rectF2, rm2Var);
            } else {
                pl.X1(this.l, rectF2, rectF, rectF2);
            }
            if (rm2Var == null) {
                cn2Var.k(rectF, rm2Var2);
            } else {
                cn2Var.j(rectF, rm2Var);
            }
            this.l = 0.0f;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.o = ofFloat;
            ofFloat.addUpdateListener(new af0(this, (byte) 3));
            this.o.addListener(new fi2(this, (byte) 1));
            this.o.setInterpolator(k63.h);
            this.o.setDuration(360L);
            this.o.start();
        } else {
            cn2Var.j(rectF, rm2Var);
            this.l = 1.0f;
        }
        cn2Var.invalidate();
        this.i = true;
    }
}
