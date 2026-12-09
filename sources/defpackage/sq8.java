package defpackage;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.PollVotesAlert$UserCell;
public final class sq8 extends cf9 {
    public final Context r;
    public final wq8 s;

    public sq8(wq8 wq8Var, Context context) {
        this.s = wq8Var;
        this.r = context;
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(hf9 hf9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override
    public final int M(int i) {
        int i2 = 1;
        if (i == 0) {
            return 1;
        }
        vq8 vq8Var = (vq8) this.s.s1.get(i - 1);
        int b = vq8Var.b() + 1;
        if (TextUtils.isEmpty(vq8Var.c) && !vq8Var.e) {
            i2 = 0;
        }
        return b + i2;
    }

    @Override
    public final Object O(int i, int i2) {
        int i3;
        ArrayList arrayList = this.s.s1;
        if (i == 0) {
            return 293145;
        }
        int i4 = i - 1;
        if (i2 == 0) {
            return -928312;
        }
        if (i4 >= 0 && i4 < arrayList.size() && (i3 = i2 - 1) < ((vq8) arrayList.get(i4)).b()) {
            return Integer.valueOf(Objects.hash(Long.valueOf(gi3.n(((TLRPC.MessagePeerVote) ((vq8) arrayList.get(i4)).b.get(i3)).peer))));
        }
        return -182734;
    }

    @Override
    public final int P(int i, int i2) {
        if (i == 0) {
            return 1;
        }
        if (i2 == 0) {
            return 2;
        }
        if (i2 - 1 < ((vq8) this.s.s1.get(i - 1)).b()) {
            return 0;
        }
        return 3;
    }

    @Override
    public final int R() {
        return this.s.s1.size() + 1;
    }

    @Override
    public final View T(int i, View view) {
        ArrayList<TLRPC.MessageEntity> arrayList;
        String str;
        TLRPC.Message message;
        wq8 wq8Var = this.s;
        TLRPC.Poll poll = wq8Var.o1;
        pa7 pa7Var = wq8Var.n1;
        if (view == null) {
            view = new rq8(this, this.r);
        }
        uq8 uq8Var = (uq8) view;
        if (i == 0) {
            uq8Var.setAlpha(0.0f);
            return view;
        }
        view.setAlpha(1.0f);
        vq8 vq8Var = (vq8) wq8Var.s1.get(i - 1);
        int size = poll.answers.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            TLRPC.PollAnswer pollAnswer = poll.answers.get(i3);
            if (Arrays.equals(pollAnswer.option, vq8Var.d) && ((tq8) wq8Var.r1.get(vq8Var)) != null) {
                TLRPC.TL_textWithEntities tL_textWithEntities = pollAnswer.text;
                if (pa7Var != null && pa7Var.L2 && (message = pa7Var.k) != null && message.translatedPoll != null) {
                    while (true) {
                        if (i2 >= pa7Var.k.translatedPoll.b.size()) {
                            break;
                        }
                        TLRPC.PollAnswer pollAnswer2 = (TLRPC.PollAnswer) pa7Var.k.translatedPoll.b.get(i2);
                        if (Arrays.equals(pollAnswer2.option, pollAnswer.option)) {
                            tL_textWithEntities = pollAnswer2.text;
                            break;
                        }
                        i2++;
                    }
                }
                if (tL_textWithEntities == null) {
                    str = "";
                    arrayList = null;
                } else {
                    String str2 = tL_textWithEntities.text;
                    arrayList = tL_textWithEntities.entities;
                    str = str2;
                }
                uq8Var.a(str, arrayList, wq8Var.z0(vq8Var.d), vq8Var.a, vq8Var.a(), false);
                uq8Var.setTag(2131296587, vq8Var);
                return view;
            }
        }
        return view;
    }

    @Override
    public final boolean V(int i, int i2, ig9 ig9Var) {
        if (i != 0 && i2 != 0) {
            ArrayList arrayList = this.s.v1;
            if (arrayList == null || arrayList.isEmpty()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void W(int i, int i2, ig9 ig9Var) {
        ArrayList<TLRPC.MessageEntity> arrayList;
        String str;
        TLRPC.Message message;
        wq8 wq8Var = this.s;
        TLRPC.Poll poll = wq8Var.o1;
        ArrayList arrayList2 = wq8Var.s1;
        pa7 pa7Var = wq8Var.n1;
        int i3 = ig9Var.f;
        View view = ig9Var.a;
        int i4 = 0;
        if (i3 != 2) {
            if (i3 == 3) {
                vq8 vq8Var = (vq8) arrayList2.get(i - 1);
                ((gtb) view).o(2131230874, kh6.G(vq8Var.a - vq8Var.b(), "ShowVotes", new Object[0]), false);
                return;
            }
            return;
        }
        uq8 uq8Var = (uq8) view;
        vq8 vq8Var2 = (vq8) arrayList2.get(i - 1);
        ArrayList arrayList3 = vq8Var2.b;
        byte[] bArr = vq8Var2.d;
        TLRPC.MessagePeerVote messagePeerVote = (TLRPC.MessagePeerVote) arrayList3.get(0);
        int size = poll.answers.size();
        for (int i5 = 0; i5 < size; i5++) {
            TLRPC.PollAnswer pollAnswer = poll.answers.get(i5);
            if (Arrays.equals(pollAnswer.option, bArr) && ((tq8) wq8Var.r1.get(vq8Var2)) != null) {
                TLRPC.TL_textWithEntities tL_textWithEntities = pollAnswer.text;
                if (pa7Var != null && pa7Var.L2 && (message = pa7Var.k) != null && message.translatedPoll != null) {
                    while (true) {
                        if (i4 >= pa7Var.k.translatedPoll.b.size()) {
                            break;
                        }
                        TLRPC.PollAnswer pollAnswer2 = (TLRPC.PollAnswer) pa7Var.k.translatedPoll.b.get(i4);
                        if (Arrays.equals(pollAnswer2.option, pollAnswer.option)) {
                            tL_textWithEntities = pollAnswer2.text;
                            break;
                        }
                        i4++;
                    }
                }
                if (tL_textWithEntities == null) {
                    str = "";
                    arrayList = null;
                } else {
                    String str2 = tL_textWithEntities.text;
                    arrayList = tL_textWithEntities.entities;
                    str = str2;
                }
                uq8Var.a(str, arrayList, wq8Var.z0(bArr), vq8Var2.a, vq8Var2.a(), false);
                uq8Var.setTag(2131296587, vq8Var2);
                return;
            }
        }
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        gtb gtbVar;
        wq8 wq8Var = this.s;
        View view = wq8Var.t1;
        Context context = this.r;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    gtb gtbVar2 = new gtb(23, context, true);
                    gtbVar2.setOffsetFromImage(65);
                    lxb.h(nwb.h5, wq8Var.H0, gtbVar2);
                    gtbVar2.g(nwb.N6, nwb.q6);
                    gtbVar = gtbVar2;
                } else {
                    View rq8Var = new rq8(this, context);
                    rq8Var.setTag(-33024);
                    gtbVar = rq8Var;
                }
            } else {
                ViewParent parent = view.getParent();
                gtbVar = view;
                if (parent != null) {
                    ((ViewGroup) view.getParent()).removeView(view);
                    gtbVar = view;
                }
            }
        } else {
            gtbVar = new PollVotesAlert$UserCell(wq8Var, context);
        }
        return new ig9(gtbVar);
    }

    @Override
    public final void y(ig9 ig9Var) {
        boolean z;
        if (ig9Var.f == 0) {
            int b = ig9Var.b();
            int S = S(b);
            int Q = Q(b) - 1;
            PollVotesAlert$UserCell pollVotesAlert$UserCell = (PollVotesAlert$UserCell) ig9Var.a;
            wq8 wq8Var = this.s;
            vq8 vq8Var = (vq8) wq8Var.s1.get(S - 1);
            TLRPC.MessagePeerVote messagePeerVote = (TLRPC.MessagePeerVote) vq8Var.b.get(Q);
            TLObject b2 = xi7.s1(wq8Var.a).b2(gi3.n(messagePeerVote.peer));
            int i = messagePeerVote.date;
            boolean z2 = true;
            if (Q == vq8Var.b() - 1 && TextUtils.isEmpty(vq8Var.c) && !vq8Var.e) {
                z = false;
            } else {
                z = true;
            }
            lf0 lf0Var = pollVotesAlert$UserCell.a;
            qua quaVar = pollVotesAlert$UserCell.b;
            if (b2 instanceof TLRPC.User) {
                pollVotesAlert$UserCell.h = (TLRPC.User) b2;
                pollVotesAlert$UserCell.n = null;
            } else if (b2 instanceof TLRPC.Chat) {
                pollVotesAlert$UserCell.n = (TLRPC.Chat) b2;
                pollVotesAlert$UserCell.h = null;
            } else {
                pollVotesAlert$UserCell.h = null;
                pollVotesAlert$UserCell.n = null;
            }
            long j = i;
            pollVotesAlert$UserCell.d.setText(kh6.D0().o0().format(1000 * j));
            pollVotesAlert$UserCell.c.setText(kh6.r(j, true));
            pollVotesAlert$UserCell.s = z;
            if (b2 != null) {
                z2 = false;
            }
            pollVotesAlert$UserCell.x = z2;
            pollVotesAlert$UserCell.w = Q;
            if (b2 == null) {
                quaVar.l("", false);
                lf0Var.setImageDrawable(null);
            } else {
                zc0 zc0Var = pollVotesAlert$UserCell.e;
                TLRPC.User user = pollVotesAlert$UserCell.h;
                if (user != null) {
                    zc0Var.q(user);
                    TLRPC.UserStatus userStatus = pollVotesAlert$UserCell.h.status;
                } else {
                    TLRPC.Chat chat = pollVotesAlert$UserCell.n;
                    if (chat != null) {
                        zc0Var.p(chat);
                    }
                }
                TLRPC.User user2 = pollVotesAlert$UserCell.h;
                if (user2 != null) {
                    String r = bkc.r(user2);
                    pollVotesAlert$UserCell.r = r;
                    pollVotesAlert$UserCell.r = k10.f(quaVar, r, false, null, 0);
                } else {
                    TLRPC.Chat chat2 = pollVotesAlert$UserCell.n;
                    if (chat2 != null) {
                        String str = chat2.title;
                        pollVotesAlert$UserCell.r = str;
                        pollVotesAlert$UserCell.r = k10.f(quaVar, str, false, null, 0);
                    } else {
                        pollVotesAlert$UserCell.r = "";
                    }
                }
                quaVar.l(pollVotesAlert$UserCell.r, false);
                nab nabVar = pollVotesAlert$UserCell.f;
                TLRPC.User user3 = pollVotesAlert$UserCell.h;
                TLRPC.Chat chat3 = pollVotesAlert$UserCell.n;
                int i2 = nwb.z9;
                wq8 wq8Var2 = pollVotesAlert$UserCell.F;
                pn pnVar = wq8.H1;
                quaVar.i(nabVar.b(user3, chat3, nwb.w0(i2, wq8Var2.H0), false));
                TLRPC.Chat chat4 = pollVotesAlert$UserCell.n;
                if (chat4 != null) {
                    lf0Var.g(chat4, zc0Var);
                } else {
                    TLRPC.User user4 = pollVotesAlert$UserCell.h;
                    if (user4 != null) {
                        lf0Var.g(user4, zc0Var);
                    } else {
                        lf0Var.setImageDrawable(zc0Var);
                    }
                }
            }
            ArrayList arrayList = pollVotesAlert$UserCell.E;
            if (arrayList != null) {
                Property property = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(lf0Var, property, 0.0f, 1.0f));
                pollVotesAlert$UserCell.E.add(ObjectAnimator.ofFloat(quaVar, property, 0.0f, 1.0f));
                pollVotesAlert$UserCell.E.add(ObjectAnimator.ofFloat(pollVotesAlert$UserCell, wq8.H1, 1.0f, 0.0f));
            } else if (!pollVotesAlert$UserCell.x) {
                pollVotesAlert$UserCell.y = 0.0f;
            }
        }
    }
}
