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
public final class cv6 extends Binder implements tq5 {
    public final WeakReference a;

    public cv6(c17 c17Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaControllerCallback");
        this.a = new WeakReference(c17Var);
    }

    @Override
    public final void N(PlaybackStateCompat playbackStateCompat) {
        c17 c17Var = (c17) this.a.get();
        if (c17Var != null) {
            c17Var.e(2, playbackStateCompat, null);
        }
    }

    @Override
    public final void g(int i) {
        c17 c17Var = (c17) this.a.get();
        if (c17Var != null) {
            c17Var.e(9, Integer.valueOf(i), null);
        }
    }

    @Override
    public final void i(int i) {
        c17 c17Var = (c17) this.a.get();
        if (c17Var != null) {
            c17Var.e(12, Integer.valueOf(i), null);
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
                Bundle bundle = (Bundle) i0f.a(parcel, Bundle.CREATOR);
                c17 c17Var = (c17) this.a.get();
                if (c17Var != null) {
                    c17Var.e(1, readString, bundle);
                    break;
                }
                break;
            case 2:
                g95.i();
                return false;
            case 3:
                N((PlaybackStateCompat) i0f.a(parcel, PlaybackStateCompat.CREATOR));
                break;
            case 4:
                MediaMetadataCompat mediaMetadataCompat = (MediaMetadataCompat) i0f.a(parcel, MediaMetadataCompat.CREATOR);
                g95.i();
                return false;
            case 5:
                parcel.createTypedArrayList(MediaSessionCompat$QueueItem.CREATOR);
                g95.i();
                return false;
            case 6:
                CharSequence charSequence = (CharSequence) i0f.a(parcel, TextUtils.CHAR_SEQUENCE_CREATOR);
                g95.i();
                return false;
            case 7:
                Bundle bundle2 = (Bundle) i0f.a(parcel, Bundle.CREATOR);
                g95.i();
                return false;
            case 8:
                ParcelableVolumeInfo parcelableVolumeInfo = (ParcelableVolumeInfo) i0f.a(parcel, ParcelableVolumeInfo.CREATOR);
                g95.i();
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
                c17 c17Var2 = (c17) this.a.get();
                if (c17Var2 != null) {
                    c17Var2.e(11, Boolean.valueOf(z), null);
                    break;
                }
                break;
            case 12:
                i(parcel.readInt());
                break;
            case 13:
                c17 c17Var3 = (c17) this.a.get();
                if (c17Var3 != null) {
                    c17Var3.e(13, null, null);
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
