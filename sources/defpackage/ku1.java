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
public final class ku1 implements im1 {
    public final pu1 a;

    public ku1(pu1 pu1Var) {
        this.a = pu1Var;
    }

    @Override
    public final void A(long j) {
        gw1 gw1Var = this.a.R;
        int i = gw1.Pd;
        gw1Var.Ba(j);
    }

    @Override
    public final void F(lm1 lm1Var) {
        gw1 gw1Var = this.a.R;
        bb7 messageObject = lm1Var.getMessageObject();
        if (messageObject != null && messageObject.D == 22 && !lm1Var.getMessageObject().Q3() && lm1Var.getMessageObject().a5() && lm1Var.getMessageObject().U2()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, gw1Var.getResourceProvider(), gw1Var.getParentActivity());
            String M0 = ii6.M0(2131745926, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = ii6.M0(2131745927, null);
            alertDialog$Builder.j(ii6.M0(2131745963, null), new ff1(this, (byte) 11));
            alertDialog$Builder.g(ii6.M0(2131752564, null), null);
            gw1Var.showDialog(deVar);
            TextView textView = (TextView) deVar.d(-1);
            if (textView != null) {
                gzb.X(textView, eyb.k7, gw1Var.getResourceProvider());
            }
        }
    }

    @Override
    public final void I(lm1 lm1Var) {
        gw1 gw1Var = this.a.R;
        if (gw1Var.A0 != null && gw1Var.D0 != null) {
            ViewParent parent = lm1Var.getParent();
            es1 es1Var = gw1Var.A0;
            if (parent == es1Var) {
                es1Var.getClass();
                int T = RecyclerView.T(lm1Var);
                if (T != -1) {
                    gw1Var.D0.g(T);
                }
            }
        }
    }

    @Override
    public final void L(lm1 lm1Var) {
        gw1 gw1Var = this.a.R;
        bb7 messageObject = lm1Var.getMessageObject();
        if (messageObject == null || gw1Var.g2 == null) {
            return;
        }
        if (bf2.p0(gw1Var.e)) {
            gw1Var.g2.k(bb7.v1(messageObject.k), true);
        } else {
            gw1Var.g2.k(messageObject.Z1(), true);
        }
    }

