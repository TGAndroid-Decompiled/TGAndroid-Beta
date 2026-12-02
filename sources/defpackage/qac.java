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
public final class qac implements qic {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;
    public final Object e;

    public qac(PhotoViewer photoViewer, String str, ls6 ls6Var, long j) {
        this.a = (byte) 7;
        this.c = photoViewer;
        this.e = str;
        this.d = ls6Var;
        this.b = j;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        String str = null;
        hwa hwaVar = null;
        long j = this.b;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                zac zacVar = (zac) obj4;
                t87 t87Var = (t87) obj3;
                String str2 = (String) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                TLRPC.Message message = t87Var.k;
                if (tL_textWithEntities != null) {
                    str = str2;
                }
                message.translatedSummaryLanguage = str;
                message.translatedSummaryText = tL_textWithEntities;
                if (tL_textWithEntities == null) {
                    message.summarizedOpen = false;
                }
                zacVar.getMessagesStorage().Z1(j, t87Var.k);
                es7.f(zacVar.currentAccount).k(129, t87Var, Boolean.TRUE);
                return;
            case 1:
                ((ua2) obj4).g0((pd) obj3, (TL_stories.TL_premium_boostsStatus) obj2, this.b, (xh1) obj);
                return;
            case 2:
                ni3 ni3Var = (ni3) obj4;
                mi3 mi3Var = (mi3) obj2;
                ((pd) obj3).dismiss();
                if (((Boolean) obj).booleanValue()) {
                    ohb D = ohb.D(ni3Var.f0.getParentActivity(), ni3Var.f);
                    D.O = j;
                    ehb ehbVar = D.d1;
                    if (ehbVar != null) {
                        ehbVar.setDialogId(j);
                    }
                    D.N = false;
                    D.R(jhb.c(mi3Var));
                    return;
                }
                return;
            case 3:
                e[] eVarArr = (e[]) obj2;
                Runnable runnable = (Runnable) obj;
                ((pd) obj3).dismiss();
                rl3 rl3Var = ((ok3) obj4).b;
                rl3Var.getMessagesController().b3(Long.valueOf(j), null, 32);
                ll3 ll3Var = rl3Var.E2;
                rl3Var.removeSelfFromStack();
                if (eVarArr[1] != null) {
                    eVarArr[0].removeSelfFromStack();
                    eVarArr[1].finishFragment();
                } else {
                    eVarArr[0].finishFragment();
                }
                if (ll3Var != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(oj7.a(-j, 0L));
                    ll3Var.r(rl3Var, arrayList, null, false, rl3Var.L2, rl3Var.M2, rl3Var.N2, null);
                    return;
                }
                return;
            case 4:
                ra4 ra4Var = (ra4) obj4;
                ArrayList arrayList2 = (ArrayList) obj3;
                HashMap hashMap = (HashMap) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                TLRPC.TL_getFactCheck tL_getFactCheck = new TLRPC.TL_getFactCheck();
                int i = ra4Var.a;
                tL_getFactCheck.peer = zg7.s1(i).j1(j);
                ArrayList arrayList4 = new ArrayList();
                int i2 = 0;
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    qa4 qa4Var = (qa4) arrayList2.get(i3);
                    TLRPC.TL_factCheck tL_factCheck = (TLRPC.TL_factCheck) arrayList3.get(i3);
                    if (tL_factCheck == null) {
                        arrayList4.add(qa4Var);
                        tL_getFactCheck.msg_id.add(Integer.valueOf(qa4Var.a));
                    } else {
                        ra4Var.d.remove(qa4Var);
                        qic qicVar = (qic) hashMap.get(qa4Var);
                        if (qicVar != null) {
                            qicVar.a(tL_factCheck);
                            i2++;
                        }
                    }
                }
                if (i2 > 0) {
                    es7.f(i).k(226, new Object[0]);
                }
                if (!tL_getFactCheck.msg_id.isEmpty()) {
                    ConnectionsManager.getInstance(i).sendRequest(tL_getFactCheck, new yu0(ra4Var, tL_getFactCheck, arrayList4, hashMap, (byte) 5));
                    return;
                }
                return;
            case 5:
                v05 v05Var = (v05) obj3;
                j11 j11Var = (j11) obj;
                j11Var.d();
                v05Var.f1(j, new iv0((h15) obj4, j11Var, (qic) obj2, v05Var, (byte) 11));
                return;
            case 6:
                zg7 zg7Var = (zg7) obj4;
                boolean[] zArr = (boolean[]) obj3;
                lz lzVar = (lz) obj2;
                e S = LaunchActivity.S();
                if (((Boolean) obj).booleanValue()) {
                    zg7Var.L4.add(Long.valueOf(j));
                    zg7Var.R4(true);
                    if (S != null) {
                        b41.b0(S).P(2131623982, ol.E2(ol.O2(pf6.M0(2131745289, null), -1, 2, new ax1(S, (byte) 4), null), true)).k(true);
                    }
                    zArr[0] = true;
                    lzVar.run();
                    return;
                } else if (S != null) {
                    b41.b0(S).I(2131624012, pf6.M0(2131754296, null), pf6.M0(2131754297, null)).j();
                    return;
                } else {
                    return;
                }
            case 7:
                PhotoViewer photoViewer = (PhotoViewer) obj4;
                String str3 = (String) obj2;
                ls6 ls6Var = (ls6) obj3;
                Bitmap bitmap = (Bitmap) obj;
                Drawable[] drawableArr = PhotoViewer.e9;
                if (bitmap == null) {
                    ol.d3(new ze8(photoViewer, (byte) 15));
                    return;
                }
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(new File(str3));
                    bitmap.compress(Bitmap.CompressFormat.JPEG, 90, fileOutputStream);
                    fileOutputStream.close();
                    Bitmap createBitmap = Bitmap.createBitmap(ol.M(26.0f), ol.M(26.0f), Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(createBitmap);
                    Paint paint = new Paint(3);
                    canvas.translate(createBitmap.getWidth() / 2.0f, createBitmap.getHeight() / 2.0f);
                    float max = Math.max(createBitmap.getWidth() / bitmap.getWidth(), createBitmap.getHeight() / bitmap.getHeight());
                    canvas.scale(max, max);
                    canvas.drawBitmap(bitmap, (-bitmap.getWidth()) / 2.0f, (-bitmap.getHeight()) / 2.0f, paint);
                    ol.d3(new he7(photoViewer, ls6Var, this.b, str3, createBitmap, (byte) 12));
                    return;
                } catch (Exception e) {
                    ve4.g(e, true);
                    ol.d3(new ze8(photoViewer, (byte) 16));
                    return;
                }
            case 8:
                q0b q0bVar = (q0b) obj4;
                q0bVar.b2.setLoading(false);
                j86 j86Var = new j86(26, q0bVar.a, q0bVar.H0, q0bVar.getContext(), new ov0(q0bVar, (byte) 13));
                j86Var.m1((xh1) obj);
                j86Var.l1((TL_stories.TL_premium_boostsStatus) obj3, true);
                j86Var.n1(j);
                TLRPC.Chat M0 = ((zg7) obj2).M0(Long.valueOf(-j));
                if (M0 != null) {
                    j86Var.H2 = new pn0(q0bVar, M0);
                }
                j86Var.show();
                return;
            case 9:
                xbb xbbVar = (xbb) obj4;
                qic qicVar2 = (qic) obj3;
                zg7 zg7Var2 = (zg7) obj2;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                if (tL_premium_boostsStatus == null) {
                    qicVar2.a(Boolean.FALSE);
                    return;
                }
                yh1 G0 = zg7Var2.G0();
                long j2 = this.b;
                G0.b(j2, tL_premium_boostsStatus, new qac(xbbVar, qicVar2, j2, tL_premium_boostsStatus, (byte) 10));
                qicVar2.a(Boolean.FALSE);
                return;
            default:
                xbb xbbVar2 = (xbb) obj4;
                qic qicVar3 = (qic) obj3;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = (TL_stories.TL_premium_boostsStatus) obj2;
                xh1 xh1Var = (xh1) obj;
                if (xh1Var == null) {
                    qicVar3.a(Boolean.FALSE);
                    return;
                }
                e Q = LaunchActivity.Q();
                if (xbbVar2.i(j)) {
                    hwaVar = new hwa(xbbVar2, j, (byte) 3);
                }
                int i4 = j86.N2;
                if (Q != null && Q.getContext() != null) {
                    j86 j86Var2 = new j86(18, Q.getCurrentAccount(), Q.getResourceProvider(), Q.getContext(), Q);
                    j86Var2.m1(xh1Var);
                    j86Var2.l1(tL_premium_boostsStatus2, true);
                    j86Var2.n1(j);
                    j86Var2.H2 = hwaVar;
                    j86Var2.show();
                }
                qicVar3.a(Boolean.FALSE);
                return;
        }
    }

    public qac(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
        this.e = obj3;
    }

    public qac(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
    }

    public qac(Object obj, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
        this.e = obj3;
    }
}
