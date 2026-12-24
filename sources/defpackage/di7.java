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
public final class di7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public di7(vw0 vw0Var, TLObject tLObject, String[] strArr, TLRPC.TL_error tL_error, de deVar) {
        this.a = (byte) 8;
        this.b = vw0Var;
        this.d = tLObject;
        this.e = strArr;
        this.c = tL_error;
        this.f = deVar;
    }

    private final void a() {
        tb2 tb2Var = (tb2) this.b;
        String str = (String) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLObject tLObject = (TLObject) this.e;
        TLMethod_channels_checkUsername tLMethod_channels_checkUsername = (TLMethod_channels_checkUsername) this.f;
        tb2Var.i0 = 0;
        String str2 = tb2Var.j0;
        if (str2 != null && str2.equals(str)) {
            if (tL_error == null) {
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    tb2Var.h.setText(wi6.a0("LinkAvailable", null, 2131748593, str));
                    tb2Var.h.setTextColorByKey(p0c.q6);
                    tb2Var.l0 = true;
                    return;
                }
            } else if ("USERNAME_INVALID".equals(tL_error.text) && tLMethod_channels_checkUsername.username.length() == 4) {
                tb2Var.h.setText(wi6.M0(2131743131, null));
                r1c.X(tb2Var.h.getTextView(), p0c.j7, null);
                tb2Var.l0 = false;
            }
            if (tL_error != null) {
                if ("USERNAME_PURCHASE_AVAILABLE".equals(tL_error.text)) {
                    int length = tLMethod_channels_checkUsername.username.length();
                    nb2 nb2Var = tb2Var.h;
                    if (length == 4) {
                        nb2Var.setText(wi6.M0(2131743130, null));
                    } else {
                        nb2Var.setText(wi6.M0(2131743134, null));
                    }
                    r1c.X(tb2Var.h.getTextView(), p0c.z6, null);
                } else if ("CHANNELS_ADMIN_PUBLIC_TOO_MUCH".equals(tL_error.text)) {
                    tb2Var.d0 = false;
                    tb2Var.g0();
                }
                tb2Var.l0 = false;
            }
            tb2Var.h.setText(wi6.M0(2131748581, null));
            tb2Var.h.setTextColorByKey(p0c.j7);
            tb2Var.l0 = false;
        }
    }

    private final void b() {
        ii2 ii2Var = (ii2) this.b;
        ArrayList arrayList = (ArrayList) this.d;
        kp6 kp6Var = (kp6) this.e;
        ArrayList arrayList2 = (ArrayList) this.f;
        ArrayList arrayList3 = (ArrayList) this.c;
        m6a m6aVar = ii2Var.h;
        ji2 ji2Var = ii2Var.E;
        if (ji2Var.o1) {
            ii2Var.s = false;
            ii2Var.d = arrayList;
            ii2Var.e = kp6Var;
            ii2Var.f = arrayList2;
            m6aVar.f(arrayList, null);
            if (!bf2.T(ji2Var.n)) {
                ArrayList arrayList4 = m6aVar.g;
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
            }
            int i = ii2Var.r;
            ii2Var.f();
            if (ii2Var.r > i) {
                ji2Var.D0(i);
            }
            if (!m6aVar.e() && ii2Var.r == 0) {
                ji2Var.b.e(false, true);
            }
        }
    }

    private final void c() {
        fz2 fz2Var = (fz2) this.b;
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
                    TLRPC.TL_messages_stickerSet o0 = uz6.e0(fz2Var.r).o0(tL_inputStickerSetID, true);
                    if (o0 == null || o0.documents.size() < 120) {
                        arrayList.add(stickerSetCovered2);
                    }
                }
            }
            if (tL_messages_myStickers.sets.size() == tLMethod_messages_getMyStickers.limit) {
                tLMethod_messages_getMyStickers.offset_id = ((TLRPC.StickerSetCovered) o40.h(1, tL_messages_myStickers.sets)).set.id;
                ConnectionsManager.getInstance(fz2Var.r).sendRequest(tLMethod_messages_getMyStickers, new mo0(fz2Var, arrayList, tLMethod_messages_getMyStickers, (byte) 20));
            }
        }
    }

    private final void d() {
        DictationAsr.b0((String) this.b, (boolean[]) this.d, (rfc) this.e, (ue3) this.f, (lp3) this.c);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.di7.run():void");
    }

    public di7(byte b, Object obj, Object obj2, Object obj3, Object obj4, TLRPC.TL_error tL_error) {
        this.a = b;
        this.b = obj;
        this.c = tL_error;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public di7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.c = obj5;
    }

    public di7(TLObject tLObject, pk7 pk7Var, pv0 pv0Var, un0 un0Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 4;
        this.d = tLObject;
        this.b = pk7Var;
        this.e = pv0Var;
        this.f = un0Var;
        this.c = tL_error;
    }

    public di7(TLRPC.TL_error tL_error, cqc cqcVar, TLObject tLObject, pk7 pk7Var, cqc cqcVar2, byte b) {
        this.a = b;
        this.c = tL_error;
        this.d = cqcVar;
        this.e = tLObject;
        this.b = pk7Var;
        this.f = cqcVar2;
    }

    public di7(e eVar, String str, TLRPC.TL_error tL_error, TLObject tLObject, TLMethod tLMethod, byte b) {
        this.a = b;
        this.b = eVar;
        this.d = str;
        this.c = tL_error;
        this.e = tLObject;
        this.f = tLMethod;
    }
}
