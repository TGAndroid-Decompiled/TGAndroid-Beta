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
import org.telegram.tlgen.TLMethod_account_getTmpPassword;
import org.telegram.tlgen.TLMethod_messages_deletePhoneCallHistory;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.TwoStepVerificationActivity;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.RtpSender;
public final class vh implements vd, al9, qh9, Continuation, ax2, NativeLifecycleLock.NativePointerCallable, bkc {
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
        return CarResultStub.a((CarResultStub) this.c, this.b, (n41) this.d);
    }

    @Override
    public final void b(TLRPC.User user) {
        boolean z;
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        int[] iArr = (int[]) this.d;
        String str = LaunchActivity.G1;
        TLRPC.UserFull a2 = pk7.u1(launchActivity.P).a2(user.id);
        if (a2 != null && a2.video_calls_available) {
            z = true;
        } else {
            z = false;
        }
        syc.m(user, this.b, z, launchActivity, a2, k5.a(iArr[0]));
    }

    @Override
    public final Object call(long j) {
        Boolean lambda$setTrack$1;
        lambda$setTrack$1 = ((RtpSender) this.c).lambda$setTrack$1((MediaStreamTrack) this.d, this.b, j);
        return lambda$setTrack$1;
    }

    @Override
    public final void f(final float f, final float f2, final int i, final View view) {
        e eVar;
        int i2;
        int i3;
        boolean z;
        final ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.c;
        k0c k0cVar = (k0c) this.d;
        ArrayList arrayList = ChatAttachAlertPhotoLayout.T1;
        HashMap hashMap = ChatAttachAlertPhotoLayout.S1;
        u22 u22Var = chatAttachAlertPhotoLayout.d;
        if (chatAttachAlertPhotoLayout.H0) {
            boolean z2 = u22Var.W0;
            e eVar2 = u22Var.k1;
            if (!z2) {
                if (eVar2 == null) {
                    eVar = LaunchActivity.R();
                } else {
                    eVar = eVar2;
                }
                if (eVar == null || (view instanceof rx4)) {
                    return;
                }
                i72 i72Var = chatAttachAlertPhotoLayout.S;
                try {
                    if (i72Var.d && chatAttachAlertPhotoLayout.l1 == chatAttachAlertPhotoLayout.m1 && i == 0 && chatAttachAlertPhotoLayout.g1) {
                        eVar.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 18);
                    } else if (chatAttachAlertPhotoLayout.h1) {
                        if (Build.VERSION.SDK_INT >= 33) {
                            eVar.getParentActivity().requestPermissions(new String[]{"android.permission.READ_MEDIA_VIDEO", "android.permission.READ_MEDIA_IMAGES"}, 4);
                        } else {
                            eVar.getParentActivity().requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 4);
                        }
                    } else {
                        boolean z3 = i72Var.f;
                        if (z3 && i == chatAttachAlertPhotoLayout.X0) {
                            chatAttachAlertPhotoLayout.H0();
                            return;
                        }
                        boolean z4 = this.b;
                        if (i == 0 && z4 && chatAttachAlertPhotoLayout.l1 == chatAttachAlertPhotoLayout.m1) {
                            chatAttachAlertPhotoLayout.H0();
                            return;
                        }
                        if (z3 && i > chatAttachAlertPhotoLayout.X0) {
                            i2 = i - 1;
                        } else {
                            i2 = i;
                        }
                        if (chatAttachAlertPhotoLayout.l1 == chatAttachAlertPhotoLayout.m1 && z4) {
                            i2--;
                        }
                        long j = 0;
                        zv1 zv1Var = null;
                        if (chatAttachAlertPhotoLayout.B1) {
                            if (i2 == 0) {
                                if (view instanceof zc0) {
                                    chatAttachAlertPhotoLayout.Q0((zc0) view, null, 0L);
                                    u22Var.dismiss();
                                } else {
                                    return;
                                }
                            }
                            i2--;
                        }
                        List<Object> allPhotosArray = chatAttachAlertPhotoLayout.getAllPhotosArray();
                        if (i2 >= 0 && i2 < allPhotosArray.size()) {
                            boolean z5 = true;
                            if (allPhotosArray.get(i2) instanceof xv6) {
                                final xv6 xv6Var = (xv6) allPhotosArray.get(i2);
                                if (!xv6Var.h()) {
                                    chatAttachAlertPhotoLayout.E1 = xv6Var;
                                    final int i4 = i2;
                                    xv6Var.j(new Runnable() {
                                        @Override
                                        public final void run() {
                                            boolean z6 = ChatAttachAlertPhotoLayout.Q1;
                                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = ChatAttachAlertPhotoLayout.this;
                                            u22 u22Var2 = chatAttachAlertPhotoLayout2.d;
                                            xv6 xv6Var2 = chatAttachAlertPhotoLayout2.E1;
                                            xv6 xv6Var3 = xv6Var;
                                            if (xv6Var2 == xv6Var3) {
                                                chatAttachAlertPhotoLayout2.E1 = null;
                                                if (!u22Var2.W0 && u22Var2.isShowing() && u22Var2.H1 == chatAttachAlertPhotoLayout2 && !PhotoViewer.s0().W0()) {
                                                    List<Object> allPhotosArray2 = chatAttachAlertPhotoLayout2.getAllPhotosArray();
                                                    int size = allPhotosArray2.size();
                                                    int i5 = i4;
                                                    if (i5 < size && allPhotosArray2.get(i5) == xv6Var3) {
                                                        chatAttachAlertPhotoLayout2.D1.f(f, f2, i, view);
                                                    }
                                                }
                                            }
                                        }
                                    }, true);
                                    return;
                                }
                            }
                            o22 o22Var = u22Var.d3;
                            if (o22Var != null && o22Var.I0() && (allPhotosArray.get(i2) instanceof xv6)) {
                                xv6 xv6Var2 = (xv6) allPhotosArray.get(i2);
                                hashMap.clear();
                                if (xv6Var2 != null) {
                                    chatAttachAlertPhotoLayout.e0(xv6Var2, -1);
                                }
                                u22Var.C();
                                u22Var.d3.E0(7, true, true, 0, 0, 0L, u22Var.w0(), false, 0L);
                                hashMap.clear();
                                ChatAttachAlertPhotoLayout.R1.clear();
                                arrayList.clear();
                                hashMap.clear();
                                return;
                            }
                            PhotoViewer.s0().U1(null, eVar, k0cVar);
                            PhotoViewer.s0().V1(u22Var);
                            PhotoViewer s0 = PhotoViewer.s0();
                            int i5 = u22Var.W2;
                            boolean z6 = u22Var.X2;
                            s0.h = i5;
                            s0.n = z6;
                            if (u22Var.G0 && u22Var.H0) {
                                i3 = 11;
                                if (eVar2 instanceof zv1) {
                                    zv1Var = (zv1) eVar2;
                                }
                            } else if (u22Var.Z1 != 0) {
                                i3 = 1;
                            } else {
                                if (eVar2 instanceof zv1) {
                                    zv1Var = (zv1) eVar2;
                                } else if (!u22Var.X0) {
                                    i3 = 4;
                                }
                                i3 = 0;
                            }
                            if (!u22Var.d3.I()) {
                                bm.x1(eVar.getFragmentView().findFocus());
                                u22Var.j(u22Var.b.findFocus());
                            }
                            if (hashMap.size() > 0 && arrayList.size() > 0) {
                                Object obj = hashMap.get(arrayList.get(0));
                                if (obj instanceof xv6) {
                                    ((xv6) obj).a = u22Var.i0().getText();
                                }
                                if (obj instanceof bw6) {
                                    ((bw6) obj).I = u22Var.i0().getText();
                                }
                            }
                            if (u22Var.R0 != null) {
                                if (allPhotosArray.get(i2) instanceof xv6) {
                                    z = ((xv6) allPhotosArray.get(i2)).b;
                                } else {
                                    z = false;
                                }
                                u22Var.R0.e = z;
                            }
                            if (!(allPhotosArray.get(i2) instanceof xv6) || !((xv6) allPhotosArray.get(i2)).M) {
                                z5 = false;
                            }
                            Object obj2 = allPhotosArray.get(i2);
                            if (!(obj2 instanceof xv6) || !chatAttachAlertPhotoLayout.n0((xv6) obj2)) {
                                if (z5) {
                                    chatAttachAlertPhotoLayout.O0(i2, false);
                                }
                                l62 l62Var = new l62(chatAttachAlertPhotoLayout, i3, eVar, allPhotosArray, i2, zv1Var);
                                if (z5) {
                                    j = 250;
                                }
                                bm.h3(l62Var, j);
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
        o6b o6bVar = (o6b) this.c;
        TLMethod_account_getTmpPassword tLMethod_account_getTmpPassword = new TLMethod_account_getTmpPassword();
        tLMethod_account_getTmpPassword.password = tL_inputCheckPasswordSRP;
        tLMethod_account_getTmpPassword.period = 600;
        ConnectionsManager.getInstance(o6bVar.a).sendRequest(tLMethod_account_getTmpPassword, new w2b(o6bVar, (TwoStepVerificationActivity) this.d, this.b, (byte) 1));
    }

    @Override
    public final Object then(Task task) {
        Context context = (Context) this.c;
        Intent intent = (Intent) this.d;
        if (maf.a() && ((Integer) task.getResult()).intValue() == 402) {
            return a57.b(context, intent, this.b).continueWith(new tc((byte) 1), new xu3((byte) 20));
        }
        return task;
    }

    @Override
    public final void u(de deVar, int i) {
        boolean z;
        ArrayList arrayList;
        ArrayList arrayList2;
        String str;
        switch (this.a) {
            case 0:
                e eVar = (e) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                boolean z2 = this.b;
                TLRPC.UserFull a2 = eVar.getMessagesController().a2(user.id);
                if (a2 != null && a2.video_calls_available) {
                    z = true;
                } else {
                    z = false;
                }
                syc.m(user, z2, z, eVar.getParentActivity(), a2, eVar.getAccountInstance());
                return;
            case 1:
                a61 a61Var = (a61) this.c;
                boolean z3 = this.b;
                ykc ykcVar = (ykc) this.d;
                if (!z3) {
                    arrayList = a61Var.k;
                } else {
                    arrayList = a61Var.j;
                }
                arrayList.remove(Long.valueOf(ykcVar.y));
                a61Var.e.run();
                return;
            case 2:
                ta1 ta1Var = (ta1) this.c;
                boolean z4 = this.b;
                boolean[] zArr = (boolean[]) this.d;
                if (z4) {
                    ta1Var.getClass();
                    boolean z5 = zArr[0];
                    TLMethod_messages_deletePhoneCallHistory tLMethod_messages_deletePhoneCallHistory = new TLMethod_messages_deletePhoneCallHistory();
                    tLMethod_messages_deletePhoneCallHistory.revoke = z5;
                    ta1Var.getConnectionsManager().sendRequest(tLMethod_messages_deletePhoneCallHistory, new ca1((byte) 0, ta1Var, z5));
                    ta1Var.x.clear();
                    ta1Var.y = false;
                    ta1Var.F = true;
                    ta1Var.w.setVisibility(8);
                    ta1Var.c.g3.O(true);
                } else {
                    ta1Var.getMessagesController().X(new ArrayList(ta1Var.H), null, null, 0L, 0, zArr[0], 0);
                }
                ta1Var.e0(false);
                return;
            case 3:
            case 5:
            case 7:
            case 9:
            default:
                jb8 jb8Var = (jb8) this.c;
                boolean z6 = this.b;
                jb8Var.C1();
                jb8Var.d1((TLRPC.TL_secureRequiredType) this.d, null, null, true, new z98(jb8Var, (byte) 4), new ca8(jb8Var, (byte) 6), z6);
                return;
            case 4:
                ((wf1) this.c).a.p0((TLRPC.TL_username) this.d, this.b, true);
                return;
            case 6:
                boolean z7 = this.b;
                sb2 sb2Var = ((qb2) this.c).a;
                sb2Var.H1((TLRPC.TL_username) this.d, z7, true);
                sb2Var.i3.b0();
                return;
            case 8:
                kj4 kj4Var = (kj4) this.c;
                cj4 cj4Var = (cj4) this.d;
                boolean z8 = this.b;
                short s = cj4Var.j;
                if (s > 0) {
                    kj4Var.E &= ~s;
                } else {
                    if (z8) {
                        arrayList2 = kj4Var.G;
                    } else {
                        arrayList2 = kj4Var.H;
                    }
                    arrayList2.remove(Long.valueOf(cj4Var.h));
                }
                kj4Var.m0();
                kj4Var.D0();
                kj4Var.l0(true);
                if (z8) {
                    kj4Var.u0(1, false);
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
                    alertDialog$Builder.a.S = wi6.M0(2131745660, null);
                    alertDialog$Builder.a.U = wi6.M0(2131747796, "NoMailInstalled");
                    alertDialog$Builder.j(wi6.M0(2131747424, "OK"), null);
                    eVar2.showDialog(alertDialog$Builder.a);
                    return;
                }
        }
    }

    @Override
    public final boolean v(View view) {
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
    public final void s(View view, float f, float f2) {
    }
}
