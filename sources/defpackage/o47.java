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
public final class o47 extends MediaSession.Callback {
    public final byte a;
    public final Object b;

    public o47(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void c(String str, Bundle bundle, ResultReceiver resultReceiver) {
        a57 a57Var;
        IBinder asBinder;
        idf idfVar;
        s47 b = b();
        if (b == null) {
            return;
        }
        Bundle p = lbf.p(bundle);
        e(b);
        try {
            if (str.equals("android.support.v4.media.session.command.GET_EXTRA_BINDER")) {
                if (resultReceiver != null) {
                    Bundle bundle2 = new Bundle();
                    b57 b57Var = b.c;
                    cr5 a = b57Var.a();
                    if (a == null) {
                        asBinder = null;
                    } else {
                        asBinder = a.asBinder();
                    }
                    bundle2.putBinder("android.support.v4.media.session.EXTRA_BINDER", asBinder);
                    synchronized (b57Var.a) {
                        idfVar = b57Var.d;
                    }
                    if (idfVar != null) {
                        Bundle bundle3 = new Bundle();
                        bundle3.putParcelable("a", new ParcelImpl(idfVar));
                        bundle2.putParcelable("android.support.v4.media.session.SESSION_TOKEN2", bundle3);
                    }
                    resultReceiver.send(0, bundle2);
                }
            } else if (str.equals("android.support.v4.media.session.command.ADD_QUEUE_ITEM")) {
                if (p != null) {
                    ((p47) this.b).c((c07) iuh.a(p.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"), c07.CREATOR));
                }
            } else if (str.equals("android.support.v4.media.session.command.ADD_QUEUE_ITEM_AT")) {
                if (p != null) {
                    ((p47) this.b).d((c07) iuh.a(p.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"), c07.CREATOR), p.getInt("android.support.v4.media.session.command.ARGUMENT_INDEX"));
                }
            } else if (str.equals("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM")) {
                if (p != null) {
                    ((p47) this.b).E((c07) iuh.a(p.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"), c07.CREATOR));
                }
            } else if (str.equals("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM_AT")) {
                ArrayList arrayList = b.h;
                if (arrayList != null && p != null) {
                    int i = p.getInt("android.support.v4.media.session.command.ARGUMENT_INDEX", -1);
                    if (i >= 0 && i < arrayList.size()) {
                        a57Var = (a57) arrayList.get(i);
                    } else {
                        a57Var = null;
                    }
                    if (a57Var != null) {
                        ((p47) this.b).E(a57Var.a);
                    }
                }
            } else {
                ((p47) this.b).e(str, p, resultReceiver);
            }
        } catch (BadParcelableException unused) {
            tgg.d("MediaSessionCompat", "Could not unparcel the extra data.");
        }
        b.d(null);
    }

    public static void d(q47 q47Var) {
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
                Log.e("MediaSessionCompat", "Cannot execute MediaSession.getCallingPackage()", e);
            }
        }
        if (TextUtils.isEmpty(str)) {
            str = "android.media.session.MediaController";
        }
        q47Var.e(new f67(str, -1, -1));
    }

    public static void e(s47 s47Var) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            return;
        }
        MediaSession mediaSession = s47Var.a;
        String str = null;
        if (i >= 24) {
            try {
                str = (String) mediaSession.getClass().getMethod("getCallingPackage", null).invoke(mediaSession, null);
            } catch (Exception e) {
                tgg.e("MediaSessionCompat", "Cannot execute MediaSession.getCallingPackage()", e);
            }
        }
        if (TextUtils.isEmpty(str)) {
            str = "android.media.session.MediaController";
        }
        s47Var.d(new e67(str, -1, -1));
    }

    public final q47 a() {
        q47 q47Var;
        synchronized (((p47) this.b).b) {
            q47Var = (q47) ((p47) this.b).d.get();
        }
        if (q47Var != null && ((p47) this.b) == q47Var.b()) {
            return q47Var;
        }
        return null;
    }

    public final s47 b() {
        s47 s47Var;
        synchronized (((p47) this.b).b) {
            s47Var = (s47) ((p47) this.b).d.get();
        }
        if (s47Var != null && ((p47) this.b) == s47Var.b()) {
            return s47Var;
        }
        return null;
    }

    @Override
    public final void onCommand(String str, Bundle bundle, ResultReceiver resultReceiver) {
        int i;
        IBinder asBinder;
        idf idfVar;
        switch (this.a) {
            case 0:
                c(str, bundle, resultReceiver);
                return;
            default:
                q47 a = a();
                if (a != null) {
                    d57.D(bundle);
                    d(a);
                    try {
                        if (str.equals("android.support.v4.media.session.command.GET_EXTRA_BINDER")) {
                            Bundle bundle2 = new Bundle();
                            MediaSessionCompat$Token mediaSessionCompat$Token = a.c;
                            dr5 a2 = mediaSessionCompat$Token.a();
                            if (a2 == null) {
                                asBinder = null;
                            } else {
                                asBinder = a2.asBinder();
                            }
                            bundle2.putBinder("android.support.v4.media.session.EXTRA_BINDER", asBinder);
                            synchronized (mediaSessionCompat$Token.a) {
                                idfVar = mediaSessionCompat$Token.d;
                            }
                            if (idfVar != null) {
                                Bundle bundle3 = new Bundle();
                                bundle3.putParcelable("a", new ParcelImpl(idfVar));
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
                p47 p47Var = (p47) obj;
                s47 b2 = b();
                if (b2 != null) {
                    Bundle p = lbf.p(bundle);
                    e(b2);
                    try {
                        if (str.equals("android.support.v4.media.session.action.PLAY_FROM_URI")) {
                            if (p != null) {
                                p47Var.v((Uri) p.getParcelable("android.support.v4.media.session.action.ARGUMENT_URI"), lbf.p(p.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS")));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.PREPARE")) {
                            p47Var.w();
                        } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_MEDIA_ID")) {
                            if (p != null) {
                                p47Var.x(p.getString("android.support.v4.media.session.action.ARGUMENT_MEDIA_ID"), lbf.p(p.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS")));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_SEARCH")) {
                            if (p != null) {
                                p47Var.A(p.getString("android.support.v4.media.session.action.ARGUMENT_QUERY"), lbf.p(p.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS")));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_URI")) {
                            if (p != null) {
                                p47Var.D((Uri) p.getParcelable("android.support.v4.media.session.action.ARGUMENT_URI"), lbf.p(p.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS")));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.SET_CAPTIONING_ENABLED")) {
                            if (p != null) {
                                p.getBoolean("android.support.v4.media.session.action.ARGUMENT_CAPTIONING_ENABLED");
                            }
                        } else if (str.equals("android.support.v4.media.session.action.SET_REPEAT_MODE")) {
                            if (p != null) {
                                p47Var.M(p.getInt("android.support.v4.media.session.action.ARGUMENT_REPEAT_MODE"));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.SET_SHUFFLE_MODE")) {
                            if (p != null) {
                                p47Var.P(p.getInt("android.support.v4.media.session.action.ARGUMENT_SHUFFLE_MODE"));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.SET_RATING")) {
                            if (p != null) {
                                lbf.p(p.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                                p47Var.L((cd9) iuh.a(p.getParcelable("android.support.v4.media.session.action.ARGUMENT_RATING"), cd9.CREATOR));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.SET_PLAYBACK_SPEED")) {
                            if (p != null) {
                                p47Var.J(p.getFloat("android.support.v4.media.session.action.ARGUMENT_PLAYBACK_SPEED", 1.0f));
                            }
                        } else {
                            p47Var.g(str, p);
                        }
                    } catch (BadParcelableException unused) {
                        tgg.d("MediaSessionCompat", "Could not unparcel the data.");
                    }
                    b2.d(null);
                    return;
                }
                return;
            default:
                p47 p47Var2 = (p47) obj;
                q47 a = a();
                if (a != null) {
                    d57.D(bundle);
                    d(a);
                    try {
                        if (str.equals("android.support.v4.media.session.action.PLAY_FROM_URI")) {
                            Uri uri = (Uri) bundle.getParcelable("android.support.v4.media.session.action.ARGUMENT_URI");
                            d57.D(bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                        } else if (!str.equals("android.support.v4.media.session.action.PREPARE")) {
                            if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_MEDIA_ID")) {
                                String string = bundle.getString("android.support.v4.media.session.action.ARGUMENT_MEDIA_ID");
                                Bundle bundle2 = bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS");
                                d57.D(bundle2);
                                p47Var2.x(string, bundle2);
                            } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_SEARCH")) {
                                String string2 = bundle.getString("android.support.v4.media.session.action.ARGUMENT_QUERY");
                                Bundle bundle3 = bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS");
                                d57.D(bundle3);
                                p47Var2.A(string2, bundle3);
                            } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_URI")) {
                                Uri uri2 = (Uri) bundle.getParcelable("android.support.v4.media.session.action.ARGUMENT_URI");
                                d57.D(bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                            } else if (str.equals("android.support.v4.media.session.action.SET_CAPTIONING_ENABLED")) {
                                bundle.getBoolean("android.support.v4.media.session.action.ARGUMENT_CAPTIONING_ENABLED");
                            } else if (str.equals("android.support.v4.media.session.action.SET_REPEAT_MODE")) {
                                p47Var2.M(bundle.getInt("android.support.v4.media.session.action.ARGUMENT_REPEAT_MODE"));
                            } else if (str.equals("android.support.v4.media.session.action.SET_SHUFFLE_MODE")) {
                                p47Var2.P(bundle.getInt("android.support.v4.media.session.action.ARGUMENT_SHUFFLE_MODE"));
                            } else if (str.equals("android.support.v4.media.session.action.SET_RATING")) {
                                RatingCompat ratingCompat = (RatingCompat) bundle.getParcelable("android.support.v4.media.session.action.ARGUMENT_RATING");
                                d57.D(bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                            } else if (str.equals("android.support.v4.media.session.action.SET_PLAYBACK_SPEED")) {
                                bundle.getFloat("android.support.v4.media.session.action.ARGUMENT_PLAYBACK_SPEED", 1.0f);
                            } else {
                                p47Var2.f(str);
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
                s47 b = b();
                if (b != null) {
                    e(b);
                    ((p47) this.b).h();
                    b.d(null);
                    return;
                }
                return;
            default:
                q47 a = a();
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
                s47 b2 = b();
                if (b2 != null) {
                    e(b2);
                    boolean i = ((p47) obj).i(intent);
                    b2.d(null);
                    if (i || super.onMediaButtonEvent(intent)) {
                        return true;
                    }
                }
                return false;
            default:
                q47 a = a();
                if (a != null) {
                    d(a);
                    boolean i2 = ((p47) obj).i(intent);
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
                s47 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((p47) obj).k();
                    b2.d(null);
                    return;
                }
                return;
            default:
                q47 a = a();
                if (a != null) {
                    d(a);
                    ((p47) obj).k();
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
                s47 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((p47) obj).n();
                    b2.d(null);
                    return;
                }
                return;
            default:
                q47 a = a();
                if (a != null) {
                    d(a);
                    ((p47) obj).n();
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
                s47 b2 = b();
                if (b2 != null) {
                    Bundle p = lbf.p(bundle);
                    e(b2);
                    ((p47) obj).q(str, p);
                    b2.d(null);
                    return;
                }
                return;
            default:
                q47 a = a();
                if (a != null) {
                    d57.D(bundle);
                    d(a);
                    ((p47) obj).q(str, bundle);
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
                s47 b2 = b();
                if (b2 != null) {
                    Bundle p = lbf.p(bundle);
                    e(b2);
                    ((p47) obj).u(str, p);
                    b2.d(null);
                    return;
                }
                return;
            default:
                q47 a = a();
                if (a != null) {
                    d57.D(bundle);
                    d(a);
                    ((p47) obj).t(str);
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
                s47 b = b();
                if (b != null) {
                    Bundle p = lbf.p(bundle);
                    e(b);
                    ((p47) this.b).v(uri, p);
                    b.d(null);
                    return;
                }
                return;
            default:
                q47 a = a();
                if (a != null) {
                    d57.D(bundle);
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
                s47 b = b();
                if (b != null) {
                    e(b);
                    ((p47) this.b).w();
                    b.d(null);
                    return;
                }
                return;
            default:
                q47 a = a();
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
                s47 b2 = b();
                if (b2 != null) {
                    Bundle p = lbf.p(bundle);
                    e(b2);
                    ((p47) obj).x(str, p);
                    b2.d(null);
                    return;
                }
                return;
            default:
                q47 a = a();
                if (a != null) {
                    d57.D(bundle);
                    d(a);
                    ((p47) obj).x(str, bundle);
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
                s47 b2 = b();
                if (b2 != null) {
                    Bundle p = lbf.p(bundle);
                    e(b2);
                    ((p47) obj).A(str, p);
                    b2.d(null);
                    return;
                }
                return;
            default:
                q47 a = a();
                if (a != null) {
                    d57.D(bundle);
                    d(a);
                    ((p47) obj).A(str, bundle);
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
                s47 b = b();
                if (b != null) {
                    Bundle p = lbf.p(bundle);
                    e(b);
                    ((p47) this.b).D(uri, p);
                    b.d(null);
                    return;
                }
                return;
            default:
                q47 a = a();
                if (a != null) {
                    d57.D(bundle);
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
                s47 b = b();
                if (b != null) {
                    e(b);
                    ((p47) this.b).F();
                    b.d(null);
                    return;
                }
                return;
            default:
                q47 a = a();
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
                s47 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((p47) obj).G(j);
                    b2.d(null);
                    return;
                }
                return;
            default:
                q47 a = a();
                if (a != null) {
                    d(a);
                    ((p47) obj).G(j);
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
                s47 b = b();
                if (b != null) {
                    e(b);
                    ((p47) this.b).J(f);
                    b.d(null);
                    return;
                }
                return;
            default:
                q47 a = a();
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
        cd9 cd9Var;
        cd9 cd9Var2;
        RatingCompat ratingCompat;
        float f;
        float f2 = 0.0f;
        switch (this.a) {
            case 0:
                s47 b = b();
                if (b != null) {
                    e(b);
                    p47 p47Var = (p47) this.b;
                    if (rating != null) {
                        int ratingStyle = rating.getRatingStyle();
                        if (rating.isRated()) {
                            switch (ratingStyle) {
                                case 1:
                                    if (rating.hasHeart()) {
                                        f2 = 1.0f;
                                    }
                                    cd9Var = new cd9(1, f2);
                                    cd9Var.getClass();
                                    cd9Var.c = rating;
                                    break;
                                case 2:
                                    if (rating.isThumbUp()) {
                                        f2 = 1.0f;
                                    }
                                    cd9Var2 = new cd9(2, f2);
                                    cd9Var = cd9Var2;
                                    cd9Var.getClass();
                                    cd9Var.c = rating;
                                    break;
                                case 3:
                                case 4:
                                case 5:
                                    cd9Var = cd9.d(rating.getStarRating(), ratingStyle);
                                    cd9Var.getClass();
                                    cd9Var.c = rating;
                                    break;
                                case 6:
                                    cd9Var = cd9.c(rating.getPercentRating());
                                    cd9Var.getClass();
                                    cd9Var.c = rating;
                                    break;
                            }
                            p47Var.K(cd9Var);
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
                                cd9Var2 = new cd9(ratingStyle, -1.0f);
                                cd9Var = cd9Var2;
                                break;
                            default:
                                cd9Var = null;
                                break;
                        }
                        cd9Var.getClass();
                        cd9Var.c = rating;
                        p47Var.K(cd9Var);
                        b.d(null);
                        return;
                    }
                    cd9Var = null;
                    p47Var.K(cd9Var);
                    b.d(null);
                    return;
                }
                return;
            default:
                q47 a = a();
                if (a != null) {
                    d(a);
                    if (rating != null) {
                        int b2 = bd9.b(rating);
                        if (bd9.e(rating)) {
                            switch (b2) {
                                case 1:
                                    if (bd9.d(rating)) {
                                        f2 = 1.0f;
                                    }
                                    ratingCompat = new RatingCompat(1, f2);
                                    ratingCompat.getClass();
                                    break;
                                case 2:
                                    if (bd9.f(rating)) {
                                        f2 = 1.0f;
                                    }
                                    ratingCompat = new RatingCompat(2, f2);
                                    ratingCompat.getClass();
                                    break;
                                case 3:
                                case 4:
                                case 5:
                                    float c = bd9.c(rating);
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
                                    float a2 = bd9.a(rating);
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
                s47 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((p47) obj).S();
                    b2.d(null);
                    return;
                }
                return;
            default:
                q47 a = a();
                if (a != null) {
                    d(a);
                    ((p47) obj).S();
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
                s47 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((p47) obj).V();
                    b2.d(null);
                    return;
                }
                return;
            default:
                q47 a = a();
                if (a != null) {
                    d(a);
                    ((p47) obj).V();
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
                s47 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((p47) obj).Y(j);
                    b2.d(null);
                    return;
                }
                return;
            default:
                q47 a = a();
                if (a != null) {
                    d(a);
                    ((p47) obj).Y(j);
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
                s47 b = b();
                if (b != null) {
                    e(b);
                    ((p47) this.b).b0();
                    b.d(null);
                    return;
                }
                return;
            default:
                q47 a = a();
                if (a != null) {
                    d(a);
                    a.e(null);
                    return;
                }
                return;
        }
    }
}
