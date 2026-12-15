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

    public j43(ev6 ev6Var) {
        super(null);
        this.a = (byte) 5;
        this.b = new WeakReference(ev6Var);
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
        xq5 xq5Var;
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
                            Intent intent = (Intent) a6e.a(bundle);
                            boolean z3 = k53.c;
                            if (i2 != z3) {
                                Log.w("CreatePublicKey", "Returned request code " + (z3 ? 1 : 0) + " does not match what was given " + i2);
                                return;
                            }
                            a2 a2Var = new a2(k43Var, (byte) 1);
                            CancellationSignal cancellationSignal = k43Var.h;
                            if (i != -1) {
                                ?? obj = new Object();
                                obj.a = new n33(dre.a(i), (byte) 2);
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
                                            ey5.e("executor");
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
                                        w33Var = jqe.a(string, bundle2);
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
                                            ey5.e("executor");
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
                                            a = uoe.a(bundleExtra2.getCharSequence("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_MESSAGE"), string2);
                                        } else {
                                            hi6.j("Bundle was missing exception type.");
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
                                        ey5.e("executor");
                                        throw null;
                                    }
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    ey5.e("callback");
                    throw null;
                }
                ey5.e("executor");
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
                        obj2.a = new oz4(dre.a(i), (byte) 2);
                        if (i == 0) {
                            obj2.a = new mz4("activity is cancelled by the user.");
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
                        y0f.a(i53Var.e);
                        sz4 d = i53Var.d(kjd.f(intent2));
                        CancellationSignal cancellationSignal6 = i53Var.h;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!y53.a(cancellationSignal6)) {
                            i53Var.f().execute(new ty2(i53Var, d, (byte) 14));
                            return;
                        }
                        return;
                    } catch (bp e) {
                        ?? obj3 = new Object();
                        obj3.a = new oz4(e.getMessage(), (byte) 2);
                        if (e.getStatusCode() == 16) {
                            obj3.a = new mz4(e.getMessage());
                        } else if (k53.b.contains(Integer.valueOf(e.getStatusCode()))) {
                            obj3.a = new qz4(e.getMessage());
                        }
                        CancellationSignal cancellationSignal7 = i53Var.h;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!y53.a(cancellationSignal7)) {
                            i53Var.f().execute(new ty2(i53Var, (Object) obj3, (byte) 15));
                            return;
                        }
                        return;
                    } catch (pz4 e2) {
                        CancellationSignal cancellationSignal8 = i53Var.h;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!y53.a(cancellationSignal8)) {
                            i53Var.f().execute(new h53(i53Var, e2, (byte) 1));
                            return;
                        }
                        return;
                    } catch (Throwable th) {
                        oz4 oz4Var = new oz4(th.getMessage(), (byte) 2);
                        CancellationSignal cancellationSignal9 = i53Var.h;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!y53.a(cancellationSignal9)) {
                            i53Var.f().execute(new ty2(i53Var, oz4Var, (byte) 13));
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
                                obj4.a = new n33(dre.a(i), (byte) 2);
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
                                            ey5.e("executor");
                                            throw null;
                                        }
                                    }
                                    return;
                                }
                                z69 z69Var = (z69) p9f.a(bArr, z69.CREATOR);
                                z69Var.getClass();
                                LinkedHashMap linkedHashMap = a79.a;
                                c4 c4Var = z69Var.d;
                                c4 c4Var2 = c4Var;
                                if (c4Var == null) {
                                    c4 c4Var3 = z69Var.e;
                                    c4Var2 = c4Var3;
                                    if (c4Var3 == null) {
                                        c4 c4Var4 = z69Var.f;
                                        c4Var2 = c4Var4;
                                        if (c4Var4 == null) {
                                            trb.b("No response set.");
                                            return;
                                        }
                                    }
                                }
                                if (c4Var2 instanceof l60) {
                                    l60 l60Var = (l60) c4Var2;
                                    q74 q74Var = l60Var.a;
                                    q74Var.getClass();
                                    i1 i1Var = (i1) a79.a.get(q74Var);
                                    String str = l60Var.b;
                                    if (i1Var == null) {
                                        o33Var = new l43(new i1((byte) 26), o40.j("unknown fido gms exception - ", str));
                                    } else if (q74Var == q74.NOT_ALLOWED_ERR && str != null && inb.f(0, 2, str, "Unable to get sync account") >= 0) {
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
                                            ey5.e("executor");
                                            throw null;
                                        }
                                    }
                                    return;
                                }
                                try {
                                    n43 e3 = p53.e(z69Var);
                                    CancellationSignal cancellationSignal13 = p53Var.h;
                                    CredentialProviderPlayServicesImpl.Companion.getClass();
                                    if (!y53.a(cancellationSignal13)) {
                                        Executor executor8 = p53Var.g;
                                        if (executor8 != null) {
                                            executor8.execute(new ty2(p53Var, e3, (byte) 17));
                                            return;
                                        } else {
                                            ey5.e("executor");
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
                                            ey5.e("executor");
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
                                            ey5.e("executor");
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
                    ey5.e("callback");
                    throw null;
                }
                ey5.e("executor");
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
                            Intent intent4 = (Intent) a6e.a(bundle);
                            Executor executor12 = v53Var.g;
                            if (executor12 != null) {
                                a53 a53Var4 = v53Var.f;
                                if (a53Var4 != null) {
                                    b9f.a(i7, i, intent4, executor12, a53Var4, v53Var.h);
                                    return;
                                } else {
                                    ey5.e("callback");
                                    throw null;
                                }
                            }
                            ey5.e("executor");
                            throw null;
                        }
                        return;
                    }
                    ey5.e("callback");
                    throw null;
                }
                ey5.e("executor");
                throw null;
            case 4:
                bundle.getClass();
                i43 i43Var5 = new i43(2, k53.a, f53.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, (byte) 4);
                nz4 nz4Var = (nz4) this.b;
                Executor executor13 = nz4Var.g;
                if (executor13 != null) {
                    a53 a53Var5 = nz4Var.f;
                    if (a53Var5 != null) {
                        if (!k53.b(bundle, i43Var5, executor13, a53Var5, nz4Var.h)) {
                            int i8 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                            Intent intent5 = (Intent) a6e.a(bundle);
                            Executor executor14 = nz4Var.g;
                            if (executor14 != null) {
                                a53 a53Var6 = nz4Var.f;
                                if (a53Var6 != null) {
                                    b9f.a(i8, i, intent5, executor14, a53Var6, nz4Var.h);
                                    return;
                                } else {
                                    ey5.e("callback");
                                    throw null;
                                }
                            }
                            ey5.e("executor");
                            throw null;
                        }
                        return;
                    }
                    ey5.e("callback");
                    throw null;
                }
                ey5.e("executor");
                throw null;
            default:
                ev6 ev6Var = (ev6) ((WeakReference) this.b).get();
                if (ev6Var != null && bundle != null) {
                    synchronized (ev6Var.b) {
                        u37 u37Var = ev6Var.e;
                        IBinder binder = bundle.getBinder("android.support.v4.media.session.EXTRA_BINDER");
                        int i9 = k37.b;
                        if (binder == null) {
                            xq5Var = null;
                        } else {
                            IInterface queryLocalInterface = binder.queryLocalInterface("android.support.v4.media.session.IMediaSession");
                            if (queryLocalInterface != null && (queryLocalInterface instanceof xq5)) {
                                xq5Var = (xq5) queryLocalInterface;
                            } else {
                                ?? obj5 = new Object();
                                obj5.a = binder;
                                xq5Var = obj5;
                            }
                        }
                        u37Var.b(xq5Var);
                        ev6Var.e.c(r68.b(bundle));
                        ArrayList arrayList = ev6Var.c;
                        if (ev6Var.e.a() != null) {
                            Iterator it = arrayList.iterator();
                            if (!it.hasNext()) {
                                arrayList.clear();
                            } else if (it.next() != null) {
                                pfc.e();
                            } else {
                                ev6Var.d.put(null, new bv6());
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
