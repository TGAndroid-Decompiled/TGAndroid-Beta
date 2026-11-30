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
public final class tb7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public tb7(rv0 rv0Var, TLObject tLObject, String[] strArr, TLRPC.TL_error tL_error, hd hdVar) {
        this.a = (byte) 8;
        this.b = rv0Var;
        this.d = tLObject;
        this.e = strArr;
        this.c = tL_error;
        this.f = hdVar;
    }

    private final void a() {
        jf2 jf2Var = (jf2) this.b;
        TL_account.Tl_chatThemes tl_chatThemes = (TL_account.Tl_chatThemes) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        ArrayList arrayList2 = (ArrayList) this.f;
        ue2 ue2Var = (ue2) this.c;
        if2 if2Var = jf2Var.f;
        if2Var.e = tl_chatThemes.next_offset;
        if2Var.a = tl_chatThemes.hash;
        if2Var.b = System.currentTimeMillis();
        ArrayList arrayList3 = (ArrayList) if2Var.d;
        if (arrayList3 == null) {
            if2Var.d = new ArrayList(arrayList);
        } else {
            arrayList3.addAll(arrayList);
        }
        if (TextUtils.isEmpty(tl_chatThemes.next_offset)) {
            if2Var.c = true;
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
            nz3 nz3Var = (nz3) obj;
            HashMap hashMap = jf2Var.e;
            srb srbVar = nz3Var.c;
            if (srbVar != null && (str = srbVar.b) == null) {
                str = srbVar.a;
            }
            hashMap.put(str, nz3Var);
        }
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            TLRPC.TL_chatThemeUniqueGift tL_chatThemeUniqueGift = (TLRPC.TL_chatThemeUniqueGift) obj2;
            jf2Var.r(fg3.n(tL_chatThemeUniqueGift.gift.theme_peer), tL_chatThemeUniqueGift.gift.slug);
        }
        ue2Var.onComplete(null);
    }

    private final void b() {
        jg2 jg2Var = (jg2) this.b;
        ArrayList arrayList = (ArrayList) this.d;
        ej6 ej6Var = (ej6) this.e;
        ArrayList arrayList2 = (ArrayList) this.f;
        ArrayList arrayList3 = (ArrayList) this.c;
        cy9 cy9Var = jg2Var.h;
        kg2 kg2Var = jg2Var.E;
        if (kg2Var.o1) {
            jg2Var.s = false;
            jg2Var.d = arrayList;
            jg2Var.e = ej6Var;
            jg2Var.f = arrayList2;
            cy9Var.f(arrayList, null);
            if (!fd2.T(kg2Var.n)) {
                ArrayList arrayList4 = cy9Var.g;
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
            }
            int i = jg2Var.r;
            jg2Var.f();
            if (jg2Var.r > i) {
                kg2Var.B0(i);
            }
            if (!cy9Var.e() && jg2Var.r == 0) {
                kg2Var.b.e(false, true);
            }
        }
    }

    private final void c() {
        ax2 ax2Var = (ax2) this.b;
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
                    TLRPC.TL_messages_stickerSet n0 = ot6.d0(ax2Var.r).n0(tL_inputStickerSetID, true);
                    if (n0 == null || n0.documents.size() < 120) {
                        arrayList.add(stickerSetCovered2);
                    }
                }
            }
            if (tL_messages_myStickers.sets.size() == tL_messages_getMyStickers.limit) {
                tL_messages_getMyStickers.offset_id = ((TLRPC.StickerSetCovered) b00.g(1, tL_messages_myStickers.sets)).set.id;
                ConnectionsManager.getInstance(ax2Var.r).sendRequest(tL_messages_getMyStickers, new fn0(ax2Var, arrayList, tL_messages_getMyStickers, (byte) 20));
            }
        }
    }

    private final void d() {
        z84 z84Var = (z84) this.b;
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
            y84 y84Var = (y84) arrayList.get(i4);
            Integer num2 = tL_getFactCheck.msg_id.get(i4);
            num2.getClass();
            TLRPC.TL_factCheck tL_factCheck = (TLRPC.TL_factCheck) hashMap2.get(num2);
            gfc gfcVar = (gfc) hashMap.get(y84Var);
            if (tL_factCheck != null && !tL_factCheck.need_check && gfcVar != null) {
                gfcVar.a(tL_factCheck);
                i3++;
                z84Var.d.remove(y84Var);
            }
        }
        if (i3 > 0) {
            ep7.f(z84Var.a).k(ep7.D3, new Object[0]);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tb7.run():void");
    }

    public tb7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.c = obj5;
    }

    public tb7(Object obj, TLRPC.TL_error tL_error, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = tL_error;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public tb7(TLObject tLObject, ce7 ce7Var, ku0 ku0Var, nm0 nm0Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 4;
        this.d = tLObject;
        this.b = ce7Var;
        this.e = ku0Var;
        this.f = nm0Var;
        this.c = tL_error;
    }

    public tb7(TLRPC.TL_error tL_error, gfc gfcVar, TLObject tLObject, ce7 ce7Var, gfc gfcVar2, byte b) {
        this.a = b;
        this.c = tL_error;
        this.d = gfcVar;
        this.e = tLObject;
        this.b = ce7Var;
        this.f = gfcVar2;
    }

    public tb7(e eVar, String str, TLRPC.TL_error tL_error, TLObject tLObject, TLObject tLObject2, byte b) {
        this.a = b;
        this.b = eVar;
        this.d = str;
        this.c = tL_error;
        this.e = tLObject;
        this.f = tLObject2;
    }
}
