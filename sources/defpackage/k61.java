package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.UsersSelectActivity;
public final class k61 {
    public final Context a;
    public final int b;
    public final wie c;
    public final e d;
    public final Runnable e;
    public int f;
    public int g;
    public boolean h;
    public boolean i;
    public final ArrayList j;
    public final ArrayList k;
    public vrb l;
    public int m;
    public boolean n;

    public k61(e eVar, Runnable runnable) {
        this.j = new ArrayList();
        this.k = new ArrayList();
        this.m = -4;
        this.a = eVar.getContext();
        this.b = eVar.getCurrentAccount();
        this.d = eVar;
        this.e = runnable;
        this.c = eVar.getResourceProvider();
    }

    public final void a(java.util.ArrayList r18, defpackage.o4f r19, boolean r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k61.a(java.util.ArrayList, o4f, boolean):void");
    }

    public final c2c b() {
        boolean z;
        boolean z2;
        boolean z3;
        ArrayList arrayList;
        c2c c2cVar = new c2c();
        int d = d();
        c2cVar.flags = d & (-49);
        boolean z4 = true;
        if ((d & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        c2cVar.existing_chats = z;
        if ((d & 2) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        c2cVar.new_chats = z2;
        if ((d & 4) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        c2cVar.contacts = z3;
        if ((d & 8) == 0) {
            z4 = false;
        }
        c2cVar.non_contacts = z4;
        boolean z5 = this.h;
        c2cVar.exclude_selected = z5;
        ArrayList arrayList2 = this.k;
        if (z5) {
            arrayList = arrayList2;
        } else {
            arrayList = this.j;
        }
        if (!arrayList.isEmpty()) {
            gj7 w1 = gj7.w1(b6f.w0);
            c2cVar.flags |= 16;
            for (int i = 0; i < arrayList.size(); i++) {
                Long l = (Long) arrayList.get(i);
                l.getClass();
                c2cVar.users.add(w1.u1(w1.b2(l)));
            }
        }
        if (!this.h) {
            gj7 w12 = gj7.w1(b6f.w0);
            c2cVar.flags |= 64;
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                Long l2 = (Long) arrayList2.get(i2);
                l2.getClass();
                c2cVar.exclude_users.add(w12.u1(w12.b2(l2)));
            }
        }
        return c2cVar;
    }

    public final vrb c() {
        boolean z;
        boolean z2;
        boolean z3;
        ArrayList arrayList;
        vrb vrbVar = new vrb();
        int d = d();
        vrbVar.flags = d & (-49);
        boolean z4 = true;
        if ((d & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        vrbVar.existing_chats = z;
        if ((d & 2) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        vrbVar.new_chats = z2;
        if ((d & 4) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        vrbVar.contacts = z3;
        if ((d & 8) == 0) {
            z4 = false;
        }
        vrbVar.non_contacts = z4;
        boolean z5 = this.h;
        vrbVar.exclude_selected = z5;
        ArrayList arrayList2 = this.k;
        if (z5) {
            arrayList = arrayList2;
        } else {
            arrayList = this.j;
        }
        if (!arrayList.isEmpty()) {
            gj7 w1 = gj7.w1(b6f.w0);
            vrbVar.flags |= 16;
            for (int i = 0; i < arrayList.size(); i++) {
                Long l = (Long) arrayList.get(i);
                l.getClass();
                w1.u1(w1.b2(l));
                vrbVar.users.add((Long) arrayList.get(i));
            }
        }
        if (!this.h) {
            gj7 w12 = gj7.w1(b6f.w0);
            vrbVar.flags |= 64;
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                Long l2 = (Long) arrayList2.get(i2);
                l2.getClass();
                w12.u1(w12.b2(l2));
                vrbVar.users.add((Long) arrayList2.get(i2));
            }
        }
        return vrbVar;
    }

    public final int d() {
        if (this.h) {
            return this.g;
        }
        return this.f;
    }

    public final g2c e() {
        boolean z;
        boolean z2;
        boolean z3;
        ArrayList arrayList;
        g2c g2cVar = new g2c();
        int d = d();
        g2cVar.flags = d & (-49);
        boolean z4 = true;
        if ((d & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        g2cVar.existing_chats = z;
        if ((d & 2) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        g2cVar.new_chats = z2;
        if ((d & 4) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        g2cVar.contacts = z3;
        if ((d & 8) == 0) {
            z4 = false;
        }
        g2cVar.non_contacts = z4;
        boolean z5 = this.h;
        g2cVar.exclude_selected = z5;
        if (z5) {
            arrayList = this.k;
        } else {
            arrayList = this.j;
        }
        if (!arrayList.isEmpty()) {
            gj7 w1 = gj7.w1(b6f.w0);
            g2cVar.flags |= 16;
            for (int i = 0; i < arrayList.size(); i++) {
                Long l = (Long) arrayList.get(i);
                l.getClass();
                g2cVar.users.add(w1.u1(w1.b2(l)));
            }
        }
        return g2cVar;
    }

    public final asb f() {
        boolean z;
        boolean z2;
        boolean z3;
        ArrayList arrayList;
        asb asbVar = new asb();
        int d = d();
        asbVar.flags = d & (-49);
        boolean z4 = true;
        if ((d & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        asbVar.existing_chats = z;
        if ((d & 2) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        asbVar.new_chats = z2;
        if ((d & 4) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        asbVar.contacts = z3;
        if ((d & 8) == 0) {
            z4 = false;
        }
        asbVar.non_contacts = z4;
        boolean z5 = this.h;
        asbVar.exclude_selected = z5;
        if (z5) {
            arrayList = this.k;
        } else {
            arrayList = this.j;
        }
        if (!arrayList.isEmpty()) {
            gj7 w1 = gj7.w1(b6f.w0);
            asbVar.flags |= 16;
            for (int i = 0; i < arrayList.size(); i++) {
                Long l = (Long) arrayList.get(i);
                l.getClass();
                w1.u1(w1.b2(l));
                asbVar.users.add((Long) arrayList.get(i));
            }
        }
        return asbVar;
    }

    public final boolean g() {
        ArrayList arrayList;
        vrb vrbVar = this.l;
        if (vrbVar != null && vrbVar.exclude_selected == this.h && (vrbVar.flags & (-49)) == d()) {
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

    public final boolean h(d3f d3fVar) {
        boolean z;
        ArrayList arrayList;
        boolean z2;
        boolean z3;
        int i;
        int i2;
        int i3 = d3fVar.d;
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
                } else if (d3fVar.a != 11) {
                    return false;
                } else {
                    boolean z4 = d3fVar.x;
                    String E1 = gj7.w1(this.b).E1(d3fVar.y, false);
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, this.a);
                    if (!z4) {
                        i = 2131752629;
                    } else {
                        i = 2131752627;
                    }
                    String M0 = ki6.M0(i, null);
                    ze zeVar = alertDialog$Builder.a;
                    zeVar.V = M0;
                    if (!z4) {
                        i2 = 2131752630;
                    } else {
                        i2 = 2131752628;
                    }
                    zeVar.X = ki6.a0(null, null, i2, E1);
                    alertDialog$Builder.j(ki6.M0(2131745885, null), new ii(this, z4, d3fVar, (byte) 1));
                    alertDialog$Builder.g(ki6.M0(2131752532, null), null);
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
        usersSelectActivity.n = new j61(this, z, (byte) 0);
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

    public final void i(vrb vrbVar) {
        this.i = true;
        this.l = vrbVar;
        ArrayList arrayList = this.j;
        ArrayList arrayList2 = this.k;
        if (vrbVar == null) {
            this.h = true;
            this.g = 0;
            this.f = 0;
            arrayList.clear();
            arrayList2.clear();
            return;
        }
        boolean z = vrbVar.exclude_selected;
        this.h = z;
        if (z) {
            this.f = 0;
            this.g = vrbVar.flags & (-49);
            arrayList.clear();
            arrayList2.clear();
            arrayList2.addAll(this.l.users);
            return;
        }
        this.f = vrbVar.flags & (-49);
        this.g = 0;
        arrayList.clear();
        arrayList2.clear();
        arrayList.addAll(this.l.users);
        arrayList2.addAll(this.l.exclude_users);
    }

    public final void j(asb asbVar) {
        vrb vrbVar;
        this.i = false;
        if (asbVar != null) {
            vrbVar = new vrb();
            this.l = vrbVar;
            vrbVar.flags = asbVar.flags;
            vrbVar.existing_chats = asbVar.existing_chats;
            vrbVar.new_chats = asbVar.new_chats;
            vrbVar.contacts = asbVar.contacts;
            vrbVar.non_contacts = asbVar.non_contacts;
            vrbVar.exclude_selected = asbVar.exclude_selected;
            vrbVar.users = asbVar.users;
        } else {
            vrbVar = null;
            this.l = null;
        }
        ArrayList arrayList = this.j;
        ArrayList arrayList2 = this.k;
        if (vrbVar == null) {
            this.h = true;
            this.g = 0;
            this.f = 0;
            arrayList.clear();
            arrayList2.clear();
            return;
        }
        boolean z = vrbVar.exclude_selected;
        this.h = z;
        if (z) {
            this.f = 0;
            this.g = vrbVar.flags & (-49);
            arrayList.clear();
            arrayList2.clear();
            arrayList2.addAll(this.l.users);
            return;
        }
        this.f = vrbVar.flags & (-49);
        this.g = 0;
        arrayList.clear();
        arrayList2.clear();
        arrayList.addAll(this.l.users);
        arrayList2.addAll(this.l.exclude_users);
    }

    public final boolean k(t4f t4fVar) {
        if (!this.h && this.j.isEmpty() && this.f == 0) {
            oy0.APP_ERROR.a();
            View K1 = t4fVar.K1(101);
            int i = -this.m;
            this.m = i;
            nm.F3(i, K1, null);
            t4fVar.E0(t4fVar.J1(101));
            return false;
        }
        return true;
    }

    public k61(Activity activity, int i, va2 va2Var, wie wieVar) {
        this.j = new ArrayList();
        this.k = new ArrayList();
        this.m = -4;
        this.a = activity;
        this.b = i;
        this.d = null;
        this.e = va2Var;
        this.c = wieVar;
    }
}
