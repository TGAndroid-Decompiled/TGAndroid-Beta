package defpackage;

import android.app.Activity;
import android.graphics.Typeface;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
public final class vk3 implements gr5 {
    public final jl3 a;

    public vk3(jl3 jl3Var) {
        this.a = jl3Var;
    }

    @Override
    public final boolean A() {
        return true;
    }

    @Override
    public final void D(final k1c k1cVar, final k1c k1cVar2, final double d, final String str, final TLRPC.PhotoSize photoSize, final TLRPC.PhotoSize photoSize2, final boolean z, final dbd dbdVar) {
        pm.h3(new Runnable() {
            @Override
            public final void run() {
                a aVar;
                vk3 vk3Var = vk3.this;
                jl3 jl3Var = vk3Var.a;
                k1c k1cVar3 = k1cVar;
                k1c k1cVar4 = k1cVar2;
                dbd dbdVar2 = dbdVar;
                if (k1cVar3 == null && k1cVar4 == null && dbdVar2 == null) {
                    jl3Var.l4 = photoSize2.location;
                    jl3Var.m4 = photoSize.location;
                } else if (jl3Var.l4 == null) {
                    return;
                } else {
                    ?? tLMethod = new TLMethod();
                    if (k1cVar3 != null) {
                        tLMethod.file = k1cVar3;
                        tLMethod.flags |= 1;
                    }
                    if (k1cVar4 != null) {
                        tLMethod.video = k1cVar4;
                        int i = tLMethod.flags;
                        tLMethod.video_start_ts = d;
                        tLMethod.flags = i | 6;
                    }
                    if (dbdVar2 != null) {
                        tLMethod.video_emoji_markup = dbdVar2;
                        tLMethod.flags |= 16;
                    }
                    jl3Var.getConnectionsManager().sendRequest(tLMethod, new vj1(vk3Var, str, z, (byte) 2));
                }
                aVar = ((e) jl3Var).actionBar;
                aVar.y().requestLayout();
            }
        });
    }

    @Override
    public final void M(float f) {
        c41 c41Var = this.a.n4;
        if (c41Var != null) {
            ((t31) c41Var.e).setProgress(f * 0.9f);
        }
    }

    @Override
    public final void V(boolean z, boolean z2) {
        wue wueVar;
        wue wueVar2;
        int i;
        jl3 jl3Var = this.a;
        c41 c41Var = jl3Var.n4;
        if (c41Var != null) {
            c41Var.b();
            jl3Var.n4 = null;
        }
        Activity parentActivity = jl3Var.getParentActivity();
        wueVar = ((e) jl3Var).resourceProvider;
        ?? y21Var = new y21(parentActivity, wueVar);
        s31 s31Var = new s31(y21Var, parentActivity);
        y21Var.b = s31Var;
        s31Var.setWillNotDraw(false);
        y21Var.addView(s31Var, g2i.i(32.0f, 32.0f, 8388627, 12.0f, 8.0f, 12.0f, 8.0f));
        wf0 wf0Var = new wf0(parentActivity);
        y21Var.c = wf0Var;
        wf0Var.setRoundRadius(pm.M(14.0f));
        s31Var.addView(wf0Var, g2i.e(28, 28, 17));
        xo xoVar = new xo(parentActivity, false, false, false);
        y21Var.d = xoVar;
        xoVar.setTypeface(Typeface.SANS_SERIF);
        xoVar.setTextSize(pm.M(15.0f));
        xoVar.setPadding(0, pm.M(8.0f), 0, pm.M(8.0f));
        y21Var.addView(xoVar, g2i.i(-2.0f, 18.0f, 8388627, 56.0f, 0.0f, 8.0f, 0.0f));
        y21Var.setTextColor(y21Var.getThemedColor(ave.qj));
        y21Var.setBackground(y21Var.getThemedColor(ave.oj));
        if (z) {
            wf0Var.setImageBitmap(jl3Var.k4.r);
        } else {
            wf0Var.setImageBitmap(PhotoViewer.q0().E4.m());
        }
        Activity parentActivity2 = jl3Var.getParentActivity();
        wueVar2 = ((e) jl3Var).resourceProvider;
        a41 a41Var = new a41(wueVar2, parentActivity2, true);
        a41Var.e(rf6.M0(2131742972, null));
        a41Var.b = new qb3(this, (byte) 12);
        y21Var.setButton(a41Var);
        y21Var.getButton().setVisibility(8);
        if (z2) {
            i = 2131742101;
        } else {
            i = 2131742103;
        }
        xoVar.c(rf6.M0(i, null), true, true);
        c41 b = j41.b0(jl3Var).b(y21Var, -1);
        jl3Var.n4 = b;
        b.s = false;
        b.i(false);
        c41 c41Var2 = jl3Var.n4;
        c41Var2.t = true;
        c41Var2.j();
    }

    @Override
    public final boolean e() {
        return true;
    }

    @Override
    public final li8 getCloseIntoObject() {
        jl3 jl3Var = this.a;
        c41 c41Var = jl3Var.n4;
        if (c41Var != null) {
            t31 t31Var = (t31) c41Var.e;
            li8 li8Var = new li8();
            int[] iArr = new int[2];
            wf0 wf0Var = t31Var.c;
            wf0 wf0Var2 = t31Var.c;
            wf0Var.getLocationInWindow(iArr);
            li8Var.b = iArr[0];
            li8Var.c = iArr[1];
            li8Var.d = jl3Var.fragmentView;
            ImageReceiver imageReceiver = wf0Var2.getImageReceiver();
            li8Var.a = imageReceiver;
            li8Var.e = imageReceiver.o();
            li8Var.i = 0;
            li8Var.h = li8Var.a.a1;
            li8Var.k = wf0Var2.getScaleX();
            return li8Var;
        }
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return null;
    }

    @Override
    public final void b0() {
    }
}
