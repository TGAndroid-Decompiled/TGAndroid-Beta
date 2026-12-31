package defpackage;

import android.os.Bundle;
import android.util.SparseArray;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class dv2 implements RequestDelegate {
    public final byte a = 1;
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

    public dv2(uv2 uv2Var, HashMap hashMap, SparseArray sparseArray, boolean[] zArr, HashMap hashMap2, i5e i5eVar, int i, HashMap hashMap3, boolean z, HashMap hashMap4, ArrayList arrayList, HashMap hashMap5) {
        this.d = uv2Var;
        this.e = hashMap;
        this.j = sparseArray;
        this.k = zArr;
        this.f = hashMap2;
        this.l = i5eVar;
        this.c = i;
        this.g = hashMap3;
        this.b = z;
        this.h = hashMap4;
        this.m = arrayList;
        this.i = hashMap5;
    }

    @Override
    public final void run(TLObject tLObject, jxb jxbVar) {
        int i;
        boolean z;
        switch (this.a) {
            case 0:
                uv2 uv2Var = (uv2) this.d;
                HashMap hashMap = (HashMap) this.e;
                SparseArray sparseArray = (SparseArray) this.j;
                boolean[] zArr = (boolean[]) this.k;
                HashMap hashMap2 = (HashMap) this.f;
                i5e i5eVar = (i5e) this.l;
                int i2 = this.c;
                HashMap hashMap3 = (HashMap) this.g;
                boolean z2 = this.b;
                HashMap hashMap4 = (HashMap) this.h;
                ArrayList arrayList = (ArrayList) this.m;
                HashMap hashMap5 = (HashMap) this.i;
                boolean z3 = true;
                uv2Var.q0++;
                if (jxbVar == null) {
                    if (n21.a) {
                        qe4.b("contacts imported");
                    }
                    gid gidVar = (gid) tLObject;
                    if (!gidVar.retry_contacts.isEmpty()) {
                        int i3 = 0;
                        while (i3 < gidVar.retry_contacts.size()) {
                            hashMap.remove(sparseArray.get((int) gidVar.retry_contacts.get(i3).longValue()));
                            i3++;
                            z3 = z3;
                        }
                        z = z3;
                        i = 0;
                        zArr[0] = z;
                        if (n21.a) {
                            qe4.b("result has retry contacts");
                        }
                    } else {
                        z = true;
                        i = 0;
                    }
                    for (int i4 = i; i4 < gidVar.popular_invites.size(); i4++) {
                        lpc lpcVar = gidVar.popular_invites.get(i4);
                        rv2 rv2Var = (rv2) hashMap2.get(sparseArray.get((int) lpcVar.client_id));
                        if (rv2Var != null) {
                            rv2Var.l = lpcVar.importers;
                        }
                    }
                    boolean z4 = z;
                    uv2Var.getMessagesStorage().s1(gidVar.users, null, z4, z4);
                    ArrayList arrayList2 = new ArrayList();
                    int i5 = i;
                    while (i5 < gidVar.imported.size()) {
                        ?? tLObject2 = new TLObject();
                        tLObject2.user_id = gidVar.imported.get(i5).user_id;
                        arrayList2.add(tLObject2);
                        i5++;
                        uv2Var = uv2Var;
                    }
                    pm.h3(new jv2(uv2Var, gidVar.users, 2, arrayList2, (byte) 0));
                } else {
                    int i6 = 0;
                    int i7 = 0;
                    while (i7 < i5eVar.contacts.size()) {
                        hashMap.remove(sparseArray.get((int) i5eVar.contacts.get(i7).client_id));
                        i7++;
                        i6 = i6;
                    }
                    i = i6;
                    zArr[i] = true;
                    if (n21.a) {
                        dd8.q(jxbVar.text, new StringBuilder("import contacts error "));
                    }
                }
                if (uv2Var.q0 == i2) {
                    if (!hashMap.isEmpty()) {
                        boolean z5 = i;
                        uv2Var.getMessagesStorage().f1(hashMap, z5, z5);
                    }
                    Utilities.d.b(new eu6(uv2Var, hashMap3, hashMap2, z2, hashMap4, arrayList, hashMap5, zArr));
                    return;
                }
                return;
            default:
                int i8 = this.c;
                Bundle bundle = (Bundle) this.m;
                String str = LaunchActivity.I1;
                pm.h3(new d46((LaunchActivity) this.d, (b36) this.e, tLObject, this.b, (Long) this.f, (t11) this.g, (Long) this.h, (Integer) this.i, (Integer) this.j, (byte[]) this.k, (e) this.l, i8, bundle));
                return;
        }
    }

    public dv2(LaunchActivity launchActivity, b36 b36Var, boolean z, Long l, t11 t11Var, Long l2, Integer num, Integer num2, byte[] bArr, e eVar, int i, Bundle bundle) {
        this.d = launchActivity;
        this.e = b36Var;
        this.b = z;
        this.f = l;
        this.g = t11Var;
        this.h = l2;
        this.i = num;
        this.j = num2;
        this.k = bArr;
        this.l = eVar;
        this.c = i;
        this.m = bundle;
    }
}
