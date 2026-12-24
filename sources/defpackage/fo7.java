package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_channels_checkUsername;
import org.telegram.tlgen.TLMethod_messages_getMyStickers;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;
public final class fo7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public fo7(my0 my0Var, TLObject tLObject, String[] strArr, TLRPC.TL_error tL_error, ef efVar) {
        this.a = (byte) 8;
        this.b = my0Var;
        this.d = tLObject;
        this.e = strArr;
        this.c = tL_error;
        this.f = efVar;
    }

    private final void a() {
        yd2 yd2Var = (yd2) this.b;
        String str = (String) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLObject tLObject = (TLObject) this.e;
        TLMethod_channels_checkUsername tLMethod_channels_checkUsername = (TLMethod_channels_checkUsername) this.f;
        yd2Var.l0 = 0;
        String str2 = yd2Var.m0;
        if (str2 != null && str2.equals(str)) {
            if (tL_error == null) {
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    yd2Var.h.setText(xo6.a0("LinkAvailable", null, 2131748560, str));
                    yd2Var.h.setTextColorByKey(l8c.q6);
                    yd2Var.o0 = true;
                    return;
                }
            } else if ("USERNAME_INVALID".equals(tL_error.text) && tLMethod_channels_checkUsername.username.length() == 4) {
                yd2Var.h.setText(xo6.M0(2131743100, null));
                n9c.X(yd2Var.h.getTextView(), l8c.j7, null);
                yd2Var.o0 = false;
            }
            if (tL_error != null) {
                if ("USERNAME_PURCHASE_AVAILABLE".equals(tL_error.text)) {
                    int length = tLMethod_channels_checkUsername.username.length();
                    sd2 sd2Var = yd2Var.h;
                    if (length == 4) {
                        sd2Var.setText(xo6.M0(2131743099, null));
                    } else {
                        sd2Var.setText(xo6.M0(2131743103, null));
                    }
                    n9c.X(yd2Var.h.getTextView(), l8c.z6, null);
                } else if ("CHANNELS_ADMIN_PUBLIC_TOO_MUCH".equals(tL_error.text)) {
                    yd2Var.g0 = false;
                    yd2Var.n0();
                }
                yd2Var.o0 = false;
            }
            yd2Var.h.setText(xo6.M0(2131748548, null));
            yd2Var.h.setTextColorByKey(l8c.j7);
            yd2Var.o0 = false;
        }
    }

    private final void b() {
        pk2 pk2Var = (pk2) this.b;
        ArrayList arrayList = (ArrayList) this.d;
        mv6 mv6Var = (mv6) this.e;
        ArrayList arrayList2 = (ArrayList) this.f;
        ArrayList arrayList3 = (ArrayList) this.c;
        wda wdaVar = pk2Var.h;
        qk2 qk2Var = pk2Var.H;
        if (qk2Var.r1) {
            pk2Var.s = false;
            pk2Var.d = arrayList;
            pk2Var.e = mv6Var;
            pk2Var.f = arrayList2;
            wdaVar.f(arrayList, null);
            if (!hh2.T(qk2Var.n)) {
                ArrayList arrayList4 = wdaVar.g;
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
            }
            int i = pk2Var.r;
            pk2Var.f();
            if (pk2Var.r > i) {
                qk2Var.K0(i);
            }
            if (!wdaVar.e() && pk2Var.r == 0) {
                qk2Var.b.e(false, true);
            }
        }
    }

    private final void c() {
        p13 p13Var = (p13) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLObject tLObject = (TLObject) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        TLMethod_messages_getMyStickers tLMethod_messages_getMyStickers = (TLMethod_messages_getMyStickers) this.f;
        if (tL_error == null && (tLObject instanceof TLRPC.TL_messages_myStickers)) {
            TLRPC.TL_messages_myStickers tL_messages_myStickers = (TLRPC.TL_messages_myStickers) tLObject;
            ArrayList<TLRPC.StickerSetCovered> arrayList2 = tL_messages_myStickers.sets;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                TLRPC.StickerSetCovered stickerSetCovered = arrayList2.get(i);
                i++;
                TLRPC.StickerSetCovered stickerSetCovered2 = stickerSetCovered;
                TLRPC.StickerSet stickerSet = stickerSetCovered2.set;
                if (!stickerSet.emojis && !stickerSet.masks) {
                    TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                    tL_inputStickerSetID.id = stickerSetCovered2.set.id;
                    TLRPC.TL_messages_stickerSet o0 = x57.e0(p13Var.r).o0(tL_inputStickerSetID, true);
                    if (o0 == null || o0.documents.size() < 120) {
                        arrayList.add(stickerSetCovered2);
                    }
                }
            }
            if (tL_messages_myStickers.sets.size() == tLMethod_messages_getMyStickers.limit) {
                tLMethod_messages_getMyStickers.offset_id = ((TLRPC.StickerSetCovered) y50.g(1, tL_messages_myStickers.sets)).set.id;
                ConnectionsManager.getInstance(p13Var.r).sendRequest(tLMethod_messages_getMyStickers, new eq0(p13Var, arrayList, tLMethod_messages_getMyStickers, (byte) 20));
            }
        }
    }

    private final void d() {
        DictationAsr.b0((String) this.b, (boolean[]) this.d, (pnc) this.e, (b73) this.f, (dt3) this.c);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fo7.run():void");
    }

    public fo7(byte b, Object obj, Object obj2, Object obj3, Object obj4, TLRPC.TL_error tL_error) {
        this.a = b;
        this.b = obj;
        this.c = tL_error;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public fo7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.c = obj5;
    }

    public fo7(TLObject tLObject, pq7 pq7Var, gx0 gx0Var, np0 np0Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 4;
        this.d = tLObject;
        this.b = pq7Var;
        this.e = gx0Var;
        this.f = np0Var;
        this.c = tL_error;
    }

    public fo7(TLRPC.TL_error tL_error, kyc kycVar, TLObject tLObject, pq7 pq7Var, kyc kycVar2, byte b) {
        this.a = b;
        this.c = tL_error;
        this.d = kycVar;
        this.e = tLObject;
        this.b = pq7Var;
        this.f = kycVar2;
    }

    public fo7(e eVar, String str, TLRPC.TL_error tL_error, TLObject tLObject, TLMethod tLMethod, byte b) {
        this.a = b;
        this.b = eVar;
        this.d = str;
        this.c = tL_error;
        this.e = tLObject;
        this.f = tLMethod;
    }
}
