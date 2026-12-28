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
public final class q28 extends e implements uv7 {
    public t4f a;
    public pta b;
    public boolean c;
    public boolean d;
    public ArrayList[] e;
    public ArrayList[] f;
    public String h;
    public String n;

    public q28() {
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
            bsb bsbVar = (bsb) arrayList.get(i3);
            int i4 = bsbVar.start_minute;
            int i5 = i4 % 1440;
            arrayListArr[(i4 / 1440) % 7].add(new p28(i5, (bsbVar.end_minute - i4) + i5));
        }
        int i6 = 0;
        while (i6 < 7) {
            int i7 = i6 * 1440;
            int i8 = i6 + 1;
            int i9 = i8 * 1440;
            int i10 = i7;
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                bsb bsbVar2 = (bsb) arrayList.get(i11);
                if (bsbVar2.start_minute <= i10 && (i = bsbVar2.end_minute) >= i10) {
                    i10 = i + 1;
                }
            }
            if (i10 >= i9) {
                int i12 = (i6 + 6) % 7;
                if (!arrayListArr[i12].isEmpty() && ((p28) h50.g(1, arrayListArr[i12])).b >= 1440) {
                    ((p28) h50.g(1, arrayListArr[i12])).b = 1439;
                }
                int min = Math.min((i10 - i7) - 1, 2879);
                ArrayList arrayList2 = arrayListArr[(i6 + 8) % 7];
                if (min >= 1440 && !arrayList2.isEmpty() && ((p28) arrayList2.get(0)).a < min - 1440) {
                    min = ((p28) arrayList2.get(0)).a + 1439;
                }
                arrayListArr[i6].clear();
                arrayListArr[i6].add(new p28(0, min));
            } else {
                int i13 = i8 % 7;
                if (!arrayListArr[i6].isEmpty() && !arrayListArr[i13].isEmpty()) {
                    p28 p28Var = (p28) h50.g(1, arrayListArr[i6]);
                    p28 p28Var2 = (p28) arrayListArr[i13].get(0);
                    int i14 = p28Var.b;
                    if (i14 > 1440 && i14 - 1439 == p28Var2.a) {
                        p28Var.b = 1439;
                        p28Var2.a = 0;
                    }
                }
            }
            i6 = i8;
        }
        return arrayListArr;
    }

    public static String l0(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return ki6.M0(2131752698, null);
        }
        if (n0(arrayList)) {
            return ki6.M0(2131752697, null);
        }
        String str = "";
        for (int i = 0; i < arrayList.size(); i++) {
            p28 p28Var = (p28) arrayList.get(i);
            if (i > 0) {
                str = str.concat("\n");
            }
            str = str + p28.a(p28Var.a) + " - " + p28.a(p28Var.b);
        }
        return str;
    }

    public static boolean n0(ArrayList arrayList) {
        if (arrayList == null || arrayList.isEmpty()) {
            return false;
        }
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            p28 p28Var = (p28) arrayList.get(i2);
            if (i < p28Var.a) {
                return false;
            }
            i = p28Var.b;
        }
        if (i != 1439 && i != 1440) {
            return false;
        }
        return true;
    }

    public static String s0(int i, qzc qzcVar, csb csbVar) {
        int i2;
        if (csbVar == null) {
            return null;
        }
        ArrayList[] k0 = k0(csbVar.weekly_open);
        StringBuilder sb = new StringBuilder();
        if (qzcVar != null) {
            sb.append(ki6.a0(null, null, 2131752702, n6f.r(qzcVar)));
            sb.append("\n");
        }
        for (int i3 = 0; i3 < 7; i3++) {
            ArrayList arrayList = k0[i3];
            String displayName = DayOfWeek.values()[i3].getDisplayName(TextStyle.FULL, ki6.D0().y);
            sb.append(displayName.substring(0, 1).toUpperCase() + displayName.substring(1));
            sb.append(": ");
            if (n0(arrayList)) {
                sb.append(ki6.M0(2131752684, null));
            } else if (arrayList.isEmpty()) {
                sb.append(ki6.M0(2131752688, null));
            } else {
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    if (i4 > 0) {
                        sb.append(", ");
                    }
                    p28 p28Var = (p28) arrayList.get(i4);
                    sb.append(p28.a(p28Var.a));
                    sb.append(" - ");
                    sb.append(p28.a(p28Var.b));
                }
            }
            sb.append("\n");
        }
        ksc a = coe.b(i).a(csbVar.timezone_id);
        int rawOffset = Calendar.getInstance().getTimeZone().getRawOffset() / 1000;
        if (a == null) {
            i2 = 0;
        } else {
            i2 = a.utc_offset;
        }
        if ((rawOffset - i2) / 60 != 0 && a != null) {
            coe.b(i);
            sb.append(ki6.a0(null, null, 2131752703, coe.d(a, true)));
        }
        return sb.toString();
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setTitle(ki6.M0(2131752707, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new fz5(this, (byte) 14));
        this.b = this.simpleActionBar.D(1, ki6.M0(2131745508, null), null, null);
        i0(false);
        FrameLayout frameLayout = new FrameLayout(context);
        t4f t4fVar = new t4f(this, new iz4(this, (byte) 25), new vl6(this, (byte) 27), null);
        this.a = t4fVar;
        t4fVar.z1();
        t4f t4fVar2 = this.a;
        t4fVar2.j3.r = false;
        t4fVar2.setSectionsDrawBackground(true);
        frameLayout.addView(this.a, nqh.c(-1.0f, -1));
        r0();
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        o4f o4fVar;
        if (i == yv7.G0) {
            r0();
        } else if (i == yv7.x3) {
            if (this.e == null) {
                this.n = coe.b(this.currentAccount).c();
            }
            t4f t4fVar = this.a;
            if (t4fVar != null && (o4fVar = t4fVar.j3) != null) {
                o4fVar.O(true);
            }
        }
    }

    @Override
    public final kf9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0(int i) {
        p28 p28Var;
        p28 p28Var2 = null;
        if (this.f[i].isEmpty()) {
            p28Var = null;
        } else {
            p28Var = (p28) h50.g(1, this.f[i]);
        }
        if (p28Var != null) {
            int i2 = (i + 6) % 7;
            if (!this.f[i2].isEmpty()) {
                p28Var2 = (p28) h50.g(1, this.f[i2]);
            }
            if (p28Var2 != null && p28Var2.b > 1439) {
                p28Var2.b = 1439;
                if (p28Var2.a >= 1439) {
                    this.f[i2].remove(p28Var2);
                }
                View K1 = this.a.K1(i2);
                if (K1 instanceof kx7) {
                    ((kx7) K1).setValue(l0(this.f[i2]));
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
        String M0 = ki6.M0(2131752707, null);
        String M02 = ki6.M0(2131752692, null);
        d3f d3fVar = new d3f(2);
        d3fVar.m = M0;
        d3fVar.p = M02;
        d3fVar.k = 2131623939;
        arrayList.add(d3fVar);
        d3f i = d3f.i(-1, ki6.M0(2131752672, null));
        i.N(this.d);
        arrayList.add(i);
        arrayList.add(d3f.D(-100, null));
        if (this.d) {
            arrayList.add(d3f.v(ki6.M0(2131752707, null)));
            int i2 = 0;
            while (true) {
                ArrayList[] arrayListArr = this.f;
                if (i2 < arrayListArr.length) {
                    if (arrayListArr[i2] == null) {
                        arrayListArr[i2] = new ArrayList();
                    }
                    String displayName = DayOfWeek.values()[i2].getDisplayName(TextStyle.FULL, ki6.D0().y);
                    String l0 = l0(this.f[i2]);
                    d3f d3fVar2 = new d3f(5);
                    d3fVar2.d = i2;
                    d3fVar2.m = displayName.substring(0, 1).toUpperCase() + displayName.substring(1);
                    d3fVar2.n = l0;
                    d3fVar2.N(!this.f[i2].isEmpty());
                    arrayList.add(d3fVar2);
                    i2++;
                } else {
                    arrayList.add(d3f.D(-101, null));
                    arrayList.add(d3f.f(ki6.M0(2131752671, null), coe.b(this.currentAccount).e(this.n, false), -2));
                    arrayList.add(d3f.D(-102, null));
                    return;
                }
            }
        }
    }

    public final boolean m0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q28.m0():boolean");
    }

    public final void o0(View view, String str) {
        coe b = coe.b(this.currentAccount);
        this.n = str;
        ((tfe) view).w(b.e(str, false), true);
        i0(true);
    }

    @Override
    public final boolean onFragmentCreate() {
        coe.b(this.currentAccount).g();
        this.n = coe.b(this.currentAccount).c();
        getNotificationCenter().b(this, yv7.G0);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, yv7.G0);
        super.onFragmentDestroy();
        q0();
    }

    public final void p0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error != null) {
            this.b.b(false);
            u41.e0(tL_error);
        } else if (emb.d(hqb.boolFalse, tLObject)) {
            if (getParentActivity() != null) {
                this.b.b(false);
                emb.w(null, 2131743328, u41.b0(this), null);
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
        rzc c2 = getMessagesController().c2(getUserConfig().e());
        ?? tLMethod = new TLMethod();
        ArrayList[] arrayListArr = this.f;
        ArrayList arrayList = new ArrayList();
        if (arrayListArr != null) {
            for (int i = 0; i < arrayListArr.length; i++) {
                if (arrayListArr[i] != null) {
                    for (int i2 = 0; i2 < arrayListArr[i].size(); i2++) {
                        p28 p28Var = (p28) arrayListArr[i].get(i2);
                        ?? tLObject = new TLObject();
                        int i3 = i * 1440;
                        tLObject.start_minute = p28Var.a + i3;
                        tLObject.end_minute = i3 + p28Var.b;
                        arrayList.add(tLObject);
                    }
                }
            }
        }
        if (this.d && !arrayList.isEmpty()) {
            csb csbVar = new csb();
            csbVar.timezone_id = this.n;
            csbVar.weekly_open.addAll(arrayList);
            tLMethod.business_work_hours = csbVar;
            if (c2 != null) {
                c2.flags2 |= 1;
                c2.business_work_hours = csbVar;
            }
        } else if (c2 != null) {
            c2.flags2 &= -2;
            c2.business_work_hours = null;
        }
        getConnectionsManager().sendRequest(tLMethod, new wj5(this, (byte) 14));
        getMessagesStorage().q2(c2, false);
    }

    public final void r0() {
        boolean z;
        o4f o4fVar;
        if (this.c) {
            return;
        }
        rzc c2 = getMessagesController().c2(getUserConfig().e());
        if (c2 == null) {
            getMessagesController().t3(getClassGuid(), getUserConfig().f(), true);
            return;
        }
        csb csbVar = c2.business_work_hours;
        if (csbVar != null) {
            z = true;
        } else {
            z = false;
        }
        this.d = z;
        if (z) {
            String str = csbVar.timezone_id;
            this.n = str;
            this.h = str;
            this.e = k0(csbVar.weekly_open);
            this.f = k0(c2.business_work_hours.weekly_open);
        } else {
            String c = coe.b(this.currentAccount).c();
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
                    this.f[i].add(new p28(0, 1439));
                }
                i++;
            }
        }
        t4f t4fVar = this.a;
        if (t4fVar != null && (o4fVar = t4fVar.j3) != null) {
            o4fVar.O(true);
        }
        i0(false);
        this.c = true;
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
