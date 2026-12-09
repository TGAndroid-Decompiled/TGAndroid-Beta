package defpackage;

import android.graphics.ColorMatrixColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import com.google.firebase.datatransport.TransportRegistrar;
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
public final class bqb implements Vector.TLDeserializer, bt5, NativeLifecycleLock.NativeDisposer, vd, ixb, jxb, v46, vdc, ts2 {
    public final byte a;

    public bqb(byte b) {
        this.a = b;
    }

    public static void b() {
        throw new IllegalStateException();
    }

    public static void d(String str) {
        throw new IllegalStateException(str);
    }

    public static void f(Throwable th) {
        throw new RuntimeException(th);
    }

    @Override
    public final void a0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        boolean z4;
        if (!(imageReceiver.k0 instanceof y94) && !(imageReceiver.T instanceof y94) && !(imageReceiver.b0 instanceof y94) && !(imageReceiver.n0 instanceof y94)) {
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
    public final void c(int i, View view) {
        xac xacVar = (xac) view;
        ShapeDrawable shapeDrawable = xacVar.j0;
        if (shapeDrawable != null) {
            shapeDrawable.getPaint().setColor(i);
            xacVar.j0.invalidateSelf();
        }
    }

    @Override
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        switch (this.a) {
            case 0:
                return TL_stories.StoryReaction.TLdeserialize(inputSerializedData, i, z);
            case 1:
                return TL_stories.StoryView.TLdeserialize(inputSerializedData, i, z);
            case 2:
                return TL_toncenter.onrampProviderInfo.TLdeserialize(inputSerializedData, i, z);
            case 3:
                return TL_toncenter.onrampMethodAvailability.TLdeserialize(inputSerializedData, i, z);
            case 4:
                return TLRPC.TL_folderPeer.TLdeserialize(inputSerializedData, i, z);
            case 5:
                return TLRPC.PeerLocated.TLdeserialize(inputSerializedData, i, z);
            case 6:
                return TL_wallet.cardSticker.TLdeserialize(inputSerializedData, i, z);
            case 7:
                return TL_wallet.currencyRate.TLdeserialize(inputSerializedData, i, z);
            case 8:
                return TL_wallet.holderDc.TLdeserialize(inputSerializedData, i, z);
            case 9:
                return TL_wallet.nftAttribute.TLdeserialize(inputSerializedData, i, z);
            case 10:
                return TL_wallet.nftItem.TLdeserialize(inputSerializedData, i, z);
            case 11:
                return TL_wallet.tonConnectRequest.TLdeserialize(inputSerializedData, i, z);
            case 12:
                return TL_wallet.tonConnectSession.TLdeserialize(inputSerializedData, i, z);
            case 13:
                return TL_wallet.walletUserAddress.TLdeserialize(inputSerializedData, i, z);
            case 14:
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
    public final int e(View view) {
        ShapeDrawable shapeDrawable = ((xac) view).j0;
        if (shapeDrawable != null) {
            return shapeDrawable.getPaint().getColor();
        }
        return 0;
    }

    @Override
    public final Object e0(ao2 ao2Var) {
        rdc lambda$getComponents$0;
        rdc lambda$getComponents$1;
        rdc lambda$getComponents$2;
        switch (this.a) {
            case 27:
                lambda$getComponents$0 = TransportRegistrar.lambda$getComponents$0(ao2Var);
                return lambda$getComponents$0;
            case 28:
                lambda$getComponents$1 = TransportRegistrar.lambda$getComponents$1(ao2Var);
                return lambda$getComponents$1;
            default:
                lambda$getComponents$2 = TransportRegistrar.lambda$getComponents$2(ao2Var);
                return lambda$getComponents$2;
        }
    }

    @Override
    public final void l(Exception exc) {
        mf4.g(exc, true);
    }

    @Override
    public final void m(de deVar, int i) {
        switch (this.a) {
            case 19:
                deVar.dismiss();
                return;
            default:
                deVar.dismiss();
                return;
        }
    }

    @Override
    public final void K(ImageReceiver imageReceiver) {
    }

    @Override
    public final void a(Exception exc) {
    }

    @Override
    public final void z0(int i, Drawable drawable) {
    }
}
