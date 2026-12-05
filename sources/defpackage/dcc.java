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
public final class dcc implements fkc {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;
    public final Object e;

    public dcc(PhotoViewer photoViewer, String str, ws6 ws6Var, long j) {
        this.a = (byte) 7;
        this.c = photoViewer;
        this.e = str;
        this.d = ws6Var;
        this.b = j;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        String str = null;
        uxa uxaVar = null;
        long j = this.b;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                ncc nccVar = (ncc) obj4;
                e97 e97Var = (e97) obj3;
                String str2 = (String) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                TLRPC.Message message = e97Var.k;
                if (tL_textWithEntities != null) {
                    str = str2;
                }
                message.translatedSummaryLanguage = str;
                message.translatedSummaryText = tL_textWithEntities;
                if (tL_textWithEntities == null) {
                    message.summarizedOpen = false;
                }
                nccVar.getMessagesStorage().a2(j, e97Var.k);
                rt7.f(nccVar.currentAccount).k(131, e97Var, Boolean.TRUE);
                return;
            case 1:
                ((ua2) obj4).g0((qd) obj3, (TL_stories.TL_premium_boostsStatus) obj2, this.b, (xh1) obj);
                return;
            case 2:
                ni3 ni3Var = (ni3) obj4;
                mi3 mi3Var = (mi3) obj2;
                ((qd) obj3).dismiss();
                if (((Boolean) obj).booleanValue()) {
                    bjb D = bjb.D(ni3Var.f0.getParentActivity(), ni3Var.f);
                    D.O = j;
                    rib ribVar = D.d1;
                    if (ribVar != null) {
                        ribVar.setDialogId(j);
                    }
                    D.N = false;
                    D.R(wib.c(mi3Var));
                    return;
                }
                return;
            case 3:
                e[] eVarArr = (e[]) obj2;
                Runnable runnable = (Runnable) obj;
                ((qd) obj3).dismiss();
                rl3 rl3Var = ((ok3) obj4).b;
                rl3Var.getMessagesController().c3(Long.valueOf(j), null, 32);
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
                    arrayList.add(zj7.a(-j, 0L));
                    ll3Var.r(rl3Var, arrayList, null, false, rl3Var.L2, rl3Var.M2, rl3Var.N2, null);
                    return;
                }
                return;
            case 4:
                qa4 qa4Var = (qa4) obj4;
                ArrayList arrayList2 = (ArrayList) obj3;
                HashMap hashMap = (HashMap) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                TLRPC.TL_getFactCheck tL_getFactCheck = new TLRPC.TL_getFactCheck();
                int i = qa4Var.a;
                tL_getFactCheck.peer = kh7.s1(i).j1(j);
                ArrayList arrayList4 = new ArrayList();
                int i2 = 0;
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    pa4 pa4Var = (pa4) arrayList2.get(i3);
                    TLRPC.TL_factCheck tL_factCheck = (TLRPC.TL_factCheck) arrayList3.get(i3);
                    if (tL_factCheck == null) {
                        arrayList4.add(pa4Var);
                        tL_getFactCheck.msg_id.add(Integer.valueOf(pa4Var.a));
                    } else {
                        qa4Var.d.remove(pa4Var);
                        fkc fkcVar = (fkc) hashMap.get(pa4Var);
                        if (fkcVar != null) {
                            fkcVar.a(tL_factCheck);
                            i2++;
                        }
                    }
                }
                if (i2 > 0) {
                    rt7.f(i).k(228, new Object[0]);
                }
                if (!tL_getFactCheck.msg_id.isEmpty()) {
                    ConnectionsManager.getInstance(i).sendRequest(tL_getFactCheck, new zu0(qa4Var, tL_getFactCheck, arrayList4, hashMap, (byte) 5));
                    return;
                }
                return;
            case 5:
                e15 e15Var = (e15) obj3;
                k11 k11Var = (k11) obj;
                k11Var.d();
                e15Var.f1(j, new jv0((q15) obj4, k11Var, (fkc) obj2, e15Var, (byte) 11));
                return;
            case 6:
                kh7 kh7Var = (kh7) obj4;
                boolean[] zArr = (boolean[]) obj3;
                mz mzVar = (mz) obj2;
                e S = LaunchActivity.S();
                if (((Boolean) obj).booleanValue()) {
                    kh7Var.N4.add(Long.valueOf(j));
                    kh7Var.T4(true);
                    if (S != null) {
                        c41.b0(S).P(2131623982, pl.F2(pl.P2(ag6.M0(2131745246, null), -1, 2, new ax1(S, (byte) 4), null), true)).k(true);
                    }
                    zArr[0] = true;
                    mzVar.run();
                    return;
                } else if (S != null) {
                    c41.b0(S).I(2131624012, ag6.M0(2131754296, null), ag6.M0(2131754297, null)).j();
                    return;
                } else {
                    return;
                }
            case 7:
                PhotoViewer photoViewer = (PhotoViewer) obj4;
                String str3 = (String) obj2;
                ws6 ws6Var = (ws6) obj3;
                Bitmap bitmap = (Bitmap) obj;
                Drawable[] drawableArr = PhotoViewer.e9;
                if (bitmap == null) {
                    pl.e3(new hg8(photoViewer, (byte) 15));
                    return;
                }
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(new File(str3));
                    bitmap.compress(Bitmap.CompressFormat.JPEG, 90, fileOutputStream);
                    fileOutputStream.close();
                    Bitmap createBitmap = Bitmap.createBitmap(pl.M(26.0f), pl.M(26.0f), Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(createBitmap);
                    Paint paint = new Paint(3);
                    canvas.translate(createBitmap.getWidth() / 2.0f, createBitmap.getHeight() / 2.0f);
                    float max = Math.max(createBitmap.getWidth() / bitmap.getWidth(), createBitmap.getHeight() / bitmap.getHeight());
                    canvas.scale(max, max);
                    canvas.drawBitmap(bitmap, (-bitmap.getWidth()) / 2.0f, (-bitmap.getHeight()) / 2.0f, paint);
                    pl.e3(new me7(photoViewer, ws6Var, this.b, str3, createBitmap, (byte) 12));
                    return;
                } catch (Exception e) {
                    ef4.g(e, true);
                    pl.e3(new hg8(photoViewer, (byte) 16));
                    return;
                }
            case 8:
                d2b d2bVar = (d2b) obj4;
                d2bVar.b2.setLoading(false);
                u86 u86Var = new u86(26, d2bVar.a, d2bVar.H0, d2bVar.getContext(), new pv0(d2bVar, (byte) 13));
                u86Var.m1((xh1) obj);
                u86Var.l1((TL_stories.TL_premium_boostsStatus) obj3, true);
                u86Var.n1(j);
                TLRPC.Chat M0 = ((kh7) obj2).M0(Long.valueOf(-j));
                if (M0 != null) {
                    u86Var.H2 = new qn0(d2bVar, M0);
                }
                u86Var.show();
                return;
            case 9:
                mdb mdbVar = (mdb) obj4;
                fkc fkcVar2 = (fkc) obj3;
                kh7 kh7Var2 = (kh7) obj2;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                if (tL_premium_boostsStatus == null) {
                    fkcVar2.a(Boolean.FALSE);
                    return;
                }
                yh1 G0 = kh7Var2.G0();
                long j2 = this.b;
                G0.b(j2, tL_premium_boostsStatus, new dcc(mdbVar, fkcVar2, j2, tL_premium_boostsStatus, (byte) 10));
                fkcVar2.a(Boolean.FALSE);
                return;
            default:
                mdb mdbVar2 = (mdb) obj4;
                fkc fkcVar3 = (fkc) obj3;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = (TL_stories.TL_premium_boostsStatus) obj2;
                xh1 xh1Var = (xh1) obj;
                if (xh1Var == null) {
                    fkcVar3.a(Boolean.FALSE);
                    return;
                }
                e Q = LaunchActivity.Q();
                if (mdbVar2.i(j)) {
                    uxaVar = new uxa(mdbVar2, j, (byte) 3);
                }
                int i4 = u86.N2;
                if (Q != null && Q.getContext() != null) {
                    u86 u86Var2 = new u86(18, Q.getCurrentAccount(), Q.getResourceProvider(), Q.getContext(), Q);
                    u86Var2.m1(xh1Var);
                    u86Var2.l1(tL_premium_boostsStatus2, true);
                    u86Var2.n1(j);
                    u86Var2.H2 = uxaVar;
                    u86Var2.show();
                }
                fkcVar3.a(Boolean.FALSE);
                return;
        }
    }

    public dcc(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
        this.e = obj3;
    }

    public dcc(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
    }

    public dcc(Object obj, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
        this.e = obj3;
    }
}
