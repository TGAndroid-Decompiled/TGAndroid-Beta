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
public final class ah implements ed, xe9, jb9, Continuation, pv2, NativeLifecycleLock.NativePointerCallable, gcc {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;

    public ah(String str, e eVar, boolean z) {
        this.a = (byte) 10;
        this.b = z;
        this.d = str;
        this.c = eVar;
    }

    @Override
    public final Object a() {
        return CarResultStub.a((CarResultStub) this.c, this.b, (t31) this.d);
    }

    @Override
    public final void b(TLRPC.User user) {
        boolean z;
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        int[] iArr = (int[]) this.d;
        String str = LaunchActivity.C1;
        TLRPC.UserFull Y1 = fg7.s1(launchActivity.P).Y1(user.id);
        if (Y1 != null && Y1.video_calls_available) {
            z = true;
        } else {
            z = false;
        }
        gqc.m(user, this.b, z, launchActivity, Y1, k5.a(iArr[0]));
    }

    @Override
    public final Object call(long j) {
        return RtpSender.b((RtpSender) this.c, (MediaStreamTrack) this.d, this.b, j);
    }

    @Override
    public final boolean f0(View view) {
        return false;
    }

    @Override
    public final void g(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        xza xzaVar = (xza) this.c;
        TL_account.getTmpPassword gettmppassword = new TL_account.getTmpPassword();
        gettmppassword.password = tL_inputCheckPasswordSRP;
        gettmppassword.period = 600;
        ConnectionsManager.getInstance(xzaVar.a).sendRequest(gettmppassword, new rxa(xzaVar, (TwoStepVerificationActivity) this.d, this.b, (byte) 0));
    }

