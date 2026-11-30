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
public final class dr6 extends Binder implements nm5 {
    public final WeakReference a;

    public dr6(ex6 ex6Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaControllerCallback");
        this.a = new WeakReference(ex6Var);
    }

    @Override
    public final void N(PlaybackStateCompat playbackStateCompat) {
        ex6 ex6Var = (ex6) this.a.get();
        if (ex6Var != null) {
            ex6Var.e(2, playbackStateCompat, null);
        }
    }

    @Override
    public final void g(int i) {
        ex6 ex6Var = (ex6) this.a.get();
        if (ex6Var != null) {
            ex6Var.e(9, Integer.valueOf(i), null);
        }
    }

    @Override
    public final void i(int i) {
        ex6 ex6Var = (ex6) this.a.get();
        if (ex6Var != null) {
            ex6Var.e(12, Integer.valueOf(i), null);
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
                Bundle bundle = (Bundle) mte.a(parcel, Bundle.CREATOR);
                ex6 ex6Var = (ex6) this.a.get();
                if (ex6Var != null) {
                    ex6Var.e(1, readString, bundle);
                    break;
                }
                break;
            case 2:
                d85.g();
                return false;
            case 3:
                N((PlaybackStateCompat) mte.a(parcel, PlaybackStateCompat.CREATOR));
                break;
            case 4:
                MediaMetadataCompat mediaMetadataCompat = (MediaMetadataCompat) mte.a(parcel, MediaMetadataCompat.CREATOR);
                d85.g();
                return false;
            case 5:
                parcel.createTypedArrayList(MediaSessionCompat$QueueItem.CREATOR);
                d85.g();
                return false;
            case 6:
                CharSequence charSequence = (CharSequence) mte.a(parcel, TextUtils.CHAR_SEQUENCE_CREATOR);
                d85.g();
                return false;
            case 7:
                Bundle bundle2 = (Bundle) mte.a(parcel, Bundle.CREATOR);
                d85.g();
                return false;
            case 8:
                ParcelableVolumeInfo parcelableVolumeInfo = (ParcelableVolumeInfo) mte.a(parcel, ParcelableVolumeInfo.CREATOR);
                d85.g();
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
                ex6 ex6Var2 = (ex6) this.a.get();
                if (ex6Var2 != null) {
                    ex6Var2.e(11, Boolean.valueOf(z), null);
                    break;
                }
                break;
            case 12:
                i(parcel.readInt());
                break;
            case 13:
                ex6 ex6Var3 = (ex6) this.a.get();
                if (ex6Var3 != null) {
                    ex6Var3.e(13, null, null);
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
