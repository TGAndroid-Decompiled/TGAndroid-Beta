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
public final class u9c implements shc {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;
    public final Object e;

    public u9c(PhotoViewer photoViewer, String str, sr6 sr6Var, long j) {
        this.a = (byte) 7;
        this.c = photoViewer;
        this.e = str;
        this.d = sr6Var;
        this.b = j;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        String str = null;
        nva nvaVar = null;
        long j = this.b;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                dac dacVar = (dac) obj4;
                a87 a87Var = (a87) obj3;
                String str2 = (String) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                TLRPC.Message message = a87Var.k;
                if (tL_textWithEntities != null) {
                    str = str2;
                }
                message.translatedSummaryLanguage = str;
                message.translatedSummaryText = tL_textWithEntities;
                if (tL_textWithEntities == null) {
                    message.summarizedOpen = false;
                }
                dacVar.getMessagesStorage().Z1(j, a87Var.k);
                nr7.f(dacVar.currentAccount).k(129, a87Var, Boolean.TRUE);
                return;
            case 1:
                ((ha2) obj4).f0((hd) obj3, (TL_stories.TL_premium_boostsStatus) obj2, this.b, (kh1) obj);
                return;
            case 2:
                uh3 uh3Var = (uh3) obj4;
                th3 th3Var = (th3) obj2;
                ((hd) obj3).dismiss();
                if (((Boolean) obj).booleanValue()) {
                    ugb D = ugb.D(uh3Var.f0.getParentActivity(), uh3Var.f);
                    D.O = j;
                    kgb kgbVar = D.d1;
                    if (kgbVar != null) {
                        kgbVar.setDialogId(j);
                    }
                    D.N = false;
                    D.R(pgb.c(th3Var));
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
                    arrayList.add(ui7.a(-j, 0L));
                    sk3Var.q(yk3Var, arrayList, null, false, yk3Var.L2, yk3Var.M2, yk3Var.N2, null);
                    return;
                }
                return;
            case 4:
                x94 x94Var = (x94) obj4;
                ArrayList arrayList2 = (ArrayList) obj3;
                HashMap hashMap = (HashMap) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                TLRPC.TL_getFactCheck tL_getFactCheck = new TLRPC.TL_getFactCheck();
                int i = x94Var.a;
                tL_getFactCheck.peer = fg7.s1(i).j1(j);
                ArrayList arrayList4 = new ArrayList();
                int i2 = 0;
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    w94 w94Var = (w94) arrayList2.get(i3);
                    TLRPC.TL_factCheck tL_factCheck = (TLRPC.TL_factCheck) arrayList3.get(i3);
                    if (tL_factCheck == null) {
                        arrayList4.add(w94Var);
                        tL_getFactCheck.msg_id.add(Integer.valueOf(w94Var.a));
                    } else {
                        x94Var.d.remove(w94Var);
                        shc shcVar = (shc) hashMap.get(w94Var);
                        if (shcVar != null) {
                            shcVar.a(tL_factCheck);
                            i2++;
                        }
                    }
                }
                if (i2 > 0) {
                    nr7.f(i).k(226, new Object[0]);
                }
                if (!tL_getFactCheck.msg_id.isEmpty()) {
                    ConnectionsManager.getInstance(i).sendRequest(tL_getFactCheck, new mu0(x94Var, tL_getFactCheck, arrayList4, hashMap, (byte) 5));
                    return;
                }
                return;
            case 5:
                b05 b05Var = (b05) obj3;
                x01 x01Var = (x01) obj;
                x01Var.d();
                b05Var.f1(j, new wu0((n05) obj4, x01Var, (shc) obj2, b05Var, (byte) 11));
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
                        p31.b0(S).P(2131623982, gl.E2(gl.O2(ve6.M0(2131745294, null), -1, 2, new nw1(S, (byte) 4), null), true)).k(true);
                    }
                    zArr[0] = true;
                    yyVar.run();
                    return;
                } else if (S != null) {
                    p31.b0(S).I(2131624012, ve6.M0(2131754296, null), ve6.M0(2131754297, null)).j();
                    return;
                } else {
                    return;
                }
            case 7:
                PhotoViewer photoViewer = (PhotoViewer) obj4;
                String str3 = (String) obj2;
                sr6 sr6Var = (sr6) obj3;
                Bitmap bitmap = (Bitmap) obj;
                Drawable[] drawableArr = PhotoViewer.e9;
                if (bitmap == null) {
                    gl.d3(new ie8(photoViewer, (byte) 15));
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
                    gl.d3(new od7(photoViewer, sr6Var, this.b, str3, createBitmap, (byte) 12));
                    return;
                } catch (Exception e) {
                    ae4.g(e, true);
                    gl.d3(new ie8(photoViewer, (byte) 16));
                    return;
                }
            case 8:
                wza wzaVar = (wza) obj4;
                wzaVar.b2.setLoading(false);
                p76 p76Var = new p76(26, wzaVar.a, wzaVar.H0, wzaVar.getContext(), new cv0(wzaVar, (byte) 13));
                p76Var.m1((kh1) obj);
                p76Var.l1((TL_stories.TL_premium_boostsStatus) obj3, true);
                p76Var.n1(j);
                TLRPC.Chat M0 = ((fg7) obj2).M0(Long.valueOf(-j));
                if (M0 != null) {
                    p76Var.H2 = new dn0(wzaVar, M0);
                }
                p76Var.show();
                return;
            case 9:
                dbb dbbVar = (dbb) obj4;
                shc shcVar2 = (shc) obj3;
                fg7 fg7Var2 = (fg7) obj2;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                if (tL_premium_boostsStatus == null) {
                    shcVar2.a(Boolean.FALSE);
                    return;
                }
                lh1 G0 = fg7Var2.G0();
                long j2 = this.b;
                G0.b(j2, tL_premium_boostsStatus, new u9c(dbbVar, shcVar2, j2, tL_premium_boostsStatus, (byte) 10));
                shcVar2.a(Boolean.FALSE);
                return;
            default:
                dbb dbbVar2 = (dbb) obj4;
                shc shcVar3 = (shc) obj3;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = (TL_stories.TL_premium_boostsStatus) obj2;
                kh1 kh1Var = (kh1) obj;
                if (kh1Var == null) {
                    shcVar3.a(Boolean.FALSE);
                    return;
                }
                e Q = LaunchActivity.Q();
                if (dbbVar2.i(j)) {
                    nvaVar = new nva(dbbVar2, j, (byte) 3);
                }
                int i4 = p76.N2;
                if (Q != null && Q.getContext() != null) {
                    p76 p76Var2 = new p76(18, Q.getCurrentAccount(), Q.getResourceProvider(), Q.getContext(), Q);
                    p76Var2.m1(kh1Var);
                    p76Var2.l1(tL_premium_boostsStatus2, true);
                    p76Var2.n1(j);
                    p76Var2.H2 = nvaVar;
                    p76Var2.show();
                }
                shcVar3.a(Boolean.FALSE);
                return;
        }
    }

    public u9c(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
        this.e = obj3;
    }

    public u9c(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
    }

    public u9c(Object obj, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
        this.e = obj3;
    }
}
