package defpackage;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public abstract class at8 {
    public static int a(fc7 fc7Var) {
        TLRPC.MessageMedia messageMedia;
        long E0;
        int i;
        int i2 = 0;
        if (fc7Var.D == 17) {
            TLRPC.Message message = fc7Var.k;
            int i3 = fc7Var.K1;
            TLRPC.MessageMedia r1 = fc7.r1(message);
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
                        E0 = qi3.n(messageFwdHeader.from_id);
                    } else {
                        E0 = fc7.E0(fc7Var.k);
                    }
                    TLRPC.Chat M0 = pk7.u1(i3).M0(Long.valueOf(-E0));
                    if (M0 != null) {
                        if (M0.left || M0.kicked) {
                            i2 |= 1;
                        }
                        TLRPC.MessageFwdHeader messageFwdHeader2 = message.fwd_from;
                        if (messageFwdHeader2 != null) {
                            i = messageFwdHeader2.date;
                        } else {
                            i = message.date;
                        }
                        if (i - M0.date < 86400) {
                            i2 |= 2;
                        }
                    }
                }
                ArrayList<String> arrayList = tL_messageMediaPoll.poll.countries_iso2;
                if (arrayList != null && !arrayList.isEmpty()) {
                    if (!tL_messageMediaPoll.poll.countries_iso2.contains(pk7.u1(i3).n4.g0.f)) {
                        return i2 | 4;
                    }
                    return i2;
                }
                return i2;
            }
        }
        return 0;
    }

    public static SpannableStringBuilder b(int i, fc7 fc7Var) {
        TLRPC.MessageMedia messageMedia;
        long E0;
        int i2;
        int i3;
        if (fc7Var.D == 17) {
            TLRPC.Message message = fc7Var.k;
            int i4 = fc7Var.K1;
            TLRPC.MessageMedia r1 = fc7.r1(message);
            if (TLRPC.TL_messageMediaPoll.class.isInstance(r1)) {
                messageMedia = (TLRPC.MessageMedia) TLRPC.TL_messageMediaPoll.class.cast(r1);
            } else {
                messageMedia = null;
            }
            TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) messageMedia;
            if (tL_messageMediaPoll != null) {
                if (q7e.a(i, 4)) {
                    ArrayList arrayList = new ArrayList(tL_messageMediaPoll.poll.countries_iso2.size());
                    ArrayList<String> arrayList2 = tL_messageMediaPoll.poll.countries_iso2;
                    int size = arrayList2.size();
                    int i5 = 0;
                    while (i5 < size) {
                        String str = arrayList2.get(i5);
                        i5++;
                        String str2 = str;
                        String i0 = wi6.i0(2131750472, str2);
                        if (!TextUtils.isEmpty(i0)) {
                            str2 = i0;
                        }
                        arrayList.add(str2);
                    }
                    boolean z = tL_messageMediaPoll.poll.subscribers_only;
                    if (arrayList.size() == 1) {
                        if (z) {
                            i3 = 2131746709;
                        } else {
                            i3 = 2131746706;
                        }
                        return bm.W2(wi6.a0(null, null, i3, arrayList.get(0)));
                    }
                    StringBuffer stringBuffer = new StringBuffer();
                    for (int i6 = 0; i6 < arrayList.size() - 1; i6++) {
                        if (stringBuffer.length() > 0) {
                            stringBuffer.append(", ");
                        }
                        stringBuffer.append((String) arrayList.get(i6));
                    }
                    if (z) {
                        i2 = 2131746708;
                    } else {
                        i2 = 2131746705;
                    }
                    return bm.W2(wi6.a0(null, null, i2, stringBuffer, o40.h(1, arrayList)));
                } else if (q7e.a(i, 1)) {
                    TLRPC.MessageFwdHeader messageFwdHeader = message.fwd_from;
                    if (messageFwdHeader != null) {
                        E0 = qi3.n(messageFwdHeader.from_id);
                    } else {
                        E0 = fc7.E0(fc7Var.k);
                    }
                    return bm.W2(wi6.a0(null, null, 2131746710, qi3.t(pk7.u1(i4).M0(Long.valueOf(-E0)))));
                } else if (q7e.a(i, 2)) {
                    return bm.W2(wi6.M0(2131746707, null));
                }
            }
        }
        return null;
    }
}
