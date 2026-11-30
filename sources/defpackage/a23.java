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
public final class a23 extends ResultReceiver {
    public final byte a;
    public final Object b;

    public a23(er6 er6Var) {
        super(null);
        this.a = (byte) 5;
        this.b = new WeakReference(er6Var);
    }

    @Override
    public final void onReceiveResult(int i, Bundle bundle) {
        n13 n13Var;
        String string;
        Bundle bundle2;
        g13 a;
        boolean z;
        byte[] bArr;
        g13 g13Var;
        qm5 qm5Var;
        boolean z2 = false;
        switch (this.a) {
            case 0:
                bundle.getClass();
                z13 z13Var = new z13(2, b33.a, w23.class, "createCredentialExceptionTypeToException", "createCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/CreateCredentialException;", 0, (byte) 0);
                b23 b23Var = (b23) this.b;
                Executor executor = b23Var.g;
                if (executor != null) {
                    s23 s23Var = b23Var.f;
                    if (s23Var != null) {
                        if (!b33.b(bundle, z13Var, executor, s23Var, b23Var.h)) {
                            int i2 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                            Intent intent = (Intent) izd.a(bundle);
                            boolean z3 = b33.c;
                            if (i2 != z3) {
                                Log.w("CreatePublicKey", "Returned request code " + (z3 ? 1 : 0) + " does not match what was given " + i2);
                                return;
                            }
                            a2 a2Var = new a2(b23Var, (byte) 1);
                            CancellationSignal cancellationSignal = b23Var.h;
                            if (i != -1) {
                                ?? obj = new Object();
                                obj.a = new f13(ike.a(i), (byte) 2);
                                if (i == 0) {
                                    obj.a = new e13("activity is cancelled by the user.");
                                }
                                a33 a33Var = new a33(a2Var, obj, (byte) 0);
                                CredentialProviderPlayServicesImpl.Companion.getClass();
                                if (!o33.a(cancellationSignal)) {
                                    a33Var.invoke();
                                }
                                z2 = true;
                            }
                            if (!z2) {
                                if (intent == null) {
                                    CancellationSignal cancellationSignal2 = b23Var.h;
                                    CredentialProviderPlayServicesImpl.Companion.getClass();
                                    if (!o33.a(cancellationSignal2)) {
                                        Executor executor2 = b23Var.g;
                                        if (executor2 != null) {
                                            executor2.execute(new v13(b23Var, (byte) 1));
                                            return;
                                        } else {
                                            xt5.e("executor");
                                            throw null;
                                        }
                                    }
                                    return;
                                }
                                int i3 = Build.VERSION.SDK_INT;
                                if (i3 >= 34) {
                                    n13Var = u4.b("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL", intent);
                                } else {
                                    Bundle bundleExtra = intent.getBundleExtra("android.service.credentials.extra.CREATE_CREDENTIAL_RESPONSE");
                                    if (bundleExtra == null || (string = bundleExtra.getString("androidx.credentials.provider.extra.CREATE_CREDENTIAL_RESPONSE_TYPE")) == null || (bundle2 = bundleExtra.getBundle("androidx.credentials.provider.extra.CREATE_CREDENTIAL_REQUEST_DATA")) == null) {
                                        n13Var = null;
                                    } else {
                                        n13Var = lje.a(string, bundle2);
                                    }
                                }
                                if (n13Var != null) {
                                    CancellationSignal cancellationSignal3 = b23Var.h;
                                    CredentialProviderPlayServicesImpl.Companion.getClass();
                                    if (!o33.a(cancellationSignal3)) {
                                        Executor executor3 = b23Var.g;
                                        if (executor3 != null) {
                                            executor3.execute(new mv2(b23Var, n13Var, (byte) 12));
                                            return;
                                        } else {
                                            xt5.e("executor");
                                            throw null;
                                        }
                                    }
                                    return;
                                }
                                if (i3 >= 34) {
                                    a = u4.a(intent);
                                } else {
                                    int i4 = g13.a;
                                    Bundle bundleExtra2 = intent.getBundleExtra("android.service.credentials.extra.CREATE_CREDENTIAL_EXCEPTION");
                                    if (bundleExtra2 == null) {
                                        a = null;
                                    } else {
                                        String string2 = bundleExtra2.getString("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_TYPE");
                                        if (string2 != null) {
                                            a = x8e.a(bundleExtra2.getCharSequence("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_MESSAGE"), string2);
                                        } else {
                                            wd6.i("Bundle was missing exception type.");
                                            return;
                                        }
                                    }
                                }
                                CancellationSignal cancellationSignal4 = b23Var.h;
                                CredentialProviderPlayServicesImpl.Companion.getClass();
                                if (!o33.a(cancellationSignal4)) {
                                    Executor executor4 = b23Var.g;
                                    if (executor4 != null) {
                                        executor4.execute(new x13(b23Var, a, (byte) 1));
                                        return;
                                    } else {
                                        xt5.e("executor");
                                        throw null;
                                    }
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    xt5.e("callback");
                    throw null;
                }
                xt5.e("executor");
                throw null;
            case 1:
                bundle.getClass();
                z13 z13Var2 = new z13(2, b33.a, w23.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, (byte) 1);
                z23 z23Var = (z23) this.b;
                if (!b33.b(bundle, z13Var2, z23Var.f(), z23Var.e(), z23Var.h)) {
                    int i5 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                    Intent intent2 = (Intent) bundle.getParcelable("RESULT_DATA");
                    boolean z4 = b33.c;
                    if (i5 != z4) {
                        Log.w("BeginSignIn", "Returned request code " + (z4 ? 1 : 0) + " which  does not match what was given " + i5);
                        return;
                    }
                    a2 a2Var2 = new a2(z23Var, (byte) 2);
                    CancellationSignal cancellationSignal5 = z23Var.h;
                    if (i != -1) {
                        ?? obj2 = new Object();
                        obj2.a = new pw4(ike.a(i), (byte) 2);
                        if (i == 0) {
                            obj2.a = new nw4("activity is cancelled by the user.");
                        }
                        a33 a33Var2 = new a33(a2Var2, obj2, (byte) 1);
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!o33.a(cancellationSignal5)) {
                            a33Var2.invoke();
                            return;
                        }
                        return;
                    }
                    try {
                        iue.a(z23Var.e);
                        tw4 d = z23Var.d(xcd.f(intent2));
                        CancellationSignal cancellationSignal6 = z23Var.h;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!o33.a(cancellationSignal6)) {
                            z23Var.f().execute(new mv2(z23Var, d, (byte) 16));
                            return;
                        }
                        return;
                    } catch (ao e) {
                        ?? obj3 = new Object();
                        obj3.a = new pw4(e.getMessage(), (byte) 2);
                        if (e.getStatusCode() == 16) {
                            obj3.a = new nw4(e.getMessage());
                        } else if (b33.b.contains(Integer.valueOf(e.getStatusCode()))) {
                            obj3.a = new rw4(e.getMessage());
                        }
                        CancellationSignal cancellationSignal7 = z23Var.h;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!o33.a(cancellationSignal7)) {
                            z23Var.f().execute(new mv2(z23Var, (Object) obj3, (byte) 17));
                            return;
                        }
                        return;
                    } catch (qw4 e2) {
                        CancellationSignal cancellationSignal8 = z23Var.h;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!o33.a(cancellationSignal8)) {
                            z23Var.f().execute(new y23(z23Var, e2, (byte) 1));
                            return;
                        }
                        return;
                    } catch (Throwable th) {
                        pw4 pw4Var = new pw4(th.getMessage(), (byte) 2);
                        CancellationSignal cancellationSignal9 = z23Var.h;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!o33.a(cancellationSignal9)) {
                            z23Var.f().execute(new mv2(z23Var, pw4Var, (byte) 15));
                            return;
                        }
                        return;
                    }
                }
                return;
            case 2:
                bundle.getClass();
                z13 z13Var3 = new z13(2, b33.a, w23.class, "createCredentialExceptionTypeToException", "createCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/CreateCredentialException;", 0, (byte) 2);
                g33 g33Var = (g33) this.b;
                Executor executor5 = g33Var.g;
                if (executor5 != null) {
                    s23 s23Var2 = g33Var.f;
                    if (s23Var2 != null) {
                        if (!b33.b(bundle, z13Var3, executor5, s23Var2, g33Var.h)) {
                            int i6 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                            Intent intent3 = (Intent) bundle.getParcelable("RESULT_DATA");
                            boolean z5 = b33.c;
                            if (i6 != z5) {
                                Log.w("CreatePublicKey", "Returned request code " + (z5 ? 1 : 0) + " does not match what was given " + i6);
                                return;
                            }
                            a2 a2Var3 = new a2(g33Var, (byte) 3);
                            CancellationSignal cancellationSignal10 = g33Var.h;
                            if (i != -1) {
                                ?? obj4 = new Object();
                                obj4.a = new f13(ike.a(i), (byte) 2);
                                if (i == 0) {
                                    obj4.a = new e13("activity is cancelled by the user.");
                                }
                                a33 a33Var3 = new a33(a2Var3, obj4, (byte) 0);
                                CredentialProviderPlayServicesImpl.Companion.getClass();
                                if (!o33.a(cancellationSignal10)) {
                                    a33Var3.invoke();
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
                                    o33 o33Var = CredentialProviderPlayServicesImpl.Companion;
                                    CancellationSignal cancellationSignal11 = g33Var.h;
                                    o33Var.getClass();
                                    if (!o33.a(cancellationSignal11)) {
                                        Executor executor6 = g33Var.g;
                                        if (executor6 != null) {
                                            executor6.execute(new e33(g33Var, (byte) 1));
                                            return;
                                        } else {
                                            xt5.e("executor");
                                            throw null;
                                        }
                                    }
                                    return;
                                }
                                j19 j19Var = (j19) v2f.a(bArr, j19.CREATOR);
                                j19Var.getClass();
                                LinkedHashMap linkedHashMap = k19.a;
                                c4 c4Var = j19Var.d;
                                c4 c4Var2 = c4Var;
                                if (c4Var == null) {
                                    c4 c4Var3 = j19Var.e;
                                    c4Var2 = c4Var3;
                                    if (c4Var3 == null) {
                                        c4 c4Var4 = j19Var.f;
                                        c4Var2 = c4Var4;
                                        if (c4Var4 == null) {
                                            llb.g("No response set.");
                                            return;
                                        }
                                    }
                                }
                                if (c4Var2 instanceof c50) {
                                    c50 c50Var = (c50) c4Var2;
                                    c54 c54Var = c50Var.a;
                                    c54Var.getClass();
                                    i1 i1Var = (i1) k19.a.get(c54Var);
                                    String str = c50Var.b;
                                    if (i1Var == null) {
                                        g13Var = new c23(new i1((byte) 26), b00.i("unknown fido gms exception - ", str));
                                    } else if (c54Var == c54.NOT_ALLOWED_ERR && str != null && bhb.f(0, 2, str, "Unable to get sync account") >= 0) {
                                        g13Var = new e13("Passkey registration was cancelled by the user.");
                                    } else {
                                        g13Var = new c23(i1Var, str);
                                    }
                                } else {
                                    g13Var = null;
                                }
                                if (g13Var != null) {
                                    CancellationSignal cancellationSignal12 = g33Var.h;
                                    CredentialProviderPlayServicesImpl.Companion.getClass();
                                    if (!o33.a(cancellationSignal12)) {
                                        Executor executor7 = g33Var.g;
                                        if (executor7 != null) {
                                            executor7.execute(new f33(g33Var, g13Var, (byte) 1));
                                            return;
                                        } else {
                                            xt5.e("executor");
                                            throw null;
                                        }
                                    }
                                    return;
                                }
                                try {
                                    e23 e3 = g33.e(j19Var);
                                    CancellationSignal cancellationSignal13 = g33Var.h;
                                    CredentialProviderPlayServicesImpl.Companion.getClass();
                                    if (!o33.a(cancellationSignal13)) {
                                        Executor executor8 = g33Var.g;
                                        if (executor8 != null) {
                                            executor8.execute(new mv2(g33Var, e3, (byte) 19));
                                            return;
                                        } else {
                                            xt5.e("executor");
                                            throw null;
                                        }
                                    }
                                    return;
                                } catch (JSONException e4) {
                                    CancellationSignal cancellationSignal14 = g33Var.h;
                                    CredentialProviderPlayServicesImpl.Companion.getClass();
                                    if (!o33.a(cancellationSignal14)) {
                                        Executor executor9 = g33Var.g;
                                        if (executor9 != null) {
                                            executor9.execute(new c33(g33Var, e4, (byte) 0));
                                            return;
                                        } else {
                                            xt5.e("executor");
                                            throw null;
                                        }
                                    }
                                    return;
                                } catch (Throwable th2) {
                                    CancellationSignal cancellationSignal15 = g33Var.h;
                                    CredentialProviderPlayServicesImpl.Companion.getClass();
                                    if (!o33.a(cancellationSignal15)) {
                                        Executor executor10 = g33Var.g;
                                        if (executor10 != null) {
                                            executor10.execute(new d33(g33Var, th2, (byte) 0));
                                            return;
                                        } else {
                                            xt5.e("executor");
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
                    xt5.e("callback");
                    throw null;
                }
                xt5.e("executor");
                throw null;
            case 3:
                bundle.getClass();
                z13 z13Var4 = new z13(2, b33.a, w23.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, (byte) 3);
                l33 l33Var = (l33) this.b;
                Executor executor11 = l33Var.g;
                if (executor11 != null) {
                    s23 s23Var3 = l33Var.f;
                    if (s23Var3 != null) {
                        if (!b33.b(bundle, z13Var4, executor11, s23Var3, l33Var.h)) {
                            int i7 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                            Intent intent4 = (Intent) izd.a(bundle);
                            Executor executor12 = l33Var.g;
                            if (executor12 != null) {
                                s23 s23Var4 = l33Var.f;
                                if (s23Var4 != null) {
                                    d2f.a(i7, i, intent4, executor12, s23Var4, l33Var.h);
                                    return;
                                } else {
                                    xt5.e("callback");
                                    throw null;
                                }
                            }
                            xt5.e("executor");
                            throw null;
                        }
                        return;
                    }
                    xt5.e("callback");
                    throw null;
                }
                xt5.e("executor");
                throw null;
            case 4:
                bundle.getClass();
                z13 z13Var5 = new z13(2, b33.a, w23.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, (byte) 4);
                ow4 ow4Var = (ow4) this.b;
                Executor executor13 = ow4Var.g;
                if (executor13 != null) {
                    s23 s23Var5 = ow4Var.f;
                    if (s23Var5 != null) {
                        if (!b33.b(bundle, z13Var5, executor13, s23Var5, ow4Var.h)) {
                            int i8 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                            Intent intent5 = (Intent) izd.a(bundle);
                            Executor executor14 = ow4Var.g;
                            if (executor14 != null) {
                                s23 s23Var6 = ow4Var.f;
                                if (s23Var6 != null) {
                                    d2f.a(i8, i, intent5, executor14, s23Var6, ow4Var.h);
                                    return;
                                } else {
                                    xt5.e("callback");
                                    throw null;
                                }
                            }
                            xt5.e("executor");
                            throw null;
                        }
                        return;
                    }
                    xt5.e("callback");
                    throw null;
                }
                xt5.e("executor");
                throw null;
            default:
                er6 er6Var = (er6) ((WeakReference) this.b).get();
                if (er6Var != null && bundle != null) {
                    synchronized (er6Var.b) {
                        uz6 uz6Var = er6Var.e;
                        IBinder binder = bundle.getBinder("android.support.v4.media.session.EXTRA_BINDER");
                        int i9 = kz6.b;
                        if (binder == null) {
                            qm5Var = null;
                        } else {
                            IInterface queryLocalInterface = binder.queryLocalInterface("android.support.v4.media.session.IMediaSession");
                            if (queryLocalInterface != null && (queryLocalInterface instanceof qm5)) {
                                qm5Var = (qm5) queryLocalInterface;
                            } else {
                                ?? obj5 = new Object();
                                obj5.a = binder;
                                qm5Var = obj5;
                            }
                        }
                        uz6Var.b(qm5Var);
                        er6Var.e.c(g18.b(bundle));
                        ArrayList arrayList = er6Var.c;
                        if (er6Var.e.a() != null) {
                            Iterator it = arrayList.iterator();
                            if (!it.hasNext()) {
                                arrayList.clear();
                            } else if (it.next() != null) {
                                fhc.d();
                            } else {
                                er6Var.d.put(null, new br6());
                                throw null;
                            }
                        }
                    }
                    return;
                }
                return;
        }
    }

    public a23(b33 b33Var, Handler handler, byte b) {
        super(handler);
        this.a = b;
        this.b = b33Var;
    }
}
