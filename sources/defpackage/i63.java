package defpackage;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.ResultReceiver;
import android.util.Log;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Executor;
import org.json.JSONException;
public final class i63 extends ResultReceiver {
    public final byte a;
    public final Object b;

    public i63(d27 d27Var) {
        super(null);
        this.a = (byte) 5;
        this.b = new WeakReference(d27Var);
    }

    @Override
    public final void onReceiveResult(int i, Bundle bundle) {
        v53 v53Var;
        String string;
        Bundle bundle2;
        n53 a;
        boolean z;
        byte[] bArr;
        n53 n53Var;
        pw5 pw5Var;
        boolean z2 = false;
        switch (this.a) {
            case 0:
                bundle.getClass();
                h63 h63Var = new h63(2, j73.a, e73.class, "createCredentialExceptionTypeToException", "createCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/CreateCredentialException;", 0, (byte) 0);
                j63 j63Var = (j63) this.b;
                Executor executor = j63Var.g;
                if (executor != null) {
                    a73 a73Var = j63Var.f;
                    if (a73Var != null) {
                        if (!j73.b(bundle, h63Var, executor, a73Var, j63Var.h)) {
                            int i2 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                            Intent intent = (Intent) p2g.a(bundle);
                            boolean z3 = j73.c;
                            if (i2 != z3) {
                                Log.w("CreatePublicKey", "Returned request code " + (z3 ? 1 : 0) + " does not match what was given " + i2);
                                return;
                            }
                            z1 z1Var = new z1(j63Var, (byte) 1);
                            CancellationSignal cancellationSignal = j63Var.h;
                            if (i != -1) {
                                ?? obj = new Object();
                                obj.a = new m53(uog.a(i), (byte) 2);
                                if (i == 0) {
                                    obj.a = new l53("activity is cancelled by the user.");
                                }
                                i73 i73Var = new i73(z1Var, obj, (byte) 0);
                                CredentialProviderPlayServicesImpl.Companion.getClass();
                                if (!w73.a(cancellationSignal)) {
                                    i73Var.invoke();
                                }
                                z2 = true;
                            }
                            if (!z2) {
                                if (intent == null) {
                                    CancellationSignal cancellationSignal2 = j63Var.h;
                                    CredentialProviderPlayServicesImpl.Companion.getClass();
                                    if (!w73.a(cancellationSignal2)) {
                                        Executor executor2 = j63Var.g;
                                        if (executor2 != null) {
                                            executor2.execute(new d63(j63Var, (byte) 1));
                                            return;
                                        } else {
                                            i46.f("executor");
                                            throw null;
                                        }
                                    }
                                    return;
                                }
                                int i3 = Build.VERSION.SDK_INT;
                                if (i3 >= 34) {
                                    v53Var = u4.c("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL", intent);
                                } else {
                                    Bundle bundleExtra = intent.getBundleExtra("android.service.credentials.extra.CREATE_CREDENTIAL_RESPONSE");
                                    if (bundleExtra == null || (string = bundleExtra.getString("androidx.credentials.provider.extra.CREATE_CREDENTIAL_RESPONSE_TYPE")) == null || (bundle2 = bundleExtra.getBundle("androidx.credentials.provider.extra.CREATE_CREDENTIAL_REQUEST_DATA")) == null) {
                                        v53Var = null;
                                    } else {
                                        v53Var = qng.a(string, bundle2);
                                    }
                                }
                                if (v53Var != null) {
                                    CancellationSignal cancellationSignal3 = j63Var.h;
                                    CredentialProviderPlayServicesImpl.Companion.getClass();
                                    if (!w73.a(cancellationSignal3)) {
                                        Executor executor3 = j63Var.g;
                                        if (executor3 != null) {
                                            executor3.execute(new sz2(j63Var, v53Var, (byte) 12));
                                            return;
                                        } else {
                                            i46.f("executor");
                                            throw null;
                                        }
                                    }
                                    return;
                                }
                                if (i3 >= 34) {
                                    a = u4.b(intent);
                                } else {
                                    int i4 = n53.a;
                                    Bundle bundleExtra2 = intent.getBundleExtra("android.service.credentials.extra.CREATE_CREDENTIAL_EXCEPTION");
                                    if (bundleExtra2 == null) {
                                        a = null;
                                    } else {
                                        String string2 = bundleExtra2.getString("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_TYPE");
                                        if (string2 != null) {
                                            a = zlg.a(bundleExtra2.getCharSequence("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_MESSAGE"), string2);
                                        } else {
                                            po6.j("Bundle was missing exception type.");
                                            return;
                                        }
                                    }
                                }
                                CancellationSignal cancellationSignal4 = j63Var.h;
                                CredentialProviderPlayServicesImpl.Companion.getClass();
                                if (!w73.a(cancellationSignal4)) {
                                    Executor executor4 = j63Var.g;
                                    if (executor4 != null) {
                                        executor4.execute(new f63(j63Var, a, (byte) 1));
                                        return;
                                    } else {
                                        i46.f("executor");
                                        throw null;
                                    }
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    i46.f("callback");
                    throw null;
                }
                i46.f("executor");
                throw null;
            case 1:
                bundle.getClass();
                h63 h63Var2 = new h63(2, j73.a, e73.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, (byte) 1);
                h73 h73Var = (h73) this.b;
                if (!j73.b(bundle, h63Var2, h73Var.f(), h73Var.e(), h73Var.h)) {
                    int i5 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                    Intent intent2 = (Intent) bundle.getParcelable("RESULT_DATA");
                    boolean z4 = j73.c;
                    if (i5 != z4) {
                        Log.w("BeginSignIn", "Returned request code " + (z4 ? 1 : 0) + " which  does not match what was given " + i5);
                        return;
                    }
                    z1 z1Var2 = new z1(h73Var, (byte) 2);
                    CancellationSignal cancellationSignal5 = h73Var.h;
                    if (i != -1) {
                        ?? obj2 = new Object();
                        obj2.a = new q45(uog.a(i), (byte) 2);
                        if (i == 0) {
                            obj2.a = new o45("activity is cancelled by the user.");
                        }
                        i73 i73Var2 = new i73(z1Var2, obj2, (byte) 1);
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!w73.a(cancellationSignal5)) {
                            i73Var2.invoke();
                            return;
                        }
                        return;
                    }
                    try {
                        hxg.a(h73Var.e);
                        u45 d = h73Var.d(uff.f(intent2));
                        CancellationSignal cancellationSignal6 = h73Var.h;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!w73.a(cancellationSignal6)) {
                            h73Var.f().execute(new sz2(h73Var, d, (byte) 16));
                            return;
                        }
                        return;
                    } catch (aq e) {
                        ?? obj3 = new Object();
                        obj3.a = new q45(e.getMessage(), (byte) 2);
                        if (e.getStatusCode() == 16) {
                            obj3.a = new o45(e.getMessage());
                        } else if (j73.b.contains(Integer.valueOf(e.getStatusCode()))) {
                            obj3.a = new s45(e.getMessage());
                        }
                        CancellationSignal cancellationSignal7 = h73Var.h;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!w73.a(cancellationSignal7)) {
                            h73Var.f().execute(new sz2(h73Var, (Object) obj3, (byte) 17));
                            return;
                        }
                        return;
                    } catch (r45 e2) {
                        CancellationSignal cancellationSignal8 = h73Var.h;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!w73.a(cancellationSignal8)) {
                            h73Var.f().execute(new g73(h73Var, e2, (byte) 1));
                            return;
                        }
                        return;
                    } catch (Throwable th) {
                        q45 q45Var = new q45(th.getMessage(), (byte) 2);
                        CancellationSignal cancellationSignal9 = h73Var.h;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!w73.a(cancellationSignal9)) {
                            h73Var.f().execute(new sz2(h73Var, q45Var, (byte) 15));
                            return;
                        }
                        return;
                    }
                }
                return;
            case 2:
                bundle.getClass();
                h63 h63Var3 = new h63(2, j73.a, e73.class, "createCredentialExceptionTypeToException", "createCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/CreateCredentialException;", 0, (byte) 2);
                o73 o73Var = (o73) this.b;
                Executor executor5 = o73Var.g;
                if (executor5 != null) {
                    a73 a73Var2 = o73Var.f;
                    if (a73Var2 != null) {
                        if (!j73.b(bundle, h63Var3, executor5, a73Var2, o73Var.h)) {
                            int i6 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                            Intent intent3 = (Intent) bundle.getParcelable("RESULT_DATA");
                            boolean z5 = j73.c;
                            if (i6 != z5) {
                                Log.w("CreatePublicKey", "Returned request code " + (z5 ? 1 : 0) + " does not match what was given " + i6);
                                return;
                            }
                            z1 z1Var3 = new z1(o73Var, (byte) 3);
                            CancellationSignal cancellationSignal10 = o73Var.h;
                            if (i != -1) {
                                ?? obj4 = new Object();
                                obj4.a = new m53(uog.a(i), (byte) 2);
                                if (i == 0) {
                                    obj4.a = new l53("activity is cancelled by the user.");
                                }
                                i73 i73Var3 = new i73(z1Var3, obj4, (byte) 0);
                                CredentialProviderPlayServicesImpl.Companion.getClass();
                                if (!w73.a(cancellationSignal10)) {
                                    i73Var3.invoke();
                                }
                                z = true;
                            } else {
                                z = false;
                            }
                            if (!z) {
                                if (intent3 != null) {
                                    bArr = intent3.getByteArrayExtra("FIDO2_CREDENTIAL_EXTRA");
                                } else {
                                    bArr = null;
                                }
                                if (bArr == null) {
                                    w73 w73Var = CredentialProviderPlayServicesImpl.Companion;
                                    CancellationSignal cancellationSignal11 = o73Var.h;
                                    w73Var.getClass();
                                    if (!w73.a(cancellationSignal11)) {
                                        Executor executor6 = o73Var.g;
                                        if (executor6 != null) {
                                            executor6.execute(new m73(o73Var, (byte) 1));
                                            return;
                                        } else {
                                            i46.f("executor");
                                            throw null;
                                        }
                                    }
                                    return;
                                }
                                if9 if9Var = (if9) h6h.a(bArr, if9.CREATOR);
                                if9Var.getClass();
                                LinkedHashMap linkedHashMap = jf9.a;
                                c4 c4Var = if9Var.d;
                                c4 c4Var2 = c4Var;
                                if (c4Var == null) {
                                    c4 c4Var3 = if9Var.e;
                                    c4Var2 = c4Var3;
                                    if (c4Var3 == null) {
                                        c4 c4Var4 = if9Var.f;
                                        c4Var2 = c4Var4;
                                        if (c4Var4 == null) {
                                            dld.b("No response set.");
                                            return;
                                        }
                                    }
                                }
                                if (c4Var2 instanceof u70) {
                                    u70 u70Var = (u70) c4Var2;
                                    mb4 mb4Var = u70Var.a;
                                    mb4Var.getClass();
                                    h1 h1Var = (h1) jf9.a.get(mb4Var);
                                    String str = u70Var.b;
                                    if (h1Var == null) {
                                        n53Var = new k63(new h1((byte) 26), w50.i("unknown fido gms exception - ", str));
                                    } else if (mb4Var == mb4.NOT_ALLOWED_ERR && str != null && wwb.f(0, 2, str, "Unable to get sync account") >= 0) {
                                        n53Var = new l53("Passkey registration was cancelled by the user.");
                                    } else {
                                        n53Var = new k63(h1Var, str);
                                    }
                                } else {
                                    n53Var = null;
                                }
                                if (n53Var != null) {
                                    CancellationSignal cancellationSignal12 = o73Var.h;
                                    CredentialProviderPlayServicesImpl.Companion.getClass();
                                    if (!w73.a(cancellationSignal12)) {
                                        Executor executor7 = o73Var.g;
                                        if (executor7 != null) {
                                            executor7.execute(new n73(o73Var, n53Var, (byte) 1));
                                            return;
                                        } else {
                                            i46.f("executor");
                                            throw null;
                                        }
                                    }
                                    return;
                                }
                                try {
                                    m63 e3 = o73.e(if9Var);
                                    CancellationSignal cancellationSignal13 = o73Var.h;
                                    CredentialProviderPlayServicesImpl.Companion.getClass();
                                    if (!w73.a(cancellationSignal13)) {
                                        Executor executor8 = o73Var.g;
                                        if (executor8 != null) {
                                            executor8.execute(new sz2(o73Var, e3, (byte) 19));
                                            return;
                                        } else {
                                            i46.f("executor");
                                            throw null;
                                        }
                                    }
                                    return;
                                } catch (JSONException e4) {
                                    CancellationSignal cancellationSignal14 = o73Var.h;
                                    CredentialProviderPlayServicesImpl.Companion.getClass();
                                    if (!w73.a(cancellationSignal14)) {
                                        Executor executor9 = o73Var.g;
                                        if (executor9 != null) {
                                            executor9.execute(new k73(o73Var, e4, (byte) 0));
                                            return;
                                        } else {
                                            i46.f("executor");
                                            throw null;
                                        }
                                    }
                                    return;
                                } catch (Throwable th2) {
                                    CancellationSignal cancellationSignal15 = o73Var.h;
                                    CredentialProviderPlayServicesImpl.Companion.getClass();
                                    if (!w73.a(cancellationSignal15)) {
                                        Executor executor10 = o73Var.g;
                                        if (executor10 != null) {
                                            executor10.execute(new l73(o73Var, th2, (byte) 0));
                                            return;
                                        } else {
                                            i46.f("executor");
                                            throw null;
                                        }
                                    }
                                    return;
                                }
                            }
                            return;
                        }
                        return;
                    }
                    i46.f("callback");
                    throw null;
                }
                i46.f("executor");
                throw null;
            case 3:
                bundle.getClass();
                h63 h63Var4 = new h63(2, j73.a, e73.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, (byte) 3);
                t73 t73Var = (t73) this.b;
                Executor executor11 = t73Var.g;
                if (executor11 != null) {
                    a73 a73Var3 = t73Var.f;
                    if (a73Var3 != null) {
                        if (!j73.b(bundle, h63Var4, executor11, a73Var3, t73Var.h)) {
                            int i7 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                            Intent intent4 = (Intent) p2g.a(bundle);
                            Executor executor12 = t73Var.g;
                            if (executor12 != null) {
                                a73 a73Var4 = t73Var.f;
                                if (a73Var4 != null) {
                                    p5h.a(i7, i, intent4, executor12, a73Var4, t73Var.h);
                                    return;
                                } else {
                                    i46.f("callback");
                                    throw null;
                                }
                            }
                            i46.f("executor");
                            throw null;
                        }
                        return;
                    }
                    i46.f("callback");
                    throw null;
                }
                i46.f("executor");
                throw null;
            case 4:
                bundle.getClass();
                h63 h63Var5 = new h63(2, j73.a, e73.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, (byte) 4);
                p45 p45Var = (p45) this.b;
                Executor executor13 = p45Var.g;
                if (executor13 != null) {
                    a73 a73Var5 = p45Var.f;
                    if (a73Var5 != null) {
                        if (!j73.b(bundle, h63Var5, executor13, a73Var5, p45Var.h)) {
                            int i8 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                            Intent intent5 = (Intent) p2g.a(bundle);
                            Executor executor14 = p45Var.g;
                            if (executor14 != null) {
                                a73 a73Var6 = p45Var.f;
                                if (a73Var6 != null) {
                                    p5h.a(i8, i, intent5, executor14, a73Var6, p45Var.h);
                                    return;
                                } else {
                                    i46.f("callback");
                                    throw null;
                                }
                            }
                            i46.f("executor");
                            throw null;
                        }
                        return;
                    }
                    i46.f("callback");
                    throw null;
                }
                i46.f("executor");
                throw null;
            default:
                d27 d27Var = (d27) ((WeakReference) this.b).get();
                if (d27Var != null && bundle != null) {
                    synchronized (d27Var.b) {
                        ra7 ra7Var = d27Var.e;
                        IBinder binder = bundle.getBinder("android.support.v4.media.session.EXTRA_BINDER");
                        int i9 = ha7.b;
                        if (binder == null) {
                            pw5Var = null;
                        } else {
                            IInterface queryLocalInterface = binder.queryLocalInterface("android.support.v4.media.session.IMediaSession");
                            if (queryLocalInterface != null && (queryLocalInterface instanceof pw5)) {
                                pw5Var = (pw5) queryLocalInterface;
                            } else {
                                ?? obj5 = new Object();
                                obj5.a = binder;
                                pw5Var = obj5;
                            }
                        }
                        ra7Var.b(pw5Var);
                        d27Var.e.c(re8.b(bundle));
                        ArrayList arrayList = d27Var.c;
                        if (d27Var.e.a() != null) {
                            Iterator it = arrayList.iterator();
                            if (!it.hasNext()) {
                                arrayList.clear();
                            } else if (it.next() != null) {
                                zwd.f();
                            } else {
                                d27Var.d.put(null, new a27());
                                throw null;
                            }
                        }
                    }
                    return;
                }
                return;
        }
    }

    public i63(j73 j73Var, Handler handler, byte b) {
        super(handler);
        this.a = b;
        this.b = j73Var;
    }
}
