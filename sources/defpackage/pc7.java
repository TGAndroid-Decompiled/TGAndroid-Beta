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
public final class pc7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public pc7(qw0 qw0Var, TLObject tLObject, String[] strArr, TLRPC.TL_error tL_error, ie ieVar) {
        this.a = (byte) 8;
        this.b = qw0Var;
        this.d = tLObject;
        this.e = strArr;
        this.c = tL_error;
        this.f = ieVar;
    }

    private final void a() {
        gg2 gg2Var = (gg2) this.b;
        TL_account.Tl_chatThemes tl_chatThemes = (TL_account.Tl_chatThemes) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        ArrayList arrayList2 = (ArrayList) this.f;
        rf2 rf2Var = (rf2) this.c;
        fg2 fg2Var = gg2Var.f;
        fg2Var.e = tl_chatThemes.next_offset;
        fg2Var.a = tl_chatThemes.hash;
        fg2Var.b = System.currentTimeMillis();
        ArrayList arrayList3 = (ArrayList) fg2Var.d;
        if (arrayList3 == null) {
            fg2Var.d = new ArrayList(arrayList);
        } else {
            arrayList3.addAll(arrayList);
        }
        if (TextUtils.isEmpty(tl_chatThemes.next_offset)) {
            fg2Var.c = true;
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
            j04 j04Var = (j04) obj;
            HashMap hashMap = gg2Var.e;
            fsb fsbVar = j04Var.c;
            if (fsbVar != null && (str = fsbVar.b) == null) {
                str = fsbVar.a;
            }
            hashMap.put(str, j04Var);
        }
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            TLRPC.TL_chatThemeUniqueGift tL_chatThemeUniqueGift = (TLRPC.TL_chatThemeUniqueGift) obj2;
            gg2Var.r(fh3.n(tL_chatThemeUniqueGift.gift.theme_peer), tL_chatThemeUniqueGift.gift.slug);
        }
        rf2Var.onComplete(null);
    }

    private final void b() {
        gh2 gh2Var = (gh2) this.b;
        ArrayList arrayList = (ArrayList) this.d;
        zj6 zj6Var = (zj6) this.e;
        ArrayList arrayList2 = (ArrayList) this.f;
        ArrayList arrayList3 = (ArrayList) this.c;
        ky9 ky9Var = gh2Var.h;
        hh2 hh2Var = gh2Var.E;
        if (hh2Var.o1) {
            gh2Var.s = false;
            gh2Var.d = arrayList;
            gh2Var.e = zj6Var;
            gh2Var.f = arrayList2;
            ky9Var.f(arrayList, null);
            if (!de2.T(hh2Var.n)) {
                ArrayList arrayList4 = ky9Var.g;
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
            }
            int i = gh2Var.r;
            gh2Var.f();
            if (gh2Var.r > i) {
                hh2Var.C0(i);
            }
            if (!ky9Var.e() && gh2Var.r == 0) {
                hh2Var.b.e(false, true);
            }
        }
    }

    private final void c() {
        xx2 xx2Var = (xx2) this.b;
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
                    TLRPC.TL_messages_stickerSet n0 = iu6.d0(xx2Var.r).n0(tL_inputStickerSetID, true);
                    if (n0 == null || n0.documents.size() < 120) {
                        arrayList.add(stickerSetCovered2);
                    }
                }
            }
            if (tL_messages_myStickers.sets.size() == tL_messages_getMyStickers.limit) {
                tL_messages_getMyStickers.offset_id = ((TLRPC.StickerSetCovered) b10.g(1, tL_messages_myStickers.sets)).set.id;
                ConnectionsManager.getInstance(xx2Var.r).sendRequest(tL_messages_getMyStickers, new fo0(xx2Var, arrayList, tL_messages_getMyStickers, (byte) 20));
            }
        }
    }

    private final void d() {
        t94 t94Var = (t94) this.b;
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
            s94 s94Var = (s94) arrayList.get(i4);
            Integer num2 = tL_getFactCheck.msg_id.get(i4);
            num2.getClass();
            TLRPC.TL_factCheck tL_factCheck = (TLRPC.TL_factCheck) hashMap2.get(num2);
            rfc rfcVar = (rfc) hashMap.get(s94Var);
            if (tL_factCheck != null && !tL_factCheck.need_check && rfcVar != null) {
                rfcVar.a(tL_factCheck);
                i3++;
                t94Var.d.remove(s94Var);
            }
        }
        if (i3 > 0) {
            op7.f(t94Var.a).k(op7.C3, new Object[0]);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pc7.run():void");
    }

    public pc7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.c = obj5;
    }

    public pc7(Object obj, TLRPC.TL_error tL_error, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = tL_error;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public pc7(TLObject tLObject, ye7 ye7Var, kv0 kv0Var, nn0 nn0Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 4;
        this.d = tLObject;
        this.b = ye7Var;
        this.e = kv0Var;
        this.f = nn0Var;
        this.c = tL_error;
    }

    public pc7(TLRPC.TL_error tL_error, rfc rfcVar, TLObject tLObject, ye7 ye7Var, rfc rfcVar2, byte b) {
        this.a = b;
        this.c = tL_error;
        this.d = rfcVar;
        this.e = tLObject;
        this.b = ye7Var;
        this.f = rfcVar2;
    }

    public pc7(e eVar, String str, TLRPC.TL_error tL_error, TLObject tLObject, TLObject tLObject2, byte b) {
        this.a = b;
        this.b = eVar;
        this.d = str;
        this.c = tL_error;
        this.e = tLObject;
        this.f = tLObject2;
    }
}
