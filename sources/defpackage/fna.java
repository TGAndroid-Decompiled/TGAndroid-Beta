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
public class fna extends e11 implements a38, g55 {
    public final boolean R1;
    public final int S1;
    public final long T1;
    public final boolean U1;
    public final boolean V1;
    public final TL_stars.StarGift W1;
    public d55 X1;
    public final p75 Y1;
    public final String Z1;
    public final Runnable a2;
    public final zma b2;
    public final LinearLayout c2;
    public final long d2;
    public final rd2 e2;
    public final TLRPC.MessageAction f2;
    public final vh7 g2;
    public final LinearLayout h2;
    public final z71 i2;
    public final FrameLayout j2;
    public boolean k2;
    public boolean l2;
    public boolean m2;
    public final ana n2;
    public wde o2;
    public int p2;
    public final hr2[] q2;
    public boolean r2;
    public final bb5 s2;

    public fna(android.content.Context r37, int r38, final org.telegram.tgnet.tl.TL_stars.StarGift r39, final defpackage.p75 r40, long r41, java.lang.Runnable r43, final boolean r44, final boolean r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fna.<init>(android.content.Context, int, org.telegram.tgnet.tl.TL_stars$StarGift, p75, long, java.lang.Runnable, boolean, boolean):void");
    }

    @Override
    public final no9 C0(oo9 oo9Var) {
        wde wdeVar = new wde(this.m1, getContext(), this.S1, 0, true, new uma(this, (byte) 0), this.K0);
        this.o2 = wdeVar;
        wdeVar.r = false;
        return wdeVar;
    }

    @Override
    public final CharSequence F0() {
        int i;
        if (this.R1) {
            i = 2131749804;
        } else {
            i = 2131749810;
        }
        return qo6.M0(i, null);
    }

    public final TLRPC.TL_textWithEntities U0() {
        if (kq7.w1(this.S1).Q1(this.T1) > 0) {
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

    public x51 V0() {
        e T = LaunchActivity.T();
        if (T == null) {
            return null;
        }
        return x51.b0(T);
    }

    public final void W0(boolean z) {
        int i = this.S1;
        kq7 w1 = kq7.w1(i);
        long j = this.T1;
        TLRPC.UserFull c2 = w1.c2(j);
        TLObject f2 = kq7.w1(i).f2(j);
        int i2 = 0;
        if (c2 != null && (f2 instanceof TLRPC.User)) {
            TLRPC.User user = (TLRPC.User) f2;
            user.premium = true;
            kq7.w1(i).p4(user, true, false);
            e38.f(i).k(e38.G0, Long.valueOf(user.id), c2);
        }
        e eVar = this.q1;
        if (eVar != null) {
            ArrayList arrayList = new ArrayList(((LaunchActivity) eVar.getParentActivity()).O().getFragmentStack());
            yw5 parentLayout = eVar.getParentLayout();
            int size = arrayList.size();
            rx1 rx1Var = null;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                e eVar2 = (e) obj;
                if (eVar2 instanceof rx1) {
                    rx1Var = (rx1) eVar2;
                    if (rx1Var.a() != j) {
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
            if (rx1Var == null || rx1Var.a() != j) {
                ((ActionBarLayout) parentLayout).T(new rx1(qz6.j(j, "user_id")), true);
            }
        }
        dismiss();
    }

    public final void X0(boolean z) {
        CharSequence charSequence;
        long j;
        String str;
        d55 d55Var = this.X1;
        int i = this.S1;
        z71 z71Var = this.i2;
        if (d55Var != null) {
            int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
            boolean g = this.X1.g(currentTime);
            d55 d55Var2 = this.X1;
            if (g) {
                int i2 = d55Var2.d.auction_start_date - currentTime;
                z71Var.i(qo6.M0(2131750220, null), z, true);
                z71Var.g(qo6.a0(null, null, 2131750215, qo6.c0(i2)), z);
                return;
            }
            TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = d55Var2.f;
            if (tL_starGiftAuctionState != null) {
                int i3 = tL_starGiftAuctionState.end_date - currentTime;
                z71Var.i(qo6.M0(2131750225, null), z, true);
                z71Var.g(qo6.a0(null, null, 2131750201, qo6.c0(i3)), z);
                return;
            }
            z71Var.i(qo6.M0(2131750225, null), z, true);
            z71Var.g(null, z);
            return;
        }
        TL_stars.StarGift starGift = this.W1;
        hr2[] hr2VarArr = this.q2;
        if (starGift != null) {
            long j2 = sgb.v(i, false).m().amount;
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
            z71Var.i(wib.h1(false, qo6.H(',', str, (int) j6), hr2VarArr), z, true);
            if (sgb.v(i, false).e && j6 > j2) {
                z71Var.g(qo6.H(',', "Gift2SendYourBalance", (int) j2), z);
                return;
            } else {
                z71Var.g(null, z);
                return;
            }
        }
        p75 p75Var = this.Y1;
        if (p75Var != null) {
            if (this.m2) {
                z71Var.i(wib.c1(qo6.a0(null, null, 2131749860, qo6.E(p75Var.g(), ',')), 1.0f, hr2VarArr), z, true);
                hr2VarArr[0].K = 0.85f;
                charSequence = null;
            } else {
                charSequence = null;
                z71Var.i(new SpannableStringBuilder(qo6.a0(null, null, 2131749861, p75Var.c())), z, true);
            }
            z71Var.g(charSequence, z);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.E3) {
            X0(true);
            wde wdeVar = this.o2;
            if (wdeVar != null && this.Y1 != null) {
                wdeVar.O(true);
            }
        }
    }

    @Override
    public final void dismiss() {
        ana anaVar = this.n2;
        int emojiPadding = anaVar.b.getEmojiPadding();
        b04 b04Var = anaVar.b;
        if (emojiPadding > 0) {
            b04Var.m(true);
        } else if (b04Var.w) {
            b04Var.l();
        } else {
            b04Var.u();
            if (this.X1 != null) {
                h55.c(this.S1).n(this.X1.b, this);
            }
            this.r2 = true;
            super.dismiss();
        }
    }

    @Override
    public final void j0() {
        this.m1.e0();
    }

    @Override
    public final void m0() {
        try {
            super.m0();
            LinearLayout linearLayout = this.h2;
            if (linearLayout != null) {
                int u0 = ord.u0(ord.b5, this.K0);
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
            bb5 bb5Var = this.s2;
            if (bb5Var != null) {
                bb5Var.a(ord.u0(ord.b5, this.K0));
                ViewGroup viewGroup = this.b;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        e38.f(this.S1).b(this, e38.E3);
    }

    @Override
    public final void onBackPressed() {
        ana anaVar = this.n2;
        int emojiPadding = anaVar.b.getEmojiPadding();
        b04 b04Var = anaVar.b;
        if (emojiPadding > 0) {
            b04Var.m(true);
        } else if (b04Var.w) {
            b04Var.l();
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        e38.f(this.S1).n(this, e38.E3);
    }

    @Override
    public final void q(d55 d55Var) {
        this.X1 = d55Var;
    }

    @Override
    public final void show() {
        ana anaVar = this.n2;
        if (anaVar != null) {
            anaVar.b.v();
        }
        super.show();
    }
}
