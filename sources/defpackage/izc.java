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
public final class izc extends t99 {
    public xmc E;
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

    public izc(WallpapersListActivity wallpapersListActivity, Context context) {
        this.F = wallpapersListActivity;
        this.c = context;
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        if (xa9Var.f != 2) {
            return true;
        }
        return false;
    }

    public final void E(String str, boolean z) {
        int i;
        if (str != null && this.n != null) {
            str = ow6.o(this.n, " ", str, new StringBuilder("#color"));
        }
        xmc xmcVar = this.E;
        if (xmcVar != null) {
            hm.r(xmcVar);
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
                xmc xmcVar2 = new xmc(this, str, (byte) 29);
                this.E = xmcVar2;
                hm.d3(xmcVar2, 500L);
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
        ye7 t1 = ye7.t1(i);
        i2 = ((e) wallpapersListActivity).currentAccount;
        TLObject d2 = t1.d2(ye7.t1(i2).q3);
        if (!(d2 instanceof TLRPC.User)) {
            if (z && !this.x) {
                this.x = true;
                TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                i7 = ((e) wallpapersListActivity).currentAccount;
                tL_contacts_resolveUsername.username = ye7.t1(i7).q3;
                i8 = ((e) wallpapersListActivity).currentAccount;
                ConnectionsManager.getInstance(i8).sendRequest(tL_contacts_resolveUsername, new qs9(this, (byte) 26));
                return;
            }
            return;
        }
        TLRPC.TL_messages_getInlineBotResults tL_messages_getInlineBotResults = new TLRPC.TL_messages_getInlineBotResults();
        tL_messages_getInlineBotResults.query = b10.i("#wallpaper ", str);
        i3 = ((e) wallpapersListActivity).currentAccount;
        tL_messages_getInlineBotResults.bot = ye7.t1(i3).r1((TLRPC.User) d2);
        tL_messages_getInlineBotResults.offset = str2;
        tL_messages_getInlineBotResults.peer = new TLRPC.TL_inputPeerEmpty();
        int i11 = this.w + 1;
        this.w = i11;
        i4 = ((e) wallpapersListActivity).currentAccount;
        this.s = ConnectionsManager.getInstance(i4).sendRequest(tL_messages_getInlineBotResults, new c32(this, i11, (byte) 10));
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
    public final void t(xa9 xa9Var, int i) {
        boolean z;
        Object obj;
        int i2 = xa9Var.f;
        View view = xa9Var.a;
        if (i2 != 0) {
            if (i2 == 2) {
                ((h75) view).setText(nd6.M0(2131745511, null));
                return;
            }
            return;
        }
        jyc jycVar = (jyc) view;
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
        jycVar.d(b, z, z2);
        for (int i4 = 0; i4 < wallpapersListActivity.O; i4++) {
            int i5 = i3 + i4;
            if (i5 < arrayList.size()) {
                obj = arrayList.get(i5);
            } else {
                obj = null;
            }
            jycVar.e(obj, wallpapersListActivity.r ? 1 : 0, i4, "");
        }
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        FrameLayout m32Var;
        Context context = this.c;
        if (i != 0) {
            m32Var = null;
            if (i != 1) {
                if (i == 2) {
                    m32Var = new h75(context, null);
                }
            } else {
                ?? srbVar = new srb(context, null, (byte) 14);
                srbVar.setItemAnimator(null);
                srbVar.setLayoutAnimation(null);
                zs zsVar = new zs((byte) 20);
                srbVar.setPadding(hm.L(7.0f), 0, hm.L(7.0f), 0);
                srbVar.setClipToPadding(false);
                zsVar.i1(0);
                srbVar.setLayoutManager(zsVar);
                srbVar.setAdapter(new ny0(this, (byte) 12));
                srbVar.setOnItemClickListener(new wyc(this, (byte) 1));
                m32Var = srbVar;
            }
        } else {
            m32Var = new m32(this, context, (byte) 2);
            m32Var.setTag(-33024);
        }
        if (i == 1) {
            m32Var.setLayoutParams(new ja9(-1, hm.L(60.0f)));
        } else {
            m32Var.setLayoutParams(new ja9(-1, -2));
        }
        return new xa9(m32Var);
    }
}
