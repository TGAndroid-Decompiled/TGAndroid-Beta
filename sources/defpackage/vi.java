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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.TwoStepVerificationActivity;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.RtpSender;
public final class vi implements ve, nr9, do9, Continuation, cz2, NativeLifecycleLock.NativePointerCallable, nbe {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;

    public vi(String str, e eVar, boolean z) {
        this.a = (byte) 10;
        this.b = z;
        this.d = str;
        this.c = eVar;
    }

    @Override
    public final Object a() {
        return CarResultStub.a((CarResultStub) this.c, this.b, (b61) this.d);
    }

    @Override
    public final void b(TLRPC.User user) {
        boolean z;
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        int[] iArr = (int[]) this.d;
        String str = LaunchActivity.I1;
        TLRPC.UserFull c2 = kq7.w1(launchActivity.S).c2(user.id);
        if (c2 != null && c2.video_calls_available) {
            z = true;
        } else {
            z = false;
        }
        lre.m(user, this.b, z, launchActivity, c2, k5.a(iArr[0]));
    }

    @Override
    public final Object call(long j) {
        Boolean lambda$setTrack$1;
        lambda$setTrack$1 = ((RtpSender) this.c).lambda$setTrack$1((MediaStreamTrack) this.d, this.b, j);
        return lambda$setTrack$1;
    }

