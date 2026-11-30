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
public final class i7c implements gfc {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;
    public final Object e;

    public i7c(PhotoViewer photoViewer, String str, rp6 rp6Var, long j) {
        this.a = (byte) 7;
        this.c = photoViewer;
        this.e = str;
        this.d = rp6Var;
        this.b = j;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        String str = null;
        bta btaVar = null;
        long j = this.b;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                r7c r7cVar = (r7c) obj4;
                y57 y57Var = (y57) obj3;
                String str2 = (String) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                TLRPC.Message message = y57Var.k;
                if (tL_textWithEntities != null) {
                    str = str2;
                }
                message.translatedSummaryLanguage = str;
                message.translatedSummaryText = tL_textWithEntities;
                if (tL_textWithEntities == null) {
                    message.summarizedOpen = false;
                }
                r7cVar.getMessagesStorage().Z1(j, y57Var.k);
                ep7.f(r7cVar.currentAccount).k(129, y57Var, Boolean.TRUE);
                return;
            case 1:
                ((m92) obj4).e0((hd) obj3, (TL_stories.TL_premium_boostsStatus) obj2, this.b, (yg1) obj);
                return;
            case 2:
                yg3 yg3Var = (yg3) obj4;
                xg3 xg3Var = (xg3) obj2;
                ((hd) obj3).dismiss();
                if (((Boolean) obj).booleanValue()) {
                    jeb D = jeb.D(yg3Var.f0.getParentActivity(), yg3Var.f);
                    D.O = j;
                    zdb zdbVar = D.d1;
                    if (zdbVar != null) {
                        zdbVar.setDialogId(j);
                    }
                    D.N = false;
                    D.R(eeb.c(xg3Var));
                    return;
                }
                return;
            case 3:
                e[] eVarArr = (e[]) obj2;
                Runnable runnable = (Runnable) obj;
                ((hd) obj3).dismiss();
                dk3 dk3Var = ((zi3) obj4).b;
                dk3Var.getMessagesController().c3(Long.valueOf(j), null, 32);
                xj3 xj3Var = dk3Var.E2;
                dk3Var.removeSelfFromStack();
                if (eVarArr[1] != null) {
                    eVarArr[0].removeSelfFromStack();
                    eVarArr[1].finishFragment();
                } else {
                    eVarArr[0].finishFragment();
                }
                if (xj3Var != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(qg7.a(-j, 0L));
                    xj3Var.q(dk3Var, arrayList, null, false, dk3Var.L2, dk3Var.M2, dk3Var.N2, null);
                    return;
                }
                return;
            case 4:
                z84 z84Var = (z84) obj4;
                ArrayList arrayList2 = (ArrayList) obj3;
                HashMap hashMap = (HashMap) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                TLRPC.TL_getFactCheck tL_getFactCheck = new TLRPC.TL_getFactCheck();
                int i = z84Var.a;
                tL_getFactCheck.peer = ce7.s1(i).j1(j);
                ArrayList arrayList4 = new ArrayList();
                int i2 = 0;
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    y84 y84Var = (y84) arrayList2.get(i3);
                    TLRPC.TL_factCheck tL_factCheck = (TLRPC.TL_factCheck) arrayList3.get(i3);
                    if (tL_factCheck == null) {
                        arrayList4.add(y84Var);
                        tL_getFactCheck.msg_id.add(Integer.valueOf(y84Var.a));
                    } else {
                        z84Var.d.remove(y84Var);
                        gfc gfcVar = (gfc) hashMap.get(y84Var);
                        if (gfcVar != null) {
                            gfcVar.a(tL_factCheck);
                            i2++;
                        }
                    }
                }
                if (i2 > 0) {
                    ep7.f(i).k(227, new Object[0]);
                }
                if (!tL_getFactCheck.msg_id.isEmpty()) {
                    ConnectionsManager.getInstance(i).sendRequest(tL_getFactCheck, new au0(z84Var, tL_getFactCheck, arrayList4, hashMap, (byte) 5));
                    return;
                }
                return;
            case 5:
                jy4 jy4Var = (jy4) obj3;
                m01 m01Var = (m01) obj;
                m01Var.d();
                jy4Var.l1(j, new ku0((vy4) obj4, m01Var, (gfc) obj2, jy4Var, (byte) 11));
                return;
            case 6:
                ce7 ce7Var = (ce7) obj4;
                boolean[] zArr = (boolean[]) obj3;
                my myVar = (my) obj2;
                e S = LaunchActivity.S();
                if (((Boolean) obj).booleanValue()) {
                    ce7Var.L4.add(Long.valueOf(j));
                    ce7Var.S4(true);
                    if (S != null) {
                        e31.b0(S).P(2131623982, gl.E2(gl.O2(sc6.M0(2131745294, null), -1, 2, new bw1(S, (byte) 4), null), true)).k(true);
                    }
                    zArr[0] = true;
                    myVar.run();
                    return;
                } else if (S != null) {
                    e31.b0(S).I(2131624012, sc6.M0(2131754296, null), sc6.M0(2131754297, null)).j();
                    return;
                } else {
                    return;
                }
            case 7:
                PhotoViewer photoViewer = (PhotoViewer) obj4;
                String str3 = (String) obj2;
                rp6 rp6Var = (rp6) obj3;
                Bitmap bitmap = (Bitmap) obj;
                Drawable[] drawableArr = PhotoViewer.d9;
                if (bitmap == null) {
                    gl.d3(new yb8(photoViewer, (byte) 15));
                    return;
                }
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(new File(str3));
                    bitmap.compress(Bitmap.CompressFormat.JPEG, 90, fileOutputStream);
                    fileOutputStream.close();
                    Bitmap createBitmap = Bitmap.createBitmap(gl.M(26.0f), gl.M(26.0f), Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(createBitmap);
                    Paint paint = new Paint(3);
                    canvas.translate(createBitmap.getWidth() / 2.0f, createBitmap.getHeight() / 2.0f);
                    float max = Math.max(createBitmap.getWidth() / bitmap.getWidth(), createBitmap.getHeight() / bitmap.getHeight());
                    canvas.scale(max, max);
                    canvas.drawBitmap(bitmap, (-bitmap.getWidth()) / 2.0f, (-bitmap.getHeight()) / 2.0f, paint);
                    gl.d3(new lb7(photoViewer, rp6Var, this.b, str3, createBitmap, (byte) 12));
                    return;
                } catch (Exception e) {
                    yc4.g(e, true);
                    gl.d3(new yb8(photoViewer, (byte) 16));
                    return;
                }
            case 8:
                kxa kxaVar = (kxa) obj4;
                kxaVar.f2.setLoading(false);
                o56 o56Var = new o56(26, kxaVar.a, kxaVar.J0, kxaVar.getContext(), new qu0(kxaVar, (byte) 13));
                o56Var.s1((yg1) obj);
                o56Var.r1((TL_stories.TL_premium_boostsStatus) obj3, true);
                o56Var.t1(j);
                TLRPC.Chat M0 = ((ce7) obj2).M0(Long.valueOf(-j));
                if (M0 != null) {
                    o56Var.L2 = new sm0(kxaVar, M0);
                }
                o56Var.show();
                return;
            case 9:
                s8b s8bVar = (s8b) obj4;
                gfc gfcVar2 = (gfc) obj3;
                ce7 ce7Var2 = (ce7) obj2;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                if (tL_premium_boostsStatus == null) {
                    gfcVar2.a(Boolean.FALSE);
                    return;
                }
                zg1 G0 = ce7Var2.G0();
                long j2 = this.b;
                G0.b(j2, tL_premium_boostsStatus, new i7c(s8bVar, gfcVar2, j2, tL_premium_boostsStatus, (byte) 10));
                gfcVar2.a(Boolean.FALSE);
                return;
            default:
                s8b s8bVar2 = (s8b) obj4;
                gfc gfcVar3 = (gfc) obj3;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = (TL_stories.TL_premium_boostsStatus) obj2;
                yg1 yg1Var = (yg1) obj;
                if (yg1Var == null) {
                    gfcVar3.a(Boolean.FALSE);
                    return;
                }
                e Q = LaunchActivity.Q();
                if (s8bVar2.i(j)) {
                    btaVar = new bta(s8bVar2, j, (byte) 3);
                }
                int i4 = o56.R2;
                if (Q != null && Q.getContext() != null) {
                    o56 o56Var2 = new o56(18, Q.getCurrentAccount(), Q.getResourceProvider(), Q.getContext(), Q);
                    o56Var2.s1(yg1Var);
                    o56Var2.r1(tL_premium_boostsStatus2, true);
                    o56Var2.t1(j);
                    o56Var2.L2 = btaVar;
                    o56Var2.show();
                }
                gfcVar3.a(Boolean.FALSE);
                return;
        }
    }

    public i7c(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
        this.e = obj3;
    }

    public i7c(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
    }

    public i7c(Object obj, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
        this.e = obj3;
    }
}
