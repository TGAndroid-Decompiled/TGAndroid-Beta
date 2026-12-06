package defpackage;

import android.text.TextUtils;
import android.view.View;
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
import org.telegram.ui.Components.RadialProgress2;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
public final class ku1 implements hm1 {
    public final pu1 a;

    public ku1(pu1 pu1Var) {
        this.a = pu1Var;
    }

    @Override
    public final void D(long j) {
        gw1 gw1Var = this.a.R;
        int i = gw1.Md;
        gw1Var.Ea(j);
    }

    @Override
    public final void I(km1 km1Var) {
        gw1 gw1Var = this.a.R;
        k97 messageObject = km1Var.getMessageObject();
        if (messageObject != null && messageObject.D == 22 && !km1Var.getMessageObject().P3() && km1Var.getMessageObject().Y4() && km1Var.getMessageObject().T2()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, gw1Var.getResourceProvider(), gw1Var.getParentActivity());
            String M0 = fg6.M0(2131745959, null);
            wd wdVar = alertDialog$Builder.a;
            wdVar.S = M0;
            wdVar.U = fg6.M0(2131745960, null);
            alertDialog$Builder.j(fg6.M0(2131745996, null), new gf1(this, (byte) 11));
            alertDialog$Builder.g(fg6.M0(2131752563, null), null);
            gw1Var.showDialog(wdVar);
            TextView textView = (TextView) wdVar.f(-1);
            if (textView != null) {
                qwb.X(textView, svb.q7, gw1Var.getResourceProvider());
            }
        }
    }

    @Override
    public final void W(km1 km1Var) {
        gw1 gw1Var = this.a.R;
        k97 messageObject = km1Var.getMessageObject();
        if (messageObject == null || gw1Var.g2 == null) {
            return;
        }
        if (se2.p0(gw1Var.e)) {
            gw1Var.g2.k(k97.v1(messageObject.k), true);
        } else {
            gw1Var.g2.k(messageObject.Z1(), true);
        }
    }

    @Override
    public final long a() {
        return 0L;
    }

    public final void b(km1 km1Var) {
        hu1 hu1Var;
        gw1 gw1Var = this.a.R;
        p11 p11Var = gw1Var.yc;
        if (p11Var != null) {
            p11Var.a(true);
        }
        if (km1Var.getMessageObject() == null) {
            hu1Var = null;
        } else {
            hu1Var = new hu1(this, km1Var);
        }
        gw1Var.yc = hu1Var;
    }

    @Override
    public final long c() {
        return this.a.R.c();
    }

    @Override
    public final void e0(km1 km1Var, TLRPC.TL_premiumGiftOption tL_premiumGiftOption, String str) {
        int i;
        gw1 gw1Var = this.a.R;
        if (str == null) {
            i = ((e) gw1Var).currentAccount;
            gs8 gs8Var = new gs8(gw1Var, i, gw1Var.i(), new n05(tL_premiumGiftOption), null, gw1Var.Da);
            gs8Var.A2 = false;
            gs8Var.T1 = km1Var.getMessageObject().O3();
            gw1Var.showDialog(gs8Var);
            return;
        }
        b(km1Var);
        p11 p11Var = gw1Var.yc;
        ts8 ts8Var = ts8.J2;
        rz4.U0(LaunchActivity.Q(), str, p11Var);
    }

    @Override
    public final boolean f() {
        return false;
    }

    @Override
    public final void h(km1 km1Var) {
        fs1 fs1Var;
        gw1 gw1Var = this.a.R;
        k97 messageObject = km1Var.getMessageObject();
        if (messageObject == null) {
            return;
        }
        messageObject.M1 = true;
        cs1 cs1Var = gw1Var.A0;
        if (cs1Var != null && (fs1Var = gw1Var.C0) != null && fs1Var.y < 0) {
            int childCount = cs1Var.getChildCount() - 1;
            while (true) {
                if (childCount < 0) {
                    break;
                }
                View childAt = gw1Var.A0.getChildAt(childCount);
                gw1Var.A0.getClass();
                if (RecyclerView.S(childAt) >= 0) {
                    if (childAt instanceof qd2) {
                        if (((qd2) childAt).getCurrentMessagesGroup() == null) {
                            gw1Var.h7(childAt);
                            break;
                        }
                    } else if (childAt instanceof km1) {
                        gw1Var.h7(childAt);
                        break;
                    }
                }
                childCount--;
            }
        }
        gw1Var.bd(messageObject, false);
    }

    @Override
    public final boolean h0(km1 km1Var, float f, float f2) {
        boolean z;
        gw1 gw1Var = this.a.R;
        z = ((e) gw1Var).inPreviewMode;
        if (z) {
            return false;
        }
        return gw1Var.Y5(km1Var, false, false, f, f2, true, true, false);
    }

    @Override
    public final void j(km1 km1Var, String str) {
        b(km1Var);
        gw1 gw1Var = this.a.R;
        rz4.U0(gw1Var, str, gw1Var.yc);
    }

    @Override
    public final void l(km1 km1Var, int i, int i2) {
        hr1 hr1Var = new hr1(this, km1Var, i, i2, (byte) 1);
        gw1 gw1Var = this.a.R;
        if (gw1Var.D0.O) {
            gw1Var.Lb(false, true, true);
            ul.f3(hr1Var, 80L);
            return;
        }
        hr1Var.run();
    }

    @Override
    public final void n(km1 km1Var) {
        TLRPC.VideoSize videoSize;
        TLRPC.VideoSize videoSize2;
        File K;
        boolean z;
        int i;
        TLRPC.WallPaperSettings wallPaperSettings;
        TLRPC.WallPaper wallPaper;
        String str;
        k97 messageObject = km1Var.getMessageObject();
        PhotoViewer r0 = PhotoViewer.r0();
        gw1 gw1Var = this.a.R;
        r0.T1(null, gw1Var, gw1Var.Da);
        boolean z2 = false;
        TLRPC.PhotoSize x = df4.x(messageObject.p0, 640, false, null, false);
        if (km1Var.getMessageObject().D == 24) {
            dkb orCreateStoryViewer = gw1Var.getOrCreateStoryViewer();
            cs1 cs1Var = gw1Var.A0;
            orCreateStoryViewer.getClass();
            k97 messageObject2 = km1Var.getMessageObject();
            if (gw1Var.getParentActivity() != null && messageObject2.D == 24) {
                TLRPC.MessageMedia messageMedia = messageObject2.k.media;
                TL_stories.StoryItem storyItem = messageMedia.storyItem;
                storyItem.dialogId = ai3.n(messageMedia.peer);
                storyItem.messageId = messageObject2.f1();
                orCreateStoryViewer.J(gw1Var.getParentActivity(), messageObject2.k.media.storyItem, deb.a(cs1Var));
            }
        } else if (km1Var.getMessageObject().D == 22) {
            i = ((e) gw1Var).currentAccount;
            qh7 s1 = qh7.s1(i);
            RadialProgress2 radialProgress2 = km1Var.J1;
            if (radialProgress2 != null && radialProgress2.i.q == 3 && messageObject.f1() < 0 && (str = s1.L2) != null && TextUtils.equals(messageObject.k.action.wallpaper.uploadingImage, str)) {
                mvb mvbVar = s1.M2;
                if (mvbVar != null) {
                    if (mvbVar.s != null) {
                        for (int i2 = 0; i2 < s1.M2.s.size(); i2++) {
                            ConnectionsManager.getInstance(s1.currentAccount).cancelRequest(((Integer) s1.M2.s.get(i2)).intValue(), true);
                        }
                    }
                    df4.H(s1.currentAccount).b(s1.L2, false);
                    long j = s1.M2.n;
                    int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                    if (i3 != 0) {
                        if (i3 >= 0) {
                            TLRPC.UserFull Y1 = s1.Y1(j);
                            if (Y1 != null) {
                                Y1.wallpaper = s1.M2.t;
                                yt7.f(s1.currentAccount).k(70, Long.valueOf(s1.M2.n), Y1);
                            }
                        } else {
                            TLRPC.ChatFull N0 = s1.N0(-j);
                            if (N0 != null) {
                                N0.wallpaper = s1.M2.t;
                                yt7 f = yt7.f(s1.currentAccount);
                                Boolean bool = Boolean.FALSE;
                                f.k(33, N0, 0, bool, bool);
                            }
                        }
                    }
                    s1.M2 = null;
                    s1.L2 = null;
                }
                gw1Var.bb(messageObject);
                return;
            }
            k97 k97Var = km1Var.P0;
            if (k97Var != null && km1Var.W(k97Var) && km1Var.x1 != null) {
                TLRPC.MessageAction messageAction = messageObject.k.action;
                if (messageAction instanceof TLRPC.TL_messageActionSetChatWallPaper) {
                    TLRPC.WallPaper wallPaper2 = ((TLRPC.TL_messageActionSetChatWallPaper) messageAction).wallpaper;
                    if (!wallPaper2.pattern && wallPaper2.document != null) {
                        wallPaper = wallPaper2;
                    } else {
                        String str2 = wallPaper2.slug;
                        TLRPC.WallPaperSettings wallPaperSettings2 = wallPaper2.settings;
                        k4d k4dVar = new k4d(str2, wallPaperSettings2.background_color, wallPaperSettings2.second_background_color, wallPaperSettings2.third_background_color, wallPaperSettings2.fourth_background_color, ul.s1(wallPaperSettings2.rotation, false), wallPaperSettings.intensity / 100.0f, wallPaper2.settings.motion);
                        wallPaper = k4dVar;
                        if (wallPaper2 instanceof TLRPC.TL_wallPaper) {
                            k4dVar.g = (TLRPC.TL_wallPaper) wallPaper2;
                            wallPaper = k4dVar;
                        }
                    }
                    boolean o = svb.I.o();
                    txb txbVar = new txb(wallPaper, gw1Var, o);
                    TLRPC.WallPaperSettings wallPaperSettings3 = wallPaper2.settings;
                    if (wallPaperSettings3 != null) {
                        boolean z3 = wallPaperSettings3.blur;
                        boolean z4 = wallPaperSettings3.motion;
                        txbVar.H1 = z3;
                        txbVar.G1 = z4;
                        txbVar.p1 = wallPaperSettings3.intensity / 100.0f;
                    }
                    txbVar.s0 = messageObject;
                    txbVar.h1(k97.B0(messageObject.k));
                    txbVar.a.a = gw1Var.Da;
                    txbVar.r1 = new uxb(gw1Var, o);
                    gw1Var.presentFragment(txbVar);
                    return;
                }
                return;
            }
            gw1Var.ac();
        } else {
            ArrayList<TLRPC.VideoSize> arrayList = messageObject.k.action.photo.video_sizes;
            if (arrayList != null && !arrayList.isEmpty()) {
                videoSize = df4.y(1000, messageObject.k.action.photo.video_sizes);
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
            if (km1Var.getMessageObject().D == 21 && !messageObject.P3()) {
                if (!messageObject.q) {
                    if (videoSize2 != null) {
                        is5 is5Var = new is5(0, true, true);
                        is5Var.a = gw1Var;
                        is5Var.d();
                        is5Var.c.p1.K0(null, videoSize2, 0L);
                        is5Var.b = new fp1(gw1Var, new TLRPC.FileLocation[1], new TLRPC.FileLocation[1], gw1Var.getUserConfig().e(), (byte) 6);
                        return;
                    }
                    ArrayList arrayList3 = new ArrayList();
                    sr5.j(videoSize, messageObject.k.action.photo);
                    df4 fileLoader = gw1Var.getFileLoader();
                    if (videoSize == null) {
                        TLRPC.Photo photo = messageObject.k.action.photo;
                        fileLoader.getClass();
                        K = df4.K(photo);
                    } else {
                        fileLoader.getClass();
                        K = df4.K(videoSize);
                    }
                    File file = new File(df4.A(4), K.getName());
                    if (!K.exists()) {
                        if (file.exists()) {
                            K = file;
                        } else {
                            return;
                        }
                    }
                    ct6 ct6Var = new ct6(0, K.getAbsolutePath(), 0, false, 0, 0);
                    ct6Var.a = gw1Var.a0.getFieldText();
                    if (videoSize != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ct6Var.b = z;
                    arrayList3.add(ct6Var);
                    PhotoViewer.r0().o1(arrayList3, 0, 1, false, new ju1(this, messageObject, ct6Var), null);
                    if (ct6Var.b) {
                        PhotoViewer.r0().X1(fg6.M0(2131743967, null));
                    } else {
                        PhotoViewer.r0().X1(fg6.M0(2131743970, null));
                    }
                    gs5 gs5Var = new gs5(1, gw1Var.getUserConfig().f());
                    if (videoSize != null) {
                        z2 = true;
                    }
                    gs5Var.e = z2;
                    gs5Var.b = gw1Var.getMessagesController().X1(Long.valueOf(gw1Var.l6));
                    PhotoViewer.r0().G1(gs5Var);
                }
            } else if (videoSize != null) {
                PhotoViewer.r0().k1(videoSize.location, sr5.j(videoSize, messageObject.k.action.photo), gw1Var.fb);
                if (km1Var.getMessageObject().D == 21) {
                    PhotoViewer.r0().X1(fg6.M0(2131743967, null));
                }
            } else if (x != null) {
                PhotoViewer.r0().k1(x.location, sr5.i(x, messageObject.k.action.photo), gw1Var.fb);
                if (km1Var.getMessageObject().D == 21) {
                    PhotoViewer.r0().X1(fg6.M0(2131743970, null));
                }
            } else {
                PhotoViewer.r0().l1(messageObject, null, 0L, 0L, 0L, gw1Var.fb);
            }
        }
    }

    @Override
    public final void p(km1 km1Var, TLRPC.Document document, TLRPC.VideoSize videoSize) {
        int intValue;
        et1 et1Var = this.a.R.Wa;
        FrameLayout frameLayout = et1Var.H;
        HashMap hashMap = et1Var.f;
        Random random = et1Var.h;
        ArrayList arrayList = et1Var.G;
        if (arrayList.size() <= 12 && km1Var.getPhotoImage().E()) {
            float f = km1Var.getPhotoImage().O0;
            float f2 = km1Var.getPhotoImage().N0;
            if (f > 0.0f && f2 > 0.0f) {
                int i = 0;
                int i2 = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    if (((by3) arrayList.get(i3)).p == km1Var.getMessageObject().f1()) {
                        i++;
                        if (((by3) arrayList.get(i3)).r.y() == null || ((by3) arrayList.get(i3)).r.y().u()) {
                            return;
                        }
                    }
                    if (((by3) arrayList.get(i3)).q != null && document != null && ((by3) arrayList.get(i3)).q.id == document.id) {
                        i2++;
                    }
                }
                if (i < 4) {
                    by3 by3Var = new by3();
                    by3Var.h = true;
                    if (!by3Var.i) {
                        by3Var.f = ((random.nextInt() % 101) / 100.0f) * (f2 / 4.0f);
                        by3Var.g = ((random.nextInt() % 101) / 100.0f) * (f / 4.0f);
                    }
                    by3Var.p = km1Var.getMessageObject().f1();
                    by3Var.m = true;
                    ImageReceiver imageReceiver = by3Var.r;
                    imageReceiver.u0 = true;
                    int f3 = cy3.f();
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
                        imageReceiver.w1 = to9.l(sb, by3Var.p, "_");
                    }
                    by3Var.q = document;
                    by3Var.r.d0(sr5.d(videoSize, document), xg4.m(f3, f3, "_"), null, "tgs", et1Var.c, 1);
                    imageReceiver.m0(Integer.MAX_VALUE);
                    imageReceiver.M(0);
                    if (imageReceiver.y() != null) {
                        if (by3Var.h) {
                            imageReceiver.y().J(0, false, true);
                        }
                        imageReceiver.y().start();
                    }
                    arrayList.add(by3Var);
                    if (et1Var.n) {
                        imageReceiver.I();
                        imageReceiver.p0(frameLayout);
                    }
                    frameLayout.invalidate();
                }
            }
        }
    }

    @Override
    public final e v() {
        return this.a.R;
    }

    @Override
    public final void x(km1 km1Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
        this.a.R.o6(km1Var, reactionCount, z, f, f2);
    }

    @Override
    public final void y(km1 km1Var, int i) {
        wj7 wj7Var = new wj7(this, km1Var, i, (byte) 13);
        gw1 gw1Var = this.a.R;
        if (gw1Var.D0.O) {
            gw1Var.Lb(false, true, true);
            ul.f3(wj7Var, 80L);
            return;
        }
        wj7Var.run();
    }

    @Override
    public final void w(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
    }
}
