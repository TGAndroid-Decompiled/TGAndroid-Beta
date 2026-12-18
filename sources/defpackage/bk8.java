package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class bk8 implements wd, z61 {
    public final byte a;
    public final xl8 b;

    public bk8(xl8 xl8Var, byte b) {
        this.a = b;
        this.b = xl8Var;
    }

    @Override
    public final void e(int i) {
        if (i == 0) {
            this.b.D0();
        }
    }

    @Override
    public final void p(ee eeVar, int i) {
        TLRPC.ChatFull chatFull;
        TL_stories.PeerStories peerStories;
        TLRPC.UserFull userFull;
        TL_stories.StoryItem storyItem;
        byte b = this.a;
        xl8 xl8Var = this.b;
        switch (b) {
            case 0:
                wl8 wl8Var = xl8Var.s1;
                TLRPC.ChatFull chatFull2 = null;
                if (wl8Var.f && (storyItem = wl8Var.a) != null) {
                    TLRPC.MessageMedia messageMedia = storyItem.media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaVideoStream) {
                        TLRPC.InputGroupCall inputGroupCall = ((TLRPC.TL_messageMediaVideoStream) messageMedia).call;
                        wl6 wl6Var = wl6.Q;
                        if (wl6Var != null && wl6Var.i(inputGroupCall)) {
                            wl6.Q.h();
                            if (wl6.Q != null) {
                                wl6.Q = null;
                                v18.f(xl8Var.g2).k(178, Long.valueOf(wl6.Q.j()));
                            }
                        }
                    }
                }
                TL_stories.StoryItem storyItem2 = wl8Var.a;
                if (storyItem2 instanceof hnb) {
                    inb inbVar = ((hnb) storyItem2).a;
                    TLRPC.MessageMedia messageMedia2 = storyItem2.media;
                    inbVar.getClass();
                    inbVar.F(new ArrayList(Arrays.asList(messageMedia2)));
                } else if (storyItem2 != null) {
                    xl8 xl8Var2 = wl8Var.k;
                    vnb vnbVar = xl8Var2.w1;
                    long j = xl8Var2.f1;
                    cu6 cu6Var = vnbVar.i;
                    int i2 = vnbVar.a;
                    if (!(storyItem2 instanceof TL_stories.TL_storyItemDeleted)) {
                        int i3 = 0;
                        while (i3 < 2) {
                            if (i3 == 0) {
                                TLRPC.ChatFull chatFull3 = chatFull2;
                                chatFull = chatFull3;
                                peerStories = (TL_stories.PeerStories) cu6Var.f(j);
                                userFull = chatFull3;
                            } else if (j >= 0) {
                                TLRPC.UserFull Y1 = ep7.s1(i2).Y1(j);
                                if (Y1 != null) {
                                    userFull = Y1;
                                    peerStories = Y1.stories;
                                    chatFull = chatFull2;
                                } else {
                                    chatFull = chatFull2;
                                    userFull = Y1;
                                    peerStories = chatFull;
                                }
                            } else {
                                TLRPC.ChatFull N0 = ep7.s1(i2).N0(-j);
                                if (N0 != null) {
                                    chatFull = N0;
                                    peerStories = N0.stories;
                                    userFull = chatFull2;
                                } else {
                                    TLRPC.ChatFull chatFull4 = chatFull2;
                                    chatFull = N0;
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
                                                if (!vnbVar.L(j)) {
                                                    cu6Var.l(j);
                                                    vnbVar.g.remove(peerStories);
                                                    vnbVar.h.remove(peerStories);
                                                }
                                                if (j > 0) {
                                                    TLRPC.User X1 = ep7.s1(i2).X1(Long.valueOf(j));
                                                    if (X1 != null) {
                                                        X1.stories_unavailable = true;
                                                    }
                                                } else {
                                                    TLRPC.Chat M0 = ep7.s1(i2).M0(Long.valueOf(-j));
                                                    if (M0 != null) {
                                                        M0.stories_unavailable = true;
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
                                sr7.a0(i2).S1(chatFull, false);
                            }
                            if (userFull != 0) {
                                sr7.a0(i2).p2(userFull, false);
                            }
                            i3++;
                            chatFull2 = null;
                        }
                        TL_stories.TL_stories_deleteStories tL_stories_deleteStories = new TL_stories.TL_stories_deleteStories();
                        tL_stories_deleteStories.peer = ep7.s1(i2).j1(j);
                        tL_stories_deleteStories.id.add(Integer.valueOf(storyItem2.id));
                        ConnectionsManager.getInstance(i2).sendRequest(tL_stories_deleteStories, new anb(vnbVar, (byte) 3));
                        gob gobVar = vnbVar.k;
                        gobVar.b.a.b(new eob(gobVar, j, storyItem2.id, (byte) 0));
                        v18.f(i2).k(330, new Object[0]);
                        ep7.s1(i2).B();
                        vnbVar.n0(j, Arrays.asList(storyItem2));
                    }
                } else {
                    unb unbVar = wl8Var.b;
                    if (unbVar != null) {
                        unbVar.a();
                    }
                }
                xl8Var.b1();
                if (xl8Var.o1 && xl8Var.e1 == 0) {
                    ((bub) xl8Var.u1).j();
                    return;
                }
                int i5 = xl8Var.n1;
                int i6 = xl8Var.e1;
                if (i5 >= i6) {
                    xl8Var.n1 = i6 - 1;
                } else if (i5 < 0) {
                    xl8Var.n1 = 0;
                }
                xl8Var.W0(false);
                kub kubVar = xl8Var.n0;
                if (kubVar != null) {
                    kubVar.n();
                    return;
                }
                return;
            default:
                rk8 rk8Var = xl8Var.F1;
                if (rk8Var != null) {
                    rk8Var.G();
                    return;
                }
                return;
        }
    }
}
