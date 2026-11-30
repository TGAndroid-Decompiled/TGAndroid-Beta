package defpackage;

import android.app.Activity;
import android.graphics.Typeface;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
public final class oj3 implements xo5 {
    public final dk3 a;

    public oj3(dk3 dk3Var) {
        this.a = dk3Var;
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
        kqb kqbVar;
        kqb kqbVar2;
        int i;
        dk3 dk3Var = this.a;
        w21 w21Var = dk3Var.k4;
        if (w21Var != null) {
            w21Var.b();
            dk3Var.k4 = null;
        }
        Activity parentActivity = dk3Var.getParentActivity();
        kqbVar = ((e) dk3Var).resourceProvider;
        ?? r11Var = new r11(parentActivity, kqbVar);
        m21 m21Var = new m21(r11Var, parentActivity);
        r11Var.b = m21Var;
        m21Var.setWillNotDraw(false);
        r11Var.addView(m21Var, que.i(32.0f, 32.0f, 8388627, 12.0f, 8.0f, 12.0f, 8.0f));
        de0 de0Var = new de0(parentActivity);
        r11Var.c = de0Var;
        de0Var.setRoundRadius(gl.M(14.0f));
        m21Var.addView(de0Var, que.e(28, 28, 17));
        hn hnVar = new hn(parentActivity, false, false, false);
        r11Var.d = hnVar;
        hnVar.setTypeface(Typeface.SANS_SERIF);
        hnVar.setTextSize(gl.M(15.0f));
        hnVar.setPadding(0, gl.M(8.0f), 0, gl.M(8.0f));
        r11Var.addView(hnVar, que.i(-2.0f, 18.0f, 8388627, 56.0f, 0.0f, 8.0f, 0.0f));
        r11Var.setTextColor(r11Var.getThemedColor(pqb.yj));
        r11Var.setBackground(r11Var.getThemedColor(pqb.wj));
        if (z) {
            de0Var.setImageBitmap(dk3Var.h4.r);
        } else {
            de0Var.setImageBitmap(PhotoViewer.q0().B4.n());
        }
        Activity parentActivity2 = dk3Var.getParentActivity();
        kqbVar2 = ((e) dk3Var).resourceProvider;
        u21 u21Var = new u21(kqbVar2, parentActivity2, true);
        u21Var.e(sc6.M0(2131743207, null));
        u21Var.b = new ih3(this, (byte) 6);
        r11Var.setButton(u21Var);
        r11Var.getButton().setVisibility(8);
        if (z2) {
            i = 2131742415;
        } else {
            i = 2131742417;
        }
        hnVar.c(sc6.M0(i, null), true, true);
        w21 b = e31.b0(dk3Var).b(r11Var, -1);
        dk3Var.k4 = b;
        b.s = false;
        b.i(false);
        w21 w21Var2 = dk3Var.k4;
        w21Var2.t = true;
        w21Var2.j();
    }

    @Override
    public final void T(final TLRPC.InputFile inputFile, final TLRPC.InputFile inputFile2, final double d, final String str, final TLRPC.PhotoSize photoSize, final TLRPC.PhotoSize photoSize2, final boolean z, final TLRPC.VideoSize videoSize) {
        gl.d3(new Runnable() {
            @Override
            public final void run() {
                a aVar;
                oj3 oj3Var = oj3.this;
                dk3 dk3Var = oj3Var.a;
                TLRPC.InputFile inputFile3 = inputFile;
                TLRPC.InputFile inputFile4 = inputFile2;
                TLRPC.VideoSize videoSize2 = videoSize;
                if (inputFile3 == null && inputFile4 == null && videoSize2 == null) {
                    dk3Var.i4 = photoSize2.location;
                    dk3Var.j4 = photoSize.location;
                } else if (dk3Var.i4 == null) {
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
                    dk3Var.getConnectionsManager().sendRequest(tL_photos_uploadProfilePhoto, new xi1(oj3Var, str, z, (byte) 2));
                }
                aVar = ((e) dk3Var).actionBar;
                aVar.u().requestLayout();
            }
        });
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final ff8 getCloseIntoObject() {
        dk3 dk3Var = this.a;
        w21 w21Var = dk3Var.k4;
        if (w21Var != null) {
            n21 n21Var = (n21) w21Var.e;
            ff8 ff8Var = new ff8();
            int[] iArr = new int[2];
            de0 de0Var = n21Var.c;
            de0 de0Var2 = n21Var.c;
            de0Var.getLocationInWindow(iArr);
            ff8Var.b = iArr[0];
            ff8Var.c = iArr[1];
            ff8Var.d = dk3Var.fragmentView;
            ImageReceiver imageReceiver = de0Var2.getImageReceiver();
            ff8Var.a = imageReceiver;
            ff8Var.e = imageReceiver.p();
            ff8Var.i = 0;
            ff8Var.h = ff8Var.a.X0;
            ff8Var.k = de0Var2.getScaleX();
            return ff8Var;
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
    public final void S() {
    }
}
