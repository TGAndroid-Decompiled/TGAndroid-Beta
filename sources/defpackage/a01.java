package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;
public final class a01 implements guc {
    public int a;
    public boolean b;
    public Object c;
    public Object d;

    public a01(PhotoViewer photoViewer) {
        this.d = photoViewer;
    }

    public final ija a(mla mlaVar) {
        ija ijaVar;
        synchronized (this.c) {
            int d = d();
            ijaVar = new ija(d, mlaVar);
            if (this.b) {
                ijaVar.o();
            } else {
                ((pt) this.d).put(Integer.valueOf(d), ijaVar);
            }
        }
        return ijaVar;
    }

    public final void b(int i) {
        PhotoViewer photoViewer = (PhotoViewer) this.d;
        Object obj = huc.s0;
        if (i == 2) {
            Drawable[] drawableArr = PhotoViewer.f9;
            photoViewer.n();
            boolean z = true;
            if (photoViewer.d2 == 1) {
                photoViewer.l();
                photoViewer.c8 = -1L;
            }
            ym8 ym8Var = photoViewer.g0;
            if (ym8Var != null && ym8Var.y) {
                z = ym8Var.H;
            } else {
                ctc ctcVar = photoViewer.G2;
                if (ctcVar == null || !ctcVar.c0()) {
                    z = false;
                }
            }
            this.b = z;
            if (z) {
                photoViewer.H2 = false;
                photoViewer.q1();
                photoViewer.f0.invalidate();
            }
        }
    }

    public final void c(int i) {
        PhotoViewer photoViewer = (PhotoViewer) this.d;
        a58 a58Var = (a58) this.c;
        if (a58Var != null) {
            bm.r(a58Var);
            ((a58) this.c).run();
        }
        Drawable[] drawableArr = PhotoViewer.f9;
        photoViewer.n();
        int i2 = photoViewer.d2;
        if (i2 == 1 && photoViewer.A2 != null) {
            Object obj = huc.s0;
            if (i == 2) {
                photoViewer.l();
                photoViewer.c8 = photoViewer.C8;
                if (photoViewer.d8 == this.a) {
                    photoViewer.o();
                    return;
                }
                return;
            }
        }
        if (i2 != 1 && !this.b) {
            return;
        }
        photoViewer.H2 = false;
        photoViewer.s1();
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
        if (photoViewer.G2 == null) {
            return;
        }
        if (photoViewer.d2 == 1) {
            h(0);
        }
        g(f);
    }

    public final void f(float f) {
        PhotoViewer photoViewer = (PhotoViewer) this.d;
        ctc ctcVar = photoViewer.G2;
        if (ctcVar == null) {
            return;
        }
        if (ctcVar.c0()) {
            photoViewer.H2 = false;
            photoViewer.G2.f0();
            photoViewer.f0.invalidate();
        }
        h(2);
        g(f);
        photoViewer.q3.h(false, 1.0f);
        photoViewer.Z7.setProgress(f);
        photoViewer.Q2();
    }

    public final void g(float f) {
        PhotoViewer photoViewer = (PhotoViewer) this.d;
        this.a = (int) (photoViewer.p8 * f);
        if (hqa.o() == 2) {
            photoViewer.D1(this.a);
            if (photoViewer.d2 == 1) {
                long j = this.a;
                photoViewer.e8 = j;
                if (photoViewer.d8 != j) {
                    photoViewer.d8 = -1L;
                }
            }
            this.c = null;
        } else if (((a58) this.c) == null) {
            a58 a58Var = new a58(this, (byte) 24);
            this.c = a58Var;
            bm.h3(a58Var, 100L);
        }
    }

    public final void h(int i) {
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
