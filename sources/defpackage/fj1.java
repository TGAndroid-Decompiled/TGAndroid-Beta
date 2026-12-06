package defpackage;

import android.graphics.RectF;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class fj1 implements Runnable {
    public final byte a;
    public final TLRPC.PhotoSize b;
    public final TLRPC.InputFile c;
    public final TLRPC.InputFile d;
    public final TLRPC.VideoSize e;
    public final TLRPC.PhotoSize f;
    public final double h;
    public final String n;
    public final hs5 r;

    public fj1(e eVar, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, String str, double d, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, byte b) {
        this.a = b;
        this.r = (hs5) eVar;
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
        hs5 hs5Var = this.r;
        switch (b) {
            case 0:
                nj1 nj1Var = (nj1) hs5Var;
                if (inputFile2 == null && inputFile == null) {
                    TLRPC.FileLocation fileLocation = photoSize2.location;
                    nj1Var.E = fileLocation;
                    nj1Var.F = photoSize.location;
                    nj1Var.f.n(sr5.e(fileLocation), "50_50", nj1Var.w, null);
                    nj1Var.j0(true, false);
                    return;
                }
                nj1Var.n0 = inputFile2;
                nj1Var.o0 = inputFile;
                nj1Var.p0 = videoSize;
                nj1Var.q0 = str;
                nj1Var.r0 = d;
                if (nj1Var.s0) {
                    wd wdVar = nj1Var.w0;
                    if (wdVar != null) {
                        try {
                            wdVar.dismiss();
                            nj1Var.w0 = null;
                        } catch (Exception e) {
                            if4.g(e, true);
                        }
                    }
                    nj1Var.m0(false);
                    nj1Var.t0 = false;
                    nj1Var.a.performClick();
                }
                nj1Var.j0(false, true);
                nj1Var.n.setImageDrawable(null);
                return;
            case 1:
                za2 za2Var = (za2) hs5Var;
                TLRPC.FileLocation fileLocation2 = photoSize2.location;
                za2Var.v0 = fileLocation2;
                TLRPC.InputFile inputFile3 = this.c;
                TLRPC.InputFile inputFile4 = this.d;
                TLRPC.VideoSize videoSize2 = this.e;
                if (inputFile3 == null && inputFile4 == null && videoSize2 == null) {
                    pc0 pc0Var = za2Var.e;
                    sr5 e2 = sr5.e(fileLocation2);
                    uc0 uc0Var = za2Var.r;
                    Object obj = za2Var.D0;
                    if (obj == null) {
                        obj = za2Var.x0;
                    }
                    pc0Var.n(e2, "50_50", uc0Var, obj);
                    za2Var.c0.o(2131232055, fg6.M0(2131752171, "ChatSetNewPhoto"), true);
                    if (za2Var.S0 == null) {
                        za2Var.S0 = new d99(2131623965, ul.M(50.0f), ul.M(50.0f), false, null);
                    }
                    za2Var.c0.e.setTranslationX(-ul.M(8.0f));
                    za2Var.c0.e.setAnimation(za2Var.S0);
                    za2Var.s0(true, false);
                    return;
                }
                int i = (za2Var.C0 > 0L ? 1 : (za2Var.C0 == 0L ? 0 : -1));
                double d2 = this.h;
                if (i != 0) {
                    TLRPC.User user = za2Var.D0;
                    if (user != null) {
                        user.photo = new TLRPC.TL_userProfilePhoto();
                        TLRPC.UserProfilePhoto userProfilePhoto = za2Var.D0.photo;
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
                        za2Var.getMessagesController().j4(za2Var.D0, true, false);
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
                    tL_photos_uploadProfilePhoto.bot = za2Var.getMessagesController().q1(za2Var.D0);
                    tL_photos_uploadProfilePhoto.flags |= 32;
                    za2Var.getConnectionsManager().sendRequest(tL_photos_uploadProfilePhoto, new sa2(za2Var, (byte) 1));
                } else {
                    za2Var.getMessagesController().z(za2Var.w0, null, inputFile3, inputFile4, videoSize2, d2, this.n, photoSize2.location, photoSize.location, null);
                }
                if (za2Var.N0) {
                    try {
                        wd wdVar2 = za2Var.b;
                        if (wdVar2 != null && wdVar2.isShowing()) {
                            za2Var.b.dismiss();
                            za2Var.b = null;
                        }
                    } catch (Exception e3) {
                        if4.g(e3, true);
                    }
                    za2Var.O0 = false;
                    za2Var.a.performClick();
                }
                za2Var.s0(false, true);
                return;
            case 2:
                sp2 sp2Var = (sp2) hs5Var;
                TLRPC.FileLocation fileLocation3 = photoSize2.location;
                sp2Var.H = fileLocation3;
                TLRPC.InputFile inputFile5 = this.c;
                TLRPC.InputFile inputFile6 = this.d;
                TLRPC.VideoSize videoSize3 = this.e;
                if (inputFile5 == null && inputFile6 == null && videoSize3 == null) {
                    sp2Var.x.n(sr5.e(fileLocation3), "50_50", sp2Var.F, sp2Var.J);
                    sp2Var.f0(true, false);
                } else {
                    sp2Var.getMessagesController().z(sp2Var.c, null, inputFile5, inputFile6, videoSize3, this.h, this.n, photoSize2.location, photoSize.location, null);
                    sp2Var.f0(false, true);
                }
                sp2Var.e.h3.O(true);
                return;
            case 3:
                ed5 ed5Var = (ed5) hs5Var;
                long j2 = ed5Var.e;
                td5 td5Var = ed5Var.f;
                k5 k5Var = td5Var.j1;
                TLRPC.InputFile inputFile7 = this.c;
                TLRPC.InputFile inputFile8 = this.d;
                TLRPC.VideoSize videoSize4 = this.e;
                if (inputFile7 == null && inputFile8 == null && videoSize4 == null) {
                    ed5Var.c = photoSize2.location;
                    TLRPC.FileLocation fileLocation4 = photoSize.location;
                    ed5Var.b = fileLocation4;
                    sr5 e4 = sr5.e(fileLocation4);
                    ed5Var.d = e4;
                    td5Var.h1.A(e4, sr5.e(ed5Var.c));
                    ul.X3(td5Var.F1);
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
                    ConnectionsManager.getInstance(k5Var.a).sendRequest(tL_photos_uploadProfilePhoto2, new vy3(ed5Var, str2, (byte) 9));
                    return;
                }
                qh7.s1(k5Var.a).z(-j2, null, inputFile7, inputFile8, videoSize4, d3, str2, photoSize2.location, photoSize.location, new dd5(ed5Var, (byte) 0));
                return;
            case 4:
                gh5 gh5Var = (gh5) hs5Var;
                if (inputFile2 == null && inputFile == null && videoSize == null) {
                    TLRPC.FileLocation fileLocation5 = photoSize2.location;
                    gh5Var.E = fileLocation5;
                    gh5Var.F = photoSize.location;
                    gh5Var.d.n(sr5.e(fileLocation5), "50_50", gh5Var.r, null);
                    gh5Var.e0(true, false);
                    return;
                }
                gh5Var.G = inputFile2;
                gh5Var.H = inputFile;
                gh5Var.I = videoSize;
                gh5Var.J = str;
                gh5Var.K = d;
                if (gh5Var.M) {
                    gh5Var.getMessagesController().S(gh5Var.c.getText().toString(), gh5Var.L, null, gh5Var.Q, gh5Var.T, gh5Var.V, gh5Var.U, gh5Var.X, gh5Var);
                }
                gh5Var.e0(false, true);
                gh5Var.f.setImageDrawable(null);
                return;
            case 5:
                RectF rectF = ProfileActivity.s7;
                ((ProfileActivity) hs5Var).M2(this.c, this.d, this.e, this.h, this.n, this.b, this.f);
                return;
            default:
                ((yia) hs5Var).f0(this.c, this.d, this.e, this.h, this.n, this.b, this.f);
                return;
        }
    }

    public fj1(sp2 sp2Var, TLRPC.PhotoSize photoSize, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, double d, String str, TLRPC.PhotoSize photoSize2) {
        this.a = (byte) 2;
        this.r = sp2Var;
        this.b = photoSize;
        this.c = inputFile;
        this.d = inputFile2;
        this.e = videoSize;
        this.h = d;
        this.n = str;
        this.f = photoSize2;
    }

    public fj1(hs5 hs5Var, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, byte b) {
        this.a = b;
        this.r = hs5Var;
        this.c = inputFile;
        this.d = inputFile2;
        this.e = videoSize;
        this.h = d;
        this.n = str;
        this.b = photoSize;
        this.f = photoSize2;
    }

    public fj1(za2 za2Var, TLRPC.PhotoSize photoSize, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, TLRPC.PhotoSize photoSize2, double d, String str) {
        this.a = (byte) 1;
        this.r = za2Var;
        this.b = photoSize;
        this.c = inputFile;
        this.d = inputFile2;
        this.e = videoSize;
        this.f = photoSize2;
        this.h = d;
        this.n = str;
    }
}
