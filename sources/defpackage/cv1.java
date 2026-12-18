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
public final class cv1 implements en1 {
    public final iv1 a;

    public cv1(iv1 iv1Var) {
        this.a = iv1Var;
    }

    @Override
    public final e B() {
        return this.a.U;
    }

    @Override
    public final void F(hn1 hn1Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
        this.a.U.u6(hn1Var, reactionCount, z, f, f2);
    }

    @Override
    public final void F0(hn1 hn1Var) {
        zw1 zw1Var = this.a.U;
        if (zw1Var.D0 != null && zw1Var.G0 != null) {
            ViewParent parent = hn1Var.getParent();
            xs1 xs1Var = zw1Var.D0;
            if (parent == xs1Var) {
                xs1Var.getClass();
                int U = RecyclerView.U(hn1Var);
                if (U != -1) {
                    zw1Var.G0.g(U);
                }
            }
        }
    }

    @Override
    public final void L(hn1 hn1Var, int i) {
        ir7 ir7Var = new ir7(this, hn1Var, i, (byte) 13);
        zw1 zw1Var = this.a.U;
        if (zw1Var.G0.R) {
            zw1Var.Qb(false, true, true);
            cm.g3(ir7Var, 80L);
            return;
        }
        ir7Var.run();
    }

    @Override
    public final void N0(hn1 hn1Var) {
        zw1 zw1Var = this.a.U;
        ug7 messageObject = hn1Var.getMessageObject();
        if (messageObject == null || zw1Var.j2 == null) {
            return;
        }
        if (dg2.p0(zw1Var.e)) {
            zw1Var.j2.k(ug7.v1(messageObject.k), true);
        } else {
            zw1Var.j2.k(messageObject.b2(), true);
        }
    }

