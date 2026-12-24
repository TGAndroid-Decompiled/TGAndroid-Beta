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
public final class du1 implements fm1 {
    public final iu1 a;

    public du1(iu1 iu1Var) {
        this.a = iu1Var;
    }

    @Override
    public final void A(im1 im1Var) {
        zv1 zv1Var = this.a.R;
        fc7 messageObject = im1Var.getMessageObject();
        if (messageObject != null && messageObject.D == 22 && !im1Var.getMessageObject().Y3() && im1Var.getMessageObject().i5() && im1Var.getMessageObject().c3()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, zv1Var.getResourceProvider(), zv1Var.getParentActivity());
            String M0 = wi6.M0(2131745876, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = wi6.M0(2131745877, null);
            alertDialog$Builder.j(wi6.M0(2131745913, null), new bf1(this, (byte) 11));
            alertDialog$Builder.g(wi6.M0(2131752564, null), null);
            zv1Var.showDialog(deVar);
            TextView textView = (TextView) deVar.d(-1);
            if (textView != null) {
                r1c.X(textView, p0c.k7, zv1Var.getResourceProvider());
            }
        }
    }

    @Override
    public final void I(im1 im1Var) {
        zv1 zv1Var = this.a.R;
        if (zv1Var.B0 != null && zv1Var.E0 != null) {
            ViewParent parent = im1Var.getParent();
            yr1 yr1Var = zv1Var.B0;
            if (parent == yr1Var) {
                yr1Var.getClass();
                int U = RecyclerView.U(im1Var);
                if (U != -1) {
                    zv1Var.E0.g(U);
                }
            }
        }
    }

    @Override
    public final void J(im1 im1Var) {
        zv1 zv1Var = this.a.R;
        fc7 messageObject = im1Var.getMessageObject();
        if (messageObject == null || zv1Var.h2 == null) {
            return;
        }
        if (bf2.p0(zv1Var.e)) {
            zv1Var.h2.k(fc7.y1(messageObject.k), true);
        } else {
            zv1Var.h2.k(messageObject.c2(), true);
        }
    }

