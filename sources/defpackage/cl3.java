package defpackage;

import android.app.Activity;
import android.graphics.Typeface;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
public final class cl3 implements sr5 {
    public final rl3 a;

    public cl3(rl3 rl3Var) {
        this.a = rl3Var;
    }

    @Override
    public final void J(float f) {
        t31 t31Var = this.a.k4;
        if (t31Var != null) {
            ((k31) t31Var.e).setProgress(f * 0.9f);
        }
    }

    @Override
    public final void P(boolean z, boolean z2) {
        stb stbVar;
        stb stbVar2;
        int i;
        rl3 rl3Var = this.a;
        t31 t31Var = rl3Var.k4;
        if (t31Var != null) {
            t31Var.b();
            rl3Var.k4 = null;
        }
        Activity parentActivity = rl3Var.getParentActivity();
        stbVar = ((e) rl3Var).resourceProvider;
        ?? o21Var = new o21(parentActivity, stbVar);
        j31 j31Var = new j31(o21Var, parentActivity);
        o21Var.b = j31Var;
        j31Var.setWillNotDraw(false);
        o21Var.addView(j31Var, tye.i(32.0f, 32.0f, 8388627, 12.0f, 8.0f, 12.0f, 8.0f));
        af0 af0Var = new af0(parentActivity);
        o21Var.c = af0Var;
        af0Var.setRoundRadius(ol.M(14.0f));
        j31Var.addView(af0Var, tye.e(28, 28, 17));
        un unVar = new un(parentActivity, false, false, false);
        o21Var.d = unVar;
        unVar.setTypeface(Typeface.SANS_SERIF);
        unVar.setTextSize(ol.M(15.0f));
        unVar.setPadding(0, ol.M(8.0f), 0, ol.M(8.0f));
        o21Var.addView(unVar, tye.i(-2.0f, 18.0f, 8388627, 56.0f, 0.0f, 8.0f, 0.0f));
        o21Var.setTextColor(o21Var.getThemedColor(xtb.yj));
        o21Var.setBackground(o21Var.getThemedColor(xtb.wj));
        if (z) {
            af0Var.setImageBitmap(rl3Var.h4.r);
        } else {
            af0Var.setImageBitmap(PhotoViewer.r0().B4.n());
        }
        Activity parentActivity2 = rl3Var.getParentActivity();
        stbVar2 = ((e) rl3Var).resourceProvider;
        r31 r31Var = new r31(stbVar2, parentActivity2, true);
        r31Var.e(pf6.M0(2131743201, null));
        r31Var.b = new bf3(this, (byte) 8);
        o21Var.setButton(r31Var);
        o21Var.getButton().setVisibility(8);
        if (z2) {
            i = 2131742336;
        } else {
            i = 2131742338;
        }
        unVar.c(pf6.M0(i, null), true, true);
        t31 b = b41.b0(rl3Var).b(o21Var, -1);
        rl3Var.k4 = b;
        b.s = false;
        b.i(false);
        t31 t31Var2 = rl3Var.k4;
        t31Var2.t = true;
        t31Var2.j();
    }

    @Override
    public final void V(final TLRPC.InputFile inputFile, final TLRPC.InputFile inputFile2, final double d, final String str, final TLRPC.PhotoSize photoSize, final TLRPC.PhotoSize photoSize2, final boolean z, final TLRPC.VideoSize videoSize) {
        ol.d3(new Runnable() {
            @Override
            public final void run() {
                a aVar;
                cl3 cl3Var = cl3.this;
                rl3 rl3Var = cl3Var.a;
                TLRPC.InputFile inputFile3 = inputFile;
                TLRPC.InputFile inputFile4 = inputFile2;
                TLRPC.VideoSize videoSize2 = videoSize;
                if (inputFile3 == null && inputFile4 == null && videoSize2 == null) {
                    rl3Var.i4 = photoSize2.location;
                    rl3Var.j4 = photoSize.location;
                } else if (rl3Var.i4 == null) {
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
                    rl3Var.getConnectionsManager().sendRequest(tL_photos_uploadProfilePhoto, new wj1(cl3Var, str, z, (byte) 2));
                }
                aVar = ((e) rl3Var).actionBar;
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
        rl3 rl3Var = this.a;
        t31 t31Var = rl3Var.k4;
        if (t31Var != null) {
            k31 k31Var = (k31) t31Var.e;
            ii8 ii8Var = new ii8();
            int[] iArr = new int[2];
            af0 af0Var = k31Var.c;
            af0 af0Var2 = k31Var.c;
            af0Var.getLocationInWindow(iArr);
            ii8Var.b = iArr[0];
            ii8Var.c = iArr[1];
            ii8Var.d = rl3Var.fragmentView;
            ImageReceiver imageReceiver = af0Var2.getImageReceiver();
            ii8Var.a = imageReceiver;
            ii8Var.e = imageReceiver.p();
            ii8Var.i = 0;
            ii8Var.h = ii8Var.a.X0;
            ii8Var.k = af0Var2.getScaleX();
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
