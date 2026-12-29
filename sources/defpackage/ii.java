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
public final class ii implements re, ak9, rg9, Continuation, kw2, NativeLifecycleLock.NativePointerCallable, y5f {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;

    public ii(String str, e eVar, boolean z) {
        this.a = (byte) 10;
        this.b = z;
        this.d = str;
        this.c = eVar;
    }

    @Override
    public final Object a() {
        return CarResultStub.a((CarResultStub) this.c, this.b, (z41) this.d);
    }

    @Override
    public final void b(k2d k2dVar) {
        boolean z;
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        int[] iArr = (int[]) this.d;
        String str = LaunchActivity.I1;
        l2d c2 = mk7.w1(launchActivity.S).c2(k2dVar.id);
        if (c2 != null && c2.video_calls_available) {
            z = true;
        } else {
            z = false;
        }
        ulf.m(k2dVar, this.b, z, launchActivity, c2, j5.a(iArr[0]));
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
        ule uleVar = (ule) this.d;
        ArrayList arrayList = ChatAttachAlertPhotoLayout.W1;
        HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
        w22 w22Var = chatAttachAlertPhotoLayout.d;
        if (chatAttachAlertPhotoLayout.K0) {
            boolean z2 = w22Var.Z0;
            e eVar2 = w22Var.n1;
            if (!z2) {
                if (eVar2 == null) {
                    eVar = LaunchActivity.R();
                } else {
                    eVar = eVar2;
                }
                if (eVar == null || (view instanceof oy4)) {
                    return;
                }
                h72 h72Var = chatAttachAlertPhotoLayout.V;
                try {
                    if (h72Var.d && chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1 && i == 0 && chatAttachAlertPhotoLayout.j1) {
                        eVar.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 18);
                    } else if (chatAttachAlertPhotoLayout.k1) {
                        if (Build.VERSION.SDK_INT >= 33) {
                            eVar.getParentActivity().requestPermissions(new String[]{"android.permission.READ_MEDIA_VIDEO", "android.permission.READ_MEDIA_IMAGES"}, 4);
                        } else {
                            eVar.getParentActivity().requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 4);
                        }
                    } else {
                        boolean z3 = h72Var.f;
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
                        yv1 yv1Var = null;
                        if (chatAttachAlertPhotoLayout.E1) {
                            if (i2 == 0) {
                                if (view instanceof rd0) {
                                    chatAttachAlertPhotoLayout.Q0((rd0) view, null, 0L);
                                    w22Var.dismiss();
                                } else {
                                    return;
                                }
                            }
                            i2--;
                        }
                        List<Object> allPhotosArray = chatAttachAlertPhotoLayout.getAllPhotosArray();
                        if (i2 >= 0 && i2 < allPhotosArray.size()) {
                            boolean z5 = true;
                            if (allPhotosArray.get(i2) instanceof bw6) {
                                final bw6 bw6Var = (bw6) allPhotosArray.get(i2);
                                if (!bw6Var.h()) {
                                    chatAttachAlertPhotoLayout.H1 = bw6Var;
                                    final int i4 = i2;
                                    bw6Var.j(new Runnable() {
                                        @Override
                                        public final void run() {
                                            boolean z6 = ChatAttachAlertPhotoLayout.T1;
                                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = ChatAttachAlertPhotoLayout.this;
                                            w22 w22Var2 = chatAttachAlertPhotoLayout2.d;
                                            bw6 bw6Var2 = chatAttachAlertPhotoLayout2.H1;
                                            bw6 bw6Var3 = bw6Var;
                                            if (bw6Var2 == bw6Var3) {
                                                chatAttachAlertPhotoLayout2.H1 = null;
                                                if (!w22Var2.Z0 && w22Var2.isShowing() && w22Var2.K1 == chatAttachAlertPhotoLayout2 && !PhotoViewer.s0().W0()) {
                                                    List<Object> allPhotosArray2 = chatAttachAlertPhotoLayout2.getAllPhotosArray();
                                                    int size = allPhotosArray2.size();
                                                    int i5 = i4;
                                                    if (i5 < size && allPhotosArray2.get(i5) == bw6Var3) {
                                                        chatAttachAlertPhotoLayout2.G1.e(f, f2, i, view);
                                                    }
                                                }
                                            }
                                        }
                                    }, true);
                                    return;
                                }
                            }
                            q22 q22Var = w22Var.g3;
                            if (q22Var != null && q22Var.L1() && (allPhotosArray.get(i2) instanceof bw6)) {
                                bw6 bw6Var2 = (bw6) allPhotosArray.get(i2);
                                hashMap.clear();
                                if (bw6Var2 != null) {
                                    chatAttachAlertPhotoLayout.f0(bw6Var2, -1);
                                }
                                w22Var.B();
                                w22Var.g3.r1(7, true, true, 0, 0, 0L, w22Var.w0(), false, 0L);
                                hashMap.clear();
                                ChatAttachAlertPhotoLayout.U1.clear();
                                arrayList.clear();
                                hashMap.clear();
                                return;
                            }
                            PhotoViewer.s0().U1(null, eVar, uleVar);
                            PhotoViewer.s0().V1(w22Var);
                            PhotoViewer s0 = PhotoViewer.s0();
                            int i5 = w22Var.Z2;
                            boolean z6 = w22Var.a3;
                            s0.h = i5;
                            s0.n = z6;
                            if (w22Var.J0 && w22Var.K0) {
                                i3 = 11;
                                if (eVar2 instanceof yv1) {
                                    yv1Var = (yv1) eVar2;
                                }
                            } else if (w22Var.c2 != 0) {
                                i3 = 1;
                            } else {
                                if (eVar2 instanceof yv1) {
                                    yv1Var = (yv1) eVar2;
                                } else if (!w22Var.a1) {
                                    i3 = 4;
                                }
                                i3 = 0;
                            }
                            if (!w22Var.g3.Z()) {
                                nm.x1(eVar.getFragmentView().findFocus());
                                w22Var.j(w22Var.b.findFocus());
                            }
                            if (hashMap.size() > 0 && arrayList.size() > 0) {
                                Object obj = hashMap.get(arrayList.get(0));
                                if (obj instanceof bw6) {
                                    ((bw6) obj).a = w22Var.j0().getText();
                                }
                                if (obj instanceof fw6) {
                                    ((fw6) obj).I = w22Var.j0().getText();
                                }
                            }
                            if (w22Var.U0 != null) {
                                if (allPhotosArray.get(i2) instanceof bw6) {
                                    z = ((bw6) allPhotosArray.get(i2)).b;
                                } else {
                                    z = false;
                                }
                                w22Var.U0.e = z;
                            }
                            if (!(allPhotosArray.get(i2) instanceof bw6) || !((bw6) allPhotosArray.get(i2)).M) {
                                z5 = false;
                            }
                            Object obj2 = allPhotosArray.get(i2);
                            if (!(obj2 instanceof bw6) || !chatAttachAlertPhotoLayout.o0((bw6) obj2)) {
                                if (z5) {
                                    chatAttachAlertPhotoLayout.O0(i2, false);
                                }
                                k62 k62Var = new k62(chatAttachAlertPhotoLayout, i3, eVar, allPhotosArray, i2, yv1Var);
                                if (z5) {
                                    j = 250;
                                }
                                nm.i3(k62Var, j);
                            }
                        }
                    }
                } catch (Exception unused) {
                }
            }
        }
    }

    @Override
    public final void f(p5c p5cVar) {
        v4b v4bVar = (v4b) this.c;
        ?? tLMethod = new TLMethod();
        tLMethod.password = p5cVar;
        tLMethod.period = 600;
        ConnectionsManager.getInstance(v4bVar.a).sendRequest(tLMethod, new d1b(v4bVar, (TwoStepVerificationActivity) this.d, this.b, (byte) 1));
    }

    @Override
    public final Object then(Task task) {
        Context context = (Context) this.c;
        Intent intent = (Intent) this.d;
        if (kyh.a() && ((Integer) task.getResult()).intValue() == 402) {
            return c57.f(context, intent, this.b).continueWith(new lc((byte) 1), new bs3((byte) 25));
        }
        return task;
    }

    @Override
    public final void u(ze zeVar, int i) {
        boolean z;
        ArrayList arrayList;
        ArrayList arrayList2;
        String str;
        switch (this.a) {
            case 0:
                e eVar = (e) this.c;
                k2d k2dVar = (k2d) this.d;
                boolean z2 = this.b;
                l2d c2 = eVar.getMessagesController().c2(k2dVar.id);
                if (c2 != null && c2.video_calls_available) {
                    z = true;
                } else {
                    z = false;
                }
                ulf.m(k2dVar, z2, z, eVar.getParentActivity(), c2, eVar.getAccountInstance());
                return;
            case 1:
                l61 l61Var = (l61) this.c;
                boolean z3 = this.b;
                v6f v6fVar = (v6f) this.d;
                if (!z3) {
                    arrayList = l61Var.k;
                } else {
                    arrayList = l61Var.j;
                }
                arrayList.remove(Long.valueOf(v6fVar.y));
                l61Var.e.run();
                return;
            case 2:
                ab1 ab1Var = (ab1) this.c;
                boolean z4 = this.b;
                boolean[] zArr = (boolean[]) this.d;
                if (z4) {
                    ab1Var.getClass();
                    boolean z5 = zArr[0];
                    ?? tLMethod = new TLMethod();
                    tLMethod.revoke = z5;
                    ab1Var.getConnectionsManager().sendRequest(tLMethod, new la1(ab1Var, z5, (byte) 0));
                    ab1Var.x.clear();
                    ab1Var.y = false;
                    ab1Var.I = true;
                    ab1Var.w.setVisibility(8);
                    ab1Var.c.j3.O(true);
                } else {
                    ab1Var.getMessagesController().X(new ArrayList(ab1Var.K), null, null, 0L, 0, zArr[0], 0);
                }
                ab1Var.m0(false);
                return;
            case 3:
            case 5:
            case 7:
            case 9:
            default:
                mb8 mb8Var = (mb8) this.c;
                boolean z6 = this.b;
                mb8Var.J1();
                mb8Var.k1((upc) this.d, null, null, true, new ea8(mb8Var, (byte) 5), new ha8(mb8Var, (byte) 6), z6);
                return;
            case 4:
                ((fg1) this.c).a.w0((a4d) this.d, this.b, true);
                return;
            case 6:
                boolean z7 = this.b;
                nb2 nb2Var = ((mb2) this.c).a;
                nb2Var.I1((a4d) this.d, z7, true);
                nb2Var.l3.j0();
                return;
            case 8:
                ik4 ik4Var = (ik4) this.c;
                ak4 ak4Var = (ak4) this.d;
                boolean z8 = this.b;
                short s = ak4Var.j;
                if (s > 0) {
                    ik4Var.H &= ~s;
                } else {
                    if (z8) {
                        arrayList2 = ik4Var.J;
                    } else {
                        arrayList2 = ik4Var.K;
                    }
                    arrayList2.remove(Long.valueOf(ak4Var.h));
                }
                ik4Var.u0();
                ik4Var.K0();
                ik4Var.t0(true);
                if (z8) {
                    ik4Var.B0(1, false);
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
                    alertDialog$Builder.a.V = fj6.M0(2131745599, null);
                    alertDialog$Builder.a.X = fj6.M0(2131747735, "NoMailInstalled");
                    alertDialog$Builder.j(fj6.M0(2131747363, "OK"), null);
                    eVar2.showDialog(alertDialog$Builder.a);
                    return;
                }
        }
    }

    @Override
    public final boolean z(View view) {
        return false;
    }

    public ii(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }

    public ii(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    @Override
    public final void r(View view, float f, float f2) {
    }
}
