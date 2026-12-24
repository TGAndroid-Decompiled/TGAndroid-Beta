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
public final class c95 extends k11 implements f38 {
    public final ArrayList A2;
    public boolean B2;
    public int C2;
    public ta5 D2;
    public boolean E2;
    public final int R1;
    public suc S1;
    public List T1;
    public TLRPC.DisallowedGiftsSettings U1;
    public final long V1;
    public final boolean W1;
    public final String X1;
    public final b6 Y1;
    public final FrameLayout Z1;
    public final LinearLayout a2;
    public final df4 b2;
    public final o85 c2;
    public final c51 d2;
    public final c51 e2;
    public final ArrayList f2;
    public final pgb g2;
    public int h2;
    public int i2;
    public int j2;
    public int k2;
    public boolean l2;
    public boolean m2;
    public boolean n2;
    public boolean o2;
    public iib p2;
    public final vj6 q2;
    public final TextView r2;
    public final TextView s2;
    public boolean t2;
    public final v4b u2;
    public final fp0 v2;
    public final View w2;
    public final View x2;
    public final wga y2;
    public final y5d z2;

    public c95(final android.content.Context r34, final int r35, final long r36, java.util.List r38, final defpackage.kyc r39) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c95.<init>(android.content.Context, int, long, java.util.List, kyc):void");
    }

    @Override
    public final to9 C0(uo9 uo9Var) {
        suc sucVar = new suc(this.m1, getContext(), this.R1, 0, true, new o35(this, (byte) 3), this.K0);
        this.S1 = sucVar;
        sucVar.r = false;
        return sucVar;
    }

    @Override
    public final CharSequence F0() {
        if (this.W1) {
            return xo6.M0(2131749806, null);
        }
        return u24.m(xo6.a0(null, null, 2131749715, this.X1), null, false, null, 0);
    }

    @Override
    public final void I0(android.graphics.Canvas r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c95.I0(android.graphics.Canvas, int):void");
    }

    @Override
    public final void S0() {
        super.S0();
        v4b v4bVar = this.u2;
        if (v4bVar != null) {
            v4bVar.setTitle(F0());
        }
    }

    public final void U0(ArrayList arrayList, suc sucVar) {
        boolean z;
        ArrayList arrayList2;
        boolean z2;
        boolean z3;
        float f;
        float f2;
        float f3;
        long j;
        float f4;
        pgb pgbVar;
        TL_stars.StarGift starGift;
        boolean z4;
        boolean z5;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings;
        boolean z6;
        boolean z7;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings2;
        y5d y5dVar;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings3;
        pgb pgbVar2;
        pgb pgbVar3;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings4;
        this.B2 = false;
        this.t2 = false;
        if (!this.W1 && this.V1 >= 0 && ((disallowedGiftsSettings4 = this.U1) == null || !disallowedGiftsSettings4.disallow_premium_gifts)) {
            arrayList.add(htc.k(this.Y1));
            this.t2 = true;
            arrayList.add(htc.k(this.Z1));
            ArrayList arrayList3 = this.f2;
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                ArrayList arrayList4 = this.f2;
                int size = arrayList4.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList4.get(i);
                    i++;
                    int i2 = v85.b;
                    htc M = htc.M(v85.class);
                    M.v = 1;
                    M.H = (v75) obj;
                    arrayList.add(M);
                }
            } else {
                htc q = htc.q(1, 34);
                q.v = 1;
                arrayList.add(q);
                htc q2 = htc.q(2, 34);
                q2.v = 1;
                arrayList.add(q2);
                htc q3 = htc.q(3, 34);
                q3.v = 1;
                arrayList.add(q3);
            }
            z = true;
        } else {
            z = false;
        }
        ygb v = ygb.v(this.R1, false);
        if (this.l2) {
            arrayList2 = v.J;
        } else {
            arrayList2 = v.I;
        }
        if (this.U1 != null) {
            arrayList2 = (ArrayList) Collection.EL.stream(arrayList2).filter(new ap1(this, (byte) 3)).collect(Collectors.toCollection(new bp1((byte) 0)));
        }
        if (this.V1 < 0) {
            arrayList2 = (ArrayList) Collection.EL.stream(arrayList2).filter(new zi((byte) 5)).collect(Collectors.toCollection(new bp1((byte) 0)));
        }
        if (this.V1 != hwc.h(this.R1).e() && (pgbVar3 = this.g2) != null) {
            ArrayList arrayList5 = pgbVar3.l;
            int size2 = arrayList5.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList5.get(i3);
                i3++;
                TL_stars.StarGift starGift2 = ((TL_stars.SavedStarGift) obj2).gift;
                if ((starGift2 instanceof TL_stars.TL_starGiftUnique) && !z98.p(starGift2)) {
                    z2 = true;
                    break;
                }
            }
        }
        z2 = false;
        float f5 = 300.0f;
        if (!pq7.v1(this.R1).r4.M2.f && (!arrayList2.isEmpty() || ((disallowedGiftsSettings3 = this.U1) != null && !disallowedGiftsSettings3.disallow_unique_stargifts && (pgbVar2 = this.g2) != null && !pgbVar2.l.isEmpty()))) {
            if (!z) {
                arrayList.add(htc.k(this.Y1));
            } else {
                arrayList.add(htc.F(cn.M(16.0f)));
            }
            arrayList.add(htc.k(this.a2));
            TreeSet treeSet = new TreeSet();
            TLRPC.DisallowedGiftsSettings disallowedGiftsSettings5 = this.U1;
            if (disallowedGiftsSettings5 == null || !disallowedGiftsSettings5.disallow_unique_stargifts) {
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    treeSet.add(Long.valueOf(((TL_stars.StarGift) arrayList2.get(i4)).stars));
                }
            }
            ArrayList arrayList6 = new ArrayList();
            this.i2 = -1;
            this.h2 = -1;
            if (!arrayList2.isEmpty()) {
                this.h2 = arrayList6.size();
                arrayList6.add(xo6.M0(2131749817, null));
            }
            TLRPC.DisallowedGiftsSettings disallowedGiftsSettings6 = this.U1;
            if ((disallowedGiftsSettings6 == null || !disallowedGiftsSettings6.disallow_unique_stargifts) && z2) {
                this.i2 = arrayList6.size();
                arrayList6.add(xo6.M0(2131749813, null));
            }
            this.j2 = arrayList6.size();
            arrayList6.add(xo6.M0(2131749816, null));
            if ((this.m2 || this.o2) && !this.n2) {
                this.k2 = this.j2;
            }
            arrayList.add(htc.n(this.x2, 52));
            this.B2 = true;
            ArrayList arrayList7 = this.A2;
            float f6 = 1.0f;
            if (this.z2 != null) {
                if (!arrayList7.equals(arrayList6)) {
                    arrayList7.clear();
                    arrayList7.addAll(arrayList6);
                    this.z2.d();
                    int i5 = 0;
                    while (true) {
                        int size3 = arrayList6.size();
                        y5dVar = this.z2;
                        if (i5 >= size3) {
                            break;
                        }
                        y5dVar.a(i5, (CharSequence) arrayList6.get(i5));
                        i5++;
                    }
                    y5dVar.b();
                    this.y2.requestLayout();
                }
                int currentTabId = this.z2.getCurrentTabId();
                int i6 = this.k2;
                if (currentTabId != i6) {
                    this.z2.h(1.0f, i6);
                }
            }
            if (this.k2 == this.j2 && !this.W1 && this.V1 >= 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3 == this.E2) {
                j = 0;
            } else {
                this.E2 = z3;
                ViewPropertyAnimator animate = this.d2.animate();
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
                m93 m93Var = m93.h;
                duration.setInterpolator(m93Var).start();
                ViewPropertyAnimator animate2 = this.e2.animate();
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
                scaleX2.scaleY(f6).setDuration(380L).setInterpolator(m93Var).start();
            }
            if (this.g2 != null && this.k2 == this.i2) {
                arrayList2 = new ArrayList();
                ArrayList arrayList8 = this.g2.l;
                int size4 = arrayList8.size();
                int i7 = 0;
                while (i7 < size4) {
                    Object obj3 = arrayList8.get(i7);
                    i7++;
                    TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj3;
                    TL_stars.StarGift starGift3 = savedStarGift.gift;
                    if ((starGift3 instanceof TL_stars.TL_starGiftUnique) && !z98.p(starGift3)) {
                        arrayList2.add(savedStarGift.gift);
                    }
                }
            }
            int i8 = 0;
            for (int i9 = 0; i9 < arrayList2.size(); i9++) {
                TL_stars.StarGift starGift4 = (TL_stars.StarGift) arrayList2.get(i9);
                int i10 = this.k2;
                if (i10 == this.h2 || i10 == this.i2 || (i10 == this.j2 && (starGift4.availability_resale > j || starGift4.require_premium || starGift4.locked_until_date != 0))) {
                    if (!starGift4.sold_out && starGift4.availability_resale > j && i10 != this.j2) {
                        if (i10 == this.i2) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (starGift4.limited && (disallowedGiftsSettings2 = this.U1) != null && disallowedGiftsSettings2.disallow_limited_stargifts) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        htc i11 = v85.i(i10, starGift4, z6, z7, false, false, false);
                        starGift = starGift4;
                        arrayList.add(i11);
                        i8++;
                    } else {
                        starGift = starGift4;
                    }
                    int i12 = this.k2;
                    if (i12 == this.i2) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (starGift.limited && (disallowedGiftsSettings = this.U1) != null && disallowedGiftsSettings.disallow_limited_stargifts) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    arrayList.add(v85.i(i12, starGift, z4, z5, true, false, false));
                    i8++;
                }
            }
            int i13 = this.k2;
            int i14 = this.i2;
            if (i13 == i14 && (pgbVar = this.g2) != null && !pgbVar.j) {
                pgbVar.a();
                htc q4 = htc.q(4, 34);
                q4.v = 1;
                arrayList.add(q4);
                htc q5 = htc.q(5, 34);
                q5.v = 1;
                arrayList.add(q5);
                htc q6 = htc.q(6, 34);
                q6.v = 1;
                arrayList.add(q6);
            } else if (i13 != i14 && v.C) {
                htc q7 = htc.q(4, 34);
                q7.v = 1;
                arrayList.add(q7);
                htc q8 = htc.q(5, 34);
                q8.v = 1;
                arrayList.add(q8);
                htc q9 = htc.q(6, 34);
                q9.v = 1;
                arrayList.add(q9);
            }
            if (i8 >= 9) {
                f5 = 40.0f;
            }
            arrayList.add(htc.F(cn.M(f5)));
            return;
        }
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings7 = this.U1;
        if (disallowedGiftsSettings7 != null && !disallowedGiftsSettings7.disallow_unique_stargifts && arrayList2.isEmpty()) {
            arrayList.add(htc.F(cn.M(300.0f)));
        }
    }

    public final float V0() {
        int i = 0;
        float f = Float.MAX_VALUE;
        while (true) {
            uo9 uo9Var = this.m1;
            if (i < uo9Var.getChildCount()) {
                View childAt = uo9Var.getChildAt(i);
                int U = RecyclerView.U(childAt);
                if (U == 1) {
                    return uo9Var.getY() + childAt.getY();
                }
                if (U > 1) {
                    f = -3.4028235E38f;
                }
                i++;
            } else if (f == Float.MAX_VALUE) {
                return uo9Var.getHeight();
            } else {
                return f;
            }
        }
    }

    public final void W0(boolean z) {
        this.l2 = z;
        this.S1.O(false);
    }

    public final void X0() {
        List list;
        TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption;
        ArrayList arrayList = this.f2;
        arrayList.clear();
        if (arrayList.isEmpty() && (list = this.T1) != null && !list.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            long j = 0;
            for (int size = this.T1.size() - 1; size >= 0; size--) {
                TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption2 = (TLRPC.TL_premiumGiftCodeOption) this.T1.get(size);
                if (!"XTR".equalsIgnoreCase(tL_premiumGiftCodeOption2.currency)) {
                    Iterator it = this.T1.iterator();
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
                    v75 v75Var = new v75(tL_premiumGiftCodeOption2, tL_premiumGiftCodeOption);
                    arrayList.add(v75Var);
                    if (g41.b()) {
                        if (v75Var.f() > j) {
                            j = v75Var.f();
                        }
                    } else if (v75Var.h() != null && yk0.h().j()) {
                        z53 z53Var = new z53();
                        z53Var.c = "inapp";
                        z53Var.b = v75Var.h();
                        arrayList2.add(z53Var.a());
                    }
                }
            }
            if (g41.b()) {
                int size2 = arrayList.size();
                int i = 0;
                while (i < size2) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((v75) obj).g = j;
                }
            } else if (!arrayList2.isEmpty()) {
                System.currentTimeMillis();
                yk0.h().o(arrayList2, new h85(this));
            }
        }
        if (arrayList.isEmpty()) {
            nq0.l(this.R1, null, new lq3(this, (byte) 12));
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        suc sucVar;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings;
        if (i == j38.s5) {
            X0();
        } else if (i == j38.L3) {
            suc sucVar2 = this.S1;
            if (sucVar2 != null) {
                sucVar2.O(true);
            }
        } else if (i == j38.G0) {
            if (!this.L) {
                long longValue = ((Long) objArr[0]).longValue();
                long j = this.V1;
                if (longValue == j && j > 0) {
                    int i3 = this.R1;
                    TLRPC.UserFull b2 = pq7.v1(i3).b2(j);
                    if (j != hwc.h(i3).e() && b2 != null) {
                        disallowedGiftsSettings = b2.disallowed_stargifts;
                    } else {
                        disallowedGiftsSettings = null;
                    }
                    this.U1 = disallowedGiftsSettings;
                    if (disallowedGiftsSettings != null && disallowedGiftsSettings.disallow_premium_gifts && disallowedGiftsSettings.disallow_unique_stargifts && disallowedGiftsSettings.disallow_limited_stargifts && disallowedGiftsSettings.disallow_unlimited_stargifts) {
                        dismiss();
                        e T = LaunchActivity.T();
                        if (T != null) {
                            y50.w(xo6.a0(null, null, 2131743188, km3.s(j)), d61.b0(T), 2131624012, 36);
                            return;
                        }
                        return;
                    }
                    suc sucVar3 = this.S1;
                    if (sucVar3 != null) {
                        sucVar3.O(true);
                    }
                }
                ArrayList arrayList = this.f2;
                if (arrayList == null || arrayList.isEmpty()) {
                    X0();
                    suc sucVar4 = this.S1;
                    if (sucVar4 != null) {
                        sucVar4.O(true);
                    }
                }
            }
        } else if (i == j38.O3) {
            if (!this.L) {
                TL_stars.StarGift starGift = (TL_stars.StarGift) objArr[0];
                new d61(this.c, this.K0).s(starGift.sticker, xo6.M0(2131749834, null), cn.W2(xo6.H(',', "Gift2SoldOutCount", starGift.availability_total))).j();
                suc sucVar5 = this.S1;
                if (sucVar5 != null) {
                    sucVar5.O(true);
                }
            }
        } else if (i == j38.M3 && objArr[1] == this.g2 && (sucVar = this.S1) != null) {
            sucVar.O(true);
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        int i = this.R1;
        j38.f(i).n(this, j38.s5);
        j38.f(i).n(this, j38.L3);
        j38.f(i).n(this, j38.G0);
        j38.f(i).n(this, j38.O3);
        j38.f(i).n(this, j38.M3);
    }

    @Override
    public final void l0() {
        try {
            super.l0();
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final void show() {
        int i = this.R1;
        if (pq7.v1(i).A2()) {
            i5.b(i);
            return;
        }
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings = this.U1;
        if (disallowedGiftsSettings != null && disallowedGiftsSettings.disallow_premium_gifts && disallowedGiftsSettings.disallow_unique_stargifts && disallowedGiftsSettings.disallow_limited_stargifts && disallowedGiftsSettings.disallow_unlimited_stargifts) {
            e T = LaunchActivity.T();
            if (T != null) {
                y50.w(xo6.a0(null, null, 2131743188, km3.s(this.V1)), d61.b0(T), 2131624012, 36);
                return;
            }
            return;
        }
        super.show();
    }

    public c95(LaunchActivity launchActivity, int i, long j) {
        this(launchActivity, i, j, null, null);
    }
}
