package defpackage;

import android.graphics.Bitmap;
import android.view.TextureView;
import android.view.ViewGroup;
import android.widget.ImageView;
public final class d9d implements Runnable {
    public final byte a;
    public final k9d b;

    public d9d(k9d k9dVar, byte b) {
        this.a = b;
        this.b = k9dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        k9d k9dVar = this.b;
        switch (b) {
            case 0:
                g9d g9dVar = k9dVar.g0;
                tpc tpcVar = k9dVar.a;
                if (tpcVar != null && tpcVar.c0()) {
                    g9dVar.c((int) (tpcVar.S() / 1000));
                    g9dVar.x = (int) (tpcVar.N() / 1000);
                    g9dVar.invalidate();
                    bm.g3(k9dVar.j0, 1000L);
                    return;
                }
                return;
            default:
                g9d g9dVar2 = k9dVar.g0;
                ImageView imageView = k9dVar.e;
                TextureView textureView = k9dVar.d;
                k9dVar.a0 = false;
                Bitmap bitmap = k9dVar.h;
                if (bitmap != null) {
                    bitmap.recycle();
                    k9dVar.h = null;
                }
                k9dVar.T = true;
                if (imageView != null) {
                    try {
                        int width = textureView.getWidth();
                        int height = textureView.getHeight();
                        Bitmap.Config config = Bitmap.Config.ARGB_8888;
                        Bitmap a = zd1.a(width, height);
                        k9dVar.h = a;
                        textureView.getBitmap(a);
                    } catch (Throwable th) {
                        Bitmap bitmap2 = k9dVar.h;
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                            k9dVar.h = null;
                        }
                        bg4.g(th, true);
                    }
                    if (k9dVar.h != null) {
                        imageView.setVisibility(0);
                        imageView.setImageBitmap(k9dVar.h);
                    } else {
                        imageView.setImageDrawable(null);
                    }
                }
                k9dVar.V = true;
                k9dVar.n();
                k9dVar.o();
                k9dVar.k();
                k9dVar.m();
                ViewGroup viewGroup = (ViewGroup) g9dVar2.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(g9dVar2);
                }
                h9d h9dVar = k9dVar.w;
                g9d g9dVar3 = k9dVar.g0;
                boolean z = k9dVar.V;
                int i = k9dVar.h0;
                int i2 = k9dVar.i0;
                k9dVar.c.getVideoRotation();
                TextureView f = h9dVar.f(g9dVar3, z, i, i2, k9dVar.J);
                k9dVar.n = f;
                f.setVisibility(4);
                ViewGroup viewGroup2 = (ViewGroup) textureView.getParent();
                if (viewGroup2 != null) {
                    viewGroup2.removeView(textureView);
                }
                g9dVar2.d(false, false);
                return;
        }
    }
}
