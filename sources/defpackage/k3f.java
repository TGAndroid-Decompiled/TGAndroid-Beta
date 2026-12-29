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
public final class k3f implements ubf {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;
    public final Object e;

    public k3f(PhotoViewer photoViewer, String str, bw6 bw6Var, long j) {
        this.a = (byte) 7;
        this.c = photoViewer;
        this.e = str;
        this.d = bw6Var;
        this.b = j;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        String str = null;
        xy9 xy9Var = null;
        long j = this.b;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                x3f x3fVar = (x3f) obj4;
                dc7 dc7Var = (dc7) obj3;
                String str2 = (String) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                TLRPC.Message message = dc7Var.k;
                if (tL_textWithEntities != null) {
                    str = str2;
                }
                message.translatedSummaryLanguage = str;
                message.translatedSummaryText = tL_textWithEntities;
                if (tL_textWithEntities == null) {
                    message.summarizedOpen = false;
                }
                x3fVar.getMessagesStorage().e2(j, dc7Var.k);
                ex7.f(x3fVar.currentAccount).k(131, dc7Var, Boolean.TRUE);
                return;
            case 1:
                ((bb2) obj4).o0((ze) obj3, (ujd) obj2, this.b, (ki1) obj);
                return;
            case 2:
                ak3 ak3Var = (ak3) obj4;
                zj3 zj3Var = (zj3) obj2;
                ((ze) obj3).dismiss();
                if (((Boolean) obj).booleanValue()) {
                    rlb D = rlb.D(ak3Var.i0.getParentActivity(), ak3Var.f);
                    D.R = j;
                    ilb ilbVar = D.g1;
                    if (ilbVar != null) {
                        ilbVar.setDialogId(j);
                    }
                    D.Q = false;
                    D.R(nlb.c(zj3Var));
                    return;
                }
                return;
            case 3:
                e[] eVarArr = (e[]) obj2;
                Runnable runnable = (Runnable) obj;
                ((ze) obj3).dismiss();
                an3 an3Var = ((zl3) obj4).b;
                an3Var.getMessagesController().e3(Long.valueOf(j), null, 32);
                um3 um3Var = an3Var.H2;
                an3Var.removeSelfFromStack();
                if (eVarArr[1] != null) {
                    eVarArr[0].removeSelfFromStack();
                    eVarArr[1].finishFragment();
                } else {
                    eVarArr[0].finishFragment();
                }
                if (um3Var != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(bn7.a(-j, 0L));
                    um3Var.t(an3Var, arrayList, null, false, an3Var.O2, an3Var.P2, an3Var.Q2, null);
                    return;
                }
                return;
            case 4:
                jc4 jc4Var = (jc4) obj4;
                ArrayList arrayList2 = (ArrayList) obj3;
                HashMap hashMap = (HashMap) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                ?? tLMethod = new TLMethod();
                tLMethod.msg_id = new ArrayList<>();
                int i = jc4Var.a;
                tLMethod.peer = mk7.w1(i).n1(j);
                ArrayList arrayList4 = new ArrayList();
                int i2 = 0;
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    ic4 ic4Var = (ic4) arrayList2.get(i3);
                    x2c x2cVar = (x2c) arrayList3.get(i3);
                    if (x2cVar == null) {
                        arrayList4.add(ic4Var);
                        tLMethod.msg_id.add(Integer.valueOf(ic4Var.a));
                    } else {
                        jc4Var.d.remove(ic4Var);
                        ubf ubfVar = (ubf) hashMap.get(ic4Var);
                        if (ubfVar != null) {
                            ubfVar.a(x2cVar);
                            i2++;
                        }
                    }
                }
                if (i2 > 0) {
                    ex7.f(i).k(231, new Object[0]);
                }
                if (!tLMethod.msg_id.isEmpty()) {
                    ConnectionsManager.getInstance(i).sendRequest(tLMethod, new rv0(jc4Var, (Object) tLMethod, arrayList4, hashMap, (byte) 5));
                    return;
                }
                return;
            case 5:
                k45 k45Var = (k45) obj3;
                e21 e21Var = (e21) obj;
                e21Var.d();
                k45Var.j1(j, new bw0((x45) obj4, e21Var, (ubf) obj2, k45Var, (byte) 11));
                return;
            case 6:
                mk7 mk7Var = (mk7) obj4;
                boolean[] zArr = (boolean[]) obj3;
                m00 m00Var = (m00) obj2;
                e T = LaunchActivity.T();
                if (((Boolean) obj).booleanValue()) {
                    mk7Var.T4.add(Long.valueOf(j));
                    mk7Var.X4(true);
                    if (T != null) {
                        v41.b0(T).P(2131623982, nm.I2(nm.S2(fj6.M0(2131745097, null), -1, 2, new xh0(T, (byte) 5), null), true)).k(true);
                    }
                    zArr[0] = true;
                    m00Var.run();
                    return;
                } else if (T != null) {
                    v41.b0(T).I(2131624012, fj6.M0(2131754296, null), fj6.M0(2131754297, null)).j();
                    return;
                } else {
                    return;
                }
            case 7:
                PhotoViewer photoViewer = (PhotoViewer) obj4;
                String str3 = (String) obj2;
                bw6 bw6Var = (bw6) obj3;
                Bitmap bitmap = (Bitmap) obj;
                Drawable[] drawableArr = PhotoViewer.m9;
                if (bitmap == null) {
                    nm.h3(new zj8(photoViewer, (byte) 18));
                    return;
                }
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(new File(str3));
                    bitmap.compress(Bitmap.CompressFormat.JPEG, 90, fileOutputStream);
                    fileOutputStream.close();
                    Bitmap createBitmap = Bitmap.createBitmap(nm.M(26.0f), nm.M(26.0f), Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(createBitmap);
                    Paint paint = new Paint(3);
                    canvas.translate(createBitmap.getWidth() / 2.0f, createBitmap.getHeight() / 2.0f);
                    float max = Math.max(createBitmap.getWidth() / bitmap.getWidth(), createBitmap.getHeight() / bitmap.getHeight());
                    canvas.scale(max, max);
                    canvas.drawBitmap(bitmap, (-bitmap.getWidth()) / 2.0f, (-bitmap.getHeight()) / 2.0f, paint);
                    nm.h3(new sh7(photoViewer, bw6Var, this.b, str3, createBitmap, (byte) 12));
                    return;
                } catch (Exception e) {
                    ug4.g(e, true);
                    nm.h3(new zj8(photoViewer, (byte) 19));
                    return;
                }
            case 8:
                v4b v4bVar = (v4b) obj4;
                v4bVar.e2.setLoading(false);
                kb6 kb6Var = new kb6(26, v4bVar.a, v4bVar.K0, v4bVar.getContext(), new hw0(v4bVar, (byte) 14));
                kb6Var.n1((ki1) obj);
                kb6Var.m1((ujd) obj3, true);
                kb6Var.o1(j);
                bxb O0 = ((mk7) obj2).O0(Long.valueOf(-j));
                if (O0 != null) {
                    kb6Var.K2 = new ro0(v4bVar, O0);
                }
                kb6Var.show();
                return;
            case 9:
                xfb xfbVar = (xfb) obj4;
                ubf ubfVar2 = (ubf) obj3;
                mk7 mk7Var2 = (mk7) obj2;
                ujd ujdVar = (ujd) obj;
                if (ujdVar == null) {
                    ubfVar2.a(Boolean.FALSE);
                    return;
                }
                li1 I0 = mk7Var2.I0();
                long j2 = this.b;
                I0.b(j2, ujdVar, new k3f(xfbVar, ubfVar2, j2, ujdVar, (byte) 10));
                ubfVar2.a(Boolean.FALSE);
                return;
            default:
                xfb xfbVar2 = (xfb) obj4;
                ubf ubfVar3 = (ubf) obj3;
                ujd ujdVar2 = (ujd) obj2;
                ki1 ki1Var = (ki1) obj;
                if (ki1Var == null) {
                    ubfVar3.a(Boolean.FALSE);
                    return;
                }
                e R = LaunchActivity.R();
                if (xfbVar2.i(j)) {
                    xy9Var = new xy9(xfbVar2, j, (byte) 7);
                }
                int i4 = kb6.Q2;
                if (R != null && R.getContext() != null) {
                    kb6 kb6Var2 = new kb6(18, R.getCurrentAccount(), R.getResourceProvider(), R.getContext(), R);
                    kb6Var2.n1(ki1Var);
                    kb6Var2.m1(ujdVar2, true);
                    kb6Var2.o1(j);
                    kb6Var2.K2 = xy9Var;
                    kb6Var2.show();
                }
                ubfVar3.a(Boolean.FALSE);
                return;
        }
    }

    public k3f(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
        this.e = obj3;
    }

    public k3f(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
    }

    public k3f(Object obj, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
        this.e = obj3;
    }
}
