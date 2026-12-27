package defpackage;

import android.app.Activity;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_fragment;
public final class rge {
    public final Activity a;
    public final int b;
    public final wz4 c;
    public final String d;
    public final TL_fragment.TL_collectibleInfo e;
    public final krd f;
    public final ArrayList g = new ArrayList();
    public final ArrayList h = new ArrayList();
    public final ArrayList i = new ArrayList();
    public final long j;
    public final TLRPC.User k;
    public boolean l;
    public kge m;
    public rud n;
    public x51 o;
    public boolean p;

    public rge(Activity activity, int i, wz4 wz4Var, String str, TL_fragment.TL_collectibleInfo tL_collectibleInfo, krd krdVar) {
        long n;
        ArrayList arrayList;
        this.a = activity;
        this.b = i;
        this.c = wz4Var;
        this.d = str;
        this.e = tL_collectibleInfo;
        this.f = krdVar;
        TLRPC.Peer peer = tL_collectibleInfo.assigned_to;
        if (peer == null) {
            n = 0;
        } else {
            n = dm3.n(peer);
        }
        this.j = n;
        kq7 w1 = kq7.w1(i);
        ArrayList arrayList2 = w1.y;
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            TLRPC.Dialog dialog = (TLRPC.Dialog) obj;
            if (dm3.y(dialog.id)) {
                b(w1.O0(Long.valueOf(-dialog.id)));
            }
        }
        long j = this.j;
        int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i3 < 0) {
            TLRPC.Chat O0 = w1.O0(Long.valueOf(-j));
            if (O0 != null && !this.g.contains(O0) && !this.h.contains(O0)) {
                if (yg2.V(O0)) {
                    arrayList = this.g;
                } else {
                    arrayList = this.h;
                }
                arrayList.add(0, O0);
            }
        } else if (i3 > 0 && j != mfe.h(i).e()) {
            TLRPC.User b2 = w1.b2(Long.valueOf(this.j));
            if (b2 != null && b2.bot) {
                this.i.add(b2);
            } else {
                this.k = b2;
            }
        }
    }

    public final void a(oge ogeVar) {
        boolean z;
        ArrayList arrayList = ogeVar.c;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            b(kq7.w1(this.b).O0(Long.valueOf(((TLRPC.Chat) obj).id)));
        }
        ArrayList arrayList2 = ogeVar.b;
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
        if (chat != null && yg2.T(chat) && !yg2.r0(chat) && yg2.t0(chat) && !yg2.p0(chat)) {
            if (chat.creator || chat.admin_rights != null) {
                if (yg2.V(chat)) {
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
