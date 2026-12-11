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
public final class vf7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public vf7(zw0 zw0Var, TLObject tLObject, String[] strArr, TLRPC.TL_error tL_error, ce ceVar) {
        this.a = (byte) 8;
        this.b = zw0Var;
        this.d = tLObject;
        this.e = strArr;
        this.c = tL_error;
        this.f = ceVar;
    }

    private final void a() {
        yg2 yg2Var = (yg2) this.b;
        TL_account.Tl_chatThemes tl_chatThemes = (TL_account.Tl_chatThemes) this.c;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        jg2 jg2Var = (jg2) this.f;
        xg2 xg2Var = yg2Var.f;
        xg2Var.e = tl_chatThemes.next_offset;
        xg2Var.a = tl_chatThemes.hash;
        xg2Var.b = System.currentTimeMillis();
        ArrayList arrayList3 = (ArrayList) xg2Var.d;
        if (arrayList3 == null) {
            xg2Var.d = new ArrayList(arrayList);
        } else {
            arrayList3.addAll(arrayList);
        }
        if (TextUtils.isEmpty(tl_chatThemes.next_offset)) {
            xg2Var.c = true;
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
            p14 p14Var = (p14) obj;
            HashMap hashMap = yg2Var.e;
            mxb mxbVar = p14Var.c;
            if (mxbVar != null && (str = mxbVar.b) == null) {
                str = mxbVar.a;
            }
            hashMap.put(str, p14Var);
        }
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            TLRPC.TL_chatThemeUniqueGift tL_chatThemeUniqueGift = (TLRPC.TL_chatThemeUniqueGift) obj2;
            yg2Var.r(fi3.n(tL_chatThemeUniqueGift.gift.theme_peer), tL_chatThemeUniqueGift.gift.slug);
        }
        jg2Var.onComplete(null);
    }

    private final void b() {
        yh2 yh2Var = (yh2) this.b;
        ArrayList arrayList = (ArrayList) this.c;
        vn6 vn6Var = (vn6) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        ArrayList arrayList3 = (ArrayList) this.f;
        g3a g3aVar = yh2Var.h;
        zh2 zh2Var = yh2Var.E;
        if (zh2Var.o1) {
            yh2Var.s = false;
            yh2Var.d = arrayList;
            yh2Var.e = vn6Var;
            yh2Var.f = arrayList2;
            g3aVar.f(arrayList, null);
            if (!ve2.T(zh2Var.n)) {
                ArrayList arrayList4 = g3aVar.g;
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
            }
            int i = yh2Var.r;
            yh2Var.f();
            if (yh2Var.r > i) {
                zh2Var.D0(i);
            }
            if (!g3aVar.e() && yh2Var.r == 0) {
                zh2Var.b.e(false, true);
            }
        }
    }

    private final void c() {
        vy2 vy2Var = (vy2) this.b;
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
                    TLRPC.TL_messages_stickerSet n0 = rx6.d0(vy2Var.r).n0(tL_inputStickerSetID, true);
                    if (n0 == null || n0.documents.size() < 120) {
                        arrayList.add(stickerSetCovered2);
                    }
                }
            }
            if (tL_messages_myStickers.sets.size() == tL_messages_getMyStickers.limit) {
                tL_messages_getMyStickers.offset_id = ((TLRPC.StickerSetCovered) j10.g(1, tL_messages_myStickers.sets)).set.id;
                ConnectionsManager.getInstance(vy2Var.r).sendRequest(tL_messages_getMyStickers, new oo0(vy2Var, arrayList, tL_messages_getMyStickers, (byte) 20));
            }
        }
    }

    private final void d() {
        xa4 xa4Var = (xa4) this.b;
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
            wa4 wa4Var = (wa4) arrayList.get(i4);
            Integer num2 = tL_getFactCheck.msg_id.get(i4);
            num2.getClass();
            TLRPC.TL_factCheck tL_factCheck = (TLRPC.TL_factCheck) hashMap2.get(num2);
            xkc xkcVar = (xkc) hashMap.get(wa4Var);
            if (tL_factCheck != null && !tL_factCheck.need_check && xkcVar != null) {
                xkcVar.a(tL_factCheck);
                i3++;
                xa4Var.d.remove(wa4Var);
            }
        }
        if (i3 > 0) {
            ru7.f(xa4Var.a).k(ru7.E3, new Object[0]);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vf7.run():void");
    }

    public vf7(byte b, Object obj, Object obj2, Object obj3, Object obj4, TLRPC.TL_error tL_error) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.c = tL_error;
    }

    public vf7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public vf7(CameraController cameraController, CameraSession cameraSession, Runnable runnable, SurfaceTexture surfaceTexture, Runnable runnable2) {
        this.a = (byte) 12;
        this.b = cameraController;
        this.c = cameraSession;
        this.f = runnable;
        this.d = surfaceTexture;
        this.e = runnable2;
    }

    public vf7(TLObject tLObject, li7 li7Var, tv0 tv0Var, wn0 wn0Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 4;
        this.d = tLObject;
        this.b = li7Var;
        this.e = tv0Var;
        this.f = wn0Var;
        this.c = tL_error;
    }

    public vf7(TLRPC.TL_error tL_error, xkc xkcVar, TLObject tLObject, li7 li7Var, xkc xkcVar2, byte b) {
        this.a = b;
        this.c = tL_error;
        this.d = xkcVar;
        this.e = tLObject;
        this.b = li7Var;
        this.f = xkcVar2;
    }

    public vf7(e eVar, String str, TLRPC.TL_error tL_error, TLObject tLObject, TLObject tLObject2, byte b) {
        this.a = b;
        this.b = eVar;
        this.d = str;
        this.c = tL_error;
        this.e = tLObject;
        this.f = tLObject2;
    }
}
