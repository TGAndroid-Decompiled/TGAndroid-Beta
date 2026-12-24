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
public class nna extends k11 implements f38, l55 {
    public final boolean R1;
    public final int S1;
    public final long T1;
    public final boolean U1;
    public final boolean V1;
    public final TL_stars.StarGift W1;
    public i55 X1;
    public final v75 Y1;
    public final String Z1;
    public final Runnable a2;
    public final hna b2;
    public final LinearLayout c2;
    public final long d2;
    public final zd2 e2;
    public final TLRPC.MessageAction f2;
    public final fi7 g2;
    public final LinearLayout h2;
    public final f81 i2;
    public final FrameLayout j2;
    public boolean k2;
    public boolean l2;
    public boolean m2;
    public final ina n2;
    public suc o2;
    public int p2;
    public final pr2[] q2;
    public boolean r2;
    public final hb5 s2;

    public nna(android.content.Context r37, int r38, final org.telegram.tgnet.tl.TL_stars.StarGift r39, final defpackage.v75 r40, long r41, java.lang.Runnable r43, final boolean r44, final boolean r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nna.<init>(android.content.Context, int, org.telegram.tgnet.tl.TL_stars$StarGift, v75, long, java.lang.Runnable, boolean, boolean):void");
    }

    @Override
    public final to9 C0(uo9 uo9Var) {
        suc sucVar = new suc(this.m1, getContext(), this.S1, 0, true, new cna(this, (byte) 0), this.K0);
        this.o2 = sucVar;
        sucVar.r = false;
        return sucVar;
    }

    @Override
    public final CharSequence F0() {
        int i;
        if (this.R1) {
            i = 2131749805;
        } else {
            i = 2131749811;
        }
        return xo6.M0(i, null);
    }

