package defpackage;

import android.app.Activity;
import android.graphics.Typeface;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_photos_uploadProfilePhoto;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
public final class pp3 implements h06 {
    public final eq3 a;

    public pp3(eq3 eq3Var) {
        this.a = eq3Var;
    }

    @Override
    public final boolean C() {
        return true;
    }

    @Override
    public final void M(float f) {
        u51 u51Var = this.a.n4;
        if (u51Var != null) {
            ((l51) u51Var.e).setProgress(f * 0.9f);
        }
    }

    @Override
    public final void U(boolean z, boolean z2) {
        z6c z6cVar;
        z6c z6cVar2;
        int i;
        eq3 eq3Var = this.a;
        u51 u51Var = eq3Var.n4;
        if (u51Var != null) {
            u51Var.b();
            eq3Var.n4 = null;
        }
        Activity parentActivity = eq3Var.getParentActivity();
        z6cVar = ((e) eq3Var).resourceProvider;
        ?? p41Var = new p41(parentActivity, z6cVar);
        k51 k51Var = new k51(p41Var, parentActivity);
        p41Var.b = k51Var;
        k51Var.setWillNotDraw(false);
        p41Var.addView(k51Var, eff.i(32.0f, 32.0f, 8388627, 12.0f, 8.0f, 12.0f, 8.0f));
        yg0 yg0Var = new yg0(parentActivity);
        p41Var.c = yg0Var;
        yg0Var.setRoundRadius(cn.M(14.0f));
        k51Var.addView(yg0Var, eff.e(28, 28, 17));
        kp kpVar = new kp(parentActivity, false, false, false);
        p41Var.d = kpVar;
        kpVar.setTypeface(Typeface.SANS_SERIF);
        kpVar.setTextSize(cn.M(15.0f));
        kpVar.setPadding(0, cn.M(8.0f), 0, cn.M(8.0f));
        p41Var.addView(kpVar, eff.i(-2.0f, 18.0f, 8388627, 56.0f, 0.0f, 8.0f, 0.0f));
        p41Var.setTextColor(p41Var.getThemedColor(d7c.qj));
        p41Var.setBackground(p41Var.getThemedColor(d7c.oj));
        if (z) {
            yg0Var.setImageBitmap(eq3Var.k4.r);
        } else {
            yg0Var.setImageBitmap(PhotoViewer.r0().E4.m());
        }
        Activity parentActivity2 = eq3Var.getParentActivity();
        z6cVar2 = ((e) eq3Var).resourceProvider;
        s51 s51Var = new s51(z6cVar2, parentActivity2, true);
        s51Var.e(uo6.M0(2131743009, null));
        s51Var.b = new hg3(this, (byte) 12);
        p41Var.setButton(s51Var);
        p41Var.getButton().setVisibility(8);
        if (z2) {
            i = 2131742138;
        } else {
            i = 2131742140;
        }
        kpVar.c(uo6.M0(i, null), true, true);
        u51 b = b61.b0(eq3Var).b(p41Var, -1);
        eq3Var.n4 = b;
        b.s = false;
        b.i(false);
        u51 u51Var2 = eq3Var.n4;
        u51Var2.t = true;
        u51Var2.j();
    }

    @Override
    public final void b0(final TLRPC.InputFile inputFile, final TLRPC.InputFile inputFile2, final double d, final String str, final TLRPC.PhotoSize photoSize, final TLRPC.PhotoSize photoSize2, final boolean z, final TLRPC.VideoSize videoSize) {
        cn.g3(new Runnable() {
            @Override
            public final void run() {
                a aVar;
                pp3 pp3Var = pp3.this;
                eq3 eq3Var = pp3Var.a;
                TLRPC.InputFile inputFile3 = inputFile;
                TLRPC.InputFile inputFile4 = inputFile2;
                TLRPC.VideoSize videoSize2 = videoSize;
                if (inputFile3 == null && inputFile4 == null && videoSize2 == null) {
                    eq3Var.l4 = photoSize2.location;
                    eq3Var.m4 = photoSize.location;
                } else if (eq3Var.l4 == null) {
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
                    eq3Var.getConnectionsManager().sendRequest(tLMethod_photos_uploadProfilePhoto, new am1(pp3Var, str, z, (byte) 2));
                }
                aVar = ((e) eq3Var).actionBar;
                aVar.z().requestLayout();
            }
        });
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final dt8 getCloseIntoObject() {
        eq3 eq3Var = this.a;
        u51 u51Var = eq3Var.n4;
        if (u51Var != null) {
            l51 l51Var = (l51) u51Var.e;
            dt8 dt8Var = new dt8();
            int[] iArr = new int[2];
            yg0 yg0Var = l51Var.c;
            yg0 yg0Var2 = l51Var.c;
            yg0Var.getLocationInWindow(iArr);
            dt8Var.b = iArr[0];
            dt8Var.c = iArr[1];
            dt8Var.d = eq3Var.fragmentView;
            ImageReceiver imageReceiver = yg0Var2.getImageReceiver();
            dt8Var.a = imageReceiver;
            dt8Var.e = imageReceiver.o();
            dt8Var.i = 0;
            dt8Var.h = dt8Var.a.a1;
            dt8Var.k = yg0Var2.getScaleX();
            return dt8Var;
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
