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
public final class bfc implements cnc {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;
    public final Object e;

    public bfc(PhotoViewer photoViewer, String str, wu6 wu6Var, long j) {
        this.a = (byte) 7;
        this.c = photoViewer;
        this.e = str;
        this.d = wu6Var;
        this.b = j;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        String str = null;
        j0b j0bVar = null;
        long j = this.b;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                lfc lfcVar = (lfc) obj4;
                db7 db7Var = (db7) obj3;
                String str2 = (String) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                TLRPC.Message message = db7Var.k;
                if (tL_textWithEntities != null) {
                    str = str2;
                }
                message.translatedSummaryLanguage = str;
                message.translatedSummaryText = tL_textWithEntities;
                if (tL_textWithEntities == null) {
                    message.summarizedOpen = false;
                }
                lfcVar.getMessagesStorage().c2(j, db7Var.k);
                uv7.f(lfcVar.currentAccount).k(131, db7Var, Boolean.TRUE);
                return;
            case 1:
                ((fb2) obj4).h0((de) obj3, (TL_stories.TL_premium_boostsStatus) obj2, this.b, (ii1) obj);
                return;
            case 2:
                lj3 lj3Var = (lj3) obj4;
                kj3 kj3Var = (kj3) obj2;
                ((de) obj3).dismiss();
                if (((Boolean) obj).booleanValue()) {
                    zlb D = zlb.D(lj3Var.f0.getParentActivity(), lj3Var.f);
                    D.O = j;
                    plb plbVar = D.d1;
                    if (plbVar != null) {
                        plbVar.setDialogId(j);
                    }
                    D.N = false;
                    D.R(ulb.c(kj3Var));
                    return;
                }
                return;
            case 3:
                e[] eVarArr = (e[]) obj2;
                Runnable runnable = (Runnable) obj;
                ((de) obj3).dismiss();
                om3 om3Var = ((ll3) obj4).b;
                om3Var.getMessagesController().c3(Long.valueOf(j), null, 32);
                im3 im3Var = om3Var.E2;
                om3Var.removeSelfFromStack();
                if (eVarArr[1] != null) {
                    eVarArr[0].removeSelfFromStack();
                    eVarArr[1].finishFragment();
                } else {
                    eVarArr[0].finishFragment();
                }
                if (im3Var != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(bm7.a(-j, 0L));
                    im3Var.r(om3Var, arrayList, null, false, om3Var.L2, om3Var.M2, om3Var.N2, null);
                    return;
                }
                return;
            case 4:
                ob4 ob4Var = (ob4) obj4;
                ArrayList arrayList2 = (ArrayList) obj3;
                HashMap hashMap = (HashMap) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                TLRPC.TL_getFactCheck tL_getFactCheck = new TLRPC.TL_getFactCheck();
                int i = ob4Var.a;
                tL_getFactCheck.peer = oj7.s1(i).j1(j);
                ArrayList arrayList4 = new ArrayList();
                int i2 = 0;
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    nb4 nb4Var = (nb4) arrayList2.get(i3);
                    TLRPC.TL_factCheck tL_factCheck = (TLRPC.TL_factCheck) arrayList3.get(i3);
                    if (tL_factCheck == null) {
                        arrayList4.add(nb4Var);
                        tL_getFactCheck.msg_id.add(Integer.valueOf(nb4Var.a));
                    } else {
                        ob4Var.d.remove(nb4Var);
                        cnc cncVar = (cnc) hashMap.get(nb4Var);
                        if (cncVar != null) {
                            cncVar.a(tL_factCheck);
                            i2++;
                        }
                    }
                }
                if (i2 > 0) {
                    uv7.f(i).k(228, new Object[0]);
                }
                if (!tL_getFactCheck.msg_id.isEmpty()) {
                    ConnectionsManager.getInstance(i).sendRequest(tL_getFactCheck, new jv0(ob4Var, tL_getFactCheck, arrayList4, hashMap, (byte) 5));
                    return;
                }
                return;
            case 5:
                g35 g35Var = (g35) obj3;
                u11 u11Var = (u11) obj;
                u11Var.d();
                g35Var.g1(j, new tv0((s35) obj4, u11Var, (cnc) obj2, g35Var, (byte) 11));
                return;
            case 6:
                oj7 oj7Var = (oj7) obj4;
                boolean[] zArr = (boolean[]) obj3;
                xz xzVar = (xz) obj2;
                e S = LaunchActivity.S();
                if (((Boolean) obj).booleanValue()) {
                    oj7Var.P4.add(Long.valueOf(j));
                    oj7Var.T4(true);
                    if (S != null) {
                        m41.b0(S).P(2131623982, bm.G2(bm.Q2(ki6.M0(2131745208, null), -1, 2, new hh0(S, (byte) 5), null), true)).k(true);
                    }
                    zArr[0] = true;
                    xzVar.run();
                    return;
                } else if (S != null) {
                    m41.b0(S).I(2131624012, ki6.M0(2131754296, null), ki6.M0(2131754297, null)).j();
                    return;
                } else {
                    return;
                }
            case 7:
                PhotoViewer photoViewer = (PhotoViewer) obj4;
                String str3 = (String) obj2;
                wu6 wu6Var = (wu6) obj3;
                Bitmap bitmap = (Bitmap) obj;
                Drawable[] drawableArr = PhotoViewer.f9;
                if (bitmap == null) {
                    bm.f3(new ri8(photoViewer, (byte) 15));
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
                    bm.f3(new wg7(photoViewer, wu6Var, this.b, str3, createBitmap, (byte) 12));
                    return;
                } catch (Exception e) {
                    cg4.g(e, true);
                    bm.f3(new ri8(photoViewer, (byte) 16));
                    return;
                }
            case 8:
                v4b v4bVar = (v4b) obj4;
                v4bVar.b2.setLoading(false);
                eb6 eb6Var = new eb6(26, v4bVar.a, v4bVar.H0, v4bVar.getContext(), new zv0(v4bVar, (byte) 14));
                eb6Var.m1((ii1) obj);
                eb6Var.l1((TL_stories.TL_premium_boostsStatus) obj3, true);
                eb6Var.n1(j);
                TLRPC.Chat M0 = ((oj7) obj2).M0(Long.valueOf(-j));
                if (M0 != null) {
                    eb6Var.H2 = new bo0(v4bVar, M0);
                }
                eb6Var.show();
                return;
            case 9:
                egb egbVar = (egb) obj4;
                cnc cncVar2 = (cnc) obj3;
                oj7 oj7Var2 = (oj7) obj2;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                if (tL_premium_boostsStatus == null) {
                    cncVar2.a(Boolean.FALSE);
                    return;
                }
                ji1 G0 = oj7Var2.G0();
                long j2 = this.b;
                G0.b(j2, tL_premium_boostsStatus, new bfc(egbVar, cncVar2, j2, tL_premium_boostsStatus, (byte) 10));
                cncVar2.a(Boolean.FALSE);
                return;
            default:
                egb egbVar2 = (egb) obj4;
                cnc cncVar3 = (cnc) obj3;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = (TL_stories.TL_premium_boostsStatus) obj2;
                ii1 ii1Var = (ii1) obj;
                if (ii1Var == null) {
                    cncVar3.a(Boolean.FALSE);
                    return;
                }
                e Q = LaunchActivity.Q();
                if (egbVar2.i(j)) {
                    j0bVar = new j0b(egbVar2, j, (byte) 3);
                }
                int i4 = eb6.N2;
                if (Q != null && Q.getContext() != null) {
                    eb6 eb6Var2 = new eb6(18, Q.getCurrentAccount(), Q.getResourceProvider(), Q.getContext(), Q);
                    eb6Var2.m1(ii1Var);
                    eb6Var2.l1(tL_premium_boostsStatus2, true);
                    eb6Var2.n1(j);
                    eb6Var2.H2 = j0bVar;
                    eb6Var2.show();
                }
                cncVar3.a(Boolean.FALSE);
                return;
        }
    }

    public bfc(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
        this.e = obj3;
    }

    public bfc(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
    }

    public bfc(Object obj, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
        this.e = obj3;
    }
}
