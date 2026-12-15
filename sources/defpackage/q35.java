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
public final class q35 extends wz0 implements ov7 {
    public v45 A2;
    public boolean B2;
    public final int O1;
    public tjc P1;
    public List Q1;
    public TLRPC.DisallowedGiftsSettings R1;
    public final long S1;
    public final boolean T1;
    public final String U1;
    public final b6 V1;
    public final FrameLayout W1;
    public final LinearLayout X1;
    public final pa4 Y1;
    public final c35 Z1;
    public final k31 a2;
    public final k31 b2;
    public final ArrayList c2;
    public final v6b d2;
    public int e2;
    public int f2;
    public int g2;
    public int h2;
    public boolean i2;
    public boolean j2;
    public boolean k2;
    public boolean l2;
    public p8b m2;
    public final gd6 n2;
    public final TextView o2;
    public final TextView p2;
    public boolean q2;
    public final cva r2;
    public final on0 s2;
    public final View t2;
    public final View u2;
    public final n7a v2;
    public final etc w2;
    public final ArrayList x2;
    public boolean y2;
    public int z2;

    public q35(final android.content.Context r34, final int r35, final long r36, java.util.List r38, final defpackage.zmc r39) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q35.<init>(android.content.Context, int, long, java.util.List, zmc):void");
    }

    @Override
    public final dg9 B0(eg9 eg9Var) {
        tjc tjcVar = new tjc(this.j1, getContext(), this.O1, 0, true, new hy4(this, (byte) 3), this.H0);
        this.P1 = tjcVar;
        tjcVar.r = false;
        return tjcVar;
    }

    @Override
    public final CharSequence E0() {
        if (this.T1) {
            return ii6.M0(2131749876, null);
        }
        return ry3.m(ii6.a0(null, null, 2131749785, this.U1), null, false, null, 0);
    }

    @Override
    public final void H0(android.graphics.Canvas r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q35.H0(android.graphics.Canvas, int):void");
    }

    @Override
    public final void R0() {
        super.R0();
        cva cvaVar = this.r2;
        if (cvaVar != null) {
            cvaVar.setTitle(E0());
        }
    }

    public final void T0(ArrayList arrayList, tjc tjcVar) {
        boolean z;
        ArrayList arrayList2;
        boolean z2;
        boolean z3;
        float f;
        float f2;
        float f3;
        long j;
        float f4;
        v6b v6bVar;
        TL_stars.StarGift starGift;
        boolean z4;
        boolean z5;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings;
        boolean z6;
        boolean z7;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings2;
        etc etcVar;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings3;
        v6b v6bVar2;
        v6b v6bVar3;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings4;
        this.y2 = false;
        this.q2 = false;
        if (!this.T1 && this.S1 >= 0 && ((disallowedGiftsSettings4 = this.R1) == null || !disallowedGiftsSettings4.disallow_premium_gifts)) {
            arrayList.add(iic.k(this.V1));
            this.q2 = true;
            arrayList.add(iic.k(this.W1));
            ArrayList arrayList3 = this.c2;
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                ArrayList arrayList4 = this.c2;
                int size = arrayList4.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList4.get(i);
                    i++;
                    int i2 = j35.b;
                    iic M = iic.M(j35.class);
                    M.v = 1;
                    M.H = (i25) obj;
                    arrayList.add(M);
                }
            } else {
                iic q = iic.q(1, 34);
                q.v = 1;
                arrayList.add(q);
                iic q2 = iic.q(2, 34);
                q2.v = 1;
                arrayList.add(q2);
                iic q3 = iic.q(3, 34);
                q3.v = 1;
                arrayList.add(q3);
            }
            z = true;
        } else {
            z = false;
        }
        e7b v = e7b.v(this.O1, false);
        if (this.i2) {
            arrayList2 = v.J;
        } else {
            arrayList2 = v.I;
        }
        if (this.R1 != null) {
            arrayList2 = (ArrayList) Collection.EL.stream(arrayList2).filter(new gn1(this, (byte) 3)).collect(Collectors.toCollection(new hn1((byte) 0)));
        }
        if (this.S1 < 0) {
            arrayList2 = (ArrayList) Collection.EL.stream(arrayList2).filter(new yh((byte) 5)).collect(Collectors.toCollection(new hn1((byte) 0)));
        }
        if (this.S1 != glc.h(this.O1).e() && (v6bVar3 = this.d2) != null) {
            ArrayList arrayList5 = v6bVar3.l;
            int size2 = arrayList5.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList5.get(i3);
                i3++;
                TL_stars.StarGift starGift2 = ((TL_stars.SavedStarGift) obj2).gift;
                if ((starGift2 instanceof TL_stars.TL_starGiftUnique) && !w18.p(starGift2)) {
                    z2 = true;
                    break;
                }
            }
        }
        z2 = false;
        float f5 = 300.0f;
        if (!mj7.s1(this.O1).n4.G2.f && (!arrayList2.isEmpty() || ((disallowedGiftsSettings3 = this.R1) != null && !disallowedGiftsSettings3.disallow_unique_stargifts && (v6bVar2 = this.d2) != null && !v6bVar2.l.isEmpty()))) {
            if (!z) {
                arrayList.add(iic.k(this.V1));
            } else {
                arrayList.add(iic.F(bm.M(16.0f)));
            }
            arrayList.add(iic.k(this.X1));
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
                arrayList6.add(ii6.M0(2131749887, null));
            }
            TLRPC.DisallowedGiftsSettings disallowedGiftsSettings6 = this.R1;
            if ((disallowedGiftsSettings6 == null || !disallowedGiftsSettings6.disallow_unique_stargifts) && z2) {
                this.f2 = arrayList6.size();
                arrayList6.add(ii6.M0(2131749883, null));
            }
            this.g2 = arrayList6.size();
            arrayList6.add(ii6.M0(2131749886, null));
            if ((this.j2 || this.l2) && !this.k2) {
                this.h2 = this.g2;
            }
            arrayList.add(iic.n(this.u2, 52));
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
                        etcVar = this.w2;
                        if (i5 >= size3) {
                            break;
                        }
                        etcVar.a(i5, (CharSequence) arrayList6.get(i5));
                        i5++;
                    }
                    etcVar.b();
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
                f73 f73Var = f73.h;
                duration.setInterpolator(f73Var).start();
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
                scaleX2.scaleY(f6).setDuration(380L).setInterpolator(f73Var).start();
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
                    if ((starGift3 instanceof TL_stars.TL_starGiftUnique) && !w18.p(starGift3)) {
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
                        iic i11 = j35.i(i10, starGift4, z6, z7, false, false, false);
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
                    arrayList.add(j35.i(i12, starGift, z4, z5, true, false, false));
                    i8++;
                }
            }
            int i13 = this.h2;
            int i14 = this.f2;
            if (i13 == i14 && (v6bVar = this.d2) != null && !v6bVar.j) {
                v6bVar.a();
                iic q4 = iic.q(4, 34);
                q4.v = 1;
                arrayList.add(q4);
                iic q5 = iic.q(5, 34);
                q5.v = 1;
                arrayList.add(q5);
                iic q6 = iic.q(6, 34);
                q6.v = 1;
                arrayList.add(q6);
            } else if (i13 != i14 && v.C) {
                iic q7 = iic.q(4, 34);
                q7.v = 1;
                arrayList.add(q7);
                iic q8 = iic.q(5, 34);
                q8.v = 1;
                arrayList.add(q8);
                iic q9 = iic.q(6, 34);
                q9.v = 1;
                arrayList.add(q9);
            }
            if (i8 >= 9) {
                f5 = 40.0f;
            }
            arrayList.add(iic.F(bm.M(f5)));
            return;
        }
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings7 = this.R1;
        if (disallowedGiftsSettings7 != null && !disallowedGiftsSettings7.disallow_unique_stargifts && arrayList2.isEmpty()) {
            arrayList.add(iic.F(bm.M(300.0f)));
        }
    }

    public final float U0() {
        int i = 0;
        float f = Float.MAX_VALUE;
        while (true) {
            eg9 eg9Var = this.j1;
            if (i < eg9Var.getChildCount()) {
                View childAt = eg9Var.getChildAt(i);
                int T = RecyclerView.T(childAt);
                if (T == 1) {
                    return eg9Var.getY() + childAt.getY();
                }
                if (T > 1) {
                    f = -3.4028235E38f;
                }
                i++;
            } else if (f == Float.MAX_VALUE) {
                return eg9Var.getHeight();
            } else {
                return f;
            }
        }
    }

    public final void V0(boolean z) {
        this.i2 = z;
        this.P1.O(false);
    }

    public final void W0() {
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
                    i25 i25Var = new i25(tL_premiumGiftCodeOption2, tL_premiumGiftCodeOption);
                    arrayList.add(i25Var);
                    if (o21.b()) {
                        if (i25Var.f() > j) {
                            j = i25Var.f();
                        }
                    } else if (i25Var.h() != null && mj0.h().j()) {
                        ?? obj = new Object();
                        obj.b = "inapp";
                        obj.a = i25Var.h();
                        arrayList2.add(obj.a());
                    }
                }
            }
            if (o21.b()) {
                int size2 = arrayList.size();
                int i = 0;
                while (i < size2) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    ((i25) obj2).g = j;
                }
            } else if (!arrayList2.isEmpty()) {
                System.currentTimeMillis();
                mj0.h().o(arrayList2, new v25(this));
            }
        }
        if (arrayList.isEmpty()) {
            xo0.l(this.O1, null, new bi3(this, (byte) 13));
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        tjc tjcVar;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings;
        if (i == sv7.o5) {
            W0();
        } else if (i == sv7.I3) {
            tjc tjcVar2 = this.P1;
            if (tjcVar2 != null) {
                tjcVar2.O(true);
            }
        } else if (i == sv7.G0) {
            if (!this.I) {
                long longValue = ((Long) objArr[0]).longValue();
                long j = this.S1;
                if (longValue == j && j > 0) {
                    int i3 = this.O1;
                    TLRPC.UserFull Y1 = mj7.s1(i3).Y1(j);
                    if (j != glc.h(i3).e() && Y1 != null) {
                        disallowedGiftsSettings = Y1.disallowed_stargifts;
                    } else {
                        disallowedGiftsSettings = null;
                    }
                    this.R1 = disallowedGiftsSettings;
                    if (disallowedGiftsSettings != null && disallowedGiftsSettings.disallow_premium_gifts && disallowedGiftsSettings.disallow_unique_stargifts && disallowedGiftsSettings.disallow_limited_stargifts && disallowedGiftsSettings.disallow_unlimited_stargifts) {
                        dismiss();
                        e S = LaunchActivity.S();
                        if (S != null) {
                            o40.w(ii6.a0(null, null, 2131743300, si3.s(j)), m41.b0(S), 2131624012, 36);
                            return;
                        }
                        return;
                    }
                    tjc tjcVar3 = this.P1;
                    if (tjcVar3 != null) {
                        tjcVar3.O(true);
                    }
                }
                ArrayList arrayList = this.c2;
                if (arrayList == null || arrayList.isEmpty()) {
                    W0();
                    tjc tjcVar4 = this.P1;
                    if (tjcVar4 != null) {
                        tjcVar4.O(true);
                    }
                }
            }
        } else if (i == sv7.L3) {
            if (!this.I) {
                TL_stars.StarGift starGift = (TL_stars.StarGift) objArr[0];
                new m41(this.c, this.H0).s(starGift.sticker, ii6.M0(2131749904, null), bm.V2(ii6.H(',', "Gift2SoldOutCount", starGift.availability_total))).j();
                tjc tjcVar5 = this.P1;
                if (tjcVar5 != null) {
                    tjcVar5.O(true);
                }
            }
        } else if (i == sv7.J3 && objArr[1] == this.d2 && (tjcVar = this.P1) != null) {
            tjcVar.O(true);
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        int i = this.O1;
        sv7.f(i).n(this, sv7.o5);
        sv7.f(i).n(this, sv7.I3);
        sv7.f(i).n(this, sv7.G0);
        sv7.f(i).n(this, sv7.L3);
        sv7.f(i).n(this, sv7.J3);
    }

    @Override
    public final void l0() {
        try {
            super.l0();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final void show() {
        int i = this.O1;
        if (mj7.s1(i).x2()) {
            i5.b(i);
            return;
        }
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings = this.R1;
        if (disallowedGiftsSettings != null && disallowedGiftsSettings.disallow_premium_gifts && disallowedGiftsSettings.disallow_unique_stargifts && disallowedGiftsSettings.disallow_limited_stargifts && disallowedGiftsSettings.disallow_unlimited_stargifts) {
            e S = LaunchActivity.S();
            if (S != null) {
                o40.w(ii6.a0(null, null, 2131743300, si3.s(this.S1)), m41.b0(S), 2131624012, 36);
                return;
            }
            return;
        }
        super.show();
    }

    public q35(LaunchActivity launchActivity, int i, long j) {
        this(launchActivity, i, j, null, null);
    }
}
