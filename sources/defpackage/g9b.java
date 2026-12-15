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
public final class g9b implements smc {
    public final byte a;
    public final Object b;

    public g9b(Object obj, byte b) {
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
        tjc tjcVar;
        byte b = this.a;
        int i3 = 0;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                h9b h9bVar = (h9b) obj3;
                ArrayList arrayList2 = (ArrayList) obj;
                tjc tjcVar2 = (tjc) obj2;
                boolean z2 = h9bVar.e;
                int i4 = h9bVar.d;
                long j = h9bVar.f;
                int i5 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                int i6 = h9bVar.c;
                if (i5 != 0) {
                    tu0 g = tu0.g(i6);
                    ArrayList arrayList3 = g.k(j).a[i4];
                    int size = arrayList3.size();
                    while (i3 < size) {
                        Object obj4 = arrayList3.get(i3);
                        i3++;
                        int i7 = d9b.b;
                        iic M = iic.M(d9b.class);
                        M.H = (TL_stars.StarsTransaction) obj4;
                        M.r = true;
                        arrayList2.add(M);
                    }
                    if (!g.k(j).e[i4]) {
                        arrayList2.add(iic.q(arrayList2.size(), 7));
                        arrayList2.add(iic.q(arrayList2.size(), 7));
                        arrayList2.add(iic.q(arrayList2.size(), 7));
                        return;
                    }
                    return;
                }
                e7b v = e7b.v(i6, z2);
                ArrayList[] arrayListArr = v.q;
                if (z2 && v75.c(i6)) {
                    if (h9bVar.n == null) {
                        h9bVar.n = new scc();
                    }
                    h9bVar.r = c.D(i6).y();
                    ArrayList arrayList4 = arrayListArr[i4];
                    scc sccVar = h9bVar.n;
                    u75 u75Var = v75.b[i6];
                    String y = c.D(i6).y();
                    HashSet hashSet = sccVar.a;
                    HashSet hashSet2 = sccVar.a;
                    HashMap hashMap = sccVar.b;
                    hashSet.clear();
                    hashMap.clear();
                    if (y != null && !y.isEmpty()) {
                        hashSet2.add(y);
                    }
                    hashMap.clear();
                    sccVar.b(4, new ArrayList(hashSet2));
                    if (u75Var == null || u75Var.g != null) {
                        str = "earnings:";
                    } else if (System.currentTimeMillis() - u75Var.e > 600000 || i4 == 1) {
                        str = "earnings:";
                    } else {
                        TL_wallet.walletTransaction wallettransaction = new TL_wallet.walletTransaction();
                        str = "earnings:";
                        wallettransaction.id = str + u75Var.b;
                        wallettransaction.pending = true;
                        wallettransaction.amount = u75Var.c;
                        wallettransaction.date = u75Var.d;
                        wallettransaction.peer = new pcc(y);
                        arrayList2.add(rcc.i(wallettransaction, sccVar));
                    }
                    HashSet e = v75.e(i6);
                    int size2 = arrayList4.size();
                    int i8 = 0;
                    while (i8 < size2) {
                        Object obj5 = arrayList4.get(i8);
                        i8++;
                        TL_stars.StarsTransaction starsTransaction = (TL_stars.StarsTransaction) obj5;
                        String str3 = starsTransaction.id;
                        if (str3 != null && ((e.contains(str3) || (u75Var != null && starsTransaction.id.equals(u75Var.g))) && starsTransaction.amount != null)) {
                            TL_wallet.walletTransaction wallettransaction2 = new TL_wallet.walletTransaction();
                            StringBuilder sb = new StringBuilder(str);
                            if (u75Var != null) {
                                arrayList = arrayList4;
                                if (starsTransaction.id.equals(u75Var.g)) {
                                    str2 = u75Var.b;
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
                                    wallettransaction2.peer = new pcc(y);
                                    arrayList2.add(rcc.i(wallettransaction2, sccVar));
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
                            wallettransaction2.peer = new pcc(y);
                            arrayList2.add(rcc.i(wallettransaction2, sccVar));
                        } else {
                            arrayList = arrayList4;
                            i2 = i4;
                            int i9 = d9b.b;
                            iic M2 = iic.M(d9b.class);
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
                        int i11 = d9b.b;
                        iic M3 = iic.M(d9b.class);
                        M3.H = (TL_stars.StarsTransaction) obj6;
                        M3.r = false;
                        arrayList2.add(M3);
                    }
                }
                if (!v.u[i]) {
                    arrayList2.add(iic.q(arrayList2.size(), 7));
                    arrayList2.add(iic.q(arrayList2.size(), 7));
                    arrayList2.add(iic.q(arrayList2.size(), 7));
                    return;
                }
                return;
            case 1:
                qeb qebVar = (qeb) obj3;
                CharSequence charSequence = (CharSequence) obj;
                qebVar.m1.setText(charSequence);
                TLRPC.TL_stickers_renameStickerSet tL_stickers_renameStickerSet = new TLRPC.TL_stickers_renameStickerSet();
                tL_stickers_renameStickerSet.stickerset = qy6.b0(qebVar.I1.set);
                tL_stickers_renameStickerSet.title = charSequence.toString();
                ConnectionsManager.getInstance(glc.t0).sendRequest(tL_stickers_renameStickerSet, new gi1((zmc) obj2, (byte) 3));
                return;
            case 2:
                vib vibVar = (vib) obj3;
                ArrayList arrayList6 = (ArrayList) obj;
                tjc tjcVar3 = (tjc) obj2;
                if (vibVar.Y1 || vibVar.X1 != null) {
                    TLRPC.WebPage webPage = vibVar.X1;
                    qib qibVar = new qib(vibVar, (byte) 0);
                    int i12 = tib.b;
                    iic M4 = iic.M(tib.class);
                    M4.H = webPage;
                    M4.E = qibVar;
                    arrayList6.add(M4);
                }
                arrayList6.add(iic.k(vibVar.P1));
                arrayList6.add(iic.D(1, null));
                iic i13 = iic.i(2, ii6.M0(2131744194, null));
                i13.N(vibVar.d2);
                arrayList6.add(i13);
                if (vibVar.d2) {
                    arrayList6.add(iic.k(vibVar.Q1));
                }
                arrayList6.add(iic.D(3, null));
                arrayList6.add(iic.k(vibVar.R1));
                return;
            case 3:
                xlb xlbVar = (xlb) obj3;
                Boolean bool = (Boolean) obj;
                Float f3 = (Float) obj2;
                if (xlbVar.Y0.getDuration() < 100) {
                    duration = xlbVar.L1.h0;
                } else {
                    duration = xlbVar.Y0.getDuration();
                }
                float floatValue = ((f3.floatValue() / 0.96f) * 0.04f) + f3.floatValue();
                gib gibVar = xlbVar.L1;
                float f4 = gibVar.a0;
                float f5 = gibVar.Z;
                float f6 = (f4 - f5) * floatValue;
                float f7 = (float) duration;
                long j2 = f6 * f7;
                mlb mlbVar = xlbVar.Y0;
                long j3 = (f5 * f7) + ((float) j2);
                xlbVar.N1 = j3;
                mlbVar.m(j3);
                blb blbVar = xlbVar.w1;
                if (blbVar != null) {
                    blbVar.setCoverTime(xlbVar.N1);
                }
                gib gibVar2 = xlbVar.L1;
                if (gibVar2 != null && gibVar2.g) {
                    gibVar2.j = true;
                    return;
                }
                return;
            case 4:
                ((gpb) obj3).a0((ArrayList) obj, (tjc) obj2);
                return;
            case 5:
                ((yrb) obj3).E0((ArrayList) obj, (tjc) obj2);
                return;
            case 6:
                xrb xrbVar = (xrb) obj3;
                ArrayList arrayList7 = (ArrayList) obj;
                tjc tjcVar4 = (tjc) obj2;
                arrayList7.add(iic.k(xrbVar.P1));
                arrayList7.add(iic.k(xrbVar.Q1));
                return;
            case 7:
                ((n2c) obj3).b((short[]) obj, ((Integer) obj2).intValue());
                return;
            case 8:
                ((g3c) obj3).a0((ArrayList) obj, (tjc) obj2);
                return;
            case 9:
                u3c u3cVar = (u3c) obj3;
                i55 i55Var = u3cVar.F;
                Bitmap bitmap = (Bitmap) obj2;
                u3cVar.r = (Bitmap) obj;
                Paint paint = new Paint(1);
                u3cVar.w = paint;
                Bitmap bitmap2 = u3cVar.r;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap2, tileMode, tileMode);
                u3cVar.s = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix = new ColorMatrix();
                if (eyb.I.o()) {
                    f = 0.05f;
                } else {
                    f = 0.25f;
                }
                bm.i(colorMatrix, f);
                if (eyb.I.o()) {
                    f2 = -0.02f;
                } else {
                    f2 = -0.04f;
                }
                bm.h(colorMatrix, f2);
                u3cVar.w.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                u3cVar.x = new Matrix();
                i55Var.c(bitmap);
                em0.d(i55Var, u3cVar.b);
                u3cVar.G.d();
                return;
            case 10:
                zdc zdcVar = (zdc) obj3;
                String str4 = (String) obj;
                Boolean bool2 = (Boolean) obj2;
                jdc jdcVar = zdcVar.u1;
                ydc ydcVar = zdcVar.D1;
                if (str4 != null) {
                    zdcVar.K1 = false;
                    zdcVar.v1.setText(zdcVar.I0(str4));
                    ydcVar.D(jdcVar);
                    return;
                } else if (!zdcVar.I) {
                    int i14 = 2131743504;
                    if (zdcVar.K1) {
                        zdcVar.dismiss();
                        sv7 e2 = sv7.e();
                        if (bool2.booleanValue()) {
                            i14 = 2131743505;
                        }
                        e2.k(298, 1, ii6.M0(i14, null));
                        return;
                    }
                    m41 m41Var = new m41((FrameLayout) zdcVar.b, zdcVar.H0);
                    if (bool2.booleanValue()) {
                        i14 = 2131743505;
                    }
                    l4c.x(null, i14, m41Var, null);
                    udc udcVar = zdcVar.s1.e;
                    String str5 = zdcVar.r1;
                    zdcVar.q1 = str5;
                    udcVar.setText(zdc.F0(str5, null, null, false));
                    ydcVar.D(jdcVar);
                    return;
                } else {
                    return;
                }
            case 11:
                ((vjc) obj3).a0((ArrayList) obj, (tjc) obj2);
                return;
            case 12:
                k1d k1dVar = (k1d) obj3;
                TL_account.Password password = (TL_account.Password) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (password != null) {
                    k1dVar.a1 = true;
                    k1dVar.b1 = password.has_password;
                    za zaVar = k1dVar.a;
                    if (zaVar != null && (tjcVar = zaVar.h3) != null) {
                        tjcVar.O(true);
                        return;
                    }
                    return;
                }
                return;
            case 13:
                zzc zzcVar = (zzc) obj3;
                TL_toncenter.onrampSession onrampsession = (TL_toncenter.onrampSession) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (onrampsession != null && !TextUtils.isEmpty(onrampsession.url)) {
                    zzcVar.a(null);
                    e S = LaunchActivity.S();
                    if (S != null) {
                        v11.u(S.getContext(), onrampsession.url);
                        return;
                    }
                    return;
                }
                zzcVar.a((tL_error2 == null || (r1 = tL_error2.text) == null) ? "NO_SESSION" : "NO_SESSION");
                return;
            case 14:
                WalletEngine2.HttpTransport.lambda$execute$0((org.telegram.ui.Wallet.e) obj3, (TL_toncenter.apiResponse) obj, (TLRPC.TL_error) obj2);
                return;
            case 15:
                String str6 = (String) obj;
                Boolean bool3 = (Boolean) obj2;
                ((d5d) obj3).h = false;
                return;
            default:
                ((so3) obj3).a((TLRPC.TL_messages_botWidgetQueryAnswer) obj, (TLRPC.TL_error) obj2);
                return;
        }
    }
}
