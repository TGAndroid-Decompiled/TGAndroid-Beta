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
public class laa extends lz0 implements as7, wy4 {
    public final boolean O1;
    public final int P1;
    public final long Q1;
    public final boolean R1;
    public final boolean S1;
    public final TL_stars.StarGift T1;
    public ty4 U1;
    public final yz4 V1;
    public final String W1;
    public final Runnable X1;
    public final faa Y1;
    public final LinearLayout Z1;
    public final long a2;
    public final em1 b2;
    public final TLRPC.MessageAction c2;
    public final t87 d2;
    public final LinearLayout e2;
    public final a61 f2;
    public final FrameLayout g2;
    public boolean h2;
    public boolean i2;
    public boolean j2;
    public final gaa k2;
    public lfc l2;
    public int m2;
    public final mo2[] n2;
    public boolean o2;
    public final y25 p2;

    public laa(android.content.Context r37, int r38, final org.telegram.tgnet.tl.TL_stars.StarGift r39, final defpackage.yz4 r40, long r41, java.lang.Runnable r43, final boolean r44, final boolean r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.laa.<init>(android.content.Context, int, org.telegram.tgnet.tl.TL_stars$StarGift, yz4, long, java.lang.Runnable, boolean, boolean):void");
    }

    @Override
    public final lc9 B0(mc9 mc9Var) {
        lfc lfcVar = new lfc(this.j1, getContext(), this.P1, 0, true, new aaa(this, (byte) 0), this.H0);
        this.l2 = lfcVar;
        lfcVar.r = false;
        return lfcVar;
    }

    @Override
    public final CharSequence E0() {
        int i;
        if (this.O1) {
            i = 2131749876;
        } else {
            i = 2131749882;
        }
        return pf6.M0(i, null);
    }

