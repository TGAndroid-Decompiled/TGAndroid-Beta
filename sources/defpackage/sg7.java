package defpackage;

import android.graphics.SurfaceTexture;
import java.util.ArrayList;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraSession;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;
public final class sg7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public sg7(hx0 hx0Var, TLObject tLObject, String[] strArr, TLRPC.TL_error tL_error, ze zeVar) {
        this.a = (byte) 8;
        this.b = hx0Var;
        this.d = tLObject;
        this.e = strArr;
        this.c = tL_error;
        this.f = zeVar;
    }

    private final void a() {
        nb2 nb2Var = (nb2) this.b;
        String str = (String) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLObject tLObject = (TLObject) this.e;
        bqd bqdVar = (bqd) this.f;
        nb2Var.l0 = 0;
        String str2 = nb2Var.m0;
        if (str2 != null && str2.equals(str)) {
            if (tL_error == null) {
                if (emb.d(hqb.boolTrue, tLObject)) {
                    nb2Var.h.setText(ki6.a0("LinkAvailable", null, 2131748563, str));
                    nb2Var.h.setTextColorByKey(aje.q6);
                    nb2Var.o0 = true;
                    return;
                }
            } else if ("USERNAME_INVALID".equals(tL_error.text) && bqdVar.username.length() == 4) {
                nb2Var.h.setText(ki6.M0(2131743103, null));
                cke.X(nb2Var.h.getTextView(), aje.j7, null);
                nb2Var.o0 = false;
            }
            if (tL_error != null) {
                if ("USERNAME_PURCHASE_AVAILABLE".equals(tL_error.text)) {
                    int length = bqdVar.username.length();
                    ib2 ib2Var = nb2Var.h;
                    if (length == 4) {
                        ib2Var.setText(ki6.M0(2131743102, null));
                    } else {
                        ib2Var.setText(ki6.M0(2131743106, null));
                    }
                    cke.X(nb2Var.h.getTextView(), aje.z6, null);
                } else if ("CHANNELS_ADMIN_PUBLIC_TOO_MUCH".equals(tL_error.text)) {
                    nb2Var.g0 = false;
                    nb2Var.o0();
                }
                nb2Var.o0 = false;
            }
            nb2Var.h.setText(ki6.M0(2131748551, null));
            nb2Var.h.setTextColorByKey(aje.j7);
            nb2Var.o0 = false;
        }
    }

    private final void b() {
        th2 th2Var = (th2) this.b;
        ArrayList arrayList = (ArrayList) this.c;
        xo6 xo6Var = (xo6) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        ArrayList arrayList3 = (ArrayList) this.f;
        v3a v3aVar = th2Var.h;
        uh2 uh2Var = th2Var.H;
        if (uh2Var.r1) {
            th2Var.s = false;
            th2Var.d = arrayList;
            th2Var.e = xo6Var;
            th2Var.f = arrayList2;
            v3aVar.f(arrayList, null);
            if (!pe2.T(uh2Var.n)) {
                ArrayList arrayList4 = v3aVar.g;
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
            }
            int i = th2Var.r;
            th2Var.f();
            if (th2Var.r > i) {
                uh2Var.K0(i);
            }
            if (!v3aVar.e() && th2Var.r == 0) {
                uh2Var.b.e(false, true);
            }
        }
    }

    private final void c() {
        my2 my2Var = (my2) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLObject tLObject = (TLObject) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        ezd ezdVar = (ezd) this.f;
        if (tL_error == null && (tLObject instanceof ucd)) {
            ucd ucdVar = (ucd) tLObject;
            ArrayList<rrc> arrayList2 = ucdVar.sets;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                rrc rrcVar = arrayList2.get(i);
                i++;
                rrc rrcVar2 = rrcVar;
                TLRPC.StickerSet stickerSet = rrcVar2.set;
                if (!stickerSet.emojis && !stickerSet.masks) {
                    ?? tLObject2 = new TLObject();
                    tLObject2.id = rrcVar2.set.id;
                    TLRPC.TL_messages_stickerSet o0 = sy6.e0(my2Var.r).o0(tLObject2, true);
                    if (o0 == null || o0.documents.size() < 120) {
                        arrayList.add(rrcVar2);
                    }
                }
            }
            if (ucdVar.sets.size() == ezdVar.limit) {
                ezdVar.offset_id = ((rrc) h50.g(1, ucdVar.sets)).set.id;
                ConnectionsManager.getInstance(my2Var.r).sendRequest(ezdVar, new dp0(my2Var, arrayList, ezdVar, (byte) 20));
            }
        }
    }

    private final void d() {
        DictationAsr.b0((String) this.b, (boolean[]) this.c, (vxe) this.d, (bl2) this.e, (vp3) this.f);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sg7.run():void");
    }

    public sg7(uv7 uv7Var, Object obj, Object obj2, Object obj3, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = uv7Var;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
        this.c = tL_error;
    }

    public sg7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public sg7(CameraController cameraController, CameraSession cameraSession, Runnable runnable, SurfaceTexture surfaceTexture, Runnable runnable2) {
        this.a = (byte) 12;
        this.b = cameraController;
        this.c = cameraSession;
        this.f = runnable;
        this.d = surfaceTexture;
        this.e = runnable2;
    }

    public sg7(TLObject tLObject, gj7 gj7Var, bw0 bw0Var, no0 no0Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 4;
        this.d = tLObject;
        this.b = gj7Var;
        this.e = bw0Var;
        this.f = no0Var;
        this.c = tL_error;
    }

    public sg7(TLRPC.TL_error tL_error, d8f d8fVar, TLObject tLObject, gj7 gj7Var, d8f d8fVar2, byte b) {
        this.a = b;
        this.c = tL_error;
        this.d = d8fVar;
        this.e = tLObject;
        this.b = gj7Var;
        this.f = d8fVar2;
    }

    public sg7(e eVar, String str, TLRPC.TL_error tL_error, TLObject tLObject, TLMethod tLMethod, byte b) {
        this.a = b;
        this.b = eVar;
        this.d = str;
        this.c = tL_error;
        this.e = tLObject;
        this.f = tLMethod;
    }
}
