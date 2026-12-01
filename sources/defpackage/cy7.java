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
public final class cy7 extends e implements jr7 {
    public tec a;
    public nqa b;
    public boolean c;
    public boolean d;
    public ArrayList[] e;
    public ArrayList[] f;
    public String h;
    public String n;

    public cy7() {
        super(null);
        this.e = null;
        this.f = new ArrayList[]{new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList()};
    }

    public static ArrayList[] b0(ArrayList arrayList) {
        int i;
        ArrayList[] arrayListArr = new ArrayList[7];
        for (int i2 = 0; i2 < 7; i2++) {
            arrayListArr[i2] = new ArrayList();
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            TL_account.TL_businessWeeklyOpen tL_businessWeeklyOpen = (TL_account.TL_businessWeeklyOpen) arrayList.get(i3);
            int i4 = tL_businessWeeklyOpen.start_minute;
            int i5 = i4 % 1440;
            arrayListArr[(i4 / 1440) % 7].add(new by7(i5, (tL_businessWeeklyOpen.end_minute - i4) + i5));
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
                if (!arrayListArr[i12].isEmpty() && ((by7) m00.g(1, arrayListArr[i12])).b >= 1440) {
                    ((by7) m00.g(1, arrayListArr[i12])).b = 1439;
                }
                int min = Math.min((i10 - i7) - 1, 2879);
                ArrayList arrayList2 = arrayListArr[(i6 + 8) % 7];
                if (min >= 1440 && !arrayList2.isEmpty() && ((by7) arrayList2.get(0)).a < min - 1440) {
                    min = ((by7) arrayList2.get(0)).a + 1439;
                }
                arrayListArr[i6].clear();
                arrayListArr[i6].add(new by7(0, min));
            } else {
                int i13 = i8 % 7;
                if (!arrayListArr[i6].isEmpty() && !arrayListArr[i13].isEmpty()) {
                    by7 by7Var = (by7) m00.g(1, arrayListArr[i6]);
                    by7 by7Var2 = (by7) arrayListArr[i13].get(0);
                    int i14 = by7Var.b;
                    if (i14 > 1440 && i14 - 1439 == by7Var2.a) {
                        by7Var.b = 1439;
                        by7Var2.a = 0;
                    }
                }
            }
            i6 = i8;
        }
        return arrayListArr;
    }

    public static String c0(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return ve6.M0(2131752728, null);
        }
        if (e0(arrayList)) {
            return ve6.M0(2131752727, null);
        }
        String str = "";
        for (int i = 0; i < arrayList.size(); i++) {
            by7 by7Var = (by7) arrayList.get(i);
            if (i > 0) {
                str = str.concat("\n");
            }
            str = str + by7.a(by7Var.a) + " - " + by7.a(by7Var.b);
        }
        return str;
    }

    public static boolean e0(ArrayList arrayList) {
        if (arrayList == null || arrayList.isEmpty()) {
            return false;
        }
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            by7 by7Var = (by7) arrayList.get(i2);
            if (i < by7Var.a) {
                return false;
            }
            i = by7Var.b;
        }
        if (i != 1439 && i != 1440) {
            return false;
        }
        return true;
    }

    public static String j0(int i, TLRPC.User user, TL_account.TL_businessWorkHours tL_businessWorkHours) {
        int i2;
        if (tL_businessWorkHours == null) {
            return null;
        }
        ArrayList[] b0 = b0(tL_businessWorkHours.weekly_open);
        StringBuilder sb = new StringBuilder();
        if (user != null) {
            sb.append(ve6.a0(null, null, 2131752732, ogc.r(user)));
            sb.append("\n");
        }
        for (int i3 = 0; i3 < 7; i3++) {
            ArrayList arrayList = b0[i3];
            String displayName = DayOfWeek.values()[i3].getDisplayName(TextStyle.FULL, ve6.D0().y);
            sb.append(displayName.substring(0, 1).toUpperCase() + displayName.substring(1));
            sb.append(": ");
            if (e0(arrayList)) {
                sb.append(ve6.M0(2131752714, null));
            } else if (arrayList.isEmpty()) {
                sb.append(ve6.M0(2131752718, null));
            } else {
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    if (i4 > 0) {
                        sb.append(", ");
                    }
                    by7 by7Var = (by7) arrayList.get(i4);
                    sb.append(by7.a(by7Var.a));
                    sb.append(" - ");
                    sb.append(by7.a(by7Var.b));
                }
            }
            sb.append("\n");
        }
        TLRPC.TL_timezone a = ayb.b(i).a(tL_businessWorkHours.timezone_id);
        int rawOffset = Calendar.getInstance().getTimeZone().getRawOffset() / 1000;
        if (a == null) {
            i2 = 0;
        } else {
            i2 = a.utc_offset;
        }
        if ((rawOffset - i2) / 60 != 0 && a != null) {
            ayb.b(i);
            sb.append(ve6.a0(null, null, 2131752733, ayb.e(a, true)));
        }
        return sb.toString();
    }

    public final void Y(int i) {
        by7 by7Var;
        by7 by7Var2 = null;
        if (this.f[i].isEmpty()) {
            by7Var = null;
        } else {
            by7Var = (by7) m00.g(1, this.f[i]);
        }
        if (by7Var != null) {
            int i2 = (i + 6) % 7;
            if (!this.f[i2].isEmpty()) {
                by7Var2 = (by7) m00.g(1, this.f[i2]);
            }
            if (by7Var2 != null && by7Var2.b > 1439) {
                by7Var2.b = 1439;
                if (by7Var2.a >= 1439) {
                    this.f[i2].remove(by7Var2);
                }
                View H1 = this.a.H1(i2);
                if (H1 instanceof zs7) {
                    ((zs7) H1).setValue(c0(this.f[i2]));
                } else {
                    this.a.g3.O(true);
                }
            }
        }
    }

    public final void Z(boolean z) {
        if (this.b == null) {
            return;
        }
        this.b.a(d0(), z);
    }

    public final void a0(ArrayList arrayList) {
        String M0 = ve6.M0(2131752737, null);
        String M02 = ve6.M0(2131752722, null);
        fdc fdcVar = new fdc(2);
        fdcVar.m = M0;
        fdcVar.p = M02;
        fdcVar.k = 2131623939;
        arrayList.add(fdcVar);
        fdc i = fdc.i(-1, ve6.M0(2131752702, null));
        i.M(this.d);
        arrayList.add(i);
        arrayList.add(fdc.C(-100, null));
        if (this.d) {
            pp1.o(2131752737, null, arrayList);
            int i2 = 0;
            while (true) {
                ArrayList[] arrayListArr = this.f;
                if (i2 < arrayListArr.length) {
                    if (arrayListArr[i2] == null) {
                        arrayListArr[i2] = new ArrayList();
                    }
                    String displayName = DayOfWeek.values()[i2].getDisplayName(TextStyle.FULL, ve6.D0().y);
                    String c0 = c0(this.f[i2]);
                    fdc fdcVar2 = new fdc(5);
                    fdcVar2.d = i2;
                    fdcVar2.m = displayName.substring(0, 1).toUpperCase() + displayName.substring(1);
                    fdcVar2.n = c0;
                    fdcVar2.M(!this.f[i2].isEmpty());
                    arrayList.add(fdcVar2);
                    i2++;
                } else {
                    arrayList.add(fdc.C(-101, null));
                    arrayList.add(fdc.f(ve6.M0(2131752701, null), ayb.b(this.currentAccount).d(this.n, false), -2));
                    arrayList.add(fdc.C(-102, null));
                    return;
                }
            }
        }
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(ve6.M0(2131752737, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ev5(this, (byte) 14));
        this.b = this.simpleActionBar.C(1, ve6.M0(2131745666, null), null, null);
        Z(false);
        FrameLayout frameLayout = new FrameLayout(context);
        tec tecVar = new tec(this, new fw4(this, (byte) 24), new hp6(this, (byte) 24), null);
        this.a = tecVar;
        tecVar.x1();
        tec tecVar2 = this.a;
        tecVar2.g3.r = false;
        tecVar2.setSectionsDrawBackground(true);
        frameLayout.addView(this.a, uxe.c(-1.0f, -1));
        i0();
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    public final boolean d0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cy7.d0():boolean");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        oec oecVar;
        if (i == nr7.E0) {
            i0();
        } else if (i == nr7.s3) {
            if (this.e == null) {
                this.n = ayb.b(this.currentAccount).c();
            }
            tec tecVar = this.a;
            if (tecVar != null && (oecVar = tecVar.g3) != null) {
                oecVar.O(true);
            }
        }
    }

    public final void f0(View view, String str) {
        ayb b = ayb.b(this.currentAccount);
        this.n = str;
        ((vpb) view).w(b.d(str, false), true);
        Z(true);
    }

    public final void g0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error != null) {
            this.b.b(false);
            p31.e0(tL_error);
        } else if (tLObject instanceof TLRPC.TL_boolFalse) {
            if (getParentActivity() != null) {
                this.b.b(false);
                nsb.y(null, 2131743526, p31.b0(this), null);
            }
        } else if (!this.isFinished && !this.finishing) {
            finishFragment();
        }
    }

    @Override
    public final tb9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0() {
        if (this.b.y.f) {
            return;
        }
        if (!d0()) {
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
                        by7 by7Var = (by7) arrayListArr[i].get(i2);
                        TL_account.TL_businessWeeklyOpen tL_businessWeeklyOpen = new TL_account.TL_businessWeeklyOpen();
                        int i3 = i * 1440;
                        tL_businessWeeklyOpen.start_minute = by7Var.a + i3;
                        tL_businessWeeklyOpen.end_minute = i3 + by7Var.b;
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
        getConnectionsManager().sendRequest(updatebusinessworkhours, new m45(this, (byte) 16));
        getMessagesStorage().l2(Y1, false);
    }

    public final void i0() {
        boolean z;
        oec oecVar;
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
            this.e = b0(tL_businessWorkHours.weekly_open);
            this.f = b0(Y1.business_work_hours.weekly_open);
        } else {
            String c = ayb.b(this.currentAccount).c();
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
                    this.f[i].add(new by7(0, 1439));
                }
                i++;
            }
        }
        tec tecVar = this.a;
        if (tecVar != null && (oecVar = tecVar.g3) != null) {
            oecVar.O(true);
        }
        Z(false);
        this.c = true;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        ayb.b(this.currentAccount).g();
        this.n = ayb.b(this.currentAccount).c();
        getNotificationCenter().b(this, nr7.E0);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, nr7.E0);
        super.onFragmentDestroy();
        h0();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
