package defpackage;

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
public final class u63 implements RequestDelegate {
    public final byte a;
    public final w63 b;
    public final d81 c;

    public u63(w63 w63Var, d81 d81Var, byte b) {
        this.a = b;
        this.b = w63Var;
        this.c = d81Var;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final d81 d81Var = this.c;
        final w63 w63Var = this.b;
        switch (b) {
            case 0:
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        d81 d81Var2 = d81Var;
                        w63 w63Var2 = w63Var;
                        switch (b2) {
                            case 0:
                                d81Var2.setLoading(false);
                                if (tLObject2 != null && (tLObject2 instanceof TL_phone.groupCallStreamRtmpUrl)) {
                                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl = (TL_phone.groupCallStreamRtmpUrl) tLObject2;
                                    w63Var2.V1 = groupcallstreamrtmpurl.url;
                                    w63Var2.W1 = groupcallstreamrtmpurl.key;
                                    w63Var2.X1 = new SpannableStringBuilder(w63Var2.W1);
                                    w63Var2.Y1.O(true);
                                    return;
                                }
                                return;
                            default:
                                d81Var2.setLoading(false);
                                if (tLObject2 instanceof TL_phone.groupCallStreamRtmpUrl) {
                                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl2 = (TL_phone.groupCallStreamRtmpUrl) tLObject2;
                                    w63Var2.V1 = groupcallstreamrtmpurl2.url;
                                    w63Var2.W1 = groupcallstreamrtmpurl2.key;
                                    w63Var2.X1 = new SpannableStringBuilder(w63Var2.W1);
                                    w63Var2.Y1.O(true);
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            default:
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        d81 d81Var2 = d81Var;
                        w63 w63Var2 = w63Var;
                        switch (b2) {
                            case 0:
                                d81Var2.setLoading(false);
                                if (tLObject2 != null && (tLObject2 instanceof TL_phone.groupCallStreamRtmpUrl)) {
                                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl = (TL_phone.groupCallStreamRtmpUrl) tLObject2;
                                    w63Var2.V1 = groupcallstreamrtmpurl.url;
                                    w63Var2.W1 = groupcallstreamrtmpurl.key;
                                    w63Var2.X1 = new SpannableStringBuilder(w63Var2.W1);
                                    w63Var2.Y1.O(true);
                                    return;
                                }
                                return;
                            default:
                                d81Var2.setLoading(false);
                                if (tLObject2 instanceof TL_phone.groupCallStreamRtmpUrl) {
                                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl2 = (TL_phone.groupCallStreamRtmpUrl) tLObject2;
                                    w63Var2.V1 = groupcallstreamrtmpurl2.url;
                                    w63Var2.W1 = groupcallstreamrtmpurl2.key;
                                    w63Var2.X1 = new SpannableStringBuilder(w63Var2.W1);
                                    w63Var2.Y1.O(true);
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
