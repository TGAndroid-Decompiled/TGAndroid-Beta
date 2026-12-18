package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_feed;
public final class f08 implements RequestDelegate {
    public final byte a;
    public final int b;
    public final yvc c;

    public f08(int i, yvc yvcVar, byte b) {
        this.a = b;
        this.b = i;
        this.c = yvcVar;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final yvc yvcVar = this.c;
        final int i = this.b;
        switch (b) {
            case 0:
                cm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        TL_feed.FeedSettings feedSettings;
                        boolean z;
                        byte b2 = r4;
                        yvc yvcVar2 = yvcVar;
                        int i2 = i;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof TL_feed.FeedMessages) {
                                    feedSettings = h08.p((TL_feed.FeedMessages) tLObject2);
                                } else {
                                    feedSettings = null;
                                }
                                h08.a(i2, feedSettings);
                                if (feedSettings != null) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                yvcVar2.a(Boolean.valueOf(z));
                                return;
                            default:
                                boolean z2 = tLObject2 instanceof TL_feed.FeedSettings;
                                if (z2) {
                                    h08.a(i2, (TL_feed.FeedSettings) tLObject2);
                                }
                                if (yvcVar2 != null) {
                                    yvcVar2.a(Boolean.valueOf(z2));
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
                        TL_feed.FeedSettings feedSettings;
                        boolean z;
                        byte b2 = r4;
                        yvc yvcVar2 = yvcVar;
                        int i2 = i;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof TL_feed.FeedMessages) {
                                    feedSettings = h08.p((TL_feed.FeedMessages) tLObject2);
                                } else {
                                    feedSettings = null;
                                }
                                h08.a(i2, feedSettings);
                                if (feedSettings != null) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                yvcVar2.a(Boolean.valueOf(z));
                                return;
                            default:
                                boolean z2 = tLObject2 instanceof TL_feed.FeedSettings;
                                if (z2) {
                                    h08.a(i2, (TL_feed.FeedSettings) tLObject2);
                                }
                                if (yvcVar2 != null) {
                                    yvcVar2.a(Boolean.valueOf(z2));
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
