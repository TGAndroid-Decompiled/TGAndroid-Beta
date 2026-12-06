package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.RectF;
import android.net.Uri;
import android.view.TextureView;
import org.telegram.messenger.ImageReceiver;
public final class en2 {
    public int a;
    public final zm b;
    public final ImageReceiver c;
    public dn2 d;
    public TextureView e;
    public boolean f;
    public um2 h;
    public boolean m;
    public ufb n;
    public ValueAnimator o;
    public final fn2 p;
    public volatile long g = -1;
    public boolean i = false;
    public final RectF j = new RectF();
    public final RectF k = new RectF();
    public float l = 1.0f;

    public en2(fn2 fn2Var) {
        this.p = fn2Var;
        this.b = new zm(fn2Var, 0L, 1200L, n63.g);
        this.c = new ImageReceiver(fn2Var);
    }

    public final void a(ufb ufbVar) {
        String str;
        float f;
        dn2 dn2Var = this.d;
        if (dn2Var != null) {
            dn2Var.pause();
            this.d.release(null);
            this.d = null;
        }
        TextureView textureView = this.e;
        if (textureView != null) {
            ul.D2(textureView);
            this.e = null;
        }
        this.f = false;
        this.n = ufbVar;
        StringBuilder sb = new StringBuilder();
        Point point = ul.q;
        sb.append((int) Math.ceil(point.x / ul.p));
        sb.append("_");
        sb.append((int) Math.ceil(point.y / ul.p));
        if (ufbVar != null && ufbVar.K) {
            str = "_g";
        } else {
            str = "";
        }
        String k = f10.k(sb, str, "_exif");
        ufb ufbVar2 = this.n;
        fn2 fn2Var = this.p;
        ImageReceiver imageReceiver = this.c;
        if (ufbVar2 == null) {
            imageReceiver.f();
        } else if (ufbVar2.K) {
            Bitmap bitmap = ufbVar2.M0;
            if (bitmap != null) {
                imageReceiver.f0(bitmap);
            } else {
                Bitmap bitmap2 = ufbVar2.b1;
                if (bitmap2 != null) {
                    imageReceiver.f0(bitmap2);
                } else {
                    String str2 = ufbVar2.N;
                    if (str2 != null) {
                        imageReceiver.e0(str2, k, null, null, 0L);
                    } else {
                        imageReceiver.f();
                    }
                }
            }
            TextureView textureView2 = new TextureView(fn2Var.getContext());
            this.e = textureView2;
            fn2Var.addView(textureView2);
            dn2 dn2Var2 = new dn2(this, (byte) 0);
            this.d = dn2Var2;
            dn2Var2.allowMultipleInstances(true);
            this.d.with(this.e);
            this.d.preparePlayer(Uri.fromFile(this.n.L), false, 1.0f);
            dn2 dn2Var3 = this.d;
            if (!fn2Var.w0) {
                ufb ufbVar3 = this.n;
                if (!ufbVar3.Y && fn2Var.o0) {
                    f = ufbVar3.P;
                    dn2Var3.setVolume(f);
                    if (!fn2Var.o0 && !fn2Var.r0) {
                        this.d.pause();
                    } else {
                        this.d.play();
                    }
                }
            }
            f = 0.0f;
            dn2Var3.setVolume(f);
            if (!fn2Var.o0) {
            }
            this.d.play();
        } else {
            imageReceiver.e0(ufbVar2.L.getAbsolutePath(), k, null, null, 0L);
        }
        fn2Var.invalidate();
    }

    public final void b(um2 um2Var, boolean z) {
        um2 um2Var2 = this.h;
        if (um2Var != null) {
            this.h = um2Var;
        }
        ValueAnimator valueAnimator = this.o;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.o = null;
        }
        RectF rectF = this.k;
        fn2 fn2Var = this.p;
        if (z) {
            boolean z2 = this.i;
            RectF rectF2 = this.j;
            if (!z2) {
                fn2Var.k(rectF2, um2Var);
            } else {
                ul.X1(this.l, rectF2, rectF, rectF2);
            }
            if (um2Var == null) {
                fn2Var.k(rectF, um2Var2);
            } else {
                fn2Var.j(rectF, um2Var);
            }
            this.l = 0.0f;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.o = ofFloat;
            ofFloat.addUpdateListener(new ff0(this, (byte) 3));
            this.o.addListener(new ji2(this, (byte) 1));
            this.o.setInterpolator(n63.h);
            this.o.setDuration(360L);
            this.o.start();
        } else {
            fn2Var.j(rectF, um2Var);
            this.l = 1.0f;
        }
        fn2Var.invalidate();
        this.i = true;
    }
}
