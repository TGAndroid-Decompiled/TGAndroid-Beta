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
public final class v17 extends Binder implements rw5 {
    public final WeakReference a;

    public v17(t77 t77Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaControllerCallback");
        this.a = new WeakReference(t77Var);
    }

    @Override
    public final void N(PlaybackStateCompat playbackStateCompat) {
        t77 t77Var = (t77) this.a.get();
        if (t77Var != null) {
            t77Var.e(2, playbackStateCompat, null);
        }
    }

    @Override
    public final void g(int i) {
        t77 t77Var = (t77) this.a.get();
        if (t77Var != null) {
            t77Var.e(9, Integer.valueOf(i), null);
        }
    }

    @Override
    public final void i(int i) {
        t77 t77Var = (t77) this.a.get();
        if (t77Var != null) {
            t77Var.e(12, Integer.valueOf(i), null);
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
                Bundle bundle = (Bundle) icf.a(parcel, Bundle.CREATOR);
                t77 t77Var = (t77) this.a.get();
                if (t77Var != null) {
                    t77Var.e(1, readString, bundle);
                    break;
                }
                break;
            case 2:
                bf5.i();
                return false;
            case 3:
                N((PlaybackStateCompat) icf.a(parcel, PlaybackStateCompat.CREATOR));
                break;
            case 4:
                MediaMetadataCompat mediaMetadataCompat = (MediaMetadataCompat) icf.a(parcel, MediaMetadataCompat.CREATOR);
                bf5.i();
                return false;
            case 5:
                parcel.createTypedArrayList(MediaSessionCompat$QueueItem.CREATOR);
                bf5.i();
                return false;
            case 6:
                CharSequence charSequence = (CharSequence) icf.a(parcel, TextUtils.CHAR_SEQUENCE_CREATOR);
                bf5.i();
                return false;
            case 7:
                Bundle bundle2 = (Bundle) icf.a(parcel, Bundle.CREATOR);
                bf5.i();
                return false;
            case 8:
                ParcelableVolumeInfo parcelableVolumeInfo = (ParcelableVolumeInfo) icf.a(parcel, ParcelableVolumeInfo.CREATOR);
                bf5.i();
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
                t77 t77Var2 = (t77) this.a.get();
                if (t77Var2 != null) {
                    t77Var2.e(11, Boolean.valueOf(z), null);
                    break;
                }
                break;
            case 12:
                i(parcel.readInt());
                break;
            case 13:
                t77 t77Var3 = (t77) this.a.get();
                if (t77Var3 != null) {
                    t77Var3.e(13, null, null);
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
