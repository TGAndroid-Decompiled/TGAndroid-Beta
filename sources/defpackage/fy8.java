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
public final class fy8 extends wm9 {
    public final Context r;
    public final jy8 s;

    public fy8(jy8 jy8Var, Context context) {
        this.s = jy8Var;
        this.r = context;
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(bn9 bn9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override
    public final int M(int i) {
        int i2 = 1;
        if (i == 0) {
            return 1;
        }
        iy8 iy8Var = (iy8) this.s.v1.get(i - 1);
        int b = iy8Var.b() + 1;
        if (TextUtils.isEmpty(iy8Var.c) && !iy8Var.e) {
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
        if (i4 >= 0 && i4 < arrayList.size() && (i3 = i2 - 1) < ((iy8) arrayList.get(i4)).b()) {
            return Integer.valueOf(Objects.hash(Long.valueOf(gl3.n(((TLRPC.MessagePeerVote) ((iy8) arrayList.get(i4)).b.get(i3)).peer))));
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
        if (i2 - 1 < ((iy8) this.s.v1.get(i - 1)).b()) {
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
        jy8 jy8Var = this.s;
        TLRPC.Poll poll = jy8Var.r1;
        ug7 ug7Var = jy8Var.q1;
        if (view == null) {
            view = new ey8(this, this.r);
        }
        hy8 hy8Var = (hy8) view;
        if (i == 0) {
            hy8Var.setAlpha(0.0f);
            return view;
        }
        view.setAlpha(1.0f);
        iy8 iy8Var = (iy8) jy8Var.v1.get(i - 1);
        int size = poll.answers.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            TLRPC.PollAnswer pollAnswer = poll.answers.get(i3);
            if (Arrays.equals(pollAnswer.option, iy8Var.d) && ((gy8) jy8Var.u1.get(iy8Var)) != null) {
                TLRPC.TL_textWithEntities tL_textWithEntities = pollAnswer.text;
                if (ug7Var != null && ug7Var.L2 && (message = ug7Var.k) != null && message.translatedPoll != null) {
                    while (true) {
                        if (i2 >= ug7Var.k.translatedPoll.b.size()) {
                            break;
                        }
                        TLRPC.PollAnswer pollAnswer2 = (TLRPC.PollAnswer) ug7Var.k.translatedPoll.b.get(i2);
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
                hy8Var.a(str, arrayList, jy8Var.y0(iy8Var.d), iy8Var.a, iy8Var.a(), false);
                hy8Var.setTag(2131296587, iy8Var);
                return view;
            }
        }
        return view;
    }

    @Override
    public final boolean V(int i, int i2, co9 co9Var) {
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
    public final void W(int i, int i2, co9 co9Var) {
        ArrayList<TLRPC.MessageEntity> arrayList;
        String str;
        TLRPC.Message message;
        jy8 jy8Var = this.s;
        TLRPC.Poll poll = jy8Var.r1;
        ArrayList arrayList2 = jy8Var.v1;
        ug7 ug7Var = jy8Var.q1;
        int i3 = co9Var.f;
        View view = co9Var.a;
        int i4 = 0;
        if (i3 != 2) {
            if (i3 == 3) {
                iy8 iy8Var = (iy8) arrayList2.get(i - 1);
                ((b3c) view).o(2131230874, on6.G(iy8Var.a - iy8Var.b(), "ShowVotes", new Object[0]), false);
                return;
            }
            return;
        }
        hy8 hy8Var = (hy8) view;
        iy8 iy8Var2 = (iy8) arrayList2.get(i - 1);
        ArrayList arrayList3 = iy8Var2.b;
        byte[] bArr = iy8Var2.d;
        TLRPC.MessagePeerVote messagePeerVote = (TLRPC.MessagePeerVote) arrayList3.get(0);
        int size = poll.answers.size();
        for (int i5 = 0; i5 < size; i5++) {
            TLRPC.PollAnswer pollAnswer = poll.answers.get(i5);
            if (Arrays.equals(pollAnswer.option, bArr) && ((gy8) jy8Var.u1.get(iy8Var2)) != null) {
                TLRPC.TL_textWithEntities tL_textWithEntities = pollAnswer.text;
                if (ug7Var != null && ug7Var.L2 && (message = ug7Var.k) != null && message.translatedPoll != null) {
                    while (true) {
                        if (i4 >= ug7Var.k.translatedPoll.b.size()) {
                            break;
                        }
                        TLRPC.PollAnswer pollAnswer2 = (TLRPC.PollAnswer) ug7Var.k.translatedPoll.b.get(i4);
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
                hy8Var.a(str, arrayList, jy8Var.y0(bArr), iy8Var2.a, iy8Var2.a(), false);
                hy8Var.setTag(2131296587, iy8Var2);
                return;
            }
        }
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        b3c b3cVar;
        jy8 jy8Var = this.s;
        View view = jy8Var.w1;
        Context context = this.r;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    b3c b3cVar2 = new b3c(23, context, true);
                    b3cVar2.setOffsetFromImage(65);
                    m7c.h(j6c.b5, jy8Var.K0, b3cVar2);
                    b3cVar2.g(j6c.H6, j6c.k6);
                    b3cVar = b3cVar2;
                } else {
                    View ey8Var = new ey8(this, context);
                    ey8Var.setTag(-33024);
                    b3cVar = ey8Var;
                }
            } else {
                ViewParent parent = view.getParent();
                b3cVar = view;
                if (parent != null) {
                    ((ViewGroup) view.getParent()).removeView(view);
                    b3cVar = view;
                }
            }
        } else {
            b3cVar = new PollVotesAlert$UserCell(jy8Var, context);
        }
        return new co9(b3cVar);
    }

    @Override
    public final void y(co9 co9Var) {
        boolean z;
        if (co9Var.f == 0) {
            int b = co9Var.b();
            int S = S(b);
            int Q = Q(b) - 1;
            PollVotesAlert$UserCell pollVotesAlert$UserCell = (PollVotesAlert$UserCell) co9Var.a;
            jy8 jy8Var = this.s;
            iy8 iy8Var = (iy8) jy8Var.v1.get(S - 1);
            TLRPC.MessagePeerVote messagePeerVote = (TLRPC.MessagePeerVote) iy8Var.b.get(Q);
            TLObject b2 = ep7.s1(jy8Var.a).b2(gl3.n(messagePeerVote.peer));
            int i = messagePeerVote.date;
            boolean z2 = true;
            if (Q == iy8Var.b() - 1 && TextUtils.isEmpty(iy8Var.c) && !iy8Var.e) {
                z = false;
            } else {
                z = true;
            }
            xf0 xf0Var = pollVotesAlert$UserCell.a;
            t3b t3bVar = pollVotesAlert$UserCell.b;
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
            pollVotesAlert$UserCell.d.setText(on6.D0().o0().format(1000 * j));
            pollVotesAlert$UserCell.c.setText(on6.r(j, true));
            pollVotesAlert$UserCell.s = z;
            if (b2 != null) {
                z2 = false;
            }
            pollVotesAlert$UserCell.x = z2;
            pollVotesAlert$UserCell.w = Q;
            if (b2 == null) {
                t3bVar.l("", false);
                xf0Var.setImageDrawable(null);
            } else {
                ld0 ld0Var = pollVotesAlert$UserCell.e;
                TLRPC.User user = pollVotesAlert$UserCell.h;
                if (user != null) {
                    ld0Var.q(user);
                    TLRPC.UserStatus userStatus = pollVotesAlert$UserCell.h.status;
                } else {
                    TLRPC.Chat chat = pollVotesAlert$UserCell.n;
                    if (chat != null) {
                        ld0Var.p(chat);
                    }
                }
                TLRPC.User user2 = pollVotesAlert$UserCell.h;
                if (user2 != null) {
                    String r = muc.r(user2);
                    pollVotesAlert$UserCell.r = r;
                    pollVotesAlert$UserCell.r = y40.f(t3bVar, r, false, null, 0);
                } else {
                    TLRPC.Chat chat2 = pollVotesAlert$UserCell.n;
                    if (chat2 != null) {
                        String str = chat2.title;
                        pollVotesAlert$UserCell.r = str;
                        pollVotesAlert$UserCell.r = y40.f(t3bVar, str, false, null, 0);
                    } else {
                        pollVotesAlert$UserCell.r = "";
                    }
                }
                t3bVar.l(pollVotesAlert$UserCell.r, false);
                tjb tjbVar = pollVotesAlert$UserCell.f;
                TLRPC.User user3 = pollVotesAlert$UserCell.h;
                TLRPC.Chat chat3 = pollVotesAlert$UserCell.n;
                int i2 = j6c.t9;
                jy8 jy8Var2 = pollVotesAlert$UserCell.I;
                qn qnVar = jy8.K1;
                t3bVar.i(tjbVar.b(user3, chat3, j6c.u0(i2, jy8Var2.K0), false));
                TLRPC.Chat chat4 = pollVotesAlert$UserCell.n;
                if (chat4 != null) {
                    xf0Var.g(chat4, ld0Var);
                } else {
                    TLRPC.User user4 = pollVotesAlert$UserCell.h;
                    if (user4 != null) {
                        xf0Var.g(user4, ld0Var);
                    } else {
                        xf0Var.setImageDrawable(ld0Var);
                    }
                }
            }
            ArrayList arrayList = pollVotesAlert$UserCell.H;
            if (arrayList != null) {
                Property property = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(xf0Var, property, 0.0f, 1.0f));
                pollVotesAlert$UserCell.H.add(ObjectAnimator.ofFloat(t3bVar, property, 0.0f, 1.0f));
                pollVotesAlert$UserCell.H.add(ObjectAnimator.ofFloat(pollVotesAlert$UserCell, jy8.K1, 1.0f, 0.0f));
            } else if (!pollVotesAlert$UserCell.x) {
                pollVotesAlert$UserCell.y = 0.0f;
            }
        }
    }
}
