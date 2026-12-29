package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.widget.ImageView;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.ui.PhotoViewer;
public final class pl8 implements Runnable {
    public final byte a;
    public final PhotoViewer b;

    public pl8(PhotoViewer photoViewer, byte b) {
        this.a = b;
        this.b = photoViewer;
    }

    @Override
    public final void run() {
        float f;
        PhotoViewer photoViewer;
        PhotoViewer photoViewer2;
        pm8 pm8Var;
        Bitmap bitmap;
        switch (this.a) {
            case 0:
                PhotoViewer photoViewer3 = this.b;
                if (photoViewer3.o3 && photoViewer3.S3 && !a.x) {
                    r7 r7Var = this.b.s0;
                    if (r7Var == null || !r7Var.z()) {
                        r7 r7Var2 = this.b.t0;
                        if (r7Var2 == null || !r7Var2.z()) {
                            km8 km8Var = this.b.X1;
                            if (km8Var == null || km8Var.getScrollY() == 0) {
                                sj1 sj1Var = this.b.b1;
                                if (sj1Var == null || sj1Var.getVisibility() != 0) {
                                    PhotoViewer photoViewer4 = PhotoViewer.t9;
                                    PhotoViewer photoViewer5 = this.b;
                                    if (photoViewer4 != photoViewer5) {
                                        photoViewer5.u2(false, true);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 1:
                PhotoViewer photoViewer6 = this.b;
                if (photoViewer6.J2 != null || ((pm8Var = photoViewer6.j0) != null && pm8Var.y)) {
                    if (photoViewer6.v1) {
                        if (!photoViewer6.g8.r) {
                            float n0 = ((float) photoViewer6.n0()) / ((float) this.b.A0());
                            PhotoViewer photoViewer7 = this.b;
                            if (!photoViewer7.P8 && (photoViewer7.w4 != 0 || photoViewer7.f8.getVisibility() == 0)) {
                                int i = (n0 > this.b.g8.getRightProgress() ? 1 : (n0 == this.b.g8.getRightProgress() ? 0 : -1));
                                nl8 nl8Var = this.b.g8;
                                if (i >= 0) {
                                    nl8Var.setProgress(nl8Var.getLeftProgress());
                                    this.b.J2.o0((int) (photoViewer2.g8.getLeftProgress() * ((float) this.b.A0())));
                                    PhotoViewer photoViewer8 = this.b;
                                    photoViewer8.K2 = false;
                                    photoViewer8.n();
                                    PhotoViewer photoViewer9 = this.b;
                                    if (!photoViewer9.r && photoViewer9.g2 != 1 && photoViewer9.w4 == 0 && photoViewer9.q6 <= 0) {
                                        photoViewer9.q1();
                                    } else {
                                        photoViewer9.s1();
                                    }
                                    this.b.i0.invalidate();
                                } else {
                                    nl8Var.setProgress(n0);
                                }
                            } else {
                                PhotoViewer photoViewer10 = this.b;
                                if (photoViewer10.g2 != 1) {
                                    photoViewer10.g8.setProgress(n0);
                                }
                            }
                            this.b.S2();
                        }
                    } else {
                        float n02 = ((float) photoViewer6.n0()) / ((float) this.b.A0());
                        if (this.b.j5) {
                            f = 1.0f;
                        } else {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            if (Math.abs(elapsedRealtime - this.b.V3) >= 500) {
                                PhotoViewer photoViewer11 = this.b;
                                pm8 pm8Var2 = photoViewer11.j0;
                                if (pm8Var2 != null && pm8Var2.y) {
                                    f = pm8Var2.getBufferedPosition();
                                } else if (photoViewer11.T3) {
                                    pg4 I = pg4.I(photoViewer11.X);
                                    PhotoViewer photoViewer12 = this.b;
                                    float f2 = photoViewer12.d3;
                                    if (f2 == 0.0f) {
                                        f2 = n02;
                                    }
                                    f = I.v(photoViewer12.e5[0], f2);
                                } else {
                                    f = 1.0f;
                                }
                                this.b.V3 = elapsedRealtime;
                            } else {
                                f = -1.0f;
                            }
                        }
                        PhotoViewer photoViewer13 = this.b;
                        if (!photoViewer13.P8 && photoViewer13.f8.getVisibility() == 0) {
                            int i2 = (n02 > this.b.g8.getRightProgress() ? 1 : (n02 == this.b.g8.getRightProgress() ? 0 : -1));
                            PhotoViewer photoViewer14 = this.b;
                            if (i2 >= 0) {
                                photoViewer14.K2 = false;
                                photoViewer14.q1();
                                this.b.t3.h(false, 0.0f);
                                this.b.D1((int) (photoViewer.g8.getLeftProgress() * ((float) this.b.A0())));
                                this.b.i0.invalidate();
                            } else {
                                float leftProgress = n02 - photoViewer14.g8.getLeftProgress();
                                if (leftProgress < 0.0f) {
                                    leftProgress = 0.0f;
                                }
                                n02 = leftProgress / (this.b.g8.getRightProgress() - this.b.g8.getLeftProgress());
                                if (n02 > 1.0f) {
                                    n02 = 1.0f;
                                }
                                this.b.t3.h(false, n02);
                            }
                        } else {
                            PhotoViewer photoViewer15 = this.b;
                            if (photoViewer15.d3 == 0.0f) {
                                gd2 gd2Var = photoViewer15.d4;
                                if (gd2Var.rewindCount == 0 || (!gd2Var.rewindByBackSeek && !photoViewer15.f4.rewindByBackSeek)) {
                                    photoViewer15.t3.h(false, n02);
                                }
                            }
                            if (f != -1.0f) {
                                this.b.t3.f(f);
                                this.b.e9 = f;
                            }
                        }
                        this.b.u3.invalidate();
                        if (this.b.e3 != null && n02 >= 0.0f) {
                            long elapsedRealtime2 = SystemClock.elapsedRealtime();
                            PhotoViewer photoViewer16 = this.b;
                            if (elapsedRealtime2 - photoViewer16.g3 >= 1000) {
                                String str = photoViewer16.e3;
                                photoViewer16.g3 = SystemClock.elapsedRealtime();
                                dc7 dc7Var = this.b.V4;
                                if (dc7Var != null) {
                                    dc7Var.u3 = Float.valueOf(n02);
                                }
                                Utilities.e.b(new pv6(str, n02, (byte) 1));
                            }
                        }
                        this.b.S2();
                    }
                }
                an8 an8Var = this.b.I2;
                if (an8Var != null) {
                    int i3 = an8.r;
                    an8Var.a();
                }
                PhotoViewer photoViewer17 = this.b;
                if (photoViewer17.S3) {
                    nm.i3(photoViewer17.k4, 17L);
                    return;
                }
                return;
            default:
                PhotoViewer photoViewer18 = this.b;
                po8 a = xe3.b().a();
                if (a != null && a != photoViewer18.d9) {
                    a.b();
                    nm.i3(this, 250L);
                    return;
                }
                photoViewer18.O3 = false;
                Bitmap bitmap2 = photoViewer18.F3;
                if (bitmap2 != null) {
                    bitmap2.recycle();
                    photoViewer18.F3 = null;
                }
                photoViewer18.I3 = true;
                try {
                } catch (Throwable th) {
                    Bitmap bitmap3 = photoViewer18.F3;
                    if (bitmap3 != null) {
                        bitmap3.recycle();
                        photoViewer18.F3 = null;
                    }
                    ug4.g(th, true);
                }
                if (photoViewer18.H2) {
                    Drawable drawable = photoViewer18.A3.getDrawable();
                    if (drawable instanceof BitmapDrawable) {
                        Bitmap bitmap4 = ((BitmapDrawable) drawable).getBitmap();
                        photoViewer18.F3 = bitmap4;
                        if (bitmap4 != null) {
                            ImageView imageView = photoViewer18.A3;
                            if (imageView != null) {
                                imageView.setVisibility(0);
                                photoViewer18.A3.setImageBitmap(photoViewer18.F3);
                            }
                            bitmap = photoViewer18.F3;
                        }
                    }
                    bitmap = null;
                } else {
                    int width = photoViewer18.F2.getWidth();
                    int height = photoViewer18.F2.getHeight();
                    Bitmap.Config config = Bitmap.Config.ARGB_8888;
                    Bitmap a2 = e13.a(width, height);
                    photoViewer18.F3 = a2;
                    photoViewer18.F2.getBitmap(a2);
                    if (photoViewer18.F3 != null) {
                        ImageView imageView2 = photoViewer18.A3;
                        if (imageView2 != null) {
                            imageView2.setVisibility(0);
                            photoViewer18.A3.setImageBitmap(photoViewer18.F3);
                        }
                        bitmap = photoViewer18.F3;
                    }
                    bitmap = null;
                }
                photoViewer18.M3 = true;
                photoViewer18.W();
                photoViewer18.z3 = photoViewer18.d9.i(photoViewer18.H, bitmap, !photoViewer18.N3);
                photoViewer18.N3 = true;
                if (photoViewer18.H2) {
                    fm8 fm8Var = photoViewer18.C2;
                    if (fm8Var != null) {
                        fm8Var.removeView(photoViewer18.F2);
                        photoViewer18.C2.removeView(photoViewer18.G2);
                    }
                    photoViewer18.J2.y0(null);
                    photoViewer18.J2.z0(null);
                    photoViewer18.J2.g0();
                    photoViewer18.J2.z0(photoViewer18.z3);
                    photoViewer18.r(true);
                    photoViewer18.z3.setVisibility(0);
                    return;
                }
                photoViewer18.F3 = null;
                photoViewer18.J2.z0(null);
                fm8 fm8Var2 = photoViewer18.C2;
                if (fm8Var2 != null) {
                    fm8Var2.removeView(photoViewer18.F2);
                    photoViewer18.C2.removeView(photoViewer18.G2);
                }
                photoViewer18.J2.z0(photoViewer18.z3);
                photoViewer18.I3 = false;
                photoViewer18.r(true);
                return;
        }
    }
}
