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
public final class gt1 implements cl1 {
    public final lt1 a;

    public gt1(lt1 lt1Var) {
        this.a = lt1Var;
    }

    @Override
    public final void B(fl1 fl1Var, int i) {
        ig7 ig7Var = new ig7(this, fl1Var, i, (byte) 13);
        cv1 cv1Var = this.a.R;
        if (cv1Var.D0.O) {
            cv1Var.Jb(false, true, true);
            gl.e3(ig7Var, 80L);
            return;
        }
        ig7Var.run();
    }

    @Override
    public final void I(long j) {
        cv1 cv1Var = this.a.R;
        int i = cv1.Bd;
        cv1Var.Ea(j);
    }

    @Override
    public final void J(fl1 fl1Var) {
        cv1 cv1Var = this.a.R;
        y57 messageObject = fl1Var.getMessageObject();
        if (messageObject != null && messageObject.D == 22 && !fl1Var.getMessageObject().O3() && fl1Var.getMessageObject().X4() && fl1Var.getMessageObject().S2()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, cv1Var.getResourceProvider(), cv1Var.getParentActivity());
            String M0 = sc6.M0(2131746003, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            hdVar.U = sc6.M0(2131746004, null);
            alertDialog$Builder.j(sc6.M0(2131746040, null), new td1(this, (byte) 12));
            alertDialog$Builder.g(sc6.M0(2131752562, null), null);
            cv1Var.showDialog(hdVar);
            TextView textView = (TextView) hdVar.c(-1);
            if (textView != null) {
                nrb.X(textView, pqb.q7, cv1Var.getResourceProvider());
            }
        }
    }

    @Override
    public final void X(fl1 fl1Var) {
        cv1 cv1Var = this.a.R;
        y57 messageObject = fl1Var.getMessageObject();
        if (messageObject == null || cv1Var.g2 == null) {
            return;
        }
        if (fd2.p0(cv1Var.e)) {
            cv1Var.g2.k(y57.u1(messageObject.k), true);
        } else {
            cv1Var.g2.k(messageObject.Y1(), true);
        }
    }

    @Override
    public final long a() {
        return 0L;
    }

    public final void b(fl1 fl1Var) {
        dt1 dt1Var;
        cv1 cv1Var = this.a.R;
        m01 m01Var = cv1Var.qc;
        if (m01Var != null) {
            m01Var.a(true);
        }
        if (fl1Var.getMessageObject() == null) {
            dt1Var = null;
        } else {
            dt1Var = new dt1(this, fl1Var);
        }
        cv1Var.qc = dt1Var;
    }

    @Override
    public final long c() {
        return this.a.R.c();
    }

    @Override
    public final void f0(fl1 fl1Var, TLRPC.TL_premiumGiftOption tL_premiumGiftOption, String str) {
        int i;
        cv1 cv1Var = this.a.R;
        if (str == null) {
            i = ((e) cv1Var).currentAccount;
            on8 on8Var = new on8(cv1Var, i, cv1Var.h(), new mx4(tL_premiumGiftOption), null, cv1Var.Ca);
            on8Var.E2 = false;
            on8Var.X1 = fl1Var.getMessageObject().N3();
            cv1Var.showDialog(on8Var);
            return;
        }
        b(fl1Var);
        m01 m01Var = cv1Var.qc;
        bo8 bo8Var = bo8.N2;
        qw4.a1(LaunchActivity.Q(), str, m01Var);
    }

    @Override
    public final boolean h() {
        return false;
    }

    @Override
    public final boolean i0(fl1 fl1Var, float f, float f2) {
        boolean z;
        cv1 cv1Var = this.a.R;
        z = ((e) cv1Var).inPreviewMode;
        if (z) {
            return false;
        }
        return cv1Var.X5(fl1Var, false, false, f, f2, true, true, false);
    }

