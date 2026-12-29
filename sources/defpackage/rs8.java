package defpackage;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public abstract class rs8 {
    public static int a(dc7 dc7Var) {
        TLRPC.MessageMedia messageMedia;
        long E0;
        int i;
        int i2 = 0;
        if (dc7Var.D == 17) {
            TLRPC.Message message = dc7Var.k;
            int i3 = dc7Var.K1;
            TLRPC.MessageMedia s1 = dc7.s1(message);
            if (TLRPC.TL_messageMediaPoll.class.isInstance(s1)) {
                messageMedia = (TLRPC.MessageMedia) TLRPC.TL_messageMediaPoll.class.cast(s1);
            } else {
                messageMedia = null;
            }
            TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) messageMedia;
            if (tL_messageMediaPoll != null) {
                gmc gmcVar = tL_messageMediaPoll.poll;
                if (gmcVar.closed) {
                    i2 = 8;
                }
                if (gmcVar.subscribers_only) {
                    zhc zhcVar = message.fwd_from;
                    if (zhcVar != null) {
                        E0 = gj3.n(zhcVar.from_id);
                    } else {
                        E0 = dc7.E0(dc7Var.k);
                    }
                    bxb O0 = mk7.w1(i3).O0(Long.valueOf(-E0));
                    if (O0 != null) {
                        if (O0.left || O0.kicked) {
                            i2 |= 1;
                        }
                        zhc zhcVar2 = message.fwd_from;
                        if (zhcVar2 != null) {
                            i = zhcVar2.date;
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
                    if (!tL_messageMediaPoll.poll.countries_iso2.contains((String) mk7.w1(i3).r4.g0.g)) {
                        return i2 | 4;
                    }
                    return i2;
                }
                return i2;
            }
        }
        return 0;
    }

    public static SpannableStringBuilder b(int i, dc7 dc7Var) {
        TLRPC.MessageMedia messageMedia;
        long E0;
        int i2;
        int i3;
        if (dc7Var.D == 17) {
            TLRPC.Message message = dc7Var.k;
            int i4 = dc7Var.K1;
            TLRPC.MessageMedia s1 = dc7.s1(message);
            if (TLRPC.TL_messageMediaPoll.class.isInstance(s1)) {
                messageMedia = (TLRPC.MessageMedia) TLRPC.TL_messageMediaPoll.class.cast(s1);
            } else {
                messageMedia = null;
            }
            TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) messageMedia;
            if (tL_messageMediaPoll != null) {
                if (uvg.a(i, 4)) {
                    ArrayList arrayList = new ArrayList(tL_messageMediaPoll.poll.countries_iso2.size());
                    ArrayList<String> arrayList2 = tL_messageMediaPoll.poll.countries_iso2;
                    int size = arrayList2.size();
                    int i5 = 0;
                    while (i5 < size) {
                        String str = arrayList2.get(i5);
                        i5++;
                        String str2 = str;
                        String i0 = fj6.i0(2131750439, str2);
                        if (!TextUtils.isEmpty(i0)) {
                            str2 = i0;
                        }
                        arrayList.add(str2);
                    }
                    boolean z = tL_messageMediaPoll.poll.subscribers_only;
                    if (arrayList.size() == 1) {
                        if (z) {
                            i3 = 2131746648;
                        } else {
                            i3 = 2131746645;
                        }
                        return nm.X2(fj6.a0(null, null, i3, arrayList.get(0)));
                    }
                    StringBuffer stringBuffer = new StringBuffer();
                    for (int i6 = 0; i6 < arrayList.size() - 1; i6++) {
                        if (stringBuffer.length() > 0) {
                            stringBuffer.append(", ");
                        }
                        stringBuffer.append((String) arrayList.get(i6));
                    }
                    if (z) {
                        i2 = 2131746647;
                    } else {
                        i2 = 2131746644;
                    }
                    return nm.X2(fj6.a0(null, null, i2, stringBuffer, h50.g(1, arrayList)));
                } else if (uvg.a(i, 1)) {
                    zhc zhcVar = message.fwd_from;
                    if (zhcVar != null) {
                        E0 = gj3.n(zhcVar.from_id);
                    } else {
                        E0 = dc7.E0(dc7Var.k);
                    }
                    return nm.X2(fj6.a0(null, null, 2131746649, gj3.t(mk7.w1(i4).O0(Long.valueOf(-E0)))));
                } else if (uvg.a(i, 2)) {
                    return nm.X2(fj6.M0(2131746646, null));
                }
            }
        }
        return null;
    }
}
