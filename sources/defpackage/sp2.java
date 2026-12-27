package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.RectF;
import android.net.Uri;
import android.view.TextureView;
import org.telegram.messenger.ImageReceiver;
public final class sp2 {
    public int a;
    public final go b;
    public final ImageReceiver c;
    public rp2 d;
    public TextureView e;
    public boolean f;
    public ip2 h;
    public boolean m;
    public urb n;
    public ValueAnimator o;
    public final tp2 p;
    public volatile long g = -1;
    public boolean i = false;
    public final RectF j = new RectF();
    public final RectF k = new RectF();
    public float l = 1.0f;

    public sp2(tp2 tp2Var) {
        this.p = tp2Var;
        this.b = new go(tp2Var, 0L, 1200L, d93.g);
        this.c = new ImageReceiver(tp2Var);
    }

    public final void a(urb urbVar) {
        String str;
        float f;
        rp2 rp2Var = this.d;
        if (rp2Var != null) {
            rp2Var.pause();
            this.d.release(null);
            this.d = null;
        }
        TextureView textureView = this.e;
        if (textureView != null) {
            an.F2(textureView);
            this.e = null;
        }
        this.f = false;
        this.n = urbVar;
        StringBuilder sb = new StringBuilder();
        Point point = an.q;
        sb.append((int) Math.ceil(point.x / an.p));
        sb.append("_");
        sb.append((int) Math.ceil(point.y / an.p));
        if (urbVar != null && urbVar.K) {
            str = "_g";
        } else {
            str = "";
        }
        String k = w50.k(sb, str, "_exif");
        urb urbVar2 = this.n;
        tp2 tp2Var = this.p;
        ImageReceiver imageReceiver = this.c;
        if (urbVar2 == null) {
            imageReceiver.f();
        } else if (urbVar2.K) {
            Bitmap bitmap = urbVar2.M0;
            if (bitmap != null) {
                imageReceiver.e0(bitmap);
            } else {
                Bitmap bitmap2 = urbVar2.b1;
                if (bitmap2 != null) {
                    imageReceiver.e0(bitmap2);
                } else {
                    String str2 = urbVar2.N;
                    if (str2 != null) {
                        imageReceiver.d0(str2, k, null, null, 0L);
                    } else {
                        imageReceiver.f();
                    }
                }
            }
            TextureView textureView2 = new TextureView(tp2Var.getContext());
            this.e = textureView2;
            tp2Var.addView(textureView2);
            rp2 rp2Var2 = new rp2(this, (byte) 0);
            this.d = rp2Var2;
            rp2Var2.allowMultipleInstances(true);
            this.d.with(this.e);
            this.d.preparePlayer(Uri.fromFile(this.n.L), false, 1.0f);
            rp2 rp2Var3 = this.d;
            if (!tp2Var.z0) {
                urb urbVar3 = this.n;
                if (!urbVar3.Y && tp2Var.r0) {
                    f = urbVar3.P;
                    rp2Var3.setVolume(f);
                    if (!tp2Var.r0 && !tp2Var.u0) {
                        this.d.pause();
                    } else {
                        this.d.play();
                    }
                }
            }
            f = 0.0f;
            rp2Var3.setVolume(f);
            if (!tp2Var.r0) {
            }
            this.d.play();
        } else {
            imageReceiver.d0(urbVar2.L.getAbsolutePath(), k, null, null, 0L);
        }
        tp2Var.invalidate();
    }

    public final void b(ip2 ip2Var, boolean z) {
        ip2 ip2Var2 = this.h;
        if (ip2Var != null) {
            this.h = ip2Var;
        }
        ValueAnimator valueAnimator = this.o;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.o = null;
        }
        RectF rectF = this.k;
        tp2 tp2Var = this.p;
        if (z) {
            boolean z2 = this.i;
            RectF rectF2 = this.j;
            if (!z2) {
                tp2Var.k(rectF2, ip2Var);
            } else {
                an.Z1(this.l, rectF2, rectF, rectF2);
            }
            if (ip2Var == null) {
                tp2Var.k(rectF, ip2Var2);
            } else {
                tp2Var.j(rectF, ip2Var);
            }
            this.l = 0.0f;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.o = ofFloat;
            ofFloat.addUpdateListener(new ug0(this, (byte) 2));
            this.o.addListener(new qi2(this, (byte) 4));
            this.o.setInterpolator(d93.h);
            this.o.setDuration(360L);
            this.o.start();
        } else {
            tp2Var.j(rectF, ip2Var);
            this.l = 1.0f;
        }
        tp2Var.invalidate();
        this.i = true;
    }
}
