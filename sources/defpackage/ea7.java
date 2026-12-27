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
public final class ea7 extends MediaSession.Callback {
    public final byte a;
    public final Object b;

    public ea7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void c(String str, Bundle bundle, ResultReceiver resultReceiver) {
        qa7 qa7Var;
        IBinder asBinder;
        eje ejeVar;
        ia7 b = b();
        if (b == null) {
            return;
        }
        Bundle p = ghe.p(bundle);
        e(b);
        try {
            if (str.equals("android.support.v4.media.session.command.GET_EXTRA_BINDER")) {
                if (resultReceiver != null) {
                    Bundle bundle2 = new Bundle();
                    ra7 ra7Var = b.c;
                    pw5 a = ra7Var.a();
                    if (a == null) {
                        asBinder = null;
                    } else {
                        asBinder = a.asBinder();
                    }
                    bundle2.putBinder("android.support.v4.media.session.EXTRA_BINDER", asBinder);
                    synchronized (ra7Var.a) {
                        ejeVar = ra7Var.d;
                    }
                    if (ejeVar != null) {
                        Bundle bundle3 = new Bundle();
                        bundle3.putParcelable("a", new ParcelImpl(ejeVar));
                        bundle2.putParcelable("android.support.v4.media.session.SESSION_TOKEN2", bundle3);
                    }
                    resultReceiver.send(0, bundle2);
                }
            } else if (str.equals("android.support.v4.media.session.command.ADD_QUEUE_ITEM")) {
                if (p != null) {
                    ((fa7) this.b).c((t57) xzg.a(p.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"), t57.CREATOR));
                }
            } else if (str.equals("android.support.v4.media.session.command.ADD_QUEUE_ITEM_AT")) {
                if (p != null) {
                    ((fa7) this.b).d((t57) xzg.a(p.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"), t57.CREATOR), p.getInt("android.support.v4.media.session.command.ARGUMENT_INDEX"));
                }
            } else if (str.equals("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM")) {
                if (p != null) {
                    ((fa7) this.b).E((t57) xzg.a(p.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"), t57.CREATOR));
                }
            } else if (str.equals("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM_AT")) {
                ArrayList arrayList = b.h;
                if (arrayList != null && p != null) {
                    int i = p.getInt("android.support.v4.media.session.command.ARGUMENT_INDEX", -1);
                    if (i >= 0 && i < arrayList.size()) {
                        qa7Var = (qa7) arrayList.get(i);
                    } else {
                        qa7Var = null;
                    }
                    if (qa7Var != null) {
                        ((fa7) this.b).E(qa7Var.a);
                    }
                }
            } else {
                ((fa7) this.b).e(str, p, resultReceiver);
            }
        } catch (BadParcelableException unused) {
            rmf.d("MediaSessionCompat", "Could not unparcel the extra data.");
        }
        b.d(null);
    }

    public static void d(ga7 ga7Var) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            return;
        }
        MediaSession mediaSession = ga7Var.a;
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
        ga7Var.e(new ub7(str, -1, -1));
    }

    public static void e(ia7 ia7Var) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            return;
        }
        MediaSession mediaSession = ia7Var.a;
        String str = null;
        if (i >= 24) {
            try {
                str = (String) mediaSession.getClass().getMethod("getCallingPackage", null).invoke(mediaSession, null);
            } catch (Exception e) {
                rmf.e("MediaSessionCompat", "Cannot execute MediaSession.getCallingPackage()", e);
            }
        }
        if (TextUtils.isEmpty(str)) {
            str = "android.media.session.MediaController";
        }
        ia7Var.d(new tb7(str, -1, -1));
    }

    public final ga7 a() {
        ga7 ga7Var;
        synchronized (((fa7) this.b).b) {
            ga7Var = (ga7) ((fa7) this.b).d.get();
        }
        if (ga7Var != null && ((fa7) this.b) == ga7Var.b()) {
            return ga7Var;
        }
        return null;
    }

    public final ia7 b() {
        ia7 ia7Var;
        synchronized (((fa7) this.b).b) {
            ia7Var = (ia7) ((fa7) this.b).d.get();
        }
        if (ia7Var != null && ((fa7) this.b) == ia7Var.b()) {
            return ia7Var;
        }
        return null;
    }

    @Override
    public final void onCommand(String str, Bundle bundle, ResultReceiver resultReceiver) {
        int i;
        IBinder asBinder;
        eje ejeVar;
        switch (this.a) {
            case 0:
                c(str, bundle, resultReceiver);
                return;
            default:
                ga7 a = a();
                if (a != null) {
                    ta7.B(bundle);
                    d(a);
                    try {
                        if (str.equals("android.support.v4.media.session.command.GET_EXTRA_BINDER")) {
                            Bundle bundle2 = new Bundle();
                            MediaSessionCompat$Token mediaSessionCompat$Token = a.c;
                            qw5 a2 = mediaSessionCompat$Token.a();
                            if (a2 == null) {
                                asBinder = null;
                            } else {
                                asBinder = a2.asBinder();
                            }
                            bundle2.putBinder("android.support.v4.media.session.EXTRA_BINDER", asBinder);
                            synchronized (mediaSessionCompat$Token.a) {
                                ejeVar = mediaSessionCompat$Token.d;
                            }
                            if (ejeVar != null) {
                                Bundle bundle3 = new Bundle();
                                bundle3.putParcelable("a", new ParcelImpl(ejeVar));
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
                fa7 fa7Var = (fa7) obj;
                ia7 b2 = b();
                if (b2 != null) {
                    Bundle p = ghe.p(bundle);
                    e(b2);
                    try {
                        if (str.equals("android.support.v4.media.session.action.PLAY_FROM_URI")) {
                            if (p != null) {
                                fa7Var.v((Uri) p.getParcelable("android.support.v4.media.session.action.ARGUMENT_URI"), ghe.p(p.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS")));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.PREPARE")) {
                            fa7Var.w();
                        } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_MEDIA_ID")) {
                            if (p != null) {
                                fa7Var.x(p.getString("android.support.v4.media.session.action.ARGUMENT_MEDIA_ID"), ghe.p(p.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS")));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_SEARCH")) {
                            if (p != null) {
                                fa7Var.A(p.getString("android.support.v4.media.session.action.ARGUMENT_QUERY"), ghe.p(p.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS")));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_URI")) {
                            if (p != null) {
                                fa7Var.D((Uri) p.getParcelable("android.support.v4.media.session.action.ARGUMENT_URI"), ghe.p(p.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS")));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.SET_CAPTIONING_ENABLED")) {
                            if (p != null) {
                                p.getBoolean("android.support.v4.media.session.action.ARGUMENT_CAPTIONING_ENABLED");
                            }
                        } else if (str.equals("android.support.v4.media.session.action.SET_REPEAT_MODE")) {
                            if (p != null) {
                                fa7Var.M(p.getInt("android.support.v4.media.session.action.ARGUMENT_REPEAT_MODE"));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.SET_SHUFFLE_MODE")) {
                            if (p != null) {
                                fa7Var.P(p.getInt("android.support.v4.media.session.action.ARGUMENT_SHUFFLE_MODE"));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.SET_RATING")) {
                            if (p != null) {
                                ghe.p(p.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                                fa7Var.L((kk9) xzg.a(p.getParcelable("android.support.v4.media.session.action.ARGUMENT_RATING"), kk9.CREATOR));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.SET_PLAYBACK_SPEED")) {
                            if (p != null) {
                                fa7Var.J(p.getFloat("android.support.v4.media.session.action.ARGUMENT_PLAYBACK_SPEED", 1.0f));
                            }
                        } else {
                            fa7Var.g(str, p);
                        }
                    } catch (BadParcelableException unused) {
                        rmf.d("MediaSessionCompat", "Could not unparcel the data.");
                    }
                    b2.d(null);
                    return;
                }
                return;
            default:
                fa7 fa7Var2 = (fa7) obj;
                ga7 a = a();
                if (a != null) {
                    ta7.B(bundle);
                    d(a);
                    try {
                        if (str.equals("android.support.v4.media.session.action.PLAY_FROM_URI")) {
                            Uri uri = (Uri) bundle.getParcelable("android.support.v4.media.session.action.ARGUMENT_URI");
                            ta7.B(bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                        } else if (!str.equals("android.support.v4.media.session.action.PREPARE")) {
                            if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_MEDIA_ID")) {
                                String string = bundle.getString("android.support.v4.media.session.action.ARGUMENT_MEDIA_ID");
                                Bundle bundle2 = bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS");
                                ta7.B(bundle2);
                                fa7Var2.x(string, bundle2);
                            } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_SEARCH")) {
                                String string2 = bundle.getString("android.support.v4.media.session.action.ARGUMENT_QUERY");
                                Bundle bundle3 = bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS");
                                ta7.B(bundle3);
                                fa7Var2.A(string2, bundle3);
                            } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_URI")) {
                                Uri uri2 = (Uri) bundle.getParcelable("android.support.v4.media.session.action.ARGUMENT_URI");
                                ta7.B(bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                            } else if (str.equals("android.support.v4.media.session.action.SET_CAPTIONING_ENABLED")) {
                                bundle.getBoolean("android.support.v4.media.session.action.ARGUMENT_CAPTIONING_ENABLED");
                            } else if (str.equals("android.support.v4.media.session.action.SET_REPEAT_MODE")) {
                                fa7Var2.M(bundle.getInt("android.support.v4.media.session.action.ARGUMENT_REPEAT_MODE"));
                            } else if (str.equals("android.support.v4.media.session.action.SET_SHUFFLE_MODE")) {
                                fa7Var2.P(bundle.getInt("android.support.v4.media.session.action.ARGUMENT_SHUFFLE_MODE"));
                            } else if (str.equals("android.support.v4.media.session.action.SET_RATING")) {
                                RatingCompat ratingCompat = (RatingCompat) bundle.getParcelable("android.support.v4.media.session.action.ARGUMENT_RATING");
                                ta7.B(bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                            } else if (str.equals("android.support.v4.media.session.action.SET_PLAYBACK_SPEED")) {
                                bundle.getFloat("android.support.v4.media.session.action.ARGUMENT_PLAYBACK_SPEED", 1.0f);
                            } else {
                                fa7Var2.f(str);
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
                ia7 b = b();
                if (b != null) {
                    e(b);
                    ((fa7) this.b).h();
                    b.d(null);
                    return;
                }
                return;
            default:
                ga7 a = a();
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
                ia7 b2 = b();
                if (b2 != null) {
                    e(b2);
                    boolean i = ((fa7) obj).i(intent);
                    b2.d(null);
                    if (i || super.onMediaButtonEvent(intent)) {
                        return true;
                    }
                }
                return false;
            default:
                ga7 a = a();
                if (a != null) {
                    d(a);
                    boolean i2 = ((fa7) obj).i(intent);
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
                ia7 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((fa7) obj).k();
                    b2.d(null);
                    return;
                }
                return;
            default:
                ga7 a = a();
                if (a != null) {
                    d(a);
                    ((fa7) obj).k();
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
                ia7 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((fa7) obj).n();
                    b2.d(null);
                    return;
                }
                return;
            default:
                ga7 a = a();
                if (a != null) {
                    d(a);
                    ((fa7) obj).n();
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
                ia7 b2 = b();
                if (b2 != null) {
                    Bundle p = ghe.p(bundle);
                    e(b2);
                    ((fa7) obj).q(str, p);
                    b2.d(null);
                    return;
                }
                return;
            default:
                ga7 a = a();
                if (a != null) {
                    ta7.B(bundle);
                    d(a);
                    ((fa7) obj).q(str, bundle);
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
                ia7 b2 = b();
                if (b2 != null) {
                    Bundle p = ghe.p(bundle);
                    e(b2);
                    ((fa7) obj).u(str, p);
                    b2.d(null);
                    return;
                }
                return;
            default:
                ga7 a = a();
                if (a != null) {
                    ta7.B(bundle);
                    d(a);
                    ((fa7) obj).t(str);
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
                ia7 b = b();
                if (b != null) {
                    Bundle p = ghe.p(bundle);
                    e(b);
                    ((fa7) this.b).v(uri, p);
                    b.d(null);
                    return;
                }
                return;
            default:
                ga7 a = a();
                if (a != null) {
                    ta7.B(bundle);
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
                ia7 b = b();
                if (b != null) {
                    e(b);
                    ((fa7) this.b).w();
                    b.d(null);
                    return;
                }
                return;
            default:
                ga7 a = a();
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
                ia7 b2 = b();
                if (b2 != null) {
                    Bundle p = ghe.p(bundle);
                    e(b2);
                    ((fa7) obj).x(str, p);
                    b2.d(null);
                    return;
                }
                return;
            default:
                ga7 a = a();
                if (a != null) {
                    ta7.B(bundle);
                    d(a);
                    ((fa7) obj).x(str, bundle);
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
                ia7 b2 = b();
                if (b2 != null) {
                    Bundle p = ghe.p(bundle);
                    e(b2);
                    ((fa7) obj).A(str, p);
                    b2.d(null);
                    return;
                }
                return;
            default:
                ga7 a = a();
                if (a != null) {
                    ta7.B(bundle);
                    d(a);
                    ((fa7) obj).A(str, bundle);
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
                ia7 b = b();
                if (b != null) {
                    Bundle p = ghe.p(bundle);
                    e(b);
                    ((fa7) this.b).D(uri, p);
                    b.d(null);
                    return;
                }
                return;
            default:
                ga7 a = a();
                if (a != null) {
                    ta7.B(bundle);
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
                ia7 b = b();
                if (b != null) {
                    e(b);
                    ((fa7) this.b).F();
                    b.d(null);
                    return;
                }
                return;
            default:
                ga7 a = a();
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
                ia7 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((fa7) obj).G(j);
                    b2.d(null);
                    return;
                }
                return;
            default:
                ga7 a = a();
                if (a != null) {
                    d(a);
                    ((fa7) obj).G(j);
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
                ia7 b = b();
                if (b != null) {
                    e(b);
                    ((fa7) this.b).J(f);
                    b.d(null);
                    return;
                }
                return;
            default:
                ga7 a = a();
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
        kk9 kk9Var;
        kk9 kk9Var2;
        RatingCompat ratingCompat;
        float f;
        float f2 = 0.0f;
        switch (this.a) {
            case 0:
                ia7 b = b();
                if (b != null) {
                    e(b);
                    fa7 fa7Var = (fa7) this.b;
                    if (rating != null) {
                        int ratingStyle = rating.getRatingStyle();
                        if (rating.isRated()) {
                            switch (ratingStyle) {
                                case 1:
                                    if (rating.hasHeart()) {
                                        f2 = 1.0f;
                                    }
                                    kk9Var = new kk9(1, f2);
                                    kk9Var.getClass();
                                    kk9Var.c = rating;
                                    break;
                                case 2:
                                    if (rating.isThumbUp()) {
                                        f2 = 1.0f;
                                    }
                                    kk9Var2 = new kk9(2, f2);
                                    kk9Var = kk9Var2;
                                    kk9Var.getClass();
                                    kk9Var.c = rating;
                                    break;
                                case 3:
                                case 4:
                                case 5:
                                    kk9Var = kk9.d(rating.getStarRating(), ratingStyle);
                                    kk9Var.getClass();
                                    kk9Var.c = rating;
                                    break;
                                case 6:
                                    kk9Var = kk9.c(rating.getPercentRating());
                                    kk9Var.getClass();
                                    kk9Var.c = rating;
                                    break;
                            }
                            fa7Var.K(kk9Var);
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
                                kk9Var2 = new kk9(ratingStyle, -1.0f);
                                kk9Var = kk9Var2;
                                break;
                            default:
                                kk9Var = null;
                                break;
                        }
                        kk9Var.getClass();
                        kk9Var.c = rating;
                        fa7Var.K(kk9Var);
                        b.d(null);
                        return;
                    }
                    kk9Var = null;
                    fa7Var.K(kk9Var);
                    b.d(null);
                    return;
                }
                return;
            default:
                ga7 a = a();
                if (a != null) {
                    d(a);
                    if (rating != null) {
                        int b2 = jk9.b(rating);
                        if (jk9.e(rating)) {
                            switch (b2) {
                                case 1:
                                    if (jk9.d(rating)) {
                                        f2 = 1.0f;
                                    }
                                    ratingCompat = new RatingCompat(1, f2);
                                    ratingCompat.getClass();
                                    break;
                                case 2:
                                    if (jk9.f(rating)) {
                                        f2 = 1.0f;
                                    }
                                    ratingCompat = new RatingCompat(2, f2);
                                    ratingCompat.getClass();
                                    break;
                                case 3:
                                case 4:
                                case 5:
                                    float c = jk9.c(rating);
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
                                    float a2 = jk9.a(rating);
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
                ia7 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((fa7) obj).S();
                    b2.d(null);
                    return;
                }
                return;
            default:
                ga7 a = a();
                if (a != null) {
                    d(a);
                    ((fa7) obj).S();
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
                ia7 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((fa7) obj).V();
                    b2.d(null);
                    return;
                }
                return;
            default:
                ga7 a = a();
                if (a != null) {
                    d(a);
                    ((fa7) obj).V();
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
                ia7 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((fa7) obj).Y(j);
                    b2.d(null);
                    return;
                }
                return;
            default:
                ga7 a = a();
                if (a != null) {
                    d(a);
                    ((fa7) obj).Y(j);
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
                ia7 b = b();
                if (b != null) {
                    e(b);
                    ((fa7) this.b).b0();
                    b.d(null);
                    return;
                }
                return;
            default:
                ga7 a = a();
                if (a != null) {
                    d(a);
                    a.e(null);
                    return;
                }
                return;
        }
    }
}
