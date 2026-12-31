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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
public final class ih4 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public ih4(mw4 mw4Var, TLObject tLObject, gg7 gg7Var) {
        this.a = (byte) 9;
        this.d = mw4Var;
        this.c = tLObject;
        this.b = gg7Var;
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
        d7g d7gVar;
        byte b = this.a;
        Bitmap bitmap = null;
        byte[] bArr = null;
        r8 = null;
        r8 = null;
        r8 = null;
        int[] iArr2 = null;
        Bitmap decodeFile = null;
        Pair pair = null;
        bitmap = null;
        int i4 = 0;
        r9 = false;
        boolean z2 = false;
        r9 = false;
        r9 = false;
        boolean z3 = false;
        Object obj = this.c;
        Object obj2 = this.b;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                ?? r0 = (yh4) obj3;
                TLObject tLObject = (TLObject) obj;
                r0.getClass();
                yh4.E0((jxb) obj2, r0, j41.b0(r0));
                if (tLObject instanceof uhd) {
                    gg7.g1().edit().putBoolean("n_0", true).apply();
                    r0.getMessagesController().n3(true, null);
                    uhd uhdVar = (uhd) tLObject;
                    zg4 zg4Var = new zg4(r0.r, uhdVar.invite);
                    zg4Var.y = new eh4(r0, (byte) 3);
                    zg4Var.x = new eh4(r0, (byte) 4);
                    r0.presentFragment(zg4Var);
                    pm.i3(new hh4(r0, uhdVar, (byte) 4), 200L);
                    return;
                }
                return;
            case 1:
                ph4 ph4Var = (ph4) obj3;
                TLObject tLObject2 = (TLObject) obj;
                e eVar = ph4Var.q1;
                yh4.E0((jxb) obj2, eVar, new j41(ph4Var.U1, null));
                if (tLObject2 instanceof uhd) {
                    gg7.g1().edit().putBoolean("n_0", true).apply();
                    ph4Var.dismiss();
                    eVar.getMessagesController().n3(true, null);
                    eVar.presentFragment(new zg4(ph4Var.S1, ((uhd) tLObject2).invite));
                    return;
                }
                return;
            case 2:
                oh4 oh4Var = (oh4) obj3;
                uh4 uh4Var = (uh4) obj;
                if (((jxb) obj2) != null) {
                    j41.b0(oh4Var.a).t(rf6.M0(2131743292, null), null).j();
                    pm.r(uh4Var);
                    return;
                }
                return;
            case 3:
                ci4 ci4Var = (ci4) obj3;
                Bitmap[] bitmapArr = (Bitmap[]) obj2;
                CountDownLatch countDownLatch = (CountDownLatch) obj;
                fi4 fi4Var = ci4Var.N;
                int[] iArr3 = fi4Var.U0;
                if (iArr3 != null) {
                    i = iArr3[(!fi4Var.g1 ? 1 : 0) == true ? 1 : 0];
                } else {
                    i = 0;
                }
                GLES20.glBindFramebuffer(36160, i);
                GLES20.glFramebufferTexture2D(36160, 36064, 3553, fi4Var.g(!ci4Var.X ? 1 : 0), 0);
                GLES20.glClear(0);
                int i5 = ci4Var.Y;
                if (i5 != 0 && (i2 = ci4Var.Z) != 0) {
                    ByteBuffer allocateDirect = ByteBuffer.allocateDirect((i5 * i2) << 2);
                    GLES20.glReadPixels(0, 0, ci4Var.Y, ci4Var.Z, 6408, 5121, allocateDirect);
                    bitmap = Bitmap.createBitmap(ci4Var.Y, ci4Var.Z, Bitmap.Config.ARGB_8888);
                    bitmap.copyPixelsFromBuffer(allocateDirect);
                }
                bitmapArr[0] = bitmap;
                countDownLatch.countDown();
                GLES20.glBindFramebuffer(36160, 0);
                GLES20.glClear(0);
                return;
            case 4:
                bf bfVar = (bf) obj2;
                mf7 mf7Var = (mf7) obj;
                FiltersSetupActivity filtersSetupActivity = ((rj4) obj3).e;
                if (bfVar != null) {
                    try {
                        bfVar.dismiss();
                    } catch (Exception e) {
                        qe4.g(e, true);
                    }
                }
                filtersSetupActivity.getMessagesController().x4(mf7Var);
                wi7 messagesStorage = filtersSetupActivity.getMessagesStorage();
                messagesStorage.a.b(new zf7(messagesStorage, mf7Var, (byte) 11));
                return;
            case 5:
                vp4 vp4Var = (vp4) obj3;
                vp4Var.t2 = -1;
                c41 I = j41.b0((e) obj2).I(2131624068, rf6.a0(null, null, 2131750581, vp4Var.W1), rf6.G(((ArrayList) obj).size(), "FolderLinkDeletedSubtitle", new Object[0]));
                I.j = 5000;
                I.j();
                vp4Var.u2 = true;
                vp4Var.dismiss();
                vp4Var.q1.getMessagesController().m2(vp4Var.S1);
                return;
            case 6:
                vp4 vp4Var2 = (vp4) obj3;
                vp4Var2.t2 = vp4Var2.q1.getConnectionsManager().sendRequest((TLMethod) obj2, new sy3(vp4Var2, (Pair) obj, (byte) 7));
                return;
            case 7:
                jw4 jw4Var = (jw4) obj3;
                String str2 = (String) obj;
                float f = jw4Var.O;
                if (obj2 != null) {
                    int min = (int) Math.min(pm.q.x / 3.0f, pm.M(330.0f));
                    if (obj2 instanceof ds6) {
                        ds6 ds6Var = (ds6) obj2;
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = true;
                        jw4Var.c(ds6Var, options);
                        bbb.B(options, min);
                        options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                        options.inDither = true;
                        options.inJustDecodeBounds = false;
                        Bitmap c = jw4Var.c(ds6Var, options);
                        if (c != null && c.getHeight() / c.getWidth() < f) {
                            if (ds6Var.T == 0 && ds6Var.U == 0 && !c.isRecycled()) {
                                iArr2 = luh.b(c, true);
                                ds6Var.T = iArr2[0];
                                ds6Var.U = iArr2[1];
                            } else {
                                int i6 = ds6Var.T;
                                if (i6 != 0 && (i3 = ds6Var.U) != 0) {
                                    iArr2 = new int[]{i6, i3};
                                }
                            }
                        }
                        iArr = iArr2;
                        decodeFile = c;
                    } else if ((obj2 instanceof bbb) && (file = ((bbb) obj2).O0) != null) {
                        BitmapFactory.Options options2 = new BitmapFactory.Options();
                        options2.inJustDecodeBounds = true;
                        BitmapFactory.decodeFile(file.getPath(), options2);
                        bbb.B(options2, min);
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
                pm.h3(new ih4(jw4Var, str2, pair, (byte) 8));
                return;
            case 8:
                jw4 jw4Var2 = (jw4) obj3;
                String str3 = (String) obj2;
                Pair pair2 = (Pair) obj;
                Bitmap bitmap2 = (Bitmap) pair2.first;
                int[] iArr4 = (int[]) pair2.second;
                if (bitmap2 != null) {
                    if (str3 != null) {
                        jw4.j0.put(str3, bitmap2);
                        HashMap hashMap = jw4.i0;
                        Integer num = (Integer) hashMap.get(str3);
                        if (num != null) {
                            hashMap.put(str3, Integer.valueOf(num.intValue() + 1));
                        } else {
                            hashMap.put(str3, 1);
                        }
                    }
                    if (!TextUtils.equals(str3, jw4Var2.V)) {
                        jw4.d(str3);
                        return;
                    }
                    jw4Var2.a = bitmap2;
                    ?? r1 = jw4Var2.d;
                    if (iArr4 == null) {
                        r1.setShader(null);
                        jw4Var2.e = null;
                    } else {
                        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, iArr4, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                        jw4Var2.e = linearGradient;
                        r1.setShader(linearGradient);
                    }
                    jw4Var2.h();
                    jw4Var2.invalidate();
                    return;
                }
                return;
            case 9:
                mw4 mw4Var = (mw4) obj3;
                TLObject tLObject3 = (TLObject) obj;
                gg7 gg7Var = (gg7) obj2;
                mw4Var.r = true;
                mw4Var.d = false;
                if (tLObject3 instanceof hid) {
                    hid hidVar = (hid) tLObject3;
                    gg7Var.o4(hidVar.users, false);
                    gg7Var.h4(hidVar.chats, false);
                    wi7.c0(mw4Var.x.a).s1(hidVar.users, hidVar.chats, true, true);
                    mw4Var.E();
                    return;
                }
                return;
            case 10:
                ((tl1) obj2).l(((ty4) obj3).a, ((mbc) obj).slug);
                return;
            case 11:
                i15 i15Var = (i15) obj3;
                TLObject tLObject4 = (TLObject) obj;
                if (TextUtils.equals(i15Var.j2, (String) obj2)) {
                    i15Var.k2 = -1;
                    i15Var.e2.clear();
                    i15Var.f2.clear();
                    if (tLObject4 instanceof fid) {
                        fid fidVar = (fid) tLObject4;
                        gg7 w1 = gg7.w1(i15Var.a);
                        w1.o4(fidVar.users, false);
                        w1.h4(fidVar.chats, false);
                        HashSet hashSet = new HashSet();
                        i15Var.U0(fidVar.my_results, hashSet);
                        i15Var.U0(fidVar.results, hashSet);
                    }
                    i15Var.h2.O(true);
                    return;
                }
                return;
            case 12:
                WalletEngine2.ImportedWalletProof importedWalletProof = (WalletEngine2.ImportedWalletProof) obj3;
                Exception exc = (Exception) obj2;
                rjf rjfVar = (rjf) obj;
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
                    rjfVar.a(null, str4);
                    return;
                }
                c.V("proof done");
                rjfVar.a(importedWalletProof, null);
                return;
            case 13:
                c cVar = (c) obj3;
                o75 o75Var = (o75) obj;
                if (cVar.R.get((String) obj2) == o75Var) {
                    o75Var.e = true;
                    ArrayList arrayList = o75Var.f;
                    cVar.F0(o75Var);
                    int size = arrayList.size();
                    while (i4 < size) {
                        Object obj4 = arrayList.get(i4);
                        i4++;
                        ((yjf) obj4).a(o75Var);
                    }
                    arrayList.clear();
                    cVar.Z();
                    return;
                }
                return;
            case 14:
                ((w95) obj3).f = false;
                ((ol3) obj2).a((String) obj);
                return;
            case 15:
                aa5 aa5Var = (aa5) obj3;
                u1d u1dVar = (u1d) obj2;
                aa5Var.getClass();
                v62 v62Var = new v62((yjf) obj, (byte) 2);
                if (u1dVar != null && u1dVar.dapp_client_id != null && u1dVar.client_id != null && u1dVar.nonce != null) {
                    if (!aa5Var.c.add(Long.valueOf(u1dVar.id))) {
                        v62Var.a("A TON Connect operation is already in progress");
                        return;
                    }
                    se7 se7Var = new se7(aa5Var, u1dVar, v62Var, (byte) 24);
                    if (u1dVar.closed) {
                        se7Var.a(null);
                        return;
                    } else {
                        aa5Var.b.H0(new ih4(aa5Var, se7Var, u1dVar, (byte) 18));
                        return;
                    }
                }
                v62Var.a("Missing TON Connect session data");
                return;
            case 16:
                ((ye2) obj3).a((v7c) obj2, (String) obj);
                return;
            case 17:
                x95 x95Var = (x95) obj2;
                k61 k61Var = (k61) obj;
                if (!((mk3) obj3).canScrollVertically(1)) {
                    x95Var.p = true;
                }
                if (x95Var.p && !x95Var.m && !x95Var.n) {
                    z3 = true;
                }
                k61Var.setEnabled(z3);
                return;
            case 18:
                aa5 aa5Var2 = (aa5) obj3;
                se7 se7Var2 = (se7) obj2;
                u1d u1dVar2 = (u1d) obj;
                c cVar2 = aa5Var2.b;
                String A = cVar2.A();
                byte[] G = cVar2.G();
                if (G != null) {
                    bArr = (byte[]) G.clone();
                }
                byte[] bArr2 = bArr;
                if (A != null && bArr2 != null) {
                    cVar2.H(true, false, false, new bn1(aa5Var2, se7Var2, u1dVar2, A, bArr2, (byte) 6));
                    return;
                } else {
                    se7Var2.a("Wallet is not ready");
                    return;
                }
            case 19:
                aa5 aa5Var3 = (aa5) obj3;
                w95 w95Var = (w95) obj2;
                aa5Var3.getClass();
                ol3 ol3Var = new ol3((o95) obj, (byte) 15);
                u1d u1dVar3 = w95Var.e;
                if (!u1dVar3.closed && !u1dVar3.closing && u1dVar3.manifest_error == null && u1dVar3.manifest != null) {
                    if (w95Var.f) {
                        ol3Var.a("A TON Connect operation is already in progress");
                        return;
                    }
                    w95Var.f = true;
                    aa5Var3.b.H0(new wo1(aa5Var3, w95Var, ol3Var, u1dVar3, (byte) 27));
                    return;
                }
                ol3Var.a("The dApp manifest is unavailable or the session is closed");
                return;
            case 20:
                boolean[] zArr = (boolean[]) obj2;
                la5 la5Var = (la5) obj;
                oa5.a.remove((cv) obj3);
                if (!zArr[0]) {
                    zArr[0] = true;
                    j41.d0(rf6.M0(2131742268, null));
                    la5Var.a();
                    return;
                }
                return;
            case 21:
                na5 na5Var = (na5) obj3;
                k61 k61Var2 = (k61) obj2;
                k61 k61Var3 = (k61) obj;
                boolean a = na5Var.a();
                if (!a && !na5Var.d) {
                    z = true;
                } else {
                    z = false;
                }
                k61Var2.setEnabled(z);
                if (!a && !na5Var.d) {
                    z2 = true;
                }
                k61Var3.setEnabled(z2);
                return;
            case 22:
                sa5 sa5Var = (sa5) obj3;
                jxb jxbVar = (jxb) obj2;
                TLObject tLObject5 = (TLObject) obj;
                if (jxbVar != null) {
                    sa5Var.a.b(false);
                    j41.c0(jxbVar);
                    return;
                } else if (loa.d(flb.boolFalse, tLObject5)) {
                    sa5Var.a.b(false);
                    loa.v(null, 2131743292, j41.b0(sa5Var), null);
                    return;
                } else {
                    sa5Var.finishFragment();
                    return;
                }
            case 23:
                jf5 jf5Var = (jf5) obj3;
                qe5 qe5Var = (qe5) obj2;
                qe5 qe5Var2 = (qe5) obj;
                ValueAnimator valueAnimator = jf5Var.R0;
                if (valueAnimator != null) {
                    valueAnimator.start();
                }
                qe5Var.animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f).setListener(new hf5(jf5Var, qe5Var, (byte) 3)).setDuration(100L).start();
                if (qe5Var2 != null) {
                    qe5Var2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).setListener(new oe5(qe5Var2, (byte) 3)).start();
                    return;
                }
                return;
            case 24:
                kg5 kg5Var = (kg5) obj3;
                ArrayList arrayList2 = (ArrayList) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                mg5 mg5Var = kg5Var.M;
                sz9 sz9Var = kg5Var.f;
                if (kg5Var.n) {
                    kg5Var.h = null;
                    kg5Var.d = arrayList2;
                    kg5Var.e = arrayList3;
                    sz9Var.f(arrayList2, null);
                    mg5Var.B0(kg5Var.L);
                    kg5Var.f();
                    if (kg5Var.n && !sz9Var.e() && kg5Var.b() == 0) {
                        mg5Var.s.e(false, true);
                        return;
                    }
                    return;
                }
                return;
            case 25:
                wn0 wn0Var = (wn0) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                String str5 = (String) obj;
                ArrayList arrayList5 = new ArrayList();
                for (int i7 = 0; i7 < arrayList4.size(); i7++) {
                    u11 u11Var = (u11) arrayList4.get(i7);
                    if (wn0.n(u11Var.c, str5) || ((d7gVar = u11Var.d) != null && (wn0.n(d7gVar.c, str5) || wn0.n(u11Var.d.d, str5)))) {
                        arrayList5.add(u11Var);
                    }
                }
                pm.h3(new b85(wn0Var, arrayList5, (byte) 12));
                return;
            case 26:
                ((op5) obj3).a.a((Bitmap) obj2, (qq4) obj);
                return;
            case 27:
                String str6 = (String) obj2;
                wd4 wd4Var = (wd4) obj;
                sq5 sq5Var = (sq5) ((pe) obj3).c;
                HashMap hashMap2 = sq5Var.h;
                ?? r2 = sq5Var.i;
                gq5 gq5Var = (gq5) hashMap2.remove(str6);
                if (gq5Var != null) {
                    ArrayList arrayList6 = gq5Var.v;
                    sq5Var.g.remove(str6);
                    ArrayList arrayList7 = new ArrayList();
                    for (int i8 = 0; i8 < arrayList6.size(); i8++) {
                        String str7 = (String) gq5Var.x.get(i8);
                        String str8 = (String) gq5Var.y.get(i8);
                        int intValue = ((Integer) gq5Var.z.get(i8)).intValue();
                        ImageReceiver imageReceiver = (ImageReceiver) arrayList6.get(i8);
                        int intValue2 = ((Integer) gq5Var.w.get(i8)).intValue();
                        gq5 gq5Var2 = (gq5) r2.get(str7);
                        if (gq5Var2 == null) {
                            gq5Var2 = new gq5(sq5Var);
                            gq5Var2.a = gq5Var.a;
                            gq5Var2.h = gq5Var.h;
                            gq5Var2.o = gq5Var.o;
                            gq5Var2.p = wd4Var.g();
                            gq5Var2.j = gq5Var.j;
                            gq5Var2.c = gq5Var.c;
                            gq5Var2.d = str7;
                            gq5Var2.i = gq5Var.i;
                            gq5Var2.m = intValue;
                            gq5Var2.g = gq5Var.g;
                            gq5Var2.r = gq5Var.r;
                            gq5Var2.u = new hq5(sq5Var, gq5Var2);
                            gq5Var2.f = str8;
                            gq5Var2.l = gq5Var.l;
                            gq5Var2.n = gq5Var.n;
                            r2.put(str7, gq5Var2);
                            sq5Var.j.add(sq5.j(str7));
                            arrayList7.add(gq5Var2.u);
                        }
                        gq5Var2.a(imageReceiver, str7, str8, intValue, intValue2);
                    }
                    for (int i9 = 0; i9 < arrayList7.size(); i9++) {
                        hq5 hq5Var = (hq5) arrayList7.get(i9);
                        gq5 gq5Var3 = hq5Var.c;
                        if (gq5Var3.m == 1) {
                            sq5Var.q.b(hq5Var);
                        } else {
                            ax2 ax2Var = sq5Var.p;
                            boolean z4 = gq5Var3.a;
                            if (!z4) {
                                ax2Var.getClass();
                                hq5Var = new xq3(z4 ? 1 : 0, hq5Var);
                            }
                            ((wq3) ax2Var.b).execute(hq5Var);
                        }
                    }
                    return;
                }
                return;
            case 28:
                ((hq5) obj3).c.c((Drawable) obj2, (String) obj);
                return;
            default:
                pv5 pv5Var = (pv5) obj3;
                m9c m9cVar = (m9c) obj2;
                String str9 = (String) obj;
                if (!pv5Var.Q) {
                    pv5Var.f.setText(m9cVar.value);
                    gg7.g1().edit().putString("language_showed2", str9.toLowerCase()).apply();
                    return;
                }
                return;
        }
    }

    public ih4(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public ih4(c cVar, WalletEngine2.ImportedWalletProof importedWalletProof, Exception exc, rjf rjfVar) {
        this.a = (byte) 12;
        this.d = importedWalletProof;
        this.b = exc;
        this.c = rjfVar;
    }
}
