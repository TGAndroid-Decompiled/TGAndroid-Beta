package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
public final class qec implements qmc {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;
    public final Object e;

    public qec(PhotoViewer photoViewer, String str, qu6 qu6Var, long j) {
        this.a = (byte) 7;
        this.c = photoViewer;
        this.e = str;
        this.d = qu6Var;
        this.b = j;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        String str = null;
        d0b d0bVar = null;
        long j = this.b;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                afc afcVar = (afc) obj4;
                xa7 xa7Var = (xa7) obj3;
                String str2 = (String) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                TLRPC.Message message = xa7Var.k;
                if (tL_textWithEntities != null) {
                    str = str2;
                }
                message.translatedSummaryLanguage = str;
                message.translatedSummaryText = tL_textWithEntities;
                if (tL_textWithEntities == null) {
                    message.summarizedOpen = false;
                }
                afcVar.getMessagesStorage().b2(j, xa7Var.k);
                ov7.f(afcVar.currentAccount).k(131, xa7Var, Boolean.TRUE);
                return;
            case 1:
                ((fb2) obj4).h0((de) obj3, (TL_stories.TL_premium_boostsStatus) obj2, this.b, (ii1) obj);
                return;
            case 2:
                kj3 kj3Var = (kj3) obj4;
                jj3 jj3Var = (jj3) obj2;
                ((de) obj3).dismiss();
                if (((Boolean) obj).booleanValue()) {
                    nlb D = nlb.D(kj3Var.f0.getParentActivity(), kj3Var.f);
                    D.O = j;
                    dlb dlbVar = D.d1;
                    if (dlbVar != null) {
                        dlbVar.setDialogId(j);
                    }
                    D.N = false;
                    D.R(ilb.c(jj3Var));
                    return;
                }
                return;
            case 3:
                e[] eVarArr = (e[]) obj2;
                Runnable runnable = (Runnable) obj;
                ((de) obj3).dismiss();
                nm3 nm3Var = ((kl3) obj4).b;
                nm3Var.getMessagesController().c3(Long.valueOf(j), null, 32);
                hm3 hm3Var = nm3Var.E2;
                nm3Var.removeSelfFromStack();
                if (eVarArr[1] != null) {
                    eVarArr[0].removeSelfFromStack();
                    eVarArr[1].finishFragment();
                } else {
                    eVarArr[0].finishFragment();
                }
                if (hm3Var != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(vl7.a(-j, 0L));
                    hm3Var.r(nm3Var, arrayList, null, false, nm3Var.L2, nm3Var.M2, nm3Var.N2, null);
                    return;
                }
                return;
            case 4:
                lb4 lb4Var = (lb4) obj4;
                ArrayList arrayList2 = (ArrayList) obj3;
                HashMap hashMap = (HashMap) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                TLRPC.TL_getFactCheck tL_getFactCheck = new TLRPC.TL_getFactCheck();
                int i = lb4Var.a;
                tL_getFactCheck.peer = ij7.s1(i).j1(j);
                ArrayList arrayList4 = new ArrayList();
                int i2 = 0;
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    kb4 kb4Var = (kb4) arrayList2.get(i3);
                    TLRPC.TL_factCheck tL_factCheck = (TLRPC.TL_factCheck) arrayList3.get(i3);
                    if (tL_factCheck == null) {
                        arrayList4.add(kb4Var);
                        tL_getFactCheck.msg_id.add(Integer.valueOf(kb4Var.a));
                    } else {
                        lb4Var.d.remove(kb4Var);
                        qmc qmcVar = (qmc) hashMap.get(kb4Var);
                        if (qmcVar != null) {
                            qmcVar.a(tL_factCheck);
                            i2++;
                        }
                    }
                }
                if (i2 > 0) {
                    ov7.f(i).k(228, new Object[0]);
                }
                if (!tL_getFactCheck.msg_id.isEmpty()) {
                    ConnectionsManager.getInstance(i).sendRequest(tL_getFactCheck, new jv0(lb4Var, tL_getFactCheck, arrayList4, hashMap, (byte) 5));
                    return;
                }
                return;
            case 5:
                b35 b35Var = (b35) obj3;
                u11 u11Var = (u11) obj;
                u11Var.d();
                b35Var.g1(j, new tv0((n35) obj4, u11Var, (qmc) obj2, b35Var, (byte) 11));
                return;
            case 6:
                ij7 ij7Var = (ij7) obj4;
                boolean[] zArr = (boolean[]) obj3;
                xz xzVar = (xz) obj2;
                e S = LaunchActivity.S();
                if (((Boolean) obj).booleanValue()) {
                    ij7Var.P4.add(Long.valueOf(j));
                    ij7Var.T4(true);
                    if (S != null) {
                        m41.b0(S).P(2131623982, bm.G2(bm.Q2(fi6.M0(2131745208, null), -1, 2, new hh0(S, (byte) 5), null), true)).k(true);
                    }
                    zArr[0] = true;
                    xzVar.run();
                    return;
                } else if (S != null) {
                    m41.b0(S).I(2131624012, fi6.M0(2131754296, null), fi6.M0(2131754297, null)).j();
                    return;
                } else {
                    return;
                }
            case 7:
                PhotoViewer photoViewer = (PhotoViewer) obj4;
                String str3 = (String) obj2;
                qu6 qu6Var = (qu6) obj3;
                Bitmap bitmap = (Bitmap) obj;
                Drawable[] drawableArr = PhotoViewer.f9;
                if (bitmap == null) {
                    bm.f3(new li8(photoViewer, (byte) 15));
                    return;
                }
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(new File(str3));
                    bitmap.compress(Bitmap.CompressFormat.JPEG, 90, fileOutputStream);
                    fileOutputStream.close();
                    Bitmap createBitmap = Bitmap.createBitmap(bm.M(26.0f), bm.M(26.0f), Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(createBitmap);
                    Paint paint = new Paint(3);
                    canvas.translate(createBitmap.getWidth() / 2.0f, createBitmap.getHeight() / 2.0f);
                    float max = Math.max(createBitmap.getWidth() / bitmap.getWidth(), createBitmap.getHeight() / bitmap.getHeight());
                    canvas.scale(max, max);
                    canvas.drawBitmap(bitmap, (-bitmap.getWidth()) / 2.0f, (-bitmap.getHeight()) / 2.0f, paint);
                    bm.f3(new qg7(photoViewer, qu6Var, this.b, str3, createBitmap, (byte) 12));
                    return;
                } catch (Exception e) {
                    zf4.g(e, true);
                    bm.f3(new li8(photoViewer, (byte) 16));
                    return;
                }
            case 8:
                p4b p4bVar = (p4b) obj4;
                p4bVar.b2.setLoading(false);
                za6 za6Var = new za6(26, p4bVar.a, p4bVar.H0, p4bVar.getContext(), new zv0(p4bVar, (byte) 14));
                za6Var.m1((ii1) obj);
                za6Var.l1((TL_stories.TL_premium_boostsStatus) obj3, true);
                za6Var.n1(j);
                TLRPC.Chat M0 = ((ij7) obj2).M0(Long.valueOf(-j));
                if (M0 != null) {
                    za6Var.H2 = new bo0(p4bVar, M0);
                }
                za6Var.show();
                return;
            case 9:
                yfb yfbVar = (yfb) obj4;
                qmc qmcVar2 = (qmc) obj3;
                ij7 ij7Var2 = (ij7) obj2;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                if (tL_premium_boostsStatus == null) {
                    qmcVar2.a(Boolean.FALSE);
                    return;
                }
                ji1 G0 = ij7Var2.G0();
                long j2 = this.b;
                G0.b(j2, tL_premium_boostsStatus, new qec(yfbVar, qmcVar2, j2, tL_premium_boostsStatus, (byte) 10));
                qmcVar2.a(Boolean.FALSE);
                return;
            default:
                yfb yfbVar2 = (yfb) obj4;
                qmc qmcVar3 = (qmc) obj3;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = (TL_stories.TL_premium_boostsStatus) obj2;
                ii1 ii1Var = (ii1) obj;
                if (ii1Var == null) {
                    qmcVar3.a(Boolean.FALSE);
                    return;
                }
                e Q = LaunchActivity.Q();
                if (yfbVar2.i(j)) {
                    d0bVar = new d0b(yfbVar2, j, (byte) 3);
                }
                int i4 = za6.N2;
                if (Q != null && Q.getContext() != null) {
                    za6 za6Var2 = new za6(18, Q.getCurrentAccount(), Q.getResourceProvider(), Q.getContext(), Q);
                    za6Var2.m1(ii1Var);
                    za6Var2.l1(tL_premium_boostsStatus2, true);
                    za6Var2.n1(j);
                    za6Var2.H2 = d0bVar;
                    za6Var2.show();
                }
                qmcVar3.a(Boolean.FALSE);
                return;
        }
    }

    public qec(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
        this.e = obj3;
    }

    public qec(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
    }

    public qec(Object obj, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
        this.e = obj3;
    }
}
