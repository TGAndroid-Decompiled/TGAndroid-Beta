package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.RectF;
import android.net.Uri;
import android.view.TextureView;
import org.telegram.messenger.ImageReceiver;
public final class aq2 {
    public int a;
    public final io b;
    public final ImageReceiver c;
    public zp2 d;
    public TextureView e;
    public boolean f;
    public qp2 h;
    public boolean m;
    public bsb n;
    public ValueAnimator o;
    public final bq2 p;
    public volatile long g = -1;
    public boolean i = false;
    public final RectF j = new RectF();
    public final RectF k = new RectF();
    public float l = 1.0f;

    public aq2(bq2 bq2Var) {
        this.p = bq2Var;
        this.b = new io(bq2Var, 0L, 1200L, m93.g);
        this.c = new ImageReceiver(bq2Var);
    }

    public final void a(bsb bsbVar) {
        String str;
        float f;
        zp2 zp2Var = this.d;
        if (zp2Var != null) {
            zp2Var.pause();
            this.d.release(null);
            this.d = null;
        }
        TextureView textureView = this.e;
        if (textureView != null) {
            cn.F2(textureView);
            this.e = null;
        }
        this.f = false;
        this.n = bsbVar;
        StringBuilder sb = new StringBuilder();
        Point point = cn.q;
        sb.append((int) Math.ceil(point.x / cn.p));
        sb.append("_");
        sb.append((int) Math.ceil(point.y / cn.p));
        if (bsbVar != null && bsbVar.K) {
            str = "_g";
        } else {
            str = "";
        }
        String k = y50.k(sb, str, "_exif");
        bsb bsbVar2 = this.n;
        bq2 bq2Var = this.p;
        ImageReceiver imageReceiver = this.c;
        if (bsbVar2 == null) {
            imageReceiver.f();
        } else if (bsbVar2.K) {
            Bitmap bitmap = bsbVar2.M0;
            if (bitmap != null) {
                imageReceiver.e0(bitmap);
            } else {
                Bitmap bitmap2 = bsbVar2.b1;
                if (bitmap2 != null) {
                    imageReceiver.e0(bitmap2);
                } else {
                    String str2 = bsbVar2.N;
                    if (str2 != null) {
                        imageReceiver.d0(str2, k, null, null, 0L);
                    } else {
                        imageReceiver.f();
                    }
                }
            }
            TextureView textureView2 = new TextureView(bq2Var.getContext());
            this.e = textureView2;
            bq2Var.addView(textureView2);
            zp2 zp2Var2 = new zp2(this, (byte) 0);
            this.d = zp2Var2;
            zp2Var2.allowMultipleInstances(true);
            this.d.with(this.e);
            this.d.preparePlayer(Uri.fromFile(this.n.L), false, 1.0f);
            zp2 zp2Var3 = this.d;
            if (!bq2Var.z0) {
                bsb bsbVar3 = this.n;
                if (!bsbVar3.Y && bq2Var.r0) {
                    f = bsbVar3.P;
                    zp2Var3.setVolume(f);
                    if (!bq2Var.r0 && !bq2Var.u0) {
                        this.d.pause();
                    } else {
                        this.d.play();
                    }
                }
            }
            f = 0.0f;
            zp2Var3.setVolume(f);
            if (!bq2Var.r0) {
            }
            this.d.play();
        } else {
            imageReceiver.d0(bsbVar2.L.getAbsolutePath(), k, null, null, 0L);
        }
        bq2Var.invalidate();
    }

    public final void b(qp2 qp2Var, boolean z) {
        qp2 qp2Var2 = this.h;
        if (qp2Var != null) {
            this.h = qp2Var;
        }
        ValueAnimator valueAnimator = this.o;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.o = null;
        }
        RectF rectF = this.k;
        bq2 bq2Var = this.p;
        if (z) {
            boolean z2 = this.i;
            RectF rectF2 = this.j;
            if (!z2) {
                bq2Var.k(rectF2, qp2Var);
            } else {
                cn.Z1(this.l, rectF2, rectF, rectF2);
            }
            if (qp2Var == null) {
                bq2Var.k(rectF, qp2Var2);
            } else {
                bq2Var.j(rectF, qp2Var);
            }
            this.l = 0.0f;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.o = ofFloat;
            ofFloat.addUpdateListener(new xg0(this, (byte) 2));
            this.o.addListener(new zi2(this, (byte) 4));
            this.o.setInterpolator(m93.h);
            this.o.setDuration(360L);
            this.o.start();
        } else {
            bq2Var.j(rectF, qp2Var);
            this.l = 1.0f;
        }
        bq2Var.invalidate();
        this.i = true;
    }
}
