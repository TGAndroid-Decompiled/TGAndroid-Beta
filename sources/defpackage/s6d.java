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
public final class s6d extends zf9 {
    public qxc E;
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

    public s6d(WallpapersListActivity wallpapersListActivity, Context context) {
        this.F = wallpapersListActivity;
        this.c = context;
    }

    @Override
    public final boolean D(bh9 bh9Var) {
        if (bh9Var.f != 2) {
            return true;
        }
        return false;
    }

    public final void E(String str, boolean z) {
        int i;
        if (str != null && this.n != null) {
            str = a37.o(this.n, " ", str, new StringBuilder("#color"));
        }
        qxc qxcVar = this.E;
        if (qxcVar != null) {
            bm.r(qxcVar);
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
                qxc qxcVar2 = new qxc(this, str, (byte) 24);
                this.E = qxcVar2;
                bm.g3(qxcVar2, 500L);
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
        ij7 s1 = ij7.s1(i);
        i2 = ((e) wallpapersListActivity).currentAccount;
        TLObject c2 = s1.c2(ij7.s1(i2).s3);
        if (!(c2 instanceof TLRPC.User)) {
            if (z && !this.x) {
                this.x = true;
                TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                i7 = ((e) wallpapersListActivity).currentAccount;
                tL_contacts_resolveUsername.username = ij7.s1(i7).s3;
                i8 = ((e) wallpapersListActivity).currentAccount;
                ConnectionsManager.getInstance(i8).sendRequest(tL_contacts_resolveUsername, new rv9(this, (byte) 27));
                return;
            }
            return;
        }
        TLRPC.TL_messages_getInlineBotResults tL_messages_getInlineBotResults = new TLRPC.TL_messages_getInlineBotResults();
        tL_messages_getInlineBotResults.query = o40.j("#wallpaper ", str);
        i3 = ((e) wallpapersListActivity).currentAccount;
        tL_messages_getInlineBotResults.bot = ij7.s1(i3).q1((TLRPC.User) c2);
        tL_messages_getInlineBotResults.offset = str2;
        tL_messages_getInlineBotResults.peer = new TLRPC.TL_inputPeerEmpty();
        int i11 = this.w + 1;
        this.w = i11;
        i4 = ((e) wallpapersListActivity).currentAccount;
        this.s = ConnectionsManager.getInstance(i4).sendRequest(tL_messages_getInlineBotResults, new o32(this, i11, (byte) 10));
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
    public final void t(bh9 bh9Var, int i) {
        boolean z;
        Object obj;
        int i2 = bh9Var.f;
        View view = bh9Var.a;
        if (i2 != 0) {
            if (i2 == 2) {
                ((sb5) view).setText(fi6.M0(2131745455, null));
                return;
            }
            return;
        }
        r5d r5dVar = (r5d) view;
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
        r5dVar.d(b, z, z2);
        for (int i4 = 0; i4 < wallpapersListActivity.O; i4++) {
            int i5 = i3 + i4;
            if (i5 < arrayList.size()) {
                obj = arrayList.get(i5);
            } else {
                obj = null;
            }
            r5dVar.e(obj, wallpapersListActivity.r ? 1 : 0, i4, "");
        }
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        FrameLayout y32Var;
        Context context = this.c;
        if (i != 0) {
            y32Var = null;
            if (i != 1) {
                if (i == 2) {
                    y32Var = new sb5(context, null);
                }
            } else {
                ?? lybVar = new lyb(context, null, (byte) 14);
                lybVar.setItemAnimator(null);
                lybVar.setLayoutAnimation(null);
                ys ysVar = new ys((byte) 20);
                lybVar.setPadding(bm.M(7.0f), 0, bm.M(7.0f), 0);
                lybVar.setClipToPadding(false);
                ysVar.i1(0);
                lybVar.setLayoutManager(ysVar);
                lybVar.setAdapter(new wy0(this, (byte) 12));
                lybVar.setOnItemClickListener(new i6d(this, (byte) 1));
                y32Var = lybVar;
            }
        } else {
            y32Var = new y32(this, context, (byte) 2);
            y32Var.setTag(-33024);
        }
        if (i == 1) {
            y32Var.setLayoutParams(new ng9(-1, bm.M(60.0f)));
        } else {
            y32Var.setLayoutParams(new ng9(-1, -2));
        }
        return new bh9(y32Var);
    }
}
