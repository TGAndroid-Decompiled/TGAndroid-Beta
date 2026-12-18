package defpackage;

import android.app.Activity;
import android.graphics.Typeface;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
public final class mo3 implements ez5 {
    public final bp3 a;

    public mo3(bp3 bp3Var) {
        this.a = bp3Var;
    }

    @Override
    public final boolean A() {
        return true;
    }

    @Override
    public final void M(float f) {
        w41 w41Var = this.a.n4;
        if (w41Var != null) {
            ((n41) w41Var.e).setProgress(f * 0.9f);
        }
    }

    @Override
    public final void U(boolean z, boolean z2) {
        f6c f6cVar;
        f6c f6cVar2;
        int i;
        bp3 bp3Var = this.a;
        w41 w41Var = bp3Var.n4;
        if (w41Var != null) {
            w41Var.b();
            bp3Var.n4 = null;
        }
        Activity parentActivity = bp3Var.getParentActivity();
        f6cVar = ((e) bp3Var).resourceProvider;
        ?? r31Var = new r31(parentActivity, f6cVar);
        m41 m41Var = new m41(r31Var, parentActivity);
        r31Var.b = m41Var;
        m41Var.setWillNotDraw(false);
        r31Var.addView(m41Var, zdf.i(32.0f, 32.0f, 8388627, 12.0f, 8.0f, 12.0f, 8.0f));
        xf0 xf0Var = new xf0(parentActivity);
        r31Var.c = xf0Var;
        xf0Var.setRoundRadius(cm.M(14.0f));
        m41Var.addView(xf0Var, zdf.e(28, 28, 17));
        ko koVar = new ko(parentActivity, false, false, false);
        r31Var.d = koVar;
        koVar.setTypeface(Typeface.SANS_SERIF);
        koVar.setTextSize(cm.M(15.0f));
        koVar.setPadding(0, cm.M(8.0f), 0, cm.M(8.0f));
        r31Var.addView(koVar, zdf.i(-2.0f, 18.0f, 8388627, 56.0f, 0.0f, 8.0f, 0.0f));
        r31Var.setTextColor(r31Var.getThemedColor(j6c.qj));
        r31Var.setBackground(r31Var.getThemedColor(j6c.oj));
        if (z) {
            xf0Var.setImageBitmap(bp3Var.k4.r);
        } else {
            xf0Var.setImageBitmap(PhotoViewer.q0().E4.m());
        }
        Activity parentActivity2 = bp3Var.getParentActivity();
        f6cVar2 = ((e) bp3Var).resourceProvider;
        u41 u41Var = new u41(f6cVar2, parentActivity2, true);
        u41Var.e(on6.M0(2131743082, null));
        u41Var.b = new pi3(this, (byte) 9);
        r31Var.setButton(u41Var);
        r31Var.getButton().setVisibility(8);
        if (z2) {
            i = 2131742211;
        } else {
            i = 2131742213;
        }
        koVar.c(on6.M0(i, null), true, true);
        w41 b = d51.b0(bp3Var).b(r31Var, -1);
        bp3Var.n4 = b;
        b.s = false;
        b.i(false);
        w41 w41Var2 = bp3Var.n4;
        w41Var2.t = true;
        w41Var2.j();
    }

    @Override
    public final void b0(final TLRPC.InputFile inputFile, final TLRPC.InputFile inputFile2, final double d, final String str, final TLRPC.PhotoSize photoSize, final TLRPC.PhotoSize photoSize2, final boolean z, final TLRPC.VideoSize videoSize) {
        cm.f3(new Runnable() {
            @Override
            public final void run() {
                a aVar;
                mo3 mo3Var = mo3.this;
                bp3 bp3Var = mo3Var.a;
                TLRPC.InputFile inputFile3 = inputFile;
                TLRPC.InputFile inputFile4 = inputFile2;
                TLRPC.VideoSize videoSize2 = videoSize;
                if (inputFile3 == null && inputFile4 == null && videoSize2 == null) {
                    bp3Var.l4 = photoSize2.location;
                    bp3Var.m4 = photoSize.location;
                } else if (bp3Var.l4 == null) {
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
                    bp3Var.getConnectionsManager().sendRequest(tL_photos_uploadProfilePhoto, new el1(mo3Var, str, z, (byte) 2));
                }
                aVar = ((e) bp3Var).actionBar;
                aVar.w().requestLayout();
            }
        });
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final qs8 getCloseIntoObject() {
        bp3 bp3Var = this.a;
        w41 w41Var = bp3Var.n4;
        if (w41Var != null) {
            n41 n41Var = (n41) w41Var.e;
            qs8 qs8Var = new qs8();
            int[] iArr = new int[2];
            xf0 xf0Var = n41Var.c;
            xf0 xf0Var2 = n41Var.c;
            xf0Var.getLocationInWindow(iArr);
            qs8Var.b = iArr[0];
            qs8Var.c = iArr[1];
            qs8Var.d = bp3Var.fragmentView;
            ImageReceiver imageReceiver = xf0Var2.getImageReceiver();
            qs8Var.a = imageReceiver;
            qs8Var.e = imageReceiver.o();
            qs8Var.i = 0;
            qs8Var.h = qs8Var.a.a1;
            qs8Var.k = xf0Var2.getScaleX();
            return qs8Var;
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
