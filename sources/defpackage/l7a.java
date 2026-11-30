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
public class l7a extends oy0 implements ap7, kw4 {
    public final boolean S1;
    public final int T1;
    public final long U1;
    public final boolean V1;
    public final boolean W1;
    public final TL_stars.StarGift X1;
    public hw4 Y1;
    public final mx4 Z1;
    public final String a2;
    public final Runnable b2;
    public final f7a c2;
    public final LinearLayout d2;
    public final long e2;
    public final fl1 f2;
    public final TLRPC.MessageAction g2;
    public final y57 h2;
    public final LinearLayout i2;
    public final d51 j2;
    public final FrameLayout k2;
    public boolean l2;
    public boolean m2;
    public boolean n2;
    public final g7a o2;
    public ccc p2;
    public int q2;
    public final fn2[] r2;
    public boolean s2;
    public final l05 t2;

    public l7a(android.content.Context r37, int r38, final org.telegram.tgnet.tl.TL_stars.StarGift r39, final defpackage.mx4 r40, long r41, java.lang.Runnable r43, final boolean r44, final boolean r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l7a.<init>(android.content.Context, int, org.telegram.tgnet.tl.TL_stars$StarGift, mx4, long, java.lang.Runnable, boolean, boolean):void");
    }

    @Override
    public final k99 H0(l99 l99Var) {
        ccc cccVar = new ccc(this.n1, getContext(), this.T1, 0, true, new a7a(this, (byte) 0), this.J0);
        this.p2 = cccVar;
        cccVar.r = false;
        return cccVar;
    }

    @Override
    public final CharSequence K0() {
        int i;
        if (this.S1) {
            i = 2131749876;
        } else {
            i = 2131749882;
        }
        return sc6.M0(i, null);
    }

