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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class rv0 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public rv0(po6 po6Var, String str, String str2, String str3) {
        this.a = (byte) 8;
        this.b = po6Var;
        this.c = str;
        this.d = str2;
        this.e = str3;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        xl7 messagesStorage;
        byte b = this.a;
        rbd rbdVar = null;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.e;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                nm.h3(new sg7((hx0) obj4, tLObject, (ex0) obj3, (String) obj2, (String) obj, (byte) 6));
                return;
            case 1:
                hx0 hx0Var = (hx0) obj4;
                hx0Var.getClass();
                nm.h3(new jf7((Object) hx0Var, (Object) tLObject, (Object) ((h2e) obj3), (String) obj2, (TLObject) tL_error, (Object) ((String) obj), (byte) 3));
                return;
            case 2:
                fh1 fh1Var = (fh1) obj4;
                xzb xzbVar = (xzb) obj3;
                boolean[] zArr = (boolean[]) obj2;
                ze zeVar = (ze) obj;
                jh1 jh1Var = fh1Var.a.n;
                if (tL_error == null) {
                    rbdVar = (rbd) tLObject;
                    for (int i = 0; i < rbdVar.users.size(); i++) {
                        qzc qzcVar = rbdVar.users.get(i);
                        if (jh1Var.E0 == null) {
                            jh1Var.E0 = new HashMap();
                        }
                        jh1Var.E0.put(Long.valueOf(qzcVar.id), qzcVar);
                    }
                }
                nm.h3(new sg7(fh1Var, xzbVar, rbdVar, zArr, zeVar, (byte) 14));
                return;
            case 3:
                nm.h3(new mp1((dc2) obj4, (ze[]) obj3, (tub) obj2, (nj5) obj, (byte) 8));
                return;
            case 4:
                nm.h3(new sg7((lf2) obj4, tL_error, (y2c) obj3, (TwoStepVerificationActivity) obj2, (mqd) obj, (byte) 23));
                return;
            case 5:
                nm.h3(new sg7((ic4) obj4, tLObject, (nyd) obj3, (ArrayList) obj2, (HashMap) obj, (byte) 29));
                return;
            case 6:
                nm.h3(new jf7((w45) obj4, (ze) obj3, tLObject, (qd7) obj2, (d8f) obj, tL_error, (byte) 11));
                return;
            case 7:
                ek6 ek6Var = (ek6) obj4;
                dk6 dk6Var = (dk6) obj3;
                int[] iArr = (int[]) obj2;
                cxd cxdVar = (cxd) obj;
                if (tL_error != null) {
                    if (tL_error.text.equals("MESSAGE_ID_INVALID")) {
                        ek6Var.b.remove(dk6Var);
                        ek6Var.a.l(dk6Var.a);
                        ek6Var.l(dk6Var, 1);
                        ek6Var.J.delete(iArr[0]);
                        nm.h3(new zj6(ek6Var, dk6Var, (byte) 1));
                        return;
                    }
                    return;
                }
                if ((cxdVar.flags & 8) != 0) {
                    dk6Var.g = cxdVar.media.proximity_notification_radius;
                }
                ezc ezcVar = (ezc) tLObject;
                boolean z = false;
                for (int i2 = 0; i2 < ezcVar.updates.size(); i2++) {
                    zsc zscVar = ezcVar.updates.get(i2);
                    if (zscVar instanceof xuc) {
                        dk6Var.h.k = ((xuc) zscVar).message;
                    } else if (zscVar instanceof uuc) {
                        dk6Var.h.k = ((uuc) zscVar).message;
                    }
                    z = true;
                }
                if (z) {
                    ek6Var.l(dk6Var, 0);
                }
                ek6Var.getMessagesController().f4(ezcVar, false);
                return;
            case 8:
                po6 po6Var = (po6) obj4;
                po6Var.getClass();
                nm.h3(new i35((Object) po6Var, tL_error, (Object) ((String) obj2), (Object) ((String) obj), (Object) ((String) obj3), (byte) 16));
                return;
            case 9:
                nm.h3(new jf7((q77) obj4, (String) obj2, tL_error, tLObject, (gj7) obj3, (xl7) obj));
                return;
            case 10:
                gj7 gj7Var = (gj7) obj4;
                vie vieVar = (vie) obj3;
                u1d u1dVar = (u1d) obj;
                String str = (String) obj2;
                s1d s1dVar = (s1d) tLObject;
                File e = wsf.e(vieVar.b);
                if (s1dVar != null) {
                    try {
                        og4 fileLoader = gj7Var.getFileLoader();
                        TLRPC.Document document = s1dVar.document;
                        fileLoader.getClass();
                        nm.E(e, og4.M(document, null, true, true));
                    } catch (Exception unused) {
                    }
                }
                nm.h3(new jf7(gj7Var, s1dVar, u1dVar, vieVar, e, str, (byte) 0));
                return;
            case 11:
                gj7 gj7Var2 = (gj7) obj4;
                tub tubVar = (tub) obj3;
                qzc qzcVar2 = (qzc) obj2;
                tub tubVar2 = (tub) obj;
                if (tL_error == null) {
                    w9d w9dVar = (w9d) tLObject;
                    int i3 = w9dVar.offset;
                    if (i3 > 0) {
                        gj7Var2.j0(tubVar, qzcVar2, tubVar2, i3);
                    }
                    gj7Var2.c4(w9dVar.pts, w9dVar.pts_count, tubVar.id);
                    return;
                }
                return;
            case 12:
                nm.h3(new jf7((zu7) obj4, (uu7) obj3, tLObject, tL_error, (ArrayList) obj, (String) obj2, (byte) 26));
                return;
            case 13:
                nm.h3(new jf7((u98) obj4, tL_error, (String) obj2, (l01) obj3, tLObject, (jmd) obj));
                return;
            case 14:
                nm.h3(new ml7((g98) obj4, tL_error, (su7) obj3, (jf4) obj2, (snd) obj, (byte) 3));
                return;
            case 15:
                nm.h3(new ml7((bf8) obj4, (oeb) obj3, tL_error, (TL_stories.StoryItem) obj2, (aib) obj, (byte) 6));
                return;
            case 16:
                nm.h3(new ml7((PrivacyControlActivity) obj4, tL_error, (boolean[]) obj3, (x0c) obj2, (omd) obj, (byte) 10));
                return;
            case 17:
                nm.h3(new jf7((uj9) obj4, tLObject, (CharSequence) obj3, tL_error, (byte[]) obj, (String) obj2, (byte) 28));
                return;
            case 18:
                y5a y5aVar = (y5a) obj4;
                Activity activity = (Activity) obj3;
                ze zeVar2 = (ze) obj2;
                qzc qzcVar3 = (qzc) obj;
                if (tL_error == null) {
                    abd abdVar = (abd) tLObject;
                    if (tLObject instanceof bbd) {
                        byte[] bArr = abdVar.p;
                        int i4 = abdVar.g;
                        Pattern pattern = Utilities.a;
                        if (!ConnectionsManager.native_isGoodPrime(bArr, i4)) {
                            nm.h3(new th7(activity, zeVar2, (byte) 1));
                            return;
                        }
                        xl7 messagesStorage2 = y5aVar.getMessagesStorage();
                        byte[] bArr2 = abdVar.p;
                        messagesStorage2.J();
                        messagesStorage2.y = bArr2;
                        xl7 messagesStorage3 = y5aVar.getMessagesStorage();
                        int i5 = abdVar.g;
                        messagesStorage3.J();
                        messagesStorage3.H = i5;
                        xl7 messagesStorage4 = y5aVar.getMessagesStorage();
                        int i6 = abdVar.version;
                        messagesStorage4.J();
                        messagesStorage4.x = i6;
                        xl7 messagesStorage5 = y5aVar.getMessagesStorage();
                        xl7 messagesStorage6 = y5aVar.getMessagesStorage();
                        messagesStorage6.J();
                        int i7 = messagesStorage6.x;
                        xl7 messagesStorage7 = y5aVar.getMessagesStorage();
                        messagesStorage7.J();
                        int i8 = messagesStorage7.H;
                        xl7 messagesStorage8 = y5aVar.getMessagesStorage();
                        messagesStorage8.J();
                        messagesStorage5.a.b(new ir1(messagesStorage5, i7, i8, messagesStorage8.y, (byte) 10));
                    }
                    byte[] bArr3 = new byte[256];
                    for (int i9 = 0; i9 < 256; i9++) {
                        bArr3[i9] = (byte) (((byte) (Utilities.b.nextDouble() * 256.0d)) ^ abdVar.random[i9]);
                    }
                    y5aVar.getMessagesStorage().J();
                    BigInteger valueOf = BigInteger.valueOf(messagesStorage.H);
                    BigInteger bigInteger = new BigInteger(1, bArr3);
                    xl7 messagesStorage9 = y5aVar.getMessagesStorage();
                    messagesStorage9.J();
                    byte[] byteArray = valueOf.modPow(bigInteger, new BigInteger(1, messagesStorage9.y)).toByteArray();
                    if (byteArray.length > 256) {
                        byte[] bArr4 = new byte[256];
                        System.arraycopy(byteArray, 1, bArr4, 0, 256);
                        byteArray = bArr4;
                    }
                    ?? tLMethod = new TLMethod();
                    tLMethod.g_a = byteArray;
                    tLMethod.user_id = y5aVar.getMessagesController().u1(qzcVar3);
                    tLMethod.random_id = Utilities.b.nextInt();
                    y5aVar.getConnectionsManager().sendRequest(tLMethod, new hp0(y5aVar, activity, zeVar2, bArr3, qzcVar3, (byte) 13), 2);
                    return;
                }
                y5aVar.f.clear();
                nm.h3(new u5a(y5aVar, activity, zeVar2, (byte) 0));
                return;
            case 19:
                vfa vfaVar = (vfa) obj4;
                xa7 xa7Var = (xa7) obj3;
                String str2 = (String) obj2;
                Runnable runnable = (Runnable) obj;
                xo6 xo6Var = vfaVar.x;
                if (tL_error == null) {
                    xo6Var.k(xa7Var.I1(), 0L);
                    vfaVar.getMessagesController().f4((ezc) tLObject, false);
                    xo6Var.k(xa7Var.I1(), Long.valueOf(SystemClock.elapsedRealtime()));
                }
                nm.h3(new d89(vfaVar, str2, runnable, (byte) 24));
                return;
            case 20:
                c3b c3bVar = (c3b) obj4;
                c3bVar.getClass();
                nm.h3(new p1a(c3bVar, tLObject, (CharSequence) obj3, (TL_stars.TL_starGiftUnique) obj2, (u4c) obj, tL_error, (byte) 7));
                return;
            case 21:
                nm.h3(new p1a((c3b) obj4, tLObject, (z35[]) obj3, (Long) obj2, (xna) obj, tL_error, (byte) 8));
                return;
            case 22:
                nm.h3(new n4b((o5b) obj4, (ze) obj3, tLObject, (f7c) obj2, (d8f) obj, (byte) 2));
                return;
            case 23:
                nm.h3(new p1a((o5b) obj4, tLObject, (xa7) obj3, (n4c) obj2, (ep1) obj, tL_error, (byte) 9));
                return;
            case 24:
                e5b e5bVar = (e5b) obj4;
                e5bVar.getClass();
                nm.h3(new p1a(e5bVar, tLObject, (iqc) obj3, (f5b) obj2, (d8f) obj, tL_error, (byte) 13));
                return;
            case 25:
                oj8 oj8Var = (oj8) obj4;
                mxd mxdVar = (mxd) obj2;
                ata ataVar = (ata) obj;
                if (tL_error != null && qh4.r(tL_error.text) && obj3 != null) {
                    qh4.n(oj8Var.a).u(new Object[]{mxdVar, ataVar}, obj3);
                    return;
                } else {
                    ataVar.run(tLObject, tL_error);
                    return;
                }
            case 26:
                nm.h3(new n4b((ycb) obj4, (i0e) obj3, tLObject, (ArrayList) obj2, (LongSparseArray) obj, (byte) 6));
                return;
            default:
                kgb kgbVar = (kgb) obj4;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj3;
                mxd mxdVar2 = (mxd) obj2;
                kpa kpaVar = (kpa) obj;
                if (tL_error != null && qh4.r(tL_error.text) && storyItem != null) {
                    qh4.n(kgbVar.a).u(new Object[]{mxdVar2, kpaVar}, storyItem);
                    return;
                } else {
                    kpaVar.run(tLObject, tL_error);
                    return;
                }
        }
    }

    public rv0(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.c = obj3;
        this.d = obj4;
    }

    public rv0(Object obj, Object obj2, Object obj3, String str, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.d = obj3;
        this.c = str;
    }

    public rv0(Object obj, String str, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = str;
        this.e = obj2;
        this.d = obj3;
    }
}
