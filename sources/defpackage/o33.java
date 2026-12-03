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
public final class o33 extends ResultReceiver {
    public final byte a;
    public final Object b;

    public o33(ws6 ws6Var) {
        super(null);
        this.a = (byte) 5;
        this.b = new WeakReference(ws6Var);
    }

    @Override
    public final void onReceiveResult(int i, Bundle bundle) {
        b33 b33Var;
        String string;
        Bundle bundle2;
        t23 a;
        boolean z;
        byte[] bArr;
        t23 t23Var;
        jo5 jo5Var;
        boolean z2 = false;
        switch (this.a) {
            case 0:
                bundle.getClass();
                n33 n33Var = new n33(2, p43.a, k43.class, "createCredentialExceptionTypeToException", "createCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/CreateCredentialException;", 0, (byte) 0);
                p33 p33Var = (p33) this.b;
                Executor executor = p33Var.g;
                if (executor != null) {
                    f43 f43Var = p33Var.f;
                    if (f43Var != null) {
                        if (!p43.b(bundle, n33Var, executor, f43Var, p33Var.h)) {
                            int i2 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                            Intent intent = (Intent) p1e.a(bundle);
                            boolean z3 = p43.c;
                            if (i2 != z3) {
                                Log.w("CreatePublicKey", "Returned request code " + (z3 ? 1 : 0) + " does not match what was given " + i2);
                                return;
                            }
                            a2 a2Var = new a2(p33Var, (byte) 1);
                            CancellationSignal cancellationSignal = p33Var.h;
                            if (i != -1) {
                                ?? obj = new Object();
                                obj.a = new s23(ome.a(i), (byte) 2);
                                if (i == 0) {
                                    obj.a = new r23("activity is cancelled by the user.");
                                }
                                o43 o43Var = new o43(a2Var, obj, (byte) 0);
                                CredentialProviderPlayServicesImpl.Companion.getClass();
                                if (!d53.a(cancellationSignal)) {
                                    o43Var.invoke();
                                }
                                z2 = true;
                            }
                            if (!z2) {
                                if (intent == null) {
                                    CancellationSignal cancellationSignal2 = p33Var.h;
                                    CredentialProviderPlayServicesImpl.Companion.getClass();
                                    if (!d53.a(cancellationSignal2)) {
                                        Executor executor2 = p33Var.g;
                                        if (executor2 != null) {
                                            executor2.execute(new j33(p33Var, (byte) 1));
                                            return;
                                        } else {
                                            qv5.e("executor");
                                            throw null;
                                        }
                                    }
                                    return;
                                }
                                int i3 = Build.VERSION.SDK_INT;
                                if (i3 >= 34) {
                                    b33Var = u4.b("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL", intent);
                                } else {
                                    Bundle bundleExtra = intent.getBundleExtra("android.service.credentials.extra.CREATE_CREDENTIAL_RESPONSE");
                                    if (bundleExtra == null || (string = bundleExtra.getString("androidx.credentials.provider.extra.CREATE_CREDENTIAL_RESPONSE_TYPE")) == null || (bundle2 = bundleExtra.getBundle("androidx.credentials.provider.extra.CREATE_CREDENTIAL_REQUEST_DATA")) == null) {
                                        b33Var = null;
                                    } else {
                                        b33Var = sle.a(string, bundle2);
                                    }
                                }
                                if (b33Var != null) {
                                    CancellationSignal cancellationSignal3 = p33Var.h;
                                    CredentialProviderPlayServicesImpl.Companion.getClass();
                                    if (!d53.a(cancellationSignal3)) {
                                        Executor executor3 = p33Var.g;
                                        if (executor3 != null) {
                                            executor3.execute(new zw2(p33Var, b33Var, (byte) 11));
                                            return;
                                        } else {
                                            qv5.e("executor");
                                            throw null;
                                        }
                                    }
                                    return;
                                }
                                if (i3 >= 34) {
                                    a = u4.a(intent);
                                } else {
                                    int i4 = t23.a;
                                    Bundle bundleExtra2 = intent.getBundleExtra("android.service.credentials.extra.CREATE_CREDENTIAL_EXCEPTION");
                                    if (bundleExtra2 == null) {
                                        a = null;
                                    } else {
                                        String string2 = bundleExtra2.getString("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_TYPE");
                                        if (string2 != null) {
                                            a = dke.a(bundleExtra2.getCharSequence("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_MESSAGE"), string2);
                                        } else {
                                            pf6.i("Bundle was missing exception type.");
                                            return;
                                        }
                                    }
                                }
                                CancellationSignal cancellationSignal4 = p33Var.h;
                                CredentialProviderPlayServicesImpl.Companion.getClass();
                                if (!d53.a(cancellationSignal4)) {
                                    Executor executor4 = p33Var.g;
                                    if (executor4 != null) {
                                        executor4.execute(new l33(p33Var, a, (byte) 1));
                                        return;
                                    } else {
                                        qv5.e("executor");
                                        throw null;
                                    }
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    qv5.e("callback");
                    throw null;
                }
                qv5.e("executor");
                throw null;
            case 1:
                bundle.getClass();
                n33 n33Var2 = new n33(2, p43.a, k43.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, (byte) 1);
                n43 n43Var = (n43) this.b;
                if (!p43.b(bundle, n33Var2, n43Var.f(), n43Var.e(), n43Var.h)) {
                    int i5 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                    Intent intent2 = (Intent) bundle.getParcelable("RESULT_DATA");
                    boolean z4 = p43.c;
                    if (i5 != z4) {
                        Log.w("BeginSignIn", "Returned request code " + (z4 ? 1 : 0) + " which  does not match what was given " + i5);
                        return;
                    }
                    a2 a2Var2 = new a2(n43Var, (byte) 2);
                    CancellationSignal cancellationSignal5 = n43Var.h;
                    if (i != -1) {
                        ?? obj2 = new Object();
                        obj2.a = new hy4(ome.a(i), (byte) 2);
                        if (i == 0) {
                            obj2.a = new fy4("activity is cancelled by the user.");
                        }
                        o43 o43Var2 = new o43(a2Var2, obj2, (byte) 1);
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!d53.a(cancellationSignal5)) {
                            o43Var2.invoke();
                            return;
                        }
                        return;
                    }
                    try {
                        jwe.a(n43Var.e);
                        ly4 d = n43Var.d(zed.f(intent2));
                        CancellationSignal cancellationSignal6 = n43Var.h;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!d53.a(cancellationSignal6)) {
                            n43Var.f().execute(new zw2(n43Var, d, (byte) 15));
                            return;
                        }
                        return;
                    } catch (iy4 e) {
                        CancellationSignal cancellationSignal7 = n43Var.h;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!d53.a(cancellationSignal7)) {
                            n43Var.f().execute(new m43(n43Var, e, (byte) 1));
                            return;
                        }
                        return;
                    } catch (oo e2) {
                        ?? obj3 = new Object();
                        obj3.a = new hy4(e2.getMessage(), (byte) 2);
                        if (e2.getStatusCode() == 16) {
                            obj3.a = new fy4(e2.getMessage());
                        } else if (p43.b.contains(Integer.valueOf(e2.getStatusCode()))) {
                            obj3.a = new jy4(e2.getMessage());
                        }
                        CancellationSignal cancellationSignal8 = n43Var.h;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!d53.a(cancellationSignal8)) {
                            n43Var.f().execute(new zw2(n43Var, (Object) obj3, (byte) 16));
                            return;
                        }
                        return;
                    } catch (Throwable th) {
                        hy4 hy4Var = new hy4(th.getMessage(), (byte) 2);
                        CancellationSignal cancellationSignal9 = n43Var.h;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!d53.a(cancellationSignal9)) {
                            n43Var.f().execute(new zw2(n43Var, hy4Var, (byte) 14));
                            return;
                        }
                        return;
                    }
                }
                return;
            case 2:
                bundle.getClass();
                n33 n33Var3 = new n33(2, p43.a, k43.class, "createCredentialExceptionTypeToException", "createCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/CreateCredentialException;", 0, (byte) 2);
                u43 u43Var = (u43) this.b;
                Executor executor5 = u43Var.g;
                if (executor5 != null) {
                    f43 f43Var2 = u43Var.f;
                    if (f43Var2 != null) {
                        if (!p43.b(bundle, n33Var3, executor5, f43Var2, u43Var.h)) {
                            int i6 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                            Intent intent3 = (Intent) bundle.getParcelable("RESULT_DATA");
                            boolean z5 = p43.c;
                            if (i6 != z5) {
                                Log.w("CreatePublicKey", "Returned request code " + (z5 ? 1 : 0) + " does not match what was given " + i6);
                                return;
                            }
                            a2 a2Var3 = new a2(u43Var, (byte) 3);
                            CancellationSignal cancellationSignal10 = u43Var.h;
                            if (i != -1) {
                                ?? obj4 = new Object();
                                obj4.a = new s23(ome.a(i), (byte) 2);
                                if (i == 0) {
                                    obj4.a = new r23("activity is cancelled by the user.");
                                }
                                o43 o43Var3 = new o43(a2Var3, obj4, (byte) 0);
                                CredentialProviderPlayServicesImpl.Companion.getClass();
                                if (!d53.a(cancellationSignal10)) {
                                    o43Var3.invoke();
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
                                    d53 d53Var = CredentialProviderPlayServicesImpl.Companion;
                                    CancellationSignal cancellationSignal11 = u43Var.h;
                                    d53Var.getClass();
                                    if (!d53.a(cancellationSignal11)) {
                                        Executor executor6 = u43Var.g;
                                        if (executor6 != null) {
                                            executor6.execute(new s43(u43Var, (byte) 1));
                                            return;
                                        } else {
                                            qv5.e("executor");
                                            throw null;
                                        }
                                    }
                                    return;
                                }
                                e39 e39Var = (e39) y4f.a(bArr, e39.CREATOR);
                                e39Var.getClass();
                                LinkedHashMap linkedHashMap = f39.a;
                                ay9 ay9Var = e39Var.d;
                                ay9 ay9Var2 = ay9Var;
                                if (ay9Var == null) {
                                    ay9 ay9Var3 = e39Var.e;
                                    ay9Var2 = ay9Var3;
                                    if (ay9Var3 == null) {
                                        ay9 ay9Var4 = e39Var.f;
                                        ay9Var2 = ay9Var4;
                                        if (ay9Var4 == null) {
                                            knb.g("No response set.");
                                            return;
                                        }
                                    }
                                }
                                if (ay9Var2 instanceof a60) {
                                    a60 a60Var = (a60) ay9Var2;
                                    t64 t64Var = a60Var.a;
                                    t64Var.getClass();
                                    i1 i1Var = (i1) f39.a.get(t64Var);
                                    String str = a60Var.b;
                                    if (i1Var == null) {
                                        t23Var = new q33(new i1((byte) 26), a10.i("unknown fido gms exception - ", str));
                                    } else if (t64Var == t64.NOT_ALLOWED_ERR && str != null && ajb.f(0, 2, str, "Unable to get sync account") >= 0) {
                                        t23Var = new r23("Passkey registration was cancelled by the user.");
                                    } else {
                                        t23Var = new q33(i1Var, str);
                                    }
                                } else {
                                    t23Var = null;
                                }
                                if (t23Var != null) {
                                    CancellationSignal cancellationSignal12 = u43Var.h;
                                    CredentialProviderPlayServicesImpl.Companion.getClass();
                                    if (!d53.a(cancellationSignal12)) {
                                        Executor executor7 = u43Var.g;
                                        if (executor7 != null) {
                                            executor7.execute(new t43(u43Var, t23Var, (byte) 1));
                                            return;
                                        } else {
                                            qv5.e("executor");
                                            throw null;
                                        }
                                    }
                                    return;
                                }
                                try {
                                    s33 e3 = u43.e(e39Var);
                                    CancellationSignal cancellationSignal13 = u43Var.h;
                                    CredentialProviderPlayServicesImpl.Companion.getClass();
                                    if (!d53.a(cancellationSignal13)) {
                                        Executor executor8 = u43Var.g;
                                        if (executor8 != null) {
                                            executor8.execute(new zw2(u43Var, e3, (byte) 18));
                                            return;
                                        } else {
                                            qv5.e("executor");
                                            throw null;
                                        }
                                    }
                                    return;
                                } catch (JSONException e4) {
                                    CancellationSignal cancellationSignal14 = u43Var.h;
                                    CredentialProviderPlayServicesImpl.Companion.getClass();
                                    if (!d53.a(cancellationSignal14)) {
                                        Executor executor9 = u43Var.g;
                                        if (executor9 != null) {
                                            executor9.execute(new q43(u43Var, e4, (byte) 0));
                                            return;
                                        } else {
                                            qv5.e("executor");
                                            throw null;
                                        }
                                    }
                                    return;
                                } catch (Throwable th2) {
                                    CancellationSignal cancellationSignal15 = u43Var.h;
                                    CredentialProviderPlayServicesImpl.Companion.getClass();
                                    if (!d53.a(cancellationSignal15)) {
                                        Executor executor10 = u43Var.g;
                                        if (executor10 != null) {
                                            executor10.execute(new r43(u43Var, th2, (byte) 0));
                                            return;
                                        } else {
                                            qv5.e("executor");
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
                    qv5.e("callback");
                    throw null;
                }
                qv5.e("executor");
                throw null;
            case 3:
                bundle.getClass();
                n33 n33Var4 = new n33(2, p43.a, k43.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, (byte) 3);
                a53 a53Var = (a53) this.b;
                Executor executor11 = a53Var.g;
                if (executor11 != null) {
                    f43 f43Var3 = a53Var.f;
                    if (f43Var3 != null) {
                        if (!p43.b(bundle, n33Var4, executor11, f43Var3, a53Var.h)) {
                            int i7 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                            Intent intent4 = (Intent) p1e.a(bundle);
                            Executor executor12 = a53Var.g;
                            if (executor12 != null) {
                                f43 f43Var4 = a53Var.f;
                                if (f43Var4 != null) {
                                    e4f.a(i7, i, intent4, executor12, f43Var4, a53Var.h);
                                    return;
                                } else {
                                    qv5.e("callback");
                                    throw null;
                                }
                            }
                            qv5.e("executor");
                            throw null;
                        }
                        return;
                    }
                    qv5.e("callback");
                    throw null;
                }
                qv5.e("executor");
                throw null;
            case 4:
                bundle.getClass();
                n33 n33Var5 = new n33(2, p43.a, k43.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, (byte) 4);
                gy4 gy4Var = (gy4) this.b;
                Executor executor13 = gy4Var.g;
                if (executor13 != null) {
                    f43 f43Var5 = gy4Var.f;
                    if (f43Var5 != null) {
                        if (!p43.b(bundle, n33Var5, executor13, f43Var5, gy4Var.h)) {
                            int i8 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                            Intent intent5 = (Intent) p1e.a(bundle);
                            Executor executor14 = gy4Var.g;
                            if (executor14 != null) {
                                f43 f43Var6 = gy4Var.f;
                                if (f43Var6 != null) {
                                    e4f.a(i8, i, intent5, executor14, f43Var6, gy4Var.h);
                                    return;
                                } else {
                                    qv5.e("callback");
                                    throw null;
                                }
                            }
                            qv5.e("executor");
                            throw null;
                        }
                        return;
                    }
                    qv5.e("callback");
                    throw null;
                }
                qv5.e("executor");
                throw null;
            default:
                ws6 ws6Var = (ws6) ((WeakReference) this.b).get();
                if (ws6Var != null && bundle != null) {
                    synchronized (ws6Var.b) {
                        n17 n17Var = ws6Var.e;
                        IBinder binder = bundle.getBinder("android.support.v4.media.session.EXTRA_BINDER");
                        int i9 = d17.b;
                        if (binder == null) {
                            jo5Var = null;
                        } else {
                            IInterface queryLocalInterface = binder.queryLocalInterface("android.support.v4.media.session.IMediaSession");
                            if (queryLocalInterface != null && (queryLocalInterface instanceof jo5)) {
                                jo5Var = (jo5) queryLocalInterface;
                            } else {
                                ?? obj5 = new Object();
                                obj5.a = binder;
                                jo5Var = obj5;
                            }
                        }
                        n17Var.b(jo5Var);
                        ws6Var.e.c(b38.b(bundle));
                        ArrayList arrayList = ws6Var.c;
                        if (ws6Var.e.a() != null) {
                            Iterator it = arrayList.iterator();
                            if (!it.hasNext()) {
                                arrayList.clear();
                            } else if (it.next() != null) {
                                rkc.c();
                            } else {
                                ws6Var.d.put(null, new ts6());
                                throw null;
                            }
                        }
                    }
                    return;
                }
                return;
        }
    }

    public o33(p43 p43Var, Handler handler, byte b) {
        super(handler);
        this.a = b;
        this.b = p43Var;
    }
}
