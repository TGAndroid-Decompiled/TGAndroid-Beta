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
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
public final class fu1 implements mm1 {
    public final lu1 a;

    public fu1(lu1 lu1Var) {
        this.a = lu1Var;
    }

    @Override
    public final void A0(pm1 pm1Var) {
        yv1 yv1Var = this.a.U;
        dc7 messageObject = pm1Var.getMessageObject();
        if (messageObject == null || yv1Var.k2 == null) {
            return;
        }
        if (qe2.p0(yv1Var.e)) {
            yv1Var.k2.k(dc7.z1(messageObject.k), true);
        } else {
            yv1Var.k2.k(messageObject.g2(), true);
        }
    }

    @Override
    public final e B() {
        return this.a.U;
    }

    @Override
    public final void D(pm1 pm1Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
        this.a.U.v6(pm1Var, reactionCount, z, f, f2);
    }

    @Override
    public final void E0(pb2 pb2Var, TLRPC.Document document, TLRPC.VideoSize videoSize) {
        int intValue;
        ct1 ct1Var = this.a.U.gb;
        FrameLayout frameLayout = ct1Var.K;
        HashMap hashMap = ct1Var.f;
        Random random = ct1Var.h;
        ArrayList arrayList = ct1Var.J;
        if (arrayList.size() <= 12 && pb2Var.getPhotoImage().D()) {
            float f = pb2Var.getPhotoImage().R0;
            float f2 = pb2Var.getPhotoImage().Q0;
            if (f > 0.0f && f2 > 0.0f) {
                int i = 0;
                int i2 = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    if (((rz3) arrayList.get(i3)).p == pb2Var.getMessageObject().j1()) {
                        i++;
                        if (((rz3) arrayList.get(i3)).r.x() == null || ((rz3) arrayList.get(i3)).r.x().u()) {
                            return;
                        }
                    }
                    if (((rz3) arrayList.get(i3)).q != null && document != null && ((rz3) arrayList.get(i3)).q.id == document.id) {
                        i2++;
                    }
                }
                if (i < 4) {
                    rz3 rz3Var = new rz3();
                    rz3Var.h = true;
                    if (!rz3Var.i) {
                        rz3Var.f = ((random.nextInt() % 101) / 100.0f) * (f2 / 4.0f);
                        rz3Var.g = ((random.nextInt() % 101) / 100.0f) * (f / 4.0f);
                    }
                    rz3Var.p = pb2Var.getMessageObject().j1();
                    rz3Var.m = true;
                    ImageReceiver imageReceiver = rz3Var.r;
                    imageReceiver.x0 = true;
                    int f3 = sz3.f();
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
                        imageReceiver.y1 = mob.k(sb, rz3Var.p, "_");
                    }
                    rz3Var.q = document;
                    rz3Var.r.b0(au5.d(videoSize, document), sh4.o(f3, f3, "_"), null, "tgs", ct1Var.c, 1);
                    imageReceiver.k0(Integer.MAX_VALUE);
                    imageReceiver.L(0);
                    if (imageReceiver.x() != null) {
                        if (rz3Var.h) {
                            imageReceiver.x().J(0, false, true);
                        }
                        imageReceiver.x().start();
                    }
                    arrayList.add(rz3Var);
                    if (ct1Var.n) {
                        imageReceiver.H();
                        imageReceiver.n0(frameLayout);
                    }
                    frameLayout.invalidate();
                }
            }
        }
    }

    @Override
    public final void K0(pm1 pm1Var, TLRPC.TL_premiumGiftOption tL_premiumGiftOption, String str) {
        int i;
        yv1 yv1Var = this.a.U;
        if (str == null) {
            i = ((e) yv1Var).currentAccount;
            pv8 pv8Var = new pv8(yv1Var, i, yv1Var.i(), new p35(tL_premiumGiftOption), null, yv1Var.Na);
            pv8Var.D2 = false;
            pv8Var.W1 = pm1Var.getMessageObject().b4();
            yv1Var.showDialog(pv8Var);
            return;
        }
        c(pm1Var);
        e21 e21Var = yv1Var.Kc;
        dw8 dw8Var = dw8.M2;
        q15.V0(LaunchActivity.R(), str, e21Var);
    }

    @Override
    public final boolean L0(pm1 pm1Var, float f, float f2) {
        boolean z;
        yv1 yv1Var = this.a.U;
        z = ((e) yv1Var).inPreviewMode;
        if (z) {
            return false;
        }
        return yv1Var.f6(pm1Var, false, false, f, f2, true, true, false);
    }

    @Override
    public final void M(pm1 pm1Var, int i) {
        qm7 qm7Var = new qm7(this, pm1Var, i, (byte) 13);
        yv1 yv1Var = this.a.U;
        if (yv1Var.H0.R) {
            yv1Var.Xb(false, true, true);
            nm.i3(qm7Var, 80L);
            return;
        }
        qm7Var.run();
    }

    @Override
    public final void V(long j) {
        yv1 yv1Var = this.a.U;
        int i = yv1.Yd;
        yv1Var.Pa(j);
    }

    @Override
    public final long a() {
        return 0L;
    }

    @Override
    public final long b() {
        return this.a.U.b();
    }

    public final void c(pm1 pm1Var) {
        fv1 fv1Var;
        yv1 yv1Var = this.a.U;
        e21 e21Var = yv1Var.Kc;
        if (e21Var != null) {
            e21Var.a(true);
        }
        if (pm1Var.getMessageObject() == null) {
            fv1Var = null;
        } else {
            fv1Var = new fv1(this, pm1Var, (byte) 7);
        }
        yv1Var.Kc = fv1Var;
    }

    @Override
    public final void i0(pm1 pm1Var) {
        yv1 yv1Var = this.a.U;
        dc7 messageObject = pm1Var.getMessageObject();
        if (messageObject != null && messageObject.D == 22 && !pm1Var.getMessageObject().c4() && pm1Var.getMessageObject().m5() && pm1Var.getMessageObject().g3()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, yv1Var.getResourceProvider(), yv1Var.getParentActivity());
            String M0 = fj6.M0(2131745815, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            zeVar.X = fj6.M0(2131745816, null);
            alertDialog$Builder.j(fj6.M0(2131745852, null), new md1(this, (byte) 13));
            alertDialog$Builder.g(fj6.M0(2131752532, null), null);
            yv1Var.showDialog(zeVar);
            TextView textView = (TextView) zeVar.d(-1);
            if (textView != null) {
                ane.X(textView, yle.k7, yv1Var.getResourceProvider());
            }
        }
    }

    @Override
    public final boolean j() {
        return false;
    }

    @Override
    public final void k(pm1 pm1Var) {
        hs1 hs1Var;
        yv1 yv1Var = this.a.U;
        dc7 messageObject = pm1Var.getMessageObject();
        if (messageObject == null) {
            return;
        }
        messageObject.M1 = true;
        es1 es1Var = yv1Var.E0;
        if (es1Var != null && (hs1Var = yv1Var.G0) != null && hs1Var.y < 0) {
            int childCount = es1Var.getChildCount() - 1;
            while (true) {
                if (childCount < 0) {
                    break;
                }
                View childAt = yv1Var.E0.getChildAt(childCount);
                yv1Var.E0.getClass();
                if (RecyclerView.U(childAt) >= 0 && vzg.d(childAt)) {
                    yv1Var.r7(childAt);
                    break;
                }
                childCount--;
            }
        }
        yv1Var.ud(messageObject, false);
    }

    @Override
    public final void m(pm1 pm1Var, String str) {
        c(pm1Var);
        yv1 yv1Var = this.a.U;
        q15.V0(yv1Var, str, yv1Var.Kc);
    }

    @Override
    public final void o(pm1 pm1Var, int i, int i2) {
        kr1 kr1Var = new kr1(this, pm1Var, i, i2, (byte) 1);
        yv1 yv1Var = this.a.U;
        if (yv1Var.H0.R) {
            yv1Var.Xb(false, true, true);
            nm.i3(kr1Var, 80L);
            return;
        }
        kr1Var.run();
    }

    @Override
    public final void q(pm1 pm1Var) {
        TLRPC.VideoSize videoSize;
        TLRPC.VideoSize videoSize2;
        File L;
        boolean z;
        int i;
        n4d n4dVar;
        m4d m4dVar;
        String str;
        dc7 messageObject = pm1Var.getMessageObject();
        PhotoViewer s0 = PhotoViewer.s0();
        yv1 yv1Var = this.a.U;
        s0.U1(null, yv1Var, yv1Var.Na);
        boolean z2 = false;
        TLRPC.PhotoSize y = pg4.y(messageObject.p0, 640, false, null, false);
        if (pm1Var.getMessageObject().D == 24) {
            lmb orCreateStoryViewer = yv1Var.getOrCreateStoryViewer();
            es1 es1Var = yv1Var.E0;
            orCreateStoryViewer.getClass();
            dc7 messageObject2 = pm1Var.getMessageObject();
            if (yv1Var.getParentActivity() != null && messageObject2.D == 24) {
                TLRPC.MessageMedia messageMedia = messageObject2.k.media;
                TL_stories.StoryItem storyItem = messageMedia.storyItem;
                storyItem.dialogId = gj3.n(messageMedia.peer);
                storyItem.messageId = messageObject2.j1();
                orCreateStoryViewer.J(yv1Var.getParentActivity(), messageObject2.k.media.storyItem, fgb.a(es1Var));
            }
        } else if (pm1Var.getMessageObject().D == 22) {
            i = ((e) yv1Var).currentAccount;
            mk7 w1 = mk7.w1(i);
            if (pm1Var.i0() && messageObject.j1() < 0 && (str = w1.O2) != null && TextUtils.equals(messageObject.k.action.wallpaper.uploadingImage, str)) {
                tle tleVar = w1.P2;
                if (tleVar != null) {
                    if (tleVar.s != null) {
                        for (int i2 = 0; i2 < w1.P2.s.size(); i2++) {
                            ConnectionsManager.getInstance(w1.currentAccount).cancelRequest(((Integer) w1.P2.s.get(i2)).intValue(), true);
                        }
                    }
                    pg4.I(w1.currentAccount).b(w1.O2, false);
                    long j = w1.P2.n;
                    int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                    if (i3 != 0) {
                        if (i3 >= 0) {
                            l2d c2 = w1.c2(j);
                            if (c2 != null) {
                                c2.wallpaper = w1.P2.t;
                                ex7.f(w1.currentAccount).k(70, Long.valueOf(w1.P2.n), c2);
                            }
                        } else {
                            dxb P0 = w1.P0(-j);
                            if (P0 != null) {
                                P0.wallpaper = w1.P2.t;
                                ex7 f = ex7.f(w1.currentAccount);
                                Boolean bool = Boolean.FALSE;
                                f.k(33, P0, 0, bool, bool);
                            }
                        }
                    }
                    w1.P2 = null;
                    w1.O2 = null;
                }
                yv1Var.mb(messageObject);
            } else if (pm1Var.U()) {
                aec aecVar = messageObject.k.action;
                if (aecVar instanceof qgc) {
                    m4d m4dVar2 = ((qgc) aecVar).wallpaper;
                    if (!m4dVar2.pattern && m4dVar2.document != null) {
                        m4dVar = m4dVar2;
                    } else {
                        String str2 = m4dVar2.slug;
                        n4d n4dVar2 = m4dVar2.settings;
                        mxf mxfVar = new mxf(str2, n4dVar2.background_color, n4dVar2.second_background_color, n4dVar2.third_background_color, n4dVar2.fourth_background_color, nm.u1(n4dVar2.rotation, false), n4dVar.intensity / 100.0f, m4dVar2.settings.motion);
                        m4dVar = mxfVar;
                        if (m4dVar2 instanceof q4d) {
                            mxfVar.g = (q4d) m4dVar2;
                            m4dVar = mxfVar;
                        }
                    }
                    boolean o = yle.I.o();
                    boe boeVar = new boe(m4dVar, yv1Var, o);
                    n4d n4dVar3 = m4dVar2.settings;
                    if (n4dVar3 != null) {
                        boeVar.q1(n4dVar3.blur, n4dVar3.motion, n4dVar3.intensity / 100.0f);
                    }
                    boeVar.v0 = messageObject;
                    boeVar.p1(dc7.E0(messageObject.k));
                    boeVar.a.a = yv1Var.Na;
                    boeVar.u1 = new f51(yv1Var, o);
                    yv1Var.presentFragment(boeVar);
                }
            } else {
                yv1Var.qc();
            }
        } else {
            ArrayList<TLRPC.VideoSize> arrayList = messageObject.k.action.photo.video_sizes;
            if (arrayList != null && !arrayList.isEmpty()) {
                videoSize = pg4.z(1000, messageObject.k.action.photo.video_sizes);
                ArrayList<TLRPC.VideoSize> arrayList2 = messageObject.k.action.photo.video_sizes;
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    if ((arrayList2.get(i4) instanceof TLRPC.TL_videoSizeEmojiMarkup) || (arrayList2.get(i4) instanceof TLRPC.TL_videoSizeStickerMarkup)) {
                        videoSize2 = arrayList2.get(i4);
                        break;
                    }
                }
                videoSize2 = null;
            } else {
                videoSize = null;
                videoSize2 = null;
            }
            if (pm1Var.getMessageObject().D == 21 && !messageObject.c4()) {
                if (!messageObject.q) {
                    if (videoSize2 != null) {
                        qu5 qu5Var = new qu5(0, true, true);
                        qu5Var.a = yv1Var;
                        qu5Var.d();
                        qu5Var.c.s1.Q0(null, videoSize2, 0L);
                        qu5Var.b = new fp1(yv1Var, new TLRPC.FileLocation[1], new TLRPC.FileLocation[1], yv1Var.getUserConfig().e(), (byte) 6);
                        return;
                    }
                    ArrayList arrayList3 = new ArrayList();
                    au5.j(videoSize, messageObject.k.action.photo);
                    pg4 fileLoader = yv1Var.getFileLoader();
                    if (videoSize == null) {
                        TLRPC.Photo photo = messageObject.k.action.photo;
                        fileLoader.getClass();
                        L = pg4.L(photo);
                    } else {
                        fileLoader.getClass();
                        L = pg4.L(videoSize);
                    }
                    File file = new File(pg4.B(4), L.getName());
                    if (!L.exists()) {
                        if (file.exists()) {
                            L = file;
                        } else {
                            return;
                        }
                    }
                    bw6 bw6Var = new bw6(0, L.getAbsolutePath(), 0, false, 0, 0);
                    bw6Var.a = yv1Var.e0.getFieldText();
                    if (videoSize != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    bw6Var.b = z;
                    arrayList3.add(bw6Var);
                    PhotoViewer.s0().p1(arrayList3, 0, 1, false, new eu1(this, messageObject, bw6Var), null);
                    if (bw6Var.b) {
                        PhotoViewer.s0().Y1(fj6.M0(2131743787, null));
                    } else {
                        PhotoViewer.s0().Y1(fj6.M0(2131743790, null));
                    }
                    ou5 ou5Var = new ou5(1, yv1Var.getUserConfig().f());
                    if (videoSize != null) {
                        z2 = true;
                    }
                    ou5Var.e = z2;
                    ou5Var.b = yv1Var.getMessagesController().b2(Long.valueOf(yv1Var.q6));
                    PhotoViewer.s0().H1(ou5Var);
                }
            } else if (videoSize != null) {
                PhotoViewer.s0().l1(videoSize.location, au5.j(videoSize, messageObject.k.action.photo), yv1Var.pb);
                if (pm1Var.getMessageObject().D == 21) {
                    PhotoViewer.s0().Y1(fj6.M0(2131743787, null));
                }
            } else if (y != null) {
                PhotoViewer.s0().l1(y.location, au5.i(y, messageObject.k.action.photo), yv1Var.pb);
                if (pm1Var.getMessageObject().D == 21) {
                    PhotoViewer.s0().Y1(fj6.M0(2131743790, null));
                }
            } else {
                PhotoViewer.s0().m1(messageObject, null, 0L, 0L, 0L, yv1Var.pb);
            }
        }
    }

    @Override
    public final void t0(pm1 pm1Var) {
        yv1 yv1Var = this.a.U;
        if (yv1Var.E0 != null && yv1Var.H0 != null) {
            ViewParent parent = pm1Var.getParent();
            es1 es1Var = yv1Var.E0;
            if (parent == es1Var) {
                es1Var.getClass();
                int U = RecyclerView.U(pm1Var);
                if (U != -1) {
                    yv1Var.H0.g(U);
                }
            }
        }
    }

    @Override
    public final void Z(o2c o2cVar) {
    }
}
