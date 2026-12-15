package defpackage;

import android.graphics.ColorMatrixColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_toncenter;
import org.telegram.tgnet.tl.TL_wallet;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.TimestampAligner;
public final class vrb implements Vector.TLDeserializer, au5, NativeLifecycleLock.NativeDisposer, vd, fzb, gzb, t56 {
    public final byte a;

    public vrb(byte b) {
        this.a = b;
    }

    public static void a() {
        throw new IllegalStateException();
    }

    public static void b(String str) {
        throw new IllegalStateException(str);
    }

    public static void c(Throwable th) {
        throw new RuntimeException(th);
    }

    @Override
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        switch (this.a) {
            case 0:
                return TL_stories.PeerStories.TLdeserialize(inputSerializedData, i, z);
            case 1:
                return TLRPC.TL_recentStory.TLdeserialize(inputSerializedData, i, z);
            case 2:
                return TL_stories.StoryViews.TLdeserialize(inputSerializedData, i, z);
            case 3:
                return TL_stories.MediaArea.TLdeserialize(inputSerializedData, i, z);
            case 4:
                return TL_stories.StoryReaction.TLdeserialize(inputSerializedData, i, z);
            case 5:
                return TL_stories.StoryView.TLdeserialize(inputSerializedData, i, z);
            case 6:
                return TL_toncenter.onrampProviderInfo.TLdeserialize(inputSerializedData, i, z);
            case 7:
                return TL_toncenter.onrampMethodAvailability.TLdeserialize(inputSerializedData, i, z);
            case 8:
                return TLRPC.TL_folderPeer.TLdeserialize(inputSerializedData, i, z);
            case 9:
                return TLRPC.PeerLocated.TLdeserialize(inputSerializedData, i, z);
            case 10:
                return TL_wallet.cardSticker.TLdeserialize(inputSerializedData, i, z);
            case 11:
                return TL_wallet.currencyRate.TLdeserialize(inputSerializedData, i, z);
            case 12:
                return TL_wallet.holderDc.TLdeserialize(inputSerializedData, i, z);
            case 13:
                return TL_wallet.nftAttribute.TLdeserialize(inputSerializedData, i, z);
            case 14:
                return TL_wallet.nftItem.TLdeserialize(inputSerializedData, i, z);
            case 15:
                return TL_wallet.tonConnectRequest.TLdeserialize(inputSerializedData, i, z);
            case 16:
                return TL_wallet.tonConnectSession.TLdeserialize(inputSerializedData, i, z);
            case 17:
                return TL_wallet.walletUserAddress.TLdeserialize(inputSerializedData, i, z);
            case 18:
                return TL_wallet.walletTransaction.TLdeserialize(inputSerializedData, i, z);
            default:
                return TLRPC.PollAnswer.TLdeserialize(inputSerializedData, i, z);
        }
    }

    @Override
    public final void dispose(long j) {
        TimestampAligner.lambda$dispose$1(j);
    }

    @Override
    public final void e(int i, View view) {
        vcc vccVar = (vcc) view;
        ShapeDrawable shapeDrawable = vccVar.j0;
        if (shapeDrawable != null) {
            shapeDrawable.getPaint().setColor(i);
            vccVar.j0.invalidateSelf();
        }
    }

    @Override
    public final int g(View view) {
        ShapeDrawable shapeDrawable = ((vcc) view).j0;
        if (shapeDrawable != null) {
            return shapeDrawable.getPaint().getColor();
        }
        return 0;
    }

    @Override
    public final void k(Exception exc) {
        cg4.g(exc, true);
    }

    @Override
    public final void o(de deVar, int i) {
        switch (this.a) {
            case 23:
                deVar.dismiss();
                return;
            default:
                deVar.dismiss();
                return;
        }
    }

    @Override
    public final void t(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        boolean z4;
        if (!(imageReceiver.k0 instanceof oa4) && !(imageReceiver.T instanceof oa4) && !(imageReceiver.b0 instanceof oa4) && !(imageReceiver.n0 instanceof oa4)) {
            z4 = false;
        } else {
            z4 = true;
        }
        if (!z4) {
            return;
        }
        imageReceiver.p1 = new ColorMatrixColorFilter(new float[]{-1.0f, 0.0f, 0.0f, 0.0f, 255.0f, 0.0f, -1.0f, 0.0f, 0.0f, 255.0f, 0.0f, 0.0f, -1.0f, 0.0f, 255.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
    }

    @Override
    public final void q(ImageReceiver imageReceiver) {
    }

    @Override
    public final void x(int i, Drawable drawable) {
    }
}
