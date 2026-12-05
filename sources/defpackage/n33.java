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
public final class n33 extends ResultReceiver {
    public final byte a;
    public final Object b;

    public n33(gt6 gt6Var) {
        super(null);
        this.a = (byte) 5;
        this.b = new WeakReference(gt6Var);
    }

    @Override
    public final void onReceiveResult(int i, Bundle bundle) {
        a33 a33Var;
        String string;
        Bundle bundle2;
        s23 a;
        boolean z;
        byte[] bArr;
        s23 s23Var;
        qo5 qo5Var;
        boolean z2 = false;
        switch (this.a) {
            case 0:
                bundle.getClass();
                m33 m33Var = new m33(2, p43.a, k43.class, "createCredentialExceptionTypeToException", "createCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/CreateCredentialException;", 0, (byte) 0);
                o33 o33Var = (o33) this.b;
                Executor executor = o33Var.g;
                if (executor != null) {
                    f43 f43Var = o33Var.f;
                    if (f43Var != null) {
                        if (!p43.b(bundle, m33Var, executor, f43Var, o33Var.h)) {
                            int i2 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                            Intent intent = (Intent) f3e.a(bundle);
                            boolean z3 = p43.c;
                            if (i2 != z3) {
                                Log.w("CreatePublicKey", "Returned request code " + (z3 ? 1 : 0) + " does not match what was given " + i2);
                                return;
                            }
                            a2 a2Var = new a2(o33Var, (byte) 1);
                            CancellationSignal cancellationSignal = o33Var.h;
                            if (i != -1) {
                                ?? obj = new Object();
                                obj.a = new r23(doe.a(i), (byte) 2);
                                if (i == 0) {
                                    obj.a = new q23("activity is cancelled by the user.");
                                }
                                o43 o43Var = new o43(a2Var, obj, (byte) 0);
                                CredentialProviderPlayServicesImpl.Companion.getClass();
                                if (!c53.a(cancellationSignal)) {
                                    o43Var.invoke();
                                }
                                z2 = true;
                            }
                            if (!z2) {
                                if (intent == null) {
                                    CancellationSignal cancellationSignal2 = o33Var.h;
                                    CredentialProviderPlayServicesImpl.Companion.getClass();
                                    if (!c53.a(cancellationSignal2)) {
                                        Executor executor2 = o33Var.g;
                                        if (executor2 != null) {
                                            executor2.execute(new i33(o33Var, (byte) 1));
                                            return;
                                        } else {
                                            yv5.e("executor");
                                            throw null;
                                        }
                                    }
                                    return;
                                }
                                int i3 = Build.VERSION.SDK_INT;
                                if (i3 >= 34) {
                                    a33Var = u4.b("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL", intent);
                                } else {
                                    Bundle bundleExtra = intent.getBundleExtra("android.service.credentials.extra.CREATE_CREDENTIAL_RESPONSE");
                                    if (bundleExtra == null || (string = bundleExtra.getString("androidx.credentials.provider.extra.CREATE_CREDENTIAL_RESPONSE_TYPE")) == null || (bundle2 = bundleExtra.getBundle("androidx.credentials.provider.extra.CREATE_CREDENTIAL_REQUEST_DATA")) == null) {
                                        a33Var = null;
                                    } else {
                                        a33Var = hne.a(string, bundle2);
                                    }
                                }
                                if (a33Var != null) {
                                    CancellationSignal cancellationSignal3 = o33Var.h;
                                    CredentialProviderPlayServicesImpl.Companion.getClass();
                                    if (!c53.a(cancellationSignal3)) {
                                        Executor executor3 = o33Var.g;
                                        if (executor3 != null) {
                                            executor3.execute(new yw2(o33Var, a33Var, (byte) 11));
                                            return;
                                        } else {
                                            yv5.e("executor");
                                            throw null;
                                        }
                                    }
                                    return;
                                }
                                if (i3 >= 34) {
                                    a = u4.a(intent);
                                } else {
                                    int i4 = s23.a;
                                    Bundle bundleExtra2 = intent.getBundleExtra("android.service.credentials.extra.CREATE_CREDENTIAL_EXCEPTION");
                                    if (bundleExtra2 == null) {
                                        a = null;
                                    } else {
                                        String string2 = bundleExtra2.getString("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_TYPE");
                                        if (string2 != null) {
                                            a = sle.a(bundleExtra2.getCharSequence("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_MESSAGE"), string2);
                                        } else {
                                            zf6.i("Bundle was missing exception type.");
                                            return;
                                        }
                                    }
                                }
                                CancellationSignal cancellationSignal4 = o33Var.h;
                                CredentialProviderPlayServicesImpl.Companion.getClass();
                                if (!c53.a(cancellationSignal4)) {
                                    Executor executor4 = o33Var.g;
                                    if (executor4 != null) {
                                        executor4.execute(new k33(o33Var, a, (byte) 1));
                                        return;
                                    } else {
                                        yv5.e("executor");
                                        throw null;
                                    }
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    yv5.e("callback");
                    throw null;
                }
                yv5.e("executor");
                throw null;
            case 1:
                bundle.getClass();
                m33 m33Var2 = new m33(2, p43.a, k43.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, (byte) 1);
                n43 n43Var = (n43) this.b;
                if (!p43.b(bundle, m33Var2, n43Var.f(), n43Var.e(), n43Var.h)) {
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
                        obj2.a = new py4(doe.a(i), (byte) 2);
                        if (i == 0) {
                            obj2.a = new ny4("activity is cancelled by the user.");
                        }
                        o43 o43Var2 = new o43(a2Var2, obj2, (byte) 1);
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!c53.a(cancellationSignal5)) {
                            o43Var2.invoke();
                            return;
                        }
                        return;
                    }
                    try {
                        aye.a(n43Var.e);
                        ty4 d = n43Var.d(ogd.f(intent2));
                        CancellationSignal cancellationSignal6 = n43Var.h;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!c53.a(cancellationSignal6)) {
                            n43Var.f().execute(new yw2(n43Var, d, (byte) 15));
                            return;
                        }
                        return;
                    } catch (oo e) {
                        ?? obj3 = new Object();
                        obj3.a = new py4(e.getMessage(), (byte) 2);
                        if (e.getStatusCode() == 16) {
                            obj3.a = new ny4(e.getMessage());
                        } else if (p43.b.contains(Integer.valueOf(e.getStatusCode()))) {
                            obj3.a = new ry4(e.getMessage());
                        }
                        CancellationSignal cancellationSignal7 = n43Var.h;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!c53.a(cancellationSignal7)) {
                            n43Var.f().execute(new yw2(n43Var, (Object) obj3, (byte) 16));
                            return;
                        }
                        return;
                    } catch (qy4 e2) {
                        CancellationSignal cancellationSignal8 = n43Var.h;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!c53.a(cancellationSignal8)) {
                            n43Var.f().execute(new m43(n43Var, e2, (byte) 1));
                            return;
                        }
                        return;
                    } catch (Throwable th) {
                        py4 py4Var = new py4(th.getMessage(), (byte) 2);
                        CancellationSignal cancellationSignal9 = n43Var.h;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!c53.a(cancellationSignal9)) {
                            n43Var.f().execute(new yw2(n43Var, py4Var, (byte) 14));
                            return;
                        }
                        return;
                    }
                }
                return;
            case 2:
                bundle.getClass();
                m33 m33Var3 = new m33(2, p43.a, k43.class, "createCredentialExceptionTypeToException", "createCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/CreateCredentialException;", 0, (byte) 2);
                u43 u43Var = (u43) this.b;
                Executor executor5 = u43Var.g;
                if (executor5 != null) {
                    f43 f43Var2 = u43Var.f;
                    if (f43Var2 != null) {
                        if (!p43.b(bundle, m33Var3, executor5, f43Var2, u43Var.h)) {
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
                                obj4.a = new r23(doe.a(i), (byte) 2);
                                if (i == 0) {
                                    obj4.a = new q23("activity is cancelled by the user.");
                                }
                                o43 o43Var3 = new o43(a2Var3, obj4, (byte) 0);
                                CredentialProviderPlayServicesImpl.Companion.getClass();
                                if (!c53.a(cancellationSignal10)) {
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
                                    c53 c53Var = CredentialProviderPlayServicesImpl.Companion;
                                    CancellationSignal cancellationSignal11 = u43Var.h;
                                    c53Var.getClass();
                                    if (!c53.a(cancellationSignal11)) {
                                        Executor executor6 = u43Var.g;
                                        if (executor6 != null) {
                                            executor6.execute(new s43(u43Var, (byte) 1));
                                            return;
                                        } else {
                                            yv5.e("executor");
                                            throw null;
                                        }
                                    }
                                    return;
                                }
                                m49 m49Var = (m49) t6f.a(bArr, m49.CREATOR);
                                m49Var.getClass();
                                LinkedHashMap linkedHashMap = n49.a;
                                c4 c4Var = m49Var.d;
                                c4 c4Var2 = c4Var;
                                if (c4Var == null) {
                                    c4 c4Var3 = m49Var.e;
                                    c4Var2 = c4Var3;
                                    if (c4Var3 == null) {
                                        c4 c4Var4 = m49Var.f;
                                        c4Var2 = c4Var4;
                                        if (c4Var4 == null) {
                                            xob.c("No response set.");
                                            return;
                                        }
                                    }
                                }
                                if (c4Var2 instanceof a60) {
                                    a60 a60Var = (a60) c4Var2;
                                    s64 s64Var = a60Var.a;
                                    s64Var.getClass();
                                    i1 i1Var = (i1) n49.a.get(s64Var);
                                    String str = a60Var.b;
                                    if (i1Var == null) {
                                        s23Var = new p33(new i1((byte) 26), a10.i("unknown fido gms exception - ", str));
                                    } else if (s64Var == s64.NOT_ALLOWED_ERR && str != null && nkb.f(0, 2, str, "Unable to get sync account") >= 0) {
                                        s23Var = new q23("Passkey registration was cancelled by the user.");
                                    } else {
                                        s23Var = new p33(i1Var, str);
                                    }
                                } else {
                                    s23Var = null;
                                }
                                if (s23Var != null) {
                                    CancellationSignal cancellationSignal12 = u43Var.h;
                                    CredentialProviderPlayServicesImpl.Companion.getClass();
                                    if (!c53.a(cancellationSignal12)) {
                                        Executor executor7 = u43Var.g;
                                        if (executor7 != null) {
                                            executor7.execute(new t43(u43Var, s23Var, (byte) 1));
                                            return;
                                        } else {
                                            yv5.e("executor");
                                            throw null;
                                        }
                                    }
                                    return;
                                }
                                try {
                                    r33 e3 = u43.e(m49Var);
                                    CancellationSignal cancellationSignal13 = u43Var.h;
                                    CredentialProviderPlayServicesImpl.Companion.getClass();
                                    if (!c53.a(cancellationSignal13)) {
                                        Executor executor8 = u43Var.g;
                                        if (executor8 != null) {
                                            executor8.execute(new yw2(u43Var, e3, (byte) 18));
                                            return;
                                        } else {
                                            yv5.e("executor");
                                            throw null;
                                        }
                                    }
                                    return;
                                } catch (JSONException e4) {
                                    CancellationSignal cancellationSignal14 = u43Var.h;
                                    CredentialProviderPlayServicesImpl.Companion.getClass();
                                    if (!c53.a(cancellationSignal14)) {
                                        Executor executor9 = u43Var.g;
                                        if (executor9 != null) {
                                            executor9.execute(new q43(u43Var, e4, (byte) 0));
                                            return;
                                        } else {
                                            yv5.e("executor");
                                            throw null;
                                        }
                                    }
                                    return;
                                } catch (Throwable th2) {
                                    CancellationSignal cancellationSignal15 = u43Var.h;
                                    CredentialProviderPlayServicesImpl.Companion.getClass();
                                    if (!c53.a(cancellationSignal15)) {
                                        Executor executor10 = u43Var.g;
                                        if (executor10 != null) {
                                            executor10.execute(new r43(u43Var, th2, (byte) 0));
                                            return;
                                        } else {
                                            yv5.e("executor");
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
                    yv5.e("callback");
                    throw null;
                }
                yv5.e("executor");
                throw null;
            case 3:
                bundle.getClass();
                m33 m33Var4 = new m33(2, p43.a, k43.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, (byte) 3);
                z43 z43Var = (z43) this.b;
                Executor executor11 = z43Var.g;
                if (executor11 != null) {
                    f43 f43Var3 = z43Var.f;
                    if (f43Var3 != null) {
                        if (!p43.b(bundle, m33Var4, executor11, f43Var3, z43Var.h)) {
                            int i7 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                            Intent intent4 = (Intent) f3e.a(bundle);
                            Executor executor12 = z43Var.g;
                            if (executor12 != null) {
                                f43 f43Var4 = z43Var.f;
                                if (f43Var4 != null) {
                                    b6f.a(i7, i, intent4, executor12, f43Var4, z43Var.h);
                                    return;
                                } else {
                                    yv5.e("callback");
                                    throw null;
                                }
                            }
                            yv5.e("executor");
                            throw null;
                        }
                        return;
                    }
                    yv5.e("callback");
                    throw null;
                }
                yv5.e("executor");
                throw null;
            case 4:
                bundle.getClass();
                m33 m33Var5 = new m33(2, p43.a, k43.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, (byte) 4);
                oy4 oy4Var = (oy4) this.b;
                Executor executor13 = oy4Var.g;
                if (executor13 != null) {
                    f43 f43Var5 = oy4Var.f;
                    if (f43Var5 != null) {
                        if (!p43.b(bundle, m33Var5, executor13, f43Var5, oy4Var.h)) {
                            int i8 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                            Intent intent5 = (Intent) f3e.a(bundle);
                            Executor executor14 = oy4Var.g;
                            if (executor14 != null) {
                                f43 f43Var6 = oy4Var.f;
                                if (f43Var6 != null) {
                                    b6f.a(i8, i, intent5, executor14, f43Var6, oy4Var.h);
                                    return;
                                } else {
                                    yv5.e("callback");
                                    throw null;
                                }
                            }
                            yv5.e("executor");
                            throw null;
                        }
                        return;
                    }
                    yv5.e("callback");
                    throw null;
                }
                yv5.e("executor");
                throw null;
            default:
                gt6 gt6Var = (gt6) ((WeakReference) this.b).get();
                if (gt6Var != null && bundle != null) {
                    synchronized (gt6Var.b) {
                        x17 x17Var = gt6Var.e;
                        IBinder binder = bundle.getBinder("android.support.v4.media.session.EXTRA_BINDER");
                        int i9 = n17.b;
                        if (binder == null) {
                            qo5Var = null;
                        } else {
                            IInterface queryLocalInterface = binder.queryLocalInterface("android.support.v4.media.session.IMediaSession");
                            if (queryLocalInterface != null && (queryLocalInterface instanceof qo5)) {
                                qo5Var = (qo5) queryLocalInterface;
                            } else {
                                ?? obj5 = new Object();
                                obj5.a = binder;
                                qo5Var = obj5;
                            }
                        }
                        x17Var.b(qo5Var);
                        gt6Var.e.c(j48.b(bundle));
                        ArrayList arrayList = gt6Var.c;
                        if (gt6Var.e.a() != null) {
                            Iterator it = arrayList.iterator();
                            if (!it.hasNext()) {
                                arrayList.clear();
                            } else if (it.next() != null) {
                                ucc.d();
                            } else {
                                gt6Var.d.put(null, new dt6());
                                throw null;
                            }
                        }
                    }
                    return;
                }
                return;
        }
    }

    public n33(p43 p43Var, Handler handler, byte b) {
        super(handler);
        this.a = b;
        this.b = p43Var;
    }
}
