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
public final class u23 extends ResultReceiver {
    public final byte a;
    public final Object b;

    public u23(bs6 bs6Var) {
        super(null);
        this.a = (byte) 5;
        this.b = new WeakReference(bs6Var);
    }

    @Override
    public final void onReceiveResult(int i, Bundle bundle) {
        h23 h23Var;
        String string;
        Bundle bundle2;
        z13 a;
        boolean z;
        byte[] bArr;
        z13 z13Var;
        nn5 nn5Var;
        boolean z2 = false;
        switch (this.a) {
            case 0:
                bundle.getClass();
                t23 t23Var = new t23(2, v33.a, q33.class, "createCredentialExceptionTypeToException", "createCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/CreateCredentialException;", 0, (byte) 0);
                v23 v23Var = (v23) this.b;
                Executor executor = v23Var.g;
                if (executor != null) {
                    l33 l33Var = v23Var.f;
                    if (l33Var != null) {
                        if (!v33.b(bundle, t23Var, executor, l33Var, v23Var.h)) {
                            int i2 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                            Intent intent = (Intent) q0e.a(bundle);
                            boolean z3 = v33.c;
                            if (i2 != z3) {
                                Log.w("CreatePublicKey", "Returned request code " + (z3 ? 1 : 0) + " does not match what was given " + i2);
                                return;
                            }
                            a2 a2Var = new a2(v23Var, (byte) 1);
                            CancellationSignal cancellationSignal = v23Var.h;
                            if (i != -1) {
                                ?? obj = new Object();
                                obj.a = new y13(qle.a(i), (byte) 2);
                                if (i == 0) {
                                    obj.a = new x13("activity is cancelled by the user.");
                                }
                                u33 u33Var = new u33(a2Var, obj, (byte) 0);
                                CredentialProviderPlayServicesImpl.Companion.getClass();
                                if (!j43.a(cancellationSignal)) {
                                    u33Var.invoke();
                                }
                                z2 = true;
                            }
                            if (!z2) {
                                if (intent == null) {
                                    CancellationSignal cancellationSignal2 = v23Var.h;
                                    CredentialProviderPlayServicesImpl.Companion.getClass();
                                    if (!j43.a(cancellationSignal2)) {
                                        Executor executor2 = v23Var.g;
                                        if (executor2 != null) {
                                            executor2.execute(new p23(v23Var, (byte) 1));
                                            return;
                                        } else {
                                            uu5.e("executor");
                                            throw null;
                                        }
                                    }
                                    return;
                                }
                                int i3 = Build.VERSION.SDK_INT;
                                if (i3 >= 34) {
                                    h23Var = u4.b("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL", intent);
                                } else {
                                    Bundle bundleExtra = intent.getBundleExtra("android.service.credentials.extra.CREATE_CREDENTIAL_RESPONSE");
                                    if (bundleExtra == null || (string = bundleExtra.getString("androidx.credentials.provider.extra.CREATE_CREDENTIAL_RESPONSE_TYPE")) == null || (bundle2 = bundleExtra.getBundle("androidx.credentials.provider.extra.CREATE_CREDENTIAL_REQUEST_DATA")) == null) {
                                        h23Var = null;
                                    } else {
                                        h23Var = uke.a(string, bundle2);
                                    }
                                }
                                if (h23Var != null) {
                                    CancellationSignal cancellationSignal3 = v23Var.h;
                                    CredentialProviderPlayServicesImpl.Companion.getClass();
                                    if (!j43.a(cancellationSignal3)) {
                                        Executor executor3 = v23Var.g;
                                        if (executor3 != null) {
                                            executor3.execute(new fw2(v23Var, h23Var, (byte) 11));
                                            return;
                                        } else {
                                            uu5.e("executor");
                                            throw null;
                                        }
                                    }
                                    return;
                                }
                                if (i3 >= 34) {
                                    a = u4.a(intent);
                                } else {
                                    int i4 = z13.a;
                                    Bundle bundleExtra2 = intent.getBundleExtra("android.service.credentials.extra.CREATE_CREDENTIAL_EXCEPTION");
                                    if (bundleExtra2 == null) {
                                        a = null;
                                    } else {
                                        String string2 = bundleExtra2.getString("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_TYPE");
                                        if (string2 != null) {
                                            a = fje.a(bundleExtra2.getCharSequence("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_MESSAGE"), string2);
                                        } else {
                                            te6.i("Bundle was missing exception type.");
                                            return;
                                        }
                                    }
                                }
                                CancellationSignal cancellationSignal4 = v23Var.h;
                                CredentialProviderPlayServicesImpl.Companion.getClass();
                                if (!j43.a(cancellationSignal4)) {
                                    Executor executor4 = v23Var.g;
                                    if (executor4 != null) {
                                        executor4.execute(new r23(v23Var, a, (byte) 1));
                                        return;
                                    } else {
                                        uu5.e("executor");
                                        throw null;
                                    }
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    uu5.e("callback");
                    throw null;
                }
                uu5.e("executor");
                throw null;
            case 1:
                bundle.getClass();
                t23 t23Var2 = new t23(2, v33.a, q33.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, (byte) 1);
                t33 t33Var = (t33) this.b;
                if (!v33.b(bundle, t23Var2, t33Var.f(), t33Var.e(), t33Var.h)) {
                    int i5 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                    Intent intent2 = (Intent) bundle.getParcelable("RESULT_DATA");
                    boolean z4 = v33.c;
                    if (i5 != z4) {
                        Log.w("BeginSignIn", "Returned request code " + (z4 ? 1 : 0) + " which  does not match what was given " + i5);
                        return;
                    }
                    a2 a2Var2 = new a2(t33Var, (byte) 2);
                    CancellationSignal cancellationSignal5 = t33Var.h;
                    if (i != -1) {
                        ?? obj2 = new Object();
                        obj2.a = new lx4(qle.a(i), (byte) 2);
                        if (i == 0) {
                            obj2.a = new jx4("activity is cancelled by the user.");
                        }
                        u33 u33Var2 = new u33(a2Var2, obj2, (byte) 1);
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!j43.a(cancellationSignal5)) {
                            u33Var2.invoke();
                            return;
                        }
                        return;
                    }
                    try {
                        mve.a(t33Var.e);
                        px4 d = t33Var.d(aed.f(intent2));
                        CancellationSignal cancellationSignal6 = t33Var.h;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!j43.a(cancellationSignal6)) {
                            t33Var.f().execute(new fw2(t33Var, d, (byte) 15));
                            return;
                        }
                        return;
                    } catch (mx4 e) {
                        CancellationSignal cancellationSignal7 = t33Var.h;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!j43.a(cancellationSignal7)) {
                            t33Var.f().execute(new s33(t33Var, e, (byte) 1));
                            return;
                        }
                        return;
                    } catch (zn e2) {
                        ?? obj3 = new Object();
                        obj3.a = new lx4(e2.getMessage(), (byte) 2);
                        if (e2.getStatusCode() == 16) {
                            obj3.a = new jx4(e2.getMessage());
                        } else if (v33.b.contains(Integer.valueOf(e2.getStatusCode()))) {
                            obj3.a = new nx4(e2.getMessage());
                        }
                        CancellationSignal cancellationSignal8 = t33Var.h;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!j43.a(cancellationSignal8)) {
                            t33Var.f().execute(new fw2(t33Var, (Object) obj3, (byte) 16));
                            return;
                        }
                        return;
                    } catch (Throwable th) {
                        lx4 lx4Var = new lx4(th.getMessage(), (byte) 2);
                        CancellationSignal cancellationSignal9 = t33Var.h;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!j43.a(cancellationSignal9)) {
                            t33Var.f().execute(new fw2(t33Var, lx4Var, (byte) 14));
                            return;
                        }
                        return;
                    }
                }
                return;
            case 2:
                bundle.getClass();
                t23 t23Var3 = new t23(2, v33.a, q33.class, "createCredentialExceptionTypeToException", "createCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/CreateCredentialException;", 0, (byte) 2);
                a43 a43Var = (a43) this.b;
                Executor executor5 = a43Var.g;
                if (executor5 != null) {
                    l33 l33Var2 = a43Var.f;
                    if (l33Var2 != null) {
                        if (!v33.b(bundle, t23Var3, executor5, l33Var2, a43Var.h)) {
                            int i6 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                            Intent intent3 = (Intent) bundle.getParcelable("RESULT_DATA");
                            boolean z5 = v33.c;
                            if (i6 != z5) {
                                Log.w("CreatePublicKey", "Returned request code " + (z5 ? 1 : 0) + " does not match what was given " + i6);
                                return;
                            }
                            a2 a2Var3 = new a2(a43Var, (byte) 3);
                            CancellationSignal cancellationSignal10 = a43Var.h;
                            if (i != -1) {
                                ?? obj4 = new Object();
                                obj4.a = new y13(qle.a(i), (byte) 2);
                                if (i == 0) {
                                    obj4.a = new x13("activity is cancelled by the user.");
                                }
                                u33 u33Var3 = new u33(a2Var3, obj4, (byte) 0);
                                CredentialProviderPlayServicesImpl.Companion.getClass();
                                if (!j43.a(cancellationSignal10)) {
                                    u33Var3.invoke();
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
                                    j43 j43Var = CredentialProviderPlayServicesImpl.Companion;
                                    CancellationSignal cancellationSignal11 = a43Var.h;
                                    j43Var.getClass();
                                    if (!j43.a(cancellationSignal11)) {
                                        Executor executor6 = a43Var.g;
                                        if (executor6 != null) {
                                            executor6.execute(new y33(a43Var, (byte) 1));
                                            return;
                                        } else {
                                            uu5.e("executor");
                                            throw null;
                                        }
                                    }
                                    return;
                                }
                                n29 n29Var = (n29) b4f.a(bArr, n29.CREATOR);
                                n29Var.getClass();
                                LinkedHashMap linkedHashMap = o29.a;
                                c4 c4Var = n29Var.d;
                                c4 c4Var2 = c4Var;
                                if (c4Var == null) {
                                    c4 c4Var3 = n29Var.e;
                                    c4Var2 = c4Var3;
                                    if (c4Var3 == null) {
                                        c4 c4Var4 = n29Var.f;
                                        c4Var2 = c4Var4;
                                        if (c4Var4 == null) {
                                            rmb.g("No response set.");
                                            return;
                                        }
                                    }
                                }
                                if (c4Var2 instanceof m50) {
                                    m50 m50Var = (m50) c4Var2;
                                    x54 x54Var = m50Var.a;
                                    x54Var.getClass();
                                    i1 i1Var = (i1) o29.a.get(x54Var);
                                    String str = m50Var.b;
                                    if (i1Var == null) {
                                        z13Var = new w23(new i1((byte) 26), m00.i("unknown fido gms exception - ", str));
                                    } else if (x54Var == x54.NOT_ALLOWED_ERR && str != null && hib.f(0, 2, str, "Unable to get sync account") >= 0) {
                                        z13Var = new x13("Passkey registration was cancelled by the user.");
                                    } else {
                                        z13Var = new w23(i1Var, str);
                                    }
                                } else {
                                    z13Var = null;
                                }
                                if (z13Var != null) {
                                    CancellationSignal cancellationSignal12 = a43Var.h;
                                    CredentialProviderPlayServicesImpl.Companion.getClass();
                                    if (!j43.a(cancellationSignal12)) {
                                        Executor executor7 = a43Var.g;
                                        if (executor7 != null) {
                                            executor7.execute(new z33(a43Var, z13Var, (byte) 1));
                                            return;
                                        } else {
                                            uu5.e("executor");
                                            throw null;
                                        }
                                    }
                                    return;
                                }
                                try {
                                    y23 e3 = a43.e(n29Var);
                                    CancellationSignal cancellationSignal13 = a43Var.h;
                                    CredentialProviderPlayServicesImpl.Companion.getClass();
                                    if (!j43.a(cancellationSignal13)) {
                                        Executor executor8 = a43Var.g;
                                        if (executor8 != null) {
                                            executor8.execute(new fw2(a43Var, e3, (byte) 18));
                                            return;
                                        } else {
                                            uu5.e("executor");
                                            throw null;
                                        }
                                    }
                                    return;
                                } catch (JSONException e4) {
                                    CancellationSignal cancellationSignal14 = a43Var.h;
                                    CredentialProviderPlayServicesImpl.Companion.getClass();
                                    if (!j43.a(cancellationSignal14)) {
                                        Executor executor9 = a43Var.g;
                                        if (executor9 != null) {
                                            executor9.execute(new w33(a43Var, e4, (byte) 0));
                                            return;
                                        } else {
                                            uu5.e("executor");
                                            throw null;
                                        }
                                    }
                                    return;
                                } catch (Throwable th2) {
                                    CancellationSignal cancellationSignal15 = a43Var.h;
                                    CredentialProviderPlayServicesImpl.Companion.getClass();
                                    if (!j43.a(cancellationSignal15)) {
                                        Executor executor10 = a43Var.g;
                                        if (executor10 != null) {
                                            executor10.execute(new x33(a43Var, th2, (byte) 0));
                                            return;
                                        } else {
                                            uu5.e("executor");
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
                    uu5.e("callback");
                    throw null;
                }
                uu5.e("executor");
                throw null;
            case 3:
                bundle.getClass();
                t23 t23Var4 = new t23(2, v33.a, q33.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, (byte) 3);
                g43 g43Var = (g43) this.b;
                Executor executor11 = g43Var.g;
                if (executor11 != null) {
                    l33 l33Var3 = g43Var.f;
                    if (l33Var3 != null) {
                        if (!v33.b(bundle, t23Var4, executor11, l33Var3, g43Var.h)) {
                            int i7 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                            Intent intent4 = (Intent) q0e.a(bundle);
                            Executor executor12 = g43Var.g;
                            if (executor12 != null) {
                                l33 l33Var4 = g43Var.f;
                                if (l33Var4 != null) {
                                    h3f.a(i7, i, intent4, executor12, l33Var4, g43Var.h);
                                    return;
                                } else {
                                    uu5.e("callback");
                                    throw null;
                                }
                            }
                            uu5.e("executor");
                            throw null;
                        }
                        return;
                    }
                    uu5.e("callback");
                    throw null;
                }
                uu5.e("executor");
                throw null;
            case 4:
                bundle.getClass();
                t23 t23Var5 = new t23(2, v33.a, q33.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, (byte) 4);
                kx4 kx4Var = (kx4) this.b;
                Executor executor13 = kx4Var.g;
                if (executor13 != null) {
                    l33 l33Var5 = kx4Var.f;
                    if (l33Var5 != null) {
                        if (!v33.b(bundle, t23Var5, executor13, l33Var5, kx4Var.h)) {
                            int i8 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                            Intent intent5 = (Intent) q0e.a(bundle);
                            Executor executor14 = kx4Var.g;
                            if (executor14 != null) {
                                l33 l33Var6 = kx4Var.f;
                                if (l33Var6 != null) {
                                    h3f.a(i8, i, intent5, executor14, l33Var6, kx4Var.h);
                                    return;
                                } else {
                                    uu5.e("callback");
                                    throw null;
                                }
                            }
                            uu5.e("executor");
                            throw null;
                        }
                        return;
                    }
                    uu5.e("callback");
                    throw null;
                }
                uu5.e("executor");
                throw null;
            default:
                bs6 bs6Var = (bs6) ((WeakReference) this.b).get();
                if (bs6Var != null && bundle != null) {
                    synchronized (bs6Var.b) {
                        s07 s07Var = bs6Var.e;
                        IBinder binder = bundle.getBinder("android.support.v4.media.session.EXTRA_BINDER");
                        int i9 = i07.b;
                        if (binder == null) {
                            nn5Var = null;
                        } else {
                            IInterface queryLocalInterface = binder.queryLocalInterface("android.support.v4.media.session.IMediaSession");
                            if (queryLocalInterface != null && (queryLocalInterface instanceof nn5)) {
                                nn5Var = (nn5) queryLocalInterface;
                            } else {
                                ?? obj5 = new Object();
                                obj5.a = binder;
                                nn5Var = obj5;
                            }
                        }
                        s07Var.b(nn5Var);
                        bs6Var.e.c(l28.b(bundle));
                        ArrayList arrayList = bs6Var.c;
                        if (bs6Var.e.a() != null) {
                            Iterator it = arrayList.iterator();
                            if (!it.hasNext()) {
                                arrayList.clear();
                            } else if (it.next() != null) {
                                nic.d();
                            } else {
                                bs6Var.d.put(null, new yr6());
                                throw null;
                            }
                        }
                    }
                    return;
                }
                return;
        }
    }

    public u23(v33 v33Var, Handler handler, byte b) {
        super(handler);
        this.a = b;
        this.b = v33Var;
    }
}