    @Override
    public final void M(ub2 ub2Var, TLRPC.Document document, TLRPC.VideoSize videoSize) {
        int intValue;
        zs1 zs1Var = this.a.R.bb;
        FrameLayout frameLayout = zs1Var.H;
        HashMap hashMap = zs1Var.f;
        Random random = zs1Var.h;
        ArrayList arrayList = zs1Var.G;
        if (arrayList.size() <= 12 && ub2Var.getPhotoImage().D()) {
            float f = ub2Var.getPhotoImage().O0;
            float f2 = ub2Var.getPhotoImage().N0;
            if (f > 0.0f && f2 > 0.0f) {
                int i = 0;
                int i2 = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    if (((vy3) arrayList.get(i3)).p == ub2Var.getMessageObject().i1()) {
                        i++;
                        if (((vy3) arrayList.get(i3)).r.x() == null || ((vy3) arrayList.get(i3)).r.x().u()) {
                            return;
                        }
                    }
                    if (((vy3) arrayList.get(i3)).q != null && document != null && ((vy3) arrayList.get(i3)).q.id == document.id) {
                        i2++;
                    }
                }
                if (i < 4) {
                    vy3 vy3Var = new vy3();
                    vy3Var.h = true;
                    if (!vy3Var.i) {
                        vy3Var.f = ((random.nextInt() % 101) / 100.0f) * (f2 / 4.0f);
                        vy3Var.g = ((random.nextInt() % 101) / 100.0f) * (f / 4.0f);
                    }
                    vy3Var.p = ub2Var.getMessageObject().i1();
                    vy3Var.m = true;
                    ImageReceiver imageReceiver = vy3Var.r;
                    imageReceiver.u0 = true;
                    int f3 = wy3.f();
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
                        imageReceiver.v1 = nu9.l(sb, vy3Var.p, "_");
                    }
                    vy3Var.q = document;
                    vy3Var.r.b0(gu5.d(videoSize, document), ho4.m(f3, f3, "_"), null, "tgs", zs1Var.c, 1);
                    imageReceiver.k0(Integer.MAX_VALUE);
                    imageReceiver.L(0);
                    if (imageReceiver.x() != null) {
                        if (vy3Var.h) {
                            imageReceiver.x().J(0, false, true);
                        }
                        imageReceiver.x().start();
                    }
                    arrayList.add(vy3Var);
                    if (zs1Var.n) {
                        imageReceiver.H();
                        imageReceiver.n0(frameLayout);
                    }
                    frameLayout.invalidate();
                }
            }
        }
    }

    @Override
    public final void Q(im1 im1Var, TLRPC.TL_premiumGiftOption tL_premiumGiftOption, String str) {
        int i;
        zv1 zv1Var = this.a.R;
        if (str == null) {
            i = ((e) zv1Var).currentAccount;
            yv8 yv8Var = new yv8(zv1Var, i, zv1Var.i(), new t25(tL_premiumGiftOption), null, zv1Var.Ia);
            yv8Var.A2 = false;
            yv8Var.T1 = im1Var.getMessageObject().X3();
            zv1Var.showDialog(yv8Var);
            return;
        }
        b(im1Var);
        r11 r11Var = zv1Var.Ec;
        mw8 mw8Var = mw8.J2;
        u05.V0(LaunchActivity.R(), str, r11Var);
    }

    @Override
    public final boolean R(im1 im1Var, float f, float f2) {
        boolean z;
        zv1 zv1Var = this.a.R;
        z = ((e) zv1Var).inPreviewMode;
        if (z) {
            return false;
        }
        return zv1Var.X5(im1Var, false, false, f, f2, true, true, false);
    }

    @Override
    public final long a() {
        return 0L;
    }

    public final void b(im1 im1Var) {
        au1 au1Var;
        zv1 zv1Var = this.a.R;
        r11 r11Var = zv1Var.Ec;
        if (r11Var != null) {
            r11Var.a(true);
        }
        if (im1Var.getMessageObject() == null) {
            au1Var = null;
        } else {
            au1Var = new au1(this, im1Var);
        }
        zv1Var.Ec = au1Var;
    }

    @Override
    public final long c() {
        return this.a.R.c();
    }

    @Override
    public final boolean i() {
        return false;
    }

    @Override
    public final void j(im1 im1Var) {
        bs1 bs1Var;
        zv1 zv1Var = this.a.R;
        fc7 messageObject = im1Var.getMessageObject();
        if (messageObject == null) {
            return;
        }
        messageObject.M1 = true;
        yr1 yr1Var = zv1Var.B0;
        if (yr1Var != null && (bs1Var = zv1Var.D0) != null && bs1Var.y < 0) {
            int childCount = yr1Var.getChildCount() - 1;
            while (true) {
                if (childCount < 0) {
                    break;
                }
                View childAt = zv1Var.B0.getChildAt(childCount);
                zv1Var.B0.getClass();
                if (RecyclerView.U(childAt) >= 0 && hae.d(childAt)) {
                    zv1Var.g7(childAt);
                    break;
                }
                childCount--;
            }
        }
        zv1Var.ed(messageObject, false);
    }

    @Override
    public final void l(im1 im1Var, String str) {
        b(im1Var);
        zv1 zv1Var = this.a.R;
        u05.V0(zv1Var, str, zv1Var.Ec);
    }

    @Override
    public final void m(im1 im1Var, int i, int i2) {
        cr1 cr1Var = new cr1(this, im1Var, i, i2, (byte) 1);
        zv1 zv1Var = this.a.R;
        if (zv1Var.E0.O) {
            zv1Var.Lb(false, true, true);
            bm.h3(cr1Var, 80L);
            return;
        }
        cr1Var.run();
    }

    @Override
    public final void n(im1 im1Var) {
        TLRPC.VideoSize videoSize;
        TLRPC.VideoSize videoSize2;
        File L;
        boolean z;
        int i;
        TLRPC.WallPaperSettings wallPaperSettings;
        TLRPC.WallPaper wallPaper;
        String str;
        fc7 messageObject = im1Var.getMessageObject();
        PhotoViewer s0 = PhotoViewer.s0();
        zv1 zv1Var = this.a.R;
        s0.U1(null, zv1Var, zv1Var.Ia);
        boolean z2 = false;
        TLRPC.PhotoSize y = uf4.y(messageObject.p0, 640, false, null, false);
        if (im1Var.getMessageObject().D == 24) {
            qob orCreateStoryViewer = zv1Var.getOrCreateStoryViewer();
            yr1 yr1Var = zv1Var.B0;
            orCreateStoryViewer.getClass();
            fc7 messageObject2 = im1Var.getMessageObject();
            if (zv1Var.getParentActivity() != null && messageObject2.D == 24) {
                TLRPC.MessageMedia messageMedia = messageObject2.k.media;
                TL_stories.StoryItem storyItem = messageMedia.storyItem;
                storyItem.dialogId = qi3.n(messageMedia.peer);
                storyItem.messageId = messageObject2.i1();
                orCreateStoryViewer.J(zv1Var.getParentActivity(), messageObject2.k.media.storyItem, gib.a(yr1Var));
            }
        } else if (im1Var.getMessageObject().D == 22) {
            i = ((e) zv1Var).currentAccount;
            pk7 u1 = pk7.u1(i);
            if (im1Var.h0() && messageObject.i1() < 0 && (str = u1.L2) != null && TextUtils.equals(messageObject.k.action.wallpaper.uploadingImage, str)) {
                j0c j0cVar = u1.M2;
                if (j0cVar != null) {
                    if (j0cVar.s != null) {
                        for (int i2 = 0; i2 < u1.M2.s.size(); i2++) {
                            ConnectionsManager.getInstance(u1.currentAccount).cancelRequest(((Integer) u1.M2.s.get(i2)).intValue(), true);
                        }
                    }
                    uf4.I(u1.currentAccount).b(u1.L2, false);
                    long j = u1.M2.n;
                    int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                    if (i3 != 0) {
                        if (i3 >= 0) {
                            TLRPC.UserFull a2 = u1.a2(j);
                            if (a2 != null) {
                                a2.wallpaper = u1.M2.t;
                                xw7.f(u1.currentAccount).k(70, Long.valueOf(u1.M2.n), a2);
                            }
                        } else {
                            TLRPC.ChatFull N0 = u1.N0(-j);
                            if (N0 != null) {
                                N0.wallpaper = u1.M2.t;
                                xw7 f = xw7.f(u1.currentAccount);
                                Boolean bool = Boolean.FALSE;
                                f.k(33, N0, 0, bool, bool);
                            }
                        }
                    }
                    u1.M2 = null;
                    u1.L2 = null;
                }
                zv1Var.ab(messageObject);
            } else if (im1Var.U()) {
                TLRPC.MessageAction messageAction = messageObject.k.action;
                if (messageAction instanceof TLRPC.TL_messageActionSetChatWallPaper) {
                    TLRPC.WallPaper wallPaper2 = ((TLRPC.TL_messageActionSetChatWallPaper) messageAction).wallpaper;
                    if (!wallPaper2.pattern && wallPaper2.document != null) {
                        wallPaper = wallPaper2;
                    } else {
                        String str2 = wallPaper2.slug;
                        TLRPC.WallPaperSettings wallPaperSettings2 = wallPaper2.settings;
                        kad kadVar = new kad(str2, wallPaperSettings2.background_color, wallPaperSettings2.second_background_color, wallPaperSettings2.third_background_color, wallPaperSettings2.fourth_background_color, bm.u1(wallPaperSettings2.rotation, false), wallPaperSettings.intensity / 100.0f, wallPaper2.settings.motion);
                        wallPaper = kadVar;
                        if (wallPaper2 instanceof TLRPC.TL_wallPaper) {
                            kadVar.g = (TLRPC.TL_wallPaper) wallPaper2;
                            wallPaper = kadVar;
                        }
                    }
                    boolean o = p0c.I.o();
                    u2c u2cVar = new u2c(wallPaper, zv1Var, o);
                    TLRPC.WallPaperSettings wallPaperSettings3 = wallPaper2.settings;
                    if (wallPaperSettings3 != null) {
                        boolean z3 = wallPaperSettings3.blur;
                        boolean z4 = wallPaperSettings3.motion;
                        u2cVar.H1 = z3;
                        u2cVar.G1 = z4;
                        u2cVar.p1 = wallPaperSettings3.intensity / 100.0f;
                    }
                    u2cVar.s0 = messageObject;
                    u2cVar.i1(fc7.E0(messageObject.k));
                    u2cVar.a.a = zv1Var.Ia;
                    u2cVar.r1 = new v2c(zv1Var, o);
                    zv1Var.presentFragment(u2cVar);
                }
            } else {
                zv1Var.bc();
            }
        } else {
            ArrayList<TLRPC.VideoSize> arrayList = messageObject.k.action.photo.video_sizes;
            if (arrayList != null && !arrayList.isEmpty()) {
                videoSize = uf4.z(1000, messageObject.k.action.photo.video_sizes);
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
            if (im1Var.getMessageObject().D == 21 && !messageObject.Y3()) {
                if (!messageObject.q) {
                    if (videoSize2 != null) {
                        vu5 vu5Var = new vu5(0, true, true);
                        vu5Var.a = zv1Var;
                        vu5Var.d();
                        vu5Var.c.p1.Q0(null, videoSize2, 0L);
                        vu5Var.b = new cp1(zv1Var, new TLRPC.FileLocation[1], new TLRPC.FileLocation[1], zv1Var.getUserConfig().e(), (byte) 6);
                        return;
                    }
                    ArrayList arrayList3 = new ArrayList();
                    gu5.j(videoSize, messageObject.k.action.photo);
                    uf4 fileLoader = zv1Var.getFileLoader();
                    if (videoSize == null) {
                        TLRPC.Photo photo = messageObject.k.action.photo;
                        fileLoader.getClass();
                        L = uf4.L(photo);
                    } else {
                        fileLoader.getClass();
                        L = uf4.L(videoSize);
                    }
                    File file = new File(uf4.B(4), L.getName());
                    if (!L.exists()) {
                        if (file.exists()) {
                            L = file;
                        } else {
                            return;
                        }
                    }
                    xv6 xv6Var = new xv6(0, L.getAbsolutePath(), 0, false, 0, 0);
                    xv6Var.a = zv1Var.b0.getFieldText();
                    if (videoSize != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    xv6Var.b = z;
                    arrayList3.add(xv6Var);
                    PhotoViewer.s0().p1(arrayList3, 0, 1, false, new cu1(this, messageObject, xv6Var), null);
                    if (xv6Var.b) {
                        PhotoViewer.s0().Y1(wi6.M0(2131743849, null));
                    } else {
                        PhotoViewer.s0().Y1(wi6.M0(2131743852, null));
                    }
                    tu5 tu5Var = new tu5(1, zv1Var.getUserConfig().f());
                    if (videoSize != null) {
                        z2 = true;
                    }
                    tu5Var.e = z2;
                    tu5Var.b = zv1Var.getMessagesController().Z1(Long.valueOf(zv1Var.m6));
                    PhotoViewer.s0().H1(tu5Var);
                }
            } else if (videoSize != null) {
                PhotoViewer.s0().l1(videoSize.location, gu5.j(videoSize, messageObject.k.action.photo), zv1Var.kb);
                if (im1Var.getMessageObject().D == 21) {
                    PhotoViewer.s0().Y1(wi6.M0(2131743849, null));
                }
            } else if (y != null) {
                PhotoViewer.s0().l1(y.location, gu5.i(y, messageObject.k.action.photo), zv1Var.kb);
                if (im1Var.getMessageObject().D == 21) {
                    PhotoViewer.s0().Y1(wi6.M0(2131743852, null));
                }
            } else {
                PhotoViewer.s0().m1(messageObject, null, 0L, 0L, 0L, zv1Var.kb);
            }
        }
    }

    @Override
    public final e q() {
        return this.a.R;
    }

    @Override
    public final void u(im1 im1Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
        this.a.R.n6(im1Var, reactionCount, z, f, f2);
    }

    @Override
    public final void v(im1 im1Var, int i) {
        um7 um7Var = new um7(this, im1Var, i, (byte) 13);
        zv1 zv1Var = this.a.R;
        if (zv1Var.E0.O) {
            zv1Var.Lb(false, true, true);
            bm.h3(um7Var, 80L);
            return;
        }
        um7Var.run();
    }

    @Override
    public final void y(long j) {
        zv1 zv1Var = this.a.R;
        int i = zv1.Sd;
        zv1Var.Da(j);
    }

    @Override
    public final void s(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
    }
}
