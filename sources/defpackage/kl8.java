package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class kl8 implements ve, t71 {
    public final byte a;
    public final fn8 b;

    public kl8(fn8 fn8Var, byte b) {
        this.a = b;
        this.b = fn8Var;
    }

    @Override
    public final void d(int i) {
        if (i == 0) {
            this.b.D0();
        }
    }

    @Override
    public final void o(df dfVar, int i) {
        TLRPC.ChatFull chatFull;
        TL_stories.PeerStories peerStories;
        TLRPC.UserFull userFull;
        TL_stories.StoryItem storyItem;
        byte b = this.a;
        fn8 fn8Var = this.b;
        switch (b) {
            case 0:
                en8 en8Var = fn8Var.s1;
                TLRPC.ChatFull chatFull2 = null;
                if (en8Var.f && (storyItem = en8Var.a) != null) {
                    TLRPC.MessageMedia messageMedia = storyItem.media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaVideoStream) {
                        TLRPC.InputGroupCall inputGroupCall = ((TLRPC.TL_messageMediaVideoStream) messageMedia).call;
                        ym6 ym6Var = ym6.Q;
                        if (ym6Var != null && ym6Var.i(inputGroupCall)) {
                            ym6.Q.h();
                            if (ym6.Q != null) {
                                ym6.Q = null;
                                e38.f(fn8Var.g2).k(178, Long.valueOf(ym6.Q.j()));
                            }
                        }
                    }
                }
                TL_stories.StoryItem storyItem2 = en8Var.a;
                if (storyItem2 instanceof xob) {
                    zob zobVar = ((xob) storyItem2).a;
                    TLRPC.MessageMedia messageMedia2 = storyItem2.media;
                    zobVar.getClass();
                    zobVar.F(new ArrayList(Arrays.asList(messageMedia2)));
                } else if (storyItem2 != null) {
                    fn8 fn8Var2 = en8Var.k;
                    npb npbVar = fn8Var2.w1;
                    long j = fn8Var2.f1;
                    fv6 fv6Var = npbVar.i;
                    int i2 = npbVar.a;
                    if (!(storyItem2 instanceof TL_stories.TL_storyItemDeleted)) {
                        int i3 = 0;
                        while (i3 < 2) {
                            if (i3 == 0) {
                                TLRPC.ChatFull chatFull3 = chatFull2;
                                chatFull = chatFull3;
                                peerStories = (TL_stories.PeerStories) fv6Var.f(j);
                                userFull = chatFull3;
                            } else if (j >= 0) {
                                TLRPC.UserFull c2 = kq7.w1(i2).c2(j);
                                if (c2 != null) {
                                    userFull = c2;
                                    peerStories = c2.stories;
                                    chatFull = chatFull2;
                                } else {
                                    chatFull = chatFull2;
                                    userFull = c2;
                                    peerStories = chatFull;
                                }
                            } else {
                                TLRPC.ChatFull P0 = kq7.w1(i2).P0(-j);
                                if (P0 != null) {
                                    chatFull = P0;
                                    peerStories = P0.stories;
                                    userFull = chatFull2;
                                } else {
                                    TLRPC.ChatFull chatFull4 = chatFull2;
                                    chatFull = P0;
                                    peerStories = chatFull4;
                                    userFull = chatFull4;
                                }
                            }
                            if (peerStories != null) {
                                int i4 = 0;
                                while (true) {
                                    if (i4 < peerStories.stories.size()) {
                                        if (peerStories.stories.get(i4).id == storyItem2.id) {
                                            peerStories.stories.remove(i4);
                                            if (peerStories.stories.size() == 0) {
                                                if (!npbVar.L(j)) {
                                                    fv6Var.l(j);
                                                    npbVar.g.remove(peerStories);
                                                    npbVar.h.remove(peerStories);
                                                }
                                                if (j > 0) {
                                                    TLRPC.User b2 = kq7.w1(i2).b2(Long.valueOf(j));
                                                    if (b2 != null) {
                                                        b2.stories_unavailable = true;
                                                    }
                                                } else {
                                                    TLRPC.Chat O0 = kq7.w1(i2).O0(Long.valueOf(-j));
                                                    if (O0 != null) {
                                                        O0.stories_unavailable = true;
                                                    }
                                                }
                                            }
                                        } else {
                                            i4++;
                                        }
                                    }
                                }
                            }
                            if (chatFull != null) {
                                at7.b0(i2).T1(chatFull, false);
                            }
                            if (userFull != 0) {
                                at7.b0(i2).q2(userFull, false);
                            }
                            i3++;
                            chatFull2 = null;
                        }
                        fid fidVar = new fid();
                        fidVar.peer = kq7.w1(i2).n1(j);
                        fidVar.id.add(Integer.valueOf(storyItem2.id));
                        ConnectionsManager.getInstance(i2).sendRequest(fidVar, new qob(npbVar, (byte) 3));
                        ypb ypbVar = npbVar.k;
                        ypbVar.b.a.b(new wpb(ypbVar, j, storyItem2.id, (byte) 0));
                        e38.f(i2).k(334, new Object[0]);
                        kq7.w1(i2).B();
                        npbVar.n0(j, Arrays.asList(storyItem2));
                    }
                } else {
                    mpb mpbVar = en8Var.b;
                    if (mpbVar != null) {
                        mpbVar.a();
                    }
                }
                fn8Var.b1();
                if (fn8Var.o1 && fn8Var.e1 == 0) {
                    ((vvb) fn8Var.u1).j();
                    return;
                }
                int i5 = fn8Var.n1;
                int i6 = fn8Var.e1;
                if (i5 >= i6) {
                    fn8Var.n1 = i6 - 1;
                } else if (i5 < 0) {
                    fn8Var.n1 = 0;
                }
                fn8Var.W0(false);
                ewb ewbVar = fn8Var.n0;
                if (ewbVar != null) {
                    ewbVar.n();
                    return;
                }
                return;
            default:
                yl8 yl8Var = fn8Var.F1;
                if (yl8Var != null) {
                    yl8Var.H();
                    return;
                }
                return;
        }
    }
}
