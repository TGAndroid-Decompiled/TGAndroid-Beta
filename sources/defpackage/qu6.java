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
public final class qu6 extends Binder implements xp5 {
    public final WeakReference a;

    public qu6(r07 r07Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaControllerCallback");
        this.a = new WeakReference(r07Var);
    }

    @Override
    public final void N(PlaybackStateCompat playbackStateCompat) {
        r07 r07Var = (r07) this.a.get();
        if (r07Var != null) {
            r07Var.e(2, playbackStateCompat, null);
        }
    }

    @Override
    public final void g(int i) {
        r07 r07Var = (r07) this.a.get();
        if (r07Var != null) {
            r07Var.e(9, Integer.valueOf(i), null);
        }
    }

    @Override
    public final void i(int i) {
        r07 r07Var = (r07) this.a.get();
        if (r07Var != null) {
            r07Var.e(12, Integer.valueOf(i), null);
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
                Bundle bundle = (Bundle) jye.a(parcel, Bundle.CREATOR);
                r07 r07Var = (r07) this.a.get();
                if (r07Var != null) {
                    r07Var.e(1, readString, bundle);
                    break;
                }
                break;
            case 2:
                pb5.i();
                return false;
            case 3:
                N((PlaybackStateCompat) jye.a(parcel, PlaybackStateCompat.CREATOR));
                break;
            case 4:
                MediaMetadataCompat mediaMetadataCompat = (MediaMetadataCompat) jye.a(parcel, MediaMetadataCompat.CREATOR);
                pb5.i();
                return false;
            case 5:
                parcel.createTypedArrayList(MediaSessionCompat$QueueItem.CREATOR);
                pb5.i();
                return false;
            case 6:
                CharSequence charSequence = (CharSequence) jye.a(parcel, TextUtils.CHAR_SEQUENCE_CREATOR);
                pb5.i();
                return false;
            case 7:
                Bundle bundle2 = (Bundle) jye.a(parcel, Bundle.CREATOR);
                pb5.i();
                return false;
            case 8:
                ParcelableVolumeInfo parcelableVolumeInfo = (ParcelableVolumeInfo) jye.a(parcel, ParcelableVolumeInfo.CREATOR);
                pb5.i();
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
                r07 r07Var2 = (r07) this.a.get();
                if (r07Var2 != null) {
                    r07Var2.e(11, Boolean.valueOf(z), null);
                    break;
                }
                break;
            case 12:
                i(parcel.readInt());
                break;
            case 13:
                r07 r07Var3 = (r07) this.a.get();
                if (r07Var3 != null) {
                    r07Var3.e(13, null, null);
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
