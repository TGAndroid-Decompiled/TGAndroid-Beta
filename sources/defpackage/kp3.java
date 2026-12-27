package defpackage;

import android.app.Activity;
import android.graphics.Typeface;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
public final class kp3 implements d06 {
    public final zp3 a;

    public kp3(zp3 zp3Var) {
        this.a = zp3Var;
    }

    @Override
    public final boolean A() {
        return true;
    }

    @Override
    public final void L(float f) {
        q51 q51Var = this.a.n4;
        if (q51Var != null) {
            ((h51) q51Var.e).setProgress(f * 0.9f);
        }
    }

    @Override
    public final void U(boolean z, boolean z2) {
        krd krdVar;
        krd krdVar2;
        int i;
        zp3 zp3Var = this.a;
        q51 q51Var = zp3Var.n4;
        if (q51Var != null) {
            q51Var.b();
            zp3Var.n4 = null;
        }
        Activity parentActivity = zp3Var.getParentActivity();
        krdVar = ((e) zp3Var).resourceProvider;
        ?? l41Var = new l41(parentActivity, krdVar);
        g51 g51Var = new g51(l41Var, parentActivity);
        l41Var.b = g51Var;
        g51Var.setWillNotDraw(false);
        l41Var.addView(g51Var, tzg.i(32.0f, 32.0f, 8388627, 12.0f, 8.0f, 12.0f, 8.0f));
        vg0 vg0Var = new vg0(parentActivity);
        l41Var.c = vg0Var;
        vg0Var.setRoundRadius(an.M(14.0f));
        g51Var.addView(vg0Var, tzg.e(28, 28, 17));
        ip ipVar = new ip(parentActivity, false, false, false);
        l41Var.d = ipVar;
        ipVar.setTypeface(Typeface.SANS_SERIF);
        ipVar.setTextSize(an.M(15.0f));
        ipVar.setPadding(0, an.M(8.0f), 0, an.M(8.0f));
        l41Var.addView(ipVar, tzg.i(-2.0f, 18.0f, 8388627, 56.0f, 0.0f, 8.0f, 0.0f));
        l41Var.setTextColor(l41Var.getThemedColor(ord.qj));
        l41Var.setBackground(l41Var.getThemedColor(ord.oj));
        if (z) {
            vg0Var.setImageBitmap(zp3Var.k4.r);
        } else {
            vg0Var.setImageBitmap(PhotoViewer.s0().E4.m());
        }
        Activity parentActivity2 = zp3Var.getParentActivity();
        krdVar2 = ((e) zp3Var).resourceProvider;
        o51 o51Var = new o51(krdVar2, parentActivity2, true);
        o51Var.e(qo6.M0(2131743009, null));
        o51Var.b = new bg3(this, (byte) 12);
        l41Var.setButton(o51Var);
        l41Var.getButton().setVisibility(8);
        if (z2) {
            i = 2131742138;
        } else {
            i = 2131742140;
        }
        ipVar.c(qo6.M0(i, null), true, true);
        q51 b = x51.b0(zp3Var).b(l41Var, -1);
        zp3Var.n4 = b;
        b.s = false;
        b.i(false);
        q51 q51Var2 = zp3Var.n4;
        q51Var2.t = true;
        q51Var2.j();
    }

    @Override
    public final void b0(final TLRPC.InputFile inputFile, final TLRPC.InputFile inputFile2, final double d, final String str, final TLRPC.PhotoSize photoSize, final TLRPC.PhotoSize photoSize2, final boolean z, final TLRPC.VideoSize videoSize) {
        an.h3(new Runnable() {
            @Override
            public final void run() {
                a aVar;
                kp3 kp3Var = kp3.this;
                zp3 zp3Var = kp3Var.a;
                TLRPC.InputFile inputFile3 = inputFile;
                TLRPC.InputFile inputFile4 = inputFile2;
                TLRPC.VideoSize videoSize2 = videoSize;
                if (inputFile3 == null && inputFile4 == null && videoSize2 == null) {
                    zp3Var.l4 = photoSize2.location;
                    zp3Var.m4 = photoSize.location;
                } else if (zp3Var.l4 == null) {
                    return;
                } else {
                    ?? tLMethod = new TLMethod();
                    if (inputFile3 != null) {
                        tLMethod.file = inputFile3;
                        tLMethod.flags |= 1;
                    }
                    if (inputFile4 != null) {
                        tLMethod.video = inputFile4;
                        int i = tLMethod.flags;
                        tLMethod.video_start_ts = d;
                        tLMethod.flags = i | 6;
                    }
                    if (videoSize2 != null) {
                        tLMethod.video_emoji_markup = videoSize2;
                        tLMethod.flags |= 16;
                    }
                    zp3Var.getConnectionsManager().sendRequest(tLMethod, new wl1(kp3Var, str, z, (byte) 2));
                }
                aVar = ((e) zp3Var).actionBar;
                aVar.y().requestLayout();
            }
        });
    }

    @Override
    public final boolean g() {
        return true;
    }

    @Override
    public final zt8 getCloseIntoObject() {
        zp3 zp3Var = this.a;
        q51 q51Var = zp3Var.n4;
        if (q51Var != null) {
            h51 h51Var = (h51) q51Var.e;
            zt8 zt8Var = new zt8();
            int[] iArr = new int[2];
            vg0 vg0Var = h51Var.c;
            vg0 vg0Var2 = h51Var.c;
            vg0Var.getLocationInWindow(iArr);
            zt8Var.b = iArr[0];
            zt8Var.c = iArr[1];
            zt8Var.d = zp3Var.fragmentView;
            ImageReceiver imageReceiver = vg0Var2.getImageReceiver();
            zt8Var.a = imageReceiver;
            zt8Var.e = imageReceiver.o();
            zt8Var.i = 0;
            zt8Var.h = zt8Var.a.a1;
            zt8Var.k = vg0Var2.getScaleX();
            return zt8Var;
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
