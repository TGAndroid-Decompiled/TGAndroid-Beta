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
public final class s33 extends ResultReceiver {
    public final byte a;
    public final Object b;

    public s33(mt6 mt6Var) {
        super(null);
        this.a = (byte) 5;
        this.b = new WeakReference(mt6Var);
    }

    @Override
    public final void onReceiveResult(int i, Bundle bundle) {
        f33 f33Var;
        String string;
        Bundle bundle2;
        x23 a;
        boolean z;
        byte[] bArr;
        x23 x23Var;
        wo5 wo5Var;
        boolean z2 = false;
        switch (this.a) {
            case 0:
                bundle.getClass();
                r33 r33Var = new r33(2, s43.a, n43.class, "createCredentialExceptionTypeToException", "createCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/CreateCredentialException;", 0, (byte) 0);
                t33 t33Var = (t33) this.b;
                Executor executor = t33Var.g;
                if (executor != null) {
                    j43 j43Var = t33Var.f;
                    if (j43Var != null) {
                        if (!s43.b(bundle, r33Var, executor, j43Var, t33Var.h)) {
                            int i2 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                            Intent intent = (Intent) k3e.a(bundle);
                            boolean z3 = s43.c;
                            if (i2 != z3) {
                                Log.w("CreatePublicKey", "Returned request code " + (z3 ? 1 : 0) + " does not match what was given " + i2);
                                return;
                            }
                            a2 a2Var = new a2(t33Var, (byte) 1);
                            CancellationSignal cancellationSignal = t33Var.h;
                            if (i != -1) {
                                ?? obj = new Object();
                                obj.a = new w23(joe.a(i), (byte) 2);
                                if (i == 0) {
                                    obj.a = new v23("activity is cancelled by the user.");
                                }
                                r43 r43Var = new r43(a2Var, obj, (byte) 0);
                                CredentialProviderPlayServicesImpl.Companion.getClass();
                                if (!g53.a(cancellationSignal)) {
                                    r43Var.invoke();
                                }
                                z2 = true;
                            }
                            if (!z2) {
                                if (intent == null) {
                                    CancellationSignal cancellationSignal2 = t33Var.h;
                                    CredentialProviderPlayServicesImpl.Companion.getClass();
                                    if (!g53.a(cancellationSignal2)) {
                                        Executor executor2 = t33Var.g;
                                        if (executor2 != null) {
                                            executor2.execute(new n33(t33Var, (byte) 1));
                                            return;
                                        } else {
                                            dw5.e("executor");
                                            throw null;
                                        }
                                    }
                                    return;
                                }
                                int i3 = Build.VERSION.SDK_INT;
                                if (i3 >= 34) {
                                    f33Var = u4.b("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL", intent);
                                } else {
                                    Bundle bundleExtra = intent.getBundleExtra("android.service.credentials.extra.CREATE_CREDENTIAL_RESPONSE");
                                    if (bundleExtra == null || (string = bundleExtra.getString("androidx.credentials.provider.extra.CREATE_CREDENTIAL_RESPONSE_TYPE")) == null || (bundle2 = bundleExtra.getBundle("androidx.credentials.provider.extra.CREATE_CREDENTIAL_REQUEST_DATA")) == null) {
                                        f33Var = null;
                                    } else {
                                        f33Var = nne.a(string, bundle2);
                                    }
                                }
                                if (f33Var != null) {
                                    CancellationSignal cancellationSignal3 = t33Var.h;
                                    CredentialProviderPlayServicesImpl.Companion.getClass();
                                    if (!g53.a(cancellationSignal3)) {
                                        Executor executor3 = t33Var.g;
                                        if (executor3 != null) {
                                            executor3.execute(new dx2(t33Var, f33Var, (byte) 11));
                                            return;
                                        } else {
                                            dw5.e("executor");
                                            throw null;
                                        }
                                    }
                                    return;
                                }
                                if (i3 >= 34) {
                                    a = u4.a(intent);
                                } else {
                                    int i4 = x23.a;
                                    Bundle bundleExtra2 = intent.getBundleExtra("android.service.credentials.extra.CREATE_CREDENTIAL_EXCEPTION");
                                    if (bundleExtra2 == null) {
                                        a = null;
                                    } else {
                                        String string2 = bundleExtra2.getString("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_TYPE");
                                        if (string2 != null) {
                                            a = yle.a(bundleExtra2.getCharSequence("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_MESSAGE"), string2);
                                        } else {
                                            eg6.i("Bundle was missing exception type.");
                                            return;
                                        }
                                    }
                                }
                                CancellationSignal cancellationSignal4 = t33Var.h;
                                CredentialProviderPlayServicesImpl.Companion.getClass();
                                if (!g53.a(cancellationSignal4)) {
                                    Executor executor4 = t33Var.g;
                                    if (executor4 != null) {
                                        executor4.execute(new p33(t33Var, a, (byte) 1));
                                        return;
                                    } else {
                                        dw5.e("executor");
                                        throw null;
                                    }
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    dw5.e("callback");
                    throw null;
                }
                dw5.e("executor");
                throw null;
            case 1:
                bundle.getClass();
                r33 r33Var2 = new r33(2, s43.a, n43.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, (byte) 1);
                q43 q43Var = (q43) this.b;
                if (!s43.b(bundle, r33Var2, q43Var.f(), q43Var.e(), q43Var.h)) {
                    int i5 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                    Intent intent2 = (Intent) bundle.getParcelable("RESULT_DATA");
                    boolean z4 = s43.c;
                    if (i5 != z4) {
                        Log.w("BeginSignIn", "Returned request code " + (z4 ? 1 : 0) + " which  does not match what was given " + i5);
                        return;
                    }
                    a2 a2Var2 = new a2(q43Var, (byte) 2);
                    CancellationSignal cancellationSignal5 = q43Var.h;
                    if (i != -1) {
                        ?? obj2 = new Object();
                        obj2.a = new vy4(joe.a(i), (byte) 2);
                        if (i == 0) {
                            obj2.a = new ty4("activity is cancelled by the user.");
                        }
                        r43 r43Var2 = new r43(a2Var2, obj2, (byte) 1);
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!g53.a(cancellationSignal5)) {
                            r43Var2.invoke();
                            return;
                        }
                        return;
                    }
                    try {
                        eye.a(q43Var.e);
                        zy4 d = q43Var.d(ugd.f(intent2));
                        CancellationSignal cancellationSignal6 = q43Var.h;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!g53.a(cancellationSignal6)) {
                            q43Var.f().execute(new dx2(q43Var, d, (byte) 15));
                            return;
                        }
                        return;
                    } catch (to e) {
                        ?? obj3 = new Object();
                        obj3.a = new vy4(e.getMessage(), (byte) 2);
                        if (e.getStatusCode() == 16) {
                            obj3.a = new ty4(e.getMessage());
                        } else if (s43.b.contains(Integer.valueOf(e.getStatusCode()))) {
                            obj3.a = new xy4(e.getMessage());
                        }
                        CancellationSignal cancellationSignal7 = q43Var.h;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!g53.a(cancellationSignal7)) {
                            q43Var.f().execute(new dx2(q43Var, (Object) obj3, (byte) 16));
                            return;
                        }
                        return;
                    } catch (wy4 e2) {
                        CancellationSignal cancellationSignal8 = q43Var.h;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!g53.a(cancellationSignal8)) {
                            q43Var.f().execute(new p43(q43Var, e2, (byte) 1));
                            return;
                        }
                        return;
                    } catch (Throwable th) {
                        vy4 vy4Var = new vy4(th.getMessage(), (byte) 2);
                        CancellationSignal cancellationSignal9 = q43Var.h;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (!g53.a(cancellationSignal9)) {
                            q43Var.f().execute(new dx2(q43Var, vy4Var, (byte) 14));
                            return;
                        }
                        return;
                    }
                }
                return;
            case 2:
                bundle.getClass();
                r33 r33Var3 = new r33(2, s43.a, n43.class, "createCredentialExceptionTypeToException", "createCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/CreateCredentialException;", 0, (byte) 2);
                x43 x43Var = (x43) this.b;
                Executor executor5 = x43Var.g;
                if (executor5 != null) {
                    j43 j43Var2 = x43Var.f;
                    if (j43Var2 != null) {
                        if (!s43.b(bundle, r33Var3, executor5, j43Var2, x43Var.h)) {
                            int i6 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                            Intent intent3 = (Intent) bundle.getParcelable("RESULT_DATA");
                            boolean z5 = s43.c;
                            if (i6 != z5) {
                                Log.w("CreatePublicKey", "Returned request code " + (z5 ? 1 : 0) + " does not match what was given " + i6);
                                return;
                            }
                            a2 a2Var3 = new a2(x43Var, (byte) 3);
                            CancellationSignal cancellationSignal10 = x43Var.h;
                            if (i != -1) {
                                ?? obj4 = new Object();
                                obj4.a = new w23(joe.a(i), (byte) 2);
                                if (i == 0) {
                                    obj4.a = new v23("activity is cancelled by the user.");
                                }
                                r43 r43Var3 = new r43(a2Var3, obj4, (byte) 0);
                                CredentialProviderPlayServicesImpl.Companion.getClass();
                                if (!g53.a(cancellationSignal10)) {
                                    r43Var3.invoke();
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
                                    g53 g53Var = CredentialProviderPlayServicesImpl.Companion;
                                    CancellationSignal cancellationSignal11 = x43Var.h;
                                    g53Var.getClass();
                                    if (!g53.a(cancellationSignal11)) {
                                        Executor executor6 = x43Var.g;
                                        if (executor6 != null) {
                                            executor6.execute(new v43(x43Var, (byte) 1));
                                            return;
                                        } else {
                                            dw5.e("executor");
                                            throw null;
                                        }
                                    }
                                    return;
                                }
                                v49 v49Var = (v49) x6f.a(bArr, v49.CREATOR);
                                v49Var.getClass();
                                LinkedHashMap linkedHashMap = w49.a;
                                g60 g60Var = v49Var.d;
                                g60 g60Var2 = g60Var;
                                if (g60Var == null) {
                                    g60 g60Var3 = v49Var.e;
                                    g60Var2 = g60Var3;
                                    if (g60Var3 == null) {
                                        g60 g60Var4 = v49Var.f;
                                        g60Var2 = g60Var4;
                                        if (g60Var4 == null) {
                                            fpb.c("No response set.");
                                            return;
                                        }
                                    }
                                }
                                if (g60Var2 instanceof f60) {
                                    f60 f60Var = (f60) g60Var2;
                                    w64 w64Var = f60Var.a;
                                    w64Var.getClass();
                                    i1 i1Var = (i1) w49.a.get(w64Var);
                                    String str = f60Var.b;
                                    if (i1Var == null) {
                                        x23Var = new u33(new i1((byte) 26), f10.i("unknown fido gms exception - ", str));
                                    } else if (w64Var == w64.NOT_ALLOWED_ERR && str != null && vkb.f(0, 2, str, "Unable to get sync account") >= 0) {
                                        x23Var = new v23("Passkey registration was cancelled by the user.");
                                    } else {
                                        x23Var = new u33(i1Var, str);
                                    }
                                } else {
                                    x23Var = null;
                                }
                                if (x23Var != null) {
                                    CancellationSignal cancellationSignal12 = x43Var.h;
                                    CredentialProviderPlayServicesImpl.Companion.getClass();
                                    if (!g53.a(cancellationSignal12)) {
                                        Executor executor7 = x43Var.g;
                                        if (executor7 != null) {
                                            executor7.execute(new w43(x43Var, x23Var, (byte) 1));
                                            return;
                                        } else {
                                            dw5.e("executor");
                                            throw null;
                                        }
                                    }
                                    return;
                                }
                                try {
                                    w33 e3 = x43.e(v49Var);
                                    CancellationSignal cancellationSignal13 = x43Var.h;
                                    CredentialProviderPlayServicesImpl.Companion.getClass();
                                    if (!g53.a(cancellationSignal13)) {
                                        Executor executor8 = x43Var.g;
                                        if (executor8 != null) {
                                            executor8.execute(new dx2(x43Var, e3, (byte) 18));
                                            return;
                                        } else {
                                            dw5.e("executor");
                                            throw null;
                                        }
                                    }
                                    return;
                                } catch (JSONException e4) {
                                    CancellationSignal cancellationSignal14 = x43Var.h;
                                    CredentialProviderPlayServicesImpl.Companion.getClass();
                                    if (!g53.a(cancellationSignal14)) {
                                        Executor executor9 = x43Var.g;
                                        if (executor9 != null) {
                                            executor9.execute(new t43(x43Var, e4, (byte) 0));
                                            return;
                                        } else {
                                            dw5.e("executor");
                                            throw null;
                                        }
                                    }
                                    return;
                                } catch (Throwable th2) {
                                    CancellationSignal cancellationSignal15 = x43Var.h;
                                    CredentialProviderPlayServicesImpl.Companion.getClass();
                                    if (!g53.a(cancellationSignal15)) {
                                        Executor executor10 = x43Var.g;
                                        if (executor10 != null) {
                                            executor10.execute(new u43(x43Var, th2, (byte) 0));
                                            return;
                                        } else {
                                            dw5.e("executor");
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
                    dw5.e("callback");
                    throw null;
                }
                dw5.e("executor");
                throw null;
            case 3:
                bundle.getClass();
                r33 r33Var4 = new r33(2, s43.a, n43.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, (byte) 3);
                d53 d53Var = (d53) this.b;
                Executor executor11 = d53Var.g;
                if (executor11 != null) {
                    j43 j43Var3 = d53Var.f;
                    if (j43Var3 != null) {
                        if (!s43.b(bundle, r33Var4, executor11, j43Var3, d53Var.h)) {
                            int i7 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                            Intent intent4 = (Intent) k3e.a(bundle);
                            Executor executor12 = d53Var.g;
                            if (executor12 != null) {
                                j43 j43Var4 = d53Var.f;
                                if (j43Var4 != null) {
                                    f6f.a(i7, i, intent4, executor12, j43Var4, d53Var.h);
                                    return;
                                } else {
                                    dw5.e("callback");
                                    throw null;
                                }
                            }
                            dw5.e("executor");
                            throw null;
                        }
                        return;
                    }
                    dw5.e("callback");
                    throw null;
                }
                dw5.e("executor");
                throw null;
            case 4:
                bundle.getClass();
                r33 r33Var5 = new r33(2, s43.a, n43.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0, (byte) 4);
                uy4 uy4Var = (uy4) this.b;
                Executor executor13 = uy4Var.g;
                if (executor13 != null) {
                    j43 j43Var5 = uy4Var.f;
                    if (j43Var5 != null) {
                        if (!s43.b(bundle, r33Var5, executor13, j43Var5, uy4Var.h)) {
                            int i8 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                            Intent intent5 = (Intent) k3e.a(bundle);
                            Executor executor14 = uy4Var.g;
                            if (executor14 != null) {
                                j43 j43Var6 = uy4Var.f;
                                if (j43Var6 != null) {
                                    f6f.a(i8, i, intent5, executor14, j43Var6, uy4Var.h);
                                    return;
                                } else {
                                    dw5.e("callback");
                                    throw null;
                                }
                            }
                            dw5.e("executor");
                            throw null;
                        }
                        return;
                    }
                    dw5.e("callback");
                    throw null;
                }
                dw5.e("executor");
                throw null;
            default:
                mt6 mt6Var = (mt6) ((WeakReference) this.b).get();
                if (mt6Var != null && bundle != null) {
                    synchronized (mt6Var.b) {
                        d27 d27Var = mt6Var.e;
                        IBinder binder = bundle.getBinder("android.support.v4.media.session.EXTRA_BINDER");
                        int i9 = t17.b;
                        if (binder == null) {
                            wo5Var = null;
                        } else {
                            IInterface queryLocalInterface = binder.queryLocalInterface("android.support.v4.media.session.IMediaSession");
                            if (queryLocalInterface != null && (queryLocalInterface instanceof wo5)) {
                                wo5Var = (wo5) queryLocalInterface;
                            } else {
                                ?? obj5 = new Object();
                                obj5.a = binder;
                                wo5Var = obj5;
                            }
                        }
                        d27Var.b(wo5Var);
                        mt6Var.e.c(p48.b(bundle));
                        ArrayList arrayList = mt6Var.c;
                        if (mt6Var.e.a() != null) {
                            Iterator it = arrayList.iterator();
                            if (!it.hasNext()) {
                                arrayList.clear();
                            } else if (it.next() != null) {
                                lec.d();
                            } else {
                                mt6Var.d.put(null, new jt6());
                                throw null;
                            }
                        }
                    }
                    return;
                }
                return;
        }
    }

    public s33(s43 s43Var, Handler handler, byte b) {
        super(handler);
        this.a = b;
        this.b = s43Var;
    }
}
