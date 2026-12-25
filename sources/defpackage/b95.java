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
public final class b95 extends j11 implements r28 {
    public final ArrayList A2;
    public boolean B2;
    public int C2;
    public ra5 D2;
    public boolean E2;
    public final int R1;
    public jtc S1;
    public List T1;
    public TLRPC.DisallowedGiftsSettings U1;
    public final long V1;
    public final boolean W1;
    public final String X1;
    public final b6 Y1;
    public final FrameLayout Z1;
    public final LinearLayout a2;
    public final bf4 b2;
    public final m85 c2;
    public final a51 d2;
    public final a51 e2;
    public final ArrayList f2;
    public final qfb g2;
    public int h2;
    public int i2;
    public int j2;
    public int k2;
    public boolean l2;
    public boolean m2;
    public boolean n2;
    public boolean o2;
    public jhb p2;
    public final tj6 q2;
    public final TextView r2;
    public final TextView s2;
    public boolean t2;
    public final v3b u2;
    public final ep0 v2;
    public final View w2;
    public final View x2;
    public final xfa y2;
    public final n4d z2;

    public b95(final android.content.Context r34, final int r35, final long r36, java.util.List r38, final defpackage.cxc r39) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b95.<init>(android.content.Context, int, long, java.util.List, cxc):void");
    }

    @Override
    public final tn9 C0(un9 un9Var) {
        jtc jtcVar = new jtc(this.m1, getContext(), this.R1, 0, true, new m35(this, (byte) 3), this.K0);
        this.S1 = jtcVar;
        jtcVar.r = false;
        return jtcVar;
    }

    @Override
    public final CharSequence F0() {
        if (this.W1) {
            return uo6.M0(2131749805, null);
        }
        return s24.m(uo6.a0(null, null, 2131749714, this.X1), null, false, null, 0);
    }

    @Override
    public final void I0(android.graphics.Canvas r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b95.I0(android.graphics.Canvas, int):void");
    }

    @Override
    public final void S0() {
        super.S0();
        v3b v3bVar = this.u2;
        if (v3bVar != null) {
            v3bVar.setTitle(F0());
        }
    }

    public final void U0(ArrayList arrayList, jtc jtcVar) {
        boolean z;
        ArrayList arrayList2;
        boolean z2;
        boolean z3;
        float f;
        float f2;
        float f3;
        long j;
        float f4;
        qfb qfbVar;
        TL_stars.StarGift starGift;
        boolean z4;
        boolean z5;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings;
        boolean z6;
        boolean z7;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings2;
        n4d n4dVar;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings3;
        qfb qfbVar2;
        qfb qfbVar3;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings4;
        this.B2 = false;
        this.t2 = false;
        if (!this.W1 && this.V1 >= 0 && ((disallowedGiftsSettings4 = this.U1) == null || !disallowedGiftsSettings4.disallow_premium_gifts)) {
            arrayList.add(yrc.k(this.Y1));
            this.t2 = true;
            arrayList.add(yrc.k(this.Z1));
            ArrayList arrayList3 = this.f2;
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                ArrayList arrayList4 = this.f2;
                int size = arrayList4.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList4.get(i);
                    i++;
                    int i2 = t85.b;
                    yrc M = yrc.M(t85.class);
                    M.v = 1;
                    M.H = (s75) obj;
                    arrayList.add(M);
                }
            } else {
                yrc q = yrc.q(1, 34);
                q.v = 1;
                arrayList.add(q);
                yrc q2 = yrc.q(2, 34);
                q2.v = 1;
                arrayList.add(q2);
                yrc q3 = yrc.q(3, 34);
                q3.v = 1;
                arrayList.add(q3);
            }
            z = true;
        } else {
            z = false;
        }
        zfb v = zfb.v(this.R1, false);
        if (this.l2) {
            arrayList2 = v.J;
        } else {
            arrayList2 = v.I;
        }
        if (this.U1 != null) {
            arrayList2 = (ArrayList) Collection.EL.stream(arrayList2).filter(new yo1(this, (byte) 3)).collect(Collectors.toCollection(new zo1((byte) 0)));
        }
        if (this.V1 < 0) {
            arrayList2 = (ArrayList) Collection.EL.stream(arrayList2).filter(new zi((byte) 5)).collect(Collectors.toCollection(new zo1((byte) 0)));
        }
        if (this.V1 != yuc.h(this.R1).e() && (qfbVar3 = this.g2) != null) {
            ArrayList arrayList5 = qfbVar3.l;
            int size2 = arrayList5.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList5.get(i3);
                i3++;
                TL_stars.StarGift starGift2 = ((TL_stars.SavedStarGift) obj2).gift;
                if ((starGift2 instanceof TL_stars.TL_starGiftUnique) && !b98.p(starGift2)) {
                    z2 = true;
                    break;
                }
            }
        }
        z2 = false;
        float f5 = 300.0f;
        if (!cq7.w1(this.R1).r4.M2.f && (!arrayList2.isEmpty() || ((disallowedGiftsSettings3 = this.U1) != null && !disallowedGiftsSettings3.disallow_unique_stargifts && (qfbVar2 = this.g2) != null && !qfbVar2.l.isEmpty()))) {
            if (!z) {
                arrayList.add(yrc.k(this.Y1));
            } else {
                arrayList.add(yrc.F(cn.M(16.0f)));
            }
            arrayList.add(yrc.k(this.a2));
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
                arrayList6.add(uo6.M0(2131749816, null));
            }
            TLRPC.DisallowedGiftsSettings disallowedGiftsSettings6 = this.U1;
            if ((disallowedGiftsSettings6 == null || !disallowedGiftsSettings6.disallow_unique_stargifts) && z2) {
                this.i2 = arrayList6.size();
                arrayList6.add(uo6.M0(2131749812, null));
            }
            this.j2 = arrayList6.size();
            arrayList6.add(uo6.M0(2131749815, null));
            if ((this.m2 || this.o2) && !this.n2) {
                this.k2 = this.j2;
            }
            arrayList.add(yrc.n(this.x2, 52));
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
                        n4dVar = this.z2;
                        if (i5 >= size3) {
                            break;
                        }
                        n4dVar.a(i5, (CharSequence) arrayList6.get(i5));
                        i5++;
                    }
                    n4dVar.b();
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
                k93 k93Var = k93.h;
                duration.setInterpolator(k93Var).start();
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
                scaleX2.scaleY(f6).setDuration(380L).setInterpolator(k93Var).start();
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
                    if ((starGift3 instanceof TL_stars.TL_starGiftUnique) && !b98.p(starGift3)) {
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
                        yrc i11 = t85.i(i10, starGift4, z6, z7, false, false, false);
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
                    arrayList.add(t85.i(i12, starGift, z4, z5, true, false, false));
                    i8++;
                }
            }
            int i13 = this.k2;
            int i14 = this.i2;
            if (i13 == i14 && (qfbVar = this.g2) != null && !qfbVar.j) {
                qfbVar.a();
                yrc q4 = yrc.q(4, 34);
                q4.v = 1;
                arrayList.add(q4);
                yrc q5 = yrc.q(5, 34);
                q5.v = 1;
                arrayList.add(q5);
                yrc q6 = yrc.q(6, 34);
                q6.v = 1;
                arrayList.add(q6);
            } else if (i13 != i14 && v.C) {
                yrc q7 = yrc.q(4, 34);
                q7.v = 1;
                arrayList.add(q7);
                yrc q8 = yrc.q(5, 34);
                q8.v = 1;
                arrayList.add(q8);
                yrc q9 = yrc.q(6, 34);
                q9.v = 1;
                arrayList.add(q9);
            }
            if (i8 >= 9) {
                f5 = 40.0f;
            }
            arrayList.add(yrc.F(cn.M(f5)));
            return;
        }
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings7 = this.U1;
        if (disallowedGiftsSettings7 != null && !disallowedGiftsSettings7.disallow_unique_stargifts && arrayList2.isEmpty()) {
            arrayList.add(yrc.F(cn.M(300.0f)));
        }
    }

    public final float V0() {
        int i = 0;
        float f = Float.MAX_VALUE;
        while (true) {
            un9 un9Var = this.m1;
            if (i < un9Var.getChildCount()) {
                View childAt = un9Var.getChildAt(i);
                int U = RecyclerView.U(childAt);
                if (U == 1) {
                    return un9Var.getY() + childAt.getY();
                }
                if (U > 1) {
                    f = -3.4028235E38f;
                }
                i++;
            } else if (f == Float.MAX_VALUE) {
                return un9Var.getHeight();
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
                    s75 s75Var = new s75(tL_premiumGiftCodeOption2, tL_premiumGiftCodeOption);
                    arrayList.add(s75Var);
                    if (e41.b()) {
                        if (s75Var.f() > j) {
                            j = s75Var.f();
                        }
                    } else if (s75Var.h() != null && yk0.h().j()) {
                        x53 x53Var = new x53();
                        x53Var.c = "inapp";
                        x53Var.b = s75Var.h();
                        arrayList2.add(x53Var.a());
                    }
                }
            }
            if (e41.b()) {
                int size2 = arrayList.size();
                int i = 0;
                while (i < size2) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((s75) obj).g = j;
                }
            } else if (!arrayList2.isEmpty()) {
                System.currentTimeMillis();
                yk0.h().o(arrayList2, new f85(this));
            }
        }
        if (arrayList.isEmpty()) {
            mq0.l(this.R1, null, new jq3(this, (byte) 12));
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        jtc jtcVar;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings;
        if (i == v28.s5) {
            X0();
        } else if (i == v28.L3) {
            jtc jtcVar2 = this.S1;
            if (jtcVar2 != null) {
                jtcVar2.O(true);
            }
        } else if (i == v28.G0) {
            if (!this.L) {
                long longValue = ((Long) objArr[0]).longValue();
                long j = this.V1;
                if (longValue == j && j > 0) {
                    int i3 = this.R1;
                    TLRPC.UserFull c2 = cq7.w1(i3).c2(j);
                    if (j != yuc.h(i3).e() && c2 != null) {
                        disallowedGiftsSettings = c2.disallowed_stargifts;
                    } else {
                        disallowedGiftsSettings = null;
                    }
                    this.U1 = disallowedGiftsSettings;
                    if (disallowedGiftsSettings != null && disallowedGiftsSettings.disallow_premium_gifts && disallowedGiftsSettings.disallow_unique_stargifts && disallowedGiftsSettings.disallow_limited_stargifts && disallowedGiftsSettings.disallow_unlimited_stargifts) {
                        dismiss();
                        e T = LaunchActivity.T();
                        if (T != null) {
                            y50.w(uo6.a0(null, null, 2131743191, im3.s(j)), b61.b0(T), 2131624012, 36);
                            return;
                        }
                        return;
                    }
                    jtc jtcVar3 = this.S1;
                    if (jtcVar3 != null) {
                        jtcVar3.O(true);
                    }
                }
                ArrayList arrayList = this.f2;
                if (arrayList == null || arrayList.isEmpty()) {
                    X0();
                    jtc jtcVar4 = this.S1;
                    if (jtcVar4 != null) {
                        jtcVar4.O(true);
                    }
                }
            }
        } else if (i == v28.O3) {
            if (!this.L) {
                TL_stars.StarGift starGift = (TL_stars.StarGift) objArr[0];
                new b61(this.c, this.K0).s(starGift.sticker, uo6.M0(2131749833, null), cn.W2(uo6.H(',', "Gift2SoldOutCount", starGift.availability_total))).j();
                jtc jtcVar5 = this.S1;
                if (jtcVar5 != null) {
                    jtcVar5.O(true);
                }
            }
        } else if (i == v28.M3 && objArr[1] == this.g2 && (jtcVar = this.S1) != null) {
            jtcVar.O(true);
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        int i = this.R1;
        v28.f(i).n(this, v28.s5);
        v28.f(i).n(this, v28.L3);
        v28.f(i).n(this, v28.G0);
        v28.f(i).n(this, v28.O3);
        v28.f(i).n(this, v28.M3);
    }

    @Override
    public final void l0() {
        try {
            super.l0();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void show() {
        int i = this.R1;
        if (cq7.w1(i).B2()) {
            i5.b(i);
            return;
        }
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings = this.U1;
        if (disallowedGiftsSettings != null && disallowedGiftsSettings.disallow_premium_gifts && disallowedGiftsSettings.disallow_unique_stargifts && disallowedGiftsSettings.disallow_limited_stargifts && disallowedGiftsSettings.disallow_unlimited_stargifts) {
            e T = LaunchActivity.T();
            if (T != null) {
                y50.w(uo6.a0(null, null, 2131743191, im3.s(this.V1)), b61.b0(T), 2131624012, 36);
                return;
            }
            return;
        }
        super.show();
    }

    public b95(LaunchActivity launchActivity, int i, long j) {
        this(launchActivity, i, j, null, null);
    }
}
