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
public final class ou1 implements mm1 {
    public final tu1 a;

    public ou1(tu1 tu1Var) {
        this.a = tu1Var;
    }

    @Override
    public final void B(pm1 pm1Var, int i) {
        cl7 cl7Var = new cl7(this, pm1Var, i, (byte) 13);
        kw1 kw1Var = this.a.R;
        if (kw1Var.D0.O) {
            kw1Var.Lb(false, true, true);
            bm.g3(cl7Var, 80L);
            return;
        }
        cl7Var.run();
    }

    @Override
    public final void H(long j) {
        kw1 kw1Var = this.a.R;
        int i = kw1.Md;
        kw1Var.Ea(j);
    }

    @Override
    public final void I(pm1 pm1Var) {
        kw1 kw1Var = this.a.R;
        pa7 messageObject = pm1Var.getMessageObject();
        if (messageObject != null && messageObject.D == 22 && !pm1Var.getMessageObject().P3() && pm1Var.getMessageObject().Y4() && pm1Var.getMessageObject().T2()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kw1Var.getResourceProvider(), kw1Var.getParentActivity());
            String M0 = kh6.M0(2131745950, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = kh6.M0(2131745951, null);
            alertDialog$Builder.j(kh6.M0(2131745987, null), new cf1(this, (byte) 12));
            alertDialog$Builder.g(kh6.M0(2131752563, null), null);
            kw1Var.showDialog(deVar);
            TextView textView = (TextView) deVar.d(-1);
            if (textView != null) {
                lxb.X(textView, nwb.q7, kw1Var.getResourceProvider());
            }
        }
    }

    @Override
    public final void W(pm1 pm1Var) {
        kw1 kw1Var = this.a.R;
        pa7 messageObject = pm1Var.getMessageObject();
        if (messageObject == null || kw1Var.g2 == null) {
            return;
        }
        if (we2.p0(kw1Var.e)) {
            kw1Var.g2.k(pa7.v1(messageObject.k), true);
        } else {
            kw1Var.g2.k(messageObject.Z1(), true);
        }
    }

    @Override
    public final long a() {
        return 0L;
    }

    @Override
    public final void a0(pm1 pm1Var, TLRPC.TL_premiumGiftOption tL_premiumGiftOption, String str) {
        int i;
        kw1 kw1Var = this.a.R;
        if (str == null) {
            i = ((e) kw1Var).currentAccount;
            lt8 lt8Var = new lt8(kw1Var, i, kw1Var.i(), new r15(tL_premiumGiftOption), null, kw1Var.Da);
            lt8Var.A2 = false;
            lt8Var.T1 = pm1Var.getMessageObject().O3();
            kw1Var.showDialog(lt8Var);
            return;
        }
        b(pm1Var);
        u11 u11Var = kw1Var.yc;
        yt8 yt8Var = yt8.J2;
        vz4.U0(LaunchActivity.Q(), str, u11Var);
    }

    public final void b(pm1 pm1Var) {
        lu1 lu1Var;
        kw1 kw1Var = this.a.R;
        u11 u11Var = kw1Var.yc;
        if (u11Var != null) {
            u11Var.a(true);
        }
        if (pm1Var.getMessageObject() == null) {
            lu1Var = null;
        } else {
            lu1Var = new lu1(this, pm1Var);
        }
        kw1Var.yc = lu1Var;
    }

    @Override
    public final boolean b0(pm1 pm1Var, float f, float f2) {
        boolean z;
        kw1 kw1Var = this.a.R;
        z = ((e) kw1Var).inPreviewMode;
        if (z) {
            return false;
        }
        return kw1Var.Y5(pm1Var, false, false, f, f2, true, true, false);
    }

    @Override
    public final long c() {
        return this.a.R.c();
    }

    @Override
    public final boolean f() {
        return false;
    }

