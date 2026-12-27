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
public final class io8 extends d01 {
    public static final int H1 = 0;
    public final int A1;
    public final int B1;
    public final boolean C1;
    public x52 D1;
    public final ArrayList E1;
    public final ArrayList F1;
    public final TLRPC.TL_userContact_old2 G1;
    public final zo4 k1;
    public final bo8 l1;
    public final LinearLayout m1;
    public final co8 n1;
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

    public io8(org.telegram.ui.ActionBar.e r19, defpackage.yz2 r20, org.telegram.tgnet.TLRPC.User r21, android.net.Uri r22, java.io.File r23, java.lang.String r24, java.lang.String r25, java.lang.String r26, final defpackage.krd r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.io8.<init>(org.telegram.ui.ActionBar.e, yz2, org.telegram.tgnet.TLRPC$User, android.net.Uri, java.io.File, java.lang.String, java.lang.String, java.lang.String, krd):void");
    }

    public final void A0(boolean r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.io8.A0(boolean):void");
    }

    @Override
    public final void m0() {
        super.m0();
        try {
            z0();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void onStart() {
        super.onStart();
        q51.a((FrameLayout) this.b, new d10((byte) 10));
    }

    @Override
    public final void onStop() {
        super.onStop();
        q51.h((FrameLayout) this.b);
    }

    @Override
    public final boolean z() {
        return false;
    }

    public final void z0() {
        TextView textView = this.q1;
        if (textView != null) {
            int u0 = ord.u0(ord.Bi, this.K0);
            if (!textView.isEnabled()) {
                u0 &= Integer.MAX_VALUE;
            }
            if (textView.getCurrentTextColor() != u0) {
                textView.setTextColor(u0);
            }
        }
    }
}
