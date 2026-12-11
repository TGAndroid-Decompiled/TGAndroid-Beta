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
public final class p7b implements qkc {
    public final byte a;
    public final Object b;

    public p7b(Object obj, byte b) {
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
        rhc rhcVar;
        byte b = this.a;
        int i3 = 0;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                q7b q7bVar = (q7b) obj3;
                ArrayList arrayList2 = (ArrayList) obj;
                rhc rhcVar2 = (rhc) obj2;
                boolean z2 = q7bVar.e;
                int i4 = q7bVar.d;
                long j = q7bVar.f;
                int i5 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                int i6 = q7bVar.c;
                if (i5 != 0) {
                    tu0 g = tu0.g(i6);
                    ArrayList arrayList3 = g.k(j).a[i4];
                    int size = arrayList3.size();
                    while (i3 < size) {
                        Object obj4 = arrayList3.get(i3);
                        i3++;
                        int i7 = m7b.b;
                        ggc L = ggc.L(m7b.class);
                        L.H = (TL_stars.StarsTransaction) obj4;
                        L.r = true;
                        arrayList2.add(L);
                    }
                    if (!g.k(j).e[i4]) {
                        arrayList2.add(ggc.q(arrayList2.size(), 7));
                        arrayList2.add(ggc.q(arrayList2.size(), 7));
                        arrayList2.add(ggc.q(arrayList2.size(), 7));
                        return;
                    }
                    return;
                }
                o5b v = o5b.v(i6, z2);
                ArrayList[] arrayListArr = v.q;
                if (z2 && c75.c(i6)) {
                    if (q7bVar.n == null) {
                        q7bVar.n = new qac();
                    }
                    q7bVar.r = c.D(i6).y();
                    ArrayList arrayList4 = arrayListArr[i4];
                    qac qacVar = q7bVar.n;
                    b75 b75Var = c75.b[i6];
                    String y = c.D(i6).y();
                    HashSet hashSet = qacVar.a;
                    HashSet hashSet2 = qacVar.a;
                    HashMap hashMap = qacVar.b;
                    hashSet.clear();
                    hashMap.clear();
                    if (y != null && !y.isEmpty()) {
                        hashSet2.add(y);
                    }
                    hashMap.clear();
                    qacVar.b(4, new ArrayList(hashSet2));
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
                        wallettransaction.peer = new nac(y);
                        arrayList2.add(pac.i(wallettransaction, qacVar));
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
                                    wallettransaction2.peer = new nac(y);
                                    arrayList2.add(pac.i(wallettransaction2, qacVar));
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
                            wallettransaction2.peer = new nac(y);
                            arrayList2.add(pac.i(wallettransaction2, qacVar));
                        } else {
                            arrayList = arrayList4;
                            i2 = i4;
                            int i9 = m7b.b;
                            ggc L2 = ggc.L(m7b.class);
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
                        int i11 = m7b.b;
                        ggc L3 = ggc.L(m7b.class);
                        L3.H = (TL_stars.StarsTransaction) obj6;
                        L3.r = false;
                        arrayList2.add(L3);
                    }
                }
                if (!v.u[i]) {
                    arrayList2.add(ggc.q(arrayList2.size(), 7));
                    arrayList2.add(ggc.q(arrayList2.size(), 7));
                    arrayList2.add(ggc.q(arrayList2.size(), 7));
                    return;
                }
                return;
            case 1:
                adb adbVar = (adb) obj3;
                CharSequence charSequence = (CharSequence) obj;
                adbVar.m1.setText(charSequence);
                TLRPC.TL_stickers_renameStickerSet tL_stickers_renameStickerSet = new TLRPC.TL_stickers_renameStickerSet();
                tL_stickers_renameStickerSet.stickerset = rx6.b0(adbVar.I1.set);
                tL_stickers_renameStickerSet.title = charSequence.toString();
                ConnectionsManager.getInstance(djc.t0).sendRequest(tL_stickers_renameStickerSet, new di1((xkc) obj2, (byte) 3));
                return;
            case 2:
                zgb zgbVar = (zgb) obj3;
                ArrayList arrayList6 = (ArrayList) obj;
                rhc rhcVar3 = (rhc) obj2;
                if (zgbVar.Y1 || zgbVar.X1 != null) {
                    TLRPC.WebPage webPage = zgbVar.X1;
                    ugb ugbVar = new ugb(zgbVar, (byte) 0);
                    int i12 = xgb.b;
                    ggc L4 = ggc.L(xgb.class);
                    L4.H = webPage;
                    L4.E = ugbVar;
                    arrayList6.add(L4);
                }
                arrayList6.add(ggc.k(zgbVar.P1));
                arrayList6.add(ggc.C(1, null));
                ggc i13 = ggc.i(2, jh6.M0(2131744210, null));
                i13.M(zgbVar.d2);
                arrayList6.add(i13);
                if (zgbVar.d2) {
                    arrayList6.add(ggc.k(zgbVar.Q1));
                }
                arrayList6.add(ggc.C(3, null));
                arrayList6.add(ggc.k(zgbVar.R1));
                return;
            case 3:
                bkb bkbVar = (bkb) obj3;
                Boolean bool = (Boolean) obj;
                Float f3 = (Float) obj2;
                if (bkbVar.Y0.getDuration() < 100) {
                    duration = bkbVar.L1.h0;
                } else {
                    duration = bkbVar.Y0.getDuration();
                }
                float floatValue = ((f3.floatValue() / 0.96f) * 0.04f) + f3.floatValue();
                kgb kgbVar = bkbVar.L1;
                float f4 = kgbVar.a0;
                float f5 = kgbVar.Z;
                float f6 = (f4 - f5) * floatValue;
                float f7 = (float) duration;
                long j2 = f6 * f7;
                qjb qjbVar = bkbVar.Y0;
                long j3 = (f5 * f7) + ((float) j2);
                bkbVar.N1 = j3;
                qjbVar.m(j3);
                fjb fjbVar = bkbVar.w1;
                if (fjbVar != null) {
                    fjbVar.setCoverTime(bkbVar.N1);
                }
                kgb kgbVar2 = bkbVar.L1;
                if (kgbVar2 != null && kgbVar2.g) {
                    kgbVar2.j = true;
                    return;
                }
                return;
            case 4:
                ((knb) obj3).a0((ArrayList) obj, (rhc) obj2);
                return;
            case 5:
                ((cqb) obj3).E0((ArrayList) obj, (rhc) obj2);
                return;
            case 6:
                bqb bqbVar = (bqb) obj3;
                ArrayList arrayList7 = (ArrayList) obj;
                rhc rhcVar4 = (rhc) obj2;
                arrayList7.add(ggc.k(bqbVar.P1));
                arrayList7.add(ggc.k(bqbVar.Q1));
                return;
            case 7:
                ((m0c) obj3).b((short[]) obj, ((Integer) obj2).intValue());
                return;
            case 8:
                ((e1c) obj3).a0((ArrayList) obj, (rhc) obj2);
                return;
            case 9:
                t1c t1cVar = (t1c) obj3;
                r45 r45Var = t1cVar.F;
                Bitmap bitmap = (Bitmap) obj2;
                t1cVar.r = (Bitmap) obj;
                Paint paint = new Paint(1);
                t1cVar.w = paint;
                Bitmap bitmap2 = t1cVar.r;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap2, tileMode, tileMode);
                t1cVar.s = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix = new ColorMatrix();
                if (jwb.I.o()) {
                    f = 0.05f;
                } else {
                    f = 0.25f;
                }
                am.i(colorMatrix, f);
                if (jwb.I.o()) {
                    f2 = -0.02f;
                } else {
                    f2 = -0.04f;
                }
                am.h(colorMatrix, f2);
                t1cVar.w.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                t1cVar.x = new Matrix();
                r45Var.b(bitmap);
                em0.d(r45Var, t1cVar.b);
                t1cVar.G.d();
                return;
            case 10:
                xbc xbcVar = (xbc) obj3;
                String str4 = (String) obj;
                Boolean bool2 = (Boolean) obj2;
                hbc hbcVar = xbcVar.u1;
                wbc wbcVar = xbcVar.D1;
                if (str4 != null) {
                    xbcVar.K1 = false;
                    xbcVar.v1.setText(xbcVar.I0(str4));
                    wbcVar.D(hbcVar);
                    return;
                } else if (!xbcVar.I) {
                    int i14 = 2131743520;
                    if (xbcVar.K1) {
                        xbcVar.dismiss();
                        ru7 e2 = ru7.e();
                        if (bool2.booleanValue()) {
                            i14 = 2131743521;
                        }
                        e2.k(298, 1, jh6.M0(i14, null));
                        return;
                    }
                    m41 m41Var = new m41((FrameLayout) xbcVar.b, xbcVar.H0);
                    if (bool2.booleanValue()) {
                        i14 = 2131743521;
                    }
                    gwb.x(null, i14, m41Var, null);
                    sbc sbcVar = xbcVar.s1.e;
                    String str5 = xbcVar.r1;
                    xbcVar.q1 = str5;
                    sbcVar.setText(xbc.F0(str5, null, null, false));
                    wbcVar.D(hbcVar);
                    return;
                } else {
                    return;
                }
            case 11:
                ((thc) obj3).a0((ArrayList) obj, (rhc) obj2);
                return;
            case 12:
                hzc hzcVar = (hzc) obj3;
                TL_account.Password password = (TL_account.Password) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (password != null) {
                    hzcVar.a1 = true;
                    hzcVar.b1 = password.has_password;
                    ya yaVar = hzcVar.a;
                    if (yaVar != null && (rhcVar = yaVar.h3) != null) {
                        rhcVar.O(true);
                        return;
                    }
                    return;
                }
                return;
            case 13:
                wxc wxcVar = (wxc) obj3;
                TL_toncenter.onrampSession onrampsession = (TL_toncenter.onrampSession) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (onrampsession != null && !TextUtils.isEmpty(onrampsession.url)) {
                    wxcVar.a(null);
                    e S = LaunchActivity.S();
                    if (S != null) {
                        v11.u(S.getContext(), onrampsession.url);
                        return;
                    }
                    return;
                }
                wxcVar.a((tL_error2 == null || (r1 = tL_error2.text) == null) ? "NO_SESSION" : "NO_SESSION");
                return;
            case 14:
                WalletEngine2.HttpTransport.lambda$execute$0((org.telegram.ui.Wallet.e) obj3, (TL_toncenter.apiResponse) obj, (TLRPC.TL_error) obj2);
                return;
            case 15:
                String str6 = (String) obj;
                Boolean bool3 = (Boolean) obj2;
                ((x2d) obj3).h = false;
                return;
            default:
                ((fo3) obj3).a((TLRPC.TL_messages_botWidgetQueryAnswer) obj, (TLRPC.TL_error) obj2);
                return;
        }
    }
}
