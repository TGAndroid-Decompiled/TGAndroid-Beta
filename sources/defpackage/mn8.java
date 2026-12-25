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
public final class mn8 extends h01 {
    public static final int H1 = 0;
    public final int A1;
    public final int B1;
    public final boolean C1;
    public c62 D1;
    public final ArrayList E1;
    public final ArrayList F1;
    public final TLRPC.TL_userContact_old2 G1;
    public final sp4 k1;
    public final fn8 l1;
    public final LinearLayout m1;
    public final gn8 n1;
    public final View o1;
    public final View p1;
    public final TextView q1;
    public final e r1;
    public boolean s1;
    public final Paint t1;
    public int u1;
    public AnimatorSet v1;
    public AnimatorSet w1;
    public final int x1;
    public final int y1;
    public final int z1;

    public mn8(org.telegram.ui.ActionBar.e r19, defpackage.e03 r20, org.telegram.tgnet.TLRPC.User r21, android.net.Uri r22, java.io.File r23, java.lang.String r24, java.lang.String r25, java.lang.String r26, final defpackage.z6c r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mn8.<init>(org.telegram.ui.ActionBar.e, e03, org.telegram.tgnet.TLRPC$User, android.net.Uri, java.io.File, java.lang.String, java.lang.String, java.lang.String, z6c):void");
    }

    @Override
    public final boolean A() {
        return false;
    }

    public final void A0(boolean r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mn8.A0(boolean):void");
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            z0();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void onStart() {
        super.onStart();
        u51.a((FrameLayout) this.b, new f10((byte) 10));
    }

    @Override
    public final void onStop() {
        super.onStop();
        u51.h((FrameLayout) this.b);
    }

    public final void z0() {
        TextView textView = this.q1;
        if (textView != null) {
            int u0 = d7c.u0(d7c.Bi, this.K0);
            if (!textView.isEnabled()) {
                u0 &= Integer.MAX_VALUE;
            }
            if (textView.getCurrentTextColor() != u0) {
                textView.setTextColor(u0);
            }
        }
    }
}
