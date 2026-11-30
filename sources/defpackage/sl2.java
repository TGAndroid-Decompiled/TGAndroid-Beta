package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.RectF;
import android.net.Uri;
import android.view.TextureView;
import org.telegram.messenger.ImageReceiver;
public final class sl2 {
    public int a;
    public final lm b;
    public final ImageReceiver c;
    public rl2 d;
    public TextureView e;
    public boolean f;
    public il2 h;
    public boolean m;
    public rab n;
    public ValueAnimator o;
    public final tl2 p;
    public volatile long g = -1;
    public boolean i = false;
    public final RectF j = new RectF();
    public final RectF k = new RectF();
    public float l = 1.0f;

    public sl2(tl2 tl2Var) {
        this.p = tl2Var;
        this.b = new lm(tl2Var, 0L, 1200L, t43.g);
        this.c = new ImageReceiver(tl2Var);
    }

    public final void a(rab rabVar) {
        String str;
        float f;
        rl2 rl2Var = this.d;
        if (rl2Var != null) {
            rl2Var.pause();
            this.d.release(null);
            this.d = null;
        }
        TextureView textureView = this.e;
        if (textureView != null) {
            gl.C2(textureView);
            this.e = null;
        }
        this.f = false;
        this.n = rabVar;
        StringBuilder sb = new StringBuilder();
        Point point = gl.q;
        sb.append((int) Math.ceil(point.x / gl.p));
        sb.append("_");
        sb.append((int) Math.ceil(point.y / gl.p));
        if (rabVar != null && rabVar.K) {
            str = "_g";
        } else {
            str = "";
        }
        String k = b00.k(sb, str, "_exif");
        rab rabVar2 = this.n;
        tl2 tl2Var = this.p;
        ImageReceiver imageReceiver = this.c;
        if (rabVar2 == null) {
            imageReceiver.f();
        } else if (rabVar2.K) {
            Bitmap bitmap = rabVar2.M0;
            if (bitmap != null) {
                imageReceiver.f0(bitmap);
            } else {
                Bitmap bitmap2 = rabVar2.b1;
                if (bitmap2 != null) {
                    imageReceiver.f0(bitmap2);
                } else {
                    String str2 = rabVar2.N;
                    if (str2 != null) {
                        imageReceiver.e0(str2, k, null, null, 0L);
                    } else {
                        imageReceiver.f();
                    }
                }
            }
            TextureView textureView2 = new TextureView(tl2Var.getContext());
            this.e = textureView2;
            tl2Var.addView(textureView2);
            rl2 rl2Var2 = new rl2(this, (byte) 0);
            this.d = rl2Var2;
            rl2Var2.allowMultipleInstances(true);
            this.d.with(this.e);
            this.d.preparePlayer(Uri.fromFile(this.n.L), false, 1.0f);
            rl2 rl2Var3 = this.d;
            if (!tl2Var.w0) {
                rab rabVar3 = this.n;
                if (!rabVar3.Y && tl2Var.o0) {
                    f = rabVar3.P;
                    rl2Var3.setVolume(f);
                    if (!tl2Var.o0 && !tl2Var.r0) {
                        this.d.pause();
                    } else {
                        this.d.play();
                    }
                }
            }
            f = 0.0f;
            rl2Var3.setVolume(f);
            if (!tl2Var.o0) {
            }
            this.d.play();
        } else {
            imageReceiver.e0(rabVar2.L.getAbsolutePath(), k, null, null, 0L);
        }
        tl2Var.invalidate();
    }

    public final void b(il2 il2Var, boolean z) {
        il2 il2Var2 = this.h;
        if (il2Var != null) {
            this.h = il2Var;
        }
        ValueAnimator valueAnimator = this.o;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.o = null;
        }
        RectF rectF = this.k;
        tl2 tl2Var = this.p;
        if (z) {
            boolean z2 = this.i;
            RectF rectF2 = this.j;
            if (!z2) {
                tl2Var.k(rectF2, il2Var);
            } else {
                gl.W1(this.l, rectF2, rectF, rectF2);
            }
            if (il2Var == null) {
                tl2Var.k(rectF, il2Var2);
            } else {
                tl2Var.j(rectF, il2Var);
            }
            this.l = 0.0f;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.o = ofFloat;
            ofFloat.addUpdateListener(new ce0(this, (byte) 3));
            this.o.addListener(new lb1(this, (byte) 29));
            this.o.setInterpolator(t43.h);
            this.o.setDuration(360L);
            this.o.start();
        } else {
            tl2Var.j(rectF, il2Var);
            this.l = 1.0f;
        }
        tl2Var.invalidate();
        this.i = true;
    }
}
