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
public final class n18 extends e implements zu7 {
    public gic a;
    public aua b;
    public boolean c;
    public boolean d;
    public ArrayList[] e;
    public ArrayList[] f;
    public String h;
    public String n;

    public n18() {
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
            arrayListArr[(i4 / 1440) % 7].add(new m18(i5, (tL_businessWeeklyOpen.end_minute - i4) + i5));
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
                if (!arrayListArr[i12].isEmpty() && ((m18) k10.g(1, arrayListArr[i12])).b >= 1440) {
                    ((m18) k10.g(1, arrayListArr[i12])).b = 1439;
                }
                int min = Math.min((i10 - i7) - 1, 2879);
                ArrayList arrayList2 = arrayListArr[(i6 + 8) % 7];
                if (min >= 1440 && !arrayList2.isEmpty() && ((m18) arrayList2.get(0)).a < min - 1440) {
                    min = ((m18) arrayList2.get(0)).a + 1439;
                }
                arrayListArr[i6].clear();
                arrayListArr[i6].add(new m18(0, min));
            } else {
                int i13 = i8 % 7;
                if (!arrayListArr[i6].isEmpty() && !arrayListArr[i13].isEmpty()) {
                    m18 m18Var = (m18) k10.g(1, arrayListArr[i6]);
                    m18 m18Var2 = (m18) arrayListArr[i13].get(0);
                    int i14 = m18Var.b;
                    if (i14 > 1440 && i14 - 1439 == m18Var2.a) {
                        m18Var.b = 1439;
                        m18Var2.a = 0;
                    }
                }
            }
            i6 = i8;
        }
        return arrayListArr;
    }

    public static String d0(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return kh6.M0(2131752729, null);
        }
        if (f0(arrayList)) {
            return kh6.M0(2131752728, null);
        }
        String str = "";
        for (int i = 0; i < arrayList.size(); i++) {
            m18 m18Var = (m18) arrayList.get(i);
            if (i > 0) {
                str = str.concat("\n");
            }
            str = str + m18.a(m18Var.a) + " - " + m18.a(m18Var.b);
        }
        return str;
    }

    public static boolean f0(ArrayList arrayList) {
        if (arrayList == null || arrayList.isEmpty()) {
            return false;
        }
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            m18 m18Var = (m18) arrayList.get(i2);
            if (i < m18Var.a) {
                return false;
            }
            i = m18Var.b;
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
            sb.append(kh6.a0(null, null, 2131752733, bkc.r(user)));
            sb.append("\n");
        }
        for (int i3 = 0; i3 < 7; i3++) {
            ArrayList arrayList = c0[i3];
            String displayName = DayOfWeek.values()[i3].getDisplayName(TextStyle.FULL, kh6.D0().y);
            sb.append(displayName.substring(0, 1).toUpperCase() + displayName.substring(1));
            sb.append(": ");
            if (f0(arrayList)) {
                sb.append(kh6.M0(2131752715, null));
            } else if (arrayList.isEmpty()) {
                sb.append(kh6.M0(2131752719, null));
            } else {
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    if (i4 > 0) {
                        sb.append(", ");
                    }
                    m18 m18Var = (m18) arrayList.get(i4);
                    sb.append(m18.a(m18Var.a));
                    sb.append(" - ");
                    sb.append(m18.a(m18Var.b));
                }
            }
            sb.append("\n");
        }
        TLRPC.TL_timezone a = l1c.b(i).a(tL_businessWorkHours.timezone_id);
        int rawOffset = Calendar.getInstance().getTimeZone().getRawOffset() / 1000;
        if (a == null) {
            i2 = 0;
        } else {
            i2 = a.utc_offset;
        }
        if ((rawOffset - i2) / 60 != 0 && a != null) {
            l1c.b(i);
            sb.append(kh6.a0(null, null, 2131752734, l1c.e(a, true)));
        }
        return sb.toString();
    }

    public final void Z(int i) {
        m18 m18Var;
        m18 m18Var2 = null;
        if (this.f[i].isEmpty()) {
            m18Var = null;
        } else {
            m18Var = (m18) k10.g(1, this.f[i]);
        }
        if (m18Var != null) {
            int i2 = (i + 6) % 7;
            if (!this.f[i2].isEmpty()) {
                m18Var2 = (m18) k10.g(1, this.f[i2]);
            }
            if (m18Var2 != null && m18Var2.b > 1439) {
                m18Var2.b = 1439;
                if (m18Var2.a >= 1439) {
                    this.f[i2].remove(m18Var2);
                }
                View I1 = this.a.I1(i2);
                if (I1 instanceof ow7) {
                    ((ow7) I1).setValue(d0(this.f[i2]));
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
        String M0 = kh6.M0(2131752738, null);
        String M02 = kh6.M0(2131752723, null);
        sgc sgcVar = new sgc(2);
        sgcVar.m = M0;
        sgcVar.p = M02;
        sgcVar.k = 2131623939;
        arrayList.add(sgcVar);
        sgc i = sgc.i(-1, kh6.M0(2131752703, null));
        i.M(this.d);
        arrayList.add(i);
        arrayList.add(sgc.C(-100, null));
        if (this.d) {
            arrayList.add(sgc.v(kh6.M0(2131752738, null)));
            int i2 = 0;
            while (true) {
                ArrayList[] arrayListArr = this.f;
                if (i2 < arrayListArr.length) {
                    if (arrayListArr[i2] == null) {
                        arrayListArr[i2] = new ArrayList();
                    }
                    String displayName = DayOfWeek.values()[i2].getDisplayName(TextStyle.FULL, kh6.D0().y);
                    String d0 = d0(this.f[i2]);
                    sgc sgcVar2 = new sgc(5);
                    sgcVar2.d = i2;
                    sgcVar2.m = displayName.substring(0, 1).toUpperCase() + displayName.substring(1);
                    sgcVar2.n = d0;
                    sgcVar2.M(!this.f[i2].isEmpty());
                    arrayList.add(sgcVar2);
                    i2++;
                } else {
                    arrayList.add(sgc.C(-101, null));
                    arrayList.add(sgc.f(kh6.M0(2131752702, null), l1c.b(this.currentAccount).d(this.n, false), -2));
                    arrayList.add(sgc.C(-102, null));
                    return;
                }
            }
        }
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(kh6.M0(2131752738, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new rx5(this, (byte) 14));
        this.b = this.simpleActionBar.C(1, kh6.M0(2131745610, null), null, null);
        a0(false);
        FrameLayout frameLayout = new FrameLayout(context);
        gic gicVar = new gic(this, new sx4(this, (byte) 25), new dp6(this, (byte) 24), null);
        this.a = gicVar;
        gicVar.y1();
        gic gicVar2 = this.a;
        gicVar2.h3.r = false;
        gicVar2.setSectionsDrawBackground(true);
        frameLayout.addView(this.a, k1f.c(-1.0f, -1));
        j0();
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        bic bicVar;
        if (i == dv7.G0) {
            j0();
        } else if (i == dv7.u3) {
            if (this.e == null) {
                this.n = l1c.b(this.currentAccount).c();
            }
            gic gicVar = this.a;
            if (gicVar != null && (bicVar = gicVar.h3) != null) {
                bicVar.O(true);
            }
        }
    }

    public final boolean e0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n18.e0():boolean");
    }

    public final void g0(View view, String str) {
        l1c b = l1c.b(this.currentAccount);
        this.n = str;
        ((gtb) view).w(b.d(str, false), true);
        a0(true);
    }

    @Override
    public final hf9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error != null) {
            this.b.b(false);
            m41.e0(tL_error);
        } else if (tLObject instanceof TLRPC.TL_boolFalse) {
            if (getParentActivity() != null) {
                this.b.b(false);
                kwb.x(null, 2131743467, m41.b0(this), null);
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
                        m18 m18Var = (m18) arrayListArr[i].get(i2);
                        TL_account.TL_businessWeeklyOpen tL_businessWeeklyOpen = new TL_account.TL_businessWeeklyOpen();
                        int i3 = i * 1440;
                        tL_businessWeeklyOpen.start_minute = m18Var.a + i3;
                        tL_businessWeeklyOpen.end_minute = i3 + m18Var.b;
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
        getConnectionsManager().sendRequest(updatebusinessworkhours, new z65(this, (byte) 17));
        getMessagesStorage().m2(Y1, false);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        boolean z;
        bic bicVar;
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
            String c = l1c.b(this.currentAccount).c();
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
                    this.f[i].add(new m18(0, 1439));
                }
                i++;
            }
        }
        gic gicVar = this.a;
        if (gicVar != null && (bicVar = gicVar.h3) != null) {
            bicVar.O(true);
        }
        a0(false);
        this.c = true;
    }

    @Override
    public final boolean onFragmentCreate() {
        l1c.b(this.currentAccount).g();
        this.n = l1c.b(this.currentAccount).c();
        getNotificationCenter().b(this, dv7.G0);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, dv7.G0);
        super.onFragmentDestroy();
        i0();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
