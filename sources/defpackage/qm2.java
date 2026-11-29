package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.RectF;
import android.net.Uri;
import android.view.TextureView;
import org.telegram.messenger.ImageReceiver;
public final class qm2 {
    public int a;
    public final mn b;
    public final ImageReceiver c;
    public pm2 d;
    public TextureView e;
    public boolean f;
    public gm2 h;
    public boolean m;
    public zab n;
    public ValueAnimator o;
    public final rm2 p;
    public volatile long g = -1;
    public boolean i = false;
    public final RectF j = new RectF();
    public final RectF k = new RectF();
    public float l = 1.0f;

    public qm2(rm2 rm2Var) {
        this.p = rm2Var;
        this.b = new mn(rm2Var, 0L, 1200L, r53.g);
        this.c = new ImageReceiver(rm2Var);
    }

    public final void a(zab zabVar) {
        String str;
        float f;
        pm2 pm2Var = this.d;
        if (pm2Var != null) {
            pm2Var.pause();
            this.d.release(null);
            this.d = null;
        }
        TextureView textureView = this.e;
        if (textureView != null) {
            hm.B2(textureView);
            this.e = null;
        }
        this.f = false;
        this.n = zabVar;
        StringBuilder sb = new StringBuilder();
        Point point = hm.q;
        sb.append((int) Math.ceil(point.x / hm.p));
        sb.append("_");
        sb.append((int) Math.ceil(point.y / hm.p));
        if (zabVar != null && zabVar.K) {
            str = "_g";
        } else {
            str = "";
        }
        String k = b10.k(sb, str, "_exif");
        zab zabVar2 = this.n;
        rm2 rm2Var = this.p;
        ImageReceiver imageReceiver = this.c;
        if (zabVar2 == null) {
            imageReceiver.f();
        } else if (zabVar2.K) {
            Bitmap bitmap = zabVar2.M0;
            if (bitmap != null) {
                imageReceiver.f0(bitmap);
            } else {
                Bitmap bitmap2 = zabVar2.b1;
                if (bitmap2 != null) {
                    imageReceiver.f0(bitmap2);
                } else {
                    String str2 = zabVar2.N;
                    if (str2 != null) {
                        imageReceiver.e0(str2, k, null, null, 0L);
                    } else {
                        imageReceiver.f();
                    }
                }
            }
            TextureView textureView2 = new TextureView(rm2Var.getContext());
            this.e = textureView2;
            rm2Var.addView(textureView2);
            pm2 pm2Var2 = new pm2(this, (byte) 0);
            this.d = pm2Var2;
            pm2Var2.allowMultipleInstances(true);
            this.d.with(this.e);
            this.d.preparePlayer(Uri.fromFile(this.n.L), false, 1.0f);
            pm2 pm2Var3 = this.d;
            if (!rm2Var.w0) {
                zab zabVar3 = this.n;
                if (!zabVar3.Y && rm2Var.o0) {
                    f = zabVar3.P;
                    pm2Var3.setVolume(f);
                    if (!rm2Var.o0 && !rm2Var.r0) {
                        this.d.pause();
                    } else {
                        this.d.play();
                    }
                }
            }
            f = 0.0f;
            pm2Var3.setVolume(f);
            if (!rm2Var.o0) {
            }
            this.d.play();
        } else {
            imageReceiver.e0(zabVar2.L.getAbsolutePath(), k, null, null, 0L);
        }
        rm2Var.invalidate();
    }

    public final void b(gm2 gm2Var, boolean z) {
        gm2 gm2Var2 = this.h;
        if (gm2Var != null) {
            this.h = gm2Var;
        }
        ValueAnimator valueAnimator = this.o;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.o = null;
        }
        RectF rectF = this.k;
        rm2 rm2Var = this.p;
        if (z) {
            boolean z2 = this.i;
            RectF rectF2 = this.j;
            if (!z2) {
                rm2Var.k(rectF2, gm2Var);
            } else {
                hm.X1(rectF2, rectF, this.l, rectF2);
            }
            if (gm2Var == null) {
                rm2Var.k(rectF, gm2Var2);
            } else {
                rm2Var.j(rectF, gm2Var);
            }
            this.l = 0.0f;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.o = ofFloat;
            ofFloat.addUpdateListener(new cf0(this, (byte) 3));
            this.o.addListener(new wh2(this, (byte) 1));
            this.o.setInterpolator(r53.h);
            this.o.setDuration(360L);
            this.o.start();
        } else {
            rm2Var.j(rectF, gm2Var);
            this.l = 1.0f;
        }
        rm2Var.invalidate();
        this.i = true;
    }
}
