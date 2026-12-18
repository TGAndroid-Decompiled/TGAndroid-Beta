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
public final class rnc implements yvc {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;
    public final Object e;

    public rnc(PhotoViewer photoViewer, String str, p07 p07Var, long j) {
        this.a = (byte) 7;
        this.c = photoViewer;
        this.e = str;
        this.d = p07Var;
        this.b = j;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        String str = null;
        hw9 hw9Var = null;
        long j = this.b;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                boc bocVar = (boc) obj4;
                ug7 ug7Var = (ug7) obj3;
                String str2 = (String) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                TLRPC.Message message = ug7Var.k;
                if (tL_textWithEntities != null) {
                    str = str2;
                }
                message.translatedSummaryLanguage = str;
                message.translatedSummaryText = tL_textWithEntities;
                if (tL_textWithEntities == null) {
                    message.summarizedOpen = false;
                }
                bocVar.getMessagesStorage().c2(j, ug7Var.k);
                v18.f(bocVar.currentAccount).k(131, ug7Var, Boolean.TRUE);
                return;
            case 1:
                ((ic2) obj4).n0((ee) obj3, (TL_stories.TL_premium_boostsStatus) obj2, this.b, (cj1) obj);
                return;
            case 2:
                zl3 zl3Var = (zl3) obj4;
                yl3 yl3Var = (yl3) obj2;
                ((ee) obj3).dismiss();
                if (((Boolean) obj).booleanValue()) {
                    qtb D = qtb.D(zl3Var.i0.getParentActivity(), zl3Var.f);
                    D.R = j;
                    htb htbVar = D.g1;
                    if (htbVar != null) {
                        htbVar.setDialogId(j);
                    }
                    D.Q = false;
                    D.R(mtb.c(yl3Var));
                    return;
                }
                return;
            case 3:
                e[] eVarArr = (e[]) obj2;
                Runnable runnable = (Runnable) obj;
                ((ee) obj3).dismiss();
                bp3 bp3Var = ((yn3) obj4).b;
                bp3Var.getMessagesController().c3(Long.valueOf(j), null, 32);
                vo3 vo3Var = bp3Var.H2;
                bp3Var.removeSelfFromStack();
                if (eVarArr[1] != null) {
                    eVarArr[0].removeSelfFromStack();
                    eVarArr[1].finishFragment();
                } else {
                    eVarArr[0].finishFragment();
                }
                if (vo3Var != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(rr7.a(-j, 0L));
                    vo3Var.t(bp3Var, arrayList, null, false, bp3Var.O2, bp3Var.P2, bp3Var.Q2, null);
                    return;
                }
                return;
            case 4:
                bf4 bf4Var = (bf4) obj4;
                ArrayList arrayList2 = (ArrayList) obj3;
                HashMap hashMap = (HashMap) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                TLRPC.TL_getFactCheck tL_getFactCheck = new TLRPC.TL_getFactCheck();
                int i = bf4Var.a;
                tL_getFactCheck.peer = ep7.s1(i).j1(j);
                ArrayList arrayList4 = new ArrayList();
                int i2 = 0;
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    af4 af4Var = (af4) arrayList2.get(i3);
                    TLRPC.TL_factCheck tL_factCheck = (TLRPC.TL_factCheck) arrayList3.get(i3);
                    if (tL_factCheck == null) {
                        arrayList4.add(af4Var);
                        tL_getFactCheck.msg_id.add(Integer.valueOf(af4Var.a));
                    } else {
                        bf4Var.d.remove(af4Var);
                        yvc yvcVar = (yvc) hashMap.get(af4Var);
                        if (yvcVar != null) {
                            yvcVar.a(tL_factCheck);
                            i2++;
                        }
                    }
                }
                if (i2 > 0) {
                    v18.f(i).k(228, new Object[0]);
                }
                if (!tL_getFactCheck.msg_id.isEmpty()) {
                    ConnectionsManager.getInstance(i).sendRequest(tL_getFactCheck, new xv0(bf4Var, tL_getFactCheck, arrayList4, hashMap, (byte) 5));
                    return;
                }
                return;
            case 5:
                i75 i75Var = (i75) obj3;
                k21 k21Var = (k21) obj;
                k21Var.d();
                i75Var.h1(j, new hw0((u75) obj4, k21Var, (yvc) obj2, i75Var, (byte) 11));
                return;
            case 6:
                ep7 ep7Var = (ep7) obj4;
                boolean[] zArr = (boolean[]) obj3;
                d00 d00Var = (d00) obj2;
                e S = LaunchActivity.S();
                if (((Boolean) obj).booleanValue()) {
                    ep7Var.S4.add(Long.valueOf(j));
                    ep7Var.T4(true);
                    if (S != null) {
                        d51.b0(S).P(2131623982, cm.G2(cm.Q2(on6.M0(2131745172, null), -1, 2, new sh0(S, (byte) 5), null), true)).k(true);
                    }
                    zArr[0] = true;
                    d00Var.run();
                    return;
                } else if (S != null) {
                    d51.b0(S).I(2131624012, on6.M0(2131754296, null), on6.M0(2131754297, null)).j();
                    return;
                } else {
                    return;
                }
            case 7:
                PhotoViewer photoViewer = (PhotoViewer) obj4;
                String str3 = (String) obj2;
                p07 p07Var = (p07) obj3;
                Bitmap bitmap = (Bitmap) obj;
                Drawable[] drawableArr = PhotoViewer.i9;
                if (bitmap == null) {
                    cm.f3(new hp8(photoViewer, (byte) 15));
                    return;
                }
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(new File(str3));
                    bitmap.compress(Bitmap.CompressFormat.JPEG, 90, fileOutputStream);
                    fileOutputStream.close();
                    Bitmap createBitmap = Bitmap.createBitmap(cm.M(26.0f), cm.M(26.0f), Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(createBitmap);
                    Paint paint = new Paint(3);
                    canvas.translate(createBitmap.getWidth() / 2.0f, createBitmap.getHeight() / 2.0f);
                    float max = Math.max(createBitmap.getWidth() / bitmap.getWidth(), createBitmap.getHeight() / bitmap.getHeight());
                    canvas.scale(max, max);
                    canvas.drawBitmap(bitmap, (-bitmap.getWidth()) / 2.0f, (-bitmap.getHeight()) / 2.0f, paint);
                    cm.f3(new lm7(photoViewer, p07Var, this.b, str3, createBitmap, (byte) 12));
                    return;
                } catch (Exception e) {
                    pj4.g(e, true);
                    cm.f3(new hp8(photoViewer, (byte) 16));
                    return;
                }
            case 8:
                pcb pcbVar = (pcb) obj4;
                pcbVar.e2.setLoading(false);
                ig6 ig6Var = new ig6(26, pcbVar.a, pcbVar.K0, pcbVar.getContext(), new nw0(pcbVar, (byte) 14));
                ig6Var.m1((cj1) obj);
                ig6Var.l1((TL_stories.TL_premium_boostsStatus) obj3, true);
                ig6Var.n1(j);
                TLRPC.Chat M0 = ((ep7) obj2).M0(Long.valueOf(-j));
                if (M0 != null) {
                    ig6Var.K2 = new ro0(pcbVar, M0);
                }
                ig6Var.show();
                return;
            case 9:
                vnb vnbVar = (vnb) obj4;
                yvc yvcVar2 = (yvc) obj3;
                ep7 ep7Var2 = (ep7) obj2;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                if (tL_premium_boostsStatus == null) {
                    yvcVar2.a(Boolean.FALSE);
                    return;
                }
                dj1 G0 = ep7Var2.G0();
                long j2 = this.b;
                G0.b(j2, tL_premium_boostsStatus, new rnc(vnbVar, yvcVar2, j2, tL_premium_boostsStatus, (byte) 10));
                yvcVar2.a(Boolean.FALSE);
                return;
            default:
                vnb vnbVar2 = (vnb) obj4;
                yvc yvcVar3 = (yvc) obj3;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = (TL_stories.TL_premium_boostsStatus) obj2;
                cj1 cj1Var = (cj1) obj;
                if (cj1Var == null) {
                    yvcVar3.a(Boolean.FALSE);
                    return;
                }
                e Q = LaunchActivity.Q();
                if (vnbVar2.i(j)) {
                    hw9Var = new hw9(vnbVar2, j, (byte) 8);
                }
                int i4 = ig6.Q2;
                if (Q != null && Q.getContext() != null) {
                    ig6 ig6Var2 = new ig6(18, Q.getCurrentAccount(), Q.getResourceProvider(), Q.getContext(), Q);
                    ig6Var2.m1(cj1Var);
                    ig6Var2.l1(tL_premium_boostsStatus2, true);
                    ig6Var2.n1(j);
                    ig6Var2.K2 = hw9Var;
                    ig6Var2.show();
                }
                yvcVar3.a(Boolean.FALSE);
                return;
        }
    }

    public rnc(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
        this.e = obj3;
    }

    public rnc(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
    }

    public rnc(Object obj, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
        this.e = obj3;
    }
}
