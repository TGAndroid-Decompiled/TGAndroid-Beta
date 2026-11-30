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
public final class bh implements fd, sd9, ga9, Continuation, wu2, NativeLifecycleLock.NativePointerCallable, zac {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;

    public bh(String str, e eVar, boolean z) {
        this.a = (byte) 10;
        this.b = z;
        this.d = str;
        this.c = eVar;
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
        TLRPC.UserFull Y1 = ef7.s1(launchActivity.P).Y1(user.id);
        if (Y1 != null && Y1.video_calls_available) {
            z = true;
        } else {
            z = false;
        }
        yoc.m(user, this.b, z, launchActivity, Y1, k5.a(iArr[0]));
    }

    @Override
    public final Object call(long j) {
        return RtpSender.b((RtpSender) this.c, (MediaStreamTrack) this.d, this.b, j);
    }

    @Override
    public final void g(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        sya syaVar = (sya) this.c;
        TL_account.getTmpPassword gettmppassword = new TL_account.getTmpPassword();
        gettmppassword.password = tL_inputCheckPasswordSRP;
        gettmppassword.period = 600;
        ConnectionsManager.getInstance(syaVar.a).sendRequest(gettmppassword, new mwa(syaVar, (TwoStepVerificationActivity) this.d, this.b, (byte) 0));
    }

