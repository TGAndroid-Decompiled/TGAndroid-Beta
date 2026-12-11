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
public class rca extends wz0 implements nu7, nz4 {
    public final boolean O1;
    public final int P1;
    public final long Q1;
    public final boolean R1;
    public final boolean S1;
    public final TL_stars.StarGift T1;
    public kz4 U1;
    public final r15 V1;
    public final String W1;
    public final Runnable X1;
    public final lca Y1;
    public final LinearLayout Z1;
    public final long a2;
    public final mm1 b2;
    public final TLRPC.MessageAction c2;
    public final ca7 d2;
    public final LinearLayout e2;
    public final l61 f2;
    public final FrameLayout g2;
    public boolean h2;
    public boolean i2;
    public boolean j2;
    public final mca k2;
    public rhc l2;
    public int m2;
    public final wo2[] n2;
    public boolean o2;
    public final s45 p2;

    public rca(android.content.Context r37, int r38, final org.telegram.tgnet.tl.TL_stars.StarGift r39, final defpackage.r15 r40, long r41, java.lang.Runnable r43, final boolean r44, final boolean r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rca.<init>(android.content.Context, int, org.telegram.tgnet.tl.TL_stars$StarGift, r15, long, java.lang.Runnable, boolean, boolean):void");
    }

    @Override
    public final xe9 B0(ye9 ye9Var) {
        rhc rhcVar = new rhc(this.j1, getContext(), this.P1, 0, true, new gca(this, (byte) 0), this.H0);
        this.l2 = rhcVar;
        rhcVar.r = false;
        return rhcVar;
    }

    @Override
    public final CharSequence E0() {
        int i;
        if (this.O1) {
            i = 2131749879;
        } else {
            i = 2131749885;
        }
        return jh6.M0(i, null);
    }

    public final TLRPC.TL_textWithEntities T0() {
        if (li7.s1(this.P1).M1(this.Q1) > 0) {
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

    public m41 U0() {
        e S = LaunchActivity.S();
        if (S == null) {
            return null;
        }
        return m41.b0(S);
    }

    public final void V0(boolean z) {
        int i = this.P1;
        li7 s1 = li7.s1(i);
        long j = this.Q1;
        TLRPC.UserFull Y1 = s1.Y1(j);
        TLObject b2 = li7.s1(i).b2(j);
        int i2 = 0;
        if (Y1 != null && (b2 instanceof TLRPC.User)) {
            TLRPC.User user = (TLRPC.User) b2;
            user.premium = true;
            li7.s1(i).j4(user, true, false);
            ru7.f(i).k(ru7.G0, Long.valueOf(user.id), Y1);
        }
        e eVar = this.n1;
        if (eVar != null) {
            ArrayList arrayList = new ArrayList(((LaunchActivity) eVar.getParentActivity()).N().getFragmentStack());
            iq5 parentLayout = eVar.getParentLayout();
            int size = arrayList.size();
            hw1 hw1Var = null;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                e eVar2 = (e) obj;
                if (eVar2 instanceof hw1) {
                    hw1Var = (hw1) eVar2;
                    if (hw1Var.a() != j) {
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
            if (hw1Var == null || hw1Var.a() != j) {
                ((ActionBarLayout) parentLayout).S(new hw1(xz6.k(j, "user_id")), true);
            }
        }
        dismiss();
    }

    public final void W0(boolean z) {
        CharSequence charSequence;
        long j;
        String str;
        kz4 kz4Var = this.U1;
        int i = this.P1;
        l61 l61Var = this.f2;
        if (kz4Var != null) {
            int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
            boolean g = this.U1.g(currentTime);
            kz4 kz4Var2 = this.U1;
            if (g) {
                int i2 = kz4Var2.d.auction_start_date - currentTime;
                l61Var.i(jh6.M0(2131750295, null), z, true);
                l61Var.g(jh6.a0(null, null, 2131750290, jh6.c0(i2)), z);
                return;
            }
            TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = kz4Var2.f;
            if (tL_starGiftAuctionState != null) {
                int i3 = tL_starGiftAuctionState.end_date - currentTime;
                l61Var.i(jh6.M0(2131750300, null), z, true);
                l61Var.g(jh6.a0(null, null, 2131750276, jh6.c0(i3)), z);
                return;
            }
            l61Var.i(jh6.M0(2131750300, null), z, true);
            l61Var.g(null, z);
            return;
        }
        TL_stars.StarGift starGift = this.T1;
        wo2[] wo2VarArr = this.n2;
        if (starGift != null) {
            long j2 = o5b.v(i, false).m().amount;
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
            l61Var.i(t7b.a1(false, jh6.H(',', str, (int) j6), wo2VarArr), z, true);
            if (o5b.v(i, false).e && j6 > j2) {
                l61Var.g(jh6.H(',', "Gift2SendYourBalance", (int) j2), z);
                return;
            } else {
                l61Var.g(null, z);
                return;
            }
        }
        r15 r15Var = this.V1;
        if (r15Var != null) {
            if (this.j2) {
                l61Var.i(t7b.V0(jh6.a0(null, null, 2131749935, jh6.E(r15Var.g(), ',')), 1.0f, wo2VarArr), z, true);
                wo2VarArr[0].H = 0.85f;
                charSequence = null;
            } else {
                charSequence = null;
                l61Var.i(new SpannableStringBuilder(jh6.a0(null, null, 2131749936, r15Var.c())), z, true);
            }
            l61Var.g(charSequence, z);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ru7.B3) {
            W0(true);
            rhc rhcVar = this.l2;
            if (rhcVar != null && this.V1 != null) {
                rhcVar.O(true);
            }
        }
    }

    @Override
    public final void dismiss() {
        mca mcaVar = this.k2;
        int emojiPadding = mcaVar.b.getEmojiPadding();
        vv3 vv3Var = mcaVar.b;
        if (emojiPadding > 0) {
            vv3Var.m(true);
        } else if (vv3Var.w) {
            vv3Var.l();
        } else {
            vv3Var.u();
            if (this.U1 != null) {
                oz4.c(this.P1).n(this.U1.b, this);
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
                int w0 = jwb.w0(jwb.h5, this.H0);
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
            s45 s45Var = this.p2;
            if (s45Var != null) {
                s45Var.a(jwb.w0(jwb.h5, this.H0));
                ViewGroup viewGroup = this.b;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ru7.f(this.P1).b(this, ru7.B3);
    }

    @Override
    public final void onBackPressed() {
        mca mcaVar = this.k2;
        int emojiPadding = mcaVar.b.getEmojiPadding();
        vv3 vv3Var = mcaVar.b;
        if (emojiPadding > 0) {
            vv3Var.m(true);
        } else if (vv3Var.w) {
            vv3Var.l();
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ru7.f(this.P1).n(this, ru7.B3);
    }

    @Override
    public final void r(kz4 kz4Var) {
        this.U1 = kz4Var;
    }

    @Override
    public final void show() {
        mca mcaVar = this.k2;
        if (mcaVar != null) {
            mcaVar.b.v();
        }
        super.show();
    }
}
