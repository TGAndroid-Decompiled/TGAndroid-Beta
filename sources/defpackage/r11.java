package defpackage;

import android.graphics.drawable.Drawable;
import android.opengl.GLES20;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import org.telegram.ui.PhotoViewer;
public final class r11 implements f2d {
    public int a;
    public boolean b;
    public Object c;
    public Object d;

    public r11(byte b) {
        switch (b) {
            case 3:
                this.c = new Object();
                this.d = new f4b(0);
                return;
            default:
                this.c = ByteBuffer.allocateDirect(2048).order(ByteOrder.nativeOrder());
                this.d = new float[4];
                return;
        }
    }

    public final aqa a(csa csaVar) {
        aqa aqaVar;
        synchronized (this.c) {
            int d = d();
            aqaVar = new aqa(d, csaVar);
            if (this.b) {
                aqaVar.o();
            } else {
                ((ru) this.d).put(Integer.valueOf(d), aqaVar);
            }
        }
        return aqaVar;
    }

    public final void b(int i) {
        PhotoViewer photoViewer = (PhotoViewer) this.d;
        Object obj = g2d.v0;
        if (i == 2) {
            Drawable[] drawableArr = PhotoViewer.i9;
            photoViewer.o();
            boolean z = true;
            if (photoViewer.g2 == 1) {
                photoViewer.m();
                photoViewer.f8 = -1L;
            }
            ls8 ls8Var = photoViewer.j0;
            if (ls8Var != null && ls8Var.y) {
                z = ls8Var.K;
            } else {
                a1d a1dVar = photoViewer.J2;
                if (a1dVar == null || !a1dVar.c0()) {
                    z = false;
                }
            }
            this.b = z;
            if (z) {
                photoViewer.K2 = false;
                photoViewer.q1();
                photoViewer.i0.invalidate();
            }
        }
    }

    public final void c(int i) {
        PhotoViewer photoViewer = (PhotoViewer) this.d;
        uo8 uo8Var = (uo8) this.c;
        if (uo8Var != null) {
            cn.r(uo8Var);
            ((uo8) this.c).run();
        }
        Drawable[] drawableArr = PhotoViewer.i9;
        photoViewer.o();
        int i2 = photoViewer.g2;
        if (i2 == 1 && photoViewer.D2 != null) {
            Object obj = g2d.v0;
            if (i == 2) {
                photoViewer.m();
                photoViewer.f8 = photoViewer.F8;
                if (photoViewer.g8 == this.a) {
                    photoViewer.p();
                    return;
                }
                return;
            }
        }
        if (i2 != 1 && !this.b) {
            return;
        }
        photoViewer.K2 = false;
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
        if (photoViewer.J2 == null) {
            return;
        }
        if (photoViewer.g2 == 1) {
            i(0);
        }
        g(f);
    }

    public final void f(float f) {
        PhotoViewer photoViewer = (PhotoViewer) this.d;
        a1d a1dVar = photoViewer.J2;
        if (a1dVar == null) {
            return;
        }
        if (a1dVar.c0()) {
            photoViewer.K2 = false;
            photoViewer.J2.f0();
            photoViewer.i0.invalidate();
        }
        i(2);
        g(f);
        photoViewer.t3.h(false, 1.0f);
        photoViewer.c8.setProgress(f);
        photoViewer.Q2();
    }

    public final void g(float f) {
        PhotoViewer photoViewer = (PhotoViewer) this.d;
        this.a = (int) (photoViewer.s8 * f);
        if (xwa.o() == 2) {
            photoViewer.D1(this.a);
            if (photoViewer.g2 == 1) {
                long j = this.a;
                photoViewer.h8 = j;
                if (photoViewer.g8 != j) {
                    photoViewer.g8 = -1L;
                }
            }
            this.c = null;
        } else if (((uo8) this.c) == null) {
            uo8 uo8Var = new uo8(this, (byte) 4);
            this.c = uo8Var;
            cn.h3(uo8Var, 100L);
        }
    }

    public final int h(float[] fArr) {
        float[] fArr2 = (float[]) this.d;
        ByteBuffer byteBuffer = (ByteBuffer) this.c;
        if (this.a == 0) {
            int[] iArr = new int[1];
            GLES20.glGenTextures(1, iArr, 0);
            int i = iArr[0];
            this.a = i;
            GLES20.glBindTexture(3553, i);
            GLES20.glTexParameteri(3553, 10241, 9728);
            GLES20.glTexParameteri(3553, 10240, 9728);
            GLES20.glTexParameteri(3553, 10242, 10497);
            GLES20.glTexParameteri(3553, 10243, 33071);
        }
        boolean z = this.b;
        int i2 = 0;
        while (true) {
            if (z) {
                if (i2 >= 4) {
                    break;
                }
                if (fArr2[i2] == fArr[i2]) {
                    z = true;
                } else {
                    z = false;
                }
                i2++;
            } else {
                System.arraycopy(fArr, 0, fArr2, 0, 4);
                byteBuffer.position(0);
                for (int i3 = 0; i3 < 512; i3++) {
                    int max = Math.max(0, Math.min(65535, Math.round(i6a.b(i3, fArr) * 2.0f * 65535.0f)));
                    byteBuffer.put((byte) (max >> 8)).put((byte) (max & 255)).put((byte) 0).put((byte) -1);
                }
                byteBuffer.position(0);
                GLES20.glBindTexture(3553, this.a);
                GLES20.glTexImage2D(3553, 0, 6408, 512, 1, 0, 6408, 5121, (ByteBuffer) this.c);
                this.b = true;
            }
        }
        return this.a;
    }

    public final void i(int i) {
        PhotoViewer photoViewer = (PhotoViewer) this.d;
        if (photoViewer.g2 == 1) {
            if (i != 0) {
                if (photoViewer.G1 != null) {
                    if (photoViewer.c8.getLeftProgress() > photoViewer.G8 || photoViewer.c8.getRightProgress() < photoViewer.G8) {
                        photoViewer.G1.setVideoThumbVisible(false);
                        float f = photoViewer.s8 * 1000.0f;
                        if (i == 1) {
                            photoViewer.F8 = photoViewer.c8.getLeftProgress() * f;
                        } else {
                            photoViewer.F8 = photoViewer.c8.getRightProgress() * f;
                        }
                        photoViewer.f8 = -1L;
                        return;
                    }
                    return;
                }
                return;
            }
            float progress = photoViewer.c8.getProgress();
            photoViewer.G8 = progress;
            photoViewer.F8 = photoViewer.s8 * 1000.0f * progress;
        }
    }

    public r11(PhotoViewer photoViewer) {
        this.d = photoViewer;
    }
}