    public final TLRPC.TL_textWithEntities Z0() {
        if (ce7.s1(this.T1).M1(this.U1) > 0) {
            return null;
        }
        TLRPC.MessageAction messageAction = this.g2;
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

    public e31 a1() {
        e S = LaunchActivity.S();
        if (S == null) {
            return null;
        }
        return e31.b0(S);
    }

    public final void b1(boolean z) {
        int i = this.T1;
        ce7 s1 = ce7.s1(i);
        long j = this.U1;
        TLRPC.UserFull Y1 = s1.Y1(j);
        TLObject b2 = ce7.s1(i).b2(j);
        int i2 = 0;
        if (Y1 != null && (b2 instanceof TLRPC.User)) {
            TLRPC.User user = (TLRPC.User) b2;
            user.premium = true;
            ce7.s1(i).i4(user, true, false);
            ep7.f(i).k(ep7.E0, Long.valueOf(user.id), Y1);
        }
        e eVar = this.r1;
        if (eVar != null) {
            ArrayList arrayList = new ArrayList(((LaunchActivity) eVar.getParentActivity()).N().getFragmentStack());
            vl5 parentLayout = eVar.getParentLayout();
            int size = arrayList.size();
            cv1 cv1Var = null;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                e eVar2 = (e) obj;
                if (eVar2 instanceof cv1) {
                    cv1Var = (cv1) eVar2;
                    if (cv1Var.a() != j) {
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
            if (cv1Var == null || cv1Var.a() != j) {
                ((ActionBarLayout) parentLayout).T(new cv1(uv6.k(j, "user_id")), true);
            }
        }
        dismiss();
    }

    public final void c1(boolean z) {
        CharSequence charSequence;
        long j;
        String str;
        hw4 hw4Var = this.Y1;
        int i = this.T1;
        d51 d51Var = this.j2;
        if (hw4Var != null) {
            int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
            boolean g = this.Y1.g(currentTime);
            hw4 hw4Var2 = this.Y1;
            if (g) {
                int i2 = hw4Var2.d.auction_start_date - currentTime;
                d51Var.i(sc6.M0(2131750293, null), z, true);
                d51Var.g(sc6.a0(null, null, 2131750288, sc6.c0(i2)), z);
                return;
            }
            TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = hw4Var2.f;
            if (tL_starGiftAuctionState != null) {
                int i3 = tL_starGiftAuctionState.end_date - currentTime;
                d51Var.i(sc6.M0(2131750298, null), z, true);
                d51Var.g(sc6.a0(null, null, 2131750274, sc6.c0(i3)), z);
                return;
            }
            d51Var.i(sc6.M0(2131750298, null), z, true);
            d51Var.g(null, z);
            return;
        }
        TL_stars.StarGift starGift = this.X1;
        fn2[] fn2VarArr = this.r2;
        if (starGift != null) {
            long j2 = wza.v(i, false).m().amount;
            long j3 = starGift.stars;
            long j4 = 0;
            if (this.m2) {
                j = starGift.upgrade_stars;
            } else {
                j = 0;
            }
            long j5 = j3 + j;
            if (!TextUtils.isEmpty(this.o2.getText())) {
                j4 = this.e2;
            }
            long j6 = j5 + j4;
            if (this.S1) {
                str = "Gift2SendSelf";
            } else {
                str = "Gift2Send";
            }
            d51Var.i(b2b.Y0(false, sc6.H(',', str, (int) j6), fn2VarArr), z, true);
            if (wza.v(i, false).e && j6 > j2) {
                d51Var.g(sc6.H(',', "Gift2SendYourBalance", (int) j2), z);
                return;
            } else {
                d51Var.g(null, z);
                return;
            }
        }
        mx4 mx4Var = this.Z1;
        if (mx4Var != null) {
            if (this.n2) {
                d51Var.i(b2b.T0(sc6.a0(null, null, 2131749932, sc6.E(mx4Var.g(), ',')), 1.0f, fn2VarArr), z, true);
                fn2VarArr[0].H = 0.85f;
                charSequence = null;
            } else {
                charSequence = null;
                d51Var.i(new SpannableStringBuilder(sc6.a0(null, null, 2131749933, mx4Var.c())), z, true);
            }
            d51Var.g(charSequence, z);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ep7.A3) {
            c1(true);
            ccc cccVar = this.p2;
            if (cccVar != null && this.Z1 != null) {
                cccVar.O(true);
            }
        }
    }

    @Override
    public final void dismiss() {
        g7a g7aVar = this.o2;
        int emojiPadding = g7aVar.b.getEmojiPadding();
        vt3 vt3Var = g7aVar.b;
        if (emojiPadding > 0) {
            vt3Var.k(true);
        } else if (vt3Var.w) {
            vt3Var.d();
        } else {
            vt3Var.r();
            if (this.Y1 != null) {
                lw4.c(this.T1).n(this.Y1.b, this);
            }
            this.s2 = true;
            super.dismiss();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ep7.f(this.T1).b(this, ep7.A3);
    }

    @Override
    public final void onBackPressed() {
        g7a g7aVar = this.o2;
        int emojiPadding = g7aVar.b.getEmojiPadding();
        vt3 vt3Var = g7aVar.b;
        if (emojiPadding > 0) {
            vt3Var.k(true);
        } else if (vt3Var.w) {
            vt3Var.d();
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ep7.f(this.T1).n(this, ep7.A3);
    }

    @Override
    public final void p0() {
        try {
            super.p0();
            LinearLayout linearLayout = this.i2;
            if (linearLayout != null) {
                int v0 = pqb.v0(pqb.h5, this.J0);
                Drawable background = linearLayout.getBackground();
                if ((background instanceof InsetDrawable) && (((InsetDrawable) background).getDrawable() instanceof ColorDrawable)) {
                    ColorDrawable colorDrawable = (ColorDrawable) ((InsetDrawable) background).getDrawable();
                    if (colorDrawable.getColor() != v0) {
                        colorDrawable.setColor(v0);
                        linearLayout.invalidate();
                    }
                } else {
                    ColorDrawable colorDrawable2 = new ColorDrawable(v0);
                    int i = this.u0;
                    linearLayout.setBackground(new InsetDrawable((Drawable) colorDrawable2, i, 0, i, 0));
                }
            }
            l05 l05Var = this.t2;
            if (l05Var != null) {
                l05Var.a(pqb.v0(pqb.h5, this.J0));
                ViewGroup viewGroup = this.b;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override
    public final void q(hw4 hw4Var) {
        this.Y1 = hw4Var;
    }

    @Override
    public final void show() {
        g7a g7aVar = this.o2;
        if (g7aVar != null) {
            g7aVar.b.s();
        }
        super.show();
    }

    @Override
    public final void x() {
        this.n1.c0();
    }
}
