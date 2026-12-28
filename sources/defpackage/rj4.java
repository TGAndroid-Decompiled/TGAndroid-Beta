package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.opengl.GLES20;
import android.text.TextUtils;
import android.util.Pair;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
public final class rj4 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public rj4(bz4 bz4Var, TLObject tLObject, gj7 gj7Var) {
        this.a = (byte) 8;
        this.c = bz4Var;
        this.d = tLObject;
        this.b = gj7Var;
    }

    @Override
    public final void run() {
        int i;
        int i2;
        int[] iArr;
        File file;
        int i3;
        String str;
        boolean z;
        ovf ovfVar;
        byte b = this.a;
        Bitmap bitmap = null;
        byte[] bArr = null;
        r7 = null;
        r7 = null;
        r7 = null;
        int[] iArr2 = null;
        Bitmap decodeFile = null;
        Pair pair = null;
        bitmap = null;
        int i4 = 0;
        r8 = false;
        boolean z2 = false;
        r8 = false;
        r8 = false;
        boolean z3 = false;
        Object obj = this.d;
        Object obj2 = this.b;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                vj4 vj4Var = (vj4) obj3;
                TLObject tLObject = (TLObject) obj;
                e eVar = vj4Var.q1;
                hk4.F0((TLRPC.TL_error) obj2, eVar, new u41(vj4Var.U1, null));
                if (tLObject instanceof x6d) {
                    gj7.g1().edit().putBoolean("n_0", true).apply();
                    vj4Var.dismiss();
                    eVar.getMessagesController().p3(true, null);
                    eVar.presentFragment(new ej4(vj4Var.S1, ((x6d) tLObject).invite));
                    return;
                }
                return;
            case 1:
                bk4 bk4Var = (bk4) obj3;
                ak4 ak4Var = (ak4) obj;
                if (((TLRPC.TL_error) obj2) != null) {
                    u41.b0(bk4Var.a).t(ki6.M0(2131743328, null), null).j();
                    nm.r(ak4Var);
                    return;
                }
                return;
            case 2:
                lk4 lk4Var = (lk4) obj3;
                Bitmap[] bitmapArr = (Bitmap[]) obj2;
                CountDownLatch countDownLatch = (CountDownLatch) obj;
                pk4 pk4Var = lk4Var.N;
                int[] iArr3 = pk4Var.U0;
                if (iArr3 != null) {
                    i = iArr3[(!pk4Var.g1 ? 1 : 0) == true ? 1 : 0];
                } else {
                    i = 0;
                }
                GLES20.glBindFramebuffer(36160, i);
                GLES20.glFramebufferTexture2D(36160, 36064, 3553, pk4Var.g(!lk4Var.X ? 1 : 0), 0);
                GLES20.glClear(0);
                int i5 = lk4Var.Y;
                if (i5 != 0 && (i2 = lk4Var.Z) != 0) {
                    ByteBuffer allocateDirect = ByteBuffer.allocateDirect((i5 * i2) << 2);
                    GLES20.glReadPixels(0, 0, lk4Var.Y, lk4Var.Z, 6408, 5121, allocateDirect);
                    bitmap = Bitmap.createBitmap(lk4Var.Y, lk4Var.Z, Bitmap.Config.ARGB_8888);
                    bitmap.copyPixelsFromBuffer(allocateDirect);
                }
                bitmapArr[0] = bitmap;
                countDownLatch.countDown();
                GLES20.glBindFramebuffer(36160, 0);
                GLES20.glClear(0);
                return;
            case 3:
                ze zeVar = (ze) obj2;
                ni7 ni7Var = (ni7) obj;
                FiltersSetupActivity filtersSetupActivity = ((dm4) obj3).e;
                if (zeVar != null) {
                    try {
                        zeVar.dismiss();
                    } catch (Exception e) {
                        tg4.g(e, true);
                    }
                }
                filtersSetupActivity.getMessagesController().z4(ni7Var);
                xl7 messagesStorage = filtersSetupActivity.getMessagesStorage();
                messagesStorage.a.b(new yj7(messagesStorage, ni7Var, (byte) 7));
                return;
            case 4:
                is4 is4Var = (is4) obj3;
                is4Var.t2 = -1;
                n41 I = u41.b0((e) obj2).I(2131624068, ki6.a0(null, null, 2131750581, is4Var.W1), ki6.G(((ArrayList) obj).size(), "FolderLinkDeletedSubtitle", new Object[0]));
                I.j = 5000;
                I.j();
                is4Var.u2 = true;
                is4Var.dismiss();
                is4Var.q1.getMessagesController().m2(is4Var.S1);
                return;
            case 5:
                is4 is4Var2 = (is4) obj3;
                is4Var2.t2 = is4Var2.q1.getConnectionsManager().sendRequest((TLMethod) obj2, new i04(is4Var2, (Pair) obj, (byte) 7));
                return;
            case 6:
                yy4 yy4Var = (yy4) obj3;
                String str2 = (String) obj;
                float f = yy4Var.O;
                if (obj2 != null) {
                    int min = (int) Math.min(nm.q.x / 3.0f, nm.M(330.0f));
                    if (obj2 instanceof uu6) {
                        uu6 uu6Var = (uu6) obj2;
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = true;
                        yy4Var.c(uu6Var, options);
                        kgb.B(options, min);
                        options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                        options.inDither = true;
                        options.inJustDecodeBounds = false;
                        Bitmap c = yy4Var.c(uu6Var, options);
                        if (c != null && c.getHeight() / c.getWidth() < f) {
                            if (uu6Var.T == 0 && uu6Var.U == 0 && !c.isRecycled()) {
                                iArr2 = aih.b(c, true);
                                uu6Var.T = iArr2[0];
                                uu6Var.U = iArr2[1];
                            } else {
                                int i6 = uu6Var.T;
                                if (i6 != 0 && (i3 = uu6Var.U) != 0) {
                                    iArr2 = new int[]{i6, i3};
                                }
                            }
                        }
                        iArr = iArr2;
                        decodeFile = c;
                    } else if ((obj2 instanceof kgb) && (file = ((kgb) obj2).O0) != null) {
                        BitmapFactory.Options options2 = new BitmapFactory.Options();
                        options2.inJustDecodeBounds = true;
                        BitmapFactory.decodeFile(file.getPath(), options2);
                        kgb.B(options2, min);
                        options2.inPreferredConfig = Bitmap.Config.ARGB_8888;
                        options2.inDither = true;
                        options2.inJustDecodeBounds = false;
                        decodeFile = BitmapFactory.decodeFile(file.getPath(), options2);
                        iArr = null;
                    } else {
                        iArr = null;
                    }
                    pair = new Pair(decodeFile, iArr);
                }
                nm.h3(new rj4(yy4Var, str2, pair, (byte) 7));
                return;
            case 7:
                yy4 yy4Var2 = (yy4) obj3;
                String str3 = (String) obj2;
                Pair pair2 = (Pair) obj;
                Bitmap bitmap2 = (Bitmap) pair2.first;
                int[] iArr4 = (int[]) pair2.second;
                if (bitmap2 != null) {
                    if (str3 != null) {
                        yy4.j0.put(str3, bitmap2);
                        HashMap hashMap = yy4.i0;
                        Integer num = (Integer) hashMap.get(str3);
                        if (num != null) {
                            hashMap.put(str3, Integer.valueOf(num.intValue() + 1));
                        } else {
                            hashMap.put(str3, 1);
                        }
                    }
                    if (!TextUtils.equals(str3, yy4Var2.V)) {
                        yy4.d(str3);
                        return;
                    }
                    yy4Var2.a = bitmap2;
                    ?? r1 = yy4Var2.d;
                    if (iArr4 == null) {
                        r1.setShader(null);
                        yy4Var2.e = null;
                    } else {
                        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, iArr4, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                        yy4Var2.e = linearGradient;
                        r1.setShader(linearGradient);
                    }
                    yy4Var2.h();
                    yy4Var2.invalidate();
                    return;
                }
                return;
            case 8:
                bz4 bz4Var = (bz4) obj3;
                TLObject tLObject2 = (TLObject) obj;
                gj7 gj7Var = (gj7) obj2;
                bz4Var.r = true;
                bz4Var.d = false;
                if (tLObject2 instanceof l7d) {
                    l7d l7dVar = (l7d) tLObject2;
                    gj7Var.q4(l7dVar.users, false);
                    gj7Var.j4(l7dVar.chats, false);
                    xl7.b0(bz4Var.x.a).r1(l7dVar.users, l7dVar.chats, true, true);
                    bz4Var.E();
                    return;
                }
                return;
            case 9:
                ((lm1) obj2).m(((i15) obj3).a, ((mcc) obj).slug);
                return;
            case 10:
                z35 z35Var = (z35) obj3;
                TLObject tLObject3 = (TLObject) obj;
                if (TextUtils.equals(z35Var.j2, (String) obj2)) {
                    z35Var.k2 = -1;
                    z35Var.e2.clear();
                    z35Var.f2.clear();
                    if (tLObject3 instanceof j7d) {
                        j7d j7dVar = (j7d) tLObject3;
                        gj7 w1 = gj7.w1(z35Var.a);
                        w1.q4(j7dVar.users, false);
                        w1.j4(j7dVar.chats, false);
                        HashSet hashSet = new HashSet();
                        z35Var.U0(j7dVar.my_results, hashSet);
                        z35Var.U0(j7dVar.results, hashSet);
                    }
                    z35Var.h2.O(true);
                    return;
                }
                return;
            case 11:
                WalletEngine2.ImportedWalletProof importedWalletProof = (WalletEngine2.ImportedWalletProof) obj3;
                Exception exc = (Exception) obj2;
                w7f w7fVar = (w7f) obj;
                if (importedWalletProof == null) {
                    StringBuilder sb = new StringBuilder("failed to prove: ");
                    String str4 = "PROOF_ERROR";
                    if (exc == null || exc.getMessage() == null) {
                        str = "PROOF_ERROR";
                    } else {
                        str = exc.getMessage();
                    }
                    sb.append(str);
                    c.p(sb.toString(), exc);
                    if (exc != null && exc.getMessage() != null) {
                        str4 = exc.getMessage();
                    }
                    w7fVar.a(null, str4);
                    return;
                }
                c.V("proof done");
                w7fVar.a(importedWalletProof, null);
                return;
            case 12:
                c cVar = (c) obj3;
                ha5 ha5Var = (ha5) obj;
                if (cVar.R.get((String) obj2) == ha5Var) {
                    ha5Var.e = true;
                    ArrayList arrayList = ha5Var.f;
                    cVar.F0(ha5Var);
                    int size = arrayList.size();
                    while (i4 < size) {
                        Object obj4 = arrayList.get(i4);
                        i4++;
                        ((d8f) obj4).a(ha5Var);
                    }
                    arrayList.clear();
                    cVar.Z();
                    return;
                }
                return;
            case 13:
                ((oc5) obj3).f = false;
                ((en3) obj2).a((String) obj);
                return;
            case 14:
                sc5 sc5Var = (sc5) obj3;
                ssc sscVar = (ssc) obj2;
                sc5Var.getClass();
                z72 z72Var = new z72((d8f) obj, (byte) 2);
                if (sscVar != null && sscVar.dapp_client_id != null && sscVar.client_id != null && sscVar.nonce != null) {
                    if (!sc5Var.c.add(Long.valueOf(sscVar.id))) {
                        z72Var.a("A TON Connect operation is already in progress");
                        return;
                    }
                    sh7 sh7Var = new sh7(sc5Var, sscVar, z72Var, (byte) 23);
                    if (sscVar.closed) {
                        sh7Var.a(null);
                        return;
                    } else {
                        sc5Var.b.H0(new rj4(sc5Var, sh7Var, sscVar, (byte) 17));
                        return;
                    }
                }
                z72Var.a("Missing TON Connect session data");
                return;
            case 15:
                ((jg2) obj3).a((a9c) obj2, (String) obj);
                return;
            case 16:
                pc5 pc5Var = (pc5) obj2;
                v61 v61Var = (v61) obj;
                if (!((bm3) obj3).canScrollVertically(1)) {
                    pc5Var.p = true;
                }
                if (pc5Var.p && !pc5Var.m && !pc5Var.n) {
                    z3 = true;
                }
                v61Var.setEnabled(z3);
                return;
            case 17:
                sc5 sc5Var2 = (sc5) obj3;
                sh7 sh7Var2 = (sh7) obj2;
                ssc sscVar2 = (ssc) obj;
                c cVar2 = sc5Var2.b;
                String A = cVar2.A();
                byte[] G = cVar2.G();
                if (G != null) {
                    bArr = (byte[]) G.clone();
                }
                byte[] bArr2 = bArr;
                if (A != null && bArr2 != null) {
                    cVar2.H(true, false, false, new zn1(sc5Var2, sh7Var2, sscVar2, A, bArr2, (byte) 6));
                    return;
                } else {
                    sh7Var2.a("Wallet is not ready");
                    return;
                }
            case 18:
                sc5 sc5Var3 = (sc5) obj3;
                oc5 oc5Var = (oc5) obj2;
                sc5Var3.getClass();
                en3 en3Var = new en3((gc5) obj, (byte) 15);
                ssc sscVar3 = oc5Var.e;
                if (!sscVar3.closed && !sscVar3.closing && sscVar3.manifest_error == null && sscVar3.manifest != null) {
                    if (oc5Var.f) {
                        en3Var.a("A TON Connect operation is already in progress");
                        return;
                    }
                    oc5Var.f = true;
                    sc5Var3.b.H0(new mp1(sc5Var3, oc5Var, en3Var, sscVar3, (byte) 27));
                    return;
                }
                en3Var.a("The dApp manifest is unavailable or the session is closed");
                return;
            case 19:
                boolean[] zArr = (boolean[]) obj2;
                dd5 dd5Var = (dd5) obj;
                gd5.a.remove((bv) obj3);
                if (!zArr[0]) {
                    zArr[0] = true;
                    u41.c0(ki6.M0(2131742305, null));
                    dd5Var.a();
                    return;
                }
                return;
            case 20:
                fd5 fd5Var = (fd5) obj3;
                v61 v61Var2 = (v61) obj2;
                v61 v61Var3 = (v61) obj;
                boolean a = fd5Var.a();
                if (!a && !fd5Var.d) {
                    z = true;
                } else {
                    z = false;
                }
                v61Var2.setEnabled(z);
                if (!a && !fd5Var.d) {
                    z2 = true;
                }
                v61Var3.setEnabled(z2);
                return;
            case 21:
                kd5 kd5Var = (kd5) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                TLObject tLObject4 = (TLObject) obj;
                if (tL_error != null) {
                    kd5Var.a.b(false);
                    u41.e0(tL_error);
                    return;
                } else if (emb.d(hqb.boolFalse, tLObject4)) {
                    kd5Var.a.b(false);
                    emb.w(null, 2131743328, u41.b0(kd5Var), null);
                    return;
                } else {
                    kd5Var.finishFragment();
                    return;
                }
            case 22:
                fi5 fi5Var = (fi5) obj3;
                lh5 lh5Var = (lh5) obj2;
                lh5 lh5Var2 = (lh5) obj;
                ValueAnimator valueAnimator = fi5Var.R0;
                if (valueAnimator != null) {
                    valueAnimator.start();
                }
                lh5Var.animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f).setListener(new di5(fi5Var, lh5Var, (byte) 3)).setDuration(100L).start();
                if (lh5Var2 != null) {
                    lh5Var2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).setListener(new jh5(lh5Var2, (byte) 3)).start();
                    return;
                }
                return;
            case 23:
                hj5 hj5Var = (hj5) obj3;
                ArrayList arrayList2 = (ArrayList) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                jj5 jj5Var = hj5Var.M;
                v3a v3aVar = hj5Var.f;
                if (hj5Var.n) {
                    hj5Var.h = null;
                    hj5Var.d = arrayList2;
                    hj5Var.e = arrayList3;
                    v3aVar.f(arrayList2, null);
                    jj5Var.C0(hj5Var.L);
                    hj5Var.f();
                    if (hj5Var.n && !v3aVar.e() && hj5Var.b() == 0) {
                        jj5Var.s.e(false, true);
                        return;
                    }
                    return;
                }
                return;
            case 24:
                co0 co0Var = (co0) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                String str5 = (String) obj;
                ArrayList arrayList5 = new ArrayList();
                for (int i7 = 0; i7 < arrayList4.size(); i7++) {
                    f21 f21Var = (f21) arrayList4.get(i7);
                    if (co0.n(f21Var.c, str5) || ((ovfVar = f21Var.d) != null && (co0.n(ovfVar.c, str5) || co0.n(f21Var.d.d, str5)))) {
                        arrayList5.add(f21Var);
                    }
                }
                nm.h3(new va5(co0Var, arrayList5, (byte) 12));
                return;
            case 25:
                ((ts5) obj3).a.a((Bitmap) obj2, (dt4) obj);
                return;
            case 26:
                String str6 = (String) obj2;
                zf4 zf4Var = (zf4) obj;
                xt5 xt5Var = (xt5) ((ne) obj3).c;
                HashMap hashMap2 = xt5Var.h;
                ?? r2 = xt5Var.i;
                lt5 lt5Var = (lt5) hashMap2.remove(str6);
                if (lt5Var != null) {
                    ArrayList arrayList6 = lt5Var.v;
                    xt5Var.g.remove(str6);
                    ArrayList arrayList7 = new ArrayList();
                    for (int i8 = 0; i8 < arrayList6.size(); i8++) {
                        String str7 = (String) lt5Var.x.get(i8);
                        String str8 = (String) lt5Var.y.get(i8);
                        int intValue = ((Integer) lt5Var.z.get(i8)).intValue();
                        ImageReceiver imageReceiver = (ImageReceiver) arrayList6.get(i8);
                        int intValue2 = ((Integer) lt5Var.w.get(i8)).intValue();
                        lt5 lt5Var2 = (lt5) r2.get(str7);
                        if (lt5Var2 == null) {
                            lt5Var2 = new lt5(xt5Var);
                            lt5Var2.a = lt5Var.a;
                            lt5Var2.h = lt5Var.h;
                            lt5Var2.o = lt5Var.o;
                            lt5Var2.p = zf4Var.g();
                            lt5Var2.j = lt5Var.j;
                            lt5Var2.c = lt5Var.c;
                            lt5Var2.d = str7;
                            lt5Var2.i = lt5Var.i;
                            lt5Var2.m = intValue;
                            lt5Var2.g = lt5Var.g;
                            lt5Var2.r = lt5Var.r;
                            lt5Var2.u = new mt5(xt5Var, lt5Var2);
                            lt5Var2.f = str8;
                            lt5Var2.l = lt5Var.l;
                            lt5Var2.n = lt5Var.n;
                            r2.put(str7, lt5Var2);
                            xt5Var.j.add(xt5.j(str7));
                            arrayList7.add(lt5Var2.u);
                        }
                        lt5Var2.a(imageReceiver, str7, str8, intValue, intValue2);
                    }
                    for (int i9 = 0; i9 < arrayList7.size(); i9++) {
                        mt5 mt5Var = (mt5) arrayList7.get(i9);
                        lt5 lt5Var3 = mt5Var.c;
                        if (lt5Var3.m == 1) {
                            xt5Var.q.b(mt5Var);
                        } else {
                            ny2 ny2Var = xt5Var.p;
                            boolean z4 = lt5Var3.a;
                            if (!z4) {
                                ny2Var.getClass();
                                mt5Var = new ms3(z4 ? 1 : 0, mt5Var);
                            }
                            ((ls3) ny2Var.b).execute(mt5Var);
                        }
                    }
                    return;
                }
                return;
            case 27:
                ((mt5) obj3).c.c((Drawable) obj2, (String) obj);
                return;
            case 28:
                az5 az5Var = (az5) obj3;
                qac qacVar = (qac) obj2;
                String str9 = (String) obj;
                if (!az5Var.Q) {
                    az5Var.f.setText(qacVar.value);
                    gj7.g1().edit().putString("language_showed2", str9.toLowerCase()).apply();
                    return;
                }
                return;
            default:
                hz5 hz5Var = (hz5) obj3;
                ArrayList arrayList8 = (ArrayList) obj2;
                ArrayList arrayList9 = (ArrayList) obj;
                if (hz5Var.h) {
                    hz5Var.d = arrayList8;
                    hz5Var.e = arrayList9;
                    hz5Var.f();
                    hz5Var.n.r.e(false, true);
                    return;
                }
                return;
        }
    }

    public rj4(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }

    public rj4(c cVar, WalletEngine2.ImportedWalletProof importedWalletProof, Exception exc, w7f w7fVar) {
        this.a = (byte) 11;
        this.c = importedWalletProof;
        this.b = exc;
        this.d = w7fVar;
    }
}
