package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_feed;
public final class ct7 implements RequestDelegate {
    public final byte a;
    public final int b;
    public final xkc c;

    public ct7(int i, xkc xkcVar, byte b) {
        this.a = b;
        this.b = i;
        this.c = xkcVar;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final xkc xkcVar = this.c;
        final int i = this.b;
        switch (b) {
            case 0:
                am.f3(new Runnable() {
                    @Override
                    public final void run() {
                        TL_feed.FeedSettings feedSettings;
                        boolean z;
                        byte b2 = r4;
                        xkc xkcVar2 = xkcVar;
                        int i2 = i;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof TL_feed.FeedMessages) {
                                    feedSettings = et7.p((TL_feed.FeedMessages) tLObject2);
                                } else {
                                    feedSettings = null;
                                }
                                et7.a(i2, feedSettings);
                                if (feedSettings != null) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                xkcVar2.a(Boolean.valueOf(z));
                                return;
                            default:
                                boolean z2 = tLObject2 instanceof TL_feed.FeedSettings;
                                if (z2) {
                                    et7.a(i2, (TL_feed.FeedSettings) tLObject2);
                                }
                                if (xkcVar2 != null) {
                                    xkcVar2.a(Boolean.valueOf(z2));
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            default:
                am.f3(new Runnable() {
                    @Override
                    public final void run() {
                        TL_feed.FeedSettings feedSettings;
                        boolean z;
                        byte b2 = r4;
                        xkc xkcVar2 = xkcVar;
                        int i2 = i;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof TL_feed.FeedMessages) {
                                    feedSettings = et7.p((TL_feed.FeedMessages) tLObject2);
                                } else {
                                    feedSettings = null;
                                }
                                et7.a(i2, feedSettings);
                                if (feedSettings != null) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                xkcVar2.a(Boolean.valueOf(z));
                                return;
                            default:
                                boolean z2 = tLObject2 instanceof TL_feed.FeedSettings;
                                if (z2) {
                                    et7.a(i2, (TL_feed.FeedSettings) tLObject2);
                                }
                                if (xkcVar2 != null) {
                                    xkcVar2.a(Boolean.valueOf(z2));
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
