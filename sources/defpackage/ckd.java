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
import org.telegram.tlgen.TLMethod_contacts_resolveUsername;
import org.telegram.tlgen.TLMethod_messages_getInlineBotResults;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.WallpapersListActivity;
public final class ckd extends to9 {
    public a9d H;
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

    public ckd(WallpapersListActivity wallpapersListActivity, Context context) {
        this.I = wallpapersListActivity;
        this.c = context;
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        if (vp9Var.f != 2) {
            return true;
        }
        return false;
    }

    public final void E(String str, boolean z) {
        int i;
        if (str != null && this.n != null) {
            str = yz6.o(this.n, " ", str, new StringBuilder("#color"));
        }
        a9d a9dVar = this.H;
        if (a9dVar != null) {
            cn.r(a9dVar);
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
                a9d a9dVar2 = new a9d(this, str, (byte) 27);
                this.H = a9dVar2;
                cn.h3(a9dVar2, 500L);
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
        pq7 v1 = pq7.v1(i);
        i2 = ((e) wallpapersListActivity).currentAccount;
        TLObject f2 = v1.f2(pq7.v1(i2).v3);
        if (!(f2 instanceof TLRPC.User)) {
            if (z && !this.x) {
                this.x = true;
                TLMethod_contacts_resolveUsername tLMethod_contacts_resolveUsername = new TLMethod_contacts_resolveUsername();
                i7 = ((e) wallpapersListActivity).currentAccount;
                tLMethod_contacts_resolveUsername.username = pq7.v1(i7).v3;
                i8 = ((e) wallpapersListActivity).currentAccount;
                ConnectionsManager.getInstance(i8).sendRequest(tLMethod_contacts_resolveUsername, new aka(this, (byte) 27));
                return;
            }
            return;
        }
        TLMethod_messages_getInlineBotResults tLMethod_messages_getInlineBotResults = new TLMethod_messages_getInlineBotResults();
        tLMethod_messages_getInlineBotResults.query = y50.i("#wallpaper ", str);
        i3 = ((e) wallpapersListActivity).currentAccount;
        tLMethod_messages_getInlineBotResults.bot = pq7.v1(i3).t1((TLRPC.User) f2);
        tLMethod_messages_getInlineBotResults.offset = str2;
        tLMethod_messages_getInlineBotResults.peer = new TLRPC.TL_inputPeerEmpty();
        int i11 = this.w + 1;
        this.w = i11;
        i4 = ((e) wallpapersListActivity).currentAccount;
        this.s = ConnectionsManager.getInstance(i4).sendRequest(tLMethod_messages_getInlineBotResults, new n52(this, i11, (byte) 10));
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
    public final void t(vp9 vp9Var, int i) {
        boolean z;
        Object obj;
        int i2 = vp9Var.f;
        View view = vp9Var.a;
        if (i2 != 0) {
            if (i2 == 2) {
                ((vh5) view).setText(xo6.M0(2131745374, null));
                return;
            }
            return;
        }
        cjd cjdVar = (cjd) view;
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
        cjdVar.d(b, z, z2);
        for (int i4 = 0; i4 < wallpapersListActivity.R; i4++) {
            int i5 = i3 + i4;
            if (i5 < arrayList.size()) {
                obj = arrayList.get(i5);
            } else {
                obj = null;
            }
            cjdVar.e(obj, wallpapersListActivity.r ? 1 : 0, i4, "");
        }
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        FrameLayout x52Var;
        Context context = this.c;
        if (i != 0) {
            x52Var = null;
            if (i != 1) {
                if (i == 2) {
                    x52Var = new vh5(context, null);
                }
            } else {
                ?? b9cVar = new b9c(context, null, (byte) 14);
                b9cVar.setItemAnimator(null);
                b9cVar.setLayoutAnimation(null);
                au auVar = new au((byte) 20);
                b9cVar.setPadding(cn.M(7.0f), 0, cn.M(7.0f), 0);
                b9cVar.setClipToPadding(false);
                auVar.i1(0);
                b9cVar.setLayoutManager(auVar);
                b9cVar.setAdapter(new j01(this, (byte) 12));
                b9cVar.setOnItemClickListener(new gsc(this, (byte) 2));
                x52Var = b9cVar;
            }
        } else {
            x52Var = new x52(this, context, (byte) 2);
            x52Var.setTag(-33024);
        }
        if (i == 1) {
            x52Var.setLayoutParams(new hp9(-1, cn.M(60.0f)));
        } else {
            x52Var.setLayoutParams(new hp9(-1, -2));
        }
        return new vp9(x52Var);
    }
}
