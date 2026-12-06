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
public final class i08 extends e implements ut7 {
    public mhc a;
    public dta b;
    public boolean c;
    public boolean d;
    public ArrayList[] e;
    public ArrayList[] f;
    public String h;
    public String n;

    public i08() {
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
            arrayListArr[(i4 / 1440) % 7].add(new h08(i5, (tL_businessWeeklyOpen.end_minute - i4) + i5));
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
                if (!arrayListArr[i12].isEmpty() && ((h08) f10.g(1, arrayListArr[i12])).b >= 1440) {
                    ((h08) f10.g(1, arrayListArr[i12])).b = 1439;
                }
                int min = Math.min((i10 - i7) - 1, 2879);
                ArrayList arrayList2 = arrayListArr[(i6 + 8) % 7];
                if (min >= 1440 && !arrayList2.isEmpty() && ((h08) arrayList2.get(0)).a < min - 1440) {
                    min = ((h08) arrayList2.get(0)).a + 1439;
                }
                arrayListArr[i6].clear();
                arrayListArr[i6].add(new h08(0, min));
            } else {
                int i13 = i8 % 7;
                if (!arrayListArr[i6].isEmpty() && !arrayListArr[i13].isEmpty()) {
                    h08 h08Var = (h08) f10.g(1, arrayListArr[i6]);
                    h08 h08Var2 = (h08) arrayListArr[i13].get(0);
                    int i14 = h08Var.b;
                    if (i14 > 1440 && i14 - 1439 == h08Var2.a) {
                        h08Var.b = 1439;
                        h08Var2.a = 0;
                    }
                }
            }
            i6 = i8;
        }
        return arrayListArr;
    }

    public static String d0(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return fg6.M0(2131752729, null);
        }
        if (f0(arrayList)) {
            return fg6.M0(2131752728, null);
        }
        String str = "";
        for (int i = 0; i < arrayList.size(); i++) {
            h08 h08Var = (h08) arrayList.get(i);
            if (i > 0) {
                str = str.concat("\n");
            }
            str = str + h08.a(h08Var.a) + " - " + h08.a(h08Var.b);
        }
        return str;
    }

    public static boolean f0(ArrayList arrayList) {
        if (arrayList == null || arrayList.isEmpty()) {
            return false;
        }
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            h08 h08Var = (h08) arrayList.get(i2);
            if (i < h08Var.a) {
                return false;
            }
            i = h08Var.b;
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
            sb.append(fg6.a0(null, null, 2131752733, ijc.r(user)));
            sb.append("\n");
        }
        for (int i3 = 0; i3 < 7; i3++) {
            ArrayList arrayList = c0[i3];
            String displayName = DayOfWeek.values()[i3].getDisplayName(TextStyle.FULL, fg6.D0().y);
            sb.append(displayName.substring(0, 1).toUpperCase() + displayName.substring(1));
            sb.append(": ");
            if (f0(arrayList)) {
                sb.append(fg6.M0(2131752715, null));
            } else if (arrayList.isEmpty()) {
                sb.append(fg6.M0(2131752719, null));
            } else {
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    if (i4 > 0) {
                        sb.append(", ");
                    }
                    h08 h08Var = (h08) arrayList.get(i4);
                    sb.append(h08.a(h08Var.a));
                    sb.append(" - ");
                    sb.append(h08.a(h08Var.b));
                }
            }
            sb.append("\n");
        }
        TLRPC.TL_timezone a = q0c.b(i).a(tL_businessWorkHours.timezone_id);
        int rawOffset = Calendar.getInstance().getTimeZone().getRawOffset() / 1000;
        if (a == null) {
            i2 = 0;
        } else {
            i2 = a.utc_offset;
        }
        if ((rawOffset - i2) / 60 != 0 && a != null) {
            q0c.b(i);
            sb.append(fg6.a0(null, null, 2131752734, q0c.e(a, true)));
        }
        return sb.toString();
    }

    public final void Z(int i) {
        h08 h08Var;
        h08 h08Var2 = null;
        if (this.f[i].isEmpty()) {
            h08Var = null;
        } else {
            h08Var = (h08) f10.g(1, this.f[i]);
        }
        if (h08Var != null) {
            int i2 = (i + 6) % 7;
            if (!this.f[i2].isEmpty()) {
                h08Var2 = (h08) f10.g(1, this.f[i2]);
            }
            if (h08Var2 != null && h08Var2.b > 1439) {
                h08Var2.b = 1439;
                if (h08Var2.a >= 1439) {
                    this.f[i2].remove(h08Var2);
                }
                View I1 = this.a.I1(i2);
                if (I1 instanceof jv7) {
                    ((jv7) I1).setValue(d0(this.f[i2]));
                } else {
                    this.a.h3.O(true);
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
        String M0 = fg6.M0(2131752738, null);
        String M02 = fg6.M0(2131752723, null);
        yfc yfcVar = new yfc(2);
        yfcVar.m = M0;
        yfcVar.p = M02;
        yfcVar.k = 2131623939;
        arrayList.add(yfcVar);
        yfc i = yfc.i(-1, fg6.M0(2131752703, null));
        i.M(this.d);
        arrayList.add(i);
        arrayList.add(yfc.C(-100, null));
        if (this.d) {
            arrayList.add(yfc.v(fg6.M0(2131752738, null)));
            int i2 = 0;
            while (true) {
                ArrayList[] arrayListArr = this.f;
                if (i2 < arrayListArr.length) {
                    if (arrayListArr[i2] == null) {
                        arrayListArr[i2] = new ArrayList();
                    }
                    String displayName = DayOfWeek.values()[i2].getDisplayName(TextStyle.FULL, fg6.D0().y);
                    String d0 = d0(this.f[i2]);
                    yfc yfcVar2 = new yfc(5);
                    yfcVar2.d = i2;
                    yfcVar2.m = displayName.substring(0, 1).toUpperCase() + displayName.substring(1);
                    yfcVar2.n = d0;
                    yfcVar2.M(!this.f[i2].isEmpty());
                    arrayList.add(yfcVar2);
                    i2++;
                } else {
                    arrayList.add(yfc.C(-101, null));
                    arrayList.add(yfc.f(fg6.M0(2131752702, null), q0c.b(this.currentAccount).d(this.n, false), -2));
                    arrayList.add(yfc.C(-102, null));
                    return;
                }
            }
        }
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(fg6.M0(2131752738, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new mw5(this, (byte) 14));
        this.b = this.simpleActionBar.C(1, fg6.M0(2131745619, null), null, null);
        a0(false);
        FrameLayout frameLayout = new FrameLayout(context);
        mhc mhcVar = new mhc(this, new ox4(this, (byte) 25), new sq6(this, (byte) 23), null);
        this.a = mhcVar;
        mhcVar.y1();
        mhc mhcVar2 = this.a;
        mhcVar2.h3.r = false;
        mhcVar2.setSectionsDrawBackground(true);
        frameLayout.addView(this.a, n0f.c(-1.0f, -1));
        j0();
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        hhc hhcVar;
        if (i == yt7.G0) {
            j0();
        } else if (i == yt7.u3) {
            if (this.e == null) {
                this.n = q0c.b(this.currentAccount).c();
            }
            mhc mhcVar = this.a;
            if (mhcVar != null && (hhcVar = mhcVar.h3) != null) {
                hhcVar.O(true);
            }
        }
    }

    public final boolean e0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i08.e0():boolean");
    }

    public final void g0(View view, String str) {
        q0c b = q0c.b(this.currentAccount);
        this.n = str;
        ((ksb) view).w(b.d(str, false), true);
        a0(true);
    }

    @Override
    public final ce9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error != null) {
            this.b.b(false);
            h41.e0(tL_error);
        } else if (tLObject instanceof TLRPC.TL_boolFalse) {
            if (getParentActivity() != null) {
                this.b.b(false);
                pvb.x(null, 2131743476, h41.b0(this), null);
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
                        h08 h08Var = (h08) arrayListArr[i].get(i2);
                        TL_account.TL_businessWeeklyOpen tL_businessWeeklyOpen = new TL_account.TL_businessWeeklyOpen();
                        int i3 = i * 1440;
                        tL_businessWeeklyOpen.start_minute = h08Var.a + i3;
                        tL_businessWeeklyOpen.end_minute = i3 + h08Var.b;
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
        getConnectionsManager().sendRequest(updatebusinessworkhours, new v55(this, (byte) 17));
        getMessagesStorage().m2(Y1, false);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        boolean z;
        hhc hhcVar;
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
            String c = q0c.b(this.currentAccount).c();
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
                    this.f[i].add(new h08(0, 1439));
                }
                i++;
            }
        }
        mhc mhcVar = this.a;
        if (mhcVar != null && (hhcVar = mhcVar.h3) != null) {
            hhcVar.O(true);
        }
        a0(false);
        this.c = true;
    }

    @Override
    public final boolean onFragmentCreate() {
        q0c.b(this.currentAccount).g();
        this.n = q0c.b(this.currentAccount).c();
        getNotificationCenter().b(this, yt7.G0);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, yt7.G0);
        super.onFragmentDestroy();
        i0();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
