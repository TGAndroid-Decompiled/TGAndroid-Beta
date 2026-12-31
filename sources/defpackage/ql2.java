package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.RectF;
import android.net.Uri;
import android.view.TextureView;
import org.telegram.messenger.ImageReceiver;
public final class ql2 {
    public int a;
    public final un b;
    public final ImageReceiver c;
    public bx d;
    public TextureView e;
    public boolean f;
    public hl2 h;
    public boolean m;
    public bbb n;
    public ValueAnimator o;
    public final rl2 p;
    public volatile long g = -1;
    public boolean i = false;
    public final RectF j = new RectF();
    public final RectF k = new RectF();
    public float l = 1.0f;

    public ql2(rl2 rl2Var) {
        this.p = rl2Var;
        this.b = new un(rl2Var, 0L, 1200L, t43.g);
        this.c = new ImageReceiver(rl2Var);
    }

    public final void a(bbb bbbVar) {
        String str;
        float f;
        bx bxVar = this.d;
        if (bxVar != null) {
            bxVar.pause();
            this.d.release(null);
            this.d = null;
        }
        TextureView textureView = this.e;
        if (textureView != null) {
            pm.F2(textureView);
            this.e = null;
        }
        this.f = false;
        this.n = bbbVar;
        StringBuilder sb = new StringBuilder();
        Point point = pm.q;
        sb.append((int) Math.ceil(point.x / pm.p));
        sb.append("_");
        sb.append((int) Math.ceil(point.y / pm.p));
        if (bbbVar != null && bbbVar.K) {
            str = "_g";
        } else {
            str = "";
        }
        String k = c50.k(sb, str, "_exif");
        bbb bbbVar2 = this.n;
        rl2 rl2Var = this.p;
        ImageReceiver imageReceiver = this.c;
        if (bbbVar2 == null) {
            imageReceiver.f();
        } else if (bbbVar2.K) {
            Bitmap bitmap = bbbVar2.M0;
            if (bitmap != null) {
                imageReceiver.d0(bitmap);
            } else {
                Bitmap bitmap2 = bbbVar2.b1;
                if (bitmap2 != null) {
                    imageReceiver.d0(bitmap2);
                } else {
                    String str2 = bbbVar2.N;
                    if (str2 != null) {
                        imageReceiver.c0(str2, k, null, null, 0L);
                    } else {
                        imageReceiver.f();
                    }
                }
            }
            TextureView textureView2 = new TextureView(rl2Var.getContext());
            this.e = textureView2;
            rl2Var.addView(textureView2);
            bx bxVar2 = new bx(this, (byte) 1);
            this.d = bxVar2;
            bxVar2.allowMultipleInstances(true);
            this.d.with(this.e);
            this.d.preparePlayer(Uri.fromFile(this.n.L), false, 1.0f);
            bx bxVar3 = this.d;
            if (!rl2Var.z0) {
                bbb bbbVar3 = this.n;
                if (!bbbVar3.Y && rl2Var.r0) {
                    f = bbbVar3.P;
                    bxVar3.setVolume(f);
                    if (!rl2Var.r0 && !rl2Var.u0) {
                        this.d.pause();
                    } else {
                        this.d.play();
                    }
                }
            }
            f = 0.0f;
            bxVar3.setVolume(f);
            if (!rl2Var.r0) {
            }
            this.d.play();
        } else {
            imageReceiver.c0(bbbVar2.L.getAbsolutePath(), k, null, null, 0L);
        }
        rl2Var.invalidate();
    }

    public final void b(hl2 hl2Var, boolean z) {
        hl2 hl2Var2 = this.h;
        if (hl2Var != null) {
            this.h = hl2Var;
        }
        ValueAnimator valueAnimator = this.o;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.o = null;
        }
        RectF rectF = this.k;
        rl2 rl2Var = this.p;
        if (z) {
            boolean z2 = this.i;
            RectF rectF2 = this.j;
            if (!z2) {
                rl2Var.k(rectF2, hl2Var);
            } else {
                pm.Z1(this.l, rectF2, rectF, rectF2);
            }
            if (hl2Var == null) {
                rl2Var.k(rectF, hl2Var2);
            } else {
                rl2Var.j(rectF, hl2Var);
            }
            this.l = 0.0f;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.o = ofFloat;
            ofFloat.addUpdateListener(new vf0(this, (byte) 2));
            this.o.addListener(new qf2(this, (byte) 3));
            this.o.setInterpolator(t43.h);
            this.o.setDuration(360L);
            this.o.start();
        } else {
            rl2Var.j(rectF, hl2Var);
            this.l = 1.0f;
        }
        rl2Var.invalidate();
        this.i = true;
    }
}
