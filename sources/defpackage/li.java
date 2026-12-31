package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.os.Build;
import android.view.View;
import androidx.car.app.hardware.common.CarResultStub;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.TwoStepVerificationActivity;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.RtpSender;
public final class li implements te, qe9, gb9, Continuation, vu2, NativeLifecycleLock.NativePointerCallable, def {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;

    public li(String str, e eVar, boolean z) {
        this.a = (byte) 10;
        this.b = z;
        this.d = str;
        this.c = eVar;
    }

    @Override
    public final Object a() {
        return CarResultStub.a((CarResultStub) this.c, this.b, (n41) this.d);
    }

    @Override
    public final void b(s8d s8dVar) {
        boolean z;
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        int[] iArr = (int[]) this.d;
        String str = LaunchActivity.I1;
        t8d c2 = gg7.w1(launchActivity.S).c2(s8dVar.id);
        if (c2 != null && c2.video_calls_available) {
            z = true;
        } else {
            z = false;
        }
        pei.m(s8dVar, this.b, z, launchActivity, c2, l5.a(iArr[0]));
    }

    @Override
    public final Object call(long j) {
        Boolean lambda$setTrack$1;
        lambda$setTrack$1 = ((RtpSender) this.c).lambda$setTrack$1((MediaStreamTrack) this.d, this.b, j);
        return lambda$setTrack$1;
    }

