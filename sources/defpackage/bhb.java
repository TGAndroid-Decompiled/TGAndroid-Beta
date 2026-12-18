package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_toncenter;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
public final class bhb implements rvc {
    public final byte a;
    public final Object b;

    public bhb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        int i;
        String str;
        ArrayList arrayList;
        int i2;
        String str2;
        boolean z;
        long duration;
        float f;
        float f2;
        ksc kscVar;
        byte b = this.a;
        int i3 = 0;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                chb chbVar = (chb) obj3;
                ArrayList arrayList2 = (ArrayList) obj;
                ksc kscVar2 = (ksc) obj2;
                boolean z2 = chbVar.e;
                int i4 = chbVar.d;
                long j = chbVar.f;
                int i5 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                int i6 = chbVar.c;
                if (i5 != 0) {
                    hv0 g = hv0.g(i6);
                    ArrayList arrayList3 = g.k(j).a[i4];
                    int size = arrayList3.size();
                    while (i3 < size) {
                        Object obj4 = arrayList3.get(i3);
                        i3++;
                        int i7 = ygb.b;
                        zqc M = zqc.M(ygb.class);
                        M.H = (TL_stars.StarsTransaction) obj4;
                        M.r = true;
                        arrayList2.add(M);
                    }
                    if (!g.k(j).e[i4]) {
                        arrayList2.add(zqc.q(arrayList2.size(), 7));
                        arrayList2.add(zqc.q(arrayList2.size(), 7));
                        arrayList2.add(zqc.q(arrayList2.size(), 7));
                        return;
                    }
                    return;
                }
                afb v = afb.v(i6, z2);
                ArrayList[] arrayListArr = v.q;
                if (z2 && lc5.c(i6)) {
                    if (chbVar.n == null) {
                        chbVar.n = new dlc();
                    }
                    chbVar.r = c.D(i6).y();
                    ArrayList arrayList4 = arrayListArr[i4];
                    dlc dlcVar = chbVar.n;
                    kc5 kc5Var = lc5.b[i6];
                    String y = c.D(i6).y();
                    HashSet hashSet = dlcVar.a;
                    HashSet hashSet2 = dlcVar.a;
                    HashMap hashMap = dlcVar.b;
                    hashSet.clear();
                    hashMap.clear();
                    if (y != null && !y.isEmpty()) {
                        hashSet2.add(y);
                    }
                    hashMap.clear();
                    dlcVar.b(4, new ArrayList(hashSet2));
                    if (kc5Var == null || kc5Var.g != null) {
                        str = "earnings:";
                    } else if (System.currentTimeMillis() - kc5Var.e > 600000 || i4 == 1) {
                        str = "earnings:";
                    } else {
                        TL_wallet.walletTransaction wallettransaction = new TL_wallet.walletTransaction();
                        str = "earnings:";
                        wallettransaction.id = str + kc5Var.b;
                        wallettransaction.pending = true;
                        wallettransaction.amount = kc5Var.c;
                        wallettransaction.date = kc5Var.d;
                        wallettransaction.peer = new alc(y);
                        arrayList2.add(clc.i(wallettransaction, dlcVar));
                    }
                    HashSet e = lc5.e(i6);
                    int size2 = arrayList4.size();
                    int i8 = 0;
                    while (i8 < size2) {
                        Object obj5 = arrayList4.get(i8);
                        i8++;
                        TL_stars.StarsTransaction starsTransaction = (TL_stars.StarsTransaction) obj5;
                        String str3 = starsTransaction.id;
                        if (str3 != null && ((e.contains(str3) || (kc5Var != null && starsTransaction.id.equals(kc5Var.g))) && starsTransaction.amount != null)) {
                            TL_wallet.walletTransaction wallettransaction2 = new TL_wallet.walletTransaction();
                            StringBuilder sb = new StringBuilder(str);
                            if (kc5Var != null) {
                                arrayList = arrayList4;
                                if (starsTransaction.id.equals(kc5Var.g)) {
                                    str2 = kc5Var.b;
                                    sb.append(str2);
                                    wallettransaction2.id = sb.toString();
                                    if (!starsTransaction.pending && !starsTransaction.failed) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    wallettransaction2.pending = z;
                                    wallettransaction2.failed = starsTransaction.failed;
                                    i2 = i4;
                                    wallettransaction2.amount = Math.abs(starsTransaction.amount.amount);
                                    wallettransaction2.date = starsTransaction.date;
                                    wallettransaction2.peer = new alc(y);
                                    arrayList2.add(clc.i(wallettransaction2, dlcVar));
                                }
                            } else {
                                arrayList = arrayList4;
                            }
                            str2 = starsTransaction.id;
                            sb.append(str2);
                            wallettransaction2.id = sb.toString();
                            if (!starsTransaction.pending) {
                            }
                            z = false;
                            wallettransaction2.pending = z;
                            wallettransaction2.failed = starsTransaction.failed;
                            i2 = i4;
                            wallettransaction2.amount = Math.abs(starsTransaction.amount.amount);
                            wallettransaction2.date = starsTransaction.date;
                            wallettransaction2.peer = new alc(y);
                            arrayList2.add(clc.i(wallettransaction2, dlcVar));
                        } else {
                            arrayList = arrayList4;
                            i2 = i4;
                            int i9 = ygb.b;
                            zqc M2 = zqc.M(ygb.class);
                            M2.H = starsTransaction;
                            M2.r = false;
                            arrayList2.add(M2);
                        }
                        arrayList4 = arrayList;
                        i4 = i2;
                    }
                    i = i4;
                } else {
                    i = i4;
                    ArrayList arrayList5 = arrayListArr[i];
                    int size3 = arrayList5.size();
                    int i10 = 0;
                    while (i10 < size3) {
                        Object obj6 = arrayList5.get(i10);
                        i10++;
                        int i11 = ygb.b;
                        zqc M3 = zqc.M(ygb.class);
                        M3.H = (TL_stars.StarsTransaction) obj6;
                        M3.r = false;
                        arrayList2.add(M3);
                    }
                }
                if (!v.u[i]) {
                    arrayList2.add(zqc.q(arrayList2.size(), 7));
                    arrayList2.add(zqc.q(arrayList2.size(), 7));
                    arrayList2.add(zqc.q(arrayList2.size(), 7));
                    return;
                }
                return;
            case 1:
                lmb lmbVar = (lmb) obj3;
                CharSequence charSequence = (CharSequence) obj;
                lmbVar.p1.setText(charSequence);
                TLRPC.TL_stickers_renameStickerSet tL_stickers_renameStickerSet = new TLRPC.TL_stickers_renameStickerSet();
                tL_stickers_renameStickerSet.stickerset = l47.b0(lmbVar.L1.set);
                tL_stickers_renameStickerSet.title = charSequence.toString();
                ConnectionsManager.getInstance(ztc.w0).sendRequest(tL_stickers_renameStickerSet, new aj1((yvc) obj2, (byte) 3));
                return;
            case 2:
                oqb oqbVar = (oqb) obj3;
                ArrayList arrayList6 = (ArrayList) obj;
                ksc kscVar3 = (ksc) obj2;
                if (oqbVar.b2 || oqbVar.a2 != null) {
                    TLRPC.WebPage webPage = oqbVar.a2;
                    jqb jqbVar = new jqb(oqbVar, (byte) 0);
                    int i12 = mqb.b;
                    zqc M4 = zqc.M(mqb.class);
                    M4.H = webPage;
                    M4.E = jqbVar;
                    arrayList6.add(M4);
                }
                arrayList6.add(zqc.k(oqbVar.S1));
                arrayList6.add(zqc.D(1, null));
                zqc i13 = zqc.i(2, on6.M0(2131744158, null));
                i13.N(oqbVar.g2);
                arrayList6.add(i13);
                if (oqbVar.g2) {
                    arrayList6.add(zqc.k(oqbVar.T1));
                }
                arrayList6.add(zqc.D(3, null));
                arrayList6.add(zqc.k(oqbVar.U1));
                return;
            case 3:
                qtb qtbVar = (qtb) obj3;
                Boolean bool = (Boolean) obj;
                Float f3 = (Float) obj2;
                if (qtbVar.b1.getDuration() < 100) {
                    duration = qtbVar.O1.h0;
                } else {
                    duration = qtbVar.b1.getDuration();
                }
                float floatValue = ((f3.floatValue() / 0.96f) * 0.04f) + f3.floatValue();
                aqb aqbVar = qtbVar.O1;
                float f4 = aqbVar.a0;
                float f5 = aqbVar.Z;
                float f6 = (f4 - f5) * floatValue;
                float f7 = (float) duration;
                long j2 = f6 * f7;
                gtb gtbVar = qtbVar.b1;
                long j3 = (f5 * f7) + ((float) j2);
                qtbVar.Q1 = j3;
                gtbVar.m(j3);
                vsb vsbVar = qtbVar.z1;
                if (vsbVar != null) {
                    vsbVar.setCoverTime(qtbVar.Q1);
                }
                aqb aqbVar2 = qtbVar.O1;
                if (aqbVar2 != null && aqbVar2.g) {
                    aqbVar2.j = true;
                    return;
                }
                return;
            case 4:
                ((hxb) obj3).g0((ArrayList) obj, (ksc) obj2);
                return;
            case 5:
                ((c0c) obj3).L0((ArrayList) obj, (ksc) obj2);
                return;
            case 6:
                b0c b0cVar = (b0c) obj3;
                ArrayList arrayList7 = (ArrayList) obj;
                ksc kscVar4 = (ksc) obj2;
                arrayList7.add(zqc.k(b0cVar.S1));
                arrayList7.add(zqc.k(b0cVar.T1));
                return;
            case 7:
                ((yac) obj3).b((short[]) obj, ((Integer) obj2).intValue());
                return;
            case 8:
                ((qbc) obj3).g0((ArrayList) obj, (ksc) obj2);
                return;
            case 9:
                ecc eccVar = (ecc) obj3;
                x95 x95Var = eccVar.I;
                Bitmap bitmap = (Bitmap) obj2;
                eccVar.r = (Bitmap) obj;
                Paint paint = new Paint(1);
                eccVar.w = paint;
                Bitmap bitmap2 = eccVar.r;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap2, tileMode, tileMode);
                eccVar.s = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix = new ColorMatrix();
                if (j6c.I.o()) {
                    f = 0.05f;
                } else {
                    f = 0.25f;
                }
                cm.i(colorMatrix, f);
                if (j6c.I.o()) {
                    f2 = -0.02f;
                } else {
                    f2 = -0.04f;
                }
                cm.h(colorMatrix, f2);
                eccVar.w.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                eccVar.x = new Matrix();
                x95Var.c(bitmap);
                um0.d(x95Var, eccVar.b);
                eccVar.J.d();
                return;
            case 10:
                rmc rmcVar = (rmc) obj3;
                String str4 = (String) obj;
                Boolean bool2 = (Boolean) obj2;
                bmc bmcVar = rmcVar.x1;
                qmc qmcVar = rmcVar.G1;
                if (str4 != null) {
                    rmcVar.N1 = false;
                    rmcVar.y1.setText(rmcVar.I0(str4));
                    qmcVar.D(bmcVar);
                    return;
                } else if (!rmcVar.L) {
                    int i14 = 2131743468;
                    if (rmcVar.N1) {
                        rmcVar.dismiss();
                        v18 e2 = v18.e();
                        if (bool2.booleanValue()) {
                            i14 = 2131743469;
                        }
                        e2.k(298, 1, on6.M0(i14, null));
                        return;
                    }
                    d51 d51Var = new d51((FrameLayout) rmcVar.b, rmcVar.K0);
                    if (bool2.booleanValue()) {
                        i14 = 2131743469;
                    }
                    cyb.v(null, i14, d51Var, null);
                    mmc mmcVar = rmcVar.v1.e;
                    String str5 = rmcVar.u1;
                    rmcVar.t1 = str5;
                    mmcVar.setText(rmc.F0(str5, null, null, false));
                    qmcVar.D(bmcVar);
                    return;
                } else {
                    return;
                }
            case 11:
                ((msc) obj3).g0((ArrayList) obj, (ksc) obj2);
                return;
            case 12:
                wsc wscVar = (wsc) obj3;
                ArrayList arrayList8 = (ArrayList) obj;
                ksc kscVar5 = (ksc) obj2;
                vsc vscVar = wscVar.U1;
                vsc vscVar2 = wscVar.T1;
                if (vscVar2 != null) {
                    ArrayList arrayList9 = vscVar2.b;
                    if (!arrayList9.isEmpty()) {
                        arrayList8.add(zqc.u(-2, on6.M0(2131749300, null)));
                        int size4 = arrayList9.size();
                        int i15 = 0;
                        while (i15 < size4) {
                            Object obj7 = arrayList9.get(i15);
                            i15++;
                            arrayList8.add(n75.j((TL_stars.SavedStarGift) obj7, false, false));
                        }
                    }
                    if (!vscVar2.e) {
                        while (i3 < 3) {
                            zqc q = zqc.q(10 + i3, 35);
                            q.v = 1;
                            arrayList8.add(q);
                            i3++;
                        }
                        return;
                    }
                    ArrayList arrayList10 = vscVar.b;
                    if (!arrayList10.isEmpty()) {
                        arrayList8.add(zqc.u(-3, on6.M0(2131749301, null)));
                        int size5 = arrayList10.size();
                        int i16 = 0;
                        while (i16 < size5) {
                            Object obj8 = arrayList10.get(i16);
                            i16++;
                            arrayList8.add(n75.j((TL_stars.SavedStarGift) obj8, false, false));
                        }
                    }
                    if (!vscVar.e) {
                        while (i3 < 3) {
                            zqc q2 = zqc.q(20 + i3, 35);
                            q2.v = 1;
                            arrayList8.add(q2);
                            i3++;
                        }
                        return;
                    } else if (arrayList9.isEmpty() && arrayList10.isEmpty()) {
                        arrayList8.add(zqc.g(on6.M0(2131749925, null)));
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 13:
                ArrayList arrayList11 = (ArrayList) obj;
                ksc kscVar6 = (ksc) obj2;
                yuc yucVar = (yuc) ((pd4) obj3).S1;
                if (yucVar != null) {
                    arrayList11.add(zqc.F(cm.M(14.0f)));
                    bvc.d(yucVar, arrayList11);
                    return;
                }
                return;
            case 14:
                vbd vbdVar = (vbd) obj3;
                TL_account.Password password = (TL_account.Password) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (password != null) {
                    vbdVar.d1 = true;
                    vbdVar.e1 = password.has_password;
                    za zaVar = vbdVar.a;
                    if (zaVar != null && (kscVar = zaVar.k3) != null) {
                        kscVar.O(true);
                        return;
                    }
                    return;
                }
                return;
            case 15:
                kad kadVar = (kad) obj3;
                TL_toncenter.onrampSession onrampsession = (TL_toncenter.onrampSession) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (onrampsession != null && !TextUtils.isEmpty(onrampsession.url)) {
                    kadVar.a(null);
                    e S = LaunchActivity.S();
                    if (S != null) {
                        l21.u(S.getContext(), onrampsession.url);
                        return;
                    }
                    return;
                }
                kadVar.a((tL_error2 == null || (r1 = tL_error2.text) == null) ? "NO_SESSION" : "NO_SESSION");
                return;
            case 16:
                WalletEngine2.HttpTransport.lambda$execute$0((org.telegram.ui.Wallet.e) obj3, (TL_toncenter.apiResponse) obj, (TLRPC.TL_error) obj2);
                return;
            case 17:
                String str6 = (String) obj;
                Boolean bool3 = (Boolean) obj2;
                ((nfd) obj3).h = false;
                return;
            default:
                ((hr3) obj3).a((TLRPC.TL_messages_botWidgetQueryAnswer) obj, (TLRPC.TL_error) obj2);
                return;
        }
    }
}
