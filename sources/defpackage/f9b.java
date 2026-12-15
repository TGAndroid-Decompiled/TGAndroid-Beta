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
public final class f9b implements qmc {
    public final byte a;
    public final Object b;

    public f9b(Object obj, byte b) {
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
        rjc rjcVar;
        byte b = this.a;
        int i3 = 0;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                g9b g9bVar = (g9b) obj3;
                ArrayList arrayList2 = (ArrayList) obj;
                rjc rjcVar2 = (rjc) obj2;
                boolean z2 = g9bVar.e;
                int i4 = g9bVar.d;
                long j = g9bVar.f;
                int i5 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                int i6 = g9bVar.c;
                if (i5 != 0) {
                    tu0 g = tu0.g(i6);
                    ArrayList arrayList3 = g.k(j).a[i4];
                    int size = arrayList3.size();
                    while (i3 < size) {
                        Object obj4 = arrayList3.get(i3);
                        i3++;
                        int i7 = c9b.b;
                        gic M = gic.M(c9b.class);
                        M.H = (TL_stars.StarsTransaction) obj4;
                        M.r = true;
                        arrayList2.add(M);
                    }
                    if (!g.k(j).e[i4]) {
                        arrayList2.add(gic.q(arrayList2.size(), 7));
                        arrayList2.add(gic.q(arrayList2.size(), 7));
                        arrayList2.add(gic.q(arrayList2.size(), 7));
                        return;
                    }
                    return;
                }
                d7b v = d7b.v(i6, z2);
                ArrayList[] arrayListArr = v.q;
                if (z2 && u75.c(i6)) {
                    if (g9bVar.n == null) {
                        g9bVar.n = new qcc();
                    }
                    g9bVar.r = c.D(i6).y();
                    ArrayList arrayList4 = arrayListArr[i4];
                    qcc qccVar = g9bVar.n;
                    t75 t75Var = u75.b[i6];
                    String y = c.D(i6).y();
                    HashSet hashSet = qccVar.a;
                    HashSet hashSet2 = qccVar.a;
                    HashMap hashMap = qccVar.b;
                    hashSet.clear();
                    hashMap.clear();
                    if (y != null && !y.isEmpty()) {
                        hashSet2.add(y);
                    }
                    hashMap.clear();
                    qccVar.b(4, new ArrayList(hashSet2));
                    if (t75Var == null || t75Var.g != null) {
                        str = "earnings:";
                    } else if (System.currentTimeMillis() - t75Var.e > 600000 || i4 == 1) {
                        str = "earnings:";
                    } else {
                        TL_wallet.walletTransaction wallettransaction = new TL_wallet.walletTransaction();
                        str = "earnings:";
                        wallettransaction.id = str + t75Var.b;
                        wallettransaction.pending = true;
                        wallettransaction.amount = t75Var.c;
                        wallettransaction.date = t75Var.d;
                        wallettransaction.peer = new ncc(y);
                        arrayList2.add(pcc.i(wallettransaction, qccVar));
                    }
                    HashSet e = u75.e(i6);
                    int size2 = arrayList4.size();
                    int i8 = 0;
                    while (i8 < size2) {
                        Object obj5 = arrayList4.get(i8);
                        i8++;
                        TL_stars.StarsTransaction starsTransaction = (TL_stars.StarsTransaction) obj5;
                        String str3 = starsTransaction.id;
                        if (str3 != null && ((e.contains(str3) || (t75Var != null && starsTransaction.id.equals(t75Var.g))) && starsTransaction.amount != null)) {
                            TL_wallet.walletTransaction wallettransaction2 = new TL_wallet.walletTransaction();
                            StringBuilder sb = new StringBuilder(str);
                            if (t75Var != null) {
                                arrayList = arrayList4;
                                if (starsTransaction.id.equals(t75Var.g)) {
                                    str2 = t75Var.b;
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
                                    wallettransaction2.peer = new ncc(y);
                                    arrayList2.add(pcc.i(wallettransaction2, qccVar));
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
                            wallettransaction2.peer = new ncc(y);
                            arrayList2.add(pcc.i(wallettransaction2, qccVar));
                        } else {
                            arrayList = arrayList4;
                            i2 = i4;
                            int i9 = c9b.b;
                            gic M2 = gic.M(c9b.class);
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
                        int i11 = c9b.b;
                        gic M3 = gic.M(c9b.class);
                        M3.H = (TL_stars.StarsTransaction) obj6;
                        M3.r = false;
                        arrayList2.add(M3);
                    }
                }
                if (!v.u[i]) {
                    arrayList2.add(gic.q(arrayList2.size(), 7));
                    arrayList2.add(gic.q(arrayList2.size(), 7));
                    arrayList2.add(gic.q(arrayList2.size(), 7));
                    return;
                }
                return;
            case 1:
                peb pebVar = (peb) obj3;
                CharSequence charSequence = (CharSequence) obj;
                pebVar.m1.setText(charSequence);
                TLRPC.TL_stickers_renameStickerSet tL_stickers_renameStickerSet = new TLRPC.TL_stickers_renameStickerSet();
                tL_stickers_renameStickerSet.stickerset = py6.b0(pebVar.I1.set);
                tL_stickers_renameStickerSet.title = charSequence.toString();
                ConnectionsManager.getInstance(dlc.t0).sendRequest(tL_stickers_renameStickerSet, new gi1((xmc) obj2, (byte) 3));
                return;
            case 2:
                sib sibVar = (sib) obj3;
                ArrayList arrayList6 = (ArrayList) obj;
                rjc rjcVar3 = (rjc) obj2;
                if (sibVar.Y1 || sibVar.X1 != null) {
                    TLRPC.WebPage webPage = sibVar.X1;
                    nib nibVar = new nib(sibVar, (byte) 0);
                    int i12 = qib.b;
                    gic M4 = gic.M(qib.class);
                    M4.H = webPage;
                    M4.E = nibVar;
                    arrayList6.add(M4);
                }
                arrayList6.add(gic.k(sibVar.P1));
                arrayList6.add(gic.D(1, null));
                gic i13 = gic.i(2, hi6.M0(2131744194, null));
                i13.N(sibVar.d2);
                arrayList6.add(i13);
                if (sibVar.d2) {
                    arrayList6.add(gic.k(sibVar.Q1));
                }
                arrayList6.add(gic.D(3, null));
                arrayList6.add(gic.k(sibVar.R1));
                return;
            case 3:
                ulb ulbVar = (ulb) obj3;
                Boolean bool = (Boolean) obj;
                Float f3 = (Float) obj2;
                if (ulbVar.Y0.getDuration() < 100) {
                    duration = ulbVar.L1.h0;
                } else {
                    duration = ulbVar.Y0.getDuration();
                }
                float floatValue = ((f3.floatValue() / 0.96f) * 0.04f) + f3.floatValue();
                dib dibVar = ulbVar.L1;
                float f4 = dibVar.a0;
                float f5 = dibVar.Z;
                float f6 = (f4 - f5) * floatValue;
                float f7 = (float) duration;
                long j2 = f6 * f7;
                jlb jlbVar = ulbVar.Y0;
                long j3 = (f5 * f7) + ((float) j2);
                ulbVar.N1 = j3;
                jlbVar.m(j3);
                ykb ykbVar = ulbVar.w1;
                if (ykbVar != null) {
                    ykbVar.setCoverTime(ulbVar.N1);
                }
                dib dibVar2 = ulbVar.L1;
                if (dibVar2 != null && dibVar2.g) {
                    dibVar2.j = true;
                    return;
                }
                return;
            case 4:
                ((cpb) obj3).a0((ArrayList) obj, (rjc) obj2);
                return;
            case 5:
                ((urb) obj3).E0((ArrayList) obj, (rjc) obj2);
                return;
            case 6:
                trb trbVar = (trb) obj3;
                ArrayList arrayList7 = (ArrayList) obj;
                rjc rjcVar4 = (rjc) obj2;
                arrayList7.add(gic.k(trbVar.P1));
                arrayList7.add(gic.k(trbVar.Q1));
                return;
            case 7:
                ((l2c) obj3).b((short[]) obj, ((Integer) obj2).intValue());
                return;
            case 8:
                ((e3c) obj3).a0((ArrayList) obj, (rjc) obj2);
                return;
            case 9:
                s3c s3cVar = (s3c) obj3;
                h55 h55Var = s3cVar.F;
                Bitmap bitmap = (Bitmap) obj2;
                s3cVar.r = (Bitmap) obj;
                Paint paint = new Paint(1);
                s3cVar.w = paint;
                Bitmap bitmap2 = s3cVar.r;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap2, tileMode, tileMode);
                s3cVar.s = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix = new ColorMatrix();
                if (cyb.I.o()) {
                    f = 0.05f;
                } else {
                    f = 0.25f;
                }
                bm.i(colorMatrix, f);
                if (cyb.I.o()) {
                    f2 = -0.02f;
                } else {
                    f2 = -0.04f;
                }
                bm.h(colorMatrix, f2);
                s3cVar.w.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                s3cVar.x = new Matrix();
                h55Var.c(bitmap);
                em0.d(h55Var, s3cVar.b);
                s3cVar.G.d();
                return;
            case 10:
                xdc xdcVar = (xdc) obj3;
                String str4 = (String) obj;
                Boolean bool2 = (Boolean) obj2;
                hdc hdcVar = xdcVar.u1;
                wdc wdcVar = xdcVar.D1;
                if (str4 != null) {
                    xdcVar.K1 = false;
                    xdcVar.v1.setText(xdcVar.I0(str4));
                    wdcVar.D(hdcVar);
                    return;
                } else if (!xdcVar.I) {
                    int i14 = 2131743504;
                    if (xdcVar.K1) {
                        xdcVar.dismiss();
                        rv7 e2 = rv7.e();
                        if (bool2.booleanValue()) {
                            i14 = 2131743505;
                        }
                        e2.k(298, 1, hi6.M0(i14, null));
                        return;
                    }
                    m41 m41Var = new m41((FrameLayout) xdcVar.b, xdcVar.H0);
                    if (bool2.booleanValue()) {
                        i14 = 2131743505;
                    }
                    j4c.x(null, i14, m41Var, null);
                    sdc sdcVar = xdcVar.s1.e;
                    String str5 = xdcVar.r1;
                    xdcVar.q1 = str5;
                    sdcVar.setText(xdc.F0(str5, null, null, false));
                    wdcVar.D(hdcVar);
                    return;
                } else {
                    return;
                }
            case 11:
                ((tjc) obj3).a0((ArrayList) obj, (rjc) obj2);
                return;
            case 12:
                i1d i1dVar = (i1d) obj3;
                TL_account.Password password = (TL_account.Password) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (password != null) {
                    i1dVar.a1 = true;
                    i1dVar.b1 = password.has_password;
                    za zaVar = i1dVar.a;
                    if (zaVar != null && (rjcVar = zaVar.h3) != null) {
                        rjcVar.O(true);
                        return;
                    }
                    return;
                }
                return;
            case 13:
                xzc xzcVar = (xzc) obj3;
                TL_toncenter.onrampSession onrampsession = (TL_toncenter.onrampSession) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (onrampsession != null && !TextUtils.isEmpty(onrampsession.url)) {
                    xzcVar.a(null);
                    e S = LaunchActivity.S();
                    if (S != null) {
                        v11.u(S.getContext(), onrampsession.url);
                        return;
                    }
                    return;
                }
                xzcVar.a((tL_error2 == null || (r1 = tL_error2.text) == null) ? "NO_SESSION" : "NO_SESSION");
                return;
            case 14:
                WalletEngine2.HttpTransport.lambda$execute$0((org.telegram.ui.Wallet.e) obj3, (TL_toncenter.apiResponse) obj, (TLRPC.TL_error) obj2);
                return;
            case 15:
                String str6 = (String) obj;
                Boolean bool3 = (Boolean) obj2;
                ((b5d) obj3).h = false;
                return;
            default:
                ((so3) obj3).a((TLRPC.TL_messages_botWidgetQueryAnswer) obj, (TLRPC.TL_error) obj2);
                return;
        }
    }
}
