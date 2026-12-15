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
public final class i9b implements vmc {
    public final byte a;
    public final Object b;

    public i9b(Object obj, byte b) {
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
        vjc vjcVar;
        byte b = this.a;
        int i3 = 0;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                j9b j9bVar = (j9b) obj3;
                ArrayList arrayList2 = (ArrayList) obj;
                vjc vjcVar2 = (vjc) obj2;
                boolean z2 = j9bVar.e;
                int i4 = j9bVar.d;
                long j = j9bVar.f;
                int i5 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                int i6 = j9bVar.c;
                if (i5 != 0) {
                    tu0 g = tu0.g(i6);
                    ArrayList arrayList3 = g.k(j).a[i4];
                    int size = arrayList3.size();
                    while (i3 < size) {
                        Object obj4 = arrayList3.get(i3);
                        i3++;
                        int i7 = f9b.b;
                        kic M = kic.M(f9b.class);
                        M.H = (TL_stars.StarsTransaction) obj4;
                        M.r = true;
                        arrayList2.add(M);
                    }
                    if (!g.k(j).e[i4]) {
                        arrayList2.add(kic.q(arrayList2.size(), 7));
                        arrayList2.add(kic.q(arrayList2.size(), 7));
                        arrayList2.add(kic.q(arrayList2.size(), 7));
                        return;
                    }
                    return;
                }
                g7b v = g7b.v(i6, z2);
                ArrayList[] arrayListArr = v.q;
                if (z2 && x75.c(i6)) {
                    if (j9bVar.n == null) {
                        j9bVar.n = new ucc();
                    }
                    j9bVar.r = c.D(i6).y();
                    ArrayList arrayList4 = arrayListArr[i4];
                    ucc uccVar = j9bVar.n;
                    w75 w75Var = x75.b[i6];
                    String y = c.D(i6).y();
                    HashSet hashSet = uccVar.a;
                    HashSet hashSet2 = uccVar.a;
                    HashMap hashMap = uccVar.b;
                    hashSet.clear();
                    hashMap.clear();
                    if (y != null && !y.isEmpty()) {
                        hashSet2.add(y);
                    }
                    hashMap.clear();
                    uccVar.b(4, new ArrayList(hashSet2));
                    if (w75Var == null || w75Var.g != null) {
                        str = "earnings:";
                    } else if (System.currentTimeMillis() - w75Var.e > 600000 || i4 == 1) {
                        str = "earnings:";
                    } else {
                        TL_wallet.walletTransaction wallettransaction = new TL_wallet.walletTransaction();
                        str = "earnings:";
                        wallettransaction.id = str + w75Var.b;
                        wallettransaction.pending = true;
                        wallettransaction.amount = w75Var.c;
                        wallettransaction.date = w75Var.d;
                        wallettransaction.peer = new rcc(y);
                        arrayList2.add(tcc.i(wallettransaction, uccVar));
                    }
                    HashSet e = x75.e(i6);
                    int size2 = arrayList4.size();
                    int i8 = 0;
                    while (i8 < size2) {
                        Object obj5 = arrayList4.get(i8);
                        i8++;
                        TL_stars.StarsTransaction starsTransaction = (TL_stars.StarsTransaction) obj5;
                        String str3 = starsTransaction.id;
                        if (str3 != null && ((e.contains(str3) || (w75Var != null && starsTransaction.id.equals(w75Var.g))) && starsTransaction.amount != null)) {
                            TL_wallet.walletTransaction wallettransaction2 = new TL_wallet.walletTransaction();
                            StringBuilder sb = new StringBuilder(str);
                            if (w75Var != null) {
                                arrayList = arrayList4;
                                if (starsTransaction.id.equals(w75Var.g)) {
                                    str2 = w75Var.b;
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
                                    wallettransaction2.peer = new rcc(y);
                                    arrayList2.add(tcc.i(wallettransaction2, uccVar));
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
                            wallettransaction2.peer = new rcc(y);
                            arrayList2.add(tcc.i(wallettransaction2, uccVar));
                        } else {
                            arrayList = arrayList4;
                            i2 = i4;
                            int i9 = f9b.b;
                            kic M2 = kic.M(f9b.class);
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
                        int i11 = f9b.b;
                        kic M3 = kic.M(f9b.class);
                        M3.H = (TL_stars.StarsTransaction) obj6;
                        M3.r = false;
                        arrayList2.add(M3);
                    }
                }
                if (!v.u[i]) {
                    arrayList2.add(kic.q(arrayList2.size(), 7));
                    arrayList2.add(kic.q(arrayList2.size(), 7));
                    arrayList2.add(kic.q(arrayList2.size(), 7));
                    return;
                }
                return;
            case 1:
                seb sebVar = (seb) obj3;
                CharSequence charSequence = (CharSequence) obj;
                sebVar.m1.setText(charSequence);
                TLRPC.TL_stickers_renameStickerSet tL_stickers_renameStickerSet = new TLRPC.TL_stickers_renameStickerSet();
                tL_stickers_renameStickerSet.stickerset = sy6.b0(sebVar.I1.set);
                tL_stickers_renameStickerSet.title = charSequence.toString();
                ConnectionsManager.getInstance(ilc.t0).sendRequest(tL_stickers_renameStickerSet, new gi1((cnc) obj2, (byte) 3));
                return;
            case 2:
                xib xibVar = (xib) obj3;
                ArrayList arrayList6 = (ArrayList) obj;
                vjc vjcVar3 = (vjc) obj2;
                if (xibVar.Y1 || xibVar.X1 != null) {
                    TLRPC.WebPage webPage = xibVar.X1;
                    sib sibVar = new sib(xibVar, (byte) 0);
                    int i12 = vib.b;
                    kic M4 = kic.M(vib.class);
                    M4.H = webPage;
                    M4.E = sibVar;
                    arrayList6.add(M4);
                }
                arrayList6.add(kic.k(xibVar.P1));
                arrayList6.add(kic.D(1, null));
                kic i13 = kic.i(2, ki6.M0(2131744194, null));
                i13.N(xibVar.d2);
                arrayList6.add(i13);
                if (xibVar.d2) {
                    arrayList6.add(kic.k(xibVar.Q1));
                }
                arrayList6.add(kic.D(3, null));
                arrayList6.add(kic.k(xibVar.R1));
                return;
            case 3:
                zlb zlbVar = (zlb) obj3;
                Boolean bool = (Boolean) obj;
                Float f3 = (Float) obj2;
                if (zlbVar.Y0.getDuration() < 100) {
                    duration = zlbVar.L1.h0;
                } else {
                    duration = zlbVar.Y0.getDuration();
                }
                float floatValue = ((f3.floatValue() / 0.96f) * 0.04f) + f3.floatValue();
                iib iibVar = zlbVar.L1;
                float f4 = iibVar.a0;
                float f5 = iibVar.Z;
                float f6 = (f4 - f5) * floatValue;
                float f7 = (float) duration;
                long j2 = f6 * f7;
                olb olbVar = zlbVar.Y0;
                long j3 = (f5 * f7) + ((float) j2);
                zlbVar.N1 = j3;
                olbVar.m(j3);
                dlb dlbVar = zlbVar.w1;
                if (dlbVar != null) {
                    dlbVar.setCoverTime(zlbVar.N1);
                }
                iib iibVar2 = zlbVar.L1;
                if (iibVar2 != null && iibVar2.g) {
                    iibVar2.j = true;
                    return;
                }
                return;
            case 4:
                ((ipb) obj3).a0((ArrayList) obj, (vjc) obj2);
                return;
            case 5:
                ((bsb) obj3).E0((ArrayList) obj, (vjc) obj2);
                return;
            case 6:
                asb asbVar = (asb) obj3;
                ArrayList arrayList7 = (ArrayList) obj;
                vjc vjcVar4 = (vjc) obj2;
                arrayList7.add(kic.k(asbVar.P1));
                arrayList7.add(kic.k(asbVar.Q1));
                return;
            case 7:
                ((p2c) obj3).b((short[]) obj, ((Integer) obj2).intValue());
                return;
            case 8:
                ((i3c) obj3).a0((ArrayList) obj, (vjc) obj2);
                return;
            case 9:
                w3c w3cVar = (w3c) obj3;
                k55 k55Var = w3cVar.F;
                Bitmap bitmap = (Bitmap) obj2;
                w3cVar.r = (Bitmap) obj;
                Paint paint = new Paint(1);
                w3cVar.w = paint;
                Bitmap bitmap2 = w3cVar.r;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap2, tileMode, tileMode);
                w3cVar.s = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix = new ColorMatrix();
                if (gyb.I.o()) {
                    f = 0.05f;
                } else {
                    f = 0.25f;
                }
                bm.i(colorMatrix, f);
                if (gyb.I.o()) {
                    f2 = -0.02f;
                } else {
                    f2 = -0.04f;
                }
                bm.h(colorMatrix, f2);
                w3cVar.w.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                w3cVar.x = new Matrix();
                k55Var.c(bitmap);
                em0.d(k55Var, w3cVar.b);
                w3cVar.G.d();
                return;
            case 10:
                bec becVar = (bec) obj3;
                String str4 = (String) obj;
                Boolean bool2 = (Boolean) obj2;
                ldc ldcVar = becVar.u1;
                aec aecVar = becVar.D1;
                if (str4 != null) {
                    becVar.K1 = false;
                    becVar.v1.setText(becVar.I0(str4));
                    aecVar.D(ldcVar);
                    return;
                } else if (!becVar.I) {
                    int i14 = 2131743504;
                    if (becVar.K1) {
                        becVar.dismiss();
                        uv7 e2 = uv7.e();
                        if (bool2.booleanValue()) {
                            i14 = 2131743505;
                        }
                        e2.k(298, 1, ki6.M0(i14, null));
                        return;
                    }
                    m41 m41Var = new m41((FrameLayout) becVar.b, becVar.H0);
                    if (bool2.booleanValue()) {
                        i14 = 2131743505;
                    }
                    n4c.x(null, i14, m41Var, null);
                    wdc wdcVar = becVar.s1.e;
                    String str5 = becVar.r1;
                    becVar.q1 = str5;
                    wdcVar.setText(bec.F0(str5, null, null, false));
                    aecVar.D(ldcVar);
                    return;
                } else {
                    return;
                }
            case 11:
                ((xjc) obj3).a0((ArrayList) obj, (vjc) obj2);
                return;
            case 12:
                m1d m1dVar = (m1d) obj3;
                TL_account.Password password = (TL_account.Password) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (password != null) {
                    m1dVar.a1 = true;
                    m1dVar.b1 = password.has_password;
                    za zaVar = m1dVar.a;
                    if (zaVar != null && (vjcVar = zaVar.h3) != null) {
                        vjcVar.O(true);
                        return;
                    }
                    return;
                }
                return;
            case 13:
                b0d b0dVar = (b0d) obj3;
                TL_toncenter.onrampSession onrampsession = (TL_toncenter.onrampSession) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (onrampsession != null && !TextUtils.isEmpty(onrampsession.url)) {
                    b0dVar.a(null);
                    e S = LaunchActivity.S();
                    if (S != null) {
                        v11.u(S.getContext(), onrampsession.url);
                        return;
                    }
                    return;
                }
                b0dVar.a((tL_error2 == null || (r1 = tL_error2.text) == null) ? "NO_SESSION" : "NO_SESSION");
                return;
            case 14:
                WalletEngine2.HttpTransport.lambda$execute$0((org.telegram.ui.Wallet.e) obj3, (TL_toncenter.apiResponse) obj, (TLRPC.TL_error) obj2);
                return;
            case 15:
                String str6 = (String) obj;
                Boolean bool3 = (Boolean) obj2;
                ((f5d) obj3).h = false;
                return;
            default:
                ((so3) obj3).a((TLRPC.TL_messages_botWidgetQueryAnswer) obj, (TLRPC.TL_error) obj2);
                return;
        }
    }
}
