package defpackage;

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
public final class c33 implements RequestDelegate {
    public final byte a;
    public final e33 b;
    public final c61 c;

    public c33(e33 e33Var, c61 c61Var, byte b) {
        this.a = b;
        this.b = e33Var;
        this.c = c61Var;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final c61 c61Var = this.c;
        final e33 e33Var = this.b;
        switch (b) {
            case 0:
                hm.c3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        c61 c61Var2 = c61Var;
                        e33 e33Var2 = e33Var;
                        switch (b2) {
                            case 0:
                                c61Var2.setLoading(false);
                                if (tLObject2 != null && (tLObject2 instanceof TL_phone.groupCallStreamRtmpUrl)) {
                                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl = (TL_phone.groupCallStreamRtmpUrl) tLObject2;
                                    e33Var2.W1 = groupcallstreamrtmpurl.url;
                                    e33Var2.X1 = groupcallstreamrtmpurl.key;
                                    e33Var2.Y1 = new SpannableStringBuilder(e33Var2.X1);
                                    e33Var2.Z1.O(true);
                                    return;
                                }
                                return;
                            default:
                                c61Var2.setLoading(false);
                                if (tLObject2 instanceof TL_phone.groupCallStreamRtmpUrl) {
                                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl2 = (TL_phone.groupCallStreamRtmpUrl) tLObject2;
                                    e33Var2.W1 = groupcallstreamrtmpurl2.url;
                                    e33Var2.X1 = groupcallstreamrtmpurl2.key;
                                    e33Var2.Y1 = new SpannableStringBuilder(e33Var2.X1);
                                    e33Var2.Z1.O(true);
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            default:
                hm.c3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        c61 c61Var2 = c61Var;
                        e33 e33Var2 = e33Var;
                        switch (b2) {
                            case 0:
                                c61Var2.setLoading(false);
                                if (tLObject2 != null && (tLObject2 instanceof TL_phone.groupCallStreamRtmpUrl)) {
                                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl = (TL_phone.groupCallStreamRtmpUrl) tLObject2;
                                    e33Var2.W1 = groupcallstreamrtmpurl.url;
                                    e33Var2.X1 = groupcallstreamrtmpurl.key;
                                    e33Var2.Y1 = new SpannableStringBuilder(e33Var2.X1);
                                    e33Var2.Z1.O(true);
                                    return;
                                }
                                return;
                            default:
                                c61Var2.setLoading(false);
                                if (tLObject2 instanceof TL_phone.groupCallStreamRtmpUrl) {
                                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl2 = (TL_phone.groupCallStreamRtmpUrl) tLObject2;
                                    e33Var2.W1 = groupcallstreamrtmpurl2.url;
                                    e33Var2.X1 = groupcallstreamrtmpurl2.key;
                                    e33Var2.Y1 = new SpannableStringBuilder(e33Var2.X1);
                                    e33Var2.Z1.O(true);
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
