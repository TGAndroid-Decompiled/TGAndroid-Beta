package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class hd5 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public hd5(gd6 gd6Var, TLObject tLObject, HashSet hashSet, TLRPC.TL_error tL_error) {
        this.a = (byte) 12;
        this.b = gd6Var;
        this.d = tLObject;
        this.c = hashSet;
        this.e = tL_error;
    }

    private final void a() {
        byte[] bArr = (byte[]) this.c;
        fc7 fc7Var = (fc7) this.d;
        ConcurrentHashMap concurrentHashMap = MediaController.K1;
        fc7 fc7Var2 = (fc7) ((MediaController) this.b).d0.remove((String) this.e);
        if (fc7Var2 != null) {
            int i = fc7Var2.K1;
            if (bArr != null && fc7Var2.I0() != null) {
                int i2 = 0;
                while (true) {
                    if (i2 >= fc7Var2.I0().attributes.size()) {
                        break;
                    }
                    TLRPC.DocumentAttribute documentAttribute = fc7Var2.I0().attributes.get(i2);
                    if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                        documentAttribute.waveform = bArr;
                        documentAttribute.flags |= 4;
                        break;
                    }
                    i2++;
                }
                TLRPC.TL_messages_messages tL_messages_messages = new TLRPC.TL_messages_messages();
                tL_messages_messages.messages.add(fc7Var2.k);
                en7.a0(i).l1(-1, 0, fc7Var.r1 ? 1 : 0, fc7.E0(fc7Var2.k), 0L, tL_messages_messages, false);
                xw7.f(i).k(xw7.o0, Long.valueOf(fc7.E0(fc7Var2.k)), ho4.t(fc7Var2));
            }
        }
    }

    private final void b() {
        ((uz6) this.b).e1(5, true, false, false, new rd((boolean[]) this.c, (ArrayList[]) this.d, (ly6) this.e, (byte) 27));
    }

    private final void c() {
        uz6 uz6Var = (uz6) this.b;
        String[] strArr = (String[]) this.c;
        rz6 rz6Var = (rz6) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        for (String str : strArr) {
            if (uz6Var.C1.get(str) != null) {
                return;
            }
        }
        rz6Var.c(null, arrayList);
    }

    private final void d() {
        ArrayList arrayList = (ArrayList) this.b;
        ArrayList arrayList2 = (ArrayList) this.c;
        taa taaVar = (taa) this.d;
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        String lowerCase = ((String) this.e).toLowerCase();
        for (int i = 0; i < arrayList.size(); i++) {
            if (((TLRPC.TL_messages_stickerSet) arrayList.get(i)).keywords != null) {
                ArrayList<TLRPC.TL_stickerKeyword> arrayList5 = ((TLRPC.TL_messages_stickerSet) arrayList.get(i)).keywords;
                for (int i2 = 0; i2 < arrayList5.size(); i2++) {
                    for (int i3 = 0; i3 < arrayList5.get(i2).keyword.size(); i3++) {
                        String str = arrayList5.get(i2).keyword.get(i3);
                        if (lowerCase.equals(str)) {
                            arrayList3.add(Long.valueOf(arrayList5.get(i2).document_id));
                        } else if (lowerCase.contains(str) || str.contains(lowerCase)) {
                            arrayList4.add(Long.valueOf(arrayList5.get(i2).document_id));
                        }
                    }
                }
            }
        }
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            if ((arrayList2.get(i4) instanceof TLRPC.TL_stickerSetFullCovered) && ((TLRPC.TL_stickerSetFullCovered) arrayList2.get(i4)).keywords != null) {
                ArrayList<TLRPC.TL_stickerKeyword> arrayList6 = ((TLRPC.TL_stickerSetFullCovered) arrayList2.get(i4)).keywords;
                for (int i5 = 0; i5 < arrayList6.size(); i5++) {
                    for (int i6 = 0; i6 < arrayList6.get(i5).keyword.size(); i6++) {
                        String str2 = arrayList6.get(i5).keyword.get(i6);
                        if (lowerCase.equals(str2)) {
                            arrayList3.add(Long.valueOf(arrayList6.get(i5).document_id));
                        } else if (lowerCase.contains(str2) || str2.contains(lowerCase)) {
                            arrayList4.add(Long.valueOf(arrayList6.get(i5).document_id));
                        }
                    }
                }
            }
        }
        arrayList3.addAll(arrayList4);
        taaVar.a(arrayList3);
    }

    private final void e() {
        i57 i57Var = (i57) this.b;
        mo9 mo9Var = (mo9) this.c;
        try {
            mo9Var.m(i57Var.b((g47) this.d, (rq6) this.e));
        } catch (RuntimeException e) {
            mo9Var.l(e);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hd5.run():void");
    }

    public hd5(gn6 gn6Var, TLObject tLObject, String str, TLRPC.TL_error tL_error) {
        this.a = (byte) 16;
        this.b = gn6Var;
        this.c = tLObject;
        this.e = str;
        this.d = tL_error;
    }

    public hd5(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public hd5(Object obj, String str, Serializable serializable, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.e = str;
        this.c = serializable;
        this.d = obj2;
    }

    public hd5(String str, ArrayList arrayList, ArrayList arrayList2, taa taaVar) {
        this.a = (byte) 27;
        this.e = str;
        this.b = arrayList;
        this.c = arrayList2;
        this.d = taaVar;
    }
}
