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
public final class bi implements fe, vc9, j99, Continuation, rv2, NativeLifecycleLock.NativePointerCallable, cac {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;

    public bi(String str, e eVar, boolean z) {
        this.a = (byte) 10;
        this.b = z;
        this.d = str;
        this.c = eVar;
    }

    @Override
    public final Object a() {
        return CarResultStub.a((CarResultStub) this.c, this.b, (h41) this.d);
    }

    @Override
    public final void b(TLRPC.User user) {
        boolean z;
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        int[] iArr = (int[]) this.d;
        String str = LaunchActivity.C1;
        TLRPC.UserFull Z1 = ye7.t1(launchActivity.P).Z1(user.id);
        if (Z1 != null && Z1.video_calls_available) {
            z = true;
        } else {
            z = false;
        }
        aoc.m(user, this.b, z, launchActivity, Z1, k5.a(iArr[0]));
    }

    @Override
    public final Object call(long j) {
        Boolean lambda$setTrack$1;
        lambda$setTrack$1 = ((RtpSender) this.c).lambda$setTrack$1((MediaStreamTrack) this.d, this.b, j);
        return lambda$setTrack$1;
    }

    @Override
    public final void h(final float f, final float f2, final int i, final View view) {
        e eVar;
        int i2;
        int i3;
        boolean z;
        final ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.c;
        wqb wqbVar = (wqb) this.d;
        ArrayList arrayList = ChatAttachAlertPhotoLayout.A1;
        HashMap hashMap = ChatAttachAlertPhotoLayout.z1;
        o22 o22Var = chatAttachAlertPhotoLayout.b;
        if (chatAttachAlertPhotoLayout.w0) {
            boolean z2 = o22Var.P1;
            e eVar2 = o22Var.Z1;
            if (!z2) {
                if (eVar2 == null) {
                    eVar = LaunchActivity.Q();
                } else {
                    eVar = eVar2;
                }
                if (eVar == null || (view instanceof nu4)) {
                    return;
                }
                x62 x62Var = chatAttachAlertPhotoLayout.H;
                try {
                    if (x62Var.d && chatAttachAlertPhotoLayout.U0 == chatAttachAlertPhotoLayout.V0 && i == 0 && chatAttachAlertPhotoLayout.P0) {
                        eVar.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 18);
                    } else if (chatAttachAlertPhotoLayout.Q0) {
                        if (Build.VERSION.SDK_INT >= 33) {
                            eVar.getParentActivity().requestPermissions(new String[]{"android.permission.READ_MEDIA_VIDEO", "android.permission.READ_MEDIA_IMAGES"}, 4);
                        } else {
                            eVar.getParentActivity().requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 4);
                        }
                    } else {
                        boolean z3 = x62Var.f;
                        if (z3 && i == chatAttachAlertPhotoLayout.N0) {
                            chatAttachAlertPhotoLayout.m0();
                            return;
                        }
                        boolean z4 = this.b;
                        if (i == 0 && z4 && chatAttachAlertPhotoLayout.U0 == chatAttachAlertPhotoLayout.V0) {
                            chatAttachAlertPhotoLayout.m0();
                            return;
                        }
                        if (z3 && i > chatAttachAlertPhotoLayout.N0) {
                            i2 = i - 1;
                        } else {
                            i2 = i;
                        }
                        if (chatAttachAlertPhotoLayout.U0 == chatAttachAlertPhotoLayout.V0 && z4) {
                            i2--;
                        }
                        long j = 0;
                        zv1 zv1Var = null;
                        if (chatAttachAlertPhotoLayout.l1) {
                            if (i2 == 0) {
                                if (view instanceof qc0) {
                                    chatAttachAlertPhotoLayout.v0((qc0) view, null, 0L);
                                    o22Var.dismiss();
                                } else {
                                    return;
                                }
                            }
                            i2--;
                        }
                        List<Object> allPhotosArray = chatAttachAlertPhotoLayout.getAllPhotosArray();
                        if (i2 >= 0 && i2 < allPhotosArray.size()) {
                            boolean z5 = true;
                            if (allPhotosArray.get(i2) instanceof lq6) {
                                final lq6 lq6Var = (lq6) allPhotosArray.get(i2);
                                if (!lq6Var.h()) {
                                    chatAttachAlertPhotoLayout.o1 = lq6Var;
                                    final int i4 = i2;
                                    lq6Var.j(new Runnable() {
                                        @Override
                                        public final void run() {
                                            boolean z6 = ChatAttachAlertPhotoLayout.x1;
                                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = ChatAttachAlertPhotoLayout.this;
                                            o22 o22Var2 = chatAttachAlertPhotoLayout2.b;
                                            lq6 lq6Var2 = chatAttachAlertPhotoLayout2.o1;
                                            lq6 lq6Var3 = lq6Var;
                                            if (lq6Var2 == lq6Var3) {
                                                chatAttachAlertPhotoLayout2.o1 = null;
                                                if (!o22Var2.P1 && o22Var2.isShowing() && o22Var2.v2 == chatAttachAlertPhotoLayout2 && !PhotoViewer.r0().V0()) {
                                                    List<Object> allPhotosArray2 = chatAttachAlertPhotoLayout2.getAllPhotosArray();
                                                    int size = allPhotosArray2.size();
                                                    int i5 = i4;
                                                    if (i5 < size && allPhotosArray2.get(i5) == lq6Var3) {
                                                        chatAttachAlertPhotoLayout2.n1.h(f, f2, i, view);
                                                    }
                                                }
                                            }
                                        }
                                    }, true);
                                    return;
                                }
                            }
                            m22 m22Var = o22Var.W3;
                            if (m22Var != null && m22Var.O0() && (allPhotosArray.get(i2) instanceof lq6)) {
                                lq6 lq6Var2 = (lq6) allPhotosArray.get(i2);
                                hashMap.clear();
                                if (lq6Var2 != null) {
                                    chatAttachAlertPhotoLayout.Q(lq6Var2, -1);
                                }
                                o22Var.F0();
                                o22Var.W3.H0(7, true, true, 0, 0, 0L, o22Var.b1(), false, 0L);
                                hashMap.clear();
                                ChatAttachAlertPhotoLayout.y1.clear();
                                arrayList.clear();
                                hashMap.clear();
                                return;
                            }
                            PhotoViewer.r0().T1(null, eVar, wqbVar);
                            PhotoViewer.r0().U1(o22Var);
                            PhotoViewer r0 = PhotoViewer.r0();
                            int i5 = o22Var.P3;
                            boolean z6 = o22Var.Q3;
                            r0.h = i5;
                            r0.n = z6;
                            if (o22Var.z1 && o22Var.A1) {
                                i3 = 11;
                                if (eVar2 instanceof zv1) {
                                    zv1Var = (zv1) eVar2;
                                }
                            } else if (o22Var.N2 != 0) {
                                i3 = 1;
                            } else {
                                if (eVar2 instanceof zv1) {
                                    zv1Var = (zv1) eVar2;
                                } else if (!o22Var.Q1) {
                                    i3 = 4;
                                }
                                i3 = 0;
                            }
                            if (!o22Var.W3.J()) {
                                hm.t1(eVar.getFragmentView().findFocus());
                                hm.t1(o22Var.c.findFocus());
                            }
                            if (hashMap.size() > 0 && arrayList.size() > 0) {
                                Object obj = hashMap.get(arrayList.get(0));
                                if (obj instanceof lq6) {
                                    ((lq6) obj).a = o22Var.V0().getText();
                                }
                                if (obj instanceof pq6) {
                                    ((pq6) obj).I = o22Var.V0().getText();
                                }
                            }
                            if (o22Var.K1 != null) {
                                if (allPhotosArray.get(i2) instanceof lq6) {
                                    z = ((lq6) allPhotosArray.get(i2)).b;
                                } else {
                                    z = false;
                                }
                                o22Var.K1.e = z;
                            }
                            if (!(allPhotosArray.get(i2) instanceof lq6) || !((lq6) allPhotosArray.get(i2)).M) {
                                z5 = false;
                            }
                            Object obj2 = allPhotosArray.get(i2);
                            if (!(obj2 instanceof lq6) || !chatAttachAlertPhotoLayout.Z((lq6) obj2)) {
                                if (z5) {
                                    chatAttachAlertPhotoLayout.t0(i2, false);
                                }
                                c62 c62Var = new c62(chatAttachAlertPhotoLayout, i3, eVar, allPhotosArray, i2, zv1Var);
                                if (z5) {
                                    j = 250;
                                }
                                hm.d3(c62Var, j);
                            }
                        }
                    }
                } catch (Exception unused) {
                }
            }
        }
    }

    @Override
    public final void i(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        sxa sxaVar = (sxa) this.c;
        TL_account.getTmpPassword gettmppassword = new TL_account.getTmpPassword();
        gettmppassword.password = tL_inputCheckPasswordSRP;
        gettmppassword.period = 600;
        ConnectionsManager.getInstance(sxaVar.a).sendRequest(gettmppassword, new lva(sxaVar, (TwoStepVerificationActivity) this.d, this.b, (byte) 0));
    }

    @Override
    public final Object then(Task task) {
        Context context = (Context) this.c;
        Intent intent = (Intent) this.d;
        if (bze.a() && ((Integer) task.getResult()).intValue() == 402) {
            return nz6.h(context, intent, this.b).continueWith(new lc((byte) 1), new et3((byte) 21));
        }
        return task;
    }

    @Override
    public final boolean u(View view) {
        return false;
    }

    @Override
    public final void v(ie ieVar, int i) {
        boolean z;
        ArrayList arrayList;
        ArrayList arrayList2;
        String str;
        switch (this.a) {
            case 0:
                e eVar = (e) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                boolean z2 = this.b;
                TLRPC.UserFull Z1 = eVar.getMessagesController().Z1(user.id);
                if (Z1 != null && Z1.video_calls_available) {
                    z = true;
                } else {
                    z = false;
                }
                aoc.m(user, z2, z, eVar.getParentActivity(), Z1, eVar.getAccountInstance());
                return;
            case 1:
                u51 u51Var = (u51) this.c;
                boolean z3 = this.b;
                ebc ebcVar = (ebc) this.d;
                if (!z3) {
                    arrayList = u51Var.k;
                } else {
                    arrayList = u51Var.j;
                }
                arrayList.remove(Long.valueOf(ebcVar.y));
                u51Var.e.run();
                return;
            case 2:
                ka1 ka1Var = (ka1) this.c;
                boolean z4 = this.b;
                boolean[] zArr = (boolean[]) this.d;
                if (z4) {
                    ka1Var.getClass();
                    boolean z5 = zArr[0];
                    TLRPC.TL_messages_deletePhoneCallHistory tL_messages_deletePhoneCallHistory = new TLRPC.TL_messages_deletePhoneCallHistory();
                    tL_messages_deletePhoneCallHistory.revoke = z5;
                    ka1Var.getConnectionsManager().sendRequest(tL_messages_deletePhoneCallHistory, new t91((byte) 0, ka1Var, z5));
                    ka1Var.x.clear();
                    ka1Var.y = false;
                    ka1Var.F = true;
                    ka1Var.w.setVisibility(8);
                    ka1Var.c.g3.O(true);
                } else {
                    ka1Var.getMessagesController().X(new ArrayList(ka1Var.H), null, null, 0L, 0, zArr[0], 0);
                }
                ka1Var.e0(false);
                return;
            case 3:
            case 5:
            case 7:
            case 9:
            default:
                j38 j38Var = (j38) this.c;
                boolean z6 = this.b;
                j38Var.B1();
                j38Var.c1((TLRPC.TL_secureRequiredType) this.d, null, null, true, new a28(j38Var, (byte) 4), new d28(j38Var, (byte) 6), z6);
                return;
            case 4:
                ((mf1) this.c).a.o0((TLRPC.TL_username) this.d, this.b, true);
                return;
            case 6:
                boolean z7 = this.b;
                xa2 xa2Var = ((va2) this.c).a;
                xa2Var.B1((TLRPC.TL_username) this.d, z7, true);
                xa2Var.i3.b0();
                return;
            case 8:
                rg4 rg4Var = (rg4) this.c;
                ig4 ig4Var = (ig4) this.d;
                boolean z8 = this.b;
                short s = ig4Var.j;
                if (s > 0) {
                    rg4Var.E &= ~s;
                } else {
                    if (z8) {
                        arrayList2 = rg4Var.G;
                    } else {
                        arrayList2 = rg4Var.H;
                    }
                    arrayList2.remove(Long.valueOf(ig4Var.h));
                }
                rg4Var.m0();
                rg4Var.C0();
                rg4Var.l0(true);
                if (z8) {
                    rg4Var.t0(1, false);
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
                    alertDialog$Builder.a.S = nd6.M0(2131745766, null);
                    alertDialog$Builder.a.U = nd6.M0(2131747898, "NoMailInstalled");
                    alertDialog$Builder.j(nd6.M0(2131747526, "OK"), null);
                    eVar2.showDialog(alertDialog$Builder.a);
                    return;
                }
        }
    }

    public bi(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }

    public bi(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    @Override
    public final void r(View view, float f, float f2) {
    }
}
