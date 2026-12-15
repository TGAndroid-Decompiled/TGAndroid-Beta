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
public class bea extends wz0 implements qv7, g05 {
    public final boolean O1;
    public final int P1;
    public final long Q1;
    public final boolean R1;
    public final boolean S1;
    public final TL_stars.StarGift T1;
    public d05 U1;
    public final k25 V1;
    public final String W1;
    public final Runnable X1;
    public final vda Y1;
    public final LinearLayout Z1;
    public final long a2;
    public final vb2 b2;
    public final TLRPC.MessageAction c2;
    public final db7 d2;
    public final LinearLayout e2;
    public final o61 f2;
    public final FrameLayout g2;
    public boolean h2;
    public boolean i2;
    public boolean j2;
    public final wda k2;
    public vjc l2;
    public int m2;
    public final ip2[] n2;
    public boolean o2;
    public final l55 p2;

    public bea(android.content.Context r37, int r38, final org.telegram.tgnet.tl.TL_stars.StarGift r39, final defpackage.k25 r40, long r41, java.lang.Runnable r43, final boolean r44, final boolean r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bea.<init>(android.content.Context, int, org.telegram.tgnet.tl.TL_stars$StarGift, k25, long, java.lang.Runnable, boolean, boolean):void");
    }

    @Override
    public final fg9 B0(gg9 gg9Var) {
        vjc vjcVar = new vjc(this.j1, getContext(), this.P1, 0, true, new qda(this, (byte) 0), this.H0);
        this.l2 = vjcVar;
        vjcVar.r = false;
        return vjcVar;
    }

    @Override
    public final CharSequence E0() {
        int i;
        if (this.O1) {
            i = 2131749875;
        } else {
            i = 2131749881;
        }
        return ki6.M0(i, null);
    }

    public final TLRPC.TL_textWithEntities T0() {
        if (oj7.s1(this.P1).M1(this.Q1) > 0) {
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
        oj7 s1 = oj7.s1(i);
        long j = this.Q1;
        TLRPC.UserFull Y1 = s1.Y1(j);
        TLObject b2 = oj7.s1(i).b2(j);
        int i2 = 0;
        if (Y1 != null && (b2 instanceof TLRPC.User)) {
            TLRPC.User user = (TLRPC.User) b2;
            user.premium = true;
            oj7.s1(i).j4(user, true, false);
            uv7.f(i).k(uv7.G0, Long.valueOf(user.id), Y1);
        }
        e eVar = this.n1;
        if (eVar != null) {
            ArrayList arrayList = new ArrayList(((LaunchActivity) eVar.getParentActivity()).N().getFragmentStack());
            ir5 parentLayout = eVar.getParentLayout();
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
                ((ActionBarLayout) parentLayout).S(new gw1(g37.k(j, "user_id")), true);
            }
        }
        dismiss();
    }

    public final void W0(boolean z) {
        CharSequence charSequence;
        long j;
        String str;
        d05 d05Var = this.U1;
        int i = this.P1;
        o61 o61Var = this.f2;
        if (d05Var != null) {
            int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
            boolean g = this.U1.g(currentTime);
            d05 d05Var2 = this.U1;
            if (g) {
                int i2 = d05Var2.d.auction_start_date - currentTime;
                o61Var.i(ki6.M0(2131750291, null), z, true);
                o61Var.g(ki6.a0(null, null, 2131750286, ki6.c0(i2)), z);
                return;
            }
            TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = d05Var2.f;
            if (tL_starGiftAuctionState != null) {
                int i3 = tL_starGiftAuctionState.end_date - currentTime;
                o61Var.i(ki6.M0(2131750296, null), z, true);
                o61Var.g(ki6.a0(null, null, 2131750272, ki6.c0(i3)), z);
                return;
            }
            o61Var.i(ki6.M0(2131750296, null), z, true);
            o61Var.g(null, z);
            return;
        }
        TL_stars.StarGift starGift = this.T1;
        ip2[] ip2VarArr = this.n2;
        if (starGift != null) {
            long j2 = g7b.v(i, false).m().amount;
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
            o61Var.i(m9b.a1(false, ki6.H(',', str, (int) j6), ip2VarArr), z, true);
            if (g7b.v(i, false).e && j6 > j2) {
                o61Var.g(ki6.H(',', "Gift2SendYourBalance", (int) j2), z);
                return;
            } else {
                o61Var.g(null, z);
                return;
            }
        }
        k25 k25Var = this.V1;
        if (k25Var != null) {
            if (this.j2) {
                o61Var.i(m9b.V0(ki6.a0(null, null, 2131749931, ki6.E(k25Var.g(), ',')), 1.0f, ip2VarArr), z, true);
                ip2VarArr[0].H = 0.85f;
                charSequence = null;
            } else {
                charSequence = null;
                o61Var.i(new SpannableStringBuilder(ki6.a0(null, null, 2131749932, k25Var.c())), z, true);
            }
            o61Var.g(charSequence, z);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == uv7.B3) {
            W0(true);
            vjc vjcVar = this.l2;
            if (vjcVar != null && this.V1 != null) {
                vjcVar.O(true);
            }
        }
    }

    @Override
    public final void dismiss() {
        wda wdaVar = this.k2;
        int emojiPadding = wdaVar.b.getEmojiPadding();
        mw3 mw3Var = wdaVar.b;
        if (emojiPadding > 0) {
            mw3Var.m(true);
        } else if (mw3Var.w) {
            mw3Var.l();
        } else {
            mw3Var.u();
            if (this.U1 != null) {
                h05.c(this.P1).n(this.U1.b, this);
            }
            this.o2 = true;
            super.dismiss();
        }
    }

    @Override
    public final void i0() {
        this.j1.d0();
    }

    @Override
    public final void l0() {
        try {
            super.l0();
            LinearLayout linearLayout = this.e2;
            if (linearLayout != null) {
                int u0 = gyb.u0(gyb.b5, this.H0);
                Drawable background = linearLayout.getBackground();
                if ((background instanceof InsetDrawable) && (((InsetDrawable) background).getDrawable() instanceof ColorDrawable)) {
                    ColorDrawable colorDrawable = (ColorDrawable) ((InsetDrawable) background).getDrawable();
                    if (colorDrawable.getColor() != u0) {
                        colorDrawable.setColor(u0);
                        linearLayout.invalidate();
                    }
                } else {
                    ColorDrawable colorDrawable2 = new ColorDrawable(u0);
                    int i = this.s0;
                    linearLayout.setBackground(new InsetDrawable((Drawable) colorDrawable2, i, 0, i, 0));
                }
            }
            l55 l55Var = this.p2;
            if (l55Var != null) {
                l55Var.a(gyb.u0(gyb.b5, this.H0));
                ViewGroup viewGroup = this.b;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        uv7.f(this.P1).b(this, uv7.B3);
    }

    @Override
    public final void onBackPressed() {
        wda wdaVar = this.k2;
        int emojiPadding = wdaVar.b.getEmojiPadding();
        mw3 mw3Var = wdaVar.b;
        if (emojiPadding > 0) {
            mw3Var.m(true);
        } else if (mw3Var.w) {
            mw3Var.l();
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        uv7.f(this.P1).n(this, uv7.B3);
    }

    @Override
    public final void q(d05 d05Var) {
        this.U1 = d05Var;
    }

    @Override
    public final void show() {
        wda wdaVar = this.k2;
        if (wdaVar != null) {
            wdaVar.b.v();
        }
        super.show();
    }
}
