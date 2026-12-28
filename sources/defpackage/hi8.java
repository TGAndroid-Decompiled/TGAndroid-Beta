package defpackage;

import android.app.Activity;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.provider.Settings;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.video.VideoAds;
import org.telegram.ui.PhotoViewer;
public final class hi8 implements Runnable {
    public final byte a;
    public final PhotoViewer b;

    public hi8(PhotoViewer photoViewer, byte b) {
        this.a = b;
        this.b = photoViewer;
    }

    @Override
    public final void run() {
        boolean z;
        boolean z2 = true;
        switch (this.a) {
            case 0:
                PhotoViewer photoViewer = this.b;
                Drawable[] drawableArr = PhotoViewer.i9;
                photoViewer.O2();
                return;
            case 1:
                PhotoViewer photoViewer2 = this.b;
                Drawable[] drawableArr2 = PhotoViewer.i9;
                photoViewer2.p2(0);
                return;
            case 2:
                PhotoViewer photoViewer3 = this.b;
                Drawable[] drawableArr3 = PhotoViewer.i9;
                photoViewer3.H1.b(photoViewer3.M2, photoViewer3.N2, photoViewer3.O2, photoViewer3.S2, photoViewer3.U2, photoViewer3.R2, photoViewer3.A1(true), photoViewer3.A1(true), photoViewer3.P2, photoViewer3.Q2, 0.0f, 0.0f, photoViewer3.T2);
                photoViewer3.p2(0);
                return;
            case 3:
                PhotoViewer photoViewer4 = this.b;
                Drawable[] drawableArr4 = PhotoViewer.i9;
                if (photoViewer4.W4.isPopupShown()) {
                    VideoAds videoAds = photoViewer4.W4;
                    ccf ccfVar = photoViewer4.J2;
                    if (ccfVar != null) {
                        z2 = ccfVar.c0();
                    }
                    videoAds.videoWasPlaying = z2;
                    ccf ccfVar2 = photoViewer4.J2;
                    if (ccfVar2 != null) {
                        ccfVar2.f0();
                        return;
                    }
                    return;
                }
                ccf ccfVar3 = photoViewer4.J2;
                if (ccfVar3 != null && photoViewer4.W4.videoWasPlaying) {
                    ccfVar3.g0();
                    return;
                }
                return;
            case 4:
                PhotoViewer photoViewer5 = this.b;
                Drawable[] drawableArr5 = PhotoViewer.i9;
                photoViewer5.s5.b.setLoading(false);
                photoViewer5.p2(0);
                return;
            case 5:
                PhotoViewer photoViewer6 = this.b;
                Drawable[] drawableArr6 = PhotoViewer.i9;
                photoViewer6.s5.b.setLoading(false);
                photoViewer6.p2(0);
                return;
            case 6:
                PhotoViewer photoViewer7 = this.b;
                Drawable[] drawableArr7 = PhotoViewer.i9;
                photoViewer7.e();
                return;
            case 7:
                PhotoViewer photoViewer8 = this.b;
                Drawable[] drawableArr8 = PhotoViewer.i9;
                photoViewer8.q2(1, false);
                return;
            case 8:
                PhotoViewer photoViewer9 = this.b;
                Drawable[] drawableArr9 = PhotoViewer.i9;
                photoViewer9.q2(-1, false);
                return;
            case 9:
                PhotoViewer photoViewer10 = this.b;
                Drawable[] drawableArr10 = PhotoViewer.i9;
                photoViewer10.r5.c0 = false;
                return;
            case 10:
                PhotoViewer photoViewer11 = this.b;
                Drawable[] drawableArr11 = PhotoViewer.i9;
                photoViewer11.J0();
                return;
            case 11:
                PhotoViewer photoViewer12 = this.b;
                Drawable[] drawableArr12 = PhotoViewer.i9;
                photoViewer12.A4.setBackground(null);
                return;
            case 12:
                PhotoViewer photoViewer13 = this.b;
                Drawable[] drawableArr13 = PhotoViewer.i9;
                photoViewer13.l7 = null;
                photoViewer13.e();
                photoViewer13.p2(0);
                return;
            case 13:
                PhotoViewer photoViewer14 = this.b;
                Drawable[] drawableArr14 = PhotoViewer.i9;
                photoViewer14.p2(0);
                return;
            case 14:
                PhotoViewer photoViewer15 = this.b;
                Drawable[] drawableArr15 = PhotoViewer.i9;
                photoViewer15.r(false);
                return;
            case 15:
                PhotoViewer photoViewer16 = this.b;
                Drawable[] drawableArr16 = PhotoViewer.i9;
                photoViewer16.s5.b.setLoading(false);
                photoViewer16.p2(0);
                return;
            case 16:
                PhotoViewer photoViewer17 = this.b;
                Drawable[] drawableArr17 = PhotoViewer.i9;
                photoViewer17.s5.b.setLoading(false);
                photoViewer17.p2(0);
                return;
            case 17:
                PhotoViewer photoViewer18 = this.b;
                Drawable[] drawableArr18 = PhotoViewer.i9;
                if (photoViewer18.J3 == 2) {
                    photoViewer18.r(false);
                    return;
                }
                return;
            case 18:
                PhotoViewer photoViewer19 = this.b;
                Drawable[] drawableArr19 = PhotoViewer.i9;
                photoViewer19.c();
                return;
            case 19:
                PhotoViewer photoViewer20 = this.b;
                Drawable[] drawableArr20 = PhotoViewer.i9;
                photoViewer20.E2();
                return;
            case 20:
                PhotoViewer photoViewer21 = this.b;
                Drawable[] drawableArr21 = PhotoViewer.i9;
                photoViewer21.z2(true);
                return;
            case 21:
                PhotoViewer photoViewer22 = this.b;
                Drawable[] drawableArr22 = PhotoViewer.i9;
                if (photoViewer22.z0.isEnabled()) {
                    Activity activity = photoViewer22.H;
                    Typeface typeface = nm.a;
                    if (Settings.canDrawOverlays(activity) && we3.b().a() == null && photoViewer22.S3) {
                        if (photoViewer22.v4) {
                            xk8 xk8Var = photoViewer22.j0;
                            if (xk8Var != null) {
                                if ((!xk8Var.y || !"inapp".equals((String) gj7.w1(xk8Var.a).r4.Y0.g)) && photoViewer22.j0.c()) {
                                    photoViewer22.N3 = false;
                                    if (PhotoViewer.p9 != null) {
                                        PhotoViewer.p9.L();
                                    }
                                    photoViewer22.M3 = true;
                                    PhotoViewer.p9 = PhotoViewer.o9;
                                    PhotoViewer.o9 = null;
                                    photoViewer22.e = false;
                                    ol8 ol8Var = photoViewer22.f5;
                                    if (ol8Var != null) {
                                        ImageReceiver imageReceiver = ol8Var.a;
                                        if (!imageReceiver.U0) {
                                            imageReceiver.t0(true, true);
                                        }
                                    }
                                    photoViewer22.o6 = 1.0f;
                                    photoViewer22.i0.invalidate();
                                    photoViewer22.O();
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        photoViewer22.N3 = false;
                        photoViewer22.s2();
                        return;
                    }
                    return;
                }
                return;
            case 22:
                PhotoViewer photoViewer23 = this.b;
                Drawable[] drawableArr23 = PhotoViewer.i9;
                if (photoViewer23.e && photoViewer23.p4 == 0) {
                    photoViewer23.I2(photoViewer23.N);
                    return;
                }
                return;
            case 23:
                PhotoViewer photoViewer24 = this.b;
                Drawable[] drawableArr24 = PhotoViewer.i9;
                photoViewer24.I0();
                return;
            case 24:
                PhotoViewer photoViewer25 = this.b;
                Drawable[] drawableArr25 = PhotoViewer.i9;
                photoViewer25.M2();
                return;
            case 25:
                PhotoViewer photoViewer26 = this.b;
                ccf ccfVar4 = photoViewer26.J2;
                if (ccfVar4 != null && photoViewer26.c6 <= 1.35f) {
                    long S = ccfVar4.S();
                    long U = photoViewer26.J2.U();
                    if (S != -9223372036854775807L && U >= 8000) {
                        float f = photoViewer26.O7;
                        int j0 = photoViewer26.j0(photoViewer26.w4);
                        if (U > 180000) {
                            int i = j0 / 3;
                            if (f < (i << 1)) {
                                if (f < i) {
                                    z2 = false;
                                } else {
                                    return;
                                }
                            }
                            photoViewer26.d4.startRewind(photoViewer26.J2, z2, photoViewer26.x1);
                            return;
                        }
                        if (f > j0 / 3) {
                            z = true;
                        } else {
                            z = false;
                        }
                        photoViewer26.f4.startRewind(photoViewer26.J2, z, photoViewer26.O7, photoViewer26.x1, photoViewer26.E1);
                        return;
                    }
                    return;
                }
                return;
            case 26:
                PhotoViewer photoViewer27 = this.b;
                Drawable[] drawableArr26 = PhotoViewer.i9;
                photoViewer27.f9 = false;
                photoViewer27.J0();
                return;
            case 27:
                PhotoViewer photoViewer28 = this.b;
                Drawable[] drawableArr27 = PhotoViewer.i9;
                sg8 sg8Var = photoViewer28.G1;
                q53 q53Var = sg8Var.c;
                q53Var.b(0.0f);
                q53Var.setMirrored(false);
                q53Var.setRotated(false);
                sg8Var.b.l(true);
                return;
            case 28:
                PhotoViewer photoViewer29 = this.b;
                Drawable[] drawableArr28 = PhotoViewer.i9;
                photoViewer29.G1(true, 0, 0, false, true, false);
                return;
            default:
                PhotoViewer photoViewer30 = this.b;
                Drawable[] drawableArr29 = PhotoViewer.i9;
                photoViewer30.G1(true, 0, 0, false, false, false);
                return;
        }
    }
}
