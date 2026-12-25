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
public final class sy8 extends pn9 {
    public final Context r;
    public final xy8 s;

    public sy8(xy8 xy8Var, Context context) {
        this.s = xy8Var;
        this.r = context;
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(un9 un9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override
    public final int M(int i) {
        int i2 = 1;
        if (i == 0) {
            return 1;
        }
        wy8 wy8Var = (wy8) this.s.v1.get(i - 1);
        int b = wy8Var.b() + 1;
        if (TextUtils.isEmpty(wy8Var.c) && !wy8Var.e) {
            i2 = 0;
        }
        return b + i2;
    }

    @Override
    public final Object O(int i, int i2) {
        int i3;
        ArrayList arrayList = this.s.v1;
        if (i == 0) {
            return 293145;
        }
        int i4 = i - 1;
        if (i2 == 0) {
            return -928312;
        }
        if (i4 >= 0 && i4 < arrayList.size() && (i3 = i2 - 1) < ((wy8) arrayList.get(i4)).b()) {
            return Integer.valueOf(Objects.hash(Long.valueOf(im3.n(((TLRPC.MessagePeerVote) ((wy8) arrayList.get(i4)).b.get(i3)).peer))));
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
        if (i2 - 1 < ((wy8) this.s.v1.get(i - 1)).b()) {
            return 0;
        }
        return 3;
    }

    @Override
    public final int R() {
        return this.s.v1.size() + 1;
    }

    @Override
    public final View T(int i, View view) {
        ArrayList<TLRPC.MessageEntity> arrayList;
        String str;
        TLRPC.Message message;
        xy8 xy8Var = this.s;
        TLRPC.Poll poll = xy8Var.r1;
        qh7 qh7Var = xy8Var.q1;
        if (view == null) {
            view = new ry8(this, this.r);
        }
        vy8 vy8Var = (vy8) view;
        if (i == 0) {
            vy8Var.setAlpha(0.0f);
            return view;
        }
        view.setAlpha(1.0f);
        wy8 wy8Var = (wy8) xy8Var.v1.get(i - 1);
        int size = poll.answers.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            TLRPC.PollAnswer pollAnswer = poll.answers.get(i3);
            if (Arrays.equals(pollAnswer.option, wy8Var.d) && ((ty8) xy8Var.u1.get(wy8Var)) != null) {
                TLRPC.TL_textWithEntities tL_textWithEntities = pollAnswer.text;
                if (qh7Var != null && qh7Var.M2 && (message = qh7Var.k) != null && message.translatedPoll != null) {
                    while (true) {
                        if (i2 >= qh7Var.k.translatedPoll.b.size()) {
                            break;
                        }
                        TLRPC.PollAnswer pollAnswer2 = (TLRPC.PollAnswer) qh7Var.k.translatedPoll.b.get(i2);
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
                vy8Var.a(str, arrayList, xy8Var.A0(wy8Var.d), wy8Var.a, wy8Var.a(), false);
                vy8Var.setTag(2131296587, wy8Var);
                return view;
            }
        }
        return view;
    }

    @Override
    public final boolean V(int i, int i2, vo9 vo9Var) {
        if (i != 0 && i2 != 0) {
            ArrayList arrayList = this.s.y1;
            if (arrayList == null || arrayList.isEmpty()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void W(int i, int i2, vo9 vo9Var) {
        ArrayList<TLRPC.MessageEntity> arrayList;
        String str;
        TLRPC.Message message;
        xy8 xy8Var = this.s;
        TLRPC.Poll poll = xy8Var.r1;
        ArrayList arrayList2 = xy8Var.v1;
        qh7 qh7Var = xy8Var.q1;
        int i3 = vo9Var.f;
        View view = vo9Var.a;
        int i4 = 0;
        if (i3 != 2) {
            if (i3 == 3) {
                wy8 wy8Var = (wy8) arrayList2.get(i - 1);
                ((w3c) view).o(2131230875, uo6.G(wy8Var.a - wy8Var.b(), "ShowVotes", new Object[0]), false);
                return;
            }
            return;
        }
        vy8 vy8Var = (vy8) view;
        wy8 wy8Var2 = (wy8) arrayList2.get(i - 1);
        ArrayList arrayList3 = wy8Var2.b;
        byte[] bArr = wy8Var2.d;
        TLRPC.MessagePeerVote messagePeerVote = (TLRPC.MessagePeerVote) arrayList3.get(0);
        int size = poll.answers.size();
        for (int i5 = 0; i5 < size; i5++) {
            TLRPC.PollAnswer pollAnswer = poll.answers.get(i5);
            if (Arrays.equals(pollAnswer.option, bArr) && ((ty8) xy8Var.u1.get(wy8Var2)) != null) {
                TLRPC.TL_textWithEntities tL_textWithEntities = pollAnswer.text;
                if (qh7Var != null && qh7Var.M2 && (message = qh7Var.k) != null && message.translatedPoll != null) {
                    while (true) {
                        if (i4 >= qh7Var.k.translatedPoll.b.size()) {
                            break;
                        }
                        TLRPC.PollAnswer pollAnswer2 = (TLRPC.PollAnswer) qh7Var.k.translatedPoll.b.get(i4);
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
                vy8Var.a(str, arrayList, xy8Var.A0(bArr), wy8Var2.a, wy8Var2.a(), false);
                vy8Var.setTag(2131296587, wy8Var2);
                return;
            }
        }
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        w3c w3cVar;
        xy8 xy8Var = this.s;
        View view = xy8Var.w1;
        Context context = this.r;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    w3c w3cVar2 = new w3c(23, context, true);
                    w3cVar2.setOffsetFromImage(65);
                    f8c.h(d7c.b5, xy8Var.K0, w3cVar2);
                    w3cVar2.g(d7c.H6, d7c.k6);
                    w3cVar = w3cVar2;
                } else {
                    View ry8Var = new ry8(this, context);
                    ry8Var.setTag(-33024);
                    w3cVar = ry8Var;
                }
            } else {
                ViewParent parent = view.getParent();
                w3cVar = view;
                if (parent != null) {
                    ((ViewGroup) view.getParent()).removeView(view);
                    w3cVar = view;
                }
            }
        } else {
            w3cVar = new PollVotesAlert$UserCell(xy8Var, context);
        }
        return new vo9(w3cVar);
    }

    @Override
    public final void y(vo9 vo9Var) {
        boolean z;
        if (vo9Var.f == 0) {
            int b = vo9Var.b();
            int S = S(b);
            int Q = Q(b) - 1;
            PollVotesAlert$UserCell pollVotesAlert$UserCell = (PollVotesAlert$UserCell) vo9Var.a;
            xy8 xy8Var = this.s;
            wy8 wy8Var = (wy8) xy8Var.v1.get(S - 1);
            TLRPC.MessagePeerVote messagePeerVote = (TLRPC.MessagePeerVote) wy8Var.b.get(Q);
            TLObject f2 = cq7.w1(xy8Var.a).f2(im3.n(messagePeerVote.peer));
            int i = messagePeerVote.date;
            boolean z2 = true;
            if (Q == wy8Var.b() - 1 && TextUtils.isEmpty(wy8Var.c) && !wy8Var.e) {
                z = false;
            } else {
                z = true;
            }
            yg0 yg0Var = pollVotesAlert$UserCell.a;
            q4b q4bVar = pollVotesAlert$UserCell.b;
            if (f2 instanceof TLRPC.User) {
                pollVotesAlert$UserCell.h = (TLRPC.User) f2;
                pollVotesAlert$UserCell.n = null;
            } else if (f2 instanceof TLRPC.Chat) {
                pollVotesAlert$UserCell.n = (TLRPC.Chat) f2;
                pollVotesAlert$UserCell.h = null;
            } else {
                pollVotesAlert$UserCell.h = null;
                pollVotesAlert$UserCell.n = null;
            }
            long j = i;
            pollVotesAlert$UserCell.d.setText(uo6.D0().o0().format(1000 * j));
            pollVotesAlert$UserCell.c.setText(uo6.r(j, true));
            pollVotesAlert$UserCell.s = z;
            if (f2 != null) {
                z2 = false;
            }
            pollVotesAlert$UserCell.x = z2;
            pollVotesAlert$UserCell.w = Q;
            if (f2 == null) {
                q4bVar.l("", false);
                yg0Var.setImageDrawable(null);
            } else {
                le0 le0Var = pollVotesAlert$UserCell.e;
                TLRPC.User user = pollVotesAlert$UserCell.h;
                if (user != null) {
                    le0Var.q(user);
                    TLRPC.UserStatus userStatus = pollVotesAlert$UserCell.h.status;
                } else {
                    TLRPC.Chat chat = pollVotesAlert$UserCell.n;
                    if (chat != null) {
                        le0Var.p(chat);
                    }
                }
                TLRPC.User user2 = pollVotesAlert$UserCell.h;
                if (user2 != null) {
                    String r = lvc.r(user2);
                    pollVotesAlert$UserCell.r = r;
                    pollVotesAlert$UserCell.r = y50.f(q4bVar, r, false, null, 0);
                } else {
                    TLRPC.Chat chat2 = pollVotesAlert$UserCell.n;
                    if (chat2 != null) {
                        String str = chat2.title;
                        pollVotesAlert$UserCell.r = str;
                        pollVotesAlert$UserCell.r = y50.f(q4bVar, str, false, null, 0);
                    } else {
                        pollVotesAlert$UserCell.r = "";
                    }
                }
                q4bVar.l(pollVotesAlert$UserCell.r, false);
                skb skbVar = pollVotesAlert$UserCell.f;
                TLRPC.User user3 = pollVotesAlert$UserCell.h;
                TLRPC.Chat chat3 = pollVotesAlert$UserCell.n;
                int i2 = d7c.t9;
                xy8 xy8Var2 = pollVotesAlert$UserCell.I;
                ro roVar = xy8.K1;
                q4bVar.i(skbVar.b(user3, chat3, d7c.u0(i2, xy8Var2.K0), false));
                TLRPC.Chat chat4 = pollVotesAlert$UserCell.n;
                if (chat4 != null) {
                    yg0Var.g(chat4, le0Var);
                } else {
                    TLRPC.User user4 = pollVotesAlert$UserCell.h;
                    if (user4 != null) {
                        yg0Var.g(user4, le0Var);
                    } else {
                        yg0Var.setImageDrawable(le0Var);
                    }
                }
            }
            ArrayList arrayList = pollVotesAlert$UserCell.H;
            if (arrayList != null) {
                Property property = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(yg0Var, property, 0.0f, 1.0f));
                pollVotesAlert$UserCell.H.add(ObjectAnimator.ofFloat(q4bVar, property, 0.0f, 1.0f));
                pollVotesAlert$UserCell.H.add(ObjectAnimator.ofFloat(pollVotesAlert$UserCell, xy8.K1, 1.0f, 0.0f));
            } else if (!pollVotesAlert$UserCell.x) {
                pollVotesAlert$UserCell.y = 0.0f;
            }
        }
    }
}
