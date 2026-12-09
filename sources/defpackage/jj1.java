package defpackage;

import android.graphics.RectF;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class jj1 implements Runnable {
    public final byte a;
    public final TLRPC.PhotoSize b;
    public final TLRPC.InputFile c;
    public final TLRPC.InputFile d;
    public final TLRPC.VideoSize e;
    public final TLRPC.PhotoSize f;
    public final double h;
    public final String n;
    public final lt5 r;

    public jj1(e eVar, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, String str, double d, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, byte b) {
        this.a = b;
        this.r = (lt5) eVar;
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
        lt5 lt5Var = this.r;
        switch (b) {
            case 0:
                rj1 rj1Var = (rj1) lt5Var;
                if (inputFile2 == null && inputFile == null) {
                    TLRPC.FileLocation fileLocation = photoSize2.location;
                    rj1Var.E = fileLocation;
                    rj1Var.F = photoSize.location;
                    rj1Var.f.n(ws5.e(fileLocation), "50_50", rj1Var.w, null);
                    rj1Var.j0(true, false);
                    return;
                }
                rj1Var.n0 = inputFile2;
                rj1Var.o0 = inputFile;
                rj1Var.p0 = videoSize;
                rj1Var.q0 = str;
                rj1Var.r0 = d;
                if (rj1Var.s0) {
                    de deVar = rj1Var.w0;
                    if (deVar != null) {
                        try {
                            deVar.dismiss();
                            rj1Var.w0 = null;
                        } catch (Exception e) {
                            mf4.g(e, true);
                        }
                    }
                    rj1Var.m0(false);
                    rj1Var.t0 = false;
                    rj1Var.a.performClick();
                }
                rj1Var.j0(false, true);
                rj1Var.n.setImageDrawable(null);
                return;
            case 1:
                eb2 eb2Var = (eb2) lt5Var;
                TLRPC.FileLocation fileLocation2 = photoSize2.location;
                eb2Var.v0 = fileLocation2;
                TLRPC.InputFile inputFile3 = this.c;
                TLRPC.InputFile inputFile4 = this.d;
                TLRPC.VideoSize videoSize2 = this.e;
                if (inputFile3 == null && inputFile4 == null && videoSize2 == null) {
                    uc0 uc0Var = eb2Var.e;
                    ws5 e2 = ws5.e(fileLocation2);
                    zc0 zc0Var = eb2Var.r;
                    Object obj = eb2Var.D0;
                    if (obj == null) {
                        obj = eb2Var.x0;
                    }
                    uc0Var.n(e2, "50_50", zc0Var, obj);
                    eb2Var.c0.o(2131232057, kh6.M0(2131752171, "ChatSetNewPhoto"), true);
                    if (eb2Var.S0 == null) {
                        eb2Var.S0 = new ia9(2131623965, bm.M(50.0f), bm.M(50.0f), false, null);
                    }
                    eb2Var.c0.e.setTranslationX(-bm.M(8.0f));
                    eb2Var.c0.e.setAnimation(eb2Var.S0);
                    eb2Var.s0(true, false);
                    return;
                }
                int i = (eb2Var.C0 > 0L ? 1 : (eb2Var.C0 == 0L ? 0 : -1));
                double d2 = this.h;
                if (i != 0) {
                    TLRPC.User user = eb2Var.D0;
                    if (user != null) {
                        user.photo = new TLRPC.TL_userProfilePhoto();
                        TLRPC.UserProfilePhoto userProfilePhoto = eb2Var.D0.photo;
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
                        eb2Var.getMessagesController().j4(eb2Var.D0, true, false);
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
                    tL_photos_uploadProfilePhoto.bot = eb2Var.getMessagesController().q1(eb2Var.D0);
                    tL_photos_uploadProfilePhoto.flags |= 32;
                    eb2Var.getConnectionsManager().sendRequest(tL_photos_uploadProfilePhoto, new wa2(eb2Var, (byte) 1));
                } else {
                    eb2Var.getMessagesController().z(eb2Var.w0, null, inputFile3, inputFile4, videoSize2, d2, this.n, photoSize2.location, photoSize.location, null);
                }
                if (eb2Var.N0) {
                    try {
                        de deVar2 = eb2Var.b;
                        if (deVar2 != null && deVar2.isShowing()) {
                            eb2Var.b.dismiss();
                            eb2Var.b = null;
                        }
                    } catch (Exception e3) {
                        mf4.g(e3, true);
                    }
                    eb2Var.O0 = false;
                    eb2Var.a.performClick();
                }
                eb2Var.s0(false, true);
                return;
            case 2:
                xp2 xp2Var = (xp2) lt5Var;
                TLRPC.FileLocation fileLocation3 = photoSize2.location;
                xp2Var.H = fileLocation3;
                TLRPC.InputFile inputFile5 = this.c;
                TLRPC.InputFile inputFile6 = this.d;
                TLRPC.VideoSize videoSize3 = this.e;
                if (inputFile5 == null && inputFile6 == null && videoSize3 == null) {
                    xp2Var.x.n(ws5.e(fileLocation3), "50_50", xp2Var.F, xp2Var.J);
                    xp2Var.f0(true, false);
                } else {
                    xp2Var.getMessagesController().z(xp2Var.c, null, inputFile5, inputFile6, videoSize3, this.h, this.n, photoSize2.location, photoSize.location, null);
                    xp2Var.f0(false, true);
                }
                xp2Var.e.h3.O(true);
                return;
            case 3:
                ie5 ie5Var = (ie5) lt5Var;
                long j2 = ie5Var.e;
                xe5 xe5Var = ie5Var.f;
                k5 k5Var = xe5Var.j1;
                TLRPC.InputFile inputFile7 = this.c;
                TLRPC.InputFile inputFile8 = this.d;
                TLRPC.VideoSize videoSize4 = this.e;
                if (inputFile7 == null && inputFile8 == null && videoSize4 == null) {
                    ie5Var.c = photoSize2.location;
                    TLRPC.FileLocation fileLocation4 = photoSize.location;
                    ie5Var.b = fileLocation4;
                    ws5 e4 = ws5.e(fileLocation4);
                    ie5Var.d = e4;
                    xe5Var.h1.A(e4, ws5.e(ie5Var.c));
                    bm.Y3(xe5Var.F1);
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
                    ConnectionsManager.getInstance(k5Var.a).sendRequest(tL_photos_uploadProfilePhoto2, new zy3(ie5Var, str2, (byte) 9));
                    return;
                }
                xi7.s1(k5Var.a).z(-j2, null, inputFile7, inputFile8, videoSize4, d3, str2, photoSize2.location, photoSize.location, new k75(ie5Var, (byte) 4));
                return;
            case 4:
                ki5 ki5Var = (ki5) lt5Var;
                if (inputFile2 == null && inputFile == null && videoSize == null) {
                    TLRPC.FileLocation fileLocation5 = photoSize2.location;
                    ki5Var.E = fileLocation5;
                    ki5Var.F = photoSize.location;
                    ki5Var.d.n(ws5.e(fileLocation5), "50_50", ki5Var.r, null);
                    ki5Var.e0(true, false);
                    return;
                }
                ki5Var.G = inputFile2;
                ki5Var.H = inputFile;
                ki5Var.I = videoSize;
                ki5Var.J = str;
                ki5Var.K = d;
                if (ki5Var.M) {
                    ki5Var.getMessagesController().S(ki5Var.c.getText().toString(), ki5Var.L, null, ki5Var.Q, ki5Var.T, ki5Var.V, ki5Var.U, ki5Var.X, ki5Var);
                }
                ki5Var.e0(false, true);
                ki5Var.f.setImageDrawable(null);
                return;
            case 5:
                RectF rectF = ProfileActivity.s7;
                ((ProfileActivity) lt5Var).M2(this.c, this.d, this.e, this.h, this.n, this.b, this.f);
                return;
            default:
                ((tja) lt5Var).f0(this.c, this.d, this.e, this.h, this.n, this.b, this.f);
                return;
        }
    }

    public jj1(xp2 xp2Var, TLRPC.PhotoSize photoSize, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, double d, String str, TLRPC.PhotoSize photoSize2) {
        this.a = (byte) 2;
        this.r = xp2Var;
        this.b = photoSize;
        this.c = inputFile;
        this.d = inputFile2;
        this.e = videoSize;
        this.h = d;
        this.n = str;
        this.f = photoSize2;
    }

    public jj1(lt5 lt5Var, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, byte b) {
        this.a = b;
        this.r = lt5Var;
        this.c = inputFile;
        this.d = inputFile2;
        this.e = videoSize;
        this.h = d;
        this.n = str;
        this.b = photoSize;
        this.f = photoSize2;
    }

    public jj1(eb2 eb2Var, TLRPC.PhotoSize photoSize, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, TLRPC.PhotoSize photoSize2, double d, String str) {
        this.a = (byte) 1;
        this.r = eb2Var;
        this.b = photoSize;
        this.c = inputFile;
        this.d = inputFile2;
        this.e = videoSize;
        this.f = photoSize2;
        this.h = d;
        this.n = str;
    }
}
