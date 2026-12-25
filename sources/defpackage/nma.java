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
public class nma extends j11 implements r28, j55 {
    public final boolean R1;
    public final int S1;
    public final long T1;
    public final boolean U1;
    public final boolean V1;
    public final TL_stars.StarGift W1;
    public g55 X1;
    public final s75 Y1;
    public final String Z1;
    public final Runnable a2;
    public final hma b2;
    public final LinearLayout c2;
    public final long d2;
    public final yd2 e2;
    public final TLRPC.MessageAction f2;
    public final qh7 g2;
    public final LinearLayout h2;
    public final d81 i2;
    public final FrameLayout j2;
    public boolean k2;
    public boolean l2;
    public boolean m2;
    public final ima n2;
    public jtc o2;
    public int p2;
    public final nr2[] q2;
    public boolean r2;
    public final fb5 s2;

    public nma(android.content.Context r37, int r38, final org.telegram.tgnet.tl.TL_stars.StarGift r39, final defpackage.s75 r40, long r41, java.lang.Runnable r43, final boolean r44, final boolean r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nma.<init>(android.content.Context, int, org.telegram.tgnet.tl.TL_stars$StarGift, s75, long, java.lang.Runnable, boolean, boolean):void");
    }

    @Override
    public final tn9 C0(un9 un9Var) {
        jtc jtcVar = new jtc(this.m1, getContext(), this.S1, 0, true, new cma(this, (byte) 0), this.K0);
        this.o2 = jtcVar;
        jtcVar.r = false;
        return jtcVar;
    }

    @Override
    public final CharSequence F0() {
        int i;
        if (this.R1) {
            i = 2131749804;
        } else {
            i = 2131749810;
        }
        return uo6.M0(i, null);
    }

    public final TLRPC.TL_textWithEntities U0() {
        if (cq7.w1(this.S1).Q1(this.T1) > 0) {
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

    public b61 V0() {
        e T = LaunchActivity.T();
        if (T == null) {
            return null;
        }
        return b61.b0(T);
    }

    public final void W0(boolean z) {
        int i = this.S1;
        cq7 w1 = cq7.w1(i);
        long j = this.T1;
        TLRPC.UserFull c2 = w1.c2(j);
        TLObject f2 = cq7.w1(i).f2(j);
        int i2 = 0;
        if (c2 != null && (f2 instanceof TLRPC.User)) {
            TLRPC.User user = (TLRPC.User) f2;
            user.premium = true;
            cq7.w1(i).o4(user, true, false);
            v28.f(i).k(v28.G0, Long.valueOf(user.id), c2);
        }
        e eVar = this.q1;
        if (eVar != null) {
            ArrayList arrayList = new ArrayList(((LaunchActivity) eVar.getParentActivity()).O().getFragmentStack());
            dx5 parentLayout = eVar.getParentLayout();
            int size = arrayList.size();
            wx1 wx1Var = null;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                e eVar2 = (e) obj;
                if (eVar2 instanceof wx1) {
                    wx1Var = (wx1) eVar2;
                    if (wx1Var.a() != j) {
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
            if (wx1Var == null || wx1Var.a() != j) {
                ((ActionBarLayout) parentLayout).T(new wx1(jz6.j(j, "user_id")), true);
            }
        }
        dismiss();
    }

    public final void X0(boolean z) {
        CharSequence charSequence;
        long j;
        String str;
        g55 g55Var = this.X1;
        int i = this.S1;
        d81 d81Var = this.i2;
        if (g55Var != null) {
            int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
            boolean g = this.X1.g(currentTime);
            g55 g55Var2 = this.X1;
            if (g) {
                int i2 = g55Var2.d.auction_start_date - currentTime;
                d81Var.i(uo6.M0(2131750220, null), z, true);
                d81Var.g(uo6.a0(null, null, 2131750215, uo6.c0(i2)), z);
                return;
            }
            TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = g55Var2.f;
            if (tL_starGiftAuctionState != null) {
                int i3 = tL_starGiftAuctionState.end_date - currentTime;
                d81Var.i(uo6.M0(2131750225, null), z, true);
                d81Var.g(uo6.a0(null, null, 2131750201, uo6.c0(i3)), z);
                return;
            }
            d81Var.i(uo6.M0(2131750225, null), z, true);
            d81Var.g(null, z);
            return;
        }
        TL_stars.StarGift starGift = this.W1;
        nr2[] nr2VarArr = this.q2;
        if (starGift != null) {
            long j2 = zfb.v(i, false).m().amount;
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
            d81Var.i(eib.h1(false, uo6.H(',', str, (int) j6), nr2VarArr), z, true);
            if (zfb.v(i, false).e && j6 > j2) {
                d81Var.g(uo6.H(',', "Gift2SendYourBalance", (int) j2), z);
                return;
            } else {
                d81Var.g(null, z);
                return;
            }
        }
        s75 s75Var = this.Y1;
        if (s75Var != null) {
            if (this.m2) {
                d81Var.i(eib.c1(uo6.a0(null, null, 2131749860, uo6.E(s75Var.g(), ',')), 1.0f, nr2VarArr), z, true);
                nr2VarArr[0].K = 0.85f;
                charSequence = null;
            } else {
                charSequence = null;
                d81Var.i(new SpannableStringBuilder(uo6.a0(null, null, 2131749861, s75Var.c())), z, true);
            }
            d81Var.g(charSequence, z);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.E3) {
            X0(true);
            jtc jtcVar = this.o2;
            if (jtcVar != null && this.Y1 != null) {
                jtcVar.O(true);
            }
        }
    }

    @Override
    public final void dismiss() {
        ima imaVar = this.n2;
        int emojiPadding = imaVar.b.getEmojiPadding();
        f04 f04Var = imaVar.b;
        if (emojiPadding > 0) {
            f04Var.m(true);
        } else if (f04Var.w) {
            f04Var.l();
        } else {
            f04Var.u();
            if (this.X1 != null) {
                k55.c(this.S1).n(this.X1.b, this);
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
                int u0 = d7c.u0(d7c.b5, this.K0);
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
            fb5 fb5Var = this.s2;
            if (fb5Var != null) {
                fb5Var.a(d7c.u0(d7c.b5, this.K0));
                ViewGroup viewGroup = this.b;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v28.f(this.S1).b(this, v28.E3);
    }

    @Override
    public final void onBackPressed() {
        ima imaVar = this.n2;
        int emojiPadding = imaVar.b.getEmojiPadding();
        f04 f04Var = imaVar.b;
        if (emojiPadding > 0) {
            f04Var.m(true);
        } else if (f04Var.w) {
            f04Var.l();
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v28.f(this.S1).n(this, v28.E3);
    }

    @Override
    public final void q(g55 g55Var) {
        this.X1 = g55Var;
    }

    @Override
    public final void show() {
        ima imaVar = this.n2;
        if (imaVar != null) {
            imaVar.b.v();
        }
        super.show();
    }
}
