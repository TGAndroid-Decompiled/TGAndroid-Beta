package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.UsersSelectActivity;
public final class l61 {
    public final Context a;
    public final int b;
    public final ule c;
    public final e d;
    public final Runnable e;
    public int f;
    public int g;
    public boolean h;
    public boolean i;
    public final ArrayList j;
    public final ArrayList k;
    public dub l;
    public int m;
    public boolean n;

    public l61(e eVar, Runnable runnable) {
        this.j = new ArrayList();
        this.k = new ArrayList();
        this.m = -4;
        this.a = eVar.getContext();
        this.b = eVar.getCurrentAccount();
        this.d = eVar;
        this.e = runnable;
        this.c = eVar.getResourceProvider();
    }

    public final void a(java.util.ArrayList r18, defpackage.f8f r19, boolean r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l61.a(java.util.ArrayList, f8f, boolean):void");
    }

    public final t4c b() {
        boolean z;
        boolean z2;
        boolean z3;
        ArrayList arrayList;
        t4c t4cVar = new t4c();
        int d = d();
        t4cVar.flags = d & (-49);
        boolean z4 = true;
        if ((d & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        t4cVar.existing_chats = z;
        if ((d & 2) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        t4cVar.new_chats = z2;
        if ((d & 4) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        t4cVar.contacts = z3;
        if ((d & 8) == 0) {
            z4 = false;
        }
        t4cVar.non_contacts = z4;
        boolean z5 = this.h;
        t4cVar.exclude_selected = z5;
        ArrayList arrayList2 = this.k;
        if (z5) {
            arrayList = arrayList2;
        } else {
            arrayList = this.j;
        }
        if (!arrayList.isEmpty()) {
            mk7 w1 = mk7.w1(t9f.w0);
            t4cVar.flags |= 16;
            for (int i = 0; i < arrayList.size(); i++) {
                Long l = (Long) arrayList.get(i);
                l.getClass();
                t4cVar.users.add(w1.u1(w1.b2(l)));
            }
        }
        if (!this.h) {
            mk7 w12 = mk7.w1(t9f.w0);
            t4cVar.flags |= 64;
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                Long l2 = (Long) arrayList2.get(i2);
                l2.getClass();
                t4cVar.exclude_users.add(w12.u1(w12.b2(l2)));
            }
        }
        return t4cVar;
    }

    public final dub c() {
        boolean z;
        boolean z2;
        boolean z3;
        ArrayList arrayList;
        dub dubVar = new dub();
        int d = d();
        dubVar.flags = d & (-49);
        boolean z4 = true;
        if ((d & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        dubVar.existing_chats = z;
        if ((d & 2) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        dubVar.new_chats = z2;
        if ((d & 4) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        dubVar.contacts = z3;
        if ((d & 8) == 0) {
            z4 = false;
        }
        dubVar.non_contacts = z4;
        boolean z5 = this.h;
        dubVar.exclude_selected = z5;
        ArrayList arrayList2 = this.k;
        if (z5) {
            arrayList = arrayList2;
        } else {
            arrayList = this.j;
        }
        if (!arrayList.isEmpty()) {
            mk7 w1 = mk7.w1(t9f.w0);
            dubVar.flags |= 16;
            for (int i = 0; i < arrayList.size(); i++) {
                Long l = (Long) arrayList.get(i);
                l.getClass();
                w1.u1(w1.b2(l));
                dubVar.users.add((Long) arrayList.get(i));
            }
        }
        if (!this.h) {
            mk7 w12 = mk7.w1(t9f.w0);
            dubVar.flags |= 64;
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                Long l2 = (Long) arrayList2.get(i2);
                l2.getClass();
                w12.u1(w12.b2(l2));
                dubVar.users.add((Long) arrayList2.get(i2));
            }
        }
        return dubVar;
    }

    public final int d() {
        if (this.h) {
            return this.g;
        }
        return this.f;
    }

    public final x4c e() {
        boolean z;
        boolean z2;
        boolean z3;
        ArrayList arrayList;
        x4c x4cVar = new x4c();
        int d = d();
        x4cVar.flags = d & (-49);
        boolean z4 = true;
        if ((d & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        x4cVar.existing_chats = z;
        if ((d & 2) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        x4cVar.new_chats = z2;
        if ((d & 4) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        x4cVar.contacts = z3;
        if ((d & 8) == 0) {
            z4 = false;
        }
        x4cVar.non_contacts = z4;
        boolean z5 = this.h;
        x4cVar.exclude_selected = z5;
        if (z5) {
            arrayList = this.k;
        } else {
            arrayList = this.j;
        }
        if (!arrayList.isEmpty()) {
            mk7 w1 = mk7.w1(t9f.w0);
            x4cVar.flags |= 16;
            for (int i = 0; i < arrayList.size(); i++) {
                Long l = (Long) arrayList.get(i);
                l.getClass();
                x4cVar.users.add(w1.u1(w1.b2(l)));
            }
        }
        return x4cVar;
    }

    public final iub f() {
        boolean z;
        boolean z2;
        boolean z3;
        ArrayList arrayList;
        iub iubVar = new iub();
        int d = d();
        iubVar.flags = d & (-49);
        boolean z4 = true;
        if ((d & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        iubVar.existing_chats = z;
        if ((d & 2) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        iubVar.new_chats = z2;
        if ((d & 4) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        iubVar.contacts = z3;
        if ((d & 8) == 0) {
            z4 = false;
        }
        iubVar.non_contacts = z4;
        boolean z5 = this.h;
        iubVar.exclude_selected = z5;
        if (z5) {
            arrayList = this.k;
        } else {
            arrayList = this.j;
        }
        if (!arrayList.isEmpty()) {
            mk7 w1 = mk7.w1(t9f.w0);
            iubVar.flags |= 16;
            for (int i = 0; i < arrayList.size(); i++) {
                Long l = (Long) arrayList.get(i);
                l.getClass();
                w1.u1(w1.b2(l));
                iubVar.users.add((Long) arrayList.get(i));
            }
        }
        return iubVar;
    }

    public final boolean g() {
        ArrayList arrayList;
        dub dubVar = this.l;
        if (dubVar != null && dubVar.exclude_selected == this.h && (dubVar.flags & (-49)) == d()) {
            boolean z = this.h;
            ArrayList arrayList2 = this.k;
            if (z) {
                arrayList = arrayList2;
            } else {
                arrayList = this.j;
            }
            if (arrayList.size() == this.l.users.size()) {
                for (int i = 0; i < arrayList.size(); i++) {
                    if (!this.l.users.contains(arrayList.get(i))) {
                        return true;
                    }
                }
                if (this.i && !this.h) {
                    if (arrayList2.size() == this.l.exclude_users.size()) {
                        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                            if (!this.l.exclude_users.contains(arrayList2.get(i2))) {
                                return true;
                            }
                        }
                    } else {
                        return true;
                    }
                }
                return false;
            }
            return true;
        }
        return true;
    }

    public final boolean h(v6f v6fVar) {
        boolean z;
        ArrayList arrayList;
        boolean z2;
        boolean z3;
        int i;
        int i2;
        int i3 = v6fVar.d;
        e eVar = this.d;
        if (i3 != 101) {
            if (i3 == 103) {
                z = false;
            } else {
                Runnable runnable = this.e;
                if (i3 == 102) {
                    runnable.run();
                    return true;
                } else if (i3 == 104) {
                    runnable.run();
                    return true;
                } else if (v6fVar.a != 11) {
                    return false;
                } else {
                    boolean z4 = v6fVar.x;
                    String E1 = mk7.w1(this.b).E1(v6fVar.y, false);
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, this.a);
                    if (!z4) {
                        i = 2131752629;
                    } else {
                        i = 2131752627;
                    }
                    String M0 = fj6.M0(i, null);
                    ze zeVar = alertDialog$Builder.a;
                    zeVar.V = M0;
                    if (!z4) {
                        i2 = 2131752630;
                    } else {
                        i2 = 2131752628;
                    }
                    zeVar.X = fj6.a0(null, null, i2, E1);
                    alertDialog$Builder.j(fj6.M0(2131745852, null), new ii(this, z4, v6fVar, (byte) 1));
                    alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                    if (eVar != null) {
                        eVar.showDialog(zeVar);
                        return true;
                    }
                    zeVar.show();
                    return true;
                }
            }
        } else {
            z = true;
        }
        if (z) {
            arrayList = this.j;
        } else {
            arrayList = this.k;
        }
        UsersSelectActivity usersSelectActivity = new UsersSelectActivity(d(), arrayList, z);
        usersSelectActivity.y = (byte) 2;
        usersSelectActivity.K = false;
        boolean z5 = this.i;
        if (z5 && !this.h && !z) {
            z2 = true;
        } else {
            z2 = false;
        }
        usersSelectActivity.J = z2;
        usersSelectActivity.K = false;
        usersSelectActivity.L = z5;
        if (!z && this.n) {
            z3 = true;
        } else {
            z3 = false;
        }
        usersSelectActivity.M = z3;
        usersSelectActivity.n = new k61(this, z, (byte) 0);
        if (eVar != null) {
            eVar.presentFragment(usersSelectActivity);
            return true;
        }
        e T = LaunchActivity.T();
        if (T == 0) {
            return true;
        }
        ?? obj = new Object();
        obj.a = true;
        T.showAsSheet(usersSelectActivity, obj);
        return true;
    }

    public final void i(dub dubVar) {
        this.i = true;
        this.l = dubVar;
        ArrayList arrayList = this.j;
        ArrayList arrayList2 = this.k;
        if (dubVar == null) {
            this.h = true;
            this.g = 0;
            this.f = 0;
            arrayList.clear();
            arrayList2.clear();
            return;
        }
        boolean z = dubVar.exclude_selected;
        this.h = z;
        if (z) {
            this.f = 0;
            this.g = dubVar.flags & (-49);
            arrayList.clear();
            arrayList2.clear();
            arrayList2.addAll(this.l.users);
            return;
        }
        this.f = dubVar.flags & (-49);
        this.g = 0;
        arrayList.clear();
        arrayList2.clear();
        arrayList.addAll(this.l.users);
        arrayList2.addAll(this.l.exclude_users);
    }

    public final void j(iub iubVar) {
        dub dubVar;
        this.i = false;
        if (iubVar != null) {
            dubVar = new dub();
            this.l = dubVar;
            dubVar.flags = iubVar.flags;
            dubVar.existing_chats = iubVar.existing_chats;
            dubVar.new_chats = iubVar.new_chats;
            dubVar.contacts = iubVar.contacts;
            dubVar.non_contacts = iubVar.non_contacts;
            dubVar.exclude_selected = iubVar.exclude_selected;
            dubVar.users = iubVar.users;
        } else {
            dubVar = null;
            this.l = null;
        }
        ArrayList arrayList = this.j;
        ArrayList arrayList2 = this.k;
        if (dubVar == null) {
            this.h = true;
            this.g = 0;
            this.f = 0;
            arrayList.clear();
            arrayList2.clear();
            return;
        }
        boolean z = dubVar.exclude_selected;
        this.h = z;
        if (z) {
            this.f = 0;
            this.g = dubVar.flags & (-49);
            arrayList.clear();
            arrayList2.clear();
            arrayList2.addAll(this.l.users);
            return;
        }
        this.f = dubVar.flags & (-49);
        this.g = 0;
        arrayList.clear();
        arrayList2.clear();
        arrayList.addAll(this.l.users);
        arrayList2.addAll(this.l.exclude_users);
    }

    public final boolean k(l8f l8fVar) {
        if (!this.h && this.j.isEmpty() && this.f == 0) {
            oy0.APP_ERROR.a();
            View K1 = l8fVar.K1(101);
            int i = -this.m;
            this.m = i;
            nm.F3(i, K1, null);
            l8fVar.E0(l8fVar.J1(101));
            return false;
        }
        return true;
    }

    public l61(Activity activity, int i, wa2 wa2Var, ule uleVar) {
        this.j = new ArrayList();
        this.k = new ArrayList();
        this.m = -4;
        this.a = activity;
        this.b = i;
        this.d = null;
        this.e = wa2Var;
        this.c = uleVar;
    }
}
