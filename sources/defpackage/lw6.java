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
public final class lw6 extends Binder implements zq5 {
    public final WeakReference a;

    public lw6(k27 k27Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaControllerCallback");
        this.a = new WeakReference(k27Var);
    }

    @Override
    public final void N(PlaybackStateCompat playbackStateCompat) {
        k27 k27Var = (k27) this.a.get();
        if (k27Var != null) {
            k27Var.e(2, playbackStateCompat, null);
        }
    }

    @Override
    public final void g(int i) {
        k27 k27Var = (k27) this.a.get();
        if (k27Var != null) {
            k27Var.e(9, Integer.valueOf(i), null);
        }
    }

    @Override
    public final void i(int i) {
        k27 k27Var = (k27) this.a.get();
        if (k27Var != null) {
            k27Var.e(12, Integer.valueOf(i), null);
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
                Bundle bundle = (Bundle) erh.a(parcel, Bundle.CREATOR);
                k27 k27Var = (k27) this.a.get();
                if (k27Var != null) {
                    k27Var.e(1, readString, bundle);
                    break;
                }
                break;
            case 2:
                wa5.i();
                return false;
            case 3:
                N((PlaybackStateCompat) erh.a(parcel, PlaybackStateCompat.CREATOR));
                break;
            case 4:
                MediaMetadataCompat mediaMetadataCompat = (MediaMetadataCompat) erh.a(parcel, MediaMetadataCompat.CREATOR);
                wa5.i();
                return false;
            case 5:
                parcel.createTypedArrayList(MediaSessionCompat$QueueItem.CREATOR);
                wa5.i();
                return false;
            case 6:
                CharSequence charSequence = (CharSequence) erh.a(parcel, TextUtils.CHAR_SEQUENCE_CREATOR);
                wa5.i();
                return false;
            case 7:
                Bundle bundle2 = (Bundle) erh.a(parcel, Bundle.CREATOR);
                wa5.i();
                return false;
            case 8:
                ParcelableVolumeInfo parcelableVolumeInfo = (ParcelableVolumeInfo) erh.a(parcel, ParcelableVolumeInfo.CREATOR);
                wa5.i();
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
                k27 k27Var2 = (k27) this.a.get();
                if (k27Var2 != null) {
                    k27Var2.e(11, Boolean.valueOf(z), null);
                    break;
                }
                break;
            case 12:
                i(parcel.readInt());
                break;
            case 13:
                k27 k27Var3 = (k27) this.a.get();
                if (k27Var3 != null) {
                    k27Var3.e(13, null, null);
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
