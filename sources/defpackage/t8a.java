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
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public class t8a extends sz0 implements ss7, qy4 {
    public final boolean R1;
    public final int S1;
    public final long T1;
    public final boolean U1;
    public final boolean V1;
    public final fwc W1;
    public ny4 X1;
    public final y05 Y1;
    public final String Z1;
    public final Runnable a2;
    public final o8a b2;
    public final LinearLayout c2;
    public final long d2;
    public final ha2 e2;
    public final gac f2;
    public final z77 g2;
    public final LinearLayout h2;
    public final k61 i2;
    public final FrameLayout j2;
    public boolean k2;
    public boolean l2;
    public boolean m2;
    public final p8a n2;
    public kgf o2;
    public int p2;
    public final fn2[] q2;
    public boolean r2;
    public final g45 s2;

    public t8a(android.content.Context r37, int r38, final defpackage.fwc r39, final defpackage.y05 r40, long r41, java.lang.Runnable r43, final boolean r44, final boolean r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t8a.<init>(android.content.Context, int, fwc, y05, long, java.lang.Runnable, boolean, boolean):void");
    }

    @Override
    public final qb9 B0(rb9 rb9Var) {
        kgf kgfVar = new kgf(this.m1, getContext(), this.S1, 0, true, new k8a(this, (byte) 0), this.K0);
        this.o2 = kgfVar;
        kgfVar.r = false;
        return kgfVar;
    }

    @Override
    public final CharSequence E0() {
        int i;
        if (this.R1) {
            i = 2131749804;
        } else {
            i = 2131749810;
        }
        return rf6.M0(i, null);
    }

    public final TLRPC.TL_textWithEntities U0() {
        if (gg7.w1(this.S1).Q1(this.T1) > 0) {
            return null;
        }
        gac gacVar = this.f2;
        if (gacVar instanceof hdc) {
            return ((hdc) gacVar).message;
        }
        if (gacVar instanceof mbc) {
            return ((mbc) gacVar).message;
        }
        if (!(gacVar instanceof obc)) {
            return null;
        }
        return ((obc) gacVar).message;
    }

    public j41 V0() {
        e T = LaunchActivity.T();
        if (T == null) {
            return null;
        }
        return j41.b0(T);
    }

    public final void W0(boolean z) {
        int i = this.S1;
        gg7 w1 = gg7.w1(i);
        long j = this.T1;
        t8d c2 = w1.c2(j);
        TLObject f2 = gg7.w1(i).f2(j);
        int i2 = 0;
        if (c2 != null && (f2 instanceof s8d)) {
            s8d s8dVar = (s8d) f2;
            s8dVar.premium = true;
            gg7.w1(i).n4(s8dVar, true, false);
            ws7.f(i).k(ws7.G0, Long.valueOf(s8dVar.id), c2);
        }
        e eVar = this.q1;
        if (eVar != null) {
            ArrayList arrayList = new ArrayList(((LaunchActivity) eVar.getParentActivity()).O().getFragmentStack());
            fo5 parentLayout = eVar.getParentLayout();
            int size = arrayList.size();
            wu1 wu1Var = null;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                e eVar2 = (e) obj;
                if (eVar2 instanceof wu1) {
                    wu1Var = (wu1) eVar2;
                    if (wu1Var.a() != j) {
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
            if (wu1Var == null || wu1Var.a() != j) {
                ((ActionBarLayout) parentLayout).T(new wu1(dd8.i(j, "user_id")), true);
            }
        }
        dismiss();
    }

    public final void X0(boolean z) {
        CharSequence charSequence;
        long j;
        String str;
        ny4 ny4Var = this.X1;
        int i = this.S1;
        k61 k61Var = this.i2;
        if (ny4Var != null) {
            int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
            boolean g = this.X1.g(currentTime);
            ny4 ny4Var2 = this.X1;
            if (g) {
                int i2 = ny4Var2.d.auction_start_date - currentTime;
                k61Var.i(rf6.M0(2131750220, null), z, true);
                k61Var.g(rf6.a0(null, null, 2131750215, rf6.c0(i2)), z);
                return;
            }
            fxc fxcVar = ny4Var2.f;
            if (fxcVar != null) {
                int i3 = fxcVar.end_date - currentTime;
                k61Var.i(rf6.M0(2131750225, null), z, true);
                k61Var.g(rf6.a0(null, null, 2131750201, rf6.c0(i3)), z);
                return;
            }
            k61Var.i(rf6.M0(2131750225, null), z, true);
            k61Var.g(null, z);
            return;
        }
        fwc fwcVar = this.W1;
        fn2[] fn2VarArr = this.q2;
        if (fwcVar != null) {
            long j2 = l0b.v(i, false).m().amount;
            long j3 = fwcVar.stars;
            long j4 = 0;
            if (this.l2) {
                j = fwcVar.upgrade_stars;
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
            k61Var.i(n2b.h1(false, rf6.H(',', str, (int) j6), fn2VarArr), z, true);
            if (l0b.v(i, false).e && j6 > j2) {
                k61Var.g(rf6.H(',', "Gift2SendYourBalance", (int) j2), z);
                return;
            } else {
                k61Var.g(null, z);
                return;
            }
        }
        y05 y05Var = this.Y1;
        if (y05Var != null) {
            if (this.m2) {
                k61Var.i(n2b.d1(rf6.a0(null, null, 2131749860, rf6.E(y05Var.g(), ',')), 1.0f, fn2VarArr), z, true);
                fn2VarArr[0].K = 0.85f;
                charSequence = null;
            } else {
                charSequence = null;
                k61Var.i(new SpannableStringBuilder(rf6.a0(null, null, 2131749861, y05Var.c())), z, true);
            }
            k61Var.g(charSequence, z);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.E3) {
            X0(true);
            kgf kgfVar = this.o2;
            if (kgfVar != null && this.Y1 != null) {
                kgfVar.O(true);
            }
        }
    }

    @Override
    public final void dismiss() {
        p8a p8aVar = this.n2;
        int emojiPadding = p8aVar.b.getEmojiPadding();
        lv3 lv3Var = p8aVar.b;
        if (emojiPadding > 0) {
            lv3Var.m(true);
        } else if (lv3Var.w) {
            lv3Var.l();
        } else {
            lv3Var.u();
            if (this.X1 != null) {
                ry4.c(this.S1).n(this.X1.b, this);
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
                int u0 = ave.u0(ave.b5, this.K0);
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
            g45 g45Var = this.s2;
            if (g45Var != null) {
                g45Var.a(ave.u0(ave.b5, this.K0));
                ViewGroup viewGroup = this.b;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ws7.f(this.S1).b(this, ws7.E3);
    }

    @Override
    public final void onBackPressed() {
        p8a p8aVar = this.n2;
        int emojiPadding = p8aVar.b.getEmojiPadding();
        lv3 lv3Var = p8aVar.b;
        if (emojiPadding > 0) {
            lv3Var.m(true);
        } else if (lv3Var.w) {
            lv3Var.l();
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ws7.f(this.S1).n(this, ws7.E3);
    }

    @Override
    public final void q(ny4 ny4Var) {
        this.X1 = ny4Var;
    }

    @Override
    public final void show() {
        p8a p8aVar = this.n2;
        if (p8aVar != null) {
            p8aVar.b.v();
        }
        super.show();
    }
}
