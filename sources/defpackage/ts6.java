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
public final class ts6 extends Binder implements eo5 {
    public final WeakReference a;

    public ts6(uy6 uy6Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaControllerCallback");
        this.a = new WeakReference(uy6Var);
    }

    @Override
    public final void N(PlaybackStateCompat playbackStateCompat) {
        uy6 uy6Var = (uy6) this.a.get();
        if (uy6Var != null) {
            uy6Var.e(2, playbackStateCompat, null);
        }
    }

    @Override
    public final void g(int i) {
        uy6 uy6Var = (uy6) this.a.get();
        if (uy6Var != null) {
            uy6Var.e(9, Integer.valueOf(i), null);
        }
    }

    @Override
    public final void i(int i) {
        uy6 uy6Var = (uy6) this.a.get();
        if (uy6Var != null) {
            uy6Var.e(12, Integer.valueOf(i), null);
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
                Bundle bundle = (Bundle) nve.a(parcel, Bundle.CREATOR);
                uy6 uy6Var = (uy6) this.a.get();
                if (uy6Var != null) {
                    uy6Var.e(1, readString, bundle);
                    break;
                }
                break;
            case 2:
                u95.g();
                return false;
            case 3:
                N((PlaybackStateCompat) nve.a(parcel, PlaybackStateCompat.CREATOR));
                break;
            case 4:
                MediaMetadataCompat mediaMetadataCompat = (MediaMetadataCompat) nve.a(parcel, MediaMetadataCompat.CREATOR);
                u95.g();
                return false;
            case 5:
                parcel.createTypedArrayList(MediaSessionCompat$QueueItem.CREATOR);
                u95.g();
                return false;
            case 6:
                CharSequence charSequence = (CharSequence) nve.a(parcel, TextUtils.CHAR_SEQUENCE_CREATOR);
                u95.g();
                return false;
            case 7:
                Bundle bundle2 = (Bundle) nve.a(parcel, Bundle.CREATOR);
                u95.g();
                return false;
            case 8:
                ParcelableVolumeInfo parcelableVolumeInfo = (ParcelableVolumeInfo) nve.a(parcel, ParcelableVolumeInfo.CREATOR);
                u95.g();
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
                uy6 uy6Var2 = (uy6) this.a.get();
                if (uy6Var2 != null) {
                    uy6Var2.e(11, Boolean.valueOf(z), null);
                    break;
                }
                break;
            case 12:
                i(parcel.readInt());
                break;
            case 13:
                uy6 uy6Var3 = (uy6) this.a.get();
                if (uy6Var3 != null) {
                    uy6Var3.e(13, null, null);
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
