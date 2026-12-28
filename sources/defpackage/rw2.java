package defpackage;

import android.os.Bundle;
import android.util.SparseArray;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class rw2 implements RequestDelegate {
    public final byte a = 0;
    public final boolean b;
    public final int c;
    public final Object d;
    public final Object e;
    public final Serializable f;
    public final Object g;
    public final Serializable h;
    public final Serializable i;
    public final Object j;
    public final Object k;
    public final Object l;
    public final Cloneable m;

    public rw2(hx2 hx2Var, HashMap hashMap, SparseArray sparseArray, boolean[] zArr, HashMap hashMap2, ltd ltdVar, int i, HashMap hashMap3, boolean z, HashMap hashMap4, ArrayList arrayList, HashMap hashMap5) {
        this.d = hx2Var;
        this.e = hashMap;
        this.j = sparseArray;
        this.k = zArr;
        this.f = hashMap2;
        this.l = ltdVar;
        this.c = i;
        this.g = hashMap3;
        this.b = z;
        this.h = hashMap4;
        this.m = arrayList;
        this.i = hashMap5;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        int i;
        boolean z;
        switch (this.a) {
            case 0:
                hx2 hx2Var = (hx2) this.d;
                HashMap hashMap = (HashMap) this.e;
                SparseArray sparseArray = (SparseArray) this.j;
                boolean[] zArr = (boolean[]) this.k;
                HashMap hashMap2 = (HashMap) this.f;
                ltd ltdVar = (ltd) this.l;
                int i2 = this.c;
                HashMap hashMap3 = (HashMap) this.g;
                boolean z2 = this.b;
                HashMap hashMap4 = (HashMap) this.h;
                ArrayList arrayList = (ArrayList) this.m;
                HashMap hashMap5 = (HashMap) this.i;
                boolean z3 = true;
                hx2Var.q0++;
                if (tL_error == null) {
                    if (y21.a) {
                        tg4.b("contacts imported");
                    }
                    k7d k7dVar = (k7d) tLObject;
                    if (!k7dVar.retry_contacts.isEmpty()) {
                        int i3 = 0;
                        while (i3 < k7dVar.retry_contacts.size()) {
                            hashMap.remove(sparseArray.get((int) k7dVar.retry_contacts.get(i3).longValue()));
                            i3++;
                            z3 = z3;
                        }
                        z = z3;
                        i = 0;
                        zArr[0] = z;
                        if (y21.a) {
                            tg4.b("result has retry contacts");
                        }
                    } else {
                        z = true;
                        i = 0;
                    }
                    for (int i4 = i; i4 < k7dVar.popular_invites.size(); i4++) {
                        xjc xjcVar = k7dVar.popular_invites.get(i4);
                        ex2 ex2Var = (ex2) hashMap2.get(sparseArray.get((int) xjcVar.client_id));
                        if (ex2Var != null) {
                            ex2Var.l = xjcVar.importers;
                        }
                    }
                    boolean z4 = z;
                    hx2Var.getMessagesStorage().r1(k7dVar.users, null, z4, z4);
                    ArrayList arrayList2 = new ArrayList();
                    int i5 = i;
                    while (i5 < k7dVar.imported.size()) {
                        ?? tLObject2 = new TLObject();
                        tLObject2.user_id = k7dVar.imported.get(i5).user_id;
                        arrayList2.add(tLObject2);
                        i5++;
                        hx2Var = hx2Var;
                    }
                    nm.h3(new xw2(hx2Var, k7dVar.users, 2, arrayList2, (byte) 0));
                } else {
                    int i6 = 0;
                    int i7 = 0;
                    while (i7 < ltdVar.contacts.size()) {
                        hashMap.remove(sparseArray.get((int) ltdVar.contacts.get(i7).client_id));
                        i7++;
                        i6 = i6;
                    }
                    i = i6;
                    zArr[i] = true;
                    if (y21.a) {
                        g59.r(tL_error.text, new StringBuilder("import contacts error "));
                    }
                }
                if (hx2Var.q0 == i2) {
                    if (!hashMap.isEmpty()) {
                        boolean z5 = i;
                        hx2Var.getMessagesStorage().e1(hashMap, z5, z5);
                    }
                    Utilities.d.b(new uw6(hx2Var, hashMap3, hashMap2, z2, hashMap4, arrayList, hashMap5, zArr));
                    return;
                }
                return;
            default:
                int i8 = this.c;
                Bundle bundle = (Bundle) this.m;
                String str = LaunchActivity.I1;
                nm.h3(new f76((LaunchActivity) this.d, (j66) this.e, tLObject, this.b, (Long) this.f, (d21) this.g, (Long) this.h, (Integer) this.i, (Integer) this.j, (byte[]) this.k, (e) this.l, i8, bundle));
                return;
        }
    }

    public rw2(LaunchActivity launchActivity, j66 j66Var, boolean z, Long l, d21 d21Var, Long l2, Integer num, Integer num2, byte[] bArr, e eVar, int i, Bundle bundle) {
        this.d = launchActivity;
        this.e = j66Var;
        this.b = z;
        this.f = l;
        this.g = d21Var;
        this.h = l2;
        this.i = num;
        this.j = num2;
        this.k = bArr;
        this.l = eVar;
        this.c = i;
        this.m = bundle;
    }
}
