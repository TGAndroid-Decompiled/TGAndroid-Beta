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
public final class c9b implements jmc {
    public final byte a;
    public final Object b;

    public c9b(Object obj, byte b) {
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
        kjc kjcVar;
        byte b = this.a;
        int i3 = 0;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                d9b d9bVar = (d9b) obj3;
                ArrayList arrayList2 = (ArrayList) obj;
                kjc kjcVar2 = (kjc) obj2;
                boolean z2 = d9bVar.e;
                int i4 = d9bVar.d;
                long j = d9bVar.f;
                int i5 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                int i6 = d9bVar.c;
                if (i5 != 0) {
                    tu0 g = tu0.g(i6);
                    ArrayList arrayList3 = g.k(j).a[i4];
                    int size = arrayList3.size();
                    while (i3 < size) {
                        Object obj4 = arrayList3.get(i3);
                        i3++;
                        int i7 = z8b.b;
                        zhc M = zhc.M(z8b.class);
                        M.H = (TL_stars.StarsTransaction) obj4;
                        M.r = true;
                        arrayList2.add(M);
                    }
                    if (!g.k(j).e[i4]) {
                        arrayList2.add(zhc.q(arrayList2.size(), 7));
                        arrayList2.add(zhc.q(arrayList2.size(), 7));
                        arrayList2.add(zhc.q(arrayList2.size(), 7));
                        return;
                    }
                    return;
                }
                a7b v = a7b.v(i6, z2);
                ArrayList[] arrayListArr = v.q;
                if (z2 && s75.c(i6)) {
                    if (d9bVar.n == null) {
                        d9bVar.n = new jcc();
                    }
                    d9bVar.r = c.D(i6).y();
                    ArrayList arrayList4 = arrayListArr[i4];
                    jcc jccVar = d9bVar.n;
                    r75 r75Var = s75.b[i6];
                    String y = c.D(i6).y();
                    HashSet hashSet = jccVar.a;
                    HashSet hashSet2 = jccVar.a;
                    HashMap hashMap = jccVar.b;
                    hashSet.clear();
                    hashMap.clear();
                    if (y != null && !y.isEmpty()) {
                        hashSet2.add(y);
                    }
                    hashMap.clear();
                    jccVar.b(4, new ArrayList(hashSet2));
                    if (r75Var == null || r75Var.g != null) {
                        str = "earnings:";
                    } else if (System.currentTimeMillis() - r75Var.e > 600000 || i4 == 1) {
                        str = "earnings:";
                    } else {
                        TL_wallet.walletTransaction wallettransaction = new TL_wallet.walletTransaction();
                        str = "earnings:";
                        wallettransaction.id = str + r75Var.b;
                        wallettransaction.pending = true;
                        wallettransaction.amount = r75Var.c;
                        wallettransaction.date = r75Var.d;
                        wallettransaction.peer = new gcc(y);
                        arrayList2.add(icc.i(wallettransaction, jccVar));
                    }
                    HashSet e = s75.e(i6);
                    int size2 = arrayList4.size();
                    int i8 = 0;
                    while (i8 < size2) {
                        Object obj5 = arrayList4.get(i8);
                        i8++;
                        TL_stars.StarsTransaction starsTransaction = (TL_stars.StarsTransaction) obj5;
                        String str3 = starsTransaction.id;
                        if (str3 != null && ((e.contains(str3) || (r75Var != null && starsTransaction.id.equals(r75Var.g))) && starsTransaction.amount != null)) {
                            TL_wallet.walletTransaction wallettransaction2 = new TL_wallet.walletTransaction();
                            StringBuilder sb = new StringBuilder(str);
                            if (r75Var != null) {
                                arrayList = arrayList4;
                                if (starsTransaction.id.equals(r75Var.g)) {
                                    str2 = r75Var.b;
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
                                    wallettransaction2.peer = new gcc(y);
                                    arrayList2.add(icc.i(wallettransaction2, jccVar));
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
                            wallettransaction2.peer = new gcc(y);
                            arrayList2.add(icc.i(wallettransaction2, jccVar));
                        } else {
                            arrayList = arrayList4;
                            i2 = i4;
                            int i9 = z8b.b;
                            zhc M2 = zhc.M(z8b.class);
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
                        int i11 = z8b.b;
                        zhc M3 = zhc.M(z8b.class);
                        M3.H = (TL_stars.StarsTransaction) obj6;
                        M3.r = false;
                        arrayList2.add(M3);
                    }
                }
                if (!v.u[i]) {
                    arrayList2.add(zhc.q(arrayList2.size(), 7));
                    arrayList2.add(zhc.q(arrayList2.size(), 7));
                    arrayList2.add(zhc.q(arrayList2.size(), 7));
                    return;
                }
                return;
            case 1:
                meb mebVar = (meb) obj3;
                CharSequence charSequence = (CharSequence) obj;
                mebVar.m1.setText(charSequence);
                TLRPC.TL_stickers_renameStickerSet tL_stickers_renameStickerSet = new TLRPC.TL_stickers_renameStickerSet();
                tL_stickers_renameStickerSet.stickerset = my6.b0(mebVar.I1.set);
                tL_stickers_renameStickerSet.title = charSequence.toString();
                ConnectionsManager.getInstance(wkc.t0).sendRequest(tL_stickers_renameStickerSet, new gi1((qmc) obj2, (byte) 3));
                return;
            case 2:
                lib libVar = (lib) obj3;
                ArrayList arrayList6 = (ArrayList) obj;
                kjc kjcVar3 = (kjc) obj2;
                if (libVar.Y1 || libVar.X1 != null) {
                    TLRPC.WebPage webPage = libVar.X1;
                    gib gibVar = new gib(libVar, (byte) 0);
                    int i12 = jib.b;
                    zhc M4 = zhc.M(jib.class);
                    M4.H = webPage;
                    M4.E = gibVar;
                    arrayList6.add(M4);
                }
                arrayList6.add(zhc.k(libVar.P1));
                arrayList6.add(zhc.D(1, null));
                zhc i13 = zhc.i(2, fi6.M0(2131744194, null));
                i13.N(libVar.d2);
                arrayList6.add(i13);
                if (libVar.d2) {
                    arrayList6.add(zhc.k(libVar.Q1));
                }
                arrayList6.add(zhc.D(3, null));
                arrayList6.add(zhc.k(libVar.R1));
                return;
            case 3:
                nlb nlbVar = (nlb) obj3;
                Boolean bool = (Boolean) obj;
                Float f3 = (Float) obj2;
                if (nlbVar.Y0.getDuration() < 100) {
                    duration = nlbVar.L1.h0;
                } else {
                    duration = nlbVar.Y0.getDuration();
                }
                float floatValue = ((f3.floatValue() / 0.96f) * 0.04f) + f3.floatValue();
                whb whbVar = nlbVar.L1;
                float f4 = whbVar.a0;
                float f5 = whbVar.Z;
                float f6 = (f4 - f5) * floatValue;
                float f7 = (float) duration;
                long j2 = f6 * f7;
                clb clbVar = nlbVar.Y0;
                long j3 = (f5 * f7) + ((float) j2);
                nlbVar.N1 = j3;
                clbVar.m(j3);
                rkb rkbVar = nlbVar.w1;
                if (rkbVar != null) {
                    rkbVar.setCoverTime(nlbVar.N1);
                }
                whb whbVar2 = nlbVar.L1;
                if (whbVar2 != null && whbVar2.g) {
                    whbVar2.j = true;
                    return;
                }
                return;
            case 4:
                ((vob) obj3).a0((ArrayList) obj, (kjc) obj2);
                return;
            case 5:
                ((nrb) obj3).E0((ArrayList) obj, (kjc) obj2);
                return;
            case 6:
                mrb mrbVar = (mrb) obj3;
                ArrayList arrayList7 = (ArrayList) obj;
                kjc kjcVar4 = (kjc) obj2;
                arrayList7.add(zhc.k(mrbVar.P1));
                arrayList7.add(zhc.k(mrbVar.Q1));
                return;
            case 7:
                ((d2c) obj3).b((short[]) obj, ((Integer) obj2).intValue());
                return;
            case 8:
                ((w2c) obj3).a0((ArrayList) obj, (kjc) obj2);
                return;
            case 9:
                l3c l3cVar = (l3c) obj3;
                f55 f55Var = l3cVar.F;
                Bitmap bitmap = (Bitmap) obj2;
                l3cVar.r = (Bitmap) obj;
                Paint paint = new Paint(1);
                l3cVar.w = paint;
                Bitmap bitmap2 = l3cVar.r;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap2, tileMode, tileMode);
                l3cVar.s = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix = new ColorMatrix();
                if (vxb.I.o()) {
                    f = 0.05f;
                } else {
                    f = 0.25f;
                }
                bm.i(colorMatrix, f);
                if (vxb.I.o()) {
                    f2 = -0.02f;
                } else {
                    f2 = -0.04f;
                }
                bm.h(colorMatrix, f2);
                l3cVar.w.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                l3cVar.x = new Matrix();
                f55Var.c(bitmap);
                em0.d(f55Var, l3cVar.b);
                l3cVar.G.d();
                return;
            case 10:
                qdc qdcVar = (qdc) obj3;
                String str4 = (String) obj;
                Boolean bool2 = (Boolean) obj2;
                adc adcVar = qdcVar.u1;
                pdc pdcVar = qdcVar.D1;
                if (str4 != null) {
                    qdcVar.K1 = false;
                    qdcVar.v1.setText(qdcVar.I0(str4));
                    pdcVar.D(adcVar);
                    return;
                } else if (!qdcVar.I) {
                    int i14 = 2131743504;
                    if (qdcVar.K1) {
                        qdcVar.dismiss();
                        ov7 e2 = ov7.e();
                        if (bool2.booleanValue()) {
                            i14 = 2131743505;
                        }
                        e2.k(298, 1, fi6.M0(i14, null));
                        return;
                    }
                    m41 m41Var = new m41((FrameLayout) qdcVar.b, qdcVar.H0);
                    if (bool2.booleanValue()) {
                        i14 = 2131743505;
                    }
                    c4c.x(null, i14, m41Var, null);
                    ldc ldcVar = qdcVar.s1.e;
                    String str5 = qdcVar.r1;
                    qdcVar.q1 = str5;
                    ldcVar.setText(qdc.F0(str5, null, null, false));
                    pdcVar.D(adcVar);
                    return;
                } else {
                    return;
                }
            case 11:
                ((mjc) obj3).a0((ArrayList) obj, (kjc) obj2);
                return;
            case 12:
                z0d z0dVar = (z0d) obj3;
                TL_account.Password password = (TL_account.Password) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (password != null) {
                    z0dVar.a1 = true;
                    z0dVar.b1 = password.has_password;
                    za zaVar = z0dVar.a;
                    if (zaVar != null && (kjcVar = zaVar.h3) != null) {
                        kjcVar.O(true);
                        return;
                    }
                    return;
                }
                return;
            case 13:
                ozc ozcVar = (ozc) obj3;
                TL_toncenter.onrampSession onrampsession = (TL_toncenter.onrampSession) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (onrampsession != null && !TextUtils.isEmpty(onrampsession.url)) {
                    ozcVar.a(null);
                    e S = LaunchActivity.S();
                    if (S != null) {
                        v11.u(S.getContext(), onrampsession.url);
                        return;
                    }
                    return;
                }
                ozcVar.a((tL_error2 == null || (r1 = tL_error2.text) == null) ? "NO_SESSION" : "NO_SESSION");
                return;
            case 14:
                WalletEngine2.HttpTransport.lambda$execute$0((org.telegram.ui.Wallet.e) obj3, (TL_toncenter.apiResponse) obj, (TLRPC.TL_error) obj2);
                return;
            case 15:
                String str6 = (String) obj;
                Boolean bool3 = (Boolean) obj2;
                ((r4d) obj3).h = false;
                return;
            default:
                ((so3) obj3).a((TLRPC.TL_messages_botWidgetQueryAnswer) obj, (TLRPC.TL_error) obj2);
                return;
        }
    }
}
