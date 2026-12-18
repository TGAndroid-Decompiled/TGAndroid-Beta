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
public final class nm7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public nm7(nx0 nx0Var, TLObject tLObject, String[] strArr, TLRPC.TL_error tL_error, ee eeVar) {
        this.a = (byte) 8;
        this.b = nx0Var;
        this.d = tLObject;
        this.e = strArr;
        this.c = tL_error;
        this.f = eeVar;
    }

    private final void a() {
        ki2 ki2Var = (ki2) this.b;
        TL_account.Tl_chatThemes tl_chatThemes = (TL_account.Tl_chatThemes) this.c;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        vh2 vh2Var = (vh2) this.f;
        ji2 ji2Var = ki2Var.f;
        ji2Var.e = tl_chatThemes.next_offset;
        ji2Var.a = tl_chatThemes.hash;
        ji2Var.b = System.currentTimeMillis();
        ArrayList arrayList3 = (ArrayList) ji2Var.d;
        if (arrayList3 == null) {
            ji2Var.d = new ArrayList(arrayList);
        } else {
            arrayList3.addAll(arrayList);
        }
        if (TextUtils.isEmpty(tl_chatThemes.next_offset)) {
            ji2Var.c = true;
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
            a54 a54Var = (a54) obj;
            HashMap hashMap = ki2Var.e;
            r7c r7cVar = a54Var.c;
            if (r7cVar != null && (str = r7cVar.b) == null) {
                str = r7cVar.a;
            }
            hashMap.put(str, a54Var);
        }
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            TLRPC.TL_chatThemeUniqueGift tL_chatThemeUniqueGift = (TLRPC.TL_chatThemeUniqueGift) obj2;
            ki2Var.r(gl3.n(tL_chatThemeUniqueGift.gift.theme_peer), tL_chatThemeUniqueGift.gift.slug);
        }
        vh2Var.onComplete(null);
    }

    private final void b() {
        lj2 lj2Var = (lj2) this.b;
        ArrayList arrayList = (ArrayList) this.c;
        cu6 cu6Var = (cu6) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        ArrayList arrayList3 = (ArrayList) this.f;
        ica icaVar = lj2Var.h;
        mj2 mj2Var = lj2Var.H;
        if (mj2Var.r1) {
            lj2Var.s = false;
            lj2Var.d = arrayList;
            lj2Var.e = cu6Var;
            lj2Var.f = arrayList2;
            icaVar.f(arrayList, null);
            if (!dg2.T(mj2Var.n)) {
                ArrayList arrayList4 = icaVar.g;
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
            }
            int i = lj2Var.r;
            lj2Var.f();
            if (lj2Var.r > i) {
                mj2Var.K0(i);
            }
            if (!icaVar.e() && lj2Var.r == 0) {
                mj2Var.b.e(false, true);
            }
        }
    }

    private final void c() {
        n03 n03Var = (n03) this.b;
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
                    TLRPC.TL_messages_stickerSet n0 = l47.d0(n03Var.r).n0(tL_inputStickerSetID, true);
                    if (n0 == null || n0.documents.size() < 120) {
                        arrayList.add(stickerSetCovered2);
                    }
                }
            }
            if (tL_messages_myStickers.sets.size() == tL_messages_getMyStickers.limit) {
                tL_messages_getMyStickers.offset_id = ((TLRPC.StickerSetCovered) y40.g(1, tL_messages_myStickers.sets)).set.id;
                ConnectionsManager.getInstance(n03Var.r).sendRequest(tL_messages_getMyStickers, new ep0(n03Var, arrayList, tL_messages_getMyStickers, (byte) 20));
            }
        }
    }

    private final void d() {
        bf4 bf4Var = (bf4) this.b;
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
            af4 af4Var = (af4) arrayList.get(i4);
            Integer num2 = tL_getFactCheck.msg_id.get(i4);
            num2.getClass();
            TLRPC.TL_factCheck tL_factCheck = (TLRPC.TL_factCheck) hashMap2.get(num2);
            yvc yvcVar = (yvc) hashMap.get(af4Var);
            if (tL_factCheck != null && !tL_factCheck.need_check && yvcVar != null) {
                yvcVar.a(tL_factCheck);
                i3++;
                bf4Var.d.remove(af4Var);
            }
        }
        if (i3 > 0) {
            v18.f(bf4Var.a).k(v18.E3, new Object[0]);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nm7.run():void");
    }

    public nm7(byte b, Object obj, Object obj2, Object obj3, Object obj4, TLRPC.TL_error tL_error) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.c = tL_error;
    }

    public nm7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public nm7(CameraController cameraController, CameraSession cameraSession, Runnable runnable, SurfaceTexture surfaceTexture, Runnable runnable2) {
        this.a = (byte) 12;
        this.b = cameraController;
        this.c = cameraSession;
        this.f = runnable;
        this.d = surfaceTexture;
        this.e = runnable2;
    }

    public nm7(TLObject tLObject, ep7 ep7Var, hw0 hw0Var, no0 no0Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 4;
        this.d = tLObject;
        this.b = ep7Var;
        this.e = hw0Var;
        this.f = no0Var;
        this.c = tL_error;
    }

    public nm7(TLRPC.TL_error tL_error, yvc yvcVar, TLObject tLObject, ep7 ep7Var, yvc yvcVar2, byte b) {
        this.a = b;
        this.c = tL_error;
        this.d = yvcVar;
        this.e = tLObject;
        this.b = ep7Var;
        this.f = yvcVar2;
    }

    public nm7(e eVar, String str, TLRPC.TL_error tL_error, TLObject tLObject, TLObject tLObject2, byte b) {
        this.a = b;
        this.b = eVar;
        this.d = str;
        this.c = tL_error;
        this.e = tLObject;
        this.f = tLObject2;
    }
}
