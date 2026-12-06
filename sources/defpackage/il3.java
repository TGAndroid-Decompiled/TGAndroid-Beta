package defpackage;

import android.app.Activity;
import android.graphics.Typeface;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
public final class il3 implements hs5 {
    public final xl3 a;

    public il3(xl3 xl3Var) {
        this.a = xl3Var;
    }

    @Override
    public final void I(float f) {
        z31 z31Var = this.a.k4;
        if (z31Var != null) {
            ((q31) z31Var.e).setProgress(f * 0.9f);
        }
    }

    @Override
    public final void P(boolean z, boolean z2) {
        nvb nvbVar;
        nvb nvbVar2;
        int i;
        xl3 xl3Var = this.a;
        z31 z31Var = xl3Var.k4;
        if (z31Var != null) {
            z31Var.b();
            xl3Var.k4 = null;
        }
        Activity parentActivity = xl3Var.getParentActivity();
        nvbVar = ((e) xl3Var).resourceProvider;
        ?? u21Var = new u21(parentActivity, nvbVar);
        p31 p31Var = new p31(u21Var, parentActivity);
        u21Var.b = p31Var;
        p31Var.setWillNotDraw(false);
        u21Var.addView(p31Var, n0f.i(32.0f, 32.0f, 8388627, 12.0f, 8.0f, 12.0f, 8.0f));
        gf0 gf0Var = new gf0(parentActivity);
        u21Var.c = gf0Var;
        gf0Var.setRoundRadius(ul.M(14.0f));
        p31Var.addView(gf0Var, n0f.e(28, 28, 17));
        ao aoVar = new ao(parentActivity, false, false, false);
        u21Var.d = aoVar;
        aoVar.setTypeface(Typeface.SANS_SERIF);
        aoVar.setTextSize(ul.M(15.0f));
        aoVar.setPadding(0, ul.M(8.0f), 0, ul.M(8.0f));
        u21Var.addView(aoVar, n0f.i(-2.0f, 18.0f, 8388627, 56.0f, 0.0f, 8.0f, 0.0f));
        u21Var.setTextColor(u21Var.getThemedColor(svb.wj));
        u21Var.setBackground(u21Var.getThemedColor(svb.uj));
        if (z) {
            gf0Var.setImageBitmap(xl3Var.h4.r);
        } else {
            gf0Var.setImageBitmap(PhotoViewer.r0().B4.n());
        }
        Activity parentActivity2 = xl3Var.getParentActivity();
        nvbVar2 = ((e) xl3Var).resourceProvider;
        x31 x31Var = new x31(nvbVar2, parentActivity2, true);
        x31Var.e(fg6.M0(2131743157, null));
        x31Var.b = new hf3(this, (byte) 8);
        u21Var.setButton(x31Var);
        u21Var.getButton().setVisibility(8);
        if (z2) {
            i = 2131742292;
        } else {
            i = 2131742294;
        }
        aoVar.c(fg6.M0(i, null), true, true);
        z31 b = h41.b0(xl3Var).b(u21Var, -1);
        xl3Var.k4 = b;
        b.s = false;
        b.i(false);
        z31 z31Var2 = xl3Var.k4;
        z31Var2.t = true;
        z31Var2.j();
    }

    @Override
    public final void V(final TLRPC.InputFile inputFile, final TLRPC.InputFile inputFile2, final double d, final String str, final TLRPC.PhotoSize photoSize, final TLRPC.PhotoSize photoSize2, final boolean z, final TLRPC.VideoSize videoSize) {
        ul.e3(new Runnable() {
            @Override
            public final void run() {
                a aVar;
                il3 il3Var = il3.this;
                xl3 xl3Var = il3Var.a;
                TLRPC.InputFile inputFile3 = inputFile;
                TLRPC.InputFile inputFile4 = inputFile2;
                TLRPC.VideoSize videoSize2 = videoSize;
                if (inputFile3 == null && inputFile4 == null && videoSize2 == null) {
                    xl3Var.i4 = photoSize2.location;
                    xl3Var.j4 = photoSize.location;
                } else if (xl3Var.i4 == null) {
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
                    xl3Var.getConnectionsManager().sendRequest(tL_photos_uploadProfilePhoto, new ck1(il3Var, str, z, (byte) 2));
                }
                aVar = ((e) xl3Var).actionBar;
                aVar.x().requestLayout();
            }
        });
    }

    @Override
    public final boolean e() {
        return true;
    }

    @Override
    public final xj8 getCloseIntoObject() {
        xl3 xl3Var = this.a;
        z31 z31Var = xl3Var.k4;
        if (z31Var != null) {
            q31 q31Var = (q31) z31Var.e;
            xj8 xj8Var = new xj8();
            int[] iArr = new int[2];
            gf0 gf0Var = q31Var.c;
            gf0 gf0Var2 = q31Var.c;
            gf0Var.getLocationInWindow(iArr);
            xj8Var.b = iArr[0];
            xj8Var.c = iArr[1];
            xj8Var.d = xl3Var.fragmentView;
            ImageReceiver imageReceiver = gf0Var2.getImageReceiver();
            xj8Var.a = imageReceiver;
            xj8Var.e = imageReceiver.p();
            xj8Var.i = 0;
            xj8Var.h = xj8Var.a.X0;
            xj8Var.k = gf0Var2.getScaleX();
            return xj8Var;
        }
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return null;
    }

    @Override
    public final boolean y() {
        return true;
    }

    @Override
    public final void U() {
    }
}
