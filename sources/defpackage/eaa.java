package defpackage;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.SparseArray;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
public final class eaa implements Runnable {
    public final byte a = 3;
    public final Object b;
    public final Object c;
    public final Object d;
    public final boolean e;
    public final Object f;
    public final Object h;
    public final Object n;

    public eaa(vg2 vg2Var, jxb jxbVar, TLObject tLObject, int[] iArr, ArrayList arrayList, boolean z, s8d s8dVar) {
        this.b = vg2Var;
        this.c = jxbVar;
        this.d = tLObject;
        this.n = iArr;
        this.h = arrayList;
        this.e = z;
        this.f = s8dVar;
    }

    @Override
    public final void run() {
        byte b;
        boolean z;
        ?? r3;
        String str;
        int i;
        boolean z2;
        fac facVar;
        int i2;
        final z77 z77Var;
        fac facVar2;
        final SparseArray sparseArray;
        ArrayList arrayList;
        int i3;
        final int i4;
        char c;
        final ArrayList arrayList2;
        boolean z3;
        boolean z4;
        ArrayList<a2d> arrayList3;
        ArrayList arrayList4;
        byte b2;
        bm6 bm6Var;
        int i5;
        String O1;
        Integer valueOf;
        ihc ihcVar;
        bm6 bm6Var2;
        long j;
        bm6 bm6Var3;
        bm6 bm6Var4;
        boolean z5;
        bx4[] bx4VarArr;
        ArrayList arrayList5;
        int i6;
        String a0;
        String str2;
        TLRPC.Document document;
        dpd dpdVar = null;
        int i7 = 0;
        int i8 = 1;
        switch (this.a) {
            case 0:
                hba hbaVar = (hba) this.b;
                jxb jxbVar = (jxb) this.c;
                TLObject tLObject = (TLObject) this.d;
                boolean z6 = this.e;
                ArrayList arrayList6 = (ArrayList) this.h;
                ArrayList arrayList7 = (ArrayList) this.n;
                TLMethod tLMethod = (TLMethod) this.f;
                byte b3 = 2;
                if (jxbVar == null) {
                    SparseArray sparseArray2 = new SparseArray();
                    bm6 bm6Var5 = new bm6();
                    g8d g8dVar = (g8d) tLObject;
                    ArrayList<a2d> arrayList8 = g8dVar.updates;
                    ArrayList arrayList9 = new ArrayList();
                    final boolean z7 = z6 ? 1 : 0;
                    int i9 = 0;
                    bm6 bm6Var6 = null;
                    boolean z8 = z6;
                    while (true) {
                        int i10 = i8;
                        if (i9 < arrayList8.size()) {
                            a2d a2dVar = arrayList8.get(i9);
                            if (a2dVar instanceof v4d) {
                                v4d v4dVar = (v4d) a2dVar;
                                z5 = z8;
                                bm6Var5.k(v4dVar.random_id, Integer.valueOf(v4dVar.id));
                                arrayList8.remove(i9);
                            } else {
                                z4 = z8;
                                if (a2dVar instanceof h5d) {
                                    h5d h5dVar = (h5d) a2dVar;
                                    fac facVar3 = h5dVar.message;
                                    sparseArray2.put(facVar3.id, facVar3);
                                    Utilities.d.b(new b9a(hbaVar, h5dVar, b3));
                                    arrayList8.remove(i9);
                                    i9--;
                                    arrayList3 = arrayList8;
                                    arrayList4 = arrayList9;
                                    b2 = b3;
                                    i8 = i10;
                                    z7 = false;
                                    z4 = z4;
                                    bm6Var = bm6Var5;
                                    i9 += i8;
                                    arrayList8 = arrayList3;
                                    bm6Var5 = bm6Var;
                                    arrayList9 = arrayList4;
                                    z8 = z4;
                                    b3 = b2;
                                } else if (a2dVar instanceof g5d) {
                                    g5d g5dVar = (g5d) a2dVar;
                                    thc b4 = u54.b(g5dVar.message);
                                    sparseArray2.put(b4.id, b4);
                                    arrayList9.add(g5dVar.message);
                                    arrayList8.remove(i9);
                                    z5 = z4;
                                } else {
                                    if (a2dVar instanceof e5d) {
                                        e5d e5dVar = (e5d) a2dVar;
                                        ArrayList arrayList10 = arrayList9;
                                        bm6 bm6Var7 = bm6Var6;
                                        long W1 = gg7.W1(e5dVar);
                                        b2 = b3;
                                        iqb O0 = hbaVar.getMessagesController().O0(Long.valueOf(W1));
                                        if ((O0 == null || O0.megagroup) && (ihcVar = e5dVar.message.reply_to) != null && (ihcVar.reply_to_top_id != 0 || ihcVar.reply_to_msg_id != 0)) {
                                            if (bm6Var7 == null) {
                                                bm6Var2 = new bm6();
                                            } else {
                                                bm6Var2 = bm6Var7;
                                            }
                                            j = W1;
                                            long E0 = z77.E0(e5dVar.message);
                                            SparseArray sparseArray3 = (SparseArray) bm6Var2.f(E0);
                                            if (sparseArray3 == null) {
                                                sparseArray3 = new SparseArray();
                                                bm6Var2.k(E0, sparseArray3);
                                            }
                                            ihc ihcVar2 = e5dVar.message.reply_to;
                                            int i11 = ihcVar2.reply_to_top_id;
                                            if (i11 == 0) {
                                                i11 = ihcVar2.reply_to_msg_id;
                                            }
                                            fhc fhcVar = (fhc) sparseArray3.get(i11);
                                            if (fhcVar == null) {
                                                fhcVar = new fhc();
                                                sparseArray3.put(i11, fhcVar);
                                            }
                                            bnc bncVar = e5dVar.message.from_id;
                                            if (bncVar != null) {
                                                fhcVar.recent_repliers.add(0, bncVar);
                                            }
                                            fhcVar.replies++;
                                        } else {
                                            j = W1;
                                            bm6Var2 = bm6Var7;
                                        }
                                        fac facVar4 = e5dVar.message;
                                        sparseArray2.put(facVar4.id, facVar4);
                                        Utilities.d.b(new c9a(hbaVar, e5dVar, i10));
                                        arrayList8.remove(i9);
                                        int i12 = i9 - 1;
                                        if (e5dVar.message.pinned) {
                                            hba hbaVar2 = hbaVar;
                                            bm6Var4 = bm6Var2;
                                            arrayList3 = arrayList8;
                                            bm6Var3 = bm6Var5;
                                            arrayList4 = arrayList10;
                                            hbaVar = hbaVar2;
                                            Utilities.d.b(new d9a(hbaVar2, e5dVar, j, (byte) 1));
                                        } else {
                                            bm6Var3 = bm6Var5;
                                            arrayList4 = arrayList10;
                                            bm6Var4 = bm6Var2;
                                            arrayList3 = arrayList8;
                                        }
                                        i9 = i12;
                                        bm6Var = bm6Var3;
                                        bm6Var6 = bm6Var4;
                                    } else {
                                        arrayList3 = arrayList8;
                                        arrayList4 = arrayList9;
                                        bm6 bm6Var8 = bm6Var6;
                                        b2 = b3;
                                        bm6Var = bm6Var5;
                                        if (a2dVar instanceof j5d) {
                                            fac facVar5 = ((j5d) a2dVar).message;
                                            sparseArray2.put(facVar5.id, facVar5);
                                            arrayList3.remove(i9);
                                            i9--;
                                            bm6Var6 = bm6Var8;
                                            i8 = 1;
                                            z7 = true;
                                        } else if (a2dVar instanceof e6d) {
                                            c69 f = c69.f(hbaVar.currentAccount);
                                            if (arrayList6.isEmpty()) {
                                                i5 = 0;
                                                O1 = null;
                                            } else {
                                                i5 = 0;
                                                O1 = z77.O1(((z77) arrayList6.get(0)).k);
                                            }
                                            if (arrayList6.isEmpty()) {
                                                valueOf = null;
                                            } else {
                                                valueOf = Integer.valueOf(z77.N1(((z77) arrayList6.get(i5)).k));
                                            }
                                            f.j(a2dVar, O1, valueOf.intValue());
                                            fac facVar6 = ((e6d) a2dVar).message;
                                            sparseArray2.put(facVar6.id, facVar6);
                                            arrayList3.remove(i9);
                                            i9--;
                                            bm6Var6 = bm6Var8;
                                            i8 = 1;
                                            z7 = false;
                                        } else {
                                            bm6Var6 = bm6Var8;
                                        }
                                        i9 += i8;
                                        arrayList8 = arrayList3;
                                        bm6Var5 = bm6Var;
                                        arrayList9 = arrayList4;
                                        z8 = z4;
                                        b3 = b2;
                                    }
                                    i8 = 1;
                                    i9 += i8;
                                    arrayList8 = arrayList3;
                                    bm6Var5 = bm6Var;
                                    arrayList9 = arrayList4;
                                    z8 = z4;
                                    b3 = b2;
                                }
                            }
                            i9--;
                            arrayList3 = arrayList8;
                            arrayList4 = arrayList9;
                            b2 = b3;
                            i8 = i10;
                            z4 = z5;
                            bm6Var = bm6Var5;
                            i9 += i8;
                            arrayList8 = arrayList3;
                            bm6Var5 = bm6Var;
                            arrayList9 = arrayList4;
                            z8 = z4;
                            b3 = b2;
                        } else {
                            final boolean z9 = z8;
                            ArrayList arrayList11 = arrayList9;
                            bm6 bm6Var9 = bm6Var6;
                            b = b3;
                            bm6 bm6Var10 = bm6Var5;
                            if (!arrayList11.isEmpty()) {
                                hbaVar.getMessagesStorage().l1(arrayList11, i10);
                            }
                            char c2 = 3;
                            if (bm6Var9 != null) {
                                hbaVar.getMessagesStorage().g1(null, null, bm6Var9, i10);
                                ws7 notificationCenter = hbaVar.getNotificationCenter();
                                Object[] objArr = new Object[4];
                                i = 0;
                                objArr[0] = null;
                                objArr[i10] = null;
                                objArr[b] = bm6Var9;
                                objArr[3] = Boolean.TRUE;
                                notificationCenter.k(80, objArr);
                            } else {
                                i = 0;
                            }
                            int[] iArr = new int[i10];
                            iArr[i] = i;
                            final int[] iArr2 = {i};
                            ArrayList arrayList12 = new ArrayList();
                            int i13 = 0;
                            while (i13 < arrayList6.size()) {
                                z77 z77Var2 = (z77) arrayList6.get(i13);
                                String str3 = (String) arrayList7.get(i13);
                                fac facVar7 = z77Var2.k;
                                char c3 = c2;
                                int i14 = facVar7.id;
                                ArrayList arrayList13 = arrayList7;
                                ArrayList arrayList14 = new ArrayList();
                                int i15 = i13;
                                Integer num = (Integer) bm6Var10.f(facVar7.random_id);
                                if (num != null && (facVar = (fac) sparseArray2.get(num.intValue())) != null) {
                                    z77.E0(facVar);
                                    arrayList14.add(facVar);
                                    if ((facVar.flags & 33554432) != 0) {
                                        fac facVar8 = z77Var2.k;
                                        i2 = i14;
                                        facVar8.ttl_period = facVar.ttl_period;
                                        facVar8.flags |= 33554432;
                                    } else {
                                        i2 = i14;
                                    }
                                    if (tLMethod instanceof TLRPC.TL_messages_sendMedia) {
                                        z77Var = z77Var2;
                                        sparseArray = sparseArray2;
                                        i3 = i15;
                                        i4 = i2;
                                        c = 4;
                                        arrayList2 = arrayList14;
                                        facVar2 = facVar7;
                                        hbaVar.y0((z77) arrayList6.get(0), facVar, facVar.id, arrayList13, false, -1, facVar.params);
                                        arrayList = arrayList13;
                                    } else {
                                        z77Var = z77Var2;
                                        facVar2 = facVar7;
                                        sparseArray = sparseArray2;
                                        arrayList = arrayList13;
                                        i3 = i15;
                                        i4 = i2;
                                        c = 4;
                                        arrayList2 = arrayList14;
                                        hbaVar.y0(z77Var, facVar, facVar.id, Collections.singletonList(str3), false, -1, facVar.params);
                                    }
                                    final int t1 = z77Var.t1();
                                    facVar2.id = facVar.id;
                                    int i16 = facVar.quick_reply_shortcut_id;
                                    facVar2.quick_reply_shortcut_id = i16;
                                    if (i16 != 0) {
                                        facVar2.flags |= 1073741824;
                                    }
                                    final long j2 = facVar.grouped_id;
                                    if (!z9) {
                                        Integer num2 = (Integer) hbaVar.getMessagesController().V.get(Long.valueOf(facVar.dialog_id));
                                        if (num2 == null) {
                                            num2 = Integer.valueOf(hbaVar.getMessagesStorage().W(facVar.dialog_id, facVar.out));
                                            hbaVar.getMessagesController().V.put(Long.valueOf(facVar.dialog_id), num2);
                                        }
                                        if (num2.intValue() < facVar.id) {
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                        facVar.unread = z3;
                                    }
                                    iArr[0] = iArr[0] + 1;
                                    arrayList12.add(Integer.valueOf(i4));
                                    hbaVar.getStatsController().i(a.f(), 1, 1);
                                    facVar2.send_state = 0;
                                    facVar2.errorAllowedPriceStars = 0L;
                                    facVar2.errorNewPriceStars = 0L;
                                    ws7 notificationCenter2 = hbaVar.getNotificationCenter();
                                    Integer valueOf2 = Integer.valueOf(i4);
                                    Integer valueOf3 = Integer.valueOf(facVar2.id);
                                    Long valueOf4 = Long.valueOf(facVar2.dialog_id);
                                    Long valueOf5 = Long.valueOf(j2);
                                    Integer valueOf6 = Integer.valueOf(t1);
                                    Boolean valueOf7 = Boolean.valueOf(z7);
                                    final int[] iArr3 = iArr;
                                    final ArrayList arrayList15 = arrayList12;
                                    Object[] objArr2 = new Object[7];
                                    objArr2[0] = valueOf2;
                                    objArr2[1] = valueOf3;
                                    objArr2[b] = facVar2;
                                    objArr2[c3] = valueOf4;
                                    objArr2[c] = valueOf5;
                                    objArr2[5] = valueOf6;
                                    objArr2[6] = valueOf7;
                                    notificationCenter2.k(21, objArr2);
                                    ws7 notificationCenter3 = hbaVar.getNotificationCenter();
                                    Integer valueOf8 = Integer.valueOf(i4);
                                    Integer valueOf9 = Integer.valueOf(facVar2.id);
                                    Long valueOf10 = Long.valueOf(facVar2.dialog_id);
                                    Long valueOf11 = Long.valueOf(j2);
                                    Integer valueOf12 = Integer.valueOf(t1);
                                    Boolean valueOf13 = Boolean.valueOf(z7);
                                    Object[] objArr3 = new Object[7];
                                    objArr3[0] = valueOf8;
                                    objArr3[1] = valueOf9;
                                    objArr3[b] = facVar2;
                                    objArr3[c3] = valueOf10;
                                    objArr3[c] = valueOf11;
                                    objArr3[5] = valueOf12;
                                    objArr3[6] = valueOf13;
                                    notificationCenter3.k(22, objArr3);
                                    final fac facVar9 = facVar2;
                                    final hba hbaVar3 = hbaVar;
                                    hbaVar.getMessagesStorage().a.b(new Runnable() {
                                        @Override
                                        public final void run() {
                                            throw new UnsupportedOperationException("Method not decompiled: defpackage.raa.run():void");
                                        }
                                    });
                                    i13 = i3 + 1;
                                    c2 = c3;
                                    iArr = iArr3;
                                    sparseArray2 = sparseArray;
                                    arrayList12 = arrayList15;
                                    arrayList7 = arrayList;
                                } else {
                                    z2 = z9;
                                    z = true;
                                    Utilities.d.b(new e9a(hbaVar, g8dVar, (byte) 1));
                                    r3 = z2;
                                }
                            }
                            z2 = z9;
                            z = false;
                            Utilities.d.b(new e9a(hbaVar, g8dVar, (byte) 1));
                            r3 = z2;
                        }
                    }
                } else {
                    b = 2;
                    sk.c0(hbaVar.currentAccount, jxbVar, null, tLMethod, new Object[0]);
                    z = true;
                    r3 = z6;
                }
                if (z) {
                    int i17 = 0;
                    while (i17 < arrayList6.size()) {
                        z77 z77Var3 = (z77) arrayList6.get(i17);
                        fac facVar10 = z77Var3.k;
                        hbaVar.getMessagesStorage().S0(r3, facVar10);
                        byte b5 = b;
                        facVar10.send_state = b5;
                        if (r3 == 0 && jxbVar != null && (str = jxbVar.text) != null && str.startsWith("ALLOW_PAYMENT_REQUIRED_")) {
                            l0b.v(hbaVar.currentAccount, false);
                            facVar10.errorAllowedPriceStars = l0b.l(tLMethod);
                            facVar10.errorNewPriceStars = Long.parseLong(jxbVar.text.substring(23));
                            l0b.v(hbaVar.currentAccount, false).e0(Arrays.asList(z77Var3));
                            hbaVar.getMessagesStorage().e2(z77.E0(facVar10), facVar10);
                        }
                        hbaVar.getNotificationCenter().k(23, Integer.valueOf(facVar10.id));
                        hbaVar.c0(facVar10.id);
                        hbaVar.h0(facVar10.id, r3);
                        i17++;
                        b = b5;
                    }
                    return;
                }
                return;
            case 1:
                hba hbaVar4 = (hba) this.b;
                jxb jxbVar2 = (jxb) this.c;
                fac facVar11 = (fac) this.h;
                TLObject tLObject2 = (TLObject) this.d;
                z77 z77Var4 = (z77) this.n;
                boolean z10 = this.e;
                TLMethod tLMethod2 = (TLMethod) this.f;
                if (jxbVar2 == null) {
                    String str4 = facVar11.attachPath;
                    g8d g8dVar2 = (g8d) tLObject2;
                    ArrayList<a2d> arrayList16 = g8dVar2.updates;
                    facVar11.send_state = 0;
                    ArrayList arrayList17 = new ArrayList();
                    arrayList17.add(facVar11);
                    hbaVar4.getMessagesStorage().p1(arrayList17, false, true, false, 0, false, 0, 0L);
                    r5f r5fVar = hbaVar4.getMessagesController().m4;
                    fyb fybVar = (fyb) r5fVar.e.f(r5f.q(facVar11.id, -facVar11.dialog_id));
                    if (fybVar != null) {
                        fybVar.topMessage = facVar11;
                        r5fVar.z(-facVar11.dialog_id, true);
                    }
                    Utilities.d.b(new g9a(hbaVar4, g8dVar2, facVar11, z10, (byte) 1));
                    return;
                }
                sk.c0(hbaVar4.currentAccount, jxbVar2, null, tLMethod2, new Object[0]);
                hbaVar4.h0(facVar11.id, z10);
                hbaVar4.k0(z77Var4);
                return;
            case 2:
                ((vg2) this.b).k0((jxb) this.c, (TLObject) this.d, (int[]) this.n, (ArrayList) this.h, this.e, (s8d) this.f);
                return;
            case 3:
                cx4 cx4Var = (cx4) this.b;
                yw4 yw4Var = (yw4) this.c;
                boolean z11 = this.e;
                int[] iArr4 = (int[]) this.d;
                yw4 yw4Var2 = (yw4) this.h;
                bx4[] bx4VarArr2 = (bx4[]) this.n;
                Object[] objArr4 = (Object[]) this.f;
                ArrayList arrayList18 = cx4Var.c;
                cx4Var.f = false;
                if (yw4Var != null && (z11 || iArr4.length > 0)) {
                    if (yw4Var2 != null) {
                        cx4Var.d = yw4Var;
                    }
                    for (int i18 = 0; i18 < bx4VarArr2.length; i18++) {
                        if (arrayList18.contains(bx4VarArr2[i18])) {
                            bx4 bx4Var = bx4VarArr2[i18];
                            Object obj = objArr4[i18];
                            bx4Var.a(yw4Var, iArr4);
                        }
                    }
                    for (bx4 bx4Var2 : (bx4[]) arrayList18.toArray(new bx4[0])) {
                        int i19 = 0;
                        while (true) {
                            if (i19 < bx4VarArr2.length) {
                                if (bx4VarArr2[i19] != bx4Var2) {
                                    i19++;
                                }
                            } else {
                                i19 = -1;
                            }
                        }
                        if (i19 < 0 && arrayList18.contains(bx4Var2)) {
                            bx4Var2.a(yw4Var, iArr4);
                        }
                    }
                }
                cx4Var.e();
                return;
            case 4:
                i47 i47Var = (i47) this.b;
                jxb jxbVar3 = (jxb) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                csb csbVar = (csb) this.h;
                boolean z12 = this.e;
                s8d s8dVar = (s8d) this.n;
                rce rceVar = (rce) this.f;
                int i20 = i47Var.k;
                ArrayList arrayList19 = i47Var.e;
                e eVar = i47Var.g;
                if (eVar != null && eVar.getParentActivity() != null) {
                    if (jxbVar3 == null) {
                        l8d l8dVar = (l8d) tLObject3;
                        if (!l8dVar.chats.isEmpty()) {
                            gg7.w1(i20).h3(0, l8dVar.chats.get(0).id, true);
                        }
                        int i21 = 0;
                        while (true) {
                            if (i21 < arrayList19.size()) {
                                if (((csb) arrayList19.get(i21)).user_id == csbVar.user_id) {
                                    arrayList19.remove(i21);
                                } else {
                                    i21++;
                                }
                            }
                        }
                        xc xcVar = i47Var.f;
                        i47 i47Var2 = (i47) xcVar.d;
                        int i22 = 0;
                        while (true) {
                            arrayList5 = i47Var2.c;
                            if (i22 < arrayList5.size()) {
                                if (((csb) arrayList5.get(i22)).user_id == csbVar.user_id) {
                                    i6 = i22;
                                } else {
                                    i22++;
                                }
                            } else {
                                i6 = -1;
                            }
                        }
                        if (i6 >= 0) {
                            arrayList5.remove(i6);
                            xcVar.s((!((i47) xcVar.d).B ? 1 : 0) + i6);
                            if (arrayList5.isEmpty()) {
                                xcVar.s(1);
                            }
                        }
                        i47Var.f(i47Var.t, false, true);
                        if (z12) {
                            o31 o31Var = new o31(eVar.getParentActivity(), eVar.getResourceProvider());
                            wf0 wf0Var = o31Var.a;
                            wf0Var.setRoundRadius(pm.M(15.0f));
                            wf0Var.g(s8dVar, new nd0(0, s8dVar));
                            String k = iif.k(s8dVar, true);
                            if (i47Var.a) {
                                a0 = rf6.a0("HasBeenAddedToChannel", null, 2131749006, k);
                            } else {
                                a0 = rf6.a0("HasBeenAddedToGroup", null, 2131749005, k);
                            }
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                            int indexOf = a0.indexOf(k);
                            spannableStringBuilder.setSpan(new xef(pm.o()), indexOf, k.length() + indexOf, 18);
                            o31Var.b.setText(spannableStringBuilder);
                            if (arrayList19.isEmpty()) {
                                c41.g(eVar, o31Var, 2750).j();
                            } else {
                                c41.f(i47Var.h, o31Var, 2750).j();
                            }
                        }
                        t6 y = eVar.getActionBar().y();
                        if (TextUtils.isEmpty(i47Var.t) && i47Var.l) {
                            t7 i23 = y.i(0);
                            if (arrayList19.isEmpty()) {
                                i7 = 8;
                            }
                            i23.setVisibility(i7);
                            return;
                        }
                        return;
                    }
                    sk.c0(i20, jxbVar3, eVar, rceVar, new Object[0]);
                    return;
                }
                return;
            case 5:
                hoa hoaVar = (hoa) this.b;
                TLObject tLObject4 = (TLObject) this.d;
                l6c l6cVar = (l6c) this.h;
                pk9 pk9Var = (pk9) this.n;
                jxb jxbVar4 = (jxb) this.c;
                boolean z13 = this.e;
                String str5 = (String) this.f;
                if (tLObject4 instanceof g8d) {
                    Utilities.d.b(new mga(hoaVar, l6cVar.matched_subscription_id, (g8d) tLObject4, "none", (byte) 6));
                    pk9Var.a("ok");
                    return;
                }
                if (jxbVar4 != null) {
                    str2 = jxbVar4.text;
                } else {
                    str2 = null;
                }
                hoaVar.v("confirmSimBindNative error " + str2);
                Utilities.d.b(new lea(hoaVar, jxbVar4, "none", (byte) 9));
                if ("SIM_BIND_STORE_FAILED".equals(str2) && z13) {
                    hoaVar.u(null);
                    Utilities.d.c(new pu8(hoaVar, str5, l6cVar, pk9Var, (byte) 28), 2000L);
                    return;
                } else if ("SIM_BIND_STRONG_PRIMARY_EXISTS".equals(str2)) {
                    pk9Var.a("strong_primary");
                    return;
                } else if (!"SIM_BIND_NATIVE_REJECTED".equals(str2) && !"SIM_BIND_UNAVAILABLE".equals(str2)) {
                    if (str2 == null) {
                        str2 = "error";
                    }
                    pk9Var.a(str2);
                    return;
                } else {
                    pk9Var.a("fallback");
                    return;
                }
            case 6:
                ArrayList arrayList20 = (ArrayList) this.h;
                e eVar2 = (e) this.c;
                wu1 wu1Var = (wu1) this.d;
                TLRPC.Document document2 = (TLRPC.Document) this.n;
                boolean z14 = this.e;
                dpd dpdVar2 = (dpd) this.f;
                arrayList20.add(new ds6(0, ((File) this.b).getAbsolutePath(), 0, false, 0, 0));
                PhotoViewer.q0().U1(eVar2.getParentActivity(), null, eVar2.getResourceProvider());
                PhotoViewer.q0().p1(arrayList20, 0, 11, false, new Object(), wu1Var);
                PhotoViewer q0 = PhotoViewer.q0();
                if (z14) {
                    document = document2;
                } else {
                    document = null;
                }
                q0.U(document2, document, false, null);
                zw2 e = zw2.e();
                if (z14) {
                    dpdVar = dpdVar2;
                }
                e.T = dpdVar;
                return;
            default:
                ((nef) this.b).A0((jxb) this.c, this.e, (TLObject) this.d, (byte[]) this.h, (String) this.n, (med) this.f);
                return;
        }
    }

    public eaa(cx4 cx4Var, yw4 yw4Var, boolean z, int[] iArr, yw4 yw4Var2, bx4[] bx4VarArr, yw4 yw4Var3, Object[] objArr) {
        this.b = cx4Var;
        this.c = yw4Var;
        this.e = z;
        this.d = iArr;
        this.h = yw4Var2;
        this.n = bx4VarArr;
        this.f = objArr;
    }

    public eaa(i47 i47Var, jxb jxbVar, TLObject tLObject, csb csbVar, boolean z, s8d s8dVar, rce rceVar) {
        this.b = i47Var;
        this.c = jxbVar;
        this.d = tLObject;
        this.h = csbVar;
        this.e = z;
        this.n = s8dVar;
        this.f = rceVar;
    }

    public eaa(hba hbaVar, jxb jxbVar, fac facVar, TLObject tLObject, z77 z77Var, String str, HashMap hashMap, boolean z, TLMethod tLMethod) {
        this.b = hbaVar;
        this.c = jxbVar;
        this.h = facVar;
        this.d = tLObject;
        this.n = z77Var;
        this.e = z;
        this.f = tLMethod;
    }

    public eaa(hba hbaVar, jxb jxbVar, TLObject tLObject, boolean z, ArrayList arrayList, ArrayList arrayList2, TLMethod tLMethod) {
        this.b = hbaVar;
        this.c = jxbVar;
        this.d = tLObject;
        this.e = z;
        this.h = arrayList;
        this.n = arrayList2;
        this.f = tLMethod;
    }

    public eaa(hoa hoaVar, TLObject tLObject, l6c l6cVar, pk9 pk9Var, jxb jxbVar, boolean z, String str) {
        this.b = hoaVar;
        this.d = tLObject;
        this.h = l6cVar;
        this.n = pk9Var;
        this.c = jxbVar;
        this.e = z;
        this.f = str;
    }

    public eaa(nef nefVar, jxb jxbVar, boolean z, TLObject tLObject, byte[] bArr, String str, med medVar) {
        this.b = nefVar;
        this.c = jxbVar;
        this.e = z;
        this.d = tLObject;
        this.h = bArr;
        this.n = str;
        this.f = medVar;
    }

    public eaa(File file, ArrayList arrayList, e eVar, wu1 wu1Var, TLRPC.Document document, boolean z, dpd dpdVar) {
        this.b = file;
        this.h = arrayList;
        this.c = eVar;
        this.d = wu1Var;
        this.n = document;
        this.e = z;
        this.f = dpdVar;
    }
}
