package defpackage;

import android.graphics.SurfaceTexture;
import java.util.ArrayList;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraSession;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;
public final class vd7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public vd7(ww0 ww0Var, TLObject tLObject, String[] strArr, jxb jxbVar, bf bfVar) {
        this.a = (byte) 8;
        this.b = ww0Var;
        this.d = tLObject;
        this.e = strArr;
        this.c = jxbVar;
        this.f = bfVar;
    }

    private final void a() {
        ga2 ga2Var = (ga2) this.b;
        String str = (String) this.d;
        jxb jxbVar = (jxb) this.c;
        TLObject tLObject = (TLObject) this.e;
        y1e y1eVar = (y1e) this.f;
        ga2Var.l0 = 0;
        String str2 = ga2Var.m0;
        if (str2 != null && str2.equals(str)) {
            if (jxbVar == null) {
                if (loa.d(flb.boolTrue, tLObject)) {
                    ga2Var.h.setText(rf6.a0("LinkAvailable", null, 2131748560, str));
                    ga2Var.h.setTextColorByKey(ave.q6);
                    ga2Var.o0 = true;
                    return;
                }
            } else if ("USERNAME_INVALID".equals(jxbVar.text) && y1eVar.username.length() == 4) {
                ga2Var.h.setText(rf6.M0(2131743067, null));
                bwe.X(ga2Var.h.getTextView(), ave.j7, null);
                ga2Var.o0 = false;
            }
            if (jxbVar != null) {
                if ("USERNAME_PURCHASE_AVAILABLE".equals(jxbVar.text)) {
                    int length = y1eVar.username.length();
                    ca2 ca2Var = ga2Var.h;
                    if (length == 4) {
                        ca2Var.setText(rf6.M0(2131743066, null));
                    } else {
                        ca2Var.setText(rf6.M0(2131743070, null));
                    }
                    bwe.X(ga2Var.h.getTextView(), ave.z6, null);
                } else if ("CHANNELS_ADMIN_PUBLIC_TOO_MUCH".equals(jxbVar.text)) {
                    ga2Var.g0 = false;
                    ga2Var.n0();
                }
                ga2Var.o0 = false;
            }
            ga2Var.h.setText(rf6.M0(2131748548, null));
            ga2Var.h.setTextColorByKey(ave.j7);
            ga2Var.o0 = false;
        }
    }

    private final void b() {
        hg2 hg2Var = (hg2) this.b;
        ArrayList arrayList = (ArrayList) this.c;
        bm6 bm6Var = (bm6) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        ArrayList arrayList3 = (ArrayList) this.f;
        sz9 sz9Var = hg2Var.h;
        ig2 ig2Var = hg2Var.H;
        if (ig2Var.r1) {
            hg2Var.s = false;
            hg2Var.d = arrayList;
            hg2Var.e = bm6Var;
            hg2Var.f = arrayList2;
            sz9Var.f(arrayList, null);
            if (!gd2.T(ig2Var.n)) {
                ArrayList arrayList4 = sz9Var.g;
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
            }
            int i = hg2Var.r;
            hg2Var.f();
            if (hg2Var.r > i) {
                ig2Var.K0(i);
            }
            if (!sz9Var.e() && hg2Var.r == 0) {
                ig2Var.b.e(false, true);
            }
        }
    }

    private final void c() {
        zw2 zw2Var = (zw2) this.b;
        jxb jxbVar = (jxb) this.c;
        TLObject tLObject = (TLObject) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        cbe cbeVar = (cbe) this.f;
        if (jxbVar == null && (tLObject instanceof xnd)) {
            xnd xndVar = (xnd) tLObject;
            ArrayList<szc> arrayList2 = xndVar.sets;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                szc szcVar = arrayList2.get(i);
                i++;
                szc szcVar2 = szcVar;
                rzc rzcVar = szcVar2.set;
                if (!rzcVar.emojis && !rzcVar.masks) {
                    ?? tLObject2 = new TLObject();
                    tLObject2.id = szcVar2.set.id;
                    dpd o0 = cw6.e0(zw2Var.r).o0(tLObject2, true);
                    if (o0 == null || o0.documents.size() < 120) {
                        arrayList.add(szcVar2);
                    }
                }
            }
            if (xndVar.sets.size() == cbeVar.limit) {
                cbeVar.offset_id = ((szc) c50.g(1, xndVar.sets)).set.id;
                ConnectionsManager.getInstance(zw2Var.r).sendRequest(cbeVar, new wo0(zw2Var, arrayList, cbeVar, (byte) 20));
            }
        }
    }

    private final void d() {
        DictationAsr.b0((String) this.b, (boolean[]) this.c, (i9f) this.d, (oh2) this.e, (go3) this.f);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vd7.run():void");
    }

    public vd7(ss7 ss7Var, Object obj, Object obj2, Object obj3, jxb jxbVar, byte b) {
        this.a = b;
        this.b = ss7Var;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
        this.c = jxbVar;
    }

    public vd7(jxb jxbVar, yjf yjfVar, TLObject tLObject, gg7 gg7Var, yjf yjfVar2, byte b) {
        this.a = b;
        this.c = jxbVar;
        this.d = yjfVar;
        this.e = tLObject;
        this.b = gg7Var;
        this.f = yjfVar2;
    }

    public vd7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public vd7(CameraController cameraController, CameraSession cameraSession, Runnable runnable, SurfaceTexture surfaceTexture, Runnable runnable2) {
        this.a = (byte) 12;
        this.b = cameraController;
        this.c = cameraSession;
        this.f = runnable;
        this.d = surfaceTexture;
        this.e = runnable2;
    }

    public vd7(TLObject tLObject, gg7 gg7Var, qv0 qv0Var, ho0 ho0Var, jxb jxbVar) {
        this.a = (byte) 4;
        this.d = tLObject;
        this.b = gg7Var;
        this.e = qv0Var;
        this.f = ho0Var;
        this.c = jxbVar;
    }

    public vd7(e eVar, String str, jxb jxbVar, TLObject tLObject, TLMethod tLMethod, byte b) {
        this.a = b;
        this.b = eVar;
        this.d = str;
        this.c = jxbVar;
        this.e = tLObject;
        this.f = tLMethod;
    }
}
