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
public final class m47 extends MediaSession.Callback {
    public final byte a;
    public final Object b;

    public m47(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void c(String str, Bundle bundle, ResultReceiver resultReceiver) {
        y47 y47Var;
        IBinder asBinder;
        qrc qrcVar;
        q47 b = b();
        if (b == null) {
            return;
        }
        Bundle o = spc.o(bundle);
        e(b);
        try {
            if (str.equals("android.support.v4.media.session.command.GET_EXTRA_BINDER")) {
                if (resultReceiver != null) {
                    Bundle bundle2 = new Bundle();
                    z47 z47Var = b.c;
                    kr5 a = z47Var.a();
                    if (a == null) {
                        asBinder = null;
                    } else {
                        asBinder = a.asBinder();
                    }
                    bundle2.putBinder("android.support.v4.media.session.EXTRA_BINDER", asBinder);
                    synchronized (z47Var.a) {
                        qrcVar = z47Var.d;
                    }
                    if (qrcVar != null) {
                        Bundle bundle3 = new Bundle();
                        bundle3.putParcelable("a", new ParcelImpl(qrcVar));
                        bundle2.putParcelable("android.support.v4.media.session.SESSION_TOKEN2", bundle3);
                    }
                    resultReceiver.send(0, bundle2);
                }
            } else if (str.equals("android.support.v4.media.session.command.ADD_QUEUE_ITEM")) {
                if (o != null) {
                    ((n47) this.b).c((xz6) u6f.a(o.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"), xz6.CREATOR));
                }
            } else if (str.equals("android.support.v4.media.session.command.ADD_QUEUE_ITEM_AT")) {
                if (o != null) {
                    ((n47) this.b).d((xz6) u6f.a(o.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"), xz6.CREATOR), o.getInt("android.support.v4.media.session.command.ARGUMENT_INDEX"));
                }
            } else if (str.equals("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM")) {
                if (o != null) {
                    ((n47) this.b).E((xz6) u6f.a(o.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"), xz6.CREATOR));
                }
            } else if (str.equals("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM_AT")) {
                ArrayList arrayList = b.h;
                if (arrayList != null && o != null) {
                    int i = o.getInt("android.support.v4.media.session.command.ARGUMENT_INDEX", -1);
                    if (i >= 0 && i < arrayList.size()) {
                        y47Var = (y47) arrayList.get(i);
                    } else {
                        y47Var = null;
                    }
                    if (y47Var != null) {
                        ((n47) this.b).E(y47Var.a);
                    }
                }
            } else {
                ((n47) this.b).e(str, o, resultReceiver);
            }
        } catch (BadParcelableException unused) {
            rtd.c("MediaSessionCompat", "Could not unparcel the extra data.");
        }
        b.d(null);
    }

    public static void d(o47 o47Var) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            return;
        }
        MediaSession mediaSession = o47Var.a;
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
        o47Var.e(new b67(str, -1, -1));
    }

    public static void e(q47 q47Var) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            return;
        }
        MediaSession mediaSession = q47Var.a;
        String str = null;
        if (i >= 24) {
            try {
                str = (String) mediaSession.getClass().getMethod("getCallingPackage", null).invoke(mediaSession, null);
            } catch (Exception e) {
                rtd.d("MediaSessionCompat", "Cannot execute MediaSession.getCallingPackage()", e);
            }
        }
        if (TextUtils.isEmpty(str)) {
            str = "android.media.session.MediaController";
        }
        q47Var.d(new a67(str, -1, -1));
    }

    public final o47 a() {
        o47 o47Var;
        synchronized (((n47) this.b).b) {
            o47Var = (o47) ((n47) this.b).d.get();
        }
        if (o47Var != null && ((n47) this.b) == o47Var.b()) {
            return o47Var;
        }
        return null;
    }

    public final q47 b() {
        q47 q47Var;
        synchronized (((n47) this.b).b) {
            q47Var = (q47) ((n47) this.b).d.get();
        }
        if (q47Var != null && ((n47) this.b) == q47Var.b()) {
            return q47Var;
        }
        return null;
    }

    @Override
    public final void onCommand(String str, Bundle bundle, ResultReceiver resultReceiver) {
        int i;
        IBinder asBinder;
        qrc qrcVar;
        switch (this.a) {
            case 0:
                c(str, bundle, resultReceiver);
                return;
            default:
                o47 a = a();
                if (a != null) {
                    b57.D(bundle);
                    d(a);
                    try {
                        if (str.equals("android.support.v4.media.session.command.GET_EXTRA_BINDER")) {
                            Bundle bundle2 = new Bundle();
                            MediaSessionCompat$Token mediaSessionCompat$Token = a.c;
                            lr5 a2 = mediaSessionCompat$Token.a();
                            if (a2 == null) {
                                asBinder = null;
                            } else {
                                asBinder = a2.asBinder();
                            }
                            bundle2.putBinder("android.support.v4.media.session.EXTRA_BINDER", asBinder);
                            synchronized (mediaSessionCompat$Token.a) {
                                qrcVar = mediaSessionCompat$Token.d;
                            }
                            if (qrcVar != null) {
                                Bundle bundle3 = new Bundle();
                                bundle3.putParcelable("a", new ParcelImpl(qrcVar));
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
                n47 n47Var = (n47) obj;
                q47 b2 = b();
                if (b2 != null) {
                    Bundle o = spc.o(bundle);
                    e(b2);
                    try {
                        if (str.equals("android.support.v4.media.session.action.PLAY_FROM_URI")) {
                            if (o != null) {
                                n47Var.v((Uri) o.getParcelable("android.support.v4.media.session.action.ARGUMENT_URI"), spc.o(o.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS")));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.PREPARE")) {
                            n47Var.w();
                        } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_MEDIA_ID")) {
                            if (o != null) {
                                n47Var.x(o.getString("android.support.v4.media.session.action.ARGUMENT_MEDIA_ID"), spc.o(o.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS")));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_SEARCH")) {
                            if (o != null) {
                                n47Var.A(o.getString("android.support.v4.media.session.action.ARGUMENT_QUERY"), spc.o(o.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS")));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_URI")) {
                            if (o != null) {
                                n47Var.D((Uri) o.getParcelable("android.support.v4.media.session.action.ARGUMENT_URI"), spc.o(o.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS")));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.SET_CAPTIONING_ENABLED")) {
                            if (o != null) {
                                o.getBoolean("android.support.v4.media.session.action.ARGUMENT_CAPTIONING_ENABLED");
                            }
                        } else if (str.equals("android.support.v4.media.session.action.SET_REPEAT_MODE")) {
                            if (o != null) {
                                n47Var.M(o.getInt("android.support.v4.media.session.action.ARGUMENT_REPEAT_MODE"));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.SET_SHUFFLE_MODE")) {
                            if (o != null) {
                                n47Var.P(o.getInt("android.support.v4.media.session.action.ARGUMENT_SHUFFLE_MODE"));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.SET_RATING")) {
                            if (o != null) {
                                spc.o(o.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                                n47Var.L((vd9) u6f.a(o.getParcelable("android.support.v4.media.session.action.ARGUMENT_RATING"), vd9.CREATOR));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.SET_PLAYBACK_SPEED")) {
                            if (o != null) {
                                n47Var.J(o.getFloat("android.support.v4.media.session.action.ARGUMENT_PLAYBACK_SPEED", 1.0f));
                            }
                        } else {
                            n47Var.g(str, o);
                        }
                    } catch (BadParcelableException unused) {
                        rtd.c("MediaSessionCompat", "Could not unparcel the data.");
                    }
                    b2.d(null);
                    return;
                }
                return;
            default:
                n47 n47Var2 = (n47) obj;
                o47 a = a();
                if (a != null) {
                    b57.D(bundle);
                    d(a);
                    try {
                        if (str.equals("android.support.v4.media.session.action.PLAY_FROM_URI")) {
                            Uri uri = (Uri) bundle.getParcelable("android.support.v4.media.session.action.ARGUMENT_URI");
                            b57.D(bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                        } else if (!str.equals("android.support.v4.media.session.action.PREPARE")) {
                            if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_MEDIA_ID")) {
                                String string = bundle.getString("android.support.v4.media.session.action.ARGUMENT_MEDIA_ID");
                                Bundle bundle2 = bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS");
                                b57.D(bundle2);
                                n47Var2.x(string, bundle2);
                            } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_SEARCH")) {
                                String string2 = bundle.getString("android.support.v4.media.session.action.ARGUMENT_QUERY");
                                Bundle bundle3 = bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS");
                                b57.D(bundle3);
                                n47Var2.A(string2, bundle3);
                            } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_URI")) {
                                Uri uri2 = (Uri) bundle.getParcelable("android.support.v4.media.session.action.ARGUMENT_URI");
                                b57.D(bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                            } else if (str.equals("android.support.v4.media.session.action.SET_CAPTIONING_ENABLED")) {
                                bundle.getBoolean("android.support.v4.media.session.action.ARGUMENT_CAPTIONING_ENABLED");
                            } else if (str.equals("android.support.v4.media.session.action.SET_REPEAT_MODE")) {
                                n47Var2.M(bundle.getInt("android.support.v4.media.session.action.ARGUMENT_REPEAT_MODE"));
                            } else if (str.equals("android.support.v4.media.session.action.SET_SHUFFLE_MODE")) {
                                n47Var2.P(bundle.getInt("android.support.v4.media.session.action.ARGUMENT_SHUFFLE_MODE"));
                            } else if (str.equals("android.support.v4.media.session.action.SET_RATING")) {
                                RatingCompat ratingCompat = (RatingCompat) bundle.getParcelable("android.support.v4.media.session.action.ARGUMENT_RATING");
                                b57.D(bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                            } else if (str.equals("android.support.v4.media.session.action.SET_PLAYBACK_SPEED")) {
                                bundle.getFloat("android.support.v4.media.session.action.ARGUMENT_PLAYBACK_SPEED", 1.0f);
                            } else {
                                n47Var2.f(str);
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
                q47 b = b();
                if (b != null) {
                    e(b);
                    ((n47) this.b).h();
                    b.d(null);
                    return;
                }
                return;
            default:
                o47 a = a();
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
                q47 b2 = b();
                if (b2 != null) {
                    e(b2);
                    boolean i = ((n47) obj).i(intent);
                    b2.d(null);
                    if (i || super.onMediaButtonEvent(intent)) {
                        return true;
                    }
                }
                return false;
            default:
                o47 a = a();
                if (a != null) {
                    d(a);
                    boolean i2 = ((n47) obj).i(intent);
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
                q47 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((n47) obj).k();
                    b2.d(null);
                    return;
                }
                return;
            default:
                o47 a = a();
                if (a != null) {
                    d(a);
                    ((n47) obj).k();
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
                q47 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((n47) obj).n();
                    b2.d(null);
                    return;
                }
                return;
            default:
                o47 a = a();
                if (a != null) {
                    d(a);
                    ((n47) obj).n();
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
                q47 b2 = b();
                if (b2 != null) {
                    Bundle o = spc.o(bundle);
                    e(b2);
                    ((n47) obj).q(str, o);
                    b2.d(null);
                    return;
                }
                return;
            default:
                o47 a = a();
                if (a != null) {
                    b57.D(bundle);
                    d(a);
                    ((n47) obj).q(str, bundle);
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
                q47 b2 = b();
                if (b2 != null) {
                    Bundle o = spc.o(bundle);
                    e(b2);
                    ((n47) obj).u(str, o);
                    b2.d(null);
                    return;
                }
                return;
            default:
                o47 a = a();
                if (a != null) {
                    b57.D(bundle);
                    d(a);
                    ((n47) obj).t(str);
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
                q47 b = b();
                if (b != null) {
                    Bundle o = spc.o(bundle);
                    e(b);
                    ((n47) this.b).v(uri, o);
                    b.d(null);
                    return;
                }
                return;
            default:
                o47 a = a();
                if (a != null) {
                    b57.D(bundle);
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
                q47 b = b();
                if (b != null) {
                    e(b);
                    ((n47) this.b).w();
                    b.d(null);
                    return;
                }
                return;
            default:
                o47 a = a();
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
                q47 b2 = b();
                if (b2 != null) {
                    Bundle o = spc.o(bundle);
                    e(b2);
                    ((n47) obj).x(str, o);
                    b2.d(null);
                    return;
                }
                return;
            default:
                o47 a = a();
                if (a != null) {
                    b57.D(bundle);
                    d(a);
                    ((n47) obj).x(str, bundle);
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
                q47 b2 = b();
                if (b2 != null) {
                    Bundle o = spc.o(bundle);
                    e(b2);
                    ((n47) obj).A(str, o);
                    b2.d(null);
                    return;
                }
                return;
            default:
                o47 a = a();
                if (a != null) {
                    b57.D(bundle);
                    d(a);
                    ((n47) obj).A(str, bundle);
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
                q47 b = b();
                if (b != null) {
                    Bundle o = spc.o(bundle);
                    e(b);
                    ((n47) this.b).D(uri, o);
                    b.d(null);
                    return;
                }
                return;
            default:
                o47 a = a();
                if (a != null) {
                    b57.D(bundle);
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
                q47 b = b();
                if (b != null) {
                    e(b);
                    ((n47) this.b).F();
                    b.d(null);
                    return;
                }
                return;
            default:
                o47 a = a();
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
                q47 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((n47) obj).G(j);
                    b2.d(null);
                    return;
                }
                return;
            default:
                o47 a = a();
                if (a != null) {
                    d(a);
                    ((n47) obj).G(j);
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
                q47 b = b();
                if (b != null) {
                    e(b);
                    ((n47) this.b).J(f);
                    b.d(null);
                    return;
                }
                return;
            default:
                o47 a = a();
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
        vd9 vd9Var;
        vd9 vd9Var2;
        RatingCompat ratingCompat;
        float f;
        float f2 = 0.0f;
        switch (this.a) {
            case 0:
                q47 b = b();
                if (b != null) {
                    e(b);
                    n47 n47Var = (n47) this.b;
                    if (rating != null) {
                        int ratingStyle = rating.getRatingStyle();
                        if (rating.isRated()) {
                            switch (ratingStyle) {
                                case 1:
                                    if (rating.hasHeart()) {
                                        f2 = 1.0f;
                                    }
                                    vd9Var = new vd9(1, f2);
                                    vd9Var.getClass();
                                    vd9Var.c = rating;
                                    break;
                                case 2:
                                    if (rating.isThumbUp()) {
                                        f2 = 1.0f;
                                    }
                                    vd9Var2 = new vd9(2, f2);
                                    vd9Var = vd9Var2;
                                    vd9Var.getClass();
                                    vd9Var.c = rating;
                                    break;
                                case 3:
                                case 4:
                                case 5:
                                    vd9Var = vd9.d(rating.getStarRating(), ratingStyle);
                                    vd9Var.getClass();
                                    vd9Var.c = rating;
                                    break;
                                case 6:
                                    vd9Var = vd9.c(rating.getPercentRating());
                                    vd9Var.getClass();
                                    vd9Var.c = rating;
                                    break;
                            }
                            n47Var.K(vd9Var);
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
                                vd9Var2 = new vd9(ratingStyle, -1.0f);
                                vd9Var = vd9Var2;
                                break;
                            default:
                                vd9Var = null;
                                break;
                        }
                        vd9Var.getClass();
                        vd9Var.c = rating;
                        n47Var.K(vd9Var);
                        b.d(null);
                        return;
                    }
                    vd9Var = null;
                    n47Var.K(vd9Var);
                    b.d(null);
                    return;
                }
                return;
            default:
                o47 a = a();
                if (a != null) {
                    d(a);
                    if (rating != null) {
                        int b2 = ud9.b(rating);
                        if (ud9.e(rating)) {
                            switch (b2) {
                                case 1:
                                    if (ud9.d(rating)) {
                                        f2 = 1.0f;
                                    }
                                    ratingCompat = new RatingCompat(1, f2);
                                    ratingCompat.getClass();
                                    break;
                                case 2:
                                    if (ud9.f(rating)) {
                                        f2 = 1.0f;
                                    }
                                    ratingCompat = new RatingCompat(2, f2);
                                    ratingCompat.getClass();
                                    break;
                                case 3:
                                case 4:
                                case 5:
                                    float c = ud9.c(rating);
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
                                    float a2 = ud9.a(rating);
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
                q47 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((n47) obj).S();
                    b2.d(null);
                    return;
                }
                return;
            default:
                o47 a = a();
                if (a != null) {
                    d(a);
                    ((n47) obj).S();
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
                q47 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((n47) obj).V();
                    b2.d(null);
                    return;
                }
                return;
            default:
                o47 a = a();
                if (a != null) {
                    d(a);
                    ((n47) obj).V();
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
                q47 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((n47) obj).Y(j);
                    b2.d(null);
                    return;
                }
                return;
            default:
                o47 a = a();
                if (a != null) {
                    d(a);
                    ((n47) obj).Y(j);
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
                q47 b = b();
                if (b != null) {
                    e(b);
                    ((n47) this.b).b0();
                    b.d(null);
                    return;
                }
                return;
            default:
                o47 a = a();
                if (a != null) {
                    d(a);
                    a.e(null);
                    return;
                }
                return;
        }
    }
}
