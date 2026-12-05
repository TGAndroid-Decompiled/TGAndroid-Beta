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
public final class jh implements nd, sg9, id9, Continuation, iw2, NativeLifecycleLock.NativePointerCallable, qec {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;

    public jh(String str, e eVar, boolean z) {
        this.a = (byte) 10;
        this.b = z;
        this.d = str;
        this.c = eVar;
    }

    @Override
    public final Object a() {
        return CarResultStub.a((CarResultStub) this.c, this.b, (g41) this.d);
    }

    @Override
    public final void b(TLRPC.User user) {
        boolean z;
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        int[] iArr = (int[]) this.d;
        String str = LaunchActivity.C1;
        TLRPC.UserFull Y1 = kh7.s1(launchActivity.P).Y1(user.id);
        if (Y1 != null && Y1.video_calls_available) {
            z = true;
        } else {
            z = false;
        }
        psc.m(user, this.b, z, launchActivity, Y1, k5.a(iArr[0]));
    }

    @Override
    public final Object call(long j) {
        Boolean lambda$setTrack$1;
        lambda$setTrack$1 = ((RtpSender) this.c).lambda$setTrack$1((MediaStreamTrack) this.d, this.b, j);
        return lambda$setTrack$1;
    }

    @Override
    public final boolean e0(View view) {
        return false;
    }

