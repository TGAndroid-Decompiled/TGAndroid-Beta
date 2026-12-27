package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import j$.time.DayOfWeek;
import j$.time.format.TextStyle;
import java.util.ArrayList;
import java.util.Calendar;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ga8 extends e implements a38 {
    public cee a;
    public q4b b;
    public boolean c;
    public boolean d;
    public ArrayList[] e;
    public ArrayList[] f;
    public String h;
    public String n;

    public ga8() {
        super(null);
        this.e = null;
        this.f = new ArrayList[]{new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList()};
    }

    public static ArrayList[] k0(ArrayList arrayList) {
        int i;
        ArrayList[] arrayListArr = new ArrayList[7];
        for (int i2 = 0; i2 < 7; i2++) {
            arrayListArr[i2] = new ArrayList();
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            x1c x1cVar = (x1c) arrayList.get(i3);
            int i4 = x1cVar.start_minute;
            int i5 = i4 % 1440;
            arrayListArr[(i4 / 1440) % 7].add(new fa8(i5, (x1cVar.end_minute - i4) + i5));
        }
        int i6 = 0;
        while (i6 < 7) {
            int i7 = i6 * 1440;
            int i8 = i6 + 1;
            int i9 = i8 * 1440;
            int i10 = i7;
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                x1c x1cVar2 = (x1c) arrayList.get(i11);
                if (x1cVar2.start_minute <= i10 && (i = x1cVar2.end_minute) >= i10) {
                    i10 = i + 1;
                }
            }
            if (i10 >= i9) {
                int i12 = (i6 + 6) % 7;
                if (!arrayListArr[i12].isEmpty() && ((fa8) w50.g(1, arrayListArr[i12])).b >= 1440) {
                    ((fa8) w50.g(1, arrayListArr[i12])).b = 1439;
                }
                int min = Math.min((i10 - i7) - 1, 2879);
                ArrayList arrayList2 = arrayListArr[(i6 + 8) % 7];
                if (min >= 1440 && !arrayList2.isEmpty() && ((fa8) arrayList2.get(0)).a < min - 1440) {
                    min = ((fa8) arrayList2.get(0)).a + 1439;
                }
                arrayListArr[i6].clear();
                arrayListArr[i6].add(new fa8(0, min));
            } else {
                int i13 = i8 % 7;
                if (!arrayListArr[i6].isEmpty() && !arrayListArr[i13].isEmpty()) {
                    fa8 fa8Var = (fa8) w50.g(1, arrayListArr[i6]);
                    fa8 fa8Var2 = (fa8) arrayListArr[i13].get(0);
                    int i14 = fa8Var.b;
                    if (i14 > 1440 && i14 - 1439 == fa8Var2.a) {
                        fa8Var.b = 1439;
                        fa8Var2.a = 0;
                    }
                }
            }
            i6 = i8;
        }
        return arrayListArr;
    }

    public static String l0(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return qo6.M0(2131752698, null);
        }
        if (n0(arrayList)) {
            return qo6.M0(2131752697, null);
        }
        String str = "";
        for (int i = 0; i < arrayList.size(); i++) {
            fa8 fa8Var = (fa8) arrayList.get(i);
            if (i > 0) {
                str = str.concat("\n");
            }
            str = str + fa8.a(fa8Var.a) + " - " + fa8.a(fa8Var.b);
        }
        return str;
    }

    public static boolean n0(ArrayList arrayList) {
        if (arrayList == null || arrayList.isEmpty()) {
            return false;
        }
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            fa8 fa8Var = (fa8) arrayList.get(i2);
            if (i < fa8Var.a) {
                return false;
            }
            i = fa8Var.b;
        }
        if (i != 1439 && i != 1440) {
            return false;
        }
        return true;
    }

    public static String s0(int i, TLRPC.User user, y1c y1cVar) {
        int i2;
        if (y1cVar == null) {
            return null;
        }
        ArrayList[] k0 = k0(y1cVar.weekly_open);
        StringBuilder sb = new StringBuilder();
        if (user != null) {
            sb.append(qo6.a0(null, null, 2131752702, zfe.r(user)));
            sb.append("\n");
        }
        for (int i3 = 0; i3 < 7; i3++) {
            ArrayList arrayList = k0[i3];
            String displayName = DayOfWeek.values()[i3].getDisplayName(TextStyle.FULL, qo6.D0().y);
            sb.append(displayName.substring(0, 1).toUpperCase() + displayName.substring(1));
            sb.append(": ");
            if (n0(arrayList)) {
                sb.append(qo6.M0(2131752684, null));
            } else if (arrayList.isEmpty()) {
                sb.append(qo6.M0(2131752688, null));
            } else {
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    if (i4 > 0) {
                        sb.append(", ");
                    }
                    fa8 fa8Var = (fa8) arrayList.get(i4);
                    sb.append(fa8.a(fa8Var.a));
                    sb.append(" - ");
                    sb.append(fa8.a(fa8Var.b));
                }
            }
            sb.append("\n");
        }
        p9c a = bxd.b(i).a(y1cVar.timezone_id);
        int rawOffset = Calendar.getInstance().getTimeZone().getRawOffset() / 1000;
        if (a == null) {
            i2 = 0;
        } else {
            i2 = a.utc_offset;
        }
        if ((rawOffset - i2) / 60 != 0 && a != null) {
            bxd.b(i);
            sb.append(qo6.a0(null, null, 2131752703, bxd.d(a, true)));
        }
        return sb.toString();
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setTitle(qo6.M0(2131752707, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new t46(this, (byte) 15));
        this.b = this.simpleActionBar.D(1, qo6.M0(2131745508, null), null, null);
        i0(false);
        FrameLayout frameLayout = new FrameLayout(context);
        cee ceeVar = new cee(this, new j35(this, (byte) 25), new cs6(this, (byte) 29), null);
        this.a = ceeVar;
        ceeVar.z1();
        cee ceeVar2 = this.a;
        ceeVar2.j3.r = false;
        ceeVar2.setSectionsDrawBackground(true);
        frameLayout.addView(this.a, tzg.c(-1.0f, -1));
        r0();
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        wde wdeVar;
        if (i == e38.G0) {
            r0();
        } else if (i == e38.x3) {
            if (this.e == null) {
                this.n = bxd.b(this.currentAccount).c();
            }
            cee ceeVar = this.a;
            if (ceeVar != null && (wdeVar = ceeVar.j3) != null) {
                wdeVar.O(true);
            }
        }
    }

    @Override
    public final oo9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0(int i) {
        fa8 fa8Var;
        fa8 fa8Var2 = null;
        if (this.f[i].isEmpty()) {
            fa8Var = null;
        } else {
            fa8Var = (fa8) w50.g(1, this.f[i]);
        }
        if (fa8Var != null) {
            int i2 = (i + 6) % 7;
            if (!this.f[i2].isEmpty()) {
                fa8Var2 = (fa8) w50.g(1, this.f[i2]);
            }
            if (fa8Var2 != null && fa8Var2.b > 1439) {
                fa8Var2.b = 1439;
                if (fa8Var2.a >= 1439) {
                    this.f[i2].remove(fa8Var2);
                }
                View K1 = this.a.K1(i2);
                if (K1 instanceof p48) {
                    ((p48) K1).setValue(l0(this.f[i2]));
                } else {
                    this.a.j3.O(true);
                }
            }
        }
    }

    public final void i0(boolean z) {
        if (this.b == null) {
            return;
        }
        this.b.a(m0(), z);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(ArrayList arrayList) {
        String M0 = qo6.M0(2131752707, null);
        String M02 = qo6.M0(2131752692, null);
        lce lceVar = new lce(2);
        lceVar.m = M0;
        lceVar.p = M02;
        lceVar.k = 2131623939;
        arrayList.add(lceVar);
        lce i = lce.i(-1, qo6.M0(2131752672, null));
        i.N(this.d);
        arrayList.add(i);
        arrayList.add(lce.D(-100, null));
        if (this.d) {
            arrayList.add(lce.v(qo6.M0(2131752707, null)));
            int i2 = 0;
            while (true) {
                ArrayList[] arrayListArr = this.f;
                if (i2 < arrayListArr.length) {
                    if (arrayListArr[i2] == null) {
                        arrayListArr[i2] = new ArrayList();
                    }
                    String displayName = DayOfWeek.values()[i2].getDisplayName(TextStyle.FULL, qo6.D0().y);
                    String l0 = l0(this.f[i2]);
                    lce lceVar2 = new lce(5);
                    lceVar2.d = i2;
                    lceVar2.m = displayName.substring(0, 1).toUpperCase() + displayName.substring(1);
                    lceVar2.n = l0;
                    lceVar2.N(!this.f[i2].isEmpty());
                    arrayList.add(lceVar2);
                    i2++;
                } else {
                    arrayList.add(lce.D(-101, null));
                    arrayList.add(lce.f(qo6.M0(2131752671, null), bxd.b(this.currentAccount).e(this.n, false), -2));
                    arrayList.add(lce.D(-102, null));
                    return;
                }
            }
        }
    }

    public final boolean m0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ga8.m0():boolean");
    }

    public final void o0(View view, String str) {
        bxd b = bxd.b(this.currentAccount);
        this.n = str;
        ((hod) view).w(b.e(str, false), true);
        i0(true);
    }

    @Override
    public final boolean onFragmentCreate() {
        bxd.b(this.currentAccount).g();
        this.n = bxd.b(this.currentAccount).c();
        getNotificationCenter().b(this, e38.G0);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, e38.G0);
        super.onFragmentDestroy();
        q0();
    }

    public final void p0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error != null) {
            this.b.b(false);
            x51.e0(tL_error);
        } else if (tLObject instanceof TLRPC.TL_boolFalse) {
            if (getParentActivity() != null) {
                this.b.b(false);
                ayb.v(null, 2131743328, x51.b0(this), null);
            }
        } else if (!this.isFinished && !this.finishing) {
            finishFragment();
        }
    }

    public final void q0() {
        if (this.b.y.f) {
            return;
        }
        if (!m0()) {
            finishFragment();
            return;
        }
        this.b.b(true);
        TLRPC.UserFull c2 = getMessagesController().c2(getUserConfig().e());
        ?? tLMethod = new TLMethod();
        ArrayList[] arrayListArr = this.f;
        ArrayList arrayList = new ArrayList();
        if (arrayListArr != null) {
            for (int i = 0; i < arrayListArr.length; i++) {
                if (arrayListArr[i] != null) {
                    for (int i2 = 0; i2 < arrayListArr[i].size(); i2++) {
                        fa8 fa8Var = (fa8) arrayListArr[i].get(i2);
                        ?? tLObject = new TLObject();
                        int i3 = i * 1440;
                        tLObject.start_minute = fa8Var.a + i3;
                        tLObject.end_minute = i3 + fa8Var.b;
                        arrayList.add(tLObject);
                    }
                }
            }
        }
        if (this.d && !arrayList.isEmpty()) {
            y1c y1cVar = new y1c();
            y1cVar.timezone_id = this.n;
            y1cVar.weekly_open.addAll(arrayList);
            tLMethod.business_work_hours = y1cVar;
            if (c2 != null) {
                c2.flags2 |= 1;
                c2.business_work_hours = y1cVar;
            }
        } else if (c2 != null) {
            c2.flags2 &= -2;
            c2.business_work_hours = null;
        }
        getConnectionsManager().sendRequest(tLMethod, new lk5(this, (byte) 15));
        getMessagesStorage().q2(c2, false);
    }

    public final void r0() {
        boolean z;
        wde wdeVar;
        if (this.c) {
            return;
        }
        TLRPC.UserFull c2 = getMessagesController().c2(getUserConfig().e());
        if (c2 == null) {
            getMessagesController().t3(getClassGuid(), getUserConfig().f(), true);
            return;
        }
        y1c y1cVar = c2.business_work_hours;
        if (y1cVar != null) {
            z = true;
        } else {
            z = false;
        }
        this.d = z;
        if (z) {
            String str = y1cVar.timezone_id;
            this.n = str;
            this.h = str;
            this.e = k0(y1cVar.weekly_open);
            this.f = k0(c2.business_work_hours.weekly_open);
        } else {
            String c = bxd.b(this.currentAccount).c();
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
                    this.f[i].add(new fa8(0, 1439));
                }
                i++;
            }
        }
        cee ceeVar = this.a;
        if (ceeVar != null && (wdeVar = ceeVar.j3) != null) {
            wdeVar.O(true);
        }
        i0(false);
        this.c = true;
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
