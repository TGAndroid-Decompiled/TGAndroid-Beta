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
public final class ah implements ed, lc9, a99, Continuation, uu2, NativeLifecycleLock.NativePointerCallable, s9c {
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
    public final boolean C(View view) {
        return false;
    }

    @Override
    public final Object a() {
        return CarResultStub.a((CarResultStub) this.c, this.b, (i31) this.d);
    }

    @Override
    public final void b(TLRPC.User user) {
        boolean z;
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        int[] iArr = (int[]) this.d;
        String str = LaunchActivity.C1;
        TLRPC.UserFull Y1 = ce7.s1(launchActivity.P).Y1(user.id);
        if (Y1 != null && Y1.video_calls_available) {
            z = true;
        } else {
            z = false;
        }
        pnc.m(user, this.b, z, launchActivity, Y1, k5.a(iArr[0]));
    }

    @Override
    public final Object call(long j) {
        return RtpSender.b((RtpSender) this.c, (MediaStreamTrack) this.d, this.b, j);
    }

    @Override
    public final void d(final float f, final float f2, final int i, final View view) {
        e eVar;
        int i2;
        int i3;
        boolean z;
        final ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.c;
        kqb kqbVar = (kqb) this.d;
        ArrayList arrayList = ChatAttachAlertPhotoLayout.w1;
        HashMap hashMap = ChatAttachAlertPhotoLayout.v1;
        s12 s12Var = chatAttachAlertPhotoLayout.b;
        if (chatAttachAlertPhotoLayout.w0) {
            boolean z2 = s12Var.P1;
            e eVar2 = s12Var.Z1;
            if (!z2) {
                if (eVar2 == null) {
                    eVar = LaunchActivity.Q();
                } else {
                    eVar = eVar2;
                }
                if (eVar == null || (view instanceof gu4)) {
                    return;
                }
                a62 a62Var = chatAttachAlertPhotoLayout.H;
                try {
                    if (a62Var.d && chatAttachAlertPhotoLayout.U0 == chatAttachAlertPhotoLayout.V0 && i == 0 && chatAttachAlertPhotoLayout.P0) {
                        eVar.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 18);
                    } else if (chatAttachAlertPhotoLayout.Q0) {
                        if (Build.VERSION.SDK_INT >= 33) {
                            eVar.getParentActivity().requestPermissions(new String[]{"android.permission.READ_MEDIA_VIDEO", "android.permission.READ_MEDIA_IMAGES"}, 4);
                        } else {
                            eVar.getParentActivity().requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 4);
                        }
                    } else {
                        boolean z3 = a62Var.f;
                        if (z3 && i == chatAttachAlertPhotoLayout.N0) {
                            chatAttachAlertPhotoLayout.k0();
                            return;
                        }
                        boolean z4 = this.b;
                        if (i == 0 && z4 && chatAttachAlertPhotoLayout.U0 == chatAttachAlertPhotoLayout.V0) {
                            chatAttachAlertPhotoLayout.k0();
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
                        cv1 cv1Var = null;
                        if (chatAttachAlertPhotoLayout.h1) {
                            if (i2 == 0) {
                                if (view instanceof qb0) {
                                    chatAttachAlertPhotoLayout.t0((qb0) view, null, 0L);
                                    s12Var.dismiss();
                                } else {
                                    return;
                                }
                            }
                            i2--;
                        }
                        ArrayList<Object> allPhotosArray = chatAttachAlertPhotoLayout.getAllPhotosArray();
                        if (i2 >= 0 && i2 < allPhotosArray.size()) {
                            boolean z5 = true;
                            if (allPhotosArray.get(i2) instanceof rp6) {
                                final rp6 rp6Var = (rp6) allPhotosArray.get(i2);
                                if (!rp6Var.i()) {
                                    chatAttachAlertPhotoLayout.k1 = rp6Var;
                                    final int i4 = i2;
                                    rp6Var.k(new Runnable() {
                                        @Override
                                        public final void run() {
                                            boolean z6 = ChatAttachAlertPhotoLayout.t1;
                                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = ChatAttachAlertPhotoLayout.this;
                                            s12 s12Var2 = chatAttachAlertPhotoLayout2.b;
                                            rp6 rp6Var2 = chatAttachAlertPhotoLayout2.k1;
                                            rp6 rp6Var3 = rp6Var;
                                            if (rp6Var2 == rp6Var3) {
                                                chatAttachAlertPhotoLayout2.k1 = null;
                                                if (!s12Var2.P1 && s12Var2.isShowing() && s12Var2.v2 == chatAttachAlertPhotoLayout2 && !PhotoViewer.q0().V0()) {
                                                    ArrayList<Object> allPhotosArray2 = chatAttachAlertPhotoLayout2.getAllPhotosArray();
                                                    int size = allPhotosArray2.size();
                                                    int i5 = i4;
                                                    if (i5 < size && allPhotosArray2.get(i5) == rp6Var3) {
                                                        chatAttachAlertPhotoLayout2.j1.d(f, f2, i, view);
                                                    }
                                                }
                                            }
                                        }
                                    }, true);
                                    return;
                                }
                            }
                            q12 q12Var = s12Var.W3;
                            if (q12Var != null && q12Var.E0() && (allPhotosArray.get(i2) instanceof rp6)) {
                                rp6 rp6Var2 = (rp6) allPhotosArray.get(i2);
                                hashMap.clear();
                                if (rp6Var2 != null) {
                                    chatAttachAlertPhotoLayout.Q(rp6Var2, -1);
                                }
                                s12Var.F0();
                                s12Var.W3.z0(7, true, true, 0, 0, 0L, s12Var.b1(), false, 0L);
                                hashMap.clear();
                                ChatAttachAlertPhotoLayout.u1.clear();
                                arrayList.clear();
                                hashMap.clear();
                                return;
                            }
                            PhotoViewer.q0().T1(null, eVar, kqbVar);
                            PhotoViewer.q0().U1(s12Var);
                            PhotoViewer q0 = PhotoViewer.q0();
                            int i5 = s12Var.P3;
                            boolean z6 = s12Var.Q3;
                            q0.h = i5;
                            q0.n = z6;
                            if (s12Var.z1 && s12Var.A1) {
                                i3 = 11;
                                if (eVar2 instanceof cv1) {
                                    cv1Var = (cv1) eVar2;
                                }
                            } else if (s12Var.N2 != 0) {
                                i3 = 1;
                            } else {
                                if (eVar2 instanceof cv1) {
                                    cv1Var = (cv1) eVar2;
                                } else if (!s12Var.Q1) {
                                    i3 = 4;
                                }
                                i3 = 0;
                            }
                            if (!s12Var.W3.o()) {
                                gl.u1(eVar.getFragmentView().findFocus());
                                gl.u1(s12Var.c.findFocus());
                            }
                            if (hashMap.size() > 0 && arrayList.size() > 0) {
                                Object obj = hashMap.get(arrayList.get(0));
                                if (obj instanceof rp6) {
                                    ((rp6) obj).a = s12Var.V0().getText();
                                }
                                if (obj instanceof vp6) {
                                    ((vp6) obj).I = s12Var.V0().getText();
                                }
                            }
                            if (s12Var.K1 != null) {
                                if (allPhotosArray.get(i2) instanceof rp6) {
                                    z = ((rp6) allPhotosArray.get(i2)).b;
                                } else {
                                    z = false;
                                }
                                s12Var.K1.e = z;
                            }
                            if (!(allPhotosArray.get(i2) instanceof rp6) || !((rp6) allPhotosArray.get(i2)).M) {
                                z5 = false;
                            }
                            Object obj2 = allPhotosArray.get(i2);
                            if (!(obj2 instanceof rp6) || !chatAttachAlertPhotoLayout.X((rp6) obj2)) {
                                if (z5) {
                                    chatAttachAlertPhotoLayout.r0(i2, false);
                                }
                                g52 g52Var = new g52(chatAttachAlertPhotoLayout, i3, eVar, allPhotosArray, i2, cv1Var);
                                if (z5) {
                                    j = 250;
                                }
                                gl.e3(g52Var, j);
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
        kxa kxaVar = (kxa) this.c;
        TL_account.getTmpPassword gettmppassword = new TL_account.getTmpPassword();
        gettmppassword.password = tL_inputCheckPasswordSRP;
        gettmppassword.period = 600;
        ConnectionsManager.getInstance(kxaVar.a).sendRequest(gettmppassword, new eva(kxaVar, (TwoStepVerificationActivity) this.d, this.b, (byte) 0));
    }

    @Override
    public final Object then(Task task) {
        Context context = (Context) this.c;
        Intent intent = (Intent) this.d;
        if (pye.a() && ((Integer) task.getResult()).intValue() == 402) {
            return uy6.e(context, intent, this.b).continueWith(new hc((byte) 1), new bv3((byte) 19));
        }
        return task;
    }

    @Override
    public final void w(hd hdVar, int i) {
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
                pnc.m(user, z2, z, eVar.getParentActivity(), Y1, eVar.getAccountInstance());
                return;
            case 1:
                v41 v41Var = (v41) this.c;
                boolean z3 = this.b;
                tac tacVar = (tac) this.d;
                if (!z3) {
                    arrayList = v41Var.k;
                } else {
                    arrayList = v41Var.j;
                }
                arrayList.remove(Long.valueOf(tacVar.y));
                v41Var.e.run();
                return;
            case 2:
                k91 k91Var = (k91) this.c;
                boolean z4 = this.b;
                boolean[] zArr = (boolean[]) this.d;
                if (z4) {
                    k91Var.getClass();
                    boolean z5 = zArr[0];
                    TLRPC.TL_messages_deletePhoneCallHistory tL_messages_deletePhoneCallHistory = new TLRPC.TL_messages_deletePhoneCallHistory();
                    tL_messages_deletePhoneCallHistory.revoke = z5;
                    k91Var.getConnectionsManager().sendRequest(tL_messages_deletePhoneCallHistory, new s81((byte) 0, k91Var, z5));
                    k91Var.x.clear();
                    k91Var.y = false;
                    k91Var.F = true;
                    k91Var.w.setVisibility(8);
                    k91Var.c.g3.O(true);
                } else {
                    k91Var.getMessagesController().X(new ArrayList(k91Var.H), null, null, 0L, 0, zArr[0], 0);
                }
                k91Var.c0(false);
                return;
            case 3:
            case 5:
            case 7:
            case 9:
            default:
                z28 z28Var = (z28) this.c;
                boolean z6 = this.b;
                z28Var.A1();
                z28Var.b1((TLRPC.TL_secureRequiredType) this.d, null, null, true, new q18(z28Var, (byte) 4), new t18(z28Var, (byte) 6), z6);
                return;
            case 4:
                ((oe1) this.c).a.m0((TLRPC.TL_username) this.d, this.b, true);
                return;
            case 6:
                boolean z7 = this.b;
                aa2 aa2Var = ((y92) this.c).a;
                aa2Var.C1((TLRPC.TL_username) this.d, z7, true);
                aa2Var.i3.Z();
                return;
            case 8:
                kg4 kg4Var = (kg4) this.c;
                bg4 bg4Var = (bg4) this.d;
                boolean z8 = this.b;
                short s = bg4Var.j;
                if (s > 0) {
                    kg4Var.E &= ~s;
                } else {
                    if (z8) {
                        arrayList2 = kg4Var.G;
                    } else {
                        arrayList2 = kg4Var.H;
                    }
                    arrayList2.remove(Long.valueOf(bg4Var.h));
                }
                kg4Var.k0();
                kg4Var.B0();
                kg4Var.j0(true);
                if (z8) {
                    kg4Var.r0(1, false);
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
                    alertDialog$Builder.a.S = sc6.M0(2131745790, null);
                    alertDialog$Builder.a.U = sc6.M0(2131747922, "NoMailInstalled");
                    alertDialog$Builder.j(sc6.M0(2131747550, "OK"), null);
                    eVar2.showDialog(alertDialog$Builder.a);
                    return;
                }
        }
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
    public final void u(View view, float f, float f2) {
    }
}
