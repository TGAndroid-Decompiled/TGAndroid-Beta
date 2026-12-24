package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.Collection;
import j$.util.stream.Collectors;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class a45 extends sz0 implements tw7 {
    public g55 A2;
    public boolean B2;
    public final int O1;
    public jmc P1;
    public List Q1;
    public TLRPC.DisallowedGiftsSettings R1;
    public final long S1;
    public final boolean T1;
    public final String U1;
    public final b6 V1;
    public final FrameLayout W1;
    public final LinearLayout X1;
    public final ma4 Y1;
    public final m35 Z1;
    public final h31 a2;
    public final h31 b2;
    public final ArrayList c2;
    public final r8b d2;
    public int e2;
    public int f2;
    public int g2;
    public int h2;
    public boolean i2;
    public boolean j2;
    public boolean k2;
    public boolean l2;
    public lab m2;
    public final ud6 n2;
    public final TextView o2;
    public final TextView p2;
    public boolean q2;
    public final dxa r2;
    public final mn0 s2;
    public final View t2;
    public final View u2;
    public final k9a v2;
    public final nwc w2;
    public final ArrayList x2;
    public boolean y2;
    public int z2;

    public a45(final android.content.Context r34, final int r35, final long r36, java.util.List r38, final defpackage.cqc r39) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a45.<init>(android.content.Context, int, long, java.util.List, cqc):void");
    }

    @Override
    public final ai9 C0(bi9 bi9Var) {
        jmc jmcVar = new jmc(this.j1, getContext(), this.O1, 0, true, new ny4(this, (byte) 3), this.H0);
        this.P1 = jmcVar;
        jmcVar.r = false;
        return jmcVar;
    }

    @Override
    public final CharSequence F0() {
        if (this.T1) {
            return wi6.M0(2131749839, null);
        }
        return sy3.m(wi6.a0(null, null, 2131749748, this.U1), null, false, null, 0);
    }

    @Override
    public final void I0(android.graphics.Canvas r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a45.I0(android.graphics.Canvas, int):void");
    }

    @Override
    public final void S0() {
        super.S0();
        dxa dxaVar = this.r2;
        if (dxaVar != null) {
            dxaVar.setTitle(F0());
        }
    }

    public final void U0(ArrayList arrayList, jmc jmcVar) {
        boolean z;
        ArrayList arrayList2;
        boolean z2;
        boolean z3;
        float f;
        float f2;
        float f3;
        long j;
        float f4;
        r8b r8bVar;
        TL_stars.StarGift starGift;
        boolean z4;
        boolean z5;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings;
        boolean z6;
        boolean z7;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings2;
        nwc nwcVar;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings3;
        r8b r8bVar2;
        r8b r8bVar3;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings4;
        this.y2 = false;
        this.q2 = false;
        if (!this.T1 && this.S1 >= 0 && ((disallowedGiftsSettings4 = this.R1) == null || !disallowedGiftsSettings4.disallow_premium_gifts)) {
            arrayList.add(ykc.k(this.V1));
            this.q2 = true;
            arrayList.add(ykc.k(this.W1));
            ArrayList arrayList3 = this.c2;
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                ArrayList arrayList4 = this.c2;
                int size = arrayList4.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList4.get(i);
                    i++;
                    int i2 = t35.b;
                    ykc M = ykc.M(t35.class);
                    M.v = 1;
                    M.H = (t25) obj;
                    arrayList.add(M);
                }
            } else {
                ykc q = ykc.q(1, 34);
                q.v = 1;
                arrayList.add(q);
                ykc q2 = ykc.q(2, 34);
                q2.v = 1;
                arrayList.add(q2);
                ykc q3 = ykc.q(3, 34);
                q3.v = 1;
                arrayList.add(q3);
            }
            z = true;
        } else {
            z = false;
        }
        a9b v = a9b.v(this.O1, false);
        if (this.i2) {
            arrayList2 = v.J;
        } else {
            arrayList2 = v.I;
        }
        if (this.R1 != null) {
            arrayList2 = (ArrayList) Collection.EL.stream(arrayList2).filter(new dn1(this, (byte) 3)).collect(Collectors.toCollection(new en1((byte) 0)));
        }
        if (this.S1 < 0) {
            arrayList2 = (ArrayList) Collection.EL.stream(arrayList2).filter(new yh((byte) 5)).collect(Collectors.toCollection(new en1((byte) 0)));
        }
        if (this.S1 != znc.h(this.O1).e() && (r8bVar3 = this.d2) != null) {
            ArrayList arrayList5 = r8bVar3.l;
            int size2 = arrayList5.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList5.get(i3);
                i3++;
                TL_stars.StarGift starGift2 = ((TL_stars.SavedStarGift) obj2).gift;
                if ((starGift2 instanceof TL_stars.TL_starGiftUnique) && !l38.p(starGift2)) {
                    z2 = true;
                    break;
                }
            }
        }
        z2 = false;
        float f5 = 300.0f;
        if (!pk7.u1(this.O1).n4.M2.f && (!arrayList2.isEmpty() || ((disallowedGiftsSettings3 = this.R1) != null && !disallowedGiftsSettings3.disallow_unique_stargifts && (r8bVar2 = this.d2) != null && !r8bVar2.l.isEmpty()))) {
            if (!z) {
                arrayList.add(ykc.k(this.V1));
            } else {
                arrayList.add(ykc.F(bm.M(16.0f)));
            }
            arrayList.add(ykc.k(this.X1));
            TreeSet treeSet = new TreeSet();
            TLRPC.DisallowedGiftsSettings disallowedGiftsSettings5 = this.R1;
            if (disallowedGiftsSettings5 == null || !disallowedGiftsSettings5.disallow_unique_stargifts) {
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    treeSet.add(Long.valueOf(((TL_stars.StarGift) arrayList2.get(i4)).stars));
                }
            }
            ArrayList arrayList6 = new ArrayList();
            this.f2 = -1;
            this.e2 = -1;
            if (!arrayList2.isEmpty()) {
                this.e2 = arrayList6.size();
                arrayList6.add(wi6.M0(2131749850, null));
            }
            TLRPC.DisallowedGiftsSettings disallowedGiftsSettings6 = this.R1;
            if ((disallowedGiftsSettings6 == null || !disallowedGiftsSettings6.disallow_unique_stargifts) && z2) {
                this.f2 = arrayList6.size();
                arrayList6.add(wi6.M0(2131749846, null));
            }
            this.g2 = arrayList6.size();
            arrayList6.add(wi6.M0(2131749849, null));
            if ((this.j2 || this.l2) && !this.k2) {
                this.h2 = this.g2;
            }
            arrayList.add(ykc.n(this.u2, 52));
            this.y2 = true;
            ArrayList arrayList7 = this.x2;
            float f6 = 1.0f;
            if (this.w2 != null) {
                if (!arrayList7.equals(arrayList6)) {
                    arrayList7.clear();
                    arrayList7.addAll(arrayList6);
                    this.w2.d();
                    int i5 = 0;
                    while (true) {
                        int size3 = arrayList6.size();
                        nwcVar = this.w2;
                        if (i5 >= size3) {
                            break;
                        }
                        nwcVar.a(i5, (CharSequence) arrayList6.get(i5));
                        i5++;
                    }
                    nwcVar.b();
                    this.v2.requestLayout();
                }
                int currentTabId = this.w2.getCurrentTabId();
                int i6 = this.h2;
                if (currentTabId != i6) {
                    this.w2.h(1.0f, i6);
                }
            }
            if (this.h2 == this.g2 && !this.T1 && this.S1 >= 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3 == this.B2) {
                j = 0;
            } else {
                this.B2 = z3;
                ViewPropertyAnimator animate = this.a2.animate();
                float f7 = 0.0f;
                if (!z3) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                ViewPropertyAnimator alpha = animate.alpha(f);
                if (!z3) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.85f;
                }
                ViewPropertyAnimator scaleX = alpha.scaleX(f2);
                if (!z3) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.85f;
                }
                j = 0;
                ViewPropertyAnimator duration = scaleX.scaleY(f3).setDuration(380L);
                a73 a73Var = a73.h;
                duration.setInterpolator(a73Var).start();
                ViewPropertyAnimator animate2 = this.b2.animate();
                if (z3) {
                    f7 = 1.0f;
                }
                ViewPropertyAnimator alpha2 = animate2.alpha(f7);
                if (z3) {
                    f4 = 1.0f;
                } else {
                    f4 = 0.85f;
                }
                ViewPropertyAnimator scaleX2 = alpha2.scaleX(f4);
                if (!z3) {
                    f6 = 0.85f;
                }
                scaleX2.scaleY(f6).setDuration(380L).setInterpolator(a73Var).start();
            }
            if (this.d2 != null && this.h2 == this.f2) {
                arrayList2 = new ArrayList();
                ArrayList arrayList8 = this.d2.l;
                int size4 = arrayList8.size();
                int i7 = 0;
                while (i7 < size4) {
                    Object obj3 = arrayList8.get(i7);
                    i7++;
                    TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj3;
                    TL_stars.StarGift starGift3 = savedStarGift.gift;
                    if ((starGift3 instanceof TL_stars.TL_starGiftUnique) && !l38.p(starGift3)) {
                        arrayList2.add(savedStarGift.gift);
                    }
                }
            }
            int i8 = 0;
            for (int i9 = 0; i9 < arrayList2.size(); i9++) {
                TL_stars.StarGift starGift4 = (TL_stars.StarGift) arrayList2.get(i9);
                int i10 = this.h2;
                if (i10 == this.e2 || i10 == this.f2 || (i10 == this.g2 && (starGift4.availability_resale > j || starGift4.require_premium || starGift4.locked_until_date != 0))) {
                    if (!starGift4.sold_out && starGift4.availability_resale > j && i10 != this.g2) {
                        if (i10 == this.f2) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (starGift4.limited && (disallowedGiftsSettings2 = this.R1) != null && disallowedGiftsSettings2.disallow_limited_stargifts) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        ykc i11 = t35.i(i10, starGift4, z6, z7, false, false, false);
                        starGift = starGift4;
                        arrayList.add(i11);
                        i8++;
                    } else {
                        starGift = starGift4;
                    }
                    int i12 = this.h2;
                    if (i12 == this.f2) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (starGift.limited && (disallowedGiftsSettings = this.R1) != null && disallowedGiftsSettings.disallow_limited_stargifts) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    arrayList.add(t35.i(i12, starGift, z4, z5, true, false, false));
                    i8++;
                }
            }
            int i13 = this.h2;
            int i14 = this.f2;
            if (i13 == i14 && (r8bVar = this.d2) != null && !r8bVar.j) {
                r8bVar.a();
                ykc q4 = ykc.q(4, 34);
                q4.v = 1;
                arrayList.add(q4);
                ykc q5 = ykc.q(5, 34);
                q5.v = 1;
                arrayList.add(q5);
                ykc q6 = ykc.q(6, 34);
                q6.v = 1;
                arrayList.add(q6);
            } else if (i13 != i14 && v.C) {
                ykc q7 = ykc.q(4, 34);
                q7.v = 1;
                arrayList.add(q7);
                ykc q8 = ykc.q(5, 34);
                q8.v = 1;
                arrayList.add(q8);
                ykc q9 = ykc.q(6, 34);
                q9.v = 1;
                arrayList.add(q9);
            }
            if (i8 >= 9) {
                f5 = 40.0f;
            }
            arrayList.add(ykc.F(bm.M(f5)));
            return;
        }
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings7 = this.R1;
        if (disallowedGiftsSettings7 != null && !disallowedGiftsSettings7.disallow_unique_stargifts && arrayList2.isEmpty()) {
            arrayList.add(ykc.F(bm.M(300.0f)));
        }
    }

    public final float V0() {
        int i = 0;
        float f = Float.MAX_VALUE;
        while (true) {
            bi9 bi9Var = this.j1;
            if (i < bi9Var.getChildCount()) {
                View childAt = bi9Var.getChildAt(i);
                int U = RecyclerView.U(childAt);
                if (U == 1) {
                    return bi9Var.getY() + childAt.getY();
                }
                if (U > 1) {
                    f = -3.4028235E38f;
                }
                i++;
            } else if (f == Float.MAX_VALUE) {
                return bi9Var.getHeight();
            } else {
                return f;
            }
        }
    }

    public final void W0(boolean z) {
        this.i2 = z;
        this.P1.O(false);
    }

    public final void X0() {
        List list;
        TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption;
        ArrayList arrayList = this.c2;
        arrayList.clear();
        if (arrayList.isEmpty() && (list = this.Q1) != null && !list.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            long j = 0;
            for (int size = this.Q1.size() - 1; size >= 0; size--) {
                TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption2 = (TLRPC.TL_premiumGiftCodeOption) this.Q1.get(size);
                if (!"XTR".equalsIgnoreCase(tL_premiumGiftCodeOption2.currency)) {
                    Iterator it = this.Q1.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            tL_premiumGiftCodeOption = (TLRPC.TL_premiumGiftCodeOption) it.next();
                            if (tL_premiumGiftCodeOption != tL_premiumGiftCodeOption2 && "XTR".equalsIgnoreCase(tL_premiumGiftCodeOption.currency) && tL_premiumGiftCodeOption.months == tL_premiumGiftCodeOption2.months) {
                                break;
                            }
                        } else {
                            tL_premiumGiftCodeOption = null;
                            break;
                        }
                    }
                    t25 t25Var = new t25(tL_premiumGiftCodeOption2, tL_premiumGiftCodeOption);
                    arrayList.add(t25Var);
                    if (l21.b()) {
                        if (t25Var.f() > j) {
                            j = t25Var.f();
                        }
                    } else if (t25Var.h() != null && mj0.h().j()) {
                        ?? obj = new Object();
                        obj.b = "inapp";
                        obj.a = t25Var.h();
                        arrayList2.add(obj.a());
                    }
                }
            }
            if (l21.b()) {
                int size2 = arrayList.size();
                int i = 0;
                while (i < size2) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    ((t25) obj2).g = j;
                }
            } else if (!arrayList2.isEmpty()) {
                System.currentTimeMillis();
                mj0.h().o(arrayList2, new f35(this));
            }
        }
        if (arrayList.isEmpty()) {
            vo0.l(this.O1, null, new zh3(this, (byte) 13));
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        jmc jmcVar;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings;
        if (i == xw7.r5) {
            X0();
        } else if (i == xw7.L3) {
            jmc jmcVar2 = this.P1;
            if (jmcVar2 != null) {
                jmcVar2.O(true);
            }
        } else if (i == xw7.G0) {
            if (!this.I) {
                long longValue = ((Long) objArr[0]).longValue();
                long j = this.S1;
                if (longValue == j && j > 0) {
                    int i3 = this.O1;
                    TLRPC.UserFull a2 = pk7.u1(i3).a2(j);
                    if (j != znc.h(i3).e() && a2 != null) {
                        disallowedGiftsSettings = a2.disallowed_stargifts;
                    } else {
                        disallowedGiftsSettings = null;
                    }
                    this.R1 = disallowedGiftsSettings;
                    if (disallowedGiftsSettings != null && disallowedGiftsSettings.disallow_premium_gifts && disallowedGiftsSettings.disallow_unique_stargifts && disallowedGiftsSettings.disallow_limited_stargifts && disallowedGiftsSettings.disallow_unlimited_stargifts) {
                        dismiss();
                        e T = LaunchActivity.T();
                        if (T != null) {
                            o40.w(wi6.a0(null, null, 2131743219, qi3.s(j)), j41.b0(T), 2131624012, 36);
                            return;
                        }
                        return;
                    }
                    jmc jmcVar3 = this.P1;
                    if (jmcVar3 != null) {
                        jmcVar3.O(true);
                    }
                }
                ArrayList arrayList = this.c2;
                if (arrayList == null || arrayList.isEmpty()) {
                    X0();
                    jmc jmcVar4 = this.P1;
                    if (jmcVar4 != null) {
                        jmcVar4.O(true);
                    }
                }
            }
        } else if (i == xw7.O3) {
            if (!this.I) {
                TL_stars.StarGift starGift = (TL_stars.StarGift) objArr[0];
                new j41(this.c, this.H0).s(starGift.sticker, wi6.M0(2131749867, null), bm.W2(wi6.H(',', "Gift2SoldOutCount", starGift.availability_total))).j();
                jmc jmcVar5 = this.P1;
                if (jmcVar5 != null) {
                    jmcVar5.O(true);
                }
            }
        } else if (i == xw7.M3 && objArr[1] == this.d2 && (jmcVar = this.P1) != null) {
            jmcVar.O(true);
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        int i = this.O1;
        xw7.f(i).n(this, xw7.r5);
        xw7.f(i).n(this, xw7.L3);
        xw7.f(i).n(this, xw7.G0);
        xw7.f(i).n(this, xw7.O3);
        xw7.f(i).n(this, xw7.M3);
    }

    @Override
    public final void l0() {
        try {
            super.l0();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void show() {
        int i = this.O1;
        if (pk7.u1(i).y2()) {
            i5.b(i);
            return;
        }
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings = this.R1;
        if (disallowedGiftsSettings != null && disallowedGiftsSettings.disallow_premium_gifts && disallowedGiftsSettings.disallow_unique_stargifts && disallowedGiftsSettings.disallow_limited_stargifts && disallowedGiftsSettings.disallow_unlimited_stargifts) {
            e T = LaunchActivity.T();
            if (T != null) {
                o40.w(wi6.a0(null, null, 2131743219, qi3.s(this.S1)), j41.b0(T), 2131624012, 36);
                return;
            }
            return;
        }
        super.show();
    }

    public a45(LaunchActivity launchActivity, int i, long j) {
        this(launchActivity, i, j, null, null);
    }
}
