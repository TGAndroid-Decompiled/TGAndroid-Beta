package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.RectF;
import android.net.Uri;
import android.view.TextureView;
import org.telegram.messenger.ImageReceiver;
public final class an2 {
    public int a;
    public final tm b;
    public final ImageReceiver c;
    public zm2 d;
    public TextureView e;
    public boolean f;
    public qm2 h;
    public boolean m;
    public wdb n;
    public ValueAnimator o;
    public final bn2 p;
    public volatile long g = -1;
    public boolean i = false;
    public final RectF j = new RectF();
    public final RectF k = new RectF();
    public float l = 1.0f;

    public an2(bn2 bn2Var) {
        this.p = bn2Var;
        this.b = new tm(bn2Var, 0L, 1200L, j63.g);
        this.c = new ImageReceiver(bn2Var);
    }

    public final void a(wdb wdbVar) {
        String str;
        float f;
        zm2 zm2Var = this.d;
        if (zm2Var != null) {
            zm2Var.pause();
            this.d.release(null);
            this.d = null;
        }
        TextureView textureView = this.e;
        if (textureView != null) {
            ol.C2(textureView);
            this.e = null;
        }
        this.f = false;
        this.n = wdbVar;
        StringBuilder sb = new StringBuilder();
        Point point = ol.q;
        sb.append((int) Math.ceil(point.x / ol.p));
        sb.append("_");
        sb.append((int) Math.ceil(point.y / ol.p));
        if (wdbVar != null && wdbVar.K) {
            str = "_g";
        } else {
            str = "";
        }
        String k = z00.k(sb, str, "_exif");
        wdb wdbVar2 = this.n;
        bn2 bn2Var = this.p;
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
            TextureView textureView2 = new TextureView(bn2Var.getContext());
            this.e = textureView2;
            bn2Var.addView(textureView2);
            zm2 zm2Var2 = new zm2(this, (byte) 0);
            this.d = zm2Var2;
            zm2Var2.allowMultipleInstances(true);
            this.d.with(this.e);
            this.d.preparePlayer(Uri.fromFile(this.n.L), false, 1.0f);
            zm2 zm2Var3 = this.d;
            if (!bn2Var.w0) {
                wdb wdbVar3 = this.n;
                if (!wdbVar3.Y && bn2Var.o0) {
                    f = wdbVar3.P;
                    zm2Var3.setVolume(f);
                    if (!bn2Var.o0 && !bn2Var.r0) {
                        this.d.pause();
                    } else {
                        this.d.play();
                    }
                }
            }
            f = 0.0f;
            zm2Var3.setVolume(f);
            if (!bn2Var.o0) {
            }
            this.d.play();
        } else {
            imageReceiver.e0(wdbVar2.L.getAbsolutePath(), k, null, null, 0L);
        }
        bn2Var.invalidate();
    }

    public final void b(qm2 qm2Var, boolean z) {
        qm2 qm2Var2 = this.h;
        if (qm2Var != null) {
            this.h = qm2Var;
        }
        ValueAnimator valueAnimator = this.o;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.o = null;
        }
        RectF rectF = this.k;
        bn2 bn2Var = this.p;
        if (z) {
            boolean z2 = this.i;
            RectF rectF2 = this.j;
            if (!z2) {
                bn2Var.k(rectF2, qm2Var);
            } else {
                ol.W1(this.l, rectF2, rectF, rectF2);
            }
            if (qm2Var == null) {
                bn2Var.k(rectF, qm2Var2);
            } else {
                bn2Var.j(rectF, qm2Var);
            }
            this.l = 0.0f;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.o = ofFloat;
            ofFloat.addUpdateListener(new ze0(this, (byte) 3));
            this.o.addListener(new ei2(this, (byte) 1));
            this.o.setInterpolator(j63.h);
            this.o.setDuration(360L);
            this.o.start();
        } else {
            bn2Var.j(rectF, qm2Var);
            this.l = 1.0f;
        }
        bn2Var.invalidate();
        this.i = true;
    }
}
