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
public class kaa extends lz0 implements zr7, vy4 {
    public final boolean O1;
    public final int P1;
    public final long Q1;
    public final boolean R1;
    public final boolean S1;
    public final TL_stars.StarGift T1;
    public sy4 U1;
    public final xz4 V1;
    public final String W1;
    public final Runnable X1;
    public final eaa Y1;
    public final LinearLayout Z1;
    public final long a2;
    public final em1 b2;
    public final TLRPC.MessageAction c2;
    public final s87 d2;
    public final LinearLayout e2;
    public final a61 f2;
    public final FrameLayout g2;
    public boolean h2;
    public boolean i2;
    public boolean j2;
    public final faa k2;
    public kfc l2;
    public int m2;
    public final mo2[] n2;
    public boolean o2;
    public final x25 p2;

    public kaa(android.content.Context r37, int r38, final org.telegram.tgnet.tl.TL_stars.StarGift r39, final defpackage.xz4 r40, long r41, java.lang.Runnable r43, final boolean r44, final boolean r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kaa.<init>(android.content.Context, int, org.telegram.tgnet.tl.TL_stars$StarGift, xz4, long, java.lang.Runnable, boolean, boolean):void");
    }

    @Override
    public final kc9 B0(lc9 lc9Var) {
        kfc kfcVar = new kfc(this.j1, getContext(), this.P1, 0, true, new z9a(this, (byte) 0), this.H0);
        this.l2 = kfcVar;
        kfcVar.r = false;
        return kfcVar;
    }

    @Override
    public final CharSequence E0() {
        int i;
        if (this.O1) {
            i = 2131749876;
        } else {
            i = 2131749882;
        }
        return of6.M0(i, null);
    }

    public final TLRPC.TL_textWithEntities T0() {
        if (yg7.s1(this.P1).M1(this.Q1) > 0) {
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
        yg7 s1 = yg7.s1(i);
        long j = this.Q1;
        TLRPC.UserFull Y1 = s1.Y1(j);
        TLObject b2 = yg7.s1(i).b2(j);
        int i2 = 0;
        if (Y1 != null && (b2 instanceof TLRPC.User)) {
            TLRPC.User user = (TLRPC.User) b2;
            user.premium = true;
            yg7.s1(i).h4(user, true, false);
            ds7.f(i).k(ds7.E0, Long.valueOf(user.id), Y1);
        }
        e eVar = this.n1;
        if (eVar != null) {
            ArrayList arrayList = new ArrayList(((LaunchActivity) eVar.getParentActivity()).N().getFragmentStack());
            qo5 parentLayout = eVar.getParentLayout();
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
                ((ActionBarLayout) parentLayout).T(new bw1(my6.k(j, "user_id")), true);
            }
        }
        dismiss();
    }

    public final void W0(boolean z) {
        CharSequence charSequence;
        long j;
        String str;
        sy4 sy4Var = this.U1;
        int i = this.P1;
        a61 a61Var = this.f2;
        if (sy4Var != null) {
            int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
            boolean g = this.U1.g(currentTime);
            sy4 sy4Var2 = this.U1;
            if (g) {
                int i2 = sy4Var2.d.auction_start_date - currentTime;
                a61Var.i(of6.M0(2131750293, null), z, true);
                a61Var.g(of6.a0(null, null, 2131750288, of6.c0(i2)), z);
                return;
            }
            TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = sy4Var2.f;
            if (tL_starGiftAuctionState != null) {
                int i3 = tL_starGiftAuctionState.end_date - currentTime;
                a61Var.i(of6.M0(2131750298, null), z, true);
                a61Var.g(of6.a0(null, null, 2131750274, of6.c0(i3)), z);
                return;
            }
            a61Var.i(of6.M0(2131750298, null), z, true);
            a61Var.g(null, z);
            return;
        }
        TL_stars.StarGift starGift = this.T1;
        mo2[] mo2VarArr = this.n2;
        if (starGift != null) {
            long j2 = b3b.v(i, false).m().amount;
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
            a61Var.i(e5b.Z0(false, of6.H(',', str, (int) j6), mo2VarArr), z, true);
            if (b3b.v(i, false).e && j6 > j2) {
                a61Var.g(of6.H(',', "Gift2SendYourBalance", (int) j2), z);
                return;
            } else {
                a61Var.g(null, z);
                return;
            }
        }
        xz4 xz4Var = this.V1;
        if (xz4Var != null) {
            if (this.j2) {
                a61Var.i(e5b.U0(of6.a0(null, null, 2131749932, of6.E(xz4Var.g(), ',')), 1.0f, mo2VarArr), z, true);
                mo2VarArr[0].H = 0.85f;
                charSequence = null;
            } else {
                charSequence = null;
                a61Var.i(new SpannableStringBuilder(of6.a0(null, null, 2131749933, xz4Var.c())), z, true);
            }
            a61Var.g(charSequence, z);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ds7.z3) {
            W0(true);
            kfc kfcVar = this.l2;
            if (kfcVar != null && this.V1 != null) {
                kfcVar.O(true);
            }
        }
    }

    @Override
    public final void dismiss() {
        faa faaVar = this.k2;
        int emojiPadding = faaVar.b.getEmojiPadding();
        nv3 nv3Var = faaVar.b;
        if (emojiPadding > 0) {
            nv3Var.m(true);
        } else if (nv3Var.w) {
            nv3Var.l();
        } else {
            nv3Var.u();
            if (this.U1 != null) {
                wy4.c(this.P1).n(this.U1.b, this);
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
                int v0 = wtb.v0(wtb.h5, this.H0);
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
            x25 x25Var = this.p2;
            if (x25Var != null) {
                x25Var.a(wtb.v0(wtb.h5, this.H0));
                ViewGroup viewGroup = this.b;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ds7.f(this.P1).b(this, ds7.z3);
    }

    @Override
    public final void onBackPressed() {
        faa faaVar = this.k2;
        int emojiPadding = faaVar.b.getEmojiPadding();
        nv3 nv3Var = faaVar.b;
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
        ds7.f(this.P1).n(this, ds7.z3);
    }

    @Override
    public final void q(sy4 sy4Var) {
        this.U1 = sy4Var;
    }

    @Override
    public final void show() {
        faa faaVar = this.k2;
        if (faaVar != null) {
            faaVar.b.v();
        }
        super.show();
    }
}
