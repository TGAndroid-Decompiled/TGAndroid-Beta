package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_feed;
public final class e18 implements RequestDelegate {
    public final byte a;
    public final int b;
    public final cxc c;

    public e18(int i, cxc cxcVar, byte b) {
        this.a = b;
        this.b = i;
        this.c = cxcVar;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final cxc cxcVar = this.c;
        final int i = this.b;
        switch (b) {
            case 0:
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        TL_feed.FeedSettings feedSettings;
                        boolean z;
                        byte b2 = r4;
                        cxc cxcVar2 = cxcVar;
                        int i2 = i;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof TL_feed.FeedMessages) {
                                    feedSettings = g18.p((TL_feed.FeedMessages) tLObject2);
                                } else {
                                    feedSettings = null;
                                }
                                g18.a(i2, feedSettings);
                                if (feedSettings != null) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                cxcVar2.a(Boolean.valueOf(z));
                                return;
                            default:
                                boolean z2 = tLObject2 instanceof TL_feed.FeedSettings;
                                if (z2) {
                                    g18.a(i2, (TL_feed.FeedSettings) tLObject2);
                                }
                                if (cxcVar2 != null) {
                                    cxcVar2.a(Boolean.valueOf(z2));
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
                        TL_feed.FeedSettings feedSettings;
                        boolean z;
                        byte b2 = r4;
                        cxc cxcVar2 = cxcVar;
                        int i2 = i;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof TL_feed.FeedMessages) {
                                    feedSettings = g18.p((TL_feed.FeedMessages) tLObject2);
                                } else {
                                    feedSettings = null;
                                }
                                g18.a(i2, feedSettings);
                                if (feedSettings != null) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                cxcVar2.a(Boolean.valueOf(z));
                                return;
                            default:
                                boolean z2 = tLObject2 instanceof TL_feed.FeedSettings;
                                if (z2) {
                                    g18.a(i2, (TL_feed.FeedSettings) tLObject2);
                                }
                                if (cxcVar2 != null) {
                                    cxcVar2.a(Boolean.valueOf(z2));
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
