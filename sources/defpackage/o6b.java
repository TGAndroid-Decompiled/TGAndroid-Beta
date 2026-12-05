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
public final class o6b implements yjc {
    public final byte a;
    public final Object b;

    public o6b(Object obj, byte b) {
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
        ahc ahcVar;
        byte b = this.a;
        int i3 = 0;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                q6b q6bVar = (q6b) obj3;
                ArrayList arrayList2 = (ArrayList) obj;
                ahc ahcVar2 = (ahc) obj2;
                boolean z2 = q6bVar.e;
                int i4 = q6bVar.d;
                long j = q6bVar.f;
                int i5 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                int i6 = q6bVar.c;
                if (i5 != 0) {
                    ju0 g = ju0.g(i6);
                    ArrayList arrayList3 = g.k(j).a[i4];
                    int size = arrayList3.size();
                    while (i3 < size) {
                        Object obj4 = arrayList3.get(i3);
                        i3++;
                        int i7 = l6b.b;
                        rfc L = rfc.L(l6b.class);
                        L.H = (TL_stars.StarsTransaction) obj4;
                        L.r = true;
                        arrayList2.add(L);
                    }
                    if (!g.k(j).e[i4]) {
                        arrayList2.add(rfc.q(arrayList2.size(), 7));
                        arrayList2.add(rfc.q(arrayList2.size(), 7));
                        arrayList2.add(rfc.q(arrayList2.size(), 7));
                        return;
                    }
                    return;
                }
                o4b v = o4b.v(i6, z2);
                ArrayList[] arrayListArr = v.q;
                if (z2 && s55.c(i6)) {
                    if (q6bVar.n == null) {
                        q6bVar.n = new w9c();
                    }
                    q6bVar.r = c.D(i6).y();
                    ArrayList arrayList4 = arrayListArr[i4];
                    w9c w9cVar = q6bVar.n;
                    r55 r55Var = s55.b[i6];
                    String y = c.D(i6).y();
                    HashSet hashSet = w9cVar.a;
                    HashSet hashSet2 = w9cVar.a;
                    HashMap hashMap = w9cVar.b;
                    hashSet.clear();
                    hashMap.clear();
                    if (y != null && !y.isEmpty()) {
                        hashSet2.add(y);
                    }
                    hashMap.clear();
                    w9cVar.b(4, new ArrayList(hashSet2));
                    if (r55Var == null || r55Var.g != null) {
                        str = "earnings:";
                    } else if (System.currentTimeMillis() - r55Var.e > 600000 || i4 == 1) {
                        str = "earnings:";
                    } else {
                        TL_wallet.walletTransaction wallettransaction = new TL_wallet.walletTransaction();
                        str = "earnings:";
                        wallettransaction.id = str + r55Var.b;
                        wallettransaction.pending = true;
                        wallettransaction.amount = r55Var.c;
                        wallettransaction.date = r55Var.d;
                        wallettransaction.peer = new t9c(y);
                        arrayList2.add(v9c.i(wallettransaction, w9cVar));
                    }
                    HashSet e = s55.e(i6);
                    int size2 = arrayList4.size();
                    int i8 = 0;
                    while (i8 < size2) {
                        Object obj5 = arrayList4.get(i8);
                        i8++;
                        TL_stars.StarsTransaction starsTransaction = (TL_stars.StarsTransaction) obj5;
                        String str3 = starsTransaction.id;
                        if (str3 != null && ((e.contains(str3) || (r55Var != null && starsTransaction.id.equals(r55Var.g))) && starsTransaction.amount != null)) {
                            TL_wallet.walletTransaction wallettransaction2 = new TL_wallet.walletTransaction();
                            StringBuilder sb = new StringBuilder(str);
                            if (r55Var != null) {
                                arrayList = arrayList4;
                                if (starsTransaction.id.equals(r55Var.g)) {
                                    str2 = r55Var.b;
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
                                    wallettransaction2.peer = new t9c(y);
                                    arrayList2.add(v9c.i(wallettransaction2, w9cVar));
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
                            wallettransaction2.peer = new t9c(y);
                            arrayList2.add(v9c.i(wallettransaction2, w9cVar));
                        } else {
                            arrayList = arrayList4;
                            i2 = i4;
                            int i9 = l6b.b;
                            rfc L2 = rfc.L(l6b.class);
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
                        int i11 = l6b.b;
                        rfc L3 = rfc.L(l6b.class);
                        L3.H = (TL_stars.StarsTransaction) obj6;
                        L3.r = false;
                        arrayList2.add(L3);
                    }
                }
                if (!v.u[i]) {
                    arrayList2.add(rfc.q(arrayList2.size(), 7));
                    arrayList2.add(rfc.q(arrayList2.size(), 7));
                    arrayList2.add(rfc.q(arrayList2.size(), 7));
                    return;
                }
                return;
            case 1:
                zbb zbbVar = (zbb) obj3;
                CharSequence charSequence = (CharSequence) obj;
                zbbVar.m1.setText(charSequence);
                TLRPC.TL_stickers_renameStickerSet tL_stickers_renameStickerSet = new TLRPC.TL_stickers_renameStickerSet();
                tL_stickers_renameStickerSet.stickerset = sw6.b0(zbbVar.I1.set);
                tL_stickers_renameStickerSet.title = charSequence.toString();
                ConnectionsManager.getInstance(nic.t0).sendRequest(tL_stickers_renameStickerSet, new vh1((fkc) obj2, (byte) 3));
                return;
            case 2:
                agb agbVar = (agb) obj3;
                ArrayList arrayList6 = (ArrayList) obj;
                ahc ahcVar3 = (ahc) obj2;
                if (agbVar.Y1 || agbVar.X1 != null) {
                    TLRPC.WebPage webPage = agbVar.X1;
                    vfb vfbVar = new vfb(agbVar, (byte) 0);
                    int i12 = yfb.b;
                    rfc L4 = rfc.L(yfb.class);
                    L4.H = webPage;
                    L4.E = vfbVar;
                    arrayList6.add(L4);
                }
                arrayList6.add(rfc.k(agbVar.P1));
                arrayList6.add(rfc.C(1, null));
                rfc i13 = rfc.i(2, ag6.M0(2131744232, null));
                i13.M(agbVar.d2);
                arrayList6.add(i13);
                if (agbVar.d2) {
                    arrayList6.add(rfc.k(agbVar.Q1));
                }
                arrayList6.add(rfc.C(3, null));
                arrayList6.add(rfc.k(agbVar.R1));
                return;
            case 3:
                bjb bjbVar = (bjb) obj3;
                Boolean bool = (Boolean) obj;
                Float f3 = (Float) obj2;
                if (bjbVar.Y0.getDuration() < 100) {
                    duration = bjbVar.L1.h0;
                } else {
                    duration = bjbVar.Y0.getDuration();
                }
                float floatValue = ((f3.floatValue() / 0.96f) * 0.04f) + f3.floatValue();
                lfb lfbVar = bjbVar.L1;
                float f4 = lfbVar.a0;
                float f5 = lfbVar.Z;
                float f6 = (f4 - f5) * floatValue;
                float f7 = (float) duration;
                long j2 = f6 * f7;
                qib qibVar = bjbVar.Y0;
                long j3 = (f5 * f7) + ((float) j2);
                bjbVar.N1 = j3;
                qibVar.m(j3);
                fib fibVar = bjbVar.w1;
                if (fibVar != null) {
                    fibVar.setCoverTime(bjbVar.N1);
                }
                lfb lfbVar2 = bjbVar.L1;
                if (lfbVar2 != null && lfbVar2.g) {
                    lfbVar2.j = true;
                    return;
                }
                return;
            case 4:
                ((kmb) obj3).Z((ArrayList) obj, (ahc) obj2);
                return;
            case 5:
                ((cpb) obj3).D0((ArrayList) obj, (ahc) obj2);
                return;
            case 6:
                bpb bpbVar = (bpb) obj3;
                ArrayList arrayList7 = (ArrayList) obj;
                ahc ahcVar4 = (ahc) obj2;
                arrayList7.add(rfc.k(bpbVar.P1));
                arrayList7.add(rfc.k(bpbVar.Q1));
                return;
            case 7:
                ((qzb) obj3).b((short[]) obj, ((Integer) obj2).intValue());
                return;
            case 8:
                ((i0c) obj3).Z((ArrayList) obj, (ahc) obj2);
                return;
            case 9:
                y0c y0cVar = (y0c) obj3;
                g35 g35Var = y0cVar.F;
                Bitmap bitmap = (Bitmap) obj2;
                y0cVar.r = (Bitmap) obj;
                Paint paint = new Paint(1);
                y0cVar.w = paint;
                Bitmap bitmap2 = y0cVar.r;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap2, tileMode, tileMode);
                y0cVar.s = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix = new ColorMatrix();
                if (lvb.I.o()) {
                    f = 0.05f;
                } else {
                    f = 0.25f;
                }
                pl.i(colorMatrix, f);
                if (lvb.I.o()) {
                    f2 = -0.02f;
                } else {
                    f2 = -0.04f;
                }
                pl.h(colorMatrix, f2);
                y0cVar.w.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                y0cVar.x = new Matrix();
                g35Var.a(bitmap);
                sl0.d(g35Var, y0cVar.b);
                y0cVar.G.d();
                return;
            case 10:
                dbc dbcVar = (dbc) obj3;
                String str4 = (String) obj;
                Boolean bool2 = (Boolean) obj2;
                nac nacVar = dbcVar.u1;
                cbc cbcVar = dbcVar.D1;
                if (str4 != null) {
                    dbcVar.K1 = false;
                    dbcVar.v1.setText(dbcVar.I0(str4));
                    cbcVar.D(nacVar);
                    return;
                } else if (!dbcVar.I) {
                    int i14 = 2131743542;
                    if (dbcVar.K1) {
                        dbcVar.dismiss();
                        rt7 e2 = rt7.e();
                        if (bool2.booleanValue()) {
                            i14 = 2131743543;
                        }
                        e2.k(298, 1, ag6.M0(i14, null));
                        return;
                    }
                    c41 c41Var = new c41((FrameLayout) dbcVar.b, dbcVar.H0);
                    if (bool2.booleanValue()) {
                        i14 = 2131743543;
                    }
                    wub.y(null, i14, c41Var, null);
                    yac yacVar = dbcVar.s1.e;
                    String str5 = dbcVar.r1;
                    dbcVar.q1 = str5;
                    yacVar.setText(dbc.F0(str5, null, null));
                    cbcVar.D(nacVar);
                    return;
                } else {
                    return;
                }
            case 11:
                ((chc) obj3).Z((ArrayList) obj, (ahc) obj2);
                return;
            case 12:
                pyc pycVar = (pyc) obj3;
                TL_account.Password password = (TL_account.Password) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (password != null) {
                    pycVar.a1 = true;
                    pycVar.b1 = password.has_password;
                    wa waVar = pycVar.a;
                    if (waVar != null && (ahcVar = waVar.g3) != null) {
                        ahcVar.O(true);
                        return;
                    }
                    return;
                }
                return;
            case 13:
                exc excVar = (exc) obj3;
                TL_toncenter.onrampSession onrampsession = (TL_toncenter.onrampSession) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (onrampsession != null && !TextUtils.isEmpty(onrampsession.url)) {
                    excVar.a(null);
                    e S = LaunchActivity.S();
                    if (S != null) {
                        l11.u(S.getContext(), onrampsession.url);
                        return;
                    }
                    return;
                }
                excVar.a((tL_error2 == null || (r1 = tL_error2.text) == null) ? "NO_SESSION" : "NO_SESSION");
                return;
            case 14:
                WalletEngine2.HttpTransport.lambda$execute$0((org.telegram.ui.Wallet.e) obj3, (TL_toncenter.apiResponse) obj, (TLRPC.TL_error) obj2);
                return;
            case 15:
                String str6 = (String) obj;
                Boolean bool3 = (Boolean) obj2;
                ((f2d) obj3).h = false;
                return;
            default:
                ((xn3) obj3).a((TLRPC.TL_messages_botWidgetQueryAnswer) obj, (TLRPC.TL_error) obj2);
                return;
        }
    }
}
