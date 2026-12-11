package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;
public final class e01 implements uoc {
    public int a;
    public boolean b;
    public Object c;
    public Object d;

    public e01(PhotoViewer photoViewer) {
        this.d = photoViewer;
    }

    public final bga a(yha yhaVar) {
        bga bgaVar;
        synchronized (this.c) {
            int d = d();
            bgaVar = new bga(d, yhaVar);
            if (this.b) {
                bgaVar.o();
            } else {
                ((ot) this.d).put(Integer.valueOf(d), bgaVar);
            }
        }
        return bgaVar;
    }

    public final void b(int i) {
        PhotoViewer photoViewer = (PhotoViewer) this.d;
        Object obj = voc.g0;
        if (i == 2) {
            Drawable[] drawableArr = PhotoViewer.f9;
            photoViewer.m();
            boolean z = true;
            if (photoViewer.d2 == 1) {
                photoViewer.k();
                photoViewer.c8 = -1L;
            }
            ck8 ck8Var = photoViewer.g0;
            if (ck8Var != null && ck8Var.y) {
                z = ck8Var.H;
            } else {
                tnc tncVar = photoViewer.G2;
                if (tncVar == null || !tncVar.c0()) {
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
        w48 w48Var = (w48) this.c;
        if (w48Var != null) {
            am.r(w48Var);
            ((w48) this.c).run();
        }
        Drawable[] drawableArr = PhotoViewer.f9;
        photoViewer.m();
        int i2 = photoViewer.d2;
        if (i2 == 1 && photoViewer.A2 != null) {
            Object obj = voc.g0;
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
        tnc tncVar = photoViewer.G2;
        if (tncVar == null) {
            return;
        }
        if (tncVar.c0()) {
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
        if (uma.o() == 2) {
            photoViewer.C1(this.a);
            if (photoViewer.d2 == 1) {
                long j = this.a;
                photoViewer.e8 = j;
                if (photoViewer.d8 != j) {
                    photoViewer.d8 = -1L;
                }
            }
            this.c = null;
        } else if (((w48) this.c) == null) {
            w48 w48Var = new w48(this, (byte) 22);
            this.c = w48Var;
            am.g3(w48Var, 100L);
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
