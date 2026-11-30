package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
public final class vc7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public vc7(rv0 rv0Var, TLObject tLObject, String[] strArr, TLRPC.TL_error tL_error, id idVar) {
        this.a = (byte) 8;
        this.b = rv0Var;
        this.d = tLObject;
        this.e = strArr;
        this.c = tL_error;
        this.f = idVar;
    }

    private final void a() {
        kf2 kf2Var = (kf2) this.b;
        TL_account.Tl_chatThemes tl_chatThemes = (TL_account.Tl_chatThemes) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        ArrayList arrayList2 = (ArrayList) this.f;
        ve2 ve2Var = (ve2) this.c;
        jf2 jf2Var = kf2Var.f;
        jf2Var.e = tl_chatThemes.next_offset;
        jf2Var.a = tl_chatThemes.hash;
        jf2Var.b = System.currentTimeMillis();
        ArrayList arrayList3 = (ArrayList) jf2Var.d;
        if (arrayList3 == null) {
            jf2Var.d = new ArrayList(arrayList);
        } else {
            arrayList3.addAll(arrayList);
        }
        if (TextUtils.isEmpty(tl_chatThemes.next_offset)) {
            jf2Var.c = true;
        }
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (true) {
            String str = null;
            if (i2 >= size) {
                break;
            }
            Object obj = arrayList.get(i2);
            i2++;
            qz3 qz3Var = (qz3) obj;
            HashMap hashMap = kf2Var.e;
            atb atbVar = qz3Var.c;
            if (atbVar != null && (str = atbVar.b) == null) {
                str = atbVar.a;
            }
            hashMap.put(str, qz3Var);
        }
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            TLRPC.TL_chatThemeUniqueGift tL_chatThemeUniqueGift = (TLRPC.TL_chatThemeUniqueGift) obj2;
            kf2Var.r(ig3.n(tL_chatThemeUniqueGift.gift.theme_peer), tL_chatThemeUniqueGift.gift.slug);
        }
        ve2Var.onComplete(null);
    }

    private final void b() {
        kg2 kg2Var = (kg2) this.b;
        ArrayList arrayList = (ArrayList) this.d;
        ik6 ik6Var = (ik6) this.e;
        ArrayList arrayList2 = (ArrayList) this.f;
        ArrayList arrayList3 = (ArrayList) this.c;
        jz9 jz9Var = kg2Var.h;
        lg2 lg2Var = kg2Var.E;
        if (lg2Var.o1) {
            kg2Var.s = false;
            kg2Var.d = arrayList;
            kg2Var.e = ik6Var;
            kg2Var.f = arrayList2;
            jz9Var.f(arrayList, null);
            if (!gd2.T(lg2Var.n)) {
                ArrayList arrayList4 = jz9Var.g;
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
            }
            int i = kg2Var.r;
            kg2Var.f();
            if (kg2Var.r > i) {
                lg2Var.B0(i);
            }
            if (!jz9Var.e() && kg2Var.r == 0) {
                lg2Var.b.e(false, true);
            }
        }
    }

    private final void c() {
        cx2 cx2Var = (cx2) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLObject tLObject = (TLObject) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        TLRPC.TL_messages_getMyStickers tL_messages_getMyStickers = (TLRPC.TL_messages_getMyStickers) this.f;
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
                    TLRPC.TL_messages_stickerSet n0 = qu6.d0(cx2Var.r).n0(tL_inputStickerSetID, true);
                    if (n0 == null || n0.documents.size() < 120) {
                        arrayList.add(stickerSetCovered2);
                    }
                }
            }
            if (tL_messages_myStickers.sets.size() == tL_messages_getMyStickers.limit) {
                tL_messages_getMyStickers.offset_id = ((TLRPC.StickerSetCovered) b00.g(1, tL_messages_myStickers.sets)).set.id;
                ConnectionsManager.getInstance(cx2Var.r).sendRequest(tL_messages_getMyStickers, new fn0(cx2Var, arrayList, tL_messages_getMyStickers, (byte) 20));
            }
        }
    }

    private final void d() {
        b94 b94Var = (b94) this.b;
        TLObject tLObject = (TLObject) this.d;
        TLRPC.TL_getFactCheck tL_getFactCheck = (TLRPC.TL_getFactCheck) this.e;
        ArrayList arrayList = (ArrayList) this.f;
        HashMap hashMap = (HashMap) this.c;
        ArrayList arrayList2 = new ArrayList();
        if (tLObject instanceof Vector) {
            ArrayList<T> arrayList3 = ((Vector) tLObject).objects;
            for (int i = 0; i < arrayList3.size(); i++) {
                if (arrayList3.get(i) instanceof TLRPC.TL_factCheck) {
                    arrayList2.add((TLRPC.TL_factCheck) arrayList3.get(i));
                }
            }
        }
        HashMap hashMap2 = new HashMap();
        for (int i2 = 0; i2 < Math.min(tL_getFactCheck.msg_id.size(), arrayList2.size()); i2++) {
            Integer num = tL_getFactCheck.msg_id.get(i2);
            num.getClass();
            hashMap2.put(num, (TLRPC.TL_factCheck) arrayList2.get(i2));
        }
        int i3 = 0;
        for (int i4 = 0; i4 < tL_getFactCheck.msg_id.size(); i4++) {
            a94 a94Var = (a94) arrayList.get(i4);
            Integer num2 = tL_getFactCheck.msg_id.get(i4);
            num2.getClass();
            TLRPC.TL_factCheck tL_factCheck = (TLRPC.TL_factCheck) hashMap2.get(num2);
            ngc ngcVar = (ngc) hashMap.get(a94Var);
            if (tL_factCheck != null && !tL_factCheck.need_check && ngcVar != null) {
                ngcVar.a(tL_factCheck);
                i3++;
                b94Var.d.remove(a94Var);
            }
        }
        if (i3 > 0) {
            lq7.f(b94Var.a).k(lq7.C3, new Object[0]);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vc7.run():void");
    }

    public vc7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.c = obj5;
    }

    public vc7(Object obj, TLRPC.TL_error tL_error, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = tL_error;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public vc7(TLObject tLObject, ef7 ef7Var, ku0 ku0Var, nm0 nm0Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 4;
        this.d = tLObject;
        this.b = ef7Var;
        this.e = ku0Var;
        this.f = nm0Var;
        this.c = tL_error;
    }

    public vc7(TLRPC.TL_error tL_error, ngc ngcVar, TLObject tLObject, ef7 ef7Var, ngc ngcVar2, byte b) {
        this.a = b;
        this.c = tL_error;
        this.d = ngcVar;
        this.e = tLObject;
        this.b = ef7Var;
        this.f = ngcVar2;
    }

    public vc7(e eVar, String str, TLRPC.TL_error tL_error, TLObject tLObject, TLObject tLObject2, byte b) {
        this.a = b;
        this.b = eVar;
        this.d = str;
        this.c = tL_error;
        this.e = tLObject;
        this.f = tLObject2;
    }
}
