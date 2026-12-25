package defpackage;

import android.media.MediaMetadata;
import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.media.session.PlaybackState;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaSessionCompat$QueueItem;
import android.support.v4.media.session.PlaybackStateCompat;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
public final class u17 extends MediaController.Callback {
    public final WeakReference a;

    public u17(t77 t77Var) {
        this.a = new WeakReference(t77Var);
    }

    @Override
    public final void onAudioInfoChanged(MediaController.PlaybackInfo playbackInfo) {
        if (((t77) this.a.get()) != null) {
            playbackInfo.getPlaybackType();
            playbackInfo.getAudioAttributes();
            if (Build.VERSION.SDK_INT >= 26) {
            }
            playbackInfo.getVolumeControl();
            playbackInfo.getMaxVolume();
            playbackInfo.getCurrentVolume();
        }
    }

    @Override
    public final void onExtrasChanged(Bundle bundle) {
        ma7.C(bundle);
        t77 t77Var = (t77) this.a.get();
    }

    @Override
    public final void onMetadataChanged(MediaMetadata mediaMetadata) {
        MediaMetadataCompat mediaMetadataCompat;
        t77 t77Var = (t77) this.a.get();
        if (t77Var != null) {
            ru ruVar = MediaMetadataCompat.d;
            if (mediaMetadata != null) {
                Parcel obtain = Parcel.obtain();
                mediaMetadata.writeToParcel(obtain, 0);
                obtain.setDataPosition(0);
                mediaMetadataCompat = MediaMetadataCompat.CREATOR.createFromParcel(obtain);
                obtain.recycle();
                mediaMetadataCompat.b = mediaMetadata;
            } else {
                mediaMetadataCompat = null;
            }
            t77Var.a(mediaMetadataCompat);
        }
    }

    @Override
    public final void onPlaybackStateChanged(PlaybackState playbackState) {
        t77 t77Var = (t77) this.a.get();
        if (t77Var != null && t77Var.c == null) {
            t77Var.b(PlaybackStateCompat.a(playbackState));
        }
    }

    @Override
    public final void onQueueChanged(List list) {
        MediaSessionCompat$QueueItem mediaSessionCompat$QueueItem;
        if (((t77) this.a.get()) != null && list != null) {
            ArrayList arrayList = new ArrayList(list.size());
            for (Object obj : list) {
                if (obj != null) {
                    MediaSession.QueueItem queueItem = (MediaSession.QueueItem) obj;
                    mediaSessionCompat$QueueItem = new MediaSessionCompat$QueueItem(queueItem, MediaDescriptionCompat.a(ia7.b(queueItem)), ia7.c(queueItem));
                } else {
                    mediaSessionCompat$QueueItem = null;
                }
                arrayList.add(mediaSessionCompat$QueueItem);
            }
        }
    }

    @Override
    public final void onQueueTitleChanged(CharSequence charSequence) {
        t77 t77Var = (t77) this.a.get();
    }

    @Override
    public final void onSessionDestroyed() {
        t77 t77Var = (t77) this.a.get();
        if (t77Var != null) {
            t77Var.d();
        }
    }

    @Override
    public final void onSessionEvent(String str, Bundle bundle) {
        ma7.C(bundle);
        t77 t77Var = (t77) this.a.get();
    }
}
