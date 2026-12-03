package defpackage;

import android.app.Activity;
import android.graphics.Typeface;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
public final class dl3 implements tr5 {
    public final sl3 a;

    public dl3(sl3 sl3Var) {
        this.a = sl3Var;
    }

    @Override
    public final void J(float f) {
        u31 u31Var = this.a.k4;
        if (u31Var != null) {
            ((l31) u31Var.e).setProgress(f * 0.9f);
        }
    }

    @Override
    public final void P(boolean z, boolean z2) {
        stb stbVar;
        stb stbVar2;
        int i;
        sl3 sl3Var = this.a;
        u31 u31Var = sl3Var.k4;
        if (u31Var != null) {
            u31Var.b();
            sl3Var.k4 = null;
        }
        Activity parentActivity = sl3Var.getParentActivity();
        stbVar = ((e) sl3Var).resourceProvider;
        ?? p21Var = new p21(parentActivity, stbVar);
        k31 k31Var = new k31(p21Var, parentActivity);
        p21Var.b = k31Var;
        k31Var.setWillNotDraw(false);
        p21Var.addView(k31Var, sye.i(32.0f, 32.0f, 8388627, 12.0f, 8.0f, 12.0f, 8.0f));
        bf0 bf0Var = new bf0(parentActivity);
        p21Var.c = bf0Var;
        bf0Var.setRoundRadius(pl.M(14.0f));
        k31Var.addView(bf0Var, sye.e(28, 28, 17));
        vn vnVar = new vn(parentActivity, false, false, false);
        p21Var.d = vnVar;
        vnVar.setTypeface(Typeface.SANS_SERIF);
        vnVar.setTextSize(pl.M(15.0f));
        vnVar.setPadding(0, pl.M(8.0f), 0, pl.M(8.0f));
        p21Var.addView(vnVar, sye.i(-2.0f, 18.0f, 8388627, 56.0f, 0.0f, 8.0f, 0.0f));
        p21Var.setTextColor(p21Var.getThemedColor(wtb.yj));
        p21Var.setBackground(p21Var.getThemedColor(wtb.wj));
        if (z) {
            bf0Var.setImageBitmap(sl3Var.h4.r);
        } else {
            bf0Var.setImageBitmap(PhotoViewer.r0().B4.n());
        }
        Activity parentActivity2 = sl3Var.getParentActivity();
        stbVar2 = ((e) sl3Var).resourceProvider;
        s31 s31Var = new s31(stbVar2, parentActivity2, true);
        s31Var.e(qf6.M0(2131743198, null));
        s31Var.b = new cf3(this, (byte) 8);
        p21Var.setButton(s31Var);
        p21Var.getButton().setVisibility(8);
        if (z2) {
            i = 2131742333;
        } else {
            i = 2131742335;
        }
        vnVar.c(qf6.M0(i, null), true, true);
        u31 b = c41.b0(sl3Var).b(p21Var, -1);
        sl3Var.k4 = b;
        b.s = false;
        b.i(false);
        u31 u31Var2 = sl3Var.k4;
        u31Var2.t = true;
        u31Var2.j();
    }

    @Override
    public final void V(final TLRPC.InputFile inputFile, final TLRPC.InputFile inputFile2, final double d, final String str, final TLRPC.PhotoSize photoSize, final TLRPC.PhotoSize photoSize2, final boolean z, final TLRPC.VideoSize videoSize) {
        pl.e3(new Runnable() {
            @Override
            public final void run() {
                a aVar;
                dl3 dl3Var = dl3.this;
                sl3 sl3Var = dl3Var.a;
                TLRPC.InputFile inputFile3 = inputFile;
                TLRPC.InputFile inputFile4 = inputFile2;
                TLRPC.VideoSize videoSize2 = videoSize;
                if (inputFile3 == null && inputFile4 == null && videoSize2 == null) {
                    sl3Var.i4 = photoSize2.location;
                    sl3Var.j4 = photoSize.location;
                } else if (sl3Var.i4 == null) {
                    return;
                } else {
                    TLRPC.TL_photos_uploadProfilePhoto tL_photos_uploadProfilePhoto = new TLRPC.TL_photos_uploadProfilePhoto();
                    if (inputFile3 != null) {
                        tL_photos_uploadProfilePhoto.file = inputFile3;
                        tL_photos_uploadProfilePhoto.flags |= 1;
                    }
                    if (inputFile4 != null) {
                        tL_photos_uploadProfilePhoto.video = inputFile4;
                        int i = tL_photos_uploadProfilePhoto.flags;
                        tL_photos_uploadProfilePhoto.video_start_ts = d;
                        tL_photos_uploadProfilePhoto.flags = i | 6;
                    }
                    if (videoSize2 != null) {
                        tL_photos_uploadProfilePhoto.video_emoji_markup = videoSize2;
                        tL_photos_uploadProfilePhoto.flags |= 16;
                    }
                    sl3Var.getConnectionsManager().sendRequest(tL_photos_uploadProfilePhoto, new xj1(dl3Var, str, z, (byte) 2));
                }
                aVar = ((e) sl3Var).actionBar;
                aVar.w().requestLayout();
            }
        });
    }

    @Override
    public final boolean d() {
        return true;
    }

    @Override
    public final ii8 getCloseIntoObject() {
        sl3 sl3Var = this.a;
        u31 u31Var = sl3Var.k4;
        if (u31Var != null) {
            l31 l31Var = (l31) u31Var.e;
            ii8 ii8Var = new ii8();
            int[] iArr = new int[2];
            bf0 bf0Var = l31Var.c;
            bf0 bf0Var2 = l31Var.c;
            bf0Var.getLocationInWindow(iArr);
            ii8Var.b = iArr[0];
            ii8Var.c = iArr[1];
            ii8Var.d = sl3Var.fragmentView;
            ImageReceiver imageReceiver = bf0Var2.getImageReceiver();
            ii8Var.a = imageReceiver;
            ii8Var.e = imageReceiver.p();
            ii8Var.i = 0;
            ii8Var.h = ii8Var.a.X0;
            ii8Var.k = bf0Var2.getScaleX();
            return ii8Var;
        }
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return null;
    }

    @Override
    public final boolean x() {
        return true;
    }

    @Override
    public final void U() {
    }
}
