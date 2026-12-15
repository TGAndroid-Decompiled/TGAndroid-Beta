package defpackage;

import android.graphics.RectF;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class nj1 implements Runnable {
    public final byte a;
    public final TLRPC.PhotoSize b;
    public final TLRPC.InputFile c;
    public final TLRPC.InputFile d;
    public final TLRPC.VideoSize e;
    public final TLRPC.PhotoSize f;
    public final double h;
    public final String n;
    public final ku5 r;

    public nj1(e eVar, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, String str, double d, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, byte b) {
        this.a = b;
        this.r = (ku5) eVar;
        this.c = inputFile;
        this.d = inputFile2;
        this.e = videoSize;
        this.n = str;
        this.h = d;
        this.b = photoSize;
        this.f = photoSize2;
    }

    @Override
    public final void run() {
        long j;
        byte b = this.a;
        double d = this.h;
        String str = this.n;
        TLRPC.VideoSize videoSize = this.e;
        TLRPC.InputFile inputFile = this.d;
        TLRPC.InputFile inputFile2 = this.c;
        TLRPC.PhotoSize photoSize = this.f;
        TLRPC.PhotoSize photoSize2 = this.b;
        ku5 ku5Var = this.r;
        switch (b) {
            case 0:
                sj1 sj1Var = (sj1) ku5Var;
                if (inputFile2 == null && inputFile == null) {
                    TLRPC.FileLocation fileLocation = photoSize2.location;
                    sj1Var.y = fileLocation;
                    sj1Var.E = photoSize.location;
                    sj1Var.e.n(vt5.e(fileLocation), "50_50", sj1Var.s, null);
                    sj1Var.j0(true, false);
                    return;
                }
                sj1Var.m0 = inputFile2;
                sj1Var.n0 = inputFile;
                sj1Var.o0 = videoSize;
                sj1Var.p0 = str;
                sj1Var.q0 = d;
                if (sj1Var.r0) {
                    de deVar = sj1Var.v0;
                    if (deVar != null) {
                        try {
                            deVar.dismiss();
                            sj1Var.v0 = null;
                        } catch (Exception e) {
                            cg4.g(e, true);
                        }
                    }
                    sj1Var.m0(false);
                    sj1Var.s0 = false;
                    sj1Var.i0();
                }
                sj1Var.j0(false, true);
                sj1Var.h.setImageDrawable(null);
                return;
            case 1:
                fb2 fb2Var = (fb2) ku5Var;
                TLRPC.FileLocation fileLocation2 = photoSize2.location;
                fb2Var.v0 = fileLocation2;
                TLRPC.InputFile inputFile3 = this.c;
                TLRPC.InputFile inputFile4 = this.d;
                TLRPC.VideoSize videoSize2 = this.e;
                if (inputFile3 == null && inputFile4 == null && videoSize2 == null) {
                    vc0 vc0Var = fb2Var.e;
                    vt5 e2 = vt5.e(fileLocation2);
                    ad0 ad0Var = fb2Var.r;
                    Object obj = fb2Var.D0;
                    if (obj == null) {
                        obj = fb2Var.x0;
                    }
                    vc0Var.n(e2, "50_50", ad0Var, obj);
                    fb2Var.c0.o(2131232057, ki6.M0(2131752172, "ChatSetNewPhoto"), true);
                    if (fb2Var.S0 == null) {
                        fb2Var.S0 = new gb9(2131623965, bm.M(50.0f), bm.M(50.0f), false, null);
                    }
                    fb2Var.c0.e.setTranslationX(-bm.M(8.0f));
                    fb2Var.c0.e.setAnimation(fb2Var.S0);
                    fb2Var.t0(true, false);
                    return;
                }
                int i = (fb2Var.C0 > 0L ? 1 : (fb2Var.C0 == 0L ? 0 : -1));
                double d2 = this.h;
                if (i != 0) {
                    TLRPC.User user = fb2Var.D0;
                    if (user != null) {
                        user.photo = new TLRPC.TL_userProfilePhoto();
                        TLRPC.UserProfilePhoto userProfilePhoto = fb2Var.D0.photo;
                        if (inputFile3 != null) {
                            j = inputFile3.id;
                        } else if (inputFile4 != null) {
                            j = inputFile4.id;
                        } else {
                            j = 0;
                        }
                        userProfilePhoto.photo_id = j;
                        userProfilePhoto.photo_big = photoSize.location;
                        userProfilePhoto.photo_small = photoSize2.location;
                        fb2Var.getMessagesController().j4(fb2Var.D0, true, false);
                    }
                    TLRPC.TL_photos_uploadProfilePhoto tL_photos_uploadProfilePhoto = new TLRPC.TL_photos_uploadProfilePhoto();
                    if (inputFile3 != null) {
                        tL_photos_uploadProfilePhoto.file = inputFile3;
                        tL_photos_uploadProfilePhoto.flags |= 1;
                    }
                    if (inputFile4 != null) {
                        tL_photos_uploadProfilePhoto.video = inputFile4;
                        int i2 = tL_photos_uploadProfilePhoto.flags;
                        tL_photos_uploadProfilePhoto.video_start_ts = d2;
                        tL_photos_uploadProfilePhoto.flags = i2 | 6;
                    }
                    if (videoSize2 != null) {
                        tL_photos_uploadProfilePhoto.video_emoji_markup = videoSize2;
                        tL_photos_uploadProfilePhoto.flags |= 16;
                    }
                    tL_photos_uploadProfilePhoto.bot = fb2Var.getMessagesController().q1(fb2Var.D0);
                    tL_photos_uploadProfilePhoto.flags |= 32;
                    fb2Var.getConnectionsManager().sendRequest(tL_photos_uploadProfilePhoto, new xa2(fb2Var, (byte) 1));
                } else {
                    fb2Var.getMessagesController().z(fb2Var.w0, null, inputFile3, inputFile4, videoSize2, d2, this.n, photoSize2.location, photoSize.location, null);
                }
                if (fb2Var.N0) {
                    try {
                        de deVar2 = fb2Var.b;
                        if (deVar2 != null && deVar2.isShowing()) {
                            fb2Var.b.dismiss();
                            fb2Var.b = null;
                        }
                    } catch (Exception e3) {
                        cg4.g(e3, true);
                    }
                    fb2Var.O0 = false;
                    fb2Var.a.performClick();
                }
                fb2Var.t0(false, true);
                return;
            case 2:
                iq2 iq2Var = (iq2) ku5Var;
                TLRPC.FileLocation fileLocation3 = photoSize2.location;
                iq2Var.H = fileLocation3;
                TLRPC.InputFile inputFile5 = this.c;
                TLRPC.InputFile inputFile6 = this.d;
                TLRPC.VideoSize videoSize3 = this.e;
                if (inputFile5 == null && inputFile6 == null && videoSize3 == null) {
                    iq2Var.x.n(vt5.e(fileLocation3), "50_50", iq2Var.F, iq2Var.J);
                    iq2Var.g0(true, false);
                } else {
                    iq2Var.getMessagesController().z(iq2Var.c, null, inputFile5, inputFile6, videoSize3, this.h, this.n, photoSize2.location, photoSize.location, null);
                    iq2Var.g0(false, true);
                }
                iq2Var.e.h3.O(true);
                return;
            case 3:
                if5 if5Var = (if5) ku5Var;
                long j2 = if5Var.e;
                xf5 xf5Var = if5Var.f;
                k5 k5Var = xf5Var.j1;
                TLRPC.InputFile inputFile7 = this.c;
                TLRPC.InputFile inputFile8 = this.d;
                TLRPC.VideoSize videoSize4 = this.e;
                if (inputFile7 == null && inputFile8 == null && videoSize4 == null) {
                    if5Var.c = photoSize2.location;
                    TLRPC.FileLocation fileLocation4 = photoSize.location;
                    if5Var.b = fileLocation4;
                    vt5 e4 = vt5.e(fileLocation4);
                    if5Var.d = e4;
                    xf5Var.h1.A(e4, vt5.e(if5Var.c));
                    bm.Y3(xf5Var.F1);
                    return;
                }
                int i3 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                double d3 = this.h;
                String str2 = this.n;
                if (i3 > 0) {
                    TLRPC.TL_photos_uploadProfilePhoto tL_photos_uploadProfilePhoto2 = new TLRPC.TL_photos_uploadProfilePhoto();
                    if (inputFile7 != null) {
                        tL_photos_uploadProfilePhoto2.file = inputFile7;
                        tL_photos_uploadProfilePhoto2.flags |= 1;
                    }
                    if (inputFile8 != null) {
                        tL_photos_uploadProfilePhoto2.video = inputFile8;
                        int i4 = tL_photos_uploadProfilePhoto2.flags;
                        tL_photos_uploadProfilePhoto2.video_start_ts = d3;
                        tL_photos_uploadProfilePhoto2.flags = i4 | 6;
                    }
                    if (videoSize4 != null) {
                        tL_photos_uploadProfilePhoto2.video_emoji_markup = videoSize4;
                        tL_photos_uploadProfilePhoto2.flags |= 16;
                    }
                    ConnectionsManager.getInstance(k5Var.a).sendRequest(tL_photos_uploadProfilePhoto2, new oz3(if5Var, str2, (byte) 9));
                    return;
                }
                oj7.s1(k5Var.a).z(-j2, null, inputFile7, inputFile8, videoSize4, d3, str2, photoSize2.location, photoSize.location, new ra5(if5Var, (byte) 3));
                return;
            case 4:
                jj5 jj5Var = (jj5) ku5Var;
                if (inputFile2 == null && inputFile == null && videoSize == null) {
                    TLRPC.FileLocation fileLocation5 = photoSize2.location;
                    jj5Var.x = fileLocation5;
                    jj5Var.y = photoSize.location;
                    jj5Var.d.n(vt5.e(fileLocation5), "50_50", jj5Var.r, null);
                    jj5Var.f0(true, false);
                    return;
                }
                jj5Var.E = inputFile2;
                jj5Var.F = inputFile;
                jj5Var.G = videoSize;
                jj5Var.H = str;
                jj5Var.I = d;
                if (jj5Var.K) {
                    jj5Var.getMessagesController().S(jj5Var.c.getText().toString(), jj5Var.J, null, jj5Var.O, jj5Var.R, jj5Var.T, jj5Var.S, jj5Var.V, jj5Var);
                }
                jj5Var.f0(false, true);
                jj5Var.f.setImageDrawable(null);
                return;
            case 5:
                RectF rectF = ProfileActivity.s7;
                ((ProfileActivity) ku5Var).N2(this.c, this.d, this.e, this.b, this.f, this.h, this.n);
                return;
            default:
                ((cla) ku5Var).g0(this.c, this.d, this.e, this.b, this.f, this.h, this.n);
                return;
        }
    }

    public nj1(iq2 iq2Var, TLRPC.PhotoSize photoSize, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, double d, String str, TLRPC.PhotoSize photoSize2) {
        this.a = (byte) 2;
        this.r = iq2Var;
        this.b = photoSize;
        this.c = inputFile;
        this.d = inputFile2;
        this.e = videoSize;
        this.h = d;
        this.n = str;
        this.f = photoSize2;
    }

    public nj1(if5 if5Var, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2) {
        this.a = (byte) 3;
        this.r = if5Var;
        this.c = inputFile;
        this.d = inputFile2;
        this.e = videoSize;
        this.h = d;
        this.n = str;
        this.b = photoSize;
        this.f = photoSize2;
    }

    public nj1(fb2 fb2Var, TLRPC.PhotoSize photoSize, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, TLRPC.PhotoSize photoSize2, double d, String str) {
        this.a = (byte) 1;
        this.r = fb2Var;
        this.b = photoSize;
        this.c = inputFile;
        this.d = inputFile2;
        this.e = videoSize;
        this.f = photoSize2;
        this.h = d;
        this.n = str;
    }

    public nj1(e eVar, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, double d, String str, byte b) {
        this.a = b;
        this.r = (ku5) eVar;
        this.c = inputFile;
        this.d = inputFile2;
        this.e = videoSize;
        this.b = photoSize;
        this.f = photoSize2;
        this.h = d;
        this.n = str;
    }
}
