package defpackage;

import android.app.Activity;
import android.os.SystemClock;
import android.util.LongSparseArray;
import java.io.File;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class gv0 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public gv0(tl6 tl6Var, String str, String str2, String str3) {
        this.a = (byte) 8;
        this.b = tl6Var;
        this.c = str;
        this.d = str2;
        this.e = str3;
    }

    @Override
    public final void run(TLObject tLObject, jxb jxbVar) {
        wi7 messagesStorage;
        byte b = this.a;
        smd smdVar = null;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.e;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                pm.h3(new vd7((ww0) obj4, tLObject, (uw0) obj3, (String) obj2, (String) obj, (byte) 6));
                return;
            case 1:
                ww0 ww0Var = (ww0) obj4;
                ww0Var.getClass();
                pm.h3(new vb7((Object) ww0Var, (Object) tLObject, (Object) ((fee) obj3), (String) obj2, (TLObject) jxbVar, (Object) ((String) obj), (byte) 4));
                return;
            case 2:
                rg1 rg1Var = (rg1) obj4;
                kxb kxbVar = (kxb) obj3;
                boolean[] zArr = (boolean[]) obj2;
                bf bfVar = (bf) obj;
                vg1 vg1Var = rg1Var.a.n;
                if (jxbVar == null) {
                    smdVar = (smd) tLObject;
                    for (int i = 0; i < smdVar.users.size(); i++) {
                        s8d s8dVar = smdVar.users.get(i);
                        if (vg1Var.E0 == null) {
                            vg1Var.E0 = new HashMap();
                        }
                        vg1Var.E0.put(Long.valueOf(s8dVar.id), s8dVar);
                    }
                }
                pm.h3(new vd7(rg1Var, kxbVar, smdVar, zArr, bfVar, (byte) 14));
                return;
            case 3:
                pm.h3(new wo1((wa2) obj4, (bf[]) obj3, (iqb) obj2, (qg5) obj, (byte) 8));
                return;
            case 4:
                pm.h3(new vd7((ce2) obj4, jxbVar, (t0c) obj3, (TwoStepVerificationActivity) obj2, (j2e) obj, (byte) 23));
                return;
            case 5:
                pm.h3(new vd7((ia4) obj4, tLObject, (jae) obj3, (ArrayList) obj2, (HashMap) obj, (byte) 29));
                return;
            case 6:
                pm.h3(new vb7((d25) obj4, (bf) obj3, tLObject, (ua7) obj2, (yjf) obj, jxbVar, (byte) 11));
                return;
            case 7:
                ih6 ih6Var = (ih6) obj4;
                hh6 hh6Var = (hh6) obj3;
                int[] iArr = (int[]) obj2;
                y8e y8eVar = (y8e) obj;
                if (jxbVar != null) {
                    if (jxbVar.text.equals("MESSAGE_ID_INVALID")) {
                        ih6Var.b.remove(hh6Var);
                        ih6Var.a.l(hh6Var.a);
                        ih6Var.l(hh6Var, 1);
                        ih6Var.J.delete(iArr[0]);
                        pm.h3(new dh6(ih6Var, hh6Var, (byte) 1));
                        return;
                    }
                    return;
                }
                if ((y8eVar.flags & 8) != 0) {
                    hh6Var.g = y8eVar.media.proximity_notification_radius;
                }
                g8d g8dVar = (g8d) tLObject;
                boolean z = false;
                for (int i2 = 0; i2 < g8dVar.updates.size(); i2++) {
                    a2d a2dVar = g8dVar.updates.get(i2);
                    if (a2dVar instanceof y3d) {
                        hh6Var.h.k = ((y3d) a2dVar).message;
                    } else if (a2dVar instanceof v3d) {
                        hh6Var.h.k = ((v3d) a2dVar).message;
                    }
                    z = true;
                }
                if (z) {
                    ih6Var.l(hh6Var, 0);
                }
                ih6Var.getMessagesController().d4(g8dVar, false);
                return;
            case 8:
                tl6 tl6Var = (tl6) obj4;
                tl6Var.getClass();
                pm.h3(new t05((Object) tl6Var, jxbVar, (Object) ((String) obj2), (Object) ((String) obj), (Object) ((String) obj3), (byte) 16));
                return;
            case 9:
                pm.h3(new vb7((w47) obj4, (String) obj2, jxbVar, tLObject, (gg7) obj3, (wi7) obj));
                return;
            case 10:
                gg7 gg7Var = (gg7) obj4;
                vue vueVar = (vue) obj3;
                kbd kbdVar = (kbd) obj;
                String str = (String) obj2;
                ibd ibdVar = (ibd) tLObject;
                File e = k4g.e(vueVar.b);
                if (ibdVar != null) {
                    try {
                        le4 fileLoader = gg7Var.getFileLoader();
                        TLRPC.Document document = ibdVar.document;
                        fileLoader.getClass();
                        pm.E(e, le4.M(document, null, true, true));
                    } catch (Exception unused) {
                    }
                }
                pm.h3(new vb7(gg7Var, ibdVar, kbdVar, vueVar, e, str, (byte) 0));
                return;
            case 11:
                gg7 gg7Var2 = (gg7) obj4;
                iqb iqbVar = (iqb) obj3;
                s8d s8dVar2 = (s8d) obj2;
                iqb iqbVar2 = (iqb) obj;
                if (jxbVar == null) {
                    wkd wkdVar = (wkd) tLObject;
                    int i3 = wkdVar.offset;
                    if (i3 > 0) {
                        gg7Var2.j0(iqbVar, s8dVar2, iqbVar2, i3);
                    }
                    gg7Var2.a4(wkdVar.pts, wkdVar.pts_count, iqbVar.id);
                    return;
                }
                return;
            case 12:
                pm.h3(new vb7((xr7) obj4, (tr7) obj3, tLObject, jxbVar, (ArrayList) obj, (String) obj2, (byte) 26));
                return;
            case 13:
                pm.h3(new vb7((x68) obj4, jxbVar, (String) obj2, (a01) obj3, tLObject, (gyd) obj));
                return;
            case 14:
                pm.h3(new li7((uv5) obj4, jxbVar, (sr7) obj3, (nw3) obj2, (pzd) obj, (byte) 3));
                return;
            case 15:
                pm.h3(new li7((xb8) obj4, (q8b) obj3, jxbVar, (e0d) obj2, (rcb) obj, (byte) 7));
                return;
            case 16:
                pm.h3(new li7((PrivacyControlActivity) obj4, jxbVar, (boolean[]) obj3, (qyb) obj2, (lyd) obj, (byte) 10));
                return;
            case 17:
                pm.h3(new vb7((bg9) obj4, tLObject, (CharSequence) obj3, jxbVar, (byte[]) obj, (String) obj2, (byte) 28));
                return;
            case 18:
                t1a t1aVar = (t1a) obj4;
                Activity activity = (Activity) obj3;
                bf bfVar2 = (bf) obj2;
                s8d s8dVar3 = (s8d) obj;
                if (jxbVar == null) {
                    bmd bmdVar = (bmd) tLObject;
                    if (tLObject instanceof cmd) {
                        byte[] bArr = bmdVar.p;
                        int i4 = bmdVar.g;
                        Pattern pattern = Utilities.a;
                        if (!ConnectionsManager.native_isGoodPrime(bArr, i4)) {
                            pm.h3(new te7(activity, bfVar2, (byte) 1));
                            return;
                        }
                        wi7 messagesStorage2 = t1aVar.getMessagesStorage();
                        byte[] bArr2 = bmdVar.p;
                        messagesStorage2.K();
                        messagesStorage2.y = bArr2;
                        wi7 messagesStorage3 = t1aVar.getMessagesStorage();
                        int i5 = bmdVar.g;
                        messagesStorage3.K();
                        messagesStorage3.H = i5;
                        wi7 messagesStorage4 = t1aVar.getMessagesStorage();
                        int i6 = bmdVar.version;
                        messagesStorage4.K();
                        messagesStorage4.x = i6;
                        wi7 messagesStorage5 = t1aVar.getMessagesStorage();
                        wi7 messagesStorage6 = t1aVar.getMessagesStorage();
                        messagesStorage6.K();
                        int i7 = messagesStorage6.x;
                        wi7 messagesStorage7 = t1aVar.getMessagesStorage();
                        messagesStorage7.K();
                        int i8 = messagesStorage7.H;
                        wi7 messagesStorage8 = t1aVar.getMessagesStorage();
                        messagesStorage8.K();
                        messagesStorage5.a.b(new rq1(messagesStorage5, i7, i8, messagesStorage8.y, (byte) 10));
                    }
                    byte[] bArr3 = new byte[256];
                    for (int i9 = 0; i9 < 256; i9++) {
                        bArr3[i9] = (byte) (((byte) (Utilities.b.nextDouble() * 256.0d)) ^ bmdVar.random[i9]);
                    }
                    t1aVar.getMessagesStorage().K();
                    BigInteger valueOf = BigInteger.valueOf(messagesStorage.H);
                    BigInteger bigInteger = new BigInteger(1, bArr3);
                    wi7 messagesStorage9 = t1aVar.getMessagesStorage();
                    messagesStorage9.K();
                    byte[] byteArray = valueOf.modPow(bigInteger, new BigInteger(1, messagesStorage9.y)).toByteArray();
                    if (byteArray.length > 256) {
                        byte[] bArr4 = new byte[256];
                        System.arraycopy(byteArray, 1, bArr4, 0, 256);
                        byteArray = bArr4;
                    }
                    ?? tLMethod = new TLMethod();
                    tLMethod.g_a = byteArray;
                    tLMethod.user_id = t1aVar.getMessagesController().u1(s8dVar3);
                    tLMethod.random_id = Utilities.b.nextInt();
                    t1aVar.getConnectionsManager().sendRequest(tLMethod, new zo0(t1aVar, activity, bfVar2, bArr3, s8dVar3, (byte) 13), 2);
                    return;
                }
                t1aVar.f.clear();
                pm.h3(new q1a(t1aVar, activity, bfVar2, (byte) 0));
                return;
            case 19:
                hba hbaVar = (hba) obj4;
                z77 z77Var = (z77) obj3;
                String str2 = (String) obj2;
                Runnable runnable = (Runnable) obj;
                bm6 bm6Var = hbaVar.x;
                if (jxbVar == null) {
                    bm6Var.k(z77Var.I1(), 0L);
                    hbaVar.getMessagesController().d4((g8d) tLObject, false);
                    bm6Var.k(z77Var.I1(), Long.valueOf(SystemClock.elapsedRealtime()));
                }
                pm.h3(new yy8(hbaVar, str2, runnable, (byte) 26));
                return;
            case 20:
                pm.h3(new kx9((zxa) obj4, tLObject, (i15[]) obj3, (Long) obj2, (lea) obj, jxbVar, (byte) 7));
                return;
            case 21:
                zxa zxaVar = (zxa) obj4;
                zxaVar.getClass();
                pm.h3(new kx9(zxaVar, tLObject, (CharSequence) obj3, (nxc) obj2, (p2c) obj, jxbVar, (byte) 8));
                return;
            case 22:
                pm.h3(new iza((l0b) obj4, (bf) obj3, tLObject, (y5c) obj2, (yjf) obj, (byte) 3));
                return;
            case 23:
                pm.h3(new kx9((l0b) obj4, tLObject, (z77) obj3, (i2c) obj2, (ro1) obj, jxbVar, (byte) 9));
                return;
            case 24:
                b0b b0bVar = (b0b) obj4;
                b0bVar.getClass();
                pm.h3(new kx9(b0bVar, tLObject, (kxc) obj3, (c0b) obj2, (yjf) obj, jxbVar, (byte) 13));
                return;
            case 25:
                lg8 lg8Var = (lg8) obj4;
                j9e j9eVar = (j9e) obj2;
                boa boaVar = (boa) obj;
                if (jxbVar != null && nf4.r(jxbVar.text) && obj3 != null) {
                    nf4.n(lg8Var.a).u(new Object[]{j9eVar, boaVar}, obj3);
                    return;
                } else {
                    boaVar.run(tLObject, jxbVar);
                    return;
                }
            case 26:
                pm.h3(new iza((o7b) obj4, (gce) obj3, tLObject, (ArrayList) obj2, (LongSparseArray) obj, (byte) 6));
                return;
            default:
                bbb bbbVar = (bbb) obj4;
                e0d e0dVar = (e0d) obj3;
                j9e j9eVar2 = (j9e) obj2;
                oka okaVar = (oka) obj;
                if (jxbVar != null && nf4.r(jxbVar.text) && e0dVar != null) {
                    nf4.n(bbbVar.a).u(new Object[]{j9eVar2, okaVar}, e0dVar);
                    return;
                } else {
                    okaVar.run(tLObject, jxbVar);
                    return;
                }
        }
    }

    public gv0(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.c = obj3;
        this.d = obj4;
    }

    public gv0(Object obj, Object obj2, Object obj3, String str, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.d = obj3;
        this.c = str;
    }

    public gv0(Object obj, String str, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = str;
        this.e = obj2;
        this.d = obj3;
    }
}
