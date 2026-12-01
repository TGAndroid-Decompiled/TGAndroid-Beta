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
public final class f07 extends MediaSession.Callback {
    public final byte a;
    public final Object b;

    public f07(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void c(String str, Bundle bundle, ResultReceiver resultReceiver) {
        r07 r07Var;
        IBinder asBinder;
        bjc bjcVar;
        j07 b = b();
        if (b == null) {
            return;
        }
        Bundle o = ghc.o(bundle);
        e(b);
        try {
            if (str.equals("android.support.v4.media.session.command.GET_EXTRA_BINDER")) {
                if (resultReceiver != null) {
                    Bundle bundle2 = new Bundle();
                    s07 s07Var = b.c;
                    nn5 a = s07Var.a();
                    if (a == null) {
                        asBinder = null;
                    } else {
                        asBinder = a.asBinder();
                    }
                    bundle2.putBinder("android.support.v4.media.session.EXTRA_BINDER", asBinder);
                    synchronized (s07Var.a) {
                        bjcVar = s07Var.d;
                    }
                    if (bjcVar != null) {
                        Bundle bundle3 = new Bundle();
                        bundle3.putParcelable("a", new ParcelImpl(bjcVar));
                        bundle2.putParcelable("android.support.v4.media.session.SESSION_TOKEN2", bundle3);
                    }
                    resultReceiver.send(0, bundle2);
                }
            } else if (str.equals("android.support.v4.media.session.command.ADD_QUEUE_ITEM")) {
                if (o != null) {
                    ((g07) this.b).c((qv6) xxe.a(o.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"), qv6.CREATOR));
                }
            } else if (str.equals("android.support.v4.media.session.command.ADD_QUEUE_ITEM_AT")) {
                if (o != null) {
                    ((g07) this.b).d((qv6) xxe.a(o.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"), qv6.CREATOR), o.getInt("android.support.v4.media.session.command.ARGUMENT_INDEX"));
                }
            } else if (str.equals("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM")) {
                if (o != null) {
                    ((g07) this.b).E((qv6) xxe.a(o.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"), qv6.CREATOR));
                }
            } else if (str.equals("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM_AT")) {
                ArrayList arrayList = b.h;
                if (arrayList != null && o != null) {
                    int i = o.getInt("android.support.v4.media.session.command.ARGUMENT_INDEX", -1);
                    if (i >= 0 && i < arrayList.size()) {
                        r07Var = (r07) arrayList.get(i);
                    } else {
                        r07Var = null;
                    }
                    if (r07Var != null) {
                        ((g07) this.b).E(r07Var.a);
                    }
                }
            } else {
                ((g07) this.b).e(str, o, resultReceiver);
            }
        } catch (BadParcelableException unused) {
            xkd.c("MediaSessionCompat", "Could not unparcel the extra data.");
        }
        b.d(null);
    }

    public static void d(h07 h07Var) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            return;
        }
        MediaSession mediaSession = h07Var.a;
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
        h07Var.e(new v17(str, -1, -1));
    }

    public static void e(j07 j07Var) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            return;
        }
        MediaSession mediaSession = j07Var.a;
        String str = null;
        if (i >= 24) {
            try {
                str = (String) mediaSession.getClass().getMethod("getCallingPackage", null).invoke(mediaSession, null);
            } catch (Exception e) {
                xkd.d("MediaSessionCompat", "Cannot execute MediaSession.getCallingPackage()", e);
            }
        }
        if (TextUtils.isEmpty(str)) {
            str = "android.media.session.MediaController";
        }
        j07Var.d(new u17(str, -1, -1));
    }

    public final h07 a() {
        h07 h07Var;
        synchronized (((g07) this.b).b) {
            h07Var = (h07) ((g07) this.b).d.get();
        }
        if (h07Var != null && ((g07) this.b) == h07Var.b()) {
            return h07Var;
        }
        return null;
    }

    public final j07 b() {
        j07 j07Var;
        synchronized (((g07) this.b).b) {
            j07Var = (j07) ((g07) this.b).d.get();
        }
        if (j07Var != null && ((g07) this.b) == j07Var.b()) {
            return j07Var;
        }
        return null;
    }

    @Override
    public final void onCommand(String str, Bundle bundle, ResultReceiver resultReceiver) {
        int i;
        IBinder asBinder;
        bjc bjcVar;
        switch (this.a) {
            case 0:
                c(str, bundle, resultReceiver);
                return;
            default:
                h07 a = a();
                if (a != null) {
                    u07.E(bundle);
                    d(a);
                    try {
                        if (str.equals("android.support.v4.media.session.command.GET_EXTRA_BINDER")) {
                            Bundle bundle2 = new Bundle();
                            MediaSessionCompat$Token mediaSessionCompat$Token = a.c;
                            on5 a2 = mediaSessionCompat$Token.a();
                            if (a2 == null) {
                                asBinder = null;
                            } else {
                                asBinder = a2.asBinder();
                            }
                            bundle2.putBinder("android.support.v4.media.session.EXTRA_BINDER", asBinder);
                            synchronized (mediaSessionCompat$Token.a) {
                                bjcVar = mediaSessionCompat$Token.d;
                            }
                            if (bjcVar != null) {
                                Bundle bundle3 = new Bundle();
                                bundle3.putParcelable("a", new ParcelImpl(bjcVar));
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
                g07 g07Var = (g07) obj;
                j07 b2 = b();
                if (b2 != null) {
                    Bundle o = ghc.o(bundle);
                    e(b2);
                    try {
                        if (str.equals("android.support.v4.media.session.action.PLAY_FROM_URI")) {
                            if (o != null) {
                                g07Var.v((Uri) o.getParcelable("android.support.v4.media.session.action.ARGUMENT_URI"), ghc.o(o.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS")));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.PREPARE")) {
                            g07Var.w();
                        } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_MEDIA_ID")) {
                            if (o != null) {
                                g07Var.x(o.getString("android.support.v4.media.session.action.ARGUMENT_MEDIA_ID"), ghc.o(o.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS")));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_SEARCH")) {
                            if (o != null) {
                                g07Var.A(o.getString("android.support.v4.media.session.action.ARGUMENT_QUERY"), ghc.o(o.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS")));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_URI")) {
                            if (o != null) {
                                g07Var.D((Uri) o.getParcelable("android.support.v4.media.session.action.ARGUMENT_URI"), ghc.o(o.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS")));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.SET_CAPTIONING_ENABLED")) {
                            if (o != null) {
                                o.getBoolean("android.support.v4.media.session.action.ARGUMENT_CAPTIONING_ENABLED");
                            }
                        } else if (str.equals("android.support.v4.media.session.action.SET_REPEAT_MODE")) {
                            if (o != null) {
                                g07Var.M(o.getInt("android.support.v4.media.session.action.ARGUMENT_REPEAT_MODE"));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.SET_SHUFFLE_MODE")) {
                            if (o != null) {
                                g07Var.P(o.getInt("android.support.v4.media.session.action.ARGUMENT_SHUFFLE_MODE"));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.SET_RATING")) {
                            if (o != null) {
                                ghc.o(o.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                                g07Var.L((h79) xxe.a(o.getParcelable("android.support.v4.media.session.action.ARGUMENT_RATING"), h79.CREATOR));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.SET_PLAYBACK_SPEED")) {
                            if (o != null) {
                                g07Var.J(o.getFloat("android.support.v4.media.session.action.ARGUMENT_PLAYBACK_SPEED", 1.0f));
                            }
                        } else {
                            g07Var.g(str, o);
                        }
                    } catch (BadParcelableException unused) {
                        xkd.c("MediaSessionCompat", "Could not unparcel the data.");
                    }
                    b2.d(null);
                    return;
                }
                return;
            default:
                g07 g07Var2 = (g07) obj;
                h07 a = a();
                if (a != null) {
                    u07.E(bundle);
                    d(a);
                    try {
                        if (str.equals("android.support.v4.media.session.action.PLAY_FROM_URI")) {
                            Uri uri = (Uri) bundle.getParcelable("android.support.v4.media.session.action.ARGUMENT_URI");
                            u07.E(bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                        } else if (!str.equals("android.support.v4.media.session.action.PREPARE")) {
                            if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_MEDIA_ID")) {
                                String string = bundle.getString("android.support.v4.media.session.action.ARGUMENT_MEDIA_ID");
                                Bundle bundle2 = bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS");
                                u07.E(bundle2);
                                g07Var2.x(string, bundle2);
                            } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_SEARCH")) {
                                String string2 = bundle.getString("android.support.v4.media.session.action.ARGUMENT_QUERY");
                                Bundle bundle3 = bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS");
                                u07.E(bundle3);
                                g07Var2.A(string2, bundle3);
                            } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_URI")) {
                                Uri uri2 = (Uri) bundle.getParcelable("android.support.v4.media.session.action.ARGUMENT_URI");
                                u07.E(bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                            } else if (str.equals("android.support.v4.media.session.action.SET_CAPTIONING_ENABLED")) {
                                bundle.getBoolean("android.support.v4.media.session.action.ARGUMENT_CAPTIONING_ENABLED");
                            } else if (str.equals("android.support.v4.media.session.action.SET_REPEAT_MODE")) {
                                g07Var2.M(bundle.getInt("android.support.v4.media.session.action.ARGUMENT_REPEAT_MODE"));
                            } else if (str.equals("android.support.v4.media.session.action.SET_SHUFFLE_MODE")) {
                                g07Var2.P(bundle.getInt("android.support.v4.media.session.action.ARGUMENT_SHUFFLE_MODE"));
                            } else if (str.equals("android.support.v4.media.session.action.SET_RATING")) {
                                RatingCompat ratingCompat = (RatingCompat) bundle.getParcelable("android.support.v4.media.session.action.ARGUMENT_RATING");
                                u07.E(bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                            } else if (str.equals("android.support.v4.media.session.action.SET_PLAYBACK_SPEED")) {
                                bundle.getFloat("android.support.v4.media.session.action.ARGUMENT_PLAYBACK_SPEED", 1.0f);
                            } else {
                                g07Var2.f(str);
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
                j07 b = b();
                if (b != null) {
                    e(b);
                    ((g07) this.b).h();
                    b.d(null);
                    return;
                }
                return;
            default:
                h07 a = a();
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
                j07 b2 = b();
                if (b2 != null) {
                    e(b2);
                    boolean i = ((g07) obj).i(intent);
                    b2.d(null);
                    if (i || super.onMediaButtonEvent(intent)) {
                        return true;
                    }
                }
                return false;
            default:
                h07 a = a();
                if (a != null) {
                    d(a);
                    boolean i2 = ((g07) obj).i(intent);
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
                j07 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((g07) obj).k();
                    b2.d(null);
                    return;
                }
                return;
            default:
                h07 a = a();
                if (a != null) {
                    d(a);
                    ((g07) obj).k();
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
                j07 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((g07) obj).n();
                    b2.d(null);
                    return;
                }
                return;
            default:
                h07 a = a();
                if (a != null) {
                    d(a);
                    ((g07) obj).n();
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
                j07 b2 = b();
                if (b2 != null) {
                    Bundle o = ghc.o(bundle);
                    e(b2);
                    ((g07) obj).q(str, o);
                    b2.d(null);
                    return;
                }
                return;
            default:
                h07 a = a();
                if (a != null) {
                    u07.E(bundle);
                    d(a);
                    ((g07) obj).q(str, bundle);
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
                j07 b2 = b();
                if (b2 != null) {
                    Bundle o = ghc.o(bundle);
                    e(b2);
                    ((g07) obj).u(str, o);
                    b2.d(null);
                    return;
                }
                return;
            default:
                h07 a = a();
                if (a != null) {
                    u07.E(bundle);
                    d(a);
                    ((g07) obj).t(str);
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
                j07 b = b();
                if (b != null) {
                    Bundle o = ghc.o(bundle);
                    e(b);
                    ((g07) this.b).v(uri, o);
                    b.d(null);
                    return;
                }
                return;
            default:
                h07 a = a();
                if (a != null) {
                    u07.E(bundle);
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
                j07 b = b();
                if (b != null) {
                    e(b);
                    ((g07) this.b).w();
                    b.d(null);
                    return;
                }
                return;
            default:
                h07 a = a();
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
                j07 b2 = b();
                if (b2 != null) {
                    Bundle o = ghc.o(bundle);
                    e(b2);
                    ((g07) obj).x(str, o);
                    b2.d(null);
                    return;
                }
                return;
            default:
                h07 a = a();
                if (a != null) {
                    u07.E(bundle);
                    d(a);
                    ((g07) obj).x(str, bundle);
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
                j07 b2 = b();
                if (b2 != null) {
                    Bundle o = ghc.o(bundle);
                    e(b2);
                    ((g07) obj).A(str, o);
                    b2.d(null);
                    return;
                }
                return;
            default:
                h07 a = a();
                if (a != null) {
                    u07.E(bundle);
                    d(a);
                    ((g07) obj).A(str, bundle);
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
                j07 b = b();
                if (b != null) {
                    Bundle o = ghc.o(bundle);
                    e(b);
                    ((g07) this.b).D(uri, o);
                    b.d(null);
                    return;
                }
                return;
            default:
                h07 a = a();
                if (a != null) {
                    u07.E(bundle);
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
                j07 b = b();
                if (b != null) {
                    e(b);
                    ((g07) this.b).F();
                    b.d(null);
                    return;
                }
                return;
            default:
                h07 a = a();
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
                j07 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((g07) obj).G(j);
                    b2.d(null);
                    return;
                }
                return;
            default:
                h07 a = a();
                if (a != null) {
                    d(a);
                    ((g07) obj).G(j);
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
                j07 b = b();
                if (b != null) {
                    e(b);
                    ((g07) this.b).J(f);
                    b.d(null);
                    return;
                }
                return;
            default:
                h07 a = a();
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
        h79 h79Var;
        h79 h79Var2;
        RatingCompat ratingCompat;
        float f;
        float f2 = 0.0f;
        switch (this.a) {
            case 0:
                j07 b = b();
                if (b != null) {
                    e(b);
                    g07 g07Var = (g07) this.b;
                    if (rating != null) {
                        int ratingStyle = rating.getRatingStyle();
                        if (rating.isRated()) {
                            switch (ratingStyle) {
                                case 1:
                                    if (rating.hasHeart()) {
                                        f2 = 1.0f;
                                    }
                                    h79Var = new h79(1, f2);
                                    h79Var.getClass();
                                    h79Var.c = rating;
                                    break;
                                case 2:
                                    if (rating.isThumbUp()) {
                                        f2 = 1.0f;
                                    }
                                    h79Var2 = new h79(2, f2);
                                    h79Var = h79Var2;
                                    h79Var.getClass();
                                    h79Var.c = rating;
                                    break;
                                case 3:
                                case 4:
                                case 5:
                                    h79Var = h79.d(rating.getStarRating(), ratingStyle);
                                    h79Var.getClass();
                                    h79Var.c = rating;
                                    break;
                                case 6:
                                    h79Var = h79.c(rating.getPercentRating());
                                    h79Var.getClass();
                                    h79Var.c = rating;
                                    break;
                            }
                            g07Var.K(h79Var);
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
                                h79Var2 = new h79(ratingStyle, -1.0f);
                                h79Var = h79Var2;
                                break;
                            default:
                                h79Var = null;
                                break;
                        }
                        h79Var.getClass();
                        h79Var.c = rating;
                        g07Var.K(h79Var);
                        b.d(null);
                        return;
                    }
                    h79Var = null;
                    g07Var.K(h79Var);
                    b.d(null);
                    return;
                }
                return;
            default:
                h07 a = a();
                if (a != null) {
                    d(a);
                    if (rating != null) {
                        int b2 = g79.b(rating);
                        if (g79.e(rating)) {
                            switch (b2) {
                                case 1:
                                    if (g79.d(rating)) {
                                        f2 = 1.0f;
                                    }
                                    ratingCompat = new RatingCompat(1, f2);
                                    ratingCompat.getClass();
                                    break;
                                case 2:
                                    if (g79.f(rating)) {
                                        f2 = 1.0f;
                                    }
                                    ratingCompat = new RatingCompat(2, f2);
                                    ratingCompat.getClass();
                                    break;
                                case 3:
                                case 4:
                                case 5:
                                    float c = g79.c(rating);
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
                                    float a2 = g79.a(rating);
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
                j07 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((g07) obj).S();
                    b2.d(null);
                    return;
                }
                return;
            default:
                h07 a = a();
                if (a != null) {
                    d(a);
                    ((g07) obj).S();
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
                j07 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((g07) obj).V();
                    b2.d(null);
                    return;
                }
                return;
            default:
                h07 a = a();
                if (a != null) {
                    d(a);
                    ((g07) obj).V();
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
                j07 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((g07) obj).Y(j);
                    b2.d(null);
                    return;
                }
                return;
            default:
                h07 a = a();
                if (a != null) {
                    d(a);
                    ((g07) obj).Y(j);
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
                j07 b = b();
                if (b != null) {
                    e(b);
                    ((g07) this.b).b0();
                    b.d(null);
                    return;
                }
                return;
            default:
                h07 a = a();
                if (a != null) {
                    d(a);
                    a.e(null);
                    return;
                }
                return;
        }
    }
}
