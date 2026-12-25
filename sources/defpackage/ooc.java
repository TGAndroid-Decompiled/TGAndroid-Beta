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
import org.telegram.tlgen.TLMethod_messages_getFactCheck;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
public final class ooc implements cxc {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;
    public final Object e;

    public ooc(PhotoViewer photoViewer, String str, l17 l17Var, long j) {
        this.a = (byte) 7;
        this.c = photoViewer;
        this.e = str;
        this.d = l17Var;
        this.b = j;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        String str = null;
        t5a t5aVar = null;
        long j = this.b;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                yoc yocVar = (yoc) obj4;
                qh7 qh7Var = (qh7) obj3;
                String str2 = (String) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                TLRPC.Message message = qh7Var.k;
                if (tL_textWithEntities != null) {
                    str = str2;
                }
                message.translatedSummaryLanguage = str;
                message.translatedSummaryText = tL_textWithEntities;
                if (tL_textWithEntities == null) {
                    message.summarizedOpen = false;
                }
                yocVar.getMessagesStorage().c2(j, qh7Var.k);
                v28.f(yocVar.currentAccount).k(131, qh7Var, Boolean.TRUE);
                return;
            case 1:
                ((id2) obj4).n0((ef) obj3, (TL_stories.TL_premium_boostsStatus) obj2, this.b, (yj1) obj);
                return;
            case 2:
                cn3 cn3Var = (cn3) obj4;
                bn3 bn3Var = (bn3) obj2;
                ((ef) obj3).dismiss();
                if (((Boolean) obj).booleanValue()) {
                    uub D = uub.D(cn3Var.i0.getParentActivity(), cn3Var.f);
                    D.R = j;
                    kub kubVar = D.g1;
                    if (kubVar != null) {
                        kubVar.setDialogId(j);
                    }
                    D.Q = false;
                    D.R(pub.c(bn3Var));
                    return;
                }
                return;
            case 3:
                e[] eVarArr = (e[]) obj2;
                Runnable runnable = (Runnable) obj;
                ((ef) obj3).dismiss();
                eq3 eq3Var = ((bp3) obj4).b;
                eq3Var.getMessagesController().g3(Long.valueOf(j), null, 32);
                yp3 yp3Var = eq3Var.H2;
                eq3Var.removeSelfFromStack();
                if (eVarArr[1] != null) {
                    eVarArr[0].removeSelfFromStack();
                    eVarArr[1].finishFragment();
                } else {
                    eVarArr[0].finishFragment();
                }
                if (yp3Var != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(ps7.a(-j, 0L));
                    yp3Var.t(eq3Var, arrayList, null, false, eq3Var.O2, eq3Var.P2, eq3Var.Q2, null);
                    return;
                }
                return;
            case 4:
                dg4 dg4Var = (dg4) obj4;
                ArrayList arrayList2 = (ArrayList) obj3;
                HashMap hashMap = (HashMap) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                TLMethod_messages_getFactCheck tLMethod_messages_getFactCheck = new TLMethod_messages_getFactCheck();
                int i = dg4Var.a;
                tLMethod_messages_getFactCheck.peer = cq7.w1(i).n1(j);
                ArrayList arrayList4 = new ArrayList();
                int i2 = 0;
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    cg4 cg4Var = (cg4) arrayList2.get(i3);
                    TLRPC.TL_factCheck tL_factCheck = (TLRPC.TL_factCheck) arrayList3.get(i3);
                    if (tL_factCheck == null) {
                        arrayList4.add(cg4Var);
                        tLMethod_messages_getFactCheck.msg_id.add(Integer.valueOf(cg4Var.a));
                    } else {
                        dg4Var.d.remove(cg4Var);
                        cxc cxcVar = (cxc) hashMap.get(cg4Var);
                        if (cxcVar != null) {
                            cxcVar.a(tL_factCheck);
                            i2++;
                        }
                    }
                }
                if (i2 > 0) {
                    v28.f(i).k(231, new Object[0]);
                }
                if (!tLMethod_messages_getFactCheck.msg_id.isEmpty()) {
                    ConnectionsManager.getInstance(i).sendRequest(tLMethod_messages_getFactCheck, new vw0(dg4Var, tLMethod_messages_getFactCheck, arrayList4, hashMap, (byte) 5));
                    return;
                }
                return;
            case 5:
                o85 o85Var = (o85) obj3;
                j31 j31Var = (j31) obj;
                j31Var.d();
                o85Var.j1(j, new fx0((b95) obj4, j31Var, (cxc) obj2, o85Var, (byte) 11));
                return;
            case 6:
                cq7 cq7Var = (cq7) obj4;
                boolean[] zArr = (boolean[]) obj3;
                d10 d10Var = (d10) obj2;
                e T = LaunchActivity.T();
                if (((Boolean) obj).booleanValue()) {
                    cq7Var.T4.add(Long.valueOf(j));
                    cq7Var.Y4(true);
                    if (T != null) {
                        b61.b0(T).P(2131623982, cn.H2(cn.R2(uo6.M0(2131745130, null), -1, 2, new ti0(T, (byte) 5), null), true)).k(true);
                    }
                    zArr[0] = true;
                    d10Var.run();
                    return;
                } else if (T != null) {
                    b61.b0(T).I(2131624012, uo6.M0(2131754296, null), uo6.M0(2131754297, null)).j();
                    return;
                } else {
                    return;
                }
            case 7:
                PhotoViewer photoViewer = (PhotoViewer) obj4;
                String str3 = (String) obj2;
                l17 l17Var = (l17) obj3;
                Bitmap bitmap = (Bitmap) obj;
                Drawable[] drawableArr = PhotoViewer.i9;
                if (bitmap == null) {
                    cn.g3(new vp8(photoViewer, (byte) 15));
                    return;
                }
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(new File(str3));
                    bitmap.compress(Bitmap.CompressFormat.JPEG, 90, fileOutputStream);
                    fileOutputStream.close();
                    Bitmap createBitmap = Bitmap.createBitmap(cn.M(26.0f), cn.M(26.0f), Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(createBitmap);
                    Paint paint = new Paint(3);
                    canvas.translate(createBitmap.getWidth() / 2.0f, createBitmap.getHeight() / 2.0f);
                    float max = Math.max(createBitmap.getWidth() / bitmap.getWidth(), createBitmap.getHeight() / bitmap.getHeight());
                    canvas.scale(max, max);
                    canvas.drawBitmap(bitmap, (-bitmap.getWidth()) / 2.0f, (-bitmap.getHeight()) / 2.0f, paint);
                    cn.g3(new dn7(photoViewer, l17Var, this.b, str3, createBitmap, (byte) 12));
                    return;
                } catch (Exception e) {
                    rk4.g(e, true);
                    cn.g3(new vp8(photoViewer, (byte) 16));
                    return;
                }
            case 8:
                ndb ndbVar = (ndb) obj4;
                ndbVar.e2.setLoading(false);
                ph6 ph6Var = new ph6(26, ndbVar.a, ndbVar.K0, ndbVar.getContext(), new lx0(ndbVar, (byte) 14));
                ph6Var.n1((yj1) obj);
                ph6Var.m1((TL_stories.TL_premium_boostsStatus) obj3, true);
                ph6Var.o1(j);
                TLRPC.Chat O0 = ((cq7) obj2).O0(Long.valueOf(-j));
                if (O0 != null) {
                    ph6Var.K2 = new qp0(ndbVar, O0);
                }
                ph6Var.show();
                return;
            case 9:
                uob uobVar = (uob) obj4;
                cxc cxcVar2 = (cxc) obj3;
                cq7 cq7Var2 = (cq7) obj2;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                if (tL_premium_boostsStatus == null) {
                    cxcVar2.a(Boolean.FALSE);
                    return;
                }
                zj1 I0 = cq7Var2.I0();
                long j2 = this.b;
                I0.b(j2, tL_premium_boostsStatus, new ooc(uobVar, cxcVar2, j2, tL_premium_boostsStatus, (byte) 10));
                cxcVar2.a(Boolean.FALSE);
                return;
            default:
                uob uobVar2 = (uob) obj4;
                cxc cxcVar3 = (cxc) obj3;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = (TL_stories.TL_premium_boostsStatus) obj2;
                yj1 yj1Var = (yj1) obj;
                if (yj1Var == null) {
                    cxcVar3.a(Boolean.FALSE);
                    return;
                }
                e R = LaunchActivity.R();
                if (uobVar2.i(j)) {
                    t5aVar = new t5a(uobVar2, j, (byte) 7);
                }
                int i4 = ph6.Q2;
                if (R != null && R.getContext() != null) {
                    ph6 ph6Var2 = new ph6(18, R.getCurrentAccount(), R.getResourceProvider(), R.getContext(), R);
                    ph6Var2.n1(yj1Var);
                    ph6Var2.m1(tL_premium_boostsStatus2, true);
                    ph6Var2.o1(j);
                    ph6Var2.K2 = t5aVar;
                    ph6Var2.show();
                }
                cxcVar3.a(Boolean.FALSE);
                return;
        }
    }

    public ooc(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
        this.e = obj3;
    }

    public ooc(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
    }

    public ooc(Object obj, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
        this.e = obj3;
    }
}