    @Override
    public final void h(final float f, final float f2, final int i, final View view) {
        e eVar;
        int i2;
        int i3;
        boolean z;
        final ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.c;
        trb trbVar = (trb) this.d;
        ArrayList arrayList = ChatAttachAlertPhotoLayout.A1;
        HashMap hashMap = ChatAttachAlertPhotoLayout.z1;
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
                if (eVar == null || (view instanceof nu4)) {
                    return;
                }
                b62 b62Var = chatAttachAlertPhotoLayout.H;
                try {
                    if (b62Var.d && chatAttachAlertPhotoLayout.U0 == chatAttachAlertPhotoLayout.V0 && i == 0 && chatAttachAlertPhotoLayout.P0) {
                        eVar.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 18);
                    } else if (chatAttachAlertPhotoLayout.Q0) {
                        if (Build.VERSION.SDK_INT >= 33) {
                            eVar.getParentActivity().requestPermissions(new String[]{"android.permission.READ_MEDIA_VIDEO", "android.permission.READ_MEDIA_IMAGES"}, 4);
                        } else {
                            eVar.getParentActivity().requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 4);
                        }
                    } else {
                        boolean z3 = b62Var.f;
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
                        cv1 cv1Var = null;
                        if (chatAttachAlertPhotoLayout.l1) {
                            if (i2 == 0) {
                                if (view instanceof qb0) {
                                    chatAttachAlertPhotoLayout.v0((qb0) view, null, 0L);
                                    s12Var.dismiss();
                                } else {
                                    return;
                                }
                            }
                            i2--;
                        }
                        List<Object> allPhotosArray = chatAttachAlertPhotoLayout.getAllPhotosArray();
                        if (i2 >= 0 && i2 < allPhotosArray.size()) {
                            boolean z5 = true;
                            if (allPhotosArray.get(i2) instanceof uq6) {
                                final uq6 uq6Var = (uq6) allPhotosArray.get(i2);
                                if (!uq6Var.h()) {
                                    chatAttachAlertPhotoLayout.o1 = uq6Var;
                                    final int i4 = i2;
                                    uq6Var.j(new Runnable() {
                                        @Override
                                        public final void run() {
                                            boolean z6 = ChatAttachAlertPhotoLayout.x1;
                                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = ChatAttachAlertPhotoLayout.this;
                                            s12 s12Var2 = chatAttachAlertPhotoLayout2.b;
                                            uq6 uq6Var2 = chatAttachAlertPhotoLayout2.o1;
                                            uq6 uq6Var3 = uq6Var;
                                            if (uq6Var2 == uq6Var3) {
                                                chatAttachAlertPhotoLayout2.o1 = null;
                                                if (!s12Var2.P1 && s12Var2.isShowing() && s12Var2.v2 == chatAttachAlertPhotoLayout2 && !PhotoViewer.r0().V0()) {
                                                    List<Object> allPhotosArray2 = chatAttachAlertPhotoLayout2.getAllPhotosArray();
                                                    int size = allPhotosArray2.size();
                                                    int i5 = i4;
                                                    if (i5 < size && allPhotosArray2.get(i5) == uq6Var3) {
                                                        chatAttachAlertPhotoLayout2.n1.h(f, f2, i, view);
                                                    }
                                                }
                                            }
                                        }
                                    }, true);
                                    return;
                                }
                            }
                            q12 q12Var = s12Var.W3;
                            if (q12Var != null && q12Var.O0() && (allPhotosArray.get(i2) instanceof uq6)) {
                                uq6 uq6Var2 = (uq6) allPhotosArray.get(i2);
                                hashMap.clear();
                                if (uq6Var2 != null) {
                                    chatAttachAlertPhotoLayout.Q(uq6Var2, -1);
                                }
                                s12Var.F0();
                                s12Var.W3.H0(7, true, true, 0, 0, 0L, s12Var.b1(), false, 0L);
                                hashMap.clear();
                                ChatAttachAlertPhotoLayout.y1.clear();
                                arrayList.clear();
                                hashMap.clear();
                                return;
                            }
                            PhotoViewer.r0().T1(null, eVar, trbVar);
                            PhotoViewer.r0().U1(s12Var);
                            PhotoViewer r0 = PhotoViewer.r0();
                            int i5 = s12Var.P3;
                            boolean z6 = s12Var.Q3;
                            r0.h = i5;
                            r0.n = z6;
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
                            if (!s12Var.W3.J()) {
                                hl.u1(eVar.getFragmentView().findFocus());
                                hl.u1(s12Var.c.findFocus());
                            }
                            if (hashMap.size() > 0 && arrayList.size() > 0) {
                                Object obj = hashMap.get(arrayList.get(0));
                                if (obj instanceof uq6) {
                                    ((uq6) obj).a = s12Var.V0().getText();
                                }
                                if (obj instanceof yq6) {
                                    ((yq6) obj).I = s12Var.V0().getText();
                                }
                            }
                            if (s12Var.K1 != null) {
                                if (allPhotosArray.get(i2) instanceof uq6) {
                                    z = ((uq6) allPhotosArray.get(i2)).b;
                                } else {
                                    z = false;
                                }
                                s12Var.K1.e = z;
                            }
                            if (!(allPhotosArray.get(i2) instanceof uq6) || !((uq6) allPhotosArray.get(i2)).M) {
                                z5 = false;
                            }
                            Object obj2 = allPhotosArray.get(i2);
                            if (!(obj2 instanceof uq6) || !chatAttachAlertPhotoLayout.Z((uq6) obj2)) {
                                if (z5) {
                                    chatAttachAlertPhotoLayout.t0(i2, false);
                                }
                                g52 g52Var = new g52(chatAttachAlertPhotoLayout, i3, eVar, allPhotosArray, i2, cv1Var);
                                if (z5) {
                                    j = 250;
                                }
                                hl.e3(g52Var, j);
                            }
                        }
                    }
                } catch (Exception unused) {
                }
            }
        }
    }

    @Override
    public final boolean r(View view) {
        return false;
    }

    @Override
    public final Object then(Task task) {
        Context context = (Context) this.c;
        Intent intent = (Intent) this.d;
        if (m0f.a() && ((Integer) task.getResult()).intValue() == 402) {
            return vz6.d(context, intent, this.b).continueWith(new ic((byte) 1), new js3((byte) 21));
        }
        return task;
    }

    @Override
    public final void u(id idVar, int i) {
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
                yoc.m(user, z2, z, eVar.getParentActivity(), Y1, eVar.getAccountInstance());
                return;
            case 1:
                v41 v41Var = (v41) this.c;
                boolean z3 = this.b;
                acc accVar = (acc) this.d;
                if (!z3) {
                    arrayList = v41Var.k;
                } else {
                    arrayList = v41Var.j;
                }
                arrayList.remove(Long.valueOf(accVar.y));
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
                k91Var.d0(false);
                return;
            case 3:
            case 5:
            case 7:
            case 9:
            default:
                g48 g48Var = (g48) this.c;
                boolean z6 = this.b;
                g48Var.A1();
                g48Var.b1((TLRPC.TL_secureRequiredType) this.d, null, null, true, new x28(g48Var, (byte) 4), new a38(g48Var, (byte) 6), z6);
                return;
            case 4:
                ((oe1) this.c).a.n0((TLRPC.TL_username) this.d, this.b, true);
                return;
            case 6:
                boolean z7 = this.b;
                ba2 ba2Var = ((z92) this.c).a;
                ba2Var.C1((TLRPC.TL_username) this.d, z7, true);
                ba2Var.i3.a0();
                return;
            case 8:
                qg4 qg4Var = (qg4) this.c;
                hg4 hg4Var = (hg4) this.d;
                boolean z8 = this.b;
                short s = hg4Var.j;
                if (s > 0) {
                    qg4Var.E &= ~s;
                } else {
                    if (z8) {
                        arrayList2 = qg4Var.G;
                    } else {
                        arrayList2 = qg4Var.H;
                    }
                    arrayList2.remove(Long.valueOf(hg4Var.h));
                }
                qg4Var.l0();
                qg4Var.B0();
                qg4Var.k0(true);
                if (z8) {
                    qg4Var.s0(1, false);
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
                    alertDialog$Builder.a.S = xd6.M0(2131745790, null);
                    alertDialog$Builder.a.U = xd6.M0(2131747922, "NoMailInstalled");
                    alertDialog$Builder.j(xd6.M0(2131747550, "OK"), null);
                    eVar2.showDialog(alertDialog$Builder.a);
                    return;
                }
        }
    }

    public bh(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }

    public bh(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    @Override
    public final void m(View view, float f, float f2) {
    }
}
