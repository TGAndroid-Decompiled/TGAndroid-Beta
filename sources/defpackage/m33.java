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
public final class m33 extends ResultReceiver {
    public final byte a;
    public final Object b;

    public m33(mw6 mw6Var) {
        super(null);
        this.a = (byte) 5;
        this.b = new WeakReference(mw6Var);
    }

    @Override
    public final void onReceiveResult(int i, Bundle bundle) {
        a33 a33Var;
        String string;
        Bundle bundle2;
        t23 a;
        boolean z;
        byte[] bArr;
        t23 t23Var;
        cr5 cr5Var;
        boolean z2 = false;
        switch (this.a) {
            case 0:
                bundle.getClass();
                l33 l33Var = new l33(2, n43.a, i43.class, "createCredentialExceptionTypeToException", "createCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/CreateCredentialException;", 0, (byte) 0);
                n33 n33Var = (n33) this.b;
                Executor executor = n33Var.g;
                if (executor != null) {
                    d43 d43Var = n33Var.f;
                    if (d43Var != null) {
                        if (!n43.b(bundle, l33Var, executor, d43Var, n33Var.h)) {
                            int i2 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                            Intent intent = (Intent) bxg.a(bundle);
                            boolean z3 = n43.c;
                            if (i2 != z3) {
                                Log.w("CreatePublicKey", "Returned request code " + (z3 ? 1 : 0) + " does not match what was given " + i2);
                                return;
                            }
                            z1 z1Var = new z1(n33Var, (byte) 1);
                            CancellationSignal cancellationSignal = n33Var.h;
                            if (i != -1) {
                                ?? obj = new Object();
                                obj.a = new s23(ijh.a(i), (byte) 2);
                                if (i == 0) {
                                    obj.a = new r23("activity is cancelled by the user.");
                                }
                                m43 m43Var = new m43(z1Var, obj, (byte) 0);
                                CredentialProviderPlayServicesImpl.Companion.getClass();
                                if (!b53.a(cancellationSignal)) {
                                    m43Var.invoke();
                                }
                                z2 = true;
                            }
                            if (!z2) {
                                if (intent == null) {
                                    CancellationSignal cancellationSignal2 = n33Var.h;
                                    CredentialProviderPlayServicesImpl.Companion.getClass();
                                    if (!b53.a(cancellationSignal2)) {
                                        Executor executor2 = n33Var.g;
                                        if (executor2 != null) {
                                            executor2.execute(new h33(n33Var, (byte) 1));
                                            return;
                                        } else {
                                            vy5.f("executor");
                                            throw null;
                                        }
                                    }
                                    return;
                                }
                                int i3 = Build.VERSION.SDK_INT;
                                if (i3 >= 34) {
                                    a33Var = u4.e("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL", intent);
                                } else {
                                    Bundle bundleExtra = intent.getBundleExtra("android.service.credentials.extra.CREATE_CREDENTIAL_RESPONSE");
                                    if (bundleExtra == null || (string = bundleExtra.getString("androidx.credentials.provider.extra.CREATE_CREDENTIAL_RESPONSE_TYPE")) == null || (bundle2 = bundleExtra.getBundle("androidx.credentials.provider.extra.CREATE_CREDENTIAL_REQUEST_DATA")) == null) {
                                        a33Var = null;
                                    } else {
                                        a33Var = djh.a(string, bundle2);
                                    }
                                }
                                if (a33Var != null) {
                                    CancellationSignal cancellationSignal3 = n33Var.h;
                                    CredentialProviderPlayServicesImpl.Companion.getClass();
                                    if (!b53.a(cancellationSignal3)) {
                                        Executor executor3 = n33Var.g;
                                        if (executor3 != null) {
                                            executor3.execute(new zw2(n33Var, a33Var, (byte) 12));
                                            return;
                                        } else {
                                            vy5.f("executor");
                                            throw null;
                                        }
                                    }
                                    return;
                                }
                                if (i3 >= 34) {
                                    a = u4.d(intent);
                                } else {
                                    int i4 = t23.a;
                                    Bundle bundleExtra2 = intent.getBundleExtra("android.service.credentials.extra.CREATE_CREDENTIAL_EXCEPTION");
                                    if (bundleExtra2 == null) {
                                        a = null;
                                    } else {
                                        String string2 = bundleExtra2.getString("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_TYPE");
                                        if (string2 != null) {
                                            a = chh.a(bundleExtra2.getCharSequence("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_MESSAGE"), string2);
                                        } else {
                                            ej6.j("Bundle was missing exception type.");
                                            return;
                                        }
                                    }
                                }
                                CancellationSignal cancellationSignal4 = n33Var.h;
                                CredentialProviderPlayServicesImpl.Companion.getClass();
                                if (!b53.a(cancellationSignal4)) {
                                    Executor executor4 = n33Var.g;
                                    if (executor4 != null) {
                                        executor4.execute(new j33(n33Var, a, (byte) 1));
                                        return;
                                    } else {
                                        vy5.f("executor");
                                        throw null;
                                    }
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    vy5.f("callback");
                    throw null;
                }
                vy5.f("executor");
                throw null;
            case 1:
                bundle.getClass();
                l33 l33Var2 = new l33(2, n43.a, i43.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, (byte) 1);
                l43 l43Var = (l43) this.b;
                if (!n43.b(bundle, l33Var2, l43Var.f(), l43Var.e(), l43Var.h)) {
                    int i5 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                    Intent intent2 = (Intent) bundle.getParcelable("RESULT_DATA");
                    boolean z4 = n43.c;
                    if (i5 != z4) {
                        Log.w("BeginSignIn", "Returned request code " + (z4 ? 1 : 0) + " which  does not match what was given " + i5);
                        return;
                    }
                    z1 z1Var2 = new z1(l43Var, (byte) 2);
                    CancellationSignal cancellationSignal5 = l43Var.h;
                    if (i != -1) {
                        ?? obj2 = new Object();
                        obj2.a = new q05(ijh.a(i), (byte) 2);
                        if (i == 0) {
                            obj2.a = new o05("activity is cancelled by the user.");
                        }
                        m43 m43Var2 = new m43(z1Var2, obj2, (byte) 1);
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!b53.a(cancellationSignal5)) {
                            m43Var2.invoke();
                            return;
                        }
                        return;
                    }
                    try {
                        qrh.a(l43Var.e);
                        u05 d = l43Var.d(w9g.f(intent2));
                        CancellationSignal cancellationSignal6 = l43Var.h;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!b53.a(cancellationSignal6)) {
                            l43Var.f().execute(new zw2(l43Var, d, (byte) 16));
                            return;
                        }
                        return;
                    } catch (np e) {
                        ?? obj3 = new Object();
                        obj3.a = new q05(e.getMessage(), (byte) 2);
                        if (e.getStatusCode() == 16) {
                            obj3.a = new o05(e.getMessage());
                        } else if (n43.b.contains(Integer.valueOf(e.getStatusCode()))) {
                            obj3.a = new s05(e.getMessage());
                        }
                        CancellationSignal cancellationSignal7 = l43Var.h;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!b53.a(cancellationSignal7)) {
                            l43Var.f().execute(new zw2(l43Var, (Object) obj3, (byte) 17));
                            return;
                        }
                        return;
                    } catch (r05 e2) {
                        CancellationSignal cancellationSignal8 = l43Var.h;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!b53.a(cancellationSignal8)) {
                            l43Var.f().execute(new k43(l43Var, e2, (byte) 1));
                            return;
                        }
                        return;
                    } catch (Throwable th) {
                        q05 q05Var = new q05(th.getMessage(), (byte) 2);
                        CancellationSignal cancellationSignal9 = l43Var.h;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!b53.a(cancellationSignal9)) {
                            l43Var.f().execute(new zw2(l43Var, q05Var, (byte) 15));
                            return;
                        }
                        return;
                    }
                }
                return;
            case 2:
                bundle.getClass();
                l33 l33Var3 = new l33(2, n43.a, i43.class, "createCredentialExceptionTypeToException", "createCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/CreateCredentialException;", 0, (byte) 2);
                s43 s43Var = (s43) this.b;
                Executor executor5 = s43Var.g;
                if (executor5 != null) {
                    d43 d43Var2 = s43Var.f;
                    if (d43Var2 != null) {
                        if (!n43.b(bundle, l33Var3, executor5, d43Var2, s43Var.h)) {
                            int i6 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                            Intent intent3 = (Intent) bundle.getParcelable("RESULT_DATA");
                            boolean z5 = n43.c;
                            if (i6 != z5) {
                                Log.w("CreatePublicKey", "Returned request code " + (z5 ? 1 : 0) + " does not match what was given " + i6);
                                return;
                            }
                            z1 z1Var3 = new z1(s43Var, (byte) 3);
                            CancellationSignal cancellationSignal10 = s43Var.h;
                            if (i != -1) {
                                ?? obj4 = new Object();
                                obj4.a = new s23(ijh.a(i), (byte) 2);
                                if (i == 0) {
                                    obj4.a = new r23("activity is cancelled by the user.");
                                }
                                m43 m43Var3 = new m43(z1Var3, obj4, (byte) 0);
                                CredentialProviderPlayServicesImpl.Companion.getClass();
                                if (!b53.a(cancellationSignal10)) {
                                    m43Var3.invoke();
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
                                    b53 b53Var = CredentialProviderPlayServicesImpl.Companion;
                                    CancellationSignal cancellationSignal11 = s43Var.h;
                                    b53Var.getClass();
                                    if (!b53.a(cancellationSignal11)) {
                                        Executor executor6 = s43Var.g;
                                        if (executor6 != null) {
                                            executor6.execute(new q43(s43Var, (byte) 1));
                                            return;
                                        } else {
                                            vy5.f("executor");
                                            throw null;
                                        }
                                    }
                                    return;
                                }
                                b89 b89Var = (b89) p0i.a(bArr, b89.CREATOR);
                                b89Var.getClass();
                                LinkedHashMap linkedHashMap = c89.a;
                                c4 c4Var = b89Var.d;
                                c4 c4Var2 = c4Var;
                                if (c4Var == null) {
                                    c4 c4Var3 = b89Var.e;
                                    c4Var2 = c4Var3;
                                    if (c4Var3 == null) {
                                        c4 c4Var4 = b89Var.f;
                                        c4Var2 = c4Var4;
                                        if (c4Var4 == null) {
                                            rfe.b("No response set.");
                                            return;
                                        }
                                    }
                                }
                                if (c4Var2 instanceof e70) {
                                    e70 e70Var = (e70) c4Var2;
                                    x74 x74Var = e70Var.a;
                                    x74Var.getClass();
                                    h1 h1Var = (h1) c89.a.get(x74Var);
                                    String str = e70Var.b;
                                    if (h1Var == null) {
                                        t23Var = new o33(new h1((byte) 26), h50.i("unknown fido gms exception - ", str));
                                    } else if (x74Var == x74.NOT_ALLOWED_ERR && str != null && inb.f(0, 2, str, "Unable to get sync account") >= 0) {
                                        t23Var = new r23("Passkey registration was cancelled by the user.");
                                    } else {
                                        t23Var = new o33(h1Var, str);
                                    }
                                } else {
                                    t23Var = null;
                                }
                                if (t23Var != null) {
                                    CancellationSignal cancellationSignal12 = s43Var.h;
                                    CredentialProviderPlayServicesImpl.Companion.getClass();
                                    if (!b53.a(cancellationSignal12)) {
                                        Executor executor7 = s43Var.g;
                                        if (executor7 != null) {
                                            executor7.execute(new r43(s43Var, t23Var, (byte) 1));
                                            return;
                                        } else {
                                            vy5.f("executor");
                                            throw null;
                                        }
                                    }
                                    return;
                                }
                                try {
                                    q33 e3 = s43.e(b89Var);
                                    CancellationSignal cancellationSignal13 = s43Var.h;
                                    CredentialProviderPlayServicesImpl.Companion.getClass();
                                    if (!b53.a(cancellationSignal13)) {
                                        Executor executor8 = s43Var.g;
                                        if (executor8 != null) {
                                            executor8.execute(new zw2(s43Var, e3, (byte) 19));
                                            return;
                                        } else {
                                            vy5.f("executor");
                                            throw null;
                                        }
                                    }
                                    return;
                                } catch (JSONException e4) {
                                    CancellationSignal cancellationSignal14 = s43Var.h;
                                    CredentialProviderPlayServicesImpl.Companion.getClass();
                                    if (!b53.a(cancellationSignal14)) {
                                        Executor executor9 = s43Var.g;
                                        if (executor9 != null) {
                                            executor9.execute(new o43(s43Var, e4, (byte) 0));
                                            return;
                                        } else {
                                            vy5.f("executor");
                                            throw null;
                                        }
                                    }
                                    return;
                                } catch (Throwable th2) {
                                    CancellationSignal cancellationSignal15 = s43Var.h;
                                    CredentialProviderPlayServicesImpl.Companion.getClass();
                                    if (!b53.a(cancellationSignal15)) {
                                        Executor executor10 = s43Var.g;
                                        if (executor10 != null) {
                                            executor10.execute(new p43(s43Var, th2, (byte) 0));
                                            return;
                                        } else {
                                            vy5.f("executor");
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
                    vy5.f("callback");
                    throw null;
                }
                vy5.f("executor");
                throw null;
            case 3:
                bundle.getClass();
                l33 l33Var4 = new l33(2, n43.a, i43.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, (byte) 3);
                y43 y43Var = (y43) this.b;
                Executor executor11 = y43Var.g;
                if (executor11 != null) {
                    d43 d43Var3 = y43Var.f;
                    if (d43Var3 != null) {
                        if (!n43.b(bundle, l33Var4, executor11, d43Var3, y43Var.h)) {
                            int i7 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                            Intent intent4 = (Intent) bxg.a(bundle);
                            Executor executor12 = y43Var.g;
                            if (executor12 != null) {
                                d43 d43Var4 = y43Var.f;
                                if (d43Var4 != null) {
                                    vzh.a(i7, i, intent4, executor12, d43Var4, y43Var.h);
                                    return;
                                } else {
                                    vy5.f("callback");
                                    throw null;
                                }
                            }
                            vy5.f("executor");
                            throw null;
                        }
                        return;
                    }
                    vy5.f("callback");
                    throw null;
                }
                vy5.f("executor");
                throw null;
            case 4:
                bundle.getClass();
                l33 l33Var5 = new l33(2, n43.a, i43.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, (byte) 4);
                p05 p05Var = (p05) this.b;
                Executor executor13 = p05Var.g;
                if (executor13 != null) {
                    d43 d43Var5 = p05Var.f;
                    if (d43Var5 != null) {
                        if (!n43.b(bundle, l33Var5, executor13, d43Var5, p05Var.h)) {
                            int i8 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                            Intent intent5 = (Intent) bxg.a(bundle);
                            Executor executor14 = p05Var.g;
                            if (executor14 != null) {
                                d43 d43Var6 = p05Var.f;
                                if (d43Var6 != null) {
                                    vzh.a(i8, i, intent5, executor14, d43Var6, p05Var.h);
                                    return;
                                } else {
                                    vy5.f("callback");
                                    throw null;
                                }
                            }
                            vy5.f("executor");
                            throw null;
                        }
                        return;
                    }
                    vy5.f("callback");
                    throw null;
                }
                vy5.f("executor");
                throw null;
            default:
                mw6 mw6Var = (mw6) ((WeakReference) this.b).get();
                if (mw6Var != null && bundle != null) {
                    synchronized (mw6Var.b) {
                        b57 b57Var = mw6Var.e;
                        IBinder binder = bundle.getBinder("android.support.v4.media.session.EXTRA_BINDER");
                        int i9 = r47.b;
                        if (binder == null) {
                            cr5Var = null;
                        } else {
                            IInterface queryLocalInterface = binder.queryLocalInterface("android.support.v4.media.session.IMediaSession");
                            if (queryLocalInterface != null && (queryLocalInterface instanceof cr5)) {
                                cr5Var = (cr5) queryLocalInterface;
                            } else {
                                ?? obj5 = new Object();
                                obj5.a = binder;
                                cr5Var = obj5;
                            }
                        }
                        b57Var.b(cr5Var);
                        mw6Var.e.c(p88.b(bundle));
                        ArrayList arrayList = mw6Var.c;
                        if (mw6Var.e.a() != null) {
                            Iterator it = arrayList.iterator();
                            if (!it.hasNext()) {
                                arrayList.clear();
                            } else if (it.next() != null) {
                                cze.e();
                            } else {
                                mw6Var.d.put(null, new jw6());
                                throw null;
                            }
                        }
                    }
                    return;
                }
                return;
        }
    }

    public m33(n43 n43Var, Handler handler, byte b) {
        super(handler);
        this.a = b;
        this.b = n43Var;
    }
}
