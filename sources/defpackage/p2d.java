package defpackage;

import android.graphics.Bitmap;
import android.view.TextureView;
import android.view.ViewGroup;
import android.widget.ImageView;
public final class p2d implements Runnable {
    public final byte a;
    public final w2d b;

    public p2d(w2d w2dVar, byte b) {
        this.a = b;
        this.b = w2dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        w2d w2dVar = this.b;
        switch (b) {
            case 0:
                s2d s2dVar = w2dVar.g0;
                jjc jjcVar = w2dVar.a;
                if (jjcVar != null && jjcVar.c0()) {
                    s2dVar.c((int) (jjcVar.S() / 1000));
                    s2dVar.x = (int) (jjcVar.N() / 1000);
                    s2dVar.invalidate();
                    hl.e3(w2dVar.j0, 1000L);
                    return;
                }
                return;
            default:
                s2d s2dVar2 = w2dVar.g0;
                ImageView imageView = w2dVar.e;
                TextureView textureView = w2dVar.d;
                w2dVar.a0 = false;
                Bitmap bitmap = w2dVar.h;
                if (bitmap != null) {
                    bitmap.recycle();
                    w2dVar.h = null;
                }
                w2dVar.T = true;
                if (imageView != null) {
                    try {
                        int width = textureView.getWidth();
                        int height = textureView.getHeight();
                        Bitmap.Config config = Bitmap.Config.ARGB_8888;
                        Bitmap a = oc1.a(width, height);
                        w2dVar.h = a;
                        textureView.getBitmap(a);
                    } catch (Throwable th) {
                        Bitmap bitmap2 = w2dVar.h;
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                            w2dVar.h = null;
                        }
                        ed4.g(th, true);
                    }
                    if (w2dVar.h != null) {
                        imageView.setVisibility(0);
                        imageView.setImageBitmap(w2dVar.h);
                    } else {
                        imageView.setImageDrawable(null);
                    }
                }
                w2dVar.V = true;
                w2dVar.n();
                w2dVar.o();
                w2dVar.k();
                w2dVar.m();
                ViewGroup viewGroup = (ViewGroup) s2dVar2.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(s2dVar2);
                }
                t2d t2dVar = w2dVar.w;
                s2d s2dVar3 = w2dVar.g0;
                boolean z = w2dVar.V;
                int i = w2dVar.h0;
                int i2 = w2dVar.i0;
                w2dVar.c.getVideoRotation();
                TextureView f = t2dVar.f(s2dVar3, z, i, i2, w2dVar.J);
                w2dVar.n = f;
                f.setVisibility(4);
                ViewGroup viewGroup2 = (ViewGroup) textureView.getParent();
                if (viewGroup2 != null) {
                    viewGroup2.removeView(textureView);
                }
                s2dVar2.d(false, false);
                return;
        }
    }
}
