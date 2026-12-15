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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.TwoStepVerificationActivity;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.RtpSender;
public final class vh implements vd, fj9, vf9, Continuation, dx2, NativeLifecycleLock.NativePointerCallable, nhc {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;

    public vh(String str, e eVar, boolean z) {
        this.a = (byte) 10;
        this.b = z;
        this.d = str;
        this.c = eVar;
    }

    @Override
    public final Object a() {
        return CarResultStub.a((CarResultStub) this.c, this.b, (q41) this.d);
    }

    @Override
    public final void b(TLRPC.User user) {
        boolean z;
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        int[] iArr = (int[]) this.d;
        String str = LaunchActivity.D1;
        TLRPC.UserFull Y1 = oj7.s1(launchActivity.P).Y1(user.id);
        if (Y1 != null && Y1.video_calls_available) {
            z = true;
        } else {
            z = false;
        }
        lvc.m(user, this.b, z, launchActivity, Y1, k5.a(iArr[0]));
    }

    @Override
    public final Object call(long j) {
        Boolean lambda$setTrack$1;
        lambda$setTrack$1 = ((RtpSender) this.c).lambda$setTrack$1((MediaStreamTrack) this.d, this.b, j);
        return lambda$setTrack$1;
    }

    @Override
    public final void g(final float f, final float f2, final int i, final View view) {
        e eVar;
        int i2;
        int i3;
        boolean z;
        final ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.c;
        cyb cybVar = (cyb) this.d;
        ArrayList arrayList = ChatAttachAlertPhotoLayout.Z1;
        HashMap hashMap = ChatAttachAlertPhotoLayout.Y1;
        b32 b32Var = chatAttachAlertPhotoLayout.d;
        if (chatAttachAlertPhotoLayout.H0) {
            boolean z2 = b32Var.W0;
            e eVar2 = b32Var.k1;
            if (!z2) {
                if (eVar2 == null) {
                    eVar = LaunchActivity.Q();
                } else {
                    eVar = eVar2;
                }
                if (eVar == null || (view instanceof mx4)) {
                    return;
                }
                n72 n72Var = chatAttachAlertPhotoLayout.S;
                try {
                    if (n72Var.d && chatAttachAlertPhotoLayout.r1 == chatAttachAlertPhotoLayout.s1 && i == 0 && chatAttachAlertPhotoLayout.m1) {
                        eVar.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 18);
                    } else if (chatAttachAlertPhotoLayout.n1) {
                        if (Build.VERSION.SDK_INT >= 33) {
                            eVar.getParentActivity().requestPermissions(new String[]{"android.permission.READ_MEDIA_VIDEO", "android.permission.READ_MEDIA_IMAGES"}, 4);
                        } else {
                            eVar.getParentActivity().requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 4);
                        }
                    } else {
                        boolean z3 = n72Var.f;
                        if (z3 && i == chatAttachAlertPhotoLayout.X0) {
                            chatAttachAlertPhotoLayout.I0();
                            return;
                        }
                        boolean z4 = this.b;
                        if (i == 0 && z4 && chatAttachAlertPhotoLayout.r1 == chatAttachAlertPhotoLayout.s1) {
                            chatAttachAlertPhotoLayout.I0();
                            return;
                        }
                        if (z3 && i > chatAttachAlertPhotoLayout.X0) {
                            i2 = i - 1;
                        } else {
                            i2 = i;
                        }
                        if (chatAttachAlertPhotoLayout.r1 == chatAttachAlertPhotoLayout.s1 && z4) {
                            i2--;
                        }
                        long j = 0;
                        gw1 gw1Var = null;
                        if (chatAttachAlertPhotoLayout.H1) {
                            if (i2 == 0) {
                                if (view instanceof zc0) {
                                    chatAttachAlertPhotoLayout.R0((zc0) view, null, 0L);
                                    b32Var.dismiss();
                                } else {
                                    return;
                                }
                            }
                            i2--;
                        }
                        List<Object> allPhotosArray = chatAttachAlertPhotoLayout.getAllPhotosArray();
                        if (i2 >= 0 && i2 < allPhotosArray.size()) {
                            boolean z5 = true;
                            if (allPhotosArray.get(i2) instanceof wu6) {
                                final wu6 wu6Var = (wu6) allPhotosArray.get(i2);
                                if (!wu6Var.h()) {
                                    chatAttachAlertPhotoLayout.K1 = wu6Var;
                                    final int i4 = i2;
                                    wu6Var.j(new Runnable() {
                                        @Override
                                        public final void run() {
                                            boolean z6 = ChatAttachAlertPhotoLayout.W1;
                                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = ChatAttachAlertPhotoLayout.this;
                                            b32 b32Var2 = chatAttachAlertPhotoLayout2.d;
                                            wu6 wu6Var2 = chatAttachAlertPhotoLayout2.K1;
                                            wu6 wu6Var3 = wu6Var;
                                            if (wu6Var2 == wu6Var3) {
                                                chatAttachAlertPhotoLayout2.K1 = null;
                                                if (!b32Var2.W0 && b32Var2.isShowing() && b32Var2.H1 == chatAttachAlertPhotoLayout2 && !PhotoViewer.r0().V0()) {
                                                    List<Object> allPhotosArray2 = chatAttachAlertPhotoLayout2.getAllPhotosArray();
                                                    int size = allPhotosArray2.size();
                                                    int i5 = i4;
                                                    if (i5 < size && allPhotosArray2.get(i5) == wu6Var3) {
                                                        chatAttachAlertPhotoLayout2.J1.g(f, f2, i, view);
                                                    }
                                                }
                                            }
                                        }
                                    }, true);
                                    return;
                                }
                            }
                            v22 v22Var = b32Var.d3;
                            if (v22Var != null && v22Var.U1() && (allPhotosArray.get(i2) instanceof wu6)) {
                                wu6 wu6Var2 = (wu6) allPhotosArray.get(i2);
                                hashMap.clear();
                                if (wu6Var2 != null) {
                                    chatAttachAlertPhotoLayout.f0(wu6Var2, -1);
                                }
                                b32Var.C();
                                b32Var.d3.C1(7, true, true, 0, 0, 0L, b32Var.w0(), false, 0L);
                                hashMap.clear();
                                ChatAttachAlertPhotoLayout.X1.clear();
                                arrayList.clear();
                                hashMap.clear();
                                return;
                            }
                            PhotoViewer.r0().T1(null, eVar, cybVar);
                            PhotoViewer.r0().U1(b32Var);
                            PhotoViewer r0 = PhotoViewer.r0();
                            int i5 = b32Var.W2;
                            boolean z6 = b32Var.X2;
                            r0.h = i5;
                            r0.n = z6;
                            if (b32Var.G0 && b32Var.H0) {
                                i3 = 11;
                                if (eVar2 instanceof gw1) {
                                    gw1Var = (gw1) eVar2;
                                }
                            } else if (b32Var.Z1 != 0) {
                                i3 = 1;
                            } else {
                                if (eVar2 instanceof gw1) {
                                    gw1Var = (gw1) eVar2;
                                } else if (!b32Var.X0) {
                                    i3 = 4;
                                }
                                i3 = 0;
                            }
                            if (!b32Var.d3.V()) {
                                bm.w1(eVar.getFragmentView().findFocus());
                                b32Var.j(b32Var.b.findFocus());
                            }
                            if (hashMap.size() > 0 && arrayList.size() > 0) {
                                Object obj = hashMap.get(arrayList.get(0));
                                if (obj instanceof wu6) {
                                    ((wu6) obj).a = b32Var.j0().getText();
                                }
                                if (obj instanceof av6) {
                                    ((av6) obj).I = b32Var.j0().getText();
                                }
                            }
                            if (b32Var.R0 != null) {
                                if (allPhotosArray.get(i2) instanceof wu6) {
                                    z = ((wu6) allPhotosArray.get(i2)).b;
                                } else {
                                    z = false;
                                }
                                b32Var.R0.e = z;
                            }
                            if (!(allPhotosArray.get(i2) instanceof wu6) || !((wu6) allPhotosArray.get(i2)).M) {
                                z5 = false;
                            }
                            Object obj2 = allPhotosArray.get(i2);
                            if (!(obj2 instanceof wu6) || !chatAttachAlertPhotoLayout.o0((wu6) obj2)) {
                                if (z5) {
                                    chatAttachAlertPhotoLayout.P0(i2, false);
                                }
                                r62 r62Var = new r62(chatAttachAlertPhotoLayout, i3, eVar, allPhotosArray, i2, gw1Var);
                                if (z5) {
                                    j = 250;
                                }
                                bm.g3(r62Var, j);
                            }
                        }
                    }
                } catch (Exception unused) {
                }
            }
        }
    }

    @Override
    public final void h(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        v4b v4bVar = (v4b) this.c;
        TL_account.getTmpPassword gettmppassword = new TL_account.getTmpPassword();
        gettmppassword.password = tL_inputCheckPasswordSRP;
        gettmppassword.period = 600;
        ConnectionsManager.getInstance(v4bVar.a).sendRequest(gettmppassword, new k2b(v4bVar, (TwoStepVerificationActivity) this.d, this.b, (byte) 0));
    }

    @Override
    public final void o(de deVar, int i) {
        boolean z;
        ArrayList arrayList;
        ArrayList arrayList2;
        String str;
        switch (this.a) {
            case 0:
                e eVar = (e) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                boolean z2 = this.b;
                TLRPC.UserFull Y1 = eVar.getMessagesController().Y1(user.id);
                if (Y1 != null && Y1.video_calls_available) {
                    z = true;
                } else {
                    z = false;
                }
                lvc.m(user, z2, z, eVar.getParentActivity(), Y1, eVar.getAccountInstance());
                return;
            case 1:
                d61 d61Var = (d61) this.c;
                boolean z3 = this.b;
                kic kicVar = (kic) this.d;
                if (!z3) {
                    arrayList = d61Var.k;
                } else {
                    arrayList = d61Var.j;
                }
                arrayList.remove(Long.valueOf(kicVar.y));
                d61Var.e.run();
                return;
            case 2:
                wa1 wa1Var = (wa1) this.c;
                boolean z4 = this.b;
                boolean[] zArr = (boolean[]) this.d;
                if (z4) {
                    wa1Var.getClass();
                    boolean z5 = zArr[0];
                    TLRPC.TL_messages_deletePhoneCallHistory tL_messages_deletePhoneCallHistory = new TLRPC.TL_messages_deletePhoneCallHistory();
                    tL_messages_deletePhoneCallHistory.revoke = z5;
                    wa1Var.getConnectionsManager().sendRequest(tL_messages_deletePhoneCallHistory, new fa1((byte) 0, wa1Var, z5));
                    wa1Var.x.clear();
                    wa1Var.y = false;
                    wa1Var.F = true;
                    wa1Var.w.setVisibility(8);
                    wa1Var.c.h3.O(true);
                } else {
                    wa1Var.getMessagesController().X(new ArrayList(wa1Var.H), null, null, 0L, 0, zArr[0], 0);
                }
                wa1Var.f0(false);
                return;
            case 3:
            case 5:
            case 7:
            case 9:
            default:
                u98 u98Var = (u98) this.c;
                boolean z6 = this.b;
                u98Var.C1();
                u98Var.d1((TLRPC.TL_secureRequiredType) this.d, null, null, true, new j88(u98Var, (byte) 4), new m88(u98Var, (byte) 6), z6);
                return;
            case 4:
                ((zf1) this.c).a.p0((TLRPC.TL_username) this.d, this.b, true);
                return;
            case 6:
                boolean z7 = this.b;
                tb2 tb2Var = ((rb2) this.c).a;
                tb2Var.G1((TLRPC.TL_username) this.d, z7, true);
                tb2Var.j3.c0();
                return;
            case 8:
                nj4 nj4Var = (nj4) this.c;
                ej4 ej4Var = (ej4) this.d;
                boolean z8 = this.b;
                short s = ej4Var.j;
                if (s > 0) {
                    nj4Var.E &= ~s;
                } else {
                    if (z8) {
                        arrayList2 = nj4Var.G;
                    } else {
                        arrayList2 = nj4Var.H;
                    }
                    arrayList2.remove(Long.valueOf(ej4Var.h));
                }
                nj4Var.n0();
                nj4Var.D0();
                nj4Var.m0(true);
                if (z8) {
                    nj4Var.u0(1, false);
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
                    alertDialog$Builder.a.S = ki6.M0(2131745710, null);
                    alertDialog$Builder.a.U = ki6.M0(2131747845, "NoMailInstalled");
                    alertDialog$Builder.j(ki6.M0(2131747473, "OK"), null);
                    eVar2.showDialog(alertDialog$Builder.a);
                    return;
                }
        }
    }

    @Override
    public final Object then(Task task) {
        Context context = (Context) this.c;
        Intent intent = (Intent) this.d;
        if (i7f.a() && ((Integer) task.getResult()).intValue() == 402) {
            return x37.f(context, intent, this.b).continueWith(new tc((byte) 1), new wu3((byte) 21));
        }
        return task;
    }

    @Override
    public final boolean z(View view) {
        return false;
    }

    public vh(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }

    public vh(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    @Override
    public final void l(View view, float f, float f2) {
    }
}