    public final TLRPC.TL_textWithEntities T0() {
        if (zg7.s1(this.P1).M1(this.Q1) > 0) {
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

    public b41 U0() {
        e S = LaunchActivity.S();
        if (S == null) {
            return null;
        }
        return b41.b0(S);
    }

    public final void V0(boolean z) {
        int i = this.P1;
        zg7 s1 = zg7.s1(i);
        long j = this.Q1;
        TLRPC.UserFull Y1 = s1.Y1(j);
        TLObject b2 = zg7.s1(i).b2(j);
        int i2 = 0;
        if (Y1 != null && (b2 instanceof TLRPC.User)) {
            TLRPC.User user = (TLRPC.User) b2;
            user.premium = true;
            zg7.s1(i).h4(user, true, false);
            es7.f(i).k(es7.E0, Long.valueOf(user.id), Y1);
        }
        e eVar = this.n1;
        if (eVar != null) {
            ArrayList arrayList = new ArrayList(((LaunchActivity) eVar.getParentActivity()).N().getFragmentStack());
            ro5 parentLayout = eVar.getParentLayout();
            int size = arrayList.size();
            bw1 bw1Var = null;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                e eVar2 = (e) obj;
                if (eVar2 instanceof bw1) {
                    bw1Var = (bw1) eVar2;
                    if (bw1Var.a() != j) {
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
            if (bw1Var == null || bw1Var.a() != j) {
                ((ActionBarLayout) parentLayout).T(new bw1(ny6.k(j, "user_id")), true);
            }
        }
        dismiss();
    }

    public final void W0(boolean z) {
        CharSequence charSequence;
        long j;
        String str;
        ty4 ty4Var = this.U1;
        int i = this.P1;
        a61 a61Var = this.f2;
        if (ty4Var != null) {
            int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
            boolean g = this.U1.g(currentTime);
            ty4 ty4Var2 = this.U1;
            if (g) {
                int i2 = ty4Var2.d.auction_start_date - currentTime;
                a61Var.i(pf6.M0(2131750293, null), z, true);
                a61Var.g(pf6.a0(null, null, 2131750288, pf6.c0(i2)), z);
                return;
            }
            TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = ty4Var2.f;
            if (tL_starGiftAuctionState != null) {
                int i3 = tL_starGiftAuctionState.end_date - currentTime;
                a61Var.i(pf6.M0(2131750298, null), z, true);
                a61Var.g(pf6.a0(null, null, 2131750274, pf6.c0(i3)), z);
                return;
            }
            a61Var.i(pf6.M0(2131750298, null), z, true);
            a61Var.g(null, z);
            return;
        }
        TL_stars.StarGift starGift = this.T1;
        mo2[] mo2VarArr = this.n2;
        if (starGift != null) {
            long j2 = c3b.v(i, false).m().amount;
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
            a61Var.i(f5b.Z0(false, pf6.H(',', str, (int) j6), mo2VarArr), z, true);
            if (c3b.v(i, false).e && j6 > j2) {
                a61Var.g(pf6.H(',', "Gift2SendYourBalance", (int) j2), z);
                return;
            } else {
                a61Var.g(null, z);
                return;
            }
        }
        yz4 yz4Var = this.V1;
        if (yz4Var != null) {
            if (this.j2) {
                a61Var.i(f5b.U0(pf6.a0(null, null, 2131749932, pf6.E(yz4Var.g(), ',')), 1.0f, mo2VarArr), z, true);
                mo2VarArr[0].H = 0.85f;
                charSequence = null;
            } else {
                charSequence = null;
                a61Var.i(new SpannableStringBuilder(pf6.a0(null, null, 2131749933, yz4Var.c())), z, true);
            }
            a61Var.g(charSequence, z);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.z3) {
            W0(true);
            lfc lfcVar = this.l2;
            if (lfcVar != null && this.V1 != null) {
                lfcVar.O(true);
            }
        }
    }

    @Override
    public final void dismiss() {
        gaa gaaVar = this.k2;
        int emojiPadding = gaaVar.b.getEmojiPadding();
        nv3 nv3Var = gaaVar.b;
        if (emojiPadding > 0) {
            nv3Var.m(true);
        } else if (nv3Var.w) {
            nv3Var.l();
        } else {
            nv3Var.u();
            if (this.U1 != null) {
                xy4.c(this.P1).n(this.U1.b, this);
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
                int v0 = xtb.v0(xtb.h5, this.H0);
                Drawable background = linearLayout.getBackground();
                if ((background instanceof InsetDrawable) && (((InsetDrawable) background).getDrawable() instanceof ColorDrawable)) {
                    ColorDrawable colorDrawable = (ColorDrawable) ((InsetDrawable) background).getDrawable();
                    if (colorDrawable.getColor() != v0) {
                        colorDrawable.setColor(v0);
                        linearLayout.invalidate();
                    }
                } else {
                    ColorDrawable colorDrawable2 = new ColorDrawable(v0);
                    int i = this.s0;
                    linearLayout.setBackground(new InsetDrawable((Drawable) colorDrawable2, i, 0, i, 0));
                }
            }
            y25 y25Var = this.p2;
            if (y25Var != null) {
                y25Var.a(xtb.v0(xtb.h5, this.H0));
                ViewGroup viewGroup = this.b;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        es7.f(this.P1).b(this, es7.z3);
    }

    @Override
    public final void onBackPressed() {
        gaa gaaVar = this.k2;
        int emojiPadding = gaaVar.b.getEmojiPadding();
        nv3 nv3Var = gaaVar.b;
        if (emojiPadding > 0) {
            nv3Var.m(true);
        } else if (nv3Var.w) {
            nv3Var.l();
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        es7.f(this.P1).n(this, es7.z3);
    }

    @Override
    public final void q(ty4 ty4Var) {
        this.U1 = ty4Var;
    }

    @Override
    public final void show() {
        gaa gaaVar = this.k2;
        if (gaaVar != null) {
            gaaVar.b.v();
        }
        super.show();
    }
}
