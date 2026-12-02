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
public final class ts6 extends MediaController.Callback {
    public final WeakReference a;

    public ts6(vy6 vy6Var) {
        this.a = new WeakReference(vy6Var);
    }

    @Override
    public final void onAudioInfoChanged(MediaController.PlaybackInfo playbackInfo) {
        if (((vy6) this.a.get()) != null) {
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
        o17.E(bundle);
        vy6 vy6Var = (vy6) this.a.get();
    }

    @Override
    public final void onMetadataChanged(MediaMetadata mediaMetadata) {
        MediaMetadataCompat mediaMetadataCompat;
        vy6 vy6Var = (vy6) this.a.get();
        if (vy6Var != null) {
            bt btVar = MediaMetadataCompat.d;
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
            vy6Var.a(mediaMetadataCompat);
        }
    }

    @Override
    public final void onPlaybackStateChanged(PlaybackState playbackState) {
        vy6 vy6Var = (vy6) this.a.get();
        if (vy6Var != null && vy6Var.c == null) {
            vy6Var.b(PlaybackStateCompat.a(playbackState));
        }
    }

    @Override
    public final void onQueueChanged(List list) {
        MediaSessionCompat$QueueItem mediaSessionCompat$QueueItem;
        if (((vy6) this.a.get()) != null && list != null) {
            ArrayList arrayList = new ArrayList(list.size());
            for (Object obj : list) {
                if (obj != null) {
                    MediaSession.QueueItem queueItem = (MediaSession.QueueItem) obj;
                    mediaSessionCompat$QueueItem = new MediaSessionCompat$QueueItem(queueItem, MediaDescriptionCompat.a(k17.b(queueItem)), k17.c(queueItem));
                } else {
                    mediaSessionCompat$QueueItem = null;
                }
                arrayList.add(mediaSessionCompat$QueueItem);
            }
        }
    }

    @Override
    public final void onQueueTitleChanged(CharSequence charSequence) {
        vy6 vy6Var = (vy6) this.a.get();
    }

    @Override
    public final void onSessionDestroyed() {
        vy6 vy6Var = (vy6) this.a.get();
        if (vy6Var != null) {
            vy6Var.d();
        }
    }

    @Override
    public final void onSessionEvent(String str, Bundle bundle) {
        o17.E(bundle);
        vy6 vy6Var = (vy6) this.a.get();
    }
}
