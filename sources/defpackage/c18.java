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
public final class c18 extends e implements nu7 {
    public whc a;
    public tta b;
    public boolean c;
    public boolean d;
    public ArrayList[] e;
    public ArrayList[] f;
    public String h;
    public String n;

    public c18() {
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
            arrayListArr[(i4 / 1440) % 7].add(new b18(i5, (tL_businessWeeklyOpen.end_minute - i4) + i5));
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
                if (!arrayListArr[i12].isEmpty() && ((b18) j10.g(1, arrayListArr[i12])).b >= 1440) {
                    ((b18) j10.g(1, arrayListArr[i12])).b = 1439;
                }
                int min = Math.min((i10 - i7) - 1, 2879);
                ArrayList arrayList2 = arrayListArr[(i6 + 8) % 7];
                if (min >= 1440 && !arrayList2.isEmpty() && ((b18) arrayList2.get(0)).a < min - 1440) {
                    min = ((b18) arrayList2.get(0)).a + 1439;
                }
                arrayListArr[i6].clear();
                arrayListArr[i6].add(new b18(0, min));
            } else {
                int i13 = i8 % 7;
                if (!arrayListArr[i6].isEmpty() && !arrayListArr[i13].isEmpty()) {
                    b18 b18Var = (b18) j10.g(1, arrayListArr[i6]);
                    b18 b18Var2 = (b18) arrayListArr[i13].get(0);
                    int i14 = b18Var.b;
                    if (i14 > 1440 && i14 - 1439 == b18Var2.a) {
                        b18Var.b = 1439;
                        b18Var2.a = 0;
                    }
                }
            }
            i6 = i8;
        }
        return arrayListArr;
    }

    public static String e0(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return jh6.M0(2131752730, null);
        }
        if (g0(arrayList)) {
            return jh6.M0(2131752729, null);
        }
        String str = "";
        for (int i = 0; i < arrayList.size(); i++) {
            b18 b18Var = (b18) arrayList.get(i);
            if (i > 0) {
                str = str.concat("\n");
            }
            str = str + b18.a(b18Var.a) + " - " + b18.a(b18Var.b);
        }
        return str;
    }

    public static boolean g0(ArrayList arrayList) {
        if (arrayList == null || arrayList.isEmpty()) {
            return false;
        }
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            b18 b18Var = (b18) arrayList.get(i2);
            if (i < b18Var.a) {
                return false;
            }
            i = b18Var.b;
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
            sb.append(jh6.a0(null, null, 2131752734, rjc.r(user)));
            sb.append("\n");
        }
        for (int i3 = 0; i3 < 7; i3++) {
            ArrayList arrayList = d0[i3];
            String displayName = DayOfWeek.values()[i3].getDisplayName(TextStyle.FULL, jh6.D0().y);
            sb.append(displayName.substring(0, 1).toUpperCase() + displayName.substring(1));
            sb.append(": ");
            if (g0(arrayList)) {
                sb.append(jh6.M0(2131752716, null));
            } else if (arrayList.isEmpty()) {
                sb.append(jh6.M0(2131752720, null));
            } else {
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    if (i4 > 0) {
                        sb.append(", ");
                    }
                    b18 b18Var = (b18) arrayList.get(i4);
                    sb.append(b18.a(b18Var.a));
                    sb.append(" - ");
                    sb.append(b18.a(b18Var.b));
                }
            }
            sb.append("\n");
        }
        TLRPC.TL_timezone a = f1c.b(i).a(tL_businessWorkHours.timezone_id);
        int rawOffset = Calendar.getInstance().getTimeZone().getRawOffset() / 1000;
        if (a == null) {
            i2 = 0;
        } else {
            i2 = a.utc_offset;
        }
        if ((rawOffset - i2) / 60 != 0 && a != null) {
            f1c.b(i);
            sb.append(jh6.a0(null, null, 2131752735, f1c.e(a, true)));
        }
        return sb.toString();
    }

    public final void a0(int i) {
        b18 b18Var;
        b18 b18Var2 = null;
        if (this.f[i].isEmpty()) {
            b18Var = null;
        } else {
            b18Var = (b18) j10.g(1, this.f[i]);
        }
        if (b18Var != null) {
            int i2 = (i + 6) % 7;
            if (!this.f[i2].isEmpty()) {
                b18Var2 = (b18) j10.g(1, this.f[i2]);
            }
            if (b18Var2 != null && b18Var2.b > 1439) {
                b18Var2.b = 1439;
                if (b18Var2.a >= 1439) {
                    this.f[i2].remove(b18Var2);
                }
                View I1 = this.a.I1(i2);
                if (I1 instanceof cw7) {
                    ((cw7) I1).setValue(e0(this.f[i2]));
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
        String M0 = jh6.M0(2131752739, null);
        String M02 = jh6.M0(2131752724, null);
        ggc ggcVar = new ggc(2);
        ggcVar.m = M0;
        ggcVar.p = M02;
        ggcVar.k = 2131623939;
        arrayList.add(ggcVar);
        ggc i = ggc.i(-1, jh6.M0(2131752704, null));
        i.M(this.d);
        arrayList.add(i);
        arrayList.add(ggc.C(-100, null));
        if (this.d) {
            arrayList.add(ggc.v(jh6.M0(2131752739, null)));
            int i2 = 0;
            while (true) {
                ArrayList[] arrayListArr = this.f;
                if (i2 < arrayListArr.length) {
                    if (arrayListArr[i2] == null) {
                        arrayListArr[i2] = new ArrayList();
                    }
                    String displayName = DayOfWeek.values()[i2].getDisplayName(TextStyle.FULL, jh6.D0().y);
                    String e0 = e0(this.f[i2]);
                    ggc ggcVar2 = new ggc(5);
                    ggcVar2.d = i2;
                    ggcVar2.m = displayName.substring(0, 1).toUpperCase() + displayName.substring(1);
                    ggcVar2.n = e0;
                    ggcVar2.M(!this.f[i2].isEmpty());
                    arrayList.add(ggcVar2);
                    i2++;
                } else {
                    arrayList.add(ggc.C(-101, null));
                    arrayList.add(ggc.f(jh6.M0(2131752703, null), f1c.b(this.currentAccount).d(this.n, false), -2));
                    arrayList.add(ggc.C(-102, null));
                    return;
                }
            }
        }
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(jh6.M0(2131752739, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new px5(this, (byte) 14));
        this.b = this.simpleActionBar.C(1, jh6.M0(2131745602, null), null, null);
        b0(false);
        FrameLayout frameLayout = new FrameLayout(context);
        whc whcVar = new whc(this, new qx4(this, (byte) 25), new cp6(this, (byte) 24), null);
        this.a = whcVar;
        whcVar.y1();
        whc whcVar2 = this.a;
        whcVar2.h3.r = false;
        whcVar2.setSectionsDrawBackground(true);
        frameLayout.addView(this.a, b1f.c(-1.0f, -1));
        k0();
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        rhc rhcVar;
        if (i == ru7.G0) {
            k0();
        } else if (i == ru7.u3) {
            if (this.e == null) {
                this.n = f1c.b(this.currentAccount).c();
            }
            whc whcVar = this.a;
            if (whcVar != null && (rhcVar = whcVar.h3) != null) {
                rhcVar.O(true);
            }
        }
    }

    public final boolean f0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c18.f0():boolean");
    }

    @Override
    public final ye9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0(View view, String str) {
        f1c b = f1c.b(this.currentAccount);
        this.n = str;
        ((btb) view).w(b.d(str, false), true);
        b0(true);
    }

    public final void i0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error != null) {
            this.b.b(false);
            m41.e0(tL_error);
        } else if (tLObject instanceof TLRPC.TL_boolFalse) {
            if (getParentActivity() != null) {
                this.b.b(false);
                gwb.x(null, 2131743453, m41.b0(this), null);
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
                        b18 b18Var = (b18) arrayListArr[i].get(i2);
                        TL_account.TL_businessWeeklyOpen tL_businessWeeklyOpen = new TL_account.TL_businessWeeklyOpen();
                        int i3 = i * 1440;
                        tL_businessWeeklyOpen.start_minute = b18Var.a + i3;
                        tL_businessWeeklyOpen.end_minute = i3 + b18Var.b;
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

    public final void k0() {
        boolean z;
        rhc rhcVar;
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
            String c = f1c.b(this.currentAccount).c();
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
                    this.f[i].add(new b18(0, 1439));
                }
                i++;
            }
        }
        whc whcVar = this.a;
        if (whcVar != null && (rhcVar = whcVar.h3) != null) {
            rhcVar.O(true);
        }
        b0(false);
        this.c = true;
    }

    @Override
    public final boolean onFragmentCreate() {
        f1c.b(this.currentAccount).g();
        this.n = f1c.b(this.currentAccount).c();
        getNotificationCenter().b(this, ru7.G0);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, ru7.G0);
        super.onFragmentDestroy();
        j0();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
