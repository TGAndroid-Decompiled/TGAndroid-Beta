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
public final class rn7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public rn7(ly0 ly0Var, TLObject tLObject, String[] strArr, TLRPC.TL_error tL_error, ef efVar) {
        this.a = (byte) 8;
        this.b = ly0Var;
        this.d = tLObject;
        this.e = strArr;
        this.c = tL_error;
        this.f = efVar;
    }

    private final void a() {
        xd2 xd2Var = (xd2) this.b;
        String str = (String) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLObject tLObject = (TLObject) this.e;
        TLMethod_channels_checkUsername tLMethod_channels_checkUsername = (TLMethod_channels_checkUsername) this.f;
        xd2Var.l0 = 0;
        String str2 = xd2Var.m0;
        if (str2 != null && str2.equals(str)) {
            if (tL_error == null) {
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    xd2Var.h.setText(uo6.a0("LinkAvailable", null, 2131748563, str));
                    xd2Var.h.setTextColorByKey(d7c.q6);
                    xd2Var.o0 = true;
                    return;
                }
            } else if ("USERNAME_INVALID".equals(tL_error.text) && tLMethod_channels_checkUsername.username.length() == 4) {
                xd2Var.h.setText(uo6.M0(2131743103, null));
                f8c.X(xd2Var.h.getTextView(), d7c.j7, null);
                xd2Var.o0 = false;
            }
            if (tL_error != null) {
                if ("USERNAME_PURCHASE_AVAILABLE".equals(tL_error.text)) {
                    int length = tLMethod_channels_checkUsername.username.length();
                    rd2 rd2Var = xd2Var.h;
                    if (length == 4) {
                        rd2Var.setText(uo6.M0(2131743102, null));
                    } else {
                        rd2Var.setText(uo6.M0(2131743106, null));
                    }
                    f8c.X(xd2Var.h.getTextView(), d7c.z6, null);
                } else if ("CHANNELS_ADMIN_PUBLIC_TOO_MUCH".equals(tL_error.text)) {
                    xd2Var.g0 = false;
                    xd2Var.n0();
                }
                xd2Var.o0 = false;
            }
            xd2Var.h.setText(uo6.M0(2131748551, null));
            xd2Var.h.setTextColorByKey(d7c.j7);
            xd2Var.o0 = false;
        }
    }

    private final void b() {
        nk2 nk2Var = (nk2) this.b;
        ArrayList arrayList = (ArrayList) this.d;
        jv6 jv6Var = (jv6) this.e;
        ArrayList arrayList2 = (ArrayList) this.f;
        ArrayList arrayList3 = (ArrayList) this.c;
        wca wcaVar = nk2Var.h;
        ok2 ok2Var = nk2Var.H;
        if (ok2Var.r1) {
            nk2Var.s = false;
            nk2Var.d = arrayList;
            nk2Var.e = jv6Var;
            nk2Var.f = arrayList2;
            wcaVar.f(arrayList, null);
            if (!fh2.T(ok2Var.n)) {
                ArrayList arrayList4 = wcaVar.g;
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
            }
            int i = nk2Var.r;
            nk2Var.f();
            if (nk2Var.r > i) {
                ok2Var.K0(i);
            }
            if (!wcaVar.e() && nk2Var.r == 0) {
                ok2Var.b.e(false, true);
            }
        }
    }

    private final void c() {
        n13 n13Var = (n13) this.b;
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
                    TLRPC.TL_messages_stickerSet o0 = i57.e0(n13Var.r).o0(tL_inputStickerSetID, true);
                    if (o0 == null || o0.documents.size() < 120) {
                        arrayList.add(stickerSetCovered2);
                    }
                }
            }
            if (tL_messages_myStickers.sets.size() == tLMethod_messages_getMyStickers.limit) {
                tLMethod_messages_getMyStickers.offset_id = ((TLRPC.StickerSetCovered) y50.g(1, tL_messages_myStickers.sets)).set.id;
                ConnectionsManager.getInstance(n13Var.r).sendRequest(tLMethod_messages_getMyStickers, new dq0(n13Var, arrayList, tLMethod_messages_getMyStickers, (byte) 20));
            }
        }
    }

    private final void d() {
        DictationAsr.b0((String) this.b, (boolean[]) this.d, (hmc) this.e, (z63) this.f, (bt3) this.c);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rn7.run():void");
    }

    public rn7(byte b, Object obj, Object obj2, Object obj3, Object obj4, TLRPC.TL_error tL_error) {
        this.a = b;
        this.b = obj;
        this.c = tL_error;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public rn7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.c = obj5;
    }

    public rn7(TLObject tLObject, cq7 cq7Var, fx0 fx0Var, mp0 mp0Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 4;
        this.d = tLObject;
        this.b = cq7Var;
        this.e = fx0Var;
        this.f = mp0Var;
        this.c = tL_error;
    }

    public rn7(TLRPC.TL_error tL_error, cxc cxcVar, TLObject tLObject, cq7 cq7Var, cxc cxcVar2, byte b) {
        this.a = b;
        this.c = tL_error;
        this.d = cxcVar;
        this.e = tLObject;
        this.b = cq7Var;
        this.f = cxcVar2;
    }

    public rn7(e eVar, String str, TLRPC.TL_error tL_error, TLObject tLObject, TLMethod tLMethod, byte b) {
        this.a = b;
        this.b = eVar;
        this.d = str;
        this.c = tL_error;
        this.e = tLObject;
        this.f = tLMethod;
    }
}
