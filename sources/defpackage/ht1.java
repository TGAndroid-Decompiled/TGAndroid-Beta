package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Random;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
public final class ht1 implements tl1 {
    public final nt1 a;

    public ht1(nt1 nt1Var) {
        this.a = nt1Var;
    }

    @Override
    public final void F(ha2 ha2Var, TLRPC.Document document, dbd dbdVar) {
        int intValue;
        fs1 fs1Var = this.a.U.gb;
        FrameLayout frameLayout = fs1Var.K;
        HashMap hashMap = fs1Var.f;
        Random random = fs1Var.h;
        ArrayList arrayList = fs1Var.J;
        if (arrayList.size() <= 12 && ha2Var.getPhotoImage().D()) {
            float f = ha2Var.getPhotoImage().R0;
            float f2 = ha2Var.getPhotoImage().Q0;
            if (f > 0.0f && f2 > 0.0f) {
                int i = 0;
                int i2 = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    if (((ay3) arrayList.get(i3)).p == ha2Var.getMessageObject().j1()) {
                        i++;
                        if (((ay3) arrayList.get(i3)).r.x() == null || ((ay3) arrayList.get(i3)).r.x().u()) {
                            return;
                        }
                    }
                    if (((ay3) arrayList.get(i3)).q != null && document != null && ((ay3) arrayList.get(i3)).q.id == document.id) {
                        i2++;
                    }
                }
                if (i < 4) {
                    ay3 ay3Var = new ay3();
                    ay3Var.h = true;
                    if (!ay3Var.i) {
                        ay3Var.f = ((random.nextInt() % 101) / 100.0f) * (f2 / 4.0f);
                        ay3Var.g = ((random.nextInt() % 101) / 100.0f) * (f / 4.0f);
                    }
                    ay3Var.p = ha2Var.getMessageObject().j1();
                    ay3Var.m = true;
                    ImageReceiver imageReceiver = ay3Var.r;
                    imageReceiver.x0 = true;
                    int f3 = by3.f();
                    if (i2 > 0) {
                        Integer num = (Integer) hashMap.get(Long.valueOf(document.id));
                        if (num == null) {
                            intValue = 0;
                        } else {
                            intValue = num.intValue();
                        }
                        hashMap.put(Long.valueOf(document.id), Integer.valueOf((intValue + 1) % 4));
                        StringBuilder sb = new StringBuilder();
                        sb.append(intValue);
                        sb.append("_");
                        imageReceiver.y1 = loa.l(sb, ay3Var.p, "_");
                    }
                    ay3Var.q = document;
                    ay3Var.r.b0(tq5.b(dbdVar, document), of4.p(f3, f3, "_"), null, "tgs", fs1Var.c, 1);
                    imageReceiver.k0(Integer.MAX_VALUE);
                    imageReceiver.L(0);
                    if (imageReceiver.x() != null) {
                        if (ay3Var.h) {
                            imageReceiver.x().J(0, false, true);
                        }
                        imageReceiver.x().start();
                    }
                    arrayList.add(ay3Var);
                    if (fs1Var.n) {
                        imageReceiver.H();
                        imageReceiver.n0(frameLayout);
                    }
                    frameLayout.invalidate();
                }
            }
        }
    }

    @Override
    public final e I() {
        return this.a.U;
    }

    @Override
    public final void J0(wl1 wl1Var) {
        wu1 wu1Var = this.a.U;
        z77 messageObject = wl1Var.getMessageObject();
        if (messageObject == null || wu1Var.k2 == null) {
            return;
        }
        if (gd2.p0(wu1Var.e)) {
            wu1Var.k2.k(z77.z1(messageObject.k), true);
        } else {
            wu1Var.k2.k(messageObject.g2(), true);
        }
    }

    @Override
    public final void O0(wl1 wl1Var, TLRPC.TL_premiumGiftOption tL_premiumGiftOption, String str) {
        int i;
        wu1 wu1Var = this.a.U;
        if (str == null) {
            i = ((e) wu1Var).currentAccount;
            sq8 sq8Var = new sq8(wu1Var, i, wu1Var.h(), new y05(tL_premiumGiftOption), null, wu1Var.Na);
            sq8Var.D2 = false;
            sq8Var.W1 = wl1Var.getMessageObject().b4();
            wu1Var.showDialog(sq8Var);
            return;
        }
        c(wl1Var);
        t11 t11Var = wu1Var.Kc;
        er8 er8Var = er8.M2;
        az4.V0(LaunchActivity.R(), str, t11Var);
    }

    @Override
    public final void Q(wl1 wl1Var, int i) {
        rg7 rg7Var = new rg7(this, wl1Var, i, (byte) 13);
        wu1 wu1Var = this.a.U;
        if (wu1Var.H0.R) {
            wu1Var.Xb(false, true, true);
            pm.i3(rg7Var, 80L);
            return;
        }
        rg7Var.run();
    }

    @Override
    public final boolean T0(wl1 wl1Var, float f, float f2) {
        boolean z;
        wu1 wu1Var = this.a.U;
        z = ((e) wu1Var).inPreviewMode;
        if (z) {
            return false;
        }
        return wu1Var.f6(wl1Var, false, false, f, f2, true, true, false);
    }

    @Override
    public final long a() {
        return 0L;
    }

    @Override
    public final long b() {
        return this.a.U.b();
    }

    public final void c(wl1 wl1Var) {
        eu1 eu1Var;
        wu1 wu1Var = this.a.U;
        t11 t11Var = wu1Var.Kc;
        if (t11Var != null) {
            t11Var.a(true);
        }
        if (wl1Var.getMessageObject() == null) {
            eu1Var = null;
        } else {
            eu1Var = new eu1(this, wl1Var, (byte) 7);
        }
        wu1Var.Kc = eu1Var;
    }

    @Override
    public final void g0(long j) {
        wu1 wu1Var = this.a.U;
        int i = wu1.Yd;
        wu1Var.Pa(j);
    }

    @Override
    public final boolean i() {
        return false;
    }

    @Override
    public final void k(wl1 wl1Var) {
        mr1 mr1Var;
        wu1 wu1Var = this.a.U;
        z77 messageObject = wl1Var.getMessageObject();
        if (messageObject == null) {
            return;
        }
        messageObject.M1 = true;
        jr1 jr1Var = wu1Var.E0;
        if (jr1Var != null && (mr1Var = wu1Var.G0) != null && mr1Var.y < 0) {
            int childCount = jr1Var.getChildCount() - 1;
            while (true) {
                if (childCount < 0) {
                    break;
                }
                View childAt = wu1Var.E0.getChildAt(childCount);
                wu1Var.E0.getClass();
                if (RecyclerView.U(childAt) >= 0 && mmh.d(childAt)) {
                    wu1Var.r7(childAt);
                    break;
                }
                childCount--;
            }
        }
        wu1Var.ud(messageObject, false);
    }

    @Override
    public final void l(wl1 wl1Var, String str) {
        c(wl1Var);
        wu1 wu1Var = this.a.U;
        az4.V0(wu1Var, str, wu1Var.Kc);
    }

    @Override
    public final void n(wl1 wl1Var, int i, int i2) {
        rq1 rq1Var = new rq1(this, wl1Var, i, i2, (byte) 1);
        wu1 wu1Var = this.a.U;
        if (wu1Var.H0.R) {
            wu1Var.Xb(false, true, true);
            pm.i3(rq1Var, 80L);
            return;
        }
        rq1Var.run();
    }

    @Override
    public final void o0(wl1 wl1Var) {
        wu1 wu1Var = this.a.U;
        z77 messageObject = wl1Var.getMessageObject();
        if (messageObject != null && messageObject.D == 22 && !wl1Var.getMessageObject().c4() && wl1Var.getMessageObject().m5() && wl1Var.getMessageObject().g3()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wu1Var.getResourceProvider(), wu1Var.getParentActivity());
            String M0 = rf6.M0(2131745815, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            bfVar.X = rf6.M0(2131745816, null);
            alertDialog$Builder.j(rf6.M0(2131745852, null), new xc1(this, (byte) 13));
            alertDialog$Builder.g(rf6.M0(2131752532, null), null);
            wu1Var.showDialog(bfVar);
            TextView textView = (TextView) bfVar.d(-1);
            if (textView != null) {
                bwe.X(textView, ave.k7, wu1Var.getResourceProvider());
            }
        }
    }

    @Override
    public final void p(wl1 wl1Var) {
        dbd dbdVar;
        dbd dbdVar2;
        File L;
        boolean z;
        int i;
        jbd jbdVar;
        ibd ibdVar;
        String str;
        z77 messageObject = wl1Var.getMessageObject();
        PhotoViewer q0 = PhotoViewer.q0();
        wu1 wu1Var = this.a.U;
        q0.U1(null, wu1Var, wu1Var.Na);
        boolean z2 = false;
        TLRPC.PhotoSize y = le4.y(messageObject.p0, 640, false, null, false);
        if (wl1Var.getMessageObject().D == 24) {
            efb orCreateStoryViewer = wu1Var.getOrCreateStoryViewer();
            jr1 jr1Var = wu1Var.E0;
            orCreateStoryViewer.getClass();
            z77 messageObject2 = wl1Var.getMessageObject();
            if (wu1Var.getParentActivity() != null && messageObject2.D == 24) {
                mfc mfcVar = messageObject2.k.media;
                e0d e0dVar = mfcVar.storyItem;
                e0dVar.dialogId = nth.n(mfcVar.peer);
                e0dVar.messageId = messageObject2.j1();
                orCreateStoryViewer.J(wu1Var.getParentActivity(), messageObject2.k.media.storyItem, b9b.a(jr1Var));
            }
        } else if (wl1Var.getMessageObject().D == 22) {
            i = ((e) wu1Var).currentAccount;
            gg7 w1 = gg7.w1(i);
            if (wl1Var.g0() && messageObject.j1() < 0 && (str = w1.O2) != null && TextUtils.equals(messageObject.k.action.wallpaper.uploadingImage, str)) {
                vue vueVar = w1.P2;
                if (vueVar != null) {
                    if (vueVar.s != null) {
                        for (int i2 = 0; i2 < w1.P2.s.size(); i2++) {
                            ConnectionsManager.getInstance(w1.currentAccount).cancelRequest(((Integer) w1.P2.s.get(i2)).intValue(), true);
                        }
                    }
                    le4.I(w1.currentAccount).b(w1.O2, false);
                    long j = w1.P2.n;
                    int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                    if (i3 != 0) {
                        if (i3 >= 0) {
                            t8d c2 = w1.c2(j);
                            if (c2 != null) {
                                c2.wallpaper = w1.P2.t;
                                ws7.f(w1.currentAccount).k(70, Long.valueOf(w1.P2.n), c2);
                            }
                        } else {
                            lqb P0 = w1.P0(-j);
                            if (P0 != null) {
                                P0.wallpaper = w1.P2.t;
                                ws7 f = ws7.f(w1.currentAccount);
                                Boolean bool = Boolean.FALSE;
                                f.k(33, P0, 0, bool, bool);
                            }
                        }
                    }
                    w1.P2 = null;
                    w1.O2 = null;
                }
                wu1Var.mb(messageObject);
            } else if (wl1Var.R()) {
                gac gacVar = messageObject.k.action;
                if (gacVar instanceof cdc) {
                    ibd ibdVar2 = ((cdc) gacVar).wallpaper;
                    if (!ibdVar2.pattern && ibdVar2.document != null) {
                        ibdVar = ibdVar2;
                    } else {
                        String str2 = ibdVar2.slug;
                        jbd jbdVar2 = ibdVar2.settings;
                        g5g g5gVar = new g5g(str2, jbdVar2.background_color, jbdVar2.second_background_color, jbdVar2.third_background_color, jbdVar2.fourth_background_color, pm.u1(jbdVar2.rotation, false), jbdVar.intensity / 100.0f, ibdVar2.settings.motion);
                        ibdVar = g5gVar;
                        if (ibdVar2 instanceof mbd) {
                            g5gVar.g = (mbd) ibdVar2;
                            ibdVar = g5gVar;
                        }
                    }
                    boolean o = ave.I.o();
                    bxe bxeVar = new bxe(ibdVar, wu1Var, o);
                    jbd jbdVar3 = ibdVar2.settings;
                    if (jbdVar3 != null) {
                        bxeVar.q1(jbdVar3.blur, jbdVar3.motion, jbdVar3.intensity / 100.0f);
                    }
                    bxeVar.v0 = messageObject;
                    bxeVar.p1(z77.E0(messageObject.k));
                    bxeVar.a.a = wu1Var.Na;
                    bxeVar.u1 = new t41(wu1Var, o);
                    wu1Var.presentFragment(bxeVar);
                }
            } else {
                wu1Var.qc();
            }
        } else {
            ArrayList<dbd> arrayList = messageObject.k.action.photo.video_sizes;
            if (arrayList != null && !arrayList.isEmpty()) {
                dbdVar = le4.z(1000, messageObject.k.action.photo.video_sizes);
                ArrayList<dbd> arrayList2 = messageObject.k.action.photo.video_sizes;
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    if ((arrayList2.get(i4) instanceof fbd) || (arrayList2.get(i4) instanceof gbd)) {
                        dbdVar2 = arrayList2.get(i4);
                        break;
                    }
                }
                dbdVar2 = null;
            } else {
                dbdVar = null;
                dbdVar2 = null;
            }
            if (wl1Var.getMessageObject().D == 21 && !messageObject.c4()) {
                if (!messageObject.q) {
                    if (dbdVar2 != null) {
                        hr5 hr5Var = new hr5(0, true, true);
                        hr5Var.a = wu1Var;
                        hr5Var.d();
                        hr5Var.c.s1.Q0(null, dbdVar2, 0L);
                        hr5Var.b = new bo1(wu1Var, new TLRPC.FileLocation[1], new TLRPC.FileLocation[1], wu1Var.getUserConfig().e(), (byte) 6);
                        return;
                    }
                    ArrayList arrayList3 = new ArrayList();
                    tq5.h(dbdVar, messageObject.k.action.photo);
                    le4 fileLoader = wu1Var.getFileLoader();
                    if (dbdVar == null) {
                        TLRPC.Photo photo = messageObject.k.action.photo;
                        fileLoader.getClass();
                        L = le4.L(photo);
                    } else {
                        fileLoader.getClass();
                        L = le4.L(dbdVar);
                    }
                    File file = new File(le4.B(4), L.getName());
                    if (!L.exists()) {
                        if (file.exists()) {
                            L = file;
                        } else {
                            return;
                        }
                    }
                    ds6 ds6Var = new ds6(0, L.getAbsolutePath(), 0, false, 0, 0);
                    ds6Var.a = wu1Var.e0.getFieldText();
                    if (dbdVar != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ds6Var.b = z;
                    arrayList3.add(ds6Var);
                    PhotoViewer.q0().p1(arrayList3, 0, 1, false, new gt1(this, messageObject, ds6Var), null);
                    if (ds6Var.b) {
                        PhotoViewer.q0().Y1(rf6.M0(2131743785, null));
                    } else {
                        PhotoViewer.q0().Y1(rf6.M0(2131743788, null));
                    }
                    fr5 fr5Var = new fr5(1, wu1Var.getUserConfig().f());
                    if (dbdVar != null) {
                        z2 = true;
                    }
                    fr5Var.e = z2;
                    fr5Var.b = wu1Var.getMessagesController().b2(Long.valueOf(wu1Var.q6));
                    PhotoViewer.q0().H1(fr5Var);
                }
            } else if (dbdVar != null) {
                PhotoViewer.q0().l1(dbdVar.location, tq5.h(dbdVar, messageObject.k.action.photo), wu1Var.pb);
                if (wl1Var.getMessageObject().D == 21) {
                    PhotoViewer.q0().Y1(rf6.M0(2131743785, null));
                }
            } else if (y != null) {
                PhotoViewer.q0().l1(y.location, tq5.j(y, messageObject.k.action.photo), wu1Var.pb);
                if (wl1Var.getMessageObject().D == 21) {
                    PhotoViewer.q0().Y1(rf6.M0(2131743788, null));
                }
            } else {
                PhotoViewer.q0().m1(messageObject, null, 0L, 0L, 0L, wu1Var.pb);
            }
        }
    }

    @Override
    public final void y(wl1 wl1Var, rqc rqcVar, boolean z, float f, float f2) {
        this.a.U.v6(wl1Var, rqcVar, z, f, f2);
    }

    @Override
    public final void z0(wl1 wl1Var) {
        wu1 wu1Var = this.a.U;
        if (wu1Var.E0 != null && wu1Var.H0 != null) {
            ViewParent parent = wl1Var.getParent();
            jr1 jr1Var = wu1Var.E0;
            if (parent == jr1Var) {
                jr1Var.getClass();
                int U = RecyclerView.U(wl1Var);
                if (U != -1) {
                    wu1Var.H0.g(U);
                }
            }
        }
    }

    @Override
    public final void h0(kxb kxbVar) {
    }
}
