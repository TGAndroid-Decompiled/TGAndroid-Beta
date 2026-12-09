package defpackage;

import android.app.Activity;
import android.graphics.Typeface;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
public final class ml3 implements lt5 {
    public final bm3 a;

    public ml3(bm3 bm3Var) {
        this.a = bm3Var;
    }

    @Override
    public final void J(float f) {
        e41 e41Var = this.a.k4;
        if (e41Var != null) {
            ((v31) e41Var.e).setProgress(f * 0.9f);
        }
    }

    @Override
    public final void P(boolean z, boolean z2) {
        iwb iwbVar;
        iwb iwbVar2;
        int i;
        bm3 bm3Var = this.a;
        e41 e41Var = bm3Var.k4;
        if (e41Var != null) {
            e41Var.b();
            bm3Var.k4 = null;
        }
        Activity parentActivity = bm3Var.getParentActivity();
        iwbVar = ((e) bm3Var).resourceProvider;
        ?? z21Var = new z21(parentActivity, iwbVar);
        u31 u31Var = new u31(z21Var, parentActivity);
        z21Var.b = u31Var;
        u31Var.setWillNotDraw(false);
        z21Var.addView(u31Var, k1f.i(32.0f, 32.0f, 8388627, 12.0f, 8.0f, 12.0f, 8.0f));
        lf0 lf0Var = new lf0(parentActivity);
        z21Var.c = lf0Var;
        lf0Var.setRoundRadius(bm.M(14.0f));
        u31Var.addView(lf0Var, k1f.e(28, 28, 17));
        io ioVar = new io(parentActivity, false, false, false);
        z21Var.d = ioVar;
        ioVar.setTypeface(Typeface.SANS_SERIF);
        ioVar.setTextSize(bm.M(15.0f));
        ioVar.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
        z21Var.addView(ioVar, k1f.i(-2.0f, 18.0f, 8388627, 56.0f, 0.0f, 8.0f, 0.0f));
        z21Var.setTextColor(z21Var.getThemedColor(nwb.wj));
        z21Var.setBackground(z21Var.getThemedColor(nwb.uj));
        if (z) {
            lf0Var.setImageBitmap(bm3Var.h4.r);
        } else {
            lf0Var.setImageBitmap(PhotoViewer.r0().B4.n());
        }
        Activity parentActivity2 = bm3Var.getParentActivity();
        iwbVar2 = ((e) bm3Var).resourceProvider;
        c41 c41Var = new c41(iwbVar2, parentActivity2, true);
        c41Var.e(kh6.M0(2131743148, null));
        c41Var.b = new ed3(this, (byte) 10);
        z21Var.setButton(c41Var);
        z21Var.getButton().setVisibility(8);
        if (z2) {
            i = 2131742283;
        } else {
            i = 2131742285;
        }
        ioVar.c(kh6.M0(i, null), true, true);
        e41 b = m41.b0(bm3Var).b(z21Var, -1);
        bm3Var.k4 = b;
        b.s = false;
        b.i(false);
        e41 e41Var2 = bm3Var.k4;
        e41Var2.t = true;
        e41Var2.j();
    }

    @Override
    public final void V(final TLRPC.InputFile inputFile, final TLRPC.InputFile inputFile2, final double d, final String str, final TLRPC.PhotoSize photoSize, final TLRPC.PhotoSize photoSize2, final boolean z, final TLRPC.VideoSize videoSize) {
        bm.f3(new Runnable() {
            @Override
            public final void run() {
                a aVar;
                ml3 ml3Var = ml3.this;
                bm3 bm3Var = ml3Var.a;
                TLRPC.InputFile inputFile3 = inputFile;
                TLRPC.InputFile inputFile4 = inputFile2;
                TLRPC.VideoSize videoSize2 = videoSize;
                if (inputFile3 == null && inputFile4 == null && videoSize2 == null) {
                    bm3Var.i4 = photoSize2.location;
                    bm3Var.j4 = photoSize.location;
                } else if (bm3Var.i4 == null) {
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
                    bm3Var.getConnectionsManager().sendRequest(tL_photos_uploadProfilePhoto, new ik1(ml3Var, str, z, (byte) 2));
                }
                aVar = ((e) bm3Var).actionBar;
                aVar.x().requestLayout();
            }
        });
    }

    @Override
    public final boolean e() {
        return true;
    }

    @Override
    public final el8 getCloseIntoObject() {
        bm3 bm3Var = this.a;
        e41 e41Var = bm3Var.k4;
        if (e41Var != null) {
            v31 v31Var = (v31) e41Var.e;
            el8 el8Var = new el8();
            int[] iArr = new int[2];
            lf0 lf0Var = v31Var.c;
            lf0 lf0Var2 = v31Var.c;
            lf0Var.getLocationInWindow(iArr);
            el8Var.b = iArr[0];
            el8Var.c = iArr[1];
            el8Var.d = bm3Var.fragmentView;
            ImageReceiver imageReceiver = lf0Var2.getImageReceiver();
            el8Var.a = imageReceiver;
            el8Var.e = imageReceiver.p();
            el8Var.i = 0;
            el8Var.h = el8Var.a.X0;
            el8Var.k = lf0Var2.getScaleX();
            return el8Var;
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
