package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;
public final class e01 implements zqc {
    public int a;
    public boolean b;
    public Object c;
    public Object d;

    public e01(PhotoViewer photoViewer) {
        this.d = photoViewer;
    }

    public final mha a(pja pjaVar) {
        mha mhaVar;
        synchronized (this.c) {
            int d = d();
            mhaVar = new mha(d, pjaVar);
            if (this.b) {
                mhaVar.o();
            } else {
                ((pt) this.d).put(Integer.valueOf(d), mhaVar);
            }
        }
        return mhaVar;
    }

    public final void b(int i) {
        PhotoViewer photoViewer = (PhotoViewer) this.d;
        Object obj = arc.g0;
        if (i == 2) {
            Drawable[] drawableArr = PhotoViewer.f9;
            photoViewer.m();
            boolean z = true;
            if (photoViewer.d2 == 1) {
                photoViewer.k();
                photoViewer.c8 = -1L;
            }
            jl8 jl8Var = photoViewer.g0;
            if (jl8Var != null && jl8Var.y) {
                z = jl8Var.H;
            } else {
                xpc xpcVar = photoViewer.G2;
                if (xpcVar == null || !xpcVar.c0()) {
                    z = false;
                }
            }
            this.b = z;
            if (z) {
                photoViewer.H2 = false;
                photoViewer.p1();
                photoViewer.f0.invalidate();
            }
        }
    }

    public final void c(int i) {
        PhotoViewer photoViewer = (PhotoViewer) this.d;
        j28 j28Var = (j28) this.c;
        if (j28Var != null) {
            bm.r(j28Var);
            ((j28) this.c).run();
        }
        Drawable[] drawableArr = PhotoViewer.f9;
        photoViewer.m();
        int i2 = photoViewer.d2;
        if (i2 == 1 && photoViewer.A2 != null) {
            Object obj = arc.g0;
            if (i == 2) {
                photoViewer.k();
                photoViewer.c8 = photoViewer.C8;
                if (photoViewer.d8 == this.a) {
                    photoViewer.n();
                    return;
                }
                return;
            }
        }
        if (i2 != 1 && !this.b) {
            return;
        }
        photoViewer.H2 = false;
        photoViewer.r1();
    }

    public final int d() {
        int i;
        synchronized (this.c) {
            i = this.a;
            this.a = i + 1;
        }
        return i;
    }

    public final void e(float f) {
        PhotoViewer photoViewer = (PhotoViewer) this.d;
        xpc xpcVar = photoViewer.G2;
        if (xpcVar == null) {
            return;
        }
        if (xpcVar.c0()) {
            photoViewer.H2 = false;
            photoViewer.G2.f0();
            photoViewer.f0.invalidate();
        }
        g(2);
        f(f);
        photoViewer.q3.h(false, 1.0f);
        photoViewer.Z7.setProgress(f);
        photoViewer.P2();
    }

    public final void f(float f) {
        PhotoViewer photoViewer = (PhotoViewer) this.d;
        this.a = (int) (photoViewer.p8 * f);
        if (joa.o() == 2) {
            photoViewer.C1(this.a);
            if (photoViewer.d2 == 1) {
                long j = this.a;
                photoViewer.e8 = j;
                if (photoViewer.d8 != j) {
                    photoViewer.d8 = -1L;
                }
            }
            this.c = null;
        } else if (((j28) this.c) == null) {
            j28 j28Var = new j28(this, (byte) 25);
            this.c = j28Var;
            bm.g3(j28Var, 100L);
        }
    }

    public final void g(int i) {
        PhotoViewer photoViewer = (PhotoViewer) this.d;
        if (photoViewer.d2 == 1) {
            if (i != 0) {
                if (photoViewer.D1 != null) {
                    if (photoViewer.Z7.getLeftProgress() > photoViewer.D8 || photoViewer.Z7.getRightProgress() < photoViewer.D8) {
                        photoViewer.D1.setVideoThumbVisible(false);
                        float f = photoViewer.p8 * 1000.0f;
                        if (i == 1) {
                            photoViewer.C8 = photoViewer.Z7.getLeftProgress() * f;
                        } else {
                            photoViewer.C8 = photoViewer.Z7.getRightProgress() * f;
                        }
                        photoViewer.c8 = -1L;
                        return;
                    }
                    return;
                }
                return;
            }
            float progress = photoViewer.Z7.getProgress();
            photoViewer.D8 = progress;
            photoViewer.C8 = photoViewer.p8 * 1000.0f * progress;
        }
    }
}
