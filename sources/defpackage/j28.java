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
public final class j28 extends e implements ov7 {
    public yjc a;
    public fva b;
    public boolean c;
    public boolean d;
    public ArrayList[] e;
    public ArrayList[] f;
    public String h;
    public String n;

    public j28() {
        super(null);
        this.e = null;
        this.f = new ArrayList[]{new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList()};
    }

    public static ArrayList[] d0(ArrayList arrayList) {
        int i;
        ArrayList[] arrayListArr = new ArrayList[7];
        for (int i2 = 0; i2 < 7; i2++) {
            arrayListArr[i2] = new ArrayList();
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            TL_account.TL_businessWeeklyOpen tL_businessWeeklyOpen = (TL_account.TL_businessWeeklyOpen) arrayList.get(i3);
            int i4 = tL_businessWeeklyOpen.start_minute;
            int i5 = i4 % 1440;
            arrayListArr[(i4 / 1440) % 7].add(new i28(i5, (tL_businessWeeklyOpen.end_minute - i4) + i5));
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
                if (!arrayListArr[i12].isEmpty() && ((i28) o40.h(1, arrayListArr[i12])).b >= 1440) {
                    ((i28) o40.h(1, arrayListArr[i12])).b = 1439;
                }
                int min = Math.min((i10 - i7) - 1, 2879);
                ArrayList arrayList2 = arrayListArr[(i6 + 8) % 7];
                if (min >= 1440 && !arrayList2.isEmpty() && ((i28) arrayList2.get(0)).a < min - 1440) {
                    min = ((i28) arrayList2.get(0)).a + 1439;
                }
                arrayListArr[i6].clear();
                arrayListArr[i6].add(new i28(0, min));
            } else {
                int i13 = i8 % 7;
                if (!arrayListArr[i6].isEmpty() && !arrayListArr[i13].isEmpty()) {
                    i28 i28Var = (i28) o40.h(1, arrayListArr[i6]);
                    i28 i28Var2 = (i28) arrayListArr[i13].get(0);
                    int i14 = i28Var.b;
                    if (i14 > 1440 && i14 - 1439 == i28Var2.a) {
                        i28Var.b = 1439;
                        i28Var2.a = 0;
                    }
                }
            }
            i6 = i8;
        }
        return arrayListArr;
    }

    public static String e0(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return ii6.M0(2131752730, null);
        }
        if (g0(arrayList)) {
            return ii6.M0(2131752729, null);
        }
        String str = "";
        for (int i = 0; i < arrayList.size(); i++) {
            i28 i28Var = (i28) arrayList.get(i);
            if (i > 0) {
                str = str.concat("\n");
            }
            str = str + i28.a(i28Var.a) + " - " + i28.a(i28Var.b);
        }
        return str;
    }

    public static boolean g0(ArrayList arrayList) {
        if (arrayList == null || arrayList.isEmpty()) {
            return false;
        }
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            i28 i28Var = (i28) arrayList.get(i2);
            if (i < i28Var.a) {
                return false;
            }
            i = i28Var.b;
        }
        if (i != 1439 && i != 1440) {
            return false;
        }
        return true;
    }

    public static String l0(int i, TLRPC.User user, TL_account.TL_businessWorkHours tL_businessWorkHours) {
        int i2;
        if (tL_businessWorkHours == null) {
            return null;
        }
        ArrayList[] d0 = d0(tL_businessWorkHours.weekly_open);
        StringBuilder sb = new StringBuilder();
        if (user != null) {
            sb.append(ii6.a0(null, null, 2131752734, tlc.r(user)));
            sb.append("\n");
        }
        for (int i3 = 0; i3 < 7; i3++) {
            ArrayList arrayList = d0[i3];
            String displayName = DayOfWeek.values()[i3].getDisplayName(TextStyle.FULL, ii6.D0().y);
            sb.append(displayName.substring(0, 1).toUpperCase() + displayName.substring(1));
            sb.append(": ");
            if (g0(arrayList)) {
                sb.append(ii6.M0(2131752716, null));
            } else if (arrayList.isEmpty()) {
                sb.append(ii6.M0(2131752720, null));
            } else {
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    if (i4 > 0) {
                        sb.append(", ");
                    }
                    i28 i28Var = (i28) arrayList.get(i4);
                    sb.append(i28.a(i28Var.a));
                    sb.append(" - ");
                    sb.append(i28.a(i28Var.b));
                }
            }
            sb.append("\n");
        }
        TLRPC.TL_timezone a = h3c.b(i).a(tL_businessWorkHours.timezone_id);
        int rawOffset = Calendar.getInstance().getTimeZone().getRawOffset() / 1000;
        if (a == null) {
            i2 = 0;
        } else {
            i2 = a.utc_offset;
        }
        if ((rawOffset - i2) / 60 != 0 && a != null) {
            h3c.b(i);
            sb.append(ii6.a0(null, null, 2131752735, h3c.e(a, true)));
        }
        return sb.toString();
    }

    public final void a0(int i) {
        i28 i28Var;
        i28 i28Var2 = null;
        if (this.f[i].isEmpty()) {
            i28Var = null;
        } else {
            i28Var = (i28) o40.h(1, this.f[i]);
        }
        if (i28Var != null) {
            int i2 = (i + 6) % 7;
            if (!this.f[i2].isEmpty()) {
                i28Var2 = (i28) o40.h(1, this.f[i2]);
            }
            if (i28Var2 != null && i28Var2.b > 1439) {
                i28Var2.b = 1439;
                if (i28Var2.a >= 1439) {
                    this.f[i2].remove(i28Var2);
                }
                View I1 = this.a.I1(i2);
                if (I1 instanceof dx7) {
                    ((dx7) I1).setValue(e0(this.f[i2]));
                } else {
                    this.a.h3.O(true);
                }
            }
        }
    }

    public final void b0(boolean z) {
        if (this.b == null) {
            return;
        }
        this.b.a(f0(), z);
    }

    public final void c0(ArrayList arrayList) {
        String M0 = ii6.M0(2131752739, null);
        String M02 = ii6.M0(2131752724, null);
        iic iicVar = new iic(2);
        iicVar.m = M0;
        iicVar.p = M02;
        iicVar.k = 2131623939;
        arrayList.add(iicVar);
        iic i = iic.i(-1, ii6.M0(2131752704, null));
        i.N(this.d);
        arrayList.add(i);
        arrayList.add(iic.D(-100, null));
        if (this.d) {
            arrayList.add(iic.v(ii6.M0(2131752739, null)));
            int i2 = 0;
            while (true) {
                ArrayList[] arrayListArr = this.f;
                if (i2 < arrayListArr.length) {
                    if (arrayListArr[i2] == null) {
                        arrayListArr[i2] = new ArrayList();
                    }
                    String displayName = DayOfWeek.values()[i2].getDisplayName(TextStyle.FULL, ii6.D0().y);
                    String e0 = e0(this.f[i2]);
                    iic iicVar2 = new iic(5);
                    iicVar2.d = i2;
                    iicVar2.m = displayName.substring(0, 1).toUpperCase() + displayName.substring(1);
                    iicVar2.n = e0;
                    iicVar2.N(!this.f[i2].isEmpty());
                    arrayList.add(iicVar2);
                    i2++;
                } else {
                    arrayList.add(iic.D(-101, null));
                    arrayList.add(iic.f(ii6.M0(2131752703, null), h3c.b(this.currentAccount).d(this.n, false), -2));
                    arrayList.add(iic.D(-102, null));
                    return;
                }
            }
        }
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(ii6.M0(2131752739, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new oy5(this, (byte) 14));
        this.b = this.simpleActionBar.C(1, ii6.M0(2131745586, null), null, null);
        b0(false);
        FrameLayout frameLayout = new FrameLayout(context);
        yjc yjcVar = new yjc(this, new hy4(this, (byte) 25), new us6(this, (byte) 23), null);
        this.a = yjcVar;
        yjcVar.y1();
        yjc yjcVar2 = this.a;
        yjcVar2.h3.r = false;
        yjcVar2.setSectionsDrawBackground(true);
        frameLayout.addView(this.a, j3f.c(-1.0f, -1));
        k0();
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        tjc tjcVar;
        if (i == sv7.G0) {
            k0();
        } else if (i == sv7.u3) {
            if (this.e == null) {
                this.n = h3c.b(this.currentAccount).c();
            }
            yjc yjcVar = this.a;
            if (yjcVar != null && (tjcVar = yjcVar.h3) != null) {
                tjcVar.O(true);
            }
        }
    }

    public final boolean f0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j28.f0():boolean");
    }

    @Override
    public final eg9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0(View view, String str) {
        h3c b = h3c.b(this.currentAccount);
        this.n = str;
        ((yub) view).w(b.d(str, false), true);
        b0(true);
    }

    public final void i0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error != null) {
            this.b.b(false);
            m41.e0(tL_error);
        } else if (tLObject instanceof TLRPC.TL_boolFalse) {
            if (getParentActivity() != null) {
                this.b.b(false);
                l4c.x(null, 2131743437, m41.b0(this), null);
            }
        } else if (!this.isFinished && !this.finishing) {
            finishFragment();
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        if (this.b.y.f) {
            return;
        }
        if (!f0()) {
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
                        i28 i28Var = (i28) arrayListArr[i].get(i2);
                        TL_account.TL_businessWeeklyOpen tL_businessWeeklyOpen = new TL_account.TL_businessWeeklyOpen();
                        int i3 = i * 1440;
                        tL_businessWeeklyOpen.start_minute = i28Var.a + i3;
                        tL_businessWeeklyOpen.end_minute = i3 + i28Var.b;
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
        getConnectionsManager().sendRequest(updatebusinessworkhours, new s75(this, (byte) 17));
        getMessagesStorage().p2(Y1, false);
    }

    public final void k0() {
        boolean z;
        tjc tjcVar;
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
            this.e = d0(tL_businessWorkHours.weekly_open);
            this.f = d0(Y1.business_work_hours.weekly_open);
        } else {
            String c = h3c.b(this.currentAccount).c();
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
                    this.f[i].add(new i28(0, 1439));
                }
                i++;
            }
        }
        yjc yjcVar = this.a;
        if (yjcVar != null && (tjcVar = yjcVar.h3) != null) {
            tjcVar.O(true);
        }
        b0(false);
        this.c = true;
    }

    @Override
    public final boolean onFragmentCreate() {
        h3c.b(this.currentAccount).g();
        this.n = h3c.b(this.currentAccount).c();
        getNotificationCenter().b(this, sv7.G0);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, sv7.G0);
        super.onFragmentDestroy();
        j0();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
