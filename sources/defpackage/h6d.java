package defpackage;

import android.graphics.Bitmap;
import android.view.TextureView;
import android.view.ViewGroup;
import android.widget.ImageView;
public final class h6d implements Runnable {
    public final byte a;
    public final o6d b;

    public h6d(o6d o6dVar, byte b) {
        this.a = b;
        this.b = o6dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        o6d o6dVar = this.b;
        switch (b) {
            case 0:
                k6d k6dVar = o6dVar.g0;
                bnc bncVar = o6dVar.a;
                if (bncVar != null && bncVar.c0()) {
                    k6dVar.c((int) (bncVar.S() / 1000));
                    k6dVar.x = (int) (bncVar.N() / 1000);
                    k6dVar.invalidate();
                    pl.f3(o6dVar.j0, 1000L);
                    return;
                }
                return;
            default:
                k6d k6dVar2 = o6dVar.g0;
                ImageView imageView = o6dVar.e;
                TextureView textureView = o6dVar.d;
                o6dVar.a0 = false;
                Bitmap bitmap = o6dVar.h;
                if (bitmap != null) {
                    bitmap.recycle();
                    o6dVar.h = null;
                }
                o6dVar.T = true;
                if (imageView != null) {
                    try {
                        int width = textureView.getWidth();
                        int height = textureView.getHeight();
                        Bitmap.Config config = Bitmap.Config.ARGB_8888;
                        Bitmap a = md1.a(width, height);
                        o6dVar.h = a;
                        textureView.getBitmap(a);
                    } catch (Throwable th) {
                        Bitmap bitmap2 = o6dVar.h;
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                            o6dVar.h = null;
                        }
                        ef4.g(th, true);
                    }
                    if (o6dVar.h != null) {
                        imageView.setVisibility(0);
                        imageView.setImageBitmap(o6dVar.h);
                    } else {
                        imageView.setImageDrawable(null);
                    }
                }
                o6dVar.V = true;
                o6dVar.n();
                o6dVar.o();
                o6dVar.k();
                o6dVar.m();
                ViewGroup viewGroup = (ViewGroup) k6dVar2.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(k6dVar2);
                }
                l6d l6dVar = o6dVar.w;
                k6d k6dVar3 = o6dVar.g0;
                boolean z = o6dVar.V;
                int i = o6dVar.h0;
                int i2 = o6dVar.i0;
                o6dVar.c.getVideoRotation();
                TextureView f = l6dVar.f(k6dVar3, z, i, i2, o6dVar.J);
                o6dVar.n = f;
                f.setVisibility(4);
                ViewGroup viewGroup2 = (ViewGroup) textureView.getParent();
                if (viewGroup2 != null) {
                    viewGroup2.removeView(textureView);
                }
                k6dVar2.d(false, false);
                return;
        }
    }
}
