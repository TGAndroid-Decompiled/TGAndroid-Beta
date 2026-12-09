package defpackage;

import android.content.Intent;
import android.media.Rating;
import android.media.session.MediaSession;
import android.net.Uri;
import android.os.BadParcelableException;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.ResultReceiver;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.RatingCompat;
import android.support.v4.media.session.MediaSessionCompat$QueueItem;
import android.support.v4.media.session.MediaSessionCompat$Token;
import android.text.TextUtils;
import android.util.Log;
import androidx.versionedparcelable.ParcelImpl;
import java.util.ArrayList;
public final class u27 extends MediaSession.Callback {
    public final byte a;
    public final Object b;

    public u27(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void c(String str, Bundle bundle, ResultReceiver resultReceiver) {
        g37 g37Var;
        IBinder asBinder;
        rmc rmcVar;
        y27 b = b();
        if (b == null) {
            return;
        }
        Bundle o = wkc.o(bundle);
        e(b);
        try {
            if (str.equals("android.support.v4.media.session.command.GET_EXTRA_BINDER")) {
                if (resultReceiver != null) {
                    Bundle bundle2 = new Bundle();
                    h37 h37Var = b.c;
                    aq5 a = h37Var.a();
                    if (a == null) {
                        asBinder = null;
                    } else {
                        asBinder = a.asBinder();
                    }
                    bundle2.putBinder("android.support.v4.media.session.EXTRA_BINDER", asBinder);
                    synchronized (h37Var.a) {
                        rmcVar = h37Var.d;
                    }
                    if (rmcVar != null) {
                        Bundle bundle3 = new Bundle();
                        bundle3.putParcelable("a", new ParcelImpl(rmcVar));
                        bundle2.putParcelable("android.support.v4.media.session.SESSION_TOKEN2", bundle3);
                    }
                    resultReceiver.send(0, bundle2);
                }
            } else if (str.equals("android.support.v4.media.session.command.ADD_QUEUE_ITEM")) {
                if (o != null) {
                    ((v27) this.b).c((gy6) o1f.a(o.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"), gy6.CREATOR));
                }
            } else if (str.equals("android.support.v4.media.session.command.ADD_QUEUE_ITEM_AT")) {
                if (o != null) {
                    ((v27) this.b).d((gy6) o1f.a(o.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"), gy6.CREATOR), o.getInt("android.support.v4.media.session.command.ARGUMENT_INDEX"));
                }
            } else if (str.equals("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM")) {
                if (o != null) {
                    ((v27) this.b).E((gy6) o1f.a(o.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"), gy6.CREATOR));
                }
            } else if (str.equals("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM_AT")) {
                ArrayList arrayList = b.h;
                if (arrayList != null && o != null) {
                    int i = o.getInt("android.support.v4.media.session.command.ARGUMENT_INDEX", -1);
                    if (i >= 0 && i < arrayList.size()) {
                        g37Var = (g37) arrayList.get(i);
                    } else {
                        g37Var = null;
                    }
                    if (g37Var != null) {
                        ((v27) this.b).E(g37Var.a);
                    }
                }
            } else {
                ((v27) this.b).e(str, o, resultReceiver);
            }
        } catch (BadParcelableException unused) {
            ood.c("MediaSessionCompat", "Could not unparcel the extra data.");
        }
        b.d(null);
    }

    public static void d(w27 w27Var) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            return;
        }
        MediaSession mediaSession = w27Var.a;
        String str = null;
        if (i >= 24) {
            try {
                str = (String) mediaSession.getClass().getMethod("getCallingPackage", null).invoke(mediaSession, null);
            } catch (Exception e) {
                Log.e("MediaSessionCompat", "Cannot execute MediaSession.getCallingPackage()", e);
            }
        }
        if (TextUtils.isEmpty(str)) {
            str = "android.media.session.MediaController";
        }
        w27Var.e(new k47(str, -1, -1));
    }

    public static void e(y27 y27Var) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            return;
        }
        MediaSession mediaSession = y27Var.a;
        String str = null;
        if (i >= 24) {
            try {
                str = (String) mediaSession.getClass().getMethod("getCallingPackage", null).invoke(mediaSession, null);
            } catch (Exception e) {
                ood.d("MediaSessionCompat", "Cannot execute MediaSession.getCallingPackage()", e);
            }
        }
        if (TextUtils.isEmpty(str)) {
            str = "android.media.session.MediaController";
        }
        y27Var.d(new j47(str, -1, -1));
    }

    public final w27 a() {
        w27 w27Var;
        synchronized (((v27) this.b).b) {
            w27Var = (w27) ((v27) this.b).d.get();
        }
        if (w27Var != null && ((v27) this.b) == w27Var.b()) {
            return w27Var;
        }
        return null;
    }

    public final y27 b() {
        y27 y27Var;
        synchronized (((v27) this.b).b) {
            y27Var = (y27) ((v27) this.b).d.get();
        }
        if (y27Var != null && ((v27) this.b) == y27Var.b()) {
            return y27Var;
        }
        return null;
    }

    @Override
    public final void onCommand(String str, Bundle bundle, ResultReceiver resultReceiver) {
        int i;
        IBinder asBinder;
        rmc rmcVar;
        switch (this.a) {
            case 0:
                c(str, bundle, resultReceiver);
                return;
            default:
                w27 a = a();
                if (a != null) {
                    j37.E(bundle);
                    d(a);
                    try {
                        if (str.equals("android.support.v4.media.session.command.GET_EXTRA_BINDER")) {
                            Bundle bundle2 = new Bundle();
                            MediaSessionCompat$Token mediaSessionCompat$Token = a.c;
                            bq5 a2 = mediaSessionCompat$Token.a();
                            if (a2 == null) {
                                asBinder = null;
                            } else {
                                asBinder = a2.asBinder();
                            }
                            bundle2.putBinder("android.support.v4.media.session.EXTRA_BINDER", asBinder);
                            synchronized (mediaSessionCompat$Token.a) {
                                rmcVar = mediaSessionCompat$Token.d;
                            }
                            if (rmcVar != null) {
                                Bundle bundle3 = new Bundle();
                                bundle3.putParcelable("a", new ParcelImpl(rmcVar));
                                bundle2.putParcelable("android.support.v4.media.session.SESSION_TOKEN2", bundle3);
                            }
                            resultReceiver.send(0, bundle2);
                        } else if (str.equals("android.support.v4.media.session.command.ADD_QUEUE_ITEM")) {
                            MediaDescriptionCompat mediaDescriptionCompat = (MediaDescriptionCompat) bundle.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION");
                        } else if (str.equals("android.support.v4.media.session.command.ADD_QUEUE_ITEM_AT")) {
                            MediaDescriptionCompat mediaDescriptionCompat2 = (MediaDescriptionCompat) bundle.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION");
                            bundle.getInt("android.support.v4.media.session.command.ARGUMENT_INDEX");
                        } else if (str.equals("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM")) {
                            MediaDescriptionCompat mediaDescriptionCompat3 = (MediaDescriptionCompat) bundle.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION");
                        } else if (str.equals("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM_AT") && a.g != null && (i = bundle.getInt("android.support.v4.media.session.command.ARGUMENT_INDEX", -1)) >= 0 && i < a.g.size()) {
                            MediaSessionCompat$QueueItem mediaSessionCompat$QueueItem = (MediaSessionCompat$QueueItem) a.g.get(i);
                        }
                    } catch (BadParcelableException unused) {
                        Log.e("MediaSessionCompat", "Could not unparcel the extra data.");
                    }
                    a.e(null);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onCustomAction(String str, Bundle bundle) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                v27 v27Var = (v27) obj;
                y27 b2 = b();
                if (b2 != null) {
                    Bundle o = wkc.o(bundle);
                    e(b2);
                    try {
                        if (str.equals("android.support.v4.media.session.action.PLAY_FROM_URI")) {
                            if (o != null) {
                                v27Var.v((Uri) o.getParcelable("android.support.v4.media.session.action.ARGUMENT_URI"), wkc.o(o.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS")));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.PREPARE")) {
                            v27Var.w();
                        } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_MEDIA_ID")) {
                            if (o != null) {
                                v27Var.x(o.getString("android.support.v4.media.session.action.ARGUMENT_MEDIA_ID"), wkc.o(o.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS")));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_SEARCH")) {
                            if (o != null) {
                                v27Var.A(o.getString("android.support.v4.media.session.action.ARGUMENT_QUERY"), wkc.o(o.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS")));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_URI")) {
                            if (o != null) {
                                v27Var.D((Uri) o.getParcelable("android.support.v4.media.session.action.ARGUMENT_URI"), wkc.o(o.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS")));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.SET_CAPTIONING_ENABLED")) {
                            if (o != null) {
                                o.getBoolean("android.support.v4.media.session.action.ARGUMENT_CAPTIONING_ENABLED");
                            }
                        } else if (str.equals("android.support.v4.media.session.action.SET_REPEAT_MODE")) {
                            if (o != null) {
                                v27Var.M(o.getInt("android.support.v4.media.session.action.ARGUMENT_REPEAT_MODE"));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.SET_SHUFFLE_MODE")) {
                            if (o != null) {
                                v27Var.P(o.getInt("android.support.v4.media.session.action.ARGUMENT_SHUFFLE_MODE"));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.SET_RATING")) {
                            if (o != null) {
                                wkc.o(o.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                                v27Var.L((bb9) o1f.a(o.getParcelable("android.support.v4.media.session.action.ARGUMENT_RATING"), bb9.CREATOR));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.SET_PLAYBACK_SPEED")) {
                            if (o != null) {
                                v27Var.J(o.getFloat("android.support.v4.media.session.action.ARGUMENT_PLAYBACK_SPEED", 1.0f));
                            }
                        } else {
                            v27Var.g(str, o);
                        }
                    } catch (BadParcelableException unused) {
                        ood.c("MediaSessionCompat", "Could not unparcel the data.");
                    }
                    b2.d(null);
                    return;
                }
                return;
            default:
                v27 v27Var2 = (v27) obj;
                w27 a = a();
                if (a != null) {
                    j37.E(bundle);
                    d(a);
                    try {
                        if (str.equals("android.support.v4.media.session.action.PLAY_FROM_URI")) {
                            Uri uri = (Uri) bundle.getParcelable("android.support.v4.media.session.action.ARGUMENT_URI");
                            j37.E(bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                        } else if (!str.equals("android.support.v4.media.session.action.PREPARE")) {
                            if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_MEDIA_ID")) {
                                String string = bundle.getString("android.support.v4.media.session.action.ARGUMENT_MEDIA_ID");
                                Bundle bundle2 = bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS");
                                j37.E(bundle2);
                                v27Var2.x(string, bundle2);
                            } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_SEARCH")) {
                                String string2 = bundle.getString("android.support.v4.media.session.action.ARGUMENT_QUERY");
                                Bundle bundle3 = bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS");
                                j37.E(bundle3);
                                v27Var2.A(string2, bundle3);
                            } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_URI")) {
                                Uri uri2 = (Uri) bundle.getParcelable("android.support.v4.media.session.action.ARGUMENT_URI");
                                j37.E(bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                            } else if (str.equals("android.support.v4.media.session.action.SET_CAPTIONING_ENABLED")) {
                                bundle.getBoolean("android.support.v4.media.session.action.ARGUMENT_CAPTIONING_ENABLED");
                            } else if (str.equals("android.support.v4.media.session.action.SET_REPEAT_MODE")) {
                                v27Var2.M(bundle.getInt("android.support.v4.media.session.action.ARGUMENT_REPEAT_MODE"));
                            } else if (str.equals("android.support.v4.media.session.action.SET_SHUFFLE_MODE")) {
                                v27Var2.P(bundle.getInt("android.support.v4.media.session.action.ARGUMENT_SHUFFLE_MODE"));
                            } else if (str.equals("android.support.v4.media.session.action.SET_RATING")) {
                                RatingCompat ratingCompat = (RatingCompat) bundle.getParcelable("android.support.v4.media.session.action.ARGUMENT_RATING");
                                j37.E(bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                            } else if (str.equals("android.support.v4.media.session.action.SET_PLAYBACK_SPEED")) {
                                bundle.getFloat("android.support.v4.media.session.action.ARGUMENT_PLAYBACK_SPEED", 1.0f);
                            } else {
                                v27Var2.f(str);
                            }
                        }
                    } catch (BadParcelableException unused2) {
                        Log.e("MediaSessionCompat", "Could not unparcel the data.");
                    }
                    a.e(null);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onFastForward() {
        switch (this.a) {
            case 0:
                y27 b = b();
                if (b != null) {
                    e(b);
                    ((v27) this.b).h();
                    b.d(null);
                    return;
                }
                return;
            default:
                w27 a = a();
                if (a != null) {
                    d(a);
                    a.e(null);
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean onMediaButtonEvent(Intent intent) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                y27 b2 = b();
                if (b2 != null) {
                    e(b2);
                    boolean i = ((v27) obj).i(intent);
                    b2.d(null);
                    if (i || super.onMediaButtonEvent(intent)) {
                        return true;
                    }
                }
                return false;
            default:
                w27 a = a();
                if (a != null) {
                    d(a);
                    boolean i2 = ((v27) obj).i(intent);
                    a.e(null);
                    if (i2 || super.onMediaButtonEvent(intent)) {
                        return true;
                    }
                }
                return false;
        }
    }

    @Override
    public final void onPause() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                y27 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((v27) obj).k();
                    b2.d(null);
                    return;
                }
                return;
            default:
                w27 a = a();
                if (a != null) {
                    d(a);
                    ((v27) obj).k();
                    a.e(null);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onPlay() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                y27 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((v27) obj).n();
                    b2.d(null);
                    return;
                }
                return;
            default:
                w27 a = a();
                if (a != null) {
                    d(a);
                    ((v27) obj).n();
                    a.e(null);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onPlayFromMediaId(String str, Bundle bundle) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                y27 b2 = b();
                if (b2 != null) {
                    Bundle o = wkc.o(bundle);
                    e(b2);
                    ((v27) obj).q(str, o);
                    b2.d(null);
                    return;
                }
                return;
            default:
                w27 a = a();
                if (a != null) {
                    j37.E(bundle);
                    d(a);
                    ((v27) obj).q(str, bundle);
                    a.e(null);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onPlayFromSearch(String str, Bundle bundle) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                y27 b2 = b();
                if (b2 != null) {
                    Bundle o = wkc.o(bundle);
                    e(b2);
                    ((v27) obj).u(str, o);
                    b2.d(null);
                    return;
                }
                return;
            default:
                w27 a = a();
                if (a != null) {
                    j37.E(bundle);
                    d(a);
                    ((v27) obj).t(str);
                    a.e(null);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onPlayFromUri(Uri uri, Bundle bundle) {
        switch (this.a) {
            case 0:
                y27 b = b();
                if (b != null) {
                    Bundle o = wkc.o(bundle);
                    e(b);
                    ((v27) this.b).v(uri, o);
                    b.d(null);
                    return;
                }
                return;
            default:
                w27 a = a();
                if (a != null) {
                    j37.E(bundle);
                    d(a);
                    a.e(null);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onPrepare() {
        switch (this.a) {
            case 0:
                y27 b = b();
                if (b != null) {
                    e(b);
                    ((v27) this.b).w();
                    b.d(null);
                    return;
                }
                return;
            default:
                w27 a = a();
                if (a != null) {
                    d(a);
                    a.e(null);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onPrepareFromMediaId(String str, Bundle bundle) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                y27 b2 = b();
                if (b2 != null) {
                    Bundle o = wkc.o(bundle);
                    e(b2);
                    ((v27) obj).x(str, o);
                    b2.d(null);
                    return;
                }
                return;
            default:
                w27 a = a();
                if (a != null) {
                    j37.E(bundle);
                    d(a);
                    ((v27) obj).x(str, bundle);
                    a.e(null);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onPrepareFromSearch(String str, Bundle bundle) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                y27 b2 = b();
                if (b2 != null) {
                    Bundle o = wkc.o(bundle);
                    e(b2);
                    ((v27) obj).A(str, o);
                    b2.d(null);
                    return;
                }
                return;
            default:
                w27 a = a();
                if (a != null) {
                    j37.E(bundle);
                    d(a);
                    ((v27) obj).A(str, bundle);
                    a.e(null);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onPrepareFromUri(Uri uri, Bundle bundle) {
        switch (this.a) {
            case 0:
                y27 b = b();
                if (b != null) {
                    Bundle o = wkc.o(bundle);
                    e(b);
                    ((v27) this.b).D(uri, o);
                    b.d(null);
                    return;
                }
                return;
            default:
                w27 a = a();
                if (a != null) {
                    j37.E(bundle);
                    d(a);
                    a.e(null);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onRewind() {
        switch (this.a) {
            case 0:
                y27 b = b();
                if (b != null) {
                    e(b);
                    ((v27) this.b).F();
                    b.d(null);
                    return;
                }
                return;
            default:
                w27 a = a();
                if (a != null) {
                    d(a);
                    a.e(null);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onSeekTo(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                y27 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((v27) obj).G(j);
                    b2.d(null);
                    return;
                }
                return;
            default:
                w27 a = a();
                if (a != null) {
                    d(a);
                    ((v27) obj).G(j);
                    a.e(null);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onSetPlaybackSpeed(float f) {
        switch (this.a) {
            case 0:
                y27 b = b();
                if (b != null) {
                    e(b);
                    ((v27) this.b).J(f);
                    b.d(null);
                    return;
                }
                return;
            default:
                w27 a = a();
                if (a != null) {
                    d(a);
                    a.e(null);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onSetRating(Rating rating) {
        bb9 bb9Var;
        bb9 bb9Var2;
        RatingCompat ratingCompat;
        float f;
        float f2 = 0.0f;
        switch (this.a) {
            case 0:
                y27 b = b();
                if (b != null) {
                    e(b);
                    v27 v27Var = (v27) this.b;
                    if (rating != null) {
                        int ratingStyle = rating.getRatingStyle();
                        if (rating.isRated()) {
                            switch (ratingStyle) {
                                case 1:
                                    if (rating.hasHeart()) {
                                        f2 = 1.0f;
                                    }
                                    bb9Var = new bb9(1, f2);
                                    bb9Var.getClass();
                                    bb9Var.c = rating;
                                    break;
                                case 2:
                                    if (rating.isThumbUp()) {
                                        f2 = 1.0f;
                                    }
                                    bb9Var2 = new bb9(2, f2);
                                    bb9Var = bb9Var2;
                                    bb9Var.getClass();
                                    bb9Var.c = rating;
                                    break;
                                case 3:
                                case 4:
                                case 5:
                                    bb9Var = bb9.d(rating.getStarRating(), ratingStyle);
                                    bb9Var.getClass();
                                    bb9Var.c = rating;
                                    break;
                                case 6:
                                    bb9Var = bb9.c(rating.getPercentRating());
                                    bb9Var.getClass();
                                    bb9Var.c = rating;
                                    break;
                            }
                            v27Var.K(bb9Var);
                            b.d(null);
                            return;
                        }
                        switch (ratingStyle) {
                            case 1:
                            case 2:
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                                bb9Var2 = new bb9(ratingStyle, -1.0f);
                                bb9Var = bb9Var2;
                                break;
                            default:
                                bb9Var = null;
                                break;
                        }
                        bb9Var.getClass();
                        bb9Var.c = rating;
                        v27Var.K(bb9Var);
                        b.d(null);
                        return;
                    }
                    bb9Var = null;
                    v27Var.K(bb9Var);
                    b.d(null);
                    return;
                }
                return;
            default:
                w27 a = a();
                if (a != null) {
                    d(a);
                    if (rating != null) {
                        int b2 = ab9.b(rating);
                        if (ab9.e(rating)) {
                            switch (b2) {
                                case 1:
                                    if (ab9.d(rating)) {
                                        f2 = 1.0f;
                                    }
                                    ratingCompat = new RatingCompat(1, f2);
                                    ratingCompat.getClass();
                                    break;
                                case 2:
                                    if (ab9.f(rating)) {
                                        f2 = 1.0f;
                                    }
                                    ratingCompat = new RatingCompat(2, f2);
                                    ratingCompat.getClass();
                                    break;
                                case 3:
                                case 4:
                                case 5:
                                    float c = ab9.c(rating);
                                    if (b2 != 3) {
                                        if (b2 != 4) {
                                            if (b2 != 5) {
                                                Log.e("Rating", "Invalid rating style (" + b2 + ") for a star rating");
                                                ratingCompat = null;
                                                ratingCompat.getClass();
                                                break;
                                            } else {
                                                f = 5.0f;
                                            }
                                        } else {
                                            f = 4.0f;
                                        }
                                    } else {
                                        f = 3.0f;
                                    }
                                    if (c >= 0.0f && c <= f) {
                                        ratingCompat = new RatingCompat(b2, c);
                                        ratingCompat.getClass();
                                    } else {
                                        Log.e("Rating", "Trying to set out of range star-based rating");
                                        ratingCompat = null;
                                        ratingCompat.getClass();
                                    }
                                    break;
                                case 6:
                                    float a2 = ab9.a(rating);
                                    if (a2 >= 0.0f && a2 <= 100.0f) {
                                        ratingCompat = new RatingCompat(6, a2);
                                        ratingCompat.getClass();
                                    } else {
                                        Log.e("Rating", "Invalid percentage-based rating value");
                                        ratingCompat = null;
                                        ratingCompat.getClass();
                                        break;
                                    }
                                    break;
                            }
                        } else {
                            switch (b2) {
                                case 1:
                                case 2:
                                case 3:
                                case 4:
                                case 5:
                                case 6:
                                    ratingCompat = new RatingCompat(b2, -1.0f);
                                    break;
                                default:
                                    ratingCompat = null;
                                    break;
                            }
                            ratingCompat.getClass();
                        }
                    }
                    a.e(null);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onSkipToNext() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                y27 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((v27) obj).S();
                    b2.d(null);
                    return;
                }
                return;
            default:
                w27 a = a();
                if (a != null) {
                    d(a);
                    ((v27) obj).S();
                    a.e(null);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onSkipToPrevious() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                y27 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((v27) obj).V();
                    b2.d(null);
                    return;
                }
                return;
            default:
                w27 a = a();
                if (a != null) {
                    d(a);
                    ((v27) obj).V();
                    a.e(null);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onSkipToQueueItem(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                y27 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((v27) obj).Y(j);
                    b2.d(null);
                    return;
                }
                return;
            default:
                w27 a = a();
                if (a != null) {
                    d(a);
                    ((v27) obj).Y(j);
                    a.e(null);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onStop() {
        switch (this.a) {
            case 0:
                y27 b = b();
                if (b != null) {
                    e(b);
                    ((v27) this.b).b0();
                    b.d(null);
                    return;
                }
                return;
            default:
                w27 a = a();
                if (a != null) {
                    d(a);
                    a.e(null);
                    return;
                }
                return;
        }
    }
}
