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
public final class iq8 extends te9 {
    public final Context r;
    public final mq8 s;

    public iq8(mq8 mq8Var, Context context) {
        this.s = mq8Var;
        this.r = context;
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(ye9 ye9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override
    public final int M(int i) {
        int i2 = 1;
        if (i == 0) {
            return 1;
        }
        lq8 lq8Var = (lq8) this.s.s1.get(i - 1);
        int b = lq8Var.b() + 1;
        if (TextUtils.isEmpty(lq8Var.c) && !lq8Var.e) {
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
        if (i4 >= 0 && i4 < arrayList.size() && (i3 = i2 - 1) < ((lq8) arrayList.get(i4)).b()) {
            return Integer.valueOf(Objects.hash(Long.valueOf(fi3.n(((TLRPC.MessagePeerVote) ((lq8) arrayList.get(i4)).b.get(i3)).peer))));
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
        if (i2 - 1 < ((lq8) this.s.s1.get(i - 1)).b()) {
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
        mq8 mq8Var = this.s;
        TLRPC.Poll poll = mq8Var.o1;
        ca7 ca7Var = mq8Var.n1;
        if (view == null) {
            view = new hq8(this, this.r);
        }
        kq8 kq8Var = (kq8) view;
        if (i == 0) {
            kq8Var.setAlpha(0.0f);
            return view;
        }
        view.setAlpha(1.0f);
        lq8 lq8Var = (lq8) mq8Var.s1.get(i - 1);
        int size = poll.answers.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            TLRPC.PollAnswer pollAnswer = poll.answers.get(i3);
            if (Arrays.equals(pollAnswer.option, lq8Var.d) && ((jq8) mq8Var.r1.get(lq8Var)) != null) {
                TLRPC.TL_textWithEntities tL_textWithEntities = pollAnswer.text;
                if (ca7Var != null && ca7Var.L2 && (message = ca7Var.k) != null && message.translatedPoll != null) {
                    while (true) {
                        if (i2 >= ca7Var.k.translatedPoll.b.size()) {
                            break;
                        }
                        TLRPC.PollAnswer pollAnswer2 = (TLRPC.PollAnswer) ca7Var.k.translatedPoll.b.get(i2);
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
                kq8Var.a(str, arrayList, mq8Var.z0(lq8Var.d), lq8Var.a, lq8Var.a(), false);
                kq8Var.setTag(2131296587, lq8Var);
                return view;
            }
        }
        return view;
    }

    @Override
    public final boolean V(int i, int i2, zf9 zf9Var) {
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
    public final void W(int i, int i2, zf9 zf9Var) {
        ArrayList<TLRPC.MessageEntity> arrayList;
        String str;
        TLRPC.Message message;
        mq8 mq8Var = this.s;
        TLRPC.Poll poll = mq8Var.o1;
        ArrayList arrayList2 = mq8Var.s1;
        ca7 ca7Var = mq8Var.n1;
        int i3 = zf9Var.f;
        View view = zf9Var.a;
        int i4 = 0;
        if (i3 != 2) {
            if (i3 == 3) {
                lq8 lq8Var = (lq8) arrayList2.get(i - 1);
                ((btb) view).o(2131230874, jh6.G(lq8Var.a - lq8Var.b(), "ShowVotes", new Object[0]), false);
                return;
            }
            return;
        }
        kq8 kq8Var = (kq8) view;
        lq8 lq8Var2 = (lq8) arrayList2.get(i - 1);
        ArrayList arrayList3 = lq8Var2.b;
        byte[] bArr = lq8Var2.d;
        TLRPC.MessagePeerVote messagePeerVote = (TLRPC.MessagePeerVote) arrayList3.get(0);
        int size = poll.answers.size();
        for (int i5 = 0; i5 < size; i5++) {
            TLRPC.PollAnswer pollAnswer = poll.answers.get(i5);
            if (Arrays.equals(pollAnswer.option, bArr) && ((jq8) mq8Var.r1.get(lq8Var2)) != null) {
                TLRPC.TL_textWithEntities tL_textWithEntities = pollAnswer.text;
                if (ca7Var != null && ca7Var.L2 && (message = ca7Var.k) != null && message.translatedPoll != null) {
                    while (true) {
                        if (i4 >= ca7Var.k.translatedPoll.b.size()) {
                            break;
                        }
                        TLRPC.PollAnswer pollAnswer2 = (TLRPC.PollAnswer) ca7Var.k.translatedPoll.b.get(i4);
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
                kq8Var.a(str, arrayList, mq8Var.z0(bArr), lq8Var2.a, lq8Var2.a(), false);
                kq8Var.setTag(2131296587, lq8Var2);
                return;
            }
        }
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        btb btbVar;
        mq8 mq8Var = this.s;
        View view = mq8Var.t1;
        Context context = this.r;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    btb btbVar2 = new btb(23, context, true);
                    btbVar2.setOffsetFromImage(65);
                    hxb.h(jwb.h5, mq8Var.H0, btbVar2);
                    btbVar2.g(jwb.N6, jwb.q6);
                    btbVar = btbVar2;
                } else {
                    View hq8Var = new hq8(this, context);
                    hq8Var.setTag(-33024);
                    btbVar = hq8Var;
                }
            } else {
                ViewParent parent = view.getParent();
                btbVar = view;
                if (parent != null) {
                    ((ViewGroup) view.getParent()).removeView(view);
                    btbVar = view;
                }
            }
        } else {
            btbVar = new PollVotesAlert$UserCell(mq8Var, context);
        }
        return new zf9(btbVar);
    }

    @Override
    public final void y(zf9 zf9Var) {
        boolean z;
        if (zf9Var.f == 0) {
            int b = zf9Var.b();
            int S = S(b);
            int Q = Q(b) - 1;
            PollVotesAlert$UserCell pollVotesAlert$UserCell = (PollVotesAlert$UserCell) zf9Var.a;
            mq8 mq8Var = this.s;
            lq8 lq8Var = (lq8) mq8Var.s1.get(S - 1);
            TLRPC.MessagePeerVote messagePeerVote = (TLRPC.MessagePeerVote) lq8Var.b.get(Q);
            TLObject b2 = li7.s1(mq8Var.a).b2(fi3.n(messagePeerVote.peer));
            int i = messagePeerVote.date;
            boolean z2 = true;
            if (Q == lq8Var.b() - 1 && TextUtils.isEmpty(lq8Var.c) && !lq8Var.e) {
                z = false;
            } else {
                z = true;
            }
            lf0 lf0Var = pollVotesAlert$UserCell.a;
            kua kuaVar = pollVotesAlert$UserCell.b;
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
            pollVotesAlert$UserCell.d.setText(jh6.D0().o0().format(1000 * j));
            pollVotesAlert$UserCell.c.setText(jh6.r(j, true));
            pollVotesAlert$UserCell.s = z;
            if (b2 != null) {
                z2 = false;
            }
            pollVotesAlert$UserCell.x = z2;
            pollVotesAlert$UserCell.w = Q;
            if (b2 == null) {
                kuaVar.l("", false);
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
                    String r = rjc.r(user2);
                    pollVotesAlert$UserCell.r = r;
                    pollVotesAlert$UserCell.r = j10.f(kuaVar, r, false, null, 0);
                } else {
                    TLRPC.Chat chat2 = pollVotesAlert$UserCell.n;
                    if (chat2 != null) {
                        String str = chat2.title;
                        pollVotesAlert$UserCell.r = str;
                        pollVotesAlert$UserCell.r = j10.f(kuaVar, str, false, null, 0);
                    } else {
                        pollVotesAlert$UserCell.r = "";
                    }
                }
                kuaVar.l(pollVotesAlert$UserCell.r, false);
                iab iabVar = pollVotesAlert$UserCell.f;
                TLRPC.User user3 = pollVotesAlert$UserCell.h;
                TLRPC.Chat chat3 = pollVotesAlert$UserCell.n;
                int i2 = jwb.z9;
                mq8 mq8Var2 = pollVotesAlert$UserCell.F;
                on onVar = mq8.H1;
                kuaVar.i(iabVar.b(user3, chat3, jwb.w0(i2, mq8Var2.H0), false));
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
                pollVotesAlert$UserCell.E.add(ObjectAnimator.ofFloat(kuaVar, property, 0.0f, 1.0f));
                pollVotesAlert$UserCell.E.add(ObjectAnimator.ofFloat(pollVotesAlert$UserCell, mq8.H1, 1.0f, 0.0f));
            } else if (!pollVotesAlert$UserCell.x) {
                pollVotesAlert$UserCell.y = 0.0f;
            }
        }
    }
}
