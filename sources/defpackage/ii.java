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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.TwoStepVerificationActivity;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.RtpSender;
public final class ii implements re, ii9, ze9, Continuation, jw2, NativeLifecycleLock.NativePointerCallable, g2f {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;

    public ii(String str, e eVar, boolean z) {
        this.a = (byte) 10;
        this.b = z;
        this.d = str;
        this.c = eVar;
    }

    @Override
    public final Object a() {
        return CarResultStub.a((CarResultStub) this.c, this.b, (y41) this.d);
    }

    @Override
    public final void b(qzc qzcVar) {
        boolean z;
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        int[] iArr = (int[]) this.d;
        String str = LaunchActivity.I1;
        rzc c2 = gj7.w1(launchActivity.S).c2(qzcVar.id);
        if (c2 != null && c2.video_calls_available) {
            z = true;
        } else {
            z = false;
        }
        yhf.m(qzcVar, this.b, z, launchActivity, c2, j5.a(iArr[0]));
    }

    @Override
    public final Object call(long j) {
        return RtpSender.b((RtpSender) this.c, (MediaStreamTrack) this.d, this.b, j);
    }

    @Override
    public final void e(final float f, final float f2, final int i, final View view) {
        e eVar;
        int i2;
        int i3;
        boolean z;
        final ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.c;
        wie wieVar = (wie) this.d;
        ArrayList arrayList = ChatAttachAlertPhotoLayout.W1;
        HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
        v22 v22Var = chatAttachAlertPhotoLayout.d;
        if (chatAttachAlertPhotoLayout.K0) {
            boolean z2 = v22Var.Z0;
            e eVar2 = v22Var.n1;
            if (!z2) {
                if (eVar2 == null) {
                    eVar = LaunchActivity.R();
                } else {
                    eVar = eVar2;
                }
                if (eVar == null || (view instanceof ny4)) {
                    return;
                }
                g72 g72Var = chatAttachAlertPhotoLayout.V;
                try {
                    if (g72Var.d && chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1 && i == 0 && chatAttachAlertPhotoLayout.j1) {
                        eVar.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 18);
                    } else if (chatAttachAlertPhotoLayout.k1) {
                        if (Build.VERSION.SDK_INT >= 33) {
                            eVar.getParentActivity().requestPermissions(new String[]{"android.permission.READ_MEDIA_VIDEO", "android.permission.READ_MEDIA_IMAGES"}, 4);
                        } else {
                            eVar.getParentActivity().requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 4);
                        }
                    } else {
                        boolean z3 = g72Var.f;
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
                        yv1 yv1Var = null;
                        if (chatAttachAlertPhotoLayout.E1) {
                            if (i2 == 0) {
                                if (view instanceof rd0) {
                                    chatAttachAlertPhotoLayout.Q0((rd0) view, null, 0L);
                                    v22Var.dismiss();
                                } else {
                                    return;
                                }
                            }
                            i2--;
                        }
                        List<Object> allPhotosArray = chatAttachAlertPhotoLayout.getAllPhotosArray();
                        if (i2 >= 0 && i2 < allPhotosArray.size()) {
                            boolean z5 = true;
                            if (allPhotosArray.get(i2) instanceof uu6) {
                                final uu6 uu6Var = (uu6) allPhotosArray.get(i2);
                                if (!uu6Var.h()) {
                                    chatAttachAlertPhotoLayout.H1 = uu6Var;
                                    final int i4 = i2;
                                    uu6Var.j(new Runnable() {
                                        @Override
                                        public final void run() {
                                            boolean z6 = ChatAttachAlertPhotoLayout.T1;
                                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = ChatAttachAlertPhotoLayout.this;
                                            v22 v22Var2 = chatAttachAlertPhotoLayout2.d;
                                            uu6 uu6Var2 = chatAttachAlertPhotoLayout2.H1;
                                            uu6 uu6Var3 = uu6Var;
                                            if (uu6Var2 == uu6Var3) {
                                                chatAttachAlertPhotoLayout2.H1 = null;
                                                if (!v22Var2.Z0 && v22Var2.isShowing() && v22Var2.K1 == chatAttachAlertPhotoLayout2 && !PhotoViewer.s0().W0()) {
                                                    List<Object> allPhotosArray2 = chatAttachAlertPhotoLayout2.getAllPhotosArray();
                                                    int size = allPhotosArray2.size();
                                                    int i5 = i4;
                                                    if (i5 < size && allPhotosArray2.get(i5) == uu6Var3) {
                                                        chatAttachAlertPhotoLayout2.G1.e(f, f2, i, view);
                                                    }
                                                }
                                            }
                                        }
                                    }, true);
                                    return;
                                }
                            }
                            p22 p22Var = v22Var.g3;
                            if (p22Var != null && p22Var.K1() && (allPhotosArray.get(i2) instanceof uu6)) {
                                uu6 uu6Var2 = (uu6) allPhotosArray.get(i2);
                                hashMap.clear();
                                if (uu6Var2 != null) {
                                    chatAttachAlertPhotoLayout.f0(uu6Var2, -1);
                                }
                                v22Var.B();
                                v22Var.g3.r1(7, true, true, 0, 0, 0L, v22Var.w0(), false, 0L);
                                hashMap.clear();
                                ChatAttachAlertPhotoLayout.U1.clear();
                                arrayList.clear();
                                hashMap.clear();
                                return;
                            }
                            PhotoViewer.s0().U1(null, eVar, wieVar);
                            PhotoViewer.s0().V1(v22Var);
                            PhotoViewer s0 = PhotoViewer.s0();
                            int i5 = v22Var.Z2;
                            boolean z6 = v22Var.a3;
                            s0.h = i5;
                            s0.n = z6;
                            if (v22Var.J0 && v22Var.K0) {
                                i3 = 11;
                                if (eVar2 instanceof yv1) {
                                    yv1Var = (yv1) eVar2;
                                }
                            } else if (v22Var.c2 != 0) {
                                i3 = 1;
                            } else {
                                if (eVar2 instanceof yv1) {
                                    yv1Var = (yv1) eVar2;
                                } else if (!v22Var.a1) {
                                    i3 = 4;
                                }
                                i3 = 0;
                            }
                            if (!v22Var.g3.a0()) {
                                nm.x1(eVar.getFragmentView().findFocus());
                                v22Var.j(v22Var.b.findFocus());
                            }
                            if (hashMap.size() > 0 && arrayList.size() > 0) {
                                Object obj = hashMap.get(arrayList.get(0));
                                if (obj instanceof uu6) {
                                    ((uu6) obj).a = v22Var.j0().getText();
                                }
                                if (obj instanceof yu6) {
                                    ((yu6) obj).I = v22Var.j0().getText();
                                }
                            }
                            if (v22Var.U0 != null) {
                                if (allPhotosArray.get(i2) instanceof uu6) {
                                    z = ((uu6) allPhotosArray.get(i2)).b;
                                } else {
                                    z = false;
                                }
                                v22Var.U0.e = z;
                            }
                            if (!(allPhotosArray.get(i2) instanceof uu6) || !((uu6) allPhotosArray.get(i2)).M) {
                                z5 = false;
                            }
                            Object obj2 = allPhotosArray.get(i2);
                            if (!(obj2 instanceof uu6) || !chatAttachAlertPhotoLayout.o0((uu6) obj2)) {
                                if (z5) {
                                    chatAttachAlertPhotoLayout.O0(i2, false);
                                }
                                j62 j62Var = new j62(chatAttachAlertPhotoLayout, i3, eVar, allPhotosArray, i2, yv1Var);
                                if (z5) {
                                    j = 250;
                                }
                                nm.i3(j62Var, j);
                            }
                        }
                    }
                } catch (Exception unused) {
                }
            }
        }
    }

    @Override
    public final void f(y2c y2cVar) {
        c3b c3bVar = (c3b) this.c;
        ?? tLMethod = new TLMethod();
        tLMethod.password = y2cVar;
        tLMethod.period = 600;
        ConnectionsManager.getInstance(c3bVar.a).sendRequest(tLMethod, new jza(c3bVar, (TwoStepVerificationActivity) this.d, this.b, (byte) 1));
    }

    @Override
    public final Object then(Task task) {
        Context context = (Context) this.c;
        Intent intent = (Intent) this.d;
        if (suh.a() && ((Integer) task.getResult()).intValue() == 402) {
            return v37.f(context, intent, this.b).continueWith(new lc((byte) 1), new as3((byte) 26));
        }
        return task;
    }

    @Override
    public final void u(ze zeVar, int i) {
        boolean z;
        ArrayList arrayList;
        ArrayList arrayList2;
        String str;
        switch (this.a) {
            case 0:
                e eVar = (e) this.c;
                qzc qzcVar = (qzc) this.d;
                boolean z2 = this.b;
                rzc c2 = eVar.getMessagesController().c2(qzcVar.id);
                if (c2 != null && c2.video_calls_available) {
                    z = true;
                } else {
                    z = false;
                }
                yhf.m(qzcVar, z2, z, eVar.getParentActivity(), c2, eVar.getAccountInstance());
                return;
            case 1:
                k61 k61Var = (k61) this.c;
                boolean z3 = this.b;
                d3f d3fVar = (d3f) this.d;
                if (!z3) {
                    arrayList = k61Var.k;
                } else {
                    arrayList = k61Var.j;
                }
                arrayList.remove(Long.valueOf(d3fVar.y));
                k61Var.e.run();
                return;
            case 2:
                za1 za1Var = (za1) this.c;
                boolean z4 = this.b;
                boolean[] zArr = (boolean[]) this.d;
                if (z4) {
                    za1Var.getClass();
                    boolean z5 = zArr[0];
                    ?? tLMethod = new TLMethod();
                    tLMethod.revoke = z5;
                    za1Var.getConnectionsManager().sendRequest(tLMethod, new ka1(za1Var, z5, (byte) 0));
                    za1Var.x.clear();
                    za1Var.y = false;
                    za1Var.I = true;
                    za1Var.w.setVisibility(8);
                    za1Var.c.j3.O(true);
                } else {
                    za1Var.getMessagesController().X(new ArrayList(za1Var.K), null, null, 0L, 0, zArr[0], 0);
                }
                za1Var.m0(false);
                return;
            case 3:
            case 5:
            case 7:
            case 9:
            default:
                u98 u98Var = (u98) this.c;
                boolean z6 = this.b;
                u98Var.J1();
                u98Var.k1((cnc) this.d, null, null, true, new m88(u98Var, (byte) 5), new p88(u98Var, (byte) 6), z6);
                return;
            case 4:
                ((eg1) this.c).a.w0((g1d) this.d, this.b, true);
                return;
            case 6:
                boolean z7 = this.b;
                mb2 mb2Var = ((lb2) this.c).a;
                mb2Var.I1((g1d) this.d, z7, true);
                mb2Var.l3.j0();
                return;
            case 8:
                hk4 hk4Var = (hk4) this.c;
                zj4 zj4Var = (zj4) this.d;
                boolean z8 = this.b;
                short s = zj4Var.j;
                if (s > 0) {
                    hk4Var.H &= ~s;
                } else {
                    if (z8) {
                        arrayList2 = hk4Var.J;
                    } else {
                        arrayList2 = hk4Var.K;
                    }
                    arrayList2.remove(Long.valueOf(zj4Var.h));
                }
                hk4Var.u0();
                hk4Var.K0();
                hk4Var.t0(true);
                if (z8) {
                    hk4Var.B0(1, false);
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
                    alertDialog$Builder.a.V = ki6.M0(2131745632, null);
                    alertDialog$Builder.a.X = ki6.M0(2131747768, "NoMailInstalled");
                    alertDialog$Builder.j(ki6.M0(2131747396, "OK"), null);
                    eVar2.showDialog(alertDialog$Builder.a);
                    return;
                }
        }
    }

    @Override
    public final boolean z(View view) {
        return false;
    }

    public ii(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }

    public ii(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    @Override
    public final void r(View view, float f, float f2) {
    }
}
