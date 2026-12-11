package defpackage;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaSessionCompat$QueueItem;
import android.support.v4.media.session.ParcelableVolumeInfo;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import java.lang.ref.WeakReference;
public final class eu6 extends Binder implements wp5 {
    public final WeakReference a;

    public eu6(f07 f07Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaControllerCallback");
        this.a = new WeakReference(f07Var);
    }

    @Override
    public final void N(PlaybackStateCompat playbackStateCompat) {
        f07 f07Var = (f07) this.a.get();
        if (f07Var != null) {
            f07Var.e(2, playbackStateCompat, null);
        }
    }

    @Override
    public final void g(int i) {
        f07 f07Var = (f07) this.a.get();
        if (f07Var != null) {
            f07Var.e(9, Integer.valueOf(i), null);
        }
    }

    @Override
    public final void i(int i) {
        f07 f07Var = (f07) this.a.get();
        if (f07Var != null) {
            f07Var.e(12, Integer.valueOf(i), null);
        }
    }

    @Override
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
        }
        if (i == 1598968902) {
            parcel2.writeString("android.support.v4.media.session.IMediaControllerCallback");
            return true;
        }
        boolean z = false;
        switch (i) {
            case 1:
                String readString = parcel.readString();
                Bundle bundle = (Bundle) aye.a(parcel, Bundle.CREATOR);
                f07 f07Var = (f07) this.a.get();
                if (f07Var != null) {
                    f07Var.e(1, readString, bundle);
                    break;
                }
                break;
            case 2:
                pb5.h();
                return false;
            case 3:
                N((PlaybackStateCompat) aye.a(parcel, PlaybackStateCompat.CREATOR));
                break;
            case 4:
                MediaMetadataCompat mediaMetadataCompat = (MediaMetadataCompat) aye.a(parcel, MediaMetadataCompat.CREATOR);
                pb5.h();
                return false;
            case 5:
                parcel.createTypedArrayList(MediaSessionCompat$QueueItem.CREATOR);
                pb5.h();
                return false;
            case 6:
                CharSequence charSequence = (CharSequence) aye.a(parcel, TextUtils.CHAR_SEQUENCE_CREATOR);
                pb5.h();
                return false;
            case 7:
                Bundle bundle2 = (Bundle) aye.a(parcel, Bundle.CREATOR);
                pb5.h();
                return false;
            case 8:
                ParcelableVolumeInfo parcelableVolumeInfo = (ParcelableVolumeInfo) aye.a(parcel, ParcelableVolumeInfo.CREATOR);
                pb5.h();
                return false;
            case 9:
                g(parcel.readInt());
                break;
            case 10:
                parcel.readInt();
                break;
            case 11:
                if (parcel.readInt() != 0) {
                    z = true;
                }
                f07 f07Var2 = (f07) this.a.get();
                if (f07Var2 != null) {
                    f07Var2.e(11, Boolean.valueOf(z), null);
                    break;
                }
                break;
            case 12:
                i(parcel.readInt());
                break;
            case 13:
                f07 f07Var3 = (f07) this.a.get();
                if (f07Var3 != null) {
                    f07Var3.e(13, null, null);
                    break;
                }
                break;
            default:
                return super.onTransact(i, parcel, parcel2, i2);
        }
        return true;
    }

    @Override
    public final IBinder asBinder() {
        return this;
    }
}
