package defpackage;

import android.app.Activity;
import android.graphics.Typeface;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
public final class qj3 implements bq5 {
    public final gk3 a;

    public qj3(gk3 gk3Var) {
        this.a = gk3Var;
    }

    @Override
    public final void G(float f) {
        w21 w21Var = this.a.k4;
        if (w21Var != null) {
            ((n21) w21Var.e).setProgress(f * 0.9f);
        }
    }

    @Override
    public final void N(boolean z, boolean z2) {
        trb trbVar;
        trb trbVar2;
        int i;
        gk3 gk3Var = this.a;
        w21 w21Var = gk3Var.k4;
        if (w21Var != null) {
            w21Var.b();
            gk3Var.k4 = null;
        }
        Activity parentActivity = gk3Var.getParentActivity();
        trbVar = ((e) gk3Var).resourceProvider;
        ?? r11Var = new r11(parentActivity, trbVar);
        m21 m21Var = new m21(r11Var, parentActivity);
        r11Var.b = m21Var;
        m21Var.setWillNotDraw(false);
        r11Var.addView(m21Var, rwe.i(32.0f, 32.0f, 8388627, 12.0f, 8.0f, 12.0f, 8.0f));
        de0 de0Var = new de0(parentActivity);
        r11Var.c = de0Var;
        de0Var.setRoundRadius(hl.M(14.0f));
        m21Var.addView(de0Var, rwe.e(28, 28, 17));
        in inVar = new in(parentActivity, false, false, false);
        r11Var.d = inVar;
        inVar.setTypeface(Typeface.SANS_SERIF);
        inVar.setTextSize(hl.M(15.0f));
        inVar.setPadding(0, hl.M(8.0f), 0, hl.M(8.0f));
        r11Var.addView(inVar, rwe.i(-2.0f, 18.0f, 8388627, 56.0f, 0.0f, 8.0f, 0.0f));
        r11Var.setTextColor(r11Var.getThemedColor(xrb.yj));
        r11Var.setBackground(r11Var.getThemedColor(xrb.wj));
        if (z) {
            de0Var.setImageBitmap(gk3Var.h4.r);
        } else {
            de0Var.setImageBitmap(PhotoViewer.r0().B4.n());
        }
        Activity parentActivity2 = gk3Var.getParentActivity();
        trbVar2 = ((e) gk3Var).resourceProvider;
        u21 u21Var = new u21(trbVar2, parentActivity2, true);
        u21Var.e(xd6.M0(2131743207, null));
        u21Var.b = new lh3(this, (byte) 6);
        r11Var.setButton(u21Var);
        r11Var.getButton().setVisibility(8);
        if (z2) {
            i = 2131742342;
        } else {
            i = 2131742344;
        }
        inVar.c(xd6.M0(i, null), true, true);
        w21 b = e31.b0(gk3Var).b(r11Var, -1);
        gk3Var.k4 = b;
        b.s = false;
        b.i(false);
        w21 w21Var2 = gk3Var.k4;
        w21Var2.t = true;
        w21Var2.j();
    }

    @Override
    public final void T(final TLRPC.InputFile inputFile, final TLRPC.InputFile inputFile2, final double d, final String str, final TLRPC.PhotoSize photoSize, final TLRPC.PhotoSize photoSize2, final boolean z, final TLRPC.VideoSize videoSize) {
        hl.d3(new Runnable() {
            @Override
            public final void run() {
                a aVar;
                qj3 qj3Var = qj3.this;
                gk3 gk3Var = qj3Var.a;
                TLRPC.InputFile inputFile3 = inputFile;
                TLRPC.InputFile inputFile4 = inputFile2;
                TLRPC.VideoSize videoSize2 = videoSize;
                if (inputFile3 == null && inputFile4 == null && videoSize2 == null) {
                    gk3Var.i4 = photoSize2.location;
                    gk3Var.j4 = photoSize.location;
                } else if (gk3Var.i4 == null) {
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
                    gk3Var.getConnectionsManager().sendRequest(tL_photos_uploadProfilePhoto, new xi1(qj3Var, str, z, (byte) 2));
                }
                aVar = ((e) gk3Var).actionBar;
                aVar.t().requestLayout();
            }
        });
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final ng8 getCloseIntoObject() {
        gk3 gk3Var = this.a;
        w21 w21Var = gk3Var.k4;
        if (w21Var != null) {
            n21 n21Var = (n21) w21Var.e;
            ng8 ng8Var = new ng8();
            int[] iArr = new int[2];
            de0 de0Var = n21Var.c;
            de0 de0Var2 = n21Var.c;
            de0Var.getLocationInWindow(iArr);
            ng8Var.b = iArr[0];
            ng8Var.c = iArr[1];
            ng8Var.d = gk3Var.fragmentView;
            ImageReceiver imageReceiver = de0Var2.getImageReceiver();
            ng8Var.a = imageReceiver;
            ng8Var.e = imageReceiver.p();
            ng8Var.i = 0;
            ng8Var.h = ng8Var.a.X0;
            ng8Var.k = de0Var2.getScaleX();
            return ng8Var;
        }
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return null;
    }

    @Override
    public final boolean w() {
        return true;
    }

    @Override
    public final void S() {
    }
}
