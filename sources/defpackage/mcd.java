package defpackage;

import android.graphics.Bitmap;
import android.view.TextureView;
import android.view.ViewGroup;
import android.widget.ImageView;
public final class mcd implements Runnable {
    public final byte a;
    public final tcd b;

    public mcd(tcd tcdVar, byte b) {
        this.a = b;
        this.b = tcdVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tcd tcdVar = this.b;
        switch (b) {
            case 0:
                pcd pcdVar = tcdVar.g0;
                ctc ctcVar = tcdVar.a;
                if (ctcVar != null && ctcVar.c0()) {
                    pcdVar.c((int) (ctcVar.S() / 1000));
                    pcdVar.x = (int) (ctcVar.N() / 1000);
                    pcdVar.invalidate();
                    bm.h3(tcdVar.j0, 1000L);
                    return;
                }
                return;
            default:
                pcd pcdVar2 = tcdVar.g0;
                ImageView imageView = tcdVar.e;
                TextureView textureView = tcdVar.d;
                tcdVar.a0 = false;
                Bitmap bitmap = tcdVar.h;
                if (bitmap != null) {
                    bitmap.recycle();
                    tcdVar.h = null;
                }
                tcdVar.T = true;
                if (imageView != null) {
                    try {
                        int width = textureView.getWidth();
                        int height = textureView.getHeight();
                        Bitmap.Config config = Bitmap.Config.ARGB_8888;
                        Bitmap a = wd1.a(width, height);
                        tcdVar.h = a;
                        textureView.getBitmap(a);
                    } catch (Throwable th) {
                        Bitmap bitmap2 = tcdVar.h;
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                            tcdVar.h = null;
                        }
                        zf4.g(th, true);
                    }
                    if (tcdVar.h != null) {
                        imageView.setVisibility(0);
                        imageView.setImageBitmap(tcdVar.h);
                    } else {
                        imageView.setImageDrawable(null);
                    }
                }
                tcdVar.V = true;
                tcdVar.n();
                tcdVar.o();
                tcdVar.k();
                tcdVar.m();
                ViewGroup viewGroup = (ViewGroup) pcdVar2.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(pcdVar2);
                }
                qcd qcdVar = tcdVar.w;
                pcd pcdVar3 = tcdVar.g0;
                boolean z = tcdVar.V;
                int i = tcdVar.h0;
                int i2 = tcdVar.i0;
                tcdVar.c.getVideoRotation();
                TextureView f = qcdVar.f(pcdVar3, z, i, i2, tcdVar.J);
                tcdVar.n = f;
                f.setVisibility(4);
                ViewGroup viewGroup2 = (ViewGroup) textureView.getParent();
                if (viewGroup2 != null) {
                    viewGroup2.removeView(textureView);
                }
                pcdVar2.d(false, false);
                return;
        }
    }
}
