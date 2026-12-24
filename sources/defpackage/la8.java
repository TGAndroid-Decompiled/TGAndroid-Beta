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
public final class la8 extends e implements f38 {
    public yuc a;
    public y4b b;
    public boolean c;
    public boolean d;
    public ArrayList[] e;
    public ArrayList[] f;
    public String h;
    public String n;

    public la8() {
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
            arrayListArr[(i4 / 1440) % 7].add(new ka8(i5, (tL_businessWeeklyOpen.end_minute - i4) + i5));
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
                if (!arrayListArr[i12].isEmpty() && ((ka8) y50.g(1, arrayListArr[i12])).b >= 1440) {
                    ((ka8) y50.g(1, arrayListArr[i12])).b = 1439;
                }
                int min = Math.min((i10 - i7) - 1, 2879);
                ArrayList arrayList2 = arrayListArr[(i6 + 8) % 7];
                if (min >= 1440 && !arrayList2.isEmpty() && ((ka8) arrayList2.get(0)).a < min - 1440) {
                    min = ((ka8) arrayList2.get(0)).a + 1439;
                }
                arrayListArr[i6].clear();
                arrayListArr[i6].add(new ka8(0, min));
            } else {
                int i13 = i8 % 7;
                if (!arrayListArr[i6].isEmpty() && !arrayListArr[i13].isEmpty()) {
                    ka8 ka8Var = (ka8) y50.g(1, arrayListArr[i6]);
                    ka8 ka8Var2 = (ka8) arrayListArr[i13].get(0);
                    int i14 = ka8Var.b;
                    if (i14 > 1440 && i14 - 1439 == ka8Var2.a) {
                        ka8Var.b = 1439;
                        ka8Var2.a = 0;
                    }
                }
            }
            i6 = i8;
        }
        return arrayListArr;
    }

    public static String k0(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return xo6.M0(2131752698, null);
        }
        if (m0(arrayList)) {
            return xo6.M0(2131752697, null);
        }
        String str = "";
        for (int i = 0; i < arrayList.size(); i++) {
            ka8 ka8Var = (ka8) arrayList.get(i);
            if (i > 0) {
                str = str.concat("\n");
            }
            str = str + ka8.a(ka8Var.a) + " - " + ka8.a(ka8Var.b);
        }
        return str;
    }

    public static boolean m0(ArrayList arrayList) {
        if (arrayList == null || arrayList.isEmpty()) {
            return false;
        }
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ka8 ka8Var = (ka8) arrayList.get(i2);
            if (i < ka8Var.a) {
                return false;
            }
            i = ka8Var.b;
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
            sb.append(xo6.a0(null, null, 2131752702, uwc.r(user)));
            sb.append("\n");
        }
        for (int i3 = 0; i3 < 7; i3++) {
            ArrayList arrayList = j0[i3];
            String displayName = DayOfWeek.values()[i3].getDisplayName(TextStyle.FULL, xo6.D0().y);
            sb.append(displayName.substring(0, 1).toUpperCase() + displayName.substring(1));
            sb.append(": ");
            if (m0(arrayList)) {
                sb.append(xo6.M0(2131752684, null));
            } else if (arrayList.isEmpty()) {
                sb.append(xo6.M0(2131752688, null));
            } else {
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    if (i4 > 0) {
                        sb.append(", ");
                    }
                    ka8 ka8Var = (ka8) arrayList.get(i4);
                    sb.append(ka8.a(ka8Var.a));
                    sb.append(" - ");
                    sb.append(ka8.a(ka8Var.b));
                }
            }
            sb.append("\n");
        }
        TLRPC.TL_timezone a = wdc.b(i).a(tL_businessWorkHours.timezone_id);
        int rawOffset = Calendar.getInstance().getTimeZone().getRawOffset() / 1000;
        if (a == null) {
            i2 = 0;
        } else {
            i2 = a.utc_offset;
        }
        if ((rawOffset - i2) / 60 != 0 && a != null) {
            wdc.b(i);
            sb.append(xo6.a0(null, null, 2131752703, wdc.e(a, true)));
        }
        return sb.toString();
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setTitle(xo6.M0(2131752707, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new b56(this, (byte) 15));
        this.b = this.simpleActionBar.D(1, xo6.M0(2131745505, null), null, null);
        h0(false);
        FrameLayout frameLayout = new FrameLayout(context);
        yuc yucVar = new yuc(this, new o35(this, (byte) 25), new xs6(this, (byte) 28), null);
        this.a = yucVar;
        yucVar.z1();
        yuc yucVar2 = this.a;
        yucVar2.j3.r = false;
        yucVar2.setSectionsDrawBackground(true);
        frameLayout.addView(this.a, mgf.c(-1.0f, -1));
        q0();
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        suc sucVar;
        if (i == j38.G0) {
            q0();
        } else if (i == j38.x3) {
            if (this.e == null) {
                this.n = wdc.b(this.currentAccount).c();
            }
            yuc yucVar = this.a;
            if (yucVar != null && (sucVar = yucVar.j3) != null) {
                sucVar.O(true);
            }
        }
    }

    public final void g0(int i) {
        ka8 ka8Var;
        ka8 ka8Var2 = null;
        if (this.f[i].isEmpty()) {
            ka8Var = null;
        } else {
            ka8Var = (ka8) y50.g(1, this.f[i]);
        }
        if (ka8Var != null) {
            int i2 = (i + 6) % 7;
            if (!this.f[i2].isEmpty()) {
                ka8Var2 = (ka8) y50.g(1, this.f[i2]);
            }
            if (ka8Var2 != null && ka8Var2.b > 1439) {
                ka8Var2.b = 1439;
                if (ka8Var2.a >= 1439) {
                    this.f[i2].remove(ka8Var2);
                }
                View J1 = this.a.J1(i2);
                if (J1 instanceof u48) {
                    ((u48) J1).setValue(k0(this.f[i2]));
                } else {
                    this.a.j3.O(true);
                }
            }
        }
    }

    @Override
    public final uo9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0(boolean z) {
        if (this.b == null) {
            return;
        }
        this.b.a(l0(), z);
    }

    public final void i0(ArrayList arrayList) {
        String M0 = xo6.M0(2131752707, null);
        String M02 = xo6.M0(2131752692, null);
        htc htcVar = new htc(2);
        htcVar.m = M0;
        htcVar.p = M02;
        htcVar.k = 2131623939;
        arrayList.add(htcVar);
        htc i = htc.i(-1, xo6.M0(2131752672, null));
        i.N(this.d);
        arrayList.add(i);
        arrayList.add(htc.D(-100, null));
        if (this.d) {
            arrayList.add(htc.v(xo6.M0(2131752707, null)));
            int i2 = 0;
            while (true) {
                ArrayList[] arrayListArr = this.f;
                if (i2 < arrayListArr.length) {
                    if (arrayListArr[i2] == null) {
                        arrayListArr[i2] = new ArrayList();
                    }
                    String displayName = DayOfWeek.values()[i2].getDisplayName(TextStyle.FULL, xo6.D0().y);
                    String k0 = k0(this.f[i2]);
                    htc htcVar2 = new htc(5);
                    htcVar2.d = i2;
                    htcVar2.m = displayName.substring(0, 1).toUpperCase() + displayName.substring(1);
                    htcVar2.n = k0;
                    htcVar2.N(!this.f[i2].isEmpty());
                    arrayList.add(htcVar2);
                    i2++;
                } else {
                    arrayList.add(htc.D(-101, null));
                    arrayList.add(htc.f(xo6.M0(2131752671, null), wdc.b(this.currentAccount).d(this.n, false), -2));
                    arrayList.add(htc.D(-102, null));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.la8.l0():boolean");
    }

    public final void n0(View view, String str) {
        wdc b = wdc.b(this.currentAccount);
        this.n = str;
        ((c5c) view).w(b.d(str, false), true);
        h0(true);
    }

    public final void o0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error != null) {
            this.b.b(false);
            d61.e0(tL_error);
        } else if (tLObject instanceof TLRPC.TL_boolFalse) {
            if (getParentActivity() != null) {
                this.b.b(false);
                xyb.v(null, 2131743325, d61.b0(this), null);
            }
        } else if (!this.isFinished && !this.finishing) {
            finishFragment();
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        wdc.b(this.currentAccount).g();
        this.n = wdc.b(this.currentAccount).c();
        getNotificationCenter().b(this, j38.G0);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, j38.G0);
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
        TLRPC.UserFull b2 = getMessagesController().b2(getUserConfig().e());
        TLMethod_account_updateBusinessWorkHours tLMethod_account_updateBusinessWorkHours = new TLMethod_account_updateBusinessWorkHours();
        ArrayList[] arrayListArr = this.f;
        ArrayList arrayList = new ArrayList();
        if (arrayListArr != null) {
            for (int i = 0; i < arrayListArr.length; i++) {
                if (arrayListArr[i] != null) {
                    for (int i2 = 0; i2 < arrayListArr[i].size(); i2++) {
                        ka8 ka8Var = (ka8) arrayListArr[i].get(i2);
                        TL_account.TL_businessWeeklyOpen tL_businessWeeklyOpen = new TL_account.TL_businessWeeklyOpen();
                        int i3 = i * 1440;
                        tL_businessWeeklyOpen.start_minute = ka8Var.a + i3;
                        tL_businessWeeklyOpen.end_minute = i3 + ka8Var.b;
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
            if (b2 != null) {
                b2.flags2 |= 1;
                b2.business_work_hours = tL_businessWorkHours;
            }
        } else if (b2 != null) {
            b2.flags2 &= -2;
            b2.business_work_hours = null;
        }
        getConnectionsManager().sendRequest(tLMethod_account_updateBusinessWorkHours, new uk5(this, (byte) 15));
        getMessagesStorage().p2(b2, false);
    }

    public final void q0() {
        boolean z;
        suc sucVar;
        if (this.c) {
            return;
        }
        TLRPC.UserFull b2 = getMessagesController().b2(getUserConfig().e());
        if (b2 == null) {
            getMessagesController().s3(getClassGuid(), getUserConfig().f(), true);
            return;
        }
        TL_account.TL_businessWorkHours tL_businessWorkHours = b2.business_work_hours;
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
            this.f = j0(b2.business_work_hours.weekly_open);
        } else {
            String c = wdc.b(this.currentAccount).c();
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
                    this.f[i].add(new ka8(0, 1439));
                }
                i++;
            }
        }
        yuc yucVar = this.a;
        if (yucVar != null && (sucVar = yucVar.j3) != null) {
            sucVar.O(true);
        }
        h0(false);
        this.c = true;
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
