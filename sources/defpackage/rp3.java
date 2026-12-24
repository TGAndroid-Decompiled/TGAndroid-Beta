package defpackage;

import android.app.Activity;
import android.graphics.Typeface;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_photos_uploadProfilePhoto;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
public final class rp3 implements l06 {
    public final gq3 a;

    public rp3(gq3 gq3Var) {
        this.a = gq3Var;
    }

    @Override
    public final boolean C() {
        return true;
    }

    @Override
    public final void M(float f) {
        w51 w51Var = this.a.n4;
        if (w51Var != null) {
            ((n51) w51Var.e).setProgress(f * 0.9f);
        }
    }

    @Override
    public final void U(boolean z, boolean z2) {
        h8c h8cVar;
        h8c h8cVar2;
        int i;
        gq3 gq3Var = this.a;
        w51 w51Var = gq3Var.n4;
        if (w51Var != null) {
            w51Var.b();
            gq3Var.n4 = null;
        }
        Activity parentActivity = gq3Var.getParentActivity();
        h8cVar = ((e) gq3Var).resourceProvider;
        ?? r41Var = new r41(parentActivity, h8cVar);
        m51 m51Var = new m51(r41Var, parentActivity);
        r41Var.b = m51Var;
        m51Var.setWillNotDraw(false);
        r41Var.addView(m51Var, mgf.i(32.0f, 32.0f, 8388627, 12.0f, 8.0f, 12.0f, 8.0f));
        yg0 yg0Var = new yg0(parentActivity);
        r41Var.c = yg0Var;
        yg0Var.setRoundRadius(cn.M(14.0f));
        m51Var.addView(yg0Var, mgf.e(28, 28, 17));
        kp kpVar = new kp(parentActivity, false, false, false);
        r41Var.d = kpVar;
        kpVar.setTypeface(Typeface.SANS_SERIF);
        kpVar.setTextSize(cn.M(15.0f));
        kpVar.setPadding(0, cn.M(8.0f), 0, cn.M(8.0f));
        r41Var.addView(kpVar, mgf.i(-2.0f, 18.0f, 8388627, 56.0f, 0.0f, 8.0f, 0.0f));
        r41Var.setTextColor(r41Var.getThemedColor(l8c.qj));
        r41Var.setBackground(r41Var.getThemedColor(l8c.oj));
        if (z) {
            yg0Var.setImageBitmap(gq3Var.k4.r);
        } else {
            yg0Var.setImageBitmap(PhotoViewer.r0().E4.m());
        }
        Activity parentActivity2 = gq3Var.getParentActivity();
        h8cVar2 = ((e) gq3Var).resourceProvider;
        u51 u51Var = new u51(h8cVar2, parentActivity2, true);
        u51Var.e(xo6.M0(2131743006, null));
        u51Var.b = new kg3(this, (byte) 11);
        r41Var.setButton(u51Var);
        r41Var.getButton().setVisibility(8);
        if (z2) {
            i = 2131742135;
        } else {
            i = 2131742137;
        }
        kpVar.c(xo6.M0(i, null), true, true);
        w51 b = d61.b0(gq3Var).b(r41Var, -1);
        gq3Var.n4 = b;
        b.s = false;
        b.i(false);
        w51 w51Var2 = gq3Var.n4;
        w51Var2.t = true;
        w51Var2.j();
    }

    @Override
    public final void b0(final TLRPC.InputFile inputFile, final TLRPC.InputFile inputFile2, final double d, final String str, final TLRPC.PhotoSize photoSize, final TLRPC.PhotoSize photoSize2, final boolean z, final TLRPC.VideoSize videoSize) {
        cn.g3(new Runnable() {
            @Override
            public final void run() {
                a aVar;
                rp3 rp3Var = rp3.this;
                gq3 gq3Var = rp3Var.a;
                TLRPC.InputFile inputFile3 = inputFile;
                TLRPC.InputFile inputFile4 = inputFile2;
                TLRPC.VideoSize videoSize2 = videoSize;
                if (inputFile3 == null && inputFile4 == null && videoSize2 == null) {
                    gq3Var.l4 = photoSize2.location;
                    gq3Var.m4 = photoSize.location;
                } else if (gq3Var.l4 == null) {
                    return;
                } else {
                    TLMethod_photos_uploadProfilePhoto tLMethod_photos_uploadProfilePhoto = new TLMethod_photos_uploadProfilePhoto();
                    if (inputFile3 != null) {
                        tLMethod_photos_uploadProfilePhoto.file = inputFile3;
                        tLMethod_photos_uploadProfilePhoto.flags |= 1;
                    }
                    if (inputFile4 != null) {
                        tLMethod_photos_uploadProfilePhoto.video = inputFile4;
                        int i = tLMethod_photos_uploadProfilePhoto.flags;
                        tLMethod_photos_uploadProfilePhoto.video_start_ts = d;
                        tLMethod_photos_uploadProfilePhoto.flags = i | 6;
                    }
                    if (videoSize2 != null) {
                        tLMethod_photos_uploadProfilePhoto.video_emoji_markup = videoSize2;
                        tLMethod_photos_uploadProfilePhoto.flags |= 16;
                    }
                    gq3Var.getConnectionsManager().sendRequest(tLMethod_photos_uploadProfilePhoto, new cm1(rp3Var, str, z, (byte) 2));
                }
                aVar = ((e) gq3Var).actionBar;
                aVar.y().requestLayout();
            }
        });
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final du8 getCloseIntoObject() {
        gq3 gq3Var = this.a;
        w51 w51Var = gq3Var.n4;
        if (w51Var != null) {
            n51 n51Var = (n51) w51Var.e;
            du8 du8Var = new du8();
            int[] iArr = new int[2];
            yg0 yg0Var = n51Var.c;
            yg0 yg0Var2 = n51Var.c;
            yg0Var.getLocationInWindow(iArr);
            du8Var.b = iArr[0];
            du8Var.c = iArr[1];
            du8Var.d = gq3Var.fragmentView;
            ImageReceiver imageReceiver = yg0Var2.getImageReceiver();
            du8Var.a = imageReceiver;
            du8Var.e = imageReceiver.o();
            du8Var.i = 0;
            du8Var.h = du8Var.a.a1;
            du8Var.k = yg0Var2.getScaleX();
            return du8Var;
        }
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return null;
    }

    @Override
    public final void a0() {
    }
}
