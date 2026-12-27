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
public final class lz2 implements RequestDelegate {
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

    public lz2(b03 b03Var, HashMap hashMap, SparseArray sparseArray, boolean[] zArr, HashMap hashMap2, i1d i1dVar, int i, HashMap hashMap3, boolean z, HashMap hashMap4, ArrayList arrayList, HashMap hashMap5) {
        this.d = b03Var;
        this.e = hashMap;
        this.j = sparseArray;
        this.k = zArr;
        this.f = hashMap2;
        this.l = i1dVar;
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
                b03 b03Var = (b03) this.d;
                HashMap hashMap = (HashMap) this.e;
                SparseArray sparseArray = (SparseArray) this.j;
                boolean[] zArr = (boolean[]) this.k;
                HashMap hashMap2 = (HashMap) this.f;
                i1d i1dVar = (i1d) this.l;
                int i2 = this.c;
                HashMap hashMap3 = (HashMap) this.g;
                boolean z2 = this.b;
                HashMap hashMap4 = (HashMap) this.h;
                ArrayList arrayList = (ArrayList) this.m;
                HashMap hashMap5 = (HashMap) this.i;
                boolean z3 = true;
                b03Var.q0++;
                if (tL_error == null) {
                    if (a41.a) {
                        mk4.b("contacts imported");
                    }
                    TLRPC.TL_contacts_importedContacts tL_contacts_importedContacts = (TLRPC.TL_contacts_importedContacts) tLObject;
                    if (!tL_contacts_importedContacts.retry_contacts.isEmpty()) {
                        int i3 = 0;
                        while (i3 < tL_contacts_importedContacts.retry_contacts.size()) {
                            hashMap.remove(sparseArray.get((int) tL_contacts_importedContacts.retry_contacts.get(i3).longValue()));
                            i3++;
                            z3 = z3;
                        }
                        z = z3;
                        i = 0;
                        zArr[0] = z;
                        if (a41.a) {
                            mk4.b("result has retry contacts");
                        }
                    } else {
                        z = true;
                        i = 0;
                    }
                    for (int i4 = i; i4 < tL_contacts_importedContacts.popular_invites.size(); i4++) {
                        y6c y6cVar = tL_contacts_importedContacts.popular_invites.get(i4);
                        yz2 yz2Var = (yz2) hashMap2.get(sparseArray.get((int) y6cVar.client_id));
                        if (yz2Var != null) {
                            yz2Var.l = y6cVar.importers;
                        }
                    }
                    boolean z4 = z;
                    b03Var.getMessagesStorage().r1(tL_contacts_importedContacts.users, null, z4, z4);
                    ArrayList arrayList2 = new ArrayList();
                    int i5 = i;
                    while (i5 < tL_contacts_importedContacts.imported.size()) {
                        TLRPC.TL_contact tL_contact = new TLRPC.TL_contact();
                        tL_contact.user_id = tL_contacts_importedContacts.imported.get(i5).user_id;
                        arrayList2.add(tL_contact);
                        i5++;
                        b03Var = b03Var;
                    }
                    an.h3(new rz2(b03Var, tL_contacts_importedContacts.users, 2, arrayList2, (byte) 0));
                } else {
                    int i6 = 0;
                    int i7 = 0;
                    while (i7 < i1dVar.contacts.size()) {
                        hashMap.remove(sparseArray.get((int) i1dVar.contacts.get(i7).client_id));
                        i7++;
                        i6 = i6;
                    }
                    i = i6;
                    zArr[i] = true;
                    if (a41.a) {
                        de9.r(tL_error.text, new StringBuilder("import contacts error "));
                    }
                }
                if (b03Var.q0 == i2) {
                    if (!hashMap.isEmpty()) {
                        boolean z5 = i;
                        b03Var.getMessagesStorage().e1(hashMap, z5, z5);
                    }
                    Utilities.d.b(new q37(b03Var, hashMap3, hashMap2, z2, hashMap4, arrayList, hashMap5, zArr));
                    return;
                }
                return;
            default:
                int i8 = this.c;
                Bundle bundle = (Bundle) this.m;
                String str = LaunchActivity.I1;
                an.h3(new gd6((LaunchActivity) this.d, (hc6) this.e, tLObject, this.b, (Long) this.f, (f31) this.g, (Long) this.h, (Integer) this.i, (Integer) this.j, (byte[]) this.k, (e) this.l, i8, bundle));
                return;
        }
    }

    public lz2(LaunchActivity launchActivity, hc6 hc6Var, boolean z, Long l, f31 f31Var, Long l2, Integer num, Integer num2, byte[] bArr, e eVar, int i, Bundle bundle) {
        this.d = launchActivity;
        this.e = hc6Var;
        this.b = z;
        this.f = l;
        this.g = f31Var;
        this.h = l2;
        this.i = num;
        this.j = num2;
        this.k = bArr;
        this.l = eVar;
        this.c = i;
        this.m = bundle;
    }
}
