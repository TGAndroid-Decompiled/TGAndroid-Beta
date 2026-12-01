package defpackage;

import android.graphics.RectF;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class mi1 implements Runnable {
    public final byte a;
    public final TLRPC.PhotoSize b;
    public final TLRPC.InputFile c;
    public final TLRPC.InputFile d;
    public final TLRPC.VideoSize e;
    public final TLRPC.PhotoSize f;
    public final double h;
    public final String n;
    public final yq5 r;

    public mi1(e eVar, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, String str, double d, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, byte b) {
        this.a = b;
        this.r = (yq5) eVar;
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
        yq5 yq5Var = this.r;
        switch (b) {
            case 0:
                ui1 ui1Var = (ui1) yq5Var;
                if (inputFile2 == null && inputFile == null) {
                    TLRPC.FileLocation fileLocation = photoSize2.location;
                    ui1Var.E = fileLocation;
                    ui1Var.F = photoSize.location;
                    ui1Var.f.n(jq5.e(fileLocation), "50_50", ui1Var.w, null);
                    ui1Var.i0(true, false);
                    return;
                }
                ui1Var.n0 = inputFile2;
                ui1Var.o0 = inputFile;
                ui1Var.p0 = videoSize;
                ui1Var.q0 = str;
                ui1Var.r0 = d;
                if (ui1Var.s0) {
                    hd hdVar = ui1Var.w0;
                    if (hdVar != null) {
                        try {
                            hdVar.dismiss();
                            ui1Var.w0 = null;
                        } catch (Exception e) {
                            ae4.g(e, true);
                        }
                    }
                    ui1Var.l0(false);
                    ui1Var.t0 = false;
                    ui1Var.a.performClick();
                }
                ui1Var.i0(false, true);
                ui1Var.n.setImageDrawable(null);
                return;
            case 1:
                ha2 ha2Var = (ha2) yq5Var;
                TLRPC.FileLocation fileLocation2 = photoSize2.location;
                ha2Var.v0 = fileLocation2;
                TLRPC.InputFile inputFile3 = this.c;
                TLRPC.InputFile inputFile4 = this.d;
                TLRPC.VideoSize videoSize2 = this.e;
                if (inputFile3 == null && inputFile4 == null && videoSize2 == null) {
                    wb0 wb0Var = ha2Var.e;
                    jq5 e2 = jq5.e(fileLocation2);
                    bc0 bc0Var = ha2Var.r;
                    Object obj = ha2Var.D0;
                    if (obj == null) {
                        obj = ha2Var.x0;
                    }
                    wb0Var.n(e2, "50_50", bc0Var, obj);
                    ha2Var.c0.o(2131232055, ve6.M0(2131752170, "ChatSetNewPhoto"), true);
                    if (ha2Var.S0 == null) {
                        ha2Var.S0 = new r69(2131623965, gl.M(50.0f), gl.M(50.0f), false, null);
                    }
                    ha2Var.c0.e.setTranslationX(-gl.M(8.0f));
                    ha2Var.c0.e.setAnimation(ha2Var.S0);
                    ha2Var.r0(true, false);
                    return;
                }
                int i = (ha2Var.C0 > 0L ? 1 : (ha2Var.C0 == 0L ? 0 : -1));
                double d2 = this.h;
                if (i != 0) {
                    TLRPC.User user = ha2Var.D0;
                    if (user != null) {
                        user.photo = new TLRPC.TL_userProfilePhoto();
                        TLRPC.UserProfilePhoto userProfilePhoto = ha2Var.D0.photo;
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
                        ha2Var.getMessagesController().i4(ha2Var.D0, true, false);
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
                    tL_photos_uploadProfilePhoto.bot = ha2Var.getMessagesController().q1(ha2Var.D0);
                    tL_photos_uploadProfilePhoto.flags |= 32;
                    ha2Var.getConnectionsManager().sendRequest(tL_photos_uploadProfilePhoto, new aa2(ha2Var, (byte) 1));
                } else {
                    ha2Var.getMessagesController().z(ha2Var.w0, null, inputFile3, inputFile4, videoSize2, d2, this.n, photoSize2.location, photoSize.location, null);
                }
                if (ha2Var.N0) {
                    try {
                        hd hdVar2 = ha2Var.b;
                        if (hdVar2 != null && hdVar2.isShowing()) {
                            ha2Var.b.dismiss();
                            ha2Var.b = null;
                        }
                    } catch (Exception e3) {
                        ae4.g(e3, true);
                    }
                    ha2Var.O0 = false;
                    ha2Var.a.performClick();
                }
                ha2Var.r0(false, true);
                return;
            case 2:
                ap2 ap2Var = (ap2) yq5Var;
                TLRPC.FileLocation fileLocation3 = photoSize2.location;
                ap2Var.H = fileLocation3;
                TLRPC.InputFile inputFile5 = this.c;
                TLRPC.InputFile inputFile6 = this.d;
                TLRPC.VideoSize videoSize3 = this.e;
                if (inputFile5 == null && inputFile6 == null && videoSize3 == null) {
                    ap2Var.x.n(jq5.e(fileLocation3), "50_50", ap2Var.F, ap2Var.J);
                    ap2Var.e0(true, false);
                } else {
                    ap2Var.getMessagesController().z(ap2Var.c, null, inputFile5, inputFile6, videoSize3, this.h, this.n, photoSize2.location, photoSize.location, null);
                    ap2Var.e0(false, true);
                }
                ap2Var.e.g3.O(true);
                return;
            case 3:
                ub5 ub5Var = (ub5) yq5Var;
                long j2 = ub5Var.e;
                jc5 jc5Var = ub5Var.f;
                k5 k5Var = jc5Var.j1;
                TLRPC.InputFile inputFile7 = this.c;
                TLRPC.InputFile inputFile8 = this.d;
                TLRPC.VideoSize videoSize4 = this.e;
                if (inputFile7 == null && inputFile8 == null && videoSize4 == null) {
                    ub5Var.c = photoSize2.location;
                    TLRPC.FileLocation fileLocation4 = photoSize.location;
                    ub5Var.b = fileLocation4;
                    jq5 e4 = jq5.e(fileLocation4);
                    ub5Var.d = e4;
                    jc5Var.h1.A(e4, jq5.e(ub5Var.c));
                    gl.W3(jc5Var.F1);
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
                    ConnectionsManager.getInstance(k5Var.a).sendRequest(tL_photos_uploadProfilePhoto2, new wx3(ub5Var, str2, (byte) 9));
                    return;
                }
                fg7.s1(k5Var.a).z(-j2, null, inputFile7, inputFile8, videoSize4, d3, str2, photoSize2.location, photoSize.location, new ql4(ub5Var, (byte) 28));
                return;
            case 4:
                yf5 yf5Var = (yf5) yq5Var;
                if (inputFile2 == null && inputFile == null && videoSize == null) {
                    TLRPC.FileLocation fileLocation5 = photoSize2.location;
                    yf5Var.E = fileLocation5;
                    yf5Var.F = photoSize.location;
                    yf5Var.d.n(jq5.e(fileLocation5), "50_50", yf5Var.r, null);
                    yf5Var.d0(true, false);
                    return;
                }
                yf5Var.G = inputFile2;
                yf5Var.H = inputFile;
                yf5Var.I = videoSize;
                yf5Var.J = str;
                yf5Var.K = d;
                if (yf5Var.M) {
                    yf5Var.getMessagesController().S(yf5Var.c.getText().toString(), yf5Var.L, null, yf5Var.Q, yf5Var.T, yf5Var.V, yf5Var.U, yf5Var.X, yf5Var);
                }
                yf5Var.d0(false, true);
                yf5Var.f.setImageDrawable(null);
                return;
            case 5:
                RectF rectF = ProfileActivity.Z6;
                ((ProfileActivity) yq5Var).B2(this.c, this.d, this.e, this.h, this.n, this.b, this.f);
                return;
            default:
                ((qga) yq5Var).e0(this.c, this.d, this.e, this.h, this.n, this.b, this.f);
                return;
        }
    }

    public mi1(ap2 ap2Var, TLRPC.PhotoSize photoSize, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, double d, String str, TLRPC.PhotoSize photoSize2) {
        this.a = (byte) 2;
        this.r = ap2Var;
        this.b = photoSize;
        this.c = inputFile;
        this.d = inputFile2;
        this.e = videoSize;
        this.h = d;
        this.n = str;
        this.f = photoSize2;
    }

    public mi1(yq5 yq5Var, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, byte b) {
        this.a = b;
        this.r = yq5Var;
        this.c = inputFile;
        this.d = inputFile2;
        this.e = videoSize;
        this.h = d;
        this.n = str;
        this.b = photoSize;
        this.f = photoSize2;
    }

    public mi1(ha2 ha2Var, TLRPC.PhotoSize photoSize, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, TLRPC.PhotoSize photoSize2, double d, String str) {
        this.a = (byte) 1;
        this.r = ha2Var;
        this.b = photoSize;
        this.c = inputFile;
        this.d = inputFile2;
        this.e = videoSize;
        this.f = photoSize2;
        this.h = d;
        this.n = str;
    }
}
