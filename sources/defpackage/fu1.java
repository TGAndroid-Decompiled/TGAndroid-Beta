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
public final class fu1 implements bm1 {
    public final ku1 a;

    public fu1(ku1 ku1Var) {
        this.a = ku1Var;
    }

    @Override
    public final void C(em1 em1Var, int i) {
        fj7 fj7Var = new fj7(this, em1Var, i, (byte) 13);
        bw1 bw1Var = this.a.R;
        if (bw1Var.D0.O) {
            bw1Var.Kb(false, true, true);
            ol.e3(fj7Var, 80L);
            return;
        }
        fj7Var.run();
    }

    @Override
    public final void I(long j) {
        bw1 bw1Var = this.a.R;
        int i = bw1.Ed;
        bw1Var.Ea(j);
    }

    @Override
    public final void J(em1 em1Var) {
        bw1 bw1Var = this.a.R;
        t87 messageObject = em1Var.getMessageObject();
        if (messageObject != null && messageObject.D == 22 && !em1Var.getMessageObject().O3() && em1Var.getMessageObject().X4() && em1Var.getMessageObject().S2()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, bw1Var.getResourceProvider(), bw1Var.getParentActivity());
            String M0 = pf6.M0(2131745998, null);
            pd pdVar = alertDialog$Builder.a;
            pdVar.S = M0;
            pdVar.U = pf6.M0(2131745999, null);
            alertDialog$Builder.j(pf6.M0(2131746035, null), new re1(this, (byte) 12));
            alertDialog$Builder.g(pf6.M0(2131752562, null), null);
            bw1Var.showDialog(pdVar);
            TextView textView = (TextView) pdVar.c(-1);
            if (textView != null) {
                vub.X(textView, xtb.q7, bw1Var.getResourceProvider());
            }
        }
    }

    @Override
    public final long a() {
        return 0L;
    }

    public final void b(em1 em1Var) {
        cu1 cu1Var;
        bw1 bw1Var = this.a.R;
        j11 j11Var = bw1Var.tc;
        if (j11Var != null) {
            j11Var.a(true);
        }
        if (em1Var.getMessageObject() == null) {
            cu1Var = null;
        } else {
            cu1Var = new cu1(this, em1Var);
        }
        bw1Var.tc = cu1Var;
    }

    @Override
    public final void b0(em1 em1Var) {
        bw1 bw1Var = this.a.R;
        t87 messageObject = em1Var.getMessageObject();
        if (messageObject == null || bw1Var.g2 == null) {
            return;
        }
        if (ne2.p0(bw1Var.e)) {
            bw1Var.g2.k(t87.u1(messageObject.k), true);
        } else {
            bw1Var.g2.k(messageObject.Y1(), true);
        }
    }

    @Override
    public final long c() {
        return this.a.R.c();
    }

    @Override
    public final void f0(em1 em1Var, TLRPC.TL_premiumGiftOption tL_premiumGiftOption, String str) {
        int i;
        bw1 bw1Var = this.a.R;
        if (str == null) {
            i = ((e) bw1Var).currentAccount;
            qq8 qq8Var = new qq8(bw1Var, i, bw1Var.i(), new yz4(tL_premiumGiftOption), null, bw1Var.Da);
            qq8Var.A2 = false;
            qq8Var.T1 = em1Var.getMessageObject().N3();
            bw1Var.showDialog(qq8Var);
            return;
        }
        b(em1Var);
        j11 j11Var = bw1Var.tc;
        dr8 dr8Var = dr8.J2;
        cz4.U0(LaunchActivity.Q(), str, j11Var);
    }

    @Override
    public final boolean g() {
        return false;
    }

    @Override
    public final void i(em1 em1Var) {
        zr1 zr1Var;
        bw1 bw1Var = this.a.R;
        t87 messageObject = em1Var.getMessageObject();
        if (messageObject == null) {
            return;
        }
        messageObject.M1 = true;
        wr1 wr1Var = bw1Var.A0;
        if (wr1Var != null && (zr1Var = bw1Var.C0) != null && zr1Var.y < 0) {
            int childCount = wr1Var.getChildCount() - 1;
            while (true) {
                if (childCount < 0) {
                    break;
                }
                View childAt = bw1Var.A0.getChildAt(childCount);
                bw1Var.A0.getClass();
                if (RecyclerView.S(childAt) >= 0) {
                    if (childAt instanceof ld2) {
                        if (((ld2) childAt).getCurrentMessagesGroup() == null) {
                            bw1Var.h7(childAt);
                            break;
                        }
                    } else if (childAt instanceof em1) {
                        bw1Var.h7(childAt);
                        break;
                    }
                }
                childCount--;
            }
        }
        bw1Var.Zc(messageObject, false);
    }

    @Override
    public final boolean i0(em1 em1Var, float f, float f2) {
        boolean z;
        bw1 bw1Var = this.a.R;
        z = ((e) bw1Var).inPreviewMode;
        if (z) {
            return false;
        }
        return bw1Var.Y5(em1Var, false, false, f, f2, true, true, false);
    }

    @Override
    public final void k(em1 em1Var, String str) {
        b(em1Var);
        bw1 bw1Var = this.a.R;
        cz4.U0(bw1Var, str, bw1Var.tc);
    }

    @Override
    public final void m(em1 em1Var, int i, int i2) {
        br1 br1Var = new br1(this, em1Var, i, i2, (byte) 1);
        bw1 bw1Var = this.a.R;
        if (bw1Var.D0.O) {
            bw1Var.Kb(false, true, true);
            ol.e3(br1Var, 80L);
            return;
        }
        br1Var.run();
    }

    @Override
    public final void n(em1 em1Var) {
        TLRPC.VideoSize videoSize;
        TLRPC.VideoSize videoSize2;
        File J;
        boolean z;
        int i;
        TLRPC.WallPaperSettings wallPaperSettings;
        TLRPC.WallPaper wallPaper;
        String str;
        t87 messageObject = em1Var.getMessageObject();
        PhotoViewer r0 = PhotoViewer.r0();
        bw1 bw1Var = this.a.R;
        r0.T1(null, bw1Var, bw1Var.Da);
        boolean z2 = false;
        TLRPC.PhotoSize x = qe4.x(messageObject.p0, 640, false, null, false);
        if (em1Var.getMessageObject().D == 24) {
            hib orCreateStoryViewer = bw1Var.getOrCreateStoryViewer();
            wr1 wr1Var = bw1Var.A0;
            orCreateStoryViewer.getClass();
            t87 messageObject2 = em1Var.getMessageObject();
            if (bw1Var.getParentActivity() != null && messageObject2.D == 24) {
                TLRPC.MessageMedia messageMedia = messageObject2.k.media;
                TL_stories.StoryItem storyItem = messageMedia.storyItem;
                storyItem.dialogId = uh3.n(messageMedia.peer);
                storyItem.messageId = messageObject2.e1();
                orCreateStoryViewer.J(bw1Var.getParentActivity(), messageObject2.k.media.storyItem, fcb.a(wr1Var));
            }
        } else if (em1Var.getMessageObject().D == 22) {
            i = ((e) bw1Var).currentAccount;
            zg7 s1 = zg7.s1(i);
            RadialProgress2 radialProgress2 = em1Var.K1;
            if (radialProgress2 != null && radialProgress2.i.q == 3 && messageObject.e1() < 0 && (str = s1.J2) != null && TextUtils.equals(messageObject.k.action.wallpaper.uploadingImage, str)) {
                rtb rtbVar = s1.K2;
                if (rtbVar != null) {
                    if (rtbVar.s != null) {
                        for (int i2 = 0; i2 < s1.K2.s.size(); i2++) {
                            ConnectionsManager.getInstance(s1.currentAccount).cancelRequest(((Integer) s1.K2.s.get(i2)).intValue(), true);
                        }
                    }
                    qe4.H(s1.currentAccount).b(s1.J2, false);
                    long j = s1.K2.n;
                    int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                    if (i3 != 0) {
                        if (i3 >= 0) {
                            TLRPC.UserFull Y1 = s1.Y1(j);
                            if (Y1 != null) {
                                Y1.wallpaper = s1.K2.t;
                                es7.f(s1.currentAccount).k(68, Long.valueOf(s1.K2.n), Y1);
                            }
                        } else {
                            TLRPC.ChatFull N0 = s1.N0(-j);
                            if (N0 != null) {
                                N0.wallpaper = s1.K2.t;
                                es7 f = es7.f(s1.currentAccount);
                                Boolean bool = Boolean.FALSE;
                                f.k(31, N0, 0, bool, bool);
                            }
                        }
                    }
                    s1.K2 = null;
                    s1.J2 = null;
                }
                bw1Var.bb(messageObject);
                return;
            }
            t87 t87Var = em1Var.Q0;
            if (t87Var != null && em1Var.X(t87Var) && em1Var.y1 != null) {
                TLRPC.MessageAction messageAction = messageObject.k.action;
                if (messageAction instanceof TLRPC.TL_messageActionSetChatWallPaper) {
                    TLRPC.WallPaper wallPaper2 = ((TLRPC.TL_messageActionSetChatWallPaper) messageAction).wallpaper;
                    if (!wallPaper2.pattern && wallPaper2.document != null) {
                        wallPaper = wallPaper2;
                    } else {
                        String str2 = wallPaper2.slug;
                        TLRPC.WallPaperSettings wallPaperSettings2 = wallPaper2.settings;
                        o2d o2dVar = new o2d(str2, wallPaperSettings2.background_color, wallPaperSettings2.second_background_color, wallPaperSettings2.third_background_color, wallPaperSettings2.fourth_background_color, ol.r1(wallPaperSettings2.rotation, false), wallPaperSettings.intensity / 100.0f, wallPaper2.settings.motion);
                        wallPaper = o2dVar;
                        if (wallPaper2 instanceof TLRPC.TL_wallPaper) {
                            o2dVar.g = (TLRPC.TL_wallPaper) wallPaper2;
                            wallPaper = o2dVar;
                        }
                    }
                    boolean o = xtb.I.o();
                    xvb xvbVar = new xvb(wallPaper, bw1Var, o);
                    TLRPC.WallPaperSettings wallPaperSettings3 = wallPaper2.settings;
                    if (wallPaperSettings3 != null) {
                        boolean z3 = wallPaperSettings3.blur;
                        boolean z4 = wallPaperSettings3.motion;
                        xvbVar.H1 = z3;
                        xvbVar.G1 = z4;
                        xvbVar.p1 = wallPaperSettings3.intensity / 100.0f;
                    }
                    xvbVar.s0 = messageObject;
                    xvbVar.h1(t87.B0(messageObject.k));
                    xvbVar.a.a = bw1Var.Da;
                    xvbVar.r1 = new yvb(bw1Var, o);
                    bw1Var.presentFragment(xvbVar);
                    return;
                }
                return;
            }
            bw1Var.Zb();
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
            if (em1Var.getMessageObject().D == 21 && !messageObject.O3()) {
                if (!messageObject.q) {
                    if (videoSize2 != null) {
                        tr5 tr5Var = new tr5(0, true, true);
                        tr5Var.a = bw1Var;
                        tr5Var.d();
                        tr5Var.c.p1.K0(null, videoSize2, 0L);
                        tr5Var.b = new ko1(bw1Var, new TLRPC.FileLocation[1], new TLRPC.FileLocation[1], bw1Var.getUserConfig().e(), (byte) 6);
                        return;
                    }
                    ArrayList arrayList3 = new ArrayList();
                    dr5.j(videoSize, messageObject.k.action.photo);
                    qe4 fileLoader = bw1Var.getFileLoader();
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
                    ls6 ls6Var = new ls6(0, J.getAbsolutePath(), 0, false, 0, 0);
                    ls6Var.a = bw1Var.a0.getFieldText();
                    if (videoSize != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ls6Var.b = z;
                    arrayList3.add(ls6Var);
                    PhotoViewer.r0().o1(arrayList3, 0, 1, false, new eu1(this, messageObject, ls6Var), null);
                    if (ls6Var.b) {
                        PhotoViewer.r0().X1(pf6.M0(2131744011, null));
                    } else {
                        PhotoViewer.r0().X1(pf6.M0(2131744014, null));
                    }
                    rr5 rr5Var = new rr5(1, bw1Var.getUserConfig().f());
                    if (videoSize != null) {
                        z2 = true;
                    }
                    rr5Var.e = z2;
                    rr5Var.b = bw1Var.getMessagesController().X1(Long.valueOf(bw1Var.l6));
                    PhotoViewer.r0().G1(rr5Var);
                }
            } else if (videoSize != null) {
                PhotoViewer.r0().k1(videoSize.location, dr5.j(videoSize, messageObject.k.action.photo), bw1Var.fb);
                if (em1Var.getMessageObject().D == 21) {
                    PhotoViewer.r0().X1(pf6.M0(2131744011, null));
                }
            } else if (x != null) {
                PhotoViewer.r0().k1(x.location, dr5.i(x, messageObject.k.action.photo), bw1Var.fb);
                if (em1Var.getMessageObject().D == 21) {
                    PhotoViewer.r0().X1(pf6.M0(2131744014, null));
                }
            } else {
                PhotoViewer.r0().l1(messageObject, null, 0L, 0L, 0L, bw1Var.fb);
            }
        }
    }

    @Override
    public final void q(em1 em1Var, TLRPC.Document document, TLRPC.VideoSize videoSize) {
        int intValue;
        ys1 ys1Var = this.a.R.Wa;
        FrameLayout frameLayout = ys1Var.H;
        HashMap hashMap = ys1Var.f;
        Random random = ys1Var.h;
        ArrayList arrayList = ys1Var.G;
        if (arrayList.size() <= 12 && em1Var.getPhotoImage().E()) {
            float f = em1Var.getPhotoImage().O0;
            float f2 = em1Var.getPhotoImage().N0;
            if (f > 0.0f && f2 > 0.0f) {
                int i = 0;
                int i2 = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    if (((vx3) arrayList.get(i3)).p == em1Var.getMessageObject().e1()) {
                        i++;
                        if (((vx3) arrayList.get(i3)).r.y() == null || ((vx3) arrayList.get(i3)).r.y().t()) {
                            return;
                        }
                    }
                    if (((vx3) arrayList.get(i3)).q != null && document != null && ((vx3) arrayList.get(i3)).q.id == document.id) {
                        i2++;
                    }
                }
                if (i < 4) {
                    vx3 vx3Var = new vx3();
                    vx3Var.h = true;
                    if (!vx3Var.i) {
                        vx3Var.f = ((random.nextInt() % 101) / 100.0f) * (f2 / 4.0f);
                        vx3Var.g = ((random.nextInt() % 101) / 100.0f) * (f / 4.0f);
                    }
                    vx3Var.p = em1Var.getMessageObject().e1();
                    vx3Var.m = true;
                    ImageReceiver imageReceiver = vx3Var.r;
                    imageReceiver.u0 = true;
                    int f3 = wx3.f();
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
                        imageReceiver.w1 = dn9.l(sb, vx3Var.p, "_");
                    }
                    vx3Var.q = document;
                    vx3Var.r.d0(dr5.d(videoSize, document), jg4.m(f3, f3, "_"), null, "tgs", ys1Var.c, 1);
                    imageReceiver.m0(Integer.MAX_VALUE);
                    imageReceiver.M(0);
                    if (imageReceiver.y() != null) {
                        if (vx3Var.h) {
                            imageReceiver.y().I(0, false, true);
                        }
                        imageReceiver.y().start();
                    }
                    arrayList.add(vx3Var);
                    if (ys1Var.n) {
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
    public final void y(em1 em1Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
        this.a.R.o6(em1Var, reactionCount, z, f, f2);
    }

    @Override
    public final void x(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
    }
}