    @Override
    public final void h(pm1 pm1Var) {
        ks1 ks1Var;
        kw1 kw1Var = this.a.R;
        pa7 messageObject = pm1Var.getMessageObject();
        if (messageObject == null) {
            return;
        }
        messageObject.M1 = true;
        hs1 hs1Var = kw1Var.A0;
        if (hs1Var != null && (ks1Var = kw1Var.C0) != null && ks1Var.y < 0) {
            int childCount = hs1Var.getChildCount() - 1;
            while (true) {
                if (childCount < 0) {
                    break;
                }
                View childAt = kw1Var.A0.getChildAt(childCount);
                kw1Var.A0.getClass();
                if (RecyclerView.S(childAt) >= 0) {
                    if (childAt instanceof vd2) {
                        if (((vd2) childAt).getCurrentMessagesGroup() == null) {
                            kw1Var.h7(childAt);
                            break;
                        }
                    } else if (childAt instanceof pm1) {
                        kw1Var.h7(childAt);
                        break;
                    }
                }
                childCount--;
            }
        }
        kw1Var.bd(messageObject, false);
    }

    @Override
    public final void j(pm1 pm1Var, String str) {
        b(pm1Var);
        kw1 kw1Var = this.a.R;
        vz4.U0(kw1Var, str, kw1Var.yc);
    }

    @Override
    public final void l(pm1 pm1Var, int i, int i2) {
        mr1 mr1Var = new mr1(this, pm1Var, i, i2, (byte) 1);
        kw1 kw1Var = this.a.R;
        if (kw1Var.D0.O) {
            kw1Var.Lb(false, true, true);
            bm.g3(mr1Var, 80L);
            return;
        }
        mr1Var.run();
    }