    @Override
    public final void h(final float f, final float f2, final int i, final View view) {
        e eVar;
        int i2;
        int i3;
        boolean z;
        final ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.c;
        atb atbVar = (atb) this.d;
        ArrayList arrayList = ChatAttachAlertPhotoLayout.M1;
        HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
        j22 j22Var = chatAttachAlertPhotoLayout.d;
        if (chatAttachAlertPhotoLayout.H0) {
            boolean z2 = j22Var.W0;
            e eVar2 = j22Var.k1;
            if (!z2) {
                if (eVar2 == null) {
                    eVar = LaunchActivity.Q();
                } else {
                    eVar = eVar2;
                }
                if (eVar == null || (view instanceof jv4)) {
                    return;
                }
                u62 u62Var = chatAttachAlertPhotoLayout.S;
                try {
                    if (u62Var.d && chatAttachAlertPhotoLayout.f1 == chatAttachAlertPhotoLayout.g1 && i == 0 && chatAttachAlertPhotoLayout.a1) {
                        eVar.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 18);
                    } else if (chatAttachAlertPhotoLayout.b1) {
                        if (Build.VERSION.SDK_INT >= 33) {
                            eVar.getParentActivity().requestPermissions(new String[]{"android.permission.READ_MEDIA_VIDEO", "android.permission.READ_MEDIA_IMAGES"}, 4);
                        } else {
                            eVar.getParentActivity().requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 4);
                        }
                    } else {
                        boolean z3 = u62Var.f;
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
                        ov1 ov1Var = null;
                        if (chatAttachAlertPhotoLayout.v1) {
                            if (i2 == 0) {
                                if (view instanceof ac0) {
                                    chatAttachAlertPhotoLayout.K0((ac0) view, null, 0L);
                                    j22Var.dismiss();
                                } else {
                                    return;
                                }
                            }
                            i2--;
                        }
                        List<Object> allPhotosArray = chatAttachAlertPhotoLayout.getAllPhotosArray();
                        if (i2 >= 0 && i2 < allPhotosArray.size()) {
                            boolean z5 = true;
                            if (allPhotosArray.get(i2) instanceof rr6) {
                                final rr6 rr6Var = (rr6) allPhotosArray.get(i2);
                                if (!rr6Var.h()) {
                                    chatAttachAlertPhotoLayout.y1 = rr6Var;
                                    final int i4 = i2;
                                    rr6Var.j(new Runnable() {
                                        @Override
                                        public final void run() {
                                            boolean z6 = ChatAttachAlertPhotoLayout.J1;
                                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = ChatAttachAlertPhotoLayout.this;
                                            j22 j22Var2 = chatAttachAlertPhotoLayout2.d;
                                            rr6 rr6Var2 = chatAttachAlertPhotoLayout2.y1;
                                            rr6 rr6Var3 = rr6Var;
                                            if (rr6Var2 == rr6Var3) {
                                                chatAttachAlertPhotoLayout2.y1 = null;
                                                if (!j22Var2.W0 && j22Var2.isShowing() && j22Var2.H1 == chatAttachAlertPhotoLayout2 && !PhotoViewer.r0().V0()) {
                                                    List<Object> allPhotosArray2 = chatAttachAlertPhotoLayout2.getAllPhotosArray();
                                                    int size = allPhotosArray2.size();
                                                    int i5 = i4;
                                                    if (i5 < size && allPhotosArray2.get(i5) == rr6Var3) {
                                                        chatAttachAlertPhotoLayout2.x1.h(f, f2, i, view);
                                                    }
                                                }
                                            }
                                        }
                                    }, true);
                                    return;
                                }
                            }
                            d22 d22Var = j22Var.d3;
                            if (d22Var != null && d22Var.B0() && (allPhotosArray.get(i2) instanceof rr6)) {
                                rr6 rr6Var2 = (rr6) allPhotosArray.get(i2);
                                hashMap.clear();
                                if (rr6Var2 != null) {
                                    chatAttachAlertPhotoLayout.e0(rr6Var2, -1);
                                }
                                j22Var.C();
                                j22Var.d3.z0(7, true, true, 0, 0, 0L, j22Var.w0(), false, 0L);
                                hashMap.clear();
                                ChatAttachAlertPhotoLayout.K1.clear();
                                arrayList.clear();
                                hashMap.clear();
                                return;
                            }
                            PhotoViewer.r0().T1(null, eVar, atbVar);
                            PhotoViewer.r0().U1(j22Var);
                            PhotoViewer r0 = PhotoViewer.r0();
                            int i5 = j22Var.W2;
                            boolean z6 = j22Var.X2;
                            r0.h = i5;
                            r0.n = z6;
                            if (j22Var.G0 && j22Var.H0) {
                                i3 = 11;
                                if (eVar2 instanceof ov1) {
                                    ov1Var = (ov1) eVar2;
                                }
                            } else if (j22Var.Z1 != 0) {
                                i3 = 1;
                            } else {
                                if (eVar2 instanceof ov1) {
                                    ov1Var = (ov1) eVar2;
                                } else if (!j22Var.X0) {
                                    i3 = 4;
                                }
                                i3 = 0;
                            }
                            if (!j22Var.d3.x()) {
                                gl.u1(eVar.getFragmentView().findFocus());
                                j22Var.j(j22Var.b.findFocus());
                            }
                            if (hashMap.size() > 0 && arrayList.size() > 0) {
                                Object obj = hashMap.get(arrayList.get(0));
                                if (obj instanceof rr6) {
                                    ((rr6) obj).a = j22Var.j0().getText();
                                }
                                if (obj instanceof vr6) {
                                    ((vr6) obj).I = j22Var.j0().getText();
                                }
                            }
                            if (j22Var.R0 != null) {
                                if (allPhotosArray.get(i2) instanceof rr6) {
                                    z = ((rr6) allPhotosArray.get(i2)).b;
                                } else {
                                    z = false;
                                }
                                j22Var.R0.e = z;
                            }
                            if (!(allPhotosArray.get(i2) instanceof rr6) || !((rr6) allPhotosArray.get(i2)).M) {
                                z5 = false;
                            }
                            Object obj2 = allPhotosArray.get(i2);
                            if (!(obj2 instanceof rr6) || !chatAttachAlertPhotoLayout.m0((rr6) obj2)) {
                                if (z5) {
                                    chatAttachAlertPhotoLayout.I0(i2, false);
                                }
                                y52 y52Var = new y52(chatAttachAlertPhotoLayout, i3, eVar, allPhotosArray, i2, ov1Var);
                                if (z5) {
                                    j = 250;
                                }
                                gl.e3(y52Var, j);
                            }
                        }
                    }
                } catch (Exception unused) {
                }
            }
        }
    }

    @Override
    public final void r(hd hdVar, int i) {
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
                gqc.m(user, z2, z, eVar.getParentActivity(), Y1, eVar.getAccountInstance());
                return;
            case 1:
                g51 g51Var = (g51) this.c;
                boolean z3 = this.b;
                hdc hdcVar = (hdc) this.d;
                if (!z3) {
                    arrayList = g51Var.k;
                } else {
                    arrayList = g51Var.j;
                }
                arrayList.remove(Long.valueOf(hdcVar.y));
                g51Var.e.run();
                return;
            case 2:
                w91 w91Var = (w91) this.c;
                boolean z4 = this.b;
                boolean[] zArr = (boolean[]) this.d;
                if (z4) {
                    w91Var.getClass();
                    boolean z5 = zArr[0];
                    TLRPC.TL_messages_deletePhoneCallHistory tL_messages_deletePhoneCallHistory = new TLRPC.TL_messages_deletePhoneCallHistory();
                    tL_messages_deletePhoneCallHistory.revoke = z5;
                    w91Var.getConnectionsManager().sendRequest(tL_messages_deletePhoneCallHistory, new e91((byte) 0, w91Var, z5));
                    w91Var.x.clear();
                    w91Var.y = false;
                    w91Var.F = true;
                    w91Var.w.setVisibility(8);
                    w91Var.c.g3.O(true);
                } else {
                    w91Var.getMessagesController().X(new ArrayList(w91Var.H), null, null, 0L, 0, zArr[0], 0);
                }
                w91Var.e0(false);
                return;
            case 3:
            case 5:
            case 7:
            case 9:
            default:
                l58 l58Var = (l58) this.c;
                boolean z6 = this.b;
                l58Var.B1();
                l58Var.c1((TLRPC.TL_secureRequiredType) this.d, null, null, true, new b48(l58Var, (byte) 4), new e48(l58Var, (byte) 6), z6);
                return;
            case 4:
                ((af1) this.c).a.o0((TLRPC.TL_username) this.d, this.b, true);
                return;
            case 6:
                boolean z7 = this.b;
                va2 va2Var = ((ta2) this.c).a;
                va2Var.F1((TLRPC.TL_username) this.d, z7, true);
                va2Var.i3.b0();
                return;
            case 8:
                lh4 lh4Var = (lh4) this.c;
                bh4 bh4Var = (bh4) this.d;
                boolean z8 = this.b;
                short s = bh4Var.j;
                if (s > 0) {
                    lh4Var.E &= ~s;
                } else {
                    if (z8) {
                        arrayList2 = lh4Var.G;
                    } else {
                        arrayList2 = lh4Var.H;
                    }
                    arrayList2.remove(Long.valueOf(bh4Var.h));
                }
                lh4Var.m0();
                lh4Var.C0();
                lh4Var.l0(true);
                if (z8) {
                    lh4Var.t0(1, false);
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
                    alertDialog$Builder.a.S = ue6.M0(2131745785, null);
                    alertDialog$Builder.a.U = ue6.M0(2131747917, "NoMailInstalled");
                    alertDialog$Builder.j(ue6.M0(2131747545, "OK"), null);
                    eVar2.showDialog(alertDialog$Builder.a);
                    return;
                }
        }
    }

    @Override
    public final Object then(Task task) {
        Context context = (Context) this.c;
        Intent intent = (Intent) this.d;
        if (q1f.a() && ((Integer) task.getResult()).intValue() == 402) {
            return t07.t(context, intent, this.b).continueWith(new hc((byte) 1), new dt3((byte) 21));
        }
        return task;
    }

    public ah(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }

    public ah(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    @Override
    public final void H(View view, float f, float f2) {
    }
}
