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
import org.telegram.tgnet.tl.TL_wallet;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.TimestampAligner;
import org.webrtc.TurnCustomizer;
public final class llb implements Vector.TLDeserializer, rp5, NativeLifecycleLock.NativeDisposer, fd, ssb, tsb, i16, g9c, dr2 {
    public final byte a;

    public llb(byte b) {
        this.a = b;
    }

    public static void c() {
        throw new IllegalStateException();
    }

    public static void f(Object obj, String str) {
        throw new RuntimeException(str + obj);
    }

    public static void g(String str) {
        throw new IllegalStateException(str);
    }

    public static void h(Throwable th) {
        throw new RuntimeException(th);
    }

    @Override
    public final void a(int i, View view) {
        j6c j6cVar = (j6c) view;
        ShapeDrawable shapeDrawable = j6cVar.j0;
        if (shapeDrawable != null) {
            shapeDrawable.getPaint().setColor(i);
            j6cVar.j0.invalidateSelf();
        }
    }

    @Override
    public final Object b0(km2 km2Var) {
        c9c lambda$getComponents$0;
        c9c lambda$getComponents$1;
        c9c lambda$getComponents$2;
        switch (this.a) {
            case 22:
                lambda$getComponents$0 = TransportRegistrar.lambda$getComponents$0(km2Var);
                return lambda$getComponents$0;
            case 23:
                lambda$getComponents$1 = TransportRegistrar.lambda$getComponents$1(km2Var);
                return lambda$getComponents$1;
            default:
                lambda$getComponents$2 = TransportRegistrar.lambda$getComponents$2(km2Var);
                return lambda$getComponents$2;
        }
    }

    @Override
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        switch (this.a) {
            case 0:
                return TLRPC.PeerLocated.TLdeserialize(inputSerializedData, i, z);
            case 1:
                return TL_wallet.cardSticker.TLdeserialize(inputSerializedData, i, z);
            case 2:
                return TL_wallet.currencyRate.TLdeserialize(inputSerializedData, i, z);
            case 3:
                return TL_wallet.holderDc.TLdeserialize(inputSerializedData, i, z);
            case 4:
                return TL_wallet.nftAttribute.TLdeserialize(inputSerializedData, i, z);
            case 5:
                return TL_wallet.nftItem.TLdeserialize(inputSerializedData, i, z);
            case 6:
                return TL_wallet.tonConnectRequest.TLdeserialize(inputSerializedData, i, z);
            case 7:
                return TL_wallet.tonConnectSession.TLdeserialize(inputSerializedData, i, z);
            case 8:
                return TL_wallet.walletUserAddress.TLdeserialize(inputSerializedData, i, z);
            case 9:
                return TL_wallet.walletTransaction.TLdeserialize(inputSerializedData, i, z);
            default:
                return TLRPC.PollAnswer.TLdeserialize(inputSerializedData, i, z);
        }
    }

    @Override
    public final void dispose(long j) {
        switch (this.a) {
            case 13:
                TimestampAligner.lambda$dispose$1(j);
                return;
            default:
                TurnCustomizer.lambda$dispose$0(j);
                return;
        }
    }

    @Override
    public final int e(View view) {
        ShapeDrawable shapeDrawable = ((j6c) view).j0;
        if (shapeDrawable != null) {
            return shapeDrawable.getPaint().getColor();
        }
        return 0;
    }

    @Override
    public final void n(Exception exc) {
        ed4.g(exc, true);
    }

    @Override
    public final void u(id idVar, int i) {
        switch (this.a) {
            case 14:
                idVar.dismiss();
                return;
            default:
                idVar.dismiss();
                return;
        }
    }

    @Override
    public final void w(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        boolean z4;
        if (!(imageReceiver.k0 instanceof a84) && !(imageReceiver.T instanceof a84) && !(imageReceiver.b0 instanceof a84) && !(imageReceiver.n0 instanceof a84)) {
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
    public final void d(Exception exc) {
    }

    @Override
    public final void t(ImageReceiver imageReceiver) {
    }

    @Override
    public final void G(int i, Drawable drawable) {
    }
}
