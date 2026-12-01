package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;
public final class hz0 implements plc {
    public int a;
    public boolean b;
    public Object c;
    public Object d;

    public hz0(PhotoViewer photoViewer) {
        this.d = photoViewer;
    }

    public final gda a(dfa dfaVar) {
        gda gdaVar;
        synchronized (this.c) {
            int d = d();
            gdaVar = new gda(d, dfaVar);
            if (this.b) {
                gdaVar.o();
            } else {
                ((os) this.d).put(Integer.valueOf(d), gdaVar);
            }
        }
        return gdaVar;
    }

    public final void b(int i) {
        PhotoViewer photoViewer = (PhotoViewer) this.d;
        Object obj = qlc.g0;
        if (i == 2) {
            Drawable[] drawableArr = PhotoViewer.e9;
            photoViewer.m();
            boolean z = true;
            if (photoViewer.d2 == 1) {
                photoViewer.k();
                photoViewer.b8 = -1L;
            }
            zg8 zg8Var = photoViewer.g0;
            if (zg8Var != null && zg8Var.y) {
                z = zg8Var.H;
            } else {
                okc okcVar = photoViewer.G2;
                if (okcVar == null || !okcVar.c0()) {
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
        a78 a78Var = (a78) this.c;
        if (a78Var != null) {
            gl.r(a78Var);
            ((a78) this.c).run();
        }
        Drawable[] drawableArr = PhotoViewer.e9;
        photoViewer.m();
        int i2 = photoViewer.d2;
        if (i2 == 1 && photoViewer.A2 != null) {
            Object obj = qlc.g0;
            if (i == 2) {
                photoViewer.k();
                photoViewer.b8 = photoViewer.B8;
                if (photoViewer.c8 == this.a) {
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
        okc okcVar = photoViewer.G2;
        if (okcVar == null) {
            return;
        }
        if (okcVar.c0()) {
            photoViewer.H2 = false;
            photoViewer.G2.f0();
            photoViewer.f0.invalidate();
        }
        g(2);
        f(f);
        photoViewer.q3.h(false, 1.0f);
        photoViewer.Y7.setProgress(f);
        photoViewer.P2();
    }

    public final void f(float f) {
        PhotoViewer photoViewer = (PhotoViewer) this.d;
        this.a = (int) (photoViewer.o8 * f);
        if (vja.o() == 2) {
            photoViewer.C1(this.a);
            if (photoViewer.d2 == 1) {
                long j = this.a;
                photoViewer.d8 = j;
                if (photoViewer.c8 != j) {
                    photoViewer.c8 = -1L;
                }
            }
            this.c = null;
        } else if (((a78) this.c) == null) {
            a78 a78Var = new a78(this, (byte) 13);
            this.c = a78Var;
            gl.e3(a78Var, 100L);
        }
    }

    public final void g(int i) {
        PhotoViewer photoViewer = (PhotoViewer) this.d;
        if (photoViewer.d2 == 1) {
            if (i != 0) {
                if (photoViewer.D1 != null) {
                    if (photoViewer.Y7.getLeftProgress() > photoViewer.C8 || photoViewer.Y7.getRightProgress() < photoViewer.C8) {
                        photoViewer.D1.setVideoThumbVisible(false);
                        float f = photoViewer.o8 * 1000.0f;
                        if (i == 1) {
                            photoViewer.B8 = photoViewer.Y7.getLeftProgress() * f;
                        } else {
                            photoViewer.B8 = photoViewer.Y7.getRightProgress() * f;
                        }
                        photoViewer.b8 = -1L;
                        return;
                    }
                    return;
                }
                return;
            }
            float progress = photoViewer.Y7.getProgress();
            photoViewer.C8 = progress;
            photoViewer.B8 = photoViewer.o8 * 1000.0f * progress;
        }
    }
}
