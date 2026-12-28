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
public final class fv6 extends Binder implements xq5 {
    public final WeakReference a;

    public fv6(d17 d17Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaControllerCallback");
        this.a = new WeakReference(d17Var);
    }

    @Override
    public final void N(PlaybackStateCompat playbackStateCompat) {
        d17 d17Var = (d17) this.a.get();
        if (d17Var != null) {
            d17Var.e(2, playbackStateCompat, null);
        }
    }

    @Override
    public final void g(int i) {
        d17 d17Var = (d17) this.a.get();
        if (d17Var != null) {
            d17Var.e(9, Integer.valueOf(i), null);
        }
    }

    @Override
    public final void i(int i) {
        d17 d17Var = (d17) this.a.get();
        if (d17Var != null) {
            d17Var.e(12, Integer.valueOf(i), null);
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
                Bundle bundle = (Bundle) nnh.a(parcel, Bundle.CREATOR);
                d17 d17Var = (d17) this.a.get();
                if (d17Var != null) {
                    d17Var.e(1, readString, bundle);
                    break;
                }
                break;
            case 2:
                ua5.i();
                return false;
            case 3:
                N((PlaybackStateCompat) nnh.a(parcel, PlaybackStateCompat.CREATOR));
                break;
            case 4:
                MediaMetadataCompat mediaMetadataCompat = (MediaMetadataCompat) nnh.a(parcel, MediaMetadataCompat.CREATOR);
                ua5.i();
                return false;
            case 5:
                parcel.createTypedArrayList(MediaSessionCompat$QueueItem.CREATOR);
                ua5.i();
                return false;
            case 6:
                CharSequence charSequence = (CharSequence) nnh.a(parcel, TextUtils.CHAR_SEQUENCE_CREATOR);
                ua5.i();
                return false;
            case 7:
                Bundle bundle2 = (Bundle) nnh.a(parcel, Bundle.CREATOR);
                ua5.i();
                return false;
            case 8:
                ParcelableVolumeInfo parcelableVolumeInfo = (ParcelableVolumeInfo) nnh.a(parcel, ParcelableVolumeInfo.CREATOR);
                ua5.i();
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
                d17 d17Var2 = (d17) this.a.get();
                if (d17Var2 != null) {
                    d17Var2.e(11, Boolean.valueOf(z), null);
                    break;
                }
                break;
            case 12:
                i(parcel.readInt());
                break;
            case 13:
                d17 d17Var3 = (d17) this.a.get();
                if (d17Var3 != null) {
                    d17Var3.e(13, null, null);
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