    @Override
    public final void j(fl1 fl1Var) {
        br1 br1Var;
        cv1 cv1Var = this.a.R;
        y57 messageObject = fl1Var.getMessageObject();
        if (messageObject == null) {
            return;
        }
        messageObject.M1 = true;
        yq1 yq1Var = cv1Var.A0;
        if (yq1Var != null && (br1Var = cv1Var.C0) != null && br1Var.y < 0) {
            int childCount = yq1Var.getChildCount() - 1;
            while (true) {
                if (childCount < 0) {
                    break;
                }
                View childAt = cv1Var.A0.getChildAt(childCount);
                cv1Var.A0.getClass();
                if (RecyclerView.S(childAt) >= 0) {
                    if (childAt instanceof ec2) {
                        if (((ec2) childAt).getCurrentMessagesGroup() == null) {
                            cv1Var.h7(childAt);
                            break;
                        }
                    } else if (childAt instanceof fl1) {
                        cv1Var.h7(childAt);
                        break;
                    }
                }
                childCount--;
            }
        }
        cv1Var.Yc(messageObject, false);
    }

    @Override
    public final void k(fl1 fl1Var, String str) {
        b(fl1Var);
        cv1 cv1Var = this.a.R;
        qw4.a1(cv1Var, str, cv1Var.qc);
    }

    @Override
    public final void n(fl1 fl1Var, int i, int i2) {
        cq1 cq1Var = new cq1(this, fl1Var, i, i2, (byte) 1);
        cv1 cv1Var = this.a.R;
        if (cv1Var.D0.O) {
            cv1Var.Jb(false, true, true);
            gl.e3(cq1Var, 80L);
            return;
        }
        cq1Var.run();
    }

