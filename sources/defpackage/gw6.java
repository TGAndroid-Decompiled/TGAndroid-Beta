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
public final class gw6 extends Binder implements hr5 {
    public final WeakReference a;

    public gw6(i27 i27Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaControllerCallback");
        this.a = new WeakReference(i27Var);
    }

    @Override
    public final void N(PlaybackStateCompat playbackStateCompat) {
        i27 i27Var = (i27) this.a.get();
        if (i27Var != null) {
            i27Var.e(2, playbackStateCompat, null);
        }
    }

    @Override
    public final void g(int i) {
        i27 i27Var = (i27) this.a.get();
        if (i27Var != null) {
            i27Var.e(9, Integer.valueOf(i), null);
        }
    }

    @Override
    public final void i(int i) {
        i27 i27Var = (i27) this.a.get();
        if (i27Var != null) {
            i27Var.e(12, Integer.valueOf(i), null);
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
                Bundle bundle = (Bundle) i3f.a(parcel, Bundle.CREATOR);
                i27 i27Var = (i27) this.a.get();
                if (i27Var != null) {
                    i27Var.e(1, readString, bundle);
                    break;
                }
                break;
            case 2:
                ad5.h();
                return false;
            case 3:
                N((PlaybackStateCompat) i3f.a(parcel, PlaybackStateCompat.CREATOR));
                break;
            case 4:
                MediaMetadataCompat mediaMetadataCompat = (MediaMetadataCompat) i3f.a(parcel, MediaMetadataCompat.CREATOR);
                ad5.h();
                return false;
            case 5:
                parcel.createTypedArrayList(MediaSessionCompat$QueueItem.CREATOR);
                ad5.h();
                return false;
            case 6:
                CharSequence charSequence = (CharSequence) i3f.a(parcel, TextUtils.CHAR_SEQUENCE_CREATOR);
                ad5.h();
                return false;
            case 7:
                Bundle bundle2 = (Bundle) i3f.a(parcel, Bundle.CREATOR);
                ad5.h();
                return false;
            case 8:
                ParcelableVolumeInfo parcelableVolumeInfo = (ParcelableVolumeInfo) i3f.a(parcel, ParcelableVolumeInfo.CREATOR);
                ad5.h();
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
                i27 i27Var2 = (i27) this.a.get();
                if (i27Var2 != null) {
                    i27Var2.e(11, Boolean.valueOf(z), null);
                    break;
                }
                break;
            case 12:
                i(parcel.readInt());
                break;
            case 13:
                i27 i27Var3 = (i27) this.a.get();
                if (i27Var3 != null) {
                    i27Var3.e(13, null, null);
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
