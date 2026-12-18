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
public final class a97 extends MediaSession.Callback {
    public final byte a;
    public final Object b;

    public a97(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void c(String str, Bundle bundle, ResultReceiver resultReceiver) {
        m97 m97Var;
        IBinder asBinder;
        mxc mxcVar;
        e97 b = b();
        if (b == null) {
            return;
        }
        Bundle p = ovc.p(bundle);
        e(b);
        try {
            if (str.equals("android.support.v4.media.session.command.GET_EXTRA_BINDER")) {
                if (resultReceiver != null) {
                    Bundle bundle2 = new Bundle();
                    n97 n97Var = b.c;
                    rv5 a = n97Var.a();
                    if (a == null) {
                        asBinder = null;
                    } else {
                        asBinder = a.asBinder();
                    }
                    bundle2.putBinder("android.support.v4.media.session.EXTRA_BINDER", asBinder);
                    synchronized (n97Var.a) {
                        mxcVar = n97Var.d;
                    }
                    if (mxcVar != null) {
                        Bundle bundle3 = new Bundle();
                        bundle3.putParcelable("a", new ParcelImpl(mxcVar));
                        bundle2.putParcelable("android.support.v4.media.session.SESSION_TOKEN2", bundle3);
                    }
                    resultReceiver.send(0, bundle2);
                }
            } else if (str.equals("android.support.v4.media.session.command.ADD_QUEUE_ITEM")) {
                if (p != null) {
                    ((b97) this.b).c((o47) def.a(p.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"), o47.CREATOR));
                }
            } else if (str.equals("android.support.v4.media.session.command.ADD_QUEUE_ITEM_AT")) {
                if (p != null) {
                    ((b97) this.b).d((o47) def.a(p.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"), o47.CREATOR), p.getInt("android.support.v4.media.session.command.ARGUMENT_INDEX"));
                }
            } else if (str.equals("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM")) {
                if (p != null) {
                    ((b97) this.b).E((o47) def.a(p.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"), o47.CREATOR));
                }
            } else if (str.equals("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM_AT")) {
                ArrayList arrayList = b.h;
                if (arrayList != null && p != null) {
                    int i = p.getInt("android.support.v4.media.session.command.ARGUMENT_INDEX", -1);
                    if (i >= 0 && i < arrayList.size()) {
                        m97Var = (m97) arrayList.get(i);
                    } else {
                        m97Var = null;
                    }
                    if (m97Var != null) {
                        ((b97) this.b).E(m97Var.a);
                    }
                }
            } else {
                ((b97) this.b).e(str, p, resultReceiver);
            }
        } catch (BadParcelableException unused) {
            v0e.d("MediaSessionCompat", "Could not unparcel the extra data.");
        }
        b.d(null);
    }

    public static void d(c97 c97Var) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            return;
        }
        MediaSession mediaSession = c97Var.a;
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
        c97Var.e(new pa7(str, -1, -1));
    }

    public static void e(e97 e97Var) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            return;
        }
        MediaSession mediaSession = e97Var.a;
        String str = null;
        if (i >= 24) {
            try {
                str = (String) mediaSession.getClass().getMethod("getCallingPackage", null).invoke(mediaSession, null);
            } catch (Exception e) {
                v0e.e("MediaSessionCompat", "Cannot execute MediaSession.getCallingPackage()", e);
            }
        }
        if (TextUtils.isEmpty(str)) {
            str = "android.media.session.MediaController";
        }
        e97Var.d(new oa7(str, -1, -1));
    }

    public final c97 a() {
        c97 c97Var;
        synchronized (((b97) this.b).b) {
            c97Var = (c97) ((b97) this.b).d.get();
        }
        if (c97Var != null && ((b97) this.b) == c97Var.b()) {
            return c97Var;
        }
        return null;
    }

    public final e97 b() {
        e97 e97Var;
        synchronized (((b97) this.b).b) {
            e97Var = (e97) ((b97) this.b).d.get();
        }
        if (e97Var != null && ((b97) this.b) == e97Var.b()) {
            return e97Var;
        }
        return null;
    }

    @Override
    public final void onCommand(String str, Bundle bundle, ResultReceiver resultReceiver) {
        int i;
        IBinder asBinder;
        mxc mxcVar;
        switch (this.a) {
            case 0:
                c(str, bundle, resultReceiver);
                return;
            default:
                c97 a = a();
                if (a != null) {
                    p97.B(bundle);
                    d(a);
                    try {
                        if (str.equals("android.support.v4.media.session.command.GET_EXTRA_BINDER")) {
                            Bundle bundle2 = new Bundle();
                            MediaSessionCompat$Token mediaSessionCompat$Token = a.c;
                            sv5 a2 = mediaSessionCompat$Token.a();
                            if (a2 == null) {
                                asBinder = null;
                            } else {
                                asBinder = a2.asBinder();
                            }
                            bundle2.putBinder("android.support.v4.media.session.EXTRA_BINDER", asBinder);
                            synchronized (mediaSessionCompat$Token.a) {
                                mxcVar = mediaSessionCompat$Token.d;
                            }
                            if (mxcVar != null) {
                                Bundle bundle3 = new Bundle();
                                bundle3.putParcelable("a", new ParcelImpl(mxcVar));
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
                b97 b97Var = (b97) obj;
                e97 b2 = b();
                if (b2 != null) {
                    Bundle p = ovc.p(bundle);
                    e(b2);
                    try {
                        if (str.equals("android.support.v4.media.session.action.PLAY_FROM_URI")) {
                            if (p != null) {
                                b97Var.v((Uri) p.getParcelable("android.support.v4.media.session.action.ARGUMENT_URI"), ovc.p(p.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS")));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.PREPARE")) {
                            b97Var.w();
                        } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_MEDIA_ID")) {
                            if (p != null) {
                                b97Var.x(p.getString("android.support.v4.media.session.action.ARGUMENT_MEDIA_ID"), ovc.p(p.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS")));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_SEARCH")) {
                            if (p != null) {
                                b97Var.A(p.getString("android.support.v4.media.session.action.ARGUMENT_QUERY"), ovc.p(p.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS")));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_URI")) {
                            if (p != null) {
                                b97Var.D((Uri) p.getParcelable("android.support.v4.media.session.action.ARGUMENT_URI"), ovc.p(p.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS")));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.SET_CAPTIONING_ENABLED")) {
                            if (p != null) {
                                p.getBoolean("android.support.v4.media.session.action.ARGUMENT_CAPTIONING_ENABLED");
                            }
                        } else if (str.equals("android.support.v4.media.session.action.SET_REPEAT_MODE")) {
                            if (p != null) {
                                b97Var.M(p.getInt("android.support.v4.media.session.action.ARGUMENT_REPEAT_MODE"));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.SET_SHUFFLE_MODE")) {
                            if (p != null) {
                                b97Var.P(p.getInt("android.support.v4.media.session.action.ARGUMENT_SHUFFLE_MODE"));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.SET_RATING")) {
                            if (p != null) {
                                ovc.p(p.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                                b97Var.L((vi9) def.a(p.getParcelable("android.support.v4.media.session.action.ARGUMENT_RATING"), vi9.CREATOR));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.SET_PLAYBACK_SPEED")) {
                            if (p != null) {
                                b97Var.J(p.getFloat("android.support.v4.media.session.action.ARGUMENT_PLAYBACK_SPEED", 1.0f));
                            }
                        } else {
                            b97Var.g(str, p);
                        }
                    } catch (BadParcelableException unused) {
                        v0e.d("MediaSessionCompat", "Could not unparcel the data.");
                    }
                    b2.d(null);
                    return;
                }
                return;
            default:
                b97 b97Var2 = (b97) obj;
                c97 a = a();
                if (a != null) {
                    p97.B(bundle);
                    d(a);
                    try {
                        if (str.equals("android.support.v4.media.session.action.PLAY_FROM_URI")) {
                            Uri uri = (Uri) bundle.getParcelable("android.support.v4.media.session.action.ARGUMENT_URI");
                            p97.B(bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                        } else if (!str.equals("android.support.v4.media.session.action.PREPARE")) {
                            if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_MEDIA_ID")) {
                                String string = bundle.getString("android.support.v4.media.session.action.ARGUMENT_MEDIA_ID");
                                Bundle bundle2 = bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS");
                                p97.B(bundle2);
                                b97Var2.x(string, bundle2);
                            } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_SEARCH")) {
                                String string2 = bundle.getString("android.support.v4.media.session.action.ARGUMENT_QUERY");
                                Bundle bundle3 = bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS");
                                p97.B(bundle3);
                                b97Var2.A(string2, bundle3);
                            } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_URI")) {
                                Uri uri2 = (Uri) bundle.getParcelable("android.support.v4.media.session.action.ARGUMENT_URI");
                                p97.B(bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                            } else if (str.equals("android.support.v4.media.session.action.SET_CAPTIONING_ENABLED")) {
                                bundle.getBoolean("android.support.v4.media.session.action.ARGUMENT_CAPTIONING_ENABLED");
                            } else if (str.equals("android.support.v4.media.session.action.SET_REPEAT_MODE")) {
                                b97Var2.M(bundle.getInt("android.support.v4.media.session.action.ARGUMENT_REPEAT_MODE"));
                            } else if (str.equals("android.support.v4.media.session.action.SET_SHUFFLE_MODE")) {
                                b97Var2.P(bundle.getInt("android.support.v4.media.session.action.ARGUMENT_SHUFFLE_MODE"));
                            } else if (str.equals("android.support.v4.media.session.action.SET_RATING")) {
                                RatingCompat ratingCompat = (RatingCompat) bundle.getParcelable("android.support.v4.media.session.action.ARGUMENT_RATING");
                                p97.B(bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                            } else if (str.equals("android.support.v4.media.session.action.SET_PLAYBACK_SPEED")) {
                                bundle.getFloat("android.support.v4.media.session.action.ARGUMENT_PLAYBACK_SPEED", 1.0f);
                            } else {
                                b97Var2.f(str);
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
                e97 b = b();
                if (b != null) {
                    e(b);
                    ((b97) this.b).h();
                    b.d(null);
                    return;
                }
                return;
            default:
                c97 a = a();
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
                e97 b2 = b();
                if (b2 != null) {
                    e(b2);
                    boolean i = ((b97) obj).i(intent);
                    b2.d(null);
                    if (i || super.onMediaButtonEvent(intent)) {
                        return true;
                    }
                }
                return false;
            default:
                c97 a = a();
                if (a != null) {
                    d(a);
                    boolean i2 = ((b97) obj).i(intent);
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
                e97 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((b97) obj).k();
                    b2.d(null);
                    return;
                }
                return;
            default:
                c97 a = a();
                if (a != null) {
                    d(a);
                    ((b97) obj).k();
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
                e97 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((b97) obj).n();
                    b2.d(null);
                    return;
                }
                return;
            default:
                c97 a = a();
                if (a != null) {
                    d(a);
                    ((b97) obj).n();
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
                e97 b2 = b();
                if (b2 != null) {
                    Bundle p = ovc.p(bundle);
                    e(b2);
                    ((b97) obj).q(str, p);
                    b2.d(null);
                    return;
                }
                return;
            default:
                c97 a = a();
                if (a != null) {
                    p97.B(bundle);
                    d(a);
                    ((b97) obj).q(str, bundle);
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
                e97 b2 = b();
                if (b2 != null) {
                    Bundle p = ovc.p(bundle);
                    e(b2);
                    ((b97) obj).u(str, p);
                    b2.d(null);
                    return;
                }
                return;
            default:
                c97 a = a();
                if (a != null) {
                    p97.B(bundle);
                    d(a);
                    ((b97) obj).t(str);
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
                e97 b = b();
                if (b != null) {
                    Bundle p = ovc.p(bundle);
                    e(b);
                    ((b97) this.b).v(uri, p);
                    b.d(null);
                    return;
                }
                return;
            default:
                c97 a = a();
                if (a != null) {
                    p97.B(bundle);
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
                e97 b = b();
                if (b != null) {
                    e(b);
                    ((b97) this.b).w();
                    b.d(null);
                    return;
                }
                return;
            default:
                c97 a = a();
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
                e97 b2 = b();
                if (b2 != null) {
                    Bundle p = ovc.p(bundle);
                    e(b2);
                    ((b97) obj).x(str, p);
                    b2.d(null);
                    return;
                }
                return;
            default:
                c97 a = a();
                if (a != null) {
                    p97.B(bundle);
                    d(a);
                    ((b97) obj).x(str, bundle);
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
                e97 b2 = b();
                if (b2 != null) {
                    Bundle p = ovc.p(bundle);
                    e(b2);
                    ((b97) obj).A(str, p);
                    b2.d(null);
                    return;
                }
                return;
            default:
                c97 a = a();
                if (a != null) {
                    p97.B(bundle);
                    d(a);
                    ((b97) obj).A(str, bundle);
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
                e97 b = b();
                if (b != null) {
                    Bundle p = ovc.p(bundle);
                    e(b);
                    ((b97) this.b).D(uri, p);
                    b.d(null);
                    return;
                }
                return;
            default:
                c97 a = a();
                if (a != null) {
                    p97.B(bundle);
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
                e97 b = b();
                if (b != null) {
                    e(b);
                    ((b97) this.b).F();
                    b.d(null);
                    return;
                }
                return;
            default:
                c97 a = a();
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
                e97 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((b97) obj).G(j);
                    b2.d(null);
                    return;
                }
                return;
            default:
                c97 a = a();
                if (a != null) {
                    d(a);
                    ((b97) obj).G(j);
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
                e97 b = b();
                if (b != null) {
                    e(b);
                    ((b97) this.b).J(f);
                    b.d(null);
                    return;
                }
                return;
            default:
                c97 a = a();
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
        vi9 vi9Var;
        vi9 vi9Var2;
        RatingCompat ratingCompat;
        float f;
        float f2 = 0.0f;
        switch (this.a) {
            case 0:
                e97 b = b();
                if (b != null) {
                    e(b);
                    b97 b97Var = (b97) this.b;
                    if (rating != null) {
                        int ratingStyle = rating.getRatingStyle();
                        if (rating.isRated()) {
                            switch (ratingStyle) {
                                case 1:
                                    if (rating.hasHeart()) {
                                        f2 = 1.0f;
                                    }
                                    vi9Var = new vi9(1, f2);
                                    vi9Var.getClass();
                                    vi9Var.c = rating;
                                    break;
                                case 2:
                                    if (rating.isThumbUp()) {
                                        f2 = 1.0f;
                                    }
                                    vi9Var2 = new vi9(2, f2);
                                    vi9Var = vi9Var2;
                                    vi9Var.getClass();
                                    vi9Var.c = rating;
                                    break;
                                case 3:
                                case 4:
                                case 5:
                                    vi9Var = vi9.d(rating.getStarRating(), ratingStyle);
                                    vi9Var.getClass();
                                    vi9Var.c = rating;
                                    break;
                                case 6:
                                    vi9Var = vi9.c(rating.getPercentRating());
                                    vi9Var.getClass();
                                    vi9Var.c = rating;
                                    break;
                            }
                            b97Var.K(vi9Var);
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
                                vi9Var2 = new vi9(ratingStyle, -1.0f);
                                vi9Var = vi9Var2;
                                break;
                            default:
                                vi9Var = null;
                                break;
                        }
                        vi9Var.getClass();
                        vi9Var.c = rating;
                        b97Var.K(vi9Var);
                        b.d(null);
                        return;
                    }
                    vi9Var = null;
                    b97Var.K(vi9Var);
                    b.d(null);
                    return;
                }
                return;
            default:
                c97 a = a();
                if (a != null) {
                    d(a);
                    if (rating != null) {
                        int b2 = ui9.b(rating);
                        if (ui9.e(rating)) {
                            switch (b2) {
                                case 1:
                                    if (ui9.d(rating)) {
                                        f2 = 1.0f;
                                    }
                                    ratingCompat = new RatingCompat(1, f2);
                                    ratingCompat.getClass();
                                    break;
                                case 2:
                                    if (ui9.f(rating)) {
                                        f2 = 1.0f;
                                    }
                                    ratingCompat = new RatingCompat(2, f2);
                                    ratingCompat.getClass();
                                    break;
                                case 3:
                                case 4:
                                case 5:
                                    float c = ui9.c(rating);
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
                                    float a2 = ui9.a(rating);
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
                e97 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((b97) obj).S();
                    b2.d(null);
                    return;
                }
                return;
            default:
                c97 a = a();
                if (a != null) {
                    d(a);
                    ((b97) obj).S();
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
                e97 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((b97) obj).V();
                    b2.d(null);
                    return;
                }
                return;
            default:
                c97 a = a();
                if (a != null) {
                    d(a);
                    ((b97) obj).V();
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
                e97 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((b97) obj).Y(j);
                    b2.d(null);
                    return;
                }
                return;
            default:
                c97 a = a();
                if (a != null) {
                    d(a);
                    ((b97) obj).Y(j);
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
                e97 b = b();
                if (b != null) {
                    e(b);
                    ((b97) this.b).b0();
                    b.d(null);
                    return;
                }
                return;
            default:
                c97 a = a();
                if (a != null) {
                    d(a);
                    a.e(null);
                    return;
                }
                return;
        }
    }
}