    @Override
    public final void M(vb2 vb2Var, TLRPC.Document document, TLRPC.VideoSize videoSize) {
        int intValue;
        gt1 gt1Var = this.a.R.Za;
        FrameLayout frameLayout = gt1Var.H;
        HashMap hashMap = gt1Var.f;
        Random random = gt1Var.h;
        ArrayList arrayList = gt1Var.G;
        if (arrayList.size() <= 12 && vb2Var.getPhotoImage().E()) {
            float f = vb2Var.getPhotoImage().O0;
            float f2 = vb2Var.getPhotoImage().N0;
            if (f > 0.0f && f2 > 0.0f) {
                int i = 0;
                int i2 = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    if (((uy3) arrayList.get(i3)).p == vb2Var.getMessageObject().f1()) {
                        i++;
                        if (((uy3) arrayList.get(i3)).r.y() == null || ((uy3) arrayList.get(i3)).r.y().u()) {
                            return;
                        }
                    }
                    if (((uy3) arrayList.get(i3)).q != null && document != null && ((uy3) arrayList.get(i3)).q.id == document.id) {
                        i2++;
                    }
                }
                if (i < 4) {
                    uy3 uy3Var = new uy3();
                    uy3Var.h = true;
                    if (!uy3Var.i) {
                        uy3Var.f = ((random.nextInt() % 101) / 100.0f) * (f2 / 4.0f);
                        uy3Var.g = ((random.nextInt() % 101) / 100.0f) * (f / 4.0f);
                    }
                    uy3Var.p = vb2Var.getMessageObject().f1();
                    uy3Var.m = true;
                    ImageReceiver imageReceiver = uy3Var.r;
                    imageReceiver.u0 = true;
                    int f3 = vy3.f();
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
                        imageReceiver.w1 = qs9.k(sb, uy3Var.p, "_");
                    }
                    uy3Var.q = document;
                    uy3Var.r.d0(tt5.d(videoSize, document), jo4.m(f3, f3, "_"), null, "tgs", gt1Var.c, 1);
                    imageReceiver.m0(Integer.MAX_VALUE);
                    imageReceiver.M(0);
                    if (imageReceiver.y() != null) {
                        if (uy3Var.h) {
                            imageReceiver.y().J(0, false, true);
                        }
                        imageReceiver.y().start();
                    }
                    arrayList.add(uy3Var);
                    if (gt1Var.n) {
                        imageReceiver.I();
                        imageReceiver.p0(frameLayout);
                    }
                    frameLayout.invalidate();
                }
            }
        }
    }

    @Override
    public final void O(lm1 lm1Var, TLRPC.TL_premiumGiftOption tL_premiumGiftOption, String str) {
        int i;
        gw1 gw1Var = this.a.R;
        if (str == null) {
            i = ((e) gw1Var).currentAccount;
            fu8 fu8Var = new fu8(gw1Var, i, gw1Var.h(), new i25(tL_premiumGiftOption), null, gw1Var.Ga);
            fu8Var.A2 = false;
            fu8Var.T1 = lm1Var.getMessageObject().P3();
            gw1Var.showDialog(fu8Var);
            return;
        }
        b(lm1Var);
        u11 u11Var = gw1Var.Bc;
        tu8 tu8Var = tu8.J2;
        m05.U0(LaunchActivity.Q(), str, u11Var);
    }

    @Override
    public final boolean S(lm1 lm1Var, float f, float f2) {
        boolean z;
        gw1 gw1Var = this.a.R;
        z = ((e) gw1Var).inPreviewMode;
        if (z) {
            return false;
        }
        return gw1Var.X5(lm1Var, false, false, f, f2, true, true, false);
    }

    @Override
    public final long a() {
        return 0L;
    }

    public final void b(lm1 lm1Var) {
        hu1 hu1Var;
        gw1 gw1Var = this.a.R;
        u11 u11Var = gw1Var.Bc;
        if (u11Var != null) {
            u11Var.a(true);
        }
        if (lm1Var.getMessageObject() == null) {
            hu1Var = null;
        } else {
            hu1Var = new hu1(this, lm1Var);
        }
        gw1Var.Bc = hu1Var;
    }

    @Override
    public final long c() {
        return this.a.R.c();
    }

    @Override
    public final boolean m() {
        return false;
    }

    @Override
    public final void n(lm1 lm1Var) {
        hs1 hs1Var;
        gw1 gw1Var = this.a.R;
        bb7 messageObject = lm1Var.getMessageObject();
        if (messageObject == null) {
            return;
        }
        messageObject.M1 = true;
        es1 es1Var = gw1Var.A0;
        if (es1Var != null && (hs1Var = gw1Var.C0) != null && hs1Var.y < 0) {
            int childCount = es1Var.getChildCount() - 1;
            while (true) {
                if (childCount < 0) {
                    break;
                }
                View childAt = gw1Var.A0.getChildAt(childCount);
                gw1Var.A0.getClass();
                if (RecyclerView.T(childAt) >= 0 && d7e.d(childAt)) {
                    gw1Var.g7(childAt);
                    break;
                }
                childCount--;
            }
        }
        gw1Var.ad(messageObject, false);
    }

    @Override
    public final void o(lm1 lm1Var, String str) {
        b(lm1Var);
        gw1 gw1Var = this.a.R;
        m05.U0(gw1Var, str, gw1Var.Bc);
    }

    @Override
    public final void p(lm1 lm1Var, int i, int i2) {
        ir1 ir1Var = new ir1(this, lm1Var, i, i2, (byte) 1);
        gw1 gw1Var = this.a.R;
        if (gw1Var.D0.O) {
            gw1Var.Ib(false, true, true);
            bm.g3(ir1Var, 80L);
            return;
        }
        ir1Var.run();
    }

    @Override
    public final void s(lm1 lm1Var) {
        TLRPC.VideoSize videoSize;
        TLRPC.VideoSize videoSize2;
        File K;
        boolean z;
        int i;
        TLRPC.WallPaperSettings wallPaperSettings;
        TLRPC.WallPaper wallPaper;
        String str;
        bb7 messageObject = lm1Var.getMessageObject();
        PhotoViewer r0 = PhotoViewer.r0();
        gw1 gw1Var = this.a.R;
        r0.T1(null, gw1Var, gw1Var.Ga);
        boolean z2 = false;
        TLRPC.PhotoSize x = xf4.x(messageObject.p0, 640, false, null, false);
        if (lm1Var.getMessageObject().D == 24) {
            qmb orCreateStoryViewer = gw1Var.getOrCreateStoryViewer();
            es1 es1Var = gw1Var.A0;
            orCreateStoryViewer.getClass();
            bb7 messageObject2 = lm1Var.getMessageObject();
            if (gw1Var.getParentActivity() != null && messageObject2.D == 24) {
                TLRPC.MessageMedia messageMedia = messageObject2.k.media;
                TL_stories.StoryItem storyItem = messageMedia.storyItem;
                storyItem.dialogId = si3.n(messageMedia.peer);
                storyItem.messageId = messageObject2.f1();
                orCreateStoryViewer.J(gw1Var.getParentActivity(), messageObject2.k.media.storyItem, kgb.a(es1Var));
            }
        } else if (lm1Var.getMessageObject().D == 22) {
            i = ((e) gw1Var).currentAccount;
            mj7 s1 = mj7.s1(i);
            if (lm1Var.h0() && messageObject.f1() < 0 && (str = s1.L2) != null && TextUtils.equals(messageObject.k.action.wallpaper.uploadingImage, str)) {
                zxb zxbVar = s1.M2;
                if (zxbVar != null) {
                    if (zxbVar.s != null) {
                        for (int i2 = 0; i2 < s1.M2.s.size(); i2++) {
                            ConnectionsManager.getInstance(s1.currentAccount).cancelRequest(((Integer) s1.M2.s.get(i2)).intValue(), true);
                        }
                    }
                    xf4.H(s1.currentAccount).b(s1.L2, false);
                    long j = s1.M2.n;
                    int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                    if (i3 != 0) {
                        if (i3 >= 0) {
                            TLRPC.UserFull Y1 = s1.Y1(j);
                            if (Y1 != null) {
                                Y1.wallpaper = s1.M2.t;
                                sv7.f(s1.currentAccount).k(70, Long.valueOf(s1.M2.n), Y1);
                            }
                        } else {
                            TLRPC.ChatFull N0 = s1.N0(-j);
                            if (N0 != null) {
                                N0.wallpaper = s1.M2.t;
                                sv7 f = sv7.f(s1.currentAccount);
                                Boolean bool = Boolean.FALSE;
                                f.k(33, N0, 0, bool, bool);
                            }
                        }
                    }
                    s1.M2 = null;
                    s1.L2 = null;
                }
                gw1Var.Ya(messageObject);
            } else if (lm1Var.V()) {
                TLRPC.MessageAction messageAction = messageObject.k.action;
                if (messageAction instanceof TLRPC.TL_messageActionSetChatWallPaper) {
                    TLRPC.WallPaper wallPaper2 = ((TLRPC.TL_messageActionSetChatWallPaper) messageAction).wallpaper;
                    if (!wallPaper2.pattern && wallPaper2.document != null) {
                        wallPaper = wallPaper2;
                    } else {
                        String str2 = wallPaper2.slug;
                        TLRPC.WallPaperSettings wallPaperSettings2 = wallPaper2.settings;
                        b7d b7dVar = new b7d(str2, wallPaperSettings2.background_color, wallPaperSettings2.second_background_color, wallPaperSettings2.third_background_color, wallPaperSettings2.fourth_background_color, bm.t1(wallPaperSettings2.rotation, false), wallPaperSettings.intensity / 100.0f, wallPaper2.settings.motion);
                        wallPaper = b7dVar;
                        if (wallPaper2 instanceof TLRPC.TL_wallPaper) {
                            b7dVar.g = (TLRPC.TL_wallPaper) wallPaper2;
                            wallPaper = b7dVar;
                        }
                    }
                    boolean o = eyb.I.o();
                    i0c i0cVar = new i0c(wallPaper, gw1Var, o);
                    TLRPC.WallPaperSettings wallPaperSettings3 = wallPaper2.settings;
                    if (wallPaperSettings3 != null) {
                        boolean z3 = wallPaperSettings3.blur;
                        boolean z4 = wallPaperSettings3.motion;
                        i0cVar.H1 = z3;
                        i0cVar.G1 = z4;
                        i0cVar.p1 = wallPaperSettings3.intensity / 100.0f;
                    }
                    i0cVar.s0 = messageObject;
                    i0cVar.i1(bb7.B0(messageObject.k));
                    i0cVar.a.a = gw1Var.Ga;
                    i0cVar.r1 = new j0c(gw1Var, o);
                    gw1Var.presentFragment(i0cVar);
                }
            } else {
                gw1Var.Yb();
            }
        } else {
            ArrayList<TLRPC.VideoSize> arrayList = messageObject.k.action.photo.video_sizes;
            if (arrayList != null && !arrayList.isEmpty()) {
                videoSize = xf4.y(1000, messageObject.k.action.photo.video_sizes);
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
            if (lm1Var.getMessageObject().D == 21 && !messageObject.Q3()) {
                if (!messageObject.q) {
                    if (videoSize2 != null) {
                        ju5 ju5Var = new ju5(0, true, true);
                        ju5Var.a = gw1Var;
                        ju5Var.d();
                        ju5Var.c.p1.R0(null, videoSize2, 0L);
                        ju5Var.b = new fp1(gw1Var, new TLRPC.FileLocation[1], new TLRPC.FileLocation[1], gw1Var.getUserConfig().e(), (byte) 6);
                        return;
                    }
                    ArrayList arrayList3 = new ArrayList();
                    tt5.j(videoSize, messageObject.k.action.photo);
                    xf4 fileLoader = gw1Var.getFileLoader();
                    if (videoSize == null) {
                        TLRPC.Photo photo = messageObject.k.action.photo;
                        fileLoader.getClass();
                        K = xf4.K(photo);
                    } else {
                        fileLoader.getClass();
                        K = xf4.K(videoSize);
                    }
                    File file = new File(xf4.A(4), K.getName());
                    if (!K.exists()) {
                        if (file.exists()) {
                            K = file;
                        } else {
                            return;
                        }
                    }
                    uu6 uu6Var = new uu6(0, K.getAbsolutePath(), 0, false, 0, 0);
                    uu6Var.a = gw1Var.a0.getFieldText();
                    if (videoSize != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    uu6Var.b = z;
                    arrayList3.add(uu6Var);
                    PhotoViewer.r0().o1(arrayList3, 0, 1, false, new ju1(this, messageObject, uu6Var), null);
                    if (uu6Var.b) {
                        PhotoViewer.r0().X1(ii6.M0(2131743928, null));
                    } else {
                        PhotoViewer.r0().X1(ii6.M0(2131743931, null));
                    }
                    hu5 hu5Var = new hu5(1, gw1Var.getUserConfig().f());
                    if (videoSize != null) {
                        z2 = true;
                    }
                    hu5Var.e = z2;
                    hu5Var.b = gw1Var.getMessagesController().X1(Long.valueOf(gw1Var.l6));
                    PhotoViewer.r0().G1(hu5Var);
                }
            } else if (videoSize != null) {
                PhotoViewer.r0().k1(videoSize.location, tt5.j(videoSize, messageObject.k.action.photo), gw1Var.ib);
                if (lm1Var.getMessageObject().D == 21) {
                    PhotoViewer.r0().X1(ii6.M0(2131743928, null));
                }
            } else if (x != null) {
                PhotoViewer.r0().k1(x.location, tt5.i(x, messageObject.k.action.photo), gw1Var.ib);
                if (lm1Var.getMessageObject().D == 21) {
                    PhotoViewer.r0().X1(ii6.M0(2131743931, null));
                }
            } else {
                PhotoViewer.r0().l1(messageObject, null, 0L, 0L, 0L, gw1Var.ib);
            }
        }
    }

    @Override
    public final e v() {
        return this.a.R;
    }

    @Override
    public final void y(lm1 lm1Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
        this.a.R.n6(lm1Var, reactionCount, z, f, f2);
    }

    @Override
    public final void z(lm1 lm1Var, int i) {
        ql7 ql7Var = new ql7(this, lm1Var, i, (byte) 13);
        gw1 gw1Var = this.a.R;
        if (gw1Var.D0.O) {
            gw1Var.Ib(false, true, true);
            bm.g3(ql7Var, 80L);
            return;
        }
        ql7Var.run();
    }

    @Override
    public final void w(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
    }
}
