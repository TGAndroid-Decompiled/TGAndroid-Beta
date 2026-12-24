package defpackage;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public abstract class oz8 {
    public static int a(fi7 fi7Var) {
        TLRPC.MessageMedia messageMedia;
        long E0;
        int i;
        int i2 = 0;
        if (fi7Var.D == 17) {
            TLRPC.Message message = fi7Var.k;
            int i3 = fi7Var.K1;
            TLRPC.MessageMedia r1 = fi7.r1(message);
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
                        E0 = km3.n(messageFwdHeader.from_id);
                    } else {
                        E0 = fi7.E0(fi7Var.k);
                    }
                    TLRPC.Chat N0 = pq7.v1(i3).N0(Long.valueOf(-E0));
                    if (N0 != null) {
                        if (N0.left || N0.kicked) {
                            i2 |= 1;
                        }
                        TLRPC.MessageFwdHeader messageFwdHeader2 = message.fwd_from;
                        if (messageFwdHeader2 != null) {
                            i = messageFwdHeader2.date;
                        } else {
                            i = message.date;
                        }
                        if (i - N0.date < 86400) {
                            i2 |= 2;
                        }
                    }
                }
                ArrayList<String> arrayList = tL_messageMediaPoll.poll.countries_iso2;
                if (arrayList != null && !arrayList.isEmpty()) {
                    if (!tL_messageMediaPoll.poll.countries_iso2.contains(pq7.v1(i3).r4.g0.f)) {
                        return i2 | 4;
                    }
                    return i2;
                }
                return i2;
            }
        }
        return 0;
    }

    public static SpannableStringBuilder b(int i, fi7 fi7Var) {
        TLRPC.MessageMedia messageMedia;
        long E0;
        int i2;
        int i3;
        if (fi7Var.D == 17) {
            TLRPC.Message message = fi7Var.k;
            int i4 = fi7Var.K1;
            TLRPC.MessageMedia r1 = fi7.r1(message);
            if (TLRPC.TL_messageMediaPoll.class.isInstance(r1)) {
                messageMedia = (TLRPC.MessageMedia) TLRPC.TL_messageMediaPoll.class.cast(r1);
            } else {
                messageMedia = null;
            }
            TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) messageMedia;
            if (tL_messageMediaPoll != null) {
                if (the.a(i, 4)) {
                    ArrayList arrayList = new ArrayList(tL_messageMediaPoll.poll.countries_iso2.size());
                    ArrayList<String> arrayList2 = tL_messageMediaPoll.poll.countries_iso2;
                    int size = arrayList2.size();
                    int i5 = 0;
                    while (i5 < size) {
                        String str = arrayList2.get(i5);
                        i5++;
                        String str2 = str;
                        String i0 = xo6.i0(2131750439, str2);
                        if (!TextUtils.isEmpty(i0)) {
                            str2 = i0;
                        }
                        arrayList.add(str2);
                    }
                    boolean z = tL_messageMediaPoll.poll.subscribers_only;
                    if (arrayList.size() == 1) {
                        if (z) {
                            i3 = 2131746678;
                        } else {
                            i3 = 2131746675;
                        }
                        return cn.W2(xo6.a0(null, null, i3, arrayList.get(0)));
                    }
                    StringBuffer stringBuffer = new StringBuffer();
                    for (int i6 = 0; i6 < arrayList.size() - 1; i6++) {
                        if (stringBuffer.length() > 0) {
                            stringBuffer.append(", ");
                        }
                        stringBuffer.append((String) arrayList.get(i6));
                    }
                    if (z) {
                        i2 = 2131746677;
                    } else {
                        i2 = 2131746674;
                    }
                    return cn.W2(xo6.a0(null, null, i2, stringBuffer, y50.g(1, arrayList)));
                } else if (the.a(i, 1)) {
                    TLRPC.MessageFwdHeader messageFwdHeader = message.fwd_from;
                    if (messageFwdHeader != null) {
                        E0 = km3.n(messageFwdHeader.from_id);
                    } else {
                        E0 = fi7.E0(fi7Var.k);
                    }
                    return cn.W2(xo6.a0(null, null, 2131746679, km3.t(pq7.v1(i4).N0(Long.valueOf(-E0)))));
                } else if (the.a(i, 2)) {
                    return cn.W2(xo6.M0(2131746676, null));
                }
            }
        }
        return null;
    }
}
