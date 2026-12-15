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
public final class j43 extends ResultReceiver {
    public final byte a;
    public final Object b;

    public j43(av6 av6Var) {
        super(null);
        this.a = (byte) 5;
        this.b = new WeakReference(av6Var);
    }

    @Override
    public final void onReceiveResult(int i, Bundle bundle) {
        w33 w33Var;
        String string;
        Bundle bundle2;
        o33 a;
        boolean z;
        byte[] bArr;
        o33 o33Var;
        uq5 uq5Var;
        boolean z2 = false;
        switch (this.a) {
            case 0:
                bundle.getClass();
                i43 i43Var = new i43(2, k53.a, f53.class, "createCredentialExceptionTypeToException", "createCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/CreateCredentialException;", 0, (byte) 0);
                k43 k43Var = (k43) this.b;
                Executor executor = k43Var.g;
                if (executor != null) {
                    a53 a53Var = k43Var.f;
                    if (a53Var != null) {
                        if (!k53.b(bundle, i43Var, executor, a53Var, k43Var.h)) {
                            int i2 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                            Intent intent = (Intent) o5e.a(bundle);
                            boolean z3 = k53.c;
                            if (i2 != z3) {
                                Log.w("CreatePublicKey", "Returned request code " + (z3 ? 1 : 0) + " does not match what was given " + i2);
                                return;
                            }
                            a2 a2Var = new a2(k43Var, (byte) 1);
                            CancellationSignal cancellationSignal = k43Var.h;
                            if (i != -1) {
                                ?? obj = new Object();
                                obj.a = new n33(rqe.a(i), (byte) 2);
                                if (i == 0) {
                                    obj.a = new m33("activity is cancelled by the user.");
                                }
                                j53 j53Var = new j53(a2Var, obj, (byte) 0);
                                CredentialProviderPlayServicesImpl.Companion.getClass();
                                if (!y53.a(cancellationSignal)) {
                                    j53Var.invoke();
                                }
                                z2 = true;
                            }
                            if (!z2) {
                                if (intent == null) {
                                    CancellationSignal cancellationSignal2 = k43Var.h;
                                    CredentialProviderPlayServicesImpl.Companion.getClass();
                                    if (!y53.a(cancellationSignal2)) {
                                        Executor executor2 = k43Var.g;
                                        if (executor2 != null) {
                                            executor2.execute(new e43(k43Var, (byte) 1));
                                            return;
                                        } else {
                                            by5.e("executor");
                                            throw null;
                                        }
                                    }
                                    return;
                                }
                                int i3 = Build.VERSION.SDK_INT;
                                if (i3 >= 34) {
                                    w33Var = u4.b("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL", intent);
                                } else {
                                    Bundle bundleExtra = intent.getBundleExtra("android.service.credentials.extra.CREATE_CREDENTIAL_RESPONSE");
                                    if (bundleExtra == null || (string = bundleExtra.getString("androidx.credentials.provider.extra.CREATE_CREDENTIAL_RESPONSE_TYPE")) == null || (bundle2 = bundleExtra.getBundle("androidx.credentials.provider.extra.CREATE_CREDENTIAL_REQUEST_DATA")) == null) {
                                        w33Var = null;
                                    } else {
                                        w33Var = xpe.a(string, bundle2);
                                    }
                                }
                                if (w33Var != null) {
                                    CancellationSignal cancellationSignal3 = k43Var.h;
                                    CredentialProviderPlayServicesImpl.Companion.getClass();
                                    if (!y53.a(cancellationSignal3)) {
                                        Executor executor3 = k43Var.g;
                                        if (executor3 != null) {
                                            executor3.execute(new ty2(k43Var, w33Var, (byte) 10));
                                            return;
                                        } else {
                                            by5.e("executor");
                                            throw null;
                                        }
                                    }
                                    return;
                                }
                                if (i3 >= 34) {
                                    a = u4.a(intent);
                                } else {
                                    int i4 = o33.a;
                                    Bundle bundleExtra2 = intent.getBundleExtra("android.service.credentials.extra.CREATE_CREDENTIAL_EXCEPTION");
                                    if (bundleExtra2 == null) {
                                        a = null;
                                    } else {
                                        String string2 = bundleExtra2.getString("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_TYPE");
                                        if (string2 != null) {
                                            a = ioe.a(bundleExtra2.getCharSequence("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_MESSAGE"), string2);
                                        } else {
                                            ei6.j("Bundle was missing exception type.");
                                            return;
                                        }
                                    }
                                }
                                CancellationSignal cancellationSignal4 = k43Var.h;
                                CredentialProviderPlayServicesImpl.Companion.getClass();
                                if (!y53.a(cancellationSignal4)) {
                                    Executor executor4 = k43Var.g;
                                    if (executor4 != null) {
                                        executor4.execute(new g43(k43Var, a, (byte) 1));
                                        return;
                                    } else {
                                        by5.e("executor");
                                        throw null;
                                    }
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    by5.e("callback");
                    throw null;
                }
                by5.e("executor");
                throw null;
            case 1:
                bundle.getClass();
                i43 i43Var2 = new i43(2, k53.a, f53.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, (byte) 1);
                i53 i53Var = (i53) this.b;
                if (!k53.b(bundle, i43Var2, i53Var.f(), i53Var.e(), i53Var.h)) {
                    int i5 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                    Intent intent2 = (Intent) bundle.getParcelable("RESULT_DATA");
                    boolean z4 = k53.c;
                    if (i5 != z4) {
                        Log.w("BeginSignIn", "Returned request code " + (z4 ? 1 : 0) + " which  does not match what was given " + i5);
                        return;
                    }
                    a2 a2Var2 = new a2(i53Var, (byte) 2);
                    CancellationSignal cancellationSignal5 = i53Var.h;
                    if (i != -1) {
                        ?? obj2 = new Object();
                        obj2.a = new lz4(rqe.a(i), (byte) 2);
                        if (i == 0) {
                            obj2.a = new jz4("activity is cancelled by the user.");
                        }
                        j53 j53Var2 = new j53(a2Var2, obj2, (byte) 1);
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!y53.a(cancellationSignal5)) {
                            j53Var2.invoke();
                            return;
                        }
                        return;
                    }
                    try {
                        m0f.a(i53Var.e);
                        pz4 d = i53Var.d(zid.f(intent2));
                        CancellationSignal cancellationSignal6 = i53Var.h;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!y53.a(cancellationSignal6)) {
                            i53Var.f().execute(new ty2(i53Var, d, (byte) 14));
                            return;
                        }
                        return;
                    } catch (bp e) {
                        ?? obj3 = new Object();
                        obj3.a = new lz4(e.getMessage(), (byte) 2);
                        if (e.getStatusCode() == 16) {
                            obj3.a = new jz4(e.getMessage());
                        } else if (k53.b.contains(Integer.valueOf(e.getStatusCode()))) {
                            obj3.a = new nz4(e.getMessage());
                        }
                        CancellationSignal cancellationSignal7 = i53Var.h;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!y53.a(cancellationSignal7)) {
                            i53Var.f().execute(new ty2(i53Var, (Object) obj3, (byte) 15));
                            return;
                        }
                        return;
                    } catch (mz4 e2) {
                        CancellationSignal cancellationSignal8 = i53Var.h;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!y53.a(cancellationSignal8)) {
                            i53Var.f().execute(new h53(i53Var, e2, (byte) 1));
                            return;
                        }
                        return;
                    } catch (Throwable th) {
                        lz4 lz4Var = new lz4(th.getMessage(), (byte) 2);
                        CancellationSignal cancellationSignal9 = i53Var.h;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!y53.a(cancellationSignal9)) {
                            i53Var.f().execute(new ty2(i53Var, lz4Var, (byte) 13));
                            return;
                        }
                        return;
                    }
                }
                return;
            case 2:
                bundle.getClass();
                i43 i43Var3 = new i43(2, k53.a, f53.class, "createCredentialExceptionTypeToException", "createCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/CreateCredentialException;", 0, (byte) 2);
                p53 p53Var = (p53) this.b;
                Executor executor5 = p53Var.g;
                if (executor5 != null) {
                    a53 a53Var2 = p53Var.f;
                    if (a53Var2 != null) {
                        if (!k53.b(bundle, i43Var3, executor5, a53Var2, p53Var.h)) {
                            int i6 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                            Intent intent3 = (Intent) bundle.getParcelable("RESULT_DATA");
                            boolean z5 = k53.c;
                            if (i6 != z5) {
                                Log.w("CreatePublicKey", "Returned request code " + (z5 ? 1 : 0) + " does not match what was given " + i6);
                                return;
                            }
                            a2 a2Var3 = new a2(p53Var, (byte) 3);
                            CancellationSignal cancellationSignal10 = p53Var.h;
                            if (i != -1) {
                                ?? obj4 = new Object();
                                obj4.a = new n33(rqe.a(i), (byte) 2);
                                if (i == 0) {
                                    obj4.a = new m33("activity is cancelled by the user.");
                                }
                                j53 j53Var3 = new j53(a2Var3, obj4, (byte) 0);
                                CredentialProviderPlayServicesImpl.Companion.getClass();
                                if (!y53.a(cancellationSignal10)) {
                                    j53Var3.invoke();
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
                                    y53 y53Var = CredentialProviderPlayServicesImpl.Companion;
                                    CancellationSignal cancellationSignal11 = p53Var.h;
                                    y53Var.getClass();
                                    if (!y53.a(cancellationSignal11)) {
                                        Executor executor6 = p53Var.g;
                                        if (executor6 != null) {
                                            executor6.execute(new n53(p53Var, (byte) 1));
                                            return;
                                        } else {
                                            by5.e("executor");
                                            throw null;
                                        }
                                    }
                                    return;
                                }
                                v69 v69Var = (v69) d9f.a(bArr, v69.CREATOR);
                                v69Var.getClass();
                                LinkedHashMap linkedHashMap = w69.a;
                                c4 c4Var = v69Var.d;
                                c4 c4Var2 = c4Var;
                                if (c4Var == null) {
                                    c4 c4Var3 = v69Var.e;
                                    c4Var2 = c4Var3;
                                    if (c4Var3 == null) {
                                        c4 c4Var4 = v69Var.f;
                                        c4Var2 = c4Var4;
                                        if (c4Var4 == null) {
                                            irb.b("No response set.");
                                            return;
                                        }
                                    }
                                }
                                if (c4Var2 instanceof l60) {
                                    l60 l60Var = (l60) c4Var2;
                                    n74 n74Var = l60Var.a;
                                    n74Var.getClass();
                                    i1 i1Var = (i1) w69.a.get(n74Var);
                                    String str = l60Var.b;
                                    if (i1Var == null) {
                                        o33Var = new l43(new i1((byte) 26), o40.j("unknown fido gms exception - ", str));
                                    } else if (n74Var == n74.NOT_ALLOWED_ERR && str != null && ymb.f(0, 2, str, "Unable to get sync account") >= 0) {
                                        o33Var = new m33("Passkey registration was cancelled by the user.");
                                    } else {
                                        o33Var = new l43(i1Var, str);
                                    }
                                } else {
                                    o33Var = null;
                                }
                                if (o33Var != null) {
                                    CancellationSignal cancellationSignal12 = p53Var.h;
                                    CredentialProviderPlayServicesImpl.Companion.getClass();
                                    if (!y53.a(cancellationSignal12)) {
                                        Executor executor7 = p53Var.g;
                                        if (executor7 != null) {
                                            executor7.execute(new o53(p53Var, o33Var, (byte) 1));
                                            return;
                                        } else {
                                            by5.e("executor");
                                            throw null;
                                        }
                                    }
                                    return;
                                }
                                try {
                                    n43 e3 = p53.e(v69Var);
                                    CancellationSignal cancellationSignal13 = p53Var.h;
                                    CredentialProviderPlayServicesImpl.Companion.getClass();
                                    if (!y53.a(cancellationSignal13)) {
                                        Executor executor8 = p53Var.g;
                                        if (executor8 != null) {
                                            executor8.execute(new ty2(p53Var, e3, (byte) 17));
                                            return;
                                        } else {
                                            by5.e("executor");
                                            throw null;
                                        }
                                    }
                                    return;
                                } catch (JSONException e4) {
                                    CancellationSignal cancellationSignal14 = p53Var.h;
                                    CredentialProviderPlayServicesImpl.Companion.getClass();
                                    if (!y53.a(cancellationSignal14)) {
                                        Executor executor9 = p53Var.g;
                                        if (executor9 != null) {
                                            executor9.execute(new l53(p53Var, e4, (byte) 0));
                                            return;
                                        } else {
                                            by5.e("executor");
                                            throw null;
                                        }
                                    }
                                    return;
                                } catch (Throwable th2) {
                                    CancellationSignal cancellationSignal15 = p53Var.h;
                                    CredentialProviderPlayServicesImpl.Companion.getClass();
                                    if (!y53.a(cancellationSignal15)) {
                                        Executor executor10 = p53Var.g;
                                        if (executor10 != null) {
                                            executor10.execute(new m53(p53Var, th2, (byte) 0));
                                            return;
                                        } else {
                                            by5.e("executor");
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
                    by5.e("callback");
                    throw null;
                }
                by5.e("executor");
                throw null;
            case 3:
                bundle.getClass();
                i43 i43Var4 = new i43(2, k53.a, f53.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, (byte) 3);
                v53 v53Var = (v53) this.b;
                Executor executor11 = v53Var.g;
                if (executor11 != null) {
                    a53 a53Var3 = v53Var.f;
                    if (a53Var3 != null) {
                        if (!k53.b(bundle, i43Var4, executor11, a53Var3, v53Var.h)) {
                            int i7 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                            Intent intent4 = (Intent) o5e.a(bundle);
                            Executor executor12 = v53Var.g;
                            if (executor12 != null) {
                                a53 a53Var4 = v53Var.f;
                                if (a53Var4 != null) {
                                    p8f.a(i7, i, intent4, executor12, a53Var4, v53Var.h);
                                    return;
                                } else {
                                    by5.e("callback");
                                    throw null;
                                }
                            }
                            by5.e("executor");
                            throw null;
                        }
                        return;
                    }
                    by5.e("callback");
                    throw null;
                }
                by5.e("executor");
                throw null;
            case 4:
                bundle.getClass();
                i43 i43Var5 = new i43(2, k53.a, f53.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, (byte) 4);
                kz4 kz4Var = (kz4) this.b;
                Executor executor13 = kz4Var.g;
                if (executor13 != null) {
                    a53 a53Var5 = kz4Var.f;
                    if (a53Var5 != null) {
                        if (!k53.b(bundle, i43Var5, executor13, a53Var5, kz4Var.h)) {
                            int i8 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                            Intent intent5 = (Intent) o5e.a(bundle);
                            Executor executor14 = kz4Var.g;
                            if (executor14 != null) {
                                a53 a53Var6 = kz4Var.f;
                                if (a53Var6 != null) {
                                    p8f.a(i8, i, intent5, executor14, a53Var6, kz4Var.h);
                                    return;
                                } else {
                                    by5.e("callback");
                                    throw null;
                                }
                            }
                            by5.e("executor");
                            throw null;
                        }
                        return;
                    }
                    by5.e("callback");
                    throw null;
                }
                by5.e("executor");
                throw null;
            default:
                av6 av6Var = (av6) ((WeakReference) this.b).get();
                if (av6Var != null && bundle != null) {
                    synchronized (av6Var.b) {
                        q37 q37Var = av6Var.e;
                        IBinder binder = bundle.getBinder("android.support.v4.media.session.EXTRA_BINDER");
                        int i9 = g37.b;
                        if (binder == null) {
                            uq5Var = null;
                        } else {
                            IInterface queryLocalInterface = binder.queryLocalInterface("android.support.v4.media.session.IMediaSession");
                            if (queryLocalInterface != null && (queryLocalInterface instanceof uq5)) {
                                uq5Var = (uq5) queryLocalInterface;
                            } else {
                                ?? obj5 = new Object();
                                obj5.a = binder;
                                uq5Var = obj5;
                            }
                        }
                        q37Var.b(uq5Var);
                        av6Var.e.c(n68.b(bundle));
                        ArrayList arrayList = av6Var.c;
                        if (av6Var.e.a() != null) {
                            Iterator it = arrayList.iterator();
                            if (!it.hasNext()) {
                                arrayList.clear();
                            } else if (it.next() != null) {
                                gfc.e();
                            } else {
                                av6Var.d.put(null, new xu6());
                                throw null;
                            }
                        }
                    }
                    return;
                }
                return;
        }
    }

    public j43(k53 k53Var, Handler handler, byte b) {
        super(handler);
        this.a = b;
        this.b = k53Var;
    }
}
