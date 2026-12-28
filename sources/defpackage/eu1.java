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
public final class eu1 implements lm1 {
    public final ku1 a;

    public eu1(ku1 ku1Var) {
        this.a = ku1Var;
    }

    @Override
    public final e B() {
        return this.a.U;
    }

    @Override
    public final void B0(ob2 ob2Var, TLRPC.Document document, TLRPC.VideoSize videoSize) {
        int intValue;
        at1 at1Var = this.a.U.gb;
        FrameLayout frameLayout = at1Var.K;
        HashMap hashMap = at1Var.f;
        Random random = at1Var.h;
        ArrayList arrayList = at1Var.J;
        if (arrayList.size() <= 12 && ob2Var.getPhotoImage().D()) {
            float f = ob2Var.getPhotoImage().R0;
            float f2 = ob2Var.getPhotoImage().Q0;
            if (f > 0.0f && f2 > 0.0f) {
                int i = 0;
                int i2 = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    if (((qz3) arrayList.get(i3)).p == ob2Var.getMessageObject().j1()) {
                        i++;
                        if (((qz3) arrayList.get(i3)).r.x() == null || ((qz3) arrayList.get(i3)).r.x().u()) {
                            return;
                        }
                    }
                    if (((qz3) arrayList.get(i3)).q != null && document != null && ((qz3) arrayList.get(i3)).q.id == document.id) {
                        i2++;
                    }
                }
                if (i < 4) {
                    qz3 qz3Var = new qz3();
                    qz3Var.h = true;
                    if (!qz3Var.i) {
                        qz3Var.f = ((random.nextInt() % 101) / 100.0f) * (f2 / 4.0f);
                        qz3Var.g = ((random.nextInt() % 101) / 100.0f) * (f / 4.0f);
                    }
                    qz3Var.p = ob2Var.getMessageObject().j1();
                    qz3Var.m = true;
                    ImageReceiver imageReceiver = qz3Var.r;
                    imageReceiver.x0 = true;
                    int f3 = rz3.f();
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
                        imageReceiver.y1 = emb.k(sb, qz3Var.p, "_");
                    }
                    qz3Var.q = document;
                    qz3Var.r.b0(yt5.d(videoSize, document), rh4.o(f3, f3, "_"), null, "tgs", at1Var.c, 1);
                    imageReceiver.k0(Integer.MAX_VALUE);
                    imageReceiver.L(0);
                    if (imageReceiver.x() != null) {
                        if (qz3Var.h) {
                            imageReceiver.x().J(0, false, true);
                        }
                        imageReceiver.x().start();
                    }
                    arrayList.add(qz3Var);
                    if (at1Var.n) {
                        imageReceiver.H();
                        imageReceiver.n0(frameLayout);
                    }
                    frameLayout.invalidate();
                }
            }
        }
    }

    @Override
    public final void D(om1 om1Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
        this.a.U.v6(om1Var, reactionCount, z, f, f2);
    }

    @Override
    public final void J0(om1 om1Var, TLRPC.TL_premiumGiftOption tL_premiumGiftOption, String str) {
        int i;
        yv1 yv1Var = this.a.U;
        if (str == null) {
            i = ((e) yv1Var).currentAccount;
            xt8 xt8Var = new xt8(yv1Var, i, yv1Var.i(), new o35(tL_premiumGiftOption), null, yv1Var.Na);
            xt8Var.D2 = false;
            xt8Var.W1 = om1Var.getMessageObject().a4();
            yv1Var.showDialog(xt8Var);
            return;
        }
        c(om1Var);
        d21 d21Var = yv1Var.Kc;
        ku8 ku8Var = ku8.M2;
        p15.V0(LaunchActivity.R(), str, d21Var);
    }

    @Override
    public final boolean K0(om1 om1Var, float f, float f2) {
        boolean z;
        yv1 yv1Var = this.a.U;
        z = ((e) yv1Var).inPreviewMode;
        if (z) {
            return false;
        }
        return yv1Var.f6(om1Var, false, false, f, f2, true, true, false);
    }

    @Override
    public final void M(om1 om1Var, int i) {
        ll7 ll7Var = new ll7(this, om1Var, i, (byte) 13);
        yv1 yv1Var = this.a.U;
        if (yv1Var.H0.R) {
            yv1Var.Xb(false, true, true);
            nm.i3(ll7Var, 80L);
            return;
        }
        ll7Var.run();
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

    public final void c(om1 om1Var) {
        bu1 bu1Var;
        yv1 yv1Var = this.a.U;
        d21 d21Var = yv1Var.Kc;
        if (d21Var != null) {
            d21Var.a(true);
        }
        if (om1Var.getMessageObject() == null) {
            bu1Var = null;
        } else {
            bu1Var = new bu1(this, om1Var);
        }
        yv1Var.Kc = bu1Var;
    }

    @Override
    public final void g0(om1 om1Var) {
        yv1 yv1Var = this.a.U;
        xa7 messageObject = om1Var.getMessageObject();
        if (messageObject != null && messageObject.D == 22 && !om1Var.getMessageObject().b4() && om1Var.getMessageObject().l5() && om1Var.getMessageObject().f3()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, yv1Var.getResourceProvider(), yv1Var.getParentActivity());
            String M0 = ki6.M0(2131745848, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            zeVar.X = ki6.M0(2131745849, null);
            alertDialog$Builder.j(ki6.M0(2131745885, null), new ld1(this, (byte) 13));
            alertDialog$Builder.g(ki6.M0(2131752532, null), null);
            yv1Var.showDialog(zeVar);
            TextView textView = (TextView) zeVar.d(-1);
            if (textView != null) {
                cke.X(textView, aje.k7, yv1Var.getResourceProvider());
            }
        }
    }

    @Override
    public final boolean j() {
        return false;
    }

    @Override
    public final void k(om1 om1Var) {
        fs1 fs1Var;
        yv1 yv1Var = this.a.U;
        xa7 messageObject = om1Var.getMessageObject();
        if (messageObject == null) {
            return;
        }
        messageObject.M1 = true;
        cs1 cs1Var = yv1Var.E0;
        if (cs1Var != null && (fs1Var = yv1Var.G0) != null && fs1Var.y < 0) {
            int childCount = cs1Var.getChildCount() - 1;
            while (true) {
                if (childCount < 0) {
                    break;
                }
                View childAt = yv1Var.E0.getChildAt(childCount);
                yv1Var.E0.getClass();
                if (RecyclerView.U(childAt) >= 0 && hwg.d(childAt)) {
                    yv1Var.r7(childAt);
                    break;
                }
                childCount--;
            }
        }
        yv1Var.sd(messageObject, false);
    }

    @Override
    public final void m(om1 om1Var, String str) {
        c(om1Var);
        yv1 yv1Var = this.a.U;
        p15.V0(yv1Var, str, yv1Var.Kc);
    }

    @Override
    public final void o(om1 om1Var, int i, int i2) {
        ir1 ir1Var = new ir1(this, om1Var, i, i2, (byte) 1);
        yv1 yv1Var = this.a.U;
        if (yv1Var.H0.R) {
            yv1Var.Xb(false, true, true);
            nm.i3(ir1Var, 80L);
            return;
        }
        ir1Var.run();
    }

    @Override
    public final void q(om1 om1Var) {
        TLRPC.VideoSize videoSize;
        TLRPC.VideoSize videoSize2;
        File L;
        boolean z;
        int i;
        t1d t1dVar;
        s1d s1dVar;
        String str;
        xa7 messageObject = om1Var.getMessageObject();
        PhotoViewer s0 = PhotoViewer.s0();
        yv1 yv1Var = this.a.U;
        s0.U1(null, yv1Var, yv1Var.Na);
        boolean z2 = false;
        TLRPC.PhotoSize y = og4.y(messageObject.p0, 640, false, null, false);
        if (om1Var.getMessageObject().D == 24) {
            qkb orCreateStoryViewer = yv1Var.getOrCreateStoryViewer();
            cs1 cs1Var = yv1Var.E0;
            orCreateStoryViewer.getClass();
            xa7 messageObject2 = om1Var.getMessageObject();
            if (yv1Var.getParentActivity() != null && messageObject2.D == 24) {
                TLRPC.MessageMedia messageMedia = messageObject2.k.media;
                TL_stories.StoryItem storyItem = messageMedia.storyItem;
                storyItem.dialogId = fj3.n(messageMedia.peer);
                storyItem.messageId = messageObject2.j1();
                orCreateStoryViewer.J(yv1Var.getParentActivity(), messageObject2.k.media.storyItem, leb.a(cs1Var));
            }
        } else if (om1Var.getMessageObject().D == 22) {
            i = ((e) yv1Var).currentAccount;
            gj7 w1 = gj7.w1(i);
            if (om1Var.i0() && messageObject.j1() < 0 && (str = w1.O2) != null && TextUtils.equals(messageObject.k.action.wallpaper.uploadingImage, str)) {
                vie vieVar = w1.P2;
                if (vieVar != null) {
                    if (vieVar.s != null) {
                        for (int i2 = 0; i2 < w1.P2.s.size(); i2++) {
                            ConnectionsManager.getInstance(w1.currentAccount).cancelRequest(((Integer) w1.P2.s.get(i2)).intValue(), true);
                        }
                    }
                    og4.I(w1.currentAccount).b(w1.O2, false);
                    long j = w1.P2.n;
                    int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                    if (i3 != 0) {
                        if (i3 >= 0) {
                            rzc c2 = w1.c2(j);
                            if (c2 != null) {
                                c2.wallpaper = w1.P2.t;
                                yv7.f(w1.currentAccount).k(70, Long.valueOf(w1.P2.n), c2);
                            }
                        } else {
                            vub P0 = w1.P0(-j);
                            if (P0 != null) {
                                P0.wallpaper = w1.P2.t;
                                yv7 f = yv7.f(w1.currentAccount);
                                Boolean bool = Boolean.FALSE;
                                f.k(33, P0, 0, bool, bool);
                            }
                        }
                    }
                    w1.P2 = null;
                    w1.O2 = null;
                }
                yv1Var.mb(messageObject);
            } else if (om1Var.U()) {
                ibc ibcVar = messageObject.k.action;
                if (ibcVar instanceof ydc) {
                    s1d s1dVar2 = ((ydc) ibcVar).wallpaper;
                    if (!s1dVar2.pattern && s1dVar2.document != null) {
                        s1dVar = s1dVar2;
                    } else {
                        String str2 = s1dVar2.slug;
                        t1d t1dVar2 = s1dVar2.settings;
                        qtf qtfVar = new qtf(str2, t1dVar2.background_color, t1dVar2.second_background_color, t1dVar2.third_background_color, t1dVar2.fourth_background_color, nm.u1(t1dVar2.rotation, false), t1dVar.intensity / 100.0f, s1dVar2.settings.motion);
                        s1dVar = qtfVar;
                        if (s1dVar2 instanceof w1d) {
                            qtfVar.g = (w1d) s1dVar2;
                            s1dVar = qtfVar;
                        }
                    }
                    boolean o = aje.I.o();
                    cle cleVar = new cle(s1dVar, yv1Var, o);
                    t1d t1dVar3 = s1dVar2.settings;
                    if (t1dVar3 != null) {
                        boolean z3 = t1dVar3.blur;
                        boolean z4 = t1dVar3.motion;
                        cleVar.K1 = z3;
                        cleVar.J1 = z4;
                        cleVar.s1 = t1dVar3.intensity / 100.0f;
                    }
                    cleVar.v0 = messageObject;
                    cleVar.p1(xa7.E0(messageObject.k));
                    cleVar.a.a = yv1Var.Na;
                    cleVar.u1 = new e51(yv1Var, o);
                    yv1Var.presentFragment(cleVar);
                }
            } else {
                yv1Var.oc();
            }
        } else {
            ArrayList<TLRPC.VideoSize> arrayList = messageObject.k.action.photo.video_sizes;
            if (arrayList != null && !arrayList.isEmpty()) {
                videoSize = og4.z(1000, messageObject.k.action.photo.video_sizes);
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
            if (om1Var.getMessageObject().D == 21 && !messageObject.b4()) {
                if (!messageObject.q) {
                    if (videoSize2 != null) {
                        ou5 ou5Var = new ou5(0, true, true);
                        ou5Var.a = yv1Var;
                        ou5Var.d();
                        ou5Var.c.s1.Q0(null, videoSize2, 0L);
                        ou5Var.b = new ip1(yv1Var, new TLRPC.FileLocation[1], new TLRPC.FileLocation[1], yv1Var.getUserConfig().e(), (byte) 6);
                        return;
                    }
                    ArrayList arrayList3 = new ArrayList();
                    yt5.j(videoSize, messageObject.k.action.photo);
                    og4 fileLoader = yv1Var.getFileLoader();
                    if (videoSize == null) {
                        TLRPC.Photo photo = messageObject.k.action.photo;
                        fileLoader.getClass();
                        L = og4.L(photo);
                    } else {
                        fileLoader.getClass();
                        L = og4.L(videoSize);
                    }
                    File file = new File(og4.B(4), L.getName());
                    if (!L.exists()) {
                        if (file.exists()) {
                            L = file;
                        } else {
                            return;
                        }
                    }
                    uu6 uu6Var = new uu6(0, L.getAbsolutePath(), 0, false, 0, 0);
                    uu6Var.a = yv1Var.e0.getFieldText();
                    if (videoSize != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    uu6Var.b = z;
                    arrayList3.add(uu6Var);
                    PhotoViewer.s0().p1(arrayList3, 0, 1, false, new du1(this, messageObject, uu6Var), null);
                    if (uu6Var.b) {
                        PhotoViewer.s0().Y1(ki6.M0(2131743821, null));
                    } else {
                        PhotoViewer.s0().Y1(ki6.M0(2131743824, null));
                    }
                    mu5 mu5Var = new mu5(1, yv1Var.getUserConfig().f());
                    if (videoSize != null) {
                        z2 = true;
                    }
                    mu5Var.e = z2;
                    mu5Var.b = yv1Var.getMessagesController().b2(Long.valueOf(yv1Var.q6));
                    PhotoViewer.s0().H1(mu5Var);
                }
            } else if (videoSize != null) {
                PhotoViewer.s0().l1(videoSize.location, yt5.j(videoSize, messageObject.k.action.photo), yv1Var.pb);
                if (om1Var.getMessageObject().D == 21) {
                    PhotoViewer.s0().Y1(ki6.M0(2131743821, null));
                }
            } else if (y != null) {
                PhotoViewer.s0().l1(y.location, yt5.i(y, messageObject.k.action.photo), yv1Var.pb);
                if (om1Var.getMessageObject().D == 21) {
                    PhotoViewer.s0().Y1(ki6.M0(2131743824, null));
                }
            } else {
                PhotoViewer.s0().m1(messageObject, null, 0L, 0L, 0L, yv1Var.pb);
            }
        }
    }

    @Override
    public final void u0(om1 om1Var) {
        yv1 yv1Var = this.a.U;
        if (yv1Var.E0 != null && yv1Var.H0 != null) {
            ViewParent parent = om1Var.getParent();
            cs1 cs1Var = yv1Var.E0;
            if (parent == cs1Var) {
                cs1Var.getClass();
                int U = RecyclerView.U(om1Var);
                if (U != -1) {
                    yv1Var.H0.g(U);
                }
            }
        }
    }

    @Override
    public final void z0(om1 om1Var) {
        yv1 yv1Var = this.a.U;
        xa7 messageObject = om1Var.getMessageObject();
        if (messageObject == null || yv1Var.k2 == null) {
            return;
        }
        if (pe2.p0(yv1Var.e)) {
            yv1Var.k2.k(xa7.z1(messageObject.k), true);
        } else {
            yv1Var.k2.k(messageObject.g2(), true);
        }
    }

    @Override
    public final void W(xzb xzbVar) {
    }
}
