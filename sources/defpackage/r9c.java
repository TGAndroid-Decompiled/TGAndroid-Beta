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
public final class r9c implements phc {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;
    public final Object e;

    public r9c(PhotoViewer photoViewer, String str, rr6 rr6Var, long j) {
        this.a = (byte) 7;
        this.c = photoViewer;
        this.e = str;
        this.d = rr6Var;
        this.b = j;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        String str = null;
        kva kvaVar = null;
        long j = this.b;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                aac aacVar = (aac) obj4;
                z77 z77Var = (z77) obj3;
                String str2 = (String) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                TLRPC.Message message = z77Var.k;
                if (tL_textWithEntities != null) {
                    str = str2;
                }
                message.translatedSummaryLanguage = str;
                message.translatedSummaryText = tL_textWithEntities;
                if (tL_textWithEntities == null) {
                    message.summarizedOpen = false;
                }
                aacVar.getMessagesStorage().Z1(j, z77Var.k);
                kr7.f(aacVar.currentAccount).k(129, z77Var, Boolean.TRUE);
                return;
            case 1:
                ((ha2) obj4).f0((hd) obj3, (TL_stories.TL_premium_boostsStatus) obj2, this.b, (kh1) obj);
                return;
            case 2:
                uh3 uh3Var = (uh3) obj4;
                th3 th3Var = (th3) obj2;
                ((hd) obj3).dismiss();
                if (((Boolean) obj).booleanValue()) {
                    rgb D = rgb.D(uh3Var.f0.getParentActivity(), uh3Var.f);
                    D.O = j;
                    hgb hgbVar = D.d1;
                    if (hgbVar != null) {
                        hgbVar.setDialogId(j);
                    }
                    D.N = false;
                    D.R(mgb.c(th3Var));
                    return;
                }
                return;
            case 3:
                e[] eVarArr = (e[]) obj2;
                Runnable runnable = (Runnable) obj;
                ((hd) obj3).dismiss();
                yk3 yk3Var = ((vj3) obj4).b;
                yk3Var.getMessagesController().c3(Long.valueOf(j), null, 32);
                sk3 sk3Var = yk3Var.E2;
                yk3Var.removeSelfFromStack();
                if (eVarArr[1] != null) {
                    eVarArr[0].removeSelfFromStack();
                    eVarArr[1].finishFragment();
                } else {
                    eVarArr[0].finishFragment();
                }
                if (sk3Var != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(ti7.a(-j, 0L));
                    sk3Var.q(yk3Var, arrayList, null, false, yk3Var.L2, yk3Var.M2, yk3Var.N2, null);
                    return;
                }
                return;
            case 4:
                w94 w94Var = (w94) obj4;
                ArrayList arrayList2 = (ArrayList) obj3;
                HashMap hashMap = (HashMap) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                TLRPC.TL_getFactCheck tL_getFactCheck = new TLRPC.TL_getFactCheck();
                int i = w94Var.a;
                tL_getFactCheck.peer = fg7.s1(i).j1(j);
                ArrayList arrayList4 = new ArrayList();
                int i2 = 0;
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    v94 v94Var = (v94) arrayList2.get(i3);
                    TLRPC.TL_factCheck tL_factCheck = (TLRPC.TL_factCheck) arrayList3.get(i3);
                    if (tL_factCheck == null) {
                        arrayList4.add(v94Var);
                        tL_getFactCheck.msg_id.add(Integer.valueOf(v94Var.a));
                    } else {
                        w94Var.d.remove(v94Var);
                        phc phcVar = (phc) hashMap.get(v94Var);
                        if (phcVar != null) {
                            phcVar.a(tL_factCheck);
                            i2++;
                        }
                    }
                }
                if (i2 > 0) {
                    kr7.f(i).k(226, new Object[0]);
                }
                if (!tL_getFactCheck.msg_id.isEmpty()) {
                    ConnectionsManager.getInstance(i).sendRequest(tL_getFactCheck, new mu0(w94Var, tL_getFactCheck, arrayList4, hashMap, (byte) 5));
                    return;
                }
                return;
            case 5:
                a05 a05Var = (a05) obj3;
                x01 x01Var = (x01) obj;
                x01Var.d();
                a05Var.f1(j, new wu0((m05) obj4, x01Var, (phc) obj2, a05Var, (byte) 11));
                return;
            case 6:
                fg7 fg7Var = (fg7) obj4;
                boolean[] zArr = (boolean[]) obj3;
                yy yyVar = (yy) obj2;
                e S = LaunchActivity.S();
                if (((Boolean) obj).booleanValue()) {
                    fg7Var.L4.add(Long.valueOf(j));
                    fg7Var.S4(true);
                    if (S != null) {
                        p31.b0(S).P(2131623982, gl.E2(gl.O2(ue6.M0(2131745294, null), -1, 2, new nw1(S, (byte) 4), null), true)).k(true);
                    }
                    zArr[0] = true;
                    yyVar.run();
                    return;
                } else if (S != null) {
                    p31.b0(S).I(2131624012, ue6.M0(2131754296, null), ue6.M0(2131754297, null)).j();
                    return;
                } else {
                    return;
                }
            case 7:
                PhotoViewer photoViewer = (PhotoViewer) obj4;
                String str3 = (String) obj2;
                rr6 rr6Var = (rr6) obj3;
                Bitmap bitmap = (Bitmap) obj;
                Drawable[] drawableArr = PhotoViewer.e9;
                if (bitmap == null) {
                    gl.d3(new fe8(photoViewer, (byte) 15));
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
                    gl.d3(new od7(photoViewer, rr6Var, this.b, str3, createBitmap, (byte) 12));
                    return;
                } catch (Exception e) {
                    zd4.g(e, true);
                    gl.d3(new fe8(photoViewer, (byte) 16));
                    return;
                }
            case 8:
                tza tzaVar = (tza) obj4;
                tzaVar.b2.setLoading(false);
                o76 o76Var = new o76(26, tzaVar.a, tzaVar.H0, tzaVar.getContext(), new cv0(tzaVar, (byte) 13));
                o76Var.m1((kh1) obj);
                o76Var.l1((TL_stories.TL_premium_boostsStatus) obj3, true);
                o76Var.n1(j);
                TLRPC.Chat M0 = ((fg7) obj2).M0(Long.valueOf(-j));
                if (M0 != null) {
                    o76Var.H2 = new dn0(tzaVar, M0);
                }
                o76Var.show();
                return;
            case 9:
                abb abbVar = (abb) obj4;
                phc phcVar2 = (phc) obj3;
                fg7 fg7Var2 = (fg7) obj2;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                if (tL_premium_boostsStatus == null) {
                    phcVar2.a(Boolean.FALSE);
                    return;
                }
                lh1 G0 = fg7Var2.G0();
                long j2 = this.b;
                G0.b(j2, tL_premium_boostsStatus, new r9c(abbVar, phcVar2, j2, tL_premium_boostsStatus, (byte) 10));
                phcVar2.a(Boolean.FALSE);
                return;
            default:
                abb abbVar2 = (abb) obj4;
                phc phcVar3 = (phc) obj3;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = (TL_stories.TL_premium_boostsStatus) obj2;
                kh1 kh1Var = (kh1) obj;
                if (kh1Var == null) {
                    phcVar3.a(Boolean.FALSE);
                    return;
                }
                e Q = LaunchActivity.Q();
                if (abbVar2.i(j)) {
                    kvaVar = new kva(abbVar2, j, (byte) 3);
                }
                int i4 = o76.N2;
                if (Q != null && Q.getContext() != null) {
                    o76 o76Var2 = new o76(18, Q.getCurrentAccount(), Q.getResourceProvider(), Q.getContext(), Q);
                    o76Var2.m1(kh1Var);
                    o76Var2.l1(tL_premium_boostsStatus2, true);
                    o76Var2.n1(j);
                    o76Var2.H2 = kvaVar;
                    o76Var2.show();
                }
                phcVar3.a(Boolean.FALSE);
                return;
        }
    }

    public r9c(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
        this.e = obj3;
    }

    public r9c(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
    }

    public r9c(Object obj, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
        this.e = obj3;
    }
}