    @Override
    public final void n(pm1 pm1Var) {
        TLRPC.VideoSize videoSize;
        TLRPC.VideoSize videoSize2;
        File K;
        boolean z;
        int i;
        TLRPC.WallPaperSettings wallPaperSettings;
        TLRPC.WallPaper wallPaper;
        String str;
        pa7 messageObject = pm1Var.getMessageObject();
        PhotoViewer r0 = PhotoViewer.r0();
        kw1 kw1Var = this.a.R;
        r0.T1(null, kw1Var, kw1Var.Da);
        boolean z2 = false;
        TLRPC.PhotoSize x = hf4.x(messageObject.p0, 640, false, null, false);
        if (pm1Var.getMessageObject().D == 24) {
            zkb orCreateStoryViewer = kw1Var.getOrCreateStoryViewer();
            hs1 hs1Var = kw1Var.A0;
            orCreateStoryViewer.getClass();
            pa7 messageObject2 = pm1Var.getMessageObject();
            if (kw1Var.getParentActivity() != null && messageObject2.D == 24) {
                TLRPC.MessageMedia messageMedia = messageObject2.k.media;
                TL_stories.StoryItem storyItem = messageMedia.storyItem;
                storyItem.dialogId = gi3.n(messageMedia.peer);
                storyItem.messageId = messageObject2.f1();
                orCreateStoryViewer.J(kw1Var.getParentActivity(), messageObject2.k.media.storyItem, zeb.a(hs1Var));
            }
        } else if (pm1Var.getMessageObject().D == 22) {
            i = ((e) kw1Var).currentAccount;
            xi7 s1 = xi7.s1(i);
            RadialProgress2 radialProgress2 = pm1Var.J1;
            if (radialProgress2 != null && radialProgress2.i.q == 3 && messageObject.f1() < 0 && (str = s1.L2) != null && TextUtils.equals(messageObject.k.action.wallpaper.uploadingImage, str)) {
                hwb hwbVar = s1.M2;
                if (hwbVar != null) {
                    if (hwbVar.s != null) {
                        for (int i2 = 0; i2 < s1.M2.s.size(); i2++) {
                            ConnectionsManager.getInstance(s1.currentAccount).cancelRequest(((Integer) s1.M2.s.get(i2)).intValue(), true);
                        }
                    }
                    hf4.H(s1.currentAccount).b(s1.L2, false);
                    long j = s1.M2.n;
                    int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                    if (i3 != 0) {
                        if (i3 >= 0) {
                            TLRPC.UserFull Y1 = s1.Y1(j);
                            if (Y1 != null) {
                                Y1.wallpaper = s1.M2.t;
                                dv7.f(s1.currentAccount).k(70, Long.valueOf(s1.M2.n), Y1);
                            }
                        } else {
                            TLRPC.ChatFull N0 = s1.N0(-j);
                            if (N0 != null) {
                                N0.wallpaper = s1.M2.t;
                                dv7 f = dv7.f(s1.currentAccount);
                                Boolean bool = Boolean.FALSE;
                                f.k(33, N0, 0, bool, bool);
                            }
                        }
                    }
                    s1.M2 = null;
                    s1.L2 = null;
                }
                kw1Var.bb(messageObject);
                return;
            }
            pa7 pa7Var = pm1Var.P0;
            if (pa7Var != null && pm1Var.U(pa7Var) && pm1Var.x1 != null) {
                TLRPC.MessageAction messageAction = messageObject.k.action;
                if (messageAction instanceof TLRPC.TL_messageActionSetChatWallPaper) {
                    TLRPC.WallPaper wallPaper2 = ((TLRPC.TL_messageActionSetChatWallPaper) messageAction).wallpaper;
                    if (!wallPaper2.pattern && wallPaper2.document != null) {
                        wallPaper = wallPaper2;
                    } else {
                        String str2 = wallPaper2.slug;
                        TLRPC.WallPaperSettings wallPaperSettings2 = wallPaper2.settings;
                        g5d g5dVar = new g5d(str2, wallPaperSettings2.background_color, wallPaperSettings2.second_background_color, wallPaperSettings2.third_background_color, wallPaperSettings2.fourth_background_color, bm.t1(wallPaperSettings2.rotation, false), wallPaperSettings.intensity / 100.0f, wallPaper2.settings.motion);
                        wallPaper = g5dVar;
                        if (wallPaper2 instanceof TLRPC.TL_wallPaper) {
                            g5dVar.g = (TLRPC.TL_wallPaper) wallPaper2;
                            wallPaper = g5dVar;
                        }
                    }
                    boolean o = nwb.I.o();
                    nyb nybVar = new nyb(wallPaper, kw1Var, o);
                    TLRPC.WallPaperSettings wallPaperSettings3 = wallPaper2.settings;
                    if (wallPaperSettings3 != null) {
                        boolean z3 = wallPaperSettings3.blur;
                        boolean z4 = wallPaperSettings3.motion;
                        nybVar.H1 = z3;
                        nybVar.G1 = z4;
                        nybVar.p1 = wallPaperSettings3.intensity / 100.0f;
                    }
                    nybVar.s0 = messageObject;
                    nybVar.h1(pa7.B0(messageObject.k));
                    nybVar.a.a = kw1Var.Da;
                    nybVar.r1 = new oyb(kw1Var, o);
                    kw1Var.presentFragment(nybVar);
                    return;
                }
                return;
            }
            kw1Var.ac();
        } else {
            ArrayList<TLRPC.VideoSize> arrayList = messageObject.k.action.photo.video_sizes;
            if (arrayList != null && !arrayList.isEmpty()) {
                videoSize = hf4.y(1000, messageObject.k.action.photo.video_sizes);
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
            if (pm1Var.getMessageObject().D == 21 && !messageObject.P3()) {
                if (!messageObject.q) {
                    if (videoSize2 != null) {
                        mt5 mt5Var = new mt5(0, true, true);
                        mt5Var.a = kw1Var;
                        mt5Var.d();
                        mt5Var.c.p1.K0(null, videoSize2, 0L);
                        mt5Var.b = new kp1(kw1Var, new TLRPC.FileLocation[1], new TLRPC.FileLocation[1], kw1Var.getUserConfig().e(), (byte) 6);
                        return;
                    }
                    ArrayList arrayList3 = new ArrayList();
                    ws5.j(videoSize, messageObject.k.action.photo);
                    hf4 fileLoader = kw1Var.getFileLoader();
                    if (videoSize == null) {
                        TLRPC.Photo photo = messageObject.k.action.photo;
                        fileLoader.getClass();
                        K = hf4.K(photo);
                    } else {
                        fileLoader.getClass();
                        K = hf4.K(videoSize);
                    }
                    File file = new File(hf4.A(4), K.getName());
                    if (!K.exists()) {
                        if (file.exists()) {
                            K = file;
                        } else {
                            return;
                        }
                    }
                    hu6 hu6Var = new hu6(0, K.getAbsolutePath(), 0, false, 0, 0);
                    hu6Var.a = kw1Var.a0.getFieldText();
                    if (videoSize != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    hu6Var.b = z;
                    arrayList3.add(hu6Var);
                    PhotoViewer.r0().o1(arrayList3, 0, 1, false, new nu1(this, messageObject, hu6Var), null);
                    if (hu6Var.b) {
                        PhotoViewer.r0().X1(kh6.M0(2131743958, null));
                    } else {
                        PhotoViewer.r0().X1(kh6.M0(2131743961, null));
                    }
                    kt5 kt5Var = new kt5(1, kw1Var.getUserConfig().f());
                    if (videoSize != null) {
                        z2 = true;
                    }
                    kt5Var.e = z2;
                    kt5Var.b = kw1Var.getMessagesController().X1(Long.valueOf(kw1Var.l6));
                    PhotoViewer.r0().G1(kt5Var);
                }
            } else if (videoSize != null) {
                PhotoViewer.r0().k1(videoSize.location, ws5.j(videoSize, messageObject.k.action.photo), kw1Var.fb);
                if (pm1Var.getMessageObject().D == 21) {
                    PhotoViewer.r0().X1(kh6.M0(2131743958, null));
                }
            } else if (x != null) {
                PhotoViewer.r0().k1(x.location, ws5.i(x, messageObject.k.action.photo), kw1Var.fb);
                if (pm1Var.getMessageObject().D == 21) {
                    PhotoViewer.r0().X1(kh6.M0(2131743961, null));
                }
            } else {
                PhotoViewer.r0().l1(messageObject, null, 0L, 0L, 0L, kw1Var.fb);
            }
        }
    }

    @Override
    public final void p(pm1 pm1Var, TLRPC.Document document, TLRPC.VideoSize videoSize) {
        int intValue;
        jt1 jt1Var = this.a.R.Wa;
        FrameLayout frameLayout = jt1Var.H;
        HashMap hashMap = jt1Var.f;
        Random random = jt1Var.h;
        ArrayList arrayList = jt1Var.G;
        if (arrayList.size() <= 12 && pm1Var.getPhotoImage().E()) {
            float f = pm1Var.getPhotoImage().O0;
            float f2 = pm1Var.getPhotoImage().N0;
            if (f > 0.0f && f2 > 0.0f) {
                int i = 0;
                int i2 = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    if (((gy3) arrayList.get(i3)).p == pm1Var.getMessageObject().f1()) {
                        i++;
                        if (((gy3) arrayList.get(i3)).r.y() == null || ((gy3) arrayList.get(i3)).r.y().u()) {
                            return;
                        }
                    }
                    if (((gy3) arrayList.get(i3)).q != null && document != null && ((gy3) arrayList.get(i3)).q.id == document.id) {
                        i2++;
                    }
                }
                if (i < 4) {
                    gy3 gy3Var = new gy3();
                    gy3Var.h = true;
                    if (!gy3Var.i) {
                        gy3Var.f = ((random.nextInt() % 101) / 100.0f) * (f2 / 4.0f);
                        gy3Var.g = ((random.nextInt() % 101) / 100.0f) * (f / 4.0f);
                    }
                    gy3Var.p = pm1Var.getMessageObject().f1();
                    gy3Var.m = true;
                    ImageReceiver imageReceiver = gy3Var.r;
                    imageReceiver.u0 = true;
                    int f3 = hy3.f();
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
                        imageReceiver.w1 = op9.l(sb, gy3Var.p, "_");
                    }
                    gy3Var.q = document;
                    gy3Var.r.d0(ws5.d(videoSize, document), bh4.m(f3, f3, "_"), null, "tgs", jt1Var.c, 1);
                    imageReceiver.m0(Integer.MAX_VALUE);
                    imageReceiver.M(0);
                    if (imageReceiver.y() != null) {
                        if (gy3Var.h) {
                            imageReceiver.y().J(0, false, true);
                        }
                        imageReceiver.y().start();
                    }
                    arrayList.add(gy3Var);
                    if (jt1Var.n) {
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
    public final void x(pm1 pm1Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
        this.a.R.o6(pm1Var, reactionCount, z, f, f2);
    }

    @Override
    public final void w(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
    }
}
