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
public final class j27 extends Binder implements vw5 {
    public final WeakReference a;

    public j27(i87 i87Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaControllerCallback");
        this.a = new WeakReference(i87Var);
    }

    @Override
    public final void N(PlaybackStateCompat playbackStateCompat) {
        i87 i87Var = (i87) this.a.get();
        if (i87Var != null) {
            i87Var.e(2, playbackStateCompat, null);
        }
    }

    @Override
    public final void g(int i) {
        i87 i87Var = (i87) this.a.get();
        if (i87Var != null) {
            i87Var.e(9, Integer.valueOf(i), null);
        }
    }

    @Override
    public final void i(int i) {
        i87 i87Var = (i87) this.a.get();
        if (i87Var != null) {
            i87Var.e(12, Integer.valueOf(i), null);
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
                Bundle bundle = (Bundle) qdf.a(parcel, Bundle.CREATOR);
                i87 i87Var = (i87) this.a.get();
                if (i87Var != null) {
                    i87Var.e(1, readString, bundle);
                    break;
                }
                break;
            case 2:
                ff5.i();
                return false;
            case 3:
                N((PlaybackStateCompat) qdf.a(parcel, PlaybackStateCompat.CREATOR));
                break;
            case 4:
                MediaMetadataCompat mediaMetadataCompat = (MediaMetadataCompat) qdf.a(parcel, MediaMetadataCompat.CREATOR);
                ff5.i();
                return false;
            case 5:
                parcel.createTypedArrayList(MediaSessionCompat$QueueItem.CREATOR);
                ff5.i();
                return false;
            case 6:
                CharSequence charSequence = (CharSequence) qdf.a(parcel, TextUtils.CHAR_SEQUENCE_CREATOR);
                ff5.i();
                return false;
            case 7:
                Bundle bundle2 = (Bundle) qdf.a(parcel, Bundle.CREATOR);
                ff5.i();
                return false;
            case 8:
                ParcelableVolumeInfo parcelableVolumeInfo = (ParcelableVolumeInfo) qdf.a(parcel, ParcelableVolumeInfo.CREATOR);
                ff5.i();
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
                i87 i87Var2 = (i87) this.a.get();
                if (i87Var2 != null) {
                    i87Var2.e(11, Boolean.valueOf(z), null);
                    break;
                }
                break;
            case 12:
                i(parcel.readInt());
                break;
            case 13:
                i87 i87Var3 = (i87) this.a.get();
                if (i87Var3 != null) {
                    i87Var3.e(13, null, null);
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