    @Override
    public final void o(fl1 fl1Var) {
        TLRPC.VideoSize videoSize;
        TLRPC.VideoSize videoSize2;
        File J;
        boolean z;
        int i;
        TLRPC.WallPaperSettings wallPaperSettings;
        TLRPC.WallPaper wallPaper;
        String str;
        y57 messageObject = fl1Var.getMessageObject();
        PhotoViewer q0 = PhotoViewer.q0();
        cv1 cv1Var = this.a.R;
        q0.T1(null, cv1Var, cv1Var.Ca);
        boolean z2 = false;
        TLRPC.PhotoSize x = tc4.x(messageObject.p0, 640, false, null, false);
        if (fl1Var.getMessageObject().D == 24) {
            cfb orCreateStoryViewer = cv1Var.getOrCreateStoryViewer();
            yq1 yq1Var = cv1Var.A0;
            orCreateStoryViewer.getClass();
            y57 messageObject2 = fl1Var.getMessageObject();
            if (cv1Var.getParentActivity() != null && messageObject2.D == 24) {
                TLRPC.MessageMedia messageMedia = messageObject2.k.media;
                TL_stories.StoryItem storyItem = messageMedia.storyItem;
                storyItem.dialogId = fg3.n(messageMedia.peer);
                storyItem.messageId = messageObject2.e1();
                orCreateStoryViewer.J(cv1Var.getParentActivity(), messageObject2.k.media.storyItem, a9b.a(yq1Var));
            }
        } else if (fl1Var.getMessageObject().D == 22) {
            i = ((e) cv1Var).currentAccount;
            ce7 s1 = ce7.s1(i);
            RadialProgress2 radialProgress2 = fl1Var.K1;
            if (radialProgress2 != null && radialProgress2.i.q == 3 && messageObject.e1() < 0 && (str = s1.J2) != null && TextUtils.equals(messageObject.k.action.wallpaper.uploadingImage, str)) {
                jqb jqbVar = s1.K2;
                if (jqbVar != null) {
                    if (jqbVar.s != null) {
                        for (int i2 = 0; i2 < s1.K2.s.size(); i2++) {
                            ConnectionsManager.getInstance(s1.currentAccount).cancelRequest(((Integer) s1.K2.s.get(i2)).intValue(), true);
                        }
                    }
                    tc4.H(s1.currentAccount).b(s1.J2, false);
                    long j = s1.K2.n;
                    int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                    if (i3 != 0) {
                        if (i3 >= 0) {
                            TLRPC.UserFull Y1 = s1.Y1(j);
                            if (Y1 != null) {
                                Y1.wallpaper = s1.K2.t;
                                ep7.f(s1.currentAccount).k(68, Long.valueOf(s1.K2.n), Y1);
                            }
                        } else {
                            TLRPC.ChatFull N0 = s1.N0(-j);
                            if (N0 != null) {
                                N0.wallpaper = s1.K2.t;
                                ep7 f = ep7.f(s1.currentAccount);
                                Boolean bool = Boolean.FALSE;
                                f.k(31, N0, 0, bool, bool);
                            }
                        }
                    }
                    s1.K2 = null;
                    s1.J2 = null;
                }
                cv1Var.ab(messageObject);
                return;
            }
            y57 y57Var = fl1Var.Q0;
            if (y57Var != null && fl1Var.W(y57Var) && fl1Var.y1 != null) {
                TLRPC.MessageAction messageAction = messageObject.k.action;
                if (messageAction instanceof TLRPC.TL_messageActionSetChatWallPaper) {
                    TLRPC.WallPaper wallPaper2 = ((TLRPC.TL_messageActionSetChatWallPaper) messageAction).wallpaper;
                    if (!wallPaper2.pattern && wallPaper2.document != null) {
                        wallPaper = wallPaper2;
                    } else {
                        String str2 = wallPaper2.slug;
                        TLRPC.WallPaperSettings wallPaperSettings2 = wallPaper2.settings;
                        uyc uycVar = new uyc(str2, wallPaperSettings2.background_color, wallPaperSettings2.second_background_color, wallPaperSettings2.third_background_color, wallPaperSettings2.fourth_background_color, gl.r1(wallPaperSettings2.rotation, false), wallPaperSettings.intensity / 100.0f, wallPaper2.settings.motion);
                        wallPaper = uycVar;
                        if (wallPaper2 instanceof TLRPC.TL_wallPaper) {
                            uycVar.g = (TLRPC.TL_wallPaper) wallPaper2;
                            wallPaper = uycVar;
                        }
                    }
                    boolean o = pqb.I.o();
                    psb psbVar = new psb(wallPaper, cv1Var, o);
                    TLRPC.WallPaperSettings wallPaperSettings3 = wallPaper2.settings;
                    if (wallPaperSettings3 != null) {
                        boolean z3 = wallPaperSettings3.blur;
                        boolean z4 = wallPaperSettings3.motion;
                        psbVar.H1 = z3;
                        psbVar.G1 = z4;
                        psbVar.p1 = wallPaperSettings3.intensity / 100.0f;
                    }
                    psbVar.s0 = messageObject;
                    psbVar.g1(y57.B0(messageObject.k));
                    psbVar.a.a = cv1Var.Ca;
                    psbVar.r1 = new qsb(cv1Var, o);
                    cv1Var.presentFragment(psbVar);
                    return;
                }
                return;
            }
            cv1Var.Yb();
        } else {
            ArrayList<TLRPC.VideoSize> arrayList = messageObject.k.action.photo.video_sizes;
            if (arrayList != null && !arrayList.isEmpty()) {
                videoSize = tc4.y(1000, messageObject.k.action.photo.video_sizes);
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
            if (fl1Var.getMessageObject().D == 21 && !messageObject.O3()) {
                if (!messageObject.q) {
                    if (videoSize2 != null) {
                        yo5 yo5Var = new yo5(0, true, true);
                        yo5Var.a = cv1Var;
                        yo5Var.d();
                        yo5Var.c.d2.t0(null, videoSize2, 0L);
                        yo5Var.b = new ln1(cv1Var, new TLRPC.FileLocation[1], new TLRPC.FileLocation[1], cv1Var.getUserConfig().e(), (byte) 6);
                        return;
                    }
                    ArrayList arrayList3 = new ArrayList();
                    io5.j(videoSize, messageObject.k.action.photo);
                    tc4 fileLoader = cv1Var.getFileLoader();
                    if (videoSize == null) {
                        TLRPC.Photo photo = messageObject.k.action.photo;
                        fileLoader.getClass();
                        J = tc4.J(photo);
                    } else {
                        fileLoader.getClass();
                        J = tc4.J(videoSize);
                    }
                    File file = new File(tc4.A(4), J.getName());
                    if (!J.exists()) {
                        if (file.exists()) {
                            J = file;
                        } else {
                            return;
                        }
                    }
                    rp6 rp6Var = new rp6(0, J.getAbsolutePath(), 0, false, 0, 0);
                    rp6Var.a = cv1Var.a0.getFieldText();
                    if (videoSize != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    rp6Var.b = z;
                    arrayList3.add(rp6Var);
                    PhotoViewer.q0().o1(arrayList3, 0, 1, false, new ft1(this, messageObject, rp6Var), null);
                    if (rp6Var.b) {
                        PhotoViewer.q0().X1(sc6.M0(2131744017, null));
                    } else {
                        PhotoViewer.q0().X1(sc6.M0(2131744020, null));
                    }
                    wo5 wo5Var = new wo5(1, cv1Var.getUserConfig().f());
                    if (videoSize != null) {
                        z2 = true;
                    }
                    wo5Var.e = z2;
                    wo5Var.b = cv1Var.getMessagesController().X1(Long.valueOf(cv1Var.l6));
                    PhotoViewer.q0().G1(wo5Var);
                }
            } else if (videoSize != null) {
                PhotoViewer.q0().k1(videoSize.location, io5.j(videoSize, messageObject.k.action.photo), cv1Var.eb);
                if (fl1Var.getMessageObject().D == 21) {
                    PhotoViewer.q0().X1(sc6.M0(2131744017, null));
                }
            } else if (x != null) {
                PhotoViewer.q0().k1(x.location, io5.i(x, messageObject.k.action.photo), cv1Var.eb);
                if (fl1Var.getMessageObject().D == 21) {
                    PhotoViewer.q0().X1(sc6.M0(2131744020, null));
                }
            } else {
                PhotoViewer.q0().l1(messageObject, null, 0L, 0L, 0L, cv1Var.eb);
            }
        }
    }

    @Override
    public final void q(fl1 fl1Var, TLRPC.Document document, TLRPC.VideoSize videoSize) {
        int intValue;
        as1 as1Var = this.a.R.Va;
        FrameLayout frameLayout = as1Var.H;
        HashMap hashMap = as1Var.f;
        Random random = as1Var.h;
        ArrayList arrayList = as1Var.G;
        if (arrayList.size() <= 12 && fl1Var.getPhotoImage().E()) {
            float f = fl1Var.getPhotoImage().O0;
            float f2 = fl1Var.getPhotoImage().N0;
            if (f > 0.0f && f2 > 0.0f) {
                int i = 0;
                int i2 = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    if (((bw3) arrayList.get(i3)).p == fl1Var.getMessageObject().e1()) {
                        i++;
                        if (((bw3) arrayList.get(i3)).r.y() == null || ((bw3) arrayList.get(i3)).r.y().t()) {
                            return;
                        }
                    }
                    if (((bw3) arrayList.get(i3)).q != null && document != null && ((bw3) arrayList.get(i3)).q.id == document.id) {
                        i2++;
                    }
                }
                if (i < 4) {
                    bw3 bw3Var = new bw3();
                    bw3Var.h = true;
                    if (!bw3Var.i) {
                        bw3Var.f = ((random.nextInt() % 101) / 100.0f) * (f2 / 4.0f);
                        bw3Var.g = ((random.nextInt() % 101) / 100.0f) * (f / 4.0f);
                    }
                    bw3Var.p = fl1Var.getMessageObject().e1();
                    bw3Var.m = true;
                    ImageReceiver imageReceiver = bw3Var.r;
                    imageReceiver.u0 = true;
                    int f3 = cw3.f();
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
                        imageReceiver.w1 = ck9.l(sb, bw3Var.p, "_");
                    }
                    bw3Var.q = document;
                    bw3Var.r.d0(io5.d(videoSize, document), me4.m(f3, f3, "_"), null, "tgs", as1Var.c, 1);
                    imageReceiver.m0(Integer.MAX_VALUE);
                    imageReceiver.M(0);
                    if (imageReceiver.y() != null) {
                        if (bw3Var.h) {
                            imageReceiver.y().I(0, false, true);
                        }
                        imageReceiver.y().start();
                    }
                    arrayList.add(bw3Var);
                    if (as1Var.n) {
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
    public final void y(fl1 fl1Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
        this.a.R.n6(fl1Var, reactionCount, z, f, f2);
    }

    @Override
    public final void x(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
    }
}
