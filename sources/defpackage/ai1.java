package defpackage;

import android.graphics.RectF;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class ai1 implements Runnable {
    public final byte a;
    public final TLRPC.PhotoSize b;
    public final TLRPC.InputFile c;
    public final TLRPC.InputFile d;
    public final TLRPC.VideoSize e;
    public final TLRPC.PhotoSize f;
    public final double h;
    public final String n;
    public final xo5 r;

    public ai1(e eVar, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, String str, double d, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, byte b) {
        this.a = b;
        this.r = (xo5) eVar;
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
        xo5 xo5Var = this.r;
        switch (b) {
            case 0:
                ii1 ii1Var = (ii1) xo5Var;
                if (inputFile2 == null && inputFile == null) {
                    TLRPC.FileLocation fileLocation = photoSize2.location;
                    ii1Var.E = fileLocation;
                    ii1Var.F = photoSize.location;
                    ii1Var.f.n(io5.e(fileLocation), "50_50", ii1Var.w, null);
                    ii1Var.h0(true, false);
                    return;
                }
                ii1Var.n0 = inputFile2;
                ii1Var.o0 = inputFile;
                ii1Var.p0 = videoSize;
                ii1Var.q0 = str;
                ii1Var.r0 = d;
                if (ii1Var.s0) {
                    hd hdVar = ii1Var.w0;
                    if (hdVar != null) {
                        try {
                            hdVar.dismiss();
                            ii1Var.w0 = null;
                        } catch (Exception e) {
                            yc4.g(e, true);
                        }
                    }
                    ii1Var.k0(false);
                    ii1Var.t0 = false;
                    ii1Var.a.performClick();
                }
                ii1Var.h0(false, true);
                ii1Var.n.setImageDrawable(null);
                return;
            case 1:
                m92 m92Var = (m92) xo5Var;
                TLRPC.FileLocation fileLocation2 = photoSize2.location;
                m92Var.v0 = fileLocation2;
                TLRPC.InputFile inputFile3 = this.c;
                TLRPC.InputFile inputFile4 = this.d;
                TLRPC.VideoSize videoSize2 = this.e;
                if (inputFile3 == null && inputFile4 == null && videoSize2 == null) {
                    mb0 mb0Var = m92Var.e;
                    io5 e2 = io5.e(fileLocation2);
                    rb0 rb0Var = m92Var.r;
                    Object obj = m92Var.D0;
                    if (obj == null) {
                        obj = m92Var.x0;
                    }
                    mb0Var.n(e2, "50_50", rb0Var, obj);
                    m92Var.c0.o(2131232055, sc6.M0(2131752170, "ChatSetNewPhoto"), true);
                    if (m92Var.S0 == null) {
                        m92Var.S0 = new j49(2131623965, gl.M(50.0f), gl.M(50.0f), false, null);
                    }
                    m92Var.c0.e.setTranslationX(-gl.M(8.0f));
                    m92Var.c0.e.setAnimation(m92Var.S0);
                    m92Var.q0(true, false);
                    return;
                }
                int i = (m92Var.C0 > 0L ? 1 : (m92Var.C0 == 0L ? 0 : -1));
                double d2 = this.h;
                if (i != 0) {
                    TLRPC.User user = m92Var.D0;
                    if (user != null) {
                        user.photo = new TLRPC.TL_userProfilePhoto();
                        TLRPC.UserProfilePhoto userProfilePhoto = m92Var.D0.photo;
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
                        m92Var.getMessagesController().i4(m92Var.D0, true, false);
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
                    tL_photos_uploadProfilePhoto.bot = m92Var.getMessagesController().q1(m92Var.D0);
                    tL_photos_uploadProfilePhoto.flags |= 32;
                    m92Var.getConnectionsManager().sendRequest(tL_photos_uploadProfilePhoto, new f92(m92Var, (byte) 1));
                } else {
                    m92Var.getMessagesController().z(m92Var.w0, null, inputFile3, inputFile4, videoSize2, d2, this.n, photoSize2.location, photoSize.location, null);
                }
                if (m92Var.N0) {
                    try {
                        hd hdVar2 = m92Var.b;
                        if (hdVar2 != null && hdVar2.isShowing()) {
                            m92Var.b.dismiss();
                            m92Var.b = null;
                        }
                    } catch (Exception e3) {
                        yc4.g(e3, true);
                    }
                    m92Var.O0 = false;
                    m92Var.a.performClick();
                }
                m92Var.q0(false, true);
                return;
            case 2:
                go2 go2Var = (go2) xo5Var;
                TLRPC.FileLocation fileLocation3 = photoSize2.location;
                go2Var.H = fileLocation3;
                TLRPC.InputFile inputFile5 = this.c;
                TLRPC.InputFile inputFile6 = this.d;
                TLRPC.VideoSize videoSize3 = this.e;
                if (inputFile5 == null && inputFile6 == null && videoSize3 == null) {
                    go2Var.x.n(io5.e(fileLocation3), "50_50", go2Var.F, go2Var.J);
                    go2Var.d0(true, false);
                } else {
                    go2Var.getMessagesController().z(go2Var.c, null, inputFile5, inputFile6, videoSize3, this.h, this.n, photoSize2.location, photoSize.location, null);
                    go2Var.d0(false, true);
                }
                go2Var.e.g3.O(true);
                return;
            case 3:
                s95 s95Var = (s95) xo5Var;
                long j2 = s95Var.e;
                ha5 ha5Var = s95Var.f;
                k5 k5Var = ha5Var.n1;
                TLRPC.InputFile inputFile7 = this.c;
                TLRPC.InputFile inputFile8 = this.d;
                TLRPC.VideoSize videoSize4 = this.e;
                if (inputFile7 == null && inputFile8 == null && videoSize4 == null) {
                    s95Var.c = photoSize2.location;
                    TLRPC.FileLocation fileLocation4 = photoSize.location;
                    s95Var.b = fileLocation4;
                    io5 e4 = io5.e(fileLocation4);
                    s95Var.d = e4;
                    ha5Var.l1.A(e4, io5.e(s95Var.c));
                    gl.W3(ha5Var.J1);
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
                    ConnectionsManager.getInstance(k5Var.a).sendRequest(tL_photos_uploadProfilePhoto2, new vw3(s95Var, str2, (byte) 9));
                    return;
                }
                ce7.s1(k5Var.a).z(-j2, null, inputFile7, inputFile8, videoSize4, d3, str2, photoSize2.location, photoSize.location, new lm4(s95Var, (byte) 25));
                return;
            case 4:
                vd5 vd5Var = (vd5) xo5Var;
                if (inputFile2 == null && inputFile == null && videoSize == null) {
                    TLRPC.FileLocation fileLocation5 = photoSize2.location;
                    vd5Var.E = fileLocation5;
                    vd5Var.F = photoSize.location;
                    vd5Var.d.n(io5.e(fileLocation5), "50_50", vd5Var.r, null);
                    vd5Var.c0(true, false);
                    return;
                }
                vd5Var.G = inputFile2;
                vd5Var.H = inputFile;
                vd5Var.I = videoSize;
                vd5Var.J = str;
                vd5Var.K = d;
                if (vd5Var.M) {
                    vd5Var.getMessagesController().S(vd5Var.c.getText().toString(), vd5Var.L, null, vd5Var.Q, vd5Var.T, vd5Var.V, vd5Var.U, vd5Var.X, vd5Var);
                }
                vd5Var.c0(false, true);
                vd5Var.f.setImageDrawable(null);
                return;
            case 5:
                RectF rectF = ProfileActivity.Z6;
                ((ProfileActivity) xo5Var).B2(this.c, this.d, this.e, this.h, this.n, this.b, this.f);
                return;
            default:
                ((gea) xo5Var).d0(this.c, this.d, this.e, this.h, this.n, this.b, this.f);
                return;
        }
    }

    public ai1(go2 go2Var, TLRPC.PhotoSize photoSize, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, double d, String str, TLRPC.PhotoSize photoSize2) {
        this.a = (byte) 2;
        this.r = go2Var;
        this.b = photoSize;
        this.c = inputFile;
        this.d = inputFile2;
        this.e = videoSize;
        this.h = d;
        this.n = str;
        this.f = photoSize2;
    }

    public ai1(xo5 xo5Var, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, byte b) {
        this.a = b;
        this.r = xo5Var;
        this.c = inputFile;
        this.d = inputFile2;
        this.e = videoSize;
        this.h = d;
        this.n = str;
        this.b = photoSize;
        this.f = photoSize2;
    }

    public ai1(m92 m92Var, TLRPC.PhotoSize photoSize, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, TLRPC.PhotoSize photoSize2, double d, String str) {
        this.a = (byte) 1;
        this.r = m92Var;
        this.b = photoSize;
        this.c = inputFile;
        this.d = inputFile2;
        this.e = videoSize;
        this.f = photoSize2;
        this.h = d;
        this.n = str;
    }
}
