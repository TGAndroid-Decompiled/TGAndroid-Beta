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
public final class gu1 implements cm1 {
    public final lu1 a;

    public gu1(lu1 lu1Var) {
        this.a = lu1Var;
    }

    @Override
    public final void C(fm1 fm1Var, int i) {
        fj7 fj7Var = new fj7(this, fm1Var, i, (byte) 13);
        cw1 cw1Var = this.a.R;
        if (cw1Var.D0.O) {
            cw1Var.Kb(false, true, true);
            pl.f3(fj7Var, 80L);
            return;
        }
        fj7Var.run();
    }

    @Override
    public final void I(long j) {
        cw1 cw1Var = this.a.R;
        int i = cw1.Hd;
        cw1Var.Ea(j);
    }

    @Override
    public final void J(fm1 fm1Var) {
        cw1 cw1Var = this.a.R;
        u87 messageObject = fm1Var.getMessageObject();
        if (messageObject != null && messageObject.D == 22 && !fm1Var.getMessageObject().P3() && fm1Var.getMessageObject().Y4() && fm1Var.getMessageObject().T2()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, cw1Var.getResourceProvider(), cw1Var.getParentActivity());
            String M0 = qf6.M0(2131745998, null);
            qd qdVar = alertDialog$Builder.a;
            qdVar.S = M0;
            qdVar.U = qf6.M0(2131745999, null);
            alertDialog$Builder.j(qf6.M0(2131746035, null), new se1(this, (byte) 12));
            alertDialog$Builder.g(qf6.M0(2131752562, null), null);
            cw1Var.showDialog(qdVar);
            TextView textView = (TextView) qdVar.c(-1);
            if (textView != null) {
                uub.X(textView, wtb.q7, cw1Var.getResourceProvider());
            }
        }
    }

    @Override
    public final long a() {
        return 0L;
    }

    public final void b(fm1 fm1Var) {
        du1 du1Var;
        cw1 cw1Var = this.a.R;
        k11 k11Var = cw1Var.tc;
        if (k11Var != null) {
            k11Var.a(true);
        }
        if (fm1Var.getMessageObject() == null) {
            du1Var = null;
        } else {
            du1Var = new du1(this, fm1Var);
        }
        cw1Var.tc = du1Var;
    }

    @Override
    public final void b0(fm1 fm1Var) {
        cw1 cw1Var = this.a.R;
        u87 messageObject = fm1Var.getMessageObject();
        if (messageObject == null || cw1Var.g2 == null) {
            return;
        }
        if (oe2.p0(cw1Var.e)) {
            cw1Var.g2.k(u87.v1(messageObject.k), true);
        } else {
            cw1Var.g2.k(messageObject.Z1(), true);
        }
    }

    @Override
    public final long c() {
        return this.a.R.c();
    }

    @Override
    public final void f0(fm1 fm1Var, TLRPC.TL_premiumGiftOption tL_premiumGiftOption, String str) {
        int i;
        cw1 cw1Var = this.a.R;
        if (str == null) {
            i = ((e) cw1Var).currentAccount;
            qq8 qq8Var = new qq8(cw1Var, i, cw1Var.i(), new zz4(tL_premiumGiftOption), null, cw1Var.Da);
            qq8Var.A2 = false;
            qq8Var.T1 = fm1Var.getMessageObject().O3();
            cw1Var.showDialog(qq8Var);
            return;
        }
        b(fm1Var);
        k11 k11Var = cw1Var.tc;
        dr8 dr8Var = dr8.J2;
        dz4.U0(LaunchActivity.Q(), str, k11Var);
    }

    @Override
    public final boolean g() {
        return false;
    }

    @Override
    public final void i(fm1 fm1Var) {
        as1 as1Var;
        cw1 cw1Var = this.a.R;
        u87 messageObject = fm1Var.getMessageObject();
        if (messageObject == null) {
            return;
        }
        messageObject.M1 = true;
        xr1 xr1Var = cw1Var.A0;
        if (xr1Var != null && (as1Var = cw1Var.C0) != null && as1Var.y < 0) {
            int childCount = xr1Var.getChildCount() - 1;
            while (true) {
                if (childCount < 0) {
                    break;
                }
                View childAt = cw1Var.A0.getChildAt(childCount);
                cw1Var.A0.getClass();
                if (RecyclerView.S(childAt) >= 0) {
                    if (childAt instanceof md2) {
                        if (((md2) childAt).getCurrentMessagesGroup() == null) {
                            cw1Var.h7(childAt);
                            break;
                        }
                    } else if (childAt instanceof fm1) {
                        cw1Var.h7(childAt);
                        break;
                    }
                }
                childCount--;
            }
        }
        cw1Var.Zc(messageObject, false);
    }

    @Override
    public final boolean i0(fm1 fm1Var, float f, float f2) {
        boolean z;
        cw1 cw1Var = this.a.R;
        z = ((e) cw1Var).inPreviewMode;
        if (z) {
            return false;
        }
        return cw1Var.Y5(fm1Var, false, false, f, f2, true, true, false);
    }

    @Override
    public final void k(fm1 fm1Var, String str) {
        b(fm1Var);
        cw1 cw1Var = this.a.R;
        dz4.U0(cw1Var, str, cw1Var.tc);
    }

    @Override
    public final void m(fm1 fm1Var, int i, int i2) {
        cr1 cr1Var = new cr1(this, fm1Var, i, i2, (byte) 1);
        cw1 cw1Var = this.a.R;
        if (cw1Var.D0.O) {
            cw1Var.Kb(false, true, true);
            pl.f3(cr1Var, 80L);
            return;
        }
        cr1Var.run();
    }

    @Override
    public final void n(fm1 fm1Var) {
        TLRPC.VideoSize videoSize;
        TLRPC.VideoSize videoSize2;
        File J;
        boolean z;
        int i;
        TLRPC.WallPaperSettings wallPaperSettings;
        TLRPC.WallPaper wallPaper;
        String str;
        u87 messageObject = fm1Var.getMessageObject();
        PhotoViewer r0 = PhotoViewer.r0();
        cw1 cw1Var = this.a.R;
        r0.T1(null, cw1Var, cw1Var.Da);
        boolean z2 = false;
        TLRPC.PhotoSize x = qe4.x(messageObject.p0, 640, false, null, false);
        if (fm1Var.getMessageObject().D == 24) {
            hib orCreateStoryViewer = cw1Var.getOrCreateStoryViewer();
            xr1 xr1Var = cw1Var.A0;
            orCreateStoryViewer.getClass();
            u87 messageObject2 = fm1Var.getMessageObject();
            if (cw1Var.getParentActivity() != null && messageObject2.D == 24) {
                TLRPC.MessageMedia messageMedia = messageObject2.k.media;
                TL_stories.StoryItem storyItem = messageMedia.storyItem;
                storyItem.dialogId = vh3.n(messageMedia.peer);
                storyItem.messageId = messageObject2.f1();
                orCreateStoryViewer.J(cw1Var.getParentActivity(), messageObject2.k.media.storyItem, fcb.a(xr1Var));
            }
        } else if (fm1Var.getMessageObject().D == 22) {
            i = ((e) cw1Var).currentAccount;
            ah7 s1 = ah7.s1(i);
            RadialProgress2 radialProgress2 = fm1Var.K1;
            if (radialProgress2 != null && radialProgress2.i.q == 3 && messageObject.f1() < 0 && (str = s1.L2) != null && TextUtils.equals(messageObject.k.action.wallpaper.uploadingImage, str)) {
                rtb rtbVar = s1.M2;
                if (rtbVar != null) {
                    if (rtbVar.s != null) {
                        for (int i2 = 0; i2 < s1.M2.s.size(); i2++) {
                            ConnectionsManager.getInstance(s1.currentAccount).cancelRequest(((Integer) s1.M2.s.get(i2)).intValue(), true);
                        }
                    }
                    qe4.H(s1.currentAccount).b(s1.L2, false);
                    long j = s1.M2.n;
                    int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                    if (i3 != 0) {
                        if (i3 >= 0) {
                            TLRPC.UserFull Y1 = s1.Y1(j);
                            if (Y1 != null) {
                                Y1.wallpaper = s1.M2.t;
                                es7.f(s1.currentAccount).k(68, Long.valueOf(s1.M2.n), Y1);
                            }
                        } else {
                            TLRPC.ChatFull N0 = s1.N0(-j);
                            if (N0 != null) {
                                N0.wallpaper = s1.M2.t;
                                es7 f = es7.f(s1.currentAccount);
                                Boolean bool = Boolean.FALSE;
                                f.k(31, N0, 0, bool, bool);
                            }
                        }
                    }
                    s1.M2 = null;
                    s1.L2 = null;
                }
                cw1Var.bb(messageObject);
                return;
            }
            u87 u87Var = fm1Var.Q0;
            if (u87Var != null && fm1Var.X(u87Var) && fm1Var.y1 != null) {
                TLRPC.MessageAction messageAction = messageObject.k.action;
                if (messageAction instanceof TLRPC.TL_messageActionSetChatWallPaper) {
                    TLRPC.WallPaper wallPaper2 = ((TLRPC.TL_messageActionSetChatWallPaper) messageAction).wallpaper;
                    if (!wallPaper2.pattern && wallPaper2.document != null) {
                        wallPaper = wallPaper2;
                    } else {
                        String str2 = wallPaper2.slug;
                        TLRPC.WallPaperSettings wallPaperSettings2 = wallPaper2.settings;
                        o2d o2dVar = new o2d(str2, wallPaperSettings2.background_color, wallPaperSettings2.second_background_color, wallPaperSettings2.third_background_color, wallPaperSettings2.fourth_background_color, pl.s1(wallPaperSettings2.rotation, false), wallPaperSettings.intensity / 100.0f, wallPaper2.settings.motion);
                        wallPaper = o2dVar;
                        if (wallPaper2 instanceof TLRPC.TL_wallPaper) {
                            o2dVar.g = (TLRPC.TL_wallPaper) wallPaper2;
                            wallPaper = o2dVar;
                        }
                    }
                    boolean o = wtb.I.o();
                    wvb wvbVar = new wvb(wallPaper, cw1Var, o);
                    TLRPC.WallPaperSettings wallPaperSettings3 = wallPaper2.settings;
                    if (wallPaperSettings3 != null) {
                        boolean z3 = wallPaperSettings3.blur;
                        boolean z4 = wallPaperSettings3.motion;
                        wvbVar.H1 = z3;
                        wvbVar.G1 = z4;
                        wvbVar.p1 = wallPaperSettings3.intensity / 100.0f;
                    }
                    wvbVar.s0 = messageObject;
                    wvbVar.h1(u87.B0(messageObject.k));
                    wvbVar.a.a = cw1Var.Da;
                    wvbVar.r1 = new xvb(cw1Var, o);
                    cw1Var.presentFragment(wvbVar);
                    return;
                }
                return;
            }
            cw1Var.Zb();
        } else {
            ArrayList<TLRPC.VideoSize> arrayList = messageObject.k.action.photo.video_sizes;
            if (arrayList != null && !arrayList.isEmpty()) {
                videoSize = qe4.y(1000, messageObject.k.action.photo.video_sizes);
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
            if (fm1Var.getMessageObject().D == 21 && !messageObject.P3()) {
                if (!messageObject.q) {
                    if (videoSize2 != null) {
                        ur5 ur5Var = new ur5(0, true, true);
                        ur5Var.a = cw1Var;
                        ur5Var.d();
                        ur5Var.c.p1.K0(null, videoSize2, 0L);
                        ur5Var.b = new qo1(cw1Var, new TLRPC.FileLocation[1], new TLRPC.FileLocation[1], cw1Var.getUserConfig().e(), (byte) 6);
                        return;
                    }
                    ArrayList arrayList3 = new ArrayList();
                    er5.j(videoSize, messageObject.k.action.photo);
                    qe4 fileLoader = cw1Var.getFileLoader();
                    if (videoSize == null) {
                        TLRPC.Photo photo = messageObject.k.action.photo;
                        fileLoader.getClass();
                        J = qe4.J(photo);
                    } else {
                        fileLoader.getClass();
                        J = qe4.J(videoSize);
                    }
                    File file = new File(qe4.A(4), J.getName());
                    if (!J.exists()) {
                        if (file.exists()) {
                            J = file;
                        } else {
                            return;
                        }
                    }
                    ms6 ms6Var = new ms6(0, J.getAbsolutePath(), 0, false, 0, 0);
                    ms6Var.a = cw1Var.a0.getFieldText();
                    if (videoSize != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ms6Var.b = z;
                    arrayList3.add(ms6Var);
                    PhotoViewer.r0().o1(arrayList3, 0, 1, false, new fu1(this, messageObject, ms6Var), null);
                    if (ms6Var.b) {
                        PhotoViewer.r0().X1(qf6.M0(2131744008, null));
                    } else {
                        PhotoViewer.r0().X1(qf6.M0(2131744011, null));
                    }
                    sr5 sr5Var = new sr5(1, cw1Var.getUserConfig().f());
                    if (videoSize != null) {
                        z2 = true;
                    }
                    sr5Var.e = z2;
                    sr5Var.b = cw1Var.getMessagesController().X1(Long.valueOf(cw1Var.l6));
                    PhotoViewer.r0().G1(sr5Var);
                }
            } else if (videoSize != null) {
                PhotoViewer.r0().k1(videoSize.location, er5.j(videoSize, messageObject.k.action.photo), cw1Var.fb);
                if (fm1Var.getMessageObject().D == 21) {
                    PhotoViewer.r0().X1(qf6.M0(2131744008, null));
                }
            } else if (x != null) {
                PhotoViewer.r0().k1(x.location, er5.i(x, messageObject.k.action.photo), cw1Var.fb);
                if (fm1Var.getMessageObject().D == 21) {
                    PhotoViewer.r0().X1(qf6.M0(2131744011, null));
                }
            } else {
                PhotoViewer.r0().l1(messageObject, null, 0L, 0L, 0L, cw1Var.fb);
            }
        }
    }

    @Override
    public final void q(fm1 fm1Var, TLRPC.Document document, TLRPC.VideoSize videoSize) {
        int intValue;
        zs1 zs1Var = this.a.R.Wa;
        FrameLayout frameLayout = zs1Var.H;
        HashMap hashMap = zs1Var.f;
        Random random = zs1Var.h;
        ArrayList arrayList = zs1Var.G;
        if (arrayList.size() <= 12 && fm1Var.getPhotoImage().E()) {
            float f = fm1Var.getPhotoImage().O0;
            float f2 = fm1Var.getPhotoImage().N0;
            if (f > 0.0f && f2 > 0.0f) {
                int i = 0;
                int i2 = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    if (((wx3) arrayList.get(i3)).p == fm1Var.getMessageObject().f1()) {
                        i++;
                        if (((wx3) arrayList.get(i3)).r.y() == null || ((wx3) arrayList.get(i3)).r.y().u()) {
                            return;
                        }
                    }
                    if (((wx3) arrayList.get(i3)).q != null && document != null && ((wx3) arrayList.get(i3)).q.id == document.id) {
                        i2++;
                    }
                }
                if (i < 4) {
                    wx3 wx3Var = new wx3();
                    wx3Var.h = true;
                    if (!wx3Var.i) {
                        wx3Var.f = ((random.nextInt() % 101) / 100.0f) * (f2 / 4.0f);
                        wx3Var.g = ((random.nextInt() % 101) / 100.0f) * (f / 4.0f);
                    }
                    wx3Var.p = fm1Var.getMessageObject().f1();
                    wx3Var.m = true;
                    ImageReceiver imageReceiver = wx3Var.r;
                    imageReceiver.u0 = true;
                    int f3 = xx3.f();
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
                        imageReceiver.w1 = ep9.k(sb, wx3Var.p, "_");
                    }
                    wx3Var.q = document;
                    wx3Var.r.d0(er5.d(videoSize, document), en4.m(f3, f3, "_"), null, "tgs", zs1Var.c, 1);
                    imageReceiver.m0(Integer.MAX_VALUE);
                    imageReceiver.M(0);
                    if (imageReceiver.y() != null) {
                        if (wx3Var.h) {
                            imageReceiver.y().J(0, false, true);
                        }
                        imageReceiver.y().start();
                    }
                    arrayList.add(wx3Var);
                    if (zs1Var.n) {
                        imageReceiver.I();
                        imageReceiver.p0(frameLayout);
                    }
                    frameLayout.invalidate();
                }
            }
        }
    }

    @Override
    public final e w() {
        return this.a.R;
    }

    @Override
    public final void y(fm1 fm1Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
        this.a.R.o6(fm1Var, reactionCount, z, f, f2);
    }

    @Override
    public final void x(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
    }
}
