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
public final class q63 extends ResultReceiver {
    public final byte a;
    public final Object b;

    public q63(k27 k27Var) {
        super(null);
        this.a = (byte) 5;
        this.b = new WeakReference(k27Var);
    }

    @Override
    public final void onReceiveResult(int i, Bundle bundle) {
        d63 d63Var;
        String string;
        Bundle bundle2;
        v53 a;
        boolean z;
        byte[] bArr;
        v53 v53Var;
        yw5 yw5Var;
        boolean z2 = false;
        switch (this.a) {
            case 0:
                bundle.getClass();
                p63 p63Var = new p63(2, s73.a, n73.class, "createCredentialExceptionTypeToException", "createCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/CreateCredentialException;", 0, (byte) 0);
                r63 r63Var = (r63) this.b;
                Executor executor = r63Var.g;
                if (executor != null) {
                    i73 i73Var = r63Var.f;
                    if (i73Var != null) {
                        if (!s73.b(bundle, p63Var, executor, i73Var, r63Var.h)) {
                            int i2 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                            Intent intent = (Intent) ije.a(bundle);
                            boolean z3 = s73.c;
                            if (i2 != z3) {
                                Log.w("CreatePublicKey", "Returned request code " + (z3 ? 1 : 0) + " does not match what was given " + i2);
                                return;
                            }
                            z1 z1Var = new z1(r63Var, (byte) 1);
                            CancellationSignal cancellationSignal = r63Var.h;
                            if (i != -1) {
                                ?? obj = new Object();
                                obj.a = new u53(i5f.a(i), (byte) 2);
                                if (i == 0) {
                                    obj.a = new t53("activity is cancelled by the user.");
                                }
                                r73 r73Var = new r73(z1Var, obj, (byte) 0);
                                CredentialProviderPlayServicesImpl.Companion.getClass();
                                if (!f83.a(cancellationSignal)) {
                                    r73Var.invoke();
                                }
                                z2 = true;
                            }
                            if (!z2) {
                                if (intent == null) {
                                    CancellationSignal cancellationSignal2 = r63Var.h;
                                    CredentialProviderPlayServicesImpl.Companion.getClass();
                                    if (!f83.a(cancellationSignal2)) {
                                        Executor executor2 = r63Var.g;
                                        if (executor2 != null) {
                                            executor2.execute(new l63(r63Var, (byte) 1));
                                            return;
                                        } else {
                                            q46.e("executor");
                                            throw null;
                                        }
                                    }
                                    return;
                                }
                                int i3 = Build.VERSION.SDK_INT;
                                if (i3 >= 34) {
                                    d63Var = u4.c("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL", intent);
                                } else {
                                    Bundle bundleExtra = intent.getBundleExtra("android.service.credentials.extra.CREATE_CREDENTIAL_RESPONSE");
                                    if (bundleExtra == null || (string = bundleExtra.getString("androidx.credentials.provider.extra.CREATE_CREDENTIAL_RESPONSE_TYPE")) == null || (bundle2 = bundleExtra.getBundle("androidx.credentials.provider.extra.CREATE_CREDENTIAL_REQUEST_DATA")) == null) {
                                        d63Var = null;
                                    } else {
                                        d63Var = j4f.a(string, bundle2);
                                    }
                                }
                                if (d63Var != null) {
                                    CancellationSignal cancellationSignal3 = r63Var.h;
                                    CredentialProviderPlayServicesImpl.Companion.getClass();
                                    if (!f83.a(cancellationSignal3)) {
                                        Executor executor3 = r63Var.g;
                                        if (executor3 != null) {
                                            executor3.execute(new a03(r63Var, d63Var, (byte) 12));
                                            return;
                                        } else {
                                            q46.e("executor");
                                            throw null;
                                        }
                                    }
                                    return;
                                }
                                if (i3 >= 34) {
                                    a = u4.b(intent);
                                } else {
                                    int i4 = v53.a;
                                    Bundle bundleExtra2 = intent.getBundleExtra("android.service.credentials.extra.CREATE_CREDENTIAL_EXCEPTION");
                                    if (bundleExtra2 == null) {
                                        a = null;
                                    } else {
                                        String string2 = bundleExtra2.getString("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_TYPE");
                                        if (string2 != null) {
                                            a = o2f.a(bundleExtra2.getCharSequence("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_MESSAGE"), string2);
                                        } else {
                                            wo6.j("Bundle was missing exception type.");
                                            return;
                                        }
                                    }
                                }
                                CancellationSignal cancellationSignal4 = r63Var.h;
                                CredentialProviderPlayServicesImpl.Companion.getClass();
                                if (!f83.a(cancellationSignal4)) {
                                    Executor executor4 = r63Var.g;
                                    if (executor4 != null) {
                                        executor4.execute(new n63(r63Var, a, (byte) 1));
                                        return;
                                    } else {
                                        q46.e("executor");
                                        throw null;
                                    }
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    q46.e("callback");
                    throw null;
                }
                q46.e("executor");
                throw null;
            case 1:
                bundle.getClass();
                p63 p63Var2 = new p63(2, s73.a, n73.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, (byte) 1);
                q73 q73Var = (q73) this.b;
                if (!s73.b(bundle, p63Var2, q73Var.f(), q73Var.e(), q73Var.h)) {
                    int i5 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                    Intent intent2 = (Intent) bundle.getParcelable("RESULT_DATA");
                    boolean z4 = s73.c;
                    if (i5 != z4) {
                        Log.w("BeginSignIn", "Returned request code " + (z4 ? 1 : 0) + " which  does not match what was given " + i5);
                        return;
                    }
                    z1 z1Var2 = new z1(q73Var, (byte) 2);
                    CancellationSignal cancellationSignal5 = q73Var.h;
                    if (i != -1) {
                        ?? obj2 = new Object();
                        obj2.a = new v45(i5f.a(i), (byte) 2);
                        if (i == 0) {
                            obj2.a = new t45("activity is cancelled by the user.");
                        }
                        r73 r73Var2 = new r73(z1Var2, obj2, (byte) 1);
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!f83.a(cancellationSignal5)) {
                            r73Var2.invoke();
                            return;
                        }
                        return;
                    }
                    try {
                        aef.a(q73Var.e);
                        z45 d = q73Var.d(nwd.f(intent2));
                        CancellationSignal cancellationSignal6 = q73Var.h;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!f83.a(cancellationSignal6)) {
                            q73Var.f().execute(new a03(q73Var, d, (byte) 16));
                            return;
                        }
                        return;
                    } catch (cq e) {
                        ?? obj3 = new Object();
                        obj3.a = new v45(e.getMessage(), (byte) 2);
                        if (e.getStatusCode() == 16) {
                            obj3.a = new t45(e.getMessage());
                        } else if (s73.b.contains(Integer.valueOf(e.getStatusCode()))) {
                            obj3.a = new x45(e.getMessage());
                        }
                        CancellationSignal cancellationSignal7 = q73Var.h;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!f83.a(cancellationSignal7)) {
                            q73Var.f().execute(new a03(q73Var, (Object) obj3, (byte) 17));
                            return;
                        }
                        return;
                    } catch (w45 e2) {
                        CancellationSignal cancellationSignal8 = q73Var.h;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!f83.a(cancellationSignal8)) {
                            q73Var.f().execute(new p73(q73Var, e2, (byte) 1));
                            return;
                        }
                        return;
                    } catch (Throwable th) {
                        v45 v45Var = new v45(th.getMessage(), (byte) 2);
                        CancellationSignal cancellationSignal9 = q73Var.h;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!f83.a(cancellationSignal9)) {
                            q73Var.f().execute(new a03(q73Var, v45Var, (byte) 15));
                            return;
                        }
                        return;
                    }
                }
                return;
            case 2:
                bundle.getClass();
                p63 p63Var3 = new p63(2, s73.a, n73.class, "createCredentialExceptionTypeToException", "createCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/CreateCredentialException;", 0, (byte) 2);
                x73 x73Var = (x73) this.b;
                Executor executor5 = x73Var.g;
                if (executor5 != null) {
                    i73 i73Var2 = x73Var.f;
                    if (i73Var2 != null) {
                        if (!s73.b(bundle, p63Var3, executor5, i73Var2, x73Var.h)) {
                            int i6 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                            Intent intent3 = (Intent) bundle.getParcelable("RESULT_DATA");
                            boolean z5 = s73.c;
                            if (i6 != z5) {
                                Log.w("CreatePublicKey", "Returned request code " + (z5 ? 1 : 0) + " does not match what was given " + i6);
                                return;
                            }
                            z1 z1Var3 = new z1(x73Var, (byte) 3);
                            CancellationSignal cancellationSignal10 = x73Var.h;
                            if (i != -1) {
                                ?? obj4 = new Object();
                                obj4.a = new u53(i5f.a(i), (byte) 2);
                                if (i == 0) {
                                    obj4.a = new t53("activity is cancelled by the user.");
                                }
                                r73 r73Var3 = new r73(z1Var3, obj4, (byte) 0);
                                CredentialProviderPlayServicesImpl.Companion.getClass();
                                if (!f83.a(cancellationSignal10)) {
                                    r73Var3.invoke();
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
                                    f83 f83Var = CredentialProviderPlayServicesImpl.Companion;
                                    CancellationSignal cancellationSignal11 = x73Var.h;
                                    f83Var.getClass();
                                    if (!f83.a(cancellationSignal11)) {
                                        Executor executor6 = x73Var.g;
                                        if (executor6 != null) {
                                            executor6.execute(new v73(x73Var, (byte) 1));
                                            return;
                                        } else {
                                            q46.e("executor");
                                            throw null;
                                        }
                                    }
                                    return;
                                }
                                lf9 lf9Var = (lf9) wmf.a(bArr, lf9.CREATOR);
                                lf9Var.getClass();
                                LinkedHashMap linkedHashMap = mf9.a;
                                x70 x70Var = lf9Var.d;
                                x70 x70Var2 = x70Var;
                                if (x70Var == null) {
                                    x70 x70Var3 = lf9Var.e;
                                    x70Var2 = x70Var3;
                                    if (x70Var3 == null) {
                                        x70 x70Var4 = lf9Var.f;
                                        x70Var2 = x70Var4;
                                        if (x70Var4 == null) {
                                            w5c.h("No response set.");
                                            return;
                                        }
                                    }
                                }
                                if (x70Var2 instanceof w70) {
                                    w70 w70Var = (w70) x70Var2;
                                    sb4 sb4Var = w70Var.a;
                                    sb4Var.getClass();
                                    h1 h1Var = (h1) mf9.a.get(sb4Var);
                                    String str = w70Var.b;
                                    if (h1Var == null) {
                                        v53Var = new s63(new h1((byte) 26), y50.i("unknown fido gms exception - ", str));
                                    } else if (sb4Var == sb4.NOT_ALLOWED_ERR && str != null && dxb.f(0, 2, str, "Unable to get sync account") >= 0) {
                                        v53Var = new t53("Passkey registration was cancelled by the user.");
                                    } else {
                                        v53Var = new s63(h1Var, str);
                                    }
                                } else {
                                    v53Var = null;
                                }
                                if (v53Var != null) {
                                    CancellationSignal cancellationSignal12 = x73Var.h;
                                    CredentialProviderPlayServicesImpl.Companion.getClass();
                                    if (!f83.a(cancellationSignal12)) {
                                        Executor executor7 = x73Var.g;
                                        if (executor7 != null) {
                                            executor7.execute(new w73(x73Var, v53Var, (byte) 1));
                                            return;
                                        } else {
                                            q46.e("executor");
                                            throw null;
                                        }
                                    }
                                    return;
                                }
                                try {
                                    u63 e3 = x73.e(lf9Var);
                                    CancellationSignal cancellationSignal13 = x73Var.h;
                                    CredentialProviderPlayServicesImpl.Companion.getClass();
                                    if (!f83.a(cancellationSignal13)) {
                                        Executor executor8 = x73Var.g;
                                        if (executor8 != null) {
                                            executor8.execute(new a03(x73Var, e3, (byte) 19));
                                            return;
                                        } else {
                                            q46.e("executor");
                                            throw null;
                                        }
                                    }
                                    return;
                                } catch (JSONException e4) {
                                    CancellationSignal cancellationSignal14 = x73Var.h;
                                    CredentialProviderPlayServicesImpl.Companion.getClass();
                                    if (!f83.a(cancellationSignal14)) {
                                        Executor executor9 = x73Var.g;
                                        if (executor9 != null) {
                                            executor9.execute(new t73(x73Var, e4, (byte) 0));
                                            return;
                                        } else {
                                            q46.e("executor");
                                            throw null;
                                        }
                                    }
                                    return;
                                } catch (Throwable th2) {
                                    CancellationSignal cancellationSignal15 = x73Var.h;
                                    CredentialProviderPlayServicesImpl.Companion.getClass();
                                    if (!f83.a(cancellationSignal15)) {
                                        Executor executor10 = x73Var.g;
                                        if (executor10 != null) {
                                            executor10.execute(new u73(x73Var, th2, (byte) 0));
                                            return;
                                        } else {
                                            q46.e("executor");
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
                    q46.e("callback");
                    throw null;
                }
                q46.e("executor");
                throw null;
            case 3:
                bundle.getClass();
                p63 p63Var4 = new p63(2, s73.a, n73.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, (byte) 3);
                c83 c83Var = (c83) this.b;
                Executor executor11 = c83Var.g;
                if (executor11 != null) {
                    i73 i73Var3 = c83Var.f;
                    if (i73Var3 != null) {
                        if (!s73.b(bundle, p63Var4, executor11, i73Var3, c83Var.h)) {
                            int i7 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                            Intent intent4 = (Intent) ije.a(bundle);
                            Executor executor12 = c83Var.g;
                            if (executor12 != null) {
                                i73 i73Var4 = c83Var.f;
                                if (i73Var4 != null) {
                                    gmf.a(i7, i, intent4, executor12, i73Var4, c83Var.h);
                                    return;
                                } else {
                                    q46.e("callback");
                                    throw null;
                                }
                            }
                            q46.e("executor");
                            throw null;
                        }
                        return;
                    }
                    q46.e("callback");
                    throw null;
                }
                q46.e("executor");
                throw null;
            case 4:
                bundle.getClass();
                p63 p63Var5 = new p63(2, s73.a, n73.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, (byte) 4);
                u45 u45Var = (u45) this.b;
                Executor executor13 = u45Var.g;
                if (executor13 != null) {
                    i73 i73Var5 = u45Var.f;
                    if (i73Var5 != null) {
                        if (!s73.b(bundle, p63Var5, executor13, i73Var5, u45Var.h)) {
                            int i8 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                            Intent intent5 = (Intent) ije.a(bundle);
                            Executor executor14 = u45Var.g;
                            if (executor14 != null) {
                                i73 i73Var6 = u45Var.f;
                                if (i73Var6 != null) {
                                    gmf.a(i8, i, intent5, executor14, i73Var6, u45Var.h);
                                    return;
                                } else {
                                    q46.e("callback");
                                    throw null;
                                }
                            }
                            q46.e("executor");
                            throw null;
                        }
                        return;
                    }
                    q46.e("callback");
                    throw null;
                }
                q46.e("executor");
                throw null;
            default:
                k27 k27Var = (k27) ((WeakReference) this.b).get();
                if (k27Var != null && bundle != null) {
                    synchronized (k27Var.b) {
                        za7 za7Var = k27Var.e;
                        IBinder binder = bundle.getBinder("android.support.v4.media.session.EXTRA_BINDER");
                        int i9 = pa7.b;
                        if (binder == null) {
                            yw5Var = null;
                        } else {
                            IInterface queryLocalInterface = binder.queryLocalInterface("android.support.v4.media.session.IMediaSession");
                            if (queryLocalInterface != null && (queryLocalInterface instanceof yw5)) {
                                yw5Var = (yw5) queryLocalInterface;
                            } else {
                                ?? obj5 = new Object();
                                obj5.a = binder;
                                yw5Var = obj5;
                            }
                        }
                        za7Var.b(yw5Var);
                        k27Var.e.c(we8.a(bundle));
                        ArrayList arrayList = k27Var.c;
                        if (k27Var.e.a() != null) {
                            Iterator it = arrayList.iterator();
                            if (!it.hasNext()) {
                                arrayList.clear();
                            } else if (it.next() != null) {
                                w5c.o();
                            } else {
                                k27Var.d.put(null, new h27());
                                throw null;
                            }
                        }
                    }
                    return;
                }
                return;
        }
    }

    public q63(s73 s73Var, Handler handler, byte b) {
        super(handler);
        this.a = b;
        this.b = s73Var;
    }
}
