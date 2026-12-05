package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;
public final class uz0 implements doc {
    public int a;
    public boolean b;
    public Object c;
    public Object d;

    public uz0(PhotoViewer photoViewer) {
        this.d = photoViewer;
    }

    public final dfa a(aha ahaVar) {
        dfa dfaVar;
        synchronized (this.c) {
            int d = d();
            dfaVar = new dfa(d, ahaVar);
            if (this.b) {
                dfaVar.o();
            } else {
                ((ct) this.d).put(Integer.valueOf(d), dfaVar);
            }
        }
        return dfaVar;
    }

    public final void b(int i) {
        PhotoViewer photoViewer = (PhotoViewer) this.d;
        Object obj = eoc.g0;
        if (i == 2) {
            Drawable[] drawableArr = PhotoViewer.e9;
            photoViewer.n();
            boolean z = true;
            if (photoViewer.d2 == 1) {
                photoViewer.l();
                photoViewer.b8 = -1L;
            }
            xi8 xi8Var = photoViewer.g0;
            if (xi8Var != null && xi8Var.y) {
                z = xi8Var.H;
            } else {
                bnc bncVar = photoViewer.G2;
                if (bncVar == null || !bncVar.c0()) {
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
        s58 s58Var = (s58) this.c;
        if (s58Var != null) {
            pl.r(s58Var);
            ((s58) this.c).run();
        }
        Drawable[] drawableArr = PhotoViewer.e9;
        photoViewer.n();
        int i2 = photoViewer.d2;
        if (i2 == 1 && photoViewer.A2 != null) {
            Object obj = eoc.g0;
            if (i == 2) {
                photoViewer.l();
                photoViewer.b8 = photoViewer.B8;
                if (photoViewer.c8 == this.a) {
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
        bnc bncVar = photoViewer.G2;
        if (bncVar == null) {
            return;
        }
        if (bncVar.c0()) {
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
        if (tla.o() == 2) {
            photoViewer.C1(this.a);
            if (photoViewer.d2 == 1) {
                long j = this.a;
                photoViewer.d8 = j;
                if (photoViewer.c8 != j) {
                    photoViewer.c8 = -1L;
                }
            }
            this.c = null;
        } else if (((s58) this.c) == null) {
            s58 s58Var = new s58(this, (byte) 19);
            this.c = s58Var;
            pl.f3(s58Var, 100L);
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
