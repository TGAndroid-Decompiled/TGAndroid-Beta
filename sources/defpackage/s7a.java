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
public class s7a extends nz0 implements kp7, fx4 {
    public final boolean S1;
    public final int T1;
    public final long U1;
    public final boolean V1;
    public final boolean W1;
    public final TL_stars.StarGift X1;
    public cx4 Y1;
    public final iy4 Z1;
    public final String a2;
    public final Runnable b2;
    public final m7a c2;
    public final LinearLayout d2;
    public final long e2;
    public final dm1 f2;
    public final TLRPC.MessageAction g2;
    public final s67 h2;
    public final LinearLayout i2;
    public final c61 j2;
    public final FrameLayout k2;
    public boolean l2;
    public boolean m2;
    public boolean n2;
    public final n7a o2;
    public ncc p2;
    public int q2;
    public final do2[] r2;
    public boolean s2;
    public final h15 t2;

    public s7a(android.content.Context r37, int r38, final org.telegram.tgnet.tl.TL_stars.StarGift r39, final defpackage.iy4 r40, long r41, java.lang.Runnable r43, final boolean r44, final boolean r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s7a.<init>(android.content.Context, int, org.telegram.tgnet.tl.TL_stars$StarGift, iy4, long, java.lang.Runnable, boolean, boolean):void");
    }

    @Override
    public final t99 H0(u99 u99Var) {
        ncc nccVar = new ncc(this.n1, getContext(), this.T1, 0, true, new h7a(this, (byte) 0), this.J0);
        this.p2 = nccVar;
        nccVar.r = false;
        return nccVar;
    }

    @Override
    public final CharSequence K0() {
        int i;
        if (this.S1) {
            i = 2131749852;
        } else {
            i = 2131749858;
        }
        return nd6.M0(i, null);
    }

    public final TLRPC.TL_textWithEntities Z0() {
        if (ye7.t1(this.T1).N1(this.U1) > 0) {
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

    public d41 a1() {
        e S = LaunchActivity.S();
        if (S == null) {
            return null;
        }
        return d41.b0(S);
    }

    public final void b1(boolean z) {
        int i = this.T1;
        ye7 t1 = ye7.t1(i);
        long j = this.U1;
        TLRPC.UserFull Z1 = t1.Z1(j);
        TLObject c2 = ye7.t1(i).c2(j);
        int i2 = 0;
        if (Z1 != null && (c2 instanceof TLRPC.User)) {
            TLRPC.User user = (TLRPC.User) c2;
            user.premium = true;
            ye7.t1(i).j4(user, true, false);
            op7.f(i).k(op7.E0, Long.valueOf(user.id), Z1);
        }
        e eVar = this.r1;
        if (eVar != null) {
            ArrayList arrayList = new ArrayList(((LaunchActivity) eVar.getParentActivity()).N().getFragmentStack());
            qm5 parentLayout = eVar.getParentLayout();
            int size = arrayList.size();
            zv1 zv1Var = null;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                e eVar2 = (e) obj;
                if (eVar2 instanceof zv1) {
                    zv1Var = (zv1) eVar2;
                    if (zv1Var.a() != j) {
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
            if (zv1Var == null || zv1Var.a() != j) {
                ((ActionBarLayout) parentLayout).T(new zv1(ow6.k(j, "user_id")), true);
            }
        }
        dismiss();
    }

    public final void c1(boolean z) {
        CharSequence charSequence;
        long j;
        String str;
        cx4 cx4Var = this.Y1;
        int i = this.T1;
        c61 c61Var = this.j2;
        if (cx4Var != null) {
            int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
            boolean g = this.Y1.g(currentTime);
            cx4 cx4Var2 = this.Y1;
            if (g) {
                int i2 = cx4Var2.d.auction_start_date - currentTime;
                c61Var.i(nd6.M0(2131750269, null), z, true);
                c61Var.g(nd6.a0(null, null, 2131750264, nd6.c0(i2)), z);
                return;
            }
            TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = cx4Var2.f;
            if (tL_starGiftAuctionState != null) {
                int i3 = tL_starGiftAuctionState.end_date - currentTime;
                c61Var.i(nd6.M0(2131750274, null), z, true);
                c61Var.g(nd6.a0(null, null, 2131750250, nd6.c0(i3)), z);
                return;
            }
            c61Var.i(nd6.M0(2131750274, null), z, true);
            c61Var.g(null, z);
            return;
        }
        TL_stars.StarGift starGift = this.X1;
        do2[] do2VarArr = this.r2;
        if (starGift != null) {
            long j2 = e0b.v(i, false).m().amount;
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
            c61Var.i(h2b.Z0(false, nd6.H(',', str, (int) j6), do2VarArr), z, true);
            if (e0b.v(i, false).e && j6 > j2) {
                c61Var.g(nd6.H(',', "Gift2SendYourBalance", (int) j2), z);
                return;
            } else {
                c61Var.g(null, z);
                return;
            }
        }
        iy4 iy4Var = this.Z1;
        if (iy4Var != null) {
            if (this.n2) {
                c61Var.i(h2b.U0(nd6.a0(null, null, 2131749908, nd6.E(iy4Var.g(), ',')), 1.0f, do2VarArr), z, true);
                do2VarArr[0].H = 0.85f;
                charSequence = null;
            } else {
                charSequence = null;
                c61Var.i(new SpannableStringBuilder(nd6.a0(null, null, 2131749909, iy4Var.c())), z, true);
            }
            c61Var.g(charSequence, z);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.z3) {
            c1(true);
            ncc nccVar = this.p2;
            if (nccVar != null && this.Z1 != null) {
                nccVar.O(true);
            }
        }
    }

    @Override
    public final void dismiss() {
        n7a n7aVar = this.o2;
        int emojiPadding = n7aVar.b.getEmojiPadding();
        uu3 uu3Var = n7aVar.b;
        if (emojiPadding > 0) {
            uu3Var.k(true);
        } else if (uu3Var.w) {
            uu3Var.d();
        } else {
            uu3Var.r();
            if (this.Y1 != null) {
                gx4.c(this.T1).n(this.Y1.b, this);
            }
            this.s2 = true;
            super.dismiss();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        op7.f(this.T1).b(this, op7.z3);
    }

    @Override
    public final void onBackPressed() {
        n7a n7aVar = this.o2;
        int emojiPadding = n7aVar.b.getEmojiPadding();
        uu3 uu3Var = n7aVar.b;
        if (emojiPadding > 0) {
            uu3Var.k(true);
        } else if (uu3Var.w) {
            uu3Var.d();
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        op7.f(this.T1).n(this, op7.z3);
    }

    @Override
    public final void q(cx4 cx4Var) {
        this.Y1 = cx4Var;
    }

    @Override
    public final void q0() {
        try {
            super.q0();
            LinearLayout linearLayout = this.i2;
            if (linearLayout != null) {
                int v0 = brb.v0(brb.h5, this.J0);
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
            h15 h15Var = this.t2;
            if (h15Var != null) {
                h15Var.a(brb.v0(brb.h5, this.J0));
                ViewGroup viewGroup = this.b;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void show() {
        n7a n7aVar = this.o2;
        if (n7aVar != null) {
            n7aVar.b.s();
        }
        super.show();
    }

    @Override
    public final void w() {
        this.n1.c0();
    }
}
