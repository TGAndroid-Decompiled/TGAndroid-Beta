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
public final class q17 extends MediaSession.Callback {
    public final byte a;
    public final Object b;

    public q17(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void c(String str, Bundle bundle, ResultReceiver resultReceiver) {
        c27 c27Var;
        IBinder asBinder;
        xlc xlcVar;
        u17 b = b();
        if (b == null) {
            return;
        }
        Bundle o = dkc.o(bundle);
        e(b);
        try {
            if (str.equals("android.support.v4.media.session.command.GET_EXTRA_BINDER")) {
                if (resultReceiver != null) {
                    Bundle bundle2 = new Bundle();
                    d27 d27Var = b.c;
                    wo5 a = d27Var.a();
                    if (a == null) {
                        asBinder = null;
                    } else {
                        asBinder = a.asBinder();
                    }
                    bundle2.putBinder("android.support.v4.media.session.EXTRA_BINDER", asBinder);
                    synchronized (d27Var.a) {
                        xlcVar = d27Var.d;
                    }
                    if (xlcVar != null) {
                        Bundle bundle3 = new Bundle();
                        bundle3.putParcelable("a", new ParcelImpl(xlcVar));
                        bundle2.putParcelable("android.support.v4.media.session.SESSION_TOKEN2", bundle3);
                    }
                    resultReceiver.send(0, bundle2);
                }
            } else if (str.equals("android.support.v4.media.session.command.ADD_QUEUE_ITEM")) {
                if (o != null) {
                    ((r17) this.b).c((bx6) t0f.a(o.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"), bx6.CREATOR));
                }
            } else if (str.equals("android.support.v4.media.session.command.ADD_QUEUE_ITEM_AT")) {
                if (o != null) {
                    ((r17) this.b).d((bx6) t0f.a(o.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"), bx6.CREATOR), o.getInt("android.support.v4.media.session.command.ARGUMENT_INDEX"));
                }
            } else if (str.equals("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM")) {
                if (o != null) {
                    ((r17) this.b).E((bx6) t0f.a(o.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"), bx6.CREATOR));
                }
            } else if (str.equals("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM_AT")) {
                ArrayList arrayList = b.h;
                if (arrayList != null && o != null) {
                    int i = o.getInt("android.support.v4.media.session.command.ARGUMENT_INDEX", -1);
                    if (i >= 0 && i < arrayList.size()) {
                        c27Var = (c27) arrayList.get(i);
                    } else {
                        c27Var = null;
                    }
                    if (c27Var != null) {
                        ((r17) this.b).E(c27Var.a);
                    }
                }
            } else {
                ((r17) this.b).e(str, o, resultReceiver);
            }
        } catch (BadParcelableException unused) {
            vnd.c("MediaSessionCompat", "Could not unparcel the extra data.");
        }
        b.d(null);
    }

    public static void d(s17 s17Var) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            return;
        }
        MediaSession mediaSession = s17Var.a;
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
        s17Var.e(new g37(str, -1, -1));
    }

    public static void e(u17 u17Var) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            return;
        }
        MediaSession mediaSession = u17Var.a;
        String str = null;
        if (i >= 24) {
            try {
                str = (String) mediaSession.getClass().getMethod("getCallingPackage", null).invoke(mediaSession, null);
            } catch (Exception e) {
                vnd.d("MediaSessionCompat", "Cannot execute MediaSession.getCallingPackage()", e);
            }
        }
        if (TextUtils.isEmpty(str)) {
            str = "android.media.session.MediaController";
        }
        u17Var.d(new f37(str, -1, -1));
    }

    public final s17 a() {
        s17 s17Var;
        synchronized (((r17) this.b).b) {
            s17Var = (s17) ((r17) this.b).d.get();
        }
        if (s17Var != null && ((r17) this.b) == s17Var.b()) {
            return s17Var;
        }
        return null;
    }

    public final u17 b() {
        u17 u17Var;
        synchronized (((r17) this.b).b) {
            u17Var = (u17) ((r17) this.b).d.get();
        }
        if (u17Var != null && ((r17) this.b) == u17Var.b()) {
            return u17Var;
        }
        return null;
    }

    @Override
    public final void onCommand(String str, Bundle bundle, ResultReceiver resultReceiver) {
        int i;
        IBinder asBinder;
        xlc xlcVar;
        switch (this.a) {
            case 0:
                c(str, bundle, resultReceiver);
                return;
            default:
                s17 a = a();
                if (a != null) {
                    f27.D(bundle);
                    d(a);
                    try {
                        if (str.equals("android.support.v4.media.session.command.GET_EXTRA_BINDER")) {
                            Bundle bundle2 = new Bundle();
                            MediaSessionCompat$Token mediaSessionCompat$Token = a.c;
                            xo5 a2 = mediaSessionCompat$Token.a();
                            if (a2 == null) {
                                asBinder = null;
                            } else {
                                asBinder = a2.asBinder();
                            }
                            bundle2.putBinder("android.support.v4.media.session.EXTRA_BINDER", asBinder);
                            synchronized (mediaSessionCompat$Token.a) {
                                xlcVar = mediaSessionCompat$Token.d;
                            }
                            if (xlcVar != null) {
                                Bundle bundle3 = new Bundle();
                                bundle3.putParcelable("a", new ParcelImpl(xlcVar));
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
                r17 r17Var = (r17) obj;
                u17 b2 = b();
                if (b2 != null) {
                    Bundle o = dkc.o(bundle);
                    e(b2);
                    try {
                        if (str.equals("android.support.v4.media.session.action.PLAY_FROM_URI")) {
                            if (o != null) {
                                r17Var.v((Uri) o.getParcelable("android.support.v4.media.session.action.ARGUMENT_URI"), dkc.o(o.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS")));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.PREPARE")) {
                            r17Var.w();
                        } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_MEDIA_ID")) {
                            if (o != null) {
                                r17Var.x(o.getString("android.support.v4.media.session.action.ARGUMENT_MEDIA_ID"), dkc.o(o.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS")));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_SEARCH")) {
                            if (o != null) {
                                r17Var.A(o.getString("android.support.v4.media.session.action.ARGUMENT_QUERY"), dkc.o(o.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS")));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_URI")) {
                            if (o != null) {
                                r17Var.D((Uri) o.getParcelable("android.support.v4.media.session.action.ARGUMENT_URI"), dkc.o(o.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS")));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.SET_CAPTIONING_ENABLED")) {
                            if (o != null) {
                                o.getBoolean("android.support.v4.media.session.action.ARGUMENT_CAPTIONING_ENABLED");
                            }
                        } else if (str.equals("android.support.v4.media.session.action.SET_REPEAT_MODE")) {
                            if (o != null) {
                                r17Var.M(o.getInt("android.support.v4.media.session.action.ARGUMENT_REPEAT_MODE"));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.SET_SHUFFLE_MODE")) {
                            if (o != null) {
                                r17Var.P(o.getInt("android.support.v4.media.session.action.ARGUMENT_SHUFFLE_MODE"));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.SET_RATING")) {
                            if (o != null) {
                                dkc.o(o.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                                r17Var.L((w99) t0f.a(o.getParcelable("android.support.v4.media.session.action.ARGUMENT_RATING"), w99.CREATOR));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.SET_PLAYBACK_SPEED")) {
                            if (o != null) {
                                r17Var.J(o.getFloat("android.support.v4.media.session.action.ARGUMENT_PLAYBACK_SPEED", 1.0f));
                            }
                        } else {
                            r17Var.g(str, o);
                        }
                    } catch (BadParcelableException unused) {
                        vnd.c("MediaSessionCompat", "Could not unparcel the data.");
                    }
                    b2.d(null);
                    return;
                }
                return;
            default:
                r17 r17Var2 = (r17) obj;
                s17 a = a();
                if (a != null) {
                    f27.D(bundle);
                    d(a);
                    try {
                        if (str.equals("android.support.v4.media.session.action.PLAY_FROM_URI")) {
                            Uri uri = (Uri) bundle.getParcelable("android.support.v4.media.session.action.ARGUMENT_URI");
                            f27.D(bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                        } else if (!str.equals("android.support.v4.media.session.action.PREPARE")) {
                            if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_MEDIA_ID")) {
                                String string = bundle.getString("android.support.v4.media.session.action.ARGUMENT_MEDIA_ID");
                                Bundle bundle2 = bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS");
                                f27.D(bundle2);
                                r17Var2.x(string, bundle2);
                            } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_SEARCH")) {
                                String string2 = bundle.getString("android.support.v4.media.session.action.ARGUMENT_QUERY");
                                Bundle bundle3 = bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS");
                                f27.D(bundle3);
                                r17Var2.A(string2, bundle3);
                            } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_URI")) {
                                Uri uri2 = (Uri) bundle.getParcelable("android.support.v4.media.session.action.ARGUMENT_URI");
                                f27.D(bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                            } else if (str.equals("android.support.v4.media.session.action.SET_CAPTIONING_ENABLED")) {
                                bundle.getBoolean("android.support.v4.media.session.action.ARGUMENT_CAPTIONING_ENABLED");
                            } else if (str.equals("android.support.v4.media.session.action.SET_REPEAT_MODE")) {
                                r17Var2.M(bundle.getInt("android.support.v4.media.session.action.ARGUMENT_REPEAT_MODE"));
                            } else if (str.equals("android.support.v4.media.session.action.SET_SHUFFLE_MODE")) {
                                r17Var2.P(bundle.getInt("android.support.v4.media.session.action.ARGUMENT_SHUFFLE_MODE"));
                            } else if (str.equals("android.support.v4.media.session.action.SET_RATING")) {
                                RatingCompat ratingCompat = (RatingCompat) bundle.getParcelable("android.support.v4.media.session.action.ARGUMENT_RATING");
                                f27.D(bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                            } else if (str.equals("android.support.v4.media.session.action.SET_PLAYBACK_SPEED")) {
                                bundle.getFloat("android.support.v4.media.session.action.ARGUMENT_PLAYBACK_SPEED", 1.0f);
                            } else {
                                r17Var2.f(str);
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
                u17 b = b();
                if (b != null) {
                    e(b);
                    ((r17) this.b).h();
                    b.d(null);
                    return;
                }
                return;
            default:
                s17 a = a();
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
                u17 b2 = b();
                if (b2 != null) {
                    e(b2);
                    boolean i = ((r17) obj).i(intent);
                    b2.d(null);
                    if (i || super.onMediaButtonEvent(intent)) {
                        return true;
                    }
                }
                return false;
            default:
                s17 a = a();
                if (a != null) {
                    d(a);
                    boolean i2 = ((r17) obj).i(intent);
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
                u17 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((r17) obj).k();
                    b2.d(null);
                    return;
                }
                return;
            default:
                s17 a = a();
                if (a != null) {
                    d(a);
                    ((r17) obj).k();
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
                u17 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((r17) obj).n();
                    b2.d(null);
                    return;
                }
                return;
            default:
                s17 a = a();
                if (a != null) {
                    d(a);
                    ((r17) obj).n();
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
                u17 b2 = b();
                if (b2 != null) {
                    Bundle o = dkc.o(bundle);
                    e(b2);
                    ((r17) obj).q(str, o);
                    b2.d(null);
                    return;
                }
                return;
            default:
                s17 a = a();
                if (a != null) {
                    f27.D(bundle);
                    d(a);
                    ((r17) obj).q(str, bundle);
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
                u17 b2 = b();
                if (b2 != null) {
                    Bundle o = dkc.o(bundle);
                    e(b2);
                    ((r17) obj).u(str, o);
                    b2.d(null);
                    return;
                }
                return;
            default:
                s17 a = a();
                if (a != null) {
                    f27.D(bundle);
                    d(a);
                    ((r17) obj).t(str);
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
                u17 b = b();
                if (b != null) {
                    Bundle o = dkc.o(bundle);
                    e(b);
                    ((r17) this.b).v(uri, o);
                    b.d(null);
                    return;
                }
                return;
            default:
                s17 a = a();
                if (a != null) {
                    f27.D(bundle);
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
                u17 b = b();
                if (b != null) {
                    e(b);
                    ((r17) this.b).w();
                    b.d(null);
                    return;
                }
                return;
            default:
                s17 a = a();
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
                u17 b2 = b();
                if (b2 != null) {
                    Bundle o = dkc.o(bundle);
                    e(b2);
                    ((r17) obj).x(str, o);
                    b2.d(null);
                    return;
                }
                return;
            default:
                s17 a = a();
                if (a != null) {
                    f27.D(bundle);
                    d(a);
                    ((r17) obj).x(str, bundle);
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
                u17 b2 = b();
                if (b2 != null) {
                    Bundle o = dkc.o(bundle);
                    e(b2);
                    ((r17) obj).A(str, o);
                    b2.d(null);
                    return;
                }
                return;
            default:
                s17 a = a();
                if (a != null) {
                    f27.D(bundle);
                    d(a);
                    ((r17) obj).A(str, bundle);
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
                u17 b = b();
                if (b != null) {
                    Bundle o = dkc.o(bundle);
                    e(b);
                    ((r17) this.b).D(uri, o);
                    b.d(null);
                    return;
                }
                return;
            default:
                s17 a = a();
                if (a != null) {
                    f27.D(bundle);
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
                u17 b = b();
                if (b != null) {
                    e(b);
                    ((r17) this.b).F();
                    b.d(null);
                    return;
                }
                return;
            default:
                s17 a = a();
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
                u17 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((r17) obj).G(j);
                    b2.d(null);
                    return;
                }
                return;
            default:
                s17 a = a();
                if (a != null) {
                    d(a);
                    ((r17) obj).G(j);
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
                u17 b = b();
                if (b != null) {
                    e(b);
                    ((r17) this.b).J(f);
                    b.d(null);
                    return;
                }
                return;
            default:
                s17 a = a();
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
        w99 w99Var;
        w99 w99Var2;
        RatingCompat ratingCompat;
        float f;
        float f2 = 0.0f;
        switch (this.a) {
            case 0:
                u17 b = b();
                if (b != null) {
                    e(b);
                    r17 r17Var = (r17) this.b;
                    if (rating != null) {
                        int ratingStyle = rating.getRatingStyle();
                        if (rating.isRated()) {
                            switch (ratingStyle) {
                                case 1:
                                    if (rating.hasHeart()) {
                                        f2 = 1.0f;
                                    }
                                    w99Var = new w99(1, f2);
                                    w99Var.getClass();
                                    w99Var.c = rating;
                                    break;
                                case 2:
                                    if (rating.isThumbUp()) {
                                        f2 = 1.0f;
                                    }
                                    w99Var2 = new w99(2, f2);
                                    w99Var = w99Var2;
                                    w99Var.getClass();
                                    w99Var.c = rating;
                                    break;
                                case 3:
                                case 4:
                                case 5:
                                    w99Var = w99.d(rating.getStarRating(), ratingStyle);
                                    w99Var.getClass();
                                    w99Var.c = rating;
                                    break;
                                case 6:
                                    w99Var = w99.c(rating.getPercentRating());
                                    w99Var.getClass();
                                    w99Var.c = rating;
                                    break;
                            }
                            r17Var.K(w99Var);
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
                                w99Var2 = new w99(ratingStyle, -1.0f);
                                w99Var = w99Var2;
                                break;
                            default:
                                w99Var = null;
                                break;
                        }
                        w99Var.getClass();
                        w99Var.c = rating;
                        r17Var.K(w99Var);
                        b.d(null);
                        return;
                    }
                    w99Var = null;
                    r17Var.K(w99Var);
                    b.d(null);
                    return;
                }
                return;
            default:
                s17 a = a();
                if (a != null) {
                    d(a);
                    if (rating != null) {
                        int b2 = v99.b(rating);
                        if (v99.e(rating)) {
                            switch (b2) {
                                case 1:
                                    if (v99.d(rating)) {
                                        f2 = 1.0f;
                                    }
                                    ratingCompat = new RatingCompat(1, f2);
                                    ratingCompat.getClass();
                                    break;
                                case 2:
                                    if (v99.f(rating)) {
                                        f2 = 1.0f;
                                    }
                                    ratingCompat = new RatingCompat(2, f2);
                                    ratingCompat.getClass();
                                    break;
                                case 3:
                                case 4:
                                case 5:
                                    float c = v99.c(rating);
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
                                    float a2 = v99.a(rating);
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
                u17 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((r17) obj).S();
                    b2.d(null);
                    return;
                }
                return;
            default:
                s17 a = a();
                if (a != null) {
                    d(a);
                    ((r17) obj).S();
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
                u17 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((r17) obj).V();
                    b2.d(null);
                    return;
                }
                return;
            default:
                s17 a = a();
                if (a != null) {
                    d(a);
                    ((r17) obj).V();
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
                u17 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((r17) obj).Y(j);
                    b2.d(null);
                    return;
                }
                return;
            default:
                s17 a = a();
                if (a != null) {
                    d(a);
                    ((r17) obj).Y(j);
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
                u17 b = b();
                if (b != null) {
                    e(b);
                    ((r17) this.b).b0();
                    b.d(null);
                    return;
                }
                return;
            default:
                s17 a = a();
                if (a != null) {
                    d(a);
                    a.e(null);
                    return;
                }
                return;
        }
    }
}
