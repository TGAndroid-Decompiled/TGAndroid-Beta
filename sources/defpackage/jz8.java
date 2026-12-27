package defpackage;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public abstract class jz8 {
    public static int a(vh7 vh7Var) {
        TLRPC.MessageMedia messageMedia;
        long E0;
        int i;
        int i2 = 0;
        if (vh7Var.D == 17) {
            TLRPC.Message message = vh7Var.k;
            int i3 = vh7Var.K1;
            TLRPC.MessageMedia r1 = vh7.r1(message);
            if (TLRPC.TL_messageMediaPoll.class.isInstance(r1)) {
                messageMedia = (TLRPC.MessageMedia) TLRPC.TL_messageMediaPoll.class.cast(r1);
            } else {
                messageMedia = null;
            }
            TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) messageMedia;
            if (tL_messageMediaPoll != null) {
                TLRPC.Poll poll = tL_messageMediaPoll.poll;
                if (poll.closed) {
                    i2 = 8;
                }
                if (poll.subscribers_only) {
                    TLRPC.MessageFwdHeader messageFwdHeader = message.fwd_from;
                    if (messageFwdHeader != null) {
                        E0 = dm3.n(messageFwdHeader.from_id);
                    } else {
                        E0 = vh7.E0(vh7Var.k);
                    }
                    TLRPC.Chat O0 = kq7.w1(i3).O0(Long.valueOf(-E0));
                    if (O0 != null) {
                        if (O0.left || O0.kicked) {
                            i2 |= 1;
                        }
                        TLRPC.MessageFwdHeader messageFwdHeader2 = message.fwd_from;
                        if (messageFwdHeader2 != null) {
                            i = messageFwdHeader2.date;
                        } else {
                            i = message.date;
                        }
                        if (i - O0.date < 86400) {
                            i2 |= 2;
                        }
                    }
                }
                ArrayList<String> arrayList = tL_messageMediaPoll.poll.countries_iso2;
                if (arrayList != null && !arrayList.isEmpty()) {
                    if (!tL_messageMediaPoll.poll.countries_iso2.contains(kq7.w1(i3).r4.g0.f)) {
                        return i2 | 4;
                    }
                    return i2;
                }
                return i2;
            }
        }
        return 0;
    }

    public static SpannableStringBuilder b(int i, vh7 vh7Var) {
        TLRPC.MessageMedia messageMedia;
        long E0;
        int i2;
        int i3;
        if (vh7Var.D == 17) {
            TLRPC.Message message = vh7Var.k;
            int i4 = vh7Var.K1;
            TLRPC.MessageMedia r1 = vh7.r1(message);
            if (TLRPC.TL_messageMediaPoll.class.isInstance(r1)) {
                messageMedia = (TLRPC.MessageMedia) TLRPC.TL_messageMediaPoll.class.cast(r1);
            } else {
                messageMedia = null;
            }
            TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) messageMedia;
            if (tL_messageMediaPoll != null) {
                if (e1g.a(i, 4)) {
                    ArrayList arrayList = new ArrayList(tL_messageMediaPoll.poll.countries_iso2.size());
                    ArrayList<String> arrayList2 = tL_messageMediaPoll.poll.countries_iso2;
                    int size = arrayList2.size();
                    int i5 = 0;
                    while (i5 < size) {
                        String str = arrayList2.get(i5);
                        i5++;
                        String str2 = str;
                        String i0 = qo6.i0(2131750439, str2);
                        if (!TextUtils.isEmpty(i0)) {
                            str2 = i0;
                        }
                        arrayList.add(str2);
                    }
                    boolean z = tL_messageMediaPoll.poll.subscribers_only;
                    if (arrayList.size() == 1) {
                        if (z) {
                            i3 = 2131746681;
                        } else {
                            i3 = 2131746678;
                        }
                        return an.X2(qo6.a0(null, null, i3, arrayList.get(0)));
                    }
                    StringBuffer stringBuffer = new StringBuffer();
                    for (int i6 = 0; i6 < arrayList.size() - 1; i6++) {
                        if (stringBuffer.length() > 0) {
                            stringBuffer.append(", ");
                        }
                        stringBuffer.append((String) arrayList.get(i6));
                    }
                    if (z) {
                        i2 = 2131746680;
                    } else {
                        i2 = 2131746677;
                    }
                    return an.X2(qo6.a0(null, null, i2, stringBuffer, w50.g(1, arrayList)));
                } else if (e1g.a(i, 1)) {
                    TLRPC.MessageFwdHeader messageFwdHeader = message.fwd_from;
                    if (messageFwdHeader != null) {
                        E0 = dm3.n(messageFwdHeader.from_id);
                    } else {
                        E0 = vh7.E0(vh7Var.k);
                    }
                    return an.X2(qo6.a0(null, null, 2131746682, dm3.t(kq7.w1(i4).O0(Long.valueOf(-E0)))));
                } else if (e1g.a(i, 2)) {
                    return an.X2(qo6.M0(2131746679, null));
                }
            }
        }
        return null;
    }
}
