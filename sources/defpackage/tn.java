package defpackage;

import java.util.Map;
import java.util.function.ToIntFunction;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
public final class tn implements ToIntFunction {
    public final byte a;

    public tn(byte b) {
        this.a = b;
    }

    @Override
    public final int applyAsInt(Object obj) {
        switch (this.a) {
            case 0:
                return ((un) obj).d;
            case 1:
                return ((un) obj).e;
            case 2:
                return ((em0) obj).a;
            case 3:
                return ((xa7) obj).j1();
            case 4:
                return -((TLRPC.TL_forumTopic) obj).top_message;
            case 5:
                return ((c15) obj).e.bid_date;
            case 6:
                return ((String) ((Map.Entry) obj).getKey()).hashCode();
            case 7:
                wo5 wo5Var = (wo5) obj;
                return wo5Var.d - wo5Var.b;
            case 8:
                return Integer.parseInt((String) obj);
            case 9:
                return ((TLRPC.Message) obj).id;
            case 10:
                return ((TLRPC.Message) obj).id;
            case 11:
                kfc kfcVar = (kfc) obj;
                int i = kfcVar.date;
                if (i <= 0 || kfcVar.reaction != null) {
                    return Integer.MIN_VALUE;
                }
                return -i;
            case 12:
                kfc kfcVar2 = (kfc) obj;
                int i2 = kfcVar2.date;
                if (i2 <= 0 || kfcVar2.reaction != null) {
                    return Integer.MIN_VALUE;
                }
                return -i2;
            case 13:
                return -((zrc) obj).date;
            case 14:
                return ((TL_stars.StarGift) obj).sold_out ? 1 : 0;
            case 15:
                if (!((TL_stars.StarGift) obj).birthday) {
                    return 0;
                }
                return -1;
            case 16:
                return ((TL_stars.StarGift) obj).sold_out ? 1 : 0;
            case 17:
                return ((TL_stars.StarGift) obj).sold_out ? 1 : 0;
            case 18:
                if (!((TL_stars.StarGift) obj).birthday) {
                    return 0;
                }
                return -1;
            case 19:
                return ((TL_stars.StarGift) obj).sold_out ? 1 : 0;
            case 20:
                return ((TL_stories.StoryItem) obj).date;
            case 21:
                return -((TL_stories.StoryItem) h50.g(1, ((nic) obj).stories)).date;
            default:
                return ((Integer) ((Object[]) obj)[1]).intValue();
        }
    }
}
