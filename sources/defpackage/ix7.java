package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class ix7 implements gr7 {
    public final String a;
    public final int b;
    public final long c;
    public final ex7 d;

    public ix7(String str, int i, long j, ex7 ex7Var) {
        this.a = str;
        this.b = i;
        this.c = j;
        this.d = ex7Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object[] objArr) {
        TLRPC.Message message;
        if (i == 1 && objArr.length >= 2) {
            Object obj = objArr[1];
            if (obj instanceof ArrayList) {
                ArrayList arrayList = (ArrayList) obj;
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj2 = arrayList.get(i3);
                    i3++;
                    if ((obj2 instanceof z77) && (message = ((z77) obj2).k) != null) {
                        TLRPC.MessageAction messageAction = message.action;
                        if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                            TL_stars.StarGift starGift = ((TLRPC.TL_messageActionStarGiftUnique) messageAction).gift;
                            if (starGift instanceof TL_stars.TL_starGiftUnique) {
                                String str = ((TL_stars.TL_starGiftUnique) starGift).slug;
                                String str2 = this.a;
                                if (TextUtils.equals(str2, str)) {
                                    f2b v = f2b.v(this.b, false);
                                    v.O(str2);
                                    v.M(this.c);
                                    this.d.run();
                                    return;
                                }
                            } else {
                                continue;
                            }
                        } else {
                            continue;
                        }
                    }
                }
            }
        }
    }
}
