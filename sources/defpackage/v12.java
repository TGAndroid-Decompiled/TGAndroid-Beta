package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class v12 implements rjf {
    public final byte a;
    public final c22 b;
    public final gg7 c;
    public final int d;

    public v12(c22 c22Var, gg7 gg7Var, int i, byte b) {
        this.a = b;
        this.b = c22Var;
        this.c = gg7Var;
        this.d = i;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        String str;
        TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio;
        TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio2;
        byte b = this.a;
        boolean z = false;
        int i = this.d;
        gg7 gg7Var = this.c;
        c22 c22Var = this.b;
        switch (b) {
            case 0:
                kld kldVar = (kld) obj;
                jxb jxbVar = (jxb) obj2;
                c22Var.s0 = -1;
                c22Var.B0 = false;
                if (kldVar != null) {
                    gg7Var.o4(kldVar.users, false);
                    ArrayList<pmb> arrayList = kldVar.results;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        pmb pmbVar = arrayList.get(i2);
                        i2++;
                        pmb pmbVar2 = pmbVar;
                        if (pmbVar2 instanceof qmb) {
                            qmb qmbVar = (qmb) pmbVar2;
                            if (qmbVar.document != null) {
                                fac facVar = new fac();
                                facVar.out = true;
                                int i3 = c22Var.A0;
                                c22Var.A0 = i3 - 1;
                                facVar.id = i3;
                                facVar.peer_id = new TLObject();
                                ?? tLObject = new TLObject();
                                facVar.from_id = tLObject;
                                bnc bncVar = facVar.peer_id;
                                long e = zhf.h(i).e();
                                tLObject.user_id = e;
                                bncVar.user_id = e;
                                facVar.date = (int) (System.currentTimeMillis() / 1000);
                                facVar.message = "";
                                mfc mfcVar = new mfc();
                                facVar.media = mfcVar;
                                mfcVar.flags |= 3;
                                mfcVar.document = qmbVar.document;
                                facVar.flags |= 768;
                                ?? obj3 = new Object();
                                z77 z77Var = new z77(i, facVar, false, true);
                                obj3.e = z77Var;
                                TLRPC.Document I0 = z77Var.I0();
                                if (I0 != null) {
                                    int i4 = 0;
                                    while (true) {
                                        if (i4 < I0.attributes.size()) {
                                            if (I0.attributes.get(i4) instanceof TLRPC.TL_documentAttributeAudio) {
                                                tL_documentAttributeAudio = (TLRPC.TL_documentAttributeAudio) I0.attributes.get(i4);
                                            } else {
                                                i4++;
                                            }
                                        } else {
                                            tL_documentAttributeAudio = null;
                                        }
                                    }
                                    if (tL_documentAttributeAudio != null) {
                                        obj3.a = tL_documentAttributeAudio.performer;
                                        obj3.b = tL_documentAttributeAudio.title;
                                        obj3.c = (int) tL_documentAttributeAudio.duration;
                                        c22Var.e0.add(obj3);
                                    }
                                }
                            }
                        }
                    }
                    c22Var.z0 = kldVar.next_offset;
                    c22Var.v0 = !TextUtils.isEmpty(str);
                    c22Var.g0();
                    return;
                }
                return;
            default:
                pnd pndVar = (pnd) obj;
                jxb jxbVar2 = (jxb) obj2;
                ArrayList arrayList2 = c22Var.d0;
                c22Var.m0 = -1;
                c22Var.o0 = false;
                if (pndVar != null) {
                    gg7Var.o4(pndVar.users, false);
                    gg7Var.h4(pndVar.chats, false);
                    ArrayList<fac> arrayList3 = pndVar.messages;
                    int size2 = arrayList3.size();
                    int i5 = 0;
                    while (i5 < size2) {
                        fac facVar2 = arrayList3.get(i5);
                        i5++;
                        ?? obj4 = new Object();
                        z77 z77Var2 = new z77(i, facVar2, false, true);
                        obj4.e = z77Var2;
                        TLRPC.Document I02 = z77Var2.I0();
                        if (I02 != null) {
                            int i6 = 0;
                            while (true) {
                                if (i6 < I02.attributes.size()) {
                                    if (I02.attributes.get(i6) instanceof TLRPC.TL_documentAttributeAudio) {
                                        tL_documentAttributeAudio2 = (TLRPC.TL_documentAttributeAudio) I02.attributes.get(i6);
                                    } else {
                                        i6++;
                                    }
                                } else {
                                    tL_documentAttributeAudio2 = null;
                                }
                            }
                            if (tL_documentAttributeAudio2 != null) {
                                obj4.a = tL_documentAttributeAudio2.performer;
                                obj4.b = tL_documentAttributeAudio2.title;
                                obj4.c = (int) tL_documentAttributeAudio2.duration;
                                arrayList2.add(obj4);
                            }
                        }
                    }
                    int i7 = pndVar.next_rate;
                    c22Var.q0 = i7;
                    if (i7 != 0 || (pndVar.count > 0 && arrayList2.size() < pndVar.count)) {
                        z = true;
                    }
                    c22Var.r0 = z;
                    c22Var.g0();
                    return;
                }
                return;
        }
    }
}
