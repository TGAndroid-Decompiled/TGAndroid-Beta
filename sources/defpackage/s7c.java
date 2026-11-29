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
public final class s7c implements rfc {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;
    public final Object e;

    public s7c(PhotoViewer photoViewer, String str, lq6 lq6Var, long j) {
        this.a = (byte) 7;
        this.c = photoViewer;
        this.e = str;
        this.d = lq6Var;
        this.b = j;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        String str = null;
        kta ktaVar = null;
        long j = this.b;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                b8c b8cVar = (b8c) obj4;
                s67 s67Var = (s67) obj3;
                String str2 = (String) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                TLRPC.Message message = s67Var.k;
                if (tL_textWithEntities != null) {
                    str = str2;
                }
                message.translatedSummaryLanguage = str;
                message.translatedSummaryText = tL_textWithEntities;
                if (tL_textWithEntities == null) {
                    message.summarizedOpen = false;
                }
                b8cVar.getMessagesStorage().Z1(j, s67Var.k);
                op7.f(b8cVar.currentAccount).k(129, s67Var, Boolean.TRUE);
                return;
            case 1:
                ((ja2) obj4).g0((ie) obj3, (TL_stories.TL_premium_boostsStatus) obj2, this.b, (wh1) obj);
                return;
            case 2:
                yh3 yh3Var = (yh3) obj4;
                xh3 xh3Var = (xh3) obj2;
                ((ie) obj3).dismiss();
                if (((Boolean) obj).booleanValue()) {
                    seb D = seb.D(yh3Var.f0.getParentActivity(), yh3Var.f);
                    D.O = j;
                    ieb iebVar = D.d1;
                    if (iebVar != null) {
                        iebVar.setDialogId(j);
                    }
                    D.N = false;
                    D.R(neb.c(xh3Var));
                    return;
                }
                return;
            case 3:
                e[] eVarArr = (e[]) obj2;
                Runnable runnable = (Runnable) obj;
                ((ie) obj3).dismiss();
                bl3 bl3Var = ((xj3) obj4).b;
                bl3Var.getMessagesController().d3(Long.valueOf(j), null, 32);
                vk3 vk3Var = bl3Var.E2;
                bl3Var.removeSelfFromStack();
                if (eVarArr[1] != null) {
                    eVarArr[0].removeSelfFromStack();
                    eVarArr[1].finishFragment();
                } else {
                    eVarArr[0].finishFragment();
                }
                if (vk3Var != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(mh7.a(-j, 0L));
                    vk3Var.q(bl3Var, arrayList, null, false, bl3Var.L2, bl3Var.M2, bl3Var.N2, null);
                    return;
                }
                return;
            case 4:
                t94 t94Var = (t94) obj4;
                ArrayList arrayList2 = (ArrayList) obj3;
                HashMap hashMap = (HashMap) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                TLRPC.TL_getFactCheck tL_getFactCheck = new TLRPC.TL_getFactCheck();
                int i = t94Var.a;
                tL_getFactCheck.peer = ye7.t1(i).k1(j);
                ArrayList arrayList4 = new ArrayList();
                int i2 = 0;
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    s94 s94Var = (s94) arrayList2.get(i3);
                    TLRPC.TL_factCheck tL_factCheck = (TLRPC.TL_factCheck) arrayList3.get(i3);
                    if (tL_factCheck == null) {
                        arrayList4.add(s94Var);
                        tL_getFactCheck.msg_id.add(Integer.valueOf(s94Var.a));
                    } else {
                        t94Var.d.remove(s94Var);
                        rfc rfcVar = (rfc) hashMap.get(s94Var);
                        if (rfcVar != null) {
                            rfcVar.a(tL_factCheck);
                            i2++;
                        }
                    }
                }
                if (i2 > 0) {
                    op7.f(i).k(226, new Object[0]);
                }
                if (!tL_getFactCheck.msg_id.isEmpty()) {
                    ConnectionsManager.getInstance(i).sendRequest(tL_getFactCheck, new av0(t94Var, tL_getFactCheck, arrayList4, hashMap, (byte) 5));
                    return;
                }
                return;
            case 5:
                fz4 fz4Var = (fz4) obj3;
                l11 l11Var = (l11) obj;
                l11Var.d();
                fz4Var.l1(j, new kv0((rz4) obj4, l11Var, (rfc) obj2, fz4Var, (byte) 11));
                return;
            case 6:
                ye7 ye7Var = (ye7) obj4;
                boolean[] zArr = (boolean[]) obj3;
                mz mzVar = (mz) obj2;
                e S = LaunchActivity.S();
                if (((Boolean) obj).booleanValue()) {
                    ye7Var.M4.add(Long.valueOf(j));
                    ye7Var.T4(true);
                    if (S != null) {
                        d41.b0(S).P(2131623982, hm.D2(hm.N2(nd6.M0(2131745270, null), -1, 2, new bx1(S, (byte) 4), null), true)).k(true);
                    }
                    zArr[0] = true;
                    mzVar.run();
                    return;
                } else if (S != null) {
                    d41.b0(S).I(2131624012, nd6.M0(2131754304, null), nd6.M0(2131754305, null)).j();
                    return;
                } else {
                    return;
                }
            case 7:
                PhotoViewer photoViewer = (PhotoViewer) obj4;
                String str3 = (String) obj2;
                lq6 lq6Var = (lq6) obj3;
                Bitmap bitmap = (Bitmap) obj;
                Drawable[] drawableArr = PhotoViewer.e9;
                if (bitmap == null) {
                    hm.c3(new hc8(photoViewer, (byte) 15));
                    return;
                }
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(new File(str3));
                    bitmap.compress(Bitmap.CompressFormat.JPEG, 90, fileOutputStream);
                    fileOutputStream.close();
                    Bitmap createBitmap = Bitmap.createBitmap(hm.L(26.0f), hm.L(26.0f), Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(createBitmap);
                    Paint paint = new Paint(3);
                    canvas.translate(createBitmap.getWidth() / 2.0f, createBitmap.getHeight() / 2.0f);
                    float max = Math.max(createBitmap.getWidth() / bitmap.getWidth(), createBitmap.getHeight() / bitmap.getHeight());
                    canvas.scale(max, max);
                    canvas.drawBitmap(bitmap, (-bitmap.getWidth()) / 2.0f, (-bitmap.getHeight()) / 2.0f, paint);
                    hm.c3(new ic7(photoViewer, lq6Var, this.b, str3, createBitmap, (byte) 12));
                    return;
                } catch (Exception e) {
                    fd4.g(e, true);
                    hm.c3(new hc8(photoViewer, (byte) 16));
                    return;
                }
            case 8:
                sxa sxaVar = (sxa) obj4;
                sxaVar.f2.setLoading(false);
                j66 j66Var = new j66(26, sxaVar.a, sxaVar.J0, sxaVar.getContext(), new qv0(sxaVar, (byte) 13));
                j66Var.s1((wh1) obj);
                j66Var.r1((TL_stories.TL_premium_boostsStatus) obj3, true);
                j66Var.t1(j);
                TLRPC.Chat N0 = ((ye7) obj2).N0(Long.valueOf(-j));
                if (N0 != null) {
                    j66Var.L2 = new sn0(sxaVar, N0);
                }
                j66Var.show();
                return;
            case 9:
                z8b z8bVar = (z8b) obj4;
                rfc rfcVar2 = (rfc) obj3;
                ye7 ye7Var2 = (ye7) obj2;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                if (tL_premium_boostsStatus == null) {
                    rfcVar2.a(Boolean.FALSE);
                    return;
                }
                xh1 H0 = ye7Var2.H0();
                long j2 = this.b;
                H0.b(j2, tL_premium_boostsStatus, new s7c(z8bVar, rfcVar2, j2, tL_premium_boostsStatus, (byte) 10));
                rfcVar2.a(Boolean.FALSE);
                return;
            default:
                z8b z8bVar2 = (z8b) obj4;
                rfc rfcVar3 = (rfc) obj3;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = (TL_stories.TL_premium_boostsStatus) obj2;
                wh1 wh1Var = (wh1) obj;
                if (wh1Var == null) {
                    rfcVar3.a(Boolean.FALSE);
                    return;
                }
                e Q = LaunchActivity.Q();
                if (z8bVar2.i(j)) {
                    ktaVar = new kta(z8bVar2, j, (byte) 3);
                }
                int i4 = j66.R2;
                if (Q != null && Q.getContext() != null) {
                    j66 j66Var2 = new j66(18, Q.getCurrentAccount(), Q.getResourceProvider(), Q.getContext(), Q);
                    j66Var2.s1(wh1Var);
                    j66Var2.r1(tL_premium_boostsStatus2, true);
                    j66Var2.t1(j);
                    j66Var2.L2 = ktaVar;
                    j66Var2.show();
                }
                rfcVar3.a(Boolean.FALSE);
                return;
        }
    }

    public s7c(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
        this.e = obj3;
    }

    public s7c(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
    }

    public s7c(Object obj, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
        this.e = obj3;
    }
}
