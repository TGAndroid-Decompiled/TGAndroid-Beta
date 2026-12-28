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
public class dda extends d01 implements uv7, f15 {
    public final boolean R1;
    public final int S1;
    public final long T1;
    public final boolean U1;
    public final boolean V1;
    public final TL_stars.StarGift W1;
    public c15 X1;
    public final o35 Y1;
    public final String Z1;
    public final Runnable a2;
    public final xca b2;
    public final LinearLayout c2;
    public final long d2;
    public final ob2 e2;
    public final ibc f2;
    public final xa7 g2;
    public final LinearLayout h2;
    public final v61 i2;
    public final FrameLayout j2;
    public boolean k2;
    public boolean l2;
    public boolean m2;
    public final yca n2;
    public o4f o2;
    public int p2;
    public final so2[] q2;
    public boolean r2;
    public final z65 s2;

    public dda(android.content.Context r37, int r38, final org.telegram.tgnet.tl.TL_stars.StarGift r39, final defpackage.o35 r40, long r41, java.lang.Runnable r43, final boolean r44, final boolean r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dda.<init>(android.content.Context, int, org.telegram.tgnet.tl.TL_stars$StarGift, o35, long, java.lang.Runnable, boolean, boolean):void");
    }

    @Override
    public final jf9 C0(kf9 kf9Var) {
        o4f o4fVar = new o4f(this.m1, getContext(), this.S1, 0, true, new sca(this, (byte) 0), this.K0);
        this.o2 = o4fVar;
        o4fVar.r = false;
        return o4fVar;
    }

    @Override
    public final CharSequence F0() {
        int i;
        if (this.R1) {
            i = 2131749804;
        } else {
            i = 2131749810;
        }
        return ki6.M0(i, null);
    }

    public final TLRPC.TL_textWithEntities U0() {
        if (gj7.w1(this.S1).Q1(this.T1) > 0) {
            return null;
        }
        ibc ibcVar = this.f2;
        if (ibcVar instanceof cec) {
            return ((cec) ibcVar).message;
        }
        if (ibcVar instanceof mcc) {
            return ((mcc) ibcVar).message;
        }
        if (!(ibcVar instanceof ncc)) {
            return null;
        }
        return ((ncc) ibcVar).message;
    }

    public u41 V0() {
        e T = LaunchActivity.T();
        if (T == null) {
            return null;
        }
        return u41.b0(T);
    }

    public final void W0(boolean z) {
        int i = this.S1;
        gj7 w1 = gj7.w1(i);
        long j = this.T1;
        rzc c2 = w1.c2(j);
        TLObject f2 = gj7.w1(i).f2(j);
        int i2 = 0;
        if (c2 != null && (f2 instanceof qzc)) {
            qzc qzcVar = (qzc) f2;
            qzcVar.premium = true;
            gj7.w1(i).p4(qzcVar, true, false);
            yv7.f(i).k(yv7.G0, Long.valueOf(qzcVar.id), c2);
        }
        e eVar = this.q1;
        if (eVar != null) {
            ArrayList arrayList = new ArrayList(((LaunchActivity) eVar.getParentActivity()).O().getFragmentStack());
            jr5 parentLayout = eVar.getParentLayout();
            int size = arrayList.size();
            yv1 yv1Var = null;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                e eVar2 = (e) obj;
                if (eVar2 instanceof yv1) {
                    yv1Var = (yv1) eVar2;
                    if (yv1Var.a() != j) {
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
            if (yv1Var == null || yv1Var.a() != j) {
                ((ActionBarLayout) parentLayout).T(new yv1(ss6.k(j, "user_id")), true);
            }
        }
        dismiss();
    }

    public final void X0(boolean z) {
        CharSequence charSequence;
        long j;
        String str;
        c15 c15Var = this.X1;
        int i = this.S1;
        v61 v61Var = this.i2;
        if (c15Var != null) {
            int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
            boolean g = this.X1.g(currentTime);
            c15 c15Var2 = this.X1;
            if (g) {
                int i2 = c15Var2.d.auction_start_date - currentTime;
                v61Var.i(ki6.M0(2131750220, null), z, true);
                v61Var.g(ki6.a0(null, null, 2131750215, ki6.c0(i2)), z);
                return;
            }
            dqc dqcVar = c15Var2.f;
            if (dqcVar != null) {
                int i3 = dqcVar.end_date - currentTime;
                v61Var.i(ki6.M0(2131750225, null), z, true);
                v61Var.g(ki6.a0(null, null, 2131750201, ki6.c0(i3)), z);
                return;
            }
            v61Var.i(ki6.M0(2131750225, null), z, true);
            v61Var.g(null, z);
            return;
        }
        TL_stars.StarGift starGift = this.W1;
        so2[] so2VarArr = this.q2;
        if (starGift != null) {
            long j2 = o5b.v(i, false).m().amount;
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
            v61Var.i(s7b.h1(false, ki6.H(',', str, (int) j6), so2VarArr), z, true);
            if (o5b.v(i, false).e && j6 > j2) {
                v61Var.g(ki6.H(',', "Gift2SendYourBalance", (int) j2), z);
                return;
            } else {
                v61Var.g(null, z);
                return;
            }
        }
        o35 o35Var = this.Y1;
        if (o35Var != null) {
            if (this.m2) {
                v61Var.i(s7b.c1(ki6.a0(null, null, 2131749860, ki6.E(o35Var.g(), ',')), 1.0f, so2VarArr), z, true);
                so2VarArr[0].K = 0.85f;
                charSequence = null;
            } else {
                charSequence = null;
                v61Var.i(new SpannableStringBuilder(ki6.a0(null, null, 2131749861, o35Var.c())), z, true);
            }
            v61Var.g(charSequence, z);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.E3) {
            X0(true);
            o4f o4fVar = this.o2;
            if (o4fVar != null && this.Y1 != null) {
                o4fVar.O(true);
            }
        }
    }

    @Override
    public final void dismiss() {
        yca ycaVar = this.n2;
        int emojiPadding = ycaVar.b.getEmojiPadding();
        ax3 ax3Var = ycaVar.b;
        if (emojiPadding > 0) {
            ax3Var.m(true);
        } else if (ax3Var.w) {
            ax3Var.l();
        } else {
            ax3Var.u();
            if (this.X1 != null) {
                g15.c(this.S1).n(this.X1.b, this);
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
                int u0 = aje.u0(aje.b5, this.K0);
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
            z65 z65Var = this.s2;
            if (z65Var != null) {
                z65Var.a(aje.u0(aje.b5, this.K0));
                ViewGroup viewGroup = this.b;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yv7.f(this.S1).b(this, yv7.E3);
    }

    @Override
    public final void onBackPressed() {
        yca ycaVar = this.n2;
        int emojiPadding = ycaVar.b.getEmojiPadding();
        ax3 ax3Var = ycaVar.b;
        if (emojiPadding > 0) {
            ax3Var.m(true);
        } else if (ax3Var.w) {
            ax3Var.l();
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yv7.f(this.S1).n(this, yv7.E3);
    }

    @Override
    public final void q(c15 c15Var) {
        this.X1 = c15Var;
    }

    @Override
    public final void show() {
        yca ycaVar = this.n2;
        if (ycaVar != null) {
            ycaVar.b.v();
        }
        super.show();
    }
}
