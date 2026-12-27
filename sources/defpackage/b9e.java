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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
public final class b9e implements qhe {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;
    public final Object e;

    public b9e(PhotoViewer photoViewer, String str, t17 t17Var, long j) {
        this.a = (byte) 7;
        this.c = photoViewer;
        this.e = str;
        this.d = t17Var;
        this.b = j;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        String str = null;
        l6a l6aVar = null;
        long j = this.b;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                l9e l9eVar = (l9e) obj4;
                vh7 vh7Var = (vh7) obj3;
                String str2 = (String) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                TLRPC.Message message = vh7Var.k;
                if (tL_textWithEntities != null) {
                    str = str2;
                }
                message.translatedSummaryLanguage = str;
                message.translatedSummaryText = tL_textWithEntities;
                if (tL_textWithEntities == null) {
                    message.summarizedOpen = false;
                }
                l9eVar.getMessagesStorage().d2(j, vh7Var.k);
                e38.f(l9eVar.currentAccount).k(131, vh7Var, Boolean.TRUE);
                return;
            case 1:
                ((cd2) obj4).o0((df) obj3, (opc) obj2, this.b, (uj1) obj);
                return;
            case 2:
                xm3 xm3Var = (xm3) obj4;
                wm3 wm3Var = (wm3) obj2;
                ((df) obj3).dismiss();
                if (((Boolean) obj).booleanValue()) {
                    lvb D = lvb.D(xm3Var.i0.getParentActivity(), xm3Var.f);
                    D.R = j;
                    cvb cvbVar = D.g1;
                    if (cvbVar != null) {
                        cvbVar.setDialogId(j);
                    }
                    D.Q = false;
                    D.R(hvb.c(wm3Var));
                    return;
                }
                return;
            case 3:
                e[] eVarArr = (e[]) obj2;
                Runnable runnable = (Runnable) obj;
                ((df) obj3).dismiss();
                zp3 zp3Var = ((wo3) obj4).b;
                zp3Var.getMessagesController().g3(Long.valueOf(j), null, 32);
                tp3 tp3Var = zp3Var.H2;
                zp3Var.removeSelfFromStack();
                if (eVarArr[1] != null) {
                    eVarArr[0].removeSelfFromStack();
                    eVarArr[1].finishFragment();
                } else {
                    eVarArr[0].finishFragment();
                }
                if (tp3Var != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(zs7.a(-j, 0L));
                    tp3Var.s(zp3Var, arrayList, null, false, zp3Var.O2, zp3Var.P2, zp3Var.Q2, null);
                    return;
                }
                return;
            case 4:
                yf4 yf4Var = (yf4) obj4;
                ArrayList arrayList2 = (ArrayList) obj3;
                HashMap hashMap = (HashMap) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                ?? tLMethod = new TLMethod();
                tLMethod.msg_id = new ArrayList<>();
                int i = yf4Var.a;
                tLMethod.peer = kq7.w1(i).n1(j);
                ArrayList arrayList4 = new ArrayList();
                int i2 = 0;
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    xf4 xf4Var = (xf4) arrayList2.get(i3);
                    c3c c3cVar = (c3c) arrayList3.get(i3);
                    if (c3cVar == null) {
                        arrayList4.add(xf4Var);
                        tLMethod.msg_id.add(Integer.valueOf(xf4Var.a));
                    } else {
                        yf4Var.d.remove(xf4Var);
                        qhe qheVar = (qhe) hashMap.get(xf4Var);
                        if (qheVar != null) {
                            qheVar.a(c3cVar);
                            i2++;
                        }
                    }
                }
                if (i2 > 0) {
                    e38.f(i).k(231, new Object[0]);
                }
                if (!tLMethod.msg_id.isEmpty()) {
                    ConnectionsManager.getInstance(i).sendRequest(tLMethod, new rw0(yf4Var, (Object) tLMethod, arrayList4, hashMap, (byte) 5));
                    return;
                }
                return;
            case 5:
                l85 l85Var = (l85) obj3;
                f31 f31Var = (f31) obj;
                f31Var.d();
                l85Var.j1(j, new bx0((x85) obj4, f31Var, (qhe) obj2, l85Var, (byte) 11));
                return;
            case 6:
                kq7 kq7Var = (kq7) obj4;
                boolean[] zArr = (boolean[]) obj3;
                b10 b10Var = (b10) obj2;
                e T = LaunchActivity.T();
                if (((Boolean) obj).booleanValue()) {
                    kq7Var.T4.add(Long.valueOf(j));
                    kq7Var.Z4(true);
                    if (T != null) {
                        x51.b0(T).P(2131623982, an.I2(an.S2(qo6.M0(2131745130, null), -1, 2, new qi0(T, (byte) 5), null), true)).k(true);
                    }
                    zArr[0] = true;
                    b10Var.run();
                    return;
                } else if (T != null) {
                    x51.b0(T).I(2131624012, qo6.M0(2131754296, null), qo6.M0(2131754297, null)).j();
                    return;
                } else {
                    return;
                }
            case 7:
                PhotoViewer photoViewer = (PhotoViewer) obj4;
                String str3 = (String) obj2;
                t17 t17Var = (t17) obj3;
                Bitmap bitmap = (Bitmap) obj;
                Drawable[] drawableArr = PhotoViewer.i9;
                if (bitmap == null) {
                    an.h3(new qq8(photoViewer, (byte) 15));
                    return;
                }
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(new File(str3));
                    bitmap.compress(Bitmap.CompressFormat.JPEG, 90, fileOutputStream);
                    fileOutputStream.close();
                    Bitmap createBitmap = Bitmap.createBitmap(an.M(26.0f), an.M(26.0f), Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(createBitmap);
                    Paint paint = new Paint(3);
                    canvas.translate(createBitmap.getWidth() / 2.0f, createBitmap.getHeight() / 2.0f);
                    float max = Math.max(createBitmap.getWidth() / bitmap.getWidth(), createBitmap.getHeight() / bitmap.getHeight());
                    canvas.scale(max, max);
                    canvas.drawBitmap(bitmap, (-bitmap.getWidth()) / 2.0f, (-bitmap.getHeight()) / 2.0f, paint);
                    an.h3(new un7(photoViewer, t17Var, this.b, str3, createBitmap, (byte) 12));
                    return;
                } catch (Exception e) {
                    mk4.g(e, true);
                    an.h3(new qq8(photoViewer, (byte) 16));
                    return;
                }
            case 8:
                geb gebVar = (geb) obj4;
                gebVar.e2.setLoading(false);
                kh6 kh6Var = new kh6(26, gebVar.a, gebVar.K0, gebVar.getContext(), new hx0(gebVar, (byte) 14));
                kh6Var.n1((uj1) obj);
                kh6Var.m1((opc) obj3, true);
                kh6Var.o1(j);
                TLRPC.Chat O0 = ((kq7) obj2).O0(Long.valueOf(-j));
                if (O0 != null) {
                    kh6Var.K2 = new np0(gebVar, O0);
                }
                kh6Var.show();
                return;
            case 9:
                npb npbVar = (npb) obj4;
                qhe qheVar2 = (qhe) obj3;
                kq7 kq7Var2 = (kq7) obj2;
                opc opcVar = (opc) obj;
                if (opcVar == null) {
                    qheVar2.a(Boolean.FALSE);
                    return;
                }
                vj1 I0 = kq7Var2.I0();
                long j2 = this.b;
                I0.b(j2, opcVar, new b9e(npbVar, qheVar2, j2, opcVar, (byte) 10));
                qheVar2.a(Boolean.FALSE);
                return;
            default:
                npb npbVar2 = (npb) obj4;
                qhe qheVar3 = (qhe) obj3;
                opc opcVar2 = (opc) obj2;
                uj1 uj1Var = (uj1) obj;
                if (uj1Var == null) {
                    qheVar3.a(Boolean.FALSE);
                    return;
                }
                e R = LaunchActivity.R();
                if (npbVar2.i(j)) {
                    l6aVar = new l6a(npbVar2, j, (byte) 7);
                }
                int i4 = kh6.Q2;
                if (R != null && R.getContext() != null) {
                    kh6 kh6Var2 = new kh6(18, R.getCurrentAccount(), R.getResourceProvider(), R.getContext(), R);
                    kh6Var2.n1(uj1Var);
                    kh6Var2.m1(opcVar2, true);
                    kh6Var2.o1(j);
                    kh6Var2.K2 = l6aVar;
                    kh6Var2.show();
                }
                qheVar3.a(Boolean.FALSE);
                return;
        }
    }

    public b9e(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
        this.e = obj3;
    }

    public b9e(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
    }

    public b9e(Object obj, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
        this.e = obj3;
    }
}
