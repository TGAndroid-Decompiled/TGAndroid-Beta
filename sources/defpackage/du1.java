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
public final class du1 implements am1 {
    public final iu1 a;

    public du1(iu1 iu1Var) {
        this.a = iu1Var;
    }

    @Override
    public final void C(dm1 dm1Var, int i) {
        eh7 eh7Var = new eh7(this, dm1Var, i, (byte) 13);
        zv1 zv1Var = this.a.R;
        if (zv1Var.D0.O) {
            zv1Var.Kb(false, true, true);
            hm.d3(eh7Var, 80L);
            return;
        }
        eh7Var.run();
    }

    @Override
    public final void I(long j) {
        zv1 zv1Var = this.a.R;
        int i = zv1.Dd;
        zv1Var.Fa(j);
    }

    @Override
    public final void J(dm1 dm1Var) {
        zv1 zv1Var = this.a.R;
        s67 messageObject = dm1Var.getMessageObject();
        if (messageObject != null && messageObject.D == 22 && !dm1Var.getMessageObject().O3() && dm1Var.getMessageObject().X4() && dm1Var.getMessageObject().S2()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, zv1Var.getResourceProvider(), zv1Var.getParentActivity());
            String M0 = nd6.M0(2131745979, null);
            ie ieVar = alertDialog$Builder.a;
            ieVar.S = M0;
            ieVar.U = nd6.M0(2131745980, null);
            alertDialog$Builder.j(nd6.M0(2131746016, null), new yc1(this, (byte) 14));
            alertDialog$Builder.g(nd6.M0(2131752538, null), null);
            zv1Var.showDialog(ieVar);
            TextView textView = (TextView) ieVar.c(-1);
            if (textView != null) {
                asb.X(textView, brb.q7, zv1Var.getResourceProvider());
            }
        }
    }

    @Override
    public final void X(dm1 dm1Var) {
        zv1 zv1Var = this.a.R;
        s67 messageObject = dm1Var.getMessageObject();
        if (messageObject == null || zv1Var.g2 == null) {
            return;
        }
        if (de2.p0(zv1Var.e)) {
            zv1Var.g2.k(s67.u1(messageObject.k), true);
        } else {
            zv1Var.g2.k(messageObject.Y1(), true);
        }
    }

    @Override
    public final long a() {
        return 0L;
    }

    public final void b(dm1 dm1Var) {
        cv1 cv1Var;
        zv1 zv1Var = this.a.R;
        l11 l11Var = zv1Var.sc;
        if (l11Var != null) {
            l11Var.a(true);
        }
        if (dm1Var.getMessageObject() == null) {
            cv1Var = null;
        } else {
            cv1Var = new cv1(this, dm1Var, (byte) 6);
        }
        zv1Var.sc = cv1Var;
    }

    @Override
    public final long c() {
        return this.a.R.c();
    }

    @Override
    public final void f0(dm1 dm1Var, TLRPC.TL_premiumGiftOption tL_premiumGiftOption, String str) {
        int i;
        zv1 zv1Var = this.a.R;
        if (str == null) {
            i = ((e) zv1Var).currentAccount;
            wn8 wn8Var = new wn8(zv1Var, i, zv1Var.i(), new iy4(tL_premiumGiftOption), null, zv1Var.Ca);
            wn8Var.E2 = false;
            wn8Var.X1 = dm1Var.getMessageObject().N3();
            zv1Var.showDialog(wn8Var);
            return;
        }
        b(dm1Var);
        l11 l11Var = zv1Var.sc;
        jo8 jo8Var = jo8.N2;
        lx4.a1(LaunchActivity.Q(), str, l11Var);
    }

    @Override
    public final boolean h() {
        return false;
    }

    @Override
    public final boolean i0(dm1 dm1Var, float f, float f2) {
        boolean z;
        zv1 zv1Var = this.a.R;
        z = ((e) zv1Var).inPreviewMode;
        if (z) {
            return false;
        }
        return zv1Var.Y5(dm1Var, false, false, f, f2, true, true, false);
    }

    @Override
    public final void j(dm1 dm1Var) {
        zr1 zr1Var;
        zv1 zv1Var = this.a.R;
        s67 messageObject = dm1Var.getMessageObject();
        if (messageObject == null) {
            return;
        }
        messageObject.M1 = true;
        wr1 wr1Var = zv1Var.A0;
        if (wr1Var != null && (zr1Var = zv1Var.C0) != null && zr1Var.y < 0) {
            int childCount = wr1Var.getChildCount() - 1;
            while (true) {
                if (childCount < 0) {
                    break;
                }
                View childAt = zv1Var.A0.getChildAt(childCount);
                zv1Var.A0.getClass();
                if (RecyclerView.S(childAt) >= 0) {
                    if (childAt instanceof bd2) {
                        if (((bd2) childAt).getCurrentMessagesGroup() == null) {
                            zv1Var.i7(childAt);
                            break;
                        }
                    } else if (childAt instanceof dm1) {
                        zv1Var.i7(childAt);
                        break;
                    }
                }
                childCount--;
            }
        }
        zv1Var.ad(messageObject, false);
    }

    @Override
    public final void l(dm1 dm1Var, String str) {
        b(dm1Var);
        zv1 zv1Var = this.a.R;
        lx4.a1(zv1Var, str, zv1Var.sc);
    }

    @Override
    public final void n(dm1 dm1Var, int i, int i2) {
        ar1 ar1Var = new ar1(this, dm1Var, i, i2, (byte) 1);
        zv1 zv1Var = this.a.R;
        if (zv1Var.D0.O) {
            zv1Var.Kb(false, true, true);
            hm.d3(ar1Var, 80L);
            return;
        }
        ar1Var.run();
    }

    @Override
    public final void o(dm1 dm1Var) {
        TLRPC.VideoSize videoSize;
        TLRPC.VideoSize videoSize2;
        File I;
        boolean z;
        int i;
        TLRPC.WallPaperSettings wallPaperSettings;
        TLRPC.WallPaper wallPaper;
        String str;
        s67 messageObject = dm1Var.getMessageObject();
        PhotoViewer r0 = PhotoViewer.r0();
        zv1 zv1Var = this.a.R;
        r0.T1(null, zv1Var, zv1Var.Ca);
        boolean z2 = false;
        TLRPC.PhotoSize w = ad4.w(messageObject.p0, 640, false, null, false);
        if (dm1Var.getMessageObject().D == 24) {
            lfb orCreateStoryViewer = zv1Var.getOrCreateStoryViewer();
            wr1 wr1Var = zv1Var.A0;
            orCreateStoryViewer.getClass();
            s67 messageObject2 = dm1Var.getMessageObject();
            if (zv1Var.getParentActivity() != null && messageObject2.D == 24) {
                TLRPC.MessageMedia messageMedia = messageObject2.k.media;
                TL_stories.StoryItem storyItem = messageMedia.storyItem;
                storyItem.dialogId = fh3.n(messageMedia.peer);
                storyItem.messageId = messageObject2.e1();
                orCreateStoryViewer.J(zv1Var.getParentActivity(), messageObject2.k.media.storyItem, i9b.a(wr1Var));
            }
        } else if (dm1Var.getMessageObject().D == 22) {
            i = ((e) zv1Var).currentAccount;
            ye7 t1 = ye7.t1(i);
            RadialProgress2 radialProgress2 = dm1Var.K1;
            if (radialProgress2 != null && radialProgress2.i.q == 3 && messageObject.e1() < 0 && (str = t1.J2) != null && TextUtils.equals(messageObject.k.action.wallpaper.uploadingImage, str)) {
                vqb vqbVar = t1.K2;
                if (vqbVar != null) {
                    if (vqbVar.s != null) {
                        for (int i2 = 0; i2 < t1.K2.s.size(); i2++) {
                            ConnectionsManager.getInstance(t1.currentAccount).cancelRequest(((Integer) t1.K2.s.get(i2)).intValue(), true);
                        }
                    }
                    ad4.G(t1.currentAccount).b(t1.J2, false);
                    long j = t1.K2.n;
                    int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                    if (i3 != 0) {
                        if (i3 >= 0) {
                            TLRPC.UserFull Z1 = t1.Z1(j);
                            if (Z1 != null) {
                                Z1.wallpaper = t1.K2.t;
                                op7.f(t1.currentAccount).k(68, Long.valueOf(t1.K2.n), Z1);
                            }
                        } else {
                            TLRPC.ChatFull O0 = t1.O0(-j);
                            if (O0 != null) {
                                O0.wallpaper = t1.K2.t;
                                op7 f = op7.f(t1.currentAccount);
                                Boolean bool = Boolean.FALSE;
                                f.k(31, O0, 0, bool, bool);
                            }
                        }
                    }
                    t1.K2 = null;
                    t1.J2 = null;
                }
                zv1Var.bb(messageObject);
                return;
            }
            s67 s67Var = dm1Var.Q0;
            if (s67Var != null && dm1Var.W(s67Var) && dm1Var.y1 != null) {
                TLRPC.MessageAction messageAction = messageObject.k.action;
                if (messageAction instanceof TLRPC.TL_messageActionSetChatWallPaper) {
                    TLRPC.WallPaper wallPaper2 = ((TLRPC.TL_messageActionSetChatWallPaper) messageAction).wallpaper;
                    if (!wallPaper2.pattern && wallPaper2.document != null) {
                        wallPaper = wallPaper2;
                    } else {
                        String str2 = wallPaper2.slug;
                        TLRPC.WallPaperSettings wallPaperSettings2 = wallPaper2.settings;
                        ezc ezcVar = new ezc(str2, wallPaperSettings2.background_color, wallPaperSettings2.second_background_color, wallPaperSettings2.third_background_color, wallPaperSettings2.fourth_background_color, hm.q1(wallPaperSettings2.rotation, false), wallPaperSettings.intensity / 100.0f, wallPaper2.settings.motion);
                        wallPaper = ezcVar;
                        if (wallPaper2 instanceof TLRPC.TL_wallPaper) {
                            ezcVar.g = (TLRPC.TL_wallPaper) wallPaper2;
                            wallPaper = ezcVar;
                        }
                    }
                    boolean o = brb.I.o();
                    ctb ctbVar = new ctb(wallPaper, zv1Var, o);
                    TLRPC.WallPaperSettings wallPaperSettings3 = wallPaper2.settings;
                    if (wallPaperSettings3 != null) {
                        boolean z3 = wallPaperSettings3.blur;
                        boolean z4 = wallPaperSettings3.motion;
                        ctbVar.H1 = z3;
                        ctbVar.G1 = z4;
                        ctbVar.p1 = wallPaperSettings3.intensity / 100.0f;
                    }
                    ctbVar.s0 = messageObject;
                    ctbVar.h1(s67.B0(messageObject.k));
                    ctbVar.a.a = zv1Var.Ca;
                    ctbVar.r1 = new dtb(zv1Var, o);
                    zv1Var.presentFragment(ctbVar);
                    return;
                }
                return;
            }
            zv1Var.ac();
        } else {
            ArrayList<TLRPC.VideoSize> arrayList = messageObject.k.action.photo.video_sizes;
            if (arrayList != null && !arrayList.isEmpty()) {
                videoSize = ad4.x(1000, messageObject.k.action.photo.video_sizes);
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
            if (dm1Var.getMessageObject().D == 21 && !messageObject.O3()) {
                if (!messageObject.q) {
                    if (videoSize2 != null) {
                        up5 up5Var = new up5(0, true, true);
                        up5Var.a = zv1Var;
                        up5Var.d();
                        up5Var.c.d2.v0(null, videoSize2, 0L);
                        up5Var.b = new jo1(zv1Var, new TLRPC.FileLocation[1], new TLRPC.FileLocation[1], zv1Var.getUserConfig().e(), (byte) 5);
                        return;
                    }
                    ArrayList arrayList3 = new ArrayList();
                    ep5.j(videoSize, messageObject.k.action.photo);
                    ad4 fileLoader = zv1Var.getFileLoader();
                    if (videoSize == null) {
                        TLRPC.Photo photo = messageObject.k.action.photo;
                        fileLoader.getClass();
                        I = ad4.I(photo);
                    } else {
                        fileLoader.getClass();
                        I = ad4.I(videoSize);
                    }
                    File file = new File(ad4.z(4), I.getName());
                    if (!I.exists()) {
                        if (file.exists()) {
                            I = file;
                        } else {
                            return;
                        }
                    }
                    lq6 lq6Var = new lq6(0, I.getAbsolutePath(), 0, false, 0, 0);
                    lq6Var.a = zv1Var.a0.getFieldText();
                    if (videoSize != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    lq6Var.b = z;
                    arrayList3.add(lq6Var);
                    PhotoViewer.r0().o1(arrayList3, 0, 1, false, new cu1(this, messageObject, lq6Var), null);
                    if (lq6Var.b) {
                        PhotoViewer.r0().X1(nd6.M0(2131743993, null));
                    } else {
                        PhotoViewer.r0().X1(nd6.M0(2131743996, null));
                    }
                    sp5 sp5Var = new sp5(1, zv1Var.getUserConfig().f());
                    if (videoSize != null) {
                        z2 = true;
                    }
                    sp5Var.e = z2;
                    sp5Var.b = zv1Var.getMessagesController().Y1(Long.valueOf(zv1Var.l6));
                    PhotoViewer.r0().G1(sp5Var);
                }
            } else if (videoSize != null) {
                PhotoViewer.r0().k1(videoSize.location, ep5.j(videoSize, messageObject.k.action.photo), zv1Var.eb);
                if (dm1Var.getMessageObject().D == 21) {
                    PhotoViewer.r0().X1(nd6.M0(2131743993, null));
                }
            } else if (w != null) {
                PhotoViewer.r0().k1(w.location, ep5.i(w, messageObject.k.action.photo), zv1Var.eb);
                if (dm1Var.getMessageObject().D == 21) {
                    PhotoViewer.r0().X1(nd6.M0(2131743996, null));
                }
            } else {
                PhotoViewer.r0().l1(messageObject, null, 0L, 0L, 0L, zv1Var.eb);
            }
        }
    }

    @Override
    public final void r(dm1 dm1Var, TLRPC.Document document, TLRPC.VideoSize videoSize) {
        int intValue;
        ys1 ys1Var = this.a.R.Va;
        FrameLayout frameLayout = ys1Var.H;
        HashMap hashMap = ys1Var.f;
        Random random = ys1Var.h;
        ArrayList arrayList = ys1Var.G;
        if (arrayList.size() <= 12 && dm1Var.getPhotoImage().E()) {
            float f = dm1Var.getPhotoImage().O0;
            float f2 = dm1Var.getPhotoImage().N0;
            if (f > 0.0f && f2 > 0.0f) {
                int i = 0;
                int i2 = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    if (((xw3) arrayList.get(i3)).p == dm1Var.getMessageObject().e1()) {
                        i++;
                        if (((xw3) arrayList.get(i3)).r.y() == null || ((xw3) arrayList.get(i3)).r.y().t()) {
                            return;
                        }
                    }
                    if (((xw3) arrayList.get(i3)).q != null && document != null && ((xw3) arrayList.get(i3)).q.id == document.id) {
                        i2++;
                    }
                }
                if (i < 4) {
                    xw3 xw3Var = new xw3();
                    xw3Var.h = true;
                    if (!xw3Var.i) {
                        xw3Var.f = ((random.nextInt() % 101) / 100.0f) * (f2 / 4.0f);
                        xw3Var.g = ((random.nextInt() % 101) / 100.0f) * (f / 4.0f);
                    }
                    xw3Var.p = dm1Var.getMessageObject().e1();
                    xw3Var.m = true;
                    ImageReceiver imageReceiver = xw3Var.r;
                    imageReceiver.u0 = true;
                    int f3 = yw3.f();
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
                        imageReceiver.w1 = mk9.l(sb, xw3Var.p, "_");
                    }
                    xw3Var.q = document;
                    xw3Var.r.d0(ep5.d(videoSize, document), te4.m(f3, f3, "_"), null, "tgs", ys1Var.c, 1);
                    imageReceiver.m0(Integer.MAX_VALUE);
                    imageReceiver.M(0);
                    if (imageReceiver.y() != null) {
                        if (xw3Var.h) {
                            imageReceiver.y().I(0, false, true);
                        }
                        imageReceiver.y().start();
                    }
                    arrayList.add(xw3Var);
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
    public final void y(dm1 dm1Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
        this.a.R.o6(dm1Var, reactionCount, z, f, f2);
    }

    @Override
    public final void x(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
    }
}
