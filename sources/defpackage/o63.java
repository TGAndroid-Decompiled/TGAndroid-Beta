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
public final class o63 extends ResultReceiver {
    public final byte a;
    public final Object b;

    public o63(w17 w17Var) {
        super(null);
        this.a = (byte) 5;
        this.b = new WeakReference(w17Var);
    }

    @Override
    public final void onReceiveResult(int i, Bundle bundle) {
        b63 b63Var;
        String string;
        Bundle bundle2;
        t53 a;
        boolean z;
        byte[] bArr;
        t53 t53Var;
        uw5 uw5Var;
        boolean z2 = false;
        switch (this.a) {
            case 0:
                bundle.getClass();
                n63 n63Var = new n63(2, q73.a, l73.class, "createCredentialExceptionTypeToException", "createCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/CreateCredentialException;", 0, (byte) 0);
                p63 p63Var = (p63) this.b;
                Executor executor = p63Var.g;
                if (executor != null) {
                    g73 g73Var = p63Var.f;
                    if (g73Var != null) {
                        if (!q73.b(bundle, n63Var, executor, g73Var, p63Var.h)) {
                            int i2 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                            Intent intent = (Intent) aie.a(bundle);
                            boolean z3 = q73.c;
                            if (i2 != z3) {
                                Log.w("CreatePublicKey", "Returned request code " + (z3 ? 1 : 0) + " does not match what was given " + i2);
                                return;
                            }
                            z1 z1Var = new z1(p63Var, (byte) 1);
                            CancellationSignal cancellationSignal = p63Var.h;
                            if (i != -1) {
                                ?? obj = new Object();
                                obj.a = new s53(f4f.a(i), (byte) 2);
                                if (i == 0) {
                                    obj.a = new r53("activity is cancelled by the user.");
                                }
                                p73 p73Var = new p73(z1Var, obj, (byte) 0);
                                CredentialProviderPlayServicesImpl.Companion.getClass();
                                if (!d83.a(cancellationSignal)) {
                                    p73Var.invoke();
                                }
                                z2 = true;
                            }
                            if (!z2) {
                                if (intent == null) {
                                    CancellationSignal cancellationSignal2 = p63Var.h;
                                    CredentialProviderPlayServicesImpl.Companion.getClass();
                                    if (!d83.a(cancellationSignal2)) {
                                        Executor executor2 = p63Var.g;
                                        if (executor2 != null) {
                                            executor2.execute(new j63(p63Var, (byte) 1));
                                            return;
                                        } else {
                                            n46.e("executor");
                                            throw null;
                                        }
                                    }
                                    return;
                                }
                                int i3 = Build.VERSION.SDK_INT;
                                if (i3 >= 34) {
                                    b63Var = u4.c("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL", intent);
                                } else {
                                    Bundle bundleExtra = intent.getBundleExtra("android.service.credentials.extra.CREATE_CREDENTIAL_RESPONSE");
                                    if (bundleExtra == null || (string = bundleExtra.getString("androidx.credentials.provider.extra.CREATE_CREDENTIAL_RESPONSE_TYPE")) == null || (bundle2 = bundleExtra.getBundle("androidx.credentials.provider.extra.CREATE_CREDENTIAL_REQUEST_DATA")) == null) {
                                        b63Var = null;
                                    } else {
                                        b63Var = b3f.a(string, bundle2);
                                    }
                                }
                                if (b63Var != null) {
                                    CancellationSignal cancellationSignal3 = p63Var.h;
                                    CredentialProviderPlayServicesImpl.Companion.getClass();
                                    if (!d83.a(cancellationSignal3)) {
                                        Executor executor3 = p63Var.g;
                                        if (executor3 != null) {
                                            executor3.execute(new yz2(p63Var, b63Var, (byte) 12));
                                            return;
                                        } else {
                                            n46.e("executor");
                                            throw null;
                                        }
                                    }
                                    return;
                                }
                                if (i3 >= 34) {
                                    a = u4.b(intent);
                                } else {
                                    int i4 = t53.a;
                                    Bundle bundleExtra2 = intent.getBundleExtra("android.service.credentials.extra.CREATE_CREDENTIAL_EXCEPTION");
                                    if (bundleExtra2 == null) {
                                        a = null;
                                    } else {
                                        String string2 = bundleExtra2.getString("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_TYPE");
                                        if (string2 != null) {
                                            a = k1f.a(bundleExtra2.getCharSequence("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_MESSAGE"), string2);
                                        } else {
                                            to6.k("Bundle was missing exception type.");
                                            return;
                                        }
                                    }
                                }
                                CancellationSignal cancellationSignal4 = p63Var.h;
                                CredentialProviderPlayServicesImpl.Companion.getClass();
                                if (!d83.a(cancellationSignal4)) {
                                    Executor executor4 = p63Var.g;
                                    if (executor4 != null) {
                                        executor4.execute(new l63(p63Var, a, (byte) 1));
                                        return;
                                    } else {
                                        n46.e("executor");
                                        throw null;
                                    }
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    n46.e("callback");
                    throw null;
                }
                n46.e("executor");
                throw null;
            case 1:
                bundle.getClass();
                n63 n63Var2 = new n63(2, q73.a, l73.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, (byte) 1);
                o73 o73Var = (o73) this.b;
                if (!q73.b(bundle, n63Var2, o73Var.f(), o73Var.e(), o73Var.h)) {
                    int i5 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                    Intent intent2 = (Intent) bundle.getParcelable("RESULT_DATA");
                    boolean z4 = q73.c;
                    if (i5 != z4) {
                        Log.w("BeginSignIn", "Returned request code " + (z4 ? 1 : 0) + " which  does not match what was given " + i5);
                        return;
                    }
                    z1 z1Var2 = new z1(o73Var, (byte) 2);
                    CancellationSignal cancellationSignal5 = o73Var.h;
                    if (i != -1) {
                        ?? obj2 = new Object();
                        obj2.a = new t45(f4f.a(i), (byte) 2);
                        if (i == 0) {
                            obj2.a = new r45("activity is cancelled by the user.");
                        }
                        p73 p73Var2 = new p73(z1Var2, obj2, (byte) 1);
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!d83.a(cancellationSignal5)) {
                            p73Var2.invoke();
                            return;
                        }
                        return;
                    }
                    try {
                        scf.a(o73Var.e);
                        x45 d = o73Var.d(evd.f(intent2));
                        CancellationSignal cancellationSignal6 = o73Var.h;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!d83.a(cancellationSignal6)) {
                            o73Var.f().execute(new yz2(o73Var, d, (byte) 16));
                            return;
                        }
                        return;
                    } catch (cq e) {
                        ?? obj3 = new Object();
                        obj3.a = new t45(e.getMessage(), (byte) 2);
                        if (e.getStatusCode() == 16) {
                            obj3.a = new r45(e.getMessage());
                        } else if (q73.b.contains(Integer.valueOf(e.getStatusCode()))) {
                            obj3.a = new v45(e.getMessage());
                        }
                        CancellationSignal cancellationSignal7 = o73Var.h;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!d83.a(cancellationSignal7)) {
                            o73Var.f().execute(new yz2(o73Var, (Object) obj3, (byte) 17));
                            return;
                        }
                        return;
                    } catch (u45 e2) {
                        CancellationSignal cancellationSignal8 = o73Var.h;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!d83.a(cancellationSignal8)) {
                            o73Var.f().execute(new n73(o73Var, e2, (byte) 1));
                            return;
                        }
                        return;
                    } catch (Throwable th) {
                        t45 t45Var = new t45(th.getMessage(), (byte) 2);
                        CancellationSignal cancellationSignal9 = o73Var.h;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!d83.a(cancellationSignal9)) {
                            o73Var.f().execute(new yz2(o73Var, t45Var, (byte) 15));
                            return;
                        }
                        return;
                    }
                }
                return;
            case 2:
                bundle.getClass();
                n63 n63Var3 = new n63(2, q73.a, l73.class, "createCredentialExceptionTypeToException", "createCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/CreateCredentialException;", 0, (byte) 2);
                v73 v73Var = (v73) this.b;
                Executor executor5 = v73Var.g;
                if (executor5 != null) {
                    g73 g73Var2 = v73Var.f;
                    if (g73Var2 != null) {
                        if (!q73.b(bundle, n63Var3, executor5, g73Var2, v73Var.h)) {
                            int i6 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                            Intent intent3 = (Intent) bundle.getParcelable("RESULT_DATA");
                            boolean z5 = q73.c;
                            if (i6 != z5) {
                                Log.w("CreatePublicKey", "Returned request code " + (z5 ? 1 : 0) + " does not match what was given " + i6);
                                return;
                            }
                            z1 z1Var3 = new z1(v73Var, (byte) 3);
                            CancellationSignal cancellationSignal10 = v73Var.h;
                            if (i != -1) {
                                ?? obj4 = new Object();
                                obj4.a = new s53(f4f.a(i), (byte) 2);
                                if (i == 0) {
                                    obj4.a = new r53("activity is cancelled by the user.");
                                }
                                p73 p73Var3 = new p73(z1Var3, obj4, (byte) 0);
                                CredentialProviderPlayServicesImpl.Companion.getClass();
                                if (!d83.a(cancellationSignal10)) {
                                    p73Var3.invoke();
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
                                    d83 d83Var = CredentialProviderPlayServicesImpl.Companion;
                                    CancellationSignal cancellationSignal11 = v73Var.h;
                                    d83Var.getClass();
                                    if (!d83.a(cancellationSignal11)) {
                                        Executor executor6 = v73Var.g;
                                        if (executor6 != null) {
                                            executor6.execute(new t73(v73Var, (byte) 1));
                                            return;
                                        } else {
                                            n46.e("executor");
                                            throw null;
                                        }
                                    }
                                    return;
                                }
                                me9 me9Var = (me9) olf.a(bArr, me9.CREATOR);
                                me9Var.getClass();
                                LinkedHashMap linkedHashMap = ne9.a;
                                x70 x70Var = me9Var.d;
                                x70 x70Var2 = x70Var;
                                if (x70Var == null) {
                                    x70 x70Var3 = me9Var.e;
                                    x70Var2 = x70Var3;
                                    if (x70Var3 == null) {
                                        x70 x70Var4 = me9Var.f;
                                        x70Var2 = x70Var4;
                                        if (x70Var4 == null) {
                                            qac.g("No response set.");
                                            return;
                                        }
                                    }
                                }
                                if (x70Var2 instanceof w70) {
                                    w70 w70Var = (w70) x70Var2;
                                    qb4 qb4Var = w70Var.a;
                                    qb4Var.getClass();
                                    h1 h1Var = (h1) ne9.a.get(qb4Var);
                                    String str = w70Var.b;
                                    if (h1Var == null) {
                                        t53Var = new q63(new h1((byte) 26), y50.i("unknown fido gms exception - ", str));
                                    } else if (qb4Var == qb4.NOT_ALLOWED_ERR && str != null && fwb.f(0, 2, str, "Unable to get sync account") >= 0) {
                                        t53Var = new r53("Passkey registration was cancelled by the user.");
                                    } else {
                                        t53Var = new q63(h1Var, str);
                                    }
                                } else {
                                    t53Var = null;
                                }
                                if (t53Var != null) {
                                    CancellationSignal cancellationSignal12 = v73Var.h;
                                    CredentialProviderPlayServicesImpl.Companion.getClass();
                                    if (!d83.a(cancellationSignal12)) {
                                        Executor executor7 = v73Var.g;
                                        if (executor7 != null) {
                                            executor7.execute(new u73(v73Var, t53Var, (byte) 1));
                                            return;
                                        } else {
                                            n46.e("executor");
                                            throw null;
                                        }
                                    }
                                    return;
                                }
                                try {
                                    s63 e3 = v73.e(me9Var);
                                    CancellationSignal cancellationSignal13 = v73Var.h;
                                    CredentialProviderPlayServicesImpl.Companion.getClass();
                                    if (!d83.a(cancellationSignal13)) {
                                        Executor executor8 = v73Var.g;
                                        if (executor8 != null) {
                                            executor8.execute(new yz2(v73Var, e3, (byte) 19));
                                            return;
                                        } else {
                                            n46.e("executor");
                                            throw null;
                                        }
                                    }
                                    return;
                                } catch (JSONException e4) {
                                    CancellationSignal cancellationSignal14 = v73Var.h;
                                    CredentialProviderPlayServicesImpl.Companion.getClass();
                                    if (!d83.a(cancellationSignal14)) {
                                        Executor executor9 = v73Var.g;
                                        if (executor9 != null) {
                                            executor9.execute(new r73(v73Var, e4, (byte) 0));
                                            return;
                                        } else {
                                            n46.e("executor");
                                            throw null;
                                        }
                                    }
                                    return;
                                } catch (Throwable th2) {
                                    CancellationSignal cancellationSignal15 = v73Var.h;
                                    CredentialProviderPlayServicesImpl.Companion.getClass();
                                    if (!d83.a(cancellationSignal15)) {
                                        Executor executor10 = v73Var.g;
                                        if (executor10 != null) {
                                            executor10.execute(new s73(v73Var, th2, (byte) 0));
                                            return;
                                        } else {
                                            n46.e("executor");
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
                    n46.e("callback");
                    throw null;
                }
                n46.e("executor");
                throw null;
            case 3:
                bundle.getClass();
                n63 n63Var4 = new n63(2, q73.a, l73.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, (byte) 3);
                a83 a83Var = (a83) this.b;
                Executor executor11 = a83Var.g;
                if (executor11 != null) {
                    g73 g73Var3 = a83Var.f;
                    if (g73Var3 != null) {
                        if (!q73.b(bundle, n63Var4, executor11, g73Var3, a83Var.h)) {
                            int i7 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                            Intent intent4 = (Intent) aie.a(bundle);
                            Executor executor12 = a83Var.g;
                            if (executor12 != null) {
                                g73 g73Var4 = a83Var.f;
                                if (g73Var4 != null) {
                                    alf.a(i7, i, intent4, executor12, g73Var4, a83Var.h);
                                    return;
                                } else {
                                    n46.e("callback");
                                    throw null;
                                }
                            }
                            n46.e("executor");
                            throw null;
                        }
                        return;
                    }
                    n46.e("callback");
                    throw null;
                }
                n46.e("executor");
                throw null;
            case 4:
                bundle.getClass();
                n63 n63Var5 = new n63(2, q73.a, l73.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, (byte) 4);
                s45 s45Var = (s45) this.b;
                Executor executor13 = s45Var.g;
                if (executor13 != null) {
                    g73 g73Var5 = s45Var.f;
                    if (g73Var5 != null) {
                        if (!q73.b(bundle, n63Var5, executor13, g73Var5, s45Var.h)) {
                            int i8 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                            Intent intent5 = (Intent) aie.a(bundle);
                            Executor executor14 = s45Var.g;
                            if (executor14 != null) {
                                g73 g73Var6 = s45Var.f;
                                if (g73Var6 != null) {
                                    alf.a(i8, i, intent5, executor14, g73Var6, s45Var.h);
                                    return;
                                } else {
                                    n46.e("callback");
                                    throw null;
                                }
                            }
                            n46.e("executor");
                            throw null;
                        }
                        return;
                    }
                    n46.e("callback");
                    throw null;
                }
                n46.e("executor");
                throw null;
            default:
                w17 w17Var = (w17) ((WeakReference) this.b).get();
                if (w17Var != null && bundle != null) {
                    synchronized (w17Var.b) {
                        ka7 ka7Var = w17Var.e;
                        IBinder binder = bundle.getBinder("android.support.v4.media.session.EXTRA_BINDER");
                        int i9 = aa7.b;
                        if (binder == null) {
                            uw5Var = null;
                        } else {
                            IInterface queryLocalInterface = binder.queryLocalInterface("android.support.v4.media.session.IMediaSession");
                            if (queryLocalInterface != null && (queryLocalInterface instanceof uw5)) {
                                uw5Var = (uw5) queryLocalInterface;
                            } else {
                                ?? obj5 = new Object();
                                obj5.a = binder;
                                uw5Var = obj5;
                            }
                        }
                        ka7Var.b(uw5Var);
                        w17Var.e.c(wd8.b(bundle));
                        ArrayList arrayList = w17Var.c;
                        if (w17Var.e.a() != null) {
                            Iterator it = arrayList.iterator();
                            if (!it.hasNext()) {
                                arrayList.clear();
                            } else if (it.next() != null) {
                                qac.n();
                            } else {
                                w17Var.d.put(null, new t17());
                                throw null;
                            }
                        }
                    }
                    return;
                }
                return;
        }
    }

    public o63(q73 q73Var, Handler handler, byte b) {
        super(handler);
        this.a = b;
        this.b = q73Var;
    }
}