    @Override
    public final void e(final float f, final float f2, final int i, final View view) {
        e eVar;
        int i2;
        int i3;
        boolean z;
        final ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.c;
        wue wueVar = (wue) this.d;
        ArrayList arrayList = ChatAttachAlertPhotoLayout.W1;
        HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
        s12 s12Var = chatAttachAlertPhotoLayout.d;
        if (chatAttachAlertPhotoLayout.K0) {
            boolean z2 = s12Var.Z0;
            e eVar2 = s12Var.n1;
            if (!z2) {
                if (eVar2 == null) {
                    eVar = LaunchActivity.R();
                } else {
                    eVar = eVar2;
                }
                if (eVar == null || (view instanceof yv4)) {
                    return;
                }
                c62 c62Var = chatAttachAlertPhotoLayout.V;
                try {
                    if (c62Var.d && chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1 && i == 0 && chatAttachAlertPhotoLayout.j1) {
                        eVar.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 18);
                    } else if (chatAttachAlertPhotoLayout.k1) {
                        if (Build.VERSION.SDK_INT >= 33) {
                            eVar.getParentActivity().requestPermissions(new String[]{"android.permission.READ_MEDIA_VIDEO", "android.permission.READ_MEDIA_IMAGES"}, 4);
                        } else {
                            eVar.getParentActivity().requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 4);
                        }
                    } else {
                        boolean z3 = c62Var.f;
                        if (z3 && i == chatAttachAlertPhotoLayout.a1) {
                            chatAttachAlertPhotoLayout.H0();
                            return;
                        }
                        boolean z4 = this.b;
                        if (i == 0 && z4 && chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1) {
                            chatAttachAlertPhotoLayout.H0();
                            return;
                        }
                        if (z3 && i > chatAttachAlertPhotoLayout.a1) {
                            i2 = i - 1;
                        } else {
                            i2 = i;
                        }
                        if (chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1 && z4) {
                            i2--;
                        }
                        long j = 0;
                        wu1 wu1Var = null;
                        if (chatAttachAlertPhotoLayout.E1) {
                            if (i2 == 0) {
                                if (view instanceof md0) {
                                    chatAttachAlertPhotoLayout.Q0((md0) view, null, 0L);
                                    s12Var.dismiss();
                                } else {
                                    return;
                                }
                            }
                            i2--;
                        }
                        List<Object> allPhotosArray = chatAttachAlertPhotoLayout.getAllPhotosArray();
                        if (i2 >= 0 && i2 < allPhotosArray.size()) {
                            boolean z5 = true;
                            if (allPhotosArray.get(i2) instanceof ds6) {
                                final ds6 ds6Var = (ds6) allPhotosArray.get(i2);
                                if (!ds6Var.h()) {
                                    chatAttachAlertPhotoLayout.H1 = ds6Var;
                                    final int i4 = i2;
                                    ds6Var.j(new Runnable() {
                                        @Override
                                        public final void run() {
                                            boolean z6 = ChatAttachAlertPhotoLayout.T1;
                                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = ChatAttachAlertPhotoLayout.this;
                                            s12 s12Var2 = chatAttachAlertPhotoLayout2.d;
                                            ds6 ds6Var2 = chatAttachAlertPhotoLayout2.H1;
                                            ds6 ds6Var3 = ds6Var;
                                            if (ds6Var2 == ds6Var3) {
                                                chatAttachAlertPhotoLayout2.H1 = null;
                                                if (!s12Var2.Z0 && s12Var2.isShowing() && s12Var2.K1 == chatAttachAlertPhotoLayout2 && !PhotoViewer.q0().W0()) {
                                                    List<Object> allPhotosArray2 = chatAttachAlertPhotoLayout2.getAllPhotosArray();
                                                    int size = allPhotosArray2.size();
                                                    int i5 = i4;
                                                    if (i5 < size && allPhotosArray2.get(i5) == ds6Var3) {
                                                        chatAttachAlertPhotoLayout2.G1.e(f, f2, i, view);
                                                    }
                                                }
                                            }
                                        }
                                    }, true);
                                    return;
                                }
                            }
                            m12 m12Var = s12Var.g3;
                            if (m12Var != null && m12Var.G1() && (allPhotosArray.get(i2) instanceof ds6)) {
                                ds6 ds6Var2 = (ds6) allPhotosArray.get(i2);
                                hashMap.clear();
                                if (ds6Var2 != null) {
                                    chatAttachAlertPhotoLayout.e0(ds6Var2, -1);
                                }
                                s12Var.B();
                                s12Var.g3.l1(7, true, true, 0, 0, 0L, s12Var.v0(), false, 0L);
                                hashMap.clear();
                                ChatAttachAlertPhotoLayout.U1.clear();
                                arrayList.clear();
                                hashMap.clear();
                                return;
                            }
                            PhotoViewer.q0().U1(null, eVar, wueVar);
                            PhotoViewer.q0().V1(s12Var);
                            PhotoViewer q0 = PhotoViewer.q0();
                            int i5 = s12Var.Z2;
                            boolean z6 = s12Var.a3;
                            q0.h = i5;
                            q0.n = z6;
                            if (s12Var.J0 && s12Var.K0) {
                                i3 = 11;
                                if (eVar2 instanceof wu1) {
                                    wu1Var = (wu1) eVar2;
                                }
                            } else if (s12Var.c2 != 0) {
                                i3 = 1;
                            } else {
                                if (eVar2 instanceof wu1) {
                                    wu1Var = (wu1) eVar2;
                                } else if (!s12Var.a1) {
                                    i3 = 4;
                                }
                                i3 = 0;
                            }
                            if (!s12Var.g3.Z()) {
                                pm.x1(eVar.getFragmentView().findFocus());
                                s12Var.j(s12Var.b.findFocus());
                            }
                            if (hashMap.size() > 0 && arrayList.size() > 0) {
                                Object obj = hashMap.get(arrayList.get(0));
                                if (obj instanceof ds6) {
                                    ((ds6) obj).a = s12Var.i0().getText();
                                }
                                if (obj instanceof hs6) {
                                    ((hs6) obj).I = s12Var.i0().getText();
                                }
                            }
                            if (s12Var.U0 != null) {
                                if (allPhotosArray.get(i2) instanceof ds6) {
                                    z = ((ds6) allPhotosArray.get(i2)).b;
                                } else {
                                    z = false;
                                }
                                s12Var.U0.e = z;
                            }
                            if (!(allPhotosArray.get(i2) instanceof ds6) || !((ds6) allPhotosArray.get(i2)).M) {
                                z5 = false;
                            }
                            Object obj2 = allPhotosArray.get(i2);
                            if (!(obj2 instanceof ds6) || !chatAttachAlertPhotoLayout.n0((ds6) obj2)) {
                                if (z5) {
                                    chatAttachAlertPhotoLayout.O0(i2, false);
                                }
                                g52 g52Var = new g52(chatAttachAlertPhotoLayout, i3, eVar, allPhotosArray, i2, wu1Var);
                                if (z5) {
                                    j = 250;
                                }
                                pm.i3(g52Var, j);
                            }
                        }
                    }
                } catch (Exception unused) {
                }
            }
        }
    }

    @Override
    public final void f(t0c t0cVar) {
        zxa zxaVar = (zxa) this.c;
        ?? tLMethod = new TLMethod();
        tLMethod.password = t0cVar;
        tLMethod.period = 600;
        ConnectionsManager.getInstance(zxaVar.a).sendRequest(tLMethod, new oua(zxaVar, (TwoStepVerificationActivity) this.d, this.b, (byte) 1));
    }

    @Override
    public final void q(bf bfVar, int i) {
        boolean z;
        ArrayList arrayList;
        ArrayList arrayList2;
        String str;
        switch (this.a) {
            case 0:
                e eVar = (e) this.c;
                s8d s8dVar = (s8d) this.d;
                boolean z2 = this.b;
                t8d c2 = eVar.getMessagesController().c2(s8dVar.id);
                if (c2 != null && c2.video_calls_available) {
                    z = true;
                } else {
                    z = false;
                }
                pei.m(s8dVar, z2, z, eVar.getParentActivity(), c2, eVar.getAccountInstance());
                return;
            case 1:
                z51 z51Var = (z51) this.c;
                boolean z3 = this.b;
                aff affVar = (aff) this.d;
                if (!z3) {
                    arrayList = z51Var.k;
                } else {
                    arrayList = z51Var.j;
                }
                arrayList.remove(Long.valueOf(affVar.y));
                z51Var.e.run();
                return;
            case 2:
                la1 la1Var = (la1) this.c;
                boolean z4 = this.b;
                boolean[] zArr = (boolean[]) this.d;
                if (z4) {
                    la1Var.getClass();
                    boolean z5 = zArr[0];
                    ?? tLMethod = new TLMethod();
                    tLMethod.revoke = z5;
                    la1Var.getConnectionsManager().sendRequest(tLMethod, new x91(la1Var, z5, (byte) 0));
                    la1Var.x.clear();
                    la1Var.y = false;
                    la1Var.I = true;
                    la1Var.w.setVisibility(8);
                    la1Var.c.j3.O(true);
                } else {
                    la1Var.getMessagesController().X(new ArrayList(la1Var.K), null, null, 0L, 0, zArr[0], 0);
                }
                la1Var.l0(false);
                return;
            case 3:
            case 5:
            case 7:
            case 9:
            default:
                x68 x68Var = (x68) this.c;
                boolean z6 = this.b;
                x68Var.J1();
                x68Var.k1((duc) this.d, null, null, true, new r58(x68Var, (byte) 5), new u58(x68Var, (byte) 6), z6);
                return;
            case 4:
                ((yf1) ((qf1) this.c).b).v0((sad) this.d, this.b, true);
                return;
            case 6:
                boolean z7 = this.b;
                fa2 fa2Var = (fa2) ((qf1) this.c).b;
                fa2Var.I1((sad) this.d, z7, true);
                fa2Var.l3.i0();
                return;
            case 8:
                yh4 yh4Var = (yh4) this.c;
                th4 th4Var = (th4) this.d;
                boolean z8 = this.b;
                short s = th4Var.j;
                if (s > 0) {
                    yh4Var.H &= ~s;
                } else {
                    if (z8) {
                        arrayList2 = yh4Var.J;
                    } else {
                        arrayList2 = yh4Var.K;
                    }
                    arrayList2.remove(Long.valueOf(th4Var.h));
                }
                yh4Var.t0();
                yh4Var.K0();
                yh4Var.s0(true);
                if (z8) {
                    yh4Var.A0(1, false);
                    return;
                }
                return;
            case 10:
                boolean z9 = this.b;
                String str2 = (String) this.d;
                e eVar2 = (e) this.c;
                try {
                    PackageInfo packageInfo = a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0);
                    Locale locale = Locale.US;
                    String str3 = packageInfo.versionName + " (" + packageInfo.versionCode + ")";
                    Intent intent = new Intent("android.intent.action.SENDTO");
                    intent.setData(Uri.parse("mailto:"));
                    if (z9) {
                        str = "recover@telegram.org";
                    } else {
                        str = "login@stel.com";
                    }
                    intent.putExtra("android.intent.extra.EMAIL", new String[]{str});
                    if (z9) {
                        intent.putExtra("android.intent.extra.SUBJECT", "Banned phone number: " + str2);
                        intent.putExtra("android.intent.extra.TEXT", "I'm trying to use my mobile phone number: " + str2 + "\nBut Telegram says it's banned. Please help.\n\nApp version: " + str3 + "\nOS version: SDK " + Build.VERSION.SDK_INT + "\nDevice Name: " + Build.MANUFACTURER + Build.MODEL + "\nLocale: " + Locale.getDefault());
                    } else {
                        intent.putExtra("android.intent.extra.SUBJECT", "Invalid phone number: " + str2);
                        intent.putExtra("android.intent.extra.TEXT", "I'm trying to use my mobile phone number: " + str2 + "\nBut Telegram says it's invalid. Please help.\n\nApp version: " + str3 + "\nOS version: SDK " + Build.VERSION.SDK_INT + "\nDevice Name: " + Build.MANUFACTURER + Build.MODEL + "\nLocale: " + Locale.getDefault());
                    }
                    eVar2.getParentActivity().startActivity(Intent.createChooser(intent, "Send email..."));
                    return;
                } catch (Exception unused) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar2.getParentActivity());
                    alertDialog$Builder.a.V = rf6.M0(2131745599, null);
                    alertDialog$Builder.a.X = rf6.M0(2131747735, "NoMailInstalled");
                    alertDialog$Builder.j(rf6.M0(2131747363, "OK"), null);
                    eVar2.showDialog(alertDialog$Builder.a);
                    return;
                }
        }
    }

    @Override
    public final Object then(Task task) {
        Context context = (Context) this.c;
        Intent intent = (Intent) this.d;
        if (s6i.a() && ((Integer) task.getResult()).intValue() == 402) {
            return e17.c(context, intent, this.b).continueWith(new mc((byte) 1), new lq3((byte) 25));
        }
        return task;
    }

    @Override
    public final boolean u(View view) {
        return false;
    }

    public li(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }

    public li(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    @Override
    public final void o(View view, float f, float f2) {
    }
}
