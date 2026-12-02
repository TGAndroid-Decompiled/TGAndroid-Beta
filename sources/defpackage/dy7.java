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
public final class dy7 extends e implements kr7 {
    public vec a;
    public oqa b;
    public boolean c;
    public boolean d;
    public ArrayList[] e;
    public ArrayList[] f;
    public String h;
    public String n;

    public dy7() {
        super(null);
        this.e = null;
        this.f = new ArrayList[]{new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList()};
    }

    public static ArrayList[] c0(ArrayList arrayList) {
        int i;
        ArrayList[] arrayListArr = new ArrayList[7];
        for (int i2 = 0; i2 < 7; i2++) {
            arrayListArr[i2] = new ArrayList();
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            TL_account.TL_businessWeeklyOpen tL_businessWeeklyOpen = (TL_account.TL_businessWeeklyOpen) arrayList.get(i3);
            int i4 = tL_businessWeeklyOpen.start_minute;
            int i5 = i4 % 1440;
            arrayListArr[(i4 / 1440) % 7].add(new cy7(i5, (tL_businessWeeklyOpen.end_minute - i4) + i5));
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
                if (!arrayListArr[i12].isEmpty() && ((cy7) m00.g(1, arrayListArr[i12])).b >= 1440) {
                    ((cy7) m00.g(1, arrayListArr[i12])).b = 1439;
                }
                int min = Math.min((i10 - i7) - 1, 2879);
                ArrayList arrayList2 = arrayListArr[(i6 + 8) % 7];
                if (min >= 1440 && !arrayList2.isEmpty() && ((cy7) arrayList2.get(0)).a < min - 1440) {
                    min = ((cy7) arrayList2.get(0)).a + 1439;
                }
                arrayListArr[i6].clear();
                arrayListArr[i6].add(new cy7(0, min));
            } else {
                int i13 = i8 % 7;
                if (!arrayListArr[i6].isEmpty() && !arrayListArr[i13].isEmpty()) {
                    cy7 cy7Var = (cy7) m00.g(1, arrayListArr[i6]);
                    cy7 cy7Var2 = (cy7) arrayListArr[i13].get(0);
                    int i14 = cy7Var.b;
                    if (i14 > 1440 && i14 - 1439 == cy7Var2.a) {
                        cy7Var.b = 1439;
                        cy7Var2.a = 0;
                    }
                }
            }
            i6 = i8;
        }
        return arrayListArr;
    }

    public static String d0(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return ue6.M0(2131752728, null);
        }
        if (f0(arrayList)) {
            return ue6.M0(2131752727, null);
        }
        String str = "";
        for (int i = 0; i < arrayList.size(); i++) {
            cy7 cy7Var = (cy7) arrayList.get(i);
            if (i > 0) {
                str = str.concat("\n");
            }
            str = str + cy7.a(cy7Var.a) + " - " + cy7.a(cy7Var.b);
        }
        return str;
    }

    public static boolean f0(ArrayList arrayList) {
        if (arrayList == null || arrayList.isEmpty()) {
            return false;
        }
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            cy7 cy7Var = (cy7) arrayList.get(i2);
            if (i < cy7Var.a) {
                return false;
            }
            i = cy7Var.b;
        }
        if (i != 1439 && i != 1440) {
            return false;
        }
        return true;
    }

    public static String k0(int i, TLRPC.User user, TL_account.TL_businessWorkHours tL_businessWorkHours) {
        int i2;
        if (tL_businessWorkHours == null) {
            return null;
        }
        ArrayList[] c0 = c0(tL_businessWorkHours.weekly_open);
        StringBuilder sb = new StringBuilder();
        if (user != null) {
            sb.append(ue6.a0(null, null, 2131752732, rgc.r(user)));
            sb.append("\n");
        }
        for (int i3 = 0; i3 < 7; i3++) {
            ArrayList arrayList = c0[i3];
            String displayName = DayOfWeek.values()[i3].getDisplayName(TextStyle.FULL, ue6.D0().y);
            sb.append(displayName.substring(0, 1).toUpperCase() + displayName.substring(1));
            sb.append(": ");
            if (f0(arrayList)) {
                sb.append(ue6.M0(2131752714, null));
            } else if (arrayList.isEmpty()) {
                sb.append(ue6.M0(2131752718, null));
            } else {
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    if (i4 > 0) {
                        sb.append(", ");
                    }
                    cy7 cy7Var = (cy7) arrayList.get(i4);
                    sb.append(cy7.a(cy7Var.a));
                    sb.append(" - ");
                    sb.append(cy7.a(cy7Var.b));
                }
            }
            sb.append("\n");
        }
        TLRPC.TL_timezone a = cyb.b(i).a(tL_businessWorkHours.timezone_id);
        int rawOffset = Calendar.getInstance().getTimeZone().getRawOffset() / 1000;
        if (a == null) {
            i2 = 0;
        } else {
            i2 = a.utc_offset;
        }
        if ((rawOffset - i2) / 60 != 0 && a != null) {
            cyb.b(i);
            sb.append(ue6.a0(null, null, 2131752733, cyb.e(a, true)));
        }
        return sb.toString();
    }

    public final void Z(int i) {
        cy7 cy7Var;
        cy7 cy7Var2 = null;
        if (this.f[i].isEmpty()) {
            cy7Var = null;
        } else {
            cy7Var = (cy7) m00.g(1, this.f[i]);
        }
        if (cy7Var != null) {
            int i2 = (i + 6) % 7;
            if (!this.f[i2].isEmpty()) {
                cy7Var2 = (cy7) m00.g(1, this.f[i2]);
            }
            if (cy7Var2 != null && cy7Var2.b > 1439) {
                cy7Var2.b = 1439;
                if (cy7Var2.a >= 1439) {
                    this.f[i2].remove(cy7Var2);
                }
                View H1 = this.a.H1(i2);
                if (H1 instanceof at7) {
                    ((at7) H1).setValue(d0(this.f[i2]));
                } else {
                    this.a.g3.O(true);
                }
            }
        }
    }

    public final void a0(boolean z) {
        if (this.b == null) {
            return;
        }
        this.b.a(e0(), z);
    }

    public final void b0(ArrayList arrayList) {
        String M0 = ue6.M0(2131752737, null);
        String M02 = ue6.M0(2131752722, null);
        hdc hdcVar = new hdc(2);
        hdcVar.m = M0;
        hdcVar.p = M02;
        hdcVar.k = 2131623939;
        arrayList.add(hdcVar);
        hdc i = hdc.i(-1, ue6.M0(2131752702, null));
        i.M(this.d);
        arrayList.add(i);
        arrayList.add(hdc.C(-100, null));
        if (this.d) {
            pp1.o(2131752737, null, arrayList);
            int i2 = 0;
            while (true) {
                ArrayList[] arrayListArr = this.f;
                if (i2 < arrayListArr.length) {
                    if (arrayListArr[i2] == null) {
                        arrayListArr[i2] = new ArrayList();
                    }
                    String displayName = DayOfWeek.values()[i2].getDisplayName(TextStyle.FULL, ue6.D0().y);
                    String d0 = d0(this.f[i2]);
                    hdc hdcVar2 = new hdc(5);
                    hdcVar2.d = i2;
                    hdcVar2.m = displayName.substring(0, 1).toUpperCase() + displayName.substring(1);
                    hdcVar2.n = d0;
                    hdcVar2.M(!this.f[i2].isEmpty());
                    arrayList.add(hdcVar2);
                    i2++;
                } else {
                    arrayList.add(hdc.C(-101, null));
                    arrayList.add(hdc.f(ue6.M0(2131752701, null), cyb.b(this.currentAccount).d(this.n, false), -2));
                    arrayList.add(hdc.C(-102, null));
                    return;
                }
            }
        }
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(ue6.M0(2131752737, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new dv5(this, (byte) 14));
        this.b = this.simpleActionBar.C(1, ue6.M0(2131745661, null), null, null);
        a0(false);
        FrameLayout frameLayout = new FrameLayout(context);
        vec vecVar = new vec(this, new ew4(this, (byte) 24), new gp6(this, (byte) 23), null);
        this.a = vecVar;
        vecVar.x1();
        vec vecVar2 = this.a;
        vecVar2.g3.r = false;
        vecVar2.setSectionsDrawBackground(true);
        frameLayout.addView(this.a, vxe.c(-1.0f, -1));
        j0();
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        qec qecVar;
        if (i == or7.E0) {
            j0();
        } else if (i == or7.s3) {
            if (this.e == null) {
                this.n = cyb.b(this.currentAccount).c();
            }
            vec vecVar = this.a;
            if (vecVar != null && (qecVar = vecVar.g3) != null) {
                qecVar.O(true);
            }
        }
    }

    public final boolean e0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dy7.e0():boolean");
    }

    public final void g0(View view, String str) {
        cyb b = cyb.b(this.currentAccount);
        this.n = str;
        ((xpb) view).w(b.d(str, false), true);
        a0(true);
    }

    @Override
    public final ub9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error != null) {
            this.b.b(false);
            p31.e0(tL_error);
        } else if (tLObject instanceof TLRPC.TL_boolFalse) {
            if (getParentActivity() != null) {
                this.b.b(false);
                psb.y(null, 2131743521, p31.b0(this), null);
            }
        } else if (!this.isFinished && !this.finishing) {
            finishFragment();
        }
    }

    public final void i0() {
        if (this.b.y.f) {
            return;
        }
        if (!e0()) {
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
                        cy7 cy7Var = (cy7) arrayListArr[i].get(i2);
                        TL_account.TL_businessWeeklyOpen tL_businessWeeklyOpen = new TL_account.TL_businessWeeklyOpen();
                        int i3 = i * 1440;
                        tL_businessWeeklyOpen.start_minute = cy7Var.a + i3;
                        tL_businessWeeklyOpen.end_minute = i3 + cy7Var.b;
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
        getConnectionsManager().sendRequest(updatebusinessworkhours, new l45(this, (byte) 16));
        getMessagesStorage().l2(Y1, false);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        boolean z;
        qec qecVar;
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
            this.e = c0(tL_businessWorkHours.weekly_open);
            this.f = c0(Y1.business_work_hours.weekly_open);
        } else {
            String c = cyb.b(this.currentAccount).c();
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
                    this.f[i].add(new cy7(0, 1439));
                }
                i++;
            }
        }
        vec vecVar = this.a;
        if (vecVar != null && (qecVar = vecVar.g3) != null) {
            qecVar.O(true);
        }
        a0(false);
        this.c = true;
    }

    @Override
    public final boolean onFragmentCreate() {
        cyb.b(this.currentAccount).g();
        this.n = cyb.b(this.currentAccount).c();
        getNotificationCenter().b(this, or7.E0);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, or7.E0);
        super.onFragmentDestroy();
        i0();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
