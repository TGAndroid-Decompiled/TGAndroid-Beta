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
public class v9a extends zy0 implements jr7, cy4 {
    public final boolean O1;
    public final int P1;
    public final long Q1;
    public final boolean R1;
    public final boolean S1;
    public final TL_stars.StarGift T1;
    public zx4 U1;
    public final ez4 V1;
    public final String W1;
    public final Runnable X1;
    public final p9a Y1;
    public final LinearLayout Z1;
    public final long a2;
    public final rl1 b2;
    public final TLRPC.MessageAction c2;
    public final a87 d2;
    public final LinearLayout e2;
    public final o51 f2;
    public final FrameLayout g2;
    public boolean h2;
    public boolean i2;
    public boolean j2;
    public final q9a k2;
    public oec l2;
    public int m2;
    public final zn2[] n2;
    public boolean o2;
    public final e25 p2;

    public v9a(android.content.Context r37, int r38, final org.telegram.tgnet.tl.TL_stars.StarGift r39, final defpackage.ez4 r40, long r41, java.lang.Runnable r43, final boolean r44, final boolean r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v9a.<init>(android.content.Context, int, org.telegram.tgnet.tl.TL_stars$StarGift, ez4, long, java.lang.Runnable, boolean, boolean):void");
    }

    @Override
    public final sb9 B0(tb9 tb9Var) {
        oec oecVar = new oec(this.j1, getContext(), this.P1, 0, true, new k9a(this, (byte) 0), this.H0);
        this.l2 = oecVar;
        oecVar.r = false;
        return oecVar;
    }

    @Override
    public final CharSequence E0() {
        int i;
        if (this.O1) {
            i = 2131749876;
        } else {
            i = 2131749882;
        }
        return ve6.M0(i, null);
    }

    public final TLRPC.TL_textWithEntities T0() {
        if (fg7.s1(this.P1).M1(this.Q1) > 0) {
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

    public p31 U0() {
        e S = LaunchActivity.S();
        if (S == null) {
            return null;
        }
        return p31.b0(S);
    }

    public final void V0(boolean z) {
        int i = this.P1;
        fg7 s1 = fg7.s1(i);
        long j = this.Q1;
        TLRPC.UserFull Y1 = s1.Y1(j);
        TLObject b2 = fg7.s1(i).b2(j);
        int i2 = 0;
        if (Y1 != null && (b2 instanceof TLRPC.User)) {
            TLRPC.User user = (TLRPC.User) b2;
            user.premium = true;
            fg7.s1(i).i4(user, true, false);
            nr7.f(i).k(nr7.E0, Long.valueOf(user.id), Y1);
        }
        e eVar = this.n1;
        if (eVar != null) {
            ArrayList arrayList = new ArrayList(((LaunchActivity) eVar.getParentActivity()).N().getFragmentStack());
            xn5 parentLayout = eVar.getParentLayout();
            int size = arrayList.size();
            ov1 ov1Var = null;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                e eVar2 = (e) obj;
                if (eVar2 instanceof ov1) {
                    ov1Var = (ov1) eVar2;
                    if (ov1Var.a() != j) {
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
            if (ov1Var == null || ov1Var.a() != j) {
                ((ActionBarLayout) parentLayout).T(new ov1(sw6.k(j, "user_id")), true);
            }
        }
        dismiss();
    }

    public final void W0(boolean z) {
        CharSequence charSequence;
        long j;
        String str;
        zx4 zx4Var = this.U1;
        int i = this.P1;
        o51 o51Var = this.f2;
        if (zx4Var != null) {
            int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
            boolean g = this.U1.g(currentTime);
            zx4 zx4Var2 = this.U1;
            if (g) {
                int i2 = zx4Var2.d.auction_start_date - currentTime;
                o51Var.i(ve6.M0(2131750293, null), z, true);
                o51Var.g(ve6.a0(null, null, 2131750288, ve6.c0(i2)), z);
                return;
            }
            TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = zx4Var2.f;
            if (tL_starGiftAuctionState != null) {
                int i3 = tL_starGiftAuctionState.end_date - currentTime;
                o51Var.i(ve6.M0(2131750298, null), z, true);
                o51Var.g(ve6.a0(null, null, 2131750274, ve6.c0(i3)), z);
                return;
            }
            o51Var.i(ve6.M0(2131750298, null), z, true);
            o51Var.g(null, z);
            return;
        }
        TL_stars.StarGift starGift = this.T1;
        zn2[] zn2VarArr = this.n2;
        if (starGift != null) {
            long j2 = i2b.v(i, false).m().amount;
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
            o51Var.i(l4b.Y0(false, ve6.H(',', str, (int) j6), zn2VarArr), z, true);
            if (i2b.v(i, false).e && j6 > j2) {
                o51Var.g(ve6.H(',', "Gift2SendYourBalance", (int) j2), z);
                return;
            } else {
                o51Var.g(null, z);
                return;
            }
        }
        ez4 ez4Var = this.V1;
        if (ez4Var != null) {
            if (this.j2) {
                o51Var.i(l4b.T0(ve6.a0(null, null, 2131749932, ve6.E(ez4Var.g(), ',')), 1.0f, zn2VarArr), z, true);
                zn2VarArr[0].H = 0.85f;
                charSequence = null;
            } else {
                charSequence = null;
                o51Var.i(new SpannableStringBuilder(ve6.a0(null, null, 2131749933, ez4Var.c())), z, true);
            }
            o51Var.g(charSequence, z);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == nr7.z3) {
            W0(true);
            oec oecVar = this.l2;
            if (oecVar != null && this.V1 != null) {
                oecVar.O(true);
            }
        }
    }

    @Override
    public final void dismiss() {
        q9a q9aVar = this.k2;
        int emojiPadding = q9aVar.b.getEmojiPadding();
        uu3 uu3Var = q9aVar.b;
        if (emojiPadding > 0) {
            uu3Var.m(true);
        } else if (uu3Var.w) {
            uu3Var.l();
        } else {
            uu3Var.u();
            if (this.U1 != null) {
                dy4.c(this.P1).n(this.U1.b, this);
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
                int v0 = ctb.v0(ctb.h5, this.H0);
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
            e25 e25Var = this.p2;
            if (e25Var != null) {
                e25Var.a(ctb.v0(ctb.h5, this.H0));
                ViewGroup viewGroup = this.b;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        nr7.f(this.P1).b(this, nr7.z3);
    }

    @Override
    public final void onBackPressed() {
        q9a q9aVar = this.k2;
        int emojiPadding = q9aVar.b.getEmojiPadding();
        uu3 uu3Var = q9aVar.b;
        if (emojiPadding > 0) {
            uu3Var.m(true);
        } else if (uu3Var.w) {
            uu3Var.l();
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        nr7.f(this.P1).n(this, nr7.z3);
    }

    @Override
    public final void q(zx4 zx4Var) {
        this.U1 = zx4Var;
    }

    @Override
    public final void show() {
        q9a q9aVar = this.k2;
        if (q9aVar != null) {
            q9aVar.b.v();
        }
        super.show();
    }
}
