package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.WallpapersListActivity;
public final class j5d extends gf9 {
    public gwc E;
    public final WallpapersListActivity F;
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

    public j5d(WallpapersListActivity wallpapersListActivity, Context context) {
        this.F = wallpapersListActivity;
        this.c = context;
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        if (ig9Var.f != 2) {
            return true;
        }
        return false;
    }

    public final void E(String str, boolean z) {
        int i;
        if (str != null && this.n != null) {
            str = j07.o(this.n, " ", str, new StringBuilder("#color"));
        }
        gwc gwcVar = this.E;
        if (gwcVar != null) {
            bm.r(gwcVar);
            this.E = null;
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        HashMap hashMap = this.e;
        ArrayList arrayList = this.d;
        WallpapersListActivity wallpapersListActivity = this.F;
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
            wallpapersListActivity.L.c();
        } else {
            wallpapersListActivity.L.b();
            if (z) {
                arrayList.clear();
                hashMap.clear();
                this.f = true;
                F(str, "", true);
                this.h = str;
                f();
            } else {
                gwc gwcVar2 = new gwc(this, str, (byte) 24);
                this.E = gwcVar2;
                bm.g3(gwcVar2, 500L);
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
        WallpapersListActivity wallpapersListActivity = this.F;
        if (i10 != 0) {
            i9 = ((e) wallpapersListActivity).currentAccount;
            ConnectionsManager.getInstance(i9).cancelRequest(this.s, true);
            this.s = 0;
        }
        this.y = str;
        i = ((e) wallpapersListActivity).currentAccount;
        xi7 s1 = xi7.s1(i);
        i2 = ((e) wallpapersListActivity).currentAccount;
        TLObject c2 = s1.c2(xi7.s1(i2).s3);
        if (!(c2 instanceof TLRPC.User)) {
            if (z && !this.x) {
                this.x = true;
                TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                i7 = ((e) wallpapersListActivity).currentAccount;
                tL_contacts_resolveUsername.username = xi7.s1(i7).s3;
                i8 = ((e) wallpapersListActivity).currentAccount;
                ConnectionsManager.getInstance(i8).sendRequest(tL_contacts_resolveUsername, new uu9(this, (byte) 27));
                return;
            }
            return;
        }
        TLRPC.TL_messages_getInlineBotResults tL_messages_getInlineBotResults = new TLRPC.TL_messages_getInlineBotResults();
        tL_messages_getInlineBotResults.query = k10.i("#wallpaper ", str);
        i3 = ((e) wallpapersListActivity).currentAccount;
        tL_messages_getInlineBotResults.bot = xi7.s1(i3).q1((TLRPC.User) c2);
        tL_messages_getInlineBotResults.offset = str2;
        tL_messages_getInlineBotResults.peer = new TLRPC.TL_inputPeerEmpty();
        int i11 = this.w + 1;
        this.w = i11;
        i4 = ((e) wallpapersListActivity).currentAccount;
        this.s = ConnectionsManager.getInstance(i4).sendRequest(tL_messages_getInlineBotResults, new s32(this, i11, (byte) 10));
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
        return (int) Math.ceil(this.d.size() / this.F.O);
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
    public final void t(ig9 ig9Var, int i) {
        boolean z;
        Object obj;
        int i2 = ig9Var.f;
        View view = ig9Var.a;
        if (i2 != 0) {
            if (i2 == 2) {
                ((bb5) view).setText(kh6.M0(2131745479, null));
                return;
            }
            return;
        }
        i4d i4dVar = (i4d) view;
        WallpapersListActivity wallpapersListActivity = this.F;
        int i3 = i * wallpapersListActivity.O;
        ArrayList arrayList = this.d;
        int ceil = (int) Math.ceil(arrayList.size() / wallpapersListActivity.O);
        byte b = wallpapersListActivity.O;
        boolean z2 = true;
        if (i3 == 0) {
            z = true;
        } else {
            z = false;
        }
        if (i3 / b != ceil - 1) {
            z2 = false;
        }
        i4dVar.d(b, z, z2);
        for (int i4 = 0; i4 < wallpapersListActivity.O; i4++) {
            int i5 = i3 + i4;
            if (i5 < arrayList.size()) {
                obj = arrayList.get(i5);
            } else {
                obj = null;
            }
            i4dVar.e(obj, wallpapersListActivity.r ? 1 : 0, i4, "");
        }
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        FrameLayout c42Var;
        Context context = this.c;
        if (i != 0) {
            c42Var = null;
            if (i != 1) {
                if (i == 2) {
                    c42Var = new bb5(context, null);
                }
            } else {
                ?? dxbVar = new dxb(context, null, (byte) 14);
                dxbVar.setItemAnimator(null);
                dxbVar.setLayoutAnimation(null);
                xs xsVar = new xs((byte) 20);
                dxbVar.setPadding(bm.M(7.0f), 0, bm.M(7.0f), 0);
                dxbVar.setClipToPadding(false);
                xsVar.i1(0);
                dxbVar.setLayoutManager(xsVar);
                dxbVar.setAdapter(new wy0(this, (byte) 13));
                dxbVar.setOnItemClickListener(new z4d(this, (byte) 1));
                c42Var = dxbVar;
            }
        } else {
            c42Var = new c42(this, context, (byte) 2);
            c42Var.setTag(-33024);
        }
        if (i == 1) {
            c42Var.setLayoutParams(new uf9(-1, bm.M(60.0f)));
        } else {
            c42Var.setLayoutParams(new uf9(-1, -2));
        }
        return new ig9(c42Var);
    }
}
