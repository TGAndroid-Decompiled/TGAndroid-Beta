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
public final class us6 extends Binder implements fo5 {
    public final WeakReference a;

    public us6(vy6 vy6Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaControllerCallback");
        this.a = new WeakReference(vy6Var);
    }

    @Override
    public final void N(PlaybackStateCompat playbackStateCompat) {
        vy6 vy6Var = (vy6) this.a.get();
        if (vy6Var != null) {
            vy6Var.e(2, playbackStateCompat, null);
        }
    }

    @Override
    public final void g(int i) {
        vy6 vy6Var = (vy6) this.a.get();
        if (vy6Var != null) {
            vy6Var.e(9, Integer.valueOf(i), null);
        }
    }

    @Override
    public final void i(int i) {
        vy6 vy6Var = (vy6) this.a.get();
        if (vy6Var != null) {
            vy6Var.e(12, Integer.valueOf(i), null);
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
                Bundle bundle = (Bundle) ove.a(parcel, Bundle.CREATOR);
                vy6 vy6Var = (vy6) this.a.get();
                if (vy6Var != null) {
                    vy6Var.e(1, readString, bundle);
                    break;
                }
                break;
            case 2:
                v95.g();
                return false;
            case 3:
                N((PlaybackStateCompat) ove.a(parcel, PlaybackStateCompat.CREATOR));
                break;
            case 4:
                MediaMetadataCompat mediaMetadataCompat = (MediaMetadataCompat) ove.a(parcel, MediaMetadataCompat.CREATOR);
                v95.g();
                return false;
            case 5:
                parcel.createTypedArrayList(MediaSessionCompat$QueueItem.CREATOR);
                v95.g();
                return false;
            case 6:
                CharSequence charSequence = (CharSequence) ove.a(parcel, TextUtils.CHAR_SEQUENCE_CREATOR);
                v95.g();
                return false;
            case 7:
                Bundle bundle2 = (Bundle) ove.a(parcel, Bundle.CREATOR);
                v95.g();
                return false;
            case 8:
                ParcelableVolumeInfo parcelableVolumeInfo = (ParcelableVolumeInfo) ove.a(parcel, ParcelableVolumeInfo.CREATOR);
                v95.g();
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
                vy6 vy6Var2 = (vy6) this.a.get();
                if (vy6Var2 != null) {
                    vy6Var2.e(11, Boolean.valueOf(z), null);
                    break;
                }
                break;
            case 12:
                i(parcel.readInt());
                break;
            case 13:
                vy6 vy6Var3 = (vy6) this.a.get();
                if (vy6Var3 != null) {
                    vy6Var3.e(13, null, null);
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
