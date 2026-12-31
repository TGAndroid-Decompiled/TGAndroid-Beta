package defpackage;

import android.os.SystemClock;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class q75 {
    public String e;
    public boolean g;
    public boolean h;
    public boolean i;
    public boolean j;
    public boolean k;
    public long l;
    public String m;
    public final c o;
    public final ArrayList a = new ArrayList();
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public String f = "";
    public int n = -1;

    public q75(c cVar) {
        this.o = cVar;
        this.e = cVar.A();
    }

    public final void a() {
        if (this.n >= 0) {
            ConnectionsManager.getInstance(this.o.a).cancelRequest(this.n, true);
            this.n = -1;
        }
        if (this.j) {
            this.g = false;
            this.h = false;
        }
        this.j = false;
        this.i = false;
        this.k = false;
    }

    public final void b() {
        a();
        this.a.clear();
        this.b.clear();
        this.c.clear();
        this.f = "";
        this.g = false;
        this.h = false;
        this.m = null;
        h();
    }

    public final boolean c(String str) {
        if (!TextUtils.isEmpty(str)) {
            ArrayList arrayList = this.a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                if (c.b(((wud) obj).address, str)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void d() {
        if (this.j) {
            this.k = true;
            return;
        }
        a();
        g(true);
    }

    public final boolean e(String str) {
        wud wudVar;
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
            if (!wallettransaction.failed && (wudVar = wallettransaction.nft) != null && c.b(wudVar.address, str)) {
                return true;
            }
        }
        return false;
    }

    public final void f() {
        if (!this.i && !this.g) {
            g(!this.h);
        }
    }

    public final void g(final boolean z) {
        String str;
        int i;
        if (TextUtils.isEmpty(this.e)) {
            return;
        }
        ?? tLMethod = new TLMethod();
        if (z) {
            str = "";
        } else {
            str = this.f;
        }
        tLMethod.offset = str;
        if (TextUtils.isEmpty(str)) {
            i = 5;
        } else {
            i = 20;
        }
        tLMethod.limit = i;
        this.i = true;
        this.j = z;
        this.m = null;
        h();
        final long elapsedRealtime = SystemClock.elapsedRealtime();
        this.n = ConnectionsManager.getInstance(this.o.a).sendRequestTyped(tLMethod, new mc((byte) 0), new rjf() {
            @Override
            public final void a(Object obj, Object obj2) {
                String str2;
                xud xudVar = (xud) obj;
                jxb jxbVar = (jxb) obj2;
                q75 q75Var = q75.this;
                ArrayList arrayList = q75Var.b;
                ArrayList arrayList2 = q75Var.c;
                q75Var.n = -1;
                q75Var.j = false;
                q75Var.i = false;
                boolean z2 = z;
                if (xudVar != null) {
                    if (z2) {
                        arrayList.clear();
                        q75Var.l = elapsedRealtime;
                    }
                    ArrayList<wud> arrayList3 = xudVar.items;
                    int size = arrayList3.size();
                    int i2 = 0;
                    while (i2 < size) {
                        wud wudVar = arrayList3.get(i2);
                        i2++;
                        wud wudVar2 = wudVar;
                        int i3 = 0;
                        while (true) {
                            if (i3 < arrayList.size()) {
                                if (c.b(((wud) arrayList.get(i3)).address, wudVar2.address)) {
                                    arrayList.set(i3, wudVar2);
                                    break;
                                }
                                i3++;
                            } else {
                                arrayList.add(wudVar2);
                                break;
                            }
                        }
                    }
                    String str3 = xudVar.next_offset;
                    q75Var.f = str3;
                    boolean isEmpty = TextUtils.isEmpty(str3);
                    q75Var.g = isEmpty;
                    q75Var.h = true;
                    if (isEmpty) {
                        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
                            TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) arrayList2.get(size2);
                            if (!wallettransaction.pending && !wallettransaction.failed) {
                                String str4 = wallettransaction.nft.address;
                                int size3 = arrayList.size();
                                int i4 = 0;
                                while (true) {
                                    if (i4 < size3) {
                                        Object obj3 = arrayList.get(i4);
                                        i4++;
                                        if (c.b(((wud) obj3).address, str4)) {
                                            break;
                                        }
                                    } else {
                                        arrayList2.remove(size2);
                                        break;
                                    }
                                }
                            }
                        }
                    }
                    q75Var.k();
                } else {
                    if (z2) {
                        q75Var.g = false;
                        q75Var.h = false;
                    }
                    if (jxbVar == null) {
                        str2 = "Could not load collectibles";
                    } else {
                        str2 = jxbVar.text;
                    }
                    q75Var.m = str2;
                }
                if (q75Var.k) {
                    q75Var.k = false;
                    q75Var.d();
                    if (q75Var.i) {
                        return;
                    }
                }
                q75Var.h();
            }
        });
    }

    public final void h() {
        ArrayList arrayList = new ArrayList(this.d);
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Runnable) obj).run();
        }
    }

    public final void i(TL_wallet.walletTransaction wallettransaction) {
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (((TL_wallet.walletTransaction) obj) == wallettransaction) {
                if (wallettransaction.failed) {
                    String str = wallettransaction.nft.address;
                    ArrayList arrayList2 = this.b;
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (true) {
                        if (i2 < size2) {
                            Object obj2 = arrayList2.get(i2);
                            i2++;
                            if (c.b(((wud) obj2).address, str)) {
                                break;
                            }
                        } else {
                            arrayList2.add(0, wallettransaction.nft);
                            break;
                        }
                    }
                }
                k();
                h();
                return;
            }
        }
    }

    public final void j(nxc nxcVar) {
        if (nxcVar != null && !TextUtils.isEmpty(nxcVar.slug)) {
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            boolean z = false;
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                wud wudVar = (wud) obj;
                fwc fwcVar = wudVar.gift;
                if ((fwcVar instanceof nxc) && fwcVar != nxcVar && TextUtils.equals(((nxc) fwcVar).slug, nxcVar.slug)) {
                    c.T(wudVar.gift, nxcVar);
                    wudVar.gift = nxcVar;
                    z = true;
                }
            }
            if (z) {
                h();
            }
        }
    }

    public final void k() {
        ArrayList arrayList = this.a;
        arrayList.clear();
        ArrayList arrayList2 = this.b;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            wud wudVar = (wud) obj;
            ArrayList arrayList3 = this.c;
            int size2 = arrayList3.size();
            int i2 = 0;
            while (true) {
                if (i2 < size2) {
                    Object obj2 = arrayList3.get(i2);
                    i2++;
                    TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj2;
                    if (wallettransaction.failed || !c.b(wallettransaction.nft.address, wudVar.address)) {
                    }
                } else {
                    arrayList.add(wudVar);
                    break;
                }
            }
        }
    }
}
