package defpackage;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public class eca extends rz0 implements ut7, lz4 {
    public final boolean O1;
    public final int P1;
    public final long Q1;
    public final boolean R1;
    public final boolean S1;
    public final TL_stars.StarGift T1;
    public iz4 U1;
    public final n05 V1;
    public final String W1;
    public final Runnable X1;
    public final yba Y1;
    public final LinearLayout Z1;
    public final long a2;
    public final km1 b2;
    public final TLRPC.MessageAction c2;
    public final k97 d2;
    public final LinearLayout e2;
    public final g61 f2;
    public final FrameLayout g2;
    public boolean h2;
    public boolean i2;
    public boolean j2;
    public final zba k2;
    public hhc l2;
    public int m2;
    public final ro2[] n2;
    public boolean o2;
    public final n35 p2;

    public eca(android.content.Context r37, int r38, final org.telegram.tgnet.tl.TL_stars.StarGift r39, final defpackage.n05 r40, long r41, java.lang.Runnable r43, final boolean r44, final boolean r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eca.<init>(android.content.Context, int, org.telegram.tgnet.tl.TL_stars$StarGift, n05, long, java.lang.Runnable, boolean, boolean):void");
    }

    @Override
    public final be9 B0(ce9 ce9Var) {
        hhc hhcVar = new hhc(this.j1, getContext(), this.P1, 0, true, new tba(this, (byte) 0), this.H0);
        this.l2 = hhcVar;
        hhcVar.r = false;
        return hhcVar;
    }

    @Override
    public final CharSequence E0() {
        int i;
        if (this.O1) {
            i = 2131749877;
        } else {
            i = 2131749883;
        }
        return fg6.M0(i, null);
    }

    public final TLRPC.TL_textWithEntities T0() {
        if (qh7.s1(this.P1).M1(this.Q1) > 0) {
            return null;
        }
        TLRPC.MessageAction messageAction = this.c2;
        if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
            return ((TLRPC.TL_messageActionStarGift) messageAction).message;
        }
        if (messageAction instanceof TLRPC.TL_messageActionGiftCode) {
            return ((TLRPC.TL_messageActionGiftCode) messageAction).message;
        }
        if (!(messageAction instanceof TLRPC.TL_messageActionGiftPremium)) {
            return null;
        }
        return ((TLRPC.TL_messageActionGiftPremium) messageAction).message;
    }

    public h41 U0() {
        e S = LaunchActivity.S();
        if (S == null) {
            return null;
        }
        return h41.b0(S);
    }

    public final void V0(boolean z) {
        int i = this.P1;
        qh7 s1 = qh7.s1(i);
        long j = this.Q1;
        TLRPC.UserFull Y1 = s1.Y1(j);
        TLObject b2 = qh7.s1(i).b2(j);
        int i2 = 0;
        if (Y1 != null && (b2 instanceof TLRPC.User)) {
            TLRPC.User user = (TLRPC.User) b2;
            user.premium = true;
            qh7.s1(i).j4(user, true, false);
            yt7.f(i).k(yt7.G0, Long.valueOf(user.id), Y1);
        }
        e eVar = this.n1;
        if (eVar != null) {
            ArrayList arrayList = new ArrayList(((LaunchActivity) eVar.getParentActivity()).N().getFragmentStack());
            fp5 parentLayout = eVar.getParentLayout();
            int size = arrayList.size();
            gw1 gw1Var = null;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                e eVar2 = (e) obj;
                if (eVar2 instanceof gw1) {
                    gw1Var = (gw1) eVar2;
                    if (gw1Var.a() != j) {
                        eVar2.removeSelfFromStack();
                    }
                } else if (eVar2 instanceof ProfileActivity) {
                    if (z && parentLayout.getLastFragment() == eVar2) {
                        eVar2.finishFragment();
                    } else {
                        eVar2.removeSelfFromStack();
                    }
                }
            }
            if (gw1Var == null || gw1Var.a() != j) {
                ((ActionBarLayout) parentLayout).T(new gw1(ez6.k(j, "user_id")), true);
            }
        }
        dismiss();
    }

    public final void W0(boolean z) {
        CharSequence charSequence;
        long j;
        String str;
        iz4 iz4Var = this.U1;
        int i = this.P1;
        g61 g61Var = this.f2;
        if (iz4Var != null) {
            int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
            boolean g = this.U1.g(currentTime);
            iz4 iz4Var2 = this.U1;
            if (g) {
                int i2 = iz4Var2.d.auction_start_date - currentTime;
                g61Var.i(fg6.M0(2131750294, null), z, true);
                g61Var.g(fg6.a0(null, null, 2131750289, fg6.c0(i2)), z);
                return;
            }
            TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = iz4Var2.f;
            if (tL_starGiftAuctionState != null) {
                int i3 = tL_starGiftAuctionState.end_date - currentTime;
                g61Var.i(fg6.M0(2131750299, null), z, true);
                g61Var.g(fg6.a0(null, null, 2131750275, fg6.c0(i3)), z);
                return;
            }
            g61Var.i(fg6.M0(2131750299, null), z, true);
            g61Var.g(null, z);
            return;
        }
        TL_stars.StarGift starGift = this.T1;
        ro2[] ro2VarArr = this.n2;
        if (starGift != null) {
            long j2 = x4b.v(i, false).m().amount;
            long j3 = starGift.stars;
            long j4 = 0;
            if (this.i2) {
                j = starGift.upgrade_stars;
            } else {
                j = 0;
            }
            long j5 = j3 + j;
            if (!TextUtils.isEmpty(this.k2.getText())) {
                j4 = this.a2;
            }
            long j6 = j5 + j4;
            if (this.O1) {
                str = "Gift2SendSelf";
            } else {
                str = "Gift2Send";
            }
            g61Var.i(c7b.Z0(false, fg6.H(',', str, (int) j6), ro2VarArr), z, true);
            if (x4b.v(i, false).e && j6 > j2) {
                g61Var.g(fg6.H(',', "Gift2SendYourBalance", (int) j2), z);
                return;
            } else {
                g61Var.g(null, z);
                return;
            }
        }
        n05 n05Var = this.V1;
        if (n05Var != null) {
            if (this.j2) {
                g61Var.i(c7b.U0(fg6.a0(null, null, 2131749933, fg6.E(n05Var.g(), ',')), 1.0f, ro2VarArr), z, true);
                ro2VarArr[0].H = 0.85f;
                charSequence = null;
            } else {
                charSequence = null;
                g61Var.i(new SpannableStringBuilder(fg6.a0(null, null, 2131749934, n05Var.c())), z, true);
            }
            g61Var.g(charSequence, z);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.B3) {
            W0(true);
            hhc hhcVar = this.l2;
            if (hhcVar != null && this.V1 != null) {
                hhcVar.O(true);
            }
        }
    }

    @Override
    public final void dismiss() {
        zba zbaVar = this.k2;
        int emojiPadding = zbaVar.b.getEmojiPadding();
        tv3 tv3Var = zbaVar.b;
        if (emojiPadding > 0) {
            tv3Var.m(true);
        } else if (tv3Var.w) {
            tv3Var.l();
        } else {
            tv3Var.u();
            if (this.U1 != null) {
                mz4.c(this.P1).n(this.U1.b, this);
            }
            this.o2 = true;
            super.dismiss();
        }
    }

    @Override
    public final void i0() {
        this.j1.c0();
    }

    @Override
    public final void l0() {
        try {
            super.l0();
            LinearLayout linearLayout = this.e2;
            if (linearLayout != null) {
                int w0 = svb.w0(svb.h5, this.H0);
                Drawable background = linearLayout.getBackground();
                if ((background instanceof InsetDrawable) && (((InsetDrawable) background).getDrawable() instanceof ColorDrawable)) {
                    ColorDrawable colorDrawable = (ColorDrawable) ((InsetDrawable) background).getDrawable();
                    if (colorDrawable.getColor() != w0) {
                        colorDrawable.setColor(w0);
                        linearLayout.invalidate();
                    }
                } else {
                    ColorDrawable colorDrawable2 = new ColorDrawable(w0);
                    int i = this.s0;
                    linearLayout.setBackground(new InsetDrawable((Drawable) colorDrawable2, i, 0, i, 0));
                }
            }
            n35 n35Var = this.p2;
            if (n35Var != null) {
                n35Var.a(svb.w0(svb.h5, this.H0));
                ViewGroup viewGroup = this.b;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yt7.f(this.P1).b(this, yt7.B3);
    }

    @Override
    public final void onBackPressed() {
        zba zbaVar = this.k2;
        int emojiPadding = zbaVar.b.getEmojiPadding();
        tv3 tv3Var = zbaVar.b;
        if (emojiPadding > 0) {
            tv3Var.m(true);
        } else if (tv3Var.w) {
            tv3Var.l();
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yt7.f(this.P1).n(this, yt7.B3);
    }

    @Override
    public final void r(iz4 iz4Var) {
        this.U1 = iz4Var;
    }

    @Override
    public final void show() {
        zba zbaVar = this.k2;
        if (zbaVar != null) {
            zbaVar.b.v();
        }
        super.show();
    }
}
