package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import j$.time.DayOfWeek;
import j$.time.format.TextStyle;
import java.util.ArrayList;
import java.util.Calendar;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_account_updateBusinessWorkHours;
import org.telegram.ui.ActionBar.e;
public final class o98 extends e implements r28 {
    public ptc a;
    public y3b b;
    public boolean c;
    public boolean d;
    public ArrayList[] e;
    public ArrayList[] f;
    public String h;
    public String n;

    public o98() {
        super(null);
        this.e = null;
        this.f = new ArrayList[]{new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList()};
    }

    public static ArrayList[] j0(ArrayList arrayList) {
        int i;
        ArrayList[] arrayListArr = new ArrayList[7];
        for (int i2 = 0; i2 < 7; i2++) {
            arrayListArr[i2] = new ArrayList();
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            TL_account.TL_businessWeeklyOpen tL_businessWeeklyOpen = (TL_account.TL_businessWeeklyOpen) arrayList.get(i3);
            int i4 = tL_businessWeeklyOpen.start_minute;
            int i5 = i4 % 1440;
            arrayListArr[(i4 / 1440) % 7].add(new n98(i5, (tL_businessWeeklyOpen.end_minute - i4) + i5));
        }
        int i6 = 0;
        while (i6 < 7) {
            int i7 = i6 * 1440;
            int i8 = i6 + 1;
            int i9 = i8 * 1440;
            int i10 = i7;
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                TL_account.TL_businessWeeklyOpen tL_businessWeeklyOpen2 = (TL_account.TL_businessWeeklyOpen) arrayList.get(i11);
                if (tL_businessWeeklyOpen2.start_minute <= i10 && (i = tL_businessWeeklyOpen2.end_minute) >= i10) {
                    i10 = i + 1;
                }
            }
            if (i10 >= i9) {
                int i12 = (i6 + 6) % 7;
                if (!arrayListArr[i12].isEmpty() && ((n98) y50.g(1, arrayListArr[i12])).b >= 1440) {
                    ((n98) y50.g(1, arrayListArr[i12])).b = 1439;
                }
                int min = Math.min((i10 - i7) - 1, 2879);
                ArrayList arrayList2 = arrayListArr[(i6 + 8) % 7];
                if (min >= 1440 && !arrayList2.isEmpty() && ((n98) arrayList2.get(0)).a < min - 1440) {
                    min = ((n98) arrayList2.get(0)).a + 1439;
                }
                arrayListArr[i6].clear();
                arrayListArr[i6].add(new n98(0, min));
            } else {
                int i13 = i8 % 7;
                if (!arrayListArr[i6].isEmpty() && !arrayListArr[i13].isEmpty()) {
                    n98 n98Var = (n98) y50.g(1, arrayListArr[i6]);
                    n98 n98Var2 = (n98) arrayListArr[i13].get(0);
                    int i14 = n98Var.b;
                    if (i14 > 1440 && i14 - 1439 == n98Var2.a) {
                        n98Var.b = 1439;
                        n98Var2.a = 0;
                    }
                }
            }
            i6 = i8;
        }
        return arrayListArr;
    }

    public static String k0(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return uo6.M0(2131752698, null);
        }
        if (m0(arrayList)) {
            return uo6.M0(2131752697, null);
        }
        String str = "";
        for (int i = 0; i < arrayList.size(); i++) {
            n98 n98Var = (n98) arrayList.get(i);
            if (i > 0) {
                str = str.concat("\n");
            }
            str = str + n98.a(n98Var.a) + " - " + n98.a(n98Var.b);
        }
        return str;
    }

    public static boolean m0(ArrayList arrayList) {
        if (arrayList == null || arrayList.isEmpty()) {
            return false;
        }
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            n98 n98Var = (n98) arrayList.get(i2);
            if (i < n98Var.a) {
                return false;
            }
            i = n98Var.b;
        }
        if (i != 1439 && i != 1440) {
            return false;
        }
        return true;
    }

    public static String r0(int i, TLRPC.User user, TL_account.TL_businessWorkHours tL_businessWorkHours) {
        int i2;
        if (tL_businessWorkHours == null) {
            return null;
        }
        ArrayList[] j0 = j0(tL_businessWorkHours.weekly_open);
        StringBuilder sb = new StringBuilder();
        if (user != null) {
            sb.append(uo6.a0(null, null, 2131752702, lvc.r(user)));
            sb.append("\n");
        }
        for (int i3 = 0; i3 < 7; i3++) {
            ArrayList arrayList = j0[i3];
            String displayName = DayOfWeek.values()[i3].getDisplayName(TextStyle.FULL, uo6.D0().y);
            sb.append(displayName.substring(0, 1).toUpperCase() + displayName.substring(1));
            sb.append(": ");
            if (m0(arrayList)) {
                sb.append(uo6.M0(2131752684, null));
            } else if (arrayList.isEmpty()) {
                sb.append(uo6.M0(2131752688, null));
            } else {
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    if (i4 > 0) {
                        sb.append(", ");
                    }
                    n98 n98Var = (n98) arrayList.get(i4);
                    sb.append(n98.a(n98Var.a));
                    sb.append(" - ");
                    sb.append(n98.a(n98Var.b));
                }
            }
            sb.append("\n");
        }
        TLRPC.TL_timezone a = mcc.b(i).a(tL_businessWorkHours.timezone_id);
        int rawOffset = Calendar.getInstance().getTimeZone().getRawOffset() / 1000;
        if (a == null) {
            i2 = 0;
        } else {
            i2 = a.utc_offset;
        }
        if ((rawOffset - i2) / 60 != 0 && a != null) {
            mcc.b(i);
            sb.append(uo6.a0(null, null, 2131752703, mcc.e(a, true)));
        }
        return sb.toString();
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setTitle(uo6.M0(2131752707, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new y46(this, (byte) 14));
        this.b = this.simpleActionBar.E(1, uo6.M0(2131745508, null), null, null);
        h0(false);
        FrameLayout frameLayout = new FrameLayout(context);
        ptc ptcVar = new ptc(this, new m35(this, (byte) 25), new gs6(this, (byte) 27), null);
        this.a = ptcVar;
        ptcVar.z1();
        ptc ptcVar2 = this.a;
        ptcVar2.j3.r = false;
        ptcVar2.setSectionsDrawBackground(true);
        frameLayout.addView(this.a, eff.c(-1.0f, -1));
        q0();
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        jtc jtcVar;
        if (i == v28.G0) {
            q0();
        } else if (i == v28.x3) {
            if (this.e == null) {
                this.n = mcc.b(this.currentAccount).c();
            }
            ptc ptcVar = this.a;
            if (ptcVar != null && (jtcVar = ptcVar.j3) != null) {
                jtcVar.O(true);
            }
        }
    }

    public final void g0(int i) {
        n98 n98Var;
        n98 n98Var2 = null;
        if (this.f[i].isEmpty()) {
            n98Var = null;
        } else {
            n98Var = (n98) y50.g(1, this.f[i]);
        }
        if (n98Var != null) {
            int i2 = (i + 6) % 7;
            if (!this.f[i2].isEmpty()) {
                n98Var2 = (n98) y50.g(1, this.f[i2]);
            }
            if (n98Var2 != null && n98Var2.b > 1439) {
                n98Var2.b = 1439;
                if (n98Var2.a >= 1439) {
                    this.f[i2].remove(n98Var2);
                }
                View K1 = this.a.K1(i2);
                if (K1 instanceof g48) {
                    ((g48) K1).setValue(k0(this.f[i2]));
                } else {
                    this.a.j3.O(true);
                }
            }
        }
    }

    @Override
    public final un9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0(boolean z) {
        if (this.b == null) {
            return;
        }
        this.b.a(l0(), z);
    }

    public final void i0(ArrayList arrayList) {
        String M0 = uo6.M0(2131752707, null);
        String M02 = uo6.M0(2131752692, null);
        yrc yrcVar = new yrc(2);
        yrcVar.m = M0;
        yrcVar.p = M02;
        yrcVar.k = 2131623939;
        arrayList.add(yrcVar);
        yrc i = yrc.i(-1, uo6.M0(2131752672, null));
        i.N(this.d);
        arrayList.add(i);
        arrayList.add(yrc.D(-100, null));
        if (this.d) {
            arrayList.add(yrc.v(uo6.M0(2131752707, null)));
            int i2 = 0;
            while (true) {
                ArrayList[] arrayListArr = this.f;
                if (i2 < arrayListArr.length) {
                    if (arrayListArr[i2] == null) {
                        arrayListArr[i2] = new ArrayList();
                    }
                    String displayName = DayOfWeek.values()[i2].getDisplayName(TextStyle.FULL, uo6.D0().y);
                    String k0 = k0(this.f[i2]);
                    yrc yrcVar2 = new yrc(5);
                    yrcVar2.d = i2;
                    yrcVar2.m = displayName.substring(0, 1).toUpperCase() + displayName.substring(1);
                    yrcVar2.n = k0;
                    yrcVar2.N(!this.f[i2].isEmpty());
                    arrayList.add(yrcVar2);
                    i2++;
                } else {
                    arrayList.add(yrc.D(-101, null));
                    arrayList.add(yrc.f(uo6.M0(2131752671, null), mcc.b(this.currentAccount).d(this.n, false), -2));
                    arrayList.add(yrc.D(-102, null));
                    return;
                }
            }
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final boolean l0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o98.l0():boolean");
    }

    public final void n0(View view, String str) {
        mcc b = mcc.b(this.currentAccount);
        this.n = str;
        ((w3c) view).w(b.d(str, false), true);
        h0(true);
    }

    public final void o0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error != null) {
            this.b.b(false);
            b61.e0(tL_error);
        } else if (tLObject instanceof TLRPC.TL_boolFalse) {
            if (getParentActivity() != null) {
                this.b.b(false);
                bxb.v(null, 2131743328, b61.b0(this), null);
            }
        } else if (!this.isFinished && !this.finishing) {
            finishFragment();
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        mcc.b(this.currentAccount).g();
        this.n = mcc.b(this.currentAccount).c();
        getNotificationCenter().b(this, v28.G0);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, v28.G0);
        super.onFragmentDestroy();
        p0();
    }

    public final void p0() {
        if (this.b.y.f) {
            return;
        }
        if (!l0()) {
            finishFragment();
            return;
        }
        this.b.b(true);
        TLRPC.UserFull c2 = getMessagesController().c2(getUserConfig().e());
        TLMethod_account_updateBusinessWorkHours tLMethod_account_updateBusinessWorkHours = new TLMethod_account_updateBusinessWorkHours();
        ArrayList[] arrayListArr = this.f;
        ArrayList arrayList = new ArrayList();
        if (arrayListArr != null) {
            for (int i = 0; i < arrayListArr.length; i++) {
                if (arrayListArr[i] != null) {
                    for (int i2 = 0; i2 < arrayListArr[i].size(); i2++) {
                        n98 n98Var = (n98) arrayListArr[i].get(i2);
                        TL_account.TL_businessWeeklyOpen tL_businessWeeklyOpen = new TL_account.TL_businessWeeklyOpen();
                        int i3 = i * 1440;
                        tL_businessWeeklyOpen.start_minute = n98Var.a + i3;
                        tL_businessWeeklyOpen.end_minute = i3 + n98Var.b;
                        arrayList.add(tL_businessWeeklyOpen);
                    }
                }
            }
        }
        if (this.d && !arrayList.isEmpty()) {
            TL_account.TL_businessWorkHours tL_businessWorkHours = new TL_account.TL_businessWorkHours();
            tL_businessWorkHours.timezone_id = this.n;
            tL_businessWorkHours.weekly_open.addAll(arrayList);
            tLMethod_account_updateBusinessWorkHours.business_work_hours = tL_businessWorkHours;
            if (c2 != null) {
                c2.flags2 |= 1;
                c2.business_work_hours = tL_businessWorkHours;
            }
        } else if (c2 != null) {
            c2.flags2 &= -2;
            c2.business_work_hours = null;
        }
        getConnectionsManager().sendRequest(tLMethod_account_updateBusinessWorkHours, new qk5(this, (byte) 15));
        getMessagesStorage().p2(c2, false);
    }

    public final void q0() {
        boolean z;
        jtc jtcVar;
        if (this.c) {
            return;
        }
        TLRPC.UserFull c2 = getMessagesController().c2(getUserConfig().e());
        if (c2 == null) {
            getMessagesController().t3(getClassGuid(), getUserConfig().f(), true);
            return;
        }
        TL_account.TL_businessWorkHours tL_businessWorkHours = c2.business_work_hours;
        if (tL_businessWorkHours != null) {
            z = true;
        } else {
            z = false;
        }
        this.d = z;
        if (z) {
            String str = tL_businessWorkHours.timezone_id;
            this.n = str;
            this.h = str;
            this.e = j0(tL_businessWorkHours.weekly_open);
            this.f = j0(c2.business_work_hours.weekly_open);
        } else {
            String c = mcc.b(this.currentAccount).c();
            this.n = c;
            this.h = c;
            this.e = null;
            this.f = new ArrayList[7];
            int i = 0;
            while (true) {
                ArrayList[] arrayListArr = this.f;
                if (i >= arrayListArr.length) {
                    break;
                }
                arrayListArr[i] = new ArrayList();
                if (i >= 0 && i < 5) {
                    this.f[i].add(new n98(0, 1439));
                }
                i++;
            }
        }
        ptc ptcVar = this.a;
        if (ptcVar != null && (jtcVar = ptcVar.j3) != null) {
            jtcVar.O(true);
        }
        h0(false);
        this.c = true;
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