    @Override
    public final void d(final float f, final float f2, final int i, final View view) {
        e eVar;
        int i2;
        int i3;
        boolean z;
        final ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.c;
        krd krdVar = (krd) this.d;
        ArrayList arrayList = ChatAttachAlertPhotoLayout.W1;
        HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
        t42 t42Var = chatAttachAlertPhotoLayout.d;
        if (chatAttachAlertPhotoLayout.K0) {
            boolean z2 = t42Var.Z0;
            e eVar2 = t42Var.n1;
            if (!z2) {
                if (eVar2 == null) {
                    eVar = LaunchActivity.R();
                } else {
                    eVar = eVar2;
                }
                if (eVar == null || (view instanceof n25)) {
                    return;
                }
                g92 g92Var = chatAttachAlertPhotoLayout.V;
                try {
                    if (g92Var.d && chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1 && i == 0 && chatAttachAlertPhotoLayout.j1) {
                        eVar.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 18);
                    } else if (chatAttachAlertPhotoLayout.k1) {
                        if (Build.VERSION.SDK_INT >= 33) {
                            eVar.getParentActivity().requestPermissions(new String[]{"android.permission.READ_MEDIA_VIDEO", "android.permission.READ_MEDIA_IMAGES"}, 4);
                        } else {
                            eVar.getParentActivity().requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 4);
                        }
                    } else {
                        boolean z3 = g92Var.f;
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
                        rx1 rx1Var = null;
                        if (chatAttachAlertPhotoLayout.E1) {
                            if (i2 == 0) {
                                if (view instanceof ie0) {
                                    chatAttachAlertPhotoLayout.Q0((ie0) view, null, 0L);
                                    t42Var.dismiss();
                                } else {
                                    return;
                                }
                            }
                            i2--;
                        }
                        List<Object> allPhotosArray = chatAttachAlertPhotoLayout.getAllPhotosArray();
                        if (i2 >= 0 && i2 < allPhotosArray.size()) {
                            boolean z5 = true;
                            if (allPhotosArray.get(i2) instanceof t17) {
                                final t17 t17Var = (t17) allPhotosArray.get(i2);
                                if (!t17Var.h()) {
                                    chatAttachAlertPhotoLayout.H1 = t17Var;
                                    final int i4 = i2;
                                    t17Var.j(new Runnable() {
                                        @Override
                                        public final void run() {
                                            boolean z6 = ChatAttachAlertPhotoLayout.T1;
                                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = ChatAttachAlertPhotoLayout.this;
                                            t42 t42Var2 = chatAttachAlertPhotoLayout2.d;
                                            t17 t17Var2 = chatAttachAlertPhotoLayout2.H1;
                                            t17 t17Var3 = t17Var;
                                            if (t17Var2 == t17Var3) {
                                                chatAttachAlertPhotoLayout2.H1 = null;
                                                if (!t42Var2.Z0 && t42Var2.isShowing() && t42Var2.K1 == chatAttachAlertPhotoLayout2 && !PhotoViewer.s0().W0()) {
                                                    List<Object> allPhotosArray2 = chatAttachAlertPhotoLayout2.getAllPhotosArray();
                                                    int size = allPhotosArray2.size();
                                                    int i5 = i4;
                                                    if (i5 < size && allPhotosArray2.get(i5) == t17Var3) {
                                                        chatAttachAlertPhotoLayout2.G1.d(f, f2, i, view);
                                                    }
                                                }
                                            }
                                        }
                                    }, true);
                                    return;
                                }
                            }
                            n42 n42Var = t42Var.g3;
                            if (n42Var != null && n42Var.K0() && (allPhotosArray.get(i2) instanceof t17)) {
                                t17 t17Var2 = (t17) allPhotosArray.get(i2);
                                hashMap.clear();
                                if (t17Var2 != null) {
                                    chatAttachAlertPhotoLayout.f0(t17Var2, -1);
                                }
                                t42Var.B();
                                t42Var.g3.J0(7, true, true, 0, 0, 0L, t42Var.w0(), false, 0L);
                                hashMap.clear();
                                ChatAttachAlertPhotoLayout.U1.clear();
                                arrayList.clear();
                                hashMap.clear();
                                return;
                            }
                            PhotoViewer.s0().U1(null, eVar, krdVar);
                            PhotoViewer.s0().V1(t42Var);
                            PhotoViewer s0 = PhotoViewer.s0();
                            int i5 = t42Var.Z2;
                            boolean z6 = t42Var.a3;
                            s0.h = i5;
                            s0.n = z6;
                            if (t42Var.J0 && t42Var.K0) {
                                i3 = 11;
                                if (eVar2 instanceof rx1) {
                                    rx1Var = (rx1) eVar2;
                                }
                            } else if (t42Var.c2 != 0) {
                                i3 = 1;
                            } else {
                                if (eVar2 instanceof rx1) {
                                    rx1Var = (rx1) eVar2;
                                } else if (!t42Var.a1) {
                                    i3 = 4;
                                }
                                i3 = 0;
                            }
                            if (!t42Var.g3.I()) {
                                an.x1(eVar.getFragmentView().findFocus());
                                t42Var.j(t42Var.b.findFocus());
                            }
                            if (hashMap.size() > 0 && arrayList.size() > 0) {
                                Object obj = hashMap.get(arrayList.get(0));
                                if (obj instanceof t17) {
                                    ((t17) obj).a = t42Var.j0().getText();
                                }
                                if (obj instanceof x17) {
                                    ((x17) obj).I = t42Var.j0().getText();
                                }
                            }
                            if (t42Var.U0 != null) {
                                if (allPhotosArray.get(i2) instanceof t17) {
                                    z = ((t17) allPhotosArray.get(i2)).b;
                                } else {
                                    z = false;
                                }
                                t42Var.U0.e = z;
                            }
                            if (!(allPhotosArray.get(i2) instanceof t17) || !((t17) allPhotosArray.get(i2)).M) {
                                z5 = false;
                            }
                            Object obj2 = allPhotosArray.get(i2);
                            if (!(obj2 instanceof t17) || !chatAttachAlertPhotoLayout.o0((t17) obj2)) {
                                if (z5) {
                                    chatAttachAlertPhotoLayout.O0(i2, false);
                                }
                                j82 j82Var = new j82(chatAttachAlertPhotoLayout, i3, eVar, allPhotosArray, i2, rx1Var);
                                if (z5) {
                                    j = 250;
                                }
                                an.i3(j82Var, j);
                            }
                        }
                    }
                } catch (Exception unused) {
                }
            }
        }
    }

    @Override
    public final void e(d4c d4cVar) {
        geb gebVar = (geb) this.c;
        ?? tLMethod = new TLMethod();
        tLMethod.password = d4cVar;
        tLMethod.period = 600;
        ConnectionsManager.getInstance(gebVar.a).sendRequest(tLMethod, new kab(gebVar, (TwoStepVerificationActivity) this.d, this.b, (byte) 1));
    }

    @Override
    public final void o(df dfVar, int i) {
        boolean z;
        ArrayList arrayList;
        ArrayList arrayList2;
        String str;
        switch (this.a) {
            case 0:
                e eVar = (e) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                boolean z2 = this.b;
                TLRPC.UserFull c2 = eVar.getMessagesController().c2(user.id);
                if (c2 != null && c2.video_calls_available) {
                    z = true;
                } else {
                    z = false;
                }
                lre.m(user, z2, z, eVar.getParentActivity(), c2, eVar.getAccountInstance());
                return;
            case 1:
                o71 o71Var = (o71) this.c;
                boolean z3 = this.b;
                lce lceVar = (lce) this.d;
                if (!z3) {
                    arrayList = o71Var.k;
                } else {
                    arrayList = o71Var.j;
                }
                arrayList.remove(Long.valueOf(lceVar.y));
                o71Var.e.run();
                return;
            case 2:
                gc1 gc1Var = (gc1) this.c;
                boolean z4 = this.b;
                boolean[] zArr = (boolean[]) this.d;
                if (z4) {
                    gc1Var.getClass();
                    boolean z5 = zArr[0];
                    ?? tLMethod = new TLMethod();
                    tLMethod.revoke = z5;
                    gc1Var.getConnectionsManager().sendRequest(tLMethod, new pb1((byte) 0, gc1Var, z5));
                    gc1Var.x.clear();
                    gc1Var.y = false;
                    gc1Var.I = true;
                    gc1Var.w.setVisibility(8);
                    gc1Var.c.j3.O(true);
                } else {
                    gc1Var.getMessagesController().X(new ArrayList(gc1Var.K), null, null, 0L, 0, zArr[0], 0);
                }
                gc1Var.m0(false);
                return;
            case 3:
            case 5:
            case 7:
            case 9:
            default:
                rh8 rh8Var = (rh8) this.c;
                boolean z6 = this.b;
                rh8Var.J1();
                rh8Var.k1((e8c) this.d, null, null, true, new hg8(rh8Var, (byte) 5), new kg8(rh8Var, (byte) 6), z6);
                return;
            case 4:
                ((mh1) this.c).a.w0((cgc) this.d, this.b, true);
                return;
            case 6:
                boolean z7 = this.b;
                pd2 pd2Var = ((od2) this.c).a;
                pd2Var.I1((cgc) this.d, z7, true);
                pd2Var.l3.j0();
                return;
            case 8:
                zn4 zn4Var = (zn4) this.c;
                rn4 rn4Var = (rn4) this.d;
                boolean z8 = this.b;
                short s = rn4Var.j;
                if (s > 0) {
                    zn4Var.H &= ~s;
                } else {
                    if (z8) {
                        arrayList2 = zn4Var.J;
                    } else {
                        arrayList2 = zn4Var.K;
                    }
                    arrayList2.remove(Long.valueOf(rn4Var.h));
                }
                zn4Var.u0();
                zn4Var.K0();
                zn4Var.t0(true);
                if (z8) {
                    zn4Var.B0(1, false);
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
                    alertDialog$Builder.a.V = qo6.M0(2131745632, null);
                    alertDialog$Builder.a.X = qo6.M0(2131747768, "NoMailInstalled");
                    alertDialog$Builder.j(qo6.M0(2131747396, "OK"), null);
                    eVar2.showDialog(alertDialog$Builder.a);
                    return;
                }
        }
    }

    @Override
    public final Object then(Task task) {
        Context context = (Context) this.c;
        Intent intent = (Intent) this.d;
        if (c4h.a() && ((Integer) task.getResult()).intValue() == 402) {
            return sa7.b(context, intent, this.b).continueWith(new oc((byte) 1), new bv3((byte) 25));
        }
        return task;
    }

    @Override
    public final boolean u(View view) {
        return false;
    }

    public vi(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }

    public vi(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    @Override
    public final void q(View view, float f, float f2) {
    }
}
