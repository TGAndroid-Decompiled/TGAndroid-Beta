package defpackage;

import android.graphics.RectF;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_photos_uploadProfilePhoto;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class gl1 implements Runnable {
    public final byte a;
    public final TLRPC.PhotoSize b;
    public final TLRPC.InputFile c;
    public final TLRPC.InputFile d;
    public final TLRPC.VideoSize e;
    public final TLRPC.PhotoSize f;
    public final double h;
    public final String n;
    public final l06 r;

    public gl1(e eVar, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, String str, double d, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, byte b) {
        this.a = b;
        this.r = (l06) eVar;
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
        l06 l06Var = this.r;
        switch (b) {
            case 0:
                ll1 ll1Var = (ll1) l06Var;
                if (inputFile2 == null && inputFile == null) {
                    TLRPC.FileLocation fileLocation = photoSize2.location;
                    ll1Var.y = fileLocation;
                    ll1Var.H = photoSize.location;
                    ll1Var.e.m(xz5.e(fileLocation), "50_50", ll1Var.s, null);
                    ll1Var.p0(true, false);
                    return;
                }
                ll1Var.p0 = inputFile2;
                ll1Var.q0 = inputFile;
                ll1Var.r0 = videoSize;
                ll1Var.s0 = str;
                ll1Var.t0 = d;
                if (ll1Var.u0) {
                    ef efVar = ll1Var.y0;
                    if (efVar != null) {
                        try {
                            efVar.dismiss();
                            ll1Var.y0 = null;
                        } catch (Exception e) {
                            tk4.g(e, true);
                        }
                    }
                    ll1Var.s0(false);
                    ll1Var.v0 = false;
                    ll1Var.o0();
                }
                ll1Var.p0(false, true);
                ll1Var.h.setImageDrawable(null);
                return;
            case 1:
                jd2 jd2Var = (jd2) l06Var;
                TLRPC.FileLocation fileLocation2 = photoSize2.location;
                jd2Var.z0 = fileLocation2;
                TLRPC.InputFile inputFile3 = this.c;
                TLRPC.InputFile inputFile4 = this.d;
                TLRPC.VideoSize videoSize2 = this.e;
                if (inputFile3 == null && inputFile4 == null && videoSize2 == null) {
                    ge0 ge0Var = jd2Var.e;
                    xz5 e2 = xz5.e(fileLocation2);
                    le0 le0Var = jd2Var.r;
                    Object obj = jd2Var.H0;
                    if (obj == null) {
                        obj = jd2Var.B0;
                    }
                    ge0Var.m(e2, "50_50", le0Var, obj);
                    jd2Var.g0.o(2131232062, xo6.M0(2131752137, "ChatSetNewPhoto"), true);
                    if (jd2Var.W0 == null) {
                        jd2Var.W0 = new vj9(2131623965, cn.M(50.0f), cn.M(50.0f), false, null);
                    }
                    jd2Var.g0.e.setTranslationX(-cn.M(8.0f));
                    jd2Var.g0.e.setAnimation(jd2Var.W0);
                    jd2Var.A0(true, false);
                    return;
                }
                int i = (jd2Var.G0 > 0L ? 1 : (jd2Var.G0 == 0L ? 0 : -1));
                double d2 = this.h;
                if (i != 0) {
                    TLRPC.User user = jd2Var.H0;
                    if (user != null) {
                        user.photo = new TLRPC.TL_userProfilePhoto();
                        TLRPC.UserProfilePhoto userProfilePhoto = jd2Var.H0.photo;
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
                        jd2Var.getMessagesController().n4(jd2Var.H0, true, false);
                    }
                    TLMethod_photos_uploadProfilePhoto tLMethod_photos_uploadProfilePhoto = new TLMethod_photos_uploadProfilePhoto();
                    if (inputFile3 != null) {
                        tLMethod_photos_uploadProfilePhoto.file = inputFile3;
                        tLMethod_photos_uploadProfilePhoto.flags |= 1;
                    }
                    if (inputFile4 != null) {
                        tLMethod_photos_uploadProfilePhoto.video = inputFile4;
                        int i2 = tLMethod_photos_uploadProfilePhoto.flags;
                        tLMethod_photos_uploadProfilePhoto.video_start_ts = d2;
                        tLMethod_photos_uploadProfilePhoto.flags = i2 | 6;
                    }
                    if (videoSize2 != null) {
                        tLMethod_photos_uploadProfilePhoto.video_emoji_markup = videoSize2;
                        tLMethod_photos_uploadProfilePhoto.flags |= 16;
                    }
                    tLMethod_photos_uploadProfilePhoto.bot = jd2Var.getMessagesController().t1(jd2Var.H0);
                    tLMethod_photos_uploadProfilePhoto.flags |= 32;
                    jd2Var.getConnectionsManager().sendRequest(tLMethod_photos_uploadProfilePhoto, new bd2(jd2Var, (byte) 1));
                } else {
                    jd2Var.getMessagesController().z(jd2Var.A0, null, inputFile3, inputFile4, videoSize2, d2, this.n, photoSize2.location, photoSize.location, null);
                }
                if (jd2Var.R0) {
                    try {
                        ef efVar2 = jd2Var.b;
                        if (efVar2 != null && efVar2.isShowing()) {
                            jd2Var.b.dismiss();
                            jd2Var.b = null;
                        }
                    } catch (Exception e3) {
                        tk4.g(e3, true);
                    }
                    jd2Var.S0 = false;
                    jd2Var.a.performClick();
                }
                jd2Var.A0(false, true);
                return;
            case 2:
                qs2 qs2Var = (qs2) l06Var;
                TLRPC.FileLocation fileLocation3 = photoSize2.location;
                qs2Var.K = fileLocation3;
                TLRPC.InputFile inputFile5 = this.c;
                TLRPC.InputFile inputFile6 = this.d;
                TLRPC.VideoSize videoSize3 = this.e;
                if (inputFile5 == null && inputFile6 == null && videoSize3 == null) {
                    qs2Var.x.m(xz5.e(fileLocation3), "50_50", qs2Var.I, qs2Var.M);
                    qs2Var.m0(true, false);
                } else {
                    qs2Var.getMessagesController().z(qs2Var.c, null, inputFile5, inputFile6, videoSize3, this.h, this.n, photoSize2.location, photoSize.location, null);
                    qs2Var.m0(false, true);
                }
                qs2Var.e.j3.O(true);
                return;
            case 3:
                jl5 jl5Var = (jl5) l06Var;
                long j2 = jl5Var.e;
                yl5 yl5Var = jl5Var.f;
                k5 k5Var = yl5Var.m1;
                TLRPC.InputFile inputFile7 = this.c;
                TLRPC.InputFile inputFile8 = this.d;
                TLRPC.VideoSize videoSize4 = this.e;
                if (inputFile7 == null && inputFile8 == null && videoSize4 == null) {
                    jl5Var.c = photoSize2.location;
                    TLRPC.FileLocation fileLocation4 = photoSize.location;
                    jl5Var.b = fileLocation4;
                    xz5 e4 = xz5.e(fileLocation4);
                    jl5Var.d = e4;
                    yl5Var.k1.A(e4, xz5.e(jl5Var.c));
                    cn.Z3(yl5Var.I1);
                    return;
                }
                int i3 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                double d3 = this.h;
                String str2 = this.n;
                if (i3 > 0) {
                    TLMethod_photos_uploadProfilePhoto tLMethod_photos_uploadProfilePhoto2 = new TLMethod_photos_uploadProfilePhoto();
                    if (inputFile7 != null) {
                        tLMethod_photos_uploadProfilePhoto2.file = inputFile7;
                        tLMethod_photos_uploadProfilePhoto2.flags |= 1;
                    }
                    if (inputFile8 != null) {
                        tLMethod_photos_uploadProfilePhoto2.video = inputFile8;
                        int i4 = tLMethod_photos_uploadProfilePhoto2.flags;
                        tLMethod_photos_uploadProfilePhoto2.video_start_ts = d3;
                        tLMethod_photos_uploadProfilePhoto2.flags = i4 | 6;
                    }
                    if (videoSize4 != null) {
                        tLMethod_photos_uploadProfilePhoto2.video_emoji_markup = videoSize4;
                        tLMethod_photos_uploadProfilePhoto2.flags |= 16;
                    }
                    ConnectionsManager.getInstance(k5Var.a).sendRequest(tLMethod_photos_uploadProfilePhoto2, new q34(jl5Var, str2, (byte) 10));
                    return;
                }
                pq7.v1(k5Var.a).z(-j2, null, inputFile7, inputFile8, videoSize4, d3, str2, photoSize2.location, photoSize.location, new rb5(jl5Var, (byte) 9));
                return;
            case 4:
                jp5 jp5Var = (jp5) l06Var;
                if (inputFile2 == null && inputFile == null && videoSize == null) {
                    TLRPC.FileLocation fileLocation5 = photoSize2.location;
                    jp5Var.x = fileLocation5;
                    jp5Var.y = photoSize.location;
                    jp5Var.d.m(xz5.e(fileLocation5), "50_50", jp5Var.r, null);
                    jp5Var.l0(true, false);
                    return;
                }
                jp5Var.H = inputFile2;
                jp5Var.I = inputFile;
                jp5Var.J = videoSize;
                jp5Var.K = str;
                jp5Var.L = d;
                if (jp5Var.N) {
                    jp5Var.getMessagesController().S(jp5Var.c.getText().toString(), jp5Var.M, null, jp5Var.R, jp5Var.U, jp5Var.W, jp5Var.V, jp5Var.Y, jp5Var);
                }
                jp5Var.l0(false, true);
                jp5Var.f.setImageDrawable(null);
                return;
            case 5:
                RectF rectF = ProfileActivity.o7;
                ((ProfileActivity) l06Var).Y2(this.c, this.d, this.e, this.b, this.f, this.h, this.n);
                return;
            default:
                ((rua) l06Var).m0(this.c, this.d, this.e, this.b, this.f, this.h, this.n);
                return;
        }
    }

    public gl1(qs2 qs2Var, TLRPC.PhotoSize photoSize, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, double d, String str, TLRPC.PhotoSize photoSize2) {
        this.a = (byte) 2;
        this.r = qs2Var;
        this.b = photoSize;
        this.c = inputFile;
        this.d = inputFile2;
        this.e = videoSize;
        this.h = d;
        this.n = str;
        this.f = photoSize2;
    }

    public gl1(jl5 jl5Var, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2) {
        this.a = (byte) 3;
        this.r = jl5Var;
        this.c = inputFile;
        this.d = inputFile2;
        this.e = videoSize;
        this.h = d;
        this.n = str;
        this.b = photoSize;
        this.f = photoSize2;
    }

    public gl1(jd2 jd2Var, TLRPC.PhotoSize photoSize, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, TLRPC.PhotoSize photoSize2, double d, String str) {
        this.a = (byte) 1;
        this.r = jd2Var;
        this.b = photoSize;
        this.c = inputFile;
        this.d = inputFile2;
        this.e = videoSize;
        this.f = photoSize2;
        this.h = d;
        this.n = str;
    }

    public gl1(e eVar, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, double d, String str, byte b) {
        this.a = b;
        this.r = (l06) eVar;
        this.c = inputFile;
        this.d = inputFile2;
        this.e = videoSize;
        this.b = photoSize;
        this.f = photoSize2;
        this.h = d;
        this.n = str;
    }
}
