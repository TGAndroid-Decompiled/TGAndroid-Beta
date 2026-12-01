package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.RectF;
import android.net.Uri;
import android.view.TextureView;
import org.telegram.messenger.ImageReceiver;
public final class mm2 {
    public int a;
    public final lm b;
    public final ImageReceiver c;
    public lm2 d;
    public TextureView e;
    public boolean f;
    public cm2 h;
    public boolean m;
    public cdb n;
    public ValueAnimator o;
    public final nm2 p;
    public volatile long g = -1;
    public boolean i = false;
    public final RectF j = new RectF();
    public final RectF k = new RectF();
    public float l = 1.0f;

    public mm2(nm2 nm2Var) {
        this.p = nm2Var;
        this.b = new lm(nm2Var, 0L, 1200L, q53.g);
        this.c = new ImageReceiver(nm2Var);
    }

    public final void a(cdb cdbVar) {
        String str;
        float f;
        lm2 lm2Var = this.d;
        if (lm2Var != null) {
            lm2Var.pause();
            this.d.release(null);
            this.d = null;
        }
        TextureView textureView = this.e;
        if (textureView != null) {
            gl.C2(textureView);
            this.e = null;
        }
        this.f = false;
        this.n = cdbVar;
        StringBuilder sb = new StringBuilder();
        Point point = gl.q;
        sb.append((int) Math.ceil(point.x / gl.p));
        sb.append("_");
        sb.append((int) Math.ceil(point.y / gl.p));
        if (cdbVar != null && cdbVar.K) {
            str = "_g";
        } else {
            str = "";
        }
        String k = m00.k(sb, str, "_exif");
        cdb cdbVar2 = this.n;
        nm2 nm2Var = this.p;
        ImageReceiver imageReceiver = this.c;
        if (cdbVar2 == null) {
            imageReceiver.f();
        } else if (cdbVar2.K) {
            Bitmap bitmap = cdbVar2.M0;
            if (bitmap != null) {
                imageReceiver.f0(bitmap);
            } else {
                Bitmap bitmap2 = cdbVar2.b1;
                if (bitmap2 != null) {
                    imageReceiver.f0(bitmap2);
                } else {
                    String str2 = cdbVar2.N;
                    if (str2 != null) {
                        imageReceiver.e0(str2, k, null, null, 0L);
                    } else {
                        imageReceiver.f();
                    }
                }
            }
            TextureView textureView2 = new TextureView(nm2Var.getContext());
            this.e = textureView2;
            nm2Var.addView(textureView2);
            lm2 lm2Var2 = new lm2(this, (byte) 0);
            this.d = lm2Var2;
            lm2Var2.allowMultipleInstances(true);
            this.d.with(this.e);
            this.d.preparePlayer(Uri.fromFile(this.n.L), false, 1.0f);
            lm2 lm2Var3 = this.d;
            if (!nm2Var.w0) {
                cdb cdbVar3 = this.n;
                if (!cdbVar3.Y && nm2Var.o0) {
                    f = cdbVar3.P;
                    lm2Var3.setVolume(f);
                    if (!nm2Var.o0 && !nm2Var.r0) {
                        this.d.pause();
                    } else {
                        this.d.play();
                    }
                }
            }
            f = 0.0f;
            lm2Var3.setVolume(f);
            if (!nm2Var.o0) {
            }
            this.d.play();
        } else {
            imageReceiver.e0(cdbVar2.L.getAbsolutePath(), k, null, null, 0L);
        }
        nm2Var.invalidate();
    }

    public final void b(cm2 cm2Var, boolean z) {
        cm2 cm2Var2 = this.h;
        if (cm2Var != null) {
            this.h = cm2Var;
        }
        ValueAnimator valueAnimator = this.o;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.o = null;
        }
        RectF rectF = this.k;
        nm2 nm2Var = this.p;
        if (z) {
            boolean z2 = this.i;
            RectF rectF2 = this.j;
            if (!z2) {
                nm2Var.k(rectF2, cm2Var);
            } else {
                gl.W1(this.l, rectF2, rectF, rectF2);
            }
            if (cm2Var == null) {
                nm2Var.k(rectF, cm2Var2);
            } else {
                nm2Var.j(rectF, cm2Var);
            }
            this.l = 0.0f;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.o = ofFloat;
            ofFloat.addUpdateListener(new me0(this, (byte) 3));
            this.o.addListener(new rh2(this, (byte) 1));
            this.o.setInterpolator(q53.h);
            this.o.setDuration(360L);
            this.o.start();
        } else {
            nm2Var.j(rectF, cm2Var);
            this.l = 1.0f;
        }
        nm2Var.invalidate();
        this.i = true;
    }
}
