package defpackage;

import android.animation.AnimatorSet;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class kg8 extends vy0 {
    public static final int E1 = 0;
    public f42 A1;
    public final ArrayList B1;
    public final ArrayList C1;
    public final TLRPC.TL_userContact_old2 D1;
    public final w64 h1;
    public final dg8 i1;
    public final LinearLayout j1;
    public final eg8 k1;
    public final View l1;
    public final View m1;
    public final TextView n1;
    public final e o1;
    public boolean p1;
    public final Paint q1;
    public int r1;
    public AnimatorSet s1;
    public AnimatorSet t1;
    public final int u1;
    public final int v1;
    public final int w1;
    public final int x1;
    public final int y1;
    public final boolean z1;

    public kg8(org.telegram.ui.ActionBar.e r19, defpackage.yx2 r20, org.telegram.tgnet.TLRPC.User r21, android.net.Uri r22, java.io.File r23, java.lang.String r24, java.lang.String r25, java.lang.String r26, final defpackage.cyb r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kg8.<init>(org.telegram.ui.ActionBar.e, yx2, org.telegram.tgnet.TLRPC$User, android.net.Uri, java.io.File, java.lang.String, java.lang.String, java.lang.String, cyb):void");
    }

    @Override
    public final boolean A() {
        return false;
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            y0();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final void onStart() {
        super.onStart();
        e41.a((FrameLayout) this.b, new zz((byte) 11));
    }

    @Override
    public final void onStop() {
        super.onStop();
        e41.h((FrameLayout) this.b);
    }

    public final void y0() {
        TextView textView = this.n1;
        if (textView != null) {
            int u0 = gyb.u0(gyb.Bi, this.H0);
            if (!textView.isEnabled()) {
                u0 &= Integer.MAX_VALUE;
            }
            if (textView.getCurrentTextColor() != u0) {
                textView.setTextColor(u0);
            }
        }
    }

    public final void z0(boolean r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kg8.z0(boolean):void");
    }
}
