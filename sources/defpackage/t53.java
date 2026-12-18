package defpackage;

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
public final class t53 implements RequestDelegate {
    public final byte a;
    public final v53 b;
    public final f71 c;

    public t53(v53 v53Var, f71 f71Var, byte b) {
        this.a = b;
        this.b = v53Var;
        this.c = f71Var;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final f71 f71Var = this.c;
        final v53 v53Var = this.b;
        switch (b) {
            case 0:
                cm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        f71 f71Var2 = f71Var;
                        v53 v53Var2 = v53Var;
                        switch (b2) {
                            case 0:
                                f71Var2.setLoading(false);
                                if (tLObject2 != null && (tLObject2 instanceof TL_phone.groupCallStreamRtmpUrl)) {
                                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl = (TL_phone.groupCallStreamRtmpUrl) tLObject2;
                                    v53Var2.V1 = groupcallstreamrtmpurl.url;
                                    v53Var2.W1 = groupcallstreamrtmpurl.key;
                                    v53Var2.X1 = new SpannableStringBuilder(v53Var2.W1);
                                    v53Var2.Y1.O(true);
                                    return;
                                }
                                return;
                            default:
                                f71Var2.setLoading(false);
                                if (tLObject2 instanceof TL_phone.groupCallStreamRtmpUrl) {
                                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl2 = (TL_phone.groupCallStreamRtmpUrl) tLObject2;
                                    v53Var2.V1 = groupcallstreamrtmpurl2.url;
                                    v53Var2.W1 = groupcallstreamrtmpurl2.key;
                                    v53Var2.X1 = new SpannableStringBuilder(v53Var2.W1);
                                    v53Var2.Y1.O(true);
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            default:
                cm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        f71 f71Var2 = f71Var;
                        v53 v53Var2 = v53Var;
                        switch (b2) {
                            case 0:
                                f71Var2.setLoading(false);
                                if (tLObject2 != null && (tLObject2 instanceof TL_phone.groupCallStreamRtmpUrl)) {
                                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl = (TL_phone.groupCallStreamRtmpUrl) tLObject2;
                                    v53Var2.V1 = groupcallstreamrtmpurl.url;
                                    v53Var2.W1 = groupcallstreamrtmpurl.key;
                                    v53Var2.X1 = new SpannableStringBuilder(v53Var2.W1);
                                    v53Var2.Y1.O(true);
                                    return;
                                }
                                return;
                            default:
                                f71Var2.setLoading(false);
                                if (tLObject2 instanceof TL_phone.groupCallStreamRtmpUrl) {
                                    TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl2 = (TL_phone.groupCallStreamRtmpUrl) tLObject2;
                                    v53Var2.V1 = groupcallstreamrtmpurl2.url;
                                    v53Var2.W1 = groupcallstreamrtmpurl2.key;
                                    v53Var2.X1 = new SpannableStringBuilder(v53Var2.W1);
                                    v53Var2.Y1.O(true);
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
