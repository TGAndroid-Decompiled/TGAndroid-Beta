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
public final class gea implements Runnable {
    public final byte a = 5;
    public final Object b;
    public final Object c;
    public final Object d;
    public final boolean e;
    public final Object f;
    public final Object h;
    public final Object n;

    public gea(hi2 hi2Var, TLRPC.TL_error tL_error, TLObject tLObject, int[] iArr, ArrayList arrayList, boolean z, qzc qzcVar) {
        this.b = hi2Var;
        this.c = tL_error;
        this.d = tLObject;
        this.n = iArr;
        this.h = arrayList;
        this.e = z;
        this.f = qzcVar;
    }

    @Override
    public final void run() {
        ?? r8;
        int i;
        boolean z;
        String str;
        int i2;
        boolean z2;
        TLRPC.Message message;
        char c;
        final int i3;
        int i4;
        final xa7 xa7Var;
        TLRPC.Message message2;
        ArrayList arrayList;
        final SparseArray sparseArray;
        ArrayList arrayList2;
        TLRPC.Message message3;
        boolean z3;
        boolean z4;
        xo6 xo6Var;
        ArrayList arrayList3;
        ArrayList<zsc> arrayList4;
        int i5;
        String O1;
        Integer valueOf;
        int i6;
        TLRPC.MessageReplyHeader messageReplyHeader;
        xo6 xo6Var2;
        byte b;
        qz4[] qz4VarArr;
        ArrayList arrayList5;
        int i7;
        int i8;
        String a0;
        String str2;
        TLRPC.Document document;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = null;
        int i9 = 1;
        switch (this.a) {
            case 0:
                vfa vfaVar = (vfa) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject = (TLObject) this.d;
                boolean z5 = this.e;
                ArrayList arrayList6 = (ArrayList) this.h;
                ArrayList arrayList7 = (ArrayList) this.n;
                TLMethod tLMethod = (TLMethod) this.f;
                if (tL_error == null) {
                    SparseArray sparseArray2 = new SparseArray();
                    xo6 xo6Var3 = new xo6();
                    ezc ezcVar = (ezc) tLObject;
                    ArrayList<zsc> arrayList8 = ezcVar.updates;
                    ArrayList arrayList9 = new ArrayList();
                    final boolean z6 = z5;
                    i = 2;
                    int i10 = 0;
                    xo6 xo6Var4 = null;
                    while (i10 < arrayList8.size()) {
                        zsc zscVar = arrayList8.get(i10);
                        if (zscVar instanceof uvc) {
                            uvc uvcVar = (uvc) zscVar;
                            xo6Var3.k(uvcVar.random_id, Integer.valueOf(uvcVar.id));
                            arrayList8.remove(i10);
                            i10--;
                            z4 = z5;
                            xo6Var = xo6Var3;
                            arrayList4 = arrayList8;
                            vfaVar = vfaVar;
                            i6 = 1;
                            arrayList3 = arrayList9;
                        } else {
                            vfa vfaVar2 = vfaVar;
                            if (zscVar instanceof gwc) {
                                gwc gwcVar = (gwc) zscVar;
                                TLRPC.Message message4 = gwcVar.message;
                                sparseArray2.put(message4.id, message4);
                                z4 = z5;
                                Utilities.d.b(new nda(vfaVar2, gwcVar, (byte) 1));
                                arrayList8.remove(i10);
                                i10--;
                                vfaVar = vfaVar2;
                                xo6Var = xo6Var3;
                                arrayList4 = arrayList8;
                                arrayList3 = arrayList9;
                            } else {
                                z4 = z5;
                                if (zscVar instanceof fwc) {
                                    fwc fwcVar = (fwc) zscVar;
                                    TLRPC.TL_message b2 = u74.b(fwcVar.message);
                                    sparseArray2.put(b2.id, b2);
                                    arrayList9.add(fwcVar.message);
                                    arrayList8.remove(i10);
                                    i10--;
                                    vfaVar = vfaVar2;
                                    xo6Var = xo6Var3;
                                    arrayList4 = arrayList8;
                                    arrayList3 = arrayList9;
                                } else if (zscVar instanceof dwc) {
                                    dwc dwcVar = (dwc) zscVar;
                                    long W1 = gj7.W1(dwcVar);
                                    tub O0 = vfaVar2.getMessagesController().O0(Long.valueOf(W1));
                                    if ((O0 == null || O0.megagroup) && (messageReplyHeader = dwcVar.message.reply_to) != null && (messageReplyHeader.reply_to_top_id != 0 || messageReplyHeader.reply_to_msg_id != 0)) {
                                        if (xo6Var4 == null) {
                                            xo6Var4 = new xo6();
                                        }
                                        long E0 = xa7.E0(dwcVar.message);
                                        SparseArray sparseArray3 = (SparseArray) xo6Var4.f(E0);
                                        if (sparseArray3 == null) {
                                            sparseArray3 = new SparseArray();
                                            xo6Var4.k(E0, sparseArray3);
                                        }
                                        TLRPC.MessageReplyHeader messageReplyHeader2 = dwcVar.message.reply_to;
                                        int i11 = messageReplyHeader2.reply_to_top_id;
                                        if (i11 == 0) {
                                            i11 = messageReplyHeader2.reply_to_msg_id;
                                        }
                                        vfc vfcVar = (vfc) sparseArray3.get(i11);
                                        if (vfcVar == null) {
                                            vfcVar = new vfc();
                                            sparseArray3.put(i11, vfcVar);
                                        }
                                        cic cicVar = dwcVar.message.from_id;
                                        if (cicVar != null) {
                                            xo6Var2 = xo6Var3;
                                            vfcVar.recent_repliers.add(0, cicVar);
                                        } else {
                                            xo6Var2 = xo6Var3;
                                        }
                                        b = 1;
                                        vfcVar.replies++;
                                    } else {
                                        xo6Var2 = xo6Var3;
                                        b = 1;
                                    }
                                    xo6 xo6Var5 = xo6Var4;
                                    TLRPC.Message message5 = dwcVar.message;
                                    sparseArray2.put(message5.id, message5);
                                    Utilities.d.b(new oda(vfaVar2, dwcVar, b));
                                    arrayList8.remove(i10);
                                    int i12 = i10 - 1;
                                    if (dwcVar.message.pinned) {
                                        arrayList4 = arrayList8;
                                        xo6Var = xo6Var2;
                                        arrayList3 = arrayList9;
                                        vfaVar = vfaVar2;
                                        Utilities.d.b(new pda(vfaVar2, dwcVar, W1, (byte) 1));
                                    } else {
                                        vfaVar = vfaVar2;
                                        arrayList4 = arrayList8;
                                        xo6Var = xo6Var2;
                                        arrayList3 = arrayList9;
                                    }
                                    xo6Var4 = xo6Var5;
                                    i10 = i12;
                                } else {
                                    vfaVar = vfaVar2;
                                    xo6Var = xo6Var3;
                                    ArrayList<zsc> arrayList10 = arrayList8;
                                    arrayList3 = arrayList9;
                                    if (zscVar instanceof iwc) {
                                        TLRPC.Message message6 = ((iwc) zscVar).message;
                                        sparseArray2.put(message6.id, message6);
                                        arrayList10.remove(i10);
                                        i10--;
                                        arrayList4 = arrayList10;
                                        i6 = 1;
                                        z6 = true;
                                    } else if (zscVar instanceof dxc) {
                                        q99 f = q99.f(vfaVar.currentAccount);
                                        if (arrayList6.isEmpty()) {
                                            O1 = null;
                                            i5 = 0;
                                        } else {
                                            i5 = 0;
                                            O1 = xa7.O1(((xa7) arrayList6.get(0)).k);
                                        }
                                        if (arrayList6.isEmpty()) {
                                            valueOf = null;
                                        } else {
                                            valueOf = Integer.valueOf(xa7.N1(((xa7) arrayList6.get(i5)).k));
                                        }
                                        f.j(zscVar, O1, valueOf.intValue());
                                        TLRPC.Message message7 = ((dxc) zscVar).message;
                                        sparseArray2.put(message7.id, message7);
                                        arrayList10.remove(i10);
                                        i10--;
                                        arrayList4 = arrayList10;
                                    } else {
                                        arrayList4 = arrayList10;
                                    }
                                }
                                i6 = 1;
                            }
                            i6 = 1;
                            z6 = false;
                        }
                        i10 += i6;
                        i9 = i6;
                        xo6Var3 = xo6Var;
                        arrayList8 = arrayList4;
                        arrayList9 = arrayList3;
                        z5 = z4;
                    }
                    final boolean z7 = z5;
                    int i13 = i9;
                    xo6 xo6Var6 = xo6Var3;
                    ArrayList arrayList11 = arrayList9;
                    if (!arrayList11.isEmpty()) {
                        vfaVar.getMessagesStorage().k1(arrayList11, i13);
                    }
                    char c2 = 3;
                    char c3 = 4;
                    if (xo6Var4 != null) {
                        vfaVar.getMessagesStorage().f1(null, null, xo6Var4, i13);
                        yv7 notificationCenter = vfaVar.getNotificationCenter();
                        Object[] objArr = new Object[4];
                        i2 = 0;
                        objArr[0] = null;
                        objArr[i13] = null;
                        objArr[2] = xo6Var4;
                        objArr[3] = Boolean.TRUE;
                        notificationCenter.k(80, objArr);
                    } else {
                        i2 = 0;
                    }
                    int[] iArr = new int[i13];
                    iArr[i2] = i2;
                    final int[] iArr2 = {i2};
                    final ArrayList arrayList12 = new ArrayList();
                    int i14 = 0;
                    while (i14 < arrayList6.size()) {
                        xa7 xa7Var2 = (xa7) arrayList6.get(i14);
                        String str3 = (String) arrayList7.get(i14);
                        TLRPC.Message message8 = xa7Var2.k;
                        int i15 = message8.id;
                        char c4 = c2;
                        final ArrayList arrayList13 = new ArrayList();
                        final vfa vfaVar3 = vfaVar;
                        final int[] iArr3 = iArr;
                        Integer num = (Integer) xo6Var6.f(message8.random_id);
                        if (num != null && (message = (TLRPC.Message) sparseArray2.get(num.intValue())) != null) {
                            xa7.E0(message);
                            arrayList13.add(message);
                            if ((message.flags & 33554432) != 0) {
                                TLRPC.Message message9 = xa7Var2.k;
                                c = c3;
                                message9.ttl_period = message.ttl_period;
                                message9.flags |= 33554432;
                            } else {
                                c = c3;
                            }
                            if (tLMethod instanceof TLRPC.TL_messages_sendMedia) {
                                xa7Var = xa7Var2;
                                ArrayList arrayList14 = arrayList7;
                                sparseArray = sparseArray2;
                                i3 = i15;
                                i4 = i14;
                                message2 = message8;
                                arrayList2 = arrayList12;
                                message3 = message;
                                vfaVar3.y0((xa7) arrayList6.get(0), message3, message.id, arrayList14, false, -1, message.params);
                                arrayList = arrayList14;
                            } else {
                                i3 = i15;
                                i4 = i14;
                                xa7Var = xa7Var2;
                                message2 = message8;
                                arrayList = arrayList7;
                                sparseArray = sparseArray2;
                                arrayList2 = arrayList12;
                                message3 = message;
                                vfaVar3.y0(xa7Var, message3, message3.id, Collections.singletonList(str3), false, -1, message3.params);
                            }
                            final int t1 = xa7Var.t1();
                            message2.id = message3.id;
                            int i16 = message3.quick_reply_shortcut_id;
                            message2.quick_reply_shortcut_id = i16;
                            if (i16 != 0) {
                                message2.flags |= 1073741824;
                            }
                            final long j = message3.grouped_id;
                            if (!z7) {
                                Integer num2 = (Integer) vfaVar3.getMessagesController().V.get(Long.valueOf(message3.dialog_id));
                                if (num2 == null) {
                                    num2 = Integer.valueOf(vfaVar3.getMessagesStorage().V(message3.dialog_id, message3.out));
                                    vfaVar3.getMessagesController().V.put(Long.valueOf(message3.dialog_id), num2);
                                }
                                if (num2.intValue() < message3.id) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                message3.unread = z3;
                            }
                            iArr3[0] = iArr3[0] + 1;
                            arrayList2.add(Integer.valueOf(i3));
                            vfaVar3.getStatsController().i(a.f(), 1, 1);
                            message2.send_state = 0;
                            message2.errorAllowedPriceStars = 0L;
                            message2.errorNewPriceStars = 0L;
                            yv7 notificationCenter2 = vfaVar3.getNotificationCenter();
                            Integer valueOf2 = Integer.valueOf(i3);
                            Integer valueOf3 = Integer.valueOf(message2.id);
                            Long valueOf4 = Long.valueOf(message2.dialog_id);
                            Long valueOf5 = Long.valueOf(j);
                            Integer valueOf6 = Integer.valueOf(t1);
                            Boolean valueOf7 = Boolean.valueOf(z6);
                            Object[] objArr2 = new Object[7];
                            objArr2[0] = valueOf2;
                            objArr2[1] = valueOf3;
                            objArr2[2] = message2;
                            objArr2[c4] = valueOf4;
                            objArr2[c] = valueOf5;
                            objArr2[5] = valueOf6;
                            objArr2[6] = valueOf7;
                            notificationCenter2.k(21, objArr2);
                            yv7 notificationCenter3 = vfaVar3.getNotificationCenter();
                            Integer valueOf8 = Integer.valueOf(i3);
                            Integer valueOf9 = Integer.valueOf(message2.id);
                            Long valueOf10 = Long.valueOf(message2.dialog_id);
                            Long valueOf11 = Long.valueOf(j);
                            Integer valueOf12 = Integer.valueOf(t1);
                            Boolean valueOf13 = Boolean.valueOf(z6);
                            Object[] objArr3 = new Object[7];
                            objArr3[0] = valueOf8;
                            objArr3[1] = valueOf9;
                            objArr3[2] = message2;
                            objArr3[c4] = valueOf10;
                            objArr3[c] = valueOf11;
                            objArr3[5] = valueOf12;
                            objArr3[6] = valueOf13;
                            notificationCenter3.k(22, objArr3);
                            is3 is3Var = vfaVar3.getMessagesStorage().a;
                            final TLRPC.Message message10 = message2;
                            arrayList12 = arrayList2;
                            Runnable runnable = new Runnable() {
                                @Override
                                public final void run() {
                                    throw new UnsupportedOperationException("Method not decompiled: defpackage.yea.run():void");
                                }
                            };
                            vfaVar = vfaVar3;
                            is3Var.b(runnable);
                            i14 = i4 + 1;
                            c2 = c4;
                            iArr = iArr3;
                            sparseArray2 = sparseArray;
                            c3 = c;
                            arrayList7 = arrayList;
                            xo6Var6 = xo6Var6;
                        } else {
                            vfaVar = vfaVar3;
                            z2 = z7;
                            z = true;
                            Utilities.d.b(new qda(vfaVar, ezcVar, (byte) 1));
                            r8 = z2;
                        }
                    }
                    z2 = z7;
                    z = false;
                    Utilities.d.b(new qda(vfaVar, ezcVar, (byte) 1));
                    r8 = z2;
                } else {
                    r8 = z5;
                    i = 2;
                    qk.c0(vfaVar.currentAccount, tL_error, null, tLMethod, new Object[0]);
                    z = true;
                }
                if (z) {
                    int i17 = 0;
                    while (i17 < arrayList6.size()) {
                        xa7 xa7Var3 = (xa7) arrayList6.get(i17);
                        TLRPC.Message message11 = xa7Var3.k;
                        vfaVar.getMessagesStorage().R0(r8, message11);
                        int i18 = i;
                        message11.send_state = i18;
                        if (r8 == 0 && tL_error != null && (str = tL_error.text) != null && str.startsWith("ALLOW_PAYMENT_REQUIRED_")) {
                            o5b.v(vfaVar.currentAccount, false);
                            message11.errorAllowedPriceStars = o5b.l(tLMethod);
                            message11.errorNewPriceStars = Long.parseLong(tL_error.text.substring(23));
                            o5b.v(vfaVar.currentAccount, false).e0(Arrays.asList(xa7Var3));
                            vfaVar.getMessagesStorage().d2(xa7.E0(message11), message11);
                        }
                        vfaVar.getNotificationCenter().k(23, Integer.valueOf(message11.id));
                        vfaVar.c0(message11.id);
                        vfaVar.h0(message11.id, r8);
                        i17++;
                        i = i18;
                    }
                    return;
                }
                return;
            case 1:
                vfa vfaVar4 = (vfa) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLRPC.Message message12 = (TLRPC.Message) this.h;
                TLObject tLObject2 = (TLObject) this.d;
                xa7 xa7Var4 = (xa7) this.n;
                boolean z8 = this.e;
                TLMethod tLMethod2 = (TLMethod) this.f;
                if (tL_error2 == null) {
                    String str4 = message12.attachPath;
                    ezc ezcVar2 = (ezc) tLObject2;
                    ArrayList<zsc> arrayList15 = ezcVar2.updates;
                    message12.send_state = 0;
                    ArrayList arrayList16 = new ArrayList();
                    arrayList16.add(message12);
                    vfaVar4.getMessagesStorage().o1(arrayList16, false, true, false, 0, false, 0, 0L);
                    tte tteVar = vfaVar4.getMessagesController().m4;
                    TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) tteVar.e.f(tte.q(message12.id, -message12.dialog_id));
                    if (tL_forumTopic != null) {
                        tL_forumTopic.topMessage = message12;
                        tteVar.z(-message12.dialog_id, true);
                    }
                    Utilities.d.b(new ffa(vfaVar4, ezcVar2, message12, z8, (byte) 0));
                    return;
                }
                qk.c0(vfaVar4.currentAccount, tL_error2, null, tLMethod2, new Object[0]);
                vfaVar4.h0(message12.id, z8);
                vfaVar4.k0(xa7Var4);
                return;
            case 2:
                ((hi2) this.b).l0((TLRPC.TL_error) this.c, (TLObject) this.d, (int[]) this.n, (ArrayList) this.h, this.e, (qzc) this.f);
                return;
            case 3:
                rz4 rz4Var = (rz4) this.b;
                nz4 nz4Var = (nz4) this.c;
                boolean z9 = this.e;
                int[] iArr4 = (int[]) this.d;
                nz4 nz4Var2 = (nz4) this.h;
                qz4[] qz4VarArr2 = (qz4[]) this.n;
                Object[] objArr4 = (Object[]) this.f;
                ArrayList arrayList17 = rz4Var.c;
                rz4Var.f = false;
                if (nz4Var != null && (z9 || iArr4.length > 0)) {
                    if (nz4Var2 != null) {
                        rz4Var.d = nz4Var;
                    }
                    for (int i19 = 0; i19 < qz4VarArr2.length; i19++) {
                        if (arrayList17.contains(qz4VarArr2[i19])) {
                            qz4 qz4Var = qz4VarArr2[i19];
                            Object obj = objArr4[i19];
                            qz4Var.a(nz4Var, iArr4);
                        }
                    }
                    for (qz4 qz4Var2 : (qz4[]) arrayList17.toArray(new qz4[0])) {
                        int i20 = 0;
                        while (true) {
                            if (i20 < qz4VarArr2.length) {
                                if (qz4VarArr2[i20] != qz4Var2) {
                                    i20++;
                                }
                            } else {
                                i20 = -1;
                            }
                        }
                        if (i20 < 0 && arrayList17.contains(qz4Var2)) {
                            qz4Var2.a(nz4Var, iArr4);
                        }
                    }
                }
                rz4Var.e();
                return;
            case 4:
                k77 k77Var = (k77) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                ewb ewbVar = (ewb) this.h;
                boolean z10 = this.e;
                qzc qzcVar = (qzc) this.n;
                t0e t0eVar = (t0e) this.f;
                int i21 = k77Var.k;
                ArrayList arrayList18 = k77Var.e;
                e eVar = k77Var.g;
                if (eVar != null && eVar.getParentActivity() != null) {
                    if (tL_error3 == null) {
                        jzc jzcVar = (jzc) tLObject3;
                        if (!jzcVar.chats.isEmpty()) {
                            gj7.w1(i21).j3(0, jzcVar.chats.get(0).id, true);
                        }
                        int i22 = 0;
                        while (true) {
                            if (i22 < arrayList18.size()) {
                                if (((ewb) arrayList18.get(i22)).user_id == ewbVar.user_id) {
                                    arrayList18.remove(i22);
                                } else {
                                    i22++;
                                }
                            }
                        }
                        vc vcVar = k77Var.f;
                        k77 k77Var2 = (k77) vcVar.d;
                        int i23 = 0;
                        while (true) {
                            arrayList5 = k77Var2.c;
                            if (i23 < arrayList5.size()) {
                                if (((ewb) arrayList5.get(i23)).user_id == ewbVar.user_id) {
                                    i7 = i23;
                                } else {
                                    i23++;
                                }
                            } else {
                                i7 = -1;
                            }
                        }
                        if (i7 >= 0) {
                            arrayList5.remove(i7);
                            vcVar.s((!((k77) vcVar.d).B ? 1 : 0) + i7);
                            if (arrayList5.isEmpty()) {
                                vcVar.s(1);
                            }
                        }
                        k77Var.f(k77Var.t, false, true);
                        if (z10) {
                            z31 z31Var = new z31(eVar.getParentActivity(), eVar.getResourceProvider());
                            cg0 cg0Var = z31Var.a;
                            cg0Var.setRoundRadius(nm.M(15.0f));
                            cg0Var.g(qzcVar, new sd0(0, qzcVar));
                            String k = n6f.k(qzcVar, true);
                            if (k77Var.a) {
                                a0 = ki6.a0("HasBeenAddedToChannel", null, 2131749006, k);
                            } else {
                                a0 = ki6.a0("HasBeenAddedToGroup", null, 2131749005, k);
                            }
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                            int indexOf = a0.indexOf(k);
                            spannableStringBuilder.setSpan(new a3f(nm.o()), indexOf, k.length() + indexOf, 18);
                            z31Var.b.setText(spannableStringBuilder);
                            if (arrayList18.isEmpty()) {
                                n41.g(eVar, z31Var, 2750).j();
                            } else {
                                n41.f(k77Var.h, z31Var, 2750).j();
                            }
                        }
                        r6 y = eVar.getActionBar().y();
                        if (TextUtils.isEmpty(k77Var.t) && k77Var.l) {
                            r7 i24 = y.i(0);
                            if (arrayList18.isEmpty()) {
                                i8 = 8;
                            } else {
                                i8 = 0;
                            }
                            i24.setVisibility(i8);
                            return;
                        }
                        return;
                    }
                    qk.c0(i21, tL_error3, eVar, t0eVar, new Object[0]);
                    return;
                }
                return;
            case 5:
                eta etaVar = (eta) this.b;
                TLObject tLObject4 = (TLObject) this.d;
                s7c s7cVar = (s7c) this.h;
                mo9 mo9Var = (mo9) this.n;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.c;
                boolean z11 = this.e;
                String str5 = (String) this.f;
                if (tLObject4 instanceof ezc) {
                    Utilities.d.b(new yma(etaVar, s7cVar.matched_subscription_id, (ezc) tLObject4, "none", (byte) 5));
                    mo9Var.a("ok");
                    return;
                }
                if (tL_error4 != null) {
                    str2 = tL_error4.text;
                } else {
                    str2 = null;
                }
                etaVar.v("confirmSimBindNative error " + str2);
                Utilities.d.b(new xna((byte) 7, etaVar, tL_error4, "none"));
                if ("SIM_BIND_STORE_FAILED".equals(str2) && z11) {
                    etaVar.u(null);
                    Utilities.d.c(new xx8(etaVar, str5, s7cVar, mo9Var), 2000L);
                    return;
                } else if ("SIM_BIND_STRONG_PRIMARY_EXISTS".equals(str2)) {
                    mo9Var.a("strong_primary");
                    return;
                } else if (!"SIM_BIND_NATIVE_REJECTED".equals(str2) && !"SIM_BIND_UNAVAILABLE".equals(str2)) {
                    if (str2 == null) {
                        str2 = "error";
                    }
                    mo9Var.a(str2);
                    return;
                } else {
                    mo9Var.a("fallback");
                    return;
                }
            case 6:
                ArrayList arrayList19 = (ArrayList) this.h;
                e eVar2 = (e) this.c;
                yv1 yv1Var = (yv1) this.d;
                TLRPC.Document document2 = (TLRPC.Document) this.n;
                boolean z12 = this.e;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) this.f;
                arrayList19.add(new uu6(0, ((File) this.b).getAbsolutePath(), 0, false, 0, 0));
                PhotoViewer.s0().U1(eVar2.getParentActivity(), null, eVar2.getResourceProvider());
                PhotoViewer.s0().p1(arrayList19, 0, 11, false, new Object(), yv1Var);
                PhotoViewer s0 = PhotoViewer.s0();
                if (z12) {
                    document = document2;
                } else {
                    document = null;
                }
                s0.U(document2, document, false, null);
                my2 e = my2.e();
                if (z12) {
                    tL_messages_stickerSet = tL_messages_stickerSet2;
                }
                e.T = tL_messages_stickerSet;
                return;
            default:
                ((q2f) this.b).B0((TLRPC.TL_error) this.c, this.e, (TLObject) this.d, (byte[]) this.h, (String) this.n, (q3d) this.f);
                return;
        }
    }

    public gea(rz4 rz4Var, nz4 nz4Var, boolean z, int[] iArr, nz4 nz4Var2, qz4[] qz4VarArr, nz4 nz4Var3, Object[] objArr) {
        this.b = rz4Var;
        this.c = nz4Var;
        this.e = z;
        this.d = iArr;
        this.h = nz4Var2;
        this.n = qz4VarArr;
        this.f = objArr;
    }

    public gea(k77 k77Var, TLRPC.TL_error tL_error, TLObject tLObject, ewb ewbVar, boolean z, qzc qzcVar, t0e t0eVar) {
        this.b = k77Var;
        this.c = tL_error;
        this.d = tLObject;
        this.h = ewbVar;
        this.e = z;
        this.n = qzcVar;
        this.f = t0eVar;
    }

    public gea(vfa vfaVar, TLRPC.TL_error tL_error, TLObject tLObject, boolean z, ArrayList arrayList, ArrayList arrayList2, TLMethod tLMethod) {
        this.b = vfaVar;
        this.c = tL_error;
        this.d = tLObject;
        this.e = z;
        this.h = arrayList;
        this.n = arrayList2;
        this.f = tLMethod;
    }

    public gea(vfa vfaVar, TLRPC.TL_error tL_error, TLRPC.Message message, TLObject tLObject, xa7 xa7Var, String str, HashMap hashMap, boolean z, TLMethod tLMethod) {
        this.b = vfaVar;
        this.c = tL_error;
        this.h = message;
        this.d = tLObject;
        this.n = xa7Var;
        this.e = z;
        this.f = tLMethod;
    }

    public gea(eta etaVar, TLObject tLObject, s7c s7cVar, mo9 mo9Var, TLRPC.TL_error tL_error, boolean z, String str) {
        this.b = etaVar;
        this.d = tLObject;
        this.h = s7cVar;
        this.n = mo9Var;
        this.c = tL_error;
        this.e = z;
        this.f = str;
    }

    public gea(q2f q2fVar, TLRPC.TL_error tL_error, boolean z, TLObject tLObject, byte[] bArr, String str, q3d q3dVar) {
        this.b = q2fVar;
        this.c = tL_error;
        this.e = z;
        this.d = tLObject;
        this.h = bArr;
        this.n = str;
        this.f = q3dVar;
    }

    public gea(File file, ArrayList arrayList, e eVar, yv1 yv1Var, TLRPC.Document document, boolean z, TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        this.b = file;
        this.h = arrayList;
        this.c = eVar;
        this.d = yv1Var;
        this.n = document;
        this.e = z;
        this.f = tL_messages_stickerSet;
    }
}