    public final TLRPC.TL_textWithEntities U0() {
        if (pq7.v1(this.S1).P1(this.T1) > 0) {
            return null;
        }
        TLRPC.MessageAction messageAction = this.f2;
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

    public d61 V0() {
        e T = LaunchActivity.T();
        if (T == null) {
            return null;
        }
        return d61.b0(T);
    }

    public final void W0(boolean z) {
        int i = this.S1;
        pq7 v1 = pq7.v1(i);
        long j = this.T1;
        TLRPC.UserFull b2 = v1.b2(j);
        TLObject e2 = pq7.v1(i).e2(j);
        int i2 = 0;
        if (b2 != null && (e2 instanceof TLRPC.User)) {
            TLRPC.User user = (TLRPC.User) e2;
            user.premium = true;
            pq7.v1(i).n4(user, true, false);
            j38.f(i).k(j38.G0, Long.valueOf(user.id), b2);
        }
        e eVar = this.q1;
        if (eVar != null) {
            ArrayList arrayList = new ArrayList(((LaunchActivity) eVar.getParentActivity()).O().getFragmentStack());
            hx5 parentLayout = eVar.getParentLayout();
            int size = arrayList.size();
            yx1 yx1Var = null;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                e eVar2 = (e) obj;
                if (eVar2 instanceof yx1) {
                    yx1Var = (yx1) eVar2;
                    if (yx1Var.a() != j) {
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
            if (yx1Var == null || yx1Var.a() != j) {
                ((ActionBarLayout) parentLayout).T(new yx1(yz6.i(j, "user_id")), true);
            }
        }
        dismiss();
    }

    public final void X0(boolean z) {
        CharSequence charSequence;
        long j;
        String str;
        i55 i55Var = this.X1;
        int i = this.S1;
        f81 f81Var = this.i2;
        if (i55Var != null) {
            int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
            boolean g = this.X1.g(currentTime);
            i55 i55Var2 = this.X1;
            if (g) {
                int i2 = i55Var2.d.auction_start_date - currentTime;
                f81Var.i(xo6.M0(2131750221, null), z, true);
                f81Var.g(xo6.a0(null, null, 2131750216, xo6.c0(i2)), z);
                return;
            }
            TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = i55Var2.f;
            if (tL_starGiftAuctionState != null) {
                int i3 = tL_starGiftAuctionState.end_date - currentTime;
                f81Var.i(xo6.M0(2131750226, null), z, true);
                f81Var.g(xo6.a0(null, null, 2131750202, xo6.c0(i3)), z);
                return;
            }
            f81Var.i(xo6.M0(2131750226, null), z, true);
            f81Var.g(null, z);
            return;
        }
        TL_stars.StarGift starGift = this.W1;
        pr2[] pr2VarArr = this.q2;
        if (starGift != null) {
            long j2 = ygb.v(i, false).m().amount;
            long j3 = starGift.stars;
            long j4 = 0;
            if (this.l2) {
                j = starGift.upgrade_stars;
            } else {
                j = 0;
            }
            long j5 = j3 + j;
            if (!TextUtils.isEmpty(this.n2.getText())) {
                j4 = this.d2;
            }
            long j6 = j5 + j4;
            if (this.R1) {
                str = "Gift2SendSelf";
            } else {
                str = "Gift2Send";
            }
            f81Var.i(djb.h1(false, xo6.H(',', str, (int) j6), pr2VarArr), z, true);
            if (ygb.v(i, false).e && j6 > j2) {
                f81Var.g(xo6.H(',', "Gift2SendYourBalance", (int) j2), z);
                return;
            } else {
                f81Var.g(null, z);
                return;
            }
        }
        v75 v75Var = this.Y1;
        if (v75Var != null) {
            if (this.m2) {
                f81Var.i(djb.c1(xo6.a0(null, null, 2131749861, xo6.E(v75Var.g(), ',')), 1.0f, pr2VarArr), z, true);
                pr2VarArr[0].K = 0.85f;
                charSequence = null;
            } else {
                charSequence = null;
                f81Var.i(new SpannableStringBuilder(xo6.a0(null, null, 2131749862, v75Var.c())), z, true);
            }
            f81Var.g(charSequence, z);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.E3) {
            X0(true);
            suc sucVar = this.o2;
            if (sucVar != null && this.Y1 != null) {
                sucVar.O(true);
            }
        }
    }

    @Override
    public final void dismiss() {
        ina inaVar = this.n2;
        int emojiPadding = inaVar.b.getEmojiPadding();
        h04 h04Var = inaVar.b;
        if (emojiPadding > 0) {
            h04Var.m(true);
        } else if (h04Var.w) {
            h04Var.l();
        } else {
            h04Var.u();
            if (this.X1 != null) {
                m55.c(this.S1).n(this.X1.b, this);
            }
            this.r2 = true;
            super.dismiss();
        }
    }

    @Override
    public final void i0() {
        this.m1.e0();
    }

    @Override
    public final void l0() {
        try {
            super.l0();
            LinearLayout linearLayout = this.h2;
            if (linearLayout != null) {
                int u0 = l8c.u0(l8c.b5, this.K0);
                Drawable background = linearLayout.getBackground();
                if ((background instanceof InsetDrawable) && (((InsetDrawable) background).getDrawable() instanceof ColorDrawable)) {
                    ColorDrawable colorDrawable = (ColorDrawable) ((InsetDrawable) background).getDrawable();
                    if (colorDrawable.getColor() != u0) {
                        colorDrawable.setColor(u0);
                        linearLayout.invalidate();
                    }
                } else {
                    ColorDrawable colorDrawable2 = new ColorDrawable(u0);
                    int i = this.v0;
                    linearLayout.setBackground(new InsetDrawable((Drawable) colorDrawable2, i, 0, i, 0));
                }
            }
            hb5 hb5Var = this.s2;
            if (hb5Var != null) {
                hb5Var.a(l8c.u0(l8c.b5, this.K0));
                ViewGroup viewGroup = this.b;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        j38.f(this.S1).b(this, j38.E3);
    }

    @Override
    public final void onBackPressed() {
        ina inaVar = this.n2;
        int emojiPadding = inaVar.b.getEmojiPadding();
        h04 h04Var = inaVar.b;
        if (emojiPadding > 0) {
            h04Var.m(true);
        } else if (h04Var.w) {
            h04Var.l();
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        j38.f(this.S1).n(this, j38.E3);
    }

    @Override
    public final void q(i55 i55Var) {
        this.X1 = i55Var;
    }

    @Override
    public final void show() {
        ina inaVar = this.n2;
        if (inaVar != null) {
            inaVar.b.v();
        }
        super.show();
    }
}
