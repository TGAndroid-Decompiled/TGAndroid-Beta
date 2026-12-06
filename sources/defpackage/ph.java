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
public final class ph implements td, dh9, rd9, Continuation, nw2, NativeLifecycleLock.NativePointerCallable, xec {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;

    public ph(String str, e eVar, boolean z) {
        this.a = (byte) 10;
        this.b = z;
        this.d = str;
        this.c = eVar;
    }

    @Override
    public final Object a() {
        return CarResultStub.a((CarResultStub) this.c, this.b, (l41) this.d);
    }

    @Override
    public final void b(TLRPC.User user) {
        boolean z;
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        int[] iArr = (int[]) this.d;
        String str = LaunchActivity.C1;
        TLRPC.UserFull Y1 = qh7.s1(launchActivity.P).Y1(user.id);
        if (Y1 != null && Y1.video_calls_available) {
            z = true;
        } else {
            z = false;
        }
        xsc.m(user, this.b, z, launchActivity, Y1, k5.a(iArr[0]));
    }

    @Override
    public final void c(final float f, final float f2, final int i, final View view) {
        e eVar;
        int i2;
        int i3;
        boolean z;
        final ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.c;
        nvb nvbVar = (nvb) this.d;
        ArrayList arrayList = ChatAttachAlertPhotoLayout.M1;
        HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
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
                if (eVar == null || (view instanceof rw4)) {
                    return;
                }
                m72 m72Var = chatAttachAlertPhotoLayout.S;
                try {
                    if (m72Var.d && chatAttachAlertPhotoLayout.f1 == chatAttachAlertPhotoLayout.g1 && i == 0 && chatAttachAlertPhotoLayout.a1) {
                        eVar.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 18);
                    } else if (chatAttachAlertPhotoLayout.b1) {
                        if (Build.VERSION.SDK_INT >= 33) {
                            eVar.getParentActivity().requestPermissions(new String[]{"android.permission.READ_MEDIA_VIDEO", "android.permission.READ_MEDIA_IMAGES"}, 4);
                        } else {
                            eVar.getParentActivity().requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 4);
                        }
                    } else {
                        boolean z3 = m72Var.f;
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
                        gw1 gw1Var = null;
                        if (chatAttachAlertPhotoLayout.v1) {
                            if (i2 == 0) {
                                if (view instanceof tc0) {
                                    chatAttachAlertPhotoLayout.K0((tc0) view, null, 0L);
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
                            if (allPhotosArray.get(i2) instanceof ct6) {
                                final ct6 ct6Var = (ct6) allPhotosArray.get(i2);
                                if (!ct6Var.h()) {
                                    chatAttachAlertPhotoLayout.y1 = ct6Var;
                                    final int i4 = i2;
                                    ct6Var.j(new Runnable() {
                                        @Override
                                        public final void run() {
                                            boolean z6 = ChatAttachAlertPhotoLayout.J1;
                                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = ChatAttachAlertPhotoLayout.this;
                                            b32 b32Var2 = chatAttachAlertPhotoLayout2.d;
                                            ct6 ct6Var2 = chatAttachAlertPhotoLayout2.y1;
                                            ct6 ct6Var3 = ct6Var;
                                            if (ct6Var2 == ct6Var3) {
                                                chatAttachAlertPhotoLayout2.y1 = null;
                                                if (!b32Var2.W0 && b32Var2.isShowing() && b32Var2.H1 == chatAttachAlertPhotoLayout2 && !PhotoViewer.r0().V0()) {
                                                    List<Object> allPhotosArray2 = chatAttachAlertPhotoLayout2.getAllPhotosArray();
                                                    int size = allPhotosArray2.size();
                                                    int i5 = i4;
                                                    if (i5 < size && allPhotosArray2.get(i5) == ct6Var3) {
                                                        chatAttachAlertPhotoLayout2.x1.c(f, f2, i, view);
                                                    }
                                                }
                                            }
                                        }
                                    }, true);
                                    return;
                                }
                            }
                            v22 v22Var = b32Var.d3;
                            if (v22Var != null && v22Var.I0() && (allPhotosArray.get(i2) instanceof ct6)) {
                                ct6 ct6Var2 = (ct6) allPhotosArray.get(i2);
                                hashMap.clear();
                                if (ct6Var2 != null) {
                                    chatAttachAlertPhotoLayout.e0(ct6Var2, -1);
                                }
                                b32Var.C();
                                b32Var.d3.C0(7, true, true, 0, 0, 0L, b32Var.w0(), false, 0L);
                                hashMap.clear();
                                ChatAttachAlertPhotoLayout.K1.clear();
                                arrayList.clear();
                                hashMap.clear();
                                return;
                            }
                            PhotoViewer.r0().T1(null, eVar, nvbVar);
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
                            if (!b32Var.d3.x()) {
                                ul.v1(eVar.getFragmentView().findFocus());
                                b32Var.j(b32Var.b.findFocus());
                            }
                            if (hashMap.size() > 0 && arrayList.size() > 0) {
                                Object obj = hashMap.get(arrayList.get(0));
                                if (obj instanceof ct6) {
                                    ((ct6) obj).a = b32Var.j0().getText();
                                }
                                if (obj instanceof gt6) {
                                    ((gt6) obj).I = b32Var.j0().getText();
                                }
                            }
                            if (b32Var.R0 != null) {
                                if (allPhotosArray.get(i2) instanceof ct6) {
                                    z = ((ct6) allPhotosArray.get(i2)).b;
                                } else {
                                    z = false;
                                }
                                b32Var.R0.e = z;
                            }
                            if (!(allPhotosArray.get(i2) instanceof ct6) || !((ct6) allPhotosArray.get(i2)).M) {
                                z5 = false;
                            }
                            Object obj2 = allPhotosArray.get(i2);
                            if (!(obj2 instanceof ct6) || !chatAttachAlertPhotoLayout.m0((ct6) obj2)) {
                                if (z5) {
                                    chatAttachAlertPhotoLayout.I0(i2, false);
                                }
                                q62 q62Var = new q62(chatAttachAlertPhotoLayout, i3, eVar, allPhotosArray, i2, gw1Var);
                                if (z5) {
                                    j = 250;
                                }
                                ul.f3(q62Var, j);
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
        m2b m2bVar = (m2b) this.c;
        TL_account.getTmpPassword gettmppassword = new TL_account.getTmpPassword();
        gettmppassword.password = tL_inputCheckPasswordSRP;
        gettmppassword.period = 600;
        ConnectionsManager.getInstance(m2bVar.a).sendRequest(gettmppassword, new g0b(m2bVar, (TwoStepVerificationActivity) this.d, this.b, (byte) 0));
    }

    @Override
    public final boolean o0(View view) {
        return false;
    }

    @Override
    public final void r(wd wdVar, int i) {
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
                xsc.m(user, z2, z, eVar.getParentActivity(), Y1, eVar.getAccountInstance());
                return;
            case 1:
                y51 y51Var = (y51) this.c;
                boolean z3 = this.b;
                yfc yfcVar = (yfc) this.d;
                if (!z3) {
                    arrayList = y51Var.k;
                } else {
                    arrayList = y51Var.j;
                }
                arrayList.remove(Long.valueOf(yfcVar.y));
                y51Var.e.run();
                return;
            case 2:
                oa1 oa1Var = (oa1) this.c;
                boolean z4 = this.b;
                boolean[] zArr = (boolean[]) this.d;
                if (z4) {
                    oa1Var.getClass();
                    boolean z5 = zArr[0];
                    TLRPC.TL_messages_deletePhoneCallHistory tL_messages_deletePhoneCallHistory = new TLRPC.TL_messages_deletePhoneCallHistory();
                    tL_messages_deletePhoneCallHistory.revoke = z5;
                    oa1Var.getConnectionsManager().sendRequest(tL_messages_deletePhoneCallHistory, new w91((byte) 0, oa1Var, z5));
                    oa1Var.x.clear();
                    oa1Var.y = false;
                    oa1Var.F = true;
                    oa1Var.w.setVisibility(8);
                    oa1Var.c.h3.O(true);
                } else {
                    oa1Var.getMessagesController().X(new ArrayList(oa1Var.H), null, null, 0L, 0, zArr[0], 0);
                }
                oa1Var.e0(false);
                return;
            case 3:
            case 5:
            case 7:
            case 9:
            default:
                r78 r78Var = (r78) this.c;
                boolean z6 = this.b;
                r78Var.B1();
                r78Var.c1((TLRPC.TL_secureRequiredType) this.d, null, null, true, new i68(r78Var, (byte) 4), new l68(r78Var, (byte) 6), z6);
                return;
            case 4:
                ((tf1) this.c).a.o0((TLRPC.TL_username) this.d, this.b, true);
                return;
            case 6:
                boolean z7 = this.b;
                nb2 nb2Var = ((lb2) this.c).a;
                nb2Var.G1((TLRPC.TL_username) this.d, z7, true);
                nb2Var.j3.b0();
                return;
            case 8:
                vi4 vi4Var = (vi4) this.c;
                mi4 mi4Var = (mi4) this.d;
                boolean z8 = this.b;
                short s = mi4Var.j;
                if (s > 0) {
                    vi4Var.E &= ~s;
                } else {
                    if (z8) {
                        arrayList2 = vi4Var.G;
                    } else {
                        arrayList2 = vi4Var.H;
                    }
                    arrayList2.remove(Long.valueOf(mi4Var.h));
                }
                vi4Var.m0();
                vi4Var.C0();
                vi4Var.l0(true);
                if (z8) {
                    vi4Var.t0(1, false);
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
                    alertDialog$Builder.a.S = fg6.M0(2131745743, null);
                    alertDialog$Builder.a.U = fg6.M0(2131747878, "NoMailInstalled");
                    alertDialog$Builder.j(fg6.M0(2131747506, "OK"), null);
                    eVar2.showDialog(alertDialog$Builder.a);
                    return;
                }
        }
    }

    @Override
    public final Object then(Task task) {
        Context context = (Context) this.c;
        Intent intent = (Intent) this.d;
        if (m4f.a() && ((Integer) task.getResult()).intValue() == 402) {
            return e27.p(context, intent, this.b).continueWith(new sc((byte) 1), new du3((byte) 21));
        }
        return task;
    }

    public ph(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }

    public ph(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    @Override
    public final void Q(View view, float f, float f2) {
    }
}