    @Override
    public final void V0(yc2 yc2Var, TLRPC.Document document, TLRPC.VideoSize videoSize) {
        int intValue;
        yt1 yt1Var = this.a.U.db;
        FrameLayout frameLayout = yt1Var.K;
        HashMap hashMap = yt1Var.f;
        Random random = yt1Var.h;
        ArrayList arrayList = yt1Var.J;
        if (arrayList.size() <= 12 && yc2Var.getPhotoImage().D()) {
            float f = yc2Var.getPhotoImage().R0;
            float f2 = yc2Var.getPhotoImage().Q0;
            if (f > 0.0f && f2 > 0.0f) {
                int i = 0;
                int i2 = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    if (((p14) arrayList.get(i3)).p == yc2Var.getMessageObject().f1()) {
                        i++;
                        if (((p14) arrayList.get(i3)).r.x() == null || ((p14) arrayList.get(i3)).r.x().u()) {
                            return;
                        }
                    }
                    if (((p14) arrayList.get(i3)).q != null && document != null && ((p14) arrayList.get(i3)).q.id == document.id) {
                        i2++;
                    }
                }
                if (i < 4) {
                    p14 p14Var = new p14();
                    p14Var.h = true;
                    if (!p14Var.i) {
                        p14Var.f = ((random.nextInt() % 101) / 100.0f) * (f2 / 4.0f);
                        p14Var.g = ((random.nextInt() % 101) / 100.0f) * (f / 4.0f);
                    }
                    p14Var.p = yc2Var.getMessageObject().f1();
                    p14Var.m = true;
                    ImageReceiver imageReceiver = p14Var.r;
                    imageReceiver.x0 = true;
                    int f3 = q14.f();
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
                        imageReceiver.y1 = cyb.h(sb, p14Var.p, "_");
                    }
                    p14Var.q = document;
                    p14Var.r.c0(qy5.d(videoSize, document), nk4.o(f3, f3, "_"), null, "tgs", yt1Var.c, 1);
                    imageReceiver.l0(Integer.MAX_VALUE);
                    imageReceiver.L(0);
                    if (imageReceiver.x() != null) {
                        if (p14Var.h) {
                            imageReceiver.x().J(0, false, true);
                        }
                        imageReceiver.x().start();
                    }
                    arrayList.add(p14Var);
                    if (yt1Var.n) {
                        imageReceiver.H();
                        imageReceiver.o0(frameLayout);
                    }
                    frameLayout.invalidate();
                }
            }
        }
    }

    @Override
    public final long a() {
        return 0L;
    }

    public final void b(hn1 hn1Var) {
        zu1 zu1Var;
        zw1 zw1Var = this.a.U;
        k21 k21Var = zw1Var.Fc;
        if (k21Var != null) {
            k21Var.a(true);
        }
        if (hn1Var.getMessageObject() == null) {
            zu1Var = null;
        } else {
            zu1Var = new zu1(this, hn1Var);
        }
        zw1Var.Fc = zu1Var;
    }

    @Override
    public final long c() {
        return this.a.U.c();
    }

    @Override
    public final void c1(hn1 hn1Var, TLRPC.TL_premiumGiftOption tL_premiumGiftOption, String str) {
        int i;
        zw1 zw1Var = this.a.U;
        if (str == null) {
            i = ((e) zw1Var).currentAccount;
            z09 z09Var = new z09(zw1Var, i, zw1Var.j(), new m65(tL_premiumGiftOption), null, zw1Var.Ka);
            z09Var.D2 = false;
            z09Var.W1 = hn1Var.getMessageObject().S3();
            zw1Var.showDialog(z09Var);
            return;
        }
        b(hn1Var);
        k21 k21Var = zw1Var.Fc;
        n19 n19Var = n19.M2;
        p45.U0(LaunchActivity.Q(), str, k21Var);
    }

    @Override
    public final boolean e1(hn1 hn1Var, float f, float f2) {
        boolean z;
        zw1 zw1Var = this.a.U;
        z = ((e) zw1Var).inPreviewMode;
        if (z) {
            return false;
        }
        return zw1Var.e6(hn1Var, false, false, f, f2, true, true, false);
    }

    @Override
    public final boolean i() {
        return false;
    }

    @Override
    public final void l(hn1 hn1Var) {
        at1 at1Var;
        zw1 zw1Var = this.a.U;
        ug7 messageObject = hn1Var.getMessageObject();
        if (messageObject == null) {
            return;
        }
        messageObject.M1 = true;
        xs1 xs1Var = zw1Var.D0;
        if (xs1Var != null && (at1Var = zw1Var.F0) != null && at1Var.y < 0) {
            int childCount = xs1Var.getChildCount() - 1;
            while (true) {
                if (childCount < 0) {
                    break;
                }
                View childAt = zw1Var.D0.getChildAt(childCount);
                zw1Var.D0.getClass();
                if (RecyclerView.U(childAt) >= 0 && bie.d(childAt)) {
                    zw1Var.n7(childAt);
                    break;
                }
                childCount--;
            }
        }
        zw1Var.hd(messageObject, false);
    }

    @Override
    public final void n(hn1 hn1Var, String str) {
        b(hn1Var);
        zw1 zw1Var = this.a.U;
        p45.U0(zw1Var, str, zw1Var.Fc);
    }

    @Override
    public final void o(hn1 hn1Var, int i, int i2) {
        cs1 cs1Var = new cs1(this, hn1Var, i, i2, (byte) 1);
        zw1 zw1Var = this.a.U;
        if (zw1Var.G0.R) {
            zw1Var.Qb(false, true, true);
            cm.g3(cs1Var, 80L);
            return;
        }
        cs1Var.run();
    }

    @Override
    public final void q(hn1 hn1Var) {
        TLRPC.VideoSize videoSize;
        TLRPC.VideoSize videoSize2;
        File K;
        boolean z;
        int i;
        TLRPC.WallPaperSettings wallPaperSettings;
        TLRPC.WallPaper wallPaper;
        String str;
        ug7 messageObject = hn1Var.getMessageObject();
        PhotoViewer q0 = PhotoViewer.q0();
        zw1 zw1Var = this.a.U;
        q0.T1(null, zw1Var, zw1Var.Ka);
        boolean z2 = false;
        TLRPC.PhotoSize x = kj4.x(messageObject.p0, 640, false, null, false);
        if (hn1Var.getMessageObject().D == 24) {
            kub orCreateStoryViewer = zw1Var.getOrCreateStoryViewer();
            xs1 xs1Var = zw1Var.D0;
            orCreateStoryViewer.getClass();
            ug7 messageObject2 = hn1Var.getMessageObject();
            if (zw1Var.getParentActivity() != null && messageObject2.D == 24) {
                TLRPC.MessageMedia messageMedia = messageObject2.k.media;
                TL_stories.StoryItem storyItem = messageMedia.storyItem;
                storyItem.dialogId = gl3.n(messageMedia.peer);
                storyItem.messageId = messageObject2.f1();
                orCreateStoryViewer.J(zw1Var.getParentActivity(), messageObject2.k.media.storyItem, dob.a(xs1Var));
            }
        } else if (hn1Var.getMessageObject().D == 22) {
            i = ((e) zw1Var).currentAccount;
            ep7 s1 = ep7.s1(i);
            if (hn1Var.h0() && messageObject.f1() < 0 && (str = s1.O2) != null && TextUtils.equals(messageObject.k.action.wallpaper.uploadingImage, str)) {
                e6c e6cVar = s1.P2;
                if (e6cVar != null) {
                    if (e6cVar.s != null) {
                        for (int i2 = 0; i2 < s1.P2.s.size(); i2++) {
                            ConnectionsManager.getInstance(s1.currentAccount).cancelRequest(((Integer) s1.P2.s.get(i2)).intValue(), true);
                        }
                    }
                    kj4.H(s1.currentAccount).b(s1.O2, false);
                    long j = s1.P2.n;
                    int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                    if (i3 != 0) {
                        if (i3 >= 0) {
                            TLRPC.UserFull Y1 = s1.Y1(j);
                            if (Y1 != null) {
                                Y1.wallpaper = s1.P2.t;
                                v18.f(s1.currentAccount).k(70, Long.valueOf(s1.P2.n), Y1);
                            }
                        } else {
                            TLRPC.ChatFull N0 = s1.N0(-j);
                            if (N0 != null) {
                                N0.wallpaper = s1.P2.t;
                                v18 f = v18.f(s1.currentAccount);
                                Boolean bool = Boolean.FALSE;
                                f.k(33, N0, 0, bool, bool);
                            }
                        }
                    }
                    s1.P2 = null;
                    s1.O2 = null;
                }
                zw1Var.fb(messageObject);
            } else if (hn1Var.U()) {
                TLRPC.MessageAction messageAction = messageObject.k.action;
                if (messageAction instanceof TLRPC.TL_messageActionSetChatWallPaper) {
                    TLRPC.WallPaper wallPaper2 = ((TLRPC.TL_messageActionSetChatWallPaper) messageAction).wallpaper;
                    if (!wallPaper2.pattern && wallPaper2.document != null) {
                        wallPaper = wallPaper2;
                    } else {
                        String str2 = wallPaper2.slug;
                        TLRPC.WallPaperSettings wallPaperSettings2 = wallPaper2.settings;
                        lhd lhdVar = new lhd(str2, wallPaperSettings2.background_color, wallPaperSettings2.second_background_color, wallPaperSettings2.third_background_color, wallPaperSettings2.fourth_background_color, cm.t1(wallPaperSettings2.rotation, false), wallPaperSettings.intensity / 100.0f, wallPaper2.settings.motion);
                        wallPaper = lhdVar;
                        if (wallPaper2 instanceof TLRPC.TL_wallPaper) {
                            lhdVar.g = (TLRPC.TL_wallPaper) wallPaper2;
                            wallPaper = lhdVar;
                        }
                    }
                    boolean o = j6c.I.o();
                    p8c p8cVar = new p8c(wallPaper, zw1Var, o);
                    TLRPC.WallPaperSettings wallPaperSettings3 = wallPaper2.settings;
                    if (wallPaperSettings3 != null) {
                        boolean z3 = wallPaperSettings3.blur;
                        boolean z4 = wallPaperSettings3.motion;
                        p8cVar.K1 = z3;
                        p8cVar.J1 = z4;
                        p8cVar.s1 = wallPaperSettings3.intensity / 100.0f;
                    }
                    p8cVar.v0 = messageObject;
                    p8cVar.p1(ug7.B0(messageObject.k));
                    p8cVar.a.a = zw1Var.Ka;
                    p8cVar.u1 = new q8c(zw1Var, o);
                    zw1Var.presentFragment(p8cVar);
                }
            } else {
                zw1Var.gc();
            }
        } else {
            ArrayList<TLRPC.VideoSize> arrayList = messageObject.k.action.photo.video_sizes;
            if (arrayList != null && !arrayList.isEmpty()) {
                videoSize = kj4.y(1000, messageObject.k.action.photo.video_sizes);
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
            if (hn1Var.getMessageObject().D == 21 && !messageObject.T3()) {
                if (!messageObject.q) {
                    if (videoSize2 != null) {
                        fz5 fz5Var = new fz5(0, true, true);
                        fz5Var.a = zw1Var;
                        fz5Var.d();
                        fz5Var.c.s1.Q0(null, videoSize2, 0L);
                        fz5Var.b = new yp1(zw1Var, new TLRPC.FileLocation[1], new TLRPC.FileLocation[1], zw1Var.getUserConfig().e(), (byte) 6);
                        return;
                    }
                    ArrayList arrayList3 = new ArrayList();
                    qy5.j(videoSize, messageObject.k.action.photo);
                    kj4 fileLoader = zw1Var.getFileLoader();
                    if (videoSize == null) {
                        TLRPC.Photo photo = messageObject.k.action.photo;
                        fileLoader.getClass();
                        K = kj4.K(photo);
                    } else {
                        fileLoader.getClass();
                        K = kj4.K(videoSize);
                    }
                    File file = new File(kj4.A(4), K.getName());
                    if (!K.exists()) {
                        if (file.exists()) {
                            K = file;
                        } else {
                            return;
                        }
                    }
                    p07 p07Var = new p07(0, K.getAbsolutePath(), 0, false, 0, 0);
                    p07Var.a = zw1Var.d0.getFieldText();
                    if (videoSize != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    p07Var.b = z;
                    arrayList3.add(p07Var);
                    PhotoViewer.q0().o1(arrayList3, 0, 1, false, new bv1(this, messageObject, p07Var), null);
                    if (p07Var.b) {
                        PhotoViewer.q0().X1(on6.M0(2131743892, null));
                    } else {
                        PhotoViewer.q0().X1(on6.M0(2131743895, null));
                    }
                    dz5 dz5Var = new dz5(1, zw1Var.getUserConfig().f());
                    if (videoSize != null) {
                        z2 = true;
                    }
                    dz5Var.e = z2;
                    dz5Var.b = zw1Var.getMessagesController().X1(Long.valueOf(zw1Var.o6));
                    PhotoViewer.q0().G1(dz5Var);
                }
            } else if (videoSize != null) {
                PhotoViewer.q0().k1(videoSize.location, qy5.j(videoSize, messageObject.k.action.photo), zw1Var.mb);
                if (hn1Var.getMessageObject().D == 21) {
                    PhotoViewer.q0().X1(on6.M0(2131743892, null));
                }
            } else if (x != null) {
                PhotoViewer.q0().k1(x.location, qy5.i(x, messageObject.k.action.photo), zw1Var.mb);
                if (hn1Var.getMessageObject().D == 21) {
                    PhotoViewer.q0().X1(on6.M0(2131743895, null));
                }
            } else {
                PhotoViewer.q0().l1(messageObject, null, 0L, 0L, 0L, zw1Var.mb);
            }
        }
    }

    @Override
    public final void r0(long j) {
        zw1 zw1Var = this.a.U;
        int i = zw1.Td;
        zw1Var.Ia(j);
    }

    @Override
    public final void w0(hn1 hn1Var) {
        zw1 zw1Var = this.a.U;
        ug7 messageObject = hn1Var.getMessageObject();
        if (messageObject != null && messageObject.D == 22 && !hn1Var.getMessageObject().T3() && hn1Var.getMessageObject().d5() && hn1Var.getMessageObject().X2()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, zw1Var.getResourceProvider(), zw1Var.getParentActivity());
            String M0 = on6.M0(2131745890, null);
            ee eeVar = alertDialog$Builder.a;
            eeVar.V = M0;
            eeVar.X = on6.M0(2131745891, null);
            alertDialog$Builder.j(on6.M0(2131745927, null), new wf1(this, (byte) 11));
            alertDialog$Builder.g(on6.M0(2131752564, null), null);
            zw1Var.showDialog(eeVar);
            TextView textView = (TextView) eeVar.d(-1);
            if (textView != null) {
                m7c.X(textView, j6c.k7, zw1Var.getResourceProvider());
            }
        }
    }

    @Override
    public final void C(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
    }
}
