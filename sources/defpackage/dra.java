package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.TwoStepVerificationActivity;
public final class dra implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public dra(o6b o6bVar, Runnable runnable, r11 r11Var, TwoStepVerificationActivity twoStepVerificationActivity) {
        this.a = (byte) 14;
        this.b = runnable;
        this.c = r11Var;
        this.d = twoStepVerificationActivity;
    }

    private final void a() {
        fc7 fc7Var;
        int i1;
        lhb lhbVar = (lhb) this.b;
        TLObject tLObject = (TLObject) this.c;
        Runnable runnable = (Runnable) this.d;
        ohb ohbVar = lhbVar.q;
        ArrayList arrayList = lhbVar.G;
        ArrayList arrayList2 = lhbVar.i;
        ArrayList arrayList3 = lhbVar.H;
        lhbVar.F = 0;
        lhbVar.C = false;
        lhbVar.D = true;
        lhbVar.r = true;
        ArrayList arrayList4 = new ArrayList();
        if (tLObject instanceof Vector) {
            ArrayList<T> arrayList5 = ((Vector) tLObject).objects;
            int size = arrayList5.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList5.get(i);
                i++;
                arrayList4.add((TL_bots.botPreviewMedia) obj);
            }
        } else if (tLObject instanceof TL_bots.previewInfo) {
            TL_bots.previewInfo previewinfo = (TL_bots.previewInfo) tLObject;
            arrayList.clear();
            arrayList.addAll(previewinfo.lang_codes);
            arrayList4.addAll(previewinfo.media);
        } else {
            return;
        }
        ArrayList arrayList6 = new ArrayList(arrayList2);
        arrayList2.clear();
        arrayList3.clear();
        int size2 = arrayList4.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList4.get(i2);
            i2++;
            TL_bots.botPreviewMedia botpreviewmedia = (TL_bots.botPreviewMedia) obj2;
            fc7 fc7Var2 = new fc7(lhbVar.c, new khb(lhbVar, lhbVar.d, botpreviewmedia));
            int i3 = 0;
            while (true) {
                if (i3 < arrayList6.size()) {
                    if (pk7.s0(((fc7) arrayList6.get(i3)).l.media, botpreviewmedia.media)) {
                        fc7Var = (fc7) arrayList6.get(i3);
                        break;
                    }
                    i3++;
                } else {
                    fc7Var = null;
                    break;
                }
            }
            TLRPC.Message message = fc7Var2.k;
            if (fc7Var == null) {
                i1 = lhbVar.I;
                lhbVar.I = i1 + 1;
            } else {
                i1 = fc7Var.i1();
            }
            message.id = i1;
            fc7Var2.l.id = i1;
            fc7Var2.j = lhbVar;
            fc7Var2.s0(false);
            if (arrayList3.isEmpty()) {
                arrayList3.add(new ArrayList());
            }
            ((ArrayList) arrayList3.get(0)).add(Integer.valueOf(fc7Var2.i1()));
            arrayList2.add(fc7Var2);
        }
        bm.r(ohbVar);
        bm.g3(ohbVar);
        if (runnable != null) {
            bm.g3(runnable);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dra.run():void");
    }

    public dra(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
