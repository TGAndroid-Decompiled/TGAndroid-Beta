package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.RectF;
import android.net.Uri;
import android.view.TextureView;
import org.telegram.messenger.ImageReceiver;
public final class tl2 {
    public int a;
    public final mm b;
    public final ImageReceiver c;
    public sl2 d;
    public TextureView e;
    public boolean f;
    public jl2 h;
    public boolean m;
    public zbb n;
    public ValueAnimator o;
    public final ul2 p;
    public volatile long g = -1;
    public boolean i = false;
    public final RectF j = new RectF();
    public final RectF k = new RectF();
    public float l = 1.0f;

    public tl2(ul2 ul2Var) {
        this.p = ul2Var;
        this.b = new mm(ul2Var, 0L, 1200L, v43.g);
        this.c = new ImageReceiver(ul2Var);
    }

    public final void a(zbb zbbVar) {
        String str;
        float f;
        sl2 sl2Var = this.d;
        if (sl2Var != null) {
            sl2Var.pause();
            this.d.release(null);
            this.d = null;
        }
        TextureView textureView = this.e;
        if (textureView != null) {
            hl.C2(textureView);
            this.e = null;
        }
        this.f = false;
        this.n = zbbVar;
        StringBuilder sb = new StringBuilder();
        Point point = hl.q;
        sb.append((int) Math.ceil(point.x / hl.p));
        sb.append("_");
        sb.append((int) Math.ceil(point.y / hl.p));
        if (zbbVar != null && zbbVar.K) {
            str = "_g";
        } else {
            str = "";
        }
        String k = b00.k(sb, str, "_exif");
        zbb zbbVar2 = this.n;
        ul2 ul2Var = this.p;
        ImageReceiver imageReceiver = this.c;
        if (zbbVar2 == null) {
            imageReceiver.f();
        } else if (zbbVar2.K) {
            Bitmap bitmap = zbbVar2.M0;
            if (bitmap != null) {
                imageReceiver.f0(bitmap);
            } else {
                Bitmap bitmap2 = zbbVar2.b1;
                if (bitmap2 != null) {
                    imageReceiver.f0(bitmap2);
                } else {
                    String str2 = zbbVar2.N;
                    if (str2 != null) {
                        imageReceiver.e0(str2, k, null, null, 0L);
                    } else {
                        imageReceiver.f();
                    }
                }
            }
            TextureView textureView2 = new TextureView(ul2Var.getContext());
            this.e = textureView2;
            ul2Var.addView(textureView2);
            sl2 sl2Var2 = new sl2(this, (byte) 0);
            this.d = sl2Var2;
            sl2Var2.allowMultipleInstances(true);
            this.d.with(this.e);
            this.d.preparePlayer(Uri.fromFile(this.n.L), false, 1.0f);
            sl2 sl2Var3 = this.d;
            if (!ul2Var.w0) {
                zbb zbbVar3 = this.n;
                if (!zbbVar3.Y && ul2Var.o0) {
                    f = zbbVar3.P;
                    sl2Var3.setVolume(f);
                    if (!ul2Var.o0 && !ul2Var.r0) {
                        this.d.pause();
                    } else {
                        this.d.play();
                    }
                }
            }
            f = 0.0f;
            sl2Var3.setVolume(f);
            if (!ul2Var.o0) {
            }
            this.d.play();
        } else {
            imageReceiver.e0(zbbVar2.L.getAbsolutePath(), k, null, null, 0L);
        }
        ul2Var.invalidate();
    }

    public final void b(jl2 jl2Var, boolean z) {
        jl2 jl2Var2 = this.h;
        if (jl2Var != null) {
            this.h = jl2Var;
        }
        ValueAnimator valueAnimator = this.o;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.o = null;
        }
        RectF rectF = this.k;
        ul2 ul2Var = this.p;
        if (z) {
            boolean z2 = this.i;
            RectF rectF2 = this.j;
            if (!z2) {
                ul2Var.k(rectF2, jl2Var);
            } else {
                hl.W1(this.l, rectF2, rectF, rectF2);
            }
            if (jl2Var == null) {
                ul2Var.k(rectF, jl2Var2);
            } else {
                ul2Var.j(rectF, jl2Var);
            }
            this.l = 0.0f;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.o = ofFloat;
            ofFloat.addUpdateListener(new ce0(this, (byte) 3));
            this.o.addListener(new lb1(this, (byte) 29));
            this.o.setInterpolator(v43.h);
            this.o.setDuration(360L);
            this.o.start();
        } else {
            ul2Var.j(rectF, jl2Var);
            this.l = 1.0f;
        }
        ul2Var.invalidate();
        this.i = true;
    }
}
