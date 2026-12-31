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
public final class q07 extends MediaSession.Callback {
    public final byte a;
    public final Object b;

    public q07(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void c(String str, Bundle bundle, ResultReceiver resultReceiver) {
        c17 c17Var;
        IBinder asBinder;
        llf llfVar;
        u07 b = b();
        if (b == null) {
            return;
        }
        Bundle p = pjf.p(bundle);
        e(b);
        try {
            if (str.equals("android.support.v4.media.session.command.GET_EXTRA_BINDER")) {
                if (resultReceiver != null) {
                    Bundle bundle2 = new Bundle();
                    d17 d17Var = b.c;
                    wn5 a = d17Var.a();
                    if (a == null) {
                        asBinder = null;
                    } else {
                        asBinder = a.asBinder();
                    }
                    bundle2.putBinder("android.support.v4.media.session.EXTRA_BINDER", asBinder);
                    synchronized (d17Var.a) {
                        llfVar = d17Var.d;
                    }
                    if (llfVar != null) {
                        Bundle bundle3 = new Bundle();
                        bundle3.putParcelable("a", new ParcelImpl(llfVar));
                        bundle2.putParcelable("android.support.v4.media.session.SESSION_TOKEN2", bundle3);
                    }
                    resultReceiver.send(0, bundle2);
                }
            } else if (str.equals("android.support.v4.media.session.command.ADD_QUEUE_ITEM")) {
                if (p != null) {
                    ((r07) this.b).c((fw6) k2i.a(p.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"), fw6.CREATOR));
                }
            } else if (str.equals("android.support.v4.media.session.command.ADD_QUEUE_ITEM_AT")) {
                if (p != null) {
                    ((r07) this.b).d((fw6) k2i.a(p.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"), fw6.CREATOR), p.getInt("android.support.v4.media.session.command.ARGUMENT_INDEX"));
                }
            } else if (str.equals("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM")) {
                if (p != null) {
                    ((r07) this.b).E((fw6) k2i.a(p.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"), fw6.CREATOR));
                }
            } else if (str.equals("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM_AT")) {
                ArrayList arrayList = b.h;
                if (arrayList != null && p != null) {
                    int i = p.getInt("android.support.v4.media.session.command.ARGUMENT_INDEX", -1);
                    if (i >= 0 && i < arrayList.size()) {
                        c17Var = (c17) arrayList.get(i);
                    } else {
                        c17Var = null;
                    }
                    if (c17Var != null) {
                        ((r07) this.b).E(c17Var.a);
                    }
                }
            } else {
                ((r07) this.b).e(str, p, resultReceiver);
            }
        } catch (BadParcelableException unused) {
            log.d("MediaSessionCompat", "Could not unparcel the extra data.");
        }
        b.d(null);
    }

    public static void d(s07 s07Var) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            return;
        }
        MediaSession mediaSession = s07Var.a;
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
        s07Var.e(new i27(str, -1, -1));
    }

    public static void e(u07 u07Var) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            return;
        }
        MediaSession mediaSession = u07Var.a;
        String str = null;
        if (i >= 24) {
            try {
                str = (String) mediaSession.getClass().getMethod("getCallingPackage", null).invoke(mediaSession, null);
            } catch (Exception e) {
                log.e("MediaSessionCompat", "Cannot execute MediaSession.getCallingPackage()", e);
            }
        }
        if (TextUtils.isEmpty(str)) {
            str = "android.media.session.MediaController";
        }
        u07Var.d(new h27(str, -1, -1));
    }

    public final s07 a() {
        s07 s07Var;
        synchronized (((r07) this.b).b) {
            s07Var = (s07) ((r07) this.b).d.get();
        }
        if (s07Var != null && ((r07) this.b) == s07Var.b()) {
            return s07Var;
        }
        return null;
    }

    public final u07 b() {
        u07 u07Var;
        synchronized (((r07) this.b).b) {
            u07Var = (u07) ((r07) this.b).d.get();
        }
        if (u07Var != null && ((r07) this.b) == u07Var.b()) {
            return u07Var;
        }
        return null;
    }

    @Override
    public final void onCommand(String str, Bundle bundle, ResultReceiver resultReceiver) {
        int i;
        IBinder asBinder;
        llf llfVar;
        switch (this.a) {
            case 0:
                c(str, bundle, resultReceiver);
                return;
            default:
                s07 a = a();
                if (a != null) {
                    f17.B(bundle);
                    d(a);
                    try {
                        if (str.equals("android.support.v4.media.session.command.GET_EXTRA_BINDER")) {
                            Bundle bundle2 = new Bundle();
                            MediaSessionCompat$Token mediaSessionCompat$Token = a.c;
                            xn5 a2 = mediaSessionCompat$Token.a();
                            if (a2 == null) {
                                asBinder = null;
                            } else {
                                asBinder = a2.asBinder();
                            }
                            bundle2.putBinder("android.support.v4.media.session.EXTRA_BINDER", asBinder);
                            synchronized (mediaSessionCompat$Token.a) {
                                llfVar = mediaSessionCompat$Token.d;
                            }
                            if (llfVar != null) {
                                Bundle bundle3 = new Bundle();
                                bundle3.putParcelable("a", new ParcelImpl(llfVar));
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
                r07 r07Var = (r07) obj;
                u07 b2 = b();
                if (b2 != null) {
                    Bundle p = pjf.p(bundle);
                    e(b2);
                    try {
                        if (str.equals("android.support.v4.media.session.action.PLAY_FROM_URI")) {
                            if (p != null) {
                                r07Var.v((Uri) p.getParcelable("android.support.v4.media.session.action.ARGUMENT_URI"), pjf.p(p.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS")));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.PREPARE")) {
                            r07Var.w();
                        } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_MEDIA_ID")) {
                            if (p != null) {
                                r07Var.x(p.getString("android.support.v4.media.session.action.ARGUMENT_MEDIA_ID"), pjf.p(p.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS")));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_SEARCH")) {
                            if (p != null) {
                                r07Var.A(p.getString("android.support.v4.media.session.action.ARGUMENT_QUERY"), pjf.p(p.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS")));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_URI")) {
                            if (p != null) {
                                r07Var.D((Uri) p.getParcelable("android.support.v4.media.session.action.ARGUMENT_URI"), pjf.p(p.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS")));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.SET_CAPTIONING_ENABLED")) {
                            if (p != null) {
                                p.getBoolean("android.support.v4.media.session.action.ARGUMENT_CAPTIONING_ENABLED");
                            }
                        } else if (str.equals("android.support.v4.media.session.action.SET_REPEAT_MODE")) {
                            if (p != null) {
                                r07Var.M(p.getInt("android.support.v4.media.session.action.ARGUMENT_REPEAT_MODE"));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.SET_SHUFFLE_MODE")) {
                            if (p != null) {
                                r07Var.P(p.getInt("android.support.v4.media.session.action.ARGUMENT_SHUFFLE_MODE"));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.SET_RATING")) {
                            if (p != null) {
                                pjf.p(p.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                                r07Var.L((u79) k2i.a(p.getParcelable("android.support.v4.media.session.action.ARGUMENT_RATING"), u79.CREATOR));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.SET_PLAYBACK_SPEED")) {
                            if (p != null) {
                                r07Var.J(p.getFloat("android.support.v4.media.session.action.ARGUMENT_PLAYBACK_SPEED", 1.0f));
                            }
                        } else {
                            r07Var.g(str, p);
                        }
                    } catch (BadParcelableException unused) {
                        log.d("MediaSessionCompat", "Could not unparcel the data.");
                    }
                    b2.d(null);
                    return;
                }
                return;
            default:
                r07 r07Var2 = (r07) obj;
                s07 a = a();
                if (a != null) {
                    f17.B(bundle);
                    d(a);
                    try {
                        if (str.equals("android.support.v4.media.session.action.PLAY_FROM_URI")) {
                            Uri uri = (Uri) bundle.getParcelable("android.support.v4.media.session.action.ARGUMENT_URI");
                            f17.B(bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                        } else if (!str.equals("android.support.v4.media.session.action.PREPARE")) {
                            if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_MEDIA_ID")) {
                                String string = bundle.getString("android.support.v4.media.session.action.ARGUMENT_MEDIA_ID");
                                Bundle bundle2 = bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS");
                                f17.B(bundle2);
                                r07Var2.x(string, bundle2);
                            } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_SEARCH")) {
                                String string2 = bundle.getString("android.support.v4.media.session.action.ARGUMENT_QUERY");
                                Bundle bundle3 = bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS");
                                f17.B(bundle3);
                                r07Var2.A(string2, bundle3);
                            } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_URI")) {
                                Uri uri2 = (Uri) bundle.getParcelable("android.support.v4.media.session.action.ARGUMENT_URI");
                                f17.B(bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                            } else if (str.equals("android.support.v4.media.session.action.SET_CAPTIONING_ENABLED")) {
                                bundle.getBoolean("android.support.v4.media.session.action.ARGUMENT_CAPTIONING_ENABLED");
                            } else if (str.equals("android.support.v4.media.session.action.SET_REPEAT_MODE")) {
                                r07Var2.M(bundle.getInt("android.support.v4.media.session.action.ARGUMENT_REPEAT_MODE"));
                            } else if (str.equals("android.support.v4.media.session.action.SET_SHUFFLE_MODE")) {
                                r07Var2.P(bundle.getInt("android.support.v4.media.session.action.ARGUMENT_SHUFFLE_MODE"));
                            } else if (str.equals("android.support.v4.media.session.action.SET_RATING")) {
                                RatingCompat ratingCompat = (RatingCompat) bundle.getParcelable("android.support.v4.media.session.action.ARGUMENT_RATING");
                                f17.B(bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                            } else if (str.equals("android.support.v4.media.session.action.SET_PLAYBACK_SPEED")) {
                                bundle.getFloat("android.support.v4.media.session.action.ARGUMENT_PLAYBACK_SPEED", 1.0f);
                            } else {
                                r07Var2.f(str);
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
                u07 b = b();
                if (b != null) {
                    e(b);
                    ((r07) this.b).h();
                    b.d(null);
                    return;
                }
                return;
            default:
                s07 a = a();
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
                u07 b2 = b();
                if (b2 != null) {
                    e(b2);
                    boolean i = ((r07) obj).i(intent);
                    b2.d(null);
                    if (i || super.onMediaButtonEvent(intent)) {
                        return true;
                    }
                }
                return false;
            default:
                s07 a = a();
                if (a != null) {
                    d(a);
                    boolean i2 = ((r07) obj).i(intent);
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
                u07 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((r07) obj).k();
                    b2.d(null);
                    return;
                }
                return;
            default:
                s07 a = a();
                if (a != null) {
                    d(a);
                    ((r07) obj).k();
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
                u07 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((r07) obj).n();
                    b2.d(null);
                    return;
                }
                return;
            default:
                s07 a = a();
                if (a != null) {
                    d(a);
                    ((r07) obj).n();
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
                u07 b2 = b();
                if (b2 != null) {
                    Bundle p = pjf.p(bundle);
                    e(b2);
                    ((r07) obj).q(str, p);
                    b2.d(null);
                    return;
                }
                return;
            default:
                s07 a = a();
                if (a != null) {
                    f17.B(bundle);
                    d(a);
                    ((r07) obj).q(str, bundle);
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
                u07 b2 = b();
                if (b2 != null) {
                    Bundle p = pjf.p(bundle);
                    e(b2);
                    ((r07) obj).u(str, p);
                    b2.d(null);
                    return;
                }
                return;
            default:
                s07 a = a();
                if (a != null) {
                    f17.B(bundle);
                    d(a);
                    ((r07) obj).t(str);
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
                u07 b = b();
                if (b != null) {
                    Bundle p = pjf.p(bundle);
                    e(b);
                    ((r07) this.b).v(uri, p);
                    b.d(null);
                    return;
                }
                return;
            default:
                s07 a = a();
                if (a != null) {
                    f17.B(bundle);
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
                u07 b = b();
                if (b != null) {
                    e(b);
                    ((r07) this.b).w();
                    b.d(null);
                    return;
                }
                return;
            default:
                s07 a = a();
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
                u07 b2 = b();
                if (b2 != null) {
                    Bundle p = pjf.p(bundle);
                    e(b2);
                    ((r07) obj).x(str, p);
                    b2.d(null);
                    return;
                }
                return;
            default:
                s07 a = a();
                if (a != null) {
                    f17.B(bundle);
                    d(a);
                    ((r07) obj).x(str, bundle);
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
                u07 b2 = b();
                if (b2 != null) {
                    Bundle p = pjf.p(bundle);
                    e(b2);
                    ((r07) obj).A(str, p);
                    b2.d(null);
                    return;
                }
                return;
            default:
                s07 a = a();
                if (a != null) {
                    f17.B(bundle);
                    d(a);
                    ((r07) obj).A(str, bundle);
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
                u07 b = b();
                if (b != null) {
                    Bundle p = pjf.p(bundle);
                    e(b);
                    ((r07) this.b).D(uri, p);
                    b.d(null);
                    return;
                }
                return;
            default:
                s07 a = a();
                if (a != null) {
                    f17.B(bundle);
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
                u07 b = b();
                if (b != null) {
                    e(b);
                    ((r07) this.b).F();
                    b.d(null);
                    return;
                }
                return;
            default:
                s07 a = a();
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
                u07 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((r07) obj).G(j);
                    b2.d(null);
                    return;
                }
                return;
            default:
                s07 a = a();
                if (a != null) {
                    d(a);
                    ((r07) obj).G(j);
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
                u07 b = b();
                if (b != null) {
                    e(b);
                    ((r07) this.b).J(f);
                    b.d(null);
                    return;
                }
                return;
            default:
                s07 a = a();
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
        u79 u79Var;
        u79 u79Var2;
        RatingCompat ratingCompat;
        float f;
        float f2 = 0.0f;
        switch (this.a) {
            case 0:
                u07 b = b();
                if (b != null) {
                    e(b);
                    r07 r07Var = (r07) this.b;
                    if (rating != null) {
                        int ratingStyle = rating.getRatingStyle();
                        if (rating.isRated()) {
                            switch (ratingStyle) {
                                case 1:
                                    if (rating.hasHeart()) {
                                        f2 = 1.0f;
                                    }
                                    u79Var = new u79(1, f2);
                                    u79Var.getClass();
                                    u79Var.c = rating;
                                    break;
                                case 2:
                                    if (rating.isThumbUp()) {
                                        f2 = 1.0f;
                                    }
                                    u79Var2 = new u79(2, f2);
                                    u79Var = u79Var2;
                                    u79Var.getClass();
                                    u79Var.c = rating;
                                    break;
                                case 3:
                                case 4:
                                case 5:
                                    u79Var = u79.d(rating.getStarRating(), ratingStyle);
                                    u79Var.getClass();
                                    u79Var.c = rating;
                                    break;
                                case 6:
                                    u79Var = u79.c(rating.getPercentRating());
                                    u79Var.getClass();
                                    u79Var.c = rating;
                                    break;
                            }
                            r07Var.K(u79Var);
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
                                u79Var2 = new u79(ratingStyle, -1.0f);
                                u79Var = u79Var2;
                                break;
                            default:
                                u79Var = null;
                                break;
                        }
                        u79Var.getClass();
                        u79Var.c = rating;
                        r07Var.K(u79Var);
                        b.d(null);
                        return;
                    }
                    u79Var = null;
                    r07Var.K(u79Var);
                    b.d(null);
                    return;
                }
                return;
            default:
                s07 a = a();
                if (a != null) {
                    d(a);
                    if (rating != null) {
                        int b2 = t79.b(rating);
                        if (t79.e(rating)) {
                            switch (b2) {
                                case 1:
                                    if (t79.d(rating)) {
                                        f2 = 1.0f;
                                    }
                                    ratingCompat = new RatingCompat(1, f2);
                                    ratingCompat.getClass();
                                    break;
                                case 2:
                                    if (t79.f(rating)) {
                                        f2 = 1.0f;
                                    }
                                    ratingCompat = new RatingCompat(2, f2);
                                    ratingCompat.getClass();
                                    break;
                                case 3:
                                case 4:
                                case 5:
                                    float c = t79.c(rating);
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
                                    float a2 = t79.a(rating);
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
                u07 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((r07) obj).S();
                    b2.d(null);
                    return;
                }
                return;
            default:
                s07 a = a();
                if (a != null) {
                    d(a);
                    ((r07) obj).S();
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
                u07 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((r07) obj).V();
                    b2.d(null);
                    return;
                }
                return;
            default:
                s07 a = a();
                if (a != null) {
                    d(a);
                    ((r07) obj).V();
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
                u07 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((r07) obj).Y(j);
                    b2.d(null);
                    return;
                }
                return;
            default:
                s07 a = a();
                if (a != null) {
                    d(a);
                    ((r07) obj).Y(j);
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
                u07 b = b();
                if (b != null) {
                    e(b);
                    ((r07) this.b).b0();
                    b.d(null);
                    return;
                }
                return;
            default:
                s07 a = a();
                if (a != null) {
                    d(a);
                    a.e(null);
                    return;
                }
                return;
        }
    }
}
