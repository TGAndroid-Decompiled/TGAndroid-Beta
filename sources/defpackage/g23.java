package defpackage;

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
public final class g23 implements RequestDelegate {
    public final byte a;
    public final i23 b;
    public final d51 c;

    public g23(i23 i23Var, d51 d51Var, byte b) {
        this.a = b;
        this.b = i23Var;
        this.c = d51Var;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final d51 d51Var = this.c;
        final i23 i23Var = this.b;
        switch (b) {
            case 0:
                hl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        d51 d51Var2 = d51Var;
                        i23 i23Var2 = i23Var;
                        switch (b2) {
                            case 0:
                                d51Var2.setLoading(false);
                                if (tLObject2 != null && (tLObject2 instanceof TL_phone.groupCallStreamRtmpUrl)) {
                                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl = (TL_phone.groupCallStreamRtmpUrl) tLObject2;
                                    i23Var2.W1 = groupcallstreamrtmpurl.url;
                                    i23Var2.X1 = groupcallstreamrtmpurl.key;
                                    i23Var2.Y1 = new SpannableStringBuilder(i23Var2.X1);
                                    i23Var2.Z1.O(true);
                                    return;
                                }
                                return;
                            default:
                                d51Var2.setLoading(false);
                                if (tLObject2 instanceof TL_phone.groupCallStreamRtmpUrl) {
                                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl2 = (TL_phone.groupCallStreamRtmpUrl) tLObject2;
                                    i23Var2.W1 = groupcallstreamrtmpurl2.url;
                                    i23Var2.X1 = groupcallstreamrtmpurl2.key;
                                    i23Var2.Y1 = new SpannableStringBuilder(i23Var2.X1);
                                    i23Var2.Z1.O(true);
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            default:
                hl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        d51 d51Var2 = d51Var;
                        i23 i23Var2 = i23Var;
                        switch (b2) {
                            case 0:
                                d51Var2.setLoading(false);
                                if (tLObject2 != null && (tLObject2 instanceof TL_phone.groupCallStreamRtmpUrl)) {
                                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl = (TL_phone.groupCallStreamRtmpUrl) tLObject2;
                                    i23Var2.W1 = groupcallstreamrtmpurl.url;
                                    i23Var2.X1 = groupcallstreamrtmpurl.key;
                                    i23Var2.Y1 = new SpannableStringBuilder(i23Var2.X1);
                                    i23Var2.Z1.O(true);
                                    return;
                                }
                                return;
                            default:
                                d51Var2.setLoading(false);
                                if (tLObject2 instanceof TL_phone.groupCallStreamRtmpUrl) {
                                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl2 = (TL_phone.groupCallStreamRtmpUrl) tLObject2;
                                    i23Var2.W1 = groupcallstreamrtmpurl2.url;
                                    i23Var2.X1 = groupcallstreamrtmpurl2.key;
                                    i23Var2.Y1 = new SpannableStringBuilder(i23Var2.X1);
                                    i23Var2.Z1.O(true);
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
        }
    }
}
