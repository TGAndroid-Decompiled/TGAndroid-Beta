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
public final class ttf extends jf9 {
    public qkf H;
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

    public ttf(WallpapersListActivity wallpapersListActivity, Context context) {
        this.I = wallpapersListActivity;
        this.c = context;
    }

    @Override
    public final boolean D(kg9 kg9Var) {
        if (kg9Var.f != 2) {
            return true;
        }
        return false;
    }

    public final void E(String str, boolean z) {
        int i;
        if (str != null && this.n != null) {
            str = ss6.q(this.n, " ", str, new StringBuilder("#color"));
        }
        qkf qkfVar = this.H;
        if (qkfVar != null) {
            nm.r(qkfVar);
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
                qkf qkfVar2 = new qkf(this, str, (byte) 24);
                this.H = qkfVar2;
                nm.i3(qkfVar2, 500L);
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
        gj7 w1 = gj7.w1(i);
        i2 = ((e) wallpapersListActivity).currentAccount;
        TLObject g2 = w1.g2(gj7.w1(i2).v3);
        if (!(g2 instanceof qzc)) {
            if (z && !this.x) {
                this.x = true;
                ?? tLMethod = new TLMethod();
                i7 = ((e) wallpapersListActivity).currentAccount;
                tLMethod.username = gj7.w1(i7).v3;
                i8 = ((e) wallpapersListActivity).currentAccount;
                ConnectionsManager.getInstance(i8).sendRequest(tLMethod, new kpa(this, (byte) 25));
                return;
            }
            return;
        }
        ?? tLMethod2 = new TLMethod();
        tLMethod2.query = h50.i("#wallpaper ", str);
        i3 = ((e) wallpapersListActivity).currentAccount;
        tLMethod2.bot = gj7.w1(i3).u1((qzc) g2);
        tLMethod2.offset = str2;
        tLMethod2.peer = new TLObject();
        int i11 = this.w + 1;
        this.w = i11;
        i4 = ((e) wallpapersListActivity).currentAccount;
        this.s = ConnectionsManager.getInstance(i4).sendRequest(tLMethod2, new i32(this, i11, (byte) 10));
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
    public final void t(kg9 kg9Var, int i) {
        boolean z;
        Object obj;
        int i2 = kg9Var.f;
        View view = kg9Var.a;
        if (i2 != 0) {
            if (i2 == 2) {
                ((id5) view).setText(ki6.M0(2131745377, null));
                return;
            }
            return;
        }
        usf usfVar = (usf) view;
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
        usfVar.d(b, z, z2);
        for (int i4 = 0; i4 < wallpapersListActivity.R; i4++) {
            int i5 = i3 + i4;
            if (i5 < arrayList.size()) {
                obj = arrayList.get(i5);
            } else {
                obj = null;
            }
            usfVar.e(obj, wallpapersListActivity.r ? 1 : 0, i4, "");
        }
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        FrameLayout s32Var;
        Context context = this.c;
        if (i != 0) {
            s32Var = null;
            if (i != 1) {
                if (i == 2) {
                    s32Var = new id5(context, null);
                }
            } else {
                ?? qjeVar = new qje(context, null, (byte) 14);
                qjeVar.setItemAnimator(null);
                qjeVar.setLayoutAnimation(null);
                lt ltVar = new lt((byte) 20);
                qjeVar.setPadding(nm.M(7.0f), 0, nm.M(7.0f), 0);
                qjeVar.setClipToPadding(false);
                ltVar.i1(0);
                qjeVar.setLayoutManager(ltVar);
                qjeVar.setAdapter(new vc(this, (byte) 21));
                qjeVar.setOnItemClickListener(new d2f(this, (byte) 2));
                s32Var = qjeVar;
            }
        } else {
            s32Var = new s32(this, context, (byte) 2);
            s32Var.setTag(-33024);
        }
        if (i == 1) {
            s32Var.setLayoutParams(new wf9(-1, nm.M(60.0f)));
        } else {
            s32Var.setLayoutParams(new wf9(-1, -2));
        }
        return new kg9(s32Var);
    }
}