    @Override
    public final void f(final float f, final float f2, final int i, final View view) {
        e eVar;
        int i2;
        int i3;
        boolean z;
        final ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.c;
        hvb hvbVar = (hvb) this.d;
        ArrayList arrayList = ChatAttachAlertPhotoLayout.M1;
        HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
        w22 w22Var = chatAttachAlertPhotoLayout.d;
        if (chatAttachAlertPhotoLayout.H0) {
            boolean z2 = w22Var.W0;
            e eVar2 = w22Var.k1;
            if (!z2) {
                if (eVar2 == null) {
                    eVar = LaunchActivity.Q();
                } else {
                    eVar = eVar2;
                }
                if (eVar == null || (view instanceof mw4)) {
                    return;
                }
                h72 h72Var = chatAttachAlertPhotoLayout.S;
                try {
                    if (h72Var.d && chatAttachAlertPhotoLayout.f1 == chatAttachAlertPhotoLayout.g1 && i == 0 && chatAttachAlertPhotoLayout.a1) {
                        eVar.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 18);
                    } else if (chatAttachAlertPhotoLayout.b1) {
                        if (Build.VERSION.SDK_INT >= 33) {
                            eVar.getParentActivity().requestPermissions(new String[]{"android.permission.READ_MEDIA_VIDEO", "android.permission.READ_MEDIA_IMAGES"}, 4);
                        } else {
                            eVar.getParentActivity().requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 4);
                        }
                    } else {
                        boolean z3 = h72Var.f;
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
                        bw1 bw1Var = null;
                        if (chatAttachAlertPhotoLayout.v1) {
                            if (i2 == 0) {
                                if (view instanceof oc0) {
                                    chatAttachAlertPhotoLayout.K0((oc0) view, null, 0L);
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
                            if (allPhotosArray.get(i2) instanceof ws6) {
                                final ws6 ws6Var = (ws6) allPhotosArray.get(i2);
                                if (!ws6Var.h()) {
                                    chatAttachAlertPhotoLayout.y1 = ws6Var;
                                    final int i4 = i2;
                                    ws6Var.j(new Runnable() {
                                        @Override
                                        public final void run() {
                                            boolean z6 = ChatAttachAlertPhotoLayout.J1;
                                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = ChatAttachAlertPhotoLayout.this;
                                            w22 w22Var2 = chatAttachAlertPhotoLayout2.d;
                                            ws6 ws6Var2 = chatAttachAlertPhotoLayout2.y1;
                                            ws6 ws6Var3 = ws6Var;
                                            if (ws6Var2 == ws6Var3) {
                                                chatAttachAlertPhotoLayout2.y1 = null;
                                                if (!w22Var2.W0 && w22Var2.isShowing() && w22Var2.H1 == chatAttachAlertPhotoLayout2 && !PhotoViewer.r0().V0()) {
                                                    List<Object> allPhotosArray2 = chatAttachAlertPhotoLayout2.getAllPhotosArray();
                                                    int size = allPhotosArray2.size();
                                                    int i5 = i4;
                                                    if (i5 < size && allPhotosArray2.get(i5) == ws6Var3) {
                                                        chatAttachAlertPhotoLayout2.x1.f(f, f2, i, view);
                                                    }
                                                }
                                            }
                                        }
                                    }, true);
                                    return;
                                }
                            }
                            q22 q22Var = w22Var.d3;
                            if (q22Var != null && q22Var.z0() && (allPhotosArray.get(i2) instanceof ws6)) {
                                ws6 ws6Var2 = (ws6) allPhotosArray.get(i2);
                                hashMap.clear();
                                if (ws6Var2 != null) {
                                    chatAttachAlertPhotoLayout.e0(ws6Var2, -1);
                                }
                                w22Var.C();
                                w22Var.d3.u0(7, true, true, 0, 0, 0L, w22Var.w0(), false, 0L);
                                hashMap.clear();
                                ChatAttachAlertPhotoLayout.K1.clear();
                                arrayList.clear();
                                hashMap.clear();
                                return;
                            }
                            PhotoViewer.r0().T1(null, eVar, hvbVar);
                            PhotoViewer.r0().U1(w22Var);
                            PhotoViewer r0 = PhotoViewer.r0();
                            int i5 = w22Var.W2;
                            boolean z6 = w22Var.X2;
                            r0.h = i5;
                            r0.n = z6;
                            if (w22Var.G0 && w22Var.H0) {
                                i3 = 11;
                                if (eVar2 instanceof bw1) {
                                    bw1Var = (bw1) eVar2;
                                }
                            } else if (w22Var.Z1 != 0) {
                                i3 = 1;
                            } else {
                                if (eVar2 instanceof bw1) {
                                    bw1Var = (bw1) eVar2;
                                } else if (!w22Var.X0) {
                                    i3 = 4;
                                }
                                i3 = 0;
                            }
                            if (!w22Var.d3.x()) {
                                pl.v1(eVar.getFragmentView().findFocus());
                                w22Var.j(w22Var.b.findFocus());
                            }
                            if (hashMap.size() > 0 && arrayList.size() > 0) {
                                Object obj = hashMap.get(arrayList.get(0));
                                if (obj instanceof ws6) {
                                    ((ws6) obj).a = w22Var.j0().getText();
                                }
                                if (obj instanceof at6) {
                                    ((at6) obj).I = w22Var.j0().getText();
                                }
                            }
                            if (w22Var.R0 != null) {
                                if (allPhotosArray.get(i2) instanceof ws6) {
                                    z = ((ws6) allPhotosArray.get(i2)).b;
                                } else {
                                    z = false;
                                }
                                w22Var.R0.e = z;
                            }
                            if (!(allPhotosArray.get(i2) instanceof ws6) || !((ws6) allPhotosArray.get(i2)).M) {
                                z5 = false;
                            }
                            Object obj2 = allPhotosArray.get(i2);
                            if (!(obj2 instanceof ws6) || !chatAttachAlertPhotoLayout.m0((ws6) obj2)) {
                                if (z5) {
                                    chatAttachAlertPhotoLayout.I0(i2, false);
                                }
                                l62 l62Var = new l62(chatAttachAlertPhotoLayout, i3, eVar, allPhotosArray, i2, bw1Var);
                                if (z5) {
                                    j = 250;
                                }
                                pl.f3(l62Var, j);
                            }
                        }
                    }
                } catch (Exception unused) {
                }
            }
        }
    }

