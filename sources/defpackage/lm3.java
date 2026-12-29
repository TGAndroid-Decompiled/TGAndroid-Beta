package defpackage;

import android.app.Activity;
import android.graphics.Typeface;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
public final class lm3 implements pu5 {
    public final an3 a;

    public lm3(an3 an3Var) {
        this.a = an3Var;
    }

    @Override
    public final boolean B() {
        return true;
    }

    @Override
    public final void N(float f) {
        o41 o41Var = this.a.n4;
        if (o41Var != null) {
            ((f41) o41Var.e).setProgress(f * 0.9f);
        }
    }

    @Override
    public final void W(boolean z, boolean z2) {
        ule uleVar;
        ule uleVar2;
        int i;
        an3 an3Var = this.a;
        o41 o41Var = an3Var.n4;
        if (o41Var != null) {
            o41Var.b();
            an3Var.n4 = null;
        }
        Activity parentActivity = an3Var.getParentActivity();
        uleVar = ((e) an3Var).resourceProvider;
        ?? k31Var = new k31(parentActivity, uleVar);
        e41 e41Var = new e41(k31Var, parentActivity);
        k31Var.b = e41Var;
        e41Var.setWillNotDraw(false);
        k31Var.addView(e41Var, euh.i(32.0f, 32.0f, 8388627, 12.0f, 8.0f, 12.0f, 8.0f));
        cg0 cg0Var = new cg0(parentActivity);
        k31Var.c = cg0Var;
        cg0Var.setRoundRadius(nm.M(14.0f));
        e41Var.addView(cg0Var, euh.e(28, 28, 17));
        vo voVar = new vo(parentActivity, false, false, false);
        k31Var.d = voVar;
        voVar.setTypeface(Typeface.SANS_SERIF);
        voVar.setTextSize(nm.M(15.0f));
        voVar.setPadding(0, nm.M(8.0f), 0, nm.M(8.0f));
        k31Var.addView(voVar, euh.i(-2.0f, 18.0f, 8388627, 56.0f, 0.0f, 8.0f, 0.0f));
        k31Var.setTextColor(k31Var.getThemedColor(yle.qj));
        k31Var.setBackground(k31Var.getThemedColor(yle.oj));
        if (z) {
            cg0Var.setImageBitmap(an3Var.k4.r);
        } else {
            cg0Var.setImageBitmap(PhotoViewer.s0().E4.m());
        }
        Activity parentActivity2 = an3Var.getParentActivity();
        uleVar2 = ((e) an3Var).resourceProvider;
        m41 m41Var = new m41(uleVar2, parentActivity2, true);
        m41Var.e(fj6.M0(2131742974, null));
        m41Var.b = new fd3(this, (byte) 12);
        k31Var.setButton(m41Var);
        k31Var.getButton().setVisibility(8);
        if (z2) {
            i = 2131742103;
        } else {
            i = 2131742105;
        }
        voVar.c(fj6.M0(i, null), true, true);
        o41 b = v41.b0(an3Var).b(k31Var, -1);
        an3Var.n4 = b;
        b.s = false;
        b.i(false);
        o41 o41Var2 = an3Var.n4;
        o41Var2.t = true;
        o41Var2.j();
    }

    @Override
    public final boolean d() {
        return true;
    }

    @Override
    public final gn8 getCloseIntoObject() {
        an3 an3Var = this.a;
        o41 o41Var = an3Var.n4;
        if (o41Var != null) {
            f41 f41Var = (f41) o41Var.e;
            gn8 gn8Var = new gn8();
            int[] iArr = new int[2];
            cg0 cg0Var = f41Var.c;
            cg0 cg0Var2 = f41Var.c;
            cg0Var.getLocationInWindow(iArr);
            gn8Var.b = iArr[0];
            gn8Var.c = iArr[1];
            gn8Var.d = an3Var.fragmentView;
            ImageReceiver imageReceiver = cg0Var2.getImageReceiver();
            gn8Var.a = imageReceiver;
            gn8Var.e = imageReceiver.o();
            gn8Var.i = 0;
            gn8Var.h = gn8Var.a.a1;
            gn8Var.k = cg0Var2.getScaleX();
            return gn8Var;
        }
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return null;
    }

    @Override
    public final void p(final g6c g6cVar, final g6c g6cVar2, final double d, final String str, final TLRPC.PhotoSize photoSize, final TLRPC.PhotoSize photoSize2, final boolean z, final TLRPC.VideoSize videoSize) {
        nm.h3(new Runnable() {
            @Override
            public final void run() {
                a aVar;
                lm3 lm3Var = lm3.this;
                an3 an3Var = lm3Var.a;
                g6c g6cVar3 = g6cVar;
                g6c g6cVar4 = g6cVar2;
                TLRPC.VideoSize videoSize2 = videoSize;
                if (g6cVar3 == null && g6cVar4 == null && videoSize2 == null) {
                    an3Var.l4 = photoSize2.location;
                    an3Var.m4 = photoSize.location;
                } else if (an3Var.l4 == null) {
                    return;
                } else {
                    ?? tLMethod = new TLMethod();
                    if (g6cVar3 != null) {
                        tLMethod.file = g6cVar3;
                        tLMethod.flags |= 1;
                    }
                    if (g6cVar4 != null) {
                        tLMethod.video = g6cVar4;
                        int i = tLMethod.flags;
                        tLMethod.video_start_ts = d;
                        tLMethod.flags = i | 6;
                    }
                    if (videoSize2 != null) {
                        tLMethod.video_emoji_markup = videoSize2;
                        tLMethod.flags |= 16;
                    }
                    an3Var.getConnectionsManager().sendRequest(tLMethod, new mk1(lm3Var, str, z, (byte) 2));
                }
                aVar = ((e) an3Var).actionBar;
                aVar.y().requestLayout();
            }
        });
    }

    @Override
    public final void c0() {
    }
}
