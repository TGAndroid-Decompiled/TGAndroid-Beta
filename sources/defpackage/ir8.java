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
public final class ir8 extends vf9 {
    public final Context r;
    public final mr8 s;

    public ir8(mr8 mr8Var, Context context) {
        this.s = mr8Var;
        this.r = context;
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(ag9 ag9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override
    public final int M(int i) {
        int i2 = 1;
        if (i == 0) {
            return 1;
        }
        lr8 lr8Var = (lr8) this.s.s1.get(i - 1);
        int b = lr8Var.b() + 1;
        if (TextUtils.isEmpty(lr8Var.c) && !lr8Var.e) {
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
        if (i4 >= 0 && i4 < arrayList.size() && (i3 = i2 - 1) < ((lr8) arrayList.get(i4)).b()) {
            return Integer.valueOf(Objects.hash(Long.valueOf(ri3.n(((TLRPC.MessagePeerVote) ((lr8) arrayList.get(i4)).b.get(i3)).peer))));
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
        if (i2 - 1 < ((lr8) this.s.s1.get(i - 1)).b()) {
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
        mr8 mr8Var = this.s;
        TLRPC.Poll poll = mr8Var.o1;
        xa7 xa7Var = mr8Var.n1;
        if (view == null) {
            view = new hr8(this, this.r);
        }
        kr8 kr8Var = (kr8) view;
        if (i == 0) {
            kr8Var.setAlpha(0.0f);
            return view;
        }
        view.setAlpha(1.0f);
        lr8 lr8Var = (lr8) mr8Var.s1.get(i - 1);
        int size = poll.answers.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            TLRPC.PollAnswer pollAnswer = poll.answers.get(i3);
            if (Arrays.equals(pollAnswer.option, lr8Var.d) && ((jr8) mr8Var.r1.get(lr8Var)) != null) {
                TLRPC.TL_textWithEntities tL_textWithEntities = pollAnswer.text;
                if (xa7Var != null && xa7Var.L2 && (message = xa7Var.k) != null && message.translatedPoll != null) {
                    while (true) {
                        if (i2 >= xa7Var.k.translatedPoll.b.size()) {
                            break;
                        }
                        TLRPC.PollAnswer pollAnswer2 = (TLRPC.PollAnswer) xa7Var.k.translatedPoll.b.get(i2);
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
                kr8Var.a(str, arrayList, mr8Var.z0(lr8Var.d), lr8Var.a, lr8Var.a(), false);
                kr8Var.setTag(2131296587, lr8Var);
                return view;
            }
        }
        return view;
    }

    @Override
    public final boolean V(int i, int i2, bh9 bh9Var) {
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
    public final void W(int i, int i2, bh9 bh9Var) {
        ArrayList<TLRPC.MessageEntity> arrayList;
        String str;
        TLRPC.Message message;
        mr8 mr8Var = this.s;
        TLRPC.Poll poll = mr8Var.o1;
        ArrayList arrayList2 = mr8Var.s1;
        xa7 xa7Var = mr8Var.n1;
        int i3 = bh9Var.f;
        View view = bh9Var.a;
        int i4 = 0;
        if (i3 != 2) {
            if (i3 == 3) {
                lr8 lr8Var = (lr8) arrayList2.get(i - 1);
                ((pub) view).o(2131230874, fi6.G(lr8Var.a - lr8Var.b(), "ShowVotes", new Object[0]), false);
                return;
            }
            return;
        }
        kr8 kr8Var = (kr8) view;
        lr8 lr8Var2 = (lr8) arrayList2.get(i - 1);
        ArrayList arrayList3 = lr8Var2.b;
        byte[] bArr = lr8Var2.d;
        TLRPC.MessagePeerVote messagePeerVote = (TLRPC.MessagePeerVote) arrayList3.get(0);
        int size = poll.answers.size();
        for (int i5 = 0; i5 < size; i5++) {
            TLRPC.PollAnswer pollAnswer = poll.answers.get(i5);
            if (Arrays.equals(pollAnswer.option, bArr) && ((jr8) mr8Var.r1.get(lr8Var2)) != null) {
                TLRPC.TL_textWithEntities tL_textWithEntities = pollAnswer.text;
                if (xa7Var != null && xa7Var.L2 && (message = xa7Var.k) != null && message.translatedPoll != null) {
                    while (true) {
                        if (i4 >= xa7Var.k.translatedPoll.b.size()) {
                            break;
                        }
                        TLRPC.PollAnswer pollAnswer2 = (TLRPC.PollAnswer) xa7Var.k.translatedPoll.b.get(i4);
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
                kr8Var.a(str, arrayList, mr8Var.z0(bArr), lr8Var2.a, lr8Var2.a(), false);
                kr8Var.setTag(2131296587, lr8Var2);
                return;
            }
        }
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        pub pubVar;
        mr8 mr8Var = this.s;
        View view = mr8Var.t1;
        Context context = this.r;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    pub pubVar2 = new pub(23, context, true);
                    pubVar2.setOffsetFromImage(65);
                    xyb.h(vxb.b5, mr8Var.H0, pubVar2);
                    pubVar2.g(vxb.H6, vxb.k6);
                    pubVar = pubVar2;
                } else {
                    View hr8Var = new hr8(this, context);
                    hr8Var.setTag(-33024);
                    pubVar = hr8Var;
                }
            } else {
                ViewParent parent = view.getParent();
                pubVar = view;
                if (parent != null) {
                    ((ViewGroup) view.getParent()).removeView(view);
                    pubVar = view;
                }
            }
        } else {
            pubVar = new PollVotesAlert$UserCell(mr8Var, context);
        }
        return new bh9(pubVar);
    }

    @Override
    public final void y(bh9 bh9Var) {
        boolean z;
        if (bh9Var.f == 0) {
            int b = bh9Var.b();
            int S = S(b);
            int Q = Q(b) - 1;
            PollVotesAlert$UserCell pollVotesAlert$UserCell = (PollVotesAlert$UserCell) bh9Var.a;
            mr8 mr8Var = this.s;
            lr8 lr8Var = (lr8) mr8Var.s1.get(S - 1);
            TLRPC.MessagePeerVote messagePeerVote = (TLRPC.MessagePeerVote) lr8Var.b.get(Q);
            TLObject b2 = ij7.s1(mr8Var.a).b2(ri3.n(messagePeerVote.peer));
            int i = messagePeerVote.date;
            boolean z2 = true;
            if (Q == lr8Var.b() - 1 && TextUtils.isEmpty(lr8Var.c) && !lr8Var.e) {
                z = false;
            } else {
                z = true;
            }
            mf0 mf0Var = pollVotesAlert$UserCell.a;
            sva svaVar = pollVotesAlert$UserCell.b;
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
            pollVotesAlert$UserCell.d.setText(fi6.D0().o0().format(1000 * j));
            pollVotesAlert$UserCell.c.setText(fi6.r(j, true));
            pollVotesAlert$UserCell.s = z;
            if (b2 != null) {
                z2 = false;
            }
            pollVotesAlert$UserCell.x = z2;
            pollVotesAlert$UserCell.w = Q;
            if (b2 == null) {
                svaVar.l("", false);
                mf0Var.setImageDrawable(null);
            } else {
                ad0 ad0Var = pollVotesAlert$UserCell.e;
                TLRPC.User user = pollVotesAlert$UserCell.h;
                if (user != null) {
                    ad0Var.q(user);
                    TLRPC.UserStatus userStatus = pollVotesAlert$UserCell.h.status;
                } else {
                    TLRPC.Chat chat = pollVotesAlert$UserCell.n;
                    if (chat != null) {
                        ad0Var.p(chat);
                    }
                }
                TLRPC.User user2 = pollVotesAlert$UserCell.h;
                if (user2 != null) {
                    String r = klc.r(user2);
                    pollVotesAlert$UserCell.r = r;
                    pollVotesAlert$UserCell.r = o40.f(svaVar, r, false, null, 0);
                } else {
                    TLRPC.Chat chat2 = pollVotesAlert$UserCell.n;
                    if (chat2 != null) {
                        String str = chat2.title;
                        pollVotesAlert$UserCell.r = str;
                        pollVotesAlert$UserCell.r = o40.f(svaVar, str, false, null, 0);
                    } else {
                        pollVotesAlert$UserCell.r = "";
                    }
                }
                svaVar.l(pollVotesAlert$UserCell.r, false);
                vbb vbbVar = pollVotesAlert$UserCell.f;
                TLRPC.User user3 = pollVotesAlert$UserCell.h;
                TLRPC.Chat chat3 = pollVotesAlert$UserCell.n;
                int i2 = vxb.t9;
                mr8 mr8Var2 = pollVotesAlert$UserCell.F;
                pn pnVar = mr8.H1;
                svaVar.i(vbbVar.b(user3, chat3, vxb.u0(i2, mr8Var2.H0), false));
                TLRPC.Chat chat4 = pollVotesAlert$UserCell.n;
                if (chat4 != null) {
                    mf0Var.g(chat4, ad0Var);
                } else {
                    TLRPC.User user4 = pollVotesAlert$UserCell.h;
                    if (user4 != null) {
                        mf0Var.g(user4, ad0Var);
                    } else {
                        mf0Var.setImageDrawable(ad0Var);
                    }
                }
            }
            ArrayList arrayList = pollVotesAlert$UserCell.E;
            if (arrayList != null) {
                Property property = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(mf0Var, property, 0.0f, 1.0f));
                pollVotesAlert$UserCell.E.add(ObjectAnimator.ofFloat(svaVar, property, 0.0f, 1.0f));
                pollVotesAlert$UserCell.E.add(ObjectAnimator.ofFloat(pollVotesAlert$UserCell, mr8.H1, 1.0f, 0.0f));
            } else if (!pollVotesAlert$UserCell.x) {
                pollVotesAlert$UserCell.y = 0.0f;
            }
        }
    }
}
