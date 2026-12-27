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
public final class c27 extends Binder implements mw5 {
    public final WeakReference a;

    public c27(b87 b87Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaControllerCallback");
        this.a = new WeakReference(b87Var);
    }

    @Override
    public final void N(PlaybackStateCompat playbackStateCompat) {
        b87 b87Var = (b87) this.a.get();
        if (b87Var != null) {
            b87Var.e(2, playbackStateCompat, null);
        }
    }

    @Override
    public final void g(int i) {
        b87 b87Var = (b87) this.a.get();
        if (b87Var != null) {
            b87Var.e(9, Integer.valueOf(i), null);
        }
    }

    @Override
    public final void i(int i) {
        b87 b87Var = (b87) this.a.get();
        if (b87Var != null) {
            b87Var.e(12, Integer.valueOf(i), null);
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
                Bundle bundle = (Bundle) xwg.a(parcel, Bundle.CREATOR);
                b87 b87Var = (b87) this.a.get();
                if (b87Var != null) {
                    b87Var.e(1, readString, bundle);
                    break;
                }
                break;
            case 2:
                ye5.i();
                return false;
            case 3:
                N((PlaybackStateCompat) xwg.a(parcel, PlaybackStateCompat.CREATOR));
                break;
            case 4:
                MediaMetadataCompat mediaMetadataCompat = (MediaMetadataCompat) xwg.a(parcel, MediaMetadataCompat.CREATOR);
                ye5.i();
                return false;
            case 5:
                parcel.createTypedArrayList(MediaSessionCompat$QueueItem.CREATOR);
                ye5.i();
                return false;
            case 6:
                CharSequence charSequence = (CharSequence) xwg.a(parcel, TextUtils.CHAR_SEQUENCE_CREATOR);
                ye5.i();
                return false;
            case 7:
                Bundle bundle2 = (Bundle) xwg.a(parcel, Bundle.CREATOR);
                ye5.i();
                return false;
            case 8:
                ParcelableVolumeInfo parcelableVolumeInfo = (ParcelableVolumeInfo) xwg.a(parcel, ParcelableVolumeInfo.CREATOR);
                ye5.i();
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
                b87 b87Var2 = (b87) this.a.get();
                if (b87Var2 != null) {
                    b87Var2.e(11, Boolean.valueOf(z), null);
                    break;
                }
                break;
            case 12:
                i(parcel.readInt());
                break;
            case 13:
                b87 b87Var3 = (b87) this.a.get();
                if (b87Var3 != null) {
                    b87Var3.e(13, null, null);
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
