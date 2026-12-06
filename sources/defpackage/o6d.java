package defpackage;

import android.graphics.Bitmap;
import android.view.TextureView;
import android.view.ViewGroup;
import android.widget.ImageView;
public final class o6d implements Runnable {
    public final byte a;
    public final v6d b;

    public o6d(v6d v6dVar, byte b) {
        this.a = b;
        this.b = v6dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        v6d v6dVar = this.b;
        switch (b) {
            case 0:
                r6d r6dVar = v6dVar.g0;
                inc incVar = v6dVar.a;
                if (incVar != null && incVar.c0()) {
                    r6dVar.c((int) (incVar.S() / 1000));
                    r6dVar.x = (int) (incVar.N() / 1000);
                    r6dVar.invalidate();
                    ul.f3(v6dVar.j0, 1000L);
                    return;
                }
                return;
            default:
                r6d r6dVar2 = v6dVar.g0;
                ImageView imageView = v6dVar.e;
                TextureView textureView = v6dVar.d;
                v6dVar.a0 = false;
                Bitmap bitmap = v6dVar.h;
                if (bitmap != null) {
                    bitmap.recycle();
                    v6dVar.h = null;
                }
                v6dVar.T = true;
                if (imageView != null) {
                    try {
                        int width = textureView.getWidth();
                        int height = textureView.getHeight();
                        Bitmap.Config config = Bitmap.Config.ARGB_8888;
                        Bitmap a = rd1.a(width, height);
                        v6dVar.h = a;
                        textureView.getBitmap(a);
                    } catch (Throwable th) {
                        Bitmap bitmap2 = v6dVar.h;
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                            v6dVar.h = null;
                        }
                        if4.g(th, true);
                    }
                    if (v6dVar.h != null) {
                        imageView.setVisibility(0);
                        imageView.setImageBitmap(v6dVar.h);
                    } else {
                        imageView.setImageDrawable(null);
                    }
                }
                v6dVar.V = true;
                v6dVar.n();
                v6dVar.o();
                v6dVar.k();
                v6dVar.m();
                ViewGroup viewGroup = (ViewGroup) r6dVar2.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(r6dVar2);
                }
                s6d s6dVar = v6dVar.w;
                r6d r6dVar3 = v6dVar.g0;
                boolean z = v6dVar.V;
                int i = v6dVar.h0;
                int i2 = v6dVar.i0;
                v6dVar.c.getVideoRotation();
                TextureView f = s6dVar.f(r6dVar3, z, i, i2, v6dVar.J);
                v6dVar.n = f;
                f.setVisibility(4);
                ViewGroup viewGroup2 = (ViewGroup) textureView.getParent();
                if (viewGroup2 != null) {
                    viewGroup2.removeView(textureView);
                }
                r6dVar2.d(false, false);
                return;
        }
    }
}
