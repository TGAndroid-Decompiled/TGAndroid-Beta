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
public final class vh implements vd, gi9, we9, Continuation, sw2, NativeLifecycleLock.NativePointerCallable, rfc {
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
        String str = LaunchActivity.C1;
        TLRPC.UserFull Y1 = xi7.s1(launchActivity.P).Y1(user.id);
        if (Y1 != null && Y1.video_calls_available) {
            z = true;
        } else {
            z = false;
        }
        ptc.m(user, this.b, z, launchActivity, Y1, k5.a(iArr[0]));
    }

    @Override
    public final void c(final float f, final float f2, final int i, final View view) {
        e eVar;
        int i2;
        int i3;
        boolean z;
        final ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.c;
        iwb iwbVar = (iwb) this.d;
        ArrayList arrayList = ChatAttachAlertPhotoLayout.M1;
        HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
        f32 f32Var = chatAttachAlertPhotoLayout.d;
        if (chatAttachAlertPhotoLayout.H0) {
            boolean z2 = f32Var.W0;
            e eVar2 = f32Var.k1;
            if (!z2) {
                if (eVar2 == null) {
                    eVar = LaunchActivity.Q();
                } else {
                    eVar = eVar2;
                }
                if (eVar == null || (view instanceof ww4)) {
                    return;
                }
                q72 q72Var = chatAttachAlertPhotoLayout.S;
                try {
                    if (q72Var.d && chatAttachAlertPhotoLayout.f1 == chatAttachAlertPhotoLayout.g1 && i == 0 && chatAttachAlertPhotoLayout.a1) {
                        eVar.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 18);
                    } else if (chatAttachAlertPhotoLayout.b1) {
                        if (Build.VERSION.SDK_INT >= 33) {
                            eVar.getParentActivity().requestPermissions(new String[]{"android.permission.READ_MEDIA_VIDEO", "android.permission.READ_MEDIA_IMAGES"}, 4);
                        } else {
                            eVar.getParentActivity().requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 4);
                        }
                    } else {
                        boolean z3 = q72Var.f;
                        if (z3 && i == chatAttachAlertPhotoLayout.Y0) {
                            chatAttachAlertPhotoLayout.B0();
                            return;
                        }
                        boolean z4 = this.b;
                        if (i == 0 && z4 && chatAttachAlertPhotoLayout.f1 == chatAttachAlertPhotoLayout.g1) {
                            chatAttachAlertPhotoLayout.B0();
                            return;
                        }
                        if (z3 && i > chatAttachAlertPhotoLayout.Y0) {
                            i2 = i - 1;
                        } else {
                            i2 = i;
                        }
                        if (chatAttachAlertPhotoLayout.f1 == chatAttachAlertPhotoLayout.g1 && z4) {
                            i2--;
                        }
                        long j = 0;
                        kw1 kw1Var = null;
                        if (chatAttachAlertPhotoLayout.v1) {
                            if (i2 == 0) {
                                if (view instanceof yc0) {
                                    chatAttachAlertPhotoLayout.K0((yc0) view, null, 0L);
                                    f32Var.dismiss();
                                } else {
                                    return;
                                }
                            }
                            i2--;
                        }
                        List<Object> allPhotosArray = chatAttachAlertPhotoLayout.getAllPhotosArray();
                        if (i2 >= 0 && i2 < allPhotosArray.size()) {
                            boolean z5 = true;
                            if (allPhotosArray.get(i2) instanceof hu6) {
                                final hu6 hu6Var = (hu6) allPhotosArray.get(i2);
                                if (!hu6Var.h()) {
                                    chatAttachAlertPhotoLayout.y1 = hu6Var;
                                    final int i4 = i2;
                                    hu6Var.j(new Runnable() {
                                        @Override
                                        public final void run() {
                                            boolean z6 = ChatAttachAlertPhotoLayout.J1;
                                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = ChatAttachAlertPhotoLayout.this;
                                            f32 f32Var2 = chatAttachAlertPhotoLayout2.d;
                                            hu6 hu6Var2 = chatAttachAlertPhotoLayout2.y1;
                                            hu6 hu6Var3 = hu6Var;
                                            if (hu6Var2 == hu6Var3) {
                                                chatAttachAlertPhotoLayout2.y1 = null;
                                                if (!f32Var2.W0 && f32Var2.isShowing() && f32Var2.H1 == chatAttachAlertPhotoLayout2 && !PhotoViewer.r0().V0()) {
                                                    List<Object> allPhotosArray2 = chatAttachAlertPhotoLayout2.getAllPhotosArray();
                                                    int size = allPhotosArray2.size();
                                                    int i5 = i4;
                                                    if (i5 < size && allPhotosArray2.get(i5) == hu6Var3) {
                                                        chatAttachAlertPhotoLayout2.x1.c(f, f2, i, view);
                                                    }
                                                }
                                            }
                                        }
                                    }, true);
                                    return;
                                }
                            }
                            z22 z22Var = f32Var.d3;
                            if (z22Var != null && z22Var.z0() && (allPhotosArray.get(i2) instanceof hu6)) {
                                hu6 hu6Var2 = (hu6) allPhotosArray.get(i2);
                                hashMap.clear();
                                if (hu6Var2 != null) {
                                    chatAttachAlertPhotoLayout.e0(hu6Var2, -1);
                                }
                                f32Var.C();
                                f32Var.d3.x0(7, true, true, 0, 0, 0L, f32Var.w0(), false, 0L);
                                hashMap.clear();
                                ChatAttachAlertPhotoLayout.K1.clear();
                                arrayList.clear();
                                hashMap.clear();
                                return;
                            }
                            PhotoViewer.r0().T1(null, eVar, iwbVar);
                            PhotoViewer.r0().U1(f32Var);
                            PhotoViewer r0 = PhotoViewer.r0();
                            int i5 = f32Var.W2;
                            boolean z6 = f32Var.X2;
                            r0.h = i5;
                            r0.n = z6;
                            if (f32Var.G0 && f32Var.H0) {
                                i3 = 11;
                                if (eVar2 instanceof kw1) {
                                    kw1Var = (kw1) eVar2;
                                }
                            } else if (f32Var.Z1 != 0) {
                                i3 = 1;
                            } else {
                                if (eVar2 instanceof kw1) {
                                    kw1Var = (kw1) eVar2;
                                } else if (!f32Var.X0) {
                                    i3 = 4;
                                }
                                i3 = 0;
                            }
                            if (!f32Var.d3.w()) {
                                bm.w1(eVar.getFragmentView().findFocus());
                                f32Var.j(f32Var.b.findFocus());
                            }
                            if (hashMap.size() > 0 && arrayList.size() > 0) {
                                Object obj = hashMap.get(arrayList.get(0));
                                if (obj instanceof hu6) {
                                    ((hu6) obj).a = f32Var.j0().getText();
                                }
                                if (obj instanceof lu6) {
                                    ((lu6) obj).I = f32Var.j0().getText();
                                }
                            }
                            if (f32Var.R0 != null) {
                                if (allPhotosArray.get(i2) instanceof hu6) {
                                    z = ((hu6) allPhotosArray.get(i2)).b;
                                } else {
                                    z = false;
                                }
                                f32Var.R0.e = z;
                            }
                            if (!(allPhotosArray.get(i2) instanceof hu6) || !((hu6) allPhotosArray.get(i2)).M) {
                                z5 = false;
                            }
                            Object obj2 = allPhotosArray.get(i2);
                            if (!(obj2 instanceof hu6) || !chatAttachAlertPhotoLayout.m0((hu6) obj2)) {
                                if (z5) {
                                    chatAttachAlertPhotoLayout.I0(i2, false);
                                }
                                u62 u62Var = new u62(chatAttachAlertPhotoLayout, i3, eVar, allPhotosArray, i2, kw1Var);
                                if (z5) {
                                    j = 250;
                                }
                                bm.g3(u62Var, j);
                            }
                        }
                    }
                } catch (Exception unused) {
                }
            }
        }
    }

    @Override
    public final Object call(long j) {
        Boolean lambda$setTrack$1;
        lambda$setTrack$1 = ((RtpSender) this.c).lambda$setTrack$1((MediaStreamTrack) this.d, this.b, j);
        return lambda$setTrack$1;
    }

    @Override
    public final void h(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        h3b h3bVar = (h3b) this.c;
        TL_account.getTmpPassword gettmppassword = new TL_account.getTmpPassword();
        gettmppassword.password = tL_inputCheckPasswordSRP;
        gettmppassword.period = 600;
        ConnectionsManager.getInstance(h3bVar.a).sendRequest(gettmppassword, new c1b(h3bVar, (TwoStepVerificationActivity) this.d, this.b, (byte) 0));
    }

    @Override
    public final void m(de deVar, int i) {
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
                ptc.m(user, z2, z, eVar.getParentActivity(), Y1, eVar.getAccountInstance());
                return;
            case 1:
                d61 d61Var = (d61) this.c;
                boolean z3 = this.b;
                sgc sgcVar = (sgc) this.d;
                if (!z3) {
                    arrayList = d61Var.k;
                } else {
                    arrayList = d61Var.j;
                }
                arrayList.remove(Long.valueOf(sgcVar.y));
                d61Var.e.run();
                return;
            case 2:
                ta1 ta1Var = (ta1) this.c;
                boolean z4 = this.b;
                boolean[] zArr = (boolean[]) this.d;
                if (z4) {
                    ta1Var.getClass();
                    boolean z5 = zArr[0];
                    TLRPC.TL_messages_deletePhoneCallHistory tL_messages_deletePhoneCallHistory = new TLRPC.TL_messages_deletePhoneCallHistory();
                    tL_messages_deletePhoneCallHistory.revoke = z5;
                    ta1Var.getConnectionsManager().sendRequest(tL_messages_deletePhoneCallHistory, new ca1((byte) 0, ta1Var, z5));
                    ta1Var.x.clear();
                    ta1Var.y = false;
                    ta1Var.F = true;
                    ta1Var.w.setVisibility(8);
                    ta1Var.c.h3.O(true);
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
                w88 w88Var = (w88) this.c;
                boolean z6 = this.b;
                w88Var.B1();
                w88Var.c1((TLRPC.TL_secureRequiredType) this.d, null, null, true, new n78(w88Var, (byte) 4), new q78(w88Var, (byte) 6), z6);
                return;
            case 4:
                ((xf1) this.c).a.o0((TLRPC.TL_username) this.d, this.b, true);
                return;
            case 6:
                boolean z7 = this.b;
                sb2 sb2Var = ((qb2) this.c).a;
                sb2Var.G1((TLRPC.TL_username) this.d, z7, true);
                sb2Var.j3.b0();
                return;
            case 8:
                zi4 zi4Var = (zi4) this.c;
                qi4 qi4Var = (qi4) this.d;
                boolean z8 = this.b;
                short s = qi4Var.j;
                if (s > 0) {
                    zi4Var.E &= ~s;
                } else {
                    if (z8) {
                        arrayList2 = zi4Var.G;
                    } else {
                        arrayList2 = zi4Var.H;
                    }
                    arrayList2.remove(Long.valueOf(qi4Var.h));
                }
                zi4Var.m0();
                zi4Var.C0();
                zi4Var.l0(true);
                if (z8) {
                    zi4Var.t0(1, false);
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
                    alertDialog$Builder.a.S = kh6.M0(2131745734, null);
                    alertDialog$Builder.a.U = kh6.M0(2131747869, "NoMailInstalled");
                    alertDialog$Builder.j(kh6.M0(2131747497, "OK"), null);
                    eVar2.showDialog(alertDialog$Builder.a);
                    return;
                }
        }
    }

    @Override
    public final boolean p0(View view) {
        return false;
    }

    @Override
    public final Object then(Task task) {
        Context context = (Context) this.c;
        Intent intent = (Intent) this.d;
        if (j5f.a() && ((Integer) task.getResult()).intValue() == 402) {
            return i37.d(context, intent, this.b).continueWith(new tc((byte) 1), new hu3((byte) 21));
        }
        return task;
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
    public final void Q(View view, float f, float f2) {
    }
}
