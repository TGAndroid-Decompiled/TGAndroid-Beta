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
public final class ft6 extends Binder implements no5 {
    public final WeakReference a;

    public ft6(gz6 gz6Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaControllerCallback");
        this.a = new WeakReference(gz6Var);
    }

    @Override
    public final void N(PlaybackStateCompat playbackStateCompat) {
        gz6 gz6Var = (gz6) this.a.get();
        if (gz6Var != null) {
            gz6Var.e(2, playbackStateCompat, null);
        }
    }

    @Override
    public final void g(int i) {
        gz6 gz6Var = (gz6) this.a.get();
        if (gz6Var != null) {
            gz6Var.e(9, Integer.valueOf(i), null);
        }
    }

    @Override
    public final void i(int i) {
        gz6 gz6Var = (gz6) this.a.get();
        if (gz6Var != null) {
            gz6Var.e(12, Integer.valueOf(i), null);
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
                Bundle bundle = (Bundle) exe.a(parcel, Bundle.CREATOR);
                gz6 gz6Var = (gz6) this.a.get();
                if (gz6Var != null) {
                    gz6Var.e(1, readString, bundle);
                    break;
                }
                break;
            case 2:
                ea5.h();
                return false;
            case 3:
                N((PlaybackStateCompat) exe.a(parcel, PlaybackStateCompat.CREATOR));
                break;
            case 4:
                MediaMetadataCompat mediaMetadataCompat = (MediaMetadataCompat) exe.a(parcel, MediaMetadataCompat.CREATOR);
                ea5.h();
                return false;
            case 5:
                parcel.createTypedArrayList(MediaSessionCompat$QueueItem.CREATOR);
                ea5.h();
                return false;
            case 6:
                CharSequence charSequence = (CharSequence) exe.a(parcel, TextUtils.CHAR_SEQUENCE_CREATOR);
                ea5.h();
                return false;
            case 7:
                Bundle bundle2 = (Bundle) exe.a(parcel, Bundle.CREATOR);
                ea5.h();
                return false;
            case 8:
                ParcelableVolumeInfo parcelableVolumeInfo = (ParcelableVolumeInfo) exe.a(parcel, ParcelableVolumeInfo.CREATOR);
                ea5.h();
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
                gz6 gz6Var2 = (gz6) this.a.get();
                if (gz6Var2 != null) {
                    gz6Var2.e(11, Boolean.valueOf(z), null);
                    break;
                }
                break;
            case 12:
                i(parcel.readInt());
                break;
            case 13:
                gz6 gz6Var3 = (gz6) this.a.get();
                if (gz6Var3 != null) {
                    gz6Var3.e(13, null, null);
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
