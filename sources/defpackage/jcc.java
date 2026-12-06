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
public final class jcc implements mkc {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;
    public final Object e;

    public jcc(PhotoViewer photoViewer, String str, ct6 ct6Var, long j) {
        this.a = (byte) 7;
        this.c = photoViewer;
        this.e = str;
        this.d = ct6Var;
        this.b = j;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        String str = null;
        dya dyaVar = null;
        long j = this.b;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                tcc tccVar = (tcc) obj4;
                k97 k97Var = (k97) obj3;
                String str2 = (String) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                TLRPC.Message message = k97Var.k;
                if (tL_textWithEntities != null) {
                    str = str2;
                }
                message.translatedSummaryLanguage = str;
                message.translatedSummaryText = tL_textWithEntities;
                if (tL_textWithEntities == null) {
                    message.summarizedOpen = false;
                }
                tccVar.getMessagesStorage().a2(j, k97Var.k);
                yt7.f(tccVar.currentAccount).k(131, k97Var, Boolean.TRUE);
                return;
            case 1:
                ((za2) obj4).g0((wd) obj3, (TL_stories.TL_premium_boostsStatus) obj2, this.b, (di1) obj);
                return;
            case 2:
                ti3 ti3Var = (ti3) obj4;
                si3 si3Var = (si3) obj2;
                ((wd) obj3).dismiss();
                if (((Boolean) obj).booleanValue()) {
                    kjb D = kjb.D(ti3Var.f0.getParentActivity(), ti3Var.f);
                    D.O = j;
                    ajb ajbVar = D.d1;
                    if (ajbVar != null) {
                        ajbVar.setDialogId(j);
                    }
                    D.N = false;
                    D.R(fjb.c(si3Var));
                    return;
                }
                return;
            case 3:
                e[] eVarArr = (e[]) obj2;
                Runnable runnable = (Runnable) obj;
                ((wd) obj3).dismiss();
                xl3 xl3Var = ((uk3) obj4).b;
                xl3Var.getMessagesController().c3(Long.valueOf(j), null, 32);
                rl3 rl3Var = xl3Var.E2;
                xl3Var.removeSelfFromStack();
                if (eVarArr[1] != null) {
                    eVarArr[0].removeSelfFromStack();
                    eVarArr[1].finishFragment();
                } else {
                    eVarArr[0].finishFragment();
                }
                if (rl3Var != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(fk7.a(-j, 0L));
                    rl3Var.s(xl3Var, arrayList, null, false, xl3Var.L2, xl3Var.M2, xl3Var.N2, null);
                    return;
                }
                return;
            case 4:
                ua4 ua4Var = (ua4) obj4;
                ArrayList arrayList2 = (ArrayList) obj3;
                HashMap hashMap = (HashMap) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                TLRPC.TL_getFactCheck tL_getFactCheck = new TLRPC.TL_getFactCheck();
                int i = ua4Var.a;
                tL_getFactCheck.peer = qh7.s1(i).j1(j);
                ArrayList arrayList4 = new ArrayList();
                int i2 = 0;
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    ta4 ta4Var = (ta4) arrayList2.get(i3);
                    TLRPC.TL_factCheck tL_factCheck = (TLRPC.TL_factCheck) arrayList3.get(i3);
                    if (tL_factCheck == null) {
                        arrayList4.add(ta4Var);
                        tL_getFactCheck.msg_id.add(Integer.valueOf(ta4Var.a));
                    } else {
                        ua4Var.d.remove(ta4Var);
                        mkc mkcVar = (mkc) hashMap.get(ta4Var);
                        if (mkcVar != null) {
                            mkcVar.a(tL_factCheck);
                            i2++;
                        }
                    }
                }
                if (i2 > 0) {
                    yt7.f(i).k(228, new Object[0]);
                }
                if (!tL_getFactCheck.msg_id.isEmpty()) {
                    ConnectionsManager.getInstance(i).sendRequest(tL_getFactCheck, new ev0(ua4Var, tL_getFactCheck, arrayList4, hashMap, (byte) 5));
                    return;
                }
                return;
            case 5:
                k15 k15Var = (k15) obj3;
                p11 p11Var = (p11) obj;
                p11Var.d();
                k15Var.f1(j, new ov0((w15) obj4, p11Var, (mkc) obj2, k15Var, (byte) 11));
                return;
            case 6:
                qh7 qh7Var = (qh7) obj4;
                boolean[] zArr = (boolean[]) obj3;
                rz rzVar = (rz) obj2;
                e S = LaunchActivity.S();
                if (((Boolean) obj).booleanValue()) {
                    qh7Var.P4.add(Long.valueOf(j));
                    qh7Var.T4(true);
                    if (S != null) {
                        h41.b0(S).P(2131623982, ul.F2(ul.P2(fg6.M0(2131745247, null), -1, 2, new fx1(S, (byte) 4), null), true)).k(true);
                    }
                    zArr[0] = true;
                    rzVar.run();
                    return;
                } else if (S != null) {
                    h41.b0(S).I(2131624012, fg6.M0(2131754296, null), fg6.M0(2131754297, null)).j();
                    return;
                } else {
                    return;
                }
            case 7:
                PhotoViewer photoViewer = (PhotoViewer) obj4;
                String str3 = (String) obj2;
                ct6 ct6Var = (ct6) obj3;
                Bitmap bitmap = (Bitmap) obj;
                Drawable[] drawableArr = PhotoViewer.e9;
                if (bitmap == null) {
                    ul.e3(new og8(photoViewer, (byte) 15));
                    return;
                }
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(new File(str3));
                    bitmap.compress(Bitmap.CompressFormat.JPEG, 90, fileOutputStream);
                    fileOutputStream.close();
                    Bitmap createBitmap = Bitmap.createBitmap(ul.M(26.0f), ul.M(26.0f), Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(createBitmap);
                    Paint paint = new Paint(3);
                    canvas.translate(createBitmap.getWidth() / 2.0f, createBitmap.getHeight() / 2.0f);
                    float max = Math.max(createBitmap.getWidth() / bitmap.getWidth(), createBitmap.getHeight() / bitmap.getHeight());
                    canvas.scale(max, max);
                    canvas.drawBitmap(bitmap, (-bitmap.getWidth()) / 2.0f, (-bitmap.getHeight()) / 2.0f, paint);
                    ul.e3(new af7(photoViewer, ct6Var, this.b, str3, createBitmap, (byte) 12));
                    return;
                } catch (Exception e) {
                    if4.g(e, true);
                    ul.e3(new og8(photoViewer, (byte) 16));
                    return;
                }
            case 8:
                m2b m2bVar = (m2b) obj4;
                m2bVar.b2.setLoading(false);
                z86 z86Var = new z86(26, m2bVar.a, m2bVar.H0, m2bVar.getContext(), new uv0(m2bVar, (byte) 13));
                z86Var.m1((di1) obj);
                z86Var.l1((TL_stories.TL_premium_boostsStatus) obj3, true);
                z86Var.n1(j);
                TLRPC.Chat M0 = ((qh7) obj2).M0(Long.valueOf(-j));
                if (M0 != null) {
                    z86Var.H2 = new vn0(m2bVar, M0);
                }
                z86Var.show();
                return;
            case 9:
                vdb vdbVar = (vdb) obj4;
                mkc mkcVar2 = (mkc) obj3;
                qh7 qh7Var2 = (qh7) obj2;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                if (tL_premium_boostsStatus == null) {
                    mkcVar2.a(Boolean.FALSE);
                    return;
                }
                ei1 G0 = qh7Var2.G0();
                long j2 = this.b;
                G0.b(j2, tL_premium_boostsStatus, new jcc(vdbVar, mkcVar2, j2, tL_premium_boostsStatus, (byte) 10));
                mkcVar2.a(Boolean.FALSE);
                return;
            default:
                vdb vdbVar2 = (vdb) obj4;
                mkc mkcVar3 = (mkc) obj3;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = (TL_stories.TL_premium_boostsStatus) obj2;
                di1 di1Var = (di1) obj;
                if (di1Var == null) {
                    mkcVar3.a(Boolean.FALSE);
                    return;
                }
                e Q = LaunchActivity.Q();
                if (vdbVar2.i(j)) {
                    dyaVar = new dya(vdbVar2, j, (byte) 3);
                }
                int i4 = z86.N2;
                if (Q != null && Q.getContext() != null) {
                    z86 z86Var2 = new z86(18, Q.getCurrentAccount(), Q.getResourceProvider(), Q.getContext(), Q);
                    z86Var2.m1(di1Var);
                    z86Var2.l1(tL_premium_boostsStatus2, true);
                    z86Var2.n1(j);
                    z86Var2.H2 = dyaVar;
                    z86Var2.show();
                }
                mkcVar3.a(Boolean.FALSE);
                return;
        }
    }

    public jcc(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
        this.e = obj3;
    }

    public jcc(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
    }

    public jcc(Object obj, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
        this.e = obj3;
    }
}
