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
import org.telegram.ui.ActionBar.e;
public final class rv7 extends e implements ap7 {
    public hcc a;
    public yna b;
    public boolean c;
    public boolean d;
    public ArrayList[] e;
    public ArrayList[] f;
    public String h;
    public String n;

    public rv7() {
        super(null);
        this.e = null;
        this.f = new ArrayList[]{new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList()};
    }

    public static ArrayList[] a0(ArrayList arrayList) {
        int i;
        ArrayList[] arrayListArr = new ArrayList[7];
        for (int i2 = 0; i2 < 7; i2++) {
            arrayListArr[i2] = new ArrayList();
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            TL_account.TL_businessWeeklyOpen tL_businessWeeklyOpen = (TL_account.TL_businessWeeklyOpen) arrayList.get(i3);
            int i4 = tL_businessWeeklyOpen.start_minute;
            int i5 = i4 % 1440;
            arrayListArr[(i4 / 1440) % 7].add(new qv7(i5, (tL_businessWeeklyOpen.end_minute - i4) + i5));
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
                if (!arrayListArr[i12].isEmpty() && ((qv7) b00.g(1, arrayListArr[i12])).b >= 1440) {
                    ((qv7) b00.g(1, arrayListArr[i12])).b = 1439;
                }
                int min = Math.min((i10 - i7) - 1, 2879);
                ArrayList arrayList2 = arrayListArr[(i6 + 8) % 7];
                if (min >= 1440 && !arrayList2.isEmpty() && ((qv7) arrayList2.get(0)).a < min - 1440) {
                    min = ((qv7) arrayList2.get(0)).a + 1439;
                }
                arrayListArr[i6].clear();
                arrayListArr[i6].add(new qv7(0, min));
            } else {
                int i13 = i8 % 7;
                if (!arrayListArr[i6].isEmpty() && !arrayListArr[i13].isEmpty()) {
                    qv7 qv7Var = (qv7) b00.g(1, arrayListArr[i6]);
                    qv7 qv7Var2 = (qv7) arrayListArr[i13].get(0);
                    int i14 = qv7Var.b;
                    if (i14 > 1440 && i14 - 1439 == qv7Var2.a) {
                        qv7Var.b = 1439;
                        qv7Var2.a = 0;
                    }
                }
            }
            i6 = i8;
        }
        return arrayListArr;
    }

    public static String b0(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return sc6.M0(2131752728, null);
        }
        if (d0(arrayList)) {
            return sc6.M0(2131752727, null);
        }
        String str = "";
        for (int i = 0; i < arrayList.size(); i++) {
            qv7 qv7Var = (qv7) arrayList.get(i);
            if (i > 0) {
                str = str.concat("\n");
            }
            str = str + qv7.a(qv7Var.a) + " - " + qv7.a(qv7Var.b);
        }
        return str;
    }

    public static boolean d0(ArrayList arrayList) {
        if (arrayList == null || arrayList.isEmpty()) {
            return false;
        }
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            qv7 qv7Var = (qv7) arrayList.get(i2);
            if (i < qv7Var.a) {
                return false;
            }
            i = qv7Var.b;
        }
        if (i != 1439 && i != 1440) {
            return false;
        }
        return true;
    }

    public static String i0(int i, TLRPC.User user, TL_account.TL_businessWorkHours tL_businessWorkHours) {
        int i2;
        if (tL_businessWorkHours == null) {
            return null;
        }
        ArrayList[] a0 = a0(tL_businessWorkHours.weekly_open);
        StringBuilder sb = new StringBuilder();
        if (user != null) {
            sb.append(sc6.a0(null, null, 2131752732, cec.r(user)));
            sb.append("\n");
        }
        for (int i3 = 0; i3 < 7; i3++) {
            ArrayList arrayList = a0[i3];
            String displayName = DayOfWeek.values()[i3].getDisplayName(TextStyle.FULL, sc6.D0().y);
            sb.append(displayName.substring(0, 1).toUpperCase() + displayName.substring(1));
            sb.append(": ");
            if (d0(arrayList)) {
                sb.append(sc6.M0(2131752714, null));
            } else if (arrayList.isEmpty()) {
                sb.append(sc6.M0(2131752718, null));
            } else {
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    if (i4 > 0) {
                        sb.append(", ");
                    }
                    qv7 qv7Var = (qv7) arrayList.get(i4);
                    sb.append(qv7.a(qv7Var.a));
                    sb.append(" - ");
                    sb.append(qv7.a(qv7Var.b));
                }
            }
            sb.append("\n");
        }
        TLRPC.TL_timezone a = ovb.b(i).a(tL_businessWorkHours.timezone_id);
        int rawOffset = Calendar.getInstance().getTimeZone().getRawOffset() / 1000;
        if (a == null) {
            i2 = 0;
        } else {
            i2 = a.utc_offset;
        }
        if ((rawOffset - i2) / 60 != 0 && a != null) {
            ovb.b(i);
            sb.append(sc6.a0(null, null, 2131752733, ovb.e(a, true)));
        }
        return sb.toString();
    }

    public final void X(int i) {
        qv7 qv7Var;
        qv7 qv7Var2 = null;
        if (this.f[i].isEmpty()) {
            qv7Var = null;
        } else {
            qv7Var = (qv7) b00.g(1, this.f[i]);
        }
        if (qv7Var != null) {
            int i2 = (i + 6) % 7;
            if (!this.f[i2].isEmpty()) {
                qv7Var2 = (qv7) b00.g(1, this.f[i2]);
            }
            if (qv7Var2 != null && qv7Var2.b > 1439) {
                qv7Var2.b = 1439;
                if (qv7Var2.a >= 1439) {
                    this.f[i2].remove(qv7Var2);
                }
                View E1 = this.a.E1(i2);
                if (E1 instanceof pq7) {
                    ((pq7) E1).setValue(b0(this.f[i2]));
                } else {
                    this.a.g3.O(true);
                }
            }
        }
    }

    public final void Y(boolean z) {
        if (this.b == null) {
            return;
        }
        this.b.a(c0(), z);
    }

    public final void Z(ArrayList arrayList) {
        String M0 = sc6.M0(2131752737, null);
        String M02 = sc6.M0(2131752722, null);
        tac tacVar = new tac(2);
        tacVar.m = M0;
        tacVar.p = M02;
        tacVar.k = 2131623939;
        arrayList.add(tacVar);
        tac i = tac.i(-1, sc6.M0(2131752702, null));
        i.L(this.d);
        arrayList.add(i);
        arrayList.add(tac.B(-100, null));
        if (this.d) {
            dp1.o(2131752737, null, arrayList);
            int i2 = 0;
            while (true) {
                ArrayList[] arrayListArr = this.f;
                if (i2 < arrayListArr.length) {
                    if (arrayListArr[i2] == null) {
                        arrayListArr[i2] = new ArrayList();
                    }
                    String displayName = DayOfWeek.values()[i2].getDisplayName(TextStyle.FULL, sc6.D0().y);
                    String b0 = b0(this.f[i2]);
                    tac tacVar2 = new tac(5);
                    tacVar2.d = i2;
                    tacVar2.m = displayName.substring(0, 1).toUpperCase() + displayName.substring(1);
                    tacVar2.n = b0;
                    tacVar2.L(!this.f[i2].isEmpty());
                    arrayList.add(tacVar2);
                    i2++;
                } else {
                    arrayList.add(tac.B(-101, null));
                    arrayList.add(tac.f(sc6.M0(2131752701, null), ovb.b(this.currentAccount).d(this.n, false), -2));
                    arrayList.add(tac.B(-102, null));
                    return;
                }
            }
        }
    }

    public final boolean c0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rv7.c0():boolean");
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(sc6.M0(2131752737, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ym5(this, (byte) 15));
        this.b = this.simpleActionBar.u(sc6.M0(2131745666, null));
        Y(false);
        FrameLayout frameLayout = new FrameLayout(context);
        hcc hccVar = new hcc(this, new vu4(this, (byte) 23), new gn6(this, (byte) 24), null);
        this.a = hccVar;
        hccVar.u1();
        hcc hccVar2 = this.a;
        hccVar2.g3.r = false;
        hccVar2.setSectionsDrawBackground(true);
        frameLayout.addView(this.a, que.c(-1.0f, -1));
        h0();
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ccc cccVar;
        if (i == ep7.E0) {
            h0();
        } else if (i == ep7.t3) {
            if (this.e == null) {
                this.n = ovb.b(this.currentAccount).c();
            }
            hcc hccVar = this.a;
            if (hccVar != null && (cccVar = hccVar.g3) != null) {
                cccVar.O(true);
            }
        }
    }

    public final void e0(View view, String str) {
        ovb b = ovb.b(this.currentAccount);
        this.n = str;
        ((hnb) view).w(b.d(str, false), true);
        Y(true);
    }

    public final void f0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error != null) {
            this.b.b(false);
            e31.e0(tL_error);
        } else if (tLObject instanceof TLRPC.TL_boolFalse) {
            if (getParentActivity() != null) {
                this.b.b(false);
                mqb.x(null, 2131743526, e31.b0(this), null);
            }
        } else if (!this.isFinished && !this.finishing) {
            finishFragment();
        }
    }

    public final void g0() {
        if (this.b.y.f) {
            return;
        }
        if (!c0()) {
            finishFragment();
            return;
        }
        this.b.b(true);
        TLRPC.UserFull Y1 = getMessagesController().Y1(getUserConfig().e());
        TL_account.updateBusinessWorkHours updatebusinessworkhours = new TL_account.updateBusinessWorkHours();
        ArrayList[] arrayListArr = this.f;
        ArrayList arrayList = new ArrayList();
        if (arrayListArr != null) {
            for (int i = 0; i < arrayListArr.length; i++) {
                if (arrayListArr[i] != null) {
                    for (int i2 = 0; i2 < arrayListArr[i].size(); i2++) {
                        qv7 qv7Var = (qv7) arrayListArr[i].get(i2);
                        TL_account.TL_businessWeeklyOpen tL_businessWeeklyOpen = new TL_account.TL_businessWeeklyOpen();
                        int i3 = i * 1440;
                        tL_businessWeeklyOpen.start_minute = qv7Var.a + i3;
                        tL_businessWeeklyOpen.end_minute = i3 + qv7Var.b;
                        arrayList.add(tL_businessWeeklyOpen);
                    }
                }
            }
        }
        if (this.d && !arrayList.isEmpty()) {
            TL_account.TL_businessWorkHours tL_businessWorkHours = new TL_account.TL_businessWorkHours();
            tL_businessWorkHours.timezone_id = this.n;
            tL_businessWorkHours.weekly_open.addAll(arrayList);
            updatebusinessworkhours.flags |= 1;
            updatebusinessworkhours.business_work_hours = tL_businessWorkHours;
            if (Y1 != null) {
                Y1.flags2 |= 1;
                Y1.business_work_hours = tL_businessWorkHours;
            }
        } else if (Y1 != null) {
            Y1.flags2 &= -2;
            Y1.business_work_hours = null;
        }
        getConnectionsManager().sendRequest(updatebusinessworkhours, new t25(this, (byte) 16));
        getMessagesStorage().l2(Y1, false);
    }

    @Override
    public final l99 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0() {
        boolean z;
        ccc cccVar;
        if (this.c) {
            return;
        }
        TLRPC.UserFull Y1 = getMessagesController().Y1(getUserConfig().e());
        if (Y1 == null) {
            getMessagesController().o3(getClassGuid(), getUserConfig().f(), true);
            return;
        }
        TL_account.TL_businessWorkHours tL_businessWorkHours = Y1.business_work_hours;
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
            this.e = a0(tL_businessWorkHours.weekly_open);
            this.f = a0(Y1.business_work_hours.weekly_open);
        } else {
            String c = ovb.b(this.currentAccount).c();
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
                    this.f[i].add(new qv7(0, 1439));
                }
                i++;
            }
        }
        hcc hccVar = this.a;
        if (hccVar != null && (cccVar = hccVar.g3) != null) {
            cccVar.O(true);
        }
        Y(false);
        this.c = true;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        ovb.b(this.currentAccount).g();
        this.n = ovb.b(this.currentAccount).c();
        getNotificationCenter().b(this, ep7.E0);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, ep7.E0);
        super.onFragmentDestroy();
        g0();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