    @Override
    public final void j(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        d2b d2bVar = (d2b) this.c;
        TL_account.getTmpPassword gettmppassword = new TL_account.getTmpPassword();
        gettmppassword.password = tL_inputCheckPasswordSRP;
        gettmppassword.period = 600;
        ConnectionsManager.getInstance(d2bVar.a).sendRequest(gettmppassword, new xza(d2bVar, (TwoStepVerificationActivity) this.d, this.b, (byte) 0));
    }

    @Override
    public final void n(qd qdVar, int i) {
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
                psc.m(user, z2, z, eVar.getParentActivity(), Y1, eVar.getAccountInstance());
                return;
            case 1:
                t51 t51Var = (t51) this.c;
                boolean z3 = this.b;
                rfc rfcVar = (rfc) this.d;
                if (!z3) {
                    arrayList = t51Var.k;
                } else {
                    arrayList = t51Var.j;
                }
                arrayList.remove(Long.valueOf(rfcVar.y));
                t51Var.e.run();
                return;
            case 2:
                ja1 ja1Var = (ja1) this.c;
                boolean z4 = this.b;
                boolean[] zArr = (boolean[]) this.d;
                if (z4) {
                    ja1Var.getClass();
                    boolean z5 = zArr[0];
                    TLRPC.TL_messages_deletePhoneCallHistory tL_messages_deletePhoneCallHistory = new TLRPC.TL_messages_deletePhoneCallHistory();
                    tL_messages_deletePhoneCallHistory.revoke = z5;
                    ja1Var.getConnectionsManager().sendRequest(tL_messages_deletePhoneCallHistory, new r91((byte) 0, ja1Var, z5));
                    ja1Var.x.clear();
                    ja1Var.y = false;
                    ja1Var.F = true;
                    ja1Var.w.setVisibility(8);
                    ja1Var.c.g3.O(true);
                } else {
                    ja1Var.getMessagesController().X(new ArrayList(ja1Var.H), null, null, 0L, 0, zArr[0], 0);
                }
                ja1Var.e0(false);
                return;
            case 3:
            case 5:
            case 7:
            case 9:
            default:
                k78 k78Var = (k78) this.c;
                boolean z6 = this.b;
                k78Var.B1();
                k78Var.c1((TLRPC.TL_secureRequiredType) this.d, null, null, true, new b68(k78Var, (byte) 4), new e68(k78Var, (byte) 6), z6);
                return;
            case 4:
                ((nf1) this.c).a.o0((TLRPC.TL_username) this.d, this.b, true);
                return;
            case 6:
                boolean z7 = this.b;
                ib2 ib2Var = ((gb2) this.c).a;
                ib2Var.F1((TLRPC.TL_username) this.d, z7, true);
                ib2Var.i3.b0();
                return;
            case 8:
                ri4 ri4Var = (ri4) this.c;
                ii4 ii4Var = (ii4) this.d;
                boolean z8 = this.b;
                short s = ii4Var.j;
                if (s > 0) {
                    ri4Var.E &= ~s;
                } else {
                    if (z8) {
                        arrayList2 = ri4Var.G;
                    } else {
                        arrayList2 = ri4Var.H;
                    }
                    arrayList2.remove(Long.valueOf(ii4Var.h));
                }
                ri4Var.m0();
                ri4Var.C0();
                ri4Var.l0(true);
                if (z8) {
                    ri4Var.t0(1, false);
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
                    alertDialog$Builder.a.S = ag6.M0(2131745742, null);
                    alertDialog$Builder.a.U = ag6.M0(2131747877, "NoMailInstalled");
                    alertDialog$Builder.j(ag6.M0(2131747505, "OK"), null);
                    eVar2.showDialog(alertDialog$Builder.a);
                    return;
                }
        }
    }

    @Override
    public final Object then(Task task) {
        Context context = (Context) this.c;
        Intent intent = (Intent) this.d;
        if (i4f.a() && ((Integer) task.getResult()).intValue() == 402) {
            return y17.s(context, intent, this.b).continueWith(new qc((byte) 1), new zt3((byte) 21));
        }
        return task;
    }

    public jh(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }

    public jh(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    @Override
    public final void H(View view, float f, float f2) {
    }
}
