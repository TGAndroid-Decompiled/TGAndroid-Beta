package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.WallpapersListActivity;
public final class i5g extends qb9 {
    public d5g H;
    public final WallpapersListActivity I;
    public final Context c;
    public final ArrayList d = new ArrayList();
    public final HashMap e = new HashMap();
    public boolean f = true;
    public String h;
    public String n;
    public String r;
    public int s;
    public int w;
    public boolean x;
    public String y;

    public i5g(WallpapersListActivity wallpapersListActivity, Context context) {
        this.I = wallpapersListActivity;
        this.c = context;
    }

    @Override
    public final boolean D(rc9 rc9Var) {
        if (rc9Var.f != 2) {
            return true;
        }
        return false;
    }

    public final void E(String str, boolean z) {
        int i;
        if (str != null && this.n != null) {
            str = zo6.q(this.n, " ", str, new StringBuilder("#color"));
        }
        d5g d5gVar = this.H;
        if (d5gVar != null) {
            pm.r(d5gVar);
            this.H = null;
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        HashMap hashMap = this.e;
        ArrayList arrayList = this.d;
        WallpapersListActivity wallpapersListActivity = this.I;
        if (isEmpty) {
            arrayList.clear();
            hashMap.clear();
            this.f = true;
            this.h = null;
            if (this.s != 0) {
                i = ((e) wallpapersListActivity).currentAccount;
                ConnectionsManager.getInstance(i).cancelRequest(this.s, true);
                this.s = 0;
            }
            wallpapersListActivity.O.c();
        } else {
            wallpapersListActivity.O.b();
            if (z) {
                arrayList.clear();
                hashMap.clear();
                this.f = true;
                F(str, "", true);
                this.h = str;
                f();
            } else {
                d5g d5gVar2 = new d5g(this, str, (byte) 1);
                this.H = d5gVar2;
                pm.i3(d5gVar2, 500L);
            }
        }
        f();
    }

    public final void F(String str, String str2, boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10 = this.s;
        WallpapersListActivity wallpapersListActivity = this.I;
        if (i10 != 0) {
            i9 = ((e) wallpapersListActivity).currentAccount;
            ConnectionsManager.getInstance(i9).cancelRequest(this.s, true);
            this.s = 0;
        }
        this.y = str;
        i = ((e) wallpapersListActivity).currentAccount;
        gg7 w1 = gg7.w1(i);
        i2 = ((e) wallpapersListActivity).currentAccount;
        TLObject g2 = w1.g2(gg7.w1(i2).v3);
        if (!(g2 instanceof s8d)) {
            if (z && !this.x) {
                this.x = true;
                ?? tLMethod = new TLMethod();
                i7 = ((e) wallpapersListActivity).currentAccount;
                tLMethod.username = gg7.w1(i7).v3;
                i8 = ((e) wallpapersListActivity).currentAccount;
                ConnectionsManager.getInstance(i8).sendRequest(tLMethod, new oka(this, (byte) 25));
                return;
            }
            return;
        }
        ?? tLMethod2 = new TLMethod();
        tLMethod2.query = c50.i("#wallpaper ", str);
        i3 = ((e) wallpapersListActivity).currentAccount;
        tLMethod2.bot = gg7.w1(i3).u1((s8d) g2);
        tLMethod2.offset = str2;
        tLMethod2.peer = new TLObject();
        int i11 = this.w + 1;
        this.w = i11;
        i4 = ((e) wallpapersListActivity).currentAccount;
        this.s = ConnectionsManager.getInstance(i4).sendRequest(tLMethod2, new f22(this, i11, (byte) 10));
        i5 = ((e) wallpapersListActivity).currentAccount;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i5);
        int i12 = this.s;
        i6 = ((e) wallpapersListActivity).classGuid;
        connectionsManager.bindRequestToGuid(i12, i6);
    }

    @Override
    public final int b() {
        if (TextUtils.isEmpty(this.h)) {
            return 2;
        }
        return (int) Math.ceil(this.d.size() / this.I.R);
    }

    @Override
    public final int d(int i) {
        if (TextUtils.isEmpty(this.h)) {
            if (i == 0) {
                return 2;
            }
            return 1;
        }
        return 0;
    }

    @Override
    public final void t(rc9 rc9Var, int i) {
        boolean z;
        Object obj;
        int i2 = rc9Var.f;
        View view = rc9Var.a;
        if (i2 != 0) {
            if (i2 == 2) {
                ((qa5) view).setText(rf6.M0(2131745344, null));
                return;
            }
            return;
        }
        i4g i4gVar = (i4g) view;
        WallpapersListActivity wallpapersListActivity = this.I;
        int i3 = i * wallpapersListActivity.R;
        ArrayList arrayList = this.d;
        int ceil = (int) Math.ceil(arrayList.size() / wallpapersListActivity.R);
        byte b = wallpapersListActivity.R;
        boolean z2 = true;
        if (i3 == 0) {
            z = true;
        } else {
            z = false;
        }
        if (i3 / b != ceil - 1) {
            z2 = false;
        }
        i4gVar.d(b, z, z2);
        for (int i4 = 0; i4 < wallpapersListActivity.R; i4++) {
            int i5 = i3 + i4;
            if (i5 < arrayList.size()) {
                obj = arrayList.get(i5);
            } else {
                obj = null;
            }
            i4gVar.e(obj, wallpapersListActivity.r ? 1 : 0, i4, "");
        }
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        FrameLayout p22Var;
        Context context = this.c;
        if (i != 0) {
            p22Var = null;
            if (i != 1) {
                if (i == 2) {
                    p22Var = new qa5(context, null);
                }
            } else {
                ?? pveVar = new pve(context, null, (byte) 14);
                pveVar.setItemAnimator(null);
                pveVar.setLayoutAnimation(null);
                nt ntVar = new nt((byte) 20);
                pveVar.setPadding(pm.M(7.0f), 0, pm.M(7.0f), 0);
                pveVar.setClipToPadding(false);
                ntVar.i1(0);
                pveVar.setLayoutManager(ntVar);
                pveVar.setAdapter(new xc(this, (byte) 24));
                pveVar.setOnItemClickListener(new bef(this, (byte) 2));
                p22Var = pveVar;
            }
        } else {
            p22Var = new p22(this, context, (byte) 2);
            p22Var.setTag(-33024);
        }
        if (i == 1) {
            p22Var.setLayoutParams(new dc9(-1, pm.M(60.0f)));
        } else {
            p22Var.setLayoutParams(new dc9(-1, -2));
        }
        return new rc9(p22Var);
    }
}
