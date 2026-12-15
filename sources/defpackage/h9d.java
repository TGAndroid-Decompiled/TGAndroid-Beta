package defpackage;

import android.graphics.Bitmap;
import android.view.TextureView;
import android.view.ViewGroup;
import android.widget.ImageView;
public final class h9d implements Runnable {
    public final byte a;
    public final o9d b;

    public h9d(o9d o9dVar, byte b) {
        this.a = b;
        this.b = o9dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        o9d o9dVar = this.b;
        switch (b) {
            case 0:
                k9d k9dVar = o9dVar.g0;
                xpc xpcVar = o9dVar.a;
                if (xpcVar != null && xpcVar.c0()) {
                    k9dVar.c((int) (xpcVar.S() / 1000));
                    k9dVar.x = (int) (xpcVar.N() / 1000);
                    k9dVar.invalidate();
                    bm.g3(o9dVar.j0, 1000L);
                    return;
                }
                return;
            default:
                k9d k9dVar2 = o9dVar.g0;
                ImageView imageView = o9dVar.e;
                TextureView textureView = o9dVar.d;
                o9dVar.a0 = false;
                Bitmap bitmap = o9dVar.h;
                if (bitmap != null) {
                    bitmap.recycle();
                    o9dVar.h = null;
                }
                o9dVar.T = true;
                if (imageView != null) {
                    try {
                        int width = textureView.getWidth();
                        int height = textureView.getHeight();
                        Bitmap.Config config = Bitmap.Config.ARGB_8888;
                        Bitmap a = zd1.a(width, height);
                        o9dVar.h = a;
                        textureView.getBitmap(a);
                    } catch (Throwable th) {
                        Bitmap bitmap2 = o9dVar.h;
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                            o9dVar.h = null;
                        }
                        cg4.g(th, true);
                    }
                    if (o9dVar.h != null) {
                        imageView.setVisibility(0);
                        imageView.setImageBitmap(o9dVar.h);
                    } else {
                        imageView.setImageDrawable(null);
                    }
                }
                o9dVar.V = true;
                o9dVar.n();
                o9dVar.o();
                o9dVar.k();
                o9dVar.m();
                ViewGroup viewGroup = (ViewGroup) k9dVar2.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(k9dVar2);
                }
                l9d l9dVar = o9dVar.w;
                k9d k9dVar3 = o9dVar.g0;
                boolean z = o9dVar.V;
                int i = o9dVar.h0;
                int i2 = o9dVar.i0;
                o9dVar.c.getVideoRotation();
                TextureView f = l9dVar.f(k9dVar3, z, i, i2, o9dVar.J);
                o9dVar.n = f;
                f.setVisibility(4);
                ViewGroup viewGroup2 = (ViewGroup) textureView.getParent();
                if (viewGroup2 != null) {
                    viewGroup2.removeView(textureView);
                }
                k9dVar2.d(false, false);
                return;
        }
    }
}
