package defpackage;

import android.graphics.SurfaceTexture;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraSession;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
public final class cf7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public cf7(uw0 uw0Var, TLObject tLObject, String[] strArr, TLRPC.TL_error tL_error, wd wdVar) {
        this.a = (byte) 8;
        this.b = uw0Var;
        this.d = tLObject;
        this.e = strArr;
        this.c = tL_error;
        this.f = wdVar;
    }

    private final void a() {
        vg2 vg2Var = (vg2) this.b;
        TL_account.Tl_chatThemes tl_chatThemes = (TL_account.Tl_chatThemes) this.c;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        gg2 gg2Var = (gg2) this.f;
        ug2 ug2Var = vg2Var.f;
        ug2Var.e = tl_chatThemes.next_offset;
        ug2Var.a = tl_chatThemes.hash;
        ug2Var.b = System.currentTimeMillis();
        ArrayList arrayList3 = (ArrayList) ug2Var.d;
        if (arrayList3 == null) {
            ug2Var.d = new ArrayList(arrayList);
        } else {
            arrayList3.addAll(arrayList);
        }
        if (TextUtils.isEmpty(tl_chatThemes.next_offset)) {
            ug2Var.c = true;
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
            m14 m14Var = (m14) obj;
            HashMap hashMap = vg2Var.e;
            vwb vwbVar = m14Var.c;
            if (vwbVar != null && (str = vwbVar.b) == null) {
                str = vwbVar.a;
            }
            hashMap.put(str, m14Var);
        }
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            TLRPC.TL_chatThemeUniqueGift tL_chatThemeUniqueGift = (TLRPC.TL_chatThemeUniqueGift) obj2;
            vg2Var.r(ai3.n(tL_chatThemeUniqueGift.gift.theme_peer), tL_chatThemeUniqueGift.gift.slug);
        }
        gg2Var.onComplete(null);
    }

    private final void b() {
        vh2 vh2Var = (vh2) this.b;
        ArrayList arrayList = (ArrayList) this.c;
        qm6 qm6Var = (qm6) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        ArrayList arrayList3 = (ArrayList) this.f;
        u2a u2aVar = vh2Var.h;
        wh2 wh2Var = vh2Var.E;
        if (wh2Var.o1) {
            vh2Var.s = false;
            vh2Var.d = arrayList;
            vh2Var.e = qm6Var;
            vh2Var.f = arrayList2;
            u2aVar.f(arrayList, null);
            if (!se2.T(wh2Var.n)) {
                ArrayList arrayList4 = u2aVar.g;
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
            }
            int i = vh2Var.r;
            vh2Var.f();
            if (vh2Var.r > i) {
                wh2Var.C0(i);
            }
            if (!u2aVar.e() && vh2Var.r == 0) {
                wh2Var.b.e(false, true);
            }
        }
    }

    private final void c() {
        ty2 ty2Var = (ty2) this.b;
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
                    TLRPC.TL_messages_stickerSet n0 = yw6.d0(ty2Var.r).n0(tL_inputStickerSetID, true);
                    if (n0 == null || n0.documents.size() < 120) {
                        arrayList.add(stickerSetCovered2);
                    }
                }
            }
            if (tL_messages_myStickers.sets.size() == tL_messages_getMyStickers.limit) {
                tL_messages_getMyStickers.offset_id = ((TLRPC.StickerSetCovered) f10.g(1, tL_messages_myStickers.sets)).set.id;
                ConnectionsManager.getInstance(ty2Var.r).sendRequest(tL_messages_getMyStickers, new io0(ty2Var, arrayList, tL_messages_getMyStickers, (byte) 20));
            }
        }
    }

    private final void d() {
        ua4 ua4Var = (ua4) this.b;
        TLObject tLObject = (TLObject) this.c;
        TLRPC.TL_getFactCheck tL_getFactCheck = (TLRPC.TL_getFactCheck) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        HashMap hashMap = (HashMap) this.f;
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
            ta4 ta4Var = (ta4) arrayList.get(i4);
            Integer num2 = tL_getFactCheck.msg_id.get(i4);
            num2.getClass();
            TLRPC.TL_factCheck tL_factCheck = (TLRPC.TL_factCheck) hashMap2.get(num2);
            mkc mkcVar = (mkc) hashMap.get(ta4Var);
            if (tL_factCheck != null && !tL_factCheck.need_check && mkcVar != null) {
                mkcVar.a(tL_factCheck);
                i3++;
                ua4Var.d.remove(ta4Var);
            }
        }
        if (i3 > 0) {
            yt7.f(ua4Var.a).k(yt7.E3, new Object[0]);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cf7.run():void");
    }

    public cf7(byte b, Object obj, Object obj2, Object obj3, Object obj4, TLRPC.TL_error tL_error) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.c = tL_error;
    }

    public cf7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public cf7(CameraController cameraController, CameraSession cameraSession, Runnable runnable, SurfaceTexture surfaceTexture, Runnable runnable2) {
        this.a = (byte) 12;
        this.b = cameraController;
        this.c = cameraSession;
        this.f = runnable;
        this.d = surfaceTexture;
        this.e = runnable2;
    }

    public cf7(TLObject tLObject, qh7 qh7Var, ov0 ov0Var, qn0 qn0Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 4;
        this.d = tLObject;
        this.b = qh7Var;
        this.e = ov0Var;
        this.f = qn0Var;
        this.c = tL_error;
    }

    public cf7(TLRPC.TL_error tL_error, mkc mkcVar, TLObject tLObject, qh7 qh7Var, mkc mkcVar2, byte b) {
        this.a = b;
        this.c = tL_error;
        this.d = mkcVar;
        this.e = tLObject;
        this.b = qh7Var;
        this.f = mkcVar2;
    }

    public cf7(e eVar, String str, TLRPC.TL_error tL_error, TLObject tLObject, TLObject tLObject2, byte b) {
        this.a = b;
        this.b = eVar;
        this.d = str;
        this.c = tL_error;
        this.e = tLObject;
        this.f = tLObject2;
    }
}
