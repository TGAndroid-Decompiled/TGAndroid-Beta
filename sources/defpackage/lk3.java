package defpackage;

import android.app.Activity;
import android.graphics.Typeface;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
public final class lk3 implements tp5 {
    public final bl3 a;

    public lk3(bl3 bl3Var) {
        this.a = bl3Var;
    }

    @Override
    public final void H(float f) {
        v31 v31Var = this.a.k4;
        if (v31Var != null) {
            ((m31) v31Var.e).setProgress(f * 0.9f);
        }
    }

    @Override
    public final void O(boolean z, boolean z2) {
        wqb wqbVar;
        wqb wqbVar2;
        int i;
        bl3 bl3Var = this.a;
        v31 v31Var = bl3Var.k4;
        if (v31Var != null) {
            v31Var.b();
            bl3Var.k4 = null;
        }
        Activity parentActivity = bl3Var.getParentActivity();
        wqbVar = ((e) bl3Var).resourceProvider;
        ?? q21Var = new q21(parentActivity, wqbVar);
        l31 l31Var = new l31(q21Var, parentActivity);
        q21Var.b = l31Var;
        l31Var.setWillNotDraw(false);
        q21Var.addView(l31Var, dve.i(32.0f, 32.0f, 8388627, 12.0f, 8.0f, 12.0f, 8.0f));
        df0 df0Var = new df0(parentActivity);
        q21Var.c = df0Var;
        df0Var.setRoundRadius(hm.L(14.0f));
        l31Var.addView(df0Var, dve.e(28, 28, 17));
        jo joVar = new jo(parentActivity, false, false, false);
        q21Var.d = joVar;
        joVar.setTypeface(Typeface.SANS_SERIF);
        joVar.setTextSize(hm.L(15.0f));
        joVar.setPadding(0, hm.L(8.0f), 0, hm.L(8.0f));
        q21Var.addView(joVar, dve.i(-2.0f, 18.0f, 8388627, 56.0f, 0.0f, 8.0f, 0.0f));
        q21Var.setTextColor(q21Var.getThemedColor(brb.yj));
        q21Var.setBackground(q21Var.getThemedColor(brb.wj));
        if (z) {
            df0Var.setImageBitmap(bl3Var.h4.r);
        } else {
            df0Var.setImageBitmap(PhotoViewer.r0().B4.n());
        }
        Activity parentActivity2 = bl3Var.getParentActivity();
        wqbVar2 = ((e) bl3Var).resourceProvider;
        t31 t31Var = new t31(wqbVar2, parentActivity2, true);
        t31Var.e(nd6.M0(2131743183, null));
        t31Var.b = new ke3(this, (byte) 8);
        q21Var.setButton(t31Var);
        q21Var.getButton().setVisibility(8);
        if (z2) {
            i = 2131742391;
        } else {
            i = 2131742393;
        }
        joVar.c(nd6.M0(i, null), true, true);
        v31 b = d41.b0(bl3Var).b(q21Var, -1);
        bl3Var.k4 = b;
        b.s = false;
        b.i(false);
        v31 v31Var2 = bl3Var.k4;
        v31Var2.t = true;
        v31Var2.j();
    }

    @Override
    public final void U(final TLRPC.InputFile inputFile, final TLRPC.InputFile inputFile2, final double d, final String str, final TLRPC.PhotoSize photoSize, final TLRPC.PhotoSize photoSize2, final boolean z, final TLRPC.VideoSize videoSize) {
        hm.c3(new Runnable() {
            @Override
            public final void run() {
                a aVar;
                lk3 lk3Var = lk3.this;
                bl3 bl3Var = lk3Var.a;
                TLRPC.InputFile inputFile3 = inputFile;
                TLRPC.InputFile inputFile4 = inputFile2;
                TLRPC.VideoSize videoSize2 = videoSize;
                if (inputFile3 == null && inputFile4 == null && videoSize2 == null) {
                    bl3Var.i4 = photoSize2.location;
                    bl3Var.j4 = photoSize.location;
                } else if (bl3Var.i4 == null) {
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
                    bl3Var.getConnectionsManager().sendRequest(tL_photos_uploadProfilePhoto, new wj1(lk3Var, str, z, (byte) 2));
                }
                aVar = ((e) bl3Var).actionBar;
                aVar.u().requestLayout();
            }
        });
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final pf8 getCloseIntoObject() {
        bl3 bl3Var = this.a;
        v31 v31Var = bl3Var.k4;
        if (v31Var != null) {
            m31 m31Var = (m31) v31Var.e;
            pf8 pf8Var = new pf8();
            int[] iArr = new int[2];
            df0 df0Var = m31Var.c;
            df0 df0Var2 = m31Var.c;
            df0Var.getLocationInWindow(iArr);
            pf8Var.b = iArr[0];
            pf8Var.c = iArr[1];
            pf8Var.d = bl3Var.fragmentView;
            ImageReceiver imageReceiver = df0Var2.getImageReceiver();
            pf8Var.a = imageReceiver;
            pf8Var.e = imageReceiver.p();
            pf8Var.i = 0;
            pf8Var.h = pf8Var.a.X0;
            pf8Var.k = df0Var2.getScaleX();
            return pf8Var;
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
    public final void T() {
    }
}
