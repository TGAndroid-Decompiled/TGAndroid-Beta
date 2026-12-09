package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.RectF;
import android.net.Uri;
import android.view.TextureView;
import org.telegram.messenger.ImageReceiver;
public final class jn2 {
    public int a;
    public final gn b;
    public final ImageReceiver c;
    public in2 d;
    public TextureView e;
    public boolean f;
    public zm2 h;
    public boolean m;
    public pgb n;
    public ValueAnimator o;
    public final kn2 p;
    public volatile long g = -1;
    public boolean i = false;
    public final RectF j = new RectF();
    public final RectF k = new RectF();
    public float l = 1.0f;

    public jn2(kn2 kn2Var) {
        this.p = kn2Var;
        this.b = new gn(kn2Var, 0L, 1200L, t63.g);
        this.c = new ImageReceiver(kn2Var);
    }

    public final void a(pgb pgbVar) {
        String str;
        float f;
        in2 in2Var = this.d;
        if (in2Var != null) {
            in2Var.pause();
            this.d.release(null);
            this.d = null;
        }
        TextureView textureView = this.e;
        if (textureView != null) {
            bm.E2(textureView);
            this.e = null;
        }
        this.f = false;
        this.n = pgbVar;
        StringBuilder sb = new StringBuilder();
        Point point = bm.q;
        sb.append((int) Math.ceil(point.x / bm.p));
        sb.append("_");
        sb.append((int) Math.ceil(point.y / bm.p));
        if (pgbVar != null && pgbVar.K) {
            str = "_g";
        } else {
            str = "";
        }
        String k = k10.k(sb, str, "_exif");
        pgb pgbVar2 = this.n;
        kn2 kn2Var = this.p;
        ImageReceiver imageReceiver = this.c;
        if (pgbVar2 == null) {
            imageReceiver.f();
        } else if (pgbVar2.K) {
            Bitmap bitmap = pgbVar2.M0;
            if (bitmap != null) {
                imageReceiver.f0(bitmap);
            } else {
                Bitmap bitmap2 = pgbVar2.b1;
                if (bitmap2 != null) {
                    imageReceiver.f0(bitmap2);
                } else {
                    String str2 = pgbVar2.N;
                    if (str2 != null) {
                        imageReceiver.e0(str2, k, null, null, 0L);
                    } else {
                        imageReceiver.f();
                    }
                }
            }
            TextureView textureView2 = new TextureView(kn2Var.getContext());
            this.e = textureView2;
            kn2Var.addView(textureView2);
            in2 in2Var2 = new in2(this, (byte) 0);
            this.d = in2Var2;
            in2Var2.allowMultipleInstances(true);
            this.d.with(this.e);
            this.d.preparePlayer(Uri.fromFile(this.n.L), false, 1.0f);
            in2 in2Var3 = this.d;
            if (!kn2Var.w0) {
                pgb pgbVar3 = this.n;
                if (!pgbVar3.Y && kn2Var.o0) {
                    f = pgbVar3.P;
                    in2Var3.setVolume(f);
                    if (!kn2Var.o0 && !kn2Var.r0) {
                        this.d.pause();
                    } else {
                        this.d.play();
                    }
                }
            }
            f = 0.0f;
            in2Var3.setVolume(f);
            if (!kn2Var.o0) {
            }
            this.d.play();
        } else {
            imageReceiver.e0(pgbVar2.L.getAbsolutePath(), k, null, null, 0L);
        }
        kn2Var.invalidate();
    }

    public final void b(zm2 zm2Var, boolean z) {
        zm2 zm2Var2 = this.h;
        if (zm2Var != null) {
            this.h = zm2Var;
        }
        ValueAnimator valueAnimator = this.o;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.o = null;
        }
        RectF rectF = this.k;
        kn2 kn2Var = this.p;
        if (z) {
            boolean z2 = this.i;
            RectF rectF2 = this.j;
            if (!z2) {
                kn2Var.k(rectF2, zm2Var);
            } else {
                bm.Y1(this.l, rectF2, rectF, rectF2);
            }
            if (zm2Var == null) {
                kn2Var.k(rectF, zm2Var2);
            } else {
                kn2Var.j(rectF, zm2Var);
            }
            this.l = 0.0f;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.o = ofFloat;
            ofFloat.addUpdateListener(new kf0(this, (byte) 3));
            this.o.addListener(new ni2(this, (byte) 1));
            this.o.setInterpolator(t63.h);
            this.o.setDuration(360L);
            this.o.start();
        } else {
            kn2Var.j(rectF, zm2Var);
            this.l = 1.0f;
        }
        kn2Var.invalidate();
        this.i = true;
    }
}
