package defpackage;

import android.app.Activity;
import android.graphics.Typeface;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
public final class jk3 implements xq5 {
    public final yk3 a;

    public jk3(yk3 yk3Var) {
        this.a = yk3Var;
    }

    @Override
    public final void I(float f) {
        h31 h31Var = this.a.k4;
        if (h31Var != null) {
            ((y21) h31Var.e).setProgress(f * 0.9f);
        }
    }

    @Override
    public final void P(boolean z, boolean z2) {
        atb atbVar;
        atb atbVar2;
        int i;
        yk3 yk3Var = this.a;
        h31 h31Var = yk3Var.k4;
        if (h31Var != null) {
            h31Var.b();
            yk3Var.k4 = null;
        }
        Activity parentActivity = yk3Var.getParentActivity();
        atbVar = ((e) yk3Var).resourceProvider;
        ?? c21Var = new c21(parentActivity, atbVar);
        x21 x21Var = new x21(c21Var, parentActivity);
        c21Var.b = x21Var;
        x21Var.setWillNotDraw(false);
        c21Var.addView(x21Var, vxe.i(32.0f, 32.0f, 8388627, 12.0f, 8.0f, 12.0f, 8.0f));
        ne0 ne0Var = new ne0(parentActivity);
        c21Var.c = ne0Var;
        ne0Var.setRoundRadius(gl.M(14.0f));
        x21Var.addView(ne0Var, vxe.e(28, 28, 17));
        hn hnVar = new hn(parentActivity, false, false, false);
        c21Var.d = hnVar;
        hnVar.setTypeface(Typeface.SANS_SERIF);
        hnVar.setTextSize(gl.M(15.0f));
        hnVar.setPadding(0, gl.M(8.0f), 0, gl.M(8.0f));
        c21Var.addView(hnVar, vxe.i(-2.0f, 18.0f, 8388627, 56.0f, 0.0f, 8.0f, 0.0f));
        c21Var.setTextColor(c21Var.getThemedColor(etb.yj));
        c21Var.setBackground(c21Var.getThemedColor(etb.wj));
        if (z) {
            ne0Var.setImageBitmap(yk3Var.h4.r);
        } else {
            ne0Var.setImageBitmap(PhotoViewer.r0().B4.n());
        }
        Activity parentActivity2 = yk3Var.getParentActivity();
        atbVar2 = ((e) yk3Var).resourceProvider;
        f31 f31Var = new f31(atbVar2, parentActivity2, true);
        f31Var.e(ue6.M0(2131743202, null));
        f31Var.b = new ie3(this, (byte) 8);
        c21Var.setButton(f31Var);
        c21Var.getButton().setVisibility(8);
        if (z2) {
            i = 2131742337;
        } else {
            i = 2131742339;
        }
        hnVar.c(ue6.M0(i, null), true, true);
        h31 b = p31.b0(yk3Var).b(c21Var, -1);
        yk3Var.k4 = b;
        b.s = false;
        b.i(false);
        h31 h31Var2 = yk3Var.k4;
        h31Var2.t = true;
        h31Var2.j();
    }

    @Override
    public final void V(final TLRPC.InputFile inputFile, final TLRPC.InputFile inputFile2, final double d, final String str, final TLRPC.PhotoSize photoSize, final TLRPC.PhotoSize photoSize2, final boolean z, final TLRPC.VideoSize videoSize) {
        gl.d3(new Runnable() {
            @Override
            public final void run() {
                a aVar;
                jk3 jk3Var = jk3.this;
                yk3 yk3Var = jk3Var.a;
                TLRPC.InputFile inputFile3 = inputFile;
                TLRPC.InputFile inputFile4 = inputFile2;
                TLRPC.VideoSize videoSize2 = videoSize;
                if (inputFile3 == null && inputFile4 == null && videoSize2 == null) {
                    yk3Var.i4 = photoSize2.location;
                    yk3Var.j4 = photoSize.location;
                } else if (yk3Var.i4 == null) {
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
                    yk3Var.getConnectionsManager().sendRequest(tL_photos_uploadProfilePhoto, new jj1(jk3Var, str, z, (byte) 2));
                }
                aVar = ((e) yk3Var).actionBar;
                aVar.x().requestLayout();
            }
        });
    }

    @Override
    public final boolean d() {
        return true;
    }

    @Override
    public final sh8 getCloseIntoObject() {
        yk3 yk3Var = this.a;
        h31 h31Var = yk3Var.k4;
        if (h31Var != null) {
            y21 y21Var = (y21) h31Var.e;
            sh8 sh8Var = new sh8();
            int[] iArr = new int[2];
            ne0 ne0Var = y21Var.c;
            ne0 ne0Var2 = y21Var.c;
            ne0Var.getLocationInWindow(iArr);
            sh8Var.b = iArr[0];
            sh8Var.c = iArr[1];
            sh8Var.d = yk3Var.fragmentView;
            ImageReceiver imageReceiver = ne0Var2.getImageReceiver();
            sh8Var.a = imageReceiver;
            sh8Var.e = imageReceiver.p();
            sh8Var.i = 0;
            sh8Var.h = sh8Var.a.X0;
            sh8Var.k = ne0Var2.getScaleX();
            return sh8Var;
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
