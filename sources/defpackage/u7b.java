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
public final class u7b implements zkc {
    public final byte a;
    public final Object b;

    public u7b(Object obj, byte b) {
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
        bic bicVar;
        byte b = this.a;
        int i3 = 0;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                v7b v7bVar = (v7b) obj3;
                ArrayList arrayList2 = (ArrayList) obj;
                bic bicVar2 = (bic) obj2;
                boolean z2 = v7bVar.e;
                int i4 = v7bVar.d;
                long j = v7bVar.f;
                int i5 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                int i6 = v7bVar.c;
                if (i5 != 0) {
                    tu0 g = tu0.g(i6);
                    ArrayList arrayList3 = g.k(j).a[i4];
                    int size = arrayList3.size();
                    while (i3 < size) {
                        Object obj4 = arrayList3.get(i3);
                        i3++;
                        int i7 = r7b.b;
                        sgc L = sgc.L(r7b.class);
                        L.H = (TL_stars.StarsTransaction) obj4;
                        L.r = true;
                        arrayList2.add(L);
                    }
                    if (!g.k(j).e[i4]) {
                        arrayList2.add(sgc.q(arrayList2.size(), 7));
                        arrayList2.add(sgc.q(arrayList2.size(), 7));
                        arrayList2.add(sgc.q(arrayList2.size(), 7));
                        return;
                    }
                    return;
                }
                s5b v = s5b.v(i6, z2);
                ArrayList[] arrayListArr = v.q;
                if (z2 && c75.c(i6)) {
                    if (v7bVar.n == null) {
                        v7bVar.n = new wac();
                    }
                    v7bVar.r = c.D(i6).y();
                    ArrayList arrayList4 = arrayListArr[i4];
                    wac wacVar = v7bVar.n;
                    b75 b75Var = c75.b[i6];
                    String y = c.D(i6).y();
                    HashSet hashSet = wacVar.a;
                    HashSet hashSet2 = wacVar.a;
                    HashMap hashMap = wacVar.b;
                    hashSet.clear();
                    hashMap.clear();
                    if (y != null && !y.isEmpty()) {
                        hashSet2.add(y);
                    }
                    hashMap.clear();
                    wacVar.b(4, new ArrayList(hashSet2));
                    if (b75Var == null || b75Var.g != null) {
                        str = "earnings:";
                    } else if (System.currentTimeMillis() - b75Var.e > 600000 || i4 == 1) {
                        str = "earnings:";
                    } else {
                        TL_wallet.walletTransaction wallettransaction = new TL_wallet.walletTransaction();
                        str = "earnings:";
                        wallettransaction.id = str + b75Var.b;
                        wallettransaction.pending = true;
                        wallettransaction.amount = b75Var.c;
                        wallettransaction.date = b75Var.d;
                        wallettransaction.peer = new tac(y);
                        arrayList2.add(vac.i(wallettransaction, wacVar));
                    }
                    HashSet e = c75.e(i6);
                    int size2 = arrayList4.size();
                    int i8 = 0;
                    while (i8 < size2) {
                        Object obj5 = arrayList4.get(i8);
                        i8++;
                        TL_stars.StarsTransaction starsTransaction = (TL_stars.StarsTransaction) obj5;
                        String str3 = starsTransaction.id;
                        if (str3 != null && ((e.contains(str3) || (b75Var != null && starsTransaction.id.equals(b75Var.g))) && starsTransaction.amount != null)) {
                            TL_wallet.walletTransaction wallettransaction2 = new TL_wallet.walletTransaction();
                            StringBuilder sb = new StringBuilder(str);
                            if (b75Var != null) {
                                arrayList = arrayList4;
                                if (starsTransaction.id.equals(b75Var.g)) {
                                    str2 = b75Var.b;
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
                                    wallettransaction2.peer = new tac(y);
                                    arrayList2.add(vac.i(wallettransaction2, wacVar));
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
                            wallettransaction2.peer = new tac(y);
                            arrayList2.add(vac.i(wallettransaction2, wacVar));
                        } else {
                            arrayList = arrayList4;
                            i2 = i4;
                            int i9 = r7b.b;
                            sgc L2 = sgc.L(r7b.class);
                            L2.H = starsTransaction;
                            L2.r = false;
                            arrayList2.add(L2);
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
                        int i11 = r7b.b;
                        sgc L3 = sgc.L(r7b.class);
                        L3.H = (TL_stars.StarsTransaction) obj6;
                        L3.r = false;
                        arrayList2.add(L3);
                    }
                }
                if (!v.u[i]) {
                    arrayList2.add(sgc.q(arrayList2.size(), 7));
                    arrayList2.add(sgc.q(arrayList2.size(), 7));
                    arrayList2.add(sgc.q(arrayList2.size(), 7));
                    return;
                }
                return;
            case 1:
                fdb fdbVar = (fdb) obj3;
                CharSequence charSequence = (CharSequence) obj;
                fdbVar.m1.setText(charSequence);
                TLRPC.TL_stickers_renameStickerSet tL_stickers_renameStickerSet = new TLRPC.TL_stickers_renameStickerSet();
                tL_stickers_renameStickerSet.stickerset = dy6.b0(fdbVar.I1.set);
                tL_stickers_renameStickerSet.title = charSequence.toString();
                ConnectionsManager.getInstance(njc.t0).sendRequest(tL_stickers_renameStickerSet, new fi1((glc) obj2, (byte) 3));
                return;
            case 2:
                ehb ehbVar = (ehb) obj3;
                ArrayList arrayList6 = (ArrayList) obj;
                bic bicVar3 = (bic) obj2;
                if (ehbVar.Y1 || ehbVar.X1 != null) {
                    TLRPC.WebPage webPage = ehbVar.X1;
                    ygb ygbVar = new ygb(ehbVar, (byte) 0);
                    int i12 = chb.b;
                    sgc L4 = sgc.L(chb.class);
                    L4.H = webPage;
                    L4.E = ygbVar;
                    arrayList6.add(L4);
                }
                arrayList6.add(sgc.k(ehbVar.P1));
                arrayList6.add(sgc.C(1, null));
                sgc i13 = sgc.i(2, kh6.M0(2131744224, null));
                i13.M(ehbVar.d2);
                arrayList6.add(i13);
                if (ehbVar.d2) {
                    arrayList6.add(sgc.k(ehbVar.Q1));
                }
                arrayList6.add(sgc.C(3, null));
                arrayList6.add(sgc.k(ehbVar.R1));
                return;
            case 3:
                gkb gkbVar = (gkb) obj3;
                Boolean bool = (Boolean) obj;
                Float f3 = (Float) obj2;
                if (gkbVar.Y0.getDuration() < 100) {
                    duration = gkbVar.L1.h0;
                } else {
                    duration = gkbVar.Y0.getDuration();
                }
                float floatValue = ((f3.floatValue() / 0.96f) * 0.04f) + f3.floatValue();
                pgb pgbVar = gkbVar.L1;
                float f4 = pgbVar.a0;
                float f5 = pgbVar.Z;
                float f6 = (f4 - f5) * floatValue;
                float f7 = (float) duration;
                long j2 = f6 * f7;
                vjb vjbVar = gkbVar.Y0;
                long j3 = (f5 * f7) + ((float) j2);
                gkbVar.N1 = j3;
                vjbVar.m(j3);
                kjb kjbVar = gkbVar.w1;
                if (kjbVar != null) {
                    kjbVar.setCoverTime(gkbVar.N1);
                }
                pgb pgbVar2 = gkbVar.L1;
                if (pgbVar2 != null && pgbVar2.g) {
                    pgbVar2.j = true;
                    return;
                }
                return;
            case 4:
                ((onb) obj3).Z((ArrayList) obj, (bic) obj2);
                return;
            case 5:
                ((gqb) obj3).D0((ArrayList) obj, (bic) obj2);
                return;
            case 6:
                fqb fqbVar = (fqb) obj3;
                ArrayList arrayList7 = (ArrayList) obj;
                bic bicVar4 = (bic) obj2;
                arrayList7.add(sgc.k(fqbVar.P1));
                arrayList7.add(sgc.k(fqbVar.Q1));
                return;
            case 7:
                ((r0c) obj3).b((short[]) obj, ((Integer) obj2).intValue());
                return;
            case 8:
                ((k1c) obj3).Z((ArrayList) obj, (bic) obj2);
                return;
            case 9:
                z1c z1cVar = (z1c) obj3;
                r45 r45Var = z1cVar.F;
                Bitmap bitmap = (Bitmap) obj2;
                z1cVar.r = (Bitmap) obj;
                Paint paint = new Paint(1);
                z1cVar.w = paint;
                Bitmap bitmap2 = z1cVar.r;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap2, tileMode, tileMode);
                z1cVar.s = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix = new ColorMatrix();
                if (nwb.I.o()) {
                    f = 0.05f;
                } else {
                    f = 0.25f;
                }
                bm.i(colorMatrix, f);
                if (nwb.I.o()) {
                    f2 = -0.02f;
                } else {
                    f2 = -0.04f;
                }
                bm.h(colorMatrix, f2);
                z1cVar.w.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                z1cVar.x = new Matrix();
                r45Var.b(bitmap);
                dm0.d(r45Var, z1cVar.b);
                z1cVar.G.d();
                return;
            case 10:
                dcc dccVar = (dcc) obj3;
                String str4 = (String) obj;
                Boolean bool2 = (Boolean) obj2;
                nbc nbcVar = dccVar.u1;
                ccc cccVar = dccVar.D1;
                if (str4 != null) {
                    dccVar.K1 = false;
                    dccVar.v1.setText(dccVar.I0(str4));
                    cccVar.D(nbcVar);
                    return;
                } else if (!dccVar.I) {
                    int i14 = 2131743534;
                    if (dccVar.K1) {
                        dccVar.dismiss();
                        dv7 e2 = dv7.e();
                        if (bool2.booleanValue()) {
                            i14 = 2131743535;
                        }
                        e2.k(298, 1, kh6.M0(i14, null));
                        return;
                    }
                    m41 m41Var = new m41((FrameLayout) dccVar.b, dccVar.H0);
                    if (bool2.booleanValue()) {
                        i14 = 2131743535;
                    }
                    kwb.x(null, i14, m41Var, null);
                    ybc ybcVar = dccVar.s1.e;
                    String str5 = dccVar.r1;
                    dccVar.q1 = str5;
                    ybcVar.setText(dcc.F0(str5, null, null, false));
                    cccVar.D(nbcVar);
                    return;
                } else {
                    return;
                }
            case 11:
                ((dic) obj3).Z((ArrayList) obj, (bic) obj2);
                return;
            case 12:
                ozc ozcVar = (ozc) obj3;
                TL_account.Password password = (TL_account.Password) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (password != null) {
                    ozcVar.a1 = true;
                    ozcVar.b1 = password.has_password;
                    za zaVar = ozcVar.a;
                    if (zaVar != null && (bicVar = zaVar.h3) != null) {
                        bicVar.O(true);
                        return;
                    }
                    return;
                }
                return;
            case 13:
                eyc eycVar = (eyc) obj3;
                TL_toncenter.onrampSession onrampsession = (TL_toncenter.onrampSession) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (onrampsession != null && !TextUtils.isEmpty(onrampsession.url)) {
                    eycVar.a(null);
                    e S = LaunchActivity.S();
                    if (S != null) {
                        v11.u(S.getContext(), onrampsession.url);
                        return;
                    }
                    return;
                }
                eycVar.a((tL_error2 == null || (r1 = tL_error2.text) == null) ? "NO_SESSION" : "NO_SESSION");
                return;
            case 14:
                WalletEngine2.HttpTransport.lambda$execute$0((org.telegram.ui.Wallet.e) obj3, (TL_toncenter.apiResponse) obj, (TLRPC.TL_error) obj2);
                return;
            case 15:
                String str6 = (String) obj;
                Boolean bool3 = (Boolean) obj2;
                ((i3d) obj3).h = false;
                return;
            default:
                ((go3) obj3).a((TLRPC.TL_messages_botWidgetQueryAnswer) obj, (TLRPC.TL_error) obj2);
                return;
        }
    }
}
