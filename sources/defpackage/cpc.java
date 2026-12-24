package defpackage;

import android.app.Activity;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_fragment;
public final class cpc {
    public final Activity a;
    public final int b;
    public final cv4 c;
    public final String d;
    public final TL_fragment.TL_collectibleInfo e;
    public final k0c f;
    public final ArrayList g = new ArrayList();
    public final ArrayList h = new ArrayList();
    public final ArrayList i = new ArrayList();
    public final long j;
    public final TLRPC.User k;
    public boolean l;
    public yoc m;
    public pfc n;
    public j41 o;
    public boolean p;

    public cpc(Activity activity, int i, cv4 cv4Var, String str, TL_fragment.TL_collectibleInfo tL_collectibleInfo, k0c k0cVar) {
        long n;
        ArrayList arrayList;
        this.a = activity;
        this.b = i;
        this.c = cv4Var;
        this.d = str;
        this.e = tL_collectibleInfo;
        this.f = k0cVar;
        TLRPC.Peer peer = tL_collectibleInfo.assigned_to;
        if (peer == null) {
            n = 0;
        } else {
            n = qi3.n(peer);
        }
        this.j = n;
        pk7 u1 = pk7.u1(i);
        ArrayList arrayList2 = u1.y;
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            TLRPC.Dialog dialog = (TLRPC.Dialog) obj;
            if (qi3.y(dialog.id)) {
                b(u1.M0(Long.valueOf(-dialog.id)));
            }
        }
        long j = this.j;
        int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i3 < 0) {
            TLRPC.Chat M0 = u1.M0(Long.valueOf(-j));
            if (M0 != null && !this.g.contains(M0) && !this.h.contains(M0)) {
                if (bf2.V(M0)) {
                    arrayList = this.g;
                } else {
                    arrayList = this.h;
                }
                arrayList.add(0, M0);
            }
        } else if (i3 > 0 && j != znc.h(i).e()) {
            TLRPC.User Z1 = u1.Z1(Long.valueOf(this.j));
            if (Z1 != null && Z1.bot) {
                this.i.add(Z1);
            } else {
                this.k = Z1;
            }
        }
    }

    public final void a(zoc zocVar) {
        boolean z;
        ArrayList arrayList = zocVar.c;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            b(pk7.u1(this.b).M0(Long.valueOf(((TLRPC.Chat) obj).id)));
        }
        ArrayList arrayList2 = zocVar.b;
        int size2 = arrayList2.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            TLRPC.User user = (TLRPC.User) obj2;
            ArrayList arrayList3 = this.i;
            int size3 = arrayList3.size();
            boolean z2 = false;
            int i3 = 0;
            while (i3 < size3) {
                Object obj3 = arrayList3.get(i3);
                i3++;
                if (((TLRPC.User) obj3).id == user.id) {
                    z = true;
                } else {
                    z = false;
                }
                z2 |= z;
            }
            if (!z2) {
                arrayList3.add(user);
            }
        }
    }

    public final void b(TLRPC.Chat chat) {
        ArrayList arrayList;
        if (chat != null && bf2.T(chat) && !bf2.r0(chat) && bf2.t0(chat) && !bf2.p0(chat)) {
            if (chat.creator || chat.admin_rights != null) {
                if (bf2.V(chat)) {
                    arrayList = this.g;
                } else {
                    arrayList = this.h;
                }
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    if (((TLRPC.Chat) obj).id == chat.id) {
                        return;
                    }
                }
                arrayList.add(chat);
            }
        }
    }
}
