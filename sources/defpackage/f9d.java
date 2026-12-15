package defpackage;

import android.graphics.Bitmap;
import android.view.TextureView;
import android.view.ViewGroup;
import android.widget.ImageView;
public final class f9d implements Runnable {
    public final byte a;
    public final m9d b;

    public f9d(m9d m9dVar, byte b) {
        this.a = b;
        this.b = m9dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        m9d m9dVar = this.b;
        switch (b) {
            case 0:
                i9d i9dVar = m9dVar.g0;
                vpc vpcVar = m9dVar.a;
                if (vpcVar != null && vpcVar.c0()) {
                    i9dVar.c((int) (vpcVar.S() / 1000));
                    i9dVar.x = (int) (vpcVar.N() / 1000);
                    i9dVar.invalidate();
                    bm.g3(m9dVar.j0, 1000L);
                    return;
                }
                return;
            default:
                i9d i9dVar2 = m9dVar.g0;
                ImageView imageView = m9dVar.e;
                TextureView textureView = m9dVar.d;
                m9dVar.a0 = false;
                Bitmap bitmap = m9dVar.h;
                if (bitmap != null) {
                    bitmap.recycle();
                    m9dVar.h = null;
                }
                m9dVar.T = true;
                if (imageView != null) {
                    try {
                        int width = textureView.getWidth();
                        int height = textureView.getHeight();
                        Bitmap.Config config = Bitmap.Config.ARGB_8888;
                        Bitmap a = zd1.a(width, height);
                        m9dVar.h = a;
                        textureView.getBitmap(a);
                    } catch (Throwable th) {
                        Bitmap bitmap2 = m9dVar.h;
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                            m9dVar.h = null;
                        }
                        cg4.g(th, true);
                    }
                    if (m9dVar.h != null) {
                        imageView.setVisibility(0);
                        imageView.setImageBitmap(m9dVar.h);
                    } else {
                        imageView.setImageDrawable(null);
                    }
                }
                m9dVar.V = true;
                m9dVar.n();
                m9dVar.o();
                m9dVar.k();
                m9dVar.m();
                ViewGroup viewGroup = (ViewGroup) i9dVar2.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(i9dVar2);
                }
                j9d j9dVar = m9dVar.w;
                i9d i9dVar3 = m9dVar.g0;
                boolean z = m9dVar.V;
                int i = m9dVar.h0;
                int i2 = m9dVar.i0;
                m9dVar.c.getVideoRotation();
                TextureView f = j9dVar.f(i9dVar3, z, i, i2, m9dVar.J);
                m9dVar.n = f;
                f.setVisibility(4);
                ViewGroup viewGroup2 = (ViewGroup) textureView.getParent();
                if (viewGroup2 != null) {
                    viewGroup2.removeView(textureView);
                }
                i9dVar2.d(false, false);
                return;
        }
    }
}
