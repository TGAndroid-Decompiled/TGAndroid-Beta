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
public final class tv1 implements wn1 {
    public final zv1 a;

    public tv1(zv1 zv1Var) {
        this.a = zv1Var;
    }

    @Override
    public final void A0(rd2 rd2Var, TLRPC.Document document, TLRPC.VideoSize videoSize) {
        int intValue;
        ou1 ou1Var = this.a.U.gb;
        FrameLayout frameLayout = ou1Var.K;
        HashMap hashMap = ou1Var.f;
        Random random = ou1Var.h;
        ArrayList arrayList = ou1Var.J;
        if (arrayList.size() <= 12 && rd2Var.getPhotoImage().D()) {
            float f = rd2Var.getPhotoImage().R0;
            float f2 = rd2Var.getPhotoImage().Q0;
            if (f > 0.0f && f2 > 0.0f) {
                int i = 0;
                int i2 = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    if (((s24) arrayList.get(i3)).p == rd2Var.getMessageObject().i1()) {
                        i++;
                        if (((s24) arrayList.get(i3)).r.x() == null || ((s24) arrayList.get(i3)).r.x().u()) {
                            return;
                        }
                    }
                    if (((s24) arrayList.get(i3)).q != null && document != null && ((s24) arrayList.get(i3)).q.id == document.id) {
                        i2++;
                    }
                }
                if (i < 4) {
                    s24 s24Var = new s24();
                    s24Var.h = true;
                    if (!s24Var.i) {
                        s24Var.f = ((random.nextInt() % 101) / 100.0f) * (f2 / 4.0f);
                        s24Var.g = ((random.nextInt() % 101) / 100.0f) * (f / 4.0f);
                    }
                    s24Var.p = rd2Var.getMessageObject().i1();
                    s24Var.m = true;
                    ImageReceiver imageReceiver = s24Var.r;
                    imageReceiver.x0 = true;
                    int f3 = t24.f();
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
                        imageReceiver.y1 = ayb.j(sb, s24Var.p, "_");
                    }
                    s24Var.q = document;
                    s24Var.r.c0(oz5.d(videoSize, document), kl4.o(f3, f3, "_"), null, "tgs", ou1Var.c, 1);
                    imageReceiver.l0(Integer.MAX_VALUE);
                    imageReceiver.L(0);
                    if (imageReceiver.x() != null) {
                        if (s24Var.h) {
                            imageReceiver.x().J(0, false, true);
                        }
                        imageReceiver.x().start();
                    }
                    arrayList.add(s24Var);
                    if (ou1Var.n) {
                        imageReceiver.H();
                        imageReceiver.o0(frameLayout);
                    }
                    frameLayout.invalidate();
                }
            }
        }
    }

    @Override
    public final void D(zn1 zn1Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
        this.a.U.v6(zn1Var, reactionCount, z, f, f2);
    }

    @Override
    public final void G(zn1 zn1Var, int i) {
        ps7 ps7Var = new ps7(this, zn1Var, i, (byte) 13);
        rx1 rx1Var = this.a.U;
        if (rx1Var.H0.R) {
            rx1Var.Xb(false, true, true);
            an.i3(ps7Var, 80L);
            return;
        }
        ps7Var.run();
    }

    @Override
    public final void X0(zn1 zn1Var, TLRPC.TL_premiumGiftOption tL_premiumGiftOption, String str) {
        int i;
        rx1 rx1Var = this.a.U;
        if (str == null) {
            i = ((e) rx1Var).currentAccount;
            j29 j29Var = new j29(rx1Var, i, rx1Var.j(), new p75(tL_premiumGiftOption), null, rx1Var.Na);
            j29Var.D2 = false;
            j29Var.W1 = zn1Var.getMessageObject().Z3();
            rx1Var.showDialog(j29Var);
            return;
        }
        b(zn1Var);
        f31 f31Var = rx1Var.Kc;
        w29 w29Var = w29.M2;
        q55.V0(LaunchActivity.R(), str, f31Var);
    }

    @Override
    public final boolean Y0(zn1 zn1Var, float f, float f2) {
        boolean z;
        rx1 rx1Var = this.a.U;
        z = ((e) rx1Var).inPreviewMode;
        if (z) {
            return false;
        }
        return rx1Var.f6(zn1Var, false, false, f, f2, true, true, false);
    }

    @Override
    public final long a() {
        return 0L;
    }

    public final void b(zn1 zn1Var) {
        qv1 qv1Var;
        rx1 rx1Var = this.a.U;
        f31 f31Var = rx1Var.Kc;
        if (f31Var != null) {
            f31Var.a(true);
        }
        if (zn1Var.getMessageObject() == null) {
            qv1Var = null;
        } else {
            qv1Var = new qv1(this, zn1Var);
        }
        rx1Var.Kc = qv1Var;
    }

    @Override
    public final long c() {
        return this.a.U.c();
    }

    @Override
    public final void c0(long j) {
        rx1 rx1Var = this.a.U;
        int i = rx1.Yd;
        rx1Var.Pa(j);
    }

    @Override
    public final void h0(zn1 zn1Var) {
        rx1 rx1Var = this.a.U;
        vh7 messageObject = zn1Var.getMessageObject();
        if (messageObject != null && messageObject.D == 22 && !zn1Var.getMessageObject().a4() && zn1Var.getMessageObject().k5() && zn1Var.getMessageObject().e3()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rx1Var.getResourceProvider(), rx1Var.getParentActivity());
            String M0 = qo6.M0(2131745848, null);
            df dfVar = alertDialog$Builder.a;
            dfVar.V = M0;
            dfVar.X = qo6.M0(2131745849, null);
            alertDialog$Builder.j(qo6.M0(2131745885, null), new ue1(this, (byte) 13));
            alertDialog$Builder.g(qo6.M0(2131752532, null), null);
            rx1Var.showDialog(dfVar);
            TextView textView = (TextView) dfVar.d(-1);
            if (textView != null) {
                qsd.X(textView, ord.k7, rx1Var.getResourceProvider());
            }
        }
    }

    @Override
    public final boolean i() {
        return false;
    }

    @Override
    public final void k(zn1 zn1Var) {
        st1 st1Var;
        rx1 rx1Var = this.a.U;
        vh7 messageObject = zn1Var.getMessageObject();
        if (messageObject == null) {
            return;
        }
        messageObject.M1 = true;
        pt1 pt1Var = rx1Var.E0;
        if (pt1Var != null && (st1Var = rx1Var.G0) != null && st1Var.y < 0) {
            int childCount = pt1Var.getChildCount() - 1;
            while (true) {
                if (childCount < 0) {
                    break;
                }
                View childAt = rx1Var.E0.getChildAt(childCount);
                rx1Var.E0.getClass();
                if (RecyclerView.U(childAt) >= 0 && a4g.d(childAt)) {
                    rx1Var.r7(childAt);
                    break;
                }
                childCount--;
            }
        }
        rx1Var.sd(messageObject, false);
    }

    @Override
    public final void m(zn1 zn1Var, String str) {
        b(zn1Var);
        rx1 rx1Var = this.a.U;
        q55.V0(rx1Var, str, rx1Var.Kc);
    }

    @Override
    public final void o(zn1 zn1Var, int i, int i2) {
        us1 us1Var = new us1(this, zn1Var, i, i2, (byte) 1);
        rx1 rx1Var = this.a.U;
        if (rx1Var.H0.R) {
            rx1Var.Xb(false, true, true);
            an.i3(us1Var, 80L);
            return;
        }
        us1Var.run();
    }

    @Override
    public final void p(zn1 zn1Var) {
        TLRPC.VideoSize videoSize;
        TLRPC.VideoSize videoSize2;
        File L;
        boolean z;
        int i;
        TLRPC.WallPaperSettings wallPaperSettings;
        TLRPC.WallPaper wallPaper;
        String str;
        vh7 messageObject = zn1Var.getMessageObject();
        PhotoViewer s0 = PhotoViewer.s0();
        rx1 rx1Var = this.a.U;
        s0.U1(null, rx1Var, rx1Var.Na);
        boolean z2 = false;
        TLRPC.PhotoSize y = hk4.y(messageObject.p0, 640, false, null, false);
        if (zn1Var.getMessageObject().D == 24) {
            ewb orCreateStoryViewer = rx1Var.getOrCreateStoryViewer();
            pt1 pt1Var = rx1Var.E0;
            orCreateStoryViewer.getClass();
            vh7 messageObject2 = zn1Var.getMessageObject();
            if (rx1Var.getParentActivity() != null && messageObject2.D == 24) {
                TLRPC.MessageMedia messageMedia = messageObject2.k.media;
                TL_stories.StoryItem storyItem = messageMedia.storyItem;
                storyItem.dialogId = dm3.n(messageMedia.peer);
                storyItem.messageId = messageObject2.i1();
                orCreateStoryViewer.J(rx1Var.getParentActivity(), messageObject2.k.media.storyItem, vpb.a(pt1Var));
            }
        } else if (zn1Var.getMessageObject().D == 22) {
            i = ((e) rx1Var).currentAccount;
            kq7 w1 = kq7.w1(i);
            if (zn1Var.h0() && messageObject.i1() < 0 && (str = w1.O2) != null && TextUtils.equals(messageObject.k.action.wallpaper.uploadingImage, str)) {
                jrd jrdVar = w1.P2;
                if (jrdVar != null) {
                    if (jrdVar.s != null) {
                        for (int i2 = 0; i2 < w1.P2.s.size(); i2++) {
                            ConnectionsManager.getInstance(w1.currentAccount).cancelRequest(((Integer) w1.P2.s.get(i2)).intValue(), true);
                        }
                    }
                    hk4.I(w1.currentAccount).b(w1.O2, false);
                    long j = w1.P2.n;
                    int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                    if (i3 != 0) {
                        if (i3 >= 0) {
                            TLRPC.UserFull c2 = w1.c2(j);
                            if (c2 != null) {
                                c2.wallpaper = w1.P2.t;
                                e38.f(w1.currentAccount).k(70, Long.valueOf(w1.P2.n), c2);
                            }
                        } else {
                            TLRPC.ChatFull P0 = w1.P0(-j);
                            if (P0 != null) {
                                P0.wallpaper = w1.P2.t;
                                e38 f = e38.f(w1.currentAccount);
                                Boolean bool = Boolean.FALSE;
                                f.k(33, P0, 0, bool, bool);
                            }
                        }
                    }
                    w1.P2 = null;
                    w1.O2 = null;
                }
                rx1Var.mb(messageObject);
            } else if (zn1Var.R()) {
                TLRPC.MessageAction messageAction = messageObject.k.action;
                if (messageAction instanceof TLRPC.TL_messageActionSetChatWallPaper) {
                    TLRPC.WallPaper wallPaper2 = ((TLRPC.TL_messageActionSetChatWallPaper) messageAction).wallpaper;
                    if (!wallPaper2.pattern && wallPaper2.document != null) {
                        wallPaper = wallPaper2;
                    } else {
                        String str2 = wallPaper2.slug;
                        TLRPC.WallPaperSettings wallPaperSettings2 = wallPaper2.settings;
                        g3f g3fVar = new g3f(str2, wallPaperSettings2.background_color, wallPaperSettings2.second_background_color, wallPaperSettings2.third_background_color, wallPaperSettings2.fourth_background_color, an.u1(wallPaperSettings2.rotation, false), wallPaperSettings.intensity / 100.0f, wallPaper2.settings.motion);
                        wallPaper = g3fVar;
                        if (wallPaper2 instanceof TLRPC.TL_wallPaper) {
                            g3fVar.g = (TLRPC.TL_wallPaper) wallPaper2;
                            wallPaper = g3fVar;
                        }
                    }
                    boolean o = ord.I.o();
                    ttd ttdVar = new ttd(wallPaper, rx1Var, o);
                    TLRPC.WallPaperSettings wallPaperSettings3 = wallPaper2.settings;
                    if (wallPaperSettings3 != null) {
                        boolean z3 = wallPaperSettings3.blur;
                        boolean z4 = wallPaperSettings3.motion;
                        ttdVar.K1 = z3;
                        ttdVar.J1 = z4;
                        ttdVar.s1 = wallPaperSettings3.intensity / 100.0f;
                    }
                    ttdVar.v0 = messageObject;
                    ttdVar.p1(vh7.E0(messageObject.k));
                    ttdVar.a.a = rx1Var.Na;
                    ttdVar.u1 = new utd(rx1Var, o);
                    rx1Var.presentFragment(ttdVar);
                }
            } else {
                rx1Var.oc();
            }
        } else {
            ArrayList<TLRPC.VideoSize> arrayList = messageObject.k.action.photo.video_sizes;
            if (arrayList != null && !arrayList.isEmpty()) {
                videoSize = hk4.z(1000, messageObject.k.action.photo.video_sizes);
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
            if (zn1Var.getMessageObject().D == 21 && !messageObject.a4()) {
                if (!messageObject.q) {
                    if (videoSize2 != null) {
                        e06 e06Var = new e06(0, true, true);
                        e06Var.a = rx1Var;
                        e06Var.d();
                        e06Var.c.s1.Q0(null, videoSize2, 0L);
                        e06Var.b = new pq1(rx1Var, new TLRPC.FileLocation[1], new TLRPC.FileLocation[1], rx1Var.getUserConfig().e(), (byte) 6);
                        return;
                    }
                    ArrayList arrayList3 = new ArrayList();
                    oz5.j(videoSize, messageObject.k.action.photo);
                    hk4 fileLoader = rx1Var.getFileLoader();
                    if (videoSize == null) {
                        TLRPC.Photo photo = messageObject.k.action.photo;
                        fileLoader.getClass();
                        L = hk4.L(photo);
                    } else {
                        fileLoader.getClass();
                        L = hk4.L(videoSize);
                    }
                    File file = new File(hk4.B(4), L.getName());
                    if (!L.exists()) {
                        if (file.exists()) {
                            L = file;
                        } else {
                            return;
                        }
                    }
                    t17 t17Var = new t17(0, L.getAbsolutePath(), 0, false, 0, 0);
                    t17Var.a = rx1Var.e0.getFieldText();
                    if (videoSize != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    t17Var.b = z;
                    arrayList3.add(t17Var);
                    PhotoViewer.s0().p1(arrayList3, 0, 1, false, new sv1(this, messageObject, t17Var), null);
                    if (t17Var.b) {
                        PhotoViewer.s0().Y1(qo6.M0(2131743821, null));
                    } else {
                        PhotoViewer.s0().Y1(qo6.M0(2131743824, null));
                    }
                    c06 c06Var = new c06(1, rx1Var.getUserConfig().f());
                    if (videoSize != null) {
                        z2 = true;
                    }
                    c06Var.e = z2;
                    c06Var.b = rx1Var.getMessagesController().b2(Long.valueOf(rx1Var.q6));
                    PhotoViewer.s0().H1(c06Var);
                }
            } else if (videoSize != null) {
                PhotoViewer.s0().l1(videoSize.location, oz5.j(videoSize, messageObject.k.action.photo), rx1Var.pb);
                if (zn1Var.getMessageObject().D == 21) {
                    PhotoViewer.s0().Y1(qo6.M0(2131743821, null));
                }
            } else if (y != null) {
                PhotoViewer.s0().l1(y.location, oz5.i(y, messageObject.k.action.photo), rx1Var.pb);
                if (zn1Var.getMessageObject().D == 21) {
                    PhotoViewer.s0().Y1(qo6.M0(2131743824, null));
                }
            } else {
                PhotoViewer.s0().m1(messageObject, null, 0L, 0L, 0L, rx1Var.pb);
            }
        }
    }

    @Override
    public final void w0(zn1 zn1Var) {
        rx1 rx1Var = this.a.U;
        if (rx1Var.E0 != null && rx1Var.H0 != null) {
            ViewParent parent = zn1Var.getParent();
            pt1 pt1Var = rx1Var.E0;
            if (parent == pt1Var) {
                pt1Var.getClass();
                int U = RecyclerView.U(zn1Var);
                if (U != -1) {
                    rx1Var.H0.g(U);
                }
            }
        }
    }

    @Override
    public final void x0(zn1 zn1Var) {
        rx1 rx1Var = this.a.U;
        vh7 messageObject = zn1Var.getMessageObject();
        if (messageObject == null || rx1Var.k2 == null) {
            return;
        }
        if (yg2.p0(rx1Var.e)) {
            rx1Var.k2.k(vh7.y1(messageObject.k), true);
        } else {
            rx1Var.k2.k(messageObject.f2(), true);
        }
    }

    @Override
    public final e y() {
        return this.a.U;
    }

    @Override
    public final void z(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
    }
}
